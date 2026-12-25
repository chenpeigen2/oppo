package com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage;

import android.view.View;
import android.view.ViewGroup;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.function.BiFunction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ThreeStageSelectSharedTransitionProperty extends ThreeStageShareTransitionProperty {
    private final ViewGroup switcherHostView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage.ThreeStageSelectSharedTransitionProperty$captureValues$1, reason: invalid class name */
    public final class AnonymousClass1 implements BiFunction {
        public /* synthetic */ ThreeStageSelectSharedTransitionProperty this$0;

        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            Float f = (Float) obj2;
            return f.floatValue() == ((Number) this.this$0.getInvalidValue()).floatValue() ? Float.valueOf(this.this$0.getCenterTranslate()) : f;
        }
    }

    public ThreeStageSelectSharedTransitionProperty(ViewGroup viewGroup, int i, ViewGroup viewGroup2) {
        super(viewGroup, i, Float.valueOf(0.0f), Float.valueOf(Float.NEGATIVE_INFINITY));
        this.switcherHostView = viewGroup2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getCenterTranslate() {
        float fFloatValue = ((Number) getInvalidValue()).floatValue();
        ViewGroup targetViewHost = getTargetViewHost();
        View viewFindViewByIdUseCache = targetViewHost != null ? ShareTransitionProperty.Companion.findViewByIdUseCache(targetViewHost, getSharedElementId(), false) : null;
        if (viewFindViewByIdUseCache == null && (viewFindViewByIdUseCache = ShareTransitionProperty.Companion.findViewByIdUseCache(this.switcherHostView, getSharedElementId(), false)) == null) {
            return fFloatValue;
        }
        Object parent = viewFindViewByIdUseCache.getParent();
        return ((((parent instanceof View ? (View) parent : null) != null ? r2.getWidth() : viewFindViewByIdUseCache.getWidth()) - viewFindViewByIdUseCache.getWidth()) / 2.0f) - viewFindViewByIdUseCache.getLeft();
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public void captureValues(List<? extends ViewGroup> list) throws NoSuchFieldException {
        super.captureValues(list);
        HashMap<WeakReference<ViewGroup>, Object> valuesOfDiffState = getValuesOfDiffState();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        valuesOfDiffState.replaceAll(anonymousClass1);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage.ThreeStageShareTransitionProperty
    public ThreeStageShareTransitionProperty createShareTransitionCopy(ViewGroup viewGroup) {
        return new ThreeStageSelectSharedTransitionProperty(viewGroup, getSharedElementId(), this.switcherHostView);
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public Float getValue(View view) {
        return Float.valueOf(view.getTranslationX());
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
        COUISpringAnimation cOUISpringAnimationCreateSpringAnimation$default = ThreeStageShareTransitionProperty.createSpringAnimation$default(this, "三段式开关形变指示器位移动画", 0.35f, 0.0f, 0.0f, 28);
        getSpringAnimParam().setStartValue(fFloatValue);
        getSpringAnimParam().setEndValue(fFloatValue2);
        cOUISpringAnimationCreateSpringAnimation$default.setStartValue(fFloatValue);
        cOUISpringAnimationCreateSpringAnimation$default.animateToFinalPosition(fFloatValue2);
    }

    public void setValue(View view, float f) {
        view.setTranslationX(f);
    }
}
