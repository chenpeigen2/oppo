package com.android.systemui.communal.smartspace;

import android.app.PendingIntent;
import android.view.View;
import android.widget.RemoteViews;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.util.InteractionHandlerDelegate;
import com.android.systemui.communal.widgets.CommunalTransitionAnimatorController;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.plugins.ActivityStarter;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SmartspaceInteractionHandler implements RemoteViews.InteractionHandler {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "SmartspaceInteractionHandler";
    private final ActivityStarter activityStarter;
    private final InteractionHandlerDelegate delegate;
    private final LogBuffer logBuffer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public SmartspaceInteractionHandler(ActivityStarter activityStarter, CommunalSceneInteractor communalSceneInteractor, LogBuffer logBuffer, CommunalTransitionAnimatorController.Factory factory) {
        this.activityStarter = activityStarter;
        this.logBuffer = logBuffer;
        SmartspaceInteractionHandler$$ExternalSyntheticLambda0 smartspaceInteractionHandler$$ExternalSyntheticLambda0 = new SmartspaceInteractionHandler$$ExternalSyntheticLambda0();
        SmartspaceInteractionHandler$delegate$2 smartspaceInteractionHandler$delegate$2 = new SmartspaceInteractionHandler$delegate$2();
        smartspaceInteractionHandler$delegate$2.this$0 = this;
        VarHandle.storeStoreFence();
        this.delegate = new InteractionHandlerDelegate(communalSceneInteractor, factory, smartspaceInteractionHandler$$ExternalSyntheticLambda0, smartspaceInteractionHandler$delegate$2, new Logger(logBuffer, TAG));
    }

    public final LogBuffer getLogBuffer() {
        return this.logBuffer;
    }

    public boolean onInteraction(View view, PendingIntent pendingIntent, RemoteViews.RemoteResponse remoteResponse) {
        return this.delegate.onInteraction(view, pendingIntent, remoteResponse);
    }
}
