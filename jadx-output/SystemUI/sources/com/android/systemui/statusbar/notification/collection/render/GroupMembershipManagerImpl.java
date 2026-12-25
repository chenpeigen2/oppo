package com.android.systemui.statusbar.notification.collection.render;

import com.android.systemui.statusbar.notification.collection.EntryAdapter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class GroupMembershipManagerImpl implements GroupMembershipManager {
    public final boolean isChildInGroup(EntryAdapter entryAdapter) {
        return (entryAdapter.getParent() == null || entryAdapter.isGroupRoot() || entryAdapter.isTopLevelEntry()) ? false : true;
    }
}
