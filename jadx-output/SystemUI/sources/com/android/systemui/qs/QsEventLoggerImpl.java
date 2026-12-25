package com.android.systemui.qs;

import android.annotation.NonNull;
import android.annotation.Nullable;
import com.android.internal.logging.InstanceId;
import com.android.internal.logging.InstanceIdSequence;
import com.android.internal.logging.UiEventLogger;
import com.oplus.transition.ShellContinuousTransitionController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class QsEventLoggerImpl implements QsEventLogger, UiEventLogger {
    public static final Companion Companion = new Companion();
    public final /* synthetic */ UiEventLogger $$delegate_0;
    private final InstanceIdSequence sequence = new InstanceIdSequence(ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public QsEventLoggerImpl(UiEventLogger uiEventLogger) {
        this.$$delegate_0 = uiEventLogger;
    }

    @Override // com.android.systemui.qs.QsEventLogger
    public InstanceId getNewInstanceId() {
        return this.sequence.newInstanceId();
    }

    public final InstanceIdSequence getSequence() {
        return this.sequence;
    }

    public void log(@NonNull UiEventLogger.UiEventEnum uiEventEnum) {
        this.$$delegate_0.log(uiEventEnum);
    }

    public void logWithInstanceId(@NonNull UiEventLogger.UiEventEnum uiEventEnum, int i, @Nullable String str, @Nullable InstanceId instanceId) {
        this.$$delegate_0.logWithInstanceId(uiEventEnum, i, str, instanceId);
    }

    public void logWithInstanceIdAndPosition(@NonNull UiEventLogger.UiEventEnum uiEventEnum, int i, @Nullable String str, @Nullable InstanceId instanceId, int i2) {
        this.$$delegate_0.logWithInstanceIdAndPosition(uiEventEnum, i, str, instanceId, i2);
    }

    public void logWithPosition(@NonNull UiEventLogger.UiEventEnum uiEventEnum, int i, @Nullable String str, int i2) {
        this.$$delegate_0.logWithPosition(uiEventEnum, i, str, i2);
    }

    public void log(@NonNull UiEventLogger.UiEventEnum uiEventEnum, int i, @Nullable String str) {
        this.$$delegate_0.log(uiEventEnum, i, str);
    }

    public void log(@NonNull UiEventLogger.UiEventEnum uiEventEnum, @Nullable InstanceId instanceId) {
        this.$$delegate_0.log(uiEventEnum, instanceId);
    }
}
