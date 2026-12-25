package com.android.systemui.dreams;

import android.animation.ValueAnimator;
import com.android.systemui.complication.ComplicationLayoutParams;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DreamOverlayAnimationsController$translationYAnimator$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ DreamOverlayAnimationsController this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.dreams.DreamOverlayAnimationsController$translationYAnimator$1$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Consumer {
        public /* synthetic */ ValueAnimator $va;
        public /* synthetic */ DreamOverlayAnimationsController this$0;

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            DreamOverlayAnimationsController.access$setElementsTranslationYAtPosition(this.this$0, ((Float) this.$va.getAnimatedValue()).floatValue(), ((Number) obj).intValue());
        }
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        DreamOverlayAnimationsController dreamOverlayAnimationsController = this.this$0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = dreamOverlayAnimationsController;
        anonymousClass1.$va = valueAnimator;
        VarHandle.storeStoreFence();
        ComplicationLayoutParams.iteratePositions(anonymousClass1, 3);
    }
}
