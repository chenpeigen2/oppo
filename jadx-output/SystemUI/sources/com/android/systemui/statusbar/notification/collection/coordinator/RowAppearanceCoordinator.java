package com.android.systemui.statusbar.notification.collection.coordinator;

import android.content.Context;
import com.android.systemui.R;
import com.android.systemui.shared.notifications.domain.interactor.NotificationSettingsInteractor;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.NotifSection;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderBundleEntryListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderEntryListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderListListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener;
import com.android.systemui.statusbar.notification.collection.provider.SectionStyleProvider;
import com.android.systemui.statusbar.notification.collection.render.NotifRowController;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class RowAppearanceCoordinator implements Coordinator {
    private final CoroutineScope coroutineScope;
    private NotificationEntry entryToExpand;
    public final boolean mAlwaysExpandNonGroupedNotification;
    public final boolean mAutoExpandFirstNotification;
    private final Lazy mRowAppearanceCoordinatorEx$delegate = LazyKt__LazyJVMKt.lazy(new RowAppearanceCoordinator$$ExternalSyntheticLambda0());
    private SectionStyleProvider mSectionStyleProvider;
    private final NotificationSettingsInteractor notificationSettingsInteractor;
    public int numActiveBundles;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.RowAppearanceCoordinator$attach$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final /* synthetic */ class AnonymousClass1 implements OnBeforeRenderListListener {
        public /* synthetic */ RowAppearanceCoordinator $tmp0;

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener
        public final void onBeforeRenderList(List list) {
            RowAppearanceCoordinator.access$onBeforeRenderList(this.$tmp0, list);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.RowAppearanceCoordinator$attach$2, reason: invalid class name */
    public final /* synthetic */ class AnonymousClass2 implements OnAfterRenderListListener {
        public /* synthetic */ RowAppearanceCoordinator $tmp0;

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderListListener
        public final void onAfterRenderList(List list) {
            RowAppearanceCoordinator rowAppearanceCoordinator = this.$tmp0;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof BundleEntry) {
                    arrayList.add(obj);
                }
            }
            rowAppearanceCoordinator.numActiveBundles = arrayList.size();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.RowAppearanceCoordinator$attach$3, reason: invalid class name */
    /* loaded from: classes.dex */
    public final /* synthetic */ class AnonymousClass3 implements OnAfterRenderEntryListener {
        public /* synthetic */ RowAppearanceCoordinator $tmp0;

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderEntryListener
        public final void onAfterRenderEntry(NotificationEntry notificationEntry, NotifRowController notifRowController) {
            RowAppearanceCoordinator.access$onAfterRenderEntry(this.$tmp0, notificationEntry, notifRowController);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.RowAppearanceCoordinator$attach$4, reason: invalid class name */
    public final /* synthetic */ class AnonymousClass4 implements OnAfterRenderBundleEntryListener {
        public /* synthetic */ RowAppearanceCoordinator $tmp0;
    }

    public RowAppearanceCoordinator(Context context, SectionStyleProvider sectionStyleProvider, NotificationSettingsInteractor notificationSettingsInteractor, CoroutineScope coroutineScope) {
        this.mSectionStyleProvider = sectionStyleProvider;
        this.notificationSettingsInteractor = notificationSettingsInteractor;
        this.coroutineScope = coroutineScope;
        this.mAlwaysExpandNonGroupedNotification = context.getResources().getBoolean(R.bool.config_alwaysExpandNonGroupedNotifications);
        this.mAutoExpandFirstNotification = context.getResources().getBoolean(R.bool.config_autoExpandFirstNotification);
    }

    public static final void access$onAfterRenderBundleEntry(RowAppearanceCoordinator rowAppearanceCoordinator, BundleEntry bundleEntry, NotifRowController notifRowController) {
        int iIntValue = ((Number) rowAppearanceCoordinator.notificationSettingsInteractor.getShouldExpandBundles().getValue()).intValue();
        boolean z = false;
        if (iIntValue != -1 && (iIntValue == 1 || (rowAppearanceCoordinator.numActiveBundles == 1 && bundleEntry.getChildren().size() == 1))) {
            z = true;
        }
        notifRowController.setSystemExpanded(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void access$onAfterRenderEntry(com.android.systemui.statusbar.notification.collection.coordinator.RowAppearanceCoordinator r3, com.android.systemui.statusbar.notification.collection.NotificationEntry r4, com.android.systemui.statusbar.notification.collection.render.NotifRowController r5) {
        /*
            boolean r0 = r4.isBundled()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L5b
            com.android.systemui.statusbar.notification.collection.PipelineEntry r0 = r4.getParent()
            boolean r0 = r0 instanceof com.android.systemui.statusbar.notification.collection.GroupEntry
            if (r0 == 0) goto L3d
            android.service.notification.StatusBarNotification r0 = r4.getSbn()
            boolean r0 = r0.isGroup()
            if (r0 == 0) goto L3d
            com.android.systemui.statusbar.notification.collection.PipelineEntry r0 = r4.getParent()
            com.android.systemui.statusbar.notification.collection.GroupEntry r0 = (com.android.systemui.statusbar.notification.collection.GroupEntry) r0
            java.util.List r0 = r0.getChildren()
            int r0 = r0.size()
            if (r0 == 0) goto L3d
            com.android.systemui.statusbar.notification.collection.PipelineEntry r4 = r4.getParent()
            com.android.systemui.statusbar.notification.collection.GroupEntry r4 = (com.android.systemui.statusbar.notification.collection.GroupEntry) r4
            java.util.List r4 = r4.getChildren()
            int r4 = r4.size()
            if (r4 != r2) goto L3b
            goto L3d
        L3b:
            r4 = r1
            goto L3e
        L3d:
            r4 = r2
        L3e:
            int r0 = r3.numActiveBundles
            if (r0 <= r2) goto L57
            com.android.systemui.shared.notifications.domain.interactor.NotificationSettingsInteractor r3 = r3.notificationSettingsInteractor
            kotlinx.coroutines.flow.StateFlow r3 = r3.getShouldExpandBundles()
            java.lang.Object r3 = r3.getValue()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            if (r3 != 0) goto L57
            if (r4 == 0) goto L57
            r1 = r2
        L57:
            r5.setSystemExpanded(r1)
            return
        L5b:
            boolean r0 = r3.mAlwaysExpandNonGroupedNotification
            if (r0 != 0) goto L84
            boolean r0 = r3.mAutoExpandFirstNotification
            if (r0 == 0) goto L76
            com.android.systemui.statusbar.notification.collection.NotificationEntry r0 = r3.entryToExpand
            if (r4 == r0) goto L68
            goto L76
        L68:
            com.android.systemui.statusbar.notification.collection.coordinator.RowAppearanceCoordinatorEx r0 = r3.getMRowAppearanceCoordinatorEx()
            if (r0 == 0) goto L73
            boolean r0 = r0.isAutoExpandFirstNotificationAllowed(r4)
            goto L74
        L73:
            r0 = r2
        L74:
            if (r0 != 0) goto L84
        L76:
            com.android.systemui.statusbar.notification.collection.coordinator.RowAppearanceCoordinatorEx r3 = r3.getMRowAppearanceCoordinatorEx()
            if (r3 == 0) goto L81
            boolean r3 = r3.isForceExpanded(r4)
            goto L82
        L81:
            r3 = r1
        L82:
            if (r3 == 0) goto L85
        L84:
            r1 = r2
        L85:
            r5.setSystemExpanded(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.collection.coordinator.RowAppearanceCoordinator.access$onAfterRenderEntry(com.android.systemui.statusbar.notification.collection.coordinator.RowAppearanceCoordinator, com.android.systemui.statusbar.notification.collection.NotificationEntry, com.android.systemui.statusbar.notification.collection.render.NotifRowController):void");
    }

    public static final void access$onBeforeRenderList(RowAppearanceCoordinator rowAppearanceCoordinator, List list) {
        ListEntry listEntryAsListEntry;
        NotificationEntry representativeEntry;
        RowAppearanceCoordinatorEx mRowAppearanceCoordinatorEx = rowAppearanceCoordinator.getMRowAppearanceCoordinatorEx();
        if (mRowAppearanceCoordinatorEx == null || mRowAppearanceCoordinatorEx.isAllowedChange(rowAppearanceCoordinator.entryToExpand, list)) {
            PipelineEntry pipelineEntry = (PipelineEntry) CollectionsKt___CollectionsKt.firstOrNull(list);
            NotificationEntry notificationEntry = null;
            if (pipelineEntry != null && (listEntryAsListEntry = pipelineEntry.asListEntry()) != null && (representativeEntry = listEntryAsListEntry.getRepresentativeEntry()) != null) {
                SectionStyleProvider sectionStyleProvider = rowAppearanceCoordinator.mSectionStyleProvider;
                NotifSection section = representativeEntry.getSection();
                section.getClass();
                if (!sectionStyleProvider.isMinimizedSection(section)) {
                    notificationEntry = representativeEntry;
                }
            }
            rowAppearanceCoordinator.entryToExpand = notificationEntry;
        }
    }

    private final RowAppearanceCoordinatorEx getMRowAppearanceCoordinatorEx() {
        return (RowAppearanceCoordinatorEx) this.mRowAppearanceCoordinatorEx$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public void attach(NotifPipeline notifPipeline) {
        RowAppearanceCoordinator$bindBundleExpansionInvalidator$invalidator$1 rowAppearanceCoordinator$bindBundleExpansionInvalidator$invalidator$1 = new RowAppearanceCoordinator$bindBundleExpansionInvalidator$invalidator$1("bundle expansion setting");
        notifPipeline.addPreRenderInvalidator(rowAppearanceCoordinator$bindBundleExpansionInvalidator$invalidator$1);
        BuildersKt.launch$default(this.coroutineScope, null, null, new RowAppearanceCoordinator$bindBundleExpansionInvalidator$1(this, rowAppearanceCoordinator$bindBundleExpansionInvalidator$invalidator$1, null), 3);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$tmp0 = this;
        VarHandle.storeStoreFence();
        notifPipeline.addOnBeforeRenderListListener(anonymousClass1);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$tmp0 = this;
        VarHandle.storeStoreFence();
        notifPipeline.addOnAfterRenderListListener(anonymousClass2);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.$tmp0 = this;
        VarHandle.storeStoreFence();
        notifPipeline.addOnAfterRenderEntryListener(anonymousClass3);
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.$tmp0 = this;
        VarHandle.storeStoreFence();
        notifPipeline.addOnAfterRenderBundleEntryListener(anonymousClass4);
    }
}
