package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener;
import com.android.systemui.statusbar.notification.collection.provider.NotificationDismissibilityProviderImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.oplus.systemui.notification.mcs.NotificationDismissibilityProviderExt;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DismissibilityCoordinator implements Coordinator {
    private final KeyguardStateController keyguardStateController;
    private final NotificationDismissibilityProviderImpl provider;
    private final NotificationDismissibilityProviderExt providerExt = (NotificationDismissibilityProviderExt) DependencyEx.sDependency.getDependency(NotificationDismissibilityProviderExt.class);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.DismissibilityCoordinator$attach$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final /* synthetic */ class AnonymousClass1 implements OnBeforeRenderListListener {
        public /* synthetic */ DismissibilityCoordinator $tmp0;

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener
        public final void onBeforeRenderList(List list) {
            DismissibilityCoordinator.access$onBeforeRenderListListener(this.$tmp0, list);
        }
    }

    public DismissibilityCoordinator(KeyguardStateController keyguardStateController, NotificationDismissibilityProviderImpl notificationDismissibilityProviderImpl) {
        this.keyguardStateController = keyguardStateController;
        this.provider = notificationDismissibilityProviderImpl;
    }

    public static final void access$onBeforeRenderListListener(DismissibilityCoordinator dismissibilityCoordinator, List list) {
        boolean z = !dismissibilityCoordinator.keyguardStateController.isUnlocked();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        dismissibilityCoordinator.markNonDismissibleEntries(linkedHashSet, list, z);
        dismissibilityCoordinator.provider.update(linkedHashSet);
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public void attach(NotifPipeline notifPipeline) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$tmp0 = this;
        VarHandle.storeStoreFence();
        notifPipeline.addOnBeforeRenderListListener(anonymousClass1);
    }

    public final boolean markNonDismissibleEntries(Set set, List list, boolean z) {
        Iterator it = list.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            PipelineEntry pipelineEntry = (PipelineEntry) it.next();
            if (pipelineEntry instanceof BundleEntry) {
                if (markNonDismissibleEntries(set, ((BundleEntry) pipelineEntry).getChildren(), z)) {
                    set.add(pipelineEntry.getKey());
                    z2 = true;
                }
            } else {
                if (!(pipelineEntry instanceof ListEntry)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return false;
                }
                NotificationEntry representativeEntry = ((ListEntry) pipelineEntry).getRepresentativeEntry();
                if (representativeEntry != null && (representativeEntry.mSbn.isNonDismissable() || ((representativeEntry.mSbn.isOngoing() && z) || !this.providerExt.isCommercializeDismissAble(representativeEntry)))) {
                    set.add(representativeEntry.getKey());
                    z2 = true;
                }
                if (pipelineEntry instanceof GroupEntry) {
                    GroupEntry groupEntry = (GroupEntry) pipelineEntry;
                    if (markNonDismissibleEntries(set, groupEntry.getChildren(), z)) {
                        NotificationEntry representativeEntry2 = groupEntry.getRepresentativeEntry();
                        if (representativeEntry2 != null) {
                            set.add(representativeEntry2.getKey());
                        }
                        z2 = true;
                    }
                }
            }
        }
        return z2;
    }
}
