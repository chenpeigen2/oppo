package com.android.systemui.statusbar.notification.row;

import com.android.systemui.DependencyEx;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.Flags;
import com.android.systemui.statusbar.notification.row.icon.NotificationRowIconViewInflaterFactory;
import java.util.Set;
import javax.inject.Provider;
import kotlin.collections.SetsKt__SetsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotifRemoteViewsFactoryContainerImpl implements NotifRemoteViewsFactoryContainer {
    private final Set<NotifRemoteViewsFactory> factories;
    private OplusNotifRemoteViewsFactoryContainerEx notifRemoteViewsFactoryContainerEx;

    /* JADX WARN: Multi-variable type inference failed */
    public NotifRemoteViewsFactoryContainerImpl(FeatureFlags featureFlags, PrecomputedTextViewFactory precomputedTextViewFactory, BigPictureLayoutInflaterFactory bigPictureLayoutInflaterFactory, NotificationOptimizedLinearLayoutFactory notificationOptimizedLinearLayoutFactory, Provider provider, NotificationRowIconViewInflaterFactory notificationRowIconViewInflaterFactory) {
        if (this.notifRemoteViewsFactoryContainerEx == null) {
            this.notifRemoteViewsFactoryContainerEx = (OplusNotifRemoteViewsFactoryContainerEx) DependencyEx.sDependency.createNewInstance(OplusNotifRemoteViewsFactoryContainerEx.class);
        }
        this.notifRemoteViewsFactoryContainerEx = this.notifRemoteViewsFactoryContainerEx;
        Set setCreateSetBuilder = SetsKt__SetsJVMKt.createSetBuilder();
        setCreateSetBuilder.add(precomputedTextViewFactory);
        if (featureFlags.isEnabled(Flags.BIGPICTURE_NOTIFICATION_LAZY_LOADING)) {
            setCreateSetBuilder.add(bigPictureLayoutInflaterFactory);
        }
        setCreateSetBuilder.add(notificationOptimizedLinearLayoutFactory);
        setCreateSetBuilder.add(provider.get());
        setCreateSetBuilder.add(notificationRowIconViewInflaterFactory);
        OplusNotifRemoteViewsFactoryContainerEx oplusNotifRemoteViewsFactoryContainerEx = this.notifRemoteViewsFactoryContainerEx;
        if (oplusNotifRemoteViewsFactoryContainerEx != 0) {
            oplusNotifRemoteViewsFactoryContainerEx.addExtraFactory(setCreateSetBuilder);
        }
        this.factories = SetsKt__SetsJVMKt.build(setCreateSetBuilder);
    }

    @Override // com.android.systemui.statusbar.notification.row.NotifRemoteViewsFactoryContainer
    public Set<NotifRemoteViewsFactory> getFactories() {
        return this.factories;
    }

    public final OplusNotifRemoteViewsFactoryContainerEx getNotifRemoteViewsFactoryContainerEx() {
        return this.notifRemoteViewsFactoryContainerEx;
    }

    public final void setNotifRemoteViewsFactoryContainerEx(OplusNotifRemoteViewsFactoryContainerEx oplusNotifRemoteViewsFactoryContainerEx) {
        this.notifRemoteViewsFactoryContainerEx = oplusNotifRemoteViewsFactoryContainerEx;
    }
}
