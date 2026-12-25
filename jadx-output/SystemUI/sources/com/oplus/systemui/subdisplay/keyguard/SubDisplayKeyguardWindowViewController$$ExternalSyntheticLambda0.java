package com.oplus.systemui.subdisplay.keyguard;

import android.view.View;
import com.oplus.systemui.subdisplay.security.OplusSubDisplayBouncerController;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SubDisplayKeyguardWindowViewController$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SubDisplayKeyguardWindowViewController f$0;

    public /* synthetic */ SubDisplayKeyguardWindowViewController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        View passwordDiskActive;
        int i = this.$r8$classId;
        SubDisplayKeyguardWindowViewController subDisplayKeyguardWindowViewController = this.f$0;
        switch (i) {
            case 0:
                subDisplayKeyguardWindowViewController.dismiss();
                break;
            case 1:
                SubDisplayKeyguardWindowViewController$mSubKeyguardStateCallback$2$1 subDisplayKeyguardWindowViewController$mSubKeyguardStateCallback$2$1 = new SubDisplayKeyguardWindowViewController$mSubKeyguardStateCallback$2$1();
                subDisplayKeyguardWindowViewController$mSubKeyguardStateCallback$2$1.this$0 = subDisplayKeyguardWindowViewController;
                VarHandle.storeStoreFence();
                break;
            case 2:
                OplusSubDisplayBouncerController oplusSubDisplayBouncerController = subDisplayKeyguardWindowViewController.subDisplayBouncerController;
                if (oplusSubDisplayBouncerController != null && (passwordDiskActive = oplusSubDisplayBouncerController.setPasswordDiskActive(subDisplayKeyguardWindowViewController.subDisplayUiController)) != null) {
                    ((SubDisplayKeyguardWindowView) subDisplayKeyguardWindowViewController.mView).setActiveView(passwordDiskActive);
                }
                break;
            default:
                OplusSubDisplayBouncerController oplusSubDisplayBouncerController2 = subDisplayKeyguardWindowViewController.subDisplayBouncerController;
                ((SubDisplayKeyguardWindowView) subDisplayKeyguardWindowViewController.mView).setActiveView(oplusSubDisplayBouncerController2 != null ? oplusSubDisplayBouncerController2.setPasswordDiskActive(subDisplayKeyguardWindowViewController.subDisplayUiController) : null);
                break;
        }
        return Unit.INSTANCE;
    }
}
