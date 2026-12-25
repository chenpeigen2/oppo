package com.android.systemui.statusbar.notification.domain.interactor;

import android.content.Context;
import android.util.ArrayMap;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.provider.SectionStyleProvider;
import com.android.systemui.statusbar.notification.data.repository.ActiveNotificationsStore;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationGroupModel;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ActiveNotificationsStoreBuilder {
    private final ActiveNotificationsStore.Builder builder = new ActiveNotificationsStore.Builder();
    private final Context context;
    private final ActiveNotificationsStore existingModels;
    private final SectionStyleProvider sectionStyleProvider;

    public ActiveNotificationsStoreBuilder(ActiveNotificationsStore activeNotificationsStore, SectionStyleProvider sectionStyleProvider, Context context) {
        this.existingModels = activeNotificationsStore;
        this.sectionStyleProvider = sectionStyleProvider;
        this.context = context;
    }

    public static void flatMapToRankingsMap(ListEntry listEntry, ArrayMap arrayMap) {
        if (listEntry instanceof NotificationEntry) {
            arrayMap.put(listEntry.getKey(), Integer.valueOf(((NotificationEntry) listEntry).getRanking().getRank()));
            return;
        }
        if (listEntry instanceof GroupEntry) {
            GroupEntry groupEntry = (GroupEntry) listEntry;
            NotificationEntry summary = groupEntry.getSummary();
            if (summary != null) {
                arrayMap.put(summary.getKey(), Integer.valueOf(summary.getRanking().getRank()));
            }
            for (NotificationEntry notificationEntry : groupEntry.getChildren()) {
                arrayMap.put(notificationEntry.getKey(), Integer.valueOf(notificationEntry.getRanking().getRank()));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0044 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void addPipelineEntry(com.android.systemui.statusbar.notification.collection.PipelineEntry r12) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsStoreBuilder.addPipelineEntry(com.android.systemui.statusbar.notification.collection.PipelineEntry):void");
    }

    public final ActiveNotificationsStore build() {
        return this.builder.build();
    }

    public final void setRankingsMap(List<? extends PipelineEntry> list) {
        ActiveNotificationsStore.Builder builder = this.builder;
        ArrayMap arrayMap = new ArrayMap();
        for (PipelineEntry pipelineEntry : list) {
            if (pipelineEntry instanceof BundleEntry) {
                Iterator<ListEntry> it = ((BundleEntry) pipelineEntry).getChildren().iterator();
                while (it.hasNext()) {
                    flatMapToRankingsMap(it.next(), arrayMap);
                }
            } else {
                if (!(pipelineEntry instanceof ListEntry)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return;
                }
                flatMapToRankingsMap((ListEntry) pipelineEntry, arrayMap);
            }
        }
        builder.setRankingsMap(arrayMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0421 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x023e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.android.systemui.statusbar.notification.shared.ActiveNotificationModel toModel(com.android.systemui.statusbar.notification.collection.NotificationEntry r46, boolean r47, boolean r48, boolean r49, java.lang.Integer r50) {
        /*
            Method dump skipped, instructions count: 1106
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsStoreBuilder.toModel(com.android.systemui.statusbar.notification.collection.NotificationEntry, boolean, boolean, boolean, java.lang.Integer):com.android.systemui.statusbar.notification.shared.ActiveNotificationModel");
    }

    public final ActiveNotificationGroupModel toModel(GroupEntry groupEntry) {
        boolean z;
        boolean z2;
        NotificationEntry summary = groupEntry.getSummary();
        ActiveNotificationGroupModel activeNotificationGroupModel = null;
        if (summary == null) {
            return null;
        }
        List<NotificationEntry> children = groupEntry.getChildren();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(children, 10));
        for (NotificationEntry notificationEntry : children) {
            notificationEntry.getClass();
            ActiveNotificationsStoreBuilder activeNotificationsStoreBuilder = this;
            arrayList.add(activeNotificationsStoreBuilder.toModel(notificationEntry, false, false, false, null));
            this = activeNotificationsStoreBuilder;
        }
        ActiveNotificationsStoreBuilder activeNotificationsStoreBuilder2 = this;
        if (arrayList.isEmpty()) {
            z = true;
        } else {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (!((ActiveNotificationModel) obj).isOplusNormalSilent) {
                    z = false;
                    break;
                }
            }
            z = true;
        }
        if (arrayList.isEmpty()) {
            z2 = false;
            break;
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                if (!((ActiveNotificationModel) obj2).isHideStatusBarNotification) {
                    z2 = false;
                    break;
                }
            }
        }
        z2 = true;
        ActiveNotificationModel model = activeNotificationsStoreBuilder2.toModel(summary, true ^ arrayList.isEmpty(), z, z2, Integer.valueOf(groupEntry.getUntruncatedChildCount()));
        ActiveNotificationsStore activeNotificationsStore = activeNotificationsStoreBuilder2.existingModels;
        String key = groupEntry.getKey();
        ActiveNotificationGroupModel activeNotificationGroupModel2 = activeNotificationsStore.getGroups().get(key);
        if (activeNotificationGroupModel2 != null) {
            if (Intrinsics.areEqual(key, activeNotificationGroupModel2.getKey()) && model.equals(activeNotificationGroupModel2.getSummary()) && arrayList.equals(activeNotificationGroupModel2.getChildren())) {
                activeNotificationGroupModel = activeNotificationGroupModel2;
            }
            if (activeNotificationGroupModel != null) {
                return activeNotificationGroupModel;
            }
        }
        return new ActiveNotificationGroupModel(key, model, arrayList);
    }
}
