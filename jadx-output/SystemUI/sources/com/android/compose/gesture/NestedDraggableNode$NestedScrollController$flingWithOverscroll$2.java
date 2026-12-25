package com.android.compose.gesture;

import androidx.compose.ui.unit.Velocity;
import com.android.compose.gesture.NestedDraggable;
import com.android.compose.gesture.NestedDraggableNode;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class NestedDraggableNode$NestedScrollController$flingWithOverscroll$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ CompletableDeferred $flingCompletable;
    /* synthetic */ long J$0;
    Object L$0;
    int label;
    final /* synthetic */ NestedDraggableNode this$0;
    final /* synthetic */ NestedDraggableNode.NestedScrollController this$1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.gesture.NestedDraggableNode$NestedScrollController$flingWithOverscroll$2$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function1 {
        final /* synthetic */ CompletableDeferred $flingCompletable;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CompletableDeferred completableDeferred, Continuation continuation) {
            super(1, continuation);
            this.$flingCompletable = completableDeferred;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new AnonymousClass1(this.$flingCompletable, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((AnonymousClass1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CompletableDeferred completableDeferred = this.$flingCompletable;
                this.label = 1;
                if (completableDeferred.await(this) == coroutine_suspended) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedDraggableNode$NestedScrollController$flingWithOverscroll$2(NestedDraggableNode nestedDraggableNode, NestedDraggableNode.NestedScrollController nestedScrollController, CompletableDeferred completableDeferred, Continuation continuation) {
        super(2, continuation);
        this.this$0 = nestedDraggableNode;
        this.this$1 = nestedScrollController;
        this.$flingCompletable = completableDeferred;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NestedDraggableNode$NestedScrollController$flingWithOverscroll$2 nestedDraggableNode$NestedScrollController$flingWithOverscroll$2 = new NestedDraggableNode$NestedScrollController$flingWithOverscroll$2(this.this$0, this.this$1, this.$flingCompletable, continuation);
        nestedDraggableNode$NestedScrollController$flingWithOverscroll$2.J$0 = ((Velocity) obj).packedValue;
        return nestedDraggableNode$NestedScrollController$flingWithOverscroll$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NestedDraggableNode$NestedScrollController$flingWithOverscroll$2) create(Velocity.m4600boximpl(((Velocity) obj).packedValue), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        NestedDraggableNode nestedDraggableNode;
        long j = this.J$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            NestedDraggableNode nestedDraggableNode2 = this.this$0;
            NestedDraggable.Controller controller = this.this$1.getController();
            float fM4946toFloatTH1AsA0$1 = this.this$0.m4946toFloatTH1AsA0$1(j);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$flingCompletable, null);
            this.L$0 = nestedDraggableNode2;
            this.J$0 = j;
            this.label = 1;
            Object objOnDragStopped = controller.onDragStopped(fM4946toFloatTH1AsA0$1, anonymousClass1, this);
            if (objOnDragStopped == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objOnDragStopped;
            nestedDraggableNode = nestedDraggableNode2;
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            nestedDraggableNode = (NestedDraggableNode) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return Velocity.m4600boximpl(nestedDraggableNode.m4949toVelocityadjELrA$1(((Number) obj).floatValue()));
    }
}
