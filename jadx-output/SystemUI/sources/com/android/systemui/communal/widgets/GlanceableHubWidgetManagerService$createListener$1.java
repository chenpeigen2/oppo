package com.android.systemui.communal.widgets;

import android.appwidget.AppWidgetEvent;
import android.appwidget.AppWidgetHost;
import android.appwidget.AppWidgetProviderInfo;
import android.os.RemoteException;
import android.widget.RemoteViews;
import com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class GlanceableHubWidgetManagerService$createListener$1 implements AppWidgetHost.AppWidgetHostListener {
    public /* synthetic */ IGlanceableHubWidgetManagerService.IAppWidgetHostListener $listener;
    public /* synthetic */ GlanceableHubWidgetManagerService this$0;

    public final AppWidgetEvent collectWidgetEvent() {
        try {
            return this.$listener.collectWidgetEvent();
        } catch (RemoteException e) {
            Logger logger = this.this$0.logger;
            GlanceableHubWidgetManagerService$$ExternalSyntheticLambda0 glanceableHubWidgetManagerService$$ExternalSyntheticLambda0 = new GlanceableHubWidgetManagerService$$ExternalSyntheticLambda0(4);
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, glanceableHubWidgetManagerService$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(e.getLocalizedMessage());
            logger.getBuffer().commit(logMessageObtain);
            return null;
        }
    }

    public final void onUpdateProviderInfo(AppWidgetProviderInfo appWidgetProviderInfo) {
        try {
            this.$listener.onUpdateProviderInfo(appWidgetProviderInfo);
        } catch (RemoteException e) {
            Logger logger = this.this$0.logger;
            GlanceableHubWidgetManagerService$$ExternalSyntheticLambda0 glanceableHubWidgetManagerService$$ExternalSyntheticLambda0 = new GlanceableHubWidgetManagerService$$ExternalSyntheticLambda0(5);
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, glanceableHubWidgetManagerService$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(e.getLocalizedMessage());
            logger.getBuffer().commit(logMessageObtain);
        }
    }

    public final void onViewDataChanged(int i) {
        try {
            this.$listener.onViewDataChanged(i);
        } catch (RemoteException e) {
            Logger logger = this.this$0.logger;
            GlanceableHubWidgetManagerService$$ExternalSyntheticLambda0 glanceableHubWidgetManagerService$$ExternalSyntheticLambda0 = new GlanceableHubWidgetManagerService$$ExternalSyntheticLambda0(6);
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, glanceableHubWidgetManagerService$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(e.getLocalizedMessage());
            logger.getBuffer().commit(logMessageObtain);
        }
    }

    public final void updateAppWidget(RemoteViews remoteViews) {
        try {
            this.$listener.updateAppWidget(remoteViews);
        } catch (RemoteException e) {
            Logger logger = this.this$0.logger;
            GlanceableHubWidgetManagerService$$ExternalSyntheticLambda0 glanceableHubWidgetManagerService$$ExternalSyntheticLambda0 = new GlanceableHubWidgetManagerService$$ExternalSyntheticLambda0(3);
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, glanceableHubWidgetManagerService$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(e.getLocalizedMessage());
            logger.getBuffer().commit(logMessageObtain);
        }
    }

    public final void updateAppWidgetDeferred(String str, int i) {
        try {
            this.$listener.updateAppWidgetDeferred(str, i);
        } catch (RemoteException e) {
            Logger logger = this.this$0.logger;
            GlanceableHubWidgetManagerService$$ExternalSyntheticLambda0 glanceableHubWidgetManagerService$$ExternalSyntheticLambda0 = new GlanceableHubWidgetManagerService$$ExternalSyntheticLambda0(7);
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, glanceableHubWidgetManagerService$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(e.getLocalizedMessage());
            logger.getBuffer().commit(logMessageObtain);
        }
    }
}
