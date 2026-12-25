package androidx.compose.material3;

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
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SliderKt$sliderTapModifier$1 implements PointerInputEventHandler {
    public /* synthetic */ MutableInteractionSource $interactionSource;
    public /* synthetic */ SliderState $state;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.material3.SliderKt$sliderTapModifier$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ MutableInteractionSource $interactionSource;
        final /* synthetic */ SliderState $state;
        final /* synthetic */ PointerInputScope $this_pointerInput;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.compose.material3.SliderKt$sliderTapModifier$1$1$1, reason: invalid class name and collision with other inner class name */
        final class C00311 extends SuspendLambda implements Function3 {
            final /* synthetic */ MutableInteractionSource $interactionSource;
            final /* synthetic */ SliderState $state;
            /* synthetic */ long J$0;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00311(MutableInteractionSource mutableInteractionSource, SliderState sliderState, Continuation continuation) {
                super(3, continuation);
                this.$interactionSource = mutableInteractionSource;
                this.$state = sliderState;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                long j = ((Offset) obj2).packedValue;
                C00311 c00311 = new C00311(this.$interactionSource, this.$state, (Continuation) obj3);
                c00311.L$0 = (PressGestureScope) obj;
                c00311.J$0 = j;
                return c00311.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Throwable th;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                PressInteraction.Press press = null;
                try {
                } catch (Throwable th2) {
                    th = th2;
                }
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    PressGestureScope pressGestureScope = (PressGestureScope) this.L$0;
                    long j = this.J$0;
                    PressInteraction.Press press2 = new PressInteraction.Press(j);
                    try {
                        ((MutableInteractionSourceImpl) this.$interactionSource).tryEmit(press2);
                        this.$state.m1633onPressk4lQ0M$material3(j);
                        this.L$0 = press2;
                        this.label = 1;
                        obj = pressGestureScope.tryAwaitRelease(this);
                        if (obj != coroutine_suspended) {
                            press = press2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        press = press2;
                        if (press == null) {
                            throw th;
                        }
                        MutableInteractionSource mutableInteractionSource = this.$interactionSource;
                        PressInteraction.Cancel cancel = new PressInteraction.Cancel(press);
                        this.L$0 = th;
                        this.label = 3;
                        if (((MutableInteractionSourceImpl) mutableInteractionSource).emit(cancel, this) != coroutine_suspended) {
                            th = th;
                            throw th;
                        }
                        return coroutine_suspended;
                    }
                    return coroutine_suspended;
                }
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    if (i != 3) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    th = (Throwable) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    throw th;
                }
                press = (PressInteraction.Press) this.L$0;
                ResultKt.throwOnFailure(obj);
                ((MutableInteractionSourceImpl) this.$interactionSource).tryEmit(((Boolean) obj).booleanValue() ? new PressInteraction.Release(press) : new PressInteraction.Cancel(press));
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PointerInputScope pointerInputScope, MutableInteractionSource mutableInteractionSource, SliderState sliderState, Continuation continuation) {
            super(2, continuation);
            this.$this_pointerInput = pointerInputScope;
            this.$interactionSource = mutableInteractionSource;
            this.$state = sliderState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$this_pointerInput, this.$interactionSource, this.$state, continuation);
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
                PointerInputScope pointerInputScope = this.$this_pointerInput;
                C00311 c00311 = new C00311(this.$interactionSource, this.$state, null);
                SliderState sliderState = this.$state;
                SliderKt$$ExternalSyntheticLambda35 sliderKt$$ExternalSyntheticLambda35 = new SliderKt$$ExternalSyntheticLambda35(3);
                sliderKt$$ExternalSyntheticLambda35.f$0 = sliderState;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, null, c00311, sliderKt$$ExternalSyntheticLambda35, this, 3) == coroutine_suspended) {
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

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass1(pointerInputScope, this.$interactionSource, this.$state, null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }
}
