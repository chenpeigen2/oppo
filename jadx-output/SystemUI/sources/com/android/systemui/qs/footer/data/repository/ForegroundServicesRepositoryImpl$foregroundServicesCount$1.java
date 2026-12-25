package com.android.systemui.qs.footer.data.repository;

import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.qs.FgsManagerController;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ForegroundServicesRepositoryImpl$foregroundServicesCount$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ FgsManagerController $fgsManagerController;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForegroundServicesRepositoryImpl$foregroundServicesCount$1(FgsManagerController fgsManagerController, Continuation continuation) {
        super(2, continuation);
        this.$fgsManagerController = fgsManagerController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ForegroundServicesRepositoryImpl$foregroundServicesCount$1 foregroundServicesRepositoryImpl$foregroundServicesCount$1 = new ForegroundServicesRepositoryImpl$foregroundServicesCount$1(this.$fgsManagerController, continuation);
        foregroundServicesRepositoryImpl$foregroundServicesCount$1.L$0 = obj;
        return foregroundServicesRepositoryImpl$foregroundServicesCount$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ForegroundServicesRepositoryImpl$foregroundServicesCount$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ForegroundServicesRepositoryImpl$foregroundServicesCount$1$listener$1 foregroundServicesRepositoryImpl$foregroundServicesCount$1$listener$1 = new ForegroundServicesRepositoryImpl$foregroundServicesCount$1$listener$1();
            foregroundServicesRepositoryImpl$foregroundServicesCount$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            this.$fgsManagerController.addOnNumberOfPackagesChangedListener(foregroundServicesRepositoryImpl$foregroundServicesCount$1$listener$1);
            ChannelExt.INSTANCE.trySendWithFailureLogging(producerScope, Integer.valueOf(this.$fgsManagerController.getNumRunningPackages()), "ForegroundServicesRepositoryImpl", "updated state");
            FgsManagerController fgsManagerController = this.$fgsManagerController;
            ForegroundServicesRepositoryImpl$foregroundServicesCount$1$$ExternalSyntheticLambda0 foregroundServicesRepositoryImpl$foregroundServicesCount$1$$ExternalSyntheticLambda0 = new ForegroundServicesRepositoryImpl$foregroundServicesCount$1$$ExternalSyntheticLambda0();
            foregroundServicesRepositoryImpl$foregroundServicesCount$1$$ExternalSyntheticLambda0.f$0 = fgsManagerController;
            foregroundServicesRepositoryImpl$foregroundServicesCount$1$$ExternalSyntheticLambda0.f$1 = foregroundServicesRepositoryImpl$foregroundServicesCount$1$listener$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(foregroundServicesRepositoryImpl$foregroundServicesCount$1$listener$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, foregroundServicesRepositoryImpl$foregroundServicesCount$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
