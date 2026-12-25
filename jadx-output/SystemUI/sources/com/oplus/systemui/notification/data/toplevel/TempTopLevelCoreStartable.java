package com.oplus.systemui.notification.data.toplevel;

import com.android.systemui.CoreStartable;
import com.android.systemui.DependencyEx;
import com.android.systemui.InitController;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.VisualStabilityCoordinatorEx;
import com.android.systemui.statusbar.notification.collection.provider.VisualStabilityProvider;
import com.android.systemui.util.time.SystemClock;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class TempTopLevelCoreStartable implements CoreStartable {
    public static final Companion Companion = new Companion();
    private final SystemClock clock;
    private final InitController initController;
    private final TempTopLevelCoreStartable$limiterPromoter$1 limiterPromoter = new TempTopLevelCoreStartable$limiterPromoter$1(this);
    private final NotifPipeline pipeline;
    private VisualStabilityCoordinatorEx visualStabilityCoordinatorEx;
    private final VisualStabilityProvider visualStabilityProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.data.toplevel.TempTopLevelCoreStartable$start$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ TempTopLevelCoreStartable this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.pipeline.addPromoter(this.this$0.limiterPromoter);
        }
    }

    public TempTopLevelCoreStartable(NotifPipeline notifPipeline, InitController initController, VisualStabilityProvider visualStabilityProvider, SystemClock systemClock) {
        this.pipeline = notifPipeline;
        this.initController = initController;
        this.visualStabilityProvider = visualStabilityProvider;
        this.clock = systemClock;
    }

    public final VisualStabilityCoordinatorEx getVisualStabilityCoordinatorEx() {
        return this.visualStabilityCoordinatorEx;
    }

    public final void setVisualStabilityCoordinatorEx(VisualStabilityCoordinatorEx visualStabilityCoordinatorEx) {
        this.visualStabilityCoordinatorEx = visualStabilityCoordinatorEx;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.visualStabilityCoordinatorEx = (VisualStabilityCoordinatorEx) DependencyEx.sDependency.getDependency(VisualStabilityCoordinatorEx.class);
        InitController initController = this.initController;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        initController.addPostInitTask(anonymousClass1);
    }
}
