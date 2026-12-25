package com.oplus.keyguard.security.findphone;

import android.content.Context;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class OplusFindPhoneBroadcastMediator$onPasswordLocked$1$canSendBroadcast$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ OplusFindPhoneBroadcastMediator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusFindPhoneBroadcastMediator$onPasswordLocked$1$canSendBroadcast$1(OplusFindPhoneBroadcastMediator oplusFindPhoneBroadcastMediator, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oplusFindPhoneBroadcastMediator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusFindPhoneBroadcastMediator$onPasswordLocked$1$canSendBroadcast$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusFindPhoneBroadcastMediator$onPasswordLocked$1$canSendBroadcast$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        OplusFindPhoneBroadcastMediator oplusFindPhoneBroadcastMediator = this.this$0;
        Context context = oplusFindPhoneBroadcastMediator.mContext;
        oplusFindPhoneBroadcastMediator.getClass();
        AbsSettingsValueProxy.Companion companion = AbsSettingsValueProxy.Companion;
        context.getClass();
        String systemStringValue = companion.getSystemStringValue(context, "pref.find.ble.config");
        KeyguardVFXController$$ExternalSyntheticOutline0.m("FindPhoneBroad findBleConfig = ", systemStringValue, OplusFindPhoneBroadcastMediator.TAG);
        boolean z = false;
        if (systemStringValue != null && systemStringValue.length() != 0) {
            try {
                JSONObject jSONObject = new JSONObject(systemStringValue);
                int iOptInt = jSONObject.optInt("switchStatus");
                int iOptInt2 = jSONObject.optInt("notifyFindMaxTimesPerDay");
                int findPhoneBroadcastSendCount = KeyguardFindPhoneStatistic.getFindPhoneBroadcastSendCount(this.this$0.mContext);
                if (iOptInt == 1 && findPhoneBroadcastSendCount < iOptInt2) {
                    z = true;
                }
            } catch (JSONException unused) {
                KgdLogUtil.e(OplusFindPhoneBroadcastMediator.TAG, "FindPhoneBroad onPasswordLocked error");
            }
        }
        return Boxing.boxBoolean(z);
    }
}
