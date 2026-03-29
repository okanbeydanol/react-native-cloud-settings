// react-native-cloud-settings/index.ts
import CloudSettings, {
  type Spec as CloudSettingsSpec,
} from './NativeCloudSettings';

export { CloudSettings };
export type { CloudSettingsSpec };

export async function setItem(key: string, value: string): Promise<boolean> {
  return CloudSettings.setItem(key, value);
}

export function getItem(key: string): Promise<string | null> {
  return CloudSettings.getItem(key);
}

export async function removeItem(key: string): Promise<boolean> {
  return CloudSettings.removeItem(key);
}

export async function clear(): Promise<boolean> {
  return CloudSettings.clear();
}

export default CloudSettings;
