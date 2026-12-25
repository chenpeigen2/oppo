package com.android.systemui.dreams.suppression;

import com.android.systemui.dreams.suppression.shared.model.DreamSuppression;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class DreamSuppressionStartable$startInVehicleDetection$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DreamSuppressionStartable this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.dreams.suppression.DreamSuppressionStartable$startInVehicleDetection$1$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((DreamSuppression) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DreamSuppression dreamSuppression = (DreamSuppression) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(!dreamSuppression.isSuppressed());
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.dreams.suppression.DreamSuppressionStartable$startInVehicleDetection$1$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ DreamSuppressionStartable this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(DreamSuppressionStartable dreamSuppressionStartable, Continuation continuation) {
            super(2, continuation);
            this.this$0 = dreamSuppressionStartable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((DreamSuppression) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DreamSuppression dreamSuppression = (DreamSuppression) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Logger logger = this.this$0.logger;
            DreamSuppressionStartable$startInVehicleDetection$1$3$$ExternalSyntheticLambda0 dreamSuppressionStartable$startInVehicleDetection$1$3$$ExternalSyntheticLambda0 = new DreamSuppressionStartable$startInVehicleDetection$1$3$$ExternalSyntheticLambda0();
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, dreamSuppressionStartable$startInVehicleDetection$1$3$$ExternalSyntheticLambda0, null);
            logMessageObtain.setBool1(dreamSuppression.isSuppressed());
            logMessageObtain.setStr1(dreamSuppression.getToken());
            logger.getBuffer().commit(logMessageObtain);
            boolean zIsSuppressed = dreamSuppression.isSuppressed();
            DreamSuppressionStartable dreamSuppressionStartable = this.this$0;
            if (zIsSuppressed) {
                dreamSuppressionStartable.powerManager.suppressAmbientDisplay(dreamSuppression.getToken(), 1);
            } else {
                dreamSuppressionStartable.powerManager.suppressAmbientDisplay(DreamSuppression.InVehicle.INSTANCE.getToken(), false);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DreamSuppressionStartable$startInVehicleDetection$1(DreamSuppressionStartable dreamSuppressionStartable, Continuation continuation) {
        super(2, continuation);
        this.this$0 = dreamSuppressionStartable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DreamSuppressionStartable$startInVehicleDetection$1 dreamSuppressionStartable$startInVehicleDetection$1 = new DreamSuppressionStartable$startInVehicleDetection$1(this.this$0, continuation);
        dreamSuppressionStartable$startInVehicleDetection$1.L$0 = obj;
        return dreamSuppressionStartable$startInVehicleDetection$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DreamSuppressionStartable$startInVehicleDetection$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        Flow inVehicle = this.this$0.activityRecognitionRepository.getInVehicle();
        DreamSuppressionStartable$startInVehicleDetection$1$invokeSuspend$$inlined$map$1 dreamSuppressionStartable$startInVehicleDetection$1$invokeSuspend$$inlined$map$1 = new DreamSuppressionStartable$startInVehicleDetection$1$invokeSuspend$$inlined$map$1();
        dreamSuppressionStartable$startInVehicleDetection$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = inVehicle;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.onEach(FlowKt.dropWhile(FlowKt.distinctUntilChanged(dreamSuppressionStartable$startInVehicleDetection$1$invokeSuspend$$inlined$map$1), new AnonymousClass2(2, null)), new AnonymousClass3(this.this$0, null)), coroutineScope);
        return Unit.INSTANCE;
    }
}
