package com.oplus.keyguard.security.view;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.os.Bundle;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.EmergencyButtonController;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardSecurityCallback;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.R;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.oplus.keyguard.OplusKeyguardVibratorHelper;
import com.oplus.keyguard.security.KeyguardSecurityStatistic;
import com.oplus.keyguard.security.anim.OplusKsSwitchable;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.customize.KeyguardCustomizeManager;
import com.oplus.systemui.keyguard.telephony.SimStateHelper;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardSimPinViewController extends OplusKeyguardSimInputViewController {
    public static final Companion Companion = new Companion();
    private static final String SIM_PIN = "SIM PIN ";
    private static final String TAG = "OplusKeyguardSimPinViewController";
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final Lazy oplusKeyguardVibratorHelperLazy;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CheckSimPinThread extends OplusKeyguardSimInputViewController.CheckSimThread {
        public CheckSimPinThread() {
            super(((OplusKeyguardSimPinView) OplusKeyguardSimPinViewController.this.mView).getEntry(), null, OplusKeyguardSimPinViewController.this.getSubId(), OplusKeyguardSimPinViewController.this.getSlotId());
            setName("CheckSimPinThread");
        }

        @Override // com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController.CheckSimThread
        public final void onSimCheckResponse(int i, boolean z) {
            KeyguardSecurityStatistic.INSTANCE.sendOnPasswordChecked(OplusKeyguardSimPinViewController.this.getContext(), z, OplusKeyguardSimPinViewController.this.getSecurityMode());
            OplusKeyguardSimPinViewController.this.setChecking(false);
            ((OplusKeyguardSimInputView) OplusKeyguardSimPinViewController.this.mView).hideUnlockDialog();
            OplusKeyguardSimPinViewController.this.getKeyguardSecurityCallback().userActivity();
            ((OplusKeyguardAbsKeyInputView) OplusKeyguardSimPinViewController.this.mView).resetPasswordText(false, false, WrongAnimationType.PASSWORD);
            OplusKeyguardSimPinViewController oplusKeyguardSimPinViewController = OplusKeyguardSimPinViewController.this;
            if (z) {
                oplusKeyguardSimPinViewController.keyguardUpdateMonitor.reportSimUnlocked(getCheckSubId());
                OplusKeyguardSimPinViewController.this.getKeyguardSecurityCallback().dismiss(KeyguardUpdateMonitor.getCurrentUser(), KeyguardSecurityModel.SecurityMode.SimPin);
            } else {
                String string = -1 == i ? oplusKeyguardSimPinViewController.getContext().getString(R.string.invalid_pin) : CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(oplusKeyguardSimPinViewController.getHeadingMessage(getCheckSlotId()), OplusKeyguardSimInputViewController.LINE_BREAKS, String.format(OplusKeyguardSimPinViewController.this.getContext().getString(R.string.pinpuk_attempts), Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1)));
                string.getClass();
                OplusKeyguardSimPinViewController.this.setMessage(string);
                ((OplusKeyguardVibratorHelper) OplusKeyguardSimPinViewController.this.oplusKeyguardVibratorHelperLazy.get()).vibrateLongWhenVerify();
            }
        }

        @Override // com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController.CheckSimThread
        public int[] supplySimCheckResult() {
            return getMTelephonyManager().supplyPinReportResult(getCheckPin(), getCheckSlotId());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusKeyguardSimPinViewController(OplusKeyguardSimPinView oplusKeyguardSimPinView, KeyguardSecurityModel.SecurityMode securityMode, KeyguardSecurityCallback keyguardSecurityCallback, LockPatternUtils lockPatternUtils, KeyguardUpdateMonitor keyguardUpdateMonitor, FalsingCollector falsingCollector, EmergencyButtonController emergencyButtonController, KeyguardMessageAreaController.Factory factory, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, FeatureFlags featureFlags, SelectedUserInteractor selectedUserInteractor, BouncerHapticPlayer bouncerHapticPlayer) {
        super(oplusKeyguardSimPinView, securityMode, keyguardSecurityCallback, lockPatternUtils, keyguardUpdateMonitor, falsingCollector, emergencyButtonController, factory, lazy, lazy2, lazy3, lazy4, lazy5, featureFlags, selectedUserInteractor, bouncerHapticPlayer);
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.oplusKeyguardVibratorHelperLazy = lazy4;
    }

    private final String getDisplayName() {
        SubscriptionInfo activeSubscriptionInfoForSimSlotIndex;
        CharSequence displayName;
        if (getContext().checkSelfPermission("android.permission.READ_PHONE_STATE") != 0 || (activeSubscriptionInfoForSimSlotIndex = ((SubscriptionManager) getContext().getSystemService("telephony_subscription_service")).getActiveSubscriptionInfoForSimSlotIndex(getSlotId())) == null || (displayName = activeSubscriptionInfoForSimSlotIndex.getDisplayName()) == null) {
            return null;
        }
        return displayName.toString();
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController
    public final void checkSimPikOrPuk() {
        String entry = ((OplusKeyguardSimPinView) this.mView).getEntry();
        if (entry.length() < 4 || !KeyguardUtils.Companion.isNumeric(entry)) {
            String string = getContext().getString(R.string.invalid_pin);
            if (this.isMultiSimEnable) {
                string = CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(getHeadingMessage(this.slotId), OplusKeyguardSimInputViewController.LINE_BREAKS, string);
            }
            setMessage(string);
            getKeyguardSecurityCallback().userActivity();
            ((OplusKeyguardAbsKeyInputView) this.mView).resetPasswordText(false, false, WrongAnimationType.PASSWORD);
            ((OplusKeyguardVibratorHelper) this.oplusKeyguardVibratorHelperLazy.get()).vibrateLongWhenVerify();
            return;
        }
        if (this.isChecking) {
            KgdLogUtil.w(TAG, "checkSimPikOrPuk(), isChecking return.");
            return;
        }
        ((OplusKeyguardSimInputView) this.mView).showUnlockDialog();
        setChecking(true);
        updateSubAndSlotId();
        new CheckSimPinThread().start();
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController
    public String getHeadingMessage(int i) {
        if (this.isMultiSimEnable && !OplusKeyguardSimInputViewController.isExpSingleCard()) {
            String displayName = getDisplayName();
            return displayName != null ? String.format(getContext().getString(R.string.kg_short_msim_pin_instructions), Arrays.copyOf(new Object[]{displayName}, 1)) : String.format(getContext().getString(R.string.kg_msim_pin_instructions), Arrays.copyOf(new Object[]{Integer.valueOf(i + 1)}, 1));
        }
        String string = getContext().getString(R.string.kg_sim_pin_instructions);
        string.getClass();
        return string;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController
    public String getRemainMessage(int i) {
        if (i <= -1) {
            return getContext().getString(R.string.invalid_pin);
        }
        if (!this.isMultiSimEnable || OplusKeyguardSimInputViewController.isExpSingleCard()) {
            return FileProvider$$ExternalSyntheticOutline0.m(SIM_PIN, getContext().getString(R.string.pinpuk_attempts, Integer.valueOf(i)));
        }
        String displayName = getDisplayName();
        if (displayName == null) {
            displayName = ListPopupWindow$$ExternalSyntheticOutline0.m(getSlotId() + 1, OplusKeyguardSimInputViewController.SIM);
        }
        return CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(displayName, " ", getContext().getString(R.string.pinpuk_attempts, Integer.valueOf(i)));
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController
    public OplusKsSwitchable getSwitchable() {
        return null;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController
    public final void updateMessage() {
        SimStateHelper simStateHelper = getSimStateHelper();
        int slotId = getSlotId();
        simStateHelper.getClass();
        if (CustomizeFeatureOption.sIsSupportShowPinpukRemains) {
            String str = slotId == 0 ? "oplus.radio.sim.retry.pin1" : "oplus.radio.sim.retry.pin1.2";
            Bundle bundleRequestForTelephonyEvent = simStateHelper.requestForTelephonyEvent(slotId, 6030, null);
            i = bundleRequestForTelephonyEvent != null ? bundleRequestForTelephonyEvent.getInt(str) : 3;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("getSimPinRemains(), slotID=", slotId, i, ", simPinRetry=", "SimStateHelper-->"));
            }
        }
        setMessage(KeyguardCustomizeManager.Companion.getInstance().getOperatorPinMessage(getHeadingMessage(this.slotId), getRemainMessage(i), i));
    }
}
