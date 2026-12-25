package com.coui.appcompat.poplist;

import android.graphics.Rect;
import android.util.Log;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class COUITouchRecyclerView$$ExternalSyntheticLambda1 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ COUITouchRecyclerView f$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) throws ClassNotFoundException {
        COUITouchRecyclerView cOUITouchRecyclerView = this.f$0;
        Rect rect = cOUITouchRecyclerView.mSharedMaskBounds;
        if (z) {
            if (!rect.isEmpty()) {
                cOUITouchRecyclerView.mSharedMaskDrawable.setBounds(cOUITouchRecyclerView.mSharedMaskBounds);
            }
            if (COUITouchRecyclerView.COUI_DEBUG) {
                Log.d("COUITouchRecyclerView", "startSharedMaskAnim: animation canceled, keeping current bounds: " + cOUITouchRecyclerView.mSharedMaskBounds);
                return;
            }
            return;
        }
        rect.set(cOUITouchRecyclerView.mSharedMaskAnimEnd);
        cOUITouchRecyclerView.mSharedMaskCurrentCornerRadius = cOUITouchRecyclerView.mSharedMaskEndCornerRadius;
        cOUITouchRecyclerView.mSharedMaskCurrentWeight = cOUITouchRecyclerView.mSharedMaskEndWeight;
        cOUITouchRecyclerView.updateSharedMaskPath();
        cOUITouchRecyclerView.mSharedMaskDrawable.setBounds(cOUITouchRecyclerView.mSharedMaskBounds);
        if (!cOUITouchRecyclerView.mSharedMaskIsExiting) {
            cOUITouchRecyclerView.maskPressed();
        }
        cOUITouchRecyclerView.invalidate(cOUITouchRecyclerView.mSharedMaskBounds);
    }
}
