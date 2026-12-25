package com.oplus.systemui.subdisplay.keyguard;

import com.oplus.keyguard.security.view.OplusKeyguardInputView;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SubDisplayKeyguardWindowViewController$mSubKeyguardStateCallback$2$1 extends SubKeyguardStateCallback {
    public /* synthetic */ SubDisplayKeyguardWindowViewController this$0;

    @Override // com.oplus.systemui.subdisplay.keyguard.SubKeyguardStateCallback
    public final void onCountDownStateChanged(int i, int i2) {
        SubDisplayKeyguardWindowViewController subDisplayKeyguardWindowViewController = this.this$0;
        switch (i) {
            case 13:
            case 14:
            case 15:
            case 16:
                if ((((SubDisplayKeyguardWindowView) subDisplayKeyguardWindowViewController.mView).getActiveView() instanceof OplusKeyguardInputView) && (subDisplayKeyguardWindowViewController.lastTime == 0 || i == 13)) {
                    ((SubDisplayKeyguardWindowView) subDisplayKeyguardWindowViewController.mView).keyguardViewToTipView();
                }
                subDisplayKeyguardWindowViewController.lastTime = i2;
                break;
        }
        if (i == 12) {
            subDisplayKeyguardWindowViewController.lastTime = 0;
            SubDisplayKeyguardWindowView subDisplayKeyguardWindowView = (SubDisplayKeyguardWindowView) subDisplayKeyguardWindowViewController.mView;
            SubDisplayKeyguardWindowViewController$$ExternalSyntheticLambda0 subDisplayKeyguardWindowViewController$$ExternalSyntheticLambda0 = new SubDisplayKeyguardWindowViewController$$ExternalSyntheticLambda0(2);
            subDisplayKeyguardWindowViewController$$ExternalSyntheticLambda0.f$0 = subDisplayKeyguardWindowViewController;
            VarHandle.storeStoreFence();
            subDisplayKeyguardWindowView.tipViewToKeyguardView(subDisplayKeyguardWindowViewController$$ExternalSyntheticLambda0);
        }
    }
}
