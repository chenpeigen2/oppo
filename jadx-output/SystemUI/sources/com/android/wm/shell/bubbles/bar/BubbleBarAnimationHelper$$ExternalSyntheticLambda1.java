package com.android.wm.shell.bubbles.bar;

import android.util.ArrayMap;
import com.android.wm.shell.bubbles.animation.AnimatableScaleMatrix;
import com.android.wm.shell.shared.animation.PhysicsAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleBarAnimationHelper$$ExternalSyntheticLambda1 implements PhysicsAnimator.UpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleBarAnimationHelper f$0;
    public /* synthetic */ BubbleBarExpandedView f$1;

    public /* synthetic */ BubbleBarAnimationHelper$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.wm.shell.shared.animation.PhysicsAnimator.UpdateListener
    public final void onAnimationUpdateForProperty(Object obj, ArrayMap arrayMap) {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$animateCollapse$3(this.f$1, (AnimatableScaleMatrix) obj, arrayMap);
                break;
            default:
                this.f$0.lambda$animateExpansion$0(this.f$1, (AnimatableScaleMatrix) obj, arrayMap);
                break;
        }
    }
}
