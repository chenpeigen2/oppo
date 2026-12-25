package com.android.keyguard;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.telephony.PinResult;
import android.util.Log;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardSimPukViewController;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardSimPukViewController$3$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ KeyguardSimPukViewController.AnonymousClass2 f$0;
    public /* synthetic */ PinResult f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        KeyguardSimPukViewController.AnonymousClass2 anonymousClass2 = this.f$0;
        PinResult pinResult = this.f$1;
        int i = this.f$2;
        ProgressDialog progressDialog = anonymousClass2.this$0.mSimUnlockProgressDialog;
        if (progressDialog != null) {
            progressDialog.hide();
        }
        ((KeyguardSimPukView) anonymousClass2.this$0.mView).resetPasswordText(true, pinResult.getResult() != 0);
        int result = pinResult.getResult();
        KeyguardSimPukViewController keyguardSimPukViewController = anonymousClass2.this$0;
        if (result == 0) {
            keyguardSimPukViewController.mKeyguardUpdateMonitor.reportSimUnlocked(i);
            KeyguardSimPukViewController keyguardSimPukViewController2 = anonymousClass2.this$0;
            keyguardSimPukViewController2.mRemainingAttempts = -1;
            keyguardSimPukViewController2.mShowDefaultMessage = true;
            keyguardSimPukViewController2.getKeyguardSecurityCallback().dismiss(anonymousClass2.this$0.mSelectedUserInteractor.getSelectedUserId(), KeyguardSecurityModel.SecurityMode.SimPuk);
        } else {
            keyguardSimPukViewController.mShowDefaultMessage = false;
            int result2 = pinResult.getResult();
            KeyguardSimPukViewController keyguardSimPukViewController3 = anonymousClass2.this$0;
            KeyguardMessageAreaController keyguardMessageAreaController = keyguardSimPukViewController3.mMessageAreaController;
            if (result2 == 1) {
                keyguardMessageAreaController.setMessage(((KeyguardSimPukView) keyguardSimPukViewController3.mView).getPukPasswordErrorMessage(pinResult.getAttemptsRemaining(), false, KeyguardEsimArea.isEsimLocked(anonymousClass2.this$0.mSubId, ((KeyguardSimPukView) anonymousClass2.this$0.mView).getContext())));
                int attemptsRemaining = pinResult.getAttemptsRemaining();
                KeyguardSimPukViewController keyguardSimPukViewController4 = anonymousClass2.this$0;
                if (attemptsRemaining <= 2) {
                    int attemptsRemaining2 = pinResult.getAttemptsRemaining();
                    KeyguardSimPukView keyguardSimPukView = (KeyguardSimPukView) keyguardSimPukViewController4.mView;
                    String pukPasswordErrorMessage = keyguardSimPukView.getPukPasswordErrorMessage(attemptsRemaining2, false, KeyguardEsimArea.isEsimLocked(keyguardSimPukViewController4.mSubId, keyguardSimPukView.getContext()));
                    AlertDialog alertDialog = keyguardSimPukViewController4.mRemainingAttemptsDialog;
                    if (alertDialog == null) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(((KeyguardSimPukView) keyguardSimPukViewController4.mView).getContext());
                        builder.setMessage(pukPasswordErrorMessage);
                        builder.setCancelable(false);
                        builder.setNeutralButton(R.string.ok, (DialogInterface.OnClickListener) null);
                        AlertDialog alertDialogCreate = builder.create();
                        keyguardSimPukViewController4.mRemainingAttemptsDialog = alertDialogCreate;
                        alertDialogCreate.getWindow().setType(2009);
                    } else {
                        alertDialog.setMessage(pukPasswordErrorMessage);
                    }
                    keyguardSimPukViewController4.mRemainingAttemptsDialog.show();
                } else {
                    keyguardSimPukViewController4.mMessageAreaController.setMessage(((KeyguardSimPukView) keyguardSimPukViewController4.mView).getPukPasswordErrorMessage(pinResult.getAttemptsRemaining(), false, KeyguardEsimArea.isEsimLocked(anonymousClass2.this$0.mSubId, ((KeyguardSimPukView) anonymousClass2.this$0.mView).getContext())));
                }
            } else {
                keyguardMessageAreaController.setMessage(((KeyguardSimPukView) keyguardSimPukViewController3.mView).getResources().getString(R.string.kg_password_puk_failed));
            }
            Log.d("KeyguardSimPukView", "verifyPasswordAndUnlock  UpdateSim.onSimCheckResponse:  attemptsRemaining=" + pinResult.getAttemptsRemaining());
        }
        anonymousClass2.this$0.mStateMachine.reset();
        anonymousClass2.this$0.mCheckSimPukThread = null;
    }
}
