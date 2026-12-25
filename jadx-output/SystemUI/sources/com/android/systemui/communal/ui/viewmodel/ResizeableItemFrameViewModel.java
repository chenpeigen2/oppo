package com.android.systemui.communal.ui.viewmodel;

import android.content.ComponentName;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.AnchoredDraggableKt;
import androidx.compose.foundation.gestures.AnchoredDraggableState;
import androidx.compose.foundation.gestures.DraggableAnchors;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.internal.logging.UiEventLogger;
import com.android.mechanics.haptics.SegmentHaptics$SpringTension$$ExternalSyntheticOutline0;
import com.android.systemui.communal.ui.metrics.CommunalUiEvent;
import com.android.systemui.lifecycle.HydratedActivatable;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ResizeableItemFrameViewModel extends HydratedActivatable {
    private final MutableState _visibleAccessibilityResizeHandle;
    private final AnchoredDraggableState bottomDragState;
    private final ComponentName componentName;
    private final MutableStateFlow gridLayoutInfo;
    private final Flow resizeInfo;
    private final AnchoredDraggableState topDragState;
    private final UiEventLogger uiEventLogger;
    private final State visibleAccessibilityResizeHandle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        ResizeableItemFrameViewModel create(ComponentName componentName);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class GridLayoutInfo {
        public final int currentRow;
        public final int currentSpan;
        public final float heightPerSpanPx;
        public final int maxHeightPx;
        public final int minHeightPx;
        public final int resizeMultiple;
        public final int totalSpans;
        public final float verticalItemSpacingPx;

        public GridLayoutInfo(int i, int i2, int i3, int i4, int i5, int i6, float f, float f2) {
            this.currentRow = i;
            this.currentSpan = i2;
            this.maxHeightPx = i3;
            this.minHeightPx = i4;
            this.resizeMultiple = i5;
            this.totalSpans = i6;
            this.heightPerSpanPx = f;
            this.verticalItemSpacingPx = f2;
        }

        public final GridLayoutInfo copy(int i, int i2, int i3, int i4, int i5, int i6, float f, float f2) {
            return new GridLayoutInfo(i, i2, i3, i4, i5, i6, f, f2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof GridLayoutInfo)) {
                return false;
            }
            GridLayoutInfo gridLayoutInfo = (GridLayoutInfo) obj;
            return this.currentRow == gridLayoutInfo.currentRow && this.currentSpan == gridLayoutInfo.currentSpan && this.maxHeightPx == gridLayoutInfo.maxHeightPx && this.minHeightPx == gridLayoutInfo.minHeightPx && this.resizeMultiple == gridLayoutInfo.resizeMultiple && this.totalSpans == gridLayoutInfo.totalSpans && Float.compare(this.heightPerSpanPx, gridLayoutInfo.heightPerSpanPx) == 0 && Float.compare(this.verticalItemSpacingPx, gridLayoutInfo.verticalItemSpacingPx) == 0;
        }

        public final int getCurrentRow() {
            return this.currentRow;
        }

        public final int getCurrentSpan() {
            return this.currentSpan;
        }

        public final int getMaxHeightPx() {
            return this.maxHeightPx;
        }

        public final int getMaxSpans() {
            double spansForPx = getSpansForPx(this.maxHeightPx);
            int i = this.resizeMultiple;
            int iFloor = ((int) Math.floor(spansForPx / i)) * i;
            int i2 = this.currentSpan;
            return iFloor < i2 ? i2 : iFloor;
        }

        public final int getMinHeightPx() {
            return this.minHeightPx;
        }

        public final int getMinSpans() {
            double spansForPx = getSpansForPx(this.minHeightPx);
            int i = this.resizeMultiple;
            int iFloor = ((int) Math.floor(spansForPx / i)) * i;
            int i2 = this.currentSpan;
            return iFloor > i2 ? i2 : iFloor;
        }

        public final int getResizeMultiple() {
            return this.resizeMultiple;
        }

        public final int getSpansForPx(int i) {
            int iRoundToInt = MathKt.roundToInt(this.heightPerSpanPx);
            int iRoundToInt2 = MathKt.roundToInt(this.verticalItemSpacingPx);
            return RangesKt___RangesKt.coerceIn((int) Math.ceil((i + iRoundToInt2) / (iRoundToInt + iRoundToInt2)), this.resizeMultiple, this.totalSpans);
        }

        public final int getTotalSpans() {
            return this.totalSpans;
        }

        public final int hashCode() {
            return Float.hashCode(this.verticalItemSpacingPx) + ChangeSize$$ExternalSyntheticOutline0.m(this.heightPerSpanPx, MonoSpline$$ExternalSyntheticOutline0.m(this.totalSpans, MonoSpline$$ExternalSyntheticOutline0.m(this.resizeMultiple, MonoSpline$$ExternalSyntheticOutline0.m(this.minHeightPx, MonoSpline$$ExternalSyntheticOutline0.m(this.maxHeightPx, MonoSpline$$ExternalSyntheticOutline0.m(this.currentSpan, Integer.hashCode(this.currentRow) * 31, 31), 31), 31), 31), 31), 31);
        }

        public String toString() {
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("GridLayoutInfo(currentRow=", this.currentRow, this.currentSpan, ", currentSpan=", ", maxHeightPx=");
            RectList$$ExternalSyntheticOutline0.m(this.maxHeightPx, this.minHeightPx, ", minHeightPx=", ", resizeMultiple=", sbM);
            RectList$$ExternalSyntheticOutline0.m(this.resizeMultiple, this.totalSpans, ", totalSpans=", ", heightPerSpanPx=", sbM);
            return SegmentHaptics$SpringTension$$ExternalSyntheticOutline0.m(sbM, this.heightPerSpanPx, ", verticalItemSpacingPx=", this.verticalItemSpacingPx, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel$observeResize$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ Function1 $action;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            this.$action.invoke((ResizeInfo) obj);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel$onActivated$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ResizeableItemFrameViewModel.this.onActivated(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel$reset$1, reason: invalid class name and case insensitive filesystem */
    final class C12881 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C12881(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ResizeableItemFrameViewModel.this.reset(this);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ResizeableItemFrameViewModel(UiEventLogger uiEventLogger, ComponentName componentName) {
        int i = 2;
        super(i, null, true);
        this.uiEventLogger = uiEventLogger;
        this.componentName = componentName;
        MutableState mutableStateMutableStateOf = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        this._visibleAccessibilityResizeHandle = mutableStateMutableStateOf;
        this.visibleAccessibilityResizeHandle = mutableStateMutableStateOf;
        this.gridLayoutInfo = StateFlowKt.MutableStateFlow(null);
        int i2 = 0;
        this.topDragState = new AnchoredDraggableState((Object) 0, AnchoredDraggableKt.DraggableAnchors(new ResizeableItemFrameViewModel$$ExternalSyntheticLambda0(i2)));
        this.bottomDragState = new AnchoredDraggableState((Object) 0, AnchoredDraggableKt.DraggableAnchors(new ResizeableItemFrameViewModel$$ExternalSyntheticLambda0(1 == true ? 1 : 0)));
        ResizeableItemFrameViewModel$$ExternalSyntheticLambda2 resizeableItemFrameViewModel$$ExternalSyntheticLambda2 = new ResizeableItemFrameViewModel$$ExternalSyntheticLambda2(i2);
        resizeableItemFrameViewModel$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(resizeableItemFrameViewModel$$ExternalSyntheticLambda2);
        ResizeableItemFrameViewModel$special$$inlined$map$1 resizeableItemFrameViewModel$special$$inlined$map$1 = new ResizeableItemFrameViewModel$special$$inlined$map$1(i2);
        resizeableItemFrameViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowSnapshotFlow;
        VarHandle.storeStoreFence();
        ResizeableItemFrameViewModel$$ExternalSyntheticLambda2 resizeableItemFrameViewModel$$ExternalSyntheticLambda22 = new ResizeableItemFrameViewModel$$ExternalSyntheticLambda2(1 == true ? 1 : 0);
        resizeableItemFrameViewModel$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        Flow flowSnapshotFlow2 = SnapshotStateKt.snapshotFlow(resizeableItemFrameViewModel$$ExternalSyntheticLambda22);
        ResizeableItemFrameViewModel$special$$inlined$map$1 resizeableItemFrameViewModel$special$$inlined$map$12 = new ResizeableItemFrameViewModel$special$$inlined$map$1(i);
        resizeableItemFrameViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = flowSnapshotFlow2;
        VarHandle.storeStoreFence();
        Flow flowMerge = FlowKt.merge(resizeableItemFrameViewModel$special$$inlined$map$1, resizeableItemFrameViewModel$special$$inlined$map$12);
        ResizeableItemFrameViewModel$special$$inlined$map$1 resizeableItemFrameViewModel$special$$inlined$map$13 = new ResizeableItemFrameViewModel$special$$inlined$map$1(1 == true ? 1 : 0);
        resizeableItemFrameViewModel$special$$inlined$map$13.$this_unsafeTransform$inlined = flowMerge;
        VarHandle.storeStoreFence();
        this.resizeInfo = FlowKt.onEach(resizeableItemFrameViewModel$special$$inlined$map$13, new ResizeableItemFrameViewModel$resizeInfo$6(this, null));
    }

    public static final DraggableAnchors access$calculateAnchorsForHandle(ResizeableItemFrameViewModel resizeableItemFrameViewModel, ResizeHandle resizeHandle, GridLayoutInfo gridLayoutInfo) {
        int i;
        resizeableItemFrameViewModel.getClass();
        if (gridLayoutInfo != null) {
            int minSpans = gridLayoutInfo.getMinSpans();
            int maxSpans = gridLayoutInfo.getMaxSpans();
            int currentRow = gridLayoutInfo.getCurrentRow();
            int currentSpan = gridLayoutInfo.getCurrentSpan();
            int i2 = 0;
            boolean z = currentSpan == minSpans;
            ResizeHandle resizeHandle2 = ResizeHandle.TOP;
            if ((resizeHandle != resizeHandle2 || currentRow != 0 || !z) && ((resizeHandle != ResizeHandle.BOTTOM || currentRow + currentSpan != maxSpans || !z) && (resizeHandle != resizeHandle2 || currentSpan != maxSpans))) {
                int currentRow2 = gridLayoutInfo.getCurrentRow();
                int currentSpan2 = gridLayoutInfo.getCurrentSpan();
                int minSpans2 = gridLayoutInfo.getMinSpans();
                int maxSpans2 = gridLayoutInfo.getMaxSpans();
                int totalSpans = gridLayoutInfo.getTotalSpans();
                if (resizeHandle == resizeHandle2) {
                    i = (currentRow2 + currentSpan2) - minSpans2;
                    if (i < 0) {
                        i = 0;
                    }
                } else {
                    i = currentRow2 + maxSpans2;
                    if (i > totalSpans) {
                        i = totalSpans;
                    }
                }
                if (resizeHandle == resizeHandle2) {
                    int i3 = (currentRow2 + currentSpan2) - maxSpans2;
                    if (i3 >= 0) {
                        i2 = i3;
                    }
                } else {
                    int i4 = minSpans2 + currentRow2;
                    if (i4 <= totalSpans) {
                        totalSpans = i4;
                    }
                    i2 = totalSpans;
                }
                if (resizeHandle != resizeHandle2) {
                    currentRow2 += currentSpan2;
                }
                ResizeableItemFrameViewModel$$ExternalSyntheticLambda5 resizeableItemFrameViewModel$$ExternalSyntheticLambda5 = new ResizeableItemFrameViewModel$$ExternalSyntheticLambda5();
                resizeableItemFrameViewModel$$ExternalSyntheticLambda5.f$0 = gridLayoutInfo;
                resizeableItemFrameViewModel$$ExternalSyntheticLambda5.f$1 = i2;
                resizeableItemFrameViewModel$$ExternalSyntheticLambda5.f$2 = i;
                resizeableItemFrameViewModel$$ExternalSyntheticLambda5.f$3 = currentRow2;
                VarHandle.storeStoreFence();
                return AnchoredDraggableKt.DraggableAnchors(resizeableItemFrameViewModel$$ExternalSyntheticLambda5);
            }
        }
        return AnchoredDraggableKt.DraggableAnchors(new ResizeableItemFrameViewModel$$ExternalSyntheticLambda0(2));
    }

    public static Integer getNextAnchor(AnchoredDraggableState anchoredDraggableState, boolean z) {
        int iIntValue;
        int iIntValue2 = ((Number) anchoredDraggableState.getCurrentValue()).intValue();
        int size = anchoredDraggableState.getAnchors().getSize();
        Integer num = null;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < size; i2++) {
            Integer num2 = (Integer) anchoredDraggableState.getAnchors().anchorAt(i2);
            if (num2 != null && (iIntValue = num2.intValue()) != iIntValue2) {
                int i3 = z ? iIntValue2 - iIntValue : iIntValue - iIntValue2;
                if (1 <= i3 && i3 < i) {
                    num = num2;
                    i = i3;
                }
            }
        }
        return num;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0020 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0021 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean canExpand(com.android.systemui.communal.ui.viewmodel.ResizeHandle r3) {
        /*
            r2 = this;
            int r3 = r3.ordinal()
            r0 = 0
            r1 = 1
            if (r3 == 0) goto L18
            if (r3 != r1) goto L13
            androidx.compose.foundation.gestures.AnchoredDraggableState r2 = r2.bottomDragState
            java.lang.Integer r2 = getNextAnchor(r2, r0)
            if (r2 == 0) goto L21
            goto L20
        L13:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            r2 = 0
            return r2
        L18:
            androidx.compose.foundation.gestures.AnchoredDraggableState r2 = r2.topDragState
            java.lang.Integer r2 = getNextAnchor(r2, r1)
            if (r2 == 0) goto L21
        L20:
            return r1
        L21:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel.canExpand(com.android.systemui.communal.ui.viewmodel.ResizeHandle):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0020 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0021 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean canShrink(com.android.systemui.communal.ui.viewmodel.ResizeHandle r3) {
        /*
            r2 = this;
            int r3 = r3.ordinal()
            r0 = 0
            r1 = 1
            if (r3 == 0) goto L18
            if (r3 != r1) goto L13
            androidx.compose.foundation.gestures.AnchoredDraggableState r2 = r2.bottomDragState
            java.lang.Integer r2 = getNextAnchor(r2, r1)
            if (r2 == 0) goto L21
            goto L20
        L13:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            r2 = 0
            return r2
        L18:
            androidx.compose.foundation.gestures.AnchoredDraggableState r2 = r2.topDragState
            java.lang.Integer r2 = getNextAnchor(r2, r0)
            if (r2 == 0) goto L21
        L20:
            return r1
        L21:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel.canShrink(com.android.systemui.communal.ui.viewmodel.ResizeHandle):boolean");
    }

    public final void expand(ResizeHandle resizeHandle) {
        UiEventLogger uiEventLogger = this.uiEventLogger;
        CommunalUiEvent communalUiEvent = CommunalUiEvent.COMMUNAL_HUB_WIDGET_EXPAND_BY_ACCESSIBILITY_BUTTON;
        ComponentName componentName = this.componentName;
        uiEventLogger.log(communalUiEvent, 0, componentName != null ? componentName.getPackageName() : null);
        m6055enqueueOnActivatedScopehmvVkQg(new ResizeableItemFrameViewModel$performResize$1(resizeHandle, this, true, null));
    }

    public final AnchoredDraggableState getBottomDragState() {
        return this.bottomDragState;
    }

    public final AnchoredDraggableState getTopDragState() {
        return this.topDragState;
    }

    public final State getVisibleAccessibilityResizeHandle() {
        return this.visibleAccessibilityResizeHandle;
    }

    public final Object observeResize(Function1 function1, Continuation continuation) {
        Flow flow = this.resizeInfo;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$action = function1;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.HydratedActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onActivated(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel$onActivated$1 r0 = (com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel$onActivated$1 r0 = new com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel$onActivated$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 == r4) goto L2c
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L2c:
            java.lang.Object r5 = r0.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L52
        L34:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel$onActivated$$inlined$coroutineScopeTraced$1 r6 = new com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel$onActivated$$inlined$coroutineScopeTraced$1
            java.lang.String r2 = "ResizeableItemFrameViewModel.onActivated"
            r6.<init>(r3, r2, r5)
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$0 = r5
            r5 = 0
            r0.I$0 = r5
            r0.I$1 = r5
            r0.label = r4
            java.lang.Object r5 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r6, r0)
            if (r5 != r1) goto L52
            return r1
        L52:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0076, code lost:
    
        if (androidx.compose.foundation.gestures.AnchoredDraggableKt.snapTo(r8, r9, r0) == r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object reset(kotlin.coroutines.Continuation r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel.C12881
            if (r0 == 0) goto L13
            r0 = r9
            com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel$reset$1 r0 = (com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel.C12881) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel$reset$1 r0 = new com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel$reset$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L38
            if (r2 == r5) goto L34
            if (r2 != r4) goto L2e
            kotlin.ResultKt.throwOnFailure(r9)
            goto L79
        L2e:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r3
        L34:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L6a
        L38:
            kotlin.ResultKt.throwOnFailure(r9)
            androidx.compose.runtime.MutableState r9 = r8._visibleAccessibilityResizeHandle
            java.lang.Object r9 = r9.getValue()
            com.android.systemui.communal.ui.viewmodel.ResizeHandle r9 = (com.android.systemui.communal.ui.viewmodel.ResizeHandle) r9
            if (r9 == 0) goto L56
            com.android.internal.logging.UiEventLogger r9 = r8.uiEventLogger
            com.android.systemui.communal.ui.metrics.CommunalUiEvent r2 = com.android.systemui.communal.ui.metrics.CommunalUiEvent.COMMUNAL_HUB_WIDGET_HIDE_ACCESSIBILITY_RESIZE_BUTTONS
            android.content.ComponentName r7 = r8.componentName
            if (r7 == 0) goto L52
            java.lang.String r7 = r7.getPackageName()
            goto L53
        L52:
            r7 = r3
        L53:
            r9.log(r2, r6, r7)
        L56:
            androidx.compose.runtime.MutableState r9 = r8._visibleAccessibilityResizeHandle
            r9.setValue(r3)
            androidx.compose.foundation.gestures.AnchoredDraggableState r9 = r8.topDragState
            java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r6)
            r0.label = r5
            java.lang.Object r9 = androidx.compose.foundation.gestures.AnchoredDraggableKt.snapTo(r9, r2, r0)
            if (r9 != r1) goto L6a
            goto L78
        L6a:
            androidx.compose.foundation.gestures.AnchoredDraggableState r8 = r8.bottomDragState
            java.lang.Integer r9 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r6)
            r0.label = r4
            java.lang.Object r8 = androidx.compose.foundation.gestures.AnchoredDraggableKt.snapTo(r8, r9, r0)
            if (r8 != r1) goto L79
        L78:
            return r1
        L79:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel.reset(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void setGridLayoutInfo(float f, Integer num, int i, int i2, int i3, int i4, int i5, int i6, float f2) {
        if (num == null) {
            this.gridLayoutInfo.setValue(null);
            return;
        }
        if (i < i2) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) TextFieldBuffer$$ExternalSyntheticOutline0.m(i, i2, "Maximum item span of ", " cannot be less than the minimum span of "));
            return;
        }
        if (i3 > i5) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) MutableVectorKt$$ExternalSyntheticOutline0.m("Current span (", i3, i5, ") cannot exceed the total number of spans (", ")"));
            return;
        }
        if (i4 <= 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i4, "Resize multiple (", ") must be a positive integer"));
            return;
        }
        float f3 = i6 - f2;
        float f4 = (f3 - ((i5 - 1) * f)) / i5;
        int i7 = (int) f3;
        this.gridLayoutInfo.setValue(new GridLayoutInfo(num.intValue(), i3, i > i7 ? i7 : i, i2, i4, i5, f4, f));
    }

    public final void shrink(ResizeHandle resizeHandle) {
        UiEventLogger uiEventLogger = this.uiEventLogger;
        CommunalUiEvent communalUiEvent = CommunalUiEvent.COMMUNAL_HUB_WIDGET_SHRINK_BY_ACCESSIBILITY_BUTTON;
        ComponentName componentName = this.componentName;
        uiEventLogger.log(communalUiEvent, 0, componentName != null ? componentName.getPackageName() : null);
        m6055enqueueOnActivatedScopehmvVkQg(new ResizeableItemFrameViewModel$performResize$1(resizeHandle, this, false, null));
    }

    public final void toggleAccessibilityResizeHandle(ResizeHandle resizeHandle) {
        Object value = this._visibleAccessibilityResizeHandle.getValue();
        MutableState mutableState = this._visibleAccessibilityResizeHandle;
        if (value == resizeHandle) {
            mutableState.setValue(null);
            UiEventLogger uiEventLogger = this.uiEventLogger;
            CommunalUiEvent communalUiEvent = CommunalUiEvent.COMMUNAL_HUB_WIDGET_HIDE_ACCESSIBILITY_RESIZE_BUTTONS;
            ComponentName componentName = this.componentName;
            uiEventLogger.log(communalUiEvent, 0, componentName != null ? componentName.getPackageName() : null);
            return;
        }
        mutableState.setValue(resizeHandle);
        UiEventLogger uiEventLogger2 = this.uiEventLogger;
        CommunalUiEvent communalUiEvent2 = CommunalUiEvent.COMMUNAL_HUB_WIDGET_SHOW_ACCESSIBILITY_RESIZE_BUTTONS;
        ComponentName componentName2 = this.componentName;
        uiEventLogger2.log(communalUiEvent2, 0, componentName2 != null ? componentName2.getPackageName() : null);
    }
}
