package com.android.settingslib.satellite;

import android.telephony.satellite.SatelliteManager;
import android.util.Log;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class SatelliteDialogUtils$getIsSessionStartedFlow$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ SatelliteManager $satelliteManager;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SatelliteDialogUtils$getIsSessionStartedFlow$1(SatelliteManager satelliteManager, Continuation continuation) {
        super(2, continuation);
        this.$satelliteManager = satelliteManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SatelliteDialogUtils$getIsSessionStartedFlow$1 satelliteDialogUtils$getIsSessionStartedFlow$1 = new SatelliteDialogUtils$getIsSessionStartedFlow$1(this.$satelliteManager, continuation);
        satelliteDialogUtils$getIsSessionStartedFlow$1.L$0 = obj;
        return satelliteDialogUtils$getIsSessionStartedFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SatelliteDialogUtils$getIsSessionStartedFlow$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int iRegisterForModemStateChanged;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProducerScope producerScope = (ProducerScope) this.L$0;
            SatelliteDialogUtils$getIsSessionStartedFlow$1$$ExternalSyntheticLambda0 satelliteDialogUtils$getIsSessionStartedFlow$1$$ExternalSyntheticLambda0 = new SatelliteDialogUtils$getIsSessionStartedFlow$1$$ExternalSyntheticLambda0();
            satelliteDialogUtils$getIsSessionStartedFlow$1$$ExternalSyntheticLambda0.f$0 = producerScope;
            VarHandle.storeStoreFence();
            try {
                iRegisterForModemStateChanged = this.$satelliteManager.registerForModemStateChanged(ExecutorsKt.asExecutor(Dispatchers.getDefault()), satelliteDialogUtils$getIsSessionStartedFlow$1$$ExternalSyntheticLambda0);
            } catch (IllegalStateException e) {
                Log.w(SatelliteDialogUtils.TAG, "IllegalStateException: " + e);
                iRegisterForModemStateChanged = -1;
            }
            if (iRegisterForModemStateChanged != 0) {
                Log.w(SatelliteDialogUtils.TAG, "Failed to register for satellite modem state change: " + iRegisterForModemStateChanged);
                producerScope.mo11133trySendJP2dKIU(Boxing.boxBoolean(false));
            }
            SatelliteManager satelliteManager = this.$satelliteManager;
            SatelliteDialogUtils$getIsSessionStartedFlow$1$$ExternalSyntheticLambda1 satelliteDialogUtils$getIsSessionStartedFlow$1$$ExternalSyntheticLambda1 = new SatelliteDialogUtils$getIsSessionStartedFlow$1$$ExternalSyntheticLambda1();
            satelliteDialogUtils$getIsSessionStartedFlow$1$$ExternalSyntheticLambda1.f$0 = satelliteManager;
            satelliteDialogUtils$getIsSessionStartedFlow$1$$ExternalSyntheticLambda1.f$1 = satelliteDialogUtils$getIsSessionStartedFlow$1$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, satelliteDialogUtils$getIsSessionStartedFlow$1$$ExternalSyntheticLambda1, this) == coroutine_suspended) {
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
