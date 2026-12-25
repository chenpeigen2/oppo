package com.android.compose.gesture;

import androidx.compose.ui.unit.Velocity;
import com.android.compose.gesture.NestedDraggable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class NestedDraggableNode$onDragStopped$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ NestedDraggable.Controller $controller;
    final /* synthetic */ long $velocity;
    Object L$0;
    int label;
    final /* synthetic */ NestedDraggableNode this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.gesture.NestedDraggableNode$onDragStopped$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ NestedDraggable.Controller $controller;
        final /* synthetic */ CompletableDeferred $flingCompletable;
        /* synthetic */ long J$0;
        int label;
        final /* synthetic */ NestedDraggableNode this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.compose.gesture.NestedDraggableNode$onDragStopped$1$1$1, reason: invalid class name and collision with other inner class name */
        final class C00621 extends SuspendLambda implements Function2 {
            final /* synthetic */ NestedDraggable.Controller $controller;
            final /* synthetic */ CompletableDeferred $flingCompletable;
            /* synthetic */ long J$0;
            Object L$0;
            int label;
            final /* synthetic */ NestedDraggableNode this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.compose.gesture.NestedDraggableNode$onDragStopped$1$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C00631 extends SuspendLambda implements Function1 {
                final /* synthetic */ CompletableDeferred $flingCompletable;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00631(CompletableDeferred completableDeferred, Continuation continuation) {
                    super(1, continuation);
                    this.$flingCompletable = completableDeferred;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Continuation continuation) {
                    return new C00631(this.$flingCompletable, continuation);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ((C00631) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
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
            public C00621(NestedDraggableNode nestedDraggableNode, NestedDraggable.Controller controller, CompletableDeferred completableDeferred, Continuation continuation) {
                super(2, continuation);
                this.this$0 = nestedDraggableNode;
                this.$controller = controller;
                this.$flingCompletable = completableDeferred;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C00621 c00621 = new C00621(this.this$0, this.$controller, this.$flingCompletable, continuation);
                c00621.J$0 = ((Velocity) obj).packedValue;
                return c00621;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00621) create(Velocity.m4600boximpl(((Velocity) obj).packedValue), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                    NestedDraggable.Controller controller = this.$controller;
                    float fM4946toFloatTH1AsA0$1 = nestedDraggableNode2.m4946toFloatTH1AsA0$1(j);
                    C00631 c00631 = new C00631(this.$flingCompletable, null);
                    this.L$0 = nestedDraggableNode2;
                    this.J$0 = j;
                    this.label = 1;
                    Object objOnDragStopped = controller.onDragStopped(fM4946toFloatTH1AsA0$1, c00631, this);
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(NestedDraggableNode nestedDraggableNode, NestedDraggable.Controller controller, CompletableDeferred completableDeferred, Continuation continuation) {
            super(2, continuation);
            this.this$0 = nestedDraggableNode;
            this.$controller = controller;
            this.$flingCompletable = completableDeferred;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$controller, this.$flingCompletable, continuation);
            anonymousClass1.J$0 = ((Velocity) obj).packedValue;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create(Velocity.m4600boximpl(((Velocity) obj).packedValue), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            long j = this.J$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            NestedDraggableNode nestedDraggableNode = this.this$0;
            C00621 c00621 = new C00621(nestedDraggableNode, this.$controller, this.$flingCompletable, null);
            this.J$0 = j;
            this.label = 1;
            Object objM4940access$flingWithNestedScrollTK7Wm2c = NestedDraggableNode.m4940access$flingWithNestedScrollTK7Wm2c(nestedDraggableNode, j, c00621, this);
            return objM4940access$flingWithNestedScrollTK7Wm2c == coroutine_suspended ? coroutine_suspended : objM4940access$flingWithNestedScrollTK7Wm2c;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedDraggableNode$onDragStopped$1(NestedDraggableNode nestedDraggableNode, long j, NestedDraggable.Controller controller, Continuation continuation) {
        super(2, continuation);
        this.this$0 = nestedDraggableNode;
        this.$velocity = j;
        this.$controller = controller;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NestedDraggableNode$onDragStopped$1(this.this$0, this.$velocity, this.$controller, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NestedDraggableNode$onDragStopped$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CompletableDeferred completableDeferred;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CompletableDeferred CompletableDeferred = CompletableDeferredKt.CompletableDeferred((Job) null);
            try {
                NestedDraggableNode nestedDraggableNode = this.this$0;
                long j = this.$velocity;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(nestedDraggableNode, this.$controller, CompletableDeferred, null);
                this.L$0 = CompletableDeferred;
                this.label = 1;
                obj = nestedDraggableNode.m4943flingWithOverscrollxgHb9do(nestedDraggableNode.overscrollEffect, j, anonymousClass1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                completableDeferred = CompletableDeferred;
            } catch (Throwable th) {
                th = th;
                completableDeferred = CompletableDeferred;
                ((CompletableDeferredImpl) completableDeferred).makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(Unit.INSTANCE);
                throw th;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            completableDeferred = (CompletableDeferred) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th2) {
                th = th2;
                ((CompletableDeferredImpl) completableDeferred).makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(Unit.INSTANCE);
                throw th;
            }
        }
        ((Velocity) obj).getClass();
        Unit unit = Unit.INSTANCE;
        ((CompletableDeferredImpl) completableDeferred).makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(unit);
        return unit;
    }
}
