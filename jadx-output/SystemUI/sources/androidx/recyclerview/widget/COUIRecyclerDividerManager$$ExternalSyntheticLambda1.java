package androidx.recyclerview.widget;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class COUIRecyclerDividerManager$$ExternalSyntheticLambda1 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ COUIRecyclerDividerManager f$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        COUIRecyclerDividerManager cOUIRecyclerDividerManager = this.f$0;
        if (cOUIRecyclerDividerManager.mClearPressStateOnAnimEnd) {
            cOUIRecyclerDividerManager.mClearPressStateOnAnimEnd = false;
            cOUIRecyclerDividerManager.clearPressDividerState();
        }
    }
}
