package com.android.systemui.statusbar.notification.collection.render;

import android.os.Trace;
import com.android.app.tracing.TraceUtilsKt;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineDumpable;
import com.android.systemui.statusbar.notification.collection.PipelineDumper;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.ShadeListBuilder;
import com.android.systemui.statusbar.notification.collection.coordinator.RowAppearanceCoordinator;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderBundleEntryListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderEntryListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderGroupListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderListListener;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class RenderStageManager implements PipelineDumpable {
    private NotifViewRenderer viewRenderer;
    private final List<OnAfterRenderListListener> onAfterRenderListListeners = new ArrayList();
    private final List<OnAfterRenderGroupListener> onAfterRenderGroupListeners = new ArrayList();
    private final List<OnAfterRenderEntryListener> onAfterRenderEntryListeners = new ArrayList();
    private final List<OnAfterRenderBundleEntryListener> onAfterRenderBundleEntryListeners = new ArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.render.RenderStageManager$attach$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final /* synthetic */ class AnonymousClass1 implements ShadeListBuilder.OnRenderListListener {
        public /* synthetic */ RenderStageManager $tmp0;
    }

    public static final void access$onRenderList(RenderStageManager renderStageManager, List list, List list2, Map map) {
        String str = Trace.isTagEnabled(4096L) ? "RenderStageManager.onRenderList" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            NotifViewRenderer notifViewRenderer = renderStageManager.viewRenderer;
            if (notifViewRenderer == null) {
                if (z) {
                    return;
                } else {
                    return;
                }
            }
            ((ShadeViewManager$viewRenderer$1) notifViewRenderer).onRenderList(list2, map);
            String str2 = Trace.isTagEnabled(4096L) ? "RenderStageManager.dispatchOnAfterRenderList" : null;
            z = str2 != null;
            if (z) {
                TraceUtilsKt.beginSlice(4096L, str2);
            }
            try {
                Iterator<T> it = renderStageManager.onAfterRenderListListeners.iterator();
                while (it.hasNext()) {
                    ((OnAfterRenderListListener) it.next()).onAfterRenderList(list);
                }
                if (z) {
                    Trace.traceEnd(4096L);
                }
                renderStageManager.dispatchOnAfterBundleRenderEntries(notifViewRenderer, list);
                renderStageManager.dispatchOnAfterRenderGroups(notifViewRenderer, list);
                renderStageManager.dispatchOnAfterRenderEntries(notifViewRenderer, list);
                if (z) {
                    Trace.traceEnd(4096L);
                }
            } finally {
                if (z) {
                    Trace.traceEnd(4096L);
                }
            }
        } catch (Throwable th) {
            if (z) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    public final void addOnAfterRenderBundleEntryListener(OnAfterRenderBundleEntryListener onAfterRenderBundleEntryListener) {
        this.onAfterRenderBundleEntryListeners.add(onAfterRenderBundleEntryListener);
    }

    public final void addOnAfterRenderEntryListener(OnAfterRenderEntryListener onAfterRenderEntryListener) {
        this.onAfterRenderEntryListeners.add(onAfterRenderEntryListener);
    }

    public final void addOnAfterRenderGroupListener(OnAfterRenderGroupListener onAfterRenderGroupListener) {
        this.onAfterRenderGroupListeners.add(onAfterRenderGroupListener);
    }

    public final void addOnAfterRenderListListener(OnAfterRenderListListener onAfterRenderListListener) {
        this.onAfterRenderListListeners.add(onAfterRenderListListener);
    }

    public final void attach(ShadeListBuilder shadeListBuilder) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$tmp0 = this;
        VarHandle.storeStoreFence();
        shadeListBuilder.setOnRenderListListener(anonymousClass1);
    }

    public final void dispatchOnAfterBundleRenderEntries(NotifViewRenderer notifViewRenderer, List list) {
        String str = Trace.isTagEnabled(4096L) ? "RenderStageManager.dispatchOnAfterRenderBundleEntries" : null;
        int i = 0;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            if (this.onAfterRenderBundleEntryListeners.isEmpty()) {
                if (z) {
                    Trace.traceEnd(4096L);
                    return;
                }
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof BundleEntry) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                BundleEntry bundleEntry = (BundleEntry) obj2;
                NotifRowController bundleController = ((ShadeViewManager$viewRenderer$1) notifViewRenderer).getBundleController(bundleEntry);
                Iterator<T> it = this.onAfterRenderBundleEntryListeners.iterator();
                while (it.hasNext()) {
                    RowAppearanceCoordinator.access$onAfterRenderBundleEntry(((RowAppearanceCoordinator.AnonymousClass4) ((OnAfterRenderBundleEntryListener) it.next())).$tmp0, bundleEntry, bundleController);
                }
            }
            if (z) {
                Trace.traceEnd(4096L);
            }
        } catch (Throwable th) {
            if (z) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    public final void dispatchOnAfterRenderEntries(NotifViewRenderer notifViewRenderer, List list) {
        String str = Trace.isTagEnabled(4096L) ? "RenderStageManager.dispatchOnAfterRenderEntries" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            if (this.onAfterRenderEntryListeners.isEmpty()) {
                if (z) {
                    Trace.traceEnd(4096L);
                    return;
                }
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                PipelineEntry pipelineEntry = (PipelineEntry) it.next();
                if (pipelineEntry instanceof NotificationEntry) {
                    NotificationEntry notificationEntry = (NotificationEntry) pipelineEntry;
                    NotifRowController rowController = ((ShadeViewManager$viewRenderer$1) notifViewRenderer).getRowController(notificationEntry);
                    Iterator<T> it2 = this.onAfterRenderEntryListeners.iterator();
                    while (it2.hasNext()) {
                        ((OnAfterRenderEntryListener) it2.next()).onAfterRenderEntry(notificationEntry, rowController);
                    }
                } else if (pipelineEntry instanceof GroupEntry) {
                    GroupEntry groupEntry = (GroupEntry) pipelineEntry;
                    NotificationEntry summary = groupEntry.getSummary();
                    if (summary == null) {
                        throw new IllegalStateException(("No Summary: " + groupEntry).toString());
                    }
                    ShadeViewManager$viewRenderer$1 shadeViewManager$viewRenderer$1 = (ShadeViewManager$viewRenderer$1) notifViewRenderer;
                    NotifRowController rowController2 = shadeViewManager$viewRenderer$1.getRowController(summary);
                    Iterator<T> it3 = this.onAfterRenderEntryListeners.iterator();
                    while (it3.hasNext()) {
                        ((OnAfterRenderEntryListener) it3.next()).onAfterRenderEntry(summary, rowController2);
                    }
                    for (NotificationEntry notificationEntry2 : ((GroupEntry) pipelineEntry).getChildren()) {
                        NotifRowController rowController3 = shadeViewManager$viewRenderer$1.getRowController(notificationEntry2);
                        Iterator<T> it4 = this.onAfterRenderEntryListeners.iterator();
                        while (it4.hasNext()) {
                            ((OnAfterRenderEntryListener) it4.next()).onAfterRenderEntry(notificationEntry2, rowController3);
                        }
                    }
                } else {
                    if (!(pipelineEntry instanceof BundleEntry)) {
                        throw new IllegalStateException(("Unhandled entry: " + pipelineEntry).toString());
                    }
                    for (ListEntry listEntry : ((BundleEntry) pipelineEntry).getChildren()) {
                        if (listEntry instanceof GroupEntry) {
                            GroupEntry groupEntry2 = (GroupEntry) listEntry;
                            NotificationEntry summary2 = groupEntry2.getSummary();
                            if (summary2 == null) {
                                throw new IllegalStateException(("No Summary: " + groupEntry2).toString());
                            }
                            ShadeViewManager$viewRenderer$1 shadeViewManager$viewRenderer$12 = (ShadeViewManager$viewRenderer$1) notifViewRenderer;
                            NotifRowController rowController4 = shadeViewManager$viewRenderer$12.getRowController(summary2);
                            Iterator<T> it5 = this.onAfterRenderEntryListeners.iterator();
                            while (it5.hasNext()) {
                                ((OnAfterRenderEntryListener) it5.next()).onAfterRenderEntry(summary2, rowController4);
                            }
                            for (NotificationEntry notificationEntry3 : ((GroupEntry) listEntry).getChildren()) {
                                NotifRowController rowController5 = shadeViewManager$viewRenderer$12.getRowController(notificationEntry3);
                                Iterator<T> it6 = this.onAfterRenderEntryListeners.iterator();
                                while (it6.hasNext()) {
                                    ((OnAfterRenderEntryListener) it6.next()).onAfterRenderEntry(notificationEntry3, rowController5);
                                }
                            }
                        } else if (listEntry instanceof NotificationEntry) {
                            NotificationEntry notificationEntry4 = (NotificationEntry) listEntry;
                            NotifRowController rowController6 = ((ShadeViewManager$viewRenderer$1) notifViewRenderer).getRowController(notificationEntry4);
                            Iterator<T> it7 = this.onAfterRenderEntryListeners.iterator();
                            while (it7.hasNext()) {
                                ((OnAfterRenderEntryListener) it7.next()).onAfterRenderEntry(notificationEntry4, rowController6);
                            }
                        }
                    }
                }
            }
            if (z) {
                Trace.traceEnd(4096L);
            }
        } catch (Throwable th) {
            if (z) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    public final void dispatchOnAfterRenderGroups(NotifViewRenderer notifViewRenderer, List list) {
        String str = Trace.isTagEnabled(4096L) ? "RenderStageManager.dispatchOnAfterRenderGroups" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            if (this.onAfterRenderGroupListeners.isEmpty()) {
                if (z) {
                    Trace.traceEnd(4096L);
                    return;
                }
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                PipelineEntry pipelineEntry = (PipelineEntry) it.next();
                if (pipelineEntry instanceof GroupEntry) {
                    GroupEntry groupEntry = (GroupEntry) pipelineEntry;
                    NotifGroupController groupController = ((ShadeViewManager$viewRenderer$1) notifViewRenderer).getGroupController(groupEntry);
                    Iterator<T> it2 = this.onAfterRenderGroupListeners.iterator();
                    while (it2.hasNext()) {
                        ((OnAfterRenderGroupListener) it2.next()).onAfterRenderGroup(groupEntry, groupController);
                    }
                } else if (pipelineEntry instanceof BundleEntry) {
                    for (ListEntry listEntry : ((BundleEntry) pipelineEntry).getChildren()) {
                        if (listEntry instanceof GroupEntry) {
                            GroupEntry groupEntry2 = (GroupEntry) listEntry;
                            NotifGroupController groupController2 = ((ShadeViewManager$viewRenderer$1) notifViewRenderer).getGroupController(groupEntry2);
                            Iterator<T> it3 = this.onAfterRenderGroupListeners.iterator();
                            while (it3.hasNext()) {
                                ((OnAfterRenderGroupListener) it3.next()).onAfterRenderGroup(groupEntry2, groupController2);
                            }
                        }
                    }
                }
            }
            if (z) {
                Trace.traceEnd(4096L);
            }
        } catch (Throwable th) {
            if (z) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.PipelineDumpable
    public void dumpPipeline(PipelineDumper pipelineDumper) {
        pipelineDumper.dump("viewRenderer", this.viewRenderer);
        pipelineDumper.dump("onAfterRenderListListeners", this.onAfterRenderListListeners);
        pipelineDumper.dump("onAfterRenderGroupListeners", this.onAfterRenderGroupListeners);
        pipelineDumper.dump("onAfterRenderEntryListeners", this.onAfterRenderEntryListeners);
        pipelineDumper.dump("onAfterRenderBundleEntryListeners", this.onAfterRenderBundleEntryListeners);
    }

    public final void setViewRenderer(NotifViewRenderer notifViewRenderer) {
        this.viewRenderer = notifViewRenderer;
    }
}
