package com.oplus.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.coordinator.Coordinator;
import com.android.systemui.statusbar.notification.collection.render.ShadeViewDifferEx;
import dagger.Lazy;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class VisualStabilityCoordinator implements Coordinator {
    public static final Companion Companion = new Companion();
    private static final String TAG = "VisualStabilityCoordinator";
    private final Lazy shadeViewDifferEx;
    private final VisualStabilityCoordinator$updateNotifFilter$1 updateNotifFilter = new VisualStabilityCoordinator$updateNotifFilter$1("VisualStabilityCoordinatorUpdate");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator$attach$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ VisualStabilityCoordinator this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.updateNotifFilter.invalidateList(this.this$0.updateNotifFilter.getName());
        }
    }

    public VisualStabilityCoordinator(Lazy lazy) {
        this.shadeViewDifferEx = lazy;
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public void attach(NotifPipeline notifPipeline) {
        ShadeViewDifferEx shadeViewDifferEx = (ShadeViewDifferEx) this.shadeViewDifferEx.get();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        shadeViewDifferEx.addAppUpdateListener(anonymousClass1);
        notifPipeline.addFinalizeFilter(this.updateNotifFilter);
    }
}
