package com.android.systemui.statusbar.policy.dagger;

import android.R;
import android.content.ContentResolver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.hardware.devicestate.DeviceStateManager;
import android.net.ConnectivityManager;
import android.net.NetworkScoreManager;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.os.Looper;
import android.os.UserManager;
import android.util.SparseIntArray;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import androidx.lifecycle.LifecycleRegistry;
import com.android.settingslib.devicestate.AndroidSecureSettings;
import com.android.settingslib.devicestate.DeviceStateAutoRotateSettingManager;
import com.android.settingslib.devicestate.DeviceStateAutoRotateSettingManagerImpl;
import com.android.settingslib.devicestate.DeviceStateAutoRotateSettingManagerImpl$$ExternalSyntheticLambda0;
import com.android.settingslib.devicestate.PostureDeviceStateConverter;
import com.android.settingslib.devicestate.PostureDeviceStateConverter$$ExternalSyntheticLambda0;
import com.android.settingslib.devicestate.PostureDeviceStateConverter$$ExternalSyntheticLambda1;
import com.android.settingslib.devicestate.PostureDeviceStateConverter$$ExternalSyntheticLambda2;
import com.android.settingslib.devicestate.SecureSettings;
import com.android.settingslib.devicestate.SettableDeviceState;
import com.android.settingslib.internal.resource.InternalResourceLoadImpl;
import com.android.settingslib.notification.modes.ZenIconLoader;
import com.android.settingslib.wifi.WifiTracker;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogBufferFactory;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.connectivity.AccessPointControllerImpl;
import com.android.systemui.statusbar.connectivity.AccessPointControllerImpl$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.connectivity.NetworkController;
import com.android.systemui.statusbar.connectivity.WifiPickerTrackerFactory;
import com.android.systemui.statusbar.phone.ConfigurationControllerImpl;
import com.android.systemui.statusbar.policy.BatteryControllerLogger;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.DataSaverController;
import com.google.gson.stream.JsonReader$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface StatusBarPolicyModule {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String DEVICE_STATE_ROTATION_LOCK_DEFAULTS = "DEVICE_STATE_ROTATION_LOCK_DEFAULTS";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String DEVICE_STATE_ROTATION_LOCK_DEFAULTS = "DEVICE_STATE_ROTATION_LOCK_DEFAULTS";

        public final AccessPointControllerImpl provideAccessPointControllerImpl(Context context, UserManager userManager, UserTracker userTracker, Executor executor, WifiPickerTrackerFactory wifiPickerTrackerFactory) {
            AccessPointControllerImpl accessPointControllerImpl = new AccessPointControllerImpl();
            accessPointControllerImpl.mCallbacks = new ArrayList();
            accessPointControllerImpl.mLifecycle = new LifecycleRegistry(accessPointControllerImpl);
            accessPointControllerImpl.mHandler = new Handler(Looper.getMainLooper());
            accessPointControllerImpl.mAPs = null;
            accessPointControllerImpl.mConnectListener = new AccessPointControllerImpl.AnonymousClass1();
            AccessPointControllerImpl.AnonymousClass2 anonymousClass2 = new AccessPointControllerImpl.AnonymousClass2();
            anonymousClass2.this$0 = accessPointControllerImpl;
            VarHandle.storeStoreFence();
            accessPointControllerImpl.mWifiListener = anonymousClass2;
            accessPointControllerImpl.mConnectCallback = new AccessPointControllerImpl.AnonymousClass3();
            accessPointControllerImpl.mContext = context;
            accessPointControllerImpl.mUserManager = userManager;
            accessPointControllerImpl.mUserTracker = userTracker;
            accessPointControllerImpl.mCurrentUser = userTracker.getUserId();
            accessPointControllerImpl.mMainExecutor = executor;
            accessPointControllerImpl.mWifiPickerTrackerFactory = wifiPickerTrackerFactory;
            AccessPointControllerImpl$$ExternalSyntheticLambda0 accessPointControllerImpl$$ExternalSyntheticLambda0 = new AccessPointControllerImpl$$ExternalSyntheticLambda0(0);
            accessPointControllerImpl$$ExternalSyntheticLambda0.f$0 = accessPointControllerImpl;
            VarHandle.storeStoreFence();
            executor.execute(accessPointControllerImpl$$ExternalSyntheticLambda0);
            Context context2 = wifiPickerTrackerFactory.getContext();
            WifiManager wifiManager = (WifiManager) context2.getSystemService(WifiManager.class);
            ConnectivityManager connectivityManager = (ConnectivityManager) context2.getSystemService(ConnectivityManager.class);
            NetworkScoreManager networkScoreManager = (NetworkScoreManager) context2.getSystemService(NetworkScoreManager.class);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
            intentFilter.addAction("android.net.wifi.SCAN_RESULTS");
            intentFilter.addAction("android.net.wifi.NETWORK_IDS_CHANGED");
            intentFilter.addAction("android.net.wifi.supplicant.STATE_CHANGE");
            intentFilter.addAction("android.net.wifi.CONFIGURED_NETWORKS_CHANGE");
            intentFilter.addAction("android.net.wifi.LINK_CONFIGURATION_CHANGED");
            intentFilter.addAction("android.net.wifi.STATE_CHANGE");
            intentFilter.addAction("android.net.wifi.RSSI_CHANGED");
            accessPointControllerImpl.mWifiTracker = new WifiTracker(context2, anonymousClass2, wifiManager, connectivityManager, networkScoreManager, intentFilter);
            VarHandle.storeStoreFence();
            if (accessPointControllerImpl.mWifiPickerTracker == null) {
                accessPointControllerImpl.mWifiPickerTracker = wifiPickerTrackerFactory.create(context, accessPointControllerImpl.getLifecycle(), accessPointControllerImpl, "AccessPointController");
            }
            return accessPointControllerImpl;
        }

        public final SecureSettings provideAndroidSecureSettings(Context context) {
            ContentResolver contentResolver = context.getContentResolver();
            AndroidSecureSettings androidSecureSettings = new AndroidSecureSettings();
            androidSecureSettings.mContentResolver = contentResolver;
            VarHandle.storeStoreFence();
            return androidSecureSettings;
        }

        public final DeviceStateAutoRotateSettingManager provideAutoRotateSettingsManager(Context context, Executor executor, SecureSettings secureSettings, Handler handler, PostureDeviceStateConverter postureDeviceStateConverter) throws Resources.NotFoundException, NumberFormatException {
            DeviceStateAutoRotateSettingManagerImpl deviceStateAutoRotateSettingManagerImpl = new DeviceStateAutoRotateSettingManagerImpl();
            deviceStateAutoRotateSettingManagerImpl.mSettingListeners = new ArrayList();
            deviceStateAutoRotateSettingManagerImpl.mFallbackPostureMap = new SparseIntArray();
            deviceStateAutoRotateSettingManagerImpl.mDefaultDeviceStateAutoRotateSetting = new SparseIntArray();
            deviceStateAutoRotateSettingManagerImpl.mSettableDeviceState = new ArrayList();
            deviceStateAutoRotateSettingManagerImpl.mSecureSettings = secureSettings;
            deviceStateAutoRotateSettingManagerImpl.mMainHandler = handler;
            deviceStateAutoRotateSettingManagerImpl.mPostureDeviceStateConverter = postureDeviceStateConverter;
            Resources resources = context.getResources();
            ConcurrentHashMap concurrentHashMap = InternalResourceLoadImpl.sResourceCacheMap;
            for (String str : resources.getStringArray(InternalResourceLoadImpl.getInternalId(context.getResources(), "array", "config_perDeviceStateRotationLockDefaults"))) {
                String[] strArrSplit = str.split(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
                if (strArrSplit.length < 2 || strArrSplit.length > 3) {
                    Path$$ExternalSyntheticBUOutline0.m$1("Invalid number of values in entry: ".concat(str));
                    return null;
                }
                try {
                    int i = Integer.parseInt(strArrSplit[0]);
                    int i2 = Integer.parseInt(strArrSplit[1]);
                    Integer numValueOf = strArrSplit.length == 3 ? Integer.valueOf(Integer.parseInt(strArrSplit[2])) : null;
                    new DeviceStateAutoRotateSettingManagerImpl.PostureEntry(i, i2, numValueOf);
                    Set set = (Set) deviceStateAutoRotateSettingManagerImpl.mPostureDeviceStateConverter.mPostures.get(Integer.valueOf(i));
                    Integer num = (set == null || set.isEmpty()) ? null : (Integer) set.stream().findFirst().orElse(null);
                    if (!DeviceStateAutoRotateSettingManagerImpl.isValidDeviceStateAutoRotateSettingKey(i) || (i2 != 0 && i2 != 1 && i2 != 2)) {
                        Path$$ExternalSyntheticBUOutline0.m$1(MutableVectorKt$$ExternalSyntheticOutline0.m("Corrupted auto-rotate config. One or more values among devicePosture=", i, i2, " autoRotateValue=", " are invalid"));
                        return null;
                    }
                    if (num == null) {
                        Path$$ExternalSyntheticBUOutline0.m$1(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "No matching device state for posture: "));
                        return null;
                    }
                    deviceStateAutoRotateSettingManagerImpl.mSettableDeviceState.add(new SettableDeviceState(num.intValue(), i2 != 0));
                    if (i2 != 0 || numValueOf == null) {
                        if (i2 == 0) {
                            Path$$ExternalSyntheticBUOutline0.m$1(ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Auto rotate setting is IGNORED for posture=", ", but no fallback-posture defined"));
                            return null;
                        }
                    } else {
                        if (!DeviceStateAutoRotateSettingManagerImpl.isValidDeviceStateAutoRotateSettingKey(numValueOf.intValue())) {
                            throw new IllegalStateException("Corrupted auto-rotate config. Invalid fallbackPosture=" + numValueOf + "for devicePosture=" + i);
                        }
                        deviceStateAutoRotateSettingManagerImpl.mFallbackPostureMap.put(i, numValueOf.intValue());
                    }
                    deviceStateAutoRotateSettingManagerImpl.mDefaultDeviceStateAutoRotateSetting.put(i, i2);
                } catch (NumberFormatException e) {
                    JsonReader$$ExternalSyntheticBUOutline0.m(ActivityResultRegistry$$ExternalSyntheticOutline0.m("Invalid number format in '", str, "'"), e.getMessage());
                    return null;
                }
            }
            DeviceStateAutoRotateSettingManagerImpl.AnonymousClass1 anonymousClass1 = new ContentObserver(deviceStateAutoRotateSettingManagerImpl.mMainHandler) { // from class: com.android.settingslib.devicestate.DeviceStateAutoRotateSettingManagerImpl.1
                public AnonymousClass1(Handler handler2) {
                    super(handler2);
                }

                @Override // android.database.ContentObserver
                public final void onChange(boolean z) {
                    Iterator it = DeviceStateAutoRotateSettingManagerImpl.this.mSettingListeners.iterator();
                    if (it.hasNext()) {
                        throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
                    }
                }
            };
            DeviceStateAutoRotateSettingManagerImpl$$ExternalSyntheticLambda0 deviceStateAutoRotateSettingManagerImpl$$ExternalSyntheticLambda0 = new DeviceStateAutoRotateSettingManagerImpl$$ExternalSyntheticLambda0();
            deviceStateAutoRotateSettingManagerImpl$$ExternalSyntheticLambda0.f$0 = deviceStateAutoRotateSettingManagerImpl;
            deviceStateAutoRotateSettingManagerImpl$$ExternalSyntheticLambda0.f$1 = anonymousClass1;
            VarHandle.storeStoreFence();
            executor.execute(deviceStateAutoRotateSettingManagerImpl$$ExternalSyntheticLambda0);
            VarHandle.storeStoreFence();
            return deviceStateAutoRotateSettingManagerImpl;
        }

        public final LogBuffer provideBatteryControllerLog(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, BatteryControllerLogger.TAG, 150, false, null, 28);
        }

        public final LogBuffer provideCastControllerLog(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "CastControllerLog", 50, false, null, 28);
        }

        public final DataSaverController provideDataSaverController(NetworkController networkController) {
            return networkController.getDataSaverController();
        }

        public final ConfigurationController provideGlobalConfigurationController(Context context, ConfigurationControllerImpl.Factory factory) {
            return factory.create(context);
        }

        public final PostureDeviceStateConverter providePosturesHelper(Context context, DeviceStateManager deviceStateManager) throws Resources.NotFoundException {
            PostureDeviceStateConverter postureDeviceStateConverter = new PostureDeviceStateConverter();
            if (deviceStateManager != null) {
                Stream stream = deviceStateManager.getSupportedDeviceStates().stream();
                PostureDeviceStateConverter$$ExternalSyntheticLambda0 postureDeviceStateConverter$$ExternalSyntheticLambda0 = new PostureDeviceStateConverter$$ExternalSyntheticLambda0();
                postureDeviceStateConverter$$ExternalSyntheticLambda0.f$0 = postureDeviceStateConverter;
                VarHandle.storeStoreFence();
                Stream streamFilter = stream.filter(postureDeviceStateConverter$$ExternalSyntheticLambda0);
                PostureDeviceStateConverter$$ExternalSyntheticLambda1 postureDeviceStateConverter$$ExternalSyntheticLambda1 = new PostureDeviceStateConverter$$ExternalSyntheticLambda1();
                postureDeviceStateConverter$$ExternalSyntheticLambda1.f$0 = postureDeviceStateConverter;
                VarHandle.storeStoreFence();
                postureDeviceStateConverter.mPostures = (Map) streamFilter.collect(Collectors.groupingBy(postureDeviceStateConverter$$ExternalSyntheticLambda1, Collectors.mapping(new PostureDeviceStateConverter$$ExternalSyntheticLambda2(), Collectors.toSet())));
            } else {
                postureDeviceStateConverter.mPostures = new HashMap();
                int[] intArray = context.getResources().getIntArray(InternalResourceLoadImpl.getIdentifier(context, "com.android.internal.R.array.config_foldedDeviceStates", "array"));
                HashSet hashSet = new HashSet();
                for (int i : intArray) {
                    hashSet.add(Integer.valueOf(i));
                }
                int[] intArray2 = context.getResources().getIntArray(InternalResourceLoadImpl.getIdentifier(context, "com.android.internal.R.array.config_foldedDeviceStates", "array"));
                HashSet hashSet2 = new HashSet();
                for (int i2 : intArray2) {
                    hashSet2.add(Integer.valueOf(i2));
                }
                int[] intArray3 = context.getResources().getIntArray(InternalResourceLoadImpl.getIdentifier(context, "com.android.internal.R.array.config_openDeviceStates", "array"));
                HashSet hashSet3 = new HashSet();
                for (int i3 : intArray3) {
                    hashSet3.add(Integer.valueOf(i3));
                }
                int[] intArray4 = context.getResources().getIntArray(InternalResourceLoadImpl.getIdentifier(context, "com.android.internal.R.array.config_rearDisplayDeviceStates", "array"));
                HashSet hashSet4 = new HashSet();
                for (int i4 : intArray4) {
                    hashSet4.add(Integer.valueOf(i4));
                }
                postureDeviceStateConverter.mPostures.put(0, hashSet);
                postureDeviceStateConverter.mPostures.put(1, hashSet2);
                postureDeviceStateConverter.mPostures.put(2, hashSet3);
                postureDeviceStateConverter.mPostures.put(3, hashSet4);
            }
            VarHandle.storeStoreFence();
            return postureDeviceStateConverter;
        }

        public final ZenIconLoader provideZenIconLoader(ExecutorService executorService) {
            return new ZenIconLoader(executorService);
        }

        public final String[] providesDeviceStateRotationLockDefaults(Resources resources) {
            return resources.getStringArray(R.array.config_sfps_enroll_stage_thresholds);
        }
    }

    static AccessPointControllerImpl provideAccessPointControllerImpl(Context context, UserManager userManager, UserTracker userTracker, Executor executor, WifiPickerTrackerFactory wifiPickerTrackerFactory) {
        return Companion.provideAccessPointControllerImpl(context, userManager, userTracker, executor, wifiPickerTrackerFactory);
    }

    static SecureSettings provideAndroidSecureSettings(Context context) {
        return Companion.provideAndroidSecureSettings(context);
    }

    static DeviceStateAutoRotateSettingManager provideAutoRotateSettingsManager(Context context, Executor executor, SecureSettings secureSettings, Handler handler, PostureDeviceStateConverter postureDeviceStateConverter) {
        return Companion.provideAutoRotateSettingsManager(context, executor, secureSettings, handler, postureDeviceStateConverter);
    }

    static LogBuffer provideBatteryControllerLog(LogBufferFactory logBufferFactory) {
        return Companion.provideBatteryControllerLog(logBufferFactory);
    }

    static LogBuffer provideCastControllerLog(LogBufferFactory logBufferFactory) {
        return Companion.provideCastControllerLog(logBufferFactory);
    }

    static DataSaverController provideDataSaverController(NetworkController networkController) {
        return Companion.provideDataSaverController(networkController);
    }

    static ConfigurationController provideGlobalConfigurationController(Context context, ConfigurationControllerImpl.Factory factory) {
        return Companion.provideGlobalConfigurationController(context, factory);
    }

    static PostureDeviceStateConverter providePosturesHelper(Context context, DeviceStateManager deviceStateManager) {
        return Companion.providePosturesHelper(context, deviceStateManager);
    }

    static ZenIconLoader provideZenIconLoader(ExecutorService executorService) {
        return Companion.provideZenIconLoader(executorService);
    }

    static String[] providesDeviceStateRotationLockDefaults(Resources resources) {
        return Companion.providesDeviceStateRotationLockDefaults(resources);
    }
}
