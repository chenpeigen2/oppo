package com.oplus.systemui.plugins.qs.customize.data.algorithm;

import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity;
import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import com.oplus.systemui.plugins.qs.customize.data.model.TileConfigKt;
import com.oplusos.systemui.common.model.Loc;
import com.oplusos.systemui.common.model.LocCache;
import com.oplusos.systemui.common.model.SpanSizeKt;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class RearrangeAlgHelper {
    private static final String TAG = "RearrangeAlgHelper";
    public static final RearrangeAlgHelper INSTANCE = new RearrangeAlgHelper();
    private static final LinkedList<Loc> emptyPosition = new LinkedList<>();

    public static void addTilesToEnd(List list, GridInfoEntity gridInfoEntity, List list2, List list3) {
        int i;
        TileConfig tileConfig;
        int i2;
        int i3;
        TileConfig tileConfig2;
        int i4;
        int i5;
        TileConfig tileConfig3 = (TileConfig) CollectionsKt___CollectionsKt.last(list);
        int pageIndex = tileConfig3.getLocation().getPageIndex();
        int startRow = tileConfig3.getLocation().getStartRow();
        int startCol = tileConfig3.getLocation().getStartCol();
        ArrayList arrayList = new ArrayList();
        Iterator it = list2.iterator();
        boolean z = false;
        while (it.hasNext()) {
            TileConfig tileConfig4 = (TileConfig) it.next();
            ArrayList arrayList2 = (ArrayList) list3;
            int size = arrayList2.size();
            int i6 = pageIndex;
            while (i6 < size) {
                boolean[][] zArr = (boolean[][]) arrayList2.get(i6);
                int gridRow = gridInfoEntity.getGridRow();
                boolean z2 = z;
                int i7 = startRow;
                while (true) {
                    if (startRow >= gridRow) {
                        i3 = size;
                        tileConfig2 = tileConfig4;
                        startRow = i7;
                        break;
                    }
                    int gridCol = gridInfoEntity.getGridCol();
                    int i8 = startCol;
                    while (true) {
                        if (startCol >= gridCol) {
                            i3 = size;
                            i4 = gridRow;
                            tileConfig2 = tileConfig4;
                            i5 = startRow;
                            break;
                        }
                        int i9 = startRow;
                        int i10 = startCol == gridInfoEntity.getGridCol() + (-1) ? 0 : startCol;
                        INSTANCE.getClass();
                        i4 = gridRow;
                        int i11 = startCol;
                        i3 = size;
                        boolean zCanPlaceCell = canPlaceCell(tileConfig4, gridInfoEntity, zArr, i6, i11, i9);
                        tileConfig2 = tileConfig4;
                        i5 = i9;
                        if (zCanPlaceCell) {
                            placeCell(tileConfig2, zArr, i11, i5);
                            Loc loc = LocCache.INSTANCE.loc(i6, i11, i5);
                            list.add(TileConfigKt.replaceLoc(tileConfig2, loc));
                            i8 = i10;
                            LogUtil.i$default(LogUtil.TAG_QS, TAG, "add tile: " + tileConfig2.getTileSpec() + ", loc: " + loc + ", tile: " + tileConfig2, null, 8);
                            z2 = true;
                            break;
                        }
                        i8 = i10;
                        startCol = i11 + 1;
                        startRow = i5;
                        tileConfig4 = tileConfig2;
                        size = i3;
                        gridRow = i4;
                    }
                    startCol = i8;
                    if (z2) {
                        startRow = i5;
                        break;
                    }
                    startRow = i5 + 1;
                    i7 = i5;
                    tileConfig4 = tileConfig2;
                    size = i3;
                    gridRow = i4;
                }
                z = z2;
                if (z) {
                    break;
                }
                if (pageIndex < 0) {
                    int gridCol2 = gridInfoEntity.getGridCol();
                    boolean[][] zArr2 = new boolean[gridCol2][];
                    for (int i12 = 0; i12 < gridCol2; i12++) {
                        int gridRow2 = gridInfoEntity.getGridRow();
                        boolean[] zArr3 = new boolean[gridRow2];
                        for (int i13 = 0; i13 < gridRow2; i13++) {
                            zArr3[i13] = false;
                        }
                        zArr2[i12] = zArr3;
                    }
                    list3.add(zArr2);
                    pageIndex++;
                    list.add(TileConfigKt.replaceLoc(tileConfig2, LocCache.INSTANCE.loc(pageIndex, 0, 0)));
                    RearrangeAlgHelper rearrangeAlgHelper = INSTANCE;
                    boolean[][] zArr4 = (boolean[][]) arrayList2.get(pageIndex);
                    rearrangeAlgHelper.getClass();
                    placeCell(tileConfig2, zArr4, 0, 0);
                    startCol = 0;
                    startRow = 0;
                } else {
                    LogUtil.w$default(LogUtil.TAG_QS, TAG, "unplaced tile " + tileConfig2 + " ,currentPageIndex " + pageIndex, null, 8);
                    arrayList.add(tileConfig2);
                }
                i6++;
                tileConfig4 = tileConfig2;
                size = i3;
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        int size2 = arrayList.size();
        boolean z3 = false;
        int i14 = 0;
        while (i14 < size2) {
            Object obj = arrayList.get(i14);
            i14++;
            TileConfig tileConfig5 = (TileConfig) obj;
            int i15 = 0;
            while (-1 < i15) {
                int gridRow3 = gridInfoEntity.getGridRow();
                int i16 = 0;
                while (true) {
                    if (i16 >= gridRow3) {
                        i = i15;
                        tileConfig = tileConfig5;
                        break;
                    }
                    int gridCol3 = gridInfoEntity.getGridCol();
                    int i17 = 0;
                    while (true) {
                        if (i17 >= gridCol3) {
                            i = i15;
                            i2 = i16;
                            tileConfig = tileConfig5;
                            break;
                        }
                        RearrangeAlgHelper rearrangeAlgHelper2 = INSTANCE;
                        boolean[][] zArr5 = (boolean[][]) ((ArrayList) list3).get(i15);
                        rearrangeAlgHelper2.getClass();
                        int i18 = i15;
                        int i19 = i16;
                        int i20 = i17;
                        tileConfig = tileConfig5;
                        i = i18;
                        i2 = i19;
                        if (canPlaceCell(tileConfig5, gridInfoEntity, zArr5, i18, i20, i19)) {
                            list.add(TileConfigKt.replaceLoc(tileConfig, LocCache.INSTANCE.loc(i, i20, i2)));
                            z3 = true;
                            break;
                        } else {
                            i17 = i20 + 1;
                            i15 = i;
                            tileConfig5 = tileConfig;
                            i16 = i2;
                        }
                    }
                    if (z3) {
                        break;
                    }
                    tileConfig5 = tileConfig;
                    i16 = i2 + 1;
                    i15 = i;
                }
                if (z3) {
                    break;
                }
                i15 = i - 1;
                tileConfig5 = tileConfig;
            }
        }
    }

    public static boolean canPlaceCell(TileConfig tileConfig, GridInfoEntity gridInfoEntity, boolean[][] zArr, int i, int i2, int i3) {
        int i4;
        int rowSpan = tileConfig.getSize().getRowSpan();
        int colSpan = tileConfig.getSize().getColSpan() + i2;
        if (colSpan <= gridInfoEntity.getGridCol() && (i4 = rowSpan + i3) <= gridInfoEntity.getGridRow()) {
            while (i3 < i4) {
                for (int i5 = i2; i5 < colSpan; i5++) {
                    if (zArr[i5][i3]) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                            Log.d("SystemUi--QuickSettings", "RearrangeAlgHelper-->".concat(MutableVectorKt$$ExternalSyntheticOutline0.m("placeCell occupied col,row: (", i5, i3, ",", ")")));
                            return false;
                        }
                    }
                }
                i3++;
            }
            return true;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("placeCell start col,row: (", i2, i3, ",", "), out of grid: ");
            sbM.append(tileConfig);
            Log.d("SystemUi--QuickSettings", "RearrangeAlgHelper-->".concat(sbM.toString()));
        }
        if (!zArr[i2][i3]) {
            emptyPosition.add(LocCache.INSTANCE.loc(i, i2, i3));
        }
        return false;
    }

    public static void placeCell(TileConfig tileConfig, boolean[][] zArr, int i, int i2) {
        int rowSpan = tileConfig.getSize().getRowSpan() + i2;
        while (i2 < rowSpan) {
            int colSpan = tileConfig.getSize().getColSpan() + i;
            for (int i3 = i; i3 < colSpan; i3++) {
                zArr[i3][i2] = true;
            }
            i2++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00dd, code lost:
    
        if (r6 == r5) goto L79;
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0222 A[LOOP:9: B:48:0x0160->B:68:0x0222, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0237 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x021e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x022c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.oplus.systemui.plugins.qs.customize.data.model.TileConfig> addTilesByIndex$vendor__oplus__packages__apps__systemui__oplus_separate_qs__android_common__OplusSystemUISeparateQSLib_domestic(java.util.List<com.oplus.systemui.plugins.qs.customize.data.model.TileConfig> r20, com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity r21, java.util.List<com.oplus.systemui.plugins.qs.customize.data.model.TileConfig> r22, int r23) {
        /*
            Method dump skipped, instructions count: 577
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.algorithm.RearrangeAlgHelper.addTilesByIndex$vendor__oplus__packages__apps__systemui__oplus_separate_qs__android_common__OplusSystemUISeparateQSLib_domestic(java.util.List, com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity, java.util.List, int):java.util.List");
    }

    public final List<TileConfig> adjustPosition$vendor__oplus__packages__apps__systemui__oplus_separate_qs__android_common__OplusSystemUISeparateQSLib_domestic(List<TileConfig> list, GridInfoEntity gridInfoEntity) {
        int i;
        boolean[][] zArr;
        LogUtil.i$default(LogUtil.TAG_QS, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(list.size(), "adjustPosition start, allocate tiles size "), null, 8);
        ArrayList arrayList = new ArrayList();
        List<TileConfig> list2 = list;
        Iterator<T> it = list2.iterator();
        if (!it.hasNext()) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        TileConfig tileConfig = (TileConfig) it.next();
        int rowSpan = tileConfig.getSize().getRowSpan() + tileConfig.getLocation().getStartRow();
        while (it.hasNext()) {
            TileConfig tileConfig2 = (TileConfig) it.next();
            int rowSpan2 = tileConfig2.getSize().getRowSpan() + tileConfig2.getLocation().getStartRow();
            if (rowSpan < rowSpan2) {
                rowSpan = rowSpan2;
            }
        }
        ArrayList arrayList2 = new ArrayList(1);
        int gridCol = gridInfoEntity.getGridCol();
        boolean[][] zArr2 = new boolean[gridCol][];
        for (int i2 = 0; i2 < gridCol; i2++) {
            boolean[] zArr3 = new boolean[rowSpan];
            for (int i3 = 0; i3 < rowSpan; i3++) {
                zArr3[i3] = false;
            }
            zArr2[i2] = zArr3;
        }
        arrayList2.add(zArr2);
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (TileConfig tileConfig3 : list2) {
            if (SpanSizeKt.isOneXOne(tileConfig3.getSize())) {
                int i7 = i4;
                boolean z = false;
                while (true) {
                    if (i4 >= 1) {
                        break;
                    }
                    boolean[][] zArr4 = (boolean[][]) arrayList2.get(i4);
                    int i8 = i6;
                    boolean z2 = z;
                    int i9 = i5;
                    while (true) {
                        if (i5 >= rowSpan) {
                            i = i4;
                            i5 = i9;
                            break;
                        }
                        int gridCol2 = gridInfoEntity.getGridCol();
                        int i10 = i8;
                        while (true) {
                            if (i8 >= gridCol2) {
                                i = i4;
                                zArr = zArr4;
                                break;
                            }
                            int i11 = i8 == gridInfoEntity.getGridCol() - 1 ? 0 : i8;
                            INSTANCE.getClass();
                            i = i4;
                            int i12 = i8;
                            zArr = zArr4;
                            if (canPlaceCell(tileConfig3, gridInfoEntity, zArr4, i, i12, i5)) {
                                placeCell(tileConfig3, zArr, i12, i5);
                                arrayList.add(TileConfigKt.replaceLoc(tileConfig3, LocCache.INSTANCE.loc(i7, i12, i5)));
                                z2 = true;
                                i10 = i11;
                                break;
                            }
                            zArr4 = zArr;
                            i10 = i11;
                            i8 = i12 + 1;
                            i4 = i;
                        }
                        if (z2) {
                            i8 = i10;
                            break;
                        }
                        i9 = i5;
                        zArr4 = zArr;
                        i8 = i10;
                        i5++;
                        i4 = i;
                    }
                    z = z2;
                    if (z) {
                        i6 = i8;
                        break;
                    }
                    if (i7 < 1) {
                        i7++;
                        i5 = 0;
                        i6 = 0;
                    } else {
                        i6 = i8;
                    }
                    i4 = i + 1;
                }
                i4 = i7;
            } else {
                arrayList.add(tileConfig3);
                RearrangeAlgHelper rearrangeAlgHelper = INSTANCE;
                boolean[][] zArr5 = (boolean[][]) arrayList2.get(tileConfig3.getLocation().getPageIndex());
                int startCol = tileConfig3.getLocation().getStartCol();
                int startRow = tileConfig3.getLocation().getStartRow();
                rearrangeAlgHelper.getClass();
                placeCell(tileConfig3, zArr5, startCol, startRow);
            }
        }
        LogUtil.i$default(LogUtil.TAG_QS, TAG, TextFieldBuffer$$ExternalSyntheticOutline0.m(arrayList.size(), i4, "adjustPosition end, allocate tiles size ", " ,currentPage "), null, 8);
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00d4, code lost:
    
        r17 = r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.oplus.systemui.plugins.qs.customize.data.model.TileConfig> allocatePosition$vendor__oplus__packages__apps__systemui__oplus_separate_qs__android_common__OplusSystemUISeparateQSLib_domestic(java.util.List<com.oplus.systemui.plugins.qs.customize.data.model.TileConfig> r29, com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity r30) {
        /*
            Method dump skipped, instructions count: 493
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.algorithm.RearrangeAlgHelper.allocatePosition$vendor__oplus__packages__apps__systemui__oplus_separate_qs__android_common__OplusSystemUISeparateQSLib_domestic(java.util.List, com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity):java.util.List");
    }
}
