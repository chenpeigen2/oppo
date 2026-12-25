package com.android.systemui.communal.widgets;

import android.appwidget.AppWidgetEvent;
import android.appwidget.AppWidgetHost;
import android.appwidget.AppWidgetProviderInfo;
import android.widget.RemoteViews;
import com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class GlanceableHubWidgetManager$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ int f$0;
    public /* synthetic */ GlanceableHubWidgetManager f$1;
    public /* synthetic */ AppWidgetHost.AppWidgetHostListener f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f$0;
        final AppWidgetHost.AppWidgetHostListener appWidgetHostListener = this.f$2;
        ((IGlanceableHubWidgetManagerService) obj).setAppWidgetHostListener(i, new IGlanceableHubWidgetManagerService.IAppWidgetHostListener.Stub() { // from class: com.android.systemui.communal.widgets.GlanceableHubWidgetManager$createIAppWidgetHostListener$1
            @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IAppWidgetHostListener
            public AppWidgetEvent collectWidgetEvent() {
                return appWidgetHostListener.collectWidgetEvent();
            }

            @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IAppWidgetHostListener
            public void onUpdateProviderInfo(AppWidgetProviderInfo appWidgetProviderInfo) {
                appWidgetHostListener.onUpdateProviderInfo(appWidgetProviderInfo);
            }

            @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IAppWidgetHostListener
            public void onViewDataChanged(int i2) {
                appWidgetHostListener.onViewDataChanged(i2);
            }

            @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IAppWidgetHostListener
            public void updateAppWidget(RemoteViews remoteViews) {
                appWidgetHostListener.updateAppWidget(remoteViews);
            }

            @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IAppWidgetHostListener
            public void updateAppWidgetDeferred(String str, int i2) {
                appWidgetHostListener.updateAppWidgetDeferred(str, i2);
            }
        });
        return Unit.INSTANCE;
    }
}
