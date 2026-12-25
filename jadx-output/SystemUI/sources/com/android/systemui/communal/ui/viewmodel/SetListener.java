package com.android.systemui.communal.ui.viewmodel;

import android.appwidget.AppWidgetHost;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SetListener implements Request {
    public final int appWidgetId;
    private final AppWidgetHost.AppWidgetHostListener listener;

    public SetListener(int i, AppWidgetHost.AppWidgetHostListener appWidgetHostListener) {
        this.appWidgetId = i;
        this.listener = appWidgetHostListener;
    }

    public final AppWidgetHost.AppWidgetHostListener component2() {
        return this.listener;
    }

    public final SetListener copy(int i, AppWidgetHost.AppWidgetHostListener appWidgetHostListener) {
        return new SetListener(i, appWidgetHostListener);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SetListener)) {
            return false;
        }
        SetListener setListener = (SetListener) obj;
        return this.appWidgetId == setListener.appWidgetId && Intrinsics.areEqual(this.listener, setListener.listener);
    }

    public final int getAppWidgetId() {
        return this.appWidgetId;
    }

    public final AppWidgetHost.AppWidgetHostListener getListener() {
        return this.listener;
    }

    public final int hashCode() {
        return this.listener.hashCode() + (Integer.hashCode(this.appWidgetId) * 31);
    }

    public String toString() {
        return "SetListener(appWidgetId=" + this.appWidgetId + ", listener=" + this.listener + ")";
    }
}
