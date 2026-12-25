package com.android.systemui.qs;

import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.qs.FgsManagerController;
import com.android.systemui.qs.footer.data.repository.ForegroundServicesRepositoryImpl$hasNewChanges$1$dialogDismissedEvents$1$listener$1;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FgsManagerControllerImpl$updateAppItems$4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object this$0;

    public /* synthetic */ FgsManagerControllerImpl$updateAppItems$4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((FgsManagerControllerImpl) this.this$0).appListAdapter.setData(CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.toList(((FgsManagerControllerImpl) this.this$0).runningApps.values()), new FgsManagerControllerImpl$updateAppItems$4$run$$inlined$sortedByDescending$1()));
                break;
            case 1:
                ((FgsManagerControllerImpl) this.this$0).runningApps.clear();
                break;
            default:
                ChannelExt.INSTANCE.trySendWithFailureLogging(((ForegroundServicesRepositoryImpl$hasNewChanges$1$dialogDismissedEvents$1$listener$1) ((FgsManagerController.OnDialogDismissedListener) this.this$0)).$$this$conflatedCallbackFlow, Unit.INSTANCE, "ForegroundServicesRepositoryImpl", "updated state");
                break;
        }
    }
}
