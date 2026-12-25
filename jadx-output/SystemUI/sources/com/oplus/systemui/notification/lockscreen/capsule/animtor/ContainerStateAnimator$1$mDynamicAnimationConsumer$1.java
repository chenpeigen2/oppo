package com.oplus.systemui.notification.lockscreen.capsule.animtor;

import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ContainerStateAnimator$1$mDynamicAnimationConsumer$1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ContainerStateAnimator this$0;

    public /* synthetic */ ContainerStateAnimator$1$mDynamicAnimationConsumer$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.animatorSet.add((DynamicAnimation) obj);
                break;
            default:
                this.this$0.animatorSet.add((COUIDynamicAnimation) obj);
                break;
        }
    }
}
