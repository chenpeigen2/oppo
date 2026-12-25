package com.oplus.systemui.notification.lockscreen.statistic;

import android.content.Context;
import com.android.systemui.statusbar.notification.row.RowInflaterTask$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.smartlock.OplusSmartlockController$mSmartLockCallback$1$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oplus.util.OplusStatistics;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class LockScreenStatisticUtil$$ExternalSyntheticLambda3 implements Function0 {
    public /* synthetic */ String f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ List f$3;
    public /* synthetic */ String f$4;
    public /* synthetic */ Context f$5;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        JSONObject capsuleDetailJson;
        String string;
        String str = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        List list = this.f$3;
        String str2 = this.f$4;
        Context context = this.f$5;
        HashMap mapM = OplusSmartlockController$mSmartLockCallback$1$$ExternalSyntheticOutline0.m("state_switch", str);
        mapM.put("switch_reason", i != 101 ? i != 111 ? i != 303 ? i != 121 ? i != 122 ? "6" : "3" : "5" : "4" : "2" : "1");
        try {
            capsuleDetailJson = LockScreenStatisticUtil.getCapsuleDetailJson(LockScreenStatisticUtil.getReportExtStateValue(i2), list, str2);
        } catch (Exception e) {
            LogUtil.e$default(LogUtil.TAG_NOTIFICATION, "LockScreenStatisticUtil", RowInflaterTask$$ExternalSyntheticOutline0.m("getCapsuleDetailJson function meet some error :", e), null, 8);
            capsuleDetailJson = null;
        }
        if (capsuleDetailJson == null || (string = capsuleDetailJson.toString()) == null) {
            string = "";
        }
        mapM.put("capsule_info", string);
        LockScreenStatisticUtil lockScreenStatisticUtil = LockScreenStatisticUtil.INSTANCE;
        context.getClass();
        Map sinkCommonMap = lockScreenStatisticUtil.getSinkCommonMap(context);
        sinkCommonMap.putAll(mapM);
        OplusStatistics.onCommon(context, "20082", "20082003", "capsule_list_style_switch", sinkCommonMap, true);
        return Unit.INSTANCE;
    }
}
