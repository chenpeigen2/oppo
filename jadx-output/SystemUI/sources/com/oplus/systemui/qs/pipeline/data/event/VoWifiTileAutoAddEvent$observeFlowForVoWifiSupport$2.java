package com.oplus.systemui.qs.pipeline.data.event;

import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class VoWifiTileAutoAddEvent$observeFlowForVoWifiSupport$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $userId;
    /* synthetic */ int I$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoWifiTileAutoAddEvent$observeFlowForVoWifiSupport$2(int i, Continuation continuation) {
        super(2, continuation);
        this.$userId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        VoWifiTileAutoAddEvent$observeFlowForVoWifiSupport$2 voWifiTileAutoAddEvent$observeFlowForVoWifiSupport$2 = new VoWifiTileAutoAddEvent$observeFlowForVoWifiSupport$2(this.$userId, continuation);
        voWifiTileAutoAddEvent$observeFlowForVoWifiSupport$2.I$0 = ((Number) obj).intValue();
        return voWifiTileAutoAddEvent$observeFlowForVoWifiSupport$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VoWifiTileAutoAddEvent$observeFlowForVoWifiSupport$2) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.I$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        LogUtil.i$default(LogUtil.TAG_QS, "VoWifiTileAutoAddEvent", TextFieldBuffer$$ExternalSyntheticOutline0.m(i, this.$userId, "isVoWifiEnableSupport: ", " userId: "), null, 8);
        return Unit.INSTANCE;
    }
}
