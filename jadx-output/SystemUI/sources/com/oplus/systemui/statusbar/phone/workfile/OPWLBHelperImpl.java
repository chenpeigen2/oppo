package com.oplus.systemui.statusbar.phone.workfile;

import android.app.ActivityManager;
import android.app.INotificationManager;
import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.UserInfo;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import android.os.ServiceManager;
import android.os.UserManager;
import android.provider.Settings;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.shared.system.TaskStackChangeListener;
import com.android.systemui.shared.system.TaskStackChangeListeners;
import com.android.systemui.statusbar.phone.worklife.OPWLBHelper;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.anim.OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.statusbar.phone.OplusPhoneStatusBarPolicyExImpl;
import com.oplus.systemui.statusbar.phone.workfile.OPWLBHelperImpl;
import com.oplusos.systemui.common.concurrency.OplusThreadFactoryImpl;
import com.oplusos.systemui.common.feature.StatusBarFeatureOption;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OPWLBHelperImpl extends OPWLBHelper {
    public static final String ACCEPT = "1";
    public static final String ACTION_REFRESH_MUTED_APPS = "com.oneplus.wlb.intent.ACTION_REFRESH_MUTED_APPS";
    private static final String ACTION_REFRESH_NOTIFICATIONS = "com.oneplus.wlb.intent.ACTION_RELOAD_NOTIFICATION";
    private static final String ACTION_WLB_FEATURE_DISABLE = "com.oneplus.intent.action_DISABLE_WLB_FEATURE";
    public static final Uri APPLICATIONS_CONTENT_URI;
    private static final String APP_STARTED_TIMESTAMP = "app_started_timestamp";
    private static final String AUTHORITY = "com.oplus.opwlb.DB.WLBContentProvider";
    private static final String COLUMN_DEACTIVATED_FOR = "active_for";
    private static final String COLUMN_PACKAGE_NAME = "package_name";
    public static final Companion Companion = new Companion();
    public static final String DISTRACTING_APP_NOTIFICATION = "distracting_life_on";
    private static final String EXTRA_ENABLE = "enable";
    private static final String EXTRA_FIRST_BOOT_TIME = "first_boot_time";
    private static final String EXTRA_IS_CONNECTED = "is_connected";
    private static final String EXTRA_PACKAGE_NAME = "package_name";
    public static final String FEATURE_WLB = "oplus.software.wlb";
    public static final String FRICTION_POPUP_ADD_TO_MODE = "friction_popup_add_to_mode";
    public static final String FRICTION_POPUP_GO_BACK = "friction_popup_go_back";
    public static final String FRICTION_POPUP_OPEN_ANYWAY = "friction_popup_open_anyway";
    public static final String FRICTION_POPUP_WLB = "friction_popup_wlb";
    public static final String FRICTION_POPUP_WLB_EV_001 = "friction_popup_wlb_ev_001";
    public static final String SETTINGS_FEATURE_DISABLE = "worklife_feature_enable";
    public static final String SETTINGS_GETAPPS = "get_recent_app_list";
    public static final String SETTINGS_MODE_ACTIVATED = "oplus_wlb_activated_mode";
    public static final String SETTINGS_MODE_ON_OFF = "oneplus_wlb_mode";
    public static final String SETTINGS_MODE_SETUP_DONE = "oneplus_wlb_setup_done";
    public static final String SETTINGS_WLB_TILE_ADDED = "sysui_wlb_tile_added";
    private static final String TABLE_APPLICATIONS = "wlb_application";
    private static final String TABLE_HIDDEN_NOTIFICATIONS = "hidden_notification";
    private static final String TAG = "OPSystemUIWLBHelper";
    public static final String WLB_APPID = "105904";
    public static final String WLB_PACKAGE_NAME = "com.oneplus.opwlb";
    private static Handler sBackHandler;
    private static OPWLBHelper sOpwlbHelper;
    private final Context context;
    public boolean isAdded;
    private final ContentObserver mAppTableObserver;
    private final BroadcastReceiver mBroadcastReceiver;
    private FrameLayout mContainer;
    private ContentObserver mDeviceProvisionedObserver;
    private final ContentObserver mGetRecentApps;
    private String mLastPackageName;
    public boolean mLastWifiConnected;
    private NotificationMediaManager mNotificationMediaManager;
    private HashMap<String, Integer> mPackageMutedMap;
    private final ContentObserver mSettingsObserver;
    private OPWLBHelper.IStatusBarIconChange mStatusBarIconChangeListener;
    private final ContentObserver mStatusBarIconChangeObserver;
    private final BroadcastReceiver mStatusBarIconChangeReceiver;
    private final TaskStackChangeListener mTaskListener;
    private IWLBModeChangeListener mWLBModeChangeListener;
    private WindowManager mWindowManager;
    private View testView;
    private final Set<String> mMediaNotificationKeys = new HashSet();
    private HashSet<Integer> mBlockedNotifications = new HashSet<>();
    private final Handler mHandler = new Handler(Looper.getMainLooper());
    private INotificationManager mINotificationManager = INotificationManager.Stub.asInterface(ServiceManager.getService("notification"));
    public int currentMode = getIntSystemSettings(SETTINGS_MODE_ACTIVATED, 0);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final OPWLBHelper getInstance(Context context) {
            if (OPWLBHelperImpl.sOpwlbHelper == null) {
                OPWLBHelperImpl.sOpwlbHelper = new OPWLBHelperImpl(context);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                    Log.d("SystemUi--Common", "Wlb cursor-->refreshMutedStarted object creation");
                }
            }
            return OPWLBHelperImpl.sOpwlbHelper;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public interface IWLBModeChangeListener {
    }

    static {
        Uri uri = Uri.parse("content://com.oplus.opwlb.DB.WLBContentProvider");
        APPLICATIONS_CONTENT_URI = Uri.withAppendedPath(uri, TABLE_APPLICATIONS);
        Uri.withAppendedPath(uri, TABLE_HIDDEN_NOTIFICATIONS);
    }

    public OPWLBHelperImpl(Context context) {
        this.context = context;
        final int i = 0;
        StatusBarFeatureOption.INSTANCE.getClass();
        if (StatusBarFeatureOption.sWlbFeatureSupport) {
            LogUtil.i$default(LogUtil.TAG_COMMON, TAG, "refreshMutedStarted ", null, 8);
            Companion.getClass();
            if (sBackHandler == null) {
                HandlerThread handlerThreadBuildNewThread = OplusThreadFactoryImpl.INSTANCE.buildNewThread("wlbbackhandler");
                sBackHandler = new Handler(handlerThreadBuildNewThread.getLooper());
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                    Log.d("SystemUi--Common", "Wlb cursor-->".concat("refreshMutedStarted object creation looper created" + handlerThreadBuildNewThread.getLooper()));
                }
            }
            refreshMutedPackages();
            try {
                ContentResolver contentResolver = context.getContentResolver();
                Uri uri = APPLICATIONS_CONTENT_URI;
                contentResolver.registerContentObserver(uri, false, this.mAppTableObserver);
                context.getContentResolver().registerContentObserver(Settings.System.getUriFor(SETTINGS_GETAPPS), false, this.mGetRecentApps);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                    Log.d("SystemUi--Common", "OPSystemUIWLBHelper-->".concat("registered observer for:" + uri));
                }
            } catch (Exception e) {
                LogUtil.e$default(LogUtil.TAG_COMMON, TAG, FileProvider$$ExternalSyntheticOutline0.m("e: ", e.getMessage()), null, 8);
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                Log.d("SystemUi--Common", "OPSystemUIWLBHelper-->refreshMutedStarted BackHandled End");
            }
        }
        StatusBarFeatureOption.INSTANCE.getClass();
        if (!StatusBarFeatureOption.sWlbFeatureSupport) {
            LogUtil.i$default(LogUtil.TAG_COMMON, TAG, "WLB feature not supported", null, 8);
        }
        final Handler handler = new Handler();
        final int i2 = 4;
        this.mStatusBarIconChangeObserver = new ContentObserver(this, handler) { // from class: com.oplus.systemui.statusbar.phone.workfile.OPWLBHelperImpl$mGetRecentApps$1
            public final /* synthetic */ OPWLBHelperImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z) {
                switch (i2) {
                    case 0:
                        Handler handler2 = this.this$0.mHandler;
                        OPWLBHelperImpl oPWLBHelperImpl = this.this$0;
                        OPWLBHelperImpl$refreshMutedPackages$2$2 oPWLBHelperImpl$refreshMutedPackages$2$2 = new OPWLBHelperImpl$refreshMutedPackages$2$2(1);
                        oPWLBHelperImpl$refreshMutedPackages$2$2.this$0 = oPWLBHelperImpl;
                        VarHandle.storeStoreFence();
                        handler2.post(oPWLBHelperImpl$refreshMutedPackages$2$2);
                        break;
                    case 1:
                    default:
                        super.onChange(z);
                        break;
                    case 2:
                        super.onChange(z);
                        boolean zAccess$isDeviceProvisionedInSettingsDb = OPWLBHelperImpl.access$isDeviceProvisionedInSettingsDb(this.this$0);
                        if (zAccess$isDeviceProvisionedInSettingsDb) {
                            OPWLBHelperImpl.access$persistAppStartMillis(this.this$0);
                        }
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                            OplusLockIconView$$ExternalSyntheticOutline0.m("DeviceProvisionedObserver onChange isProvisioned ", "OPSystemUIWLBHelper-->", "SystemUi--Common", zAccess$isDeviceProvisionedInSettingsDb);
                            break;
                        }
                        break;
                    case 3:
                        this.this$0.getCurrentMode();
                        OPWLBHelperImpl oPWLBHelperImpl2 = this.this$0;
                        oPWLBHelperImpl2.currentMode = oPWLBHelperImpl2.getIntSystemSettings(OPWLBHelperImpl.SETTINGS_MODE_ACTIVATED, 0);
                        this.this$0.getCurrentMode();
                        OPWLBHelperImpl oPWLBHelperImpl3 = this.this$0;
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                            KeyguardService$$ExternalSyntheticOutline0.m(oPWLBHelperImpl3.getCurrentMode(), "Current Mode changed to : ", "OPSystemUIWLBHelper-->", "SystemUi--Common");
                            break;
                        }
                        break;
                    case 4:
                        int intSystemSettings = this.this$0.getIntSystemSettings(OPWLBHelperImpl.SETTINGS_MODE_ON_OFF, 0);
                        if (this.this$0.mStatusBarIconChangeListener != null) {
                            Handler handler3 = this.this$0.mHandler;
                            OPWLBHelperImpl oPWLBHelperImpl4 = this.this$0;
                            OPWLBHelperImpl$mStatusBarIconChangeObserver$1$onChange$1 oPWLBHelperImpl$mStatusBarIconChangeObserver$1$onChange$1 = new OPWLBHelperImpl$mStatusBarIconChangeObserver$1$onChange$1();
                            oPWLBHelperImpl$mStatusBarIconChangeObserver$1$onChange$1.$wlbEnabled = intSystemSettings;
                            oPWLBHelperImpl$mStatusBarIconChangeObserver$1$onChange$1.this$0 = oPWLBHelperImpl4;
                            VarHandle.storeStoreFence();
                            handler3.post(oPWLBHelperImpl$mStatusBarIconChangeObserver$1$onChange$1);
                        }
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                            MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0.m(intSystemSettings, "wlb enabled changed to : ", " ", "OPSystemUIWLBHelper-->", "SystemUi--Common");
                            break;
                        }
                        break;
                }
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z, Uri uri2) {
                switch (i2) {
                    case 1:
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                            Log.d("SystemUi--Common", "OPSystemUIWLBHelper-->".concat("onContent changed:" + uri2));
                        }
                        OPWLBHelperImpl oPWLBHelperImpl = this.this$0;
                        OPWLBHelperImpl.Companion companion = OPWLBHelperImpl.Companion;
                        oPWLBHelperImpl.refreshMutedPackages();
                        break;
                    default:
                        super.onChange(z, uri2);
                        break;
                }
            }
        };
        final int i3 = 1;
        this.mStatusBarIconChangeReceiver = new BroadcastReceiver(this) { // from class: com.oplus.systemui.statusbar.phone.workfile.OPWLBHelperImpl$mBroadcastReceiver$1
            public final /* synthetic */ OPWLBHelperImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                switch (i3) {
                    case 0:
                        String action = intent.getAction();
                        if (!OPWLBHelperImpl.ACTION_REFRESH_MUTED_APPS.equals(action)) {
                            if (!"com.oneplus.wlb.intent.ACTION_RELOAD_NOTIFICATION".equals(action)) {
                                if ("com.oneplus.intent.action_DISABLE_WLB_FEATURE".equals(action)) {
                                    int intExtra = intent.getIntExtra("enable", 0);
                                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                                        KeyguardService$$ExternalSyntheticOutline0.m(intExtra, "FeatureEnable : ", "OPSystemUIWLBHelper-->", "SystemUi--Common");
                                    }
                                    this.this$0.getIntSystemSettings(OPWLBHelperImpl.SETTINGS_FEATURE_DISABLE, intExtra);
                                    break;
                                }
                            } else {
                                OPWLBHelperImpl oPWLBHelperImpl = this.this$0;
                                OPWLBHelperImpl.Companion companion = OPWLBHelperImpl.Companion;
                                oPWLBHelperImpl.refreshMutedPackages();
                                break;
                            }
                        } else {
                            OPWLBHelperImpl oPWLBHelperImpl2 = this.this$0;
                            OPWLBHelperImpl.Companion companion2 = OPWLBHelperImpl.Companion;
                            oPWLBHelperImpl2.refreshMutedPackages();
                            break;
                        }
                        break;
                    default:
                        if ("android.intent.action.USER_SWITCHED".equals(intent.getAction())) {
                            UserInfo userInfo = ((UserManager) context2.getSystemService("user")).getUserInfo(intent.getIntExtra("android.intent.extra.user_handle", -1));
                            int intSystemSettings = this.this$0.getIntSystemSettings(OPWLBHelperImpl.SETTINGS_MODE_ON_OFF, 0);
                            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                                Log.d("SystemUi--Common", KeyguardVFXController$$ExternalSyntheticOutline0.m("onReceive: isAdmin user ", intSystemSettings, " wlb enabled:", "OPSystemUIWLBHelper-->", userInfo.isAdmin()));
                            }
                            if (this.this$0.mStatusBarIconChangeListener != null) {
                                if (!userInfo.isAdmin() || intSystemSettings != 1) {
                                    OPWLBHelper.IStatusBarIconChange iStatusBarIconChange = this.this$0.mStatusBarIconChangeListener;
                                    if (iStatusBarIconChange != null) {
                                        ((OplusPhoneStatusBarPolicyExImpl) iStatusBarIconChange).onHideWLBStatusBarIcon();
                                        break;
                                    }
                                } else {
                                    OPWLBHelper.IStatusBarIconChange iStatusBarIconChange2 = this.this$0.mStatusBarIconChangeListener;
                                    if (iStatusBarIconChange2 != null) {
                                        ((OplusPhoneStatusBarPolicyExImpl) iStatusBarIconChange2).onShowWLBStatusBarIcon();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        };
        final Handler handler2 = new Handler();
        final int i4 = 3;
        this.mSettingsObserver = new ContentObserver(this, handler2) { // from class: com.oplus.systemui.statusbar.phone.workfile.OPWLBHelperImpl$mGetRecentApps$1
            public final /* synthetic */ OPWLBHelperImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z) {
                switch (i4) {
                    case 0:
                        Handler handler22 = this.this$0.mHandler;
                        OPWLBHelperImpl oPWLBHelperImpl = this.this$0;
                        OPWLBHelperImpl$refreshMutedPackages$2$2 oPWLBHelperImpl$refreshMutedPackages$2$2 = new OPWLBHelperImpl$refreshMutedPackages$2$2(1);
                        oPWLBHelperImpl$refreshMutedPackages$2$2.this$0 = oPWLBHelperImpl;
                        VarHandle.storeStoreFence();
                        handler22.post(oPWLBHelperImpl$refreshMutedPackages$2$2);
                        break;
                    case 1:
                    default:
                        super.onChange(z);
                        break;
                    case 2:
                        super.onChange(z);
                        boolean zAccess$isDeviceProvisionedInSettingsDb = OPWLBHelperImpl.access$isDeviceProvisionedInSettingsDb(this.this$0);
                        if (zAccess$isDeviceProvisionedInSettingsDb) {
                            OPWLBHelperImpl.access$persistAppStartMillis(this.this$0);
                        }
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                            OplusLockIconView$$ExternalSyntheticOutline0.m("DeviceProvisionedObserver onChange isProvisioned ", "OPSystemUIWLBHelper-->", "SystemUi--Common", zAccess$isDeviceProvisionedInSettingsDb);
                            break;
                        }
                        break;
                    case 3:
                        this.this$0.getCurrentMode();
                        OPWLBHelperImpl oPWLBHelperImpl2 = this.this$0;
                        oPWLBHelperImpl2.currentMode = oPWLBHelperImpl2.getIntSystemSettings(OPWLBHelperImpl.SETTINGS_MODE_ACTIVATED, 0);
                        this.this$0.getCurrentMode();
                        OPWLBHelperImpl oPWLBHelperImpl3 = this.this$0;
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                            KeyguardService$$ExternalSyntheticOutline0.m(oPWLBHelperImpl3.getCurrentMode(), "Current Mode changed to : ", "OPSystemUIWLBHelper-->", "SystemUi--Common");
                            break;
                        }
                        break;
                    case 4:
                        int intSystemSettings = this.this$0.getIntSystemSettings(OPWLBHelperImpl.SETTINGS_MODE_ON_OFF, 0);
                        if (this.this$0.mStatusBarIconChangeListener != null) {
                            Handler handler3 = this.this$0.mHandler;
                            OPWLBHelperImpl oPWLBHelperImpl4 = this.this$0;
                            OPWLBHelperImpl$mStatusBarIconChangeObserver$1$onChange$1 oPWLBHelperImpl$mStatusBarIconChangeObserver$1$onChange$1 = new OPWLBHelperImpl$mStatusBarIconChangeObserver$1$onChange$1();
                            oPWLBHelperImpl$mStatusBarIconChangeObserver$1$onChange$1.$wlbEnabled = intSystemSettings;
                            oPWLBHelperImpl$mStatusBarIconChangeObserver$1$onChange$1.this$0 = oPWLBHelperImpl4;
                            VarHandle.storeStoreFence();
                            handler3.post(oPWLBHelperImpl$mStatusBarIconChangeObserver$1$onChange$1);
                        }
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                            MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0.m(intSystemSettings, "wlb enabled changed to : ", " ", "OPSystemUIWLBHelper-->", "SystemUi--Common");
                            break;
                        }
                        break;
                }
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z, Uri uri2) {
                switch (i4) {
                    case 1:
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                            Log.d("SystemUi--Common", "OPSystemUIWLBHelper-->".concat("onContent changed:" + uri2));
                        }
                        OPWLBHelperImpl oPWLBHelperImpl = this.this$0;
                        OPWLBHelperImpl.Companion companion = OPWLBHelperImpl.Companion;
                        oPWLBHelperImpl.refreshMutedPackages();
                        break;
                    default:
                        super.onChange(z, uri2);
                        break;
                }
            }
        };
        this.mBroadcastReceiver = new BroadcastReceiver(this) { // from class: com.oplus.systemui.statusbar.phone.workfile.OPWLBHelperImpl$mBroadcastReceiver$1
            public final /* synthetic */ OPWLBHelperImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                switch (i) {
                    case 0:
                        String action = intent.getAction();
                        if (!OPWLBHelperImpl.ACTION_REFRESH_MUTED_APPS.equals(action)) {
                            if (!"com.oneplus.wlb.intent.ACTION_RELOAD_NOTIFICATION".equals(action)) {
                                if ("com.oneplus.intent.action_DISABLE_WLB_FEATURE".equals(action)) {
                                    int intExtra = intent.getIntExtra("enable", 0);
                                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                                        KeyguardService$$ExternalSyntheticOutline0.m(intExtra, "FeatureEnable : ", "OPSystemUIWLBHelper-->", "SystemUi--Common");
                                    }
                                    this.this$0.getIntSystemSettings(OPWLBHelperImpl.SETTINGS_FEATURE_DISABLE, intExtra);
                                    break;
                                }
                            } else {
                                OPWLBHelperImpl oPWLBHelperImpl = this.this$0;
                                OPWLBHelperImpl.Companion companion = OPWLBHelperImpl.Companion;
                                oPWLBHelperImpl.refreshMutedPackages();
                                break;
                            }
                        } else {
                            OPWLBHelperImpl oPWLBHelperImpl2 = this.this$0;
                            OPWLBHelperImpl.Companion companion2 = OPWLBHelperImpl.Companion;
                            oPWLBHelperImpl2.refreshMutedPackages();
                            break;
                        }
                        break;
                    default:
                        if ("android.intent.action.USER_SWITCHED".equals(intent.getAction())) {
                            UserInfo userInfo = ((UserManager) context2.getSystemService("user")).getUserInfo(intent.getIntExtra("android.intent.extra.user_handle", -1));
                            int intSystemSettings = this.this$0.getIntSystemSettings(OPWLBHelperImpl.SETTINGS_MODE_ON_OFF, 0);
                            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                                Log.d("SystemUi--Common", KeyguardVFXController$$ExternalSyntheticOutline0.m("onReceive: isAdmin user ", intSystemSettings, " wlb enabled:", "OPSystemUIWLBHelper-->", userInfo.isAdmin()));
                            }
                            if (this.this$0.mStatusBarIconChangeListener != null) {
                                if (!userInfo.isAdmin() || intSystemSettings != 1) {
                                    OPWLBHelper.IStatusBarIconChange iStatusBarIconChange = this.this$0.mStatusBarIconChangeListener;
                                    if (iStatusBarIconChange != null) {
                                        ((OplusPhoneStatusBarPolicyExImpl) iStatusBarIconChange).onHideWLBStatusBarIcon();
                                        break;
                                    }
                                } else {
                                    OPWLBHelper.IStatusBarIconChange iStatusBarIconChange2 = this.this$0.mStatusBarIconChangeListener;
                                    if (iStatusBarIconChange2 != null) {
                                        ((OplusPhoneStatusBarPolicyExImpl) iStatusBarIconChange2).onShowWLBStatusBarIcon();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        };
        final Handler handler3 = new Handler();
        this.mAppTableObserver = new ContentObserver(this, handler3) { // from class: com.oplus.systemui.statusbar.phone.workfile.OPWLBHelperImpl$mGetRecentApps$1
            public final /* synthetic */ OPWLBHelperImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z) {
                switch (i3) {
                    case 0:
                        Handler handler22 = this.this$0.mHandler;
                        OPWLBHelperImpl oPWLBHelperImpl = this.this$0;
                        OPWLBHelperImpl$refreshMutedPackages$2$2 oPWLBHelperImpl$refreshMutedPackages$2$2 = new OPWLBHelperImpl$refreshMutedPackages$2$2(1);
                        oPWLBHelperImpl$refreshMutedPackages$2$2.this$0 = oPWLBHelperImpl;
                        VarHandle.storeStoreFence();
                        handler22.post(oPWLBHelperImpl$refreshMutedPackages$2$2);
                        break;
                    case 1:
                    default:
                        super.onChange(z);
                        break;
                    case 2:
                        super.onChange(z);
                        boolean zAccess$isDeviceProvisionedInSettingsDb = OPWLBHelperImpl.access$isDeviceProvisionedInSettingsDb(this.this$0);
                        if (zAccess$isDeviceProvisionedInSettingsDb) {
                            OPWLBHelperImpl.access$persistAppStartMillis(this.this$0);
                        }
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                            OplusLockIconView$$ExternalSyntheticOutline0.m("DeviceProvisionedObserver onChange isProvisioned ", "OPSystemUIWLBHelper-->", "SystemUi--Common", zAccess$isDeviceProvisionedInSettingsDb);
                            break;
                        }
                        break;
                    case 3:
                        this.this$0.getCurrentMode();
                        OPWLBHelperImpl oPWLBHelperImpl2 = this.this$0;
                        oPWLBHelperImpl2.currentMode = oPWLBHelperImpl2.getIntSystemSettings(OPWLBHelperImpl.SETTINGS_MODE_ACTIVATED, 0);
                        this.this$0.getCurrentMode();
                        OPWLBHelperImpl oPWLBHelperImpl3 = this.this$0;
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                            KeyguardService$$ExternalSyntheticOutline0.m(oPWLBHelperImpl3.getCurrentMode(), "Current Mode changed to : ", "OPSystemUIWLBHelper-->", "SystemUi--Common");
                            break;
                        }
                        break;
                    case 4:
                        int intSystemSettings = this.this$0.getIntSystemSettings(OPWLBHelperImpl.SETTINGS_MODE_ON_OFF, 0);
                        if (this.this$0.mStatusBarIconChangeListener != null) {
                            Handler handler32 = this.this$0.mHandler;
                            OPWLBHelperImpl oPWLBHelperImpl4 = this.this$0;
                            OPWLBHelperImpl$mStatusBarIconChangeObserver$1$onChange$1 oPWLBHelperImpl$mStatusBarIconChangeObserver$1$onChange$1 = new OPWLBHelperImpl$mStatusBarIconChangeObserver$1$onChange$1();
                            oPWLBHelperImpl$mStatusBarIconChangeObserver$1$onChange$1.$wlbEnabled = intSystemSettings;
                            oPWLBHelperImpl$mStatusBarIconChangeObserver$1$onChange$1.this$0 = oPWLBHelperImpl4;
                            VarHandle.storeStoreFence();
                            handler32.post(oPWLBHelperImpl$mStatusBarIconChangeObserver$1$onChange$1);
                        }
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                            MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0.m(intSystemSettings, "wlb enabled changed to : ", " ", "OPSystemUIWLBHelper-->", "SystemUi--Common");
                            break;
                        }
                        break;
                }
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z, Uri uri2) {
                switch (i3) {
                    case 1:
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                            Log.d("SystemUi--Common", "OPSystemUIWLBHelper-->".concat("onContent changed:" + uri2));
                        }
                        OPWLBHelperImpl oPWLBHelperImpl = this.this$0;
                        OPWLBHelperImpl.Companion companion = OPWLBHelperImpl.Companion;
                        oPWLBHelperImpl.refreshMutedPackages();
                        break;
                    default:
                        super.onChange(z, uri2);
                        break;
                }
            }
        };
        final Handler handler4 = this.mHandler;
        final int i5 = 2;
        this.mDeviceProvisionedObserver = new ContentObserver(this, handler4) { // from class: com.oplus.systemui.statusbar.phone.workfile.OPWLBHelperImpl$mGetRecentApps$1
            public final /* synthetic */ OPWLBHelperImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z) {
                switch (i5) {
                    case 0:
                        Handler handler22 = this.this$0.mHandler;
                        OPWLBHelperImpl oPWLBHelperImpl = this.this$0;
                        OPWLBHelperImpl$refreshMutedPackages$2$2 oPWLBHelperImpl$refreshMutedPackages$2$2 = new OPWLBHelperImpl$refreshMutedPackages$2$2(1);
                        oPWLBHelperImpl$refreshMutedPackages$2$2.this$0 = oPWLBHelperImpl;
                        VarHandle.storeStoreFence();
                        handler22.post(oPWLBHelperImpl$refreshMutedPackages$2$2);
                        break;
                    case 1:
                    default:
                        super.onChange(z);
                        break;
                    case 2:
                        super.onChange(z);
                        boolean zAccess$isDeviceProvisionedInSettingsDb = OPWLBHelperImpl.access$isDeviceProvisionedInSettingsDb(this.this$0);
                        if (zAccess$isDeviceProvisionedInSettingsDb) {
                            OPWLBHelperImpl.access$persistAppStartMillis(this.this$0);
                        }
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                            OplusLockIconView$$ExternalSyntheticOutline0.m("DeviceProvisionedObserver onChange isProvisioned ", "OPSystemUIWLBHelper-->", "SystemUi--Common", zAccess$isDeviceProvisionedInSettingsDb);
                            break;
                        }
                        break;
                    case 3:
                        this.this$0.getCurrentMode();
                        OPWLBHelperImpl oPWLBHelperImpl2 = this.this$0;
                        oPWLBHelperImpl2.currentMode = oPWLBHelperImpl2.getIntSystemSettings(OPWLBHelperImpl.SETTINGS_MODE_ACTIVATED, 0);
                        this.this$0.getCurrentMode();
                        OPWLBHelperImpl oPWLBHelperImpl3 = this.this$0;
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                            KeyguardService$$ExternalSyntheticOutline0.m(oPWLBHelperImpl3.getCurrentMode(), "Current Mode changed to : ", "OPSystemUIWLBHelper-->", "SystemUi--Common");
                            break;
                        }
                        break;
                    case 4:
                        int intSystemSettings = this.this$0.getIntSystemSettings(OPWLBHelperImpl.SETTINGS_MODE_ON_OFF, 0);
                        if (this.this$0.mStatusBarIconChangeListener != null) {
                            Handler handler32 = this.this$0.mHandler;
                            OPWLBHelperImpl oPWLBHelperImpl4 = this.this$0;
                            OPWLBHelperImpl$mStatusBarIconChangeObserver$1$onChange$1 oPWLBHelperImpl$mStatusBarIconChangeObserver$1$onChange$1 = new OPWLBHelperImpl$mStatusBarIconChangeObserver$1$onChange$1();
                            oPWLBHelperImpl$mStatusBarIconChangeObserver$1$onChange$1.$wlbEnabled = intSystemSettings;
                            oPWLBHelperImpl$mStatusBarIconChangeObserver$1$onChange$1.this$0 = oPWLBHelperImpl4;
                            VarHandle.storeStoreFence();
                            handler32.post(oPWLBHelperImpl$mStatusBarIconChangeObserver$1$onChange$1);
                        }
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                            MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0.m(intSystemSettings, "wlb enabled changed to : ", " ", "OPSystemUIWLBHelper-->", "SystemUi--Common");
                            break;
                        }
                        break;
                }
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z, Uri uri2) {
                switch (i5) {
                    case 1:
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                            Log.d("SystemUi--Common", "OPSystemUIWLBHelper-->".concat("onContent changed:" + uri2));
                        }
                        OPWLBHelperImpl oPWLBHelperImpl = this.this$0;
                        OPWLBHelperImpl.Companion companion = OPWLBHelperImpl.Companion;
                        oPWLBHelperImpl.refreshMutedPackages();
                        break;
                    default:
                        super.onChange(z, uri2);
                        break;
                }
            }
        };
        OPWLBHelperImpl$mTaskListener$1 oPWLBHelperImpl$mTaskListener$1 = new OPWLBHelperImpl$mTaskListener$1();
        oPWLBHelperImpl$mTaskListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mTaskListener = oPWLBHelperImpl$mTaskListener$1;
        final Handler handler5 = new Handler();
        this.mGetRecentApps = new ContentObserver(this, handler5) { // from class: com.oplus.systemui.statusbar.phone.workfile.OPWLBHelperImpl$mGetRecentApps$1
            public final /* synthetic */ OPWLBHelperImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z) {
                switch (i) {
                    case 0:
                        Handler handler22 = this.this$0.mHandler;
                        OPWLBHelperImpl oPWLBHelperImpl = this.this$0;
                        OPWLBHelperImpl$refreshMutedPackages$2$2 oPWLBHelperImpl$refreshMutedPackages$2$2 = new OPWLBHelperImpl$refreshMutedPackages$2$2(1);
                        oPWLBHelperImpl$refreshMutedPackages$2$2.this$0 = oPWLBHelperImpl;
                        VarHandle.storeStoreFence();
                        handler22.post(oPWLBHelperImpl$refreshMutedPackages$2$2);
                        break;
                    case 1:
                    default:
                        super.onChange(z);
                        break;
                    case 2:
                        super.onChange(z);
                        boolean zAccess$isDeviceProvisionedInSettingsDb = OPWLBHelperImpl.access$isDeviceProvisionedInSettingsDb(this.this$0);
                        if (zAccess$isDeviceProvisionedInSettingsDb) {
                            OPWLBHelperImpl.access$persistAppStartMillis(this.this$0);
                        }
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                            OplusLockIconView$$ExternalSyntheticOutline0.m("DeviceProvisionedObserver onChange isProvisioned ", "OPSystemUIWLBHelper-->", "SystemUi--Common", zAccess$isDeviceProvisionedInSettingsDb);
                            break;
                        }
                        break;
                    case 3:
                        this.this$0.getCurrentMode();
                        OPWLBHelperImpl oPWLBHelperImpl2 = this.this$0;
                        oPWLBHelperImpl2.currentMode = oPWLBHelperImpl2.getIntSystemSettings(OPWLBHelperImpl.SETTINGS_MODE_ACTIVATED, 0);
                        this.this$0.getCurrentMode();
                        OPWLBHelperImpl oPWLBHelperImpl3 = this.this$0;
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                            KeyguardService$$ExternalSyntheticOutline0.m(oPWLBHelperImpl3.getCurrentMode(), "Current Mode changed to : ", "OPSystemUIWLBHelper-->", "SystemUi--Common");
                            break;
                        }
                        break;
                    case 4:
                        int intSystemSettings = this.this$0.getIntSystemSettings(OPWLBHelperImpl.SETTINGS_MODE_ON_OFF, 0);
                        if (this.this$0.mStatusBarIconChangeListener != null) {
                            Handler handler32 = this.this$0.mHandler;
                            OPWLBHelperImpl oPWLBHelperImpl4 = this.this$0;
                            OPWLBHelperImpl$mStatusBarIconChangeObserver$1$onChange$1 oPWLBHelperImpl$mStatusBarIconChangeObserver$1$onChange$1 = new OPWLBHelperImpl$mStatusBarIconChangeObserver$1$onChange$1();
                            oPWLBHelperImpl$mStatusBarIconChangeObserver$1$onChange$1.$wlbEnabled = intSystemSettings;
                            oPWLBHelperImpl$mStatusBarIconChangeObserver$1$onChange$1.this$0 = oPWLBHelperImpl4;
                            VarHandle.storeStoreFence();
                            handler32.post(oPWLBHelperImpl$mStatusBarIconChangeObserver$1$onChange$1);
                        }
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                            MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0.m(intSystemSettings, "wlb enabled changed to : ", " ", "OPSystemUIWLBHelper-->", "SystemUi--Common");
                            break;
                        }
                        break;
                }
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z, Uri uri2) {
                switch (i) {
                    case 1:
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                            Log.d("SystemUi--Common", "OPSystemUIWLBHelper-->".concat("onContent changed:" + uri2));
                        }
                        OPWLBHelperImpl oPWLBHelperImpl = this.this$0;
                        OPWLBHelperImpl.Companion companion = OPWLBHelperImpl.Companion;
                        oPWLBHelperImpl.refreshMutedPackages();
                        break;
                    default:
                        super.onChange(z, uri2);
                        break;
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0203 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x023e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void access$checkAndShowPopup(final com.oplus.systemui.statusbar.phone.workfile.OPWLBHelperImpl r22, int r23) throws android.content.pm.PackageManager.NameNotFoundException {
        /*
            Method dump skipped, instructions count: 710
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.phone.workfile.OPWLBHelperImpl.access$checkAndShowPopup(com.oplus.systemui.statusbar.phone.workfile.OPWLBHelperImpl, int):void");
    }

    public static final boolean access$isAdminUser(OPWLBHelperImpl oPWLBHelperImpl) {
        long serialNumberForUser = ((UserManager) oPWLBHelperImpl.context.getSystemService("user")).getSerialNumberForUser(Process.myUserHandle());
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m(serialNumberForUser, "uId:", "OPSystemUIWLBHelper-->", "SystemUi--Common");
        }
        return serialNumberForUser == 0;
    }

    public static final boolean access$isDeviceProvisionedInSettingsDb(OPWLBHelperImpl oPWLBHelperImpl) {
        return Settings.Global.getInt(oPWLBHelperImpl.context.getContentResolver(), "device_provisioned", 0) != 0;
    }

    public static final boolean access$isPopUpEnabled(OPWLBHelperImpl oPWLBHelperImpl) {
        oPWLBHelperImpl.currentMode = oPWLBHelperImpl.getIntSystemSettings(SETTINGS_MODE_ACTIVATED, 0);
        int intSystemSettings = oPWLBHelperImpl.getIntSystemSettings(DISTRACTING_APP_NOTIFICATION, 0);
        int i = oPWLBHelperImpl.currentMode;
        return i != 1 ? i == 2 && (intSystemSettings == 2 || intSystemSettings == 3) : intSystemSettings == 1 || intSystemSettings == 3;
    }

    public static final void access$persistAppStartMillis(OPWLBHelperImpl oPWLBHelperImpl) {
        if (oPWLBHelperImpl.getAppStartedTimestamp() != 0) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m(System.currentTimeMillis(), "persistAppStartMillis ", "OPSystemUIWLBHelper-->", "SystemUi--Common");
        }
        Settings.System.putLong(oPWLBHelperImpl.context.getContentResolver(), APP_STARTED_TIMESTAMP, System.currentTimeMillis());
    }

    private final long getAppStartedTimestamp() {
        return Settings.System.getIntForUser(this.context.getContentResolver(), APP_STARTED_TIMESTAMP, 0, ActivityManager.getCurrentUser());
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007a  */
    @Override // com.android.systemui.statusbar.phone.worklife.OPWLBHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void checkAndIncludeWLBTile() {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.phone.workfile.OPWLBHelperImpl.checkAndIncludeWLBTile():void");
    }

    public final int getCurrentMode() {
        return this.currentMode;
    }

    public final int getIntSystemSettings(String str, int i) {
        return AbsSettingsValueProxy.Companion.getSystemIntValue(this.context, str, i, OsBinderCacheUtils.getCurrentUserId());
    }

    public final ContentObserver getMDeviceProvisionedObserver() {
        return this.mDeviceProvisionedObserver;
    }

    public final List<UsageStats> getUsageStatistics() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(7, -1);
        return ((UsageStatsManager) this.context.getSystemService("usagestats")).queryUsageStats(0, calendar.getTimeInMillis(), System.currentTimeMillis());
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    @Override // com.android.systemui.statusbar.phone.worklife.OPWLBHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean isApplicationBlocked(android.service.notification.StatusBarNotification r10, android.app.NotificationChannel r11) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.phone.workfile.OPWLBHelperImpl.isApplicationBlocked(android.service.notification.StatusBarNotification, android.app.NotificationChannel):boolean");
    }

    @Override // com.android.systemui.statusbar.phone.worklife.OPWLBHelper
    public final void processWifiConnectivity(boolean z) {
        StatusBarFeatureOption.INSTANCE.getClass();
        if (!StatusBarFeatureOption.sWlbFeatureSupport || this.mLastWifiConnected == z) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("wificonnected ", "OPSystemUIWLBHelper-->", "SystemUi--Common", z);
        }
        try {
            Intent intent = new Intent("com.oneplus.intent.ACTION_WIFI_CONNECTED");
            intent.setPackage(WLB_PACKAGE_NAME);
            intent.putExtra(EXTRA_IS_CONNECTED, z);
            this.context.sendBroadcast(intent);
        } catch (Exception e) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("error while sending broadcast:", e.getMessage(), "OPSystemUIWLBHelper-->", "SystemUi--Common");
            }
        }
        this.mLastWifiConnected = z;
    }

    public final void refreshMutedPackages() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            Log.d("SystemUi--Common", "Wlb cursor-->refreshMutedStarted  :: 1");
        }
        Handler handler = sBackHandler;
        if (handler != null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                Log.d("SystemUi--Common", "Wlb cursor-->".concat("refreshMutedStarted  :: " + handler));
            }
            OPWLBHelperImpl$refreshMutedPackages$2$2 oPWLBHelperImpl$refreshMutedPackages$2$2 = new OPWLBHelperImpl$refreshMutedPackages$2$2(0);
            oPWLBHelperImpl$refreshMutedPackages$2$2.this$0 = this;
            VarHandle.storeStoreFence();
            handler.post(oPWLBHelperImpl$refreshMutedPackages$2$2);
        }
    }

    public final void registerChanges(IWLBModeChangeListener iWLBModeChangeListener) {
        this.context.getContentResolver().registerContentObserver(Settings.System.getUriFor(SETTINGS_MODE_ACTIVATED), false, this.mSettingsObserver);
        this.context.getContentResolver().registerContentObserver(Settings.System.getUriFor("device_provisioned"), false, this.mDeviceProvisionedObserver);
        IntentFilter intentFilter = new IntentFilter(ACTION_REFRESH_NOTIFICATIONS);
        intentFilter.addAction(ACTION_WLB_FEATURE_DISABLE);
        this.context.registerReceiver(this.mBroadcastReceiver, intentFilter, 2);
        this.context.registerReceiver(this.mBroadcastReceiver, new IntentFilter(ACTION_REFRESH_MUTED_APPS), 2);
    }

    @Override // com.android.systemui.statusbar.phone.worklife.OPWLBHelper
    public void registerStatusBarObserver(OPWLBHelper.IStatusBarIconChange iStatusBarIconChange) {
        this.context.getContentResolver().registerContentObserver(Settings.System.getUriFor(SETTINGS_MODE_ON_OFF), false, this.mStatusBarIconChangeObserver);
        this.context.registerReceiver(this.mStatusBarIconChangeReceiver, new IntentFilter("android.intent.action.USER_SWITCHED"), 2);
        this.mStatusBarIconChangeListener = iStatusBarIconChange;
        TaskStackChangeListeners.getInstance().registerTaskStackListener(this.mTaskListener);
    }

    public final void removeNotificationKey(String str) {
        if (this.mMediaNotificationKeys.isEmpty()) {
            return;
        }
        this.mMediaNotificationKeys.remove(str);
    }

    public final void removeView(FrameLayout frameLayout) {
        WindowManager windowManager = this.mWindowManager;
        if (windowManager == null || !this.isAdded) {
            return;
        }
        windowManager.removeView(frameLayout);
        this.isAdded = false;
        this.mLastPackageName = null;
    }

    public final void setMDeviceProvisionedObserver(ContentObserver contentObserver) {
        this.mDeviceProvisionedObserver = contentObserver;
    }

    public final void setNotificationMediaManager(NotificationMediaManager notificationMediaManager) {
        if (notificationMediaManager != null) {
            this.mNotificationMediaManager = notificationMediaManager;
        }
    }
}
