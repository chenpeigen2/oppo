package com.android.systemui.communal.util;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Intent;
import android.util.Pair;
import android.view.View;
import android.widget.RemoteViews;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.widgets.CommunalTransitionAnimatorController;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class InteractionHandlerDelegate implements RemoteViews.InteractionHandler {
    private final CommunalSceneInteractor communalSceneInteractor;
    private final CommunalTransitionAnimatorController.Factory controllerFactory;
    private final Function1 findViewToAnimate;
    private final IntentStarter intentStarter;
    private final Logger logger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface IntentStarter {
        boolean startActivity(PendingIntent pendingIntent, Intent intent, ActivityOptions activityOptions, ActivityTransitionAnimator.Controller controller);

        default boolean startPendingIntent(View view, PendingIntent pendingIntent, Intent intent, ActivityOptions activityOptions) {
            return RemoteViews.startPendingIntent(view, pendingIntent, new Pair(intent, activityOptions));
        }
    }

    public InteractionHandlerDelegate(CommunalSceneInteractor communalSceneInteractor, CommunalTransitionAnimatorController.Factory factory, Function1 function1, IntentStarter intentStarter, Logger logger) {
        this.communalSceneInteractor = communalSceneInteractor;
        this.controllerFactory = factory;
        this.findViewToAnimate = function1;
        this.intentStarter = intentStarter;
        this.logger = logger;
    }

    public boolean onInteraction(View view, PendingIntent pendingIntent, RemoteViews.RemoteResponse remoteResponse) {
        View view2;
        ActivityTransitionAnimator.Controller controllerFromView$default;
        View view3 = view;
        Logger logger = this.logger;
        CommunalTransitionAnimatorController communalTransitionAnimatorControllerCreate = null;
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, new InteractionHandlerDelegate$$ExternalSyntheticLambda0(), null);
        logMessageObtain.setStr1(pendingIntent.isActivity() ? "activity" : pendingIntent.isBroadcast() ? "broadcast" : pendingIntent.isForegroundService() ? "fgService" : pendingIntent.isService() ? "service" : "unknown");
        logMessageObtain.setStr2(pendingIntent.getCreatorPackage());
        logger.getBuffer().commit(logMessageObtain);
        Pair launchOptions = remoteResponse.getLaunchOptions(view3);
        launchOptions.getClass();
        Intent intent = (Intent) launchOptions.first;
        ActivityOptions activityOptions = (ActivityOptions) launchOptions.second;
        Object parent = view3;
        if (!pendingIntent.isActivity()) {
            IntentStarter intentStarter = this.intentStarter;
            intent.getClass();
            activityOptions.getClass();
            return intentStarter.startPendingIntent(view3, pendingIntent, intent, activityOptions);
        }
        while (true) {
            if (!(parent instanceof View)) {
                view2 = null;
                break;
            }
            if (((Boolean) this.findViewToAnimate.invoke(parent)).booleanValue()) {
                view2 = (View) parent;
                break;
            }
            parent = ((View) parent).getParent();
        }
        if (view2 != null && (controllerFromView$default = ActivityTransitionAnimator.Controller.Companion.fromView$default(ActivityTransitionAnimator.Controller.Companion, view2, null, null, null, null, 62)) != null) {
            this.communalSceneInteractor.setIsLaunchingWidget(true);
            communalTransitionAnimatorControllerCreate = this.controllerFactory.create(controllerFromView$default);
        }
        IntentStarter intentStarter2 = this.intentStarter;
        intent.getClass();
        activityOptions.getClass();
        return intentStarter2.startActivity(pendingIntent, intent, activityOptions, communalTransitionAnimatorControllerCreate);
    }
}
