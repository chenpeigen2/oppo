package com.android.systemui.statusbar.notification.collection.render;

import android.util.Log;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.render.GroupExpansionManager;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class GroupExpansionManagerImpl implements GroupExpansionManager, Dumpable {
    public final DumpManager mDumpManager;
    public final GroupExpansionManagerImpl$$ExternalSyntheticLambda0 mNotifTracker;
    public final Set mOnGroupChangeListeners = new HashSet();
    public final Set mExpandedGroups = ConcurrentHashMap.newKeySet();
    public final Set mExpandedCollections = ConcurrentHashMap.newKeySet();

    public GroupExpansionManagerImpl(DumpManager dumpManager, GroupMembershipManager groupMembershipManager) {
        GroupExpansionManagerImpl$$ExternalSyntheticLambda0 groupExpansionManagerImpl$$ExternalSyntheticLambda0 = new GroupExpansionManagerImpl$$ExternalSyntheticLambda0();
        groupExpansionManagerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mNotifTracker = groupExpansionManagerImpl$$ExternalSyntheticLambda0;
        this.mDumpManager = dumpManager;
    }

    public static void findRenderingSummariesRecursive(List list, Set set) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PipelineEntry pipelineEntry = (PipelineEntry) it.next();
            if (pipelineEntry instanceof BundleEntry) {
                set.add(pipelineEntry);
                final int i = 0;
                findRenderingSummariesRecursive((List) ((BundleEntry) pipelineEntry).getChildren().stream().map(new Function() { // from class: com.android.systemui.statusbar.notification.collection.render.GroupExpansionManagerImpl$$ExternalSyntheticLambda1
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        switch (i) {
                            case 0:
                                return (ListEntry) obj;
                            default:
                                return (NotificationEntry) obj;
                        }
                    }
                }).collect(Collectors.toList()), set);
            } else if (pipelineEntry instanceof GroupEntry) {
                GroupEntry groupEntry = (GroupEntry) pipelineEntry;
                set.add(groupEntry.getRepresentativeEntry());
                final int i2 = 1;
                findRenderingSummariesRecursive((List) groupEntry.getChildren().stream().map(new Function() { // from class: com.android.systemui.statusbar.notification.collection.render.GroupExpansionManagerImpl$$ExternalSyntheticLambda1
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        switch (i2) {
                            case 0:
                                return (ListEntry) obj;
                            default:
                                return (NotificationEntry) obj;
                        }
                    }
                }).collect(Collectors.toList()), set);
            }
        }
    }

    public final void collapseGroups() {
        Iterator it = ((ConcurrentHashMap.KeySetView) this.mExpandedCollections).iterator();
        while (it.hasNext()) {
            EntryAdapter entryAdapter = (EntryAdapter) it.next();
            if (entryAdapter.getRow() != null && entryAdapter.getRow().mUserExpanded) {
                setGroupExpanded(entryAdapter, false);
            }
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("NotificationEntryExpansion state:", "  mExpandedGroups: ", printWriter);
        sbM.append(((ConcurrentHashMap.KeySetView) this.mExpandedGroups).size());
        printWriter.println(sbM.toString());
        Iterator it = ((ConcurrentHashMap.KeySetView) this.mExpandedGroups).iterator();
        while (it.hasNext()) {
            printWriter.println("  * " + ((NotificationEntry) it.next()).getKey());
        }
        printWriter.println("  mExpandedCollection: " + ((ConcurrentHashMap.KeySetView) this.mExpandedCollections).size());
        Iterator it2 = ((ConcurrentHashMap.KeySetView) this.mExpandedCollections).iterator();
        while (it2.hasNext()) {
            printWriter.println("  * " + ((EntryAdapter) it2.next()).getKey());
        }
    }

    public final boolean isGroupExpanded(EntryAdapter entryAdapter) {
        ExpandableNotificationRow notificationParent = entryAdapter.getRow().getNotificationParent();
        if (((ConcurrentHashMap.KeySetView) this.mExpandedCollections).contains(entryAdapter)) {
            return true;
        }
        if (notificationParent == null || entryAdapter.getRow().mIsSummaryWithChildren) {
            return false;
        }
        return ((ConcurrentHashMap.KeySetView) this.mExpandedCollections).contains(notificationParent.getEntryAdapter());
    }

    public final void setGroupExpanded(EntryAdapter entryAdapter, boolean z) {
        if (entryAdapter.getParent() == null && z) {
            Log.wtf("GroupExpansionaManagerImpl", "Cannot expand group that is not attached");
        }
        Set set = this.mExpandedCollections;
        if (z ? ((ConcurrentHashMap.KeySetView) set).add(entryAdapter) : ((ConcurrentHashMap.KeySetView) set).remove(entryAdapter)) {
            Iterator it = ((HashSet) this.mOnGroupChangeListeners).iterator();
            while (it.hasNext()) {
                ((GroupExpansionManager.OnGroupExpansionChangeListener) it.next()).onGroupExpansionChange(entryAdapter.getRow(), z);
            }
        }
    }
}
