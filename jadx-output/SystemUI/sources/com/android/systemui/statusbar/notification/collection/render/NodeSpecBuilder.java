package com.android.systemui.statusbar.notification.collection.render;

import android.app.Notification;
import android.os.Trace;
import android.service.notification.StatusBarNotification;
import com.android.app.tracing.TraceUtilsKt;
import com.android.systemui.statusbar.notification.NotificationSectionsFeatureManager;
import com.android.systemui.statusbar.notification.OnboardingAffordanceManager;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.NotifSection;
import com.android.systemui.statusbar.notification.collection.provider.SectionHeaderVisibilityProvider;
import com.google.protobuf.Internal$$ExternalSyntheticBUOutline0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NodeSpecBuilder {
    private final BundleBarn bundleBarn;
    private final OnboardingAffordanceManager bundleOnboardingAffordanceManager;
    private Set<NotifSection> lastSections = SetsKt__SetsKt.emptySet();
    private final NodeSpecBuilderLogger logger;
    private final MediaContainerController mediaContainerController;
    private final OplusNodeSpecBuilderEx nodeSpecBuilderEx;
    private final SectionHeaderVisibilityProvider sectionHeaderVisibilityProvider;
    private final NotificationSectionsFeatureManager sectionsFeatureManager;
    private final OnboardingAffordanceManager summaryOnboardingAffordanceManager;
    private final NotifViewBarn viewBarn;

    public NodeSpecBuilder(MediaContainerController mediaContainerController, NotificationSectionsFeatureManager notificationSectionsFeatureManager, SectionHeaderVisibilityProvider sectionHeaderVisibilityProvider, NotifViewBarn notifViewBarn, BundleBarn bundleBarn, NodeSpecBuilderLogger nodeSpecBuilderLogger, OnboardingAffordanceManager onboardingAffordanceManager, OnboardingAffordanceManager onboardingAffordanceManager2, OplusNodeSpecBuilderEx oplusNodeSpecBuilderEx) {
        this.mediaContainerController = mediaContainerController;
        this.sectionsFeatureManager = notificationSectionsFeatureManager;
        this.sectionHeaderVisibilityProvider = sectionHeaderVisibilityProvider;
        this.viewBarn = notifViewBarn;
        this.bundleBarn = bundleBarn;
        this.logger = nodeSpecBuilderLogger;
        this.bundleOnboardingAffordanceManager = onboardingAffordanceManager;
        this.summaryOnboardingAffordanceManager = onboardingAffordanceManager2;
        this.nodeSpecBuilderEx = oplusNodeSpecBuilderEx;
    }

    public final NodeSpec buildNodeSpec(NodeController nodeController, List<? extends PipelineEntry> list, Map<PipelineEntry, NotifSection> map) throws Throwable {
        long j;
        NotifSection notifSection;
        StatusBarNotification sbn;
        Notification notification;
        NodeController headerController;
        NotifSection notifSection2;
        NodeController headerController2;
        long j2 = 4096;
        String str = Trace.isTagEnabled(4096L) ? "NodeSpecBuilder.buildNodeSpec" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            NodeSpecImpl nodeSpecImpl = new NodeSpecImpl(null, nodeController);
            Set<? extends PipelineEntry> setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
            setNewSetFromMap.addAll(list);
            if (!this.nodeSpecBuilderEx.buildNodeSpec(nodeSpecImpl, CollectionsKt___CollectionsKt.toList(map.keySet()), setNewSetFromMap, this.mediaContainerController, this.sectionsFeatureManager, this.bundleBarn, this.viewBarn)) {
                if (this.sectionsFeatureManager.isMediaControlsEnabled()) {
                    nodeSpecImpl.getChildren().add(new NodeSpecImpl(nodeSpecImpl, this.mediaContainerController));
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                boolean sectionHeadersVisible = this.sectionHeaderVisibilityProvider.getSectionHeadersVisible();
                new ArrayList();
                new LinkedHashMap();
                new LinkedHashMap();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                for (PipelineEntry pipelineEntry : map.keySet()) {
                    if (!(pipelineEntry instanceof GroupEntry) || ((GroupEntry) pipelineEntry).getSummary() != null) {
                        if (!setNewSetFromMap.contains(pipelineEntry) && (notifSection2 = map.get(pipelineEntry)) != null && (headerController2 = notifSection2.getHeaderController()) != null) {
                            linkedHashSet2.add(headerController2);
                        }
                    }
                }
                NotifSection notifSection3 = null;
                boolean z2 = false;
                boolean z3 = false;
                for (PipelineEntry pipelineEntry2 : map.keySet()) {
                    j = j2;
                    try {
                        if (((pipelineEntry2 instanceof GroupEntry) && ((GroupEntry) pipelineEntry2).getSummary() == null) || (notifSection = map.get(pipelineEntry2)) == null) {
                            j2 = j;
                        } else {
                            if (linkedHashSet.contains(notifSection)) {
                                throw new RuntimeException("Section " + notifSection.getLabel() + " has been duplicated");
                            }
                            if (!notifSection.equals(notifSection3)) {
                                if (!Intrinsics.areEqual(notifSection.getHeaderController(), notifSection3 != null ? notifSection3.getHeaderController() : null) && sectionHeadersVisible && (headerController = notifSection.getHeaderController()) != null) {
                                    NodeSpecImpl nodeSpecImpl2 = new NodeSpecImpl(nodeSpecImpl, headerController);
                                    if (!linkedHashSet2.contains(headerController)) {
                                        nodeSpecImpl2.setKeepGone(true);
                                    }
                                    nodeSpecImpl.getChildren().add(nodeSpecImpl2);
                                }
                                linkedHashSet.add(notifSection3);
                                notifSection3 = notifSection;
                            }
                            if (!z2) {
                                NotificationEntry notificationEntry = pipelineEntry2 instanceof NotificationEntry ? (NotificationEntry) pipelineEntry2 : null;
                                if ((notificationEntry == null || (sbn = notificationEntry.getSbn()) == null || (notification = sbn.getNotification()) == null) ? false : notification.isStyle(Notification.MessagingStyle.class)) {
                                    NodeController nodeController2 = this.summaryOnboardingAffordanceManager.getNodeController();
                                    if (nodeController2 != null) {
                                        nodeSpecImpl.getChildren().add(new NodeSpecImpl(nodeSpecImpl, nodeController2));
                                    }
                                    z2 = true;
                                }
                            }
                            if (!z3 && (pipelineEntry2 instanceof BundleEntry)) {
                                NodeController nodeController3 = this.bundleOnboardingAffordanceManager.getNodeController();
                                if (nodeController3 != null) {
                                    nodeSpecImpl.getChildren().add(new NodeSpecImpl(nodeSpecImpl, nodeController3));
                                }
                                z3 = true;
                            }
                            NodeSpecImpl nodeSpecImplBuildNotifNode = buildNotifNode(nodeSpecImpl, pipelineEntry2);
                            if (setNewSetFromMap.contains(pipelineEntry2)) {
                                nodeSpecImplBuildNotifNode.setKeepGone(true);
                            }
                            nodeSpecImpl.getChildren().add(nodeSpecImplBuildNotifNode);
                            j2 = j;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (z) {
                            Trace.traceEnd(j);
                        }
                        throw th;
                    }
                }
            }
            long j3 = j2;
            if (z) {
                Trace.traceEnd(j3);
            }
            return nodeSpecImpl;
        } catch (Throwable th2) {
            th = th2;
            j = j2;
        }
    }

    public final NodeSpecImpl buildNotifNode(NodeSpecImpl nodeSpecImpl, PipelineEntry pipelineEntry) {
        if (pipelineEntry instanceof NotificationEntry) {
            return new NodeSpecImpl(nodeSpecImpl, this.viewBarn.requireNodeController(pipelineEntry));
        }
        if (!(pipelineEntry instanceof GroupEntry)) {
            if (!(pipelineEntry instanceof BundleEntry)) {
                Internal$$ExternalSyntheticBUOutline0.m(pipelineEntry, "Unexpected entry: ");
                return null;
            }
            BundleEntry bundleEntry = (BundleEntry) pipelineEntry;
            NodeSpecImpl nodeSpecImpl2 = new NodeSpecImpl(nodeSpecImpl, this.bundleBarn.requireNodeController(bundleEntry));
            Iterator<T> it = bundleEntry.getChildren().iterator();
            while (it.hasNext()) {
                nodeSpecImpl2.getChildren().add(buildNotifNode(nodeSpecImpl2, (ListEntry) it.next()));
            }
            return nodeSpecImpl2;
        }
        NotifViewBarn notifViewBarn = this.viewBarn;
        GroupEntry groupEntry = (GroupEntry) pipelineEntry;
        NotificationEntry summary = groupEntry.getSummary();
        if (summary == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
            return null;
        }
        NodeSpecImpl nodeSpecImpl3 = new NodeSpecImpl(nodeSpecImpl, notifViewBarn.requireNodeController(summary));
        for (NotificationEntry notificationEntry : groupEntry.getChildren()) {
            List<NodeSpec> children = nodeSpecImpl3.getChildren();
            notificationEntry.getClass();
            children.add(buildNotifNode(nodeSpecImpl3, notificationEntry));
        }
        return nodeSpecImpl3;
    }
}
