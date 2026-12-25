package com.android.wm.shell.bubbles;

import android.util.ArrayMap;
import com.android.wm.shell.bubbles.animation.AnimatableScaleMatrix;
import com.android.wm.shell.shared.animation.PhysicsAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleStackView$$ExternalSyntheticLambda1 implements PhysicsAnimator.UpdateListener {
    public /* synthetic */ BubbleStackView f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ float f$2;

    @Override // com.android.wm.shell.shared.animation.PhysicsAnimator.UpdateListener
    public final void onAnimationUpdateForProperty(Object obj, ArrayMap arrayMap) {
        this.f$0.lambda$expandBubble$34(this.f$1, this.f$2, (AnimatableScaleMatrix) obj, arrayMap);
    }
}
