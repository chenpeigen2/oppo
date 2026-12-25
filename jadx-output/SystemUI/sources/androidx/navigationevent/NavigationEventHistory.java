package androidx.navigationevent;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class NavigationEventHistory {
    private List<? extends NavigationEventInfo> _mergedHistory;
    private final List<NavigationEventInfo> backInfo;
    public final int currentIndex;
    private final NavigationEventInfo currentInfo;
    private final List<NavigationEventInfo> forwardInfo;

    public /* synthetic */ NavigationEventHistory(NavigationEventInfo navigationEventInfo, List list, int i) {
        this(navigationEventInfo, (List<? extends NavigationEventInfo>) ((i & 2) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list), (List<? extends NavigationEventInfo>) CollectionsKt__CollectionsKt.emptyList());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || NavigationEventHistory.class != obj.getClass()) {
            return false;
        }
        NavigationEventHistory navigationEventHistory = (NavigationEventHistory) obj;
        return this.currentIndex == navigationEventHistory.currentIndex && Intrinsics.areEqual(getMergedHistory(), navigationEventHistory.getMergedHistory());
    }

    public final int getCurrentIndex() {
        return this.currentIndex;
    }

    public final List<NavigationEventInfo> getMergedHistory() {
        if (this._mergedHistory == null) {
            List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
            listCreateListBuilder.addAll(this.backInfo);
            NavigationEventInfo navigationEventInfo = this.currentInfo;
            if (navigationEventInfo != null) {
                listCreateListBuilder.add(navigationEventInfo);
            }
            listCreateListBuilder.addAll(this.forwardInfo);
            this._mergedHistory = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
        }
        List list = this._mergedHistory;
        list.getClass();
        return list;
    }

    public final int hashCode() {
        return getMergedHistory().hashCode() + (this.currentIndex * 31);
    }

    public String toString() {
        return "NavigationEventHistory(currentIndex=" + this.currentIndex + ", mergedHistory=" + getMergedHistory() + ')';
    }

    public NavigationEventHistory(NavigationEventInfo navigationEventInfo, List<? extends NavigationEventInfo> list) {
        this(navigationEventInfo, list, 4);
    }

    public NavigationEventHistory(NavigationEventInfo navigationEventInfo, List list, List list2, int i) {
        this.currentInfo = navigationEventInfo;
        this.backInfo = list;
        this.forwardInfo = list2;
        this.currentIndex = i;
    }

    public NavigationEventHistory() {
        this(null, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), -1);
    }

    public NavigationEventHistory(NavigationEventInfo navigationEventInfo) {
        this(navigationEventInfo, (List) null, 6);
    }

    public NavigationEventHistory(NavigationEventInfo navigationEventInfo, List<? extends NavigationEventInfo> list, List<? extends NavigationEventInfo> list2) {
        this(navigationEventInfo, list, list2, list.size());
    }
}
