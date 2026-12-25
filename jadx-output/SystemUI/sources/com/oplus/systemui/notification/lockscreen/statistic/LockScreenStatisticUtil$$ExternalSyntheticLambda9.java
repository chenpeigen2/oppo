package com.oplus.systemui.notification.lockscreen.statistic;

import android.content.Context;
import com.android.systemui.statusbar.notification.row.RowInflaterTask$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oplus.util.OplusStatistics;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class LockScreenStatisticUtil$$ExternalSyntheticLambda9 implements Function0 {
    public /* synthetic */ String f$0;
    public /* synthetic */ List f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ Context f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        JSONObject capsuleDetailJson;
        String str = this.f$0;
        List list = this.f$1;
        String str2 = this.f$2;
        Context context = this.f$3;
        try {
            capsuleDetailJson = LockScreenStatisticUtil.getCapsuleDetailJson(str, list, str2);
        } catch (Exception e) {
            LogUtil.e$default(LogUtil.TAG_NOTIFICATION, "LockScreenStatisticUtil", RowInflaterTask$$ExternalSyntheticOutline0.m("getCapsuleDetailJson function meet some error :", e), null, 8);
            capsuleDetailJson = null;
        }
        if (capsuleDetailJson != null) {
            if ((capsuleDetailJson.length() > 0 ? capsuleDetailJson : null) != null) {
                HashMap map = new HashMap();
                map.put("capsule_info", capsuleDetailJson.toString());
                map.put("type", "3");
                OplusStatistics.onCommon(context, "20082", "20082003", "capsule_expose", map, true);
                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }
}
