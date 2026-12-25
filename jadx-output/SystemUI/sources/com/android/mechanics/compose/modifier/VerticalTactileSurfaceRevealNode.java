package com.android.mechanics.compose.modifier;

import androidx.compose.foundation.shape.GenericShape;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.geometry.RoundRectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.CompositingStrategy;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.layout.ApproachIntrinsicMeasureScope;
import androidx.compose.ui.layout.ApproachLayoutModifierNode;
import androidx.compose.ui.layout.ApproachMeasureScope;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import com.android.mechanics.ManagedMotionComputation;
import com.android.mechanics.ManagedMotionValue;
import com.android.mechanics.compose.modifier.MotionDriver;
import com.android.mechanics.debug.DebugMotionValueNode;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect;
import com.android.mechanics.spec.Mapping;
import com.android.mechanics.spec.MotionSpec;
import com.android.mechanics.spec.builder.ComposeMotionBuilderContext;
import com.android.mechanics.spec.builder.MotionBuilderContextKt;
import com.android.mechanics.spec.builder.MotionSpecBuilderImpl;
import com.android.mechanics.spec.builder.MotionSpecBuilderKt;
import com.android.mechanics.spec.builder.MotionSpecBuilderScope;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.math.MathKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class VerticalTactileSurfaceRevealNode extends DelegatingNode implements ApproachLayoutModifierNode, CompositionLocalConsumerModifierNode {
    private final AnimatedValuesForTests animatedValuesForTests;
    public final float deltaY;
    private VerticalTactileSurfaceRevealEffect effectSpec;
    private final String label;
    public ComposeMotionBuilderContext motionBuilderContext;
    public MotionDriver motionDriver;
    private ManagedMotionValue revealHeight;
    private final MutableFloatState lookAheadHeight$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(Float.NaN);
    private final MutableFloatState layoutOffsetY$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(Float.NaN);

    public static Unit $r8$lambda$ObgjY_Jt8VHm5T4Zm20qsCjdjmY(VerticalTactileSurfaceRevealNode verticalTactileSurfaceRevealNode, Placeable placeable, Placeable.PlacementScope placementScope) {
        MotionDriver motionDriver = verticalTactileSurfaceRevealNode.motionDriver;
        if (motionDriver == null) {
            motionDriver = null;
        }
        verticalTactileSurfaceRevealNode.setLayoutOffsetY(Float.intBitsToFloat((int) (motionDriver.mo5177driverOffsettuRUvjQ(placementScope) & 4294967295L)) + verticalTactileSurfaceRevealNode.deltaY);
        if (verticalTactileSurfaceRevealNode.revealHeight == null) {
            MotionDriver motionDriver2 = verticalTactileSurfaceRevealNode.motionDriver;
            MotionDriver motionDriver3 = motionDriver2 != null ? motionDriver2 : null;
            VerticalTactileSurfaceRevealNode$lookAheadMeasure$1$maxHeightDriven$1 verticalTactileSurfaceRevealNode$lookAheadMeasure$1$maxHeightDriven$1 = new VerticalTactileSurfaceRevealNode$lookAheadMeasure$1$maxHeightDriven$1(SnapshotStateKt.derivedStateOf(new VerticalTactileSurfaceRevealNode$lookAheadMeasure$1$maxHeightDriven$2(0, verticalTactileSurfaceRevealNode, VerticalTactileSurfaceRevealNode.class, "spec", "spec()Lcom/android/mechanics/spec/MotionSpec;", 0)), State.class, "value", "getValue()Ljava/lang/Object;", 0);
            String str = verticalTactileSurfaceRevealNode.label;
            if (str == null) {
                str = "";
            }
            ManagedMotionValue managedMotionValueMaxHeightDriven = motionDriver3.maxHeightDriven(verticalTactileSurfaceRevealNode$lookAheadMeasure$1$maxHeightDriven$1, "TactileSurfaceReveal(" + str + ")");
            verticalTactileSurfaceRevealNode.revealHeight = managedMotionValueMaxHeightDriven;
            verticalTactileSurfaceRevealNode.delegate(new DebugMotionValueNode(managedMotionValueMaxHeightDriven));
        }
        placementScope.m3854place70tqf50(placeable, IntOffset.Companion.m4554getZeronOccac(), 0.0f);
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$QOyrn5X3E2HKiwYk4aLFavlB63s(float f, VerticalTactileSurfaceRevealNode verticalTactileSurfaceRevealNode, MotionSpecBuilderScope motionSpecBuilderScope) {
        ((MotionSpecBuilderImpl) motionSpecBuilderScope).mo5266betweenpty0mFM(f, verticalTactileSurfaceRevealNode.getLookAheadHeight() + f, verticalTactileSurfaceRevealNode.effectSpec);
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$X0izvblGTnJv_3o4ACbXozVPgIo(VerticalTactileSurfaceRevealNode verticalTactileSurfaceRevealNode, long j, GraphicsLayerScope graphicsLayerScope) {
        ManagedMotionValue managedMotionValue = verticalTactileSurfaceRevealNode.revealHeight;
        if (managedMotionValue == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
            return null;
        }
        float fM4508constrainHeightK40F9xA = ConstraintsKt.m4508constrainHeightK40F9xA(MathKt.roundToInt(managedMotionValue.getOutput()), j);
        if (fM4508constrainHeightK40F9xA != verticalTactileSurfaceRevealNode.getLookAheadHeight()) {
            float lookAheadHeight = verticalTactileSurfaceRevealNode.getLookAheadHeight();
            ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) graphicsLayerScope;
            reusableGraphicsLayerScope.setClip(true);
            reusableGraphicsLayerScope.setTranslationY((fM4508constrainHeightK40F9xA - lookAheadHeight) / 2.0f);
            VerticalTactileSurfaceRevealNode$$ExternalSyntheticLambda4 verticalTactileSurfaceRevealNode$$ExternalSyntheticLambda4 = new VerticalTactileSurfaceRevealNode$$ExternalSyntheticLambda4();
            verticalTactileSurfaceRevealNode$$ExternalSyntheticLambda4.f$0 = lookAheadHeight;
            verticalTactileSurfaceRevealNode$$ExternalSyntheticLambda4.f$1 = verticalTactileSurfaceRevealNode;
            verticalTactileSurfaceRevealNode$$ExternalSyntheticLambda4.f$2 = reusableGraphicsLayerScope;
            verticalTactileSurfaceRevealNode$$ExternalSyntheticLambda4.f$3 = fM4508constrainHeightK40F9xA;
            VarHandle.storeStoreFence();
            reusableGraphicsLayerScope.setShape(new GenericShape(verticalTactileSurfaceRevealNode$$ExternalSyntheticLambda4));
            float density = reusableGraphicsLayerScope.getDensity() * verticalTactileSurfaceRevealNode.effectSpec.m5191getPhase1HeightMinD9Ej5fM();
            if (density != 0.0f) {
                float f = fM4508constrainHeightK40F9xA / density;
                float f2 = f >= 0.0f ? f : 0.0f;
                if (f2 < 1.0f) {
                    reusableGraphicsLayerScope.setAlpha(f2);
                    reusableGraphicsLayerScope.mo3075setCompositingStrategyaDBOjCE(CompositingStrategy.Companion.m3052getModulateAlphaNrFUSI());
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$_iH7RoCB4W4F6uDGn9cHsbYebJA(float f, VerticalTactileSurfaceRevealNode verticalTactileSurfaceRevealNode, GraphicsLayerScope graphicsLayerScope, float f2, Path path, Size size) {
        float phase2HeightPercentStart = verticalTactileSurfaceRevealNode.effectSpec.getPhase2HeightPercentStart() * f;
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) graphicsLayerScope;
        float density = reusableGraphicsLayerScope.getDensity() * verticalTactileSurfaceRevealNode.effectSpec.m5192getPhase1MarginXD9Ej5fM();
        if (density > phase2HeightPercentStart) {
            density = phase2HeightPercentStart;
        }
        float f3 = phase2HeightPercentStart - f2;
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        float f4 = (f3 / phase2HeightPercentStart) * density;
        float f5 = -reusableGraphicsLayerScope.getTranslationY();
        Rect rectM2861Recttz77jQw = RectKt.m2861Recttz77jQw((Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(f5) & 4294967295L), (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (size.packedValue >> 32)) - (f4 * 2.0f)) << 32));
        float density2 = reusableGraphicsLayerScope.getDensity() * ((Dp) verticalTactileSurfaceRevealNode.effectSpec.getMaxCornerSize().invoke()).value;
        float f6 = f / 2.0f;
        if (density2 > f6) {
            density2 = f6;
        }
        float f7 = f2 / 2.0f;
        if (f7 <= density2) {
            density2 = f7;
        }
        AnimatedValuesForTests animatedValuesForTests = verticalTactileSurfaceRevealNode.animatedValuesForTests;
        if (animatedValuesForTests != null) {
            animatedValuesForTests.setOffsetY(f5);
            verticalTactileSurfaceRevealNode.animatedValuesForTests.setHeight(f2);
            verticalTactileSurfaceRevealNode.animatedValuesForTests.setRadius(density2);
        }
        if (density2 == 0.0f) {
            path.addRect(rectM2861Recttz77jQw, Path.Direction.CounterClockwise);
        } else {
            path.addRoundRect(RoundRectKt.m2869RoundRectsniSvfs(rectM2861Recttz77jQw, (Float.floatToRawIntBits(density2) << 32) | (Float.floatToRawIntBits(density2) & 4294967295L)), Path.Direction.CounterClockwise);
        }
        return Unit.INSTANCE;
    }

    public VerticalTactileSurfaceRevealNode(float f, VerticalTactileSurfaceRevealEffect verticalTactileSurfaceRevealEffect, String str, AnimatedValuesForTests animatedValuesForTests) {
        this.deltaY = f;
        this.effectSpec = verticalTactileSurfaceRevealEffect;
        this.label = str;
        this.animatedValuesForTests = animatedValuesForTests;
    }

    public static final MotionSpec access$spec(VerticalTactileSurfaceRevealNode verticalTactileSurfaceRevealNode) {
        MotionDriver motionDriver = verticalTactileSurfaceRevealNode.motionDriver;
        if (motionDriver == null) {
            motionDriver = null;
        }
        int iOrdinal = motionDriver.getVerticalState().ordinal();
        if (iOrdinal == 0) {
            ComposeMotionBuilderContext composeMotionBuilderContext = verticalTactileSurfaceRevealNode.motionBuilderContext;
            return MotionSpecBuilderKt.m5271fixedSpatialValueSpecsSCGfME$default(composeMotionBuilderContext != null ? composeMotionBuilderContext : null, 0.0f, 0L, 6);
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                ComposeMotionBuilderContext composeMotionBuilderContext2 = verticalTactileSurfaceRevealNode.motionBuilderContext;
                return MotionSpecBuilderKt.m5271fixedSpatialValueSpecsSCGfME$default(composeMotionBuilderContext2 != null ? composeMotionBuilderContext2 : null, verticalTactileSurfaceRevealNode.getLookAheadHeight(), 0L, 6);
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        float layoutOffsetY = verticalTactileSurfaceRevealNode.getLayoutOffsetY();
        ComposeMotionBuilderContext composeMotionBuilderContext3 = verticalTactileSurfaceRevealNode.motionBuilderContext;
        ComposeMotionBuilderContext composeMotionBuilderContext4 = composeMotionBuilderContext3 != null ? composeMotionBuilderContext3 : null;
        Mapping.Fixed zero = Mapping.Companion.getZero();
        VerticalTactileSurfaceRevealNode$$ExternalSyntheticLambda5 verticalTactileSurfaceRevealNode$$ExternalSyntheticLambda5 = new VerticalTactileSurfaceRevealNode$$ExternalSyntheticLambda5();
        verticalTactileSurfaceRevealNode$$ExternalSyntheticLambda5.f$0 = layoutOffsetY;
        verticalTactileSurfaceRevealNode$$ExternalSyntheticLambda5.f$1 = verticalTactileSurfaceRevealNode;
        VarHandle.storeStoreFence();
        return MotionSpecBuilderKt.m5275spatialMotionSpec4OEwqks$default(composeMotionBuilderContext4, zero, verticalTactileSurfaceRevealNode$$ExternalSyntheticLambda5, 14);
    }

    private final float getLayoutOffsetY() {
        return this.layoutOffsetY$delegate.getFloatValue();
    }

    private final float getLookAheadHeight() {
        return this.lookAheadHeight$delegate.getFloatValue();
    }

    private final void setLayoutOffsetY(float f) {
        ((SnapshotMutableFloatStateImpl) this.layoutOffsetY$delegate).setFloatValue(f);
    }

    private final void setLookAheadHeight(float f) {
        ((SnapshotMutableFloatStateImpl) this.lookAheadHeight$delegate).setFloatValue(f);
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    /* renamed from: approachMeasure-3p2s80s */
    public MeasureResult mo67approachMeasure3p2s80s(ApproachMeasureScope approachMeasureScope, Measurable measurable, long j) {
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(j);
        int width = placeableMo3825measureBRTryo0.getWidth();
        int height = placeableMo3825measureBRTryo0.getHeight();
        VerticalTactileSurfaceRevealNode$$ExternalSyntheticLambda1 verticalTactileSurfaceRevealNode$$ExternalSyntheticLambda1 = new VerticalTactileSurfaceRevealNode$$ExternalSyntheticLambda1();
        verticalTactileSurfaceRevealNode$$ExternalSyntheticLambda1.f$0 = placeableMo3825measureBRTryo0;
        verticalTactileSurfaceRevealNode$$ExternalSyntheticLambda1.f$1 = this;
        verticalTactileSurfaceRevealNode$$ExternalSyntheticLambda1.f$2 = j;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(approachMeasureScope, width, height, null, verticalTactileSurfaceRevealNode$$ExternalSyntheticLambda1, 4, null);
    }

    public final float getDeltaY() {
        return this.deltaY;
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    /* renamed from: isMeasurementApproachInProgress-ozmzZPI */
    public final boolean mo68isMeasurementApproachInProgressozmzZPI(long j) {
        ManagedMotionValue managedMotionValue = this.revealHeight;
        if (managedMotionValue == null) {
            return false;
        }
        MotionDriver motionDriver = this.motionDriver;
        if (motionDriver == null) {
            motionDriver = null;
        }
        return motionDriver.getVerticalState() == MotionDriver.State.Transition || !((ManagedMotionComputation) managedMotionValue).isStable();
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public /* bridge */ /* synthetic */ boolean isPlacementApproachInProgress(Placeable.PlacementScope placementScope, LayoutCoordinates layoutCoordinates) {
        return super.isPlacementApproachInProgress(placementScope, layoutCoordinates);
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public /* bridge */ /* synthetic */ int maxApproachIntrinsicHeight(ApproachIntrinsicMeasureScope approachIntrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxApproachIntrinsicHeight(approachIntrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public /* bridge */ /* synthetic */ int maxApproachIntrinsicWidth(ApproachIntrinsicMeasureScope approachIntrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxApproachIntrinsicWidth(approachIntrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode, androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode, androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode, androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo50measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        if (!measureScope.isLookingAhead()) {
            Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(j);
            int width = placeableMo3825measureBRTryo0.getWidth();
            int height = placeableMo3825measureBRTryo0.getHeight();
            VerticalTactileSurfaceRevealNode$$ExternalSyntheticLambda0 verticalTactileSurfaceRevealNode$$ExternalSyntheticLambda0 = new VerticalTactileSurfaceRevealNode$$ExternalSyntheticLambda0();
            verticalTactileSurfaceRevealNode$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo0;
            VarHandle.storeStoreFence();
            return MeasureScope.layout$default(measureScope, width, height, null, verticalTactileSurfaceRevealNode$$ExternalSyntheticLambda0, 4, null);
        }
        Placeable placeableMo3825measureBRTryo02 = measurable.mo3825measureBRTryo0(j);
        setLookAheadHeight(placeableMo3825measureBRTryo02.getHeight());
        int width2 = placeableMo3825measureBRTryo02.getWidth();
        int height2 = placeableMo3825measureBRTryo02.getHeight();
        VerticalTactileSurfaceRevealNode$$ExternalSyntheticLambda2 verticalTactileSurfaceRevealNode$$ExternalSyntheticLambda2 = new VerticalTactileSurfaceRevealNode$$ExternalSyntheticLambda2();
        verticalTactileSurfaceRevealNode$$ExternalSyntheticLambda2.f$0 = this;
        verticalTactileSurfaceRevealNode$$ExternalSyntheticLambda2.f$1 = placeableMo3825measureBRTryo02;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, width2, height2, null, verticalTactileSurfaceRevealNode$$ExternalSyntheticLambda2, 4, null);
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public /* bridge */ /* synthetic */ int minApproachIntrinsicHeight(ApproachIntrinsicMeasureScope approachIntrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minApproachIntrinsicHeight(approachIntrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public /* bridge */ /* synthetic */ int minApproachIntrinsicWidth(ApproachIntrinsicMeasureScope approachIntrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minApproachIntrinsicWidth(approachIntrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode, androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode, androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        this.motionDriver = MotionDriverKt.findMotionDriver(this);
        this.motionBuilderContext = MotionBuilderContextKt.motionBuilderContext(this);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        ManagedMotionValue managedMotionValue = this.revealHeight;
        if (managedMotionValue != null) {
            ((ManagedMotionComputation) managedMotionValue).dispose();
        }
        this.revealHeight = null;
    }

    public final void update(VerticalTactileSurfaceRevealEffect verticalTactileSurfaceRevealEffect) {
        this.effectSpec = verticalTactileSurfaceRevealEffect;
    }
}
