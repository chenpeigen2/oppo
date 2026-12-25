package com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MoveAnim$xAnimation$1$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MoveAnim this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.updateTranslation(Float.valueOf(f - r1.getIntArray()[0]), null);
                break;
            default:
                this.this$0.updateTranslation(null, Float.valueOf(f - r1.getIntArray()[1]));
                break;
        }
    }
}
