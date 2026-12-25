package com.android.systemui.statusbar.policy;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.location.LocationManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.UserHandle;
import android.os.UserManager;
import android.provider.DeviceConfig;
import android.provider.Settings;
import com.android.internal.logging.UiEventLogger;
import com.android.settingslib.media.InfoMediaManager$$ExternalSyntheticLambda4;
import com.android.systemui.BootCompleteCache;
import com.android.systemui.BootCompleteCacheImpl;
import com.android.systemui.appops.AppOpItem;
import com.android.systemui.appops.AppOpsController;
import com.android.systemui.appops.AppOpsControllerImpl;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import com.android.systemui.statusbar.policy.LocationController;
import com.android.systemui.util.DeviceConfigProxy;
import com.android.systemui.util.settings.SecureSettings;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class LocationControllerImpl extends BroadcastReceiver implements LocationController, AppOpsController.Callback {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final AppOpsController mAppOpsController;
    public boolean mAreActiveLocationRequests;
    public final Handler mBackgroundHandler;
    public final BootCompleteCache mBootCompleteCache;
    public final AnonymousClass1 mContentObserver;
    public final Context mContext;
    public final DeviceConfigProxy mDeviceConfigProxy;
    public final H mHandler;
    public final PackageManager mPackageManager;
    public final SecureSettings mSecureSettings;
    public boolean mShouldDisplayAllAccesses;
    public boolean mShowSystemAccessesFlag;
    public boolean mShowSystemAccessesSetting;
    public final UserTracker mUserTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class H extends Handler {
        public static final /* synthetic */ int $r8$clinit = 0;
        public final ArrayList mSettingsChangeCallbacks;

        public H(Looper looper) {
            super(looper);
            this.mSettingsChangeCallbacks = new ArrayList();
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                locationSettingsChanged();
                return;
            }
            if (i == 2) {
                synchronized (this.mSettingsChangeCallbacks) {
                    try {
                        int size = this.mSettingsChangeCallbacks.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            ((LocationController.LocationChangeCallback) this.mSettingsChangeCallbacks.get(i2)).onLocationActiveChanged(LocationControllerImpl.this.mAreActiveLocationRequests);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            }
            if (i == 3) {
                synchronized (this.mSettingsChangeCallbacks) {
                    this.mSettingsChangeCallbacks.add((LocationController.LocationChangeCallback) message.obj);
                }
            } else {
                if (i != 4) {
                    return;
                }
                synchronized (this.mSettingsChangeCallbacks) {
                    this.mSettingsChangeCallbacks.remove((LocationController.LocationChangeCallback) message.obj);
                }
            }
        }

        public final void locationSettingsChanged() {
            boolean zIsLocationEnabled = LocationControllerImpl.this.isLocationEnabled();
            synchronized (this.mSettingsChangeCallbacks) {
                try {
                    int size = this.mSettingsChangeCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((LocationController.LocationChangeCallback) this.mSettingsChangeCallbacks.get(i)).onLocationSettingsChanged(zIsLocationEnabled);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static /* synthetic */ void $r8$lambda$g6BUWAmijk6tl_639BCwoqtQuAY(LocationControllerImpl locationControllerImpl) {
        locationControllerImpl.mShouldDisplayAllAccesses = locationControllerImpl.getAllAccessesSetting();
        locationControllerImpl.mShowSystemAccessesFlag = locationControllerImpl.getShowSystemSetting();
        locationControllerImpl.updateActiveLocationRequests();
    }

    public LocationControllerImpl(Context context, AppOpsController appOpsController, DeviceConfigProxy deviceConfigProxy, Looper looper, Handler handler, BroadcastDispatcher broadcastDispatcher, BootCompleteCache bootCompleteCache, UserTracker userTracker, PackageManager packageManager, UiEventLogger uiEventLogger, SecureSettings secureSettings) {
        this.mContext = context;
        this.mAppOpsController = appOpsController;
        this.mDeviceConfigProxy = deviceConfigProxy;
        this.mBootCompleteCache = bootCompleteCache;
        H h = new H(looper);
        this.mHandler = h;
        this.mUserTracker = userTracker;
        this.mSecureSettings = secureSettings;
        this.mBackgroundHandler = handler;
        this.mPackageManager = packageManager;
        this.mShouldDisplayAllAccesses = getAllAccessesSetting();
        this.mShowSystemAccessesFlag = getShowSystemFlag();
        this.mShowSystemAccessesSetting = getShowSystemSetting();
        secureSettings.registerContentObserverForUserSync("locationShowSystemOps", new ContentObserver(handler) { // from class: com.android.systemui.statusbar.policy.LocationControllerImpl.1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                LocationControllerImpl locationControllerImpl = LocationControllerImpl.this;
                locationControllerImpl.mShowSystemAccessesSetting = locationControllerImpl.getShowSystemSetting();
            }
        }, -1);
        Objects.requireNonNull(handler);
        InfoMediaManager$$ExternalSyntheticLambda4 infoMediaManager$$ExternalSyntheticLambda4 = new InfoMediaManager$$ExternalSyntheticLambda4();
        infoMediaManager$$ExternalSyntheticLambda4.f$0 = handler;
        VarHandle.storeStoreFence();
        LocationControllerImpl$$ExternalSyntheticLambda0 locationControllerImpl$$ExternalSyntheticLambda0 = new LocationControllerImpl$$ExternalSyntheticLambda0();
        locationControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        deviceConfigProxy.getClass();
        DeviceConfig.addOnPropertiesChangedListener("privacy", infoMediaManager$$ExternalSyntheticLambda4, locationControllerImpl$$ExternalSyntheticLambda0);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.location.MODE_CHANGED");
        broadcastDispatcher.registerReceiverWithHandler(this, intentFilter, h, UserHandle.ALL);
        ((AppOpsControllerImpl) appOpsController).addCallback(new int[]{0, 1, 42}, this);
        LocationControllerImpl$$ExternalSyntheticLambda1 locationControllerImpl$$ExternalSyntheticLambda1 = new LocationControllerImpl$$ExternalSyntheticLambda1(0);
        locationControllerImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        handler.post(locationControllerImpl$$ExternalSyntheticLambda1);
    }

    private boolean getAllAccessesSetting() {
        return OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusLocationControllerEx().getAllAccessesSetting(this.mDeviceConfigProxy);
    }

    private boolean getShowSystemFlag() {
        return OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusLocationControllerEx().getShowSystemFlag(this.mDeviceConfigProxy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean getShowSystemSetting() {
        return OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusLocationControllerEx().getShowSystemSetting(this.mSecureSettings);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        this.mHandler.obtainMessage(3, (LocationController.LocationChangeCallback) obj).sendToTarget();
        this.mHandler.sendEmptyMessage(1);
    }

    public boolean areActiveHighPowerLocationRequests() {
        List<AppOpItem> activeAppOps = this.mAppOpsController.getActiveAppOps();
        int size = activeAppOps.size();
        for (int i = 0; i < size; i++) {
            if (activeAppOps.get(i).getCode() == 42) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void areActiveLocationRequests() {
        /*
            r17 = this;
            r0 = r17
            boolean r1 = r0.mShouldDisplayAllAccesses
            if (r1 != 0) goto L8
            goto Lcd
        L8:
            boolean r1 = r0.mAreActiveLocationRequests
            boolean r2 = r0.mShowSystemAccessesFlag
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L17
            boolean r2 = r0.mShowSystemAccessesSetting
            if (r2 == 0) goto L15
            goto L17
        L15:
            r2 = r4
            goto L18
        L17:
            r2 = r3
        L18:
            com.android.systemui.appops.AppOpsController r5 = r0.mAppOpsController
            java.util.List r5 = r5.getActiveAppOps()
            com.android.systemui.settings.UserTracker r6 = r0.mUserTracker
            java.util.List r6 = r6.getUserProfiles()
            int r7 = r5.size()
            r8 = r4
            r9 = r8
        L2a:
            if (r8 >= r7) goto Lb1
            java.lang.Object r10 = r5.get(r8)
            com.android.systemui.appops.AppOpItem r10 = (com.android.systemui.appops.AppOpItem) r10
            int r10 = r10.getCode()
            if (r10 == r3) goto L44
            java.lang.Object r10 = r5.get(r8)
            com.android.systemui.appops.AppOpItem r10 = (com.android.systemui.appops.AppOpItem) r10
            int r10 = r10.getCode()
            if (r10 != 0) goto Lac
        L44:
            java.lang.Object r10 = r5.get(r8)
            com.android.systemui.appops.AppOpItem r10 = (com.android.systemui.appops.AppOpItem) r10
            int r11 = r10.getCode()
            java.lang.String r11 = android.app.AppOpsManager.opToPermission(r11)
            int r12 = r10.getUid()
            android.os.UserHandle r12 = android.os.UserHandle.getUserHandleForUid(r12)
            int r13 = r6.size()
            r14 = r4
            r15 = r14
        L60:
            if (r14 >= r13) goto L77
            java.lang.Object r16 = r6.get(r14)
            android.content.pm.UserInfo r16 = (android.content.pm.UserInfo) r16
            android.os.UserHandle r3 = r16.getUserHandle()
            boolean r3 = r3.equals(r12)
            if (r3 == 0) goto L73
            r15 = 1
        L73:
            int r14 = r14 + 1
            r3 = 1
            goto L60
        L77:
            if (r15 != 0) goto L7b
        L79:
            r3 = 1
            goto La2
        L7b:
            android.content.pm.PackageManager r3 = r0.mPackageManager
            java.lang.String r13 = r10.getPackageName()
            int r3 = r3.getPermissionFlags(r11, r13, r12)
            android.content.Context r12 = r0.mContext
            int r13 = r10.getUid()
            java.lang.String r10 = r10.getPackageName()
            r14 = -1
            int r10 = android.content.PermissionChecker.checkPermissionForPreflight(r12, r11, r14, r13, r10)
            if (r10 != 0) goto L9d
            r3 = r3 & 256(0x100, float:3.59E-43)
            if (r3 != 0) goto L9b
            goto L79
        L9b:
            r3 = r4
            goto La2
        L9d:
            r3 = r3 & 512(0x200, float:7.17E-43)
            if (r3 != 0) goto L9b
            goto L79
        La2:
            if (r2 != 0) goto Lab
            if (r9 != 0) goto Lab
            if (r3 != 0) goto La9
            goto Lab
        La9:
            r9 = r4
            goto Lac
        Lab:
            r9 = 1
        Lac:
            int r8 = r8 + 1
            r3 = 1
            goto L2a
        Lb1:
            boolean r2 = r0.areActiveHighPowerLocationRequests()
            com.android.systemui.statusbar.OplusStatusBarDependencyInstance r3 = com.android.systemui.statusbar.OplusStatusBarDependencyInstance.INSTANCE
            com.android.systemui.statusbar.OplusStatusBarDependencyEx r3 = r3.getOplusStatusBarDependencyEx()
            com.android.systemui.statusbar.location.OplusLocationControllerEx r3 = r3.getOplusLocationControllerEx()
            boolean r2 = r3.hadActiveLocationRequests(r9, r2)
            r0.mAreActiveLocationRequests = r2
            if (r2 == r1) goto Lcd
            com.android.systemui.statusbar.policy.LocationControllerImpl$H r0 = r0.mHandler
            r1 = 2
            r0.sendEmptyMessage(r1)
        Lcd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.policy.LocationControllerImpl.areActiveLocationRequests():void");
    }

    public final boolean isLocationEnabled() {
        return ((BootCompleteCacheImpl) this.mBootCompleteCache).isBootComplete() && ((LocationManager) this.mContext.getSystemService("location")).isLocationEnabledForUser(this.mUserTracker.getUserHandle());
    }

    @Override // com.android.systemui.appops.AppOpsController.Callback
    public final void onActiveStateChanged(int i, int i2, String str, boolean z) {
        updateActiveLocationRequests();
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.location.MODE_CHANGED".equals(intent.getAction())) {
            H h = this.mHandler;
            int i = H.$r8$clinit;
            h.locationSettingsChanged();
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        this.mHandler.obtainMessage(4, (LocationController.LocationChangeCallback) obj).sendToTarget();
    }

    @Override // com.android.systemui.statusbar.policy.LocationController
    public boolean setLocationEnabled(boolean z) {
        int userId = this.mUserTracker.getUserId();
        if (((UserManager) this.mContext.getSystemService("user")).hasUserRestriction("no_share_location", UserHandle.of(userId))) {
            return false;
        }
        Context context = this.mContext;
        Settings.Secure.putIntForUser(context.getContentResolver(), "location_changer", 2, userId);
        ((LocationManager) context.getSystemService(LocationManager.class)).setLocationEnabledForUser(z, UserHandle.of(userId));
        return true;
    }

    public final void updateActiveLocationRequests() {
        if (this.mShouldDisplayAllAccesses) {
            Handler handler = this.mBackgroundHandler;
            LocationControllerImpl$$ExternalSyntheticLambda1 locationControllerImpl$$ExternalSyntheticLambda1 = new LocationControllerImpl$$ExternalSyntheticLambda1(1);
            locationControllerImpl$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            handler.post(locationControllerImpl$$ExternalSyntheticLambda1);
            return;
        }
        boolean z = this.mAreActiveLocationRequests;
        boolean zAreActiveHighPowerLocationRequests = areActiveHighPowerLocationRequests();
        this.mAreActiveLocationRequests = zAreActiveHighPowerLocationRequests;
        if (zAreActiveHighPowerLocationRequests != z) {
            this.mHandler.sendEmptyMessage(2);
        }
    }
}
