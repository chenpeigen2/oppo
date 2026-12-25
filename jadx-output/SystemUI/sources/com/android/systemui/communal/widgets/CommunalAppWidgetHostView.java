package com.android.systemui.communal.widgets;

import android.app.PendingIntent;
import android.appwidget.AppWidgetHostView;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.Context;
import android.content.pm.LauncherActivityInfo;
import android.content.pm.LauncherApps;
import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.RemoteViews;
import com.android.systemui.animation.LaunchableView;
import com.android.systemui.animation.LaunchableViewDelegate;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalAppWidgetHostView extends AppWidgetHostView implements LaunchableView {
    private final ViewOutlineProvider cornerRadiusEnforcementOutline;
    public float enforcedCornerRadius;
    private Rect enforcedRectangle;
    private final RemoteViews.InteractionHandler interactionHandler;
    private final LaunchableViewDelegate launchableViewDelegate;
    private RemoteViews pendingRemoteViews;
    public boolean pendingUpdate;

    /* renamed from: $r8$lambda$wW_G4OKMSSO4Q22rQJ_KEB-XCZk, reason: not valid java name */
    public static Unit m5678$r8$lambda$wW_G4OKMSSO4Q22rQJ_KEBXCZk(CommunalAppWidgetHostView communalAppWidgetHostView, int i) {
        super.setVisibility(i);
        return Unit.INSTANCE;
    }

    public CommunalAppWidgetHostView(Context context, RemoteViews.InteractionHandler interactionHandler) {
        super(context, interactionHandler);
        this.interactionHandler = interactionHandler;
        CommunalAppWidgetHostView$$ExternalSyntheticLambda0 communalAppWidgetHostView$$ExternalSyntheticLambda0 = new CommunalAppWidgetHostView$$ExternalSyntheticLambda0();
        communalAppWidgetHostView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.launchableViewDelegate = new LaunchableViewDelegate(this, communalAppWidgetHostView$$ExternalSyntheticLambda0);
        this.enforcedCornerRadius = RoundedCornerEnforcement.INSTANCE.computeEnforcedRadius(context);
        this.enforcedRectangle = new Rect();
        this.cornerRadiusEnforcementOutline = new ViewOutlineProvider() { // from class: com.android.systemui.communal.widgets.CommunalAppWidgetHostView$cornerRadiusEnforcementOutline$1
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                if (this.this$0.getEnforcedRectangle().isEmpty() || this.this$0.getEnforcedCornerRadius() <= 0.0f) {
                    outline.setEmpty();
                } else {
                    outline.setRoundRect(this.this$0.getEnforcedRectangle(), this.this$0.getEnforcedCornerRadius());
                }
            }
        };
    }

    public final float getEnforcedCornerRadius() {
        return this.enforcedCornerRadius;
    }

    public final Rect getEnforcedRectangle() {
        return this.enforcedRectangle;
    }

    @Override // com.android.systemui.animation.LaunchableView
    public /* bridge */ /* synthetic */ Rect getPaddingForLaunchAnimation() {
        return super.getPaddingForLaunchAnimation();
    }

    public void onDefaultViewClicked(View view) {
        LauncherApps launcherApps;
        List<LauncherActivityInfo> activityList;
        LauncherActivityInfo launcherActivityInfo;
        PendingIntent mainActivityLaunchIntent;
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(getContext());
        if (appWidgetManager != null) {
            appWidgetManager.noteAppWidgetTapped(getAppWidgetId());
        }
        if (getAppWidgetInfo() == null || (activityList = (launcherApps = (LauncherApps) getContext().getSystemService(LauncherApps.class)).getActivityList(getAppWidgetInfo().provider.getPackageName(), getAppWidgetInfo().getProfile())) == null || (launcherActivityInfo = (LauncherActivityInfo) CollectionsKt___CollectionsKt.getOrNull(activityList, 0)) == null || (mainActivityLaunchIntent = launcherApps.getMainActivityLaunchIntent(launcherActivityInfo.getComponentName(), null, launcherActivityInfo.getUser())) == null) {
            return;
        }
        this.interactionHandler.onInteraction(view, mainActivityLaunchIntent, RemoteViews.RemoteResponse.fromPendingIntent(mainActivityLaunchIntent));
    }

    @Override // android.appwidget.AppWidgetHostView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.enforcedCornerRadius <= 0.0f) {
            setOutlineProvider(ViewOutlineProvider.BACKGROUND);
            setClipToOutline(false);
            return;
        }
        RoundedCornerEnforcement roundedCornerEnforcement = RoundedCornerEnforcement.INSTANCE;
        View viewFindBackground = roundedCornerEnforcement.findBackground(this);
        if (viewFindBackground == null || roundedCornerEnforcement.hasAppWidgetOptedOut(this, viewFindBackground)) {
            setOutlineProvider(ViewOutlineProvider.BACKGROUND);
            setClipToOutline(false);
        } else {
            roundedCornerEnforcement.computeRoundedRectangle(this, viewFindBackground, this.enforcedRectangle);
            setOutlineProvider(this.cornerRadiusEnforcementOutline);
            setClipToOutline(true);
            invalidateOutline();
        }
    }

    @Override // android.appwidget.AppWidgetHostView
    public void setAppWidget(int i, AppWidgetProviderInfo appWidgetProviderInfo) {
        super.setAppWidget(i, appWidgetProviderInfo);
        setPadding(0, 0, 0, 0);
    }

    public final void setEnforcedCornerRadius(float f) {
        this.enforcedCornerRadius = f;
    }

    public final void setEnforcedRectangle(Rect rect) {
        this.enforcedRectangle = rect;
    }

    @Override // com.android.systemui.animation.LaunchableView
    public void setShouldBlockVisibilityChanges(boolean z) {
        this.launchableViewDelegate.setShouldBlockVisibilityChanges(z);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        this.launchableViewDelegate.setVisibility(i);
    }

    @Override // android.appwidget.AppWidgetHostView
    public void updateAppWidget(RemoteViews remoteViews) {
        this.pendingRemoteViews = remoteViews;
        if (this.pendingUpdate) {
            return;
        }
        this.pendingUpdate = true;
        if (isLaidOut() && !isLayoutRequested()) {
            super.updateAppWidget(this.pendingRemoteViews);
            this.pendingRemoteViews = null;
            this.pendingUpdate = false;
        } else {
            CommunalAppWidgetHostView$updateAppWidget$$inlined$doOnLayout$1 communalAppWidgetHostView$updateAppWidget$$inlined$doOnLayout$1 = new CommunalAppWidgetHostView$updateAppWidget$$inlined$doOnLayout$1();
            communalAppWidgetHostView$updateAppWidget$$inlined$doOnLayout$1.this$0 = this;
            VarHandle.storeStoreFence();
            addOnLayoutChangeListener(communalAppWidgetHostView$updateAppWidget$$inlined$doOnLayout$1);
        }
    }
}
