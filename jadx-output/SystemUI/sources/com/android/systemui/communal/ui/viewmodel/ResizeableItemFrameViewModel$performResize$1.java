package com.android.systemui.communal.ui.viewmodel;

import androidx.compose.foundation.gestures.AnchoredDraggableKt;
import androidx.compose.foundation.gestures.AnchoredDraggableState;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ResizeableItemFrameViewModel$performResize$1 extends SuspendLambda implements Function1 {
    final /* synthetic */ ResizeHandle $handle;
    final /* synthetic */ boolean $isExpand;
    int I$0;
    int I$1;
    Object L$0;
    boolean Z$0;
    int label;
    final /* synthetic */ ResizeableItemFrameViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResizeableItemFrameViewModel$performResize$1(ResizeHandle resizeHandle, ResizeableItemFrameViewModel resizeableItemFrameViewModel, boolean z, Continuation continuation) {
        super(1, continuation);
        this.$handle = resizeHandle;
        this.this$0 = resizeableItemFrameViewModel;
        this.$isExpand = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new ResizeableItemFrameViewModel$performResize$1(this.$handle, this.this$0, this.$isExpand, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((ResizeableItemFrameViewModel$performResize$1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ResizeHandle resizeHandle = this.$handle;
            ResizeHandle resizeHandle2 = ResizeHandle.TOP;
            ResizeableItemFrameViewModel resizeableItemFrameViewModel = this.this$0;
            Pair pair = resizeHandle == resizeHandle2 ? TuplesKt.to(resizeableItemFrameViewModel.getTopDragState(), Boxing.boxBoolean(this.$isExpand)) : TuplesKt.to(resizeableItemFrameViewModel.getBottomDragState(), Boxing.boxBoolean(!this.$isExpand));
            AnchoredDraggableState anchoredDraggableState = (AnchoredDraggableState) pair.component1();
            boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
            this.this$0.getClass();
            Integer nextAnchor = ResizeableItemFrameViewModel.getNextAnchor(anchoredDraggableState, zBooleanValue);
            if (nextAnchor != null) {
                int iIntValue = nextAnchor.intValue();
                Integer numBoxInt = Boxing.boxInt(iIntValue);
                this.L$0 = SpillingKt.nullOutSpilledVariable(anchoredDraggableState);
                this.Z$0 = zBooleanValue;
                this.I$0 = iIntValue;
                this.I$1 = 0;
                this.label = 1;
                if (AnchoredDraggableKt.snapTo(anchoredDraggableState, numBoxInt, this) == coroutine_suspended) {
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
