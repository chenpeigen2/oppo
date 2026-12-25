package com.android.systemui.temporarydisplay;

import com.android.internal.logging.InstanceId;
import com.android.internal.logging.InstanceIdSequence;
import com.android.internal.logging.UiEventLogger;
import com.oplus.transition.ShellContinuousTransitionController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class TemporaryViewUiEventLogger {
    private final InstanceIdSequence instanceIdSequence = new InstanceIdSequence(ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE);
    private final UiEventLogger logger;

    public TemporaryViewUiEventLogger(UiEventLogger uiEventLogger) {
        this.logger = uiEventLogger;
    }

    public final UiEventLogger getLogger() {
        return this.logger;
    }

    public final InstanceId getNewInstanceId() {
        return this.instanceIdSequence.newInstanceId();
    }

    public final void logViewAdded(InstanceId instanceId) {
        this.logger.log(TemporaryViewUiEvent.TEMPORARY_VIEW_ADDED, instanceId);
    }

    public final void logViewManuallyDismissed(InstanceId instanceId) {
        this.logger.log(TemporaryViewUiEvent.TEMPORARY_VIEW_MANUALLY_DISMISSED, instanceId);
    }
}
