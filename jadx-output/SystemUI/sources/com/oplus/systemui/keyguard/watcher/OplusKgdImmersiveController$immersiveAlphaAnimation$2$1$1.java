package com.oplus.systemui.keyguard.watcher;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusKgdImmersiveController$immersiveAlphaAnimation$2$1$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusKgdImmersiveController this$0;

    public /* synthetic */ OplusKgdImmersiveController$immersiveAlphaAnimation$2$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        switch (this.$r8$classId) {
            case 0:
                if (f < 0.0f) {
                    f = 0.0f;
                }
                this.this$0.setSurfaceAlpha(f <= 1.0f ? f : 1.0f);
                break;
            default:
                OplusKgdImmersiveController.access$applyPipelineCrossfadeProgress(this.this$0, RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f));
                break;
        }
    }
}
