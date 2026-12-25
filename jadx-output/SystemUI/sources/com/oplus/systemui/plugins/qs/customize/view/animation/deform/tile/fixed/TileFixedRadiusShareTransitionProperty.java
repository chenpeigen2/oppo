package com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed;

import android.view.View;
import android.view.ViewGroup;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedShareTransitionProperty;
import com.oplus.systemui.plugins.qs.customize.view.deformation.DeformationFrameLayout;
import com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView;
import com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import com.oplusos.systemui.common.outline.PathCornerDrawable;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TileFixedRadiusShareTransitionProperty extends TileFixedShareTransitionProperty {
    public static final Companion Companion = new Companion();
    private static final String TAG = "TileFixedRadiusShareTransitionProperty";
    private Float deformCornerWeight;
    private final TileDeformOutlineProvider deformPathProvider;
    public float endRadius;
    private TileFixedShareTransitionProperty.SpringAnimParam springAnimParam;
    private final Lazy springAnimation$delegate;
    public float startRadius;
    private final PathCornerDrawable tileDrawable;
    private final OplusQSResizeableTileView tileView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public static COUISpringAnimation $r8$lambda$DQO9B9RYszZ2UxNA4tVZ2zvqBXI(TileFixedRadiusShareTransitionProperty tileFixedRadiusShareTransitionProperty) {
        COUISpringAnimation cOUISpringAnimationCreateSpringAnimation = tileFixedRadiusShareTransitionProperty.createSpringAnimation("开关固定形变圆角动画", tileFixedRadiusShareTransitionProperty.springAnimParam.getValue(), 0.16f, 0.35f, OliveLinkConnector.SEP_QS_SERVER_NAME);
        TileFixedRadiusShareTransitionProperty$springAnimation$2$1$1 tileFixedRadiusShareTransitionProperty$springAnimation$2$1$1 = new TileFixedRadiusShareTransitionProperty$springAnimation$2$1$1();
        tileFixedRadiusShareTransitionProperty$springAnimation$2$1$1.this$0 = tileFixedRadiusShareTransitionProperty;
        VarHandle.storeStoreFence();
        cOUISpringAnimationCreateSpringAnimation.addUpdateListener(tileFixedRadiusShareTransitionProperty$springAnimation$2$1$1);
        return cOUISpringAnimationCreateSpringAnimation;
    }

    public TileFixedRadiusShareTransitionProperty(ViewGroup viewGroup, int i) {
        super(viewGroup, i, Float.valueOf(0.0f), Float.valueOf(-1.0f));
        OplusQSResizeableTileView oplusQSResizeableTileView = (OplusQSResizeableTileView) viewGroup;
        this.tileView = oplusQSResizeableTileView;
        Object backgroundDrawable = oplusQSResizeableTileView.getBackgroundDrawable();
        PathCornerDrawable pathCornerDrawable = backgroundDrawable instanceof PathCornerDrawable ? (PathCornerDrawable) backgroundDrawable : null;
        this.tileDrawable = pathCornerDrawable;
        this.deformPathProvider = new TileDeformOutlineProvider(pathCornerDrawable != null ? pathCornerDrawable.getCornerRadius() : 0.0f, pathCornerDrawable != null ? pathCornerDrawable.getCornerWeight() : null);
        this.springAnimParam = new TileFixedShareTransitionProperty.SpringAnimParam();
        TileFixedRadiusShareTransitionProperty$$ExternalSyntheticLambda0 tileFixedRadiusShareTransitionProperty$$ExternalSyntheticLambda0 = new TileFixedRadiusShareTransitionProperty$$ExternalSyntheticLambda0();
        tileFixedRadiusShareTransitionProperty$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.springAnimation$delegate = LazyKt__LazyJVMKt.lazy(tileFixedRadiusShareTransitionProperty$$ExternalSyntheticLambda0);
    }

    private final COUISpringAnimation getSpringAnimation() {
        return (COUISpringAnimation) this.springAnimation$delegate.getValue();
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedShareTransitionProperty, com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public void captureValues(List<? extends ViewGroup> list) throws NoSuchFieldException {
        super.captureValues(list);
        getValuesOfDiffState().clear();
        for (ViewGroup viewGroup : list) {
            OplusQSResizeableTileView oplusQSResizeableTileView = (OplusQSResizeableTileView) viewGroup;
            SpanSize tileViewSize = oplusQSResizeableTileView.getTileViewSize();
            TileFixedShareTransitionProperty.Companion companion = TileFixedShareTransitionProperty.Companion;
            if (Intrinsics.areEqual(tileViewSize, companion.getSIZE_1X1())) {
                this.startRadius = oplusQSResizeableTileView.getCornerRadius();
                getValuesOfDiffState().put(new WeakReference<>(viewGroup), Float.valueOf(this.startRadius));
            } else if (Intrinsics.areEqual(tileViewSize, companion.getSIZE_2X1())) {
                this.deformCornerWeight = oplusQSResizeableTileView.getCornerWeight();
                this.endRadius = oplusQSResizeableTileView.getCornerRadius();
                getValuesOfDiffState().put(new WeakReference<>(viewGroup), Float.valueOf(this.endRadius));
            }
        }
        TileFixedShareTransitionProperty.SpringAnimParam springAnimParam = this.springAnimParam;
        SpanSize curSpanSize = getCurSpanSize();
        TileFixedShareTransitionProperty.Companion companion2 = TileFixedShareTransitionProperty.Companion;
        springAnimParam.setValue(Intrinsics.areEqual(curSpanSize, companion2.getSIZE_1X1()) ? 1.0f : 0.0f);
        this.deformPathProvider.setCurrentSpanSize(Intrinsics.areEqual(getCurSpanSize(), companion2.getSIZE_1X1()) ? 1 : 0);
        PathCornerDrawable pathCornerDrawable = this.tileDrawable;
        if (pathCornerDrawable != null) {
            pathCornerDrawable.setBlockPathProvider(this.deformPathProvider);
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedShareTransitionProperty
    public TileFixedShareTransitionProperty createShareTransitionCopy(ViewGroup viewGroup) {
        TileFixedRadiusShareTransitionProperty tileFixedRadiusShareTransitionProperty = new TileFixedRadiusShareTransitionProperty(viewGroup, getSharedElementId());
        tileFixedRadiusShareTransitionProperty.startRadius = this.startRadius;
        tileFixedRadiusShareTransitionProperty.endRadius = this.endRadius;
        tileFixedRadiusShareTransitionProperty.deformCornerWeight = this.deformCornerWeight;
        PathCornerDrawable pathCornerDrawable = tileFixedRadiusShareTransitionProperty.tileDrawable;
        if (pathCornerDrawable != null) {
            pathCornerDrawable.setBlockPathProvider(tileFixedRadiusShareTransitionProperty.deformPathProvider);
        }
        float f = Intrinsics.areEqual(DeformationFrameLayout.Companion.getSize(viewGroup), TileFixedShareTransitionProperty.Companion.getSIZE_1X1()) ? 0.0f : 1.0f;
        TileFixedShareTransitionProperty.SpringAnimParam springAnimParam = this.springAnimParam;
        tileFixedRadiusShareTransitionProperty.springAnimParam = springAnimParam.copy(springAnimParam.value, springAnimParam.velocity, f);
        if (this.springAnimParam.getValue() == tileFixedRadiusShareTransitionProperty.springAnimParam.getFinalPosition()) {
            return tileFixedRadiusShareTransitionProperty;
        }
        COUISpringAnimation springAnimation = tileFixedRadiusShareTransitionProperty.getSpringAnimation();
        springAnimation.setStartValue(tileFixedRadiusShareTransitionProperty.springAnimParam.getValue());
        springAnimation.setStartVelocity(tileFixedRadiusShareTransitionProperty.springAnimParam.getVelocity());
        springAnimation.animateToFinalPosition(tileFixedRadiusShareTransitionProperty.springAnimParam.getFinalPosition());
        return tileFixedRadiusShareTransitionProperty;
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public Float getValue(View view) {
        PathCornerDrawable pathCornerDrawable = this.tileDrawable;
        return Float.valueOf(pathCornerDrawable != null ? pathCornerDrawable.getCornerRadius() : 0.0f);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedShareTransitionProperty
    public final void initPreView() {
        setValue(Float.valueOf(Intrinsics.areEqual(getCurSpanSize(), TileFixedShareTransitionProperty.Companion.getSIZE_1X1()) ? this.endRadius : this.startRadius));
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public final void onTransitionEnd(boolean z) throws NoSuchFieldException {
        super.onTransitionEnd(false);
        if (this.isCreateSpringAnimation) {
            getSpringAnimation().cancel();
        }
        ViewGroup targetViewHost = getTargetViewHost();
        if (targetViewHost != null) {
            setValue(getValueFrom(targetViewHost));
            ShareTransitionProperty.Companion.clearIdCache(targetViewHost, getSharedElementId());
        }
        PathCornerDrawable pathCornerDrawable = this.tileDrawable;
        if (pathCornerDrawable != null) {
            pathCornerDrawable.setBlockPathProvider(null);
        }
    }

    public void setValue(View view, float f) {
        this.deformPathProvider.update(f, this.deformCornerWeight);
        PathCornerDrawable pathCornerDrawable = this.tileDrawable;
        if (pathCornerDrawable != null) {
            pathCornerDrawable.invalidatePath();
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedShareTransitionProperty
    public final void startTransition(float f, float f2, Object obj, Object obj2) {
        ((Number) obj).floatValue();
        float f3 = ((Number) obj2).floatValue() == this.endRadius ? 1.0f : 0.0f;
        this.springAnimParam.setFinalPosition(f3);
        getSpringAnimation().animateToFinalPosition(f3);
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public final /* bridge */ /* synthetic */ void setValue(View view, Object obj) {
        setValue(view, ((Number) obj).floatValue());
    }
}
