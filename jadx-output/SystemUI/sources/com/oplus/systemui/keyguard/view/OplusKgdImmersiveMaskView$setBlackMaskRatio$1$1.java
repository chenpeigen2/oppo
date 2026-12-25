package com.oplus.systemui.keyguard.view;

import android.animation.ValueAnimator;
import com.oplus.systemui.keyguard.view.OplusKgdImmersiveMaskView;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKgdImmersiveMaskView$setBlackMaskRatio$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object this$0;

    public /* synthetic */ OplusKgdImmersiveMaskView$setBlackMaskRatio$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$r8$classId) {
            case 0:
                ((OplusKgdImmersiveMaskView) this.this$0).updateBlackMaskAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                float fCoerceIn = RangesKt___RangesKt.coerceIn(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f, 1.0f);
                OplusKgdImmersiveMaskView.ImmersiveImageView immersiveImageView = (OplusKgdImmersiveMaskView.ImmersiveImageView) this.this$0;
                int i = OplusKgdImmersiveMaskView.ImmersiveImageView.$r8$clinit;
                immersiveImageView.setTransitionAlpha(1.0f - fCoerceIn);
                break;
        }
    }
}
