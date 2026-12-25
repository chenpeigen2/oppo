package com.android.systemui.keyguard.domain.interactor;

import android.util.Log;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.LockAfterDelayTimerState;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class KeyguardWakeDirectlyToGoneInteractor$listenForWakeToClearCanIgnoreAuth$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ KeyguardWakeDirectlyToGoneInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardWakeDirectlyToGoneInteractor$listenForWakeToClearCanIgnoreAuth$1$3, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass3 implements FlowCollector {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ KeyguardWakeDirectlyToGoneInteractor this$0;

        public /* synthetic */ AnonymousClass3(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            switch (this.$r8$classId) {
                case 0:
                    ((Boolean) obj).booleanValue();
                    Log.d(KeyguardWakeDirectlyToGoneInteractor.TAG, "can not ignore auth and return to gone - because of waking");
                    this.this$0.repository.setCanIgnoreAuthAndReturnToGone(false);
                    break;
                default:
                    LockAfterDelayTimerState lockAfterDelayTimerState = (LockAfterDelayTimerState) obj;
                    KeyguardWakeDirectlyToGoneInteractor keyguardWakeDirectlyToGoneInteractor = this.this$0;
                    if (lockAfterDelayTimerState == LockAfterDelayTimerState.RUNNING) {
                        Log.d(KeyguardWakeDirectlyToGoneInteractor.TAG, "can ignore auth and return to gone - lock timeout timer not elapsed");
                        keyguardWakeDirectlyToGoneInteractor.repository.setCanIgnoreAuthAndReturnToGone(true);
                    } else if (lockAfterDelayTimerState == LockAfterDelayTimerState.ELAPSED) {
                        Log.d(KeyguardWakeDirectlyToGoneInteractor.TAG, "can not ignore auth and return to gone - lock timeout timer elapsed");
                        keyguardWakeDirectlyToGoneInteractor.repository.setCanIgnoreAuthAndReturnToGone(false);
                    }
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardWakeDirectlyToGoneInteractor$listenForWakeToClearCanIgnoreAuth$1(KeyguardWakeDirectlyToGoneInteractor keyguardWakeDirectlyToGoneInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = keyguardWakeDirectlyToGoneInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new KeyguardWakeDirectlyToGoneInteractor$listenForWakeToClearCanIgnoreAuth$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((KeyguardWakeDirectlyToGoneInteractor$listenForWakeToClearCanIgnoreAuth$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        final int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            KeyguardTransitionInteractor keyguardTransitionInteractor = this.this$0.transitionInteractor;
            final int i3 = 0;
            Function1 function1 = new Function1() { // from class: com.android.systemui.keyguard.domain.interactor.KeyguardWakeDirectlyToGoneInteractor$listenForWakeToClearCanIgnoreAuth$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    boolean zDeviceIsAsleepInState;
                    KeyguardState keyguardState = (KeyguardState) obj2;
                    switch (i3) {
                        case 0:
                            zDeviceIsAsleepInState = KeyguardState.Companion.deviceIsAsleepInState(keyguardState, null);
                            break;
                        default:
                            zDeviceIsAsleepInState = KeyguardState.Companion.deviceIsAwakeInState(keyguardState, null);
                            break;
                    }
                    return Boolean.valueOf(zDeviceIsAsleepInState);
                }
            };
            VarHandle.storeStoreFence();
            Function1 function12 = new Function1() { // from class: com.android.systemui.keyguard.domain.interactor.KeyguardWakeDirectlyToGoneInteractor$listenForWakeToClearCanIgnoreAuth$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    boolean zDeviceIsAsleepInState;
                    KeyguardState keyguardState = (KeyguardState) obj2;
                    switch (i2) {
                        case 0:
                            zDeviceIsAsleepInState = KeyguardState.Companion.deviceIsAsleepInState(keyguardState, null);
                            break;
                        default:
                            zDeviceIsAsleepInState = KeyguardState.Companion.deviceIsAwakeInState(keyguardState, null);
                            break;
                    }
                    return Boolean.valueOf(zDeviceIsAsleepInState);
                }
            };
            VarHandle.storeStoreFence();
            Flow flowIsInTransitionWhere = keyguardTransitionInteractor.isInTransitionWhere(function1, function12);
            KeyguardWakeDirectlyToGoneInteractor keyguardWakeDirectlyToGoneInteractor = this.this$0;
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(i3);
            anonymousClass3.this$0 = keyguardWakeDirectlyToGoneInteractor;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (flowIsInTransitionWhere.collect(anonymousClass3, this) == coroutine_suspended) {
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
