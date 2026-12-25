package com.oplus.keyguard.security.view;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.os.Bundle;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.EmergencyButtonController;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardSecurityCallback;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.OplusKeyguardVibratorHelper;
import com.oplus.keyguard.security.KeyguardSecurityStatistic;
import com.oplus.keyguard.security.anim.OplusKsSwitchable;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import com.oplus.keyguard.security.widget.EditInputWidget;
import com.oplus.systemui.keyguard.customize.KeyguardCustomizeManager;
import com.oplus.systemui.keyguard.telephony.SimStateHelper;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardSimPukViewController extends OplusKeyguardSimInputViewController {
    public static final Companion Companion = new Companion();
    private static final String PUK = " PUK ";
    private static final String SIM_PUK = "SIM PUK ";
    private static final String TAG = "OplusKeyguardSimPukViewController";
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final StateMachine mStateMachine;
    private final Lazy oplusKeyguardVibratorHelperLazy;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CheckSimPukThread extends OplusKeyguardSimInputViewController.CheckSimThread {
        public CheckSimPukThread() {
            super(OplusKeyguardSimPukViewController.this.mStateMachine.getPin(), OplusKeyguardSimPukViewController.this.mStateMachine.getPuk(), OplusKeyguardSimPukViewController.this.getSubId(), OplusKeyguardSimPukViewController.this.getSlotId());
            setName("CheckSimPukThread");
        }

        @Override // com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController.CheckSimThread
        public final void onSimCheckResponse(int i, boolean z) {
            String strConcat;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", KeyguardVFXController$$ExternalSyntheticOutline0.m("onSimCheckResponse(), isSuccess=", i, ", remaining=", "OplusKeyguardSimPukViewController-->", z));
            }
            KeyguardSecurityStatistic.INSTANCE.sendOnPasswordChecked(OplusKeyguardSimPukViewController.this.getContext(), z, OplusKeyguardSimPukViewController.this.getSecurityMode());
            ((OplusKeyguardSimInputView) OplusKeyguardSimPukViewController.this.mView).hideUnlockDialog();
            OplusKeyguardSimPukViewController.this.mStateMachine.reset();
            OplusKeyguardSimPukViewController.this.getKeyguardSecurityCallback().userActivity();
            OplusKeyguardSimPukViewController.this.setChecking(false);
            OplusKeyguardSimPukViewController oplusKeyguardSimPukViewController = OplusKeyguardSimPukViewController.this;
            if (z) {
                oplusKeyguardSimPukViewController.keyguardUpdateMonitor.reportSimUnlocked(getCheckSubId());
                OplusKeyguardSimPukViewController.this.getKeyguardSecurityCallback().dismiss(KeyguardUpdateMonitor.getCurrentUser(), KeyguardSecurityModel.SecurityMode.SimPuk);
                return;
            }
            ((OplusKeyguardVibratorHelper) oplusKeyguardSimPukViewController.oplusKeyguardVibratorHelperLazy.get()).vibrateLongWhenVerify();
            OplusKeyguardSimPukViewController oplusKeyguardSimPukViewController2 = OplusKeyguardSimPukViewController.this;
            if (i == -1) {
                strConcat = oplusKeyguardSimPukViewController2.getContext().getString(R.string.invalid_puk);
            } else if (!oplusKeyguardSimPukViewController2.isMultiSimEnable || OplusKeyguardSimInputViewController.isExpSingleCard()) {
                strConcat = OplusKeyguardSimPukViewController.SIM_PUK.concat(String.format(OplusKeyguardSimPukViewController.this.getContext().getString(R.string.pinpuk_attempts), Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1)));
            } else {
                OplusKeyguardSimPukViewController oplusKeyguardSimPukViewController3 = OplusKeyguardSimPukViewController.this;
                strConcat = CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(oplusKeyguardSimPukViewController3.getHeadingMessage(oplusKeyguardSimPukViewController3.slotId), OplusKeyguardSimInputViewController.LINE_BREAKS, String.format(OplusKeyguardSimPukViewController.this.getContext().getString(R.string.pinpuk_attempts), Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1)));
            }
            String str = strConcat;
            KeyguardCustomizeManager companion = KeyguardCustomizeManager.Companion.getInstance();
            OplusKeyguardSimPukViewController oplusKeyguardSimPukViewController4 = OplusKeyguardSimPukViewController.this;
            boolean z2 = oplusKeyguardSimPukViewController4.isMultiSimEnable;
            int slotId = oplusKeyguardSimPukViewController4.getSlotId();
            OplusKeyguardSimPukViewController oplusKeyguardSimPukViewController5 = OplusKeyguardSimPukViewController.this;
            OplusKeyguardSimPukViewController$updateMessage$msg$1 oplusKeyguardSimPukViewController$updateMessage$msg$1 = new OplusKeyguardSimPukViewController$updateMessage$msg$1(1);
            oplusKeyguardSimPukViewController$updateMessage$msg$1.this$0 = oplusKeyguardSimPukViewController5;
            VarHandle.storeStoreFence();
            OplusKeyguardSimPukViewController.this.setMessage(String.valueOf(companion.getOperatorPukMessageAfterCheck(str, i, z2, slotId, oplusKeyguardSimPukViewController$updateMessage$msg$1)));
        }

        @Override // com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController.CheckSimThread
        public int[] supplySimCheckResult() {
            return getMTelephonyManager().supplyPukReportResult(getCheckPuk(), getCheckPin(), getCheckSlotId());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class StateMachine {
        private String mPin = "";
        private String mPuk = "";
        public int mState = 2;

        public StateMachine() {
        }

        public final String getPin() {
            return this.mPin;
        }

        public final String getPuk() {
            return this.mPuk;
        }

        public final void next() {
            String strM;
            String entry = ((OplusKeyguardSimPukView) OplusKeyguardSimPukViewController.this.mView).getEntry();
            if (entry.length() == 0) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "OplusKeyguardSimPukViewController-->next(), empty, return");
                    return;
                }
                return;
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                KeyguardService$$ExternalSyntheticOutline0.m(this.mState, "next(), mState=", "OplusKeyguardSimPukViewController-->", "SystemUi--Keyguard");
            }
            int i = this.mState;
            if (i == 1) {
                int length = entry.length();
                if (4 > length || length >= 9) {
                    strM = CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(OplusKeyguardSimPukViewController.this.getContext().getString(R.string.keyguard_password_enter_new_pin_code), OplusKeyguardSimInputViewController.LINE_BREAKS, OplusKeyguardSimPukViewController.this.getContext().getString(R.string.invalid_pin));
                } else {
                    this.mPin = entry;
                    this.mState = 3;
                    strM = OplusKeyguardSimPukViewController.this.getContext().getString(R.string.keyguard_password_Confirm_pin_code);
                }
            } else if (i != 2) {
                if (i != 3) {
                    strM = null;
                } else if (Intrinsics.areEqual(this.mPin, entry)) {
                    this.mState = 4;
                    OplusKeyguardSimPukViewController oplusKeyguardSimPukViewController = OplusKeyguardSimPukViewController.this;
                    if (!oplusKeyguardSimPukViewController.isChecking) {
                        oplusKeyguardSimPukViewController.setChecking(true);
                        ((OplusKeyguardSimInputView) oplusKeyguardSimPukViewController.mView).showUnlockDialog();
                        oplusKeyguardSimPukViewController.updateSubAndSlotId();
                        oplusKeyguardSimPukViewController.new CheckSimPukThread().start();
                    } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "OplusKeyguardSimPukViewController-->verifyPukAndUpdatePin(), isChecking return.");
                    }
                    strM = OplusKeyguardSimPukViewController.this.getContext().getString(R.string.keyguard_sim_unlock_progress_dialog_message);
                } else {
                    this.mState = 1;
                    strM = CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(OplusKeyguardSimPukViewController.this.getContext().getString(R.string.keyguard_password_enter_new_pin_code), OplusKeyguardSimInputViewController.LINE_BREAKS, OplusKeyguardSimPukViewController.this.getContext().getString(R.string.keyguard_password_Confirm_pin_wrong));
                }
            } else if (entry.length() >= 8) {
                this.mPuk = entry;
                this.mState = 1;
                strM = OplusKeyguardSimPukViewController.this.getContext().getString(R.string.keyguard_password_enter_new_pin_code);
            } else {
                strM = OplusKeyguardSimPukViewController.this.getContext().getString(R.string.invalid_puk);
            }
            ((OplusKeyguardAbsKeyInputView) OplusKeyguardSimPukViewController.this.mView).resetPasswordText(false, false, WrongAnimationType.PASSWORD);
            OplusKeyguardSimPukViewController.this.setMessage(strM);
        }

        public final void reset() {
            this.mPin = "";
            this.mPuk = "";
            this.mState = 2;
            EditInputWidget mEditInputWidget = ((OplusKeyguardSimPukView) OplusKeyguardSimPukViewController.this.mView).getMEditInputWidget();
            if (mEditInputWidget != null) {
                mEditInputWidget.requestFocus();
            }
        }
    }

    public OplusKeyguardSimPukViewController(OplusKeyguardSimPukView oplusKeyguardSimPukView, KeyguardSecurityModel.SecurityMode securityMode, KeyguardSecurityCallback keyguardSecurityCallback, LockPatternUtils lockPatternUtils, KeyguardUpdateMonitor keyguardUpdateMonitor, FalsingCollector falsingCollector, EmergencyButtonController emergencyButtonController, KeyguardMessageAreaController.Factory factory, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, FeatureFlags featureFlags, SelectedUserInteractor selectedUserInteractor, BouncerHapticPlayer bouncerHapticPlayer) {
        super(oplusKeyguardSimPukView, securityMode, keyguardSecurityCallback, lockPatternUtils, keyguardUpdateMonitor, falsingCollector, emergencyButtonController, factory, lazy, lazy2, lazy3, lazy4, lazy5, featureFlags, selectedUserInteractor, bouncerHapticPlayer);
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.oplusKeyguardVibratorHelperLazy = lazy4;
        this.mStateMachine = new StateMachine();
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController
    public final void checkSimPikOrPuk() {
        this.mStateMachine.next();
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController
    public String getHeadingMessage(int i) {
        return (!this.isMultiSimEnable || OplusKeyguardSimInputViewController.isExpSingleCard()) ? getContext().getString(R.string.keyguard_password_enter_puk_code) : String.format(getContext().getString(R.string.kg_msim_puk_instructions), Arrays.copyOf(new Object[]{Integer.valueOf(i + 1)}, 1));
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController
    public String getRemainMessage(int i) {
        return i == -1 ? getContext().getString(R.string.invalid_puk) : (!this.isMultiSimEnable || OplusKeyguardSimInputViewController.isExpSingleCard()) ? FileProvider$$ExternalSyntheticOutline0.m(SIM_PUK, getContext().getString(R.string.pinpuk_attempts, Integer.valueOf(i))) : KeyguardLogger$$ExternalSyntheticOutline0.m(OplusKeyguardSimInputViewController.SIM, getSlotId() + 1, PUK, getContext().getString(R.string.pinpuk_attempts, Integer.valueOf(i)));
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController
    public OplusKsSwitchable getSwitchable() {
        return null;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController, com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController, com.android.keyguard.KeyguardInputViewController
    public final void onResume(int i) {
        super.onResume(i);
        this.mStateMachine.reset();
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController
    public final void updateMessage() {
        SimStateHelper simStateHelper = getSimStateHelper();
        int slotId = getSlotId();
        simStateHelper.getClass();
        if (CustomizeFeatureOption.sIsSupportShowPinpukRemains) {
            String str = slotId == 0 ? "oplus.radio.sim.retry.puk1" : "oplus.radio.sim.retry.puk1.2";
            Bundle bundleRequestForTelephonyEvent = simStateHelper.requestForTelephonyEvent(slotId, 6030, null);
            i = bundleRequestForTelephonyEvent != null ? bundleRequestForTelephonyEvent.getInt(str) : 10;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("getSimPukRemains(), slotID=", slotId, i, ", simPukRetry=", "SimStateHelper-->"));
            }
        }
        int i = i;
        String remainMessage = getRemainMessage(i);
        KeyguardCustomizeManager companion = KeyguardCustomizeManager.Companion.getInstance();
        String headingMessage = getHeadingMessage(this.slotId);
        int slotId2 = getSlotId();
        OplusKeyguardSimPukViewController$updateMessage$msg$1 oplusKeyguardSimPukViewController$updateMessage$msg$1 = new OplusKeyguardSimPukViewController$updateMessage$msg$1(0);
        oplusKeyguardSimPukViewController$updateMessage$msg$1.this$0 = this;
        VarHandle.storeStoreFence();
        setMessage(companion.getOperatorPukMessage(headingMessage, remainMessage, i, 10, slotId2, this.isMultiSimEnable, oplusKeyguardSimPukViewController$updateMessage$msg$1));
    }
}
