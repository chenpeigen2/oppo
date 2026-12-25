package com.android.systemui.statusbar.notification.collection.render;

import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class GroupExpansionManagerImpl$$ExternalSyntheticLambda0 implements OnBeforeRenderListListener {
    public /* synthetic */ GroupExpansionManagerImpl f$0;

    @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener
    public final void onBeforeRenderList(List list) {
        GroupExpansionManagerImpl groupExpansionManagerImpl = this.f$0;
        if (((ConcurrentHashMap.KeySetView) groupExpansionManagerImpl.mExpandedCollections).isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet();
        GroupExpansionManagerImpl.findRenderingSummariesRecursive(list, hashSet);
        Iterator it = ((ConcurrentHashMap.KeySetView) groupExpansionManagerImpl.mExpandedCollections).iterator();
        while (it.hasNext()) {
            EntryAdapter entryAdapter = (EntryAdapter) it.next();
            Iterator it2 = hashSet.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    groupExpansionManagerImpl.setGroupExpanded(entryAdapter, false);
                    break;
                } else if (((PipelineEntry) it2.next()).getKey().equals(entryAdapter.getKey())) {
                    break;
                }
            }
        }
    }
}
