package com.android.systemui.animation;

import com.android.systemui.animation.DialogTransitionAnimator;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DialogTransitionAnimator$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ DialogTransitionAnimator$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                return DialogTransitionAnimator.m5466$r8$lambda$Wrj1qPWg4B4ikANohTz0QcLYFQ((DialogTransitionAnimator) obj2, (AnimatedDialog) obj);
            default:
                DialogTransitionAnimator.Controller controller = (DialogTransitionAnimator.Controller) obj2;
                DialogTransitionAnimator.Companion companion = DialogTransitionAnimator.Companion;
                return controller;
        }
    }
}
