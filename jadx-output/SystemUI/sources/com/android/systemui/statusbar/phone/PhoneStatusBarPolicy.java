package com.android.systemui.statusbar.phone;

import android.annotation.Nullable;
import android.app.AlarmManager;
import android.app.NotificationManager;
import android.app.admin.DevicePolicyManager;
import android.app.admin.DevicePolicyResourcesManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.hardware.biometrics.IBiometricContextListener;
import android.hardware.fingerprint.IUdfpsRefreshRateRequestCallback;
import android.os.Handler;
import android.os.Looper;
import android.os.UserManager;
import android.telecom.TelecomManager;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor;
import com.android.systemui.privacy.PrivacyItem;
import com.android.systemui.privacy.PrivacyItemController;
import com.android.systemui.privacy.PrivacyType;
import com.android.systemui.privacy.logging.PrivacyLogger;
import com.android.systemui.screenrecord.ScreenRecordUxController;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl;
import com.android.systemui.statusbar.policy.BluetoothController;
import com.android.systemui.statusbar.policy.DataSaverController;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.statusbar.policy.HotspotController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.LocationController;
import com.android.systemui.statusbar.policy.LocationControllerImpl;
import com.android.systemui.statusbar.policy.NextAlarmController;
import com.android.systemui.statusbar.policy.RotationLockController;
import com.android.systemui.statusbar.policy.SensorPrivacyController;
import com.android.systemui.statusbar.policy.UserInfoController;
import com.android.systemui.statusbar.policy.ZenModeController;
import com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor;
import com.android.systemui.util.RingerModeTracker;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.util.time.DateFormatUtil;
import com.oplus.systemui.common.receiver.HeadsetPlugReceiver;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class PhoneStatusBarPolicy implements BluetoothController.Callback, CommandQueue.Callbacks, RotationLockController.RotationLockControllerCallback, DataSaverController.Listener, DeviceProvisionedController.DeviceProvisionedListener, KeyguardStateController.Callback, PrivacyItemController.Callback, LocationController.LocationChangeCallback, ScreenRecordUxController.StateChangeCallback {
    public static final boolean DEBUG = Log.isLoggable("PhoneStatusBarPolicy", 3);
    public static final int LOCATION_STATUS_ICON_ID = PrivacyType.TYPE_LOCATION.getIconId();
    public final BluetoothController mBluetooth;
    public final BroadcastDispatcher mBroadcastDispatcher;
    public final CommandQueue mCommandQueue;
    public final ConnectedDisplayInteractor mConnectedDisplayInteractor;
    public boolean mCurrentUserSetup;
    public final DataSaverController mDataSaver;
    public final DateFormatUtil mDateFormatUtil;
    public final DevicePolicyManager mDevicePolicyManager;
    public final int mDisplayId;
    public final Handler mHandler;
    public final StatusBarIconController mIconController;
    public final JavaAdapter mJavaAdapter;
    public final KeyguardStateController mKeyguardStateController;
    public final LocationController mLocationController;
    public final Executor mMainExecutor;
    public AlarmManager.AlarmClockInfo mNextAlarm;
    public final NextAlarmController mNextAlarmController;
    public final PrivacyItemController mPrivacyItemController;
    public final PrivacyLogger mPrivacyLogger;
    public final DeviceProvisionedController mProvisionedController;
    public final Resources mResources;
    public final RingerModeTracker mRingerModeTracker;
    public final RotationLockController mRotationLockController;
    public final String mSlotAlarmClock;
    public final String mSlotConnectedDisplay;
    public final String mSlotDataSaver;
    public final String mSlotHeadset;
    public final String mSlotHotspot;
    public final String mSlotLocation;
    public final String mSlotManagedProfile;
    public final String mSlotMute;
    public final String mSlotRotate;
    public final String mSlotSensorsOff;
    public final String mSlotTty;
    public final String mSlotVibrate;
    public final String mSlotZen;
    public final Executor mUiBgExecutor;
    public final UserInfoController mUserInfoController;
    public final UserManager mUserManager;
    public final UserTracker mUserTracker;
    public final ZenModeController mZenController;
    public final ZenModeInteractor mZenModeInteractor;
    public boolean mZenVisible;
    public boolean mProfileIconVisible = false;
    public final AnonymousClass1 mZenControllerCallback = new ZenModeController.Callback() { // from class: com.android.systemui.statusbar.phone.PhoneStatusBarPolicy.1
        @Override // com.android.systemui.statusbar.policy.ZenModeController.Callback
        public final void onConsolidatedPolicyChanged(NotificationManager.Policy policy) {
            PhoneStatusBarPolicy phoneStatusBarPolicy = PhoneStatusBarPolicy.this;
            boolean z = PhoneStatusBarPolicy.DEBUG;
            phoneStatusBarPolicy.updateVolumeZen();
        }

        @Override // com.android.systemui.statusbar.policy.ZenModeController.Callback
        public final void onZenChanged(int i) {
            PhoneStatusBarPolicy phoneStatusBarPolicy = PhoneStatusBarPolicy.this;
            boolean z = PhoneStatusBarPolicy.DEBUG;
            phoneStatusBarPolicy.updateVolumeZen();
        }
    };
    public final UserTracker.Callback mUserSwitchListener = new AnonymousClass2();
    public final AnonymousClass4 mNextAlarmCallback = new NextAlarmController.NextAlarmChangeCallback() { // from class: com.android.systemui.statusbar.phone.PhoneStatusBarPolicy.4
        @Override // com.android.systemui.statusbar.policy.NextAlarmController.NextAlarmChangeCallback
        public final void onNextAlarmChanged(AlarmManager.AlarmClockInfo alarmClockInfo) {
            PhoneStatusBarPolicy phoneStatusBarPolicy = PhoneStatusBarPolicy.this;
            phoneStatusBarPolicy.mNextAlarm = alarmClockInfo;
            phoneStatusBarPolicy.updateAlarm();
        }
    };
    public final AnonymousClass6 mIntentReceiver = new BroadcastReceiver() { // from class: com.android.systemui.statusbar.phone.PhoneStatusBarPolicy.6
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            action.hashCode();
            switch (action) {
                case "android.intent.action.PROFILE_ACCESSIBLE":
                case "android.intent.action.PROFILE_REMOVED":
                case "android.intent.action.MANAGED_PROFILE_UNAVAILABLE":
                case "android.intent.action.MANAGED_PROFILE_AVAILABLE":
                case "android.intent.action.PROFILE_INACCESSIBLE":
                    PhoneStatusBarPolicy phoneStatusBarPolicy = PhoneStatusBarPolicy.this;
                    boolean z = PhoneStatusBarPolicy.DEBUG;
                    phoneStatusBarPolicy.updateProfileIcon();
                    break;
                case "android.intent.action.HEADSET_PLUG":
                    PhoneStatusBarPolicy phoneStatusBarPolicy2 = PhoneStatusBarPolicy.this;
                    String str = phoneStatusBarPolicy2.mSlotHeadset;
                    StatusBarIconController statusBarIconController = phoneStatusBarPolicy2.mIconController;
                    boolean z2 = intent.getIntExtra("state", 0) != 0;
                    boolean z3 = intent.getIntExtra(HeadsetPlugReceiver.MICROPHONE, 0) != 0;
                    if (!z2) {
                        ((StatusBarIconControllerImpl) statusBarIconController).setIconVisibility(str, false);
                        break;
                    } else {
                        StatusBarIconControllerImpl statusBarIconControllerImpl = (StatusBarIconControllerImpl) statusBarIconController;
                        statusBarIconControllerImpl.setIcon(str, R.drawable.stat_sys_headset, phoneStatusBarPolicy2.mResources.getString(z3 ? R.string.accessibility_status_bar_headset : R.string.accessibility_status_bar_headphones));
                        statusBarIconControllerImpl.setIconVisibility(str, true);
                        break;
                    }
                case "android.intent.action.SIM_STATE_CHANGED":
                    intent.getBooleanExtra("rebroadcastOnUnlock", false);
                    break;
                case "android.telecom.action.CURRENT_TTY_MODE_CHANGED":
                    PhoneStatusBarPolicy phoneStatusBarPolicy3 = PhoneStatusBarPolicy.this;
                    int intExtra = intent.getIntExtra("android.telecom.extra.CURRENT_TTY_MODE", 0);
                    StatusBarIconController statusBarIconController2 = phoneStatusBarPolicy3.mIconController;
                    String str2 = phoneStatusBarPolicy3.mSlotTty;
                    if (intExtra == 0) {
                        ((StatusBarIconControllerImpl) statusBarIconController2).setIconVisibility(str2, false);
                        break;
                    } else {
                        StatusBarIconControllerImpl statusBarIconControllerImpl2 = (StatusBarIconControllerImpl) statusBarIconController2;
                        statusBarIconControllerImpl2.setIcon(str2, R.drawable.stat_sys_tty_mode, phoneStatusBarPolicy3.mResources.getString(R.string.accessibility_tty_enabled));
                        statusBarIconControllerImpl2.setIconVisibility(str2, true);
                        break;
                    }
            }
            OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusPhoneStatusBarPolicyEx().handleBroadcast(intent);
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.PhoneStatusBarPolicy$5, reason: invalid class name */
    /* loaded from: classes7.dex */
    public abstract class AnonymousClass5 {
    }

    /* JADX WARN: Type inference failed for: r8v2, types: [com.android.systemui.statusbar.phone.PhoneStatusBarPolicy$1] */
    /* JADX WARN: Type inference failed for: r8v4, types: [com.android.systemui.statusbar.phone.PhoneStatusBarPolicy$4] */
    /* JADX WARN: Type inference failed for: r8v5, types: [com.android.systemui.statusbar.phone.PhoneStatusBarPolicy$6] */
    public PhoneStatusBarPolicy(StatusBarIconController statusBarIconController, CommandQueue commandQueue, BroadcastDispatcher broadcastDispatcher, Executor executor, Executor executor2, Looper looper, Resources resources, HotspotController hotspotController, BluetoothController bluetoothController, NextAlarmController nextAlarmController, UserInfoController userInfoController, RotationLockController rotationLockController, DataSaverController dataSaverController, ZenModeController zenModeController, DeviceProvisionedController deviceProvisionedController, KeyguardStateController keyguardStateController, LocationController locationController, SensorPrivacyController sensorPrivacyController, AlarmManager alarmManager, UserManager userManager, UserTracker userTracker, DevicePolicyManager devicePolicyManager, @Nullable TelecomManager telecomManager, int i, SharedPreferences sharedPreferences, DateFormatUtil dateFormatUtil, RingerModeTracker ringerModeTracker, PrivacyItemController privacyItemController, PrivacyLogger privacyLogger, ConnectedDisplayInteractor connectedDisplayInteractor, ZenModeInteractor zenModeInteractor, JavaAdapter javaAdapter) throws Resources.NotFoundException {
        this.mIconController = statusBarIconController;
        this.mCommandQueue = commandQueue;
        this.mConnectedDisplayInteractor = connectedDisplayInteractor;
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mHandler = new Handler(looper);
        this.mResources = resources;
        this.mBluetooth = bluetoothController;
        this.mNextAlarmController = nextAlarmController;
        this.mUserInfoController = userInfoController;
        this.mUserManager = userManager;
        this.mUserTracker = userTracker;
        this.mDevicePolicyManager = devicePolicyManager;
        this.mRotationLockController = rotationLockController;
        this.mDataSaver = dataSaverController;
        this.mZenController = zenModeController;
        this.mProvisionedController = deviceProvisionedController;
        this.mKeyguardStateController = keyguardStateController;
        this.mLocationController = locationController;
        this.mPrivacyItemController = privacyItemController;
        this.mMainExecutor = executor;
        this.mUiBgExecutor = executor2;
        this.mRingerModeTracker = ringerModeTracker;
        this.mPrivacyLogger = privacyLogger;
        this.mZenModeInteractor = zenModeInteractor;
        this.mJavaAdapter = javaAdapter;
        this.mSlotConnectedDisplay = resources.getString(17042142);
        resources.getString(17042147);
        resources.getString(17042136);
        this.mSlotTty = resources.getString(17042167);
        this.mSlotZen = resources.getString(17042172);
        this.mSlotMute = resources.getString(17042153);
        this.mSlotVibrate = resources.getString(17042168);
        this.mSlotAlarmClock = resources.getString(17042134);
        this.mSlotManagedProfile = resources.getString(17042150);
        this.mSlotRotate = resources.getString(17042159);
        this.mSlotHeadset = resources.getString(17042146);
        this.mSlotDataSaver = resources.getString(17042144);
        this.mSlotLocation = resources.getString(17042149);
        resources.getString(17042151);
        resources.getString(17042138);
        this.mSlotSensorsOff = resources.getString(17042162);
        resources.getString(17042160);
        this.mDisplayId = i;
        this.mDateFormatUtil = dateFormatUtil;
    }

    private String getManagedProfileAccessibilityString() {
        DevicePolicyResourcesManager resources = this.mDevicePolicyManager.getResources();
        PhoneStatusBarPolicy$$ExternalSyntheticLambda0 phoneStatusBarPolicy$$ExternalSyntheticLambda0 = new PhoneStatusBarPolicy$$ExternalSyntheticLambda0();
        phoneStatusBarPolicy$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        return resources.getString("SystemUi.STATUS_BAR_WORK_ICON_ACCESSIBILITY", phoneStatusBarPolicy$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void appTransitionFinished(int i) {
        if (this.mDisplayId == i) {
            updateProfileIcon();
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void appTransitionStarting(int i, long j, long j2, boolean z) {
        if (this.mDisplayId == i) {
            updateProfileIcon();
        }
    }

    @Override // com.android.systemui.statusbar.policy.BluetoothController.Callback
    public final void onBluetoothDevicesChanged() {
        OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusPhoneStatusBarPolicyEx().updateBluetooth$1();
    }

    @Override // com.android.systemui.statusbar.policy.BluetoothController.Callback
    public final void onBluetoothStateChange(boolean z) {
        OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusPhoneStatusBarPolicyEx().updateBluetooth$1();
    }

    @Override // com.android.systemui.statusbar.policy.DataSaverController.Listener
    public final void onDataSaverChanged(boolean z) {
        ((StatusBarIconControllerImpl) this.mIconController).setIconVisibility(this.mSlotDataSaver, z);
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onKeyguardShowingChanged() {
        updateProfileIcon();
    }

    @Override // com.android.systemui.statusbar.policy.LocationController.LocationChangeCallback
    public final void onLocationActiveChanged(boolean z) {
        StringBuilder sb = new StringBuilder("updateLocationFromController isLocationActive:");
        LocationControllerImpl locationControllerImpl = (LocationControllerImpl) this.mLocationController;
        ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_STATUSBAR, "PhoneStatusBarPolicy", sb, locationControllerImpl.mAreActiveLocationRequests);
        boolean z2 = locationControllerImpl.mAreActiveLocationRequests;
        String str = this.mSlotLocation;
        StatusBarIconController statusBarIconController = this.mIconController;
        if (z2) {
            ((StatusBarIconControllerImpl) statusBarIconController).setIconVisibility(str, true);
        } else {
            ((StatusBarIconControllerImpl) statusBarIconController).setIconVisibility(str, false);
        }
    }

    @Override // com.android.systemui.privacy.PrivacyItemController.Callback
    public final void onPrivacyItemsChanged(List list) {
        Iterator it = list.iterator();
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            PrivacyItem privacyItem = (PrivacyItem) it.next();
            if (privacyItem == null) {
                Log.e("PhoneStatusBarPolicy", "updatePrivacyItems - null item found");
                StringWriter stringWriter = new StringWriter();
                this.mPrivacyItemController.dump(new PrintWriter(stringWriter), null);
                throw new NullPointerException(stringWriter.toString());
            }
            int iOrdinal = privacyItem.getPrivacyType().ordinal();
            if (iOrdinal == 0) {
                z = true;
            } else if (iOrdinal == 1) {
                z2 = true;
            } else if (iOrdinal == 2) {
                z3 = true;
            }
        }
        this.mPrivacyLogger.logStatusBarIconsVisible(z, z2, z3);
    }

    @Override // com.android.systemui.statusbar.policy.RotationLockController.RotationLockControllerCallback
    public final void onRotationLockStateChanged(boolean z) {
        Resources resources = this.mResources;
        int rotationLockOrientation = this.mRotationLockController.getRotationLockOrientation();
        boolean z2 = rotationLockOrientation != 0 ? rotationLockOrientation != 2 : resources.getConfiguration().orientation != 2;
        StatusBarIconController statusBarIconController = this.mIconController;
        String str = this.mSlotRotate;
        if (!z) {
            ((StatusBarIconControllerImpl) statusBarIconController).setIconVisibility(str, false);
            return;
        }
        Resources resources2 = this.mResources;
        if (z2) {
            ((StatusBarIconControllerImpl) statusBarIconController).setIcon(str, R.drawable.stat_sys_rotate_portrait, resources2.getString(R.string.accessibility_rotation_lock_on_portrait));
        } else {
            ((StatusBarIconControllerImpl) statusBarIconController).setIcon(str, R.drawable.stat_sys_rotate_landscape, resources2.getString(R.string.accessibility_rotation_lock_on_landscape));
        }
        ((StatusBarIconControllerImpl) statusBarIconController).setIconVisibility(str, true);
    }

    @Override // com.android.systemui.statusbar.policy.DeviceProvisionedController.DeviceProvisionedListener
    public final void onUserSetupChanged() {
        boolean zIsCurrentUserSetup = ((DeviceProvisionedControllerImpl) this.mProvisionedController).isCurrentUserSetup();
        if (this.mCurrentUserSetup == zIsCurrentUserSetup) {
            return;
        }
        this.mCurrentUserSetup = zIsCurrentUserSetup;
        updateAlarm();
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setBiometricContextListener(IBiometricContextListener iBiometricContextListener) {
        super.setBiometricContextListener(iBiometricContextListener);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setQsTiles(String[] strArr) {
        super.setQsTiles(strArr);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setSplitscreenFocus(boolean z) {
        super.setSplitscreenFocus(z);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setTopAppHidesStatusBar(boolean z) {
        super.setTopAppHidesStatusBar(z);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setUdfpsRefreshRateCallback(IUdfpsRefreshRateRequestCallback iUdfpsRefreshRateRequestCallback) {
        super.setUdfpsRefreshRateCallback(iUdfpsRefreshRateRequestCallback);
    }

    public final void updateAlarm() {
        OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusPhoneStatusBarPolicyEx().updateAlarm(this.mCurrentUserSetup);
    }

    public final void updateProfileIcon() {
        Executor executor = this.mUiBgExecutor;
        PhoneStatusBarPolicy$$ExternalSyntheticLambda1 phoneStatusBarPolicy$$ExternalSyntheticLambda1 = new PhoneStatusBarPolicy$$ExternalSyntheticLambda1(0);
        phoneStatusBarPolicy$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(phoneStatusBarPolicy$$ExternalSyntheticLambda1);
    }

    public final void updateVolumeZen() {
        int zen = this.mZenController.getZen();
        ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_STATUSBAR, "PhoneStatusBarPolicy", ListPopupWindow$$ExternalSyntheticOutline0.m(zen, "updateVolumeZen: , zen = ", ", mZenVisible = "), this.mZenVisible);
        OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusPhoneStatusBarPolicyEx().updateVolumeZenEx(zen, (Integer) this.mRingerModeTracker.getRingerModeInternal().getValue());
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.PhoneStatusBarPolicy$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements UserTracker.Callback {
        public AnonymousClass2() {
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
            super.onBeforeUserSwitching(i, runnable);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
            super.onProfilesChanged(list);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            Handler handler = PhoneStatusBarPolicy.this.mHandler;
            PhoneStatusBarPolicy$2$$ExternalSyntheticLambda0 phoneStatusBarPolicy$2$$ExternalSyntheticLambda0 = new PhoneStatusBarPolicy$2$$ExternalSyntheticLambda0(1);
            phoneStatusBarPolicy$2$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            handler.post(phoneStatusBarPolicy$2$$ExternalSyntheticLambda0);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanging(int i, Context context) {
            Handler handler = PhoneStatusBarPolicy.this.mHandler;
            PhoneStatusBarPolicy$2$$ExternalSyntheticLambda0 phoneStatusBarPolicy$2$$ExternalSyntheticLambda0 = new PhoneStatusBarPolicy$2$$ExternalSyntheticLambda0(0);
            phoneStatusBarPolicy$2$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            handler.post(phoneStatusBarPolicy$2$$ExternalSyntheticLambda0);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
            super.onUserChanging(i, context, runnable);
        }
    }
}
