package com.coui.appcompat.poplist;

import android.graphics.Rect;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class COUITouchRecyclerView$$ExternalSyntheticLambda0 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ COUITouchRecyclerView f$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) throws ClassNotFoundException {
        COUITouchRecyclerView cOUITouchRecyclerView = this.f$0;
        Rect rect = cOUITouchRecyclerView.mSharedMaskAnimStart;
        float f3 = (rect.left + rect.right) / 2.0f;
        float f4 = (rect.top + rect.bottom) / 2.0f;
        Rect rect2 = cOUITouchRecyclerView.mSharedMaskAnimEnd;
        float f5 = (rect2.left + rect2.right) / 2.0f;
        float fSqrt = (float) Math.sqrt(Math.pow(((rect2.top + rect2.bottom) / 2.0f) - f4, 2.0d) + Math.pow(f5 - f3, 2.0d));
        float fMax = Math.max(0.0f, Math.min(1.0f, fSqrt > 0.0f ? f / fSqrt : 1.0f));
        Rect rect3 = new Rect(cOUITouchRecyclerView.mSharedMaskBounds);
        Rect rect4 = cOUITouchRecyclerView.mSharedMaskAnimStart;
        Rect rect5 = cOUITouchRecyclerView.mSharedMaskAnimEnd;
        cOUITouchRecyclerView.mSharedMaskBounds.set(Math.round(((rect5.left - r2) * fMax) + rect4.left), Math.round(((rect5.top - r3) * fMax) + rect4.top), Math.round(((rect5.right - r4) * fMax) + rect4.right), Math.round(((rect5.bottom - r10) * fMax) + rect4.bottom));
        float f6 = cOUITouchRecyclerView.mSharedMaskStartCornerRadius;
        cOUITouchRecyclerView.mSharedMaskCurrentCornerRadius = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(cOUITouchRecyclerView.mSharedMaskEndCornerRadius, f6, fMax, f6);
        float f7 = cOUITouchRecyclerView.mSharedMaskStartWeight;
        cOUITouchRecyclerView.mSharedMaskCurrentWeight = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(cOUITouchRecyclerView.mSharedMaskEndWeight, f7, fMax, f7);
        cOUITouchRecyclerView.updateSharedMaskPath();
        cOUITouchRecyclerView.mSharedMaskDrawable.setBounds(cOUITouchRecyclerView.mSharedMaskBounds);
        if (!cOUITouchRecyclerView.mSharedMaskIsExiting) {
            cOUITouchRecyclerView.maskPressed();
        }
        rect3.union(cOUITouchRecyclerView.mSharedMaskBounds);
        cOUITouchRecyclerView.invalidate(rect3);
    }
}
