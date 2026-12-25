package com.oplus.systemui.plugins.qs.bottom;

import com.oplus.systemui.qs.base.springtransition.FadeTransition;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSBottomComponent$onExitEditMode$$inlined$doOnPreDraw$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusQSBottomComponent this$0;

    public /* synthetic */ OplusQSBottomComponent$onExitEditMode$$inlined$doOnPreDraw$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                FadeTransition fadeTransition = (FadeTransition) this.this$0.getTransitionProperties().fetchTransitionProperty(this.this$0.indicatorContainer, FadeTransition.class);
                this.this$0.indicatorAnimator.playAnimation(((Number) fadeTransition.getStartValue()).floatValue(), ((Number) fadeTransition.getEndValue()).floatValue());
                break;
            default:
                FadeTransition fadeTransition2 = (FadeTransition) this.this$0.getTransitionProperties().fetchTransitionProperty(this.this$0.indicatorContainer, FadeTransition.class);
                this.this$0.indicatorAnimator.playAnimation(((Number) fadeTransition2.getStartValue()).floatValue(), ((Number) fadeTransition2.getEndValue()).floatValue());
                break;
        }
    }
}
