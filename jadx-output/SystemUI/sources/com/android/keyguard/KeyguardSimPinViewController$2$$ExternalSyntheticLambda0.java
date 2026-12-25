package com.android.keyguard;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.telephony.PinResult;
import android.util.Log;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardSimPinViewController;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardSimPinViewController$2$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ KeyguardSimPinViewController.AnonymousClass2 f$0;
    public /* synthetic */ PinResult f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        KeyguardSimPinViewController.AnonymousClass2 anonymousClass2 = this.f$0;
        PinResult pinResult = this.f$1;
        int i = this.f$2;
        anonymousClass2.this$0.mRemainingAttempts = pinResult.getAttemptsRemaining();
        ProgressDialog progressDialog = anonymousClass2.this$0.mSimUnlockProgressDialog;
        if (progressDialog != null) {
            progressDialog.hide();
        }
        ((KeyguardSimPinView) anonymousClass2.this$0.mView).resetPasswordText(true, pinResult.getResult() != 0);
        int result = pinResult.getResult();
        KeyguardSimPinViewController keyguardSimPinViewController = anonymousClass2.this$0;
        if (result == 0) {
            keyguardSimPinViewController.mKeyguardUpdateMonitor.reportSimUnlocked(i);
            KeyguardSimPinViewController keyguardSimPinViewController2 = anonymousClass2.this$0;
            keyguardSimPinViewController2.mRemainingAttempts = -1;
            keyguardSimPinViewController2.mShowDefaultMessage = true;
            keyguardSimPinViewController2.getKeyguardSecurityCallback().dismiss(anonymousClass2.this$0.mSelectedUserInteractor.getSelectedUserId(), KeyguardSecurityModel.SecurityMode.SimPin);
        } else {
            keyguardSimPinViewController.mShowDefaultMessage = false;
            if (pinResult.getResult() == 1) {
                int attemptsRemaining = pinResult.getAttemptsRemaining();
                KeyguardSimPinViewController keyguardSimPinViewController3 = anonymousClass2.this$0;
                if (attemptsRemaining <= 2) {
                    String pinPasswordErrorMessage = keyguardSimPinViewController3.getPinPasswordErrorMessage(pinResult.getAttemptsRemaining());
                    AlertDialog alertDialog = keyguardSimPinViewController3.mRemainingAttemptsDialog;
                    if (alertDialog == null) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(((KeyguardSimPinView) keyguardSimPinViewController3.mView).getContext());
                        builder.setMessage(pinPasswordErrorMessage);
                        builder.setCancelable(false);
                        builder.setNeutralButton(R.string.ok, (DialogInterface.OnClickListener) null);
                        AlertDialog alertDialogCreate = builder.create();
                        keyguardSimPinViewController3.mRemainingAttemptsDialog = alertDialogCreate;
                        alertDialogCreate.getWindow().setType(2009);
                    } else {
                        alertDialog.setMessage(pinPasswordErrorMessage);
                    }
                    keyguardSimPinViewController3.mRemainingAttemptsDialog.show();
                } else {
                    keyguardSimPinViewController3.mMessageAreaController.setMessage(keyguardSimPinViewController3.getPinPasswordErrorMessage(pinResult.getAttemptsRemaining()));
                }
            } else {
                KeyguardSimPinViewController keyguardSimPinViewController4 = anonymousClass2.this$0;
                keyguardSimPinViewController4.mMessageAreaController.setMessage(((KeyguardSimPinView) keyguardSimPinViewController4.mView).getResources().getString(R.string.kg_password_pin_failed));
            }
            Log.d("KeyguardSimPinView", "verifyPasswordAndUnlock  CheckSimPin.onSimCheckResponse: " + pinResult + " attemptsRemaining=" + pinResult.getAttemptsRemaining());
        }
        anonymousClass2.this$0.getKeyguardSecurityCallback().userActivity();
        anonymousClass2.this$0.mCheckSimPinThread = null;
    }
}
