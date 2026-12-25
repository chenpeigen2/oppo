package com.android.systemui.communal.ui.compose.extensions;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class PointerInputScopeExtKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt$consumeAllGestures$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ PointerInputScope $this_consumeAllGestures;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt$consumeAllGestures$2$1, reason: invalid class name */
        final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((AwaitPointerEventScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                AwaitPointerEventScope awaitPointerEventScope = (AwaitPointerEventScope) this.L$0;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    PointerEventPass pointerEventPass = PointerEventPass.Initial;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(awaitPointerEventScope);
                    this.label = 1;
                    obj = awaitPointerEventScope.awaitPointerEvent(pointerEventPass, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Iterator<T> it = ((PointerEvent) obj).getChanges().iterator();
                while (it.hasNext()) {
                    ((PointerInputChange) it.next()).consume();
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(PointerInputScope pointerInputScope, Continuation continuation) {
            super(2, continuation);
            this.$this_consumeAllGestures = pointerInputScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$this_consumeAllGestures, continuation);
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
                PointerInputScope pointerInputScope = this.$this_consumeAllGestures;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, null);
                this.label = 1;
                if (ForEachGestureKt.awaitEachGesture(pointerInputScope, anonymousClass1, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt$consumeHorizontalDragGestures$1, reason: invalid class name */
    public final class AnonymousClass1 implements PointerInputEventHandler {
        public /* synthetic */ Rect $swipeableRegion;

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            Rect rect = this.$swipeableRegion;
            PointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda0 pointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda0 = new PointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda0();
            pointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda0.f$0 = ref$BooleanRef;
            pointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda0.f$1 = rect;
            VarHandle.storeStoreFence();
            PointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda1 pointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda1 = new PointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda1(0);
            pointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda1.f$0 = ref$BooleanRef;
            VarHandle.storeStoreFence();
            PointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda1 pointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda12 = new PointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda1(1);
            pointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda12.f$0 = ref$BooleanRef;
            VarHandle.storeStoreFence();
            PointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda3 pointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda3 = new PointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda3();
            pointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda3.f$0 = ref$BooleanRef;
            pointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda3.f$1 = pointerInputScope;
            VarHandle.storeStoreFence();
            Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures(pointerInputScope, pointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda0, pointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda1, pointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda12, pointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda3, continuation);
            return objDetectHorizontalDragGestures == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures : Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt$detectLongPressGesture$2, reason: invalid class name and case insensitive filesystem */
    final class C12832 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $onLongPress;
        final /* synthetic */ PointerEventPass $pass;
        final /* synthetic */ PointerInputScope $this_detectLongPressGesture;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt$detectLongPressGesture$2$1, reason: invalid class name */
        final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2 {
            final /* synthetic */ Function1 $onLongPress;
            final /* synthetic */ PointerEventPass $pass;
            long J$0;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt$detectLongPressGesture$2$1$1, reason: invalid class name and collision with other inner class name */
            final class C01621 extends RestrictedSuspendLambda implements Function2 {
                final /* synthetic */ PointerEventPass $pass;
                private /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C01621(PointerEventPass pointerEventPass, Continuation continuation) {
                    super(2, continuation);
                    this.$pass = pointerEventPass;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    C01621 c01621 = new C01621(this.$pass, continuation);
                    c01621.L$0 = obj;
                    return c01621;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C01621) create((AwaitPointerEventScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    AwaitPointerEventScope awaitPointerEventScope = (AwaitPointerEventScope) this.L$0;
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
                    PointerEventPass pointerEventPass = this.$pass;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(awaitPointerEventScope);
                    this.label = 1;
                    Object objWaitForUpOrCancellation = TapGestureDetectorKt.waitForUpOrCancellation(awaitPointerEventScope, pointerEventPass, this);
                    return objWaitForUpOrCancellation == coroutine_suspended ? coroutine_suspended : objWaitForUpOrCancellation;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PointerEventPass pointerEventPass, Function1 function1, Continuation continuation) {
                super(2, continuation);
                this.$pass = pointerEventPass;
                this.$onLongPress = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$pass, this.$onLongPress, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((AwaitPointerEventScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Can't wrap try/catch for region: R(7:0|2|(1:(3:(1:(1:7)(2:8|9))(3:10|32|11)|28|29)(1:15))(3:16|(0)|27)|19|30|20|(1:(0))) */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x0066, code lost:
            
                if (r0.withTimeout(r6, r2, r9) == r1) goto L27;
             */
            /* JADX WARN: Code restructure failed: missing block: B:23:0x0069, code lost:
            
                r2 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:24:0x006a, code lost:
            
                r5 = r10;
                r10 = r2;
                r2 = r6;
             */
            /* JADX WARN: Code restructure failed: missing block: B:26:0x0096, code lost:
            
                if (com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt.access$consumeUntilUp(r0, r6, r9) == r1) goto L27;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                /*
                    r9 = this;
                    java.lang.Object r0 = r9.L$0
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r0 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r0
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r9.label
                    r3 = 0
                    r4 = 3
                    r5 = 2
                    r6 = 1
                    if (r2 == 0) goto L39
                    if (r2 == r6) goto L35
                    if (r2 == r5) goto L29
                    if (r2 != r4) goto L23
                    java.lang.Object r0 = r9.L$2
                    androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException r0 = (androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException) r0
                    java.lang.Object r9 = r9.L$1
                    androidx.compose.ui.input.pointer.PointerInputChange r9 = (androidx.compose.ui.input.pointer.PointerInputChange) r9
                    kotlin.ResultKt.throwOnFailure(r10)
                    goto L99
                L23:
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
                    return r3
                L29:
                    long r2 = r9.J$0
                    java.lang.Object r5 = r9.L$1
                    androidx.compose.ui.input.pointer.PointerInputChange r5 = (androidx.compose.ui.input.pointer.PointerInputChange) r5
                    kotlin.ResultKt.throwOnFailure(r10)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L33
                    goto L99
                L33:
                    r10 = move-exception
                    goto L6d
                L35:
                    kotlin.ResultKt.throwOnFailure(r10)
                    goto L49
                L39:
                    kotlin.ResultKt.throwOnFailure(r10)
                    androidx.compose.ui.input.pointer.PointerEventPass r10 = r9.$pass
                    r9.L$0 = r0
                    r9.label = r6
                    java.lang.Object r10 = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown$default(r0, r10, r9, r6)
                    if (r10 != r1) goto L49
                    goto L98
                L49:
                    androidx.compose.ui.input.pointer.PointerInputChange r10 = (androidx.compose.ui.input.pointer.PointerInputChange) r10
                    androidx.compose.ui.platform.ViewConfiguration r2 = r0.getViewConfiguration()
                    long r6 = r2.getLongPressTimeoutMillis()
                    com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt$detectLongPressGesture$2$1$1 r2 = new com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt$detectLongPressGesture$2$1$1     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L69
                    androidx.compose.ui.input.pointer.PointerEventPass r8 = r9.$pass     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L69
                    r2.<init>(r8, r3)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L69
                    r9.L$0 = r0     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L69
                    r9.L$1 = r10     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L69
                    r9.J$0 = r6     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L69
                    r9.label = r5     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L69
                    java.lang.Object r9 = r0.withTimeout(r6, r2, r9)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L69
                    if (r9 != r1) goto L99
                    goto L98
                L69:
                    r2 = move-exception
                    r5 = r10
                    r10 = r2
                    r2 = r6
                L6d:
                    kotlin.jvm.functions.Function1 r6 = r9.$onLongPress
                    long r7 = r5.m3776getPositionF1C5BW0()
                    androidx.compose.ui.geometry.Offset r7 = androidx.compose.ui.geometry.Offset.m2828boximpl(r7)
                    r6.invoke(r7)
                    androidx.compose.ui.input.pointer.PointerEventPass r6 = r9.$pass
                    java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                    r9.L$0 = r7
                    java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                    r9.L$1 = r5
                    java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                    r9.L$2 = r10
                    r9.J$0 = r2
                    r9.label = r4
                    java.lang.Object r9 = com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt.access$consumeUntilUp(r0, r6, r9)
                    if (r9 != r1) goto L99
                L98:
                    return r1
                L99:
                    kotlin.Unit r9 = kotlin.Unit.INSTANCE
                    return r9
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt.C12832.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12832(PointerInputScope pointerInputScope, PointerEventPass pointerEventPass, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$this_detectLongPressGesture = pointerInputScope;
            this.$pass = pointerEventPass;
            this.$onLongPress = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C12832(this.$this_detectLongPressGesture, this.$pass, this.$onLongPress, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12832) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PointerInputScope pointerInputScope = this.$this_detectLongPressGesture;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$pass, this.$onLongPress, null);
                this.label = 1;
                if (ForEachGestureKt.awaitEachGesture(pointerInputScope, anonymousClass1, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt$observeTaps$2, reason: invalid class name and case insensitive filesystem */
    final class C12842 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $onTap;
        final /* synthetic */ PointerEventPass $pass;
        final /* synthetic */ boolean $shouldConsume;
        final /* synthetic */ PointerInputScope $this_observeTaps;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt$observeTaps$2$1, reason: invalid class name */
        final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2 {
            final /* synthetic */ Function1 $onTap;
            final /* synthetic */ PointerEventPass $pass;
            final /* synthetic */ boolean $shouldConsume;
            long J$0;
            private /* synthetic */ Object L$0;
            Object L$1;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PointerEventPass pointerEventPass, boolean z, Function1 function1, Continuation continuation) {
                super(2, continuation);
                this.$pass = pointerEventPass;
                this.$shouldConsume = z;
                this.$onTap = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$pass, this.$shouldConsume, this.$onTap, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((AwaitPointerEventScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code restructure failed: missing block: B:17:0x0061, code lost:
            
                if (r9 == r1) goto L18;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                /*
                    r8 = this;
                    java.lang.Object r0 = r8.L$0
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r0 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r0
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r8.label
                    r3 = 0
                    r4 = 2
                    r5 = 1
                    if (r2 == 0) goto L25
                    if (r2 == r5) goto L21
                    if (r2 != r4) goto L1b
                    java.lang.Object r0 = r8.L$1
                    androidx.compose.ui.input.pointer.PointerInputChange r0 = (androidx.compose.ui.input.pointer.PointerInputChange) r0
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L64
                L1b:
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
                    return r3
                L21:
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L35
                L25:
                    kotlin.ResultKt.throwOnFailure(r9)
                    androidx.compose.ui.input.pointer.PointerEventPass r9 = r8.$pass
                    r8.L$0 = r0
                    r8.label = r5
                    java.lang.Object r9 = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown$default(r0, r9, r8, r5)
                    if (r9 != r1) goto L35
                    goto L63
                L35:
                    androidx.compose.ui.input.pointer.PointerInputChange r9 = (androidx.compose.ui.input.pointer.PointerInputChange) r9
                    boolean r2 = r8.$shouldConsume
                    if (r2 == 0) goto L3e
                    r9.consume()
                L3e:
                    androidx.compose.ui.platform.ViewConfiguration r2 = r0.getViewConfiguration()
                    long r5 = r2.getLongPressTimeoutMillis()
                    com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt$observeTaps$2$1$up$1 r2 = new com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt$observeTaps$2$1$up$1
                    androidx.compose.ui.input.pointer.PointerEventPass r7 = r8.$pass
                    r2.<init>(r7, r3)
                    java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                    r8.L$0 = r3
                    java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                    r8.L$1 = r9
                    r8.J$0 = r5
                    r8.label = r4
                    java.lang.Object r9 = r0.withTimeoutOrNull(r5, r2, r8)
                    if (r9 != r1) goto L64
                L63:
                    return r1
                L64:
                    androidx.compose.ui.input.pointer.PointerInputChange r9 = (androidx.compose.ui.input.pointer.PointerInputChange) r9
                    if (r9 == 0) goto L75
                    kotlin.jvm.functions.Function1 r8 = r8.$onTap
                    long r0 = r9.m3776getPositionF1C5BW0()
                    androidx.compose.ui.geometry.Offset r9 = androidx.compose.ui.geometry.Offset.m2828boximpl(r0)
                    r8.invoke(r9)
                L75:
                    kotlin.Unit r8 = kotlin.Unit.INSTANCE
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt.C12842.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12842(PointerInputScope pointerInputScope, PointerEventPass pointerEventPass, boolean z, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$onTap = function1;
            this.$this_observeTaps = pointerInputScope;
            this.$pass = pointerEventPass;
            this.$shouldConsume = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C12842(this.$this_observeTaps, this.$pass, this.$shouldConsume, this.$onTap, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12842) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function1 function1 = this.$onTap;
                if (function1 == null) {
                    return Unit.INSTANCE;
                }
                PointerInputScope pointerInputScope = this.$this_observeTaps;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$pass, this.$shouldConsume, function1, null);
                this.label = 1;
                if (ForEachGestureKt.awaitEachGesture(pointerInputScope, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX WARN: Removed duplicated region for block: B:17:0x004a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005c A[LOOP:0: B:19:0x005a->B:20:0x005c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0048 -> B:18:0x004b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$consumeUntilUp(androidx.compose.ui.input.pointer.AwaitPointerEventScope r9, androidx.compose.ui.input.pointer.PointerEventPass r10, kotlin.coroutines.jvm.internal.BaseContinuationImpl r11) {
        /*
            boolean r0 = r11 instanceof com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt$consumeUntilUp$1
            if (r0 == 0) goto L13
            r0 = r11
            com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt$consumeUntilUp$1 r0 = (com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt$consumeUntilUp$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt$consumeUntilUp$1 r0 = new com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt$consumeUntilUp$1
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L34
            java.lang.Object r9 = r0.L$1
            androidx.compose.ui.input.pointer.PointerEventPass r9 = (androidx.compose.ui.input.pointer.PointerEventPass) r9
            java.lang.Object r10 = r0.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r10 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r10
            kotlin.ResultKt.throwOnFailure(r11)
            r8 = r10
            r10 = r9
            r9 = r8
            goto L4b
        L34:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
            r9 = 0
            return r9
        L3b:
            kotlin.ResultKt.throwOnFailure(r11)
        L3e:
            r0.L$0 = r9
            r0.L$1 = r10
            r0.label = r3
            java.lang.Object r11 = r9.awaitPointerEvent(r10, r0)
            if (r11 != r1) goto L4b
            return r1
        L4b:
            androidx.compose.ui.input.pointer.PointerEvent r11 = (androidx.compose.ui.input.pointer.PointerEvent) r11
            java.util.List r2 = r11.getChanges()
            r4 = r2
            java.util.Collection r4 = (java.util.Collection) r4
            int r4 = r4.size()
            r5 = 0
            r6 = r5
        L5a:
            if (r6 >= r4) goto L68
            java.lang.Object r7 = r2.get(r6)
            androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.ui.input.pointer.PointerInputChange) r7
            r7.consume()
            int r6 = r6 + 1
            goto L5a
        L68:
            java.util.List r11 = r11.getChanges()
            r2 = r11
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
        L73:
            if (r5 >= r2) goto L85
            java.lang.Object r4 = r11.get(r5)
            androidx.compose.ui.input.pointer.PointerInputChange r4 = (androidx.compose.ui.input.pointer.PointerInputChange) r4
            boolean r4 = r4.getPressed()
            if (r4 == 0) goto L82
            goto L3e
        L82:
            int r5 = r5 + 1
            goto L73
        L85:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt.access$consumeUntilUp(androidx.compose.ui.input.pointer.AwaitPointerEventScope, androidx.compose.ui.input.pointer.PointerEventPass, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.Object");
    }

    public static final Object consumeAllGestures(PointerInputScope pointerInputScope, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(pointerInputScope, null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public static final Modifier consumeHorizontalDragGestures(Modifier modifier, Rect rect) {
        Modifier.Companion companion = Modifier.Companion;
        Unit unit = Unit.INSTANCE;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$swipeableRegion = rect;
        VarHandle.storeStoreFence();
        return modifier.then(SuspendingPointerInputFilterKt.pointerInput(companion, unit, anonymousClass1));
    }

    public static final Object detectLongPressGesture(PointerInputScope pointerInputScope, PointerEventPass pointerEventPass, Function1 function1, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new C12832(pointerInputScope, pointerEventPass, function1, null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public static final Object observeTaps(PointerInputScope pointerInputScope, PointerEventPass pointerEventPass, boolean z, Function1 function1, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new C12842(pointerInputScope, pointerEventPass, z, function1, null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public static /* synthetic */ Object observeTaps$default(PointerInputScope pointerInputScope, Function1 function1, Continuation continuation, int i) {
        PointerEventPass pointerEventPass = PointerEventPass.Final;
        if ((i & 1) != 0) {
            pointerEventPass = PointerEventPass.Initial;
        }
        return observeTaps(pointerInputScope, pointerEventPass, (i & 2) == 0, function1, continuation);
    }
}
