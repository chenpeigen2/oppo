package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.NotificationUtilsKt;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class HeadsUpCoordinator$mActionPressListener$1 implements Consumer {
    public /* synthetic */ HeadsUpCoordinator this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.HeadsUpCoordinator$mActionPressListener$1$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ NotificationEntry $entry;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ HeadsUpCoordinator this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    HeadsUpCoordinator headsUpCoordinator = this.this$0;
                    NotificationEntry notificationEntry = this.$entry;
                    notificationEntry.getClass();
                    HeadsUpCoordinator.access$endNotifLifetimeExtensionIfExtended(headsUpCoordinator, notificationEntry);
                    break;
                default:
                    invalidateList("headsUpAnimatingAwayEnded: " + NotificationUtilsKt.getLogKeyNonNull(this.$entry));
                    break;
            }
        }
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        NotificationEntry notificationEntry = (NotificationEntry) obj;
        this.this$0.mHeadsUpManager.setUserActionMayIndirectlyRemove(notificationEntry.getKey());
        DelayableExecutor delayableExecutor = this.this$0.mExecutor;
        HeadsUpCoordinator headsUpCoordinator = this.this$0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = headsUpCoordinator;
        anonymousClass1.$entry = notificationEntry;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(anonymousClass1);
    }
}
