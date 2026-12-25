package com.android.wm.shell.bubbles;

import android.util.ArrayMap;
import com.android.wm.shell.bubbles.animation.AnimatableScaleMatrix;
import com.android.wm.shell.shared.animation.PhysicsAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleStackView$$ExternalSyntheticLambda10 implements PhysicsAnimator.UpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleStackView f$0;

    public /* synthetic */ BubbleStackView$$ExternalSyntheticLambda10(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.wm.shell.shared.animation.PhysicsAnimator.UpdateListener
    public final void onAnimationUpdateForProperty(Object obj, ArrayMap arrayMap) {
        int i = this.$r8$classId;
        BubbleStackView bubbleStackView = this.f$0;
        AnimatableScaleMatrix animatableScaleMatrix = (AnimatableScaleMatrix) obj;
        switch (i) {
            case 0:
                bubbleStackView.lambda$showExpandedViewIfNeeded$32(animatableScaleMatrix, arrayMap);
                break;
            case 1:
                bubbleStackView.lambda$animateOverflowExpansion$38(animatableScaleMatrix, arrayMap);
                break;
            case 2:
                bubbleStackView.lambda$animateSwitchBubbles$45(animatableScaleMatrix, arrayMap);
                break;
            default:
                bubbleStackView.lambda$hideExpandedViewIfNeeded$31(animatableScaleMatrix, arrayMap);
                break;
        }
    }
}
