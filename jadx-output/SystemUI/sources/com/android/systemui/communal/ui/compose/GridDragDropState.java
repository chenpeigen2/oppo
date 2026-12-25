package com.android.systemui.communal.ui.compose;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemInfo;
import androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.LayoutDirection;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.shared.model.CommunalContentSize;
import com.android.systemui.communal.ui.compose.extensions.LazyGridStateExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class GridDragDropState {
    public final float autoScrollThreshold;
    public int columnWidth;
    private final ContentListState contentListState;
    public long contentOffset;
    private final CoroutineScope coroutineScope;
    private final MutableState currentDragPositionOnScreen$delegate;
    private final MutableState draggingItemDraggedDelta$delegate;
    private final MutableState draggingItemInitialOffset$delegate;
    private final MutableState draggingItemWhileScrolling$delegate;
    private final LazyGridState gridState;
    private Object previousTargetItemKey;
    private final Channel scrollChannel;
    private final CommunalContentModel.Spacer spacer;
    private final Function1 updateDragPositionForRemove;
    private final MutableState draggingItemKey$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
    private final MutableState isDraggingToRemove$delegate = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.compose.GridDragDropState$performDragAction$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ LazyGridItemInfo $draggingItem;
        final /* synthetic */ Integer $scrollToIndex;
        final /* synthetic */ LazyGridItemInfo $targetItem;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Integer num, LazyGridItemInfo lazyGridItemInfo, LazyGridItemInfo lazyGridItemInfo2, Continuation continuation) {
            super(2, continuation);
            this.$scrollToIndex = num;
            this.$draggingItem = lazyGridItemInfo;
            this.$targetItem = lazyGridItemInfo2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return GridDragDropState.this.new AnonymousClass1(this.$scrollToIndex, this.$draggingItem, this.$targetItem, continuation);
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
                LazyGridState gridState = GridDragDropState.this.getGridState();
                int iIntValue = this.$scrollToIndex.intValue();
                int firstVisibleItemScrollOffset = GridDragDropState.this.getGridState().getFirstVisibleItemScrollOffset();
                this.label = 1;
                if (gridState.scrollToItem(iIntValue, firstVisibleItemScrollOffset, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            GridDragDropState.this.contentListState.swapItems(((LazyGridMeasuredItem) this.$draggingItem).getIndex(), ((LazyGridMeasuredItem) this.$targetItem).getIndex());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.compose.GridDragDropState$processScrollRequests$1, reason: invalid class name and case insensitive filesystem */
    final class C12821 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C12821(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GridDragDropState.this.processScrollRequests(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.compose.GridDragDropState$processScrollRequests$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ float $amount;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(float f, Continuation continuation) {
            super(2, continuation);
            this.$amount = f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return GridDragDropState.this.new AnonymousClass2(this.$amount, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LazyGridState gridState = GridDragDropState.this.getGridState();
                float f = this.$amount;
                TweenSpec tweenSpecTween$default = AnimationSpecKt.tween$default(1000, 250, null, 4);
                this.label = 1;
                if (ScrollExtensionsKt.animateScrollBy(gridState, f, tweenSpecTween$default, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            GridDragDropState.this.performDragAction();
            return Unit.INSTANCE;
        }
    }

    public GridDragDropState(LazyGridState lazyGridState, ContentListState contentListState, CoroutineScope coroutineScope, float f, Function1 function1) {
        this.gridState = lazyGridState;
        this.contentListState = contentListState;
        this.coroutineScope = coroutineScope;
        this.autoScrollThreshold = f;
        this.updateDragPositionForRemove = function1;
        Offset.Companion companion = Offset.Companion;
        this.draggingItemDraggedDelta$delegate = SnapshotStateKt.mutableStateOf(Offset.m2828boximpl(companion.m2843getZeroF1C5BW0()), SnapshotStateKt.structuralEqualityPolicy());
        this.draggingItemInitialOffset$delegate = SnapshotStateKt.mutableStateOf(Offset.m2828boximpl(companion.m2843getZeroF1C5BW0()), SnapshotStateKt.structuralEqualityPolicy());
        this.scrollChannel = ChannelKt.Channel$default(Integer.MAX_VALUE, 6, null);
        this.draggingItemWhileScrolling$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        this.spacer = new CommunalContentModel.Spacer(CommunalContentSize.Companion.fixedThirdOrResponsiveSize());
        this.currentDragPositionOnScreen$delegate = SnapshotStateKt.mutableStateOf(Offset.m2828boximpl(companion.m2843getZeroF1C5BW0()), SnapshotStateKt.structuralEqualityPolicy());
        this.contentOffset = companion.m2843getZeroF1C5BW0();
    }

    /* renamed from: getCurrentDragPositionOnScreen-F1C5BW0, reason: not valid java name */
    private final long m5641getCurrentDragPositionOnScreenF1C5BW0() {
        return ((Offset) this.currentDragPositionOnScreen$delegate.getValue()).packedValue;
    }

    private final LazyGridItemInfo getDraggingItemWhileScrolling() {
        return (LazyGridItemInfo) this.draggingItemWhileScrolling$delegate.getValue();
    }

    /* renamed from: setCurrentDragPositionOnScreen-k-4lQ0M, reason: not valid java name */
    private final void m5642setCurrentDragPositionOnScreenk4lQ0M(long j) {
        this.currentDragPositionOnScreen$delegate.setValue(Offset.m2828boximpl(j));
    }

    private final void setDraggingItemWhileScrolling(LazyGridItemInfo lazyGridItemInfo) {
        this.draggingItemWhileScrolling$delegate.setValue(lazyGridItemInfo);
    }

    /* renamed from: getDraggingItemDraggedDelta-F1C5BW0, reason: not valid java name */
    public final long m5643getDraggingItemDraggedDeltaF1C5BW0() {
        return ((Offset) this.draggingItemDraggedDelta$delegate.getValue()).packedValue;
    }

    /* renamed from: getDraggingItemInitialOffset-F1C5BW0, reason: not valid java name */
    public final long m5644getDraggingItemInitialOffsetF1C5BW0() {
        return ((Offset) this.draggingItemInitialOffset$delegate.getValue()).packedValue;
    }

    public final String getDraggingItemKey() {
        return (String) this.draggingItemKey$delegate.getValue();
    }

    public final LazyGridItemInfo getDraggingItemLayoutInfo() {
        Object next;
        Iterator<T> it = this.gridState.getLayoutInfo().getVisibleItemsInfo().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((LazyGridMeasuredItem) ((LazyGridItemInfo) next)).getKey(), getDraggingItemKey())) {
                break;
            }
        }
        return (LazyGridItemInfo) next;
    }

    /* renamed from: getDraggingItemOffset-F1C5BW0, reason: not valid java name */
    public final long m5645getDraggingItemOffsetF1C5BW0() {
        LazyGridItemInfo draggingItemLayoutInfo = getDraggingItemLayoutInfo();
        if (draggingItemLayoutInfo == null) {
            return Offset.Companion.m2843getZeroF1C5BW0();
        }
        long jM2835plusMKHz9U = Offset.m2835plusMKHz9U(m5644getDraggingItemInitialOffsetF1C5BW0(), m5643getDraggingItemDraggedDeltaF1C5BW0());
        long jMo560getOffsetnOccac = ((LazyGridMeasuredItem) draggingItemLayoutInfo).mo560getOffsetnOccac();
        return Offset.m2834minusMKHz9U(jM2835plusMKHz9U, (Float.floatToRawIntBits((int) (jMo560getOffsetnOccac & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (jMo560getOffsetnOccac >> 32)) << 32));
    }

    public final LazyGridState getGridState() {
        return this.gridState;
    }

    public final boolean isDraggingToRemove() {
        return ((Boolean) this.isDraggingToRemove$delegate.getValue()).booleanValue();
    }

    /* renamed from: onDrag-3MmeM6k, reason: not valid java name */
    public final void m5646onDrag3MmeM6k(long j, LayoutDirection layoutDirection) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        if (LayoutDirection.Ltr != layoutDirection) {
            fIntBitsToFloat = -fIntBitsToFloat;
        }
        long jFloatToRawIntBits = (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L))) & 4294967295L);
        m5648setDraggingItemDraggedDeltak4lQ0M(Offset.m2835plusMKHz9U(m5643getDraggingItemDraggedDeltaF1C5BW0(), jFloatToRawIntBits));
        m5642setCurrentDragPositionOnScreenk4lQ0M(Offset.m2835plusMKHz9U(m5641getCurrentDragPositionOnScreenF1C5BW0(), jFloatToRawIntBits));
        Channel channel = this.scrollChannel;
        long jM5641getCurrentDragPositionOnScreenF1C5BW0 = m5641getCurrentDragPositionOnScreenF1C5BW0();
        Orientation orientation = this.gridState.getLayoutInfo().getOrientation();
        Orientation orientation2 = Orientation.Horizontal;
        float fIntBitsToFloat2 = orientation == orientation2 ? Float.intBitsToFloat((int) (jM5641getCurrentDragPositionOnScreenF1C5BW0 >> 32)) : Float.intBitsToFloat((int) (jM5641getCurrentDragPositionOnScreenF1C5BW0 & 4294967295L));
        LazyGridState lazyGridState = this.gridState;
        float viewportEndOffset = orientation == orientation2 ? lazyGridState.getLayoutInfo().getViewportEndOffset() - Float.intBitsToFloat((int) (jM5641getCurrentDragPositionOnScreenF1C5BW0 >> 32)) : lazyGridState.getLayoutInfo().getViewportEndOffset() - Float.intBitsToFloat((int) (jM5641getCurrentDragPositionOnScreenF1C5BW0 & 4294967295L));
        float f = this.autoScrollThreshold;
        channel.mo11133trySendJP2dKIU(Float.valueOf(viewportEndOffset < f ? this.columnWidth - this.gridState.getLayoutInfo().getBeforeContentPadding() : fIntBitsToFloat2 < f ? -(this.columnWidth - this.gridState.getLayoutInfo().getAfterContentPadding()) : 0.0f));
    }

    public final void onDragInterrupted() {
        if (getDraggingItemKey() != null) {
            if (isDraggingToRemove()) {
                ContentListState contentListState = this.contentListState;
                Iterator it = contentListState.getList().iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    } else if (Intrinsics.areEqual(((CommunalContentModel) it.next()).getKey(), getDraggingItemKey())) {
                        break;
                    } else {
                        i++;
                    }
                }
                contentListState.onRemove(i);
                setDraggingToRemove(false);
                this.updateDragPositionForRemove.invoke(IntRect.Companion.getZero());
            }
            this.contentListState.onSaveList(null, null, null);
            setDraggingItemKey(null);
        }
        this.previousTargetItemKey = null;
        Offset.Companion companion = Offset.Companion;
        m5648setDraggingItemDraggedDeltak4lQ0M(companion.m2843getZeroF1C5BW0());
        m5649setDraggingItemInitialOffsetk4lQ0M(companion.m2843getZeroF1C5BW0());
        m5642setCurrentDragPositionOnScreenk4lQ0M(companion.m2843getZeroF1C5BW0());
        setDraggingItemWhileScrolling(null);
        if (this.contentListState.getList().isEmpty() || !(CollectionsKt___CollectionsKt.last((List) this.contentListState.getList()) instanceof CommunalContentModel.Spacer)) {
            return;
        }
        CollectionsKt__MutableCollectionsKt.removeLast(this.contentListState.getList());
    }

    /* renamed from: onDragStart-PZAlG8E, reason: not valid java name */
    public final boolean m5647onDragStartPZAlG8E(long j, int i, LayoutDirection layoutDirection, long j2) {
        Object objPrevious;
        float fIntBitsToFloat = layoutDirection == LayoutDirection.Ltr ? Float.intBitsToFloat((int) (j >> 32)) : i - Float.intBitsToFloat((int) (j >> 32));
        long jFloatToRawIntBits = (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L))) & 4294967295L);
        m5642setCurrentDragPositionOnScreenk4lQ0M(jFloatToRawIntBits);
        this.contentOffset = j2;
        List<LazyGridItemInfo> visibleItemsInfo = this.gridState.getLayoutInfo().getVisibleItemsInfo();
        ArrayList arrayList = new ArrayList();
        for (Object obj : visibleItemsInfo) {
            if (this.contentListState.isItemEditable(((LazyGridMeasuredItem) ((LazyGridItemInfo) obj)).getKey())) {
                arrayList.add(obj);
            }
        }
        LazyGridItemInfo lazyGridItemInfoM5664firstItemAtOffsetUv8p0NA = LazyGridStateExtKt.m5664firstItemAtOffsetUv8p0NA(arrayList, Offset.m2834minusMKHz9U(jFloatToRawIntBits, j2));
        if (lazyGridItemInfoM5664firstItemAtOffsetUv8p0NA == null) {
            return false;
        }
        LazyGridMeasuredItem lazyGridMeasuredItem = (LazyGridMeasuredItem) lazyGridItemInfoM5664firstItemAtOffsetUv8p0NA;
        setDraggingItemKey((String) lazyGridMeasuredItem.getKey());
        setDraggingItemWhileScrolling(lazyGridItemInfoM5664firstItemAtOffsetUv8p0NA);
        long jMo560getOffsetnOccac = lazyGridMeasuredItem.mo560getOffsetnOccac();
        m5649setDraggingItemInitialOffsetk4lQ0M((Float.floatToRawIntBits((int) (jMo560getOffsetnOccac >> 32)) << 32) | (Float.floatToRawIntBits((int) (jMo560getOffsetnOccac & 4294967295L)) & 4294967295L));
        this.columnWidth = this.gridState.getLayoutInfo().getAfterContentPadding() + this.gridState.getLayoutInfo().getBeforeContentPadding() + ((int) (lazyGridMeasuredItem.mo561getSizeYbymL2g() >> 32));
        SnapshotStateList list = this.contentListState.getList();
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            CommunalContentModel communalContentModel = (CommunalContentModel) objPrevious;
            communalContentModel.getClass();
            if (communalContentModel instanceof CommunalContentModel.WidgetContent) {
                break;
            }
        }
        CommunalContentModel communalContentModel2 = (CommunalContentModel) objPrevious;
        if (communalContentModel2 == null || getDraggingItemLayoutInfo() == null) {
            return true;
        }
        int span = communalContentModel2.getSize().getSpan();
        LazyGridItemInfo draggingItemLayoutInfo = getDraggingItemLayoutInfo();
        draggingItemLayoutInfo.getClass();
        if (span <= ((LazyGridMeasuredItem) draggingItemLayoutInfo).getSpan()) {
            return true;
        }
        this.contentListState.getList().add(this.spacer);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void performDragAction() {
        /*
            Method dump skipped, instructions count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.GridDragDropState.performDragAction():void");
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0041 -> B:18:0x0044). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object processScrollRequests(kotlinx.coroutines.CoroutineScope r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.systemui.communal.ui.compose.GridDragDropState.C12821
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.communal.ui.compose.GridDragDropState$processScrollRequests$1 r0 = (com.android.systemui.communal.ui.compose.GridDragDropState.C12821) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.communal.ui.compose.GridDragDropState$processScrollRequests$1 r0 = new com.android.systemui.communal.ui.compose.GridDragDropState$processScrollRequests$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2e
            java.lang.Object r6 = r0.L$0
            kotlinx.coroutines.CoroutineScope r6 = (kotlinx.coroutines.CoroutineScope) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L44
        L2e:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L34:
            kotlin.ResultKt.throwOnFailure(r7)
        L37:
            kotlinx.coroutines.channels.Channel r7 = r5.scrollChannel
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = r7.receive(r0)
            if (r7 != r1) goto L44
            return r1
        L44:
            java.lang.Number r7 = (java.lang.Number) r7
            float r7 = r7.floatValue()
            androidx.compose.foundation.lazy.grid.LazyGridState r2 = r5.gridState
            boolean r2 = r2.isScrollInProgress()
            if (r2 == 0) goto L53
            goto L37
        L53:
            r2 = 0
            int r2 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r2 != 0) goto L5c
            r5.performDragAction()
            goto L37
        L5c:
            com.android.systemui.communal.ui.compose.GridDragDropState$processScrollRequests$2 r2 = new com.android.systemui.communal.ui.compose.GridDragDropState$processScrollRequests$2
            r2.<init>(r7, r3)
            r7 = 3
            kotlinx.coroutines.BuildersKt.launch$default(r6, r3, r3, r2, r7)
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.GridDragDropState.processScrollRequests(kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: setDraggingItemDraggedDelta-k-4lQ0M, reason: not valid java name */
    public final void m5648setDraggingItemDraggedDeltak4lQ0M(long j) {
        this.draggingItemDraggedDelta$delegate.setValue(Offset.m2828boximpl(j));
    }

    /* renamed from: setDraggingItemInitialOffset-k-4lQ0M, reason: not valid java name */
    public final void m5649setDraggingItemInitialOffsetk4lQ0M(long j) {
        this.draggingItemInitialOffset$delegate.setValue(Offset.m2828boximpl(j));
    }

    public final void setDraggingItemKey(String str) {
        this.draggingItemKey$delegate.setValue(str);
    }

    public final void setDraggingToRemove(boolean z) {
        this.isDraggingToRemove$delegate.setValue(Boolean.valueOf(z));
    }
}
