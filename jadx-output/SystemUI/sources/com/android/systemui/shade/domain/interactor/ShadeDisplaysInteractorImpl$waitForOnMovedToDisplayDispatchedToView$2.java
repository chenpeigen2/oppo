package com.android.systemui.shade.domain.interactor;

import com.android.systemui.log.core.LogLevel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ShadeDisplaysInteractorImpl$waitForOnMovedToDisplayDispatchedToView$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $newDisplayId;
    int label;
    final /* synthetic */ ShadeDisplaysInteractorImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractorImpl$waitForOnMovedToDisplayDispatchedToView$2$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $newDisplayId;
        int label;
        final /* synthetic */ ShadeDisplaysInteractorImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ShadeDisplaysInteractorImpl shadeDisplaysInteractorImpl, int i, Continuation continuation) {
            super(2, continuation);
            this.this$0 = shadeDisplaysInteractorImpl;
            this.$newDisplayId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.$newDisplayId, continuation);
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
                ShadeDisplaysWaitInteractor shadeDisplaysWaitInteractor = (ShadeDisplaysWaitInteractor) this.this$0.waitInteractorLazy.get();
                int i2 = this.$newDisplayId;
                this.label = 1;
                if (shadeDisplaysWaitInteractor.waitForOnMovedToDisplayDispatchedToView(i2, "ShadeDisplaysInteractor", this) == coroutine_suspended) {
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
    public ShadeDisplaysInteractorImpl$waitForOnMovedToDisplayDispatchedToView$2(ShadeDisplaysInteractorImpl shadeDisplaysInteractorImpl, int i, Continuation continuation) {
        super(2, continuation);
        this.this$0 = shadeDisplaysInteractorImpl;
        this.$newDisplayId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ShadeDisplaysInteractorImpl$waitForOnMovedToDisplayDispatchedToView$2(this.this$0, this.$newDisplayId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShadeDisplaysInteractorImpl$waitForOnMovedToDisplayDispatchedToView$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long jM6668getWAIT_TIMEOUTUwyO8pc = ShadeDisplaysInteractorImpl.Companion.m6668getWAIT_TIMEOUTUwyO8pc();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$newDisplayId, null);
            this.label = 1;
            obj = TimeoutKt.m11128withTimeoutOrNullKLykuaI(jM6668getWAIT_TIMEOUTUwyO8pc, anonymousClass1, this);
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
        if (((Unit) obj) == null) {
            this.this$0.logBuffer.log("ShadeDisplaysInteractor", LogLevel.ERROR, "Timed out while waiting for onMovedToDisplay to be dispatched to the shade root view", (Throwable) null);
        }
        return Unit.INSTANCE;
    }
}
