package com.android.systemui.shade.domain.interactor;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.shade.ShadeTraceLogger;
import com.android.systemui.shade.data.repository.ShadeDisplaysRepositoryImpl;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ShadeDisplaysInteractorImpl$moveShadeWindowTo$6 extends SuspendLambda implements Function2 {
    final /* synthetic */ Ref$IntRef $currentId;
    final /* synthetic */ int $destinationId;
    int label;
    final /* synthetic */ ShadeDisplaysInteractorImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractorImpl$moveShadeWindowTo$6$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function1 {
        final /* synthetic */ Ref$IntRef $currentId;
        final /* synthetic */ int $destinationId;
        int label;
        final /* synthetic */ ShadeDisplaysInteractorImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ShadeDisplaysInteractorImpl shadeDisplaysInteractorImpl, int i, Ref$IntRef ref$IntRef, Continuation continuation) {
            super(1, continuation);
            this.this$0 = shadeDisplaysInteractorImpl;
            this.$destinationId = i;
            this.$currentId = ref$IntRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.$destinationId, this.$currentId, continuation);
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
                ShadeDisplaysInteractorImpl shadeDisplaysInteractorImpl = this.this$0;
                int i2 = this.$destinationId;
                ShadeDisplaysInteractorImpl$$ExternalSyntheticLambda4 shadeDisplaysInteractorImpl$$ExternalSyntheticLambda4 = new ShadeDisplaysInteractorImpl$$ExternalSyntheticLambda4(1);
                shadeDisplaysInteractorImpl$$ExternalSyntheticLambda4.f$0 = shadeDisplaysInteractorImpl;
                shadeDisplaysInteractorImpl$$ExternalSyntheticLambda4.f$1 = i2;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (ShadeDisplaysInteractorImpl.access$collapseAndExpandShadeIfNeeded(shadeDisplaysInteractorImpl, i2, shadeDisplaysInteractorImpl$$ExternalSyntheticLambda4, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            ShadeDisplaysInteractorImpl.access$checkContextDisplayMatchesExpected(this.this$0, this.$destinationId);
            ((ShadeDisplaysRepositoryImpl) this.this$0.shadePositionRepository).onDisplayChangedSucceeded(this.$destinationId);
            LogBuffer logBuffer = this.this$0.logBuffer;
            LogLevel logLevel = LogLevel.DEBUG;
            Ref$IntRef ref$IntRef = this.$currentId;
            int i3 = this.$destinationId;
            ShadeDisplaysInteractorImpl$$ExternalSyntheticLambda0 shadeDisplaysInteractorImpl$$ExternalSyntheticLambda0 = new ShadeDisplaysInteractorImpl$$ExternalSyntheticLambda0(4);
            LogBuffer.Companion.getClass();
            if (!LogBuffer.isLogBufferDisabled) {
                LogMessage logMessageObtain = logBuffer.obtain("ShadeDisplaysInteractor", logLevel, shadeDisplaysInteractorImpl$$ExternalSyntheticLambda0, null);
                logMessageObtain.setInt1(ref$IntRef.element);
                logMessageObtain.setInt2(i3);
                logBuffer.commit(logMessageObtain);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShadeDisplaysInteractorImpl$moveShadeWindowTo$6(ShadeDisplaysInteractorImpl shadeDisplaysInteractorImpl, int i, Ref$IntRef ref$IntRef, Continuation continuation) {
        super(2, continuation);
        this.this$0 = shadeDisplaysInteractorImpl;
        this.$destinationId = i;
        this.$currentId = ref$IntRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ShadeDisplaysInteractorImpl$moveShadeWindowTo$6(this.this$0, this.$destinationId, this.$currentId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShadeDisplaysInteractorImpl$moveShadeWindowTo$6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ShadeTraceLogger shadeTraceLogger = ShadeTraceLogger.INSTANCE;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$destinationId, this.$currentId, null);
            this.label = 1;
            if (shadeTraceLogger.traceReparenting(anonymousClass1, this) == coroutine_suspended) {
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
