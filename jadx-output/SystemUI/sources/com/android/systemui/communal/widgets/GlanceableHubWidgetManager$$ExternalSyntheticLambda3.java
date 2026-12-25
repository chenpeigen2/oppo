package com.android.systemui.communal.widgets;

import android.content.ComponentName;
import android.os.UserHandle;
import com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class GlanceableHubWidgetManager$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ ComponentName f$0;
    public /* synthetic */ UserHandle f$1;
    public /* synthetic */ Integer f$2;
    public /* synthetic */ GlanceableHubWidgetManager f$3;
    public /* synthetic */ WidgetConfigurator f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ComponentName componentName = this.f$0;
        UserHandle userHandle = this.f$1;
        Integer num = this.f$2;
        final GlanceableHubWidgetManager glanceableHubWidgetManager = this.f$3;
        final WidgetConfigurator widgetConfigurator = this.f$4;
        ((IGlanceableHubWidgetManagerService) obj).addWidget(componentName, userHandle, num != null ? num.intValue() : -1, widgetConfigurator != null ? new IGlanceableHubWidgetManagerService.IConfigureWidgetCallback.Stub() { // from class: com.android.systemui.communal.widgets.GlanceableHubWidgetManager$createIConfigureWidgetCallback$1$1
            @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IConfigureWidgetCallback
            public void onConfigureWidget(int i, IGlanceableHubWidgetManagerService.IConfigureWidgetCallback.IResultReceiver iResultReceiver) {
                BuildersKt.launch$default(glanceableHubWidgetManager.bgScope, null, null, new GlanceableHubWidgetManager$createIConfigureWidgetCallback$1$1$onConfigureWidget$1(widgetConfigurator, i, iResultReceiver, glanceableHubWidgetManager, null), 3);
            }
        } : null);
        return Unit.INSTANCE;
    }
}
