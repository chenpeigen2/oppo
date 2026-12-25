package com.android.systemui.communal.widgets;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class GlanceableHubWidgetManager$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ GlanceableHubWidgetManager f$1;

    public /* synthetic */ GlanceableHubWidgetManager$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return ((ServiceWatcherFactory) this.f$0).create(this.f$1);
            default:
                GlanceableHubWidgetManager glanceableHubWidgetManager = this.f$1;
                GlanceableHubWidgetManager$widgets$1$callback$1 glanceableHubWidgetManager$widgets$1$callback$1 = (GlanceableHubWidgetManager$widgets$1$callback$1) this.f$0;
                GlanceableHubWidgetManager$$ExternalSyntheticLambda0 glanceableHubWidgetManager$$ExternalSyntheticLambda0 = new GlanceableHubWidgetManager$$ExternalSyntheticLambda0(2);
                glanceableHubWidgetManager$$ExternalSyntheticLambda0.f$0 = glanceableHubWidgetManager$widgets$1$callback$1;
                VarHandle.storeStoreFence();
                glanceableHubWidgetManager.runOnService(glanceableHubWidgetManager$$ExternalSyntheticLambda0);
                return Unit.INSTANCE;
        }
    }
}
