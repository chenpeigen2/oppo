package com.oplus.systemui.keyguard.clock;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.provider.Settings;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.common.charge.OplusAddBatteryStatus;
import com.android.systemui.common.charge.OplusBatteryStatus;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.view.ClockExtraTextView$mCallback$1;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.battery.OplusBatteryController;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.observer.ObserverDispatcher;
import java.lang.invoke.VarHandle;
import java.text.NumberFormat;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ClockExtraTextController implements OplusBatteryController.IBatteryStateChanged {
    public static final Companion Companion = new Companion();
    private static final String NIGHT_CHARGING_PROTECTION = "charge_protection_current_state";
    private static final String TAG = "ClockExtraTextController";
    private final Context context;
    private BatteryController mBatteryController;
    public boolean mBatteryIsLow;
    private final KeyguardUpdateMonitorCallback mCallback;
    private ClockExtraTextCallback mCockExtraTextCallback;
    public boolean mIsChargingProtectionState;
    private KeyguardStateController mKeyguardStateController;
    private KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    private final ContentObserver mNightChargingProtectionObserver;
    private final WakefulnessLifecycle.Observer mWakefulnessObserver;
    private final Lazy mHandler$delegate = LazyKt__LazyJVMKt.lazy(new ClockExtraTextController$$ExternalSyntheticLambda0());
    private final WakefulnessLifecycle mWakefulnessLifecycle = (WakefulnessLifecycle) Dependency.sDependency.getDependencyInner(WakefulnessLifecycle.class);
    public int mBatteryLevel = -1;
    private OplusAddBatteryStatus oplusAddBatteryStatus = new OplusAddBatteryStatus();
    private final OplusBatteryController mBatteryControllerExt = OplusBatteryController.Companion.getInstance();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ClockExtraTextCallback {
        default void updateExtraTextInfo(String str) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.clock.ClockExtraTextController$updateExtraText$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ ClockExtraTextCallback $callback;
        public /* synthetic */ ClockExtraTextController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ((ClockExtraTextView$mCallback$1) this.$callback).updateExtraTextInfo(this.this$0.getChargeTextMsg());
        }
    }

    public ClockExtraTextController(Context context) {
        this.context = context;
        ClockExtraTextController$mWakefulnessObserver$1 clockExtraTextController$mWakefulnessObserver$1 = new ClockExtraTextController$mWakefulnessObserver$1();
        clockExtraTextController$mWakefulnessObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mWakefulnessObserver = clockExtraTextController$mWakefulnessObserver$1;
        ClockExtraTextController$mCallback$1 clockExtraTextController$mCallback$1 = new ClockExtraTextController$mCallback$1();
        clockExtraTextController$mCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCallback = clockExtraTextController$mCallback$1;
        final Handler handler = new Handler();
        this.mNightChargingProtectionObserver = new ContentObserver(handler) { // from class: com.oplus.systemui.keyguard.clock.ClockExtraTextController$mNightChargingProtectionObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                super.onChange(z);
                ClockExtraTextController clockExtraTextController = this.this$0;
                clockExtraTextController.mIsChargingProtectionState = clockExtraTextController.getCurrentChargeProtectionState();
                this.this$0.updateExtraText();
            }
        };
        this.mIsChargingProtectionState = getCurrentChargeProtectionState();
    }

    private final String getChargeInfo() {
        String string;
        OplusAddBatteryStatus oplusAddBatteryStatus = this.oplusAddBatteryStatus;
        if (!oplusAddBatteryStatus.isRealCharging() && !oplusAddBatteryStatus.isClockFullCharge() && !oplusAddBatteryStatus.isWirelessChargingReverse) {
            if (this.mBatteryIsLow && !this.oplusAddBatteryStatus.isHighOrLowTmpFull()) {
                OplusAddBatteryStatus oplusAddBatteryStatus2 = this.oplusAddBatteryStatus;
                if ((oplusAddBatteryStatus2.notifyCode & 512) == 0 && !oplusAddBatteryStatus2.isPluggin()) {
                    return getMContext().getString(R.string.keyguard_low_battery);
                }
            }
            return "";
        }
        if (this.oplusAddBatteryStatus.isClockFullCharge()) {
            return getMContext().getString(R.string.keyguard_charge_full);
        }
        if (this.oplusAddBatteryStatus.isWirelessChargingReverse) {
            return getMContext().getString(R.string.keyguard_wireless_reverse_charging);
        }
        if (this.mIsChargingProtectionState) {
            return getMContext().getString(R.string.night_charging_optimization_info);
        }
        String str = NumberFormat.getPercentInstance().format(this.mBatteryLevel / 100.0f);
        FlavorOneFeatureOption flavorOneFeatureOption = FlavorOneFeatureOption.INSTANCE;
        if (flavorOneFeatureOption.isShowRealmeCustomizedChargingAnimOrOPPOVfxAnim() && !flavorOneFeatureOption.isCfgFileExist("ChargingAnim_HuoYing.apk") && !flavorOneFeatureOption.isCfgFileExist("ChargingAnim_LuigiCocacola.apk")) {
            return getMContext().getString(R.string.keyguard_charging_progress, str);
        }
        str.getClass();
        OplusAddBatteryStatus oplusAddBatteryStatus3 = this.oplusAddBatteryStatus;
        if (oplusAddBatteryStatus3.isHeatStateActive) {
            string = getMContext().getString(R.string.arctic_mode_started);
        } else if (oplusAddBatteryStatus3.isWirelessVoocCharge()) {
            string = getMContext().getString(R.string.keyguard_charging_progress_airvooc, str);
        } else if (this.oplusAddBatteryStatus.isWirelessNormalCharge()) {
            string = getMContext().getString(R.string.keyguard_wireless_charging_progress, str);
        } else if (this.oplusAddBatteryStatus.isSuperVoocCharge150W()) {
            string = getMContext().getString(getVisibleNotification150WResId(), str);
        } else if (this.oplusAddBatteryStatus.isSuperVoocCharge()) {
            string = getMContext().getString(R.string.keyguard_charging_progress_supervooc, str);
        } else {
            int i = this.oplusAddBatteryStatus.chargerTechnology;
            string = i == 2 ? getMContext().getString(R.string.keyguard_charging_progress_vooc, str) : i == 1 ? getMContext().getString(R.string.keyguard_charging_progress_fastcharge, str) : getMContext().getString(R.string.keyguard_charging_progress, str);
        }
        string.getClass();
        KgdLogUtil.i(TAG, "getChargingStringByTechnology string=".concat(string));
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getChargeTextMsg() {
        try {
            return getChargeInfo();
        } catch (Exception e) {
            KgdLogUtil.e(TAG, "getChargeTextMsg charge info failed", e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getCurrentChargeProtectionState() {
        return Settings.System.getInt(getMContext().getContentResolver(), NIGHT_CHARGING_PROTECTION, 0) == 1;
    }

    private static /* synthetic */ void getMCallback$annotations() {
    }

    private final Context getMContext() {
        return this.context.getApplicationContext();
    }

    private final Handler getMHandler() {
        return (Handler) this.mHandler$delegate.getValue();
    }

    private static /* synthetic */ void getMKeyguardUpdateMonitor$annotations() {
    }

    private final int getVisibleNotification150WResId() {
        FlavorOneFeatureOption.INSTANCE.getClass();
        return (FlavorOneFeatureOption.sShowChargingWithUltraDart && KeyguardUtils.Companion.isChinese(getMContext())) ? R.string.keyguard_charging_progress_pps : R.string.keyguard_charging_progress_supervooc;
    }

    @Override // com.oplusos.systemui.common.battery.OplusBatteryController.IBatteryStateChanged
    public void onAdditionalBatteryStateChanged(OplusAddBatteryStatus oplusAddBatteryStatus) {
        boolean z = (this.oplusAddBatteryStatus.equal(oplusAddBatteryStatus) && this.oplusAddBatteryStatus.getLevel() == oplusAddBatteryStatus.getLevel()) ? false : true;
        int level = oplusAddBatteryStatus.getLevel();
        this.mBatteryLevel = level;
        this.mBatteryIsLow = level < 20;
        this.oplusAddBatteryStatus.deepClone(oplusAddBatteryStatus);
        if (z) {
            updateExtraText();
        }
    }

    @Override // com.oplusos.systemui.common.battery.OplusBatteryController.IBatteryStateChanged
    public final void onBatteryStateChanged(int i) {
        boolean z = this.mBatteryLevel != i;
        this.mBatteryLevel = i;
        this.mBatteryIsLow = i < 20;
        if (z) {
            updateExtraText();
        }
    }

    public final void setListening(ClockExtraTextCallback clockExtraTextCallback) {
        if (clockExtraTextCallback == null) {
            this.mCockExtraTextCallback = null;
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
            if (keyguardUpdateMonitor != null) {
                keyguardUpdateMonitor.removeCallback(this.mCallback);
            }
            WakefulnessLifecycle wakefulnessLifecycle = this.mWakefulnessLifecycle;
            if (wakefulnessLifecycle != null) {
                wakefulnessLifecycle.removeObserver(this.mWakefulnessObserver);
            }
            this.mBatteryControllerExt.unregisterIBatteryStateChanged(this);
            ObserverDispatcher.getInstance().unregisterObserver(this.mNightChargingProtectionObserver);
            return;
        }
        this.mCockExtraTextCallback = clockExtraTextCallback;
        this.mKeyguardStateController = (KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class);
        KeyguardUpdateMonitor keyguardUpdateMonitor2 = (KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class);
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor2;
        if (keyguardUpdateMonitor2 != null) {
            keyguardUpdateMonitor2.registerCallback(this.mCallback);
        }
        this.mBatteryController = (BatteryController) DependencyEx.sDependency.getDependency(BatteryController.class);
        this.mBatteryControllerExt.registerIBatteryStateChanged(this);
        this.mWakefulnessLifecycle.addObserver(this.mWakefulnessObserver);
        ObserverDispatcher.getInstance().registerObserver(Settings.System.getUriFor(NIGHT_CHARGING_PROTECTION), this.mNightChargingProtectionObserver, 0);
    }

    public final void updateExtraText() {
        KeyguardStateController keyguardStateController;
        if (this.mCockExtraTextCallback != null) {
            if (this.oplusAddBatteryStatus.isChargingForKeyguard() || this.mBatteryIsLow) {
                KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
                if ((keyguardUpdateMonitor == null || !keyguardUpdateMonitor.isKeyguardVisible$1()) && ((keyguardStateController = this.mKeyguardStateController) == null || !((KeyguardStateControllerImpl) keyguardStateController).mOccluded)) {
                    return;
                }
                ClockExtraTextCallback clockExtraTextCallback = this.mCockExtraTextCallback;
                Handler mHandler = getMHandler();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.$callback = clockExtraTextCallback;
                anonymousClass1.this$0 = this;
                VarHandle.storeStoreFence();
                mHandler.post(anonymousClass1);
            }
        }
    }

    @Override // com.oplusos.systemui.common.battery.OplusBatteryController.IBatteryStateChanged
    public void onBatteryStateChanged(OplusBatteryStatus oplusBatteryStatus) {
    }
}
