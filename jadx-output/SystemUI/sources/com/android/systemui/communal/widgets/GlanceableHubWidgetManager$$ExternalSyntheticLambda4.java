package com.android.systemui.communal.widgets;

import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class GlanceableHubWidgetManager$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Map f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f$0;
        int i2 = this.f$1;
        Map map = this.f$2;
        ((IGlanceableHubWidgetManagerService) obj).resizeWidget(i, i2, CollectionsKt___CollectionsKt.toIntArray(map.keySet()), CollectionsKt___CollectionsKt.toIntArray(map.values()));
        return Unit.INSTANCE;
    }
}
