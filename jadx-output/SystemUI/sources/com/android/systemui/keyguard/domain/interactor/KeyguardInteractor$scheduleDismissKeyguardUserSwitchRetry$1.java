package com.android.systemui.keyguard.domain.interactor;

import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.oplusos.keyguard.utils.KgdLogUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class KeyguardInteractor$scheduleDismissKeyguardUserSwitchRetry$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ KeyguardInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardInteractor$scheduleDismissKeyguardUserSwitchRetry$1(KeyguardInteractor keyguardInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = keyguardInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        KeyguardInteractor$scheduleDismissKeyguardUserSwitchRetry$1 keyguardInteractor$scheduleDismissKeyguardUserSwitchRetry$1 = new KeyguardInteractor$scheduleDismissKeyguardUserSwitchRetry$1(this.this$0, continuation);
        keyguardInteractor$scheduleDismissKeyguardUserSwitchRetry$1.L$0 = obj;
        return keyguardInteractor$scheduleDismissKeyguardUserSwitchRetry$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((KeyguardInteractor$scheduleDismissKeyguardUserSwitchRetry$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = coroutineScope;
                this.label = 1;
                if (DelayKt.delay(100L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            if (!((KeyguardUpdateMonitor) this.this$0.keyguardUpdateMonitor.get()).mKeyguardShowing && this.this$0.keyguardTransitionRepository.getCurrentTransitionInfo().getFrom() == KeyguardState.PRIMARY_BOUNCER && this.this$0.keyguardTransitionRepository.getCurrentTransitionInfo().getTo() == KeyguardState.LOCKSCREEN) {
                KgdLogUtil.i("KeyguardInteractor", "dismissKeyguard user-switch retry: unlocked, still PB->LS");
                this.this$0.handleDismissKeyguardWhenUserSwitching(false);
            }
            Job job = (Job) coroutineScope.getCoroutineContext().get(Job.Key);
            if (job != null) {
                KeyguardInteractor keyguardInteractor = this.this$0;
                synchronized (keyguardInteractor) {
                    if (keyguardInteractor.dismissKeyguardUserSwitchRetryJob == job) {
                        keyguardInteractor.dismissKeyguardUserSwitchRetryJob = null;
                    }
                }
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            Job job2 = (Job) coroutineScope.getCoroutineContext().get(Job.Key);
            if (job2 != null) {
                KeyguardInteractor keyguardInteractor2 = this.this$0;
                synchronized (keyguardInteractor2) {
                    if (keyguardInteractor2.dismissKeyguardUserSwitchRetryJob == job2) {
                        keyguardInteractor2.dismissKeyguardUserSwitchRetryJob = null;
                    }
                }
            }
            throw th;
        }
    }
}
