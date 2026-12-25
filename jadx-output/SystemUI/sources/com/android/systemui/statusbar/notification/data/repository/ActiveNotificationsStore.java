package com.android.systemui.statusbar.notification.data.repository;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.shared.ActiveBundleModel;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationEntryModel;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationGroupModel;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationModel;
import com.android.systemui.statusbar.notification.shared.ActivePipelineEntryModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ActiveNotificationsStore {
    private final Map<String, ActiveBundleModel> bundles;
    private final Map<String, ActiveNotificationGroupModel> groups;
    private final Map<String, ActiveNotificationModel> individuals;
    private final Map<String, Integer> rankingsMap;
    private final List<Key> renderList;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public abstract class Key {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class Bundle extends Key {
            private final String key;

            public Bundle(String str) {
                this.key = str;
            }

            public final String component1() {
                return this.key;
            }

            public final Bundle copy(String str) {
                return new Bundle(str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Bundle) && Intrinsics.areEqual(this.key, ((Bundle) obj).key);
            }

            public final String getKey() {
                return this.key;
            }

            public final int hashCode() {
                return this.key.hashCode();
            }

            public String toString() {
                return Bundler$$ExternalSyntheticOutline0.m("Bundle(key=", this.key, ")");
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes.dex */
        public final class Group extends Key {
            private final String key;

            public Group(String str) {
                this.key = str;
            }

            public final String component1() {
                return this.key;
            }

            public final Group copy(String str) {
                return new Group(str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Group) && Intrinsics.areEqual(this.key, ((Group) obj).key);
            }

            public final String getKey() {
                return this.key;
            }

            public final int hashCode() {
                return this.key.hashCode();
            }

            public String toString() {
                return Bundler$$ExternalSyntheticOutline0.m("Group(key=", this.key, ")");
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes.dex */
        public final class Individual extends Key {
            private final String key;

            public Individual(String str) {
                this.key = str;
            }

            public final String component1() {
                return this.key;
            }

            public final Individual copy(String str) {
                return new Individual(str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Individual) && Intrinsics.areEqual(this.key, ((Individual) obj).key);
            }

            public final String getKey() {
                return this.key;
            }

            public final int hashCode() {
                return this.key.hashCode();
            }

            public String toString() {
                return Bundler$$ExternalSyntheticOutline0.m("Individual(key=", this.key, ")");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ActiveNotificationsStore(Map<String, ActiveBundleModel> map, Map<String, ActiveNotificationGroupModel> map2, Map<String, ActiveNotificationModel> map3, List<? extends Key> list, Map<String, Integer> map4) {
        this.bundles = map;
        this.groups = map2;
        this.individuals = map3;
        this.renderList = list;
        this.rankingsMap = map4;
    }

    public final Map<String, ActiveBundleModel> component1() {
        return this.bundles;
    }

    public final Map<String, ActiveNotificationGroupModel> component2() {
        return this.groups;
    }

    public final Map<String, ActiveNotificationModel> component3() {
        return this.individuals;
    }

    public final List<Key> component4() {
        return this.renderList;
    }

    public final Map<String, Integer> component5() {
        return this.rankingsMap;
    }

    public final ActiveNotificationsStore copy(Map<String, ActiveBundleModel> map, Map<String, ActiveNotificationGroupModel> map2, Map<String, ActiveNotificationModel> map3, List<? extends Key> list, Map<String, Integer> map4) {
        return new ActiveNotificationsStore(map, map2, map3, list, map4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActiveNotificationsStore)) {
            return false;
        }
        ActiveNotificationsStore activeNotificationsStore = (ActiveNotificationsStore) obj;
        return Intrinsics.areEqual(this.bundles, activeNotificationsStore.bundles) && Intrinsics.areEqual(this.groups, activeNotificationsStore.groups) && Intrinsics.areEqual(this.individuals, activeNotificationsStore.individuals) && Intrinsics.areEqual(this.renderList, activeNotificationsStore.renderList) && Intrinsics.areEqual(this.rankingsMap, activeNotificationsStore.rankingsMap);
    }

    public final ActivePipelineEntryModel get(Key key) {
        if (key instanceof Key.Bundle) {
            return this.bundles.get(((Key.Bundle) key).getKey());
        }
        if (key instanceof Key.Group) {
            return this.groups.get(((Key.Group) key).getKey());
        }
        if (key instanceof Key.Individual) {
            return this.individuals.get(((Key.Individual) key).getKey());
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public final Map<String, ActiveBundleModel> getBundles() {
        return this.bundles;
    }

    public final Map<String, ActiveNotificationGroupModel> getGroups() {
        return this.groups;
    }

    public final Map<String, ActiveNotificationModel> getIndividuals() {
        return this.individuals;
    }

    public final Map<String, Integer> getRankingsMap() {
        return this.rankingsMap;
    }

    public final List<Key> getRenderList() {
        return this.renderList;
    }

    public final int hashCode() {
        return this.rankingsMap.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((this.individuals.hashCode() + ((this.groups.hashCode() + (this.bundles.hashCode() * 31)) * 31)) * 31, 31, this.renderList);
    }

    public String toString() {
        return "ActiveNotificationsStore(bundles=" + this.bundles + ", groups=" + this.groups + ", individuals=" + this.individuals + ", renderList=" + this.renderList + ", rankingsMap=" + this.rankingsMap + ")";
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Builder {
        private final Map<String, ActiveBundleModel> bundles = new LinkedHashMap();
        private final Map<String, ActiveNotificationGroupModel> groups = new LinkedHashMap();
        private final Map<String, ActiveNotificationModel> individuals = new LinkedHashMap();
        private final List<Key> renderList = new ArrayList();
        private Map<String, Integer> rankingsMap = MapsKt__MapsKt.emptyMap();

        public final void addBundle(ActiveBundleModel activeBundleModel) {
            this.renderList.add(new Key.Bundle(activeBundleModel.getKey()));
            this.bundles.put(activeBundleModel.getKey(), activeBundleModel);
            for (ActiveNotificationEntryModel activeNotificationEntryModel : activeBundleModel.getChildren()) {
                if (activeNotificationEntryModel instanceof ActiveNotificationGroupModel) {
                    trackNotifGroup((ActiveNotificationGroupModel) activeNotificationEntryModel);
                } else if (!(activeNotificationEntryModel instanceof ActiveNotificationModel)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return;
                } else {
                    ActiveNotificationModel activeNotificationModel = (ActiveNotificationModel) activeNotificationEntryModel;
                    this.individuals.put(activeNotificationModel.getKey(), activeNotificationModel);
                }
            }
        }

        public final void addIndividualNotif(ActiveNotificationModel activeNotificationModel) {
            this.renderList.add(new Key.Individual(activeNotificationModel.getKey()));
            this.individuals.put(activeNotificationModel.getKey(), activeNotificationModel);
        }

        public final void addNotifEntry(ActivePipelineEntryModel activePipelineEntryModel) {
            if (activePipelineEntryModel instanceof ActiveBundleModel) {
                addBundle((ActiveBundleModel) activePipelineEntryModel);
            } else if (activePipelineEntryModel instanceof ActiveNotificationEntryModel) {
                addNotifEntry((ActiveNotificationEntryModel) activePipelineEntryModel);
            } else {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            }
        }

        public final void addNotifGroup(ActiveNotificationGroupModel activeNotificationGroupModel) {
            this.renderList.add(new Key.Group(activeNotificationGroupModel.getKey()));
            trackNotifGroup(activeNotificationGroupModel);
        }

        public final ActiveNotificationsStore build() {
            return new ActiveNotificationsStore(this.bundles, this.groups, this.individuals, this.renderList, this.rankingsMap);
        }

        public final void setRankingsMap(Map<String, Integer> map) {
            this.rankingsMap = MapsKt__MapsKt.toMap(map);
        }

        public final void trackNotifGroup(ActiveNotificationGroupModel activeNotificationGroupModel) {
            this.groups.put(activeNotificationGroupModel.getKey(), activeNotificationGroupModel);
            this.individuals.put(activeNotificationGroupModel.getSummary().getKey(), activeNotificationGroupModel.getSummary());
            for (ActiveNotificationModel activeNotificationModel : activeNotificationGroupModel.getChildren()) {
                this.individuals.put(activeNotificationModel.getKey(), activeNotificationModel);
            }
        }

        public final void addNotifEntry(ActiveNotificationEntryModel activeNotificationEntryModel) {
            if (activeNotificationEntryModel instanceof ActiveNotificationModel) {
                addIndividualNotif((ActiveNotificationModel) activeNotificationEntryModel);
            } else if (activeNotificationEntryModel instanceof ActiveNotificationGroupModel) {
                addNotifGroup((ActiveNotificationGroupModel) activeNotificationEntryModel);
            } else {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            }
        }
    }
}
