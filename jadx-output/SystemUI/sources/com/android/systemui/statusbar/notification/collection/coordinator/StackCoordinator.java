package com.android.systemui.statusbar.notification.collection.coordinator;

import android.os.Trace;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.app.tracing.TraceUtilsKt;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.NotifSection;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderListListener;
import com.android.systemui.statusbar.notification.collection.render.GroupExpansionManagerImpl;
import com.android.systemui.statusbar.notification.data.model.NotifStats;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.statusbar.notification.domain.interactor.RenderNotificationListInteractor;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt;
import com.android.systemui.statusbar.policy.SensitiveNotificationProtectionController;
import com.android.systemui.statusbar.policy.SensitiveNotificationProtectionControllerImpl;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Reflection;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class StackCoordinator implements Coordinator {
    private final ActiveNotificationsInteractor activeNotificationsInteractor;
    private final GroupExpansionManagerImpl groupExpansionManagerImpl;
    private final Lazy nsslControllerExtImpl;
    private final RenderNotificationListInteractor renderListInteractor;
    private final SensitiveNotificationProtectionController sensitiveNotificationProtectionController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.StackCoordinator$attach$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final /* synthetic */ class AnonymousClass1 implements OnAfterRenderListListener {
        public /* synthetic */ StackCoordinator $tmp0;

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderListListener
        public final void onAfterRenderList(List list) {
            StackCoordinator.access$onAfterRenderList(this.$tmp0, list);
        }
    }

    public StackCoordinator(GroupExpansionManagerImpl groupExpansionManagerImpl, RenderNotificationListInteractor renderNotificationListInteractor, ActiveNotificationsInteractor activeNotificationsInteractor, SensitiveNotificationProtectionController sensitiveNotificationProtectionController, Lazy lazy) {
        this.groupExpansionManagerImpl = groupExpansionManagerImpl;
        this.renderListInteractor = renderNotificationListInteractor;
        this.activeNotificationsInteractor = activeNotificationsInteractor;
        this.sensitiveNotificationProtectionController = sensitiveNotificationProtectionController;
        this.nsslControllerExtImpl = lazy;
    }

    public static final void access$onAfterRenderList(StackCoordinator stackCoordinator, List list) {
        String str = Trace.isTagEnabled(4096L) ? "StackCoordinator.onAfterRenderList" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            stackCoordinator.activeNotificationsInteractor.setNotifStats(stackCoordinator.calculateNotifStats(list));
            stackCoordinator.renderListInteractor.setRenderedList(list);
            ((NotificationStackScrollLayoutControllerExt) stackCoordinator.nsslControllerExtImpl.get()).updateHasSeedingOrMediaContainerValue();
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    public static List getFlatNotifEntryList(List list) {
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PipelineEntry pipelineEntry = (PipelineEntry) it.next();
            if (pipelineEntry instanceof NotificationEntry) {
                listCreateListBuilder.add(pipelineEntry);
            } else if (pipelineEntry instanceof GroupEntry) {
                GroupEntry groupEntry = (GroupEntry) pipelineEntry;
                if (groupEntry.getChildren().isEmpty()) {
                    NotificationEntry summary = groupEntry.getSummary();
                    if (summary != null) {
                        listCreateListBuilder.add(summary);
                    }
                } else {
                    listCreateListBuilder.addAll(groupEntry.getChildren());
                    if (groupEntry.getSummary() == null) {
                        ConstraintSet$$ExternalSyntheticOutline0.m("Group ", pipelineEntry.getKey(), " has children but no summary", "StackCoordinator");
                    }
                }
            } else if (pipelineEntry instanceof BundleEntry) {
                listCreateListBuilder.addAll(getFlatNotifEntryList(((BundleEntry) pipelineEntry).getChildren()));
            } else {
                Log.w("StackCoordinator", "Unknown PipelineEntry type: " + Reflection.getOrCreateKotlinClass(pipelineEntry.getClass()).getSimpleName() + "with key " + pipelineEntry.getKey());
            }
        }
        return CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public void attach(NotifPipeline notifPipeline) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$tmp0 = this;
        VarHandle.storeStoreFence();
        notifPipeline.addOnAfterRenderListListener(anonymousClass1);
        GroupExpansionManagerImpl groupExpansionManagerImpl = this.groupExpansionManagerImpl;
        groupExpansionManagerImpl.mDumpManager.registerDumpable(groupExpansionManagerImpl);
        notifPipeline.addOnBeforeRenderListListener(groupExpansionManagerImpl.mNotifTracker);
    }

    public final NotifStats calculateNotifStats(List list) {
        boolean zIsSensitiveStateActive = ((SensitiveNotificationProtectionControllerImpl) this.sensitiveNotificationProtectionController).isSensitiveStateActive();
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        for (NotificationEntry notificationEntry : getFlatNotifEntryList(list)) {
            if (z && z2 && z3 && z4) {
                break;
            }
            NotifSection section = notificationEntry.getSection();
            if (section == null) {
                Path$$ExternalSyntheticBUOutline0.m((Object) FileProvider$$ExternalSyntheticOutline0.m("Null section for ", notificationEntry.getKey()));
                return null;
            }
            boolean z5 = section.getBucket() == 6;
            boolean z6 = (zIsSensitiveStateActive || !notificationEntry.isClearable() || ((Boolean) notificationEntry.mSensitive.getValue()).booleanValue()) ? false : true;
            if (z5 && z6) {
                z4 = true;
            } else if (z5 && !z6) {
                z3 = true;
            } else if (z5 || !z6) {
                z = true;
            } else {
                z2 = true;
            }
        }
        return new NotifStats(z, z2, z3, z4);
    }
}
