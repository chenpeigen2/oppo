package com.oplus.systemui.qs.scenario.domain.model;

import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ScenarioTileTemplateResolver$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ScenarioTileTemplateResolver$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return CollectionsKt___CollectionsKt.joinToString$default(((ScenarioTileSectionColumn) obj).getItems(), "-", null, null, new ScenarioTileTemplateResolver$$ExternalSyntheticLambda0(1), 30);
            default:
                return String.valueOf(((ScenarioTileTemplateItem) obj).getUniqueId());
        }
    }
}
