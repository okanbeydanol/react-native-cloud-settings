#import "CloudSettings.h"

static NSString *const RCTCloudSettingsSuite = @"cloud-settings";

@interface CloudSettings()
@property (strong, nonatomic) NSUbiquitousKeyValueStore *cloudStore;
@end

@implementation CloudSettings

- (id)init {
  if (self = [super init]) {
    _cloudStore = [NSUbiquitousKeyValueStore defaultStore];
  }
  return self;
}

- (std::shared_ptr<facebook::react::TurboModule>)getTurboModule:
    (const facebook::react::ObjCTurboModule::InitParams &)params
{
    return std::make_shared<facebook::react::NativeCloudSettingsSpecJSI>(params);
}

- (void)setItem:(NSString *)key value:(NSString *)value resolve:(RCTPromiseResolveBlock)resolve reject:(RCTPromiseRejectBlock)reject {
  @try {
    [self.cloudStore setObject:value forKey:key];
    [self.cloudStore synchronize];
    resolve(@(YES));
  } @catch (NSException *exception) {
    reject(@"setItem_error", exception.reason, nil);
  }
}

- (void)getItem:(NSString *)key resolve:(RCTPromiseResolveBlock)resolve reject:(RCTPromiseRejectBlock)reject {
  @try {
    [self.cloudStore synchronize];
    id value = [self.cloudStore objectForKey:key];
    resolve(value);
  } @catch (NSException *exception) {
    reject(@"getItem_error", exception.reason, nil);
  }
}

- (void)removeItem:(NSString *)key resolve:(RCTPromiseResolveBlock)resolve reject:(RCTPromiseRejectBlock)reject {
  @try {
    [self.cloudStore removeObjectForKey:key];
    [self.cloudStore synchronize];
    resolve(@(YES));
  } @catch (NSException *exception) {
    reject(@"removeItem_error", exception.reason, nil);
  }
}

- (void)clear:(RCTPromiseResolveBlock)resolve reject:(RCTPromiseRejectBlock)reject {
  @try {
    NSDictionary *dict = [self.cloudStore dictionaryRepresentation];
    for (NSString *key in dict) {
      [self.cloudStore removeObjectForKey:key];
    }
    [self.cloudStore synchronize];
    resolve(@(YES));
  } @catch (NSException *exception) {
    reject(@"clear_error", exception.reason, nil);
  }
}

+ (NSString *)moduleName
{
  return @"CloudSettings";
}

@end
