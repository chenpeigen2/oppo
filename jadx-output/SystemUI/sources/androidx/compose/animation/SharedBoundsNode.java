package androidx.compose.animation;

import androidx.compose.animation.SharedTransitionStateMachine;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.layer.GraphicsLayerKt;
import androidx.compose.ui.layout.ApproachIntrinsicMeasureScope;
import androidx.compose.ui.layout.ApproachLayoutModifierNode;
import androidx.compose.ui.layout.ApproachMeasureScope;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.modifier.ModifierLocal;
import androidx.compose.ui.modifier.ModifierLocalMap;
import androidx.compose.ui.modifier.ModifierLocalModifierNode;
import androidx.compose.ui.modifier.ModifierLocalModifierNodeKt;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import androidx.compose.ui.text.TextMeasurer;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SharedBoundsNode extends Modifier.Node implements ApproachLayoutModifierNode, DrawModifierNode, ModifierLocalModifierNode, ObserverModifierNode, BoundsProvider, CompositionLocalConsumerModifierNode {
    private Rect boundsBeforeDetached;
    private Density currentDensity;
    private LayoutDirection currentLayoutDirection;
    private FontFamily.Resolver currentResolver;
    public boolean isPlaced;
    private GraphicsLayer layer;
    private LookaheadAnimationVisualDebugHelper lookaheadAnimationVisualDebugHelper;
    private final ModifierLocalMap providedValues;
    private SharedElementEntry sharedElementEntry;
    private TextMeasurer textMeasurer;

    public SharedBoundsNode(SharedElementEntry sharedElementEntry) {
        this.sharedElementEntry = sharedElementEntry;
        this.layer = sharedElementEntry.getLayer();
        this.providedValues = ModifierLocalModifierNodeKt.modifierLocalMapOf(TuplesKt.to(SharedContentNodeKt.getModifierLocalSharedElementInternalState(), sharedElementEntry));
    }

    public static final void access$approachPlaceMatchBeyondTransition(SharedBoundsNode sharedBoundsNode, Placeable.PlacementScope placementScope, Placeable placeable, Rect rect) {
        long jM4554getZeronOccac;
        if (sharedBoundsNode.getBoundsAnimation().getTarget()) {
            placementScope.place(placeable, 0, 0, 0.0f);
            return;
        }
        LayoutCoordinates coordinates = placementScope.getCoordinates();
        if (coordinates != null) {
            jM4554getZeronOccac = IntOffsetKt.m4556roundk4lQ0M(Offset.m2834minusMKHz9U(rect.m2856getTopLeftF1C5BW0(), sharedBoundsNode.getRootCoords().mo3829localPositionOfR5De75A(coordinates, Offset.Companion.m2843getZeroF1C5BW0())));
        } else {
            jM4554getZeronOccac = IntOffset.Companion.m4554getZeronOccac();
        }
        placementScope.place(placeable, (int) (jM4554getZeronOccac >> 32), (int) (jM4554getZeronOccac & 4294967295L), 0.0f);
    }

    private final LayoutCoordinates getApproachCoordinates() {
        return DelegatableNodeKt.requireLayoutCoordinates(this);
    }

    private final BoundsAnimation getBoundsAnimation() {
        return this.sharedElementEntry.getBoundsAnimation();
    }

    private final LayoutCoordinates getRootCoords() {
        return getSharedElement().getScope().getRoot$animation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SharedElement getSharedElement() {
        return this.sharedElementEntry.getSharedElement();
    }

    private final void setLayer(GraphicsLayer graphicsLayer) {
        if (graphicsLayer == null) {
            GraphicsLayer graphicsLayer2 = this.layer;
            if (graphicsLayer2 != null) {
                DelegatableNodeKt.requireGraphicsContext(this).releaseGraphicsLayer(graphicsLayer2);
            }
        } else {
            this.sharedElementEntry.setLayer(graphicsLayer);
        }
        this.layer = graphicsLayer;
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    /* renamed from: approachMeasure-3p2s80s, reason: not valid java name */
    public MeasureResult mo67approachMeasure3p2s80s(ApproachMeasureScope approachMeasureScope, Measurable measurable, long j) {
        long jM4504fixedJhjzzOo;
        long height;
        Rect value = getBoundsAnimation().getValue();
        if (value == null) {
            value = getSharedElement().tryInitializingCurrentBounds();
        }
        if (value != null) {
            long jM4578roundToIntSizeuvyYCjk = IntSizeKt.m4578roundToIntSizeuvyYCjk(value.m2854getSizeNHjbRc());
            int i = (int) (jM4578roundToIntSizeuvyYCjk >> 32);
            int i2 = (int) (jM4578roundToIntSizeuvyYCjk & 4294967295L);
            if (i == Integer.MAX_VALUE || i2 == Integer.MAX_VALUE) {
                StringBuilder sb = new StringBuilder("Error: Infinite width/height is invalid. animated bounds: ");
                sb.append(getBoundsAnimation().getValue());
                Rect currentBounds = getSharedElement().getState$animation().getCurrentBounds();
                sb.append(", current bounds: ");
                sb.append(currentBounds);
                throw new IllegalArgumentException(sb.toString().toString());
            }
            Constraints.Companion companion = Constraints.Companion;
            if (i < 0) {
                i = 0;
            }
            if (i2 < 0) {
                i2 = 0;
            }
            companion.getClass();
            jM4504fixedJhjzzOo = Constraints.Companion.m4504fixedJhjzzOo(i, i2);
        } else {
            jM4504fixedJhjzzOo = j;
        }
        final Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(jM4504fixedJhjzzOo);
        if (getSharedElement().getState$animation().getMatchIsOrHasBeenConfigured()) {
            height = this.sharedElementEntry.getPlaceholderSize().mo70calculateSizeJyjRU_E(this.sharedElementEntry.getSharedElement().getScope().toLookaheadCoordinates(DelegatableNodeKt.requireLayoutCoordinates(this)).mo3828getSizeYbymL2g(), (placeableMo3825measureBRTryo0.getHeight() & 4294967295L) | (placeableMo3825measureBRTryo0.getWidth() << 32));
        } else {
            height = (placeableMo3825measureBRTryo0.getHeight() & 4294967295L) | (placeableMo3825measureBRTryo0.getWidth() << 32);
        }
        return MeasureScope.layout$default(approachMeasureScope, (int) (height >> 32), (int) (4294967295L & height), null, new Function1() { // from class: androidx.compose.animation.SharedBoundsNode$approachPlace$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                SharedBoundsNode sharedBoundsNode = this.this$0;
                sharedBoundsNode.isPlaced = true;
                sharedBoundsNode.boundsBeforeDetached = null;
                SharedTransitionStateMachine.State state$animation = this.this$0.getSharedElement().getState$animation();
                if (this.this$0.getSharedElementEntry().isEnabled() && state$animation.getMatchIsOrHasBeenConfigured()) {
                    TargetData targetData = state$animation.getTargetData();
                    if (targetData == null) {
                        Path$$ExternalSyntheticBUOutline0.m((Object) state$animation, "Match State is configured, but target data is null. State = ");
                        return null;
                    }
                    Rect currentBounds2 = state$animation.getCurrentBounds();
                    if (currentBounds2 == null) {
                        Path$$ExternalSyntheticBUOutline0.m((Object) state$animation, "Match State is configured, but current bounds is null. State = ");
                        return null;
                    }
                    boolean zIsTransitionActive = this.this$0.getSharedElement().getScope().isTransitionActive();
                    SharedBoundsNode sharedBoundsNode2 = this.this$0;
                    Placeable placeable = placeableMo3825measureBRTryo0;
                    if (zIsTransitionActive) {
                        sharedBoundsNode2.approachPlaceMatchInTransition$animation(placementScope, placeable, targetData, currentBounds2);
                    } else {
                        SharedBoundsNode.access$approachPlaceMatchBeyondTransition(sharedBoundsNode2, placementScope, placeable, currentBounds2);
                    }
                } else {
                    placementScope.place(placeableMo3825measureBRTryo0, 0, 0, 0.0f);
                }
                return Unit.INSTANCE;
            }
        }, 4, null);
    }

    public final void approachPlaceMatchInTransition$animation(Placeable.PlacementScope placementScope, Placeable placeable, TargetData targetData, Rect rect) {
        long jM2856getTopLeftF1C5BW0;
        LayoutCoordinates coordinates = placementScope.getCoordinates();
        if (coordinates == null) {
            placementScope.place(placeable, 0, 0, 0.0f);
            return;
        }
        boolean activeMatchFound = getSharedElement().getState$animation().getActiveMatchFound();
        long jMo3829localPositionOfR5De75A = getRootCoords().mo3829localPositionOfR5De75A(coordinates, Offset.Companion.m2843getZeroF1C5BW0());
        SharedTransitionStateMachineKt.getTargetBounds(targetData);
        if (activeMatchFound) {
            getBoundsAnimation().animate(rect, SharedTransitionStateMachineKt.getTargetBounds(targetData), null);
        } else {
            getBoundsAnimation().animate(rect, SharedTransitionStateMachineKt.getTargetBounds(targetData), new SharedBoundsNode$$ExternalSyntheticLambda0());
        }
        Rect value = getBoundsAnimation().getValue();
        Offset offsetM2828boximpl = value != null ? Offset.m2828boximpl(SharedTransitionStateMachineKt.calculateOffsetFromDirectManipulation(targetData, value)) : null;
        if (getBoundsAnimation().getTarget() || !activeMatchFound) {
            jM2856getTopLeftF1C5BW0 = offsetM2828boximpl != null ? offsetM2828boximpl.packedValue : jMo3829localPositionOfR5De75A;
            getSharedElement().getState$animation().updateBounds(offsetM2828boximpl == null ? RectKt.m2861Recttz77jQw(jMo3829localPositionOfR5De75A, IntSizeKt.m4581toSizeozmzZPI(coordinates.mo3828getSizeYbymL2g())) : RectKt.m2861Recttz77jQw(offsetM2828boximpl.packedValue, value.m2854getSizeNHjbRc()));
        } else {
            jM2856getTopLeftF1C5BW0 = offsetM2828boximpl != null ? offsetM2828boximpl.packedValue : rect.m2856getTopLeftF1C5BW0();
        }
        long jM2834minusMKHz9U = Offset.m2834minusMKHz9U(jM2856getTopLeftF1C5BW0, jMo3829localPositionOfR5De75A);
        placementScope.place(placeable, Math.round(Float.intBitsToFloat((int) (jM2834minusMKHz9U >> 32))), Math.round(Float.intBitsToFloat((int) (jM2834minusMKHz9U & 4294967295L))), 0.0f);
    }

    @Override // androidx.compose.animation.BoundsProvider
    public Rect calculateAlternativeTargetBounds(Rect rect) {
        return this.sharedElementEntry.calculateTargetBounds(rect);
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(final ContentDrawScope contentDrawScope) {
        final SharedElement sharedElement = getSharedElement();
        final Rect currentBounds = sharedElement.getState$animation().getCurrentBounds();
        SharedElementEntry sharedElementEntry = this.sharedElementEntry;
        sharedElementEntry.setClipPathInOverlay$animation((!sharedElementEntry.getShouldRenderInOverlay$animation() || currentBounds == null) ? null : this.sharedElementEntry.getOverlayClip().getClipPath(this.sharedElementEntry.getUserState(), currentBounds, contentDrawScope.getLayoutDirection(), DelegatableNodeKt.requireDensity(this)));
        GraphicsLayer layer = this.sharedElementEntry.getLayer();
        if (layer != null) {
            contentDrawScope.mo3231recordJVtK1S4(layer, IntSizeKt.m4580toIntSizeuvyYCjk(contentDrawScope.mo3230getSizeNHjbRc()), new Function1() { // from class: androidx.compose.animation.SharedBoundsNode.draw.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    ((LayoutNodeDrawScope) contentDrawScope).drawContent();
                    return Unit.INSTANCE;
                }
            });
            if (this.sharedElementEntry.getShouldRenderInPlace()) {
                GraphicsLayerKt.drawLayer(contentDrawScope, layer);
                return;
            }
            return;
        }
        StringBuilder sb = new StringBuilder("Error: Layer is null when accessed for shared bounds/element : ");
        sb.append(sharedElement.getKey());
        boolean target = this.sharedElementEntry.getBoundsAnimation().getTarget();
        boolean z = this.isAttached;
        sb.append(",target: ");
        sb.append(target);
        sb.append(", is attached: ");
        sb.append(z);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode, androidx.compose.ui.modifier.ModifierLocalReadScope
    public /* bridge */ /* synthetic */ Object getCurrent(ModifierLocal modifierLocal) {
        return super.getCurrent(modifierLocal);
    }

    @Override // androidx.compose.animation.BoundsProvider
    public Rect getLastBoundsInSharedTransitionScope() {
        if (this.isAttached) {
            return !this.isPlaced ? this.boundsBeforeDetached : RectKt.m2861Recttz77jQw(getRootCoords().mo3830localPositionOfS_NoaFU(getApproachCoordinates(), Offset.Companion.m2843getZeroF1C5BW0(), (6 & 4) != 0), IntSizeKt.m4581toSizeozmzZPI(getApproachCoordinates().mo3828getSizeYbymL2g()));
        }
        return null;
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode
    public ModifierLocalMap getProvidedValues() {
        return this.providedValues;
    }

    public final SharedElementEntry getSharedElementEntry() {
        return this.sharedElementEntry;
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    /* renamed from: isMeasurementApproachInProgress-ozmzZPI, reason: not valid java name */
    public final boolean mo68isMeasurementApproachInProgressozmzZPI(long j) {
        return this.sharedElementEntry.isEnabled() && getSharedElement().getFoundMatch() && getSharedElement().getScope().isTransitionActive();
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
        final Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(j);
        return MeasureScope.layout$default(measureScope, placeableMo3825measureBRTryo0.getWidth(), placeableMo3825measureBRTryo0.getHeight(), null, new Function1(this) { // from class: androidx.compose.animation.SharedBoundsNode$measure$1
            final /* synthetic */ SharedBoundsNode this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                placementScope.place(placeableMo3825measureBRTryo0, 0, 0, 0.0f);
                this.this$0.getSharedElement().onLookaheadPlaced(placementScope, this.this$0.getSharedElementEntry());
                return Unit.INSTANCE;
            }
        }, 4, null);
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
        ObserverModifierNodeKt.observeReads(this, getSharedElement().getObservingVisibilityChange$animation());
        setup$1();
        this.sharedElementEntry.setAttached(true);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        LayoutCoordinates nullableRoot$animation = getSharedElement().getScope().getNullableRoot$animation();
        if (nullableRoot$animation != null) {
            this.boundsBeforeDetached = (nullableRoot$animation.isAttached$1() && this.isPlaced) ? RectKt.m2861Recttz77jQw(Offset.m2834minusMKHz9U(LayoutCoordinatesKt.positionInRoot(getApproachCoordinates()), LayoutCoordinatesKt.positionInRoot(nullableRoot$animation)), IntSizeKt.m4581toSizeozmzZPI(getApproachCoordinates().mo3828getSizeYbymL2g())) : null;
        }
        setLayer(null);
        this.sharedElementEntry.setParentState(null);
        this.sharedElementEntry.setBoundsProvider(null);
        this.sharedElementEntry.setAttached(false);
        this.isPlaced = false;
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public final void onObservedReadsChanged() {
        getSharedElement().updateMatch$animation();
        ObserverModifierNodeKt.observeReads(this, getSharedElement().getObservingVisibilityChange$animation());
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onReset() {
        this.boundsBeforeDetached = null;
        GraphicsLayer graphicsLayer = this.layer;
        if (graphicsLayer != null) {
            DelegatableNodeKt.requireGraphicsContext(this).releaseGraphicsLayer(graphicsLayer);
        }
        setLayer(DelegatableNodeKt.requireGraphicsContext(this).createGraphicsLayer());
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode
    public /* bridge */ /* synthetic */ void provide(ModifierLocal modifierLocal, Object obj) {
        super.provide(modifierLocal, obj);
    }

    public final void setSharedElementEntry$animation(SharedElementEntry sharedElementEntry) {
        if (Intrinsics.areEqual(sharedElementEntry, this.sharedElementEntry)) {
            return;
        }
        this.sharedElementEntry.setAttached(false);
        this.sharedElementEntry = sharedElementEntry;
        sharedElementEntry.setAttached(this.isAttached);
        if (this.isAttached) {
            setup$1();
        }
    }

    public final void setup$1() {
        provide(SharedContentNodeKt.getModifierLocalSharedElementInternalState(), this.sharedElementEntry);
        this.sharedElementEntry.setParentState((SharedElementEntry) getCurrent(SharedContentNodeKt.getModifierLocalSharedElementInternalState()));
        setLayer(DelegatableNodeKt.requireGraphicsContext(this).createGraphicsLayer());
        this.isPlaced = false;
        this.sharedElementEntry.setBoundsProvider(this);
    }
}
