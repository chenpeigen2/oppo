package com.oplus.systemui.qs.base.res.drawable;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.mechanics.haptics.SegmentHaptics$SpringTension$$ExternalSyntheticOutline0;
import com.coui.appcompat.shadowedge.COUIShadowEdgeDrawable;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect;
import com.oplus.systemui.qs.base.res.drawable.GradientTileDrawable;
import com.oplus.systemui.qs.base.res.model.QSDrawableBuilder;
import com.oplus.systemui.qs.base.res.model.QSDrawableConfig;
import com.oplus.systemui.qs.base.res.util.ViewTagUtils;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FluidGlassTileDrawable extends TileLayerDrawable {
    public static final Companion Companion = new Companion();
    private static final FluidGlassStrokeParams QS_TILE_STROKE_PARAMS = new FluidGlassStrokeParams(false, 0, IShadowEdgeEffect.EdgeStyle.EDGE_STYLE_1, IShadowEdgeEffect.ShadowStyle.SHADOW_STYLE_1, 0.4f, 1.0f, 0.0f, 0.35f, 0.9f, 0.7f);
    private final GradientTileDrawable backgroundDrawable;
    private FluidGlassStrokeParams cacheFluidGlassStrokeParams;
    public float cacheRadius;
    public float cacheWeight;
    private FluidGlassStrokeParams fluidGlassStrokeParams;
    private final COUIShadowEdgeDrawable shadeEdgeDrawable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder implements QSDrawableBuilder {
        private final GradientTileDrawable.Builder backgroundBuilder;
        private final FluidGlassStrokeParams fluidGlassStrokeParams;

        public Builder(GradientTileDrawable.Builder builder, FluidGlassStrokeParams fluidGlassStrokeParams) {
            this.backgroundBuilder = builder;
            this.fluidGlassStrokeParams = fluidGlassStrokeParams;
        }

        @Override // com.oplus.systemui.qs.base.res.model.QSDrawableBuilder
        public Drawable build(View view, boolean z, Integer num) {
            FluidGlassTileDrawable fluidGlassDrawableTag = z ? ViewTagUtils.getFluidGlassDrawableTag(view) : null;
            if (fluidGlassDrawableTag != null) {
                fluidGlassDrawableTag.backgroundDrawable.updateStateList(this.backgroundBuilder.getStateListColors());
                fluidGlassDrawableTag.updateStroke(this.fluidGlassStrokeParams);
                return fluidGlassDrawableTag;
            }
            COUIShadowEdgeDrawable cOUIShadowEdgeDrawable = new COUIShadowEdgeDrawable();
            cOUIShadowEdgeDrawable.setEdgeEnable(true);
            cOUIShadowEdgeDrawable.setShadowEnable(true);
            FluidGlassTileDrawable fluidGlassTileDrawable = new FluidGlassTileDrawable(this.backgroundBuilder.build(view, false, num), cOUIShadowEdgeDrawable, this.fluidGlassStrokeParams);
            if (z) {
                ViewTagUtils.setFluidGlassDrawableTag(view, fluidGlassTileDrawable);
            }
            return fluidGlassTileDrawable;
        }

        public final Builder copy(GradientTileDrawable.Builder builder, FluidGlassStrokeParams fluidGlassStrokeParams) {
            return new Builder(builder, fluidGlassStrokeParams);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Builder)) {
                return false;
            }
            Builder builder = (Builder) obj;
            return Intrinsics.areEqual(this.backgroundBuilder, builder.backgroundBuilder) && Intrinsics.areEqual(this.fluidGlassStrokeParams, builder.fluidGlassStrokeParams);
        }

        public final int hashCode() {
            return this.fluidGlassStrokeParams.hashCode() + (this.backgroundBuilder.hashCode() * 31);
        }

        public String toString() {
            return "Builder(backgroundBuilder=" + this.backgroundBuilder + ", fluidGlassStrokeParams=" + this.fluidGlassStrokeParams + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getQS_TILE_STROKE_PARAMS$annotations() {
        }

        public final FluidGlassStrokeParams getQS_TILE_STROKE_PARAMS() {
            return FluidGlassTileDrawable.QS_TILE_STROKE_PARAMS;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FluidGlassStrokeParams {
        public final int cornerType;
        private final IShadowEdgeEffect.EdgeStyle edgeStyle;
        public final float fadeAlphaIn;
        public final float fadeAlphaOut;
        public final float fadeWidthScale;
        public final boolean isDarkMode;
        public final float lineAlpha;
        public final float lineAngle;
        public final float lineWidth;
        private final IShadowEdgeEffect.ShadowStyle shadowStyle;

        public FluidGlassStrokeParams(boolean z, int i, IShadowEdgeEffect.EdgeStyle edgeStyle, IShadowEdgeEffect.ShadowStyle shadowStyle, float f, float f2, float f3, float f4, float f5, float f6) {
            this.isDarkMode = z;
            this.cornerType = i;
            this.edgeStyle = edgeStyle;
            this.shadowStyle = shadowStyle;
            this.lineAlpha = f;
            this.lineWidth = f2;
            this.lineAngle = f3;
            this.fadeAlphaIn = f4;
            this.fadeAlphaOut = f5;
            this.fadeWidthScale = f6;
        }

        public final IShadowEdgeEffect.EdgeStyle component3() {
            return this.edgeStyle;
        }

        public final IShadowEdgeEffect.ShadowStyle component4() {
            return this.shadowStyle;
        }

        public final FluidGlassStrokeParams copy(boolean z, int i, IShadowEdgeEffect.EdgeStyle edgeStyle, IShadowEdgeEffect.ShadowStyle shadowStyle, float f, float f2, float f3, float f4, float f5, float f6) {
            return new FluidGlassStrokeParams(z, i, edgeStyle, shadowStyle, f, f2, f3, f4, f5, f6);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FluidGlassStrokeParams)) {
                return false;
            }
            FluidGlassStrokeParams fluidGlassStrokeParams = (FluidGlassStrokeParams) obj;
            return this.isDarkMode == fluidGlassStrokeParams.isDarkMode && this.cornerType == fluidGlassStrokeParams.cornerType && this.edgeStyle == fluidGlassStrokeParams.edgeStyle && this.shadowStyle == fluidGlassStrokeParams.shadowStyle && Float.compare(this.lineAlpha, fluidGlassStrokeParams.lineAlpha) == 0 && Float.compare(this.lineWidth, fluidGlassStrokeParams.lineWidth) == 0 && Float.compare(this.lineAngle, fluidGlassStrokeParams.lineAngle) == 0 && Float.compare(this.fadeAlphaIn, fluidGlassStrokeParams.fadeAlphaIn) == 0 && Float.compare(this.fadeAlphaOut, fluidGlassStrokeParams.fadeAlphaOut) == 0 && Float.compare(this.fadeWidthScale, fluidGlassStrokeParams.fadeWidthScale) == 0;
        }

        public final int getCornerType() {
            return this.cornerType;
        }

        public final IShadowEdgeEffect.EdgeStyle getEdgeStyle() {
            return this.edgeStyle;
        }

        public final float getFadeAlphaIn() {
            return this.fadeAlphaIn;
        }

        public final float getFadeAlphaOut() {
            return this.fadeAlphaOut;
        }

        public final float getFadeWidthScale() {
            return this.fadeWidthScale;
        }

        public final float getLineAlpha() {
            return this.lineAlpha;
        }

        public final float getLineAngle() {
            return this.lineAngle;
        }

        public final float getLineWidth() {
            return this.lineWidth;
        }

        public final IShadowEdgeEffect.ShadowStyle getShadowStyle() {
            return this.shadowStyle;
        }

        public final int hashCode() {
            return Float.hashCode(this.fadeWidthScale) + ChangeSize$$ExternalSyntheticOutline0.m(this.fadeAlphaOut, ChangeSize$$ExternalSyntheticOutline0.m(this.fadeAlphaIn, ChangeSize$$ExternalSyntheticOutline0.m(this.lineAngle, ChangeSize$$ExternalSyntheticOutline0.m(this.lineWidth, ChangeSize$$ExternalSyntheticOutline0.m(this.lineAlpha, (this.shadowStyle.hashCode() + ((this.edgeStyle.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.cornerType, Boolean.hashCode(this.isDarkMode) * 31, 31)) * 31)) * 31, 31), 31), 31), 31), 31);
        }

        public String toString() {
            IShadowEdgeEffect.EdgeStyle edgeStyle = this.edgeStyle;
            IShadowEdgeEffect.ShadowStyle shadowStyle = this.shadowStyle;
            StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("FluidGlassStrokeParams(isDarkMode=", this.cornerType, ", cornerType=", ", edgeStyle=", this.isDarkMode);
            sbM.append(edgeStyle);
            sbM.append(", shadowStyle=");
            sbM.append(shadowStyle);
            sbM.append(", lineAlpha=");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, this.lineAlpha, ", lineWidth=", this.lineWidth, ", lineAngle=");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, this.lineAngle, ", fadeAlphaIn=", this.fadeAlphaIn, ", fadeAlphaOut=");
            return SegmentHaptics$SpringTension$$ExternalSyntheticOutline0.m(sbM, this.fadeAlphaOut, ", fadeWidthScale=", this.fadeWidthScale, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TileTypeConfig implements QSDrawableConfig {
        private final GradientTileDrawable.TileTypeConfig backgroundConfig;
        private final Lazy defaultTypeBuilder$delegate;
        private final FluidGlassStrokeParams fluidGlassStrokeParams;
        private final Lazy sepHighlightIconBgBuilder$delegate;
        private final Lazy sepHighlightTypeBuilder$delegate;
        private final Lazy sepTileTypeBuilder$delegate;
        private final Lazy staticTypeBgBuilder$delegate;
        private final Lazy stdHighLightTypeBuilder$delegate;
        private final Lazy stdTileTypeBuilder$delegate;

        /* renamed from: $r8$lambda$UdLgnmONkVlEFVs-r-sqE1QLSVo, reason: not valid java name */
        public static Builder m10408$r8$lambda$UdLgnmONkVlEFVsrsqE1QLSVo(TileTypeConfig tileTypeConfig) {
            return new Builder(tileTypeConfig.backgroundConfig.getSepTileTypeBuilder(), tileTypeConfig.fluidGlassStrokeParams);
        }

        /* renamed from: $r8$lambda$VtObGwU-oWGIJIi9WqSHL8BfH84, reason: not valid java name */
        public static Builder m10409$r8$lambda$VtObGwUoWGIJIi9WqSHL8BfH84(TileTypeConfig tileTypeConfig) {
            return new Builder(tileTypeConfig.backgroundConfig.getSepHighlightTypeBuilder(), tileTypeConfig.fluidGlassStrokeParams);
        }

        /* renamed from: $r8$lambda$cORRZ-vLnxGNd0N5VYjf3Xzk2eg, reason: not valid java name */
        public static Builder m10410$r8$lambda$cORRZvLnxGNd0N5VYjf3Xzk2eg(TileTypeConfig tileTypeConfig) {
            return new Builder(tileTypeConfig.backgroundConfig.getDefaultTypeBuilder(), tileTypeConfig.fluidGlassStrokeParams);
        }

        /* renamed from: $r8$lambda$k3pjs2eG5-K_47_9TepDl69LH6A, reason: not valid java name */
        public static Builder m10411$r8$lambda$k3pjs2eG5K_47_9TepDl69LH6A(TileTypeConfig tileTypeConfig) {
            return new Builder(tileTypeConfig.backgroundConfig.getStdTileTypeBuilder(), tileTypeConfig.fluidGlassStrokeParams);
        }

        public static Builder $r8$lambda$lnam5cKI0Lb3VHPOFV04Xv_n1dc(TileTypeConfig tileTypeConfig) {
            return new Builder(tileTypeConfig.backgroundConfig.getSepHighlightIconBgBuilder(), tileTypeConfig.fluidGlassStrokeParams);
        }

        public static Builder $r8$lambda$rXh0ULrS1nOYfdmsYtYxXnKdC98(TileTypeConfig tileTypeConfig) {
            return new Builder(tileTypeConfig.backgroundConfig.getStdTileTypeBuilder(), tileTypeConfig.fluidGlassStrokeParams);
        }

        /* renamed from: $r8$lambda$zQXvIZeTbp6eD5chCTVNF-teQFg, reason: not valid java name */
        public static Builder m10412$r8$lambda$zQXvIZeTbp6eD5chCTVNFteQFg(TileTypeConfig tileTypeConfig) {
            return new Builder(tileTypeConfig.backgroundConfig.getStaticTypeBgBuilder(), tileTypeConfig.fluidGlassStrokeParams);
        }

        public TileTypeConfig(GradientTileDrawable.TileTypeConfig tileTypeConfig, FluidGlassStrokeParams fluidGlassStrokeParams) {
            this.backgroundConfig = tileTypeConfig;
            this.fluidGlassStrokeParams = fluidGlassStrokeParams;
            FluidGlassTileDrawable$TileTypeConfig$$ExternalSyntheticLambda0 fluidGlassTileDrawable$TileTypeConfig$$ExternalSyntheticLambda0 = new FluidGlassTileDrawable$TileTypeConfig$$ExternalSyntheticLambda0(0);
            fluidGlassTileDrawable$TileTypeConfig$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.defaultTypeBuilder$delegate = LazyKt__LazyJVMKt.lazy(fluidGlassTileDrawable$TileTypeConfig$$ExternalSyntheticLambda0);
            FluidGlassTileDrawable$TileTypeConfig$$ExternalSyntheticLambda0 fluidGlassTileDrawable$TileTypeConfig$$ExternalSyntheticLambda02 = new FluidGlassTileDrawable$TileTypeConfig$$ExternalSyntheticLambda0(1);
            fluidGlassTileDrawable$TileTypeConfig$$ExternalSyntheticLambda02.f$0 = this;
            VarHandle.storeStoreFence();
            this.stdTileTypeBuilder$delegate = LazyKt__LazyJVMKt.lazy(fluidGlassTileDrawable$TileTypeConfig$$ExternalSyntheticLambda02);
            FluidGlassTileDrawable$TileTypeConfig$$ExternalSyntheticLambda0 fluidGlassTileDrawable$TileTypeConfig$$ExternalSyntheticLambda03 = new FluidGlassTileDrawable$TileTypeConfig$$ExternalSyntheticLambda0(2);
            fluidGlassTileDrawable$TileTypeConfig$$ExternalSyntheticLambda03.f$0 = this;
            VarHandle.storeStoreFence();
            this.stdHighLightTypeBuilder$delegate = LazyKt__LazyJVMKt.lazy(fluidGlassTileDrawable$TileTypeConfig$$ExternalSyntheticLambda03);
            FluidGlassTileDrawable$TileTypeConfig$$ExternalSyntheticLambda0 fluidGlassTileDrawable$TileTypeConfig$$ExternalSyntheticLambda04 = new FluidGlassTileDrawable$TileTypeConfig$$ExternalSyntheticLambda0(3);
            fluidGlassTileDrawable$TileTypeConfig$$ExternalSyntheticLambda04.f$0 = this;
            VarHandle.storeStoreFence();
            this.sepTileTypeBuilder$delegate = LazyKt__LazyJVMKt.lazy(fluidGlassTileDrawable$TileTypeConfig$$ExternalSyntheticLambda04);
            FluidGlassTileDrawable$TileTypeConfig$$ExternalSyntheticLambda0 fluidGlassTileDrawable$TileTypeConfig$$ExternalSyntheticLambda05 = new FluidGlassTileDrawable$TileTypeConfig$$ExternalSyntheticLambda0(4);
            fluidGlassTileDrawable$TileTypeConfig$$ExternalSyntheticLambda05.f$0 = this;
            VarHandle.storeStoreFence();
            this.sepHighlightTypeBuilder$delegate = LazyKt__LazyJVMKt.lazy(fluidGlassTileDrawable$TileTypeConfig$$ExternalSyntheticLambda05);
            FluidGlassTileDrawable$TileTypeConfig$$ExternalSyntheticLambda0 fluidGlassTileDrawable$TileTypeConfig$$ExternalSyntheticLambda06 = new FluidGlassTileDrawable$TileTypeConfig$$ExternalSyntheticLambda0(5);
            fluidGlassTileDrawable$TileTypeConfig$$ExternalSyntheticLambda06.f$0 = this;
            VarHandle.storeStoreFence();
            this.sepHighlightIconBgBuilder$delegate = LazyKt__LazyJVMKt.lazy(fluidGlassTileDrawable$TileTypeConfig$$ExternalSyntheticLambda06);
            FluidGlassTileDrawable$TileTypeConfig$$ExternalSyntheticLambda0 fluidGlassTileDrawable$TileTypeConfig$$ExternalSyntheticLambda07 = new FluidGlassTileDrawable$TileTypeConfig$$ExternalSyntheticLambda0(6);
            fluidGlassTileDrawable$TileTypeConfig$$ExternalSyntheticLambda07.f$0 = this;
            VarHandle.storeStoreFence();
            this.staticTypeBgBuilder$delegate = LazyKt__LazyJVMKt.lazy(fluidGlassTileDrawable$TileTypeConfig$$ExternalSyntheticLambda07);
        }

        public final TileTypeConfig copy(GradientTileDrawable.TileTypeConfig tileTypeConfig, FluidGlassStrokeParams fluidGlassStrokeParams) {
            return new TileTypeConfig(tileTypeConfig, fluidGlassStrokeParams);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TileTypeConfig)) {
                return false;
            }
            TileTypeConfig tileTypeConfig = (TileTypeConfig) obj;
            return Intrinsics.areEqual(this.backgroundConfig, tileTypeConfig.backgroundConfig) && Intrinsics.areEqual(this.fluidGlassStrokeParams, tileTypeConfig.fluidGlassStrokeParams);
        }

        @Override // com.oplus.systemui.qs.base.res.model.QSDrawableConfig
        public QSDrawableBuilder getDefaultTypeBuilder() {
            return (QSDrawableBuilder) this.defaultTypeBuilder$delegate.getValue();
        }

        @Override // com.oplus.systemui.qs.base.res.model.QSDrawableConfig
        public QSDrawableBuilder getSepHighlightIconBgBuilder() {
            return (QSDrawableBuilder) this.sepHighlightIconBgBuilder$delegate.getValue();
        }

        @Override // com.oplus.systemui.qs.base.res.model.QSDrawableConfig
        public QSDrawableBuilder getSepHighlightTypeBuilder() {
            return (QSDrawableBuilder) this.sepHighlightTypeBuilder$delegate.getValue();
        }

        @Override // com.oplus.systemui.qs.base.res.model.QSDrawableConfig
        public QSDrawableBuilder getSepTileTypeBuilder() {
            return (QSDrawableBuilder) this.sepTileTypeBuilder$delegate.getValue();
        }

        @Override // com.oplus.systemui.qs.base.res.model.QSDrawableConfig
        public QSDrawableBuilder getStaticTypeBgBuilder() {
            return (QSDrawableBuilder) this.staticTypeBgBuilder$delegate.getValue();
        }

        @Override // com.oplus.systemui.qs.base.res.model.QSDrawableConfig
        public QSDrawableBuilder getStdHighLightTypeBuilder() {
            return (QSDrawableBuilder) this.stdHighLightTypeBuilder$delegate.getValue();
        }

        @Override // com.oplus.systemui.qs.base.res.model.QSDrawableConfig
        public QSDrawableBuilder getStdTileTypeBuilder() {
            return (QSDrawableBuilder) this.stdTileTypeBuilder$delegate.getValue();
        }

        public final int hashCode() {
            return this.fluidGlassStrokeParams.hashCode() + (this.backgroundConfig.hashCode() * 31);
        }

        public String toString() {
            return "TileTypeConfig(backgroundConfig=" + this.backgroundConfig + ", fluidGlassStrokeParams=" + this.fluidGlassStrokeParams + ")";
        }
    }

    public FluidGlassTileDrawable(GradientTileDrawable gradientTileDrawable, COUIShadowEdgeDrawable cOUIShadowEdgeDrawable, FluidGlassStrokeParams fluidGlassStrokeParams) {
        super(new Drawable[]{gradientTileDrawable, cOUIShadowEdgeDrawable});
        this.backgroundDrawable = gradientTileDrawable;
        this.shadeEdgeDrawable = cOUIShadowEdgeDrawable;
        this.fluidGlassStrokeParams = fluidGlassStrokeParams;
        this.cacheRadius = Float.NaN;
        this.cacheWeight = Float.NaN;
    }

    public static final FluidGlassStrokeParams getQS_TILE_STROKE_PARAMS() {
        return Companion.getQS_TILE_STROKE_PARAMS();
    }

    public final void applyShadeEdge() {
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable = this.shadeEdgeDrawable;
        FluidGlassStrokeParams fluidGlassStrokeParams = this.fluidGlassStrokeParams;
        boolean z = this.cacheFluidGlassStrokeParams != fluidGlassStrokeParams;
        float fMin = Math.min(Math.min(cOUIShadowEdgeDrawable.getBounds().width(), cOUIShadowEdgeDrawable.getBounds().height()) / 2.0f, getCornerRadius());
        Float cornerWeight = getCornerWeight();
        float fFloatValue = cornerWeight != null ? cornerWeight.floatValue() : 1.0f;
        boolean z2 = Float.isNaN(this.cacheRadius) || this.cacheRadius != fMin;
        boolean z3 = Float.isNaN(this.cacheWeight) || this.cacheWeight != fFloatValue;
        if (z || z2 || z3) {
            if (z) {
                cOUIShadowEdgeDrawable.setCornerRadius(fMin);
                cOUIShadowEdgeDrawable.setWeight(fFloatValue);
                cOUIShadowEdgeDrawable.setIsDarkMode(fluidGlassStrokeParams.isDarkMode);
                cOUIShadowEdgeDrawable.setCornerType(fluidGlassStrokeParams.getCornerType());
                cOUIShadowEdgeDrawable.setEdgeStyle(fluidGlassStrokeParams.getEdgeStyle());
                cOUIShadowEdgeDrawable.setShadowStyle(fluidGlassStrokeParams.getShadowStyle());
                cOUIShadowEdgeDrawable.setLineAlpha(fluidGlassStrokeParams.getLineAlpha());
                cOUIShadowEdgeDrawable.setLineWidth(fluidGlassStrokeParams.getLineWidth());
                cOUIShadowEdgeDrawable.setLineAngle(fluidGlassStrokeParams.getLineAngle());
                cOUIShadowEdgeDrawable.setFadeAlpha(fluidGlassStrokeParams.getFadeAlphaIn(), fluidGlassStrokeParams.getFadeAlphaOut());
                cOUIShadowEdgeDrawable.setFadeWidthScale(fluidGlassStrokeParams.getFadeWidthScale());
                this.cacheFluidGlassStrokeParams = fluidGlassStrokeParams;
            } else {
                if (z2) {
                    cOUIShadowEdgeDrawable.setCornerRadius(fMin);
                }
                if (z3) {
                    cOUIShadowEdgeDrawable.setWeight(fFloatValue);
                }
            }
            this.cacheRadius = fMin;
            this.cacheWeight = fFloatValue;
        }
    }

    @Override // com.oplus.systemui.qs.base.res.drawable.TileLayerDrawable, com.oplusos.systemui.common.outline.PathCornerDrawable
    public final void invalidatePath() {
        super.invalidatePath();
        applyShadeEdge();
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        applyShadeEdge();
    }

    public final void updateStroke(FluidGlassStrokeParams fluidGlassStrokeParams) {
        this.fluidGlassStrokeParams = fluidGlassStrokeParams;
        applyShadeEdge();
        invalidateSelf();
    }
}
