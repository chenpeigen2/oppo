package com.android.systemui.communal.widgets;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Intent;
import android.view.View;
import android.widget.RemoteViews;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor;
import com.android.systemui.communal.util.InteractionHandlerDelegate;
import com.android.systemui.communal.widgets.CommunalTransitionAnimatorController;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.plugins.ActivityStarter;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class WidgetInteractionHandler implements RemoteViews.InteractionHandler {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "WidgetInteractionHandler";
    private final ActivityStarter activityStarter;
    private final CoroutineScope applicationScope;
    private final InteractionHandlerDelegate delegate;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final LogBuffer logBuffer;
    private final CoroutineContext uiBackgroundContext;
    private final WidgetTrampolineInteractor widgetTrampolineInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public WidgetInteractionHandler(CoroutineScope coroutineScope, CoroutineContext coroutineContext, ActivityStarter activityStarter, KeyguardUpdateMonitor keyguardUpdateMonitor, CommunalSceneInteractor communalSceneInteractor, WidgetTrampolineInteractor widgetTrampolineInteractor, CommunalTransitionAnimatorController.Factory factory, LogBuffer logBuffer) {
        this.applicationScope = coroutineScope;
        this.uiBackgroundContext = coroutineContext;
        this.activityStarter = activityStarter;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.widgetTrampolineInteractor = widgetTrampolineInteractor;
        this.logBuffer = logBuffer;
        WidgetInteractionHandler$$ExternalSyntheticLambda0 widgetInteractionHandler$$ExternalSyntheticLambda0 = new WidgetInteractionHandler$$ExternalSyntheticLambda0();
        WidgetInteractionHandler$delegate$2 widgetInteractionHandler$delegate$2 = new WidgetInteractionHandler$delegate$2();
        widgetInteractionHandler$delegate$2.this$0 = this;
        VarHandle.storeStoreFence();
        this.delegate = new InteractionHandlerDelegate(communalSceneInteractor, factory, widgetInteractionHandler$$ExternalSyntheticLambda0, widgetInteractionHandler$delegate$2, new Logger(logBuffer, TAG));
    }

    public static final void access$startActivityIntent(WidgetInteractionHandler widgetInteractionHandler, PendingIntent pendingIntent, Intent intent, ActivityOptions activityOptions, ActivityTransitionAnimator.Controller controller) {
        ActivityStarter activityStarter = widgetInteractionHandler.activityStarter;
        WidgetInteractionHandler$startActivityIntent$1 widgetInteractionHandler$startActivityIntent$1 = new WidgetInteractionHandler$startActivityIntent$1();
        widgetInteractionHandler$startActivityIntent$1.this$0 = widgetInteractionHandler;
        VarHandle.storeStoreFence();
        activityStarter.startPendingIntentMaybeDismissingKeyguard(pendingIntent, false, widgetInteractionHandler$startActivityIntent$1, controller, intent, activityOptions.toBundle(), null);
    }

    public final LogBuffer getLogBuffer() {
        return this.logBuffer;
    }

    public boolean onInteraction(View view, PendingIntent pendingIntent, RemoteViews.RemoteResponse remoteResponse) {
        return this.delegate.onInteraction(view, pendingIntent, remoteResponse);
    }
}
