package com.android.systemui.power;

import android.animation.Animator;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.hardware.biometrics.IBiometricContextListener;
import android.hardware.fingerprint.IUdfpsRefreshRateRequestCallback;
import android.os.Handler;
import android.os.IBinder;
import android.os.IThermalEventListener;
import android.os.IThermalService;
import android.os.PowerManager;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.SystemClock;
import android.os.Temperature;
import android.provider.Settings;
import android.service.vr.IVrManager;
import android.service.vr.IVrStateCallbacks;
import android.util.Log;
import android.util.Slog;
import android.view.WindowManager;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.settingslib.fuelgauge.Estimate;
import com.android.settingslib.utils.ThreadUtils;
import com.android.systemui.CoreStartable;
import com.android.systemui.R;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class PowerUI implements CoreStartable, ConfigurationController.ConfigurationListener, CommandQueue.Callbacks {
    public static final boolean DEBUG = Log.isLoggable("PowerUI", 3);
    public final BroadcastDispatcher mBroadcastDispatcher;
    public final CommandQueue mCommandQueue;
    public final Context mContext;

    @VisibleForTesting
    BatteryStateSnapshot mCurrentBatteryStateSnapshot;
    public boolean mEnableSkinTemperatureWarning;
    public boolean mEnableUsbTemperatureAlarm;
    public final EnhancedEstimates mEnhancedEstimates;
    public boolean mInVrMode;

    @VisibleForTesting
    BatteryStateSnapshot mLastBatteryStateSnapshot;
    public int mLowBatteryAlertCloseLevel;

    @VisibleForTesting
    boolean mLowWarningShownThisChargeCycle;
    public InattentiveSleepWarningView mOverlayView;
    public final PowerManager mPowerManager;

    @VisibleForTesting
    boolean mSevereWarningShownThisChargeCycle;
    public IThermalEventListener mSkinThermalEventListener;

    @VisibleForTesting
    IThermalService mThermalService;
    public IThermalEventListener mUsbThermalEventListener;
    public final UserTracker.Callback mUserChangedCallback;
    public final UserTracker mUserTracker;
    public final IVrManager mVrManager;
    public final IVrStateCallbacks mVrStateCallbacks;
    public final WakefulnessLifecycle mWakefulnessLifecycle;
    public final AnonymousClass1 mWakefulnessObserver;
    public final WindowManager mWindowManager;
    public final Handler mHandler = new Handler();

    @VisibleForTesting
    final Receiver mReceiver = new Receiver();
    public final Configuration mLastConfiguration = new Configuration();
    public int mPlugType = 0;
    public int mInvalidCharger = 0;
    public final int[] mLowBatteryReminderLevels = new int[2];
    public long mScreenOffTime = -1;

    @VisibleForTesting
    int mBatteryLevel = 100;

    @VisibleForTesting
    int mBatteryStatus = 1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.power.PowerUI$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements WakefulnessLifecycle.Observer {
        public /* synthetic */ PowerUI this$0;

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onFinishedGoingToSleep() {
            this.this$0.mScreenOffTime = SystemClock.elapsedRealtime();
        }

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedWakingUp() {
            this.this$0.mScreenOffTime = -1L;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes6.dex */
    final class Receiver extends BroadcastReceiver {
        public boolean mHasReceivedBattery = false;

        public Receiver() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if ("android.os.action.POWER_SAVE_MODE_CHANGED".equals(action)) {
                PowerUI$$ExternalSyntheticLambda0 powerUI$$ExternalSyntheticLambda0 = new PowerUI$$ExternalSyntheticLambda0(1);
                powerUI$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                ThreadUtils.postOnBackgroundThread(powerUI$$ExternalSyntheticLambda0);
                return;
            }
            if (!"android.intent.action.BATTERY_CHANGED".equals(action)) {
                Slog.w("PowerUI", "unknown intent: " + intent);
                return;
            }
            this.mHasReceivedBattery = true;
            PowerUI powerUI = PowerUI.this;
            int i = powerUI.mBatteryLevel;
            powerUI.mBatteryLevel = intent.getIntExtra("level", 100);
            PowerUI powerUI2 = PowerUI.this;
            int i2 = powerUI2.mBatteryStatus;
            powerUI2.mBatteryStatus = intent.getIntExtra("status", 1);
            PowerUI powerUI3 = PowerUI.this;
            int i3 = powerUI3.mPlugType;
            powerUI3.mPlugType = intent.getIntExtra("plugged", 1);
            PowerUI powerUI4 = PowerUI.this;
            int i4 = powerUI4.mInvalidCharger;
            powerUI4.mInvalidCharger = intent.getIntExtra("invalid_charger", 0);
            PowerUI powerUI5 = PowerUI.this;
            powerUI5.mLastBatteryStateSnapshot = powerUI5.mCurrentBatteryStateSnapshot;
            boolean z = powerUI5.mPlugType != 0;
            boolean z2 = i3 != 0;
            int iFindBatteryLevelBucket = powerUI5.findBatteryLevelBucket(i);
            PowerUI powerUI6 = PowerUI.this;
            int iFindBatteryLevelBucket2 = powerUI6.findBatteryLevelBucket(powerUI6.mBatteryLevel);
            if (PowerUI.DEBUG) {
                Slog.d("PowerUI", "buckets   ....." + PowerUI.this.mLowBatteryAlertCloseLevel + " .. " + PowerUI.this.mLowBatteryReminderLevels[0] + " .. " + PowerUI.this.mLowBatteryReminderLevels[1]);
                StringBuilder sb = new StringBuilder("level          ");
                sb.append(i);
                sb.append(" --> ");
                sb.append(PowerUI.this.mBatteryLevel);
                Slog.d("PowerUI", sb.toString());
                Slog.d("PowerUI", "status         " + i2 + " --> " + PowerUI.this.mBatteryStatus);
                Slog.d("PowerUI", "plugType       " + i3 + " --> " + PowerUI.this.mPlugType);
                Slog.d("PowerUI", "invalidCharger " + i4 + " --> " + PowerUI.this.mInvalidCharger);
                Slog.d("PowerUI", "bucket         " + iFindBatteryLevelBucket + " --> " + iFindBatteryLevelBucket2);
                Slog.d("PowerUI", "plugged        " + z2 + " --> " + z);
            }
            throw null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes6.dex */
    final class SkinThermalEventListener extends IThermalEventListener.Stub {
        public SkinThermalEventListener() {
        }

        public void notifyThrottling(Temperature temperature) {
            int status = temperature.getStatus();
            PowerUI powerUI = PowerUI.this;
            if (status < 5) {
                boolean z = PowerUI.DEBUG;
                powerUI.getClass();
                throw null;
            }
            if (powerUI.mInVrMode) {
                return;
            }
            powerUI.getClass();
            throw null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes6.dex */
    final class UsbThermalEventListener extends IThermalEventListener.Stub {
        public UsbThermalEventListener() {
        }

        public void notifyThrottling(Temperature temperature) {
            if (temperature.getStatus() < 5) {
                return;
            }
            PowerUI powerUI = PowerUI.this;
            boolean z = PowerUI.DEBUG;
            powerUI.getClass();
            throw null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface WarningsUI {
    }

    public PowerUI(Context context, BroadcastDispatcher broadcastDispatcher, CommandQueue commandQueue, IVrManager iVrManager, WarningsUI warningsUI, EnhancedEstimates enhancedEstimates, WakefulnessLifecycle wakefulnessLifecycle, PowerManager powerManager, UserTracker userTracker, WindowManager windowManager) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mWakefulnessObserver = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass2;
        this.mVrStateCallbacks = new IVrStateCallbacks.Stub() { // from class: com.android.systemui.power.PowerUI.3
            public void onVrStateChanged(boolean z) {
                PowerUI.this.mInVrMode = z;
            }
        };
        this.mContext = context;
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mCommandQueue = commandQueue;
        this.mVrManager = iVrManager;
        this.mEnhancedEstimates = enhancedEstimates;
        this.mPowerManager = powerManager;
        this.mWakefulnessLifecycle = wakefulnessLifecycle;
        this.mUserTracker = userTracker;
        this.mWindowManager = windowManager;
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void dismissInattentiveSleepWarning(boolean z) {
        InattentiveSleepWarningView inattentiveSleepWarningView = this.mOverlayView;
        if (inattentiveSleepWarningView == null || inattentiveSleepWarningView.getParent() == null) {
            return;
        }
        inattentiveSleepWarningView.mDismissing = true;
        if (!z) {
            inattentiveSleepWarningView.setVisibility(4);
            inattentiveSleepWarningView.mWindowManager.removeView(inattentiveSleepWarningView);
            return;
        }
        Animator animator = inattentiveSleepWarningView.mFadeOutAnimator;
        Objects.requireNonNull(animator);
        InattentiveSleepWarningView$$ExternalSyntheticLambda1 inattentiveSleepWarningView$$ExternalSyntheticLambda1 = new InattentiveSleepWarningView$$ExternalSyntheticLambda1();
        inattentiveSleepWarningView$$ExternalSyntheticLambda1.f$0 = animator;
        VarHandle.storeStoreFence();
        inattentiveSleepWarningView.postOnAnimation(inattentiveSleepWarningView$$ExternalSyntheticLambda1);
    }

    @VisibleForTesting
    public synchronized void doSkinThermalEventListenerRegistration() {
        boolean z;
        boolean zRegisterThermalEventListenerWithType;
        boolean z2;
        try {
            z = this.mEnableSkinTemperatureWarning;
            zRegisterThermalEventListenerWithType = false;
            z2 = Settings.Global.getInt(this.mContext.getContentResolver(), "show_temperature_warning", this.mContext.getResources().getInteger(R.integer.config_showTemperatureWarning)) != 0;
            this.mEnableSkinTemperatureWarning = z2;
        } catch (RemoteException e) {
            Slog.e("PowerUI", "Exception while (un)registering skin thermal event listener.", e);
        } finally {
        }
        if (z2 != z) {
            if (this.mSkinThermalEventListener == null) {
                this.mSkinThermalEventListener = new SkinThermalEventListener();
            }
            if (this.mThermalService == null) {
                this.mThermalService = IThermalService.Stub.asInterface(ServiceManager.getService("thermalservice"));
            }
            boolean z3 = this.mEnableSkinTemperatureWarning;
            IThermalService iThermalService = this.mThermalService;
            zRegisterThermalEventListenerWithType = z3 ? iThermalService.registerThermalEventListenerWithType(this.mSkinThermalEventListener, 3) : iThermalService.unregisterThermalEventListener(this.mSkinThermalEventListener);
            if (!zRegisterThermalEventListenerWithType) {
                this.mEnableSkinTemperatureWarning = !this.mEnableSkinTemperatureWarning;
                Slog.e("PowerUI", "Failed to register or unregister skin thermal event listener.");
            }
        }
    }

    @VisibleForTesting
    public synchronized void doUsbThermalEventListenerRegistration() {
        boolean z;
        boolean zRegisterThermalEventListenerWithType;
        boolean z2;
        try {
            z = this.mEnableUsbTemperatureAlarm;
            zRegisterThermalEventListenerWithType = false;
            z2 = Settings.Global.getInt(this.mContext.getContentResolver(), "show_usb_temperature_alarm", this.mContext.getResources().getInteger(R.integer.config_showUsbPortAlarm)) != 0;
            this.mEnableUsbTemperatureAlarm = z2;
        } catch (RemoteException e) {
            Slog.e("PowerUI", "Exception while (un)registering usb thermal event listener.", e);
        } finally {
        }
        if (z2 != z) {
            if (this.mUsbThermalEventListener == null) {
                this.mUsbThermalEventListener = new UsbThermalEventListener();
            }
            if (this.mThermalService == null) {
                this.mThermalService = IThermalService.Stub.asInterface(ServiceManager.getService("thermalservice"));
            }
            boolean z3 = this.mEnableUsbTemperatureAlarm;
            IThermalService iThermalService = this.mThermalService;
            zRegisterThermalEventListenerWithType = z3 ? iThermalService.registerThermalEventListenerWithType(this.mUsbThermalEventListener, 4) : iThermalService.unregisterThermalEventListener(this.mUsbThermalEventListener);
            if (!zRegisterThermalEventListenerWithType) {
                this.mEnableUsbTemperatureAlarm = !this.mEnableUsbTemperatureAlarm;
                Slog.e("PowerUI", "Failed to register or unregister usb thermal event listener.");
            }
        }
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.print("mLowBatteryAlertCloseLevel=");
        printWriter.println(this.mLowBatteryAlertCloseLevel);
        printWriter.print("mLowBatteryReminderLevels=");
        printWriter.println(Arrays.toString(this.mLowBatteryReminderLevels));
        printWriter.print("mBatteryLevel=");
        printWriter.println(Integer.toString(this.mBatteryLevel));
        printWriter.print("mBatteryStatus=");
        printWriter.println(Integer.toString(this.mBatteryStatus));
        printWriter.print("mPlugType=");
        printWriter.println(Integer.toString(this.mPlugType));
        printWriter.print("mInvalidCharger=");
        printWriter.println(Integer.toString(this.mInvalidCharger));
        printWriter.print("mScreenOffTime=");
        printWriter.print(this.mScreenOffTime);
        if (this.mScreenOffTime >= 0) {
            printWriter.print(" (");
            printWriter.print(SystemClock.elapsedRealtime() - this.mScreenOffTime);
            printWriter.print(" ago)");
        }
        printWriter.println();
        printWriter.print("soundTimeout=");
        printWriter.println(Settings.Global.getInt(this.mContext.getContentResolver(), "low_battery_sound_timeout", 0));
        printWriter.print("bucket: ");
        printWriter.println(Integer.toString(findBatteryLevelBucket(this.mBatteryLevel)));
        printWriter.print("mEnableSkinTemperatureWarning=");
        printWriter.println(this.mEnableSkinTemperatureWarning);
        printWriter.print("mEnableUsbTemperatureAlarm=");
        printWriter.println(this.mEnableUsbTemperatureAlarm);
        throw null;
    }

    public final int findBatteryLevelBucket(int i) {
        if (i >= this.mLowBatteryAlertCloseLevel) {
            return 1;
        }
        int[] iArr = this.mLowBatteryReminderLevels;
        if (i > iArr[0]) {
            return 0;
        }
        for (int length = iArr.length - 1; length >= 0; length--) {
            if (i <= iArr[length]) {
                return (-1) - length;
            }
        }
        a$$ExternalSyntheticBUOutline0.m("not possible!");
        return 0;
    }

    @VisibleForTesting
    public void maybeShowHybridWarning(BatteryStateSnapshot batteryStateSnapshot, BatteryStateSnapshot batteryStateSnapshot2) {
        int batteryLevel = batteryStateSnapshot.getBatteryLevel();
        boolean z = DEBUG;
        if (batteryLevel >= 30) {
            this.mLowWarningShownThisChargeCycle = false;
            this.mSevereWarningShownThisChargeCycle = false;
            if (z) {
                Slog.d("PowerUI", "Charge cycle reset! Can show warnings again");
            }
        }
        if (batteryStateSnapshot.getBucket() == batteryStateSnapshot2.getBucket()) {
            batteryStateSnapshot2.getPlugged();
        }
        if (shouldShowHybridWarning(batteryStateSnapshot)) {
            throw null;
        }
        if (shouldDismissHybridWarning(batteryStateSnapshot)) {
            if (!z) {
                throw null;
            }
            Slog.d("PowerUI", "Dismissing warning");
            throw null;
        }
        if (!z) {
            throw null;
        }
        Slog.d("PowerUI", "Updating warning");
        throw null;
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        if ((this.mLastConfiguration.updateFrom(configuration) & 3) != 0) {
            PowerUI$$ExternalSyntheticLambda0 powerUI$$ExternalSyntheticLambda0 = new PowerUI$$ExternalSyntheticLambda0(0);
            powerUI$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.mHandler.post(powerUI$$ExternalSyntheticLambda0);
        }
    }

    @VisibleForTesting
    public Estimate refreshEstimateIfNeeded() {
        Estimate estimate = this.mEnhancedEstimates.getEstimate();
        if (DEBUG) {
            Slog.d("PowerUI", "updated estimate: " + estimate.getEstimateMillis());
        }
        return estimate;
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

    @VisibleForTesting
    public boolean shouldDismissHybridWarning(BatteryStateSnapshot batteryStateSnapshot) {
        return batteryStateSnapshot.getPlugged() || batteryStateSnapshot.getBatteryLevel() > batteryStateSnapshot.getLowLevelThreshold();
    }

    @VisibleForTesting
    public boolean shouldDismissLowBatteryWarning(BatteryStateSnapshot batteryStateSnapshot, BatteryStateSnapshot batteryStateSnapshot2) {
        batteryStateSnapshot.getClass();
        if (batteryStateSnapshot.getPlugged()) {
            return true;
        }
        return batteryStateSnapshot.getBucket() > batteryStateSnapshot2.getBucket() && batteryStateSnapshot.getBucket() > 0;
    }

    @VisibleForTesting
    public boolean shouldShowHybridWarning(BatteryStateSnapshot batteryStateSnapshot) {
        if (batteryStateSnapshot.getPlugged() || batteryStateSnapshot.getBatteryStatus() == 1) {
            StringBuilder sb = new StringBuilder("can't show warning due to - plugged: ");
            sb.append(batteryStateSnapshot.getPlugged());
            sb.append(" status unknown: ");
            sb.append(batteryStateSnapshot.getBatteryStatus() == 1);
            Slog.d("PowerUI", sb.toString());
            return false;
        }
        boolean z = (!this.mLowWarningShownThisChargeCycle && batteryStateSnapshot.getBatteryLevel() <= batteryStateSnapshot.getLowLevelThreshold()) || (!this.mSevereWarningShownThisChargeCycle && batteryStateSnapshot.getBatteryLevel() <= batteryStateSnapshot.getSevereLevelThreshold());
        if (DEBUG) {
            StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("Enhanced trigger is: ", "\nwith battery snapshot: mLowWarningShownThisChargeCycle: ", z);
            sbM.append(this.mLowWarningShownThisChargeCycle);
            sbM.append(" mSevereWarningShownThisChargeCycle: ");
            sbM.append(this.mSevereWarningShownThisChargeCycle);
            sbM.append(OplusKeyguardSimInputViewController.LINE_BREAKS);
            sbM.append(batteryStateSnapshot.toString());
            Slog.d("PowerUI", sbM.toString());
        }
        return z;
    }

    @VisibleForTesting
    public boolean shouldShowLowBatteryWarning(BatteryStateSnapshot batteryStateSnapshot, BatteryStateSnapshot batteryStateSnapshot2) {
        if (batteryStateSnapshot.getPlugged()) {
            return false;
        }
        return (batteryStateSnapshot.getBucket() < batteryStateSnapshot2.getBucket() || batteryStateSnapshot2.getPlugged()) && batteryStateSnapshot.getBucket() < 0 && batteryStateSnapshot.getBatteryStatus() != 1;
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void showInattentiveSleepWarning() {
        if (this.mOverlayView == null) {
            this.mOverlayView = new InattentiveSleepWarningView(this.mContext, this.mWindowManager);
        }
        InattentiveSleepWarningView inattentiveSleepWarningView = this.mOverlayView;
        if (inattentiveSleepWarningView.getParent() != null) {
            if (inattentiveSleepWarningView.mFadeOutAnimator.isStarted()) {
                inattentiveSleepWarningView.mFadeOutAnimator.cancel();
                return;
            }
            return;
        }
        inattentiveSleepWarningView.setAlpha(1.0f);
        inattentiveSleepWarningView.setVisibility(0);
        WindowManager windowManager = inattentiveSleepWarningView.mWindowManager;
        IBinder iBinder = inattentiveSleepWarningView.mWindowToken;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2006, 256, -3);
        layoutParams.privateFlags |= 16;
        layoutParams.setTitle("InattentiveSleepWarning");
        layoutParams.token = iBinder;
        windowManager.addView(inattentiveSleepWarningView, layoutParams);
        inattentiveSleepWarningView.announceForAccessibility(inattentiveSleepWarningView.getContext().getString(R.string.inattentive_sleep_warning_message));
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() throws Resources.NotFoundException, Settings.SettingNotFoundException {
        Intent intentRegisterReceiver;
        this.mScreenOffTime = this.mPowerManager.isScreenOn() ? -1L : SystemClock.elapsedRealtime();
        this.mLastConfiguration.setTo(this.mContext.getResources().getConfiguration());
        Handler handler = this.mHandler;
        final int i = 0;
        ContentObserver contentObserver = new ContentObserver(this, handler) { // from class: com.android.systemui.power.PowerUI.4
            public final /* synthetic */ PowerUI this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) throws Resources.NotFoundException {
                switch (i) {
                    case 0:
                        this.this$0.updateBatteryWarningLevels();
                        break;
                    case 1:
                        this.this$0.doSkinThermalEventListenerRegistration();
                        break;
                    default:
                        this.this$0.doUsbThermalEventListenerRegistration();
                        break;
                }
            }
        };
        ContentResolver contentResolver = this.mContext.getContentResolver();
        int i2 = -1;
        contentResolver.registerContentObserver(Settings.Global.getUriFor("low_power_trigger_level"), false, contentObserver, -1);
        updateBatteryWarningLevels();
        Receiver receiver = this.mReceiver;
        receiver.getClass();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
        intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
        PowerUI powerUI = PowerUI.this;
        powerUI.mBroadcastDispatcher.registerReceiverWithHandler(receiver, intentFilter, powerUI.mHandler);
        if (!receiver.mHasReceivedBattery && (intentRegisterReceiver = PowerUI.this.mContext.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"))) != null) {
            receiver.onReceive(PowerUI.this.mContext, intentRegisterReceiver);
        }
        this.mUserTracker.addCallback(this.mUserChangedCallback, this.mContext.getMainExecutor());
        this.mWakefulnessLifecycle.addObserver(this.mWakefulnessObserver);
        int i3 = this.mContext.getSharedPreferences("powerui_prefs", 0).getInt("boot_count", -1);
        try {
            i2 = Settings.Global.getInt(this.mContext.getContentResolver(), "boot_count");
        } catch (Settings.SettingNotFoundException unused) {
            Slog.e("PowerUI", "Failed to read system boot count from Settings.Global.BOOT_COUNT");
        }
        if (i2 > i3) {
            this.mContext.getSharedPreferences("powerui_prefs", 0).edit().putInt("boot_count", i2).apply();
            if (this.mPowerManager.getLastShutdownReason() == 4) {
                throw null;
            }
        }
        final int i4 = 1;
        contentResolver.registerContentObserver(Settings.Global.getUriFor("show_temperature_warning"), false, new ContentObserver(this, handler) { // from class: com.android.systemui.power.PowerUI.4
            public final /* synthetic */ PowerUI this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) throws Resources.NotFoundException {
                switch (i4) {
                    case 0:
                        this.this$0.updateBatteryWarningLevels();
                        break;
                    case 1:
                        this.this$0.doSkinThermalEventListenerRegistration();
                        break;
                    default:
                        this.this$0.doUsbThermalEventListenerRegistration();
                        break;
                }
            }
        });
        final int i5 = 2;
        contentResolver.registerContentObserver(Settings.Global.getUriFor("show_usb_temperature_alarm"), false, new ContentObserver(this, handler) { // from class: com.android.systemui.power.PowerUI.4
            public final /* synthetic */ PowerUI this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) throws Resources.NotFoundException {
                switch (i5) {
                    case 0:
                        this.this$0.updateBatteryWarningLevels();
                        break;
                    case 1:
                        this.this$0.doSkinThermalEventListenerRegistration();
                        break;
                    default:
                        this.this$0.doUsbThermalEventListenerRegistration();
                        break;
                }
            }
        });
        doSkinThermalEventListenerRegistration();
        doUsbThermalEventListenerRegistration();
        this.mCommandQueue.addCallback((CommandQueue.Callbacks) this);
        IVrManager iVrManager = this.mVrManager;
        if (iVrManager != null) {
            try {
                iVrManager.registerListener(this.mVrStateCallbacks);
            } catch (RemoteException e) {
                Slog.e("PowerUI", "Failed to register VR mode state listener: " + e);
            }
        }
    }

    public final void updateBatteryWarningLevels() throws Resources.NotFoundException {
        int integer = this.mContext.getResources().getInteger(android.R.integer.config_defaultRefreshRate);
        int integer2 = this.mContext.getResources().getInteger(android.R.integer.config_notificationsBatteryLowARGB);
        if (integer2 < integer) {
            integer2 = integer;
        }
        int[] iArr = this.mLowBatteryReminderLevels;
        iArr[0] = integer2;
        iArr[1] = integer;
        this.mLowBatteryAlertCloseLevel = this.mContext.getResources().getInteger(android.R.integer.config_notificationsBatteryLedOn) + integer2;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.power.PowerUI$2, reason: invalid class name */
    public final class AnonymousClass2 implements UserTracker.Callback {
        public /* synthetic */ PowerUI this$0;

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
            boolean z = PowerUI.DEBUG;
            throw null;
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
            super.onUserChanging(i, context);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
            super.onUserChanging(i, context, runnable);
        }
    }
}
