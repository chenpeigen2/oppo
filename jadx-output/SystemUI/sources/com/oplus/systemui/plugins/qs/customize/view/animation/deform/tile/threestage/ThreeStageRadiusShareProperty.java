package com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage;

import android.util.MathUtils;
import android.view.View;
import android.view.ViewGroup;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView;
import com.oplus.systemui.qs.base.tile.OplusQsDeformRadiusParam;
import com.oplusos.systemui.common.model.SpanCache;
import com.oplusos.systemui.common.outline.PathCornerDrawable;
import com.oplusos.systemui.common.outline.RoundRectOutlineProvider;
import com.oplusos.systemui.common.util.OplusQsSmoothRoundUtil;
import com.oplusos.systemui.common.util.OplusRoundParams;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.function.BiFunction;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ThreeStageRadiusShareProperty extends ThreeStageShareTransitionProperty {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ThreeStageRadiusShareProperty";
    private final OplusQsDeformRadiusParam curRadiusParam;
    private final RoundRectOutlineProvider deformPathProvider;
    private final PathCornerDrawable tileDrawable;
    private final OplusQSResizeableTileView tileView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage.ThreeStageRadiusShareProperty$captureValues$1, reason: invalid class name */
    public final class AnonymousClass1 implements BiFunction {
        public /* synthetic */ ThreeStageRadiusShareProperty this$0;

        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            OplusQSResizeableTileView oplusQSResizeableTileView = (OplusQSResizeableTileView) ((WeakReference) obj).get();
            if (Intrinsics.areEqual(oplusQSResizeableTileView.getTileViewSize(), SpanCache.ONE_X_ONE)) {
                return new OplusQsDeformRadiusParam(oplusQSResizeableTileView.getViewRadius(), oplusQSResizeableTileView.getViewRadius(), 0.0f);
            }
            OplusRoundParams fullCornerParams = OplusQsSmoothRoundUtil.getFullCornerParams(oplusQSResizeableTileView.getViewRadius());
            OplusQsDeformRadiusParam oplusQsDeformRadiusParam = new OplusQsDeformRadiusParam(4);
            oplusQsDeformRadiusParam.setRadius(oplusQSResizeableTileView.getViewRadius());
            oplusQsDeformRadiusParam.setWeight(fullCornerParams.getWeight());
            oplusQsDeformRadiusParam.setSmoothRadius(fullCornerParams.getRadius());
            this.this$0.curRadiusParam.setWeight(fullCornerParams.getWeight());
            return oplusQsDeformRadiusParam;
        }
    }

    public ThreeStageRadiusShareProperty(ViewGroup viewGroup, int i) {
        super(viewGroup, i, new OplusQsDeformRadiusParam(7), new OplusQsDeformRadiusParam(7));
        OplusQSResizeableTileView oplusQSResizeableTileView = (OplusQSResizeableTileView) viewGroup;
        this.tileView = oplusQSResizeableTileView;
        Object backgroundDrawable = oplusQSResizeableTileView.getBackgroundDrawable();
        PathCornerDrawable pathCornerDrawable = backgroundDrawable instanceof PathCornerDrawable ? (PathCornerDrawable) backgroundDrawable : null;
        this.tileDrawable = pathCornerDrawable;
        this.deformPathProvider = new RoundRectOutlineProvider(pathCornerDrawable != null ? pathCornerDrawable.getCornerRadius() : 0.0f, pathCornerDrawable != null ? pathCornerDrawable.getCornerWeight() : null);
        this.curRadiusParam = new OplusQsDeformRadiusParam(7);
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public void captureValues(List<? extends ViewGroup> list) throws NoSuchFieldException {
        super.captureValues(list);
        HashMap<WeakReference<ViewGroup>, Object> valuesOfDiffState = getValuesOfDiffState();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        valuesOfDiffState.replaceAll(anonymousClass1);
        PathCornerDrawable pathCornerDrawable = this.tileDrawable;
        if (pathCornerDrawable != null) {
            pathCornerDrawable.setBlockPathProvider(this.deformPathProvider);
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage.ThreeStageShareTransitionProperty
    public ThreeStageShareTransitionProperty createShareTransitionCopy(ViewGroup viewGroup) {
        ThreeStageRadiusShareProperty threeStageRadiusShareProperty = new ThreeStageRadiusShareProperty(viewGroup, getSharedElementId());
        threeStageRadiusShareProperty.curRadiusParam.setWeight(this.curRadiusParam.getWeight());
        PathCornerDrawable pathCornerDrawable = threeStageRadiusShareProperty.tileDrawable;
        if (pathCornerDrawable != null) {
            pathCornerDrawable.setBlockPathProvider(threeStageRadiusShareProperty.deformPathProvider);
        }
        return threeStageRadiusShareProperty;
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public OplusQsDeformRadiusParam getValue(View view) {
        OplusQsDeformRadiusParam deformPathProvider = this.tileView.getDeformPathProvider();
        return deformPathProvider == null ? new OplusQsDeformRadiusParam(7) : deformPathProvider;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage.ThreeStageShareTransitionProperty
    public final void onAnimateUpdate(float f) {
        this.curRadiusParam.setSmoothRadius(f);
        if (((OplusQsDeformRadiusParam) getStartValue()).getSmoothRadius() == ((OplusQsDeformRadiusParam) getEndValue()).getSmoothRadius()) {
            this.curRadiusParam.setRadius(((OplusQsDeformRadiusParam) getStartValue()).getRadius());
        } else {
            this.curRadiusParam.setRadius(MathUtils.lerp(((OplusQsDeformRadiusParam) getStartValue()).getRadius(), ((OplusQsDeformRadiusParam) getEndValue()).getRadius(), (f - ((OplusQsDeformRadiusParam) getStartValue()).getSmoothRadius()) / (((OplusQsDeformRadiusParam) getEndValue()).getSmoothRadius() - ((OplusQsDeformRadiusParam) getStartValue()).getSmoothRadius())));
        }
        setValue(this.curRadiusParam);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage.ThreeStageShareTransitionProperty, com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public final void onTransitionEnd(boolean z) throws NoSuchFieldException {
        super.onTransitionEnd(false);
        this.tileView.setDeformPathProvider(null);
        PathCornerDrawable pathCornerDrawable = this.tileDrawable;
        if (pathCornerDrawable != null) {
            pathCornerDrawable.setBlockPathProvider(null);
        }
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public void setValue(View view, OplusQsDeformRadiusParam oplusQsDeformRadiusParam) {
        this.deformPathProvider.update(oplusQsDeformRadiusParam.getRadius(), Float.valueOf(oplusQsDeformRadiusParam.getWeight()));
        this.tileView.setDeformPathProvider(oplusQsDeformRadiusParam);
        PathCornerDrawable pathCornerDrawable = this.tileDrawable;
        if (pathCornerDrawable != null) {
            pathCornerDrawable.invalidatePath();
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage.ThreeStageShareTransitionProperty
    public void startTransition(OplusQsDeformRadiusParam oplusQsDeformRadiusParam, OplusQsDeformRadiusParam oplusQsDeformRadiusParam2) {
        COUISpringAnimation cOUISpringAnimationCreateSpringAnimation$default = ThreeStageShareTransitionProperty.createSpringAnimation$default(this, "三段式开关形变圆角动画", 0.35f, 0.16f, 0.0f, 24);
        getSpringAnimParam().setStartValue(oplusQsDeformRadiusParam.getSmoothRadius());
        getSpringAnimParam().setEndValue(oplusQsDeformRadiusParam2.getSmoothRadius());
        cOUISpringAnimationCreateSpringAnimation$default.setStartValue(getSpringAnimParam().getStartValue());
        cOUISpringAnimationCreateSpringAnimation$default.animateToFinalPosition(getSpringAnimParam().getEndValue());
    }
}
