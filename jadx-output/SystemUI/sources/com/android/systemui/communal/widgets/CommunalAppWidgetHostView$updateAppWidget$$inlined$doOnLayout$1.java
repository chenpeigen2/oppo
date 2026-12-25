package com.android.systemui.communal.widgets;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalAppWidgetHostView$updateAppWidget$$inlined$doOnLayout$1 implements View.OnLayoutChangeListener {
    public /* synthetic */ CommunalAppWidgetHostView this$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        view.removeOnLayoutChangeListener(this);
        CommunalAppWidgetHostView communalAppWidgetHostView = this.this$0;
        super/*android.appwidget.AppWidgetHostView*/.updateAppWidget(communalAppWidgetHostView.pendingRemoteViews);
        this.this$0.pendingRemoteViews = null;
        this.this$0.pendingUpdate = false;
    }
}
