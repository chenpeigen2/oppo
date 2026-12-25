package com.android.systemui.communal.widgets;

import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class GlanceableHubWidgetManager$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                Map map = (Map) obj2;
                ((IGlanceableHubWidgetManagerService) obj).updateWidgetOrder(CollectionsKt___CollectionsKt.toIntArray(map.keySet()), CollectionsKt___CollectionsKt.toIntArray(map.values()));
                break;
            case 1:
                ((IGlanceableHubWidgetManagerService) obj).addWidgetsListener((GlanceableHubWidgetManager$widgets$1$callback$1) obj2);
                break;
            default:
                ((IGlanceableHubWidgetManagerService) obj).removeWidgetsListener((GlanceableHubWidgetManager$widgets$1$callback$1) obj2);
                break;
        }
        return Unit.INSTANCE;
    }
}
