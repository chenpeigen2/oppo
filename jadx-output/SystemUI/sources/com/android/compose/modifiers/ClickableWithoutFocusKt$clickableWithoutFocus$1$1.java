package com.android.compose.modifiers;

import androidx.compose.foundation.gestures.PressGestureScope;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ClickableWithoutFocusKt$clickableWithoutFocus$1$1 implements PointerInputEventHandler {
    public /* synthetic */ MutableInteractionSource $internalInteractionSource;
    public /* synthetic */ Function0 $onClick;
    public /* synthetic */ CoroutineScope $scope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.modifiers.ClickableWithoutFocusKt$clickableWithoutFocus$1$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ MutableInteractionSource $internalInteractionSource;
        final /* synthetic */ CoroutineScope $scope;
        /* synthetic */ long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.compose.modifiers.ClickableWithoutFocusKt$clickableWithoutFocus$1$1$1$1, reason: invalid class name and collision with other inner class name */
        final class C00641 extends SuspendLambda implements Function2 {
            final /* synthetic */ MutableInteractionSource $internalInteractionSource;
            final /* synthetic */ PressInteraction.Press $press;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00641(MutableInteractionSource mutableInteractionSource, PressInteraction.Press press, Continuation continuation) {
                super(2, continuation);
                this.$internalInteractionSource = mutableInteractionSource;
                this.$press = press;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C00641(this.$internalInteractionSource, this.$press, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00641) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MutableInteractionSource mutableInteractionSource = this.$internalInteractionSource;
                    PressInteraction.Press press = this.$press;
                    this.label = 1;
                    if (((MutableInteractionSourceImpl) mutableInteractionSource).emit(press, this) == coroutine_suspended) {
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
        /* renamed from: com.android.compose.modifiers.ClickableWithoutFocusKt$clickableWithoutFocus$1$1$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ MutableInteractionSource $internalInteractionSource;
            final /* synthetic */ PressInteraction $release;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(MutableInteractionSource mutableInteractionSource, PressInteraction pressInteraction, Continuation continuation) {
                super(2, continuation);
                this.$internalInteractionSource = mutableInteractionSource;
                this.$release = pressInteraction;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.$internalInteractionSource, this.$release, continuation);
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
                    MutableInteractionSource mutableInteractionSource = this.$internalInteractionSource;
                    PressInteraction pressInteraction = this.$release;
                    this.label = 1;
                    if (((MutableInteractionSourceImpl) mutableInteractionSource).emit(pressInteraction, this) == coroutine_suspended) {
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
        public AnonymousClass1(CoroutineScope coroutineScope, MutableInteractionSource mutableInteractionSource, Continuation continuation) {
            super(3, continuation);
            this.$scope = coroutineScope;
            this.$internalInteractionSource = mutableInteractionSource;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            long j = ((Offset) obj2).packedValue;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$scope, this.$internalInteractionSource, (Continuation) obj3);
            anonymousClass1.L$0 = (PressGestureScope) obj;
            anonymousClass1.J$0 = j;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PressInteraction.Press press;
            PressGestureScope pressGestureScope = (PressGestureScope) this.L$0;
            long j = this.J$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PressInteraction.Press press2 = new PressInteraction.Press(j);
                BuildersKt.launch$default(this.$scope, null, null, new C00641(this.$internalInteractionSource, press2, null), 3);
                this.L$0 = SpillingKt.nullOutSpilledVariable(pressGestureScope);
                this.L$1 = press2;
                this.J$0 = j;
                this.label = 1;
                Object objTryAwaitRelease = pressGestureScope.tryAwaitRelease(this);
                if (objTryAwaitRelease == coroutine_suspended) {
                    return coroutine_suspended;
                }
                press = press2;
                obj = objTryAwaitRelease;
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                press = (PressInteraction.Press) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            BuildersKt.launch$default(this.$scope, null, null, new AnonymousClass2(this.$internalInteractionSource, ((Boolean) obj).booleanValue() ? new PressInteraction.Release(press) : new PressInteraction.Cancel(press), null), 3);
            return Unit.INSTANCE;
        }
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$scope, this.$internalInteractionSource, null);
        Function0 function0 = this.$onClick;
        ClickableWithoutFocusKt$$ExternalSyntheticLambda0 clickableWithoutFocusKt$$ExternalSyntheticLambda0 = new ClickableWithoutFocusKt$$ExternalSyntheticLambda0(1);
        clickableWithoutFocusKt$$ExternalSyntheticLambda0.f$0 = function0;
        VarHandle.storeStoreFence();
        Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, null, anonymousClass1, clickableWithoutFocusKt$$ExternalSyntheticLambda0, continuation, 3);
        return objDetectTapGestures$default == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
    }
}
