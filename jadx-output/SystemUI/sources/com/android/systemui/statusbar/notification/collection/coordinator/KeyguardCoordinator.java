package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter;
import com.android.systemui.statusbar.notification.collection.provider.SectionHeaderVisibilityProvider;
import com.android.systemui.statusbar.notification.interruption.KeyguardNotificationVisibilityProvider;
import com.oplus.systemui.notification.tempfilter.OplusTempFilter;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardCoordinator implements Coordinator {
    public static final Companion Companion = new Companion();
    public static final String TAG = "KeyguardCoordinator";
    private final KeyguardNotificationVisibilityProvider keyguardNotificationVisibilityProvider;
    private final NotifFilter notifFilter = new NotifFilter() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.KeyguardCoordinator$notifFilter$1
        {
            super(KeyguardCoordinator.TAG);
        }

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter
        public final void isTempFilterOut() {
            this.this$0.oplusTempFilter.getClass();
        }

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter
        public final boolean shouldFilterOut(NotificationEntry notificationEntry, long j) {
            return this.this$0.keyguardNotificationVisibilityProvider.shouldHideNotification(notificationEntry);
        }
    };
    private final OplusTempFilter oplusTempFilter;
    private final SectionHeaderVisibilityProvider sectionHeaderVisibilityProvider;
    private final StatusBarStateController statusBarStateController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.KeyguardCoordinator$attach$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final /* synthetic */ class AnonymousClass1 implements Consumer {
        public /* synthetic */ KeyguardCoordinator $tmp0;

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            KeyguardCoordinator.access$invalidateListFromFilter(this.$tmp0, (String) obj);
        }
    }

    public KeyguardCoordinator(KeyguardNotificationVisibilityProvider keyguardNotificationVisibilityProvider, SectionHeaderVisibilityProvider sectionHeaderVisibilityProvider, StatusBarStateController statusBarStateController, OplusTempFilter oplusTempFilter) {
        this.keyguardNotificationVisibilityProvider = keyguardNotificationVisibilityProvider;
        this.sectionHeaderVisibilityProvider = sectionHeaderVisibilityProvider;
        this.statusBarStateController = statusBarStateController;
        this.oplusTempFilter = oplusTempFilter;
    }

    public static final void access$invalidateListFromFilter(KeyguardCoordinator keyguardCoordinator, String str) {
        keyguardCoordinator.sectionHeaderVisibilityProvider.setSectionHeadersVisible(!keyguardCoordinator.sectionHeaderVisibilityProvider.getNeverShowSectionHeaders());
        keyguardCoordinator.notifFilter.invalidateList(str);
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public void attach(NotifPipeline notifPipeline) {
        notifPipeline.addFinalizeFilter(this.notifFilter);
        KeyguardNotificationVisibilityProvider keyguardNotificationVisibilityProvider = this.keyguardNotificationVisibilityProvider;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$tmp0 = this;
        VarHandle.storeStoreFence();
        keyguardNotificationVisibilityProvider.addOnStateChangedListener(anonymousClass1);
        this.sectionHeaderVisibilityProvider.setSectionHeadersVisible(!this.sectionHeaderVisibilityProvider.getNeverShowSectionHeaders());
    }
}
