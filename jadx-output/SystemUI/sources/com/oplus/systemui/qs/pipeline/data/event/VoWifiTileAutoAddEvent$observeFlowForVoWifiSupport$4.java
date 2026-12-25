package com.oplus.systemui.qs.pipeline.data.event;

import com.oplusos.systemui.common.util.LogUtil;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class VoWifiTileAutoAddEvent$observeFlowForVoWifiSupport$4 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        VoWifiTileAutoAddEvent$observeFlowForVoWifiSupport$4 voWifiTileAutoAddEvent$observeFlowForVoWifiSupport$4 = new VoWifiTileAutoAddEvent$observeFlowForVoWifiSupport$4(2, continuation);
        voWifiTileAutoAddEvent$observeFlowForVoWifiSupport$4.L$0 = obj;
        return voWifiTileAutoAddEvent$observeFlowForVoWifiSupport$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VoWifiTileAutoAddEvent$observeFlowForVoWifiSupport$4) create((List) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list = (List) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        LogUtil.i$default(LogUtil.TAG_QS, "VoWifiTileAutoAddEvent", "modifyTilesSignal: " + list, null, 8);
        return Unit.INSTANCE;
    }
}
