package com.android.systemui.communal.data.db;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalWidgetDao_Impl$$ExternalSyntheticLambda6 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CommunalWidgetDao_Impl f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ CommunalWidgetDao_Impl$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z;
        switch (this.$r8$classId) {
            case 0:
                while (this.f$0.m5575deleteWidgetByIdqNBbaOQ(this.f$1)) {
                }
                return Unit.INSTANCE;
            default:
                CommunalWidgetDao_Impl communalWidgetDao_Impl = this.f$0;
                CommunalWidgetItem communalWidgetItemMo5572getWidgetByIdNowqNBbaOQ = communalWidgetDao_Impl.mo5572getWidgetByIdNowqNBbaOQ(this.f$1);
                if (communalWidgetItemMo5572getWidgetByIdNowqNBbaOQ == null) {
                    z = false;
                } else {
                    communalWidgetDao_Impl.deleteItemRankById(communalWidgetItemMo5572getWidgetByIdNowqNBbaOQ.getItemId());
                    communalWidgetDao_Impl.deleteWidgets(communalWidgetItemMo5572getWidgetByIdNowqNBbaOQ);
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
