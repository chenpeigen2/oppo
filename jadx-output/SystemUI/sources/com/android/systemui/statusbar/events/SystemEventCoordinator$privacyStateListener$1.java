package com.android.systemui.statusbar.events;

import com.android.systemui.privacy.PrivacyItem;
import com.android.systemui.privacy.PrivacyItemController;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SystemEventCoordinator$privacyStateListener$1 implements PrivacyItemController.Callback {
    public Map appLastLocationUseTime;
    public List currentPrivacyItems;
    public List previousPrivacyItems;
    public /* synthetic */ SystemEventCoordinator this$0;
    public long timeLastEmpty;

    public static boolean uniqueItemsMatch$1(List list, List list2) {
        List<PrivacyItem> list3 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
        for (PrivacyItem privacyItem : list3) {
            arrayList.add(TuplesKt.to(Integer.valueOf(privacyItem.getApplication().getUid()), privacyItem.getPrivacyType().getPermGroupName()));
        }
        Set set = CollectionsKt___CollectionsKt.toSet(arrayList);
        List<PrivacyItem> list4 = list2;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
        for (PrivacyItem privacyItem2 : list4) {
            arrayList2.add(TuplesKt.to(Integer.valueOf(privacyItem2.getApplication().getUid()), privacyItem2.getPrivacyType().getPermGroupName()));
        }
        return Intrinsics.areEqual(set, CollectionsKt___CollectionsKt.toSet(arrayList2));
    }

    public final List<PrivacyItem> getCurrentPrivacyItems() {
        return this.currentPrivacyItems;
    }

    public final List<PrivacyItem> getPreviousPrivacyItems() {
        return this.previousPrivacyItems;
    }

    public final long getTimeLastEmpty() {
        return this.timeLastEmpty;
    }

    public final boolean isShadeInQs() {
        SystemEventCoordinator systemEventCoordinator = this.this$0;
        return (systemEventCoordinator.stateController.isExpanded() && systemEventCoordinator.stateController.getState() == 0) || systemEventCoordinator.stateController.getState() == 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ad  */
    @Override // com.android.systemui.privacy.PrivacyItemController.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPrivacyItemsChanged(java.util.List r18) {
        /*
            Method dump skipped, instructions count: 692
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.events.SystemEventCoordinator$privacyStateListener$1.onPrivacyItemsChanged(java.util.List):void");
    }

    public final void setCurrentPrivacyItems(List<PrivacyItem> list) {
        this.currentPrivacyItems = list;
    }

    public final void setPreviousPrivacyItems(List<PrivacyItem> list) {
        this.previousPrivacyItems = list;
    }

    public final void setTimeLastEmpty(long j) {
        this.timeLastEmpty = j;
    }
}
