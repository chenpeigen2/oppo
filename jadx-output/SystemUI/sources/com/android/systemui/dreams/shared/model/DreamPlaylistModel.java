package com.android.systemui.dreams.shared.model;

import android.service.dreams.DreamItem;
import android.service.dreams.DreamPlaylist;
import com.android.systemui.dreams.shared.model.DreamItemModel;
import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.TableRowLogger;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DreamPlaylistModel implements Diffable {
    public static final Companion Companion;
    private static final DreamPlaylistModel EMPTY;
    private final Integer activeIndex;
    private final List<DreamItemModel> dreams;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final DreamPlaylistModel from(DreamPlaylist dreamPlaylist) {
            List<DreamItem> dreams = dreamPlaylist.getDreams();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(dreams, 10));
            for (DreamItem dreamItem : dreams) {
                DreamItemModel.Companion companion = DreamItemModel.Companion;
                dreamItem.getClass();
                arrayList.add(companion.from(dreamItem));
            }
            Integer numValueOf = Integer.valueOf(dreamPlaylist.getActiveIndex());
            if (numValueOf.intValue() == -1) {
                numValueOf = null;
            }
            return new DreamPlaylistModel(arrayList, numValueOf);
        }

        public final DreamPlaylistModel getEMPTY() {
            return DreamPlaylistModel.EMPTY;
        }
    }

    static {
        Companion companion = new Companion();
        Companion = companion;
        EMPTY = companion.from(DreamPlaylist.EMPTY);
    }

    public DreamPlaylistModel(List<DreamItemModel> list, Integer num) {
        this.dreams = list;
        this.activeIndex = num;
        if (num == null || CollectionsKt__CollectionsKt.getIndices(list).contains(num.intValue())) {
            return;
        }
        throw new IllegalArgumentException(("Active index " + num + " is out of bounds for playlist of size " + list.size()).toString());
    }

    public final List<DreamItemModel> component1() {
        return this.dreams;
    }

    public final DreamPlaylistModel copy(List<DreamItemModel> list, Integer num) {
        return new DreamPlaylistModel(list, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DreamPlaylistModel)) {
            return false;
        }
        DreamPlaylistModel dreamPlaylistModel = (DreamPlaylistModel) obj;
        return Intrinsics.areEqual(this.dreams, dreamPlaylistModel.dreams) && Intrinsics.areEqual(this.activeIndex, dreamPlaylistModel.activeIndex);
    }

    public final DreamItemModel getActiveDream() {
        Integer num = this.activeIndex;
        if (num == null) {
            return null;
        }
        return (DreamItemModel) CollectionsKt___CollectionsKt.getOrNull(this.dreams, num.intValue());
    }

    public final List<DreamItemModel> getDreams() {
        return this.dreams;
    }

    public final DreamItemModel getNextDream() {
        Integer num = this.activeIndex;
        if (num != null) {
            int iIntValue = num.intValue();
            List<DreamItemModel> list = this.dreams;
            DreamItemModel dreamItemModel = list.isEmpty() ? null : list.get(Math.floorMod(iIntValue + 1, list.size()));
            if (dreamItemModel != null && !dreamItemModel.equals(getActiveDream())) {
                return dreamItemModel;
            }
        }
        return null;
    }

    public final DreamItemModel getPreviousDream() {
        Integer num = this.activeIndex;
        if (num != null) {
            int iIntValue = num.intValue();
            List<DreamItemModel> list = this.dreams;
            DreamItemModel dreamItemModel = list.isEmpty() ? null : list.get(Math.floorMod(iIntValue - 1, list.size()));
            if (dreamItemModel != null && !dreamItemModel.equals(getActiveDream())) {
                return dreamItemModel;
            }
        }
        return null;
    }

    public final int hashCode() {
        int iHashCode = this.dreams.hashCode() * 31;
        Integer num = this.activeIndex;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    @Override // com.android.systemui.log.table.Diffable
    public void logDiffs(DreamPlaylistModel dreamPlaylistModel, TableRowLogger tableRowLogger) {
        if (!Intrinsics.areEqual(dreamPlaylistModel.dreams, this.dreams)) {
            tableRowLogger.logChange("dreams", this.dreams.toString());
        }
        if (Intrinsics.areEqual(dreamPlaylistModel.activeIndex, this.activeIndex)) {
            return;
        }
        tableRowLogger.logChange("activeIndex", String.valueOf(this.activeIndex));
    }

    @Override // com.android.systemui.log.table.Diffable
    public void logFull(TableRowLogger tableRowLogger) {
        tableRowLogger.logChange("dreams", this.dreams.toString());
        tableRowLogger.logChange("activeIndex", String.valueOf(this.activeIndex));
    }

    public String toString() {
        return "DreamPlaylistModel(dreams=" + this.dreams + ", activeIndex=" + this.activeIndex + ")";
    }
}
