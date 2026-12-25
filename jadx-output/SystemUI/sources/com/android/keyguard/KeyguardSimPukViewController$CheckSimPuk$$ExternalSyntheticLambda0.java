package com.android.keyguard;

import android.telephony.PinResult;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardSimPukViewController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardSimPukViewController$CheckSimPuk$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ KeyguardSimPukViewController.AnonymousClass2 f$0;
    public /* synthetic */ PinResult f$1;

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardSimPukViewController.AnonymousClass2 anonymousClass2 = this.f$0;
        PinResult pinResult = this.f$1;
        int i = anonymousClass2.mSubId;
        switch (anonymousClass2.$r8$classId) {
            case 0:
                StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "onSimCheckResponse (", ") empty One result ");
                sbM.append(pinResult.toString());
                Log.d("KeyguardSimPukView", sbM.toString());
                if (pinResult.getAttemptsRemaining() >= 0) {
                    anonymousClass2.this$0.mRemainingAttempts = pinResult.getAttemptsRemaining();
                    KeyguardSimPukViewController keyguardSimPukViewController = anonymousClass2.this$0;
                    keyguardSimPukViewController.mMessageAreaController.setMessage(((KeyguardSimPukView) keyguardSimPukViewController.mView).getPukPasswordErrorMessage(pinResult.getAttemptsRemaining(), true, KeyguardEsimArea.isEsimLocked(anonymousClass2.this$0.mSubId, ((KeyguardSimPukView) anonymousClass2.this$0.mView).getContext())));
                    break;
                }
                break;
            default:
                KeyguardSimPukView keyguardSimPukView = (KeyguardSimPukView) anonymousClass2.this$0.mView;
                KeyguardSimPukViewController$3$$ExternalSyntheticLambda0 keyguardSimPukViewController$3$$ExternalSyntheticLambda0 = new KeyguardSimPukViewController$3$$ExternalSyntheticLambda0();
                keyguardSimPukViewController$3$$ExternalSyntheticLambda0.f$0 = anonymousClass2;
                keyguardSimPukViewController$3$$ExternalSyntheticLambda0.f$1 = pinResult;
                keyguardSimPukViewController$3$$ExternalSyntheticLambda0.f$2 = i;
                VarHandle.storeStoreFence();
                keyguardSimPukView.post(keyguardSimPukViewController$3$$ExternalSyntheticLambda0);
                break;
        }
    }
}
