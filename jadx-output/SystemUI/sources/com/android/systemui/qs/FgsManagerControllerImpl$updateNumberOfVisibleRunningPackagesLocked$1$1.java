package com.android.systemui.qs;

import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.qs.FgsManagerController;
import com.android.systemui.qs.footer.data.repository.ForegroundServicesRepositoryImpl$foregroundServicesCount$1$listener$1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FgsManagerControllerImpl$updateNumberOfVisibleRunningPackagesLocked$1$1 implements Runnable {
    public /* synthetic */ FgsManagerController.OnNumberOfPackagesChangedListener $it;
    public /* synthetic */ int $num;

    @Override // java.lang.Runnable
    public final void run() {
        FgsManagerController.OnNumberOfPackagesChangedListener onNumberOfPackagesChangedListener = this.$it;
        int i = this.$num;
        ChannelExt.INSTANCE.trySendWithFailureLogging(((ForegroundServicesRepositoryImpl$foregroundServicesCount$1$listener$1) onNumberOfPackagesChangedListener).$$this$conflatedCallbackFlow, Integer.valueOf(i), "ForegroundServicesRepositoryImpl", "updated state");
    }
}
