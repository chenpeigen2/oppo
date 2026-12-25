package com.oplus.systemui.statusbar.util;

import android.content.Context;
import com.oplus.compatui.OplusCompatDcsUtils$$ExternalSyntheticOutline0;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NotificationStatisticUtil$$ExternalSyntheticLambda5 implements Function0 {
    public /* synthetic */ String f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ Context f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str = this.f$0;
        String str2 = this.f$1;
        long j = this.f$2;
        Context context = this.f$3;
        HashMap mapM = OplusCompatDcsUtils$$ExternalSyntheticOutline0.m("type", str, "location", str2);
        mapM.put("event_time", NotificationStatisticUtil.formatDate(j));
        mapM.put("is_oversea_support", "1");
        OplusBatchTrack.onCommon(context, "20082", "notification_slide_action_batch", mapM);
        return Unit.INSTANCE;
    }
}
