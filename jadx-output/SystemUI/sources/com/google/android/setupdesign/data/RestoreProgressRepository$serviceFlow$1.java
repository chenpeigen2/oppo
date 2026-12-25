package com.google.android.setupdesign.data;

import android.content.Intent;
import com.google.android.setupcompat.restore.restoreprogress.IRestoreProgressService;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class RestoreProgressRepository$serviceFlow$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RestoreProgressRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RestoreProgressRepository$serviceFlow$1(RestoreProgressRepository restoreProgressRepository, Continuation continuation) {
        super(2, continuation);
        this.this$0 = restoreProgressRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        RestoreProgressRepository$serviceFlow$1 restoreProgressRepository$serviceFlow$1 = new RestoreProgressRepository$serviceFlow$1(this.this$0, continuation);
        restoreProgressRepository$serviceFlow$1.L$0 = obj;
        return restoreProgressRepository$serviceFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RestoreProgressRepository$serviceFlow$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Intent intent = new Intent(IRestoreProgressService.INTENT_ACTION).setPackage(RestoreProgressRepository.SERVICE_PACKAGE);
            RestoreProgressRepository restoreProgressRepository = this.this$0;
            RestoreProgressRepository$serviceFlow$1$connection$1 restoreProgressRepository$serviceFlow$1$connection$1 = new RestoreProgressRepository$serviceFlow$1$connection$1();
            restoreProgressRepository$serviceFlow$1$connection$1.$$this$callbackFlow = producerScope;
            restoreProgressRepository$serviceFlow$1$connection$1.this$0 = restoreProgressRepository;
            VarHandle.storeStoreFence();
            RestoreProgressRepository.logger.atInfo("Attempting bindService");
            try {
                if (!this.this$0.context.bindService(intent, restoreProgressRepository$serviceFlow$1$connection$1, 1)) {
                    restoreProgressRepository$serviceFlow$1$connection$1.signalRetry("Failed to bind to service");
                }
            } catch (SecurityException e) {
                RestoreProgressRepository.logger.e("SecurityException during bindService", e);
                producerScope.close(e);
            }
            RestoreProgressRepository restoreProgressRepository2 = this.this$0;
            RestoreProgressRepository$serviceFlow$1$$ExternalSyntheticLambda0 restoreProgressRepository$serviceFlow$1$$ExternalSyntheticLambda0 = new RestoreProgressRepository$serviceFlow$1$$ExternalSyntheticLambda0(0);
            restoreProgressRepository$serviceFlow$1$$ExternalSyntheticLambda0.f$0 = restoreProgressRepository2;
            restoreProgressRepository$serviceFlow$1$$ExternalSyntheticLambda0.f$1 = restoreProgressRepository$serviceFlow$1$connection$1;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, restoreProgressRepository$serviceFlow$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
