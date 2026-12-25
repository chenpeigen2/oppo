package com.google.android.setupdesign.data;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.setupcompat.restore.restoreprogress.IRestoreProgressService;
import com.google.android.setupcompat.util.Logger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class RestoreProgressRepository {
    public static final String SERVICE_PACKAGE = "com.google.android.apps.restore";
    private final Context context;
    private final AtomicReference<IRestoreProgressService> currentService = new AtomicReference<>(null);
    private final Flow progressUiDataFlow;
    private final Flow serviceFlow;
    public static final Companion Companion = new Companion();
    private static final Logger logger = new Logger("RestoreProgressRepository");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public RestoreProgressRepository(Context context) {
        this.context = context;
        Flow flowCallbackFlow = FlowKt.callbackFlow(new RestoreProgressRepository$serviceFlow$1(this, null));
        this.serviceFlow = flowCallbackFlow;
        this.progressUiDataFlow = FlowKt.retryWhen(FlowKt.transformLatest(flowCallbackFlow, new RestoreProgressRepository$special$$inlined$flatMapLatest$1(this, null)), new RestoreProgressRepository$progressUiDataFlow$2(4, null));
    }

    public final Flow getProgressUiDataFlow() {
        return this.progressUiDataFlow;
    }

    public final Object notifyProgressIndicatorClicked(Continuation continuation) {
        IRestoreProgressService iRestoreProgressService = this.currentService.get();
        if (iRestoreProgressService == null) {
            logger.w("Cannot notify service of progress indicator click, service is not connected");
            return Unit.INSTANCE;
        }
        try {
            iRestoreProgressService.notifyProgressIndicatorClicked();
            logger.atDebug("Notified service of progress indicator click");
        } catch (RemoteException e) {
            logger.e("Failed to notify service of progress indicator click", e);
        }
        return Unit.INSTANCE;
    }

    public final Object notifyTooltipShown(Continuation continuation) {
        IRestoreProgressService iRestoreProgressService = this.currentService.get();
        if (iRestoreProgressService == null) {
            logger.w("Cannot notify service of tooltip shown, service is not connected");
            return Unit.INSTANCE;
        }
        try {
            iRestoreProgressService.notifyTooltipShown();
            logger.atDebug("Notified service of tooltip shown");
        } catch (RemoteException e) {
            logger.e("Failed to notify service of tooltip shown", e);
        }
        return Unit.INSTANCE;
    }
}
