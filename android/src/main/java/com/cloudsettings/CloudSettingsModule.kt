package com.cloudsettings


import com.facebook.react.bridge.ReactApplicationContext
import com.facebook.react.module.annotations.ReactModule
import org.json.JSONObject
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream

@ReactModule(name = CloudSettingsModule.NAME)
class CloudSettingsModule(reactContext: ReactApplicationContext) :
  NativeCloudSettingsSpec(reactContext) {

  override fun getName(): String {
    return NAME
  }

  private val fileName = "cloudsettings.json"
  private fun getSettingsFile(): File = File(reactApplicationContext.filesDir, fileName)

  private fun readAll(): JSONObject {
    val file = getSettingsFile()
    if (!file.exists()) return JSONObject()
    return try {
      val input = FileInputStream(file)
      val json = input.bufferedReader().use { it.readText() }
      input.close()
      JSONObject(json)
    } catch (e: Exception) {
      JSONObject()
    }
  }

  private fun writeAll(obj: JSONObject) {
    val file = getSettingsFile()
    val output = FileOutputStream(file)
    output.use { it.write(obj.toString().toByteArray()) }
  }

  override fun setItem(key: String, value: String, promise: com.facebook.react.bridge.Promise) {
    try {
      val obj = readAll()
      obj.put(key, value)
      writeAll(obj)
      promise.resolve(true)
    } catch (e: Exception) {
      promise.reject("setItem_error", e.message, e)
    }
  }

  override fun getItem(key: String, promise: com.facebook.react.bridge.Promise) {
    try {
      val obj = readAll()
      val value = if (obj.has(key)) obj.getString(key) else null
      promise.resolve(value)
    } catch (e: Exception) {
      promise.reject("getItem_error", e.message, e)
    }
  }


  override fun removeItem(key: String, promise: com.facebook.react.bridge.Promise) {
    try {
      val obj = readAll()
      obj.remove(key)
      writeAll(obj)
      promise.resolve(true)
    } catch (e: Exception) {
      promise.reject("removeItem_error", e.message, e)
    }
  }

  override fun clear(promise: com.facebook.react.bridge.Promise) {
    try {
      writeAll(JSONObject())
      promise.resolve(true)
    } catch (e: Exception) {
      promise.reject("clear_error", e.message, e)
    }
  }

  companion object {
    const val NAME = "CloudSettings"
  }
}
