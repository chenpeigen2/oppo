package com.android.systemui.communal.widgets;

import android.appwidget.AppWidgetHostView;
import android.appwidget.AppWidgetProviderInfo;
import android.content.Context;
import android.graphics.Rect;
import com.android.systemui.animation.LaunchableView;
import com.android.systemui.animation.LaunchableViewDelegate;
import java.lang.invoke.VarHandle;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SmartspaceAppWidgetHostView extends AppWidgetHostView implements LaunchableView {
    private final LaunchableViewDelegate launchableViewDelegate;

    /* renamed from: $r8$lambda$F3-Mh89VSXE3NzNehwPBvfy3TWk, reason: not valid java name */
    public static Unit m5680$r8$lambda$F3Mh89VSXE3NzNehwPBvfy3TWk(SmartspaceAppWidgetHostView smartspaceAppWidgetHostView, int i) {
        super.setVisibility(i);
        return Unit.INSTANCE;
    }

    public SmartspaceAppWidgetHostView(Context context) {
        super(context);
        SmartspaceAppWidgetHostView$$ExternalSyntheticLambda0 smartspaceAppWidgetHostView$$ExternalSyntheticLambda0 = new SmartspaceAppWidgetHostView$$ExternalSyntheticLambda0();
        smartspaceAppWidgetHostView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.launchableViewDelegate = new LaunchableViewDelegate(this, smartspaceAppWidgetHostView$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.animation.LaunchableView
    public /* bridge */ /* synthetic */ Rect getPaddingForLaunchAnimation() {
        return super.getPaddingForLaunchAnimation();
    }

    @Override // android.appwidget.AppWidgetHostView
    public void setAppWidget(int i, AppWidgetProviderInfo appWidgetProviderInfo) {
        super.setAppWidget(i, appWidgetProviderInfo);
        setPadding(0, 0, 0, 0);
    }

    @Override // com.android.systemui.animation.LaunchableView
    public void setShouldBlockVisibilityChanges(boolean z) {
        this.launchableViewDelegate.setShouldBlockVisibilityChanges(z);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        this.launchableViewDelegate.setVisibility(i);
    }
}
