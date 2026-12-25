package com.android.settingslib.satellite;

import android.content.Context;
import android.telephony.satellite.SatelliteManager;
import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class SatelliteDialogUtils$requestIsSessionStarted$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SatelliteDialogUtils$requestIsSessionStarted$2(Context context, Continuation continuation) {
        super(2, continuation);
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SatelliteDialogUtils$requestIsSessionStarted$2(this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SatelliteDialogUtils$requestIsSessionStarted$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowFlowOn;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (((SatelliteManager) this.$context.getSystemService(SatelliteManager.class)) == null) {
            Log.w(SatelliteDialogUtils.TAG, "SatelliteManager is null");
            return Boxing.boxBoolean(false);
        }
        SatelliteDialogUtils satelliteDialogUtils = SatelliteDialogUtils.INSTANCE;
        Context context = this.$context;
        satelliteDialogUtils.getClass();
        SatelliteManager satelliteManager = (SatelliteManager) context.getSystemService(SatelliteManager.class);
        if (satelliteManager == null) {
            Log.w(SatelliteDialogUtils.TAG, "SatelliteManager is null");
            flowFlowOn = FlowKt.flowOf(Boolean.FALSE);
        } else {
            flowFlowOn = FlowKt.flowOn(FlowKt.callbackFlow(new SatelliteDialogUtils$getIsSessionStartedFlow$1(satelliteManager, null)), Dispatchers.getDefault());
        }
        Flow flowConflate = FlowKt.conflate(flowFlowOn);
        this.label = 1;
        Object objFirst = FlowKt.first(flowConflate, this);
        return objFirst == coroutine_suspended ? coroutine_suspended : objFirst;
    }
}
