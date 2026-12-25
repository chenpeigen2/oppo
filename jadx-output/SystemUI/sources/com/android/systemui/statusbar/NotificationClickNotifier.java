package com.android.systemui.statusbar;

import android.app.Notification;
import android.os.RemoteException;
import com.android.internal.statusbar.IStatusBarService;
import com.android.internal.statusbar.NotificationVisibility;
import com.android.systemui.util.Assert;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationClickNotifier {
    private final Executor backgroundExecutor;
    private final IStatusBarService barService;
    private final List<NotificationInteractionListener> listeners = new ArrayList();
    private final Executor mainExecutor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.NotificationClickNotifier$onNotificationActionClick$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Notification.Action $action;
        public /* synthetic */ int $actionIndex;
        public /* synthetic */ boolean $generatedByAssistant;
        public /* synthetic */ String $key;
        public /* synthetic */ NotificationVisibility $visibility;
        public /* synthetic */ NotificationClickNotifier this$0;

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.this$0.getBarService().onNotificationActionClick(this.$key, this.$actionIndex, this.$action, this.$visibility, this.$generatedByAssistant);
            } catch (RemoteException unused) {
            }
            NotificationClickNotifier.access$notifyListenersAboutInteraction(this.this$0, this.$key);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.NotificationClickNotifier$onNotificationClick$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC16231 implements Runnable {
        public /* synthetic */ String $key;
        public /* synthetic */ NotificationClickNotifier this$0;

        @Override // java.lang.Runnable
        public final void run() {
            NotificationClickNotifier.access$notifyListenersAboutInteraction(this.this$0, this.$key);
        }
    }

    public NotificationClickNotifier(IStatusBarService iStatusBarService, Executor executor, Executor executor2) {
        this.barService = iStatusBarService;
        this.mainExecutor = executor;
        this.backgroundExecutor = executor2;
    }

    public static final void access$notifyListenersAboutInteraction(NotificationClickNotifier notificationClickNotifier, String str) {
        Iterator<NotificationInteractionListener> it = notificationClickNotifier.listeners.iterator();
        while (it.hasNext()) {
            it.next().onNotificationInteraction(str);
        }
    }

    public final void addNotificationInteractionListener(NotificationInteractionListener notificationInteractionListener) {
        Assert.isMainThread();
        this.listeners.add(notificationInteractionListener);
    }

    public final Executor getBackgroundExecutor() {
        return this.backgroundExecutor;
    }

    public final IStatusBarService getBarService() {
        return this.barService;
    }

    public final List<NotificationInteractionListener> getListeners() {
        return this.listeners;
    }

    public final Executor getMainExecutor() {
        return this.mainExecutor;
    }

    public final void onNotificationActionClick(String str, int i, Notification.Action action, NotificationVisibility notificationVisibility, boolean z) {
        Executor executor = this.backgroundExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$key = str;
        anonymousClass1.$actionIndex = i;
        anonymousClass1.$action = action;
        anonymousClass1.$visibility = notificationVisibility;
        anonymousClass1.$generatedByAssistant = z;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }

    public final void onNotificationClick(String str, NotificationVisibility notificationVisibility) {
        try {
            this.barService.onNotificationClick(str, notificationVisibility);
        } catch (RemoteException unused) {
        }
        Executor executor = this.mainExecutor;
        RunnableC16231 runnableC16231 = new RunnableC16231();
        runnableC16231.this$0 = this;
        runnableC16231.$key = str;
        VarHandle.storeStoreFence();
        executor.execute(runnableC16231);
    }

    public final void removeNotificationInteractionListener(NotificationInteractionListener notificationInteractionListener) {
        Assert.isMainThread();
        this.listeners.remove(notificationInteractionListener);
    }
}
