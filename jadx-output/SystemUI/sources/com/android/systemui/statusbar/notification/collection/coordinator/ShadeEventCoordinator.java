package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener;
import com.android.systemui.statusbar.notification.collection.render.NotifShadeEventSource;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.Executor;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ShadeEventCoordinator implements Coordinator, NotifShadeEventSource {
    public boolean mEntryRemoved;
    public boolean mEntryRemovedByUser;
    private final ShadeEventCoordinatorLogger mLogger;
    private final Executor mMainExecutor;
    private final ShadeEventCoordinator$mNotifCollectionListener$1 mNotifCollectionListener;
    private Runnable mNotifRemovedByUserCallback;
    private Runnable mShadeEmptiedCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.ShadeEventCoordinator$attach$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final /* synthetic */ class AnonymousClass1 implements OnBeforeRenderListListener {
        public /* synthetic */ ShadeEventCoordinator $tmp0;

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener
        public final void onBeforeRenderList(List list) {
            ShadeEventCoordinator.access$onBeforeRenderList(this.$tmp0, list);
        }
    }

    public ShadeEventCoordinator(Executor executor, ShadeEventCoordinatorLogger shadeEventCoordinatorLogger) {
        this.mMainExecutor = executor;
        this.mLogger = shadeEventCoordinatorLogger;
        ShadeEventCoordinator$mNotifCollectionListener$1 shadeEventCoordinator$mNotifCollectionListener$1 = new ShadeEventCoordinator$mNotifCollectionListener$1();
        shadeEventCoordinator$mNotifCollectionListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mNotifCollectionListener = shadeEventCoordinator$mNotifCollectionListener$1;
    }

    public static final void access$onBeforeRenderList(ShadeEventCoordinator shadeEventCoordinator, List list) {
        if (shadeEventCoordinator.mEntryRemoved && list.isEmpty()) {
            shadeEventCoordinator.mLogger.logShadeEmptied();
            Runnable runnable = shadeEventCoordinator.mShadeEmptiedCallback;
            if (runnable != null) {
                shadeEventCoordinator.mMainExecutor.execute(runnable);
            }
        }
        if (shadeEventCoordinator.mEntryRemoved && shadeEventCoordinator.mEntryRemovedByUser) {
            shadeEventCoordinator.mLogger.logNotifRemovedByUser();
            Runnable runnable2 = shadeEventCoordinator.mNotifRemovedByUserCallback;
            if (runnable2 != null) {
                shadeEventCoordinator.mMainExecutor.execute(runnable2);
            }
        }
        shadeEventCoordinator.mEntryRemoved = false;
        shadeEventCoordinator.mEntryRemovedByUser = false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public void attach(NotifPipeline notifPipeline) {
        notifPipeline.addCollectionListener(this.mNotifCollectionListener);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$tmp0 = this;
        VarHandle.storeStoreFence();
        notifPipeline.addOnBeforeRenderListListener(anonymousClass1);
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NotifShadeEventSource
    public void setNotifRemovedByUserCallback(Runnable runnable) {
        if (this.mNotifRemovedByUserCallback == null) {
            this.mNotifRemovedByUserCallback = runnable;
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("mNotifRemovedByUserCallback already set");
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NotifShadeEventSource
    public void setShadeEmptiedCallback(Runnable runnable) {
        if (this.mShadeEmptiedCallback == null) {
            this.mShadeEmptiedCallback = runnable;
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("mShadeEmptiedCallback already set");
        }
    }
}
