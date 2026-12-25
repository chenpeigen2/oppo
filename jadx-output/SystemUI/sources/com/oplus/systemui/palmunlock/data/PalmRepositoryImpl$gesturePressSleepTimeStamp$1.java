package com.oplus.systemui.palmunlock.data;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import com.android.systemui.Dependency;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.oplusos.systemui.common.util.LogUtil;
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
/* loaded from: classes8.dex */
final class PalmRepositoryImpl$gesturePressSleepTimeStamp$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PalmRepositoryImpl$gesturePressSleepTimeStamp$1 palmRepositoryImpl$gesturePressSleepTimeStamp$1 = new PalmRepositoryImpl$gesturePressSleepTimeStamp$1(2, continuation);
        palmRepositoryImpl$gesturePressSleepTimeStamp$1.L$0 = obj;
        return palmRepositoryImpl$gesturePressSleepTimeStamp$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PalmRepositoryImpl$gesturePressSleepTimeStamp$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.oplus.systemui.palmunlock.data.PalmRepositoryImpl$gesturePressSleepTimeStamp$1$broadcastReceiver$1
                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context, Intent intent) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "PalmRepositoryImpl-->".concat("GesturePressSleep ... gesture sleep broadcast onReceive: action = " + (intent != null ? intent.getAction() : null) + " , timeStamp = " + jCurrentTimeMillis));
                    }
                    producerScope.mo11133trySendJP2dKIU(Long.valueOf(jCurrentTimeMillis));
                }
            };
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("oplus.intent.action.GESTURE_PRESS_SLEEP");
            ((BroadcastDispatcher) Dependency.sDependency.getDependencyInner(BroadcastDispatcher.class)).registerReceiver(broadcastReceiver, intentFilter, null, null, 2, "oplus.permission.OPLUS_COMPONENT_SAFE");
            PalmRepositoryImpl$faceErrorStateModel$1$$ExternalSyntheticLambda0 palmRepositoryImpl$faceErrorStateModel$1$$ExternalSyntheticLambda0 = new PalmRepositoryImpl$faceErrorStateModel$1$$ExternalSyntheticLambda0(i2);
            palmRepositoryImpl$faceErrorStateModel$1$$ExternalSyntheticLambda0.f$0 = broadcastReceiver;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(broadcastReceiver);
            this.L$2 = SpillingKt.nullOutSpilledVariable(intentFilter);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, palmRepositoryImpl$faceErrorStateModel$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
