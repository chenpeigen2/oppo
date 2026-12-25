package com.android.mechanics.compose.modifier;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.CompositingStrategy;
import androidx.compose.ui.graphics.GraphicsLayerScope;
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
import androidx.compose.ui.unit.IntOffset;
import com.android.mechanics.ManagedMotionComputation;
import com.android.mechanics.ManagedMotionValue;
import com.android.mechanics.compose.modifier.MotionDriver;
import com.android.mechanics.debug.DebugMotionValueNode;
import com.android.mechanics.effects.FixedValue;
import com.android.mechanics.spec.builder.ComposeMotionBuilderContext;
import com.android.mechanics.spec.builder.MotionBuilderContextKt;
import com.android.mechanics.spec.builder.MotionSpecBuilderImpl;
import com.android.mechanics.spec.builder.MotionSpecBuilderScope;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FadeContentRevealNode extends DelegatingNode implements ApproachLayoutModifierNode, CompositionLocalConsumerModifierNode {
    public final float deltaY;
    private final String label;
    public ComposeMotionBuilderContext motionBuilderContext;
    public MotionDriver motionDriver;
    private ManagedMotionValue revealAlpha;
    private final MutableFloatState lookAheadHeight$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(Float.NaN);
    private final MutableFloatState layoutOffsetY$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(Float.NaN);

    /* renamed from: $r8$lambda$L9ve4esHXvp_hGwyc2-CEWA8s7w, reason: not valid java name */
    public static Unit m5175$r8$lambda$L9ve4esHXvp_hGwyc2CEWA8s7w(FadeContentRevealNode fadeContentRevealNode, Placeable placeable, Placeable.PlacementScope placementScope) {
        MotionDriver motionDriver = fadeContentRevealNode.motionDriver;
        if (motionDriver == null) {
            motionDriver = null;
        }
        fadeContentRevealNode.setLayoutOffsetY(Float.intBitsToFloat((int) (motionDriver.mo5177driverOffsettuRUvjQ(placementScope) & 4294967295L)) + fadeContentRevealNode.deltaY);
        if (fadeContentRevealNode.revealAlpha == null) {
            MotionDriver motionDriver2 = fadeContentRevealNode.motionDriver;
            MotionDriver motionDriver3 = motionDriver2 != null ? motionDriver2 : null;
            FadeContentRevealNode$lookAheadMeasure$1$maxHeightDriven$1 fadeContentRevealNode$lookAheadMeasure$1$maxHeightDriven$1 = new FadeContentRevealNode$lookAheadMeasure$1$maxHeightDriven$1(SnapshotStateKt.derivedStateOf(new FadeContentRevealNode$lookAheadMeasure$1$maxHeightDriven$2(0, fadeContentRevealNode, FadeContentRevealNode.class, "spec", "spec()Lcom/android/mechanics/spec/MotionSpec;", 0)), State.class, "value", "getValue()Ljava/lang/Object;", 0);
            String str = fadeContentRevealNode.label;
            if (str == null) {
                str = "";
            }
            ManagedMotionValue managedMotionValueMaxHeightDriven = motionDriver3.maxHeightDriven(fadeContentRevealNode$lookAheadMeasure$1$maxHeightDriven$1, "FadeContentReveal(" + str + ")");
            fadeContentRevealNode.revealAlpha = managedMotionValueMaxHeightDriven;
            fadeContentRevealNode.delegate(new DebugMotionValueNode(managedMotionValueMaxHeightDriven));
        }
        placementScope.m3854place70tqf50(placeable, IntOffset.Companion.m4554getZeronOccac(), 0.0f);
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$fvVVYq9seBuN9_7iqfd-CA-O4GQ, reason: not valid java name */
    public static Unit m5176$r8$lambda$fvVVYq9seBuN9_7iqfdCAO4GQ(FadeContentRevealNode fadeContentRevealNode, GraphicsLayerScope graphicsLayerScope) {
        ManagedMotionValue managedMotionValue = fadeContentRevealNode.revealAlpha;
        if (managedMotionValue == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
            return null;
        }
        float output = managedMotionValue.getOutput();
        if (output < 0.0f) {
            output = 0.0f;
        }
        if (output < 1.0f) {
            ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) graphicsLayerScope;
            reusableGraphicsLayerScope.setAlpha(output);
            reusableGraphicsLayerScope.mo3075setCompositingStrategyaDBOjCE(CompositingStrategy.Companion.m3052getModulateAlphaNrFUSI());
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$rjA87RI5jQUWDjsNeucAtair4UU(FadeContentRevealNode fadeContentRevealNode, MotionSpecBuilderScope motionSpecBuilderScope) {
        ((MotionSpecBuilderImpl) motionSpecBuilderScope).mo5260after_X4nJt0(fadeContentRevealNode.getLayoutOffsetY() + fadeContentRevealNode.getLookAheadHeight(), FixedValue.Companion.getOne());
        return Unit.INSTANCE;
    }

    public FadeContentRevealNode(float f, String str) {
        this.deltaY = f;
        this.label = str;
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
        FadeContentRevealNode$$ExternalSyntheticLambda1 fadeContentRevealNode$$ExternalSyntheticLambda1 = new FadeContentRevealNode$$ExternalSyntheticLambda1(0);
        fadeContentRevealNode$$ExternalSyntheticLambda1.f$0 = placeableMo3825measureBRTryo0;
        fadeContentRevealNode$$ExternalSyntheticLambda1.f$1 = this;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(approachMeasureScope, width, height, null, fadeContentRevealNode$$ExternalSyntheticLambda1, 4, null);
    }

    public final float getDeltaY() {
        return this.deltaY;
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    /* renamed from: isMeasurementApproachInProgress-ozmzZPI */
    public final boolean mo68isMeasurementApproachInProgressozmzZPI(long j) {
        ManagedMotionValue managedMotionValue = this.revealAlpha;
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
            FadeContentRevealNode$$ExternalSyntheticLambda3 fadeContentRevealNode$$ExternalSyntheticLambda3 = new FadeContentRevealNode$$ExternalSyntheticLambda3(2);
            fadeContentRevealNode$$ExternalSyntheticLambda3.f$0 = placeableMo3825measureBRTryo0;
            VarHandle.storeStoreFence();
            return MeasureScope.layout$default(measureScope, width, height, null, fadeContentRevealNode$$ExternalSyntheticLambda3, 4, null);
        }
        Placeable placeableMo3825measureBRTryo02 = measurable.mo3825measureBRTryo0(j);
        setLookAheadHeight(placeableMo3825measureBRTryo02.getHeight());
        int width2 = placeableMo3825measureBRTryo02.getWidth();
        int height2 = placeableMo3825measureBRTryo02.getHeight();
        FadeContentRevealNode$$ExternalSyntheticLambda1 fadeContentRevealNode$$ExternalSyntheticLambda1 = new FadeContentRevealNode$$ExternalSyntheticLambda1(1);
        fadeContentRevealNode$$ExternalSyntheticLambda1.f$1 = this;
        fadeContentRevealNode$$ExternalSyntheticLambda1.f$0 = placeableMo3825measureBRTryo02;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, width2, height2, null, fadeContentRevealNode$$ExternalSyntheticLambda1, 4, null);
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
        ManagedMotionValue managedMotionValue = this.revealAlpha;
        if (managedMotionValue != null) {
            ((ManagedMotionComputation) managedMotionValue).dispose();
        }
        this.revealAlpha = null;
    }
}
