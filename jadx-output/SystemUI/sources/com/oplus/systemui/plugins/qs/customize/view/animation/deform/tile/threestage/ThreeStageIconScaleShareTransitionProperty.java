package com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage;

import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.R;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.function.BiFunction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ThreeStageIconScaleShareTransitionProperty extends ThreeStageShareTransitionProperty {
    private View oneXOneIcon;
    public final int oneXOneIconWidth;
    public int selectedIconWidth;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage.ThreeStageIconScaleShareTransitionProperty$captureValues$1, reason: invalid class name */
    public final class AnonymousClass1 implements BiFunction {
        public /* synthetic */ ThreeStageIconScaleShareTransitionProperty this$0;

        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            Float f = (Float) obj2;
            if (f.floatValue() != ((Number) this.this$0.getInvalidValue()).floatValue()) {
                return f;
            }
            ThreeStageIconScaleShareTransitionProperty threeStageIconScaleShareTransitionProperty = this.this$0;
            int i = threeStageIconScaleShareTransitionProperty.selectedIconWidth;
            return Float.valueOf(i > 0 ? threeStageIconScaleShareTransitionProperty.oneXOneIconWidth / i : ((Number) threeStageIconScaleShareTransitionProperty.getDefValue()).floatValue());
        }
    }

    public ThreeStageIconScaleShareTransitionProperty(ViewGroup viewGroup, int i, int i2) {
        super(viewGroup, i, Float.valueOf(1.0f), Float.valueOf(-1.0f));
        this.oneXOneIconWidth = i2;
        View viewFindViewById = viewGroup.findViewById(R.id.qs_icon);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(4);
        } else {
            viewFindViewById = null;
        }
        this.oneXOneIcon = viewFindViewById;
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
        return new ThreeStageIconScaleShareTransitionProperty(viewGroup, getSharedElementId(), this.oneXOneIconWidth);
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public Float getValue(View view) {
        this.selectedIconWidth = view.getWidth();
        return Float.valueOf(view.getScaleX());
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage.ThreeStageShareTransitionProperty
    public final void onAnimateUpdate(float f) {
        setValue(Float.valueOf(f));
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage.ThreeStageShareTransitionProperty, com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public final void onTransitionEnd(boolean z) throws NoSuchFieldException {
        super.onTransitionEnd(false);
        View view = this.oneXOneIcon;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public final /* bridge */ /* synthetic */ void setValue(View view, Object obj) {
        setValue(view, ((Number) obj).floatValue());
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage.ThreeStageShareTransitionProperty
    public final void startTransition(Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        View view = this.oneXOneIcon;
        if (view != null) {
            view.setVisibility(4);
        }
        COUISpringAnimation cOUISpringAnimationCreateSpringAnimation$default = ThreeStageShareTransitionProperty.createSpringAnimation$default(this, "三段式开关形变icon缩放动画", 0.35f, 0.0f, 0.0f, 28);
        getSpringAnimParam().setStartValue(fFloatValue);
        getSpringAnimParam().setEndValue(fFloatValue2);
        cOUISpringAnimationCreateSpringAnimation$default.setStartValue(fFloatValue);
        cOUISpringAnimationCreateSpringAnimation$default.animateToFinalPosition(fFloatValue2);
    }

    public void setValue(View view, float f) {
        view.setScaleX(f);
        view.setScaleY(f);
    }
}
