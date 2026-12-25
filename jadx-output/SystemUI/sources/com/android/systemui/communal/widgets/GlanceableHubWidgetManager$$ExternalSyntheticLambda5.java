package com.android.systemui.communal.widgets;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class GlanceableHubWidgetManager$$ExternalSyntheticLambda5 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        int i2 = this.f$0;
        IGlanceableHubWidgetManagerService iGlanceableHubWidgetManagerService = (IGlanceableHubWidgetManagerService) obj;
        switch (i) {
            case 0:
                iGlanceableHubWidgetManagerService.deleteWidget(i2);
                break;
            default:
                iGlanceableHubWidgetManagerService.removeAppWidgetHostListener(i2);
                break;
        }
        return Unit.INSTANCE;
    }
}
