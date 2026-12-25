package com.android.systemui.communal.data.db;

import android.content.ComponentName;
import com.android.systemui.communal.data.model.CommunalWidgetId;
import com.android.systemui.communal.shared.model.SpanValue;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalWidgetDao_Impl$$ExternalSyntheticLambda7 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CommunalWidgetDao_Impl f$0;
    public /* synthetic */ CommunalWidgetId f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Integer f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ SpanValue f$5;

    public /* synthetic */ CommunalWidgetDao_Impl$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long jMo5571addWidgetwc2mQCs;
        switch (this.$r8$classId) {
            case 0:
                jMo5571addWidgetwc2mQCs = super/*com.android.systemui.communal.data.db.CommunalWidgetDao*/.mo5571addWidgetwc2mQCs(this.f$1, (String) this.f$2, this.f$3, this.f$4, this.f$5);
                break;
            default:
                jMo5571addWidgetwc2mQCs = super/*com.android.systemui.communal.data.db.CommunalWidgetDao*/.mo5570addWidgetwc2mQCs(this.f$1, (ComponentName) this.f$2, this.f$3, this.f$4, this.f$5);
                break;
        }
        return Long.valueOf(jMo5571addWidgetwc2mQCs);
    }
}
