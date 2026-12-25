package com.oplus.systemui.qs.slider.temporarilytips;

import android.animation.ValueAnimator;
import android.widget.TextView;
import com.android.systemui.util.ConvenienceExtensionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsDetailTemporarilyTipsManager$animateHide$1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TextView $targetTextView;
    public /* synthetic */ OplusQsDetailTemporarilyTipsManager this$0;

    public /* synthetic */ OplusQsDetailTemporarilyTipsManager$animateHide$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$r8$classId) {
            case 0:
                OplusQsDetailTemporarilyTipsManager oplusQsDetailTemporarilyTipsManager = this.this$0;
                if (!oplusQsDetailTemporarilyTipsManager.isDestroy && Intrinsics.areEqual(SequencesKt___SequencesKt.firstOrNull(ConvenienceExtensionsKt.getChildren(oplusQsDetailTemporarilyTipsManager.temporarilyTipsContainer)), this.$targetTextView)) {
                    this.$targetTextView.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    break;
                }
                break;
            default:
                OplusQsDetailTemporarilyTipsManager oplusQsDetailTemporarilyTipsManager2 = this.this$0;
                if (!oplusQsDetailTemporarilyTipsManager2.isDestroy && Intrinsics.areEqual(SequencesKt___SequencesKt.firstOrNull(ConvenienceExtensionsKt.getChildren(oplusQsDetailTemporarilyTipsManager2.temporarilyTipsContainer)), this.$targetTextView)) {
                    this.$targetTextView.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    break;
                }
                break;
        }
    }
}
