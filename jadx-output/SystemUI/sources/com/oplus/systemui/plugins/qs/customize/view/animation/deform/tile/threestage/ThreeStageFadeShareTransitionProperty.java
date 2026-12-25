package com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage;

import android.view.View;
import android.view.ViewGroup;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ThreeStageFadeShareTransitionProperty extends ThreeStageShareTransitionProperty {
    public ThreeStageFadeShareTransitionProperty(ViewGroup viewGroup, int i) {
        super(viewGroup, i, Float.valueOf(0.0f), Float.valueOf(Float.MIN_VALUE));
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage.ThreeStageShareTransitionProperty
    public ThreeStageShareTransitionProperty createShareTransitionCopy(ViewGroup viewGroup) {
        return new ThreeStageFadeShareTransitionProperty(viewGroup, getSharedElementId());
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public Float getValue(View view) {
        return Float.valueOf(view.getTransitionAlpha());
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage.ThreeStageShareTransitionProperty
    public final void onAnimateUpdate(float f) {
        setValue(Float.valueOf(f));
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public final /* bridge */ /* synthetic */ void setValue(View view, Object obj) {
        setValue(view, ((Number) obj).floatValue());
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage.ThreeStageShareTransitionProperty
    public final void startTransition(Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        COUISpringAnimation cOUISpringAnimationCreateSpringAnimation$default = ThreeStageShareTransitionProperty.createSpringAnimation$default(this, "三段式开关形变透明度渐变动画", 0.2f, 0.0f, 0.0f, 28);
        getSpringAnimParam().setStartValue(fFloatValue);
        getSpringAnimParam().setEndValue(fFloatValue2);
        cOUISpringAnimationCreateSpringAnimation$default.setStartValue(fFloatValue);
        cOUISpringAnimationCreateSpringAnimation$default.animateToFinalPosition(fFloatValue2);
    }

    public void setValue(View view, float f) {
        view.setTransitionAlpha(f);
    }
}
