package com.oplus.keyguard.security.findphone;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.oplusos.keyguard.statistic.KeyguardStatistic;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class OplusFindPhoneBroadcastMediator$onPasswordLocked$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $failCount;
    final /* synthetic */ int $timeoutMs;
    int label;
    final /* synthetic */ OplusFindPhoneBroadcastMediator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusFindPhoneBroadcastMediator$onPasswordLocked$1$1$1(OplusFindPhoneBroadcastMediator oplusFindPhoneBroadcastMediator, int i, int i2, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oplusFindPhoneBroadcastMediator;
        this.$failCount = i;
        this.$timeoutMs = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusFindPhoneBroadcastMediator$onPasswordLocked$1$1$1(this.this$0, this.$failCount, this.$timeoutMs, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusFindPhoneBroadcastMediator$onPasswordLocked$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        long jOptLong;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        Context context = this.this$0.mContext;
        if (context != null) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                int iOptInt = 0;
                SharedPreferences sharedPreferences = context.getSharedPreferences("find_phone_lock_info", 0);
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                String string = sharedPreferences.getString("find_phone_send_count", "");
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("KeyguardFindPhoneStatistic", "FindPhoneBroad saveFindPhoneBroadcastSendCount result = " + string);
                }
                if (TextUtils.isEmpty(string)) {
                    jOptLong = 0;
                } else {
                    JSONObject jSONObject = new JSONObject(string);
                    jOptLong = jSONObject.optLong("firstTime");
                    if (jCurrentTimeMillis - jOptLong < 86400000) {
                        iOptInt = jSONObject.optInt("count");
                    }
                }
                JSONObject jSONObject2 = new JSONObject();
                if (iOptInt > 0) {
                    jSONObject2.put("firstTime", jOptLong);
                    jSONObject2.put("count", iOptInt + 1);
                } else {
                    jSONObject2.put("firstTime", jCurrentTimeMillis);
                    jSONObject2.put("count", 1);
                }
                editorEdit.putString("find_phone_send_count", jSONObject2.toString());
                editorEdit.apply();
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("KeyguardFindPhoneStatistic", "FindPhoneBroad saveFindPhoneBroadcastSendCount, write time " + jCurrentTimeMillis);
                }
            } catch (JSONException unused) {
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("KeyguardFindPhoneStatistic", "FindPhoneBroad saveFindPhoneBroadcastSendCount error");
                }
            }
        }
        Context context2 = this.this$0.mContext;
        int i = this.$failCount;
        int i2 = this.$timeoutMs;
        HashMap map = new HashMap();
        map.put("send_count", String.valueOf(KeyguardFindPhoneStatistic.getFindPhoneBroadcastSendCount(context2) + 1));
        map.put("check_fail_count", String.valueOf(i));
        map.put("lock_duration", String.valueOf(i2));
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("KeyguardFindPhoneStatistic", "FindPhoneBroad uploadFindPhoneBroadcastSendCount failCount " + i + " , " + i2);
        }
        KeyguardStatistic.sendEventData(context2, "systemui_keyguard_locked_findphone_broadcast", map);
        return Unit.INSTANCE;
    }
}
