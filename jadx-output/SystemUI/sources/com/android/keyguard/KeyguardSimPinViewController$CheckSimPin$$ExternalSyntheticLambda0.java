package com.android.keyguard;

import android.content.res.Resources;
import android.telephony.PinResult;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardSimPinViewController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardSimPinViewController$CheckSimPin$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ KeyguardSimPinViewController.AnonymousClass2 f$0;
    public /* synthetic */ PinResult f$1;

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        KeyguardSimPinViewController.AnonymousClass2 anonymousClass2 = this.f$0;
        PinResult pinResult = this.f$1;
        int i = anonymousClass2.mSubId;
        switch (anonymousClass2.$r8$classId) {
            case 0:
                KeyguardSimPinView keyguardSimPinView = (KeyguardSimPinView) anonymousClass2.this$0.mView;
                KeyguardSimPinViewController$2$$ExternalSyntheticLambda0 keyguardSimPinViewController$2$$ExternalSyntheticLambda0 = new KeyguardSimPinViewController$2$$ExternalSyntheticLambda0();
                keyguardSimPinViewController$2$$ExternalSyntheticLambda0.f$0 = anonymousClass2;
                keyguardSimPinViewController$2$$ExternalSyntheticLambda0.f$1 = pinResult;
                keyguardSimPinViewController$2$$ExternalSyntheticLambda0.f$2 = i;
                VarHandle.storeStoreFence();
                keyguardSimPinView.post(keyguardSimPinViewController$2$$ExternalSyntheticLambda0);
                break;
            default:
                StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "onSimCheckResponse (", ") empty One result ");
                sbM.append(pinResult.toString());
                Log.d("KeyguardSimPinView", sbM.toString());
                if (pinResult.getAttemptsRemaining() >= 0) {
                    anonymousClass2.this$0.mRemainingAttempts = pinResult.getAttemptsRemaining();
                    anonymousClass2.this$0.setLockedSimMessage();
                    break;
                }
                break;
        }
    }
}
