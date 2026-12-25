package com.android.systemui.communal.data.repository;

import android.appwidget.AppWidgetProviderInfo;
import com.android.systemui.communal.data.db.CommunalItemRank;
import com.android.systemui.communal.data.db.CommunalWidgetItem;
import com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl;
import java.util.ArrayList;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class CommunalWidgetRepositoryLocalImpl$widgetEntries$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CommunalWidgetRepositoryLocalImpl$widgetEntries$1 communalWidgetRepositoryLocalImpl$widgetEntries$1 = new CommunalWidgetRepositoryLocalImpl$widgetEntries$1(3, (Continuation) obj3);
        communalWidgetRepositoryLocalImpl$widgetEntries$1.L$0 = (Map) obj;
        communalWidgetRepositoryLocalImpl$widgetEntries$1.L$1 = (Map) obj2;
        return communalWidgetRepositoryLocalImpl$widgetEntries$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Map map = (Map) this.L$0;
        Map map2 = (Map) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            CommunalItemRank communalItemRank = (CommunalItemRank) entry.getKey();
            CommunalWidgetItem communalWidgetItem = (CommunalWidgetItem) entry.getValue();
            arrayList.add(new CommunalWidgetRepositoryLocalImpl.CommunalWidgetEntry(communalWidgetItem, communalItemRank.getRank(), communalWidgetItem.getSpanYNew(), (AppWidgetProviderInfo) map2.get(Boxing.boxInt(communalWidgetItem.m5579getWidgetIdtEVnVg()))));
        }
        return arrayList;
    }
}
