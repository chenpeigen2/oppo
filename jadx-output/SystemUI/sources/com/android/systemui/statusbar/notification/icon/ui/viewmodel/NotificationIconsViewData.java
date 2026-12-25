package com.android.systemui.statusbar.notification.icon.ui.viewmodel;

import androidx.collection.ArrayMap;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.systemui.util.kotlin.MapUtilsKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationIconsViewData {
    public static final Companion Companion = new Companion();
    public final int iconLimit;
    private final LimitType limitType;
    private final List<NotificationIconInfo> visibleIcons;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Diff computeDifference(NotificationIconsViewData notificationIconsViewData, NotificationIconsViewData notificationIconsViewData2) {
            final int i = 0;
            Set set = SequencesKt___SequencesKt.toSet(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(notificationIconsViewData2.getVisibleIcons()), new Function1() { // from class: com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconsViewData$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    NotificationIconInfo notificationIconInfo;
                    switch (i) {
                        case 0:
                            return ((NotificationIconInfo) obj).getNotifKey();
                        case 1:
                            return ((NotificationIconInfo) obj).getNotifKey();
                        case 2:
                            NotificationIconInfo notificationIconInfo2 = (NotificationIconInfo) obj;
                            return new IconGroupInfo(notificationIconInfo2.getSourceIcon(), notificationIconInfo2.getGroupKey());
                        default:
                            List list = (List) ((Map.Entry) obj).getValue();
                            if (list.size() != 1) {
                                list = null;
                            }
                            if (list == null || (notificationIconInfo = (NotificationIconInfo) list.get(0)) == null) {
                                return null;
                            }
                            return notificationIconInfo.getNotifKey();
                    }
                }
            }));
            final int i2 = 1;
            Set<String> set2 = SequencesKt___SequencesKt.toSet(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(notificationIconsViewData.getVisibleIcons()), new Function1() { // from class: com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconsViewData$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    NotificationIconInfo notificationIconInfo;
                    switch (i2) {
                        case 0:
                            return ((NotificationIconInfo) obj).getNotifKey();
                        case 1:
                            return ((NotificationIconInfo) obj).getNotifKey();
                        case 2:
                            NotificationIconInfo notificationIconInfo2 = (NotificationIconInfo) obj;
                            return new IconGroupInfo(notificationIconInfo2.getSourceIcon(), notificationIconInfo2.getGroupKey());
                        default:
                            List list = (List) ((Map.Entry) obj).getValue();
                            if (list.size() != 1) {
                                list = null;
                            }
                            if (list == null || (notificationIconInfo = (NotificationIconInfo) list.get(0)) == null) {
                                return null;
                            }
                            return notificationIconInfo.getNotifKey();
                    }
                }
            }));
            ArrayList arrayList = new ArrayList();
            for (String str : set2) {
                if (set.contains(str)) {
                    str = null;
                }
                if (str != null) {
                    arrayList.add(str);
                }
            }
            List<NotificationIconInfo> visibleIcons = notificationIconsViewData2.getVisibleIcons();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : visibleIcons) {
                if (!set2.contains(((NotificationIconInfo) obj).getNotifKey())) {
                    arrayList2.add(obj);
                }
            }
            final int i3 = 2;
            Set set3 = SequencesKt___SequencesKt.toSet(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(notificationIconsViewData.getVisibleIcons()), new Function1() { // from class: com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconsViewData$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    NotificationIconInfo notificationIconInfo;
                    switch (i3) {
                        case 0:
                            return ((NotificationIconInfo) obj2).getNotifKey();
                        case 1:
                            return ((NotificationIconInfo) obj2).getNotifKey();
                        case 2:
                            NotificationIconInfo notificationIconInfo2 = (NotificationIconInfo) obj2;
                            return new IconGroupInfo(notificationIconInfo2.getSourceIcon(), notificationIconInfo2.getGroupKey());
                        default:
                            List list = (List) ((Map.Entry) obj2).getValue();
                            if (list.size() != 1) {
                                list = null;
                            }
                            if (list == null || (notificationIconInfo = (NotificationIconInfo) list.get(0)) == null) {
                                return null;
                            }
                            return notificationIconInfo.getNotifKey();
                    }
                }
            }));
            Sequence sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(arrayList2);
            NotificationIconsViewData$Companion$$ExternalSyntheticLambda3 notificationIconsViewData$Companion$$ExternalSyntheticLambda3 = new NotificationIconsViewData$Companion$$ExternalSyntheticLambda3();
            notificationIconsViewData$Companion$$ExternalSyntheticLambda3.f$0 = set3;
            VarHandle.storeStoreFence();
            Sequence sequenceFilter = SequencesKt___SequencesKt.filter(sequenceAsSequence, notificationIconsViewData$Companion$$ExternalSyntheticLambda3);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj2 : sequenceFilter) {
                NotificationIconInfo notificationIconInfo = (NotificationIconInfo) obj2;
                String groupKey = new IconGroupInfo(notificationIconInfo.getSourceIcon(), notificationIconInfo.getGroupKey()).getGroupKey();
                Object arrayList3 = linkedHashMap.get(groupKey);
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                    linkedHashMap.put(groupKey, arrayList3);
                }
                ((List) arrayList3).add(obj2);
            }
            final int i4 = 3;
            ArrayMap arrayMap = (ArrayMap) MapUtilsKt.mapValuesNotNullTo(linkedHashMap, new ArrayMap(0), new Function1() { // from class: com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconsViewData$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj22) {
                    NotificationIconInfo notificationIconInfo2;
                    switch (i4) {
                        case 0:
                            return ((NotificationIconInfo) obj22).getNotifKey();
                        case 1:
                            return ((NotificationIconInfo) obj22).getNotifKey();
                        case 2:
                            NotificationIconInfo notificationIconInfo22 = (NotificationIconInfo) obj22;
                            return new IconGroupInfo(notificationIconInfo22.getSourceIcon(), notificationIconInfo22.getGroupKey());
                        default:
                            List list = (List) ((Map.Entry) obj22).getValue();
                            if (list.size() != 1) {
                                list = null;
                            }
                            if (list == null || (notificationIconInfo2 = (NotificationIconInfo) list.get(0)) == null) {
                                return null;
                            }
                            return notificationIconInfo2.getNotifKey();
                    }
                }
            });
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            int size = arrayList2.size();
            while (i < size) {
                Object obj3 = arrayList2.get(i);
                i++;
                arrayList4.add(((NotificationIconInfo) obj3).getNotifKey());
            }
            return new Diff(arrayList, arrayList4, arrayMap);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Diff {
        private final List<String> added;
        private final Map<String, String> groupReplacements;
        private final List<String> removed;

        public Diff(List<String> list, List<String> list2, Map<String, String> map) {
            this.added = list;
            this.removed = list2;
            this.groupReplacements = map;
        }

        public final List<String> component1() {
            return this.added;
        }

        public final List<String> component2() {
            return this.removed;
        }

        public final Map<String, String> component3() {
            return this.groupReplacements;
        }

        public final Diff copy(List<String> list, List<String> list2, Map<String, String> map) {
            return new Diff(list, list2, map);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Diff)) {
                return false;
            }
            Diff diff = (Diff) obj;
            return Intrinsics.areEqual(this.added, diff.added) && Intrinsics.areEqual(this.removed, diff.removed) && Intrinsics.areEqual(this.groupReplacements, diff.groupReplacements);
        }

        public final List<String> getAdded() {
            return this.added;
        }

        public final Map<String, String> getGroupReplacements() {
            return this.groupReplacements;
        }

        public final List<String> getRemoved() {
            return this.removed;
        }

        public final int hashCode() {
            return this.groupReplacements.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.added.hashCode() * 31, 31, this.removed);
        }

        public String toString() {
            return "Diff(added=" + this.added + ", removed=" + this.removed + ", groupReplacements=" + this.groupReplacements + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class LimitType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LimitType[] $VALUES;
        public static final LimitType MaximumAmount;
        public static final LimitType MaximumIndex;

        static {
            LimitType limitType = new LimitType("MaximumAmount", 0);
            MaximumAmount = limitType;
            LimitType limitType2 = new LimitType("MaximumIndex", 1);
            MaximumIndex = limitType2;
            LimitType[] limitTypeArr = {limitType, limitType2};
            $VALUES = limitTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(limitTypeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static LimitType valueOf(String str) {
            return (LimitType) Enum.valueOf(LimitType.class, str);
        }

        public static LimitType[] values() {
            return (LimitType[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ NotificationIconsViewData(List list, int i, int i2) {
        list = (i2 & 1) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list;
        this((List<NotificationIconInfo>) list, (i2 & 2) != 0 ? list.size() : i, LimitType.MaximumAmount);
    }

    public final List<NotificationIconInfo> component1() {
        return this.visibleIcons;
    }

    public final LimitType component3() {
        return this.limitType;
    }

    public final NotificationIconsViewData copy(List<NotificationIconInfo> list, int i, LimitType limitType) {
        return new NotificationIconsViewData(list, i, limitType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotificationIconsViewData)) {
            return false;
        }
        NotificationIconsViewData notificationIconsViewData = (NotificationIconsViewData) obj;
        return Intrinsics.areEqual(this.visibleIcons, notificationIconsViewData.visibleIcons) && this.iconLimit == notificationIconsViewData.iconLimit && this.limitType == notificationIconsViewData.limitType;
    }

    public final int getIconLimit() {
        return this.iconLimit;
    }

    public final LimitType getLimitType() {
        return this.limitType;
    }

    public final List<NotificationIconInfo> getVisibleIcons() {
        return this.visibleIcons;
    }

    public final int hashCode() {
        return this.limitType.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.iconLimit, this.visibleIcons.hashCode() * 31, 31);
    }

    public String toString() {
        return "NotificationIconsViewData(visibleIcons=" + this.visibleIcons + ", iconLimit=" + this.iconLimit + ", limitType=" + this.limitType + ")";
    }

    public NotificationIconsViewData(List<NotificationIconInfo> list, int i, LimitType limitType) {
        this.visibleIcons = list;
        this.iconLimit = i;
        this.limitType = limitType;
    }
}
