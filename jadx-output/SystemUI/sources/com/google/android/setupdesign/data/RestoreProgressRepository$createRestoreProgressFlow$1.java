package com.google.android.setupdesign.data;

import android.os.RemoteException;
import com.google.android.setupcompat.restore.restoreprogress.IRestoreProgressCallback;
import com.google.android.setupcompat.restore.restoreprogress.IRestoreProgressService;
import com.google.android.setupcompat.restore.restoreprogress.RestoreProgressUiData;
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
final class RestoreProgressRepository$createRestoreProgressFlow$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ IRestoreProgressService $service;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RestoreProgressRepository$createRestoreProgressFlow$1(IRestoreProgressService iRestoreProgressService, Continuation continuation) {
        super(2, continuation);
        this.$service = iRestoreProgressService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        RestoreProgressRepository$createRestoreProgressFlow$1 restoreProgressRepository$createRestoreProgressFlow$1 = new RestoreProgressRepository$createRestoreProgressFlow$1(this.$service, continuation);
        restoreProgressRepository$createRestoreProgressFlow$1.L$0 = obj;
        return restoreProgressRepository$createRestoreProgressFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RestoreProgressRepository$createRestoreProgressFlow$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final ProducerScope producerScope = (ProducerScope) this.L$0;
            IRestoreProgressCallback.Stub stub = new IRestoreProgressCallback.Stub() { // from class: com.google.android.setupdesign.data.RestoreProgressRepository$createRestoreProgressFlow$1$callback$1
                @Override // com.google.android.setupcompat.restore.restoreprogress.IRestoreProgressCallback
                public void onProgressUpdated(RestoreProgressUiData restoreProgressUiData) {
                    RestoreProgressRepository.logger.atDebug("onProgressUpdated called with RestoreProgressUiData: " + restoreProgressUiData);
                    producerScope.mo11133trySendJP2dKIU(restoreProgressUiData);
                }
            };
            try {
                RestoreProgressRepository.logger.atInfo("Registering AIDL callback");
                this.$service.registerCallbackForProgressUpdatesWithVersion(stub, 1);
            } catch (RemoteException e) {
                RestoreProgressRepository.logger.e("Failed to register AIDL callback", e);
                producerScope.close(new ServiceConnectionException("Failed to register AIDL callback"));
            }
            IRestoreProgressService iRestoreProgressService = this.$service;
            RestoreProgressRepository$serviceFlow$1$$ExternalSyntheticLambda0 restoreProgressRepository$serviceFlow$1$$ExternalSyntheticLambda0 = new RestoreProgressRepository$serviceFlow$1$$ExternalSyntheticLambda0(i2);
            restoreProgressRepository$serviceFlow$1$$ExternalSyntheticLambda0.f$0 = iRestoreProgressService;
            restoreProgressRepository$serviceFlow$1$$ExternalSyntheticLambda0.f$1 = stub;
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
