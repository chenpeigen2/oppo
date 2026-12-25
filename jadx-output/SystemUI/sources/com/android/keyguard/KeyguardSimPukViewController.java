package com.android.keyguard;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.telephony.PinResult;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import java.time.Duration;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class KeyguardSimPukViewController extends KeyguardPinBasedInputViewController {
    public AnonymousClass2 mCheckSimPukThread;
    public KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public String mPinText;
    public String mPukText;
    public int mRemainingAttempts;
    public AlertDialog mRemainingAttemptsDialog;
    public boolean mShowDefaultMessage;
    public ImageView mSimImageView;
    public ProgressDialog mSimUnlockProgressDialog;
    public StateMachine mStateMachine;
    public int mSubId;
    public TelephonyManager mTelephonyManager;
    public KeyguardUpdateMonitorCallback mUpdateMonitorCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardSimPukViewController$1, reason: invalid class name */
    public final class AnonymousClass1 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ KeyguardSimPukViewController this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onSimStateChanged(int i, int i2, int i3) throws Resources.NotFoundException {
            KeyguardSimPukViewController keyguardSimPukViewController = this.this$0;
            if (i3 != 5) {
                keyguardSimPukViewController.resetState$1();
                return;
            }
            keyguardSimPukViewController.mRemainingAttempts = -1;
            keyguardSimPukViewController.mShowDefaultMessage = true;
            keyguardSimPukViewController.getKeyguardSecurityCallback().dismiss(keyguardSimPukViewController.mSelectedUserInteractor.getSelectedUserId(), KeyguardSecurityModel.SecurityMode.SimPuk);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class StateMachine {
        public int mState;
        public /* synthetic */ KeyguardSimPukViewController this$0;

        public final void reset() throws Resources.NotFoundException {
            KeyguardSimPukViewController keyguardSimPukViewController = this.this$0;
            keyguardSimPukViewController.mPinText = "";
            keyguardSimPukViewController.mPukText = "";
            this.mState = 0;
            int nextSubIdForState = keyguardSimPukViewController.mKeyguardUpdateMonitor.getNextSubIdForState(3);
            if (nextSubIdForState != keyguardSimPukViewController.mSubId && SubscriptionManager.isValidSubscriptionId(nextSubIdForState)) {
                keyguardSimPukViewController.mSubId = nextSubIdForState;
                keyguardSimPukViewController.mShowDefaultMessage = true;
                keyguardSimPukViewController.mRemainingAttempts = -1;
            }
            if (keyguardSimPukViewController.mShowDefaultMessage) {
                keyguardSimPukViewController.showDefaultMessage$1();
            }
            KeyguardSimPukView keyguardSimPukView = (KeyguardSimPukView) keyguardSimPukViewController.mView;
            keyguardSimPukView.setESimLocked(keyguardSimPukViewController.mSubId, KeyguardEsimArea.isEsimLocked(keyguardSimPukViewController.mSubId, keyguardSimPukView.getContext()));
            keyguardSimPukViewController.mPasswordEntry.requestFocus();
        }
    }

    private Dialog getSimUnlockProgressDialog() {
        if (this.mSimUnlockProgressDialog == null) {
            ProgressDialog progressDialog = new ProgressDialog(((KeyguardSimPukView) this.mView).getContext());
            this.mSimUnlockProgressDialog = progressDialog;
            progressDialog.setMessage(((KeyguardSimPukView) this.mView).getResources().getString(R.string.kg_sim_unlock_progress_dialog_message));
            this.mSimUnlockProgressDialog.setIndeterminate(true);
            this.mSimUnlockProgressDialog.setCancelable(false);
            if (!(((KeyguardSimPukView) this.mView).getContext() instanceof Activity)) {
                this.mSimUnlockProgressDialog.getWindow().setType(2009);
            }
        }
        return this.mSimUnlockProgressDialog;
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputViewController, com.android.keyguard.KeyguardInputViewController
    public final void onPause() {
        ProgressDialog progressDialog = this.mSimUnlockProgressDialog;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.mSimUnlockProgressDialog = null;
        }
    }

    @Override // com.android.keyguard.KeyguardPinBasedInputViewController, com.android.keyguard.KeyguardInputViewController
    public final void onResume(int i) throws Resources.NotFoundException {
        super.onResume(i);
        if (this.mShowDefaultMessage) {
            showDefaultMessage$1();
        }
    }

    @Override // com.android.keyguard.KeyguardPinBasedInputViewController, com.android.keyguard.KeyguardAbsKeyInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public final void onViewAttached() {
        super.onViewAttached();
        this.mKeyguardUpdateMonitor.registerCallback(this.mUpdateMonitorCallback);
    }

    @Override // com.android.keyguard.KeyguardPinBasedInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public final void onViewDetached() {
        super.onViewDetached();
        this.mKeyguardUpdateMonitor.removeCallback(this.mUpdateMonitorCallback);
    }

    @Override // com.android.keyguard.KeyguardPinBasedInputViewController, com.android.keyguard.KeyguardAbsKeyInputViewController
    public final void resetState$1() throws Resources.NotFoundException {
        super.resetState$1();
        this.mStateMachine.reset();
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputViewController
    public final boolean shouldLockout(Duration duration) {
        return false;
    }

    public final void showDefaultMessage$1() throws Resources.NotFoundException {
        String string;
        int i = this.mRemainingAttempts;
        View view = this.mView;
        KeyguardMessageAreaController keyguardMessageAreaController = this.mMessageAreaController;
        if (i >= 0) {
            KeyguardSimPukView keyguardSimPukView = (KeyguardSimPukView) view;
            keyguardMessageAreaController.setMessage(keyguardSimPukView.getPukPasswordErrorMessage(i, true, KeyguardEsimArea.isEsimLocked(this.mSubId, keyguardSimPukView.getContext())));
            return;
        }
        boolean zIsEsimLocked = KeyguardEsimArea.isEsimLocked(this.mSubId, ((KeyguardSimPukView) view).getContext());
        TelephonyManager telephonyManager = this.mTelephonyManager;
        int activeModemCount = telephonyManager != null ? telephonyManager.getActiveModemCount() : 1;
        Resources resources = ((KeyguardSimPukView) this.mView).getResources();
        TypedArray typedArrayObtainStyledAttributes = ((KeyguardSimPukView) this.mView).getContext().obtainStyledAttributes(new int[]{android.R.attr.textColor});
        int color = typedArrayObtainStyledAttributes.getColor(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        if (activeModemCount < 2) {
            string = resources.getString(R.string.kg_puk_enter_puk_hint);
        } else {
            SubscriptionInfo subscriptionInfoForSubId = this.mKeyguardUpdateMonitor.getSubscriptionInfoForSubId(this.mSubId);
            String displayName = subscriptionInfoForSubId != null ? subscriptionInfoForSubId.getDisplayName() : "";
            String string2 = !TextUtils.isEmpty(displayName) ? resources.getString(R.string.kg_puk_enter_puk_hint_multi, displayName) : resources.getString(R.string.kg_puk_enter_puk_hint);
            if (subscriptionInfoForSubId != null) {
                color = subscriptionInfoForSubId.getIconTint();
            }
            string = string2;
        }
        if (zIsEsimLocked) {
            string = resources.getString(R.string.kg_sim_lock_esim_instructions, string);
        }
        keyguardMessageAreaController.setMessage(string);
        this.mSimImageView.setImageTintList(ColorStateList.valueOf(color));
        new AnonymousClass2(this, this.mSubId).start();
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public final void updateMessageAreaVisibility() {
        KeyguardMessageAreaController keyguardMessageAreaController = this.mMessageAreaController;
        if (keyguardMessageAreaController == null) {
            return;
        }
        keyguardMessageAreaController.setIsVisible(true);
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputViewController
    public final void verifyPasswordAndUnlock() {
        int i;
        StateMachine stateMachine = this.mStateMachine;
        KeyguardSimPukViewController keyguardSimPukViewController = stateMachine.this$0;
        int i2 = stateMachine.mState;
        if (i2 == 0) {
            if (keyguardSimPukViewController.mPasswordEntry.getText().length() >= 8) {
                keyguardSimPukViewController.mPukText = keyguardSimPukViewController.mPasswordEntry.getText();
                stateMachine.mState = 1;
                i = R.string.kg_puk_enter_pin_hint;
            } else {
                i = R.string.kg_invalid_sim_puk_hint;
            }
        } else if (i2 == 1) {
            int length = keyguardSimPukViewController.mPasswordEntry.getText().length();
            if (length < 4 || length > 8) {
                i = R.string.kg_invalid_sim_pin_hint;
            } else {
                keyguardSimPukViewController.mPinText = keyguardSimPukViewController.mPasswordEntry.getText();
                stateMachine.mState = 2;
                i = R.string.kg_enter_confirm_pin_hint;
            }
        } else if (i2 != 2) {
            i = 0;
        } else if (keyguardSimPukViewController.mPinText.equals(keyguardSimPukViewController.mPasswordEntry.getText())) {
            stateMachine.mState = 3;
            keyguardSimPukViewController.getSimUnlockProgressDialog().show();
            if (keyguardSimPukViewController.mCheckSimPukThread == null) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(keyguardSimPukViewController, keyguardSimPukViewController.mPukText, keyguardSimPukViewController.mPinText, keyguardSimPukViewController.mSubId);
                keyguardSimPukViewController.mCheckSimPukThread = anonymousClass2;
                anonymousClass2.start();
            }
            i = R.string.keyguard_sim_unlock_progress_dialog_message;
        } else {
            stateMachine.mState = 1;
            i = R.string.kg_invalid_confirm_pin_hint;
        }
        ((KeyguardSimPukView) keyguardSimPukViewController.mView).resetPasswordText(true, true);
        if (i != 0) {
            keyguardSimPukViewController.mMessageAreaController.setMessage(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardSimPukViewController$2, reason: invalid class name */
    public final class AnonymousClass2 extends Thread {
        public final /* synthetic */ int $r8$classId;
        public final String mPin;
        public final String mPuk;
        public final int mSubId;
        public final /* synthetic */ KeyguardSimPukViewController this$0;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(KeyguardSimPukViewController keyguardSimPukViewController, int i) {
            this("", "", i, (byte) 0);
            this.$r8$classId = 0;
            this.this$0 = keyguardSimPukViewController;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            PinResult pinResultSupplyIccLockPuk = KeyguardSimPukViewController.this.mTelephonyManager.createForSubscriptionId(this.mSubId).supplyIccLockPuk(this.mPuk, this.mPin);
            pinResultSupplyIccLockPuk.toString();
            KeyguardSimPukView keyguardSimPukView = (KeyguardSimPukView) KeyguardSimPukViewController.this.mView;
            KeyguardSimPukViewController$CheckSimPuk$$ExternalSyntheticLambda0 keyguardSimPukViewController$CheckSimPuk$$ExternalSyntheticLambda0 = new KeyguardSimPukViewController$CheckSimPuk$$ExternalSyntheticLambda0();
            keyguardSimPukViewController$CheckSimPuk$$ExternalSyntheticLambda0.f$0 = this;
            keyguardSimPukViewController$CheckSimPuk$$ExternalSyntheticLambda0.f$1 = pinResultSupplyIccLockPuk;
            VarHandle.storeStoreFence();
            keyguardSimPukView.post(keyguardSimPukViewController$CheckSimPuk$$ExternalSyntheticLambda0);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(KeyguardSimPukViewController keyguardSimPukViewController, String str, String str2, int i) {
            this(str, str2, i, (byte) 0);
            this.$r8$classId = 1;
            this.this$0 = keyguardSimPukViewController;
        }

        public AnonymousClass2(String str, String str2, int i, byte b) {
            this.mPuk = str;
            this.mPin = str2;
            this.mSubId = i;
        }
    }
}
