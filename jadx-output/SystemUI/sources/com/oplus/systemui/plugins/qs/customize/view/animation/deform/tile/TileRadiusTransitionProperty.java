package com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile;

import android.view.View;
import android.view.ViewGroup;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.TileShareTransitionProperty;
import com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView;
import com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty;
import com.oplus.systemui.qs.base.tile.OplusQsDeformRadiusParam;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.util.OplusQsSmoothRoundUtil;
import com.oplusos.systemui.common.util.OplusRoundParams;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt__RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TileRadiusTransitionProperty extends TileShareTransitionProperty {
    private final OplusQsDeformRadiusParam curRadiusParam;
    private SpanSize currentSpanSize;
    private OplusQsDeformRadiusParam endRadiusParam;
    private SpanSize endSpanSize;
    public float realOnexOneRadius;
    public float realTwoxOneRadius;
    public float realTwoxTwoRadius;
    private TileShareTransitionProperty.SpringAnimParam springAnimParam;
    private final Lazy springAnimation$delegate;
    private OplusQsDeformRadiusParam startRadiusParam;
    private SpanSize startSpanSize;
    public static final Companion Companion = new Companion();
    private static final ClosedFloatingPointRange DEFORM_TWO_TO_ONE_RESIZE_PROGRESS_RANGE = RangesKt__RangesKt.rangeTo(0.0f, 0.3f);
    private static final ClosedFloatingPointRange DEFORM_ONE_TO_TWO_RESIZE_PROGRESS_RANGE = RangesKt__RangesKt.rangeTo(0.3f, 1.0f);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ClosedFloatingPointRange getDEFORM_ONE_TO_TWO_RESIZE_PROGRESS_RANGE() {
            return TileRadiusTransitionProperty.DEFORM_ONE_TO_TWO_RESIZE_PROGRESS_RANGE;
        }

        public final ClosedFloatingPointRange getDEFORM_TWO_TO_ONE_RESIZE_PROGRESS_RANGE() {
            return TileRadiusTransitionProperty.DEFORM_TWO_TO_ONE_RESIZE_PROGRESS_RANGE;
        }
    }

    public TileRadiusTransitionProperty(ViewGroup viewGroup, int i) {
        super(viewGroup, i, new OplusQsDeformRadiusParam(7), new OplusQsDeformRadiusParam(7));
        this.currentSpanSize = getCurSpanSize();
        this.startSpanSize = getCurSpanSize();
        this.endSpanSize = getCurSpanSize();
        this.startRadiusParam = new OplusQsDeformRadiusParam(7);
        this.endRadiusParam = new OplusQsDeformRadiusParam(7);
        this.curRadiusParam = new OplusQsDeformRadiusParam(7);
        this.springAnimParam = new TileShareTransitionProperty.SpringAnimParam();
        TileRadiusTransitionProperty$$ExternalSyntheticLambda0 tileRadiusTransitionProperty$$ExternalSyntheticLambda0 = new TileRadiusTransitionProperty$$ExternalSyntheticLambda0();
        tileRadiusTransitionProperty$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.springAnimation$delegate = LazyKt__LazyJVMKt.lazy(tileRadiusTransitionProperty$$ExternalSyntheticLambda0);
    }

    private final COUISpringAnimation getSpringAnimation() {
        return (COUISpringAnimation) this.springAnimation$delegate.getValue();
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.TileShareTransitionProperty, com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public void captureValues(List<? extends ViewGroup> list) throws NoSuchFieldException {
        super.captureValues(list);
        TileShareTransitionProperty.Companion companion = TileShareTransitionProperty.Companion;
        OplusQSResizeableTileView tileViewHost = getTileViewHost(companion.getSIZE_1X1());
        if (tileViewHost != null) {
            this.realOnexOneRadius = tileViewHost.getViewRadius();
        }
        OplusQSResizeableTileView tileViewHost2 = getTileViewHost(companion.getSIZE_2X1());
        if (tileViewHost2 != null) {
            this.realTwoxOneRadius = tileViewHost2.getViewRadius();
            OplusRoundParams roundParams = OplusQsSmoothRoundUtil.getRoundParams(tileViewHost2.getContext(), this.realTwoxOneRadius);
            if (roundParams != null) {
                this.curRadiusParam.setWeight(roundParams.getWeight());
            }
        }
        OplusQSResizeableTileView tileViewHost3 = getTileViewHost(companion.getSIZE_2X2());
        if (tileViewHost3 != null) {
            this.realTwoxTwoRadius = tileViewHost3.getViewRadius();
        }
        OplusQSResizeableTileView tileViewHost4 = getTileViewHost(getCurSpanSize());
        if (tileViewHost4 != null) {
            this.startRadiusParam.setRadius(tileViewHost4.getViewRadius());
            OplusRoundParams roundParams2 = OplusQsSmoothRoundUtil.getRoundParams(tileViewHost4.getContext(), this.realTwoxOneRadius);
            if (roundParams2 != null) {
                this.curRadiusParam.setWeight(roundParams2.getWeight());
                this.curRadiusParam.setSmoothRadius(roundParams2.getRadius());
            }
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.TileShareTransitionProperty
    public TileShareTransitionProperty createShareTransitionCopy(ViewGroup viewGroup) {
        TileRadiusTransitionProperty tileRadiusTransitionProperty = new TileRadiusTransitionProperty(viewGroup, getSharedElementId());
        tileRadiusTransitionProperty.startRadiusParam = this.startRadiusParam;
        tileRadiusTransitionProperty.endRadiusParam = this.endRadiusParam;
        OplusQsDeformRadiusParam oplusQsDeformRadiusParam = tileRadiusTransitionProperty.curRadiusParam;
        oplusQsDeformRadiusParam.setRadius(this.curRadiusParam.getRadius());
        oplusQsDeformRadiusParam.setWeight(this.curRadiusParam.getWeight());
        oplusQsDeformRadiusParam.setSmoothRadius(this.curRadiusParam.getSmoothRadius());
        TileShareTransitionProperty.SpringAnimParam springAnimParam = this.springAnimParam;
        tileRadiusTransitionProperty.springAnimParam = springAnimParam.copy(springAnimParam.value, springAnimParam.velocity, springAnimParam.finalPosition);
        tileRadiusTransitionProperty.setValue(this.curRadiusParam);
        if (this.springAnimParam.getValue() == this.springAnimParam.getFinalPosition()) {
            return tileRadiusTransitionProperty;
        }
        COUISpringAnimation springAnimation = tileRadiusTransitionProperty.getSpringAnimation();
        springAnimation.setStartValue(this.springAnimParam.getValue());
        springAnimation.setStartVelocity(this.springAnimParam.getVelocity());
        springAnimation.animateToFinalPosition(this.springAnimParam.getFinalPosition());
        return tileRadiusTransitionProperty;
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public OplusQsDeformRadiusParam getValue(View view) {
        OplusQsDeformRadiusParam deformPathProvider;
        OplusQSResizeableTileView oplusQSResizeableTileView = view instanceof OplusQSResizeableTileView ? (OplusQSResizeableTileView) view : null;
        return (oplusQSResizeableTileView == null || (deformPathProvider = oplusQSResizeableTileView.getDeformPathProvider()) == null) ? (OplusQsDeformRadiusParam) getDefValue() : deformPathProvider;
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public final void onTransitionEnd(boolean z) throws NoSuchFieldException {
        OplusQSResizeableTileView tileViewHost;
        OplusQSResizeableTileView tileViewHost2;
        super.onTransitionEnd(false);
        if (this.isCreateSpringAnimation) {
            getSpringAnimation().cancel();
        }
        SpanSize spanSize = this.endSpanSize;
        if (spanSize != null && (tileViewHost2 = getTileViewHost(spanSize)) != null) {
            tileViewHost2.setDeformPathProvider(null);
        }
        SpanSize spanSize2 = this.startSpanSize;
        if (spanSize2 != null && (tileViewHost = getTileViewHost(spanSize2)) != null) {
            tileViewHost.setDeformPathProvider(null);
        }
        ((OplusQSResizeableTileView) getTargetViewHost()).setDeformPathProvider(null);
        ViewGroup targetViewHost = getTargetViewHost();
        if (targetViewHost != null) {
            ShareTransitionProperty.Companion.clearIdCache(targetViewHost, getSharedElementId());
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.TileShareTransitionProperty
    public void setProgress(SpanSize spanSize, SpanSize spanSize2, float f, float f2) {
        SpanSize size_2x2;
        ClosedFloatingPointRange closedFloatingPointRange = DEFORM_TWO_TO_ONE_RESIZE_PROGRESS_RANGE;
        if ((closedFloatingPointRange.contains(Float.valueOf(f)) && closedFloatingPointRange.contains(Float.valueOf(f2))) || closedFloatingPointRange.contains(Float.valueOf(f))) {
            size_2x2 = TileShareTransitionProperty.Companion.getSIZE_1X1();
        } else {
            ClosedFloatingPointRange closedFloatingPointRange2 = DEFORM_ONE_TO_TWO_RESIZE_PROGRESS_RANGE;
            size_2x2 = (closedFloatingPointRange2.contains(Float.valueOf(f)) && closedFloatingPointRange2.contains(Float.valueOf(f2)) && getSupportSize2x2()) ? TileShareTransitionProperty.Companion.getSIZE_2X2() : closedFloatingPointRange2.contains(Float.valueOf(f)) ? TileShareTransitionProperty.Companion.getSIZE_2X1() : TileShareTransitionProperty.Companion.getSIZE_1X1();
        }
        this.endSpanSize = size_2x2;
        if (Intrinsics.areEqual(this.currentSpanSize, size_2x2)) {
            return;
        }
        this.startSpanSize = this.currentSpanSize;
        SpanSize spanSize3 = this.endSpanSize;
        this.currentSpanSize = spanSize3;
        if (spanSize3 != null) {
            OplusQsDeformRadiusParam oplusQsDeformRadiusParam = this.endRadiusParam;
            TileShareTransitionProperty.Companion companion = TileShareTransitionProperty.Companion;
            oplusQsDeformRadiusParam.setRadius(Intrinsics.areEqual(spanSize3, companion.getSIZE_1X1()) ? this.realOnexOneRadius : Intrinsics.areEqual(spanSize3, companion.getSIZE_2X1()) ? this.realTwoxOneRadius : Intrinsics.areEqual(spanSize3, companion.getSIZE_2X2()) ? this.realTwoxTwoRadius : 0.0f);
        }
        float value = this.springAnimParam.getValue();
        OplusQsDeformRadiusParam oplusQsDeformRadiusParam2 = this.startRadiusParam;
        if (value >= 0.5f) {
            oplusQsDeformRadiusParam2.setRadius(this.endRadiusParam.getRadius());
            this.endRadiusParam.setRadius(this.curRadiusParam.getRadius());
            this.springAnimParam.setFinalPosition(0.0f);
        } else {
            oplusQsDeformRadiusParam2.setRadius(this.curRadiusParam.getRadius());
            this.springAnimParam.setFinalPosition(1.0f);
        }
        getSpringAnimation().animateToFinalPosition(this.springAnimParam.getFinalPosition());
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public void setValue(View view, OplusQsDeformRadiusParam oplusQsDeformRadiusParam) {
        OplusQSResizeableTileView oplusQSResizeableTileView = view instanceof OplusQSResizeableTileView ? (OplusQSResizeableTileView) view : null;
        if (oplusQSResizeableTileView != null) {
            oplusQSResizeableTileView.setDeformPathProvider(oplusQsDeformRadiusParam);
        }
    }
}
