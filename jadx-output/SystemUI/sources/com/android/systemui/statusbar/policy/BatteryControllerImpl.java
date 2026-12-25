package com.android.systemui.statusbar.policy;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.icu.text.DateFormat;
import android.icu.text.MeasureFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.PowerManager;
import com.android.internal.annotations.VisibleForTesting;
import com.android.settingslib.Utils;
import com.android.settingslib.fuelgauge.BatterySaverUtils;
import com.android.settingslib.fuelgauge.Estimate;
import com.android.settingslib.utils.StringUtil;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.power.EnhancedEstimates;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.util.DumpUtilsKt;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import com.oplusos.systemui.common.battery.OplusBatteryController;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class BatteryControllerImpl extends BroadcastReceiver implements BatteryController, Dumpable {
    public boolean mAodPowerSave;
    public final Handler mBgHandler;
    public final BroadcastDispatcher mBroadcastDispatcher;
    public boolean mCharged;
    public boolean mCharging;
    public final Context mContext;
    public final DemoModeController mDemoModeController;
    public final DumpManager mDumpManager;
    public Estimate mEstimate;
    public final EnhancedEstimates mEstimates;
    public int mLevel;
    public final BatteryControllerLogger mLogger;
    public final Handler mMainHandler;
    public int mPluggedChargingSource;
    public boolean mPluggedIn;
    public final PowerManager mPowerManager;
    public boolean mPowerSave;
    public boolean mWirelessCharging;
    public final ArrayList mChangeCallbacks = new ArrayList();
    public final ArrayList mFetchCallbacks = new ArrayList();
    public boolean mStateUnknown = false;
    public boolean mIsBatteryDefender = false;
    public boolean mIsIncompatibleCharging = false;
    public boolean mTestMode = false;

    @VisibleForTesting
    boolean mHasReceivedBattery = false;
    public final Object mEstimateLock = new Object();
    public boolean mFetchingEstimate = false;
    public final OplusBatteryController mBatteryControllerExt = OplusBatteryController.getInstance();
    public final AtomicReference mPowerSaverStartExpandable = new AtomicReference();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.policy.BatteryControllerImpl$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 implements Runnable {
        public int mCurrentLevel;
        public int mIncrement;
        public int mSavedLevel;
        public boolean mSavedPluggedIn;
        public Intent mTestIntent;
        public /* synthetic */ BatteryControllerImpl this$0;
        public /* synthetic */ Context val$context;

        @Override // java.lang.Runnable
        public final void run() {
            int i = this.mCurrentLevel;
            if (i < 0) {
                this.this$0.mLogger.logExitTestMode();
                this.this$0.mTestMode = false;
                this.mTestIntent.putExtra("level", this.mSavedLevel);
                this.mTestIntent.putExtra("plugged", this.mSavedPluggedIn);
                this.mTestIntent.putExtra("testmode", false);
            } else {
                this.mTestIntent.putExtra("level", i);
                this.mTestIntent.putExtra("plugged", this.mIncrement > 0 ? 1 : 0);
                this.mTestIntent.putExtra("testmode", true);
            }
            this.val$context.sendBroadcast(this.mTestIntent);
            BatteryControllerImpl batteryControllerImpl = this.this$0;
            if (batteryControllerImpl.mTestMode) {
                int i2 = this.mCurrentLevel;
                int i3 = this.mIncrement;
                int i4 = i2 + i3;
                this.mCurrentLevel = i4;
                if (i4 == 100) {
                    this.mIncrement = i3 * (-1);
                }
                batteryControllerImpl.mMainHandler.postDelayed(this, 200L);
            }
        }
    }

    @VisibleForTesting
    public BatteryControllerImpl(Context context, EnhancedEstimates enhancedEstimates, PowerManager powerManager, BroadcastDispatcher broadcastDispatcher, DemoModeController demoModeController, DumpManager dumpManager, BatteryControllerLogger batteryControllerLogger, Handler handler, Handler handler2) {
        this.mContext = context;
        this.mMainHandler = handler;
        this.mBgHandler = handler2;
        this.mPowerManager = powerManager;
        this.mEstimates = enhancedEstimates;
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mDemoModeController = demoModeController;
        this.mDumpManager = dumpManager;
        this.mLogger = batteryControllerLogger;
        batteryControllerLogger.logBatteryControllerInstance(this);
    }

    private void setPowerSave(boolean z) {
        if (z == this.mPowerSave) {
            return;
        }
        this.mPowerSave = z;
        this.mAodPowerSave = this.mPowerManager.getPowerSaveState(14).batterySaverEnabled;
        this.mLogger.logPowerSaveChangedCallback(this.mPowerSave);
        BatteryControllerImpl$$ExternalSyntheticLambda1 batteryControllerImpl$$ExternalSyntheticLambda1 = new BatteryControllerImpl$$ExternalSyntheticLambda1(1);
        batteryControllerImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        dispatchSafeChange(batteryControllerImpl$$ExternalSyntheticLambda1);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        BatteryController.BatteryStateChangeCallback batteryStateChangeCallback = (BatteryController.BatteryStateChangeCallback) obj;
        synchronized (this.mChangeCallbacks) {
            this.mChangeCallbacks.add(batteryStateChangeCallback);
        }
        if (this.mHasReceivedBattery) {
            batteryStateChangeCallback.onBatteryLevelChanged(this.mLevel, this.mPluggedIn, this.mCharging);
            batteryStateChangeCallback.onPowerSaveChanged(this.mPowerSave);
            batteryStateChangeCallback.onBatteryUnknownStateChanged(this.mStateUnknown);
            batteryStateChangeCallback.onWirelessChargingChanged(this.mWirelessCharging);
            batteryStateChangeCallback.onIsBatteryDefenderChanged(this.mIsBatteryDefender);
            batteryStateChangeCallback.onIsIncompatibleChargingChanged(this.mIsIncompatibleCharging);
        }
    }

    @Override // com.android.systemui.demomode.DemoMode
    public final List demoCommands() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("battery");
        return arrayList;
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void dispatchDemoCommand(String str, Bundle bundle) {
        if (this.mDemoModeController.isInDemoMode) {
            String string = bundle.getString("level");
            String string2 = bundle.getString("plugged");
            String string3 = bundle.getString("powersave");
            String string4 = bundle.getString("present");
            String string5 = bundle.getString("defender");
            String string6 = bundle.getString("incompatible");
            int i = 0;
            if (string != null) {
                this.mLevel = Math.min(Math.max(Integer.parseInt(string), 0), 100);
            }
            if (string2 != null) {
                this.mPluggedIn = Boolean.parseBoolean(string2);
            }
            int i2 = 1;
            if (string3 != null) {
                boolean zEquals = string3.equals("true");
                this.mPowerSave = zEquals;
                this.mLogger.logPowerSaveChangedCallback(zEquals);
                BatteryControllerImpl$$ExternalSyntheticLambda1 batteryControllerImpl$$ExternalSyntheticLambda1 = new BatteryControllerImpl$$ExternalSyntheticLambda1(i2);
                batteryControllerImpl$$ExternalSyntheticLambda1.f$0 = this;
                VarHandle.storeStoreFence();
                dispatchSafeChange(batteryControllerImpl$$ExternalSyntheticLambda1);
            }
            if (string4 != null) {
                boolean zEquals2 = true ^ string4.equals("true");
                this.mStateUnknown = zEquals2;
                this.mLogger.logBatteryUnknownStateChangedCallback(zEquals2);
                BatteryControllerImpl$$ExternalSyntheticLambda1 batteryControllerImpl$$ExternalSyntheticLambda12 = new BatteryControllerImpl$$ExternalSyntheticLambda1(i);
                batteryControllerImpl$$ExternalSyntheticLambda12.f$0 = this;
                VarHandle.storeStoreFence();
                dispatchSafeChange(batteryControllerImpl$$ExternalSyntheticLambda12);
            }
            if (string5 != null) {
                this.mIsBatteryDefender = string5.equals("true");
                BatteryControllerImpl$$ExternalSyntheticLambda1 batteryControllerImpl$$ExternalSyntheticLambda13 = new BatteryControllerImpl$$ExternalSyntheticLambda1(5);
                batteryControllerImpl$$ExternalSyntheticLambda13.f$0 = this;
                VarHandle.storeStoreFence();
                dispatchSafeChange(batteryControllerImpl$$ExternalSyntheticLambda13);
            }
            if (string6 != null) {
                this.mIsIncompatibleCharging = string6.equals("true");
                BatteryControllerImpl$$ExternalSyntheticLambda1 batteryControllerImpl$$ExternalSyntheticLambda14 = new BatteryControllerImpl$$ExternalSyntheticLambda1(3);
                batteryControllerImpl$$ExternalSyntheticLambda14.f$0 = this;
                VarHandle.storeStoreFence();
                dispatchSafeChange(batteryControllerImpl$$ExternalSyntheticLambda14);
            }
            fireBatteryLevelChanged();
        }
    }

    public final void dispatchSafeChange(Consumer consumer) {
        ArrayList arrayList;
        synchronized (this.mChangeCallbacks) {
            arrayList = new ArrayList(this.mChangeCallbacks);
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            consumer.accept((BatteryController.BatteryStateChangeCallback) arrayList.get(i));
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        PrintWriter printWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        printWriterAsIndenting.println("BatteryController state:");
        printWriterAsIndenting.increaseIndent();
        printWriterAsIndenting.print("mHasReceivedBattery=");
        printWriterAsIndenting.println(this.mHasReceivedBattery);
        printWriterAsIndenting.print("mLevel=");
        printWriterAsIndenting.println(this.mLevel);
        printWriterAsIndenting.print("mPluggedIn=");
        printWriterAsIndenting.println(this.mPluggedIn);
        printWriterAsIndenting.print("mCharging=");
        printWriterAsIndenting.println(this.mCharging);
        printWriterAsIndenting.print("mCharged=");
        printWriterAsIndenting.println(this.mCharged);
        printWriterAsIndenting.print("mIsBatteryDefender=");
        printWriterAsIndenting.println(this.mIsBatteryDefender);
        printWriterAsIndenting.print("mIsIncompatibleCharging=");
        printWriterAsIndenting.println(this.mIsIncompatibleCharging);
        printWriterAsIndenting.print("mPowerSave=");
        printWriterAsIndenting.println(this.mPowerSave);
        printWriterAsIndenting.print("mStateUnknown=");
        printWriterAsIndenting.println(this.mStateUnknown);
        printWriterAsIndenting.println("Callbacks:------------------");
        printWriterAsIndenting.increaseIndent();
        synchronized (this.mChangeCallbacks) {
            try {
                int size = this.mChangeCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((BatteryController.BatteryStateChangeCallback) this.mChangeCallbacks.get(i)).dump(printWriterAsIndenting, strArr);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriterAsIndenting.decreaseIndent();
        printWriterAsIndenting.println("------------------");
    }

    public final void fireBatteryLevelChanged() {
        this.mLogger.logBatteryLevelChangedCallback(this.mLevel, this.mPluggedIn, this.mCharging);
        BatteryControllerImpl$$ExternalSyntheticLambda1 batteryControllerImpl$$ExternalSyntheticLambda1 = new BatteryControllerImpl$$ExternalSyntheticLambda1(4);
        batteryControllerImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        dispatchSafeChange(batteryControllerImpl$$ExternalSyntheticLambda1);
    }

    public final String generateTimeRemainingString() {
        synchronized (this.mEstimateLock) {
            try {
                Estimate estimate = this.mEstimate;
                String string = null;
                if (estimate == null) {
                    return null;
                }
                Context context = this.mContext;
                long estimateMillis = estimate.getEstimateMillis();
                if (estimateMillis > 0) {
                    if (estimateMillis <= 86400000) {
                        long jAbs = Math.abs(System.currentTimeMillis() + estimateMillis);
                        long jAbs2 = Math.abs(900000L);
                        long j = jAbs % jAbs2;
                        string = context.getString(R.string.power_discharge_by_only_short, DateFormat.getInstanceForSkeleton(android.text.format.DateFormat.getTimeFormatString(context)).format(Date.from(Instant.ofEpochMilli(j < jAbs2 / 2 ? jAbs - j : (jAbs - j) + jAbs2))));
                    } else {
                        long jAbs3 = Math.abs(estimateMillis);
                        long jAbs4 = Math.abs(3600000L);
                        string = context.getString(R.string.power_remaining_duration_only_short, StringUtil.formatElapsedTime(context, jAbs3 % jAbs4 < jAbs4 / 2 ? jAbs3 - r7 : (jAbs3 - r7) + jAbs4, false, MeasureFormat.FormatWidth.SHORT));
                    }
                }
                return string;
            } finally {
            }
        }
    }

    @Override // com.android.systemui.statusbar.policy.BatteryController
    public WeakReference<Expandable> getLastPowerSaverStartExpandable() {
        return (WeakReference) this.mPowerSaverStartExpandable.get();
    }

    @VisibleForTesting
    public boolean isBatteryDefender() {
        return this.mIsBatteryDefender;
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void onDemoModeFinished() {
        registerReceiver$3();
        updatePowerSave();
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void onDemoModeStarted() {
        this.mBroadcastDispatcher.unregisterReceiver(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        this.mLogger.logIntentReceived(action);
        Object[] objArr = 0;
        if (!action.equals("android.intent.action.BATTERY_CHANGED")) {
            if (action.equals("android.os.action.POWER_SAVE_MODE_CHANGED")) {
                updatePowerSave();
                return;
            }
            if (action.equals("android.hardware.usb.action.USB_PORT_COMPLIANCE_CHANGED")) {
                boolean zContainsIncompatibleChargers = Utils.containsIncompatibleChargers(this.mContext, "BatteryController");
                if (zContainsIncompatibleChargers != this.mIsIncompatibleCharging) {
                    this.mIsIncompatibleCharging = zContainsIncompatibleChargers;
                    BatteryControllerImpl$$ExternalSyntheticLambda1 batteryControllerImpl$$ExternalSyntheticLambda1 = new BatteryControllerImpl$$ExternalSyntheticLambda1(3);
                    batteryControllerImpl$$ExternalSyntheticLambda1.f$0 = this;
                    VarHandle.storeStoreFence();
                    dispatchSafeChange(batteryControllerImpl$$ExternalSyntheticLambda1);
                    return;
                }
                return;
            }
            if (!action.equals("com.android.systemui.BATTERY_LEVEL_TEST")) {
                if (this.mBatteryControllerExt.handleBroadcast(intent)) {
                    fireBatteryLevelChanged();
                    return;
                }
                return;
            }
            this.mLogger.logEnterTestMode();
            this.mTestMode = true;
            Handler handler = this.mMainHandler;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            anonymousClass1.val$context = context;
            anonymousClass1.mCurrentLevel = 0;
            anonymousClass1.mIncrement = 1;
            anonymousClass1.mSavedLevel = this.mLevel;
            anonymousClass1.mSavedPluggedIn = this.mPluggedIn;
            anonymousClass1.mTestIntent = new Intent("android.intent.action.BATTERY_CHANGED");
            VarHandle.storeStoreFence();
            handler.post(anonymousClass1);
            return;
        }
        this.mLogger.logBatteryChangedIntent(intent);
        if (this.mTestMode && !intent.getBooleanExtra("testmode", false)) {
            this.mLogger.logBatteryChangedSkipBecauseTest();
            return;
        }
        this.mHasReceivedBattery = true;
        this.mLevel = (int) ((intent.getIntExtra("level", 0) * 100.0f) / intent.getIntExtra(SurfaceAnimValueHolder.PROPERTY_SCALE, 100));
        int i = this.mPluggedChargingSource;
        int intExtra = intent.getIntExtra("plugged", 0);
        this.mPluggedChargingSource = intExtra;
        this.mPluggedIn = intExtra != 0;
        int i2 = 5;
        this.mCharged = intent.getIntExtra("status", 1) == 5;
        this.mBatteryControllerExt.handleBroadcast(intent);
        boolean charging = this.mBatteryControllerExt.getCharging();
        this.mCharging = charging;
        if (this.mWirelessCharging != (charging && intent.getIntExtra("plugged", 0) == 4)) {
            this.mWirelessCharging = !this.mWirelessCharging;
            synchronized (this.mChangeCallbacks) {
                ArrayList arrayList = this.mChangeCallbacks;
                BatteryControllerImpl$$ExternalSyntheticLambda1 batteryControllerImpl$$ExternalSyntheticLambda12 = new BatteryControllerImpl$$ExternalSyntheticLambda1(2);
                batteryControllerImpl$$ExternalSyntheticLambda12.f$0 = this;
                VarHandle.storeStoreFence();
                arrayList.forEach(batteryControllerImpl$$ExternalSyntheticLambda12);
            }
        }
        boolean z = !intent.getBooleanExtra("present", true);
        if (z != this.mStateUnknown) {
            this.mStateUnknown = z;
            this.mLogger.logBatteryUnknownStateChangedCallback(z);
            BatteryControllerImpl$$ExternalSyntheticLambda1 batteryControllerImpl$$ExternalSyntheticLambda13 = new BatteryControllerImpl$$ExternalSyntheticLambda1(objArr == true ? 1 : 0);
            batteryControllerImpl$$ExternalSyntheticLambda13.f$0 = this;
            VarHandle.storeStoreFence();
            dispatchSafeChange(batteryControllerImpl$$ExternalSyntheticLambda13);
        }
        boolean z2 = intent.getIntExtra("android.os.extra.CHARGING_STATUS", 1) == 4;
        if (z2 != this.mIsBatteryDefender) {
            this.mIsBatteryDefender = z2;
            BatteryControllerImpl$$ExternalSyntheticLambda1 batteryControllerImpl$$ExternalSyntheticLambda14 = new BatteryControllerImpl$$ExternalSyntheticLambda1(i2);
            batteryControllerImpl$$ExternalSyntheticLambda14.f$0 = this;
            VarHandle.storeStoreFence();
            dispatchSafeChange(batteryControllerImpl$$ExternalSyntheticLambda14);
        }
        if (this.mPluggedChargingSource != i) {
            updatePowerSave();
        }
        fireBatteryLevelChanged();
    }

    public final void registerReceiver$3() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
        intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
        intentFilter.addAction("com.android.systemui.BATTERY_LEVEL_TEST");
        intentFilter.addAction("android.hardware.usb.action.USB_PORT_COMPLIANCE_CHANGED");
        this.mBroadcastDispatcher.registerReceiver(this, intentFilter);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        BatteryController.BatteryStateChangeCallback batteryStateChangeCallback = (BatteryController.BatteryStateChangeCallback) obj;
        synchronized (this.mChangeCallbacks) {
            this.mChangeCallbacks.remove(batteryStateChangeCallback);
        }
    }

    public final void setPowerSaveMode(Expandable expandable, boolean z) {
        if (z) {
            this.mPowerSaverStartExpandable.set(new WeakReference(expandable));
        }
        BatterySaverUtils.setPowerSaveMode(this.mContext, z);
    }

    @Override // com.android.systemui.statusbar.policy.BatteryController
    public /* bridge */ /* synthetic */ void setReverseState(boolean z) {
        super.setReverseState(z);
    }

    public final void updatePowerSave() {
        setPowerSave(this.mPowerManager.isPowerSaveMode());
    }

    @Override // com.android.systemui.statusbar.policy.BatteryController
    public /* bridge */ /* synthetic */ void setPowerSaveMode(boolean z) {
        super.setPowerSaveMode(z);
    }
}
