package com.android.wm.shell.bubbles.bar;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleEducationViewController$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleEducationViewController f$0;

    public /* synthetic */ BubbleEducationViewController$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        BubbleEducationViewController bubbleEducationViewController = this.f$0;
        switch (i) {
            case 0:
                return BubbleEducationViewController.showManageEducation$lambda$15(bubbleEducationViewController);
            case 1:
                return BubbleEducationViewController.scrimView_delegate$lambda$2(bubbleEducationViewController);
            case 2:
                return BubbleEducationViewController.controller_delegate$lambda$3(bubbleEducationViewController);
            default:
                return BubbleEducationViewController.showStackEducation$lambda$10(bubbleEducationViewController);
        }
    }
}
