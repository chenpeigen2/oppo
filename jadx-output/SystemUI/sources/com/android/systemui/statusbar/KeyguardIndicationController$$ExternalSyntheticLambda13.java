package com.android.systemui.statusbar;

import android.text.TextUtils;
import com.android.systemui.keyguard.KeyguardIndication;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class KeyguardIndicationController$$ExternalSyntheticLambda13 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardIndicationController f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ KeyguardIndicationController$$ExternalSyntheticLambda13(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                KeyguardIndicationController keyguardIndicationController = this.f$0;
                CharSequence charSequence = (CharSequence) this.f$1;
                if (((KeyguardStateControllerImpl) keyguardIndicationController.mKeyguardStateController).mShowing) {
                    keyguardIndicationController.mRotateTextViewController.updateIndication(1, new KeyguardIndication.Builder().setMessage(charSequence).setTextColor(keyguardIndicationController.getInitialTextColorState()).build(), false);
                    break;
                }
                break;
            default:
                KeyguardIndicationController keyguardIndicationController2 = this.f$0;
                String str = (String) this.f$1;
                if (!TextUtils.isEmpty(str) && ((KeyguardStateControllerImpl) keyguardIndicationController2.mKeyguardStateController).mShowing) {
                    keyguardIndicationController2.mRotateTextViewController.updateIndication(0, new KeyguardIndication.Builder().setMessage(str).setTextColor(keyguardIndicationController2.getInitialTextColorState()).build(), false);
                    break;
                } else {
                    keyguardIndicationController2.mRotateTextViewController.hideIndication(0);
                    break;
                }
                break;
        }
    }
}
