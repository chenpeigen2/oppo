package com.android.systemui.statusbar.notification.collection.coordinator;

import android.os.Handler;
import android.util.ArraySet;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender;
import com.android.systemui.statusbar.notification.collection.notifcollection.SelfTrackingLifetimeExtender;
import com.android.systemui.statusbar.notification.collection.render.NotifGutsViewListener;
import com.android.systemui.statusbar.notification.collection.render.NotifGutsViewManager;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class GutsCoordinator implements Coordinator, Dumpable {
    private final GutsCoordinatorLogger logger;
    private final NotifGutsViewListener mGutsListener;
    private final NotifLifetimeExtender mLifetimeExtender;
    private final Handler mMainHandler;
    private final NotifGutsViewManager notifGutsViewManager;
    private NotifLifetimeExtender.OnEndLifetimeExtensionCallback onEndLifetimeExtensionCallback;
    private final ArraySet<String> notifsWithOpenGuts = new ArraySet<>();
    private final ArraySet<String> notifsExtendingLifetime = new ArraySet<>();
    private final GutsOpenExtender gutsOpenExtender = new GutsOpenExtender();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class GutsOpenExtender extends SelfTrackingLifetimeExtender {
        public GutsOpenExtender() {
            super("GutsCoordinator", "GutsOpen", false, GutsCoordinator.this.mMainHandler);
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.SelfTrackingLifetimeExtender
        public boolean queryShouldExtendLifetime(NotificationEntry notificationEntry) {
            return GutsCoordinator.access$isCurrentlyShowingGuts(GutsCoordinator.this, notificationEntry);
        }
    }

    public GutsCoordinator(NotifGutsViewManager notifGutsViewManager, GutsCoordinatorLogger gutsCoordinatorLogger, Handler handler, DumpManager dumpManager) {
        this.notifGutsViewManager = notifGutsViewManager;
        this.logger = gutsCoordinatorLogger;
        this.mMainHandler = handler;
        dumpManager.registerDumpable(this);
        GutsCoordinator$mLifetimeExtender$1 gutsCoordinator$mLifetimeExtender$1 = new GutsCoordinator$mLifetimeExtender$1();
        gutsCoordinator$mLifetimeExtender$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mLifetimeExtender = gutsCoordinator$mLifetimeExtender$1;
        GutsCoordinator$mGutsListener$1 gutsCoordinator$mGutsListener$1 = new GutsCoordinator$mGutsListener$1();
        gutsCoordinator$mGutsListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mGutsListener = gutsCoordinator$mGutsListener$1;
    }

    public static final void access$closeGutsAndEndLifetimeExtension(GutsCoordinator gutsCoordinator, EntryAdapter entryAdapter) {
        gutsCoordinator.notifsWithOpenGuts.remove(entryAdapter.getKey());
        if (gutsCoordinator.notifsExtendingLifetime.remove(entryAdapter.getKey())) {
            entryAdapter.endLifetimeExtension(gutsCoordinator.onEndLifetimeExtensionCallback, gutsCoordinator.mLifetimeExtender);
        }
    }

    public static final boolean access$isCurrentlyShowingGuts(GutsCoordinator gutsCoordinator, NotificationEntry notificationEntry) {
        return gutsCoordinator.notifsWithOpenGuts.contains(notificationEntry.getKey());
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public void attach(NotifPipeline notifPipeline) {
        this.notifGutsViewManager.setGutsListener(this.mGutsListener);
        notifPipeline.addNotificationLifetimeExtender(this.mLifetimeExtender);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x006e, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0077, code lost:
    
        throw r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007b, code lost:
    
        throw r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0031, code lost:
    
        r3 = move-exception;
     */
    @Override // com.android.systemui.Dumpable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void dump(java.io.PrintWriter r4, java.lang.String[] r5) {
        /*
            r3 = this;
            java.lang.String r5 = ": "
            android.util.IndentingPrintWriter r4 = com.android.systemui.util.DumpUtilsKt.asIndenting(r4)
            r4.increaseIndent()
            java.lang.String r0 = "notifsWithOpenGuts"
            android.util.ArraySet<java.lang.String> r1 = r3.notifsWithOpenGuts     // Catch: java.lang.Throwable -> L6e
            java.io.PrintWriter r0 = r4.append(r0)     // Catch: java.lang.Throwable -> L6e
            java.io.PrintWriter r0 = r0.append(r5)     // Catch: java.lang.Throwable -> L6e
            int r2 = r1.size()     // Catch: java.lang.Throwable -> L6e
            r0.println(r2)     // Catch: java.lang.Throwable -> L6e
            r4.increaseIndent()     // Catch: java.lang.Throwable -> L6e
            java.util.Iterator r0 = r1.iterator()     // Catch: java.lang.Throwable -> L31
        L23:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L31
            if (r1 == 0) goto L33
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L31
            r4.println(r1)     // Catch: java.lang.Throwable -> L31
            goto L23
        L31:
            r3 = move-exception
            goto L74
        L33:
            r4.decreaseIndent()     // Catch: java.lang.Throwable -> L6e
            java.lang.String r0 = "notifsExtendingLifetime"
            android.util.ArraySet<java.lang.String> r1 = r3.notifsExtendingLifetime     // Catch: java.lang.Throwable -> L6e
            java.io.PrintWriter r0 = r4.append(r0)     // Catch: java.lang.Throwable -> L6e
            java.io.PrintWriter r5 = r0.append(r5)     // Catch: java.lang.Throwable -> L6e
            int r0 = r1.size()     // Catch: java.lang.Throwable -> L6e
            r5.println(r0)     // Catch: java.lang.Throwable -> L6e
            r4.increaseIndent()     // Catch: java.lang.Throwable -> L6e
            java.util.Iterator r5 = r1.iterator()     // Catch: java.lang.Throwable -> L5e
        L50:
            boolean r0 = r5.hasNext()     // Catch: java.lang.Throwable -> L5e
            if (r0 == 0) goto L60
            java.lang.Object r0 = r5.next()     // Catch: java.lang.Throwable -> L5e
            r4.println(r0)     // Catch: java.lang.Throwable -> L5e
            goto L50
        L5e:
            r3 = move-exception
            goto L70
        L60:
            r4.decreaseIndent()     // Catch: java.lang.Throwable -> L6e
            java.lang.String r5 = "onEndLifetimeExtensionCallback"
            com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender$OnEndLifetimeExtensionCallback r3 = r3.onEndLifetimeExtensionCallback     // Catch: java.lang.Throwable -> L6e
            com.android.systemui.util.DumpUtilsKt.println(r4, r5, r3)     // Catch: java.lang.Throwable -> L6e
            r4.decreaseIndent()
            return
        L6e:
            r3 = move-exception
            goto L78
        L70:
            r4.decreaseIndent()     // Catch: java.lang.Throwable -> L6e
            throw r3     // Catch: java.lang.Throwable -> L6e
        L74:
            r4.decreaseIndent()     // Catch: java.lang.Throwable -> L6e
            throw r3     // Catch: java.lang.Throwable -> L6e
        L78:
            r4.decreaseIndent()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.collection.coordinator.GutsCoordinator.dump(java.io.PrintWriter, java.lang.String[]):void");
    }
}
