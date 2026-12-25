package com.android.wm.shell.hierarchy.properties;

import android.content.pm.UserInfo;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.wm.shell.hierarchy.updates.HierarchyChangeFlags;
import com.android.wm.shell.hierarchy.updates.HierarchySnapshot;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class UserState {
    private int currentUserId;
    private List<UserInfo> currentUserProfiles = new ArrayList();

    public final void copyFrom(UserState userState) {
        this.currentUserId = userState.currentUserId;
        this.currentUserProfiles.clear();
        this.currentUserProfiles.addAll(userState.currentUserProfiles);
    }

    public final void diff(UserState userState, HierarchyChangeFlags hierarchyChangeFlags) {
        hierarchyChangeFlags.compareAndSet(Integer.valueOf(this.currentUserId), Integer.valueOf(userState.currentUserId), 202);
        hierarchyChangeFlags.compareAndSet(this.currentUserProfiles, userState.currentUserProfiles, HierarchySnapshot.CHANGED_USER_PROFILES);
    }

    public final int getCurrentUserId() {
        return this.currentUserId;
    }

    public final List<UserInfo> getCurrentUserProfiles() {
        return this.currentUserProfiles;
    }

    public final void setCurrentUserId(int i) {
        this.currentUserId = i;
    }

    public final void setCurrentUserProfiles(List<UserInfo> list) {
        this.currentUserProfiles = list;
    }

    public String toString() {
        List<UserInfo> list = this.currentUserProfiles;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((UserInfo) it.next()).id));
        }
        return KeyguardLogger$$ExternalSyntheticOutline0.m("USER curUserId=", this.currentUserId, " profiles=", CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, "[", "]", null, 57));
    }
}
