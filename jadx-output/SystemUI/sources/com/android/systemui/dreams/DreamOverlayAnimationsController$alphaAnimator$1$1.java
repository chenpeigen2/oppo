package com.android.systemui.dreams;

import android.animation.ValueAnimator;
import com.android.systemui.complication.ComplicationLayoutParams;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DreamOverlayAnimationsController$alphaAnimator$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ float $from;
    public /* synthetic */ int $positions;
    public /* synthetic */ float $to;
    public /* synthetic */ DreamOverlayAnimationsController this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.dreams.DreamOverlayAnimationsController$alphaAnimator$1$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Consumer {
        public /* synthetic */ float $from;
        public /* synthetic */ float $to;
        public /* synthetic */ ValueAnimator $va;
        public /* synthetic */ DreamOverlayAnimationsController this$0;

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            DreamOverlayAnimationsController.access$setElementsAlphaAtPosition(this.this$0, ((Float) this.$va.getAnimatedValue()).floatValue(), ((Number) obj).intValue(), this.$to < this.$from);
        }
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        DreamOverlayAnimationsController dreamOverlayAnimationsController = this.this$0;
        float f = this.$to;
        float f2 = this.$from;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = dreamOverlayAnimationsController;
        anonymousClass1.$va = valueAnimator;
        anonymousClass1.$to = f;
        anonymousClass1.$from = f2;
        VarHandle.storeStoreFence();
        ComplicationLayoutParams.iteratePositions(anonymousClass1, this.$positions);
    }
}
