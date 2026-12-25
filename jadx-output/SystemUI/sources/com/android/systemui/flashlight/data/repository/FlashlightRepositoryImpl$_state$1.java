package com.android.systemui.flashlight.data.repository;

import android.hardware.camera2.CameraManager;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl;
import com.android.systemui.flashlight.shared.model.FlashlightModel;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class FlashlightRepositoryImpl$_state$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ FlashlightRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashlightRepositoryImpl$_state$1(FlashlightRepositoryImpl flashlightRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = flashlightRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FlashlightRepositoryImpl$_state$1 flashlightRepositoryImpl$_state$1 = new FlashlightRepositoryImpl$_state$1(this.this$0, continuation);
        flashlightRepositoryImpl$_state$1.L$0 = obj;
        return flashlightRepositoryImpl$_state$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FlashlightRepositoryImpl$_state$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final FlashlightRepositoryImpl flashlightRepositoryImpl = this.this$0;
            CameraManager.TorchCallback torchCallback = new CameraManager.TorchCallback() { // from class: com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$_state$1$callbackFromSystem$1
                @Override // android.hardware.camera2.CameraManager.TorchCallback
                public final void onTorchModeChanged(String str, boolean z) {
                    Integer numValueOf;
                    FlashlightRepositoryImpl.FlashlightInfo flashlightInfo = (FlashlightRepositoryImpl.FlashlightInfo) flashlightRepositoryImpl.flashlightInfo.getValue();
                    if (flashlightInfo instanceof FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully) {
                        FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully flashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully = (FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully) flashlightInfo;
                        if (!Intrinsics.areEqual(str, flashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully.getCameraId())) {
                            flashlightRepositoryImpl.logger.w(CarZone$$ExternalSyntheticOutline0.m("onTorchModeChanged: saved camera id was ", flashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully.getCameraId(), " but flashlight with camera id ", str, " called back."));
                            return;
                        }
                        boolean hasAdjustableLevels = flashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully.getHasAdjustableLevels();
                        ProducerScope producerScope2 = producerScope;
                        if (!hasAdjustableLevels) {
                            producerScope2.mo11133trySendJP2dKIU(new FlashlightModel.Available.Binary(z));
                            return;
                        }
                        FlashlightRepositoryImpl flashlightRepositoryImpl2 = flashlightRepositoryImpl;
                        if (z) {
                            numValueOf = Integer.valueOf(flashlightRepositoryImpl2.cameraManager.getTorchStrengthLevel(str));
                        } else {
                            ConcurrentHashMap concurrentHashMap = flashlightRepositoryImpl2.defaultEnabledLevelForUser;
                            Integer numValueOf2 = Integer.valueOf(flashlightRepositoryImpl.getCurrentUserId());
                            FlashlightRepositoryImpl flashlightRepositoryImpl3 = flashlightRepositoryImpl;
                            Object obj2 = concurrentHashMap.get(numValueOf2);
                            if (obj2 == null) {
                                Integer numValueOf3 = Integer.valueOf(flashlightRepositoryImpl3.getInitialDefaultLevel());
                                Object objPutIfAbsent = concurrentHashMap.putIfAbsent(numValueOf2, numValueOf3);
                                obj2 = objPutIfAbsent == null ? numValueOf3 : objPutIfAbsent;
                            }
                            numValueOf = (Integer) obj2;
                        }
                        int iIntValue = numValueOf.intValue();
                        Integer maxLevel = flashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully.getMaxLevel();
                        maxLevel.getClass();
                        producerScope2.mo11133trySendJP2dKIU(new FlashlightModel.Available.Level(iIntValue, maxLevel.intValue(), z));
                    }
                }

                @Override // android.hardware.camera2.CameraManager.TorchCallback
                public final void onTorchModeUnavailable(String str) {
                    FlashlightRepositoryImpl.FlashlightInfo flashlightInfo = (FlashlightRepositoryImpl.FlashlightInfo) flashlightRepositoryImpl.flashlightInfo.getValue();
                    if ((flashlightInfo instanceof FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully) && Intrinsics.areEqual(str, ((FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully) flashlightInfo).getCameraId())) {
                        producerScope.mo11133trySendJP2dKIU(FlashlightModel.Unavailable.Temporarily.CameraInUse.INSTANCE);
                    }
                }

                @Override // android.hardware.camera2.CameraManager.TorchCallback
                public final void onTorchStrengthLevelChanged(String str, int i2) {
                    FlashlightRepositoryImpl.FlashlightInfo flashlightInfo = (FlashlightRepositoryImpl.FlashlightInfo) flashlightRepositoryImpl.flashlightInfo.getValue();
                    if (flashlightInfo instanceof FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully) {
                        FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully flashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully = (FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully) flashlightInfo;
                        if (!Intrinsics.areEqual(str, flashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully.getCameraId())) {
                            flashlightRepositoryImpl.logger.w(CarZone$$ExternalSyntheticOutline0.m("onTorchStrengthLevelChanged: saved camera id was ", flashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully.getCameraId(), " but flashlight with camera id ", str, " called back."));
                            return;
                        }
                        if (flashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully.getHasAdjustableLevels()) {
                            ProducerScope producerScope2 = producerScope;
                            Integer maxLevel = flashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully.getMaxLevel();
                            maxLevel.getClass();
                            producerScope2.mo11133trySendJP2dKIU(new FlashlightModel.Available.Level(i2, maxLevel.intValue(), true));
                            return;
                        }
                        flashlightRepositoryImpl.logger.w("onTorchStrengthLevelChanged: One of the levels was null or max was below base level. default:" + flashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully.getDefaultLevel() + ", max:" + flashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully.getMaxLevel());
                    }
                }
            };
            this.this$0.cameraManager.registerTorchCallback(ExecutorsKt.asExecutor(this.this$0.bgDispatcher), torchCallback);
            FlashlightRepositoryImpl flashlightRepositoryImpl2 = this.this$0;
            FlashlightRepositoryImpl$_state$1$$ExternalSyntheticLambda0 flashlightRepositoryImpl$_state$1$$ExternalSyntheticLambda0 = new FlashlightRepositoryImpl$_state$1$$ExternalSyntheticLambda0(0);
            flashlightRepositoryImpl$_state$1$$ExternalSyntheticLambda0.f$0 = flashlightRepositoryImpl2;
            flashlightRepositoryImpl$_state$1$$ExternalSyntheticLambda0.f$1 = torchCallback;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(torchCallback);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, flashlightRepositoryImpl$_state$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
