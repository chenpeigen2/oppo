package com.android.keyguard;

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
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import com.android.systemui.R;
import com.android.systemui.util.PluralMessageFormaterKt;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class KeyguardSimPinViewController extends KeyguardPinBasedInputViewController {
    public AnonymousClass2 mCheckSimPinThread;
    public KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public int mRemainingAttempts;
    public AlertDialog mRemainingAttemptsDialog;
    public boolean mShowDefaultMessage;
    public ImageView mSimImageView;
    public ProgressDialog mSimUnlockProgressDialog;
    public int mSubId;
    public TelephonyManager mTelephonyManager;
    public KeyguardUpdateMonitorCallback mUpdateMonitorCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardSimPinViewController$1, reason: invalid class name */
    public final class AnonymousClass1 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ KeyguardSimPinViewController this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onSimStateChanged(int i, int i2, int i3) throws Resources.NotFoundException {
            KeyguardSimPinViewController keyguardSimPinViewController = this.this$0;
            if (i == keyguardSimPinViewController.mSubId && i3 == 3) {
                keyguardSimPinViewController.getKeyguardSecurityCallback().showCurrentSecurityScreen();
            } else if (i3 != 5) {
                keyguardSimPinViewController.resetState$1();
            } else {
                keyguardSimPinViewController.mRemainingAttempts = -1;
                keyguardSimPinViewController.resetState$1();
            }
        }
    }

    private Dialog getSimUnlockProgressDialog() {
        if (this.mSimUnlockProgressDialog == null) {
            ProgressDialog progressDialog = new ProgressDialog(((KeyguardSimPinView) this.mView).getContext());
            this.mSimUnlockProgressDialog = progressDialog;
            progressDialog.setMessage(((KeyguardSimPinView) this.mView).getResources().getString(R.string.kg_sim_unlock_progress_dialog_message));
            this.mSimUnlockProgressDialog.setIndeterminate(true);
            this.mSimUnlockProgressDialog.setCancelable(false);
            this.mSimUnlockProgressDialog.getWindow().setType(2009);
        }
        return this.mSimUnlockProgressDialog;
    }

    public final String getPinPasswordErrorMessage(int i) throws Resources.NotFoundException {
        String strIcuMessageFormat;
        if (i == 0) {
            strIcuMessageFormat = ((KeyguardSimPinView) this.mView).getResources().getString(R.string.kg_password_wrong_pin_code_pukked);
        } else {
            View view = this.mView;
            strIcuMessageFormat = i > 0 ? PluralMessageFormaterKt.icuMessageFormat(((KeyguardSimPinView) view).getResources(), R.string.kg_password_wrong_pin_code, i) : ((KeyguardSimPinView) view).getResources().getString(R.string.kg_password_pin_failed);
        }
        if (KeyguardEsimArea.isEsimLocked(this.mSubId, ((KeyguardSimPinView) this.mView).getContext())) {
            strIcuMessageFormat = ((KeyguardSimPinView) this.mView).getResources().getString(R.string.kg_sim_lock_esim_instructions, strIcuMessageFormat);
        }
        Log.d("KeyguardSimPinView", "getPinPasswordErrorMessage: attemptsRemaining=" + i + " displayMessage=" + strIcuMessageFormat);
        return strIcuMessageFormat;
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputViewController, com.android.keyguard.KeyguardInputViewController
    public final void onPause() {
        super.onPause();
        ProgressDialog progressDialog = this.mSimUnlockProgressDialog;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.mSimUnlockProgressDialog = null;
        }
    }

    @Override // com.android.keyguard.KeyguardPinBasedInputViewController, com.android.keyguard.KeyguardInputViewController
    public final void onResume(int i) {
        super.onResume(i);
        ((KeyguardSimPinView) this.mView).getClass();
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
        int nextSubIdForState = this.mKeyguardUpdateMonitor.getNextSubIdForState(2);
        if (nextSubIdForState != this.mSubId && SubscriptionManager.isValidSubscriptionId(nextSubIdForState)) {
            this.mSubId = nextSubIdForState;
            this.mShowDefaultMessage = true;
            this.mRemainingAttempts = -1;
        }
        this.mMessageAreaController.setMessage("");
        if (this.mShowDefaultMessage) {
            setLockedSimMessage();
            if (this.mRemainingAttempts < 0) {
                new AnonymousClass2(this, this.mSubId).start();
            }
        }
        KeyguardSimPinView keyguardSimPinView = (KeyguardSimPinView) this.mView;
        keyguardSimPinView.setESimLocked(this.mSubId, KeyguardEsimArea.isEsimLocked(this.mSubId, keyguardSimPinView.getContext()));
    }

    public final void setLockedSimMessage() throws Resources.NotFoundException {
        String string;
        boolean zIsEsimLocked = KeyguardEsimArea.isEsimLocked(this.mSubId, ((KeyguardSimPinView) this.mView).getContext());
        TelephonyManager telephonyManager = this.mTelephonyManager;
        int activeModemCount = telephonyManager != null ? telephonyManager.getActiveModemCount() : 1;
        Resources resources = ((KeyguardSimPinView) this.mView).getResources();
        TypedArray typedArrayObtainStyledAttributes = ((KeyguardSimPinView) this.mView).getContext().obtainStyledAttributes(new int[]{android.R.attr.textColor});
        int color = typedArrayObtainStyledAttributes.getColor(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        if (activeModemCount < 2) {
            string = resources.getString(R.string.kg_sim_pin_instructions);
        } else {
            SubscriptionInfo subscriptionInfoForSubId = this.mKeyguardUpdateMonitor.getSubscriptionInfoForSubId(this.mSubId);
            String displayName = subscriptionInfoForSubId != null ? subscriptionInfoForSubId.getDisplayName() : "";
            String string2 = !TextUtils.isEmpty(displayName) ? resources.getString(R.string.kg_sim_pin_instructions_multi, displayName) : resources.getString(R.string.kg_sim_pin_instructions);
            if (subscriptionInfoForSubId != null) {
                color = subscriptionInfoForSubId.getIconTint();
            }
            string = string2;
        }
        if (zIsEsimLocked) {
            string = resources.getString(R.string.kg_sim_lock_esim_instructions, string);
        }
        if (((KeyguardSimPinView) this.mView).getVisibility() == 0) {
            this.mMessageAreaController.setMessage(string);
        }
        this.mSimImageView.setImageTintList(ColorStateList.valueOf(color));
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public final boolean startDisappearAnimation(Runnable runnable) {
        return false;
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
        String text = this.mPasswordEntry.getText();
        if (text.length() < 4 || text.length() > 8) {
            ((KeyguardSimPinView) this.mView).resetPasswordText(true, true);
            getKeyguardSecurityCallback().userActivity();
            this.mMessageAreaController.setMessage(R.string.kg_invalid_sim_pin_hint);
        } else {
            getSimUnlockProgressDialog().show();
            if (this.mCheckSimPinThread == null) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this, this.mPasswordEntry.getText(), this.mSubId);
                this.mCheckSimPinThread = anonymousClass2;
                anonymousClass2.start();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardSimPinViewController$2, reason: invalid class name */
    public final class AnonymousClass2 extends Thread {
        public final /* synthetic */ int $r8$classId;
        public final String mPin;
        public final int mSubId;
        public final /* synthetic */ KeyguardSimPinViewController this$0;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(KeyguardSimPinViewController keyguardSimPinViewController, int i) {
            this("", i, (byte) 0);
            this.$r8$classId = 1;
            this.this$0 = keyguardSimPinViewController;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            KeyguardSimPinViewController keyguardSimPinViewController = KeyguardSimPinViewController.this;
            TelephonyManager telephonyManagerCreateForSubscriptionId = keyguardSimPinViewController.mTelephonyManager.createForSubscriptionId(this.mSubId);
            if (telephonyManagerCreateForSubscriptionId == null) {
                Log.w("KeyguardSimPinView", "Null telephonyManager, cannot validate SimPin");
                return;
            }
            try {
                PinResult pinResultSupplyIccLockPin = telephonyManagerCreateForSubscriptionId.supplyIccLockPin(this.mPin);
                pinResultSupplyIccLockPin.toString();
                KeyguardSimPinView keyguardSimPinView = (KeyguardSimPinView) KeyguardSimPinViewController.this.mView;
                KeyguardSimPinViewController$CheckSimPin$$ExternalSyntheticLambda0 keyguardSimPinViewController$CheckSimPin$$ExternalSyntheticLambda0 = new KeyguardSimPinViewController$CheckSimPin$$ExternalSyntheticLambda0();
                keyguardSimPinViewController$CheckSimPin$$ExternalSyntheticLambda0.f$0 = this;
                keyguardSimPinViewController$CheckSimPin$$ExternalSyntheticLambda0.f$1 = pinResultSupplyIccLockPin;
                VarHandle.storeStoreFence();
                keyguardSimPinView.post(keyguardSimPinViewController$CheckSimPin$$ExternalSyntheticLambda0);
            } catch (IllegalStateException e) {
                Log.e("KeyguardSimPinView", "Error calling supplyIccLockPin", e);
            }
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(KeyguardSimPinViewController keyguardSimPinViewController, String str, int i) {
            this(str, i, (byte) 0);
            this.$r8$classId = 0;
            this.this$0 = keyguardSimPinViewController;
        }

        public AnonymousClass2(String str, int i, byte b) {
            this.mPin = str;
            this.mSubId = i;
        }
    }
}
