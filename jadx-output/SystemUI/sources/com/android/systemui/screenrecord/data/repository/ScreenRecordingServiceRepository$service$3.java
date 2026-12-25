package com.android.systemui.screenrecord.data.repository;

import android.os.RemoteException;
import android.util.Log;
import com.android.systemui.screenrecord.service.IScreenRecordingService;
import com.android.systemui.screenrecord.shared.model.ScreenRecordingStatus;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class ScreenRecordingServiceRepository$service$3 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ ScreenRecordingServiceRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenRecordingServiceRepository$service$3(ScreenRecordingServiceRepository screenRecordingServiceRepository, Continuation continuation) {
        super(3, continuation);
        this.this$0 = screenRecordingServiceRepository;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ScreenRecordingServiceRepository$service$3 screenRecordingServiceRepository$service$3 = new ScreenRecordingServiceRepository$service$3(this.this$0, (Continuation) obj3);
        screenRecordingServiceRepository$service$3.L$0 = (IScreenRecordingService) obj;
        screenRecordingServiceRepository$service$3.L$1 = (IScreenRecordingService) obj2;
        return screenRecordingServiceRepository$service$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Object value;
        Object stopped;
        IScreenRecordingService iScreenRecordingService = (IScreenRecordingService) this.L$0;
        IScreenRecordingService iScreenRecordingService2 = (IScreenRecordingService) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (iScreenRecordingService != null) {
            try {
                iScreenRecordingService.setCallback(null);
                z = true;
            } catch (RemoteException e) {
                Log.e("ScreenRecordingServiceRepository", "Binder process died during call", e);
                z = false;
            }
            Boxing.boxBoolean(z);
        }
        ScreenRecordingServiceRepository screenRecordingServiceRepository = this.this$0;
        if (iScreenRecordingService2 == null) {
            screenRecordingServiceRepository.isServiceBound.setValue(Boxing.boxBoolean(false));
            MutableStateFlow mutableStateFlow = this.this$0.statusUpdates;
            do {
                value = mutableStateFlow.getValue();
                stopped = (ScreenRecordingStatus) value;
                if (stopped instanceof ScreenRecordingStatus.Started) {
                    stopped = new ScreenRecordingStatus.Stopped(10);
                }
            } while (!((StateFlowImpl) mutableStateFlow).compareAndSet(value, stopped));
        } else {
            try {
                iScreenRecordingService2.setCallback(screenRecordingServiceRepository.serviceCallback);
            } catch (RemoteException e2) {
                Log.e("ScreenRecordingServiceRepository", "Binder process died during call", e2);
                this.this$0.isServiceBound.setValue(Boxing.boxBoolean(false));
            }
        }
        return iScreenRecordingService2;
    }
}
