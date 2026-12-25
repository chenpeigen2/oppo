package androidx.compose.runtime;

import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.channels.SendChannel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SnapshotFlowManager {
    private SnapshotFlowManagerImpl managerImpl = new SingleSubscriptionSnapshotFlowManager();

    public final void dispose() {
        SnapshotFlowManagerImpl snapshotFlowManagerImpl = this.managerImpl;
        if (snapshotFlowManagerImpl == null) {
            PreconditionsKt.throwIllegalStateException("Called dispose on a manager that has been disposed of");
        }
        snapshotFlowManagerImpl.dispose$runtime();
        this.managerImpl = null;
    }

    public final void reportSnapshotFlowCancellation$runtime(SendChannel sendChannel) {
        SnapshotFlowManagerImpl snapshotFlowManagerImpl = this.managerImpl;
        if (snapshotFlowManagerImpl != null) {
            snapshotFlowManagerImpl.reportSnapshotFlowCancellation$runtime(sendChannel);
        }
    }

    public final <T> T runAndWatch$runtime(SendChannel sendChannel, Function0 function0) {
        SingleSubscriptionSnapshotFlowManager singleSubscriptionSnapshotFlowManager;
        SendChannel subscribedChannel;
        if (!(this.managerImpl != null)) {
            PreconditionsKt.throwIllegalStateException("Called runAndWatch on a manager that has been disposed of");
        }
        SnapshotFlowManagerImpl snapshotFlowManagerImpl = this.managerImpl;
        if ((snapshotFlowManagerImpl instanceof SingleSubscriptionSnapshotFlowManager) && (subscribedChannel = (singleSubscriptionSnapshotFlowManager = (SingleSubscriptionSnapshotFlowManager) snapshotFlowManagerImpl).getSubscribedChannel()) != null && !subscribedChannel.equals(sendChannel)) {
            this.managerImpl = singleSubscriptionSnapshotFlowManager.promote();
        }
        SnapshotFlowManagerImpl snapshotFlowManagerImpl2 = this.managerImpl;
        snapshotFlowManagerImpl2.getClass();
        return (T) snapshotFlowManagerImpl2.runAndWatch$runtime(sendChannel, function0);
    }
}
