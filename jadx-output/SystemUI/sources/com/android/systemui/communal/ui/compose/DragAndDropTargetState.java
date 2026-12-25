package com.android.systemui.communal.ui.compose;

import android.content.ClipData;
import android.content.ComponentName;
import android.content.Intent;
import android.os.UserHandle;
import android.view.DragEvent;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemInfo;
import androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.ui.draganddrop.DragAndDropEvent;
import androidx.compose.ui.draganddrop.DragAndDrop_androidKt;
import androidx.compose.ui.geometry.Offset;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.ui.compose.extensions.LazyGridStateExtKt;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import com.android.systemui.communal.util.WidgetPickerIntentUtils;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DragAndDropTargetState {
    public final float autoScrollThreshold;
    public final int columnWidth;
    private final ContentListState contentListState;
    public final long contentOffset;
    public boolean isDraggingToCancel;
    private Integer placeHolderIndex;
    private Object previousTargetItemKey;
    private final CoroutineScope scope;
    private final Function1 setDraggingPlaceHolderAlpha;
    private final LazyGridState state;
    private final Function1 updateDragPositionForCancel;
    private final BaseCommunalViewModel viewModel;
    private CommunalContentModel.WidgetPlaceholder placeHolder = new CommunalContentModel.WidgetPlaceholder();
    public long dragOffset = Offset.Companion.m2843getZeroF1C5BW0();
    private final Channel scrollChannel = ChannelKt.Channel$default(0, 7, null);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.compose.DragAndDropTargetState$performDragAction$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Integer $scrollToIndex;
        final /* synthetic */ LazyGridItemInfo $targetItem;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Integer num, LazyGridItemInfo lazyGridItemInfo, Continuation continuation) {
            super(2, continuation);
            this.$scrollToIndex = num;
            this.$targetItem = lazyGridItemInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DragAndDropTargetState.this.new AnonymousClass1(this.$scrollToIndex, this.$targetItem, continuation);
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
                LazyGridState lazyGridState = DragAndDropTargetState.this.state;
                int iIntValue = this.$scrollToIndex.intValue();
                int firstVisibleItemScrollOffset = DragAndDropTargetState.this.state.getFirstVisibleItemScrollOffset();
                this.label = 1;
                if (lazyGridState.scrollToItem(iIntValue, firstVisibleItemScrollOffset, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            DragAndDropTargetState.this.movePlaceholderTo(((LazyGridMeasuredItem) this.$targetItem).getKey());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.compose.DragAndDropTargetState$processScrollRequests$1, reason: invalid class name and case insensitive filesystem */
    final class C12811 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C12811(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DragAndDropTargetState.this.processScrollRequests(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.compose.DragAndDropTargetState$processScrollRequests$2, reason: invalid class name */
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
            return DragAndDropTargetState.this.new AnonymousClass2(this.$amount, continuation);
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
                LazyGridState lazyGridState = DragAndDropTargetState.this.state;
                float f = this.$amount;
                TweenSpec tweenSpecTween$default = AnimationSpecKt.tween$default(1000, 250, null, 4);
                this.label = 1;
                if (ScrollExtensionsKt.animateScrollBy(lazyGridState, f, tweenSpecTween$default, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            DragAndDropTargetState.this.performDragAction();
            return Unit.INSTANCE;
        }
    }

    public DragAndDropTargetState(LazyGridState lazyGridState, int i, long j, ContentListState contentListState, float f, CoroutineScope coroutineScope, BaseCommunalViewModel baseCommunalViewModel, Function1 function1, Function1 function12) {
        this.state = lazyGridState;
        this.columnWidth = i;
        this.contentOffset = j;
        this.contentListState = contentListState;
        this.autoScrollThreshold = f;
        this.scope = coroutineScope;
        this.viewModel = baseCommunalViewModel;
        this.updateDragPositionForCancel = function1;
        this.setDraggingPlaceHolderAlpha = function12;
    }

    public final void movePlaceholderTo(Object obj) {
        int iIndexOf;
        if (this.contentListState.getList().contains(this.placeHolder)) {
            Iterator it = this.contentListState.getList().iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                } else if (Intrinsics.areEqual(((CommunalContentModel) it.next()).getKey(), obj)) {
                    break;
                } else {
                    i++;
                }
            }
            if (i == -1 || (iIndexOf = this.contentListState.getList().indexOf(this.placeHolder)) == i) {
                return;
            }
            this.contentListState.swapItems(iIndexOf, i);
        }
    }

    public final boolean onDrop(DragAndDropEvent dragAndDropEvent) {
        ClipData.Item itemAt;
        Intent intent;
        this.viewModel.onAddWidgetDragAndDropEnd();
        if (this.isDraggingToCancel) {
            this.isDraggingToCancel = false;
            this.setDraggingPlaceHolderAlpha.invoke(Float.valueOf(0.0f));
            return false;
        }
        widgetShadowDraggingToCancel(false);
        Integer num = this.placeHolderIndex;
        if (num != null) {
            int iIntValue = num.intValue();
            ClipData clipData = DragAndDrop_androidKt.toAndroidDragEvent(dragAndDropEvent).getClipData();
            WidgetPickerIntentUtils.WidgetExtra widgetExtraFromIntent = null;
            if (clipData.getItemCount() == 0) {
                clipData = null;
            }
            if (clipData != null && (itemAt = clipData.getItemAt(0)) != null && (intent = itemAt.getIntent()) != null) {
                widgetExtraFromIntent = WidgetPickerIntentUtils.INSTANCE.getWidgetExtraFromIntent(intent);
            }
            if (widgetExtraFromIntent == null) {
                return false;
            }
            ComponentName componentNameComponent1 = widgetExtraFromIntent.component1();
            UserHandle userHandleComponent2 = widgetExtraFromIntent.component2();
            if (componentNameComponent1 != null && userHandleComponent2 != null) {
                this.contentListState.onSaveList(componentNameComponent1, userHandleComponent2, Integer.valueOf(iIntValue));
                return true;
            }
        }
        return false;
    }

    public final void onEnded() {
        this.viewModel.onAddWidgetDragAndDropEnd();
        this.placeHolderIndex = null;
        this.previousTargetItemKey = null;
        this.contentListState.getList().remove(this.placeHolder);
        widgetShadowDraggingToCancel(false);
    }

    public final void onMoved(DragAndDropEvent dragAndDropEvent) {
        DragEvent androidDragEvent = DragAndDrop_androidKt.toAndroidDragEvent(dragAndDropEvent);
        long jFloatToRawIntBits = (Float.floatToRawIntBits(androidDragEvent.getX()) << 32) | (Float.floatToRawIntBits(androidDragEvent.getY()) & 4294967295L);
        this.dragOffset = jFloatToRawIntBits;
        Channel channel = this.scrollChannel;
        Orientation orientation = this.state.getLayoutInfo().getOrientation();
        Orientation orientation2 = Orientation.Horizontal;
        float fIntBitsToFloat = orientation == orientation2 ? Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) : Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
        LazyGridState lazyGridState = this.state;
        float viewportEndOffset = orientation == orientation2 ? lazyGridState.getLayoutInfo().getViewportEndOffset() - Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) : lazyGridState.getLayoutInfo().getViewportEndOffset() - Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
        float f = this.autoScrollThreshold;
        int i = this.columnWidth;
        channel.mo11133trySendJP2dKIU(Float.valueOf(viewportEndOffset < f ? i - this.state.getLayoutInfo().getBeforeContentPadding() : fIntBitsToFloat < f ? -(i - this.state.getLayoutInfo().getAfterContentPadding()) : 0.0f));
    }

    public final void onStarted() {
        this.contentListState.getList().add(this.placeHolder);
        this.placeHolderIndex = Integer.valueOf(this.contentListState.getList().getSize() - 1);
        this.viewModel.onAddWidgetDragAndDropStart();
    }

    public final void performDragAction() {
        Sequence sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(this.state.getLayoutInfo().getVisibleItemsInfo());
        DragAndDropTargetState$$ExternalSyntheticLambda0 dragAndDropTargetState$$ExternalSyntheticLambda0 = new DragAndDropTargetState$$ExternalSyntheticLambda0();
        dragAndDropTargetState$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        LazyGridItemInfo lazyGridItemInfoM5665firstItemAtOffsetUv8p0NA = LazyGridStateExtKt.m5665firstItemAtOffsetUv8p0NA(SequencesKt___SequencesKt.filter(sequenceAsSequence, dragAndDropTargetState$$ExternalSyntheticLambda0), Offset.m2834minusMKHz9U(this.dragOffset, this.contentOffset));
        if (lazyGridItemInfoM5665firstItemAtOffsetUv8p0NA != null) {
            LazyGridMeasuredItem lazyGridMeasuredItem = (LazyGridMeasuredItem) lazyGridItemInfoM5665firstItemAtOffsetUv8p0NA;
            if (!Intrinsics.areEqual(lazyGridMeasuredItem.getKey(), this.previousTargetItemKey)) {
                this.previousTargetItemKey = lazyGridMeasuredItem.getKey();
                int index = lazyGridMeasuredItem.getIndex();
                int firstVisibleItemIndex = this.state.getFirstVisibleItemIndex();
                Integer numValueOf = this.placeHolderIndex;
                if (index != firstVisibleItemIndex) {
                    numValueOf = (numValueOf != null && numValueOf.intValue() == this.state.getFirstVisibleItemIndex()) ? Integer.valueOf(lazyGridMeasuredItem.getIndex()) : null;
                }
                if (numValueOf != null) {
                    BuildersKt.launch$default(this.scope, null, null, new AnonymousClass1(numValueOf, lazyGridItemInfoM5665firstItemAtOffsetUv8p0NA, null), 3);
                } else {
                    movePlaceholderTo(lazyGridMeasuredItem.getKey());
                }
                this.placeHolderIndex = Integer.valueOf(lazyGridMeasuredItem.getIndex());
                widgetShadowDraggingToCancel(false);
                return;
            }
        }
        if (lazyGridItemInfoM5665firstItemAtOffsetUv8p0NA == null) {
            this.previousTargetItemKey = null;
            widgetShadowDraggingToCancel(((Boolean) this.updateDragPositionForCancel.invoke(Offset.m2828boximpl(this.dragOffset))).booleanValue());
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0047 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0045 -> B:18:0x0048). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object processScrollRequests(kotlinx.coroutines.CoroutineScope r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.android.systemui.communal.ui.compose.DragAndDropTargetState.C12811
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.communal.ui.compose.DragAndDropTargetState$processScrollRequests$1 r0 = (com.android.systemui.communal.ui.compose.DragAndDropTargetState.C12811) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.communal.ui.compose.DragAndDropTargetState$processScrollRequests$1 r0 = new com.android.systemui.communal.ui.compose.DragAndDropTargetState$processScrollRequests$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2e
            java.lang.Object r7 = r0.L$0
            kotlinx.coroutines.CoroutineScope r7 = (kotlinx.coroutines.CoroutineScope) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L48
        L2e:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L34:
            kotlin.ResultKt.throwOnFailure(r8)
        L37:
            kotlinx.coroutines.channels.Channel r8 = r6.scrollChannel
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r2
            r0.label = r4
            java.lang.Object r8 = r8.receive(r0)
            if (r8 != r1) goto L48
            return r1
        L48:
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            androidx.compose.foundation.lazy.grid.LazyGridState r2 = r6.state
            boolean r2 = r2.isScrollInProgress()
            if (r2 == 0) goto L57
            goto L37
        L57:
            r2 = 0
            int r2 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r2 != 0) goto L60
            r6.performDragAction()
            goto L37
        L60:
            kotlinx.coroutines.CoroutineScope r2 = r6.scope
            com.android.systemui.communal.ui.compose.DragAndDropTargetState$processScrollRequests$2 r5 = new com.android.systemui.communal.ui.compose.DragAndDropTargetState$processScrollRequests$2
            r5.<init>(r8, r3)
            r8 = 3
            kotlinx.coroutines.BuildersKt.launch$default(r2, r3, r3, r5, r8)
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.DragAndDropTargetState.processScrollRequests(kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void widgetShadowDraggingToCancel(boolean z) {
        this.isDraggingToCancel = z;
        this.setDraggingPlaceHolderAlpha.invoke(Float.valueOf(z ? 0.0f : 1.0f));
    }
}
