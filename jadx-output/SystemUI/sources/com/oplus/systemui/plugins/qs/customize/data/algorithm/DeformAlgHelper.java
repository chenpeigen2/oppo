package com.oplus.systemui.plugins.qs.customize.data.algorithm;

import android.util.SparseArray;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity;
import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import com.oplus.systemui.plugins.qs.customize.data.model.TileConfigKt;
import com.oplusos.systemui.common.model.Loc;
import com.oplusos.systemui.common.model.LocCache;
import com.oplusos.systemui.common.model.SpanCache;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.model.SpanSizeKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DeformAlgHelper {
    public static final DeformAlgHelper INSTANCE = new DeformAlgHelper();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DeformRecord {
        public boolean ignoreOneXOne;
        private final Loc startLoc;
        private final SpanSize startSize;
        public final boolean toRight;
        private final LinkedHashMap<TileConfig, Integer> pushTiles = new LinkedHashMap<>();
        private final SparseArray<TileConfig> reRangeTiles = new SparseArray<>();
        public boolean canPush = true;

        public DeformRecord(Loc loc, SpanSize spanSize, boolean z) {
            this.startLoc = loc;
            this.startSize = spanSize;
            this.toRight = z;
        }

        public final Loc component1() {
            return this.startLoc;
        }

        public final SpanSize component2() {
            return this.startSize;
        }

        public final DeformRecord copy(Loc loc, SpanSize spanSize, boolean z) {
            return new DeformRecord(loc, spanSize, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DeformRecord)) {
                return false;
            }
            DeformRecord deformRecord = (DeformRecord) obj;
            return Intrinsics.areEqual(this.startLoc, deformRecord.startLoc) && Intrinsics.areEqual(this.startSize, deformRecord.startSize) && this.toRight == deformRecord.toRight;
        }

        public final boolean getCanPush() {
            return this.canPush;
        }

        public final boolean getIgnoreOneXOne() {
            return this.ignoreOneXOne;
        }

        public final LinkedHashMap<TileConfig, Integer> getPushTiles() {
            return this.pushTiles;
        }

        public final SparseArray<TileConfig> getReRangeTiles() {
            return this.reRangeTiles;
        }

        public final Loc getStartLoc() {
            return this.startLoc;
        }

        public final SpanSize getStartSize() {
            return this.startSize;
        }

        public final boolean getToRight() {
            return this.toRight;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.toRight) + ((this.startSize.hashCode() + (this.startLoc.hashCode() * 31)) * 31);
        }

        public final void setCanPush(boolean z) {
            this.canPush = z;
        }

        public final void setIgnoreOneXOne(boolean z) {
            this.ignoreOneXOne = z;
        }

        public String toString() {
            Loc loc = this.startLoc;
            SpanSize spanSize = this.startSize;
            StringBuilder sb = new StringBuilder("DeformRecord(startLoc=");
            sb.append(loc);
            sb.append(", startSize=");
            sb.append(spanSize);
            sb.append(", toRight=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.toRight);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LocInfo {
        public int emptyCountBehind;
        private final Loc loc;
        private final TileConfig tile;

        public LocInfo(Loc loc, TileConfig tileConfig, int i) {
            this.loc = loc;
            this.tile = tileConfig;
            this.emptyCountBehind = i;
        }

        public final Loc component1() {
            return this.loc;
        }

        public final TileConfig component2() {
            return this.tile;
        }

        public final LocInfo copy(Loc loc, TileConfig tileConfig, int i) {
            return new LocInfo(loc, tileConfig, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LocInfo)) {
                return false;
            }
            LocInfo locInfo = (LocInfo) obj;
            return Intrinsics.areEqual(this.loc, locInfo.loc) && Intrinsics.areEqual(this.tile, locInfo.tile) && this.emptyCountBehind == locInfo.emptyCountBehind;
        }

        public final int getEmptyCountBehind() {
            return this.emptyCountBehind;
        }

        public final Loc getLoc() {
            return this.loc;
        }

        public final TileConfig getTile() {
            return this.tile;
        }

        public final int hashCode() {
            int iHashCode = this.loc.hashCode() * 31;
            TileConfig tileConfig = this.tile;
            return Integer.hashCode(this.emptyCountBehind) + ((iHashCode + (tileConfig == null ? 0 : tileConfig.hashCode())) * 31);
        }

        public final void setEmptyCountBehind(int i) {
            this.emptyCountBehind = i;
        }

        public String toString() {
            Loc loc = this.loc;
            TileConfig tileConfig = this.tile;
            int i = this.emptyCountBehind;
            StringBuilder sb = new StringBuilder("LocInfo(loc=");
            sb.append(loc);
            sb.append(", tile=");
            sb.append(tileConfig);
            sb.append(", emptyCountBehind=");
            return SurfaceContainer$$ExternalSyntheticOutline0.m(i, ")", sb);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OrderDetails {
        public final boolean doDeform;
        public final boolean toRight;

        public OrderDetails(boolean z, boolean z2) {
            this.toRight = z;
            this.doDeform = z2;
        }

        public final OrderDetails copy(boolean z, boolean z2) {
            return new OrderDetails(z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OrderDetails)) {
                return false;
            }
            OrderDetails orderDetails = (OrderDetails) obj;
            return this.toRight == orderDetails.toRight && this.doDeform == orderDetails.doDeform;
        }

        public final boolean getDoDeform() {
            return this.doDeform;
        }

        public final boolean getToRight() {
            return this.toRight;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.doDeform) + (Boolean.hashCode(this.toRight) * 31);
        }

        public String toString() {
            return IconProvider$$ExternalSyntheticOutline0.m("OrderDetails(toRight=", ", doDeform=", ")", this.toRight, this.doDeform);
        }
    }

    public static int calculateDeformDirection(SpanSize spanSize, SpanSize spanSize2) {
        int colSpan = spanSize2.getColSpan() - spanSize.getColSpan();
        int rowSpan = spanSize2.getRowSpan() - spanSize.getRowSpan();
        if (colSpan > 0) {
            if (rowSpan > 0) {
                return 5;
            }
            return rowSpan == 0 ? 2 : 6;
        }
        if (colSpan == 0) {
            return rowSpan > 0 ? 4 : 3;
        }
        if (rowSpan > 0) {
            return 8;
        }
        return rowSpan == 0 ? 1 : 7;
    }

    public static void deformToLeftOrTop(List list, TileConfig tileConfig, SpanSize spanSize, boolean z) {
        int tileIndex = LocationAlgHelper.getTileIndex(tileConfig);
        if (z) {
            list.set(tileIndex, TileConfig.copy$default(tileConfig, null, spanSize, null, null, 13));
        }
    }

    public static boolean deformToRightOrBottom(List list, TileConfig tileConfig, GridInfoEntity gridInfoEntity, SpanSize spanSize, SpanSize spanSize2, OrderDetails orderDetails) {
        Set tilesInStartLoc;
        Loc loc;
        int i;
        int startCol;
        int startRow;
        boolean toRight = orderDetails.getToRight();
        boolean doDeform = orderDetails.getDoDeform();
        int colSpan = spanSize2.getColSpan() - spanSize.getColSpan();
        int rowSpan = spanSize2.getRowSpan() - spanSize.getRowSpan();
        SpanSize spanSize3 = SpanCache.INSTANCE.spanSize(colSpan, rowSpan);
        Loc location = tileConfig.getLocation();
        int pageIndex = location.getPageIndex();
        int rowSpan2 = toRight ? spanSize.getRowSpan() * colSpan : spanSize.getColSpan() * rowSpan;
        int pageIndex2 = location.getPageIndex();
        int gridCol = gridInfoEntity.getGridCol();
        int i2 = 0;
        for (int i3 = 0; i3 < gridCol; i3++) {
            int gridRow = gridInfoEntity.getGridRow();
            int i4 = 0;
            while (i4 < gridRow) {
                boolean z = doDeform;
                SpanSize spanSize4 = spanSize3;
                if (!LocationAlgHelper.INSTANCE.isLocationUsed(LocCache.INSTANCE.loc(pageIndex2, i3, i4))) {
                    i2++;
                }
                i4++;
                doDeform = z;
                spanSize3 = spanSize4;
            }
        }
        boolean z2 = doDeform;
        SpanSize spanSize5 = spanSize3;
        int i5 = 0;
        if (i2 - rowSpan2 >= 0) {
            DeformRecord deformRecord = new DeformRecord(location, tileConfig.getSize(), toRight);
            if (toRight) {
                loc = LocCache.INSTANCE.loc(pageIndex, spanSize.getColSpan() + location.getStartCol(), location.getStartRow());
                tilesInStartLoc = getTilesInStartLoc(loc, SpanCache.INSTANCE.spanSize(colSpan, spanSize.getRowSpan()), gridInfoEntity);
            } else {
                Loc loc2 = LocCache.INSTANCE.loc(pageIndex, location.getStartCol(), spanSize.getRowSpan() + location.getStartRow());
                tilesInStartLoc = getTilesInStartLoc(loc2, SpanCache.INSTANCE.spanSize(spanSize.getColSpan(), rowSpan), gridInfoEntity);
                loc = loc2;
                colSpan = rowSpan;
            }
            if (tilesInStartLoc != null) {
                tryPushTiles(tilesInStartLoc, gridInfoEntity, loc, colSpan, deformRecord);
                if (!deformRecord.getCanPush()) {
                    deformRecord.setIgnoreOneXOne(true);
                    deformRecord.setCanPush(true);
                    deformRecord.getPushTiles().clear();
                    tryPushTiles(tilesInStartLoc, gridInfoEntity, loc, colSpan, deformRecord);
                }
                if (deformRecord.getCanPush()) {
                    SpanSize spanSize6 = SpanCache.INSTANCE.spanSize(spanSize5.getColSpan() + tileConfig.getSize().getColSpan(), spanSize5.getRowSpan() + tileConfig.getSize().getRowSpan());
                    if (z2) {
                        TileConfig tileConfigCopy$default = TileConfig.copy$default(tileConfig, null, spanSize6, null, null, 13);
                        list.set(LocationAlgHelper.getTileIndex(tileConfig), tileConfigCopy$default);
                        for (Map.Entry<TileConfig, Integer> entry : deformRecord.getPushTiles().entrySet()) {
                            TileConfig key = entry.getKey();
                            int iIntValue = entry.getValue().intValue();
                            if (toRight) {
                                startCol = key.getLocation().getStartCol() + iIntValue;
                                startRow = key.getLocation().getStartRow();
                            } else {
                                startCol = key.getLocation().getStartCol();
                                startRow = iIntValue + key.getLocation().getStartRow();
                            }
                            TileConfig tileConfigReplaceLoc = TileConfigKt.replaceLoc(key, LocCache.INSTANCE.loc(key.getLocation().getPageIndex(), startCol, startRow));
                            list.set(LocationAlgHelper.getTileIndex(key), tileConfigReplaceLoc);
                            LocationAlgHelper.updateLocUseInfo(key.getLocation(), key.getSize(), null);
                            LocationAlgHelper.updateLocUseInfo(tileConfigReplaceLoc.getLocation(), tileConfigReplaceLoc.getSize(), tileConfigReplaceLoc);
                        }
                        LocationAlgHelper.updateLocUseInfo(tileConfigCopy$default.getLocation(), tileConfigCopy$default.getSize(), tileConfigCopy$default);
                        ArrayList arrayList = new ArrayList();
                        int gridRow2 = gridInfoEntity.getGridRow();
                        for (int i6 = 0; i6 < gridRow2; i6++) {
                            int gridCol2 = gridInfoEntity.getGridCol();
                            int i7 = i5;
                            while (i7 < gridCol2) {
                                Loc loc3 = LocCache.INSTANCE.loc(pageIndex, i7, i6);
                                TileConfig locTile = LocationAlgHelper.getLocTile(loc3);
                                if (locTile == null || SpanSizeKt.isOneXOne(locTile.getSize())) {
                                    i = i5;
                                    arrayList.add(new LocInfo(loc3, locTile, i));
                                } else {
                                    i = i5;
                                }
                                i7++;
                                i5 = i;
                            }
                        }
                        int i8 = i5;
                        int i9 = i8;
                        for (int size = arrayList.size() - 1; -1 < size; size--) {
                            LocInfo locInfo = (LocInfo) arrayList.get(size);
                            i9 += locInfo.getTile() == null ? 1 : i8;
                            locInfo.setEmptyCountBehind(i9);
                        }
                        SparseArray<TileConfig> reRangeTiles = deformRecord.getReRangeTiles();
                        LinkedList linkedList = new LinkedList();
                        SparseArray sparseArray = new SparseArray(gridInfoEntity.getGridRow() * gridInfoEntity.getGridCol());
                        int i10 = i8;
                        int i11 = i10;
                        while (i10 < reRangeTiles.size() && i11 < arrayList.size()) {
                            TileConfig tileConfigValueAt = reRangeTiles.valueAt(i10);
                            LocInfo locInfo2 = (LocInfo) arrayList.get(i11);
                            TileConfig tile = locInfo2.getTile();
                            int emptyCountBehind = locInfo2.getEmptyCountBehind();
                            int locIndex = LocationAlgHelper.getLocIndex(tileConfigValueAt.getLocation());
                            int locIndex2 = LocationAlgHelper.getLocIndex(locInfo2.getLoc());
                            int size2 = reRangeTiles.size() - i10;
                            if (locIndex <= locIndex2 && emptyCountBehind >= size2) {
                                linkedList.offer(locInfo2.getLoc());
                                sparseArray.put(reRangeTiles.keyAt(i10), tileConfigValueAt);
                                if (tile != null) {
                                    sparseArray.put(LocationAlgHelper.getTileIndex(tile), tile);
                                }
                                i10++;
                            } else if (locIndex > locIndex2 && (emptyCountBehind < size2 || (emptyCountBehind == size2 && tile == null))) {
                                linkedList.offer(locInfo2.getLoc());
                                if (tile != null) {
                                    sparseArray.put(LocationAlgHelper.getTileIndex(tile), tile);
                                }
                            } else if (locIndex <= locIndex2) {
                                sparseArray.put(reRangeTiles.keyAt(i10), tileConfigValueAt);
                                i10++;
                            } else if (sparseArray.size() > linkedList.size()) {
                                linkedList.offer(locInfo2.getLoc());
                                if (tile != null) {
                                    sparseArray.put(LocationAlgHelper.getTileIndex(tile), tile);
                                }
                            }
                            i11++;
                        }
                        while (i10 < reRangeTiles.size()) {
                            sparseArray.put(reRangeTiles.keyAt(i10), reRangeTiles.valueAt(i10));
                            i10++;
                        }
                        while (sparseArray.size() > linkedList.size() && i11 < arrayList.size()) {
                            int i12 = i11 + 1;
                            LocInfo locInfo3 = (LocInfo) arrayList.get(i11);
                            linkedList.offer(locInfo3.getLoc());
                            TileConfig tile2 = locInfo3.getTile();
                            if (tile2 != null) {
                                sparseArray.put(LocationAlgHelper.getTileIndex(tile2), tile2);
                            }
                            i11 = i12;
                        }
                        if (sparseArray.size() == linkedList.size()) {
                            int size3 = sparseArray.size();
                            for (int i13 = i8; i13 < size3; i13++) {
                                list.set(sparseArray.keyAt(i13), TileConfigKt.replaceLoc((TileConfig) sparseArray.valueAt(i13), (Loc) linkedList.poll()));
                            }
                        }
                    } else {
                        SparseArray<TileConfig> reRangeTiles2 = deformRecord.getReRangeTiles();
                        int size4 = reRangeTiles2.size();
                        for (int i14 = 0; i14 < size4; i14++) {
                            reRangeTiles2.keyAt(i14);
                            TileConfig tileConfigValueAt2 = reRangeTiles2.valueAt(i14);
                            LocationAlgHelper.updateLocUseInfo(tileConfigValueAt2.getLocation(), tileConfigValueAt2.getSize(), tileConfigValueAt2);
                        }
                    }
                    return true;
                }
                SparseArray<TileConfig> reRangeTiles3 = deformRecord.getReRangeTiles();
                int size5 = reRangeTiles3.size();
                for (int i15 = 0; i15 < size5; i15++) {
                    reRangeTiles3.keyAt(i15);
                    TileConfig tileConfigValueAt3 = reRangeTiles3.valueAt(i15);
                    LocationAlgHelper.updateLocUseInfo(tileConfigValueAt3.getLocation(), tileConfigValueAt3.getSize(), tileConfigValueAt3);
                }
            }
        }
        return false;
    }

    public static Set getTilesInStartLoc(Loc loc, SpanSize spanSize, GridInfoEntity gridInfoEntity) {
        int startCol = loc.getStartCol();
        int colSpan = (spanSize.getColSpan() + startCol) - 1;
        int startRow = loc.getStartRow();
        int rowSpan = (spanSize.getRowSpan() + startRow) - 1;
        if (colSpan >= gridInfoEntity.getGridCol() || rowSpan >= gridInfoEntity.getGridRow()) {
            return null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (startRow <= rowSpan) {
            while (true) {
                if (startCol <= colSpan) {
                    int i = startCol;
                    while (true) {
                        TileConfig locTile = LocationAlgHelper.getLocTile(LocCache.INSTANCE.loc(loc.getPageIndex(), i, startRow));
                        if (locTile != null) {
                            linkedHashSet.add(locTile);
                        }
                        if (i == colSpan) {
                            break;
                        }
                        i++;
                    }
                }
                if (startRow == rowSpan) {
                    break;
                }
                startRow++;
            }
        }
        return linkedHashSet;
    }

    public static void tryPushTiles(Set set, GridInfoEntity gridInfoEntity, Loc loc, int i, DeformRecord deformRecord) {
        int i2;
        Loc loc2;
        Loc loc3;
        SpanSize spanSize;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            TileConfig tileConfig = (TileConfig) it.next();
            if (!deformRecord.getCanPush()) {
                return;
            }
            if (deformRecord.getIgnoreOneXOne() && SpanSizeKt.isOneXOne(tileConfig.getSize())) {
                int tileIndex = LocationAlgHelper.getTileIndex(tileConfig);
                if (tileIndex != -1 && deformRecord.getReRangeTiles().get(tileIndex) == null) {
                    deformRecord.getReRangeTiles().put(tileIndex, tileConfig);
                    LocationAlgHelper.updateLocUseInfo(tileConfig.getLocation(), tileConfig.getSize(), null);
                }
            } else {
                if (!deformRecord.getPushTiles().containsKey(tileConfig)) {
                    boolean toRight = deformRecord.getToRight();
                    if (toRight) {
                        if (tileConfig.getLocation().getStartRow() >= deformRecord.getStartLoc().getStartRow()) {
                            if (tileConfig.getSize().getRowSpan() + tileConfig.getLocation().getStartRow() > deformRecord.getStartSize().getRowSpan() + deformRecord.getStartLoc().getStartRow()) {
                            }
                        }
                        deformRecord.setCanPush(false);
                        return;
                    }
                    if (tileConfig.getLocation().getStartCol() >= deformRecord.getStartLoc().getStartCol()) {
                        if (tileConfig.getSize().getColSpan() + tileConfig.getLocation().getStartCol() <= deformRecord.getStartSize().getColSpan() + deformRecord.getStartLoc().getStartCol()) {
                            Loc location = tileConfig.getLocation();
                            if (toRight) {
                                int startCol = location.getStartCol();
                                i2 = i;
                                for (int startCol2 = loc.getStartCol(); startCol2 < startCol; startCol2++) {
                                    if (!LocationAlgHelper.isLocationUsed(LocCache.INSTANCE.loc(location.getPageIndex(), startCol2, location.getStartRow()), SpanCache.INSTANCE.spanSize(1, tileConfig.getSize().getRowSpan()))) {
                                        i2--;
                                    }
                                }
                                loc2 = LocCache.INSTANCE.loc(location.getPageIndex(), location.getStartCol() + i2, location.getStartRow());
                            } else {
                                int startRow = location.getStartRow();
                                i2 = i;
                                for (int startRow2 = loc.getStartRow(); startRow2 < startRow; startRow2++) {
                                    if (!LocationAlgHelper.isLocationUsed(LocCache.INSTANCE.loc(location.getPageIndex(), location.getStartCol(), startRow2), SpanCache.INSTANCE.spanSize(tileConfig.getSize().getColSpan(), 1))) {
                                        i2--;
                                    }
                                }
                                loc2 = LocCache.INSTANCE.loc(location.getPageIndex(), location.getStartCol(), location.getStartRow() + i2);
                            }
                            if (toRight) {
                                loc3 = LocCache.INSTANCE.loc(location.getPageIndex(), tileConfig.getSize().getColSpan() + location.getStartCol(), location.getStartRow());
                                spanSize = SpanCache.INSTANCE.spanSize(i2, tileConfig.getSize().getRowSpan());
                            } else {
                                loc3 = LocCache.INSTANCE.loc(location.getPageIndex(), location.getStartCol(), tileConfig.getSize().getRowSpan() + location.getStartRow());
                                spanSize = SpanCache.INSTANCE.spanSize(tileConfig.getSize().getColSpan(), i2);
                            }
                            if (!LocationAlgHelper.isLocationUsed(loc2, tileConfig.getSize())) {
                                deformRecord.getPushTiles().put(tileConfig, Integer.valueOf(i2));
                            }
                            Set tilesInStartLoc = getTilesInStartLoc(loc3, spanSize, gridInfoEntity);
                            if (tilesInStartLoc != null) {
                                tryPushTiles(tilesInStartLoc, gridInfoEntity, loc3, i2, deformRecord);
                            } else {
                                deformRecord.setCanPush(false);
                            }
                            if (!deformRecord.getCanPush()) {
                                return;
                            } else {
                                deformRecord.getPushTiles().put(tileConfig, Integer.valueOf(i2));
                            }
                        }
                    }
                    deformRecord.setCanPush(false);
                    return;
                }
                continue;
            }
        }
    }

    public final boolean deform$vendor__oplus__packages__apps__systemui__oplus_separate_qs__android_common__OplusSystemUISeparateQSLib_domestic(List<TileConfig> list, TileConfig tileConfig, GridInfoEntity gridInfoEntity, SpanSize spanSize, SpanSize spanSize2, boolean z) {
        GridInfoEntity gridInfoEntity2;
        int tileIndex = LocationAlgHelper.getTileIndex(tileConfig);
        switch (calculateDeformDirection(spanSize, spanSize2)) {
            case 1:
            case 3:
            case 7:
                deformToLeftOrTop(list, tileConfig, spanSize2, z);
                return true;
            case 2:
                return deformToRightOrBottom(list, tileConfig, gridInfoEntity, spanSize, spanSize2, new OrderDetails(true, z));
            case 4:
                return deformToRightOrBottom(list, tileConfig, gridInfoEntity, spanSize, spanSize2, new OrderDetails(false, z));
            case 5:
                ArrayList arrayList = new ArrayList(list);
                boolean zDeformToRightOrBottom = deformToRightOrBottom(list, tileConfig, gridInfoEntity, spanSize, SpanCache.INSTANCE.spanSize(spanSize2.getColSpan(), spanSize.getRowSpan()), new OrderDetails(true, true));
                if (zDeformToRightOrBottom) {
                    LocationAlgHelper.refreshPageUseInfos(gridInfoEntity, list);
                    TileConfig tileConfig2 = list.get(tileIndex);
                    gridInfoEntity2 = gridInfoEntity;
                    zDeformToRightOrBottom = deformToRightOrBottom(list, tileConfig2, gridInfoEntity2, tileConfig2.getSize(), spanSize2, new OrderDetails(false, z));
                } else {
                    gridInfoEntity2 = gridInfoEntity;
                }
                if (z && zDeformToRightOrBottom) {
                    return zDeformToRightOrBottom;
                }
                list.clear();
                list.addAll(arrayList);
                LocationAlgHelper.refreshPageUseInfos(gridInfoEntity2, list);
                return zDeformToRightOrBottom;
            case 6:
                SpanCache spanCache = SpanCache.INSTANCE;
                deformToLeftOrTop(list, tileConfig, spanCache.spanSize(spanSize.getColSpan(), spanSize2.getRowSpan()), true);
                LocationAlgHelper.updateLocUseInfo(LocCache.INSTANCE.loc(tileConfig.getLocation().getPageIndex(), tileConfig.getLocation().getStartCol(), spanSize2.getRowSpan() + tileConfig.getLocation().getStartRow()), spanCache.spanSize(spanSize.getColSpan(), spanSize.getRowSpan() - spanSize2.getRowSpan()), null);
                TileConfig tileConfig3 = list.get(tileIndex);
                boolean zDeformToRightOrBottom2 = deformToRightOrBottom(list, tileConfig3, gridInfoEntity, tileConfig3.getSize(), spanSize2, new OrderDetails(true, z));
                if (z && zDeformToRightOrBottom2) {
                    return zDeformToRightOrBottom2;
                }
                list.set(tileIndex, tileConfig);
                LocationAlgHelper.updateLocUseInfo(tileConfig.getLocation(), spanSize, tileConfig);
                return zDeformToRightOrBottom2;
            case 8:
                SpanCache spanCache2 = SpanCache.INSTANCE;
                deformToLeftOrTop(list, tileConfig, spanCache2.spanSize(spanSize2.getColSpan(), spanSize.getRowSpan()), true);
                LocationAlgHelper.updateLocUseInfo(LocCache.INSTANCE.loc(tileConfig.getLocation().getPageIndex(), spanSize2.getColSpan() + tileConfig.getLocation().getStartCol(), tileConfig.getLocation().getStartRow()), spanCache2.spanSize(spanSize.getColSpan() - spanSize2.getColSpan(), spanSize.getRowSpan()), null);
                TileConfig tileConfig4 = list.get(tileIndex);
                boolean zDeformToRightOrBottom3 = deformToRightOrBottom(list, tileConfig4, gridInfoEntity, tileConfig4.getSize(), spanSize2, new OrderDetails(false, z));
                if (zDeformToRightOrBottom3 && z) {
                    return zDeformToRightOrBottom3;
                }
                list.set(tileIndex, tileConfig);
                LocationAlgHelper.updateLocUseInfo(tileConfig.getLocation(), spanSize, tileConfig);
                return zDeformToRightOrBottom3;
            default:
                return false;
        }
    }

    public final List<SpanSize> getActualSupportSize(List<TileConfig> list, TileConfig tileConfig, GridInfoEntity gridInfoEntity) {
        List<TileConfig> list2;
        TileConfig tileConfig2;
        GridInfoEntity gridInfoEntity2;
        boolean zDeform$vendor__oplus__packages__apps__systemui__oplus_separate_qs__android_common__OplusSystemUISeparateQSLib_domestic;
        ArrayList arrayList = new ArrayList();
        for (SpanSize spanSize : tileConfig.getSupportSizes()) {
            DeformAlgHelper deformAlgHelper = INSTANCE;
            if (deformAlgHelper.isEndSizeValid$vendor__oplus__packages__apps__systemui__oplus_separate_qs__android_common__OplusSystemUISeparateQSLib_domestic(tileConfig, spanSize, gridInfoEntity)) {
                SpanSize size = tileConfig.getSize();
                calculateDeformDirection(size, spanSize);
                list2 = list;
                tileConfig2 = tileConfig;
                gridInfoEntity2 = gridInfoEntity;
                zDeform$vendor__oplus__packages__apps__systemui__oplus_separate_qs__android_common__OplusSystemUISeparateQSLib_domestic = deformAlgHelper.deform$vendor__oplus__packages__apps__systemui__oplus_separate_qs__android_common__OplusSystemUISeparateQSLib_domestic(list2, tileConfig2, gridInfoEntity2, size, spanSize, false);
            } else {
                zDeform$vendor__oplus__packages__apps__systemui__oplus_separate_qs__android_common__OplusSystemUISeparateQSLib_domestic = false;
                list2 = list;
                tileConfig2 = tileConfig;
                gridInfoEntity2 = gridInfoEntity;
            }
            if (zDeform$vendor__oplus__packages__apps__systemui__oplus_separate_qs__android_common__OplusSystemUISeparateQSLib_domestic) {
                arrayList.add(spanSize);
            }
            list = list2;
            tileConfig = tileConfig2;
            gridInfoEntity = gridInfoEntity2;
        }
        return arrayList;
    }

    public final boolean isEndSizeValid$vendor__oplus__packages__apps__systemui__oplus_separate_qs__android_common__OplusSystemUISeparateQSLib_domestic(TileConfig tileConfig, SpanSize spanSize, GridInfoEntity gridInfoEntity) {
        if (spanSize.getColSpan() + tileConfig.getLocation().getStartCol() <= gridInfoEntity.getGridCol()) {
            return spanSize.getRowSpan() + tileConfig.getLocation().getStartRow() <= gridInfoEntity.getGridRow();
        }
        return false;
    }
}
