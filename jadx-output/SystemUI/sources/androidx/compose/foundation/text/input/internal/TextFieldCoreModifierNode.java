package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerModifierKt;
import androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode;
import androidx.compose.foundation.text.contextmenu.modifier.ToolbarRequester;
import androidx.compose.foundation.text.input.TextFieldCharSequence;
import androidx.compose.foundation.text.input.TextHighlightType;
import androidx.compose.foundation.text.input.internal.selection.AndroidTextFieldMagnifier_androidKt;
import androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNode;
import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.foundation.text.selection.PlatformSelectionBehaviors;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.DrawModifierNodeKt;
import androidx.compose.ui.node.GlobalPositionAwareModifierNode;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LayoutModifierNodeKt;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextPainter;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextFieldCoreModifierNode extends DelegatingNode implements LayoutModifierNode, DrawModifierNode, CompositionLocalConsumerModifierNode, GlobalPositionAwareModifierNode, SemanticsModifierNode {
    private Job changeObserverJob;
    private CursorAnimationState cursorAnimation;
    private Brush cursorBrush;
    public boolean isDragHovered;
    public boolean isFocused;
    private Orientation orientation;
    private PlatformSelectionBehaviors platformSelectionBehaviors;
    public int previousContainerSize;
    private Rect previousCursorRect = new Rect(-1.0f, -1.0f, -1.0f, -1.0f);
    private TextRange previousSelection;
    public int previousTextLayoutSize;
    private ScrollState scrollState;
    private final TextContextMenuToolbarHandlerNode textContextMenuToolbarHandlerNode;
    private final TextFieldMagnifierNode textFieldMagnifierNode;
    private TextFieldSelectionState textFieldSelectionState;
    private TransformedTextFieldState textFieldState;
    private TextLayoutState textLayoutState;
    private ToolbarRequester toolbarRequester;
    public boolean writeable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$startCursorJob$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$startCursorJob$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            /* synthetic */ int I$0;
            int label;
            final /* synthetic */ TextFieldCoreModifierNode this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(TextFieldCoreModifierNode textFieldCoreModifierNode, Continuation continuation) {
                super(2, continuation);
                this.this$0 = textFieldCoreModifierNode;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                anonymousClass2.I$0 = ((Number) obj).intValue();
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CursorAnimationState cursorAnimationState;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (Math.abs(this.I$0) == 1 && (cursorAnimationState = this.this$0.cursorAnimation) != null) {
                        this.label = 1;
                        if (cursorAnimationState.snapToVisibleAndAnimate(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return TextFieldCoreModifierNode.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Ref$IntRef ref$IntRef = new Ref$IntRef();
                ref$IntRef.element = 1;
                TextFieldCoreModifierNode textFieldCoreModifierNode = TextFieldCoreModifierNode.this;
                TextFieldCoreModifierNode$startCursorJob$1$$ExternalSyntheticLambda0 textFieldCoreModifierNode$startCursorJob$1$$ExternalSyntheticLambda0 = new TextFieldCoreModifierNode$startCursorJob$1$$ExternalSyntheticLambda0();
                textFieldCoreModifierNode$startCursorJob$1$$ExternalSyntheticLambda0.f$0 = textFieldCoreModifierNode;
                textFieldCoreModifierNode$startCursorJob$1$$ExternalSyntheticLambda0.f$1 = ref$IntRef;
                VarHandle.storeStoreFence();
                Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(textFieldCoreModifierNode$startCursorJob$1$$ExternalSyntheticLambda0);
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(TextFieldCoreModifierNode.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(flowSnapshotFlow, anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public static Rect $r8$lambda$OV8LRNwqg3fuQwzn7WTFhokuVDI(TextFieldCoreModifierNode textFieldCoreModifierNode, LayoutCoordinates layoutCoordinates) {
        Rect derivedVisibleContentBounds$foundation = textFieldCoreModifierNode.textFieldSelectionState.getDerivedVisibleContentBounds$foundation();
        if (derivedVisibleContentBounds$foundation == null) {
            derivedVisibleContentBounds$foundation = Rect.Companion.getZero();
        }
        LayoutCoordinates textLayoutNodeCoordinates = textFieldCoreModifierNode.textLayoutState.getTextLayoutNodeCoordinates();
        if (textLayoutNodeCoordinates != null) {
            return TextContextMenuToolbarHandlerModifierKt.translateRootToDestination(derivedVisibleContentBounds$foundation, textLayoutNodeCoordinates, layoutCoordinates);
        }
        InlineClassHelperKt.throwIllegalStateExceptionForNullCheck("Required value was null.");
        Regex$$ExternalSyntheticBUOutline0.m$1();
        return null;
    }

    /* renamed from: $r8$lambda$_Lk_NlZjo-UlAD4G_ibsabI0PFk, reason: not valid java name */
    public static Unit m853$r8$lambda$_Lk_NlZjoUlAD4G_ibsabI0PFk(TextFieldCoreModifierNode textFieldCoreModifierNode, int i, Placeable placeable, MeasureScope measureScope, Placeable.PlacementScope placementScope) {
        textFieldCoreModifierNode.m854updateScrollStatetIlFzwE(placementScope, i, placeable.getWidth(), textFieldCoreModifierNode.textFieldState.getVisualText().m813getSelectiond9O1mEE(), measureScope.getLayoutDirection());
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable, -textFieldCoreModifierNode.scrollState.getValue(), 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$ki0k_unaYn6ujqC1z54yG52HlAM(TextFieldCoreModifierNode textFieldCoreModifierNode, int i, Placeable placeable, MeasureScope measureScope, Placeable.PlacementScope placementScope) {
        textFieldCoreModifierNode.m854updateScrollStatetIlFzwE(placementScope, i, placeable.getHeight(), textFieldCoreModifierNode.textFieldState.getVisualText().m813getSelectiond9O1mEE(), measureScope.getLayoutDirection());
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable, 0, -textFieldCoreModifierNode.scrollState.getValue(), 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    public TextFieldCoreModifierNode(boolean z, boolean z2, TextLayoutState textLayoutState, TransformedTextFieldState transformedTextFieldState, TextFieldSelectionState textFieldSelectionState, Brush brush, boolean z3, ScrollState scrollState, Orientation orientation, ToolbarRequester toolbarRequester, PlatformSelectionBehaviors platformSelectionBehaviors) {
        this.isFocused = z;
        this.isDragHovered = z2;
        this.textLayoutState = textLayoutState;
        this.textFieldState = transformedTextFieldState;
        this.textFieldSelectionState = textFieldSelectionState;
        this.cursorBrush = brush;
        this.writeable = z3;
        this.scrollState = scrollState;
        this.orientation = orientation;
        this.toolbarRequester = toolbarRequester;
        this.platformSelectionBehaviors = platformSelectionBehaviors;
        this.textFieldMagnifierNode = (TextFieldMagnifierNode) delegate(AndroidTextFieldMagnifier_androidKt.textFieldMagnifierNode(transformedTextFieldState, textFieldSelectionState, textLayoutState, z || z2));
        ToolbarRequester toolbarRequester2 = this.toolbarRequester;
        TextFieldCoreModifierNode$textContextMenuToolbarHandlerNode$1 textFieldCoreModifierNode$textContextMenuToolbarHandlerNode$1 = new TextFieldCoreModifierNode$textContextMenuToolbarHandlerNode$1(this, null);
        TextFieldCoreModifierNode$textContextMenuToolbarHandlerNode$2 textFieldCoreModifierNode$textContextMenuToolbarHandlerNode$2 = new TextFieldCoreModifierNode$textContextMenuToolbarHandlerNode$2(this, null);
        TextFieldCoreModifierNode$$ExternalSyntheticLambda1 textFieldCoreModifierNode$$ExternalSyntheticLambda1 = new TextFieldCoreModifierNode$$ExternalSyntheticLambda1();
        textFieldCoreModifierNode$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.textContextMenuToolbarHandlerNode = (TextContextMenuToolbarHandlerNode) delegate(new TextContextMenuToolbarHandlerNode(toolbarRequester2, textFieldCoreModifierNode$textContextMenuToolbarHandlerNode$1, textFieldCoreModifierNode$textContextMenuToolbarHandlerNode$2, textFieldCoreModifierNode$$ExternalSyntheticLambda1));
    }

    private final boolean getShowCursor() {
        if (!this.writeable) {
            return false;
        }
        if (!this.isFocused && !this.isDragHovered) {
            return false;
        }
        Brush brush = this.cursorBrush;
        float f = TextFieldCoreModifierKt.DefaultCursorThickness;
        return ((brush instanceof SolidColor) && ((SolidColor) brush).m3159getValue0d7_KjU() == 16) ? false : true;
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public void applySemantics(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        this.textFieldMagnifierNode.applySemantics(semanticsPropertyReceiver);
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(ContentDrawScope contentDrawScope) {
        LayoutNodeDrawScope layoutNodeDrawScope;
        TextFieldCoreModifierNode textFieldCoreModifierNode;
        LayoutNodeDrawScope layoutNodeDrawScope2 = (LayoutNodeDrawScope) contentDrawScope;
        layoutNodeDrawScope2.drawContent();
        TextFieldCharSequence visualText = this.textFieldState.getVisualText();
        TextLayoutResult layoutResult = this.textLayoutState.getLayoutResult();
        if (layoutResult == null) {
            return;
        }
        Pair<TextHighlightType, TextRange> highlight = visualText.getHighlight();
        if (highlight != null) {
            int i = ((TextHighlightType) highlight.component1()).value;
            long j = ((TextRange) highlight.component2()).packedValue;
            if (!TextRange.m4215getCollapsedimpl(j)) {
                Path pathForRange = layoutResult.getPathForRange(TextRange.m4218getMinimpl(j), TextRange.m4217getMaximpl(j));
                if (i == TextHighlightType.Companion.m818getHandwritingDeletePreviewsxJuwY()) {
                    Brush brush = layoutResult.getLayoutInput().getStyle().getBrush();
                    if (brush != null) {
                        DrawScope.m3250drawPathGBMwjPU$default(layoutNodeDrawScope2, pathForRange, brush, 0.2f, null, null, 0, 56);
                    } else {
                        long jM4235getColor0d7_KjU = layoutResult.getLayoutInput().getStyle().m4235getColor0d7_KjU();
                        if (jM4235getColor0d7_KjU == 16) {
                            jM4235getColor0d7_KjU = Color.Companion.m3018getBlack0d7_KjU();
                        }
                        DrawScope.m3251drawPathLG529CI$default(layoutNodeDrawScope2, pathForRange, ColorKt.Color(Color.m3002getRedimpl(jM4235getColor0d7_KjU), Color.m3001getGreenimpl(jM4235getColor0d7_KjU), Color.m2999getBlueimpl(jM4235getColor0d7_KjU), Color.m2998getAlphaimpl(jM4235getColor0d7_KjU) * 0.2f, Color.m3000getColorSpaceimpl(jM4235getColor0d7_KjU)), null, 0, 60);
                    }
                } else {
                    DrawScope.m3251drawPathLG529CI$default(layoutNodeDrawScope2, pathForRange, ((TextSelectionColors) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, TextSelectionColorsKt.getLocalTextSelectionColors())).m1022getBackgroundColor0d7_KjU(), null, 0, 60);
                }
            }
        }
        if (TextRange.m4215getCollapsedimpl(visualText.m813getSelectiond9O1mEE())) {
            TextPainter.INSTANCE.paint(((CanvasDrawScope$drawContext$1) layoutNodeDrawScope2.getDrawContext()).getCanvas(), layoutResult);
            if (visualText.shouldShowSelection()) {
                layoutNodeDrawScope = layoutNodeDrawScope2;
                textFieldCoreModifierNode = this;
                TextFieldCoreModifier_androidKt.drawCursor(textFieldCoreModifierNode, layoutNodeDrawScope, this.cursorBrush, getShowCursor(), this.cursorAnimation, this.textFieldSelectionState);
            } else {
                layoutNodeDrawScope = layoutNodeDrawScope2;
                textFieldCoreModifierNode = this;
            }
        } else {
            layoutNodeDrawScope = layoutNodeDrawScope2;
            textFieldCoreModifierNode = this;
            if (visualText.shouldShowSelection()) {
                TextFieldCoreModifier_androidKt.m855drawSelectionHighlightYmzfRxQ(textFieldCoreModifierNode, layoutNodeDrawScope, visualText.m813getSelectiond9O1mEE(), layoutResult);
            }
            TextPainter.INSTANCE.paint(((CanvasDrawScope$drawContext$1) layoutNodeDrawScope.getDrawContext()).getCanvas(), layoutResult);
        }
        textFieldCoreModifierNode.textFieldMagnifierNode.draw(layoutNodeDrawScope);
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public /* bridge */ /* synthetic */ boolean getShouldClearDescendantSemantics() {
        return super.getShouldClearDescendantSemantics();
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public /* bridge */ /* synthetic */ boolean getShouldMergeDescendantSemantics() {
        return super.getShouldMergeDescendantSemantics();
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo50measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        if (this.orientation == Orientation.Vertical) {
            Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(Constraints.m4491copyZbe2FdA$default(j, 0, 0, 0, Integer.MAX_VALUE, 7, null));
            int iMin = Math.min(placeableMo3825measureBRTryo0.getHeight(), Constraints.m4497getMaxHeightimpl(j));
            int width = placeableMo3825measureBRTryo0.getWidth();
            TextFieldCoreModifierNode$$ExternalSyntheticLambda0 textFieldCoreModifierNode$$ExternalSyntheticLambda0 = new TextFieldCoreModifierNode$$ExternalSyntheticLambda0(1);
            textFieldCoreModifierNode$$ExternalSyntheticLambda0.f$0 = this;
            textFieldCoreModifierNode$$ExternalSyntheticLambda0.f$1 = iMin;
            textFieldCoreModifierNode$$ExternalSyntheticLambda0.f$2 = placeableMo3825measureBRTryo0;
            textFieldCoreModifierNode$$ExternalSyntheticLambda0.f$3 = measureScope;
            VarHandle.storeStoreFence();
            return MeasureScope.layout$default(measureScope, width, iMin, null, textFieldCoreModifierNode$$ExternalSyntheticLambda0, 4, null);
        }
        Placeable placeableMo3825measureBRTryo02 = measurable.mo3825measureBRTryo0(Constraints.m4491copyZbe2FdA$default(j, 0, Integer.MAX_VALUE, 0, 0, 13, null));
        int iMin2 = Math.min(placeableMo3825measureBRTryo02.getWidth(), Constraints.m4498getMaxWidthimpl(j));
        int height = placeableMo3825measureBRTryo02.getHeight();
        TextFieldCoreModifierNode$$ExternalSyntheticLambda0 textFieldCoreModifierNode$$ExternalSyntheticLambda02 = new TextFieldCoreModifierNode$$ExternalSyntheticLambda0(0);
        textFieldCoreModifierNode$$ExternalSyntheticLambda02.f$0 = this;
        textFieldCoreModifierNode$$ExternalSyntheticLambda02.f$1 = iMin2;
        textFieldCoreModifierNode$$ExternalSyntheticLambda02.f$2 = placeableMo3825measureBRTryo02;
        textFieldCoreModifierNode$$ExternalSyntheticLambda02.f$3 = measureScope;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iMin2, height, null, textFieldCoreModifierNode$$ExternalSyntheticLambda02, 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        if (this.isFocused && getShowCursor()) {
            startCursorJob();
        }
    }

    @Override // androidx.compose.ui.node.GlobalPositionAwareModifierNode
    public void onGloballyPositioned(LayoutCoordinates layoutCoordinates) {
        this.textLayoutState.setCoreNodeCoordinates(layoutCoordinates);
        this.textFieldMagnifierNode.onGloballyPositioned(layoutCoordinates);
    }

    public final void startCursorJob() {
        if (this.cursorAnimation == null) {
            this.cursorAnimation = new CursorAnimationState(((Boolean) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, CompositionLocalsKt.getLocalCursorBlinkEnabled())).booleanValue());
            DrawModifierNodeKt.invalidateDraw(this);
        }
        this.changeObserverJob = BuildersKt.launch$default(getCoroutineScope(), null, null, new AnonymousClass1(null), 3);
    }

    public final void updateNode(boolean z, boolean z2, TextLayoutState textLayoutState, TransformedTextFieldState transformedTextFieldState, TextFieldSelectionState textFieldSelectionState, Brush brush, boolean z3, ScrollState scrollState, Orientation orientation, ToolbarRequester toolbarRequester, PlatformSelectionBehaviors platformSelectionBehaviors) {
        boolean showCursor = getShowCursor();
        boolean z4 = this.isFocused;
        TransformedTextFieldState transformedTextFieldState2 = this.textFieldState;
        TextLayoutState textLayoutState2 = this.textLayoutState;
        TextFieldSelectionState textFieldSelectionState2 = this.textFieldSelectionState;
        ScrollState scrollState2 = this.scrollState;
        this.isFocused = z;
        this.isDragHovered = z2;
        this.textLayoutState = textLayoutState;
        this.textFieldState = transformedTextFieldState;
        this.textFieldSelectionState = textFieldSelectionState;
        this.cursorBrush = brush;
        this.writeable = z3;
        this.scrollState = scrollState;
        this.orientation = orientation;
        this.toolbarRequester = toolbarRequester;
        this.platformSelectionBehaviors = platformSelectionBehaviors;
        this.textFieldMagnifierNode.update(transformedTextFieldState, textFieldSelectionState, textLayoutState, z || z2);
        this.textContextMenuToolbarHandlerNode.update(toolbarRequester);
        if (!getShowCursor()) {
            Job job = this.changeObserverJob;
            if (job != null) {
                Job.Key key = Job.Key;
                job.cancel(null);
            }
            this.changeObserverJob = null;
            CursorAnimationState cursorAnimationState = this.cursorAnimation;
            if (cursorAnimationState != null) {
                cursorAnimationState.cancelAndHide();
            }
        } else if (!z4 || !Intrinsics.areEqual(transformedTextFieldState2, transformedTextFieldState) || !showCursor) {
            startCursorJob();
        }
        if (Intrinsics.areEqual(transformedTextFieldState2, transformedTextFieldState) && Intrinsics.areEqual(textLayoutState2, textLayoutState) && Intrinsics.areEqual(textFieldSelectionState2, textFieldSelectionState) && Intrinsics.areEqual(scrollState2, scrollState)) {
            return;
        }
        LayoutModifierNodeKt.invalidateMeasurement(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00fd  */
    /* renamed from: updateScrollState-tIlFzwE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m854updateScrollStatetIlFzwE(androidx.compose.ui.layout.Placeable.PlacementScope r16, int r17, int r18, long r19, androidx.compose.ui.unit.LayoutDirection r21) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode.m854updateScrollStatetIlFzwE(androidx.compose.ui.layout.Placeable$PlacementScope, int, int, long, androidx.compose.ui.unit.LayoutDirection):void");
    }
}
