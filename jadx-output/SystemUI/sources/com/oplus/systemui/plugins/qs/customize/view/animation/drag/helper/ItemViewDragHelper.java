package com.oplus.systemui.plugins.qs.customize.view.animation.drag.helper;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.selection.MultiSelectionLayout$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.RecyclerView;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.oplus.systemui.plugins.qs.customize.view.EditTileAdapter;
import com.oplus.systemui.qs.base.util.SeparateQSStatisicUtil;
import com.oplus.systemui.qs.base.widget.recyclerview.StaggeredPagerLayoutManager;
import com.oplusos.systemui.common.adapter.BaseRecyclerAdapter;
import com.oplusos.systemui.common.model.Loc;
import com.oplusos.systemui.common.model.LocCache;
import com.oplusos.systemui.common.model.SpanCache;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.viewholder.GridData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ItemViewDragHelper {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ItemViewDragHelper";
    private final Rect cacheRect;
    public int cellHeight;
    public int cellWidth;
    public int colCount;
    private Context context;
    private View dragView;
    public int dragViewHeight;
    public int dragViewPosition;
    public float dragViewStartX;
    public float dragViewStartY;
    public int dragViewWidth;
    private final HashMap<Loc, Boolean> emptyLocSet;
    private final HashSet<Loc> hideLocSet;
    public boolean lastCovered;
    private Loc lastDragLoc;
    private Loc lastNLoc;
    private Loc lastStartDragLoc;
    private final RecyclerView recyclerView;
    public int rowCount;
    private final HashSet<Loc> startLocSet;
    private final ArrayList<Loc> targetLocs;
    public int touchToStartDX;
    public int touchToTopDY;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ItemViewDragHelper(RecyclerView recyclerView) {
        this.recyclerView = recyclerView;
        LocCache locCache = LocCache.INSTANCE;
        this.lastDragLoc = LocCache.loc$default(locCache, 0, 0, 7);
        this.lastStartDragLoc = LocCache.loc$default(locCache, 0, 0, 7);
        this.emptyLocSet = new HashMap<>();
        this.hideLocSet = new HashSet<>();
        this.targetLocs = new ArrayList<>();
        this.cacheRect = new Rect();
        this.dragViewPosition = -1;
        this.startLocSet = new HashSet<>();
        this.lastCovered = true;
        this.lastNLoc = LocCache.loc$default(locCache, 0, 0, 7);
    }

    public final float adjustedX(float f, boolean z) {
        return z ? f + this.dragViewWidth : f;
    }

    public final void calculateTargetViewRect(Loc loc, SpanSize spanSize, StaggeredPagerLayoutManager staggeredPagerLayoutManager, Rect rect) {
        staggeredPagerLayoutManager.calculateTargetRectWhenHorizontally(loc.getStartCol(), loc.getStartRow(), spanSize.getColSpan() * this.cellWidth, spanSize.getRowSpan() * this.cellHeight, rect);
    }

    public final SpanSize getItemSpanSize(int i) {
        SpanSize size;
        List<Object> dataList;
        RecyclerView.Adapter adapter = this.recyclerView.getAdapter();
        BaseRecyclerAdapter baseRecyclerAdapter = adapter instanceof BaseRecyclerAdapter ? (BaseRecyclerAdapter) adapter : null;
        Object orNull = (baseRecyclerAdapter == null || (dataList = baseRecyclerAdapter.getDataList()) == null) ? null : CollectionsKt___CollectionsKt.getOrNull(dataList, i);
        GridData gridData = orNull instanceof GridData ? (GridData) orNull : null;
        return (gridData == null || (size = gridData.getSize()) == null) ? SpanCache.INSTANCE.spanSize(1, 1) : size;
    }

    public final Loc getTargetLocForDrag(StaggeredPagerLayoutManager staggeredPagerLayoutManager, float f, float f2, SpanSize spanSize) {
        return getTargetLocForDragInner(staggeredPagerLayoutManager, adjustedX(f, this.recyclerView.getLayoutDirection() == 1) - this.recyclerView.getLeft(), f2 - this.recyclerView.getTop(), spanSize, true);
    }

    public final Loc getTargetLocForDragInner(StaggeredPagerLayoutManager staggeredPagerLayoutManager, float f, float f2, SpanSize spanSize, boolean z) {
        int rawColumnByX;
        int columnsByX = staggeredPagerLayoutManager.getColumnsByX(f);
        int rowsByY = staggeredPagerLayoutManager.getRowsByY(f2);
        Rect rectCalculateTargetRectWhenHorizontally = staggeredPagerLayoutManager.calculateTargetRectWhenHorizontally(columnsByX, rowsByY, this.cellWidth, this.cellHeight, this.cacheRect);
        int i = (columnsByX < (this.colCount - 1) - (spanSize.getColSpan() - 1) && !isColCover(f, rectCalculateTargetRectWhenHorizontally, this.recyclerView.getLayoutDirection() == 1) && (rawColumnByX = staggeredPagerLayoutManager.getRawColumnByX(f)) >= 0 && rawColumnByX < this.colCount) ? columnsByX + 1 : columnsByX;
        int i2 = (rowsByY < (this.rowCount - 1) - (spanSize.getRowSpan() - 1) && !isRowCover(f2, rectCalculateTargetRectWhenHorizontally) && staggeredPagerLayoutManager.getRawColumnByY(f2) >= 0 && rowsByY < this.rowCount) ? rowsByY + 1 : rowsByY;
        Loc loc = LocCache.INSTANCE.loc(staggeredPagerLayoutManager.getCurrentPageIndex(), i, i2);
        if (z) {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, Fragment$5$$ExternalSyntheticOutline0.m(FloatList$$ExternalSyntheticOutline0.m("getTargetLocForDragInner col: ", columnsByX, rowsByY, " row: ", " nCol: "), i, i2, " nRow: "), null, 8);
        }
        return loc;
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x0208, code lost:
    
        if (r6 == false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x020a, code lost:
    
        r1 = r32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0214, code lost:
    
        r1 = r32;
        r0 = r0;
        r3 = r3;
        r4 = r4;
        r18 = com.oplus.systemui.plugins.qs.customize.view.animation.drag.helper.ItemViewDragHelper.TAG;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x022b, code lost:
    
        if (r6 == false) goto L90;
     */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0399  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.oplusos.systemui.common.model.Loc getTouchUnderViewPositionLoc(com.oplus.systemui.qs.base.widget.recyclerview.StaggeredPagerLayoutManager r32, float r33, float r34, com.oplusos.systemui.common.model.SpanSize r35, com.oplus.systemui.plugins.qs.customize.viewmodel.IntentTarget r36) {
        /*
            Method dump skipped, instructions count: 1499
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.view.animation.drag.helper.ItemViewDragHelper.getTouchUnderViewPositionLoc(com.oplus.systemui.qs.base.widget.recyclerview.StaggeredPagerLayoutManager, float, float, com.oplusos.systemui.common.model.SpanSize, com.oplus.systemui.plugins.qs.customize.viewmodel.IntentTarget):com.oplusos.systemui.common.model.Loc");
    }

    public final boolean isColCover(float f, Rect rect, boolean z) {
        int i;
        int i2;
        int i3 = rect.left;
        int i4 = rect.right;
        int iWidth = rect.width();
        int i5 = this.dragViewWidth;
        if (iWidth > i5) {
            iWidth = i5;
        }
        if (!z ? i3 >= (i = (int) f) : i3 >= (i = ((int) f) - i5)) {
            i = i3;
        }
        if (!z ? (i2 = ((int) f) + i5) > i4 : (i2 = (int) f) > i4) {
            i2 = i4;
        }
        boolean z2 = !z ? f < ((float) i3) || f + ((float) i5) > ((float) i4) : f - ((float) i5) < ((float) i3) || f > ((float) i4);
        if (i >= i2) {
            return false;
        }
        return z2 || ((float) Math.abs(i2 - i)) >= ((float) iWidth) * 0.55f;
    }

    public final boolean isFullEmpty(float f, float f2, StaggeredPagerLayoutManager staggeredPagerLayoutManager) {
        SpanSize itemSpanSize = getItemSpanSize(this.dragViewPosition);
        Loc targetLocForDragInner = getTargetLocForDragInner(staggeredPagerLayoutManager, adjustedX(f, this.recyclerView.getLayoutDirection() == 1) - this.recyclerView.getLeft(), f2 - this.recyclerView.getTop(), itemSpanSize, true);
        this.targetLocs.clear();
        Loc itemLoc = staggeredPagerLayoutManager.getItemLoc(this.dragViewPosition);
        int iMin = Math.min(itemSpanSize.getColSpan() + targetLocForDragInner.getStartCol(), this.colCount);
        for (int startCol = targetLocForDragInner.getStartCol(); startCol < iMin; startCol++) {
            int iMin2 = Math.min(itemSpanSize.getRowSpan() + targetLocForDragInner.getStartRow(), this.rowCount);
            for (int startRow = targetLocForDragInner.getStartRow(); startRow < iMin2; startRow++) {
                Loc loc = LocCache.INSTANCE.loc(targetLocForDragInner.getPageIndex(), startCol, startRow);
                if (!Intrinsics.areEqual(itemLoc, loc)) {
                    this.targetLocs.add(loc);
                }
            }
        }
        int iMin3 = Math.min(itemSpanSize.getColSpan() + itemLoc.getStartCol(), this.colCount);
        for (int startCol2 = itemLoc.getStartCol(); startCol2 < iMin3; startCol2++) {
            int iMin4 = Math.min(itemSpanSize.getRowSpan() + itemLoc.getStartRow(), this.rowCount);
            for (int startRow2 = itemLoc.getStartRow(); startRow2 < iMin4; startRow2++) {
                this.targetLocs.remove(LocCache.INSTANCE.loc(itemLoc.getPageIndex(), startCol2, startRow2));
            }
        }
        if (!this.targetLocs.isEmpty()) {
            ArrayList<Loc> arrayList = this.targetLocs;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Loc loc2 = arrayList.get(i);
                i++;
                if (!staggeredPagerLayoutManager.isEmptyCell(loc2)) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isLegalTargetLoc(com.oplus.systemui.qs.base.widget.recyclerview.StaggeredPagerLayoutManager r8, com.oplusos.systemui.common.model.Loc r9, float r10, float r11, com.oplusos.systemui.common.model.SpanSize r12, android.graphics.Rect r13) {
        /*
            r7 = this;
            int r0 = r9.getStartCol()
            int r9 = r9.getStartRow()
            androidx.recyclerview.widget.RecyclerView r1 = r7.recyclerView
            int r1 = r1.getLayoutDirection()
            r2 = 0
            r3 = 1
            if (r1 != r3) goto L14
            r1 = r3
            goto L15
        L14:
            r1 = r2
        L15:
            int r4 = r8.getCurrentPageIndex()
            int r8 = r8.getPageCount()
            if (r4 != 0) goto L23
            if (r0 != 0) goto L23
            r5 = r3
            goto L24
        L23:
            r5 = r2
        L24:
            if (r1 == 0) goto L3e
            if (r5 == 0) goto L3c
            androidx.recyclerview.widget.RecyclerView r5 = r7.recyclerView
            int r5 = r5.getMeasuredWidth()
            androidx.recyclerview.widget.RecyclerView r6 = r7.recyclerView
            int r6 = r6.getPaddingRight()
            int r5 = r5 - r6
            float r5 = (float) r5
            int r5 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r5 <= 0) goto L3c
        L3a:
            r5 = r3
            goto L4c
        L3c:
            r5 = r2
            goto L4c
        L3e:
            if (r5 == 0) goto L3c
            androidx.recyclerview.widget.RecyclerView r5 = r7.recyclerView
            int r5 = r5.getPaddingLeft()
            float r5 = (float) r5
            int r5 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r5 >= 0) goto L3c
            goto L3a
        L4c:
            int r8 = r8 - r3
            if (r4 != r8) goto L56
            int r8 = r7.colCount
            int r8 = r8 - r3
            if (r0 != r8) goto L56
            r8 = r3
            goto L57
        L56:
            r8 = r2
        L57:
            if (r5 != 0) goto L5b
            if (r8 == 0) goto L6e
        L5b:
            int r8 = r12.getColSpan()
            int r4 = r7.colCount
            int r8 = r8 - r3
            int r4 = r4 - r8
            if (r0 <= r4) goto L67
            r8 = r2
            goto L6b
        L67:
            boolean r8 = r7.isColCover(r10, r13, r1)
        L6b:
            if (r8 != 0) goto L6e
            goto L9c
        L6e:
            if (r9 != 0) goto L7d
            androidx.recyclerview.widget.RecyclerView r8 = r7.recyclerView
            int r8 = r8.getPaddingTop()
            float r8 = (float) r8
            int r8 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
            if (r8 >= 0) goto L7d
            r8 = r3
            goto L7e
        L7d:
            r8 = r2
        L7e:
            int r10 = r7.rowCount
            int r10 = r10 - r3
            if (r9 < r10) goto L85
            r10 = r3
            goto L86
        L85:
            r10 = r2
        L86:
            if (r8 != 0) goto L8a
            if (r10 == 0) goto L9d
        L8a:
            int r8 = r12.getRowSpan()
            int r10 = r7.rowCount
            int r8 = r8 - r3
            int r10 = r10 - r8
            if (r9 <= r10) goto L96
            r7 = r2
            goto L9a
        L96:
            boolean r7 = r7.isRowCover(r11, r13)
        L9a:
            if (r7 != 0) goto L9d
        L9c:
            return r2
        L9d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.view.animation.drag.helper.ItemViewDragHelper.isLegalTargetLoc(com.oplus.systemui.qs.base.widget.recyclerview.StaggeredPagerLayoutManager, com.oplusos.systemui.common.model.Loc, float, float, com.oplusos.systemui.common.model.SpanSize, android.graphics.Rect):boolean");
    }

    public final boolean isNeedDisableDrag(float f, float f2, Rect rect) {
        return rect.intersects((int) (f - this.recyclerView.getLeft()), (int) (f2 - this.recyclerView.getTop()), ((int) (f - this.recyclerView.getLeft())) + this.dragViewWidth, ((int) (f2 - this.recyclerView.getTop())) + this.dragViewHeight);
    }

    public final boolean isOutStartOrTop(float f, float f2, int i, int i2, boolean z) {
        if (z) {
            if (i == 0 && f > this.recyclerView.getMeasuredWidth() - this.recyclerView.getPaddingRight()) {
                return true;
            }
        } else if (i == 0 && f < this.recyclerView.getPaddingLeft()) {
            return true;
        }
        return i2 == 0 && f2 < ((float) this.recyclerView.getPaddingTop());
    }

    public final boolean isRowCover(float f, Rect rect) {
        int i = rect.top;
        int i2 = rect.bottom;
        int i3 = this.dragViewHeight;
        int iHeight = rect.height();
        if (i3 > iHeight) {
            i3 = iHeight;
        }
        int i4 = (int) f;
        int i5 = i < i4 ? i4 : i;
        int i6 = this.dragViewHeight;
        int i7 = i4 + i6;
        if (i7 > i2) {
            i7 = i2;
        }
        boolean z = f >= ((float) i) && f + ((float) i6) <= ((float) i2);
        if (i5 >= i7) {
            return false;
        }
        return z || ((float) Math.abs(i7 - i5)) >= ((float) i3) * 0.55f;
    }

    public final void onDragEnd(StaggeredPagerLayoutManager staggeredPagerLayoutManager, int i) {
        Loc itemLoc = staggeredPagerLayoutManager.getItemLoc(i);
        SeparateQSStatisicUtil.getSeparateDragTileData().setQsStartInvalidDragLoc(itemLoc.toString());
        SpanSize itemSpanSize = getItemSpanSize(this.dragViewPosition);
        RecyclerView.Adapter adapter = this.recyclerView.getAdapter();
        EditTileAdapter editTileAdapter = adapter instanceof EditTileAdapter ? (EditTileAdapter) adapter : null;
        boolean z = editTileAdapter != null ? editTileAdapter.isEditMode : false;
        if (i != -1) {
            int iMin = Math.min(itemSpanSize.getColSpan() + itemLoc.getStartCol(), this.colCount);
            for (int startCol = itemLoc.getStartCol(); startCol < iMin; startCol++) {
                int iMin2 = Math.min(itemSpanSize.getRowSpan() + itemLoc.getStartRow(), this.rowCount);
                for (int startRow = itemLoc.getStartRow(); startRow < iMin2; startRow++) {
                    staggeredPagerLayoutManager.setPlaceHolderVisible(LocCache.INSTANCE.loc(itemLoc.getPageIndex(), startCol, startRow), false, z, !z);
                }
            }
        }
        int iMin3 = Math.min(itemSpanSize.getColSpan() + this.lastDragLoc.getStartCol(), this.colCount);
        for (int startCol2 = this.lastDragLoc.getStartCol(); startCol2 < iMin3; startCol2++) {
            int iMin4 = Math.min(itemSpanSize.getRowSpan() + this.lastDragLoc.getStartRow(), this.rowCount);
            for (int startRow2 = this.lastDragLoc.getStartRow(); startRow2 < iMin4; startRow2++) {
                Loc loc = LocCache.INSTANCE.loc(this.lastDragLoc.getPageIndex(), startCol2, startRow2);
                staggeredPagerLayoutManager.setPlaceHolderVisible(loc, staggeredPagerLayoutManager.isEmptyCell(loc), z, !z);
            }
        }
        Loc loc2 = LocCache.INSTANCE.loc(0, 0, 0);
        this.lastDragLoc = loc2;
        this.lastNLoc = loc2;
        for (Loc loc3 : this.startLocSet) {
            if (!staggeredPagerLayoutManager.isEmptyCell(loc3)) {
                staggeredPagerLayoutManager.setPlaceHolderVisible(loc3, false, z, !z);
            }
        }
        this.startLocSet.clear();
        System.currentTimeMillis();
    }

    public final void onDragLocation(float f, float f2, StaggeredPagerLayoutManager staggeredPagerLayoutManager) {
        Loc loc;
        long jNanoTime = System.nanoTime();
        SpanSize itemSpanSize = getItemSpanSize(this.dragViewPosition);
        boolean z = true;
        boolean z2 = this.recyclerView.getLayoutDirection() == 1;
        float fAdjustedX = adjustedX(f, z2) - this.recyclerView.getLeft();
        float top = f2 - this.recyclerView.getTop();
        Loc targetLocForDragInner = getTargetLocForDragInner(staggeredPagerLayoutManager, fAdjustedX, top, itemSpanSize, false);
        int startCol = targetLocForDragInner.getStartCol();
        int startRow = targetLocForDragInner.getStartRow();
        boolean z3 = z2;
        boolean zIsOutStartOrTop = isOutStartOrTop(fAdjustedX, top, startCol, startRow, z3);
        if (zIsOutStartOrTop) {
            float f3 = this.cellWidth * 0.55f;
            float f4 = this.cellHeight * 0.55f;
            float f5 = this.dragViewWidth;
            float f6 = z3 ? fAdjustedX - f5 : fAdjustedX + f5;
            float f7 = top + this.dragViewHeight;
            int columnsByX = staggeredPagerLayoutManager.getColumnsByX(f6);
            int rowsByY = staggeredPagerLayoutManager.getRowsByY(f7);
            Rect rectCalculateTargetRectWhenHorizontally = staggeredPagerLayoutManager.calculateTargetRectWhenHorizontally(columnsByX, rowsByY, this.cellWidth, this.cellHeight, this.cacheRect);
            int i = rectCalculateTargetRectWhenHorizontally.right;
            int i2 = rectCalculateTargetRectWhenHorizontally.left;
            if (!z3) {
                i = i2;
            }
            int i3 = Math.abs(f6 - ((float) i)) >= f3 ? columnsByX : columnsByX - 1;
            if (Math.abs(f7 - rectCalculateTargetRectWhenHorizontally.top) < f4) {
                rowsByY--;
            }
            loc = LocCache.INSTANCE.loc(staggeredPagerLayoutManager.getCurrentPageIndex(), i3, rowsByY);
        } else {
            loc = targetLocForDragInner;
        }
        int startCol2 = loc.getStartCol();
        int startRow2 = loc.getStartRow();
        boolean zIsLegalTargetLoc = isLegalTargetLoc(staggeredPagerLayoutManager, targetLocForDragInner, fAdjustedX, top, SpanCache.INSTANCE.spanSize(1, 1), staggeredPagerLayoutManager.calculateTargetRectWhenHorizontally(startCol, startRow, this.cellWidth, this.cellHeight, this.cacheRect));
        if (targetLocForDragInner.equals(this.lastDragLoc) && this.lastCovered == zIsLegalTargetLoc && loc.equals(this.lastNLoc)) {
            return;
        }
        this.lastNLoc = loc;
        this.emptyLocSet.clear();
        if (!targetLocForDragInner.equals(this.lastDragLoc)) {
            int startCol3 = this.lastDragLoc.getStartCol();
            int iMin = Math.min(itemSpanSize.getColSpan() + this.lastDragLoc.getStartCol(), this.colCount);
            while (startCol3 < iMin) {
                int startRow3 = this.lastDragLoc.getStartRow();
                int iMin2 = Math.min(itemSpanSize.getRowSpan() + this.lastDragLoc.getStartRow(), this.rowCount);
                while (startRow3 < iMin2) {
                    Loc loc2 = LocCache.INSTANCE.loc(this.lastDragLoc.getPageIndex(), startCol3, startRow3);
                    boolean zIsEmptyCell = staggeredPagerLayoutManager.isEmptyCell(loc2);
                    boolean z4 = z;
                    HashMap<Loc, Boolean> map = this.emptyLocSet;
                    int i4 = startCol3;
                    if (this.startLocSet.contains(loc2)) {
                        zIsEmptyCell = z4;
                    }
                    map.put(loc2, Boolean.valueOf(zIsEmptyCell));
                    startRow3++;
                    z = z4;
                    startCol3 = i4;
                }
                startCol3++;
            }
        }
        boolean z5 = z;
        this.lastDragLoc = targetLocForDragInner;
        this.lastCovered = zIsLegalTargetLoc;
        this.hideLocSet.clear();
        if (zIsOutStartOrTop) {
            int startCol4 = targetLocForDragInner.getStartCol();
            int startRow4 = targetLocForDragInner.getStartRow();
            int iMin3 = Math.min(startCol2 + startCol4 + 1, itemSpanSize.getColSpan() + startCol4);
            int iMin4 = Math.min(startRow4 + startRow2 + 1, itemSpanSize.getRowSpan() + startRow4);
            int iMin5 = Math.min(iMin3, this.colCount);
            while (startCol4 < iMin5) {
                int iMin6 = Math.min(iMin4, this.rowCount);
                for (int i5 = startRow4; i5 < iMin6; i5++) {
                    this.hideLocSet.add(LocCache.INSTANCE.loc(targetLocForDragInner.getPageIndex(), startCol4, i5));
                }
                startCol4++;
            }
        }
        int iMin7 = Math.min(itemSpanSize.getColSpan() + targetLocForDragInner.getStartCol(), this.colCount);
        for (int startCol5 = targetLocForDragInner.getStartCol(); startCol5 < iMin7; startCol5++) {
            int iMin8 = Math.min(itemSpanSize.getRowSpan() + targetLocForDragInner.getStartRow(), this.rowCount);
            for (int startRow5 = targetLocForDragInner.getStartRow(); startRow5 < iMin8; startRow5++) {
                Loc loc3 = LocCache.INSTANCE.loc(targetLocForDragInner.getPageIndex(), startCol5, startRow5);
                boolean zIsEmptyCell2 = staggeredPagerLayoutManager.isEmptyCell(loc3);
                HashMap<Loc, Boolean> map2 = this.emptyLocSet;
                if (zIsLegalTargetLoc) {
                    map2.put(loc3, Boolean.valueOf((!zIsOutStartOrTop || this.hideLocSet.contains(loc3)) ? false : z5));
                } else {
                    map2.put(loc3, Boolean.valueOf(zIsEmptyCell2 ? z5 : this.startLocSet.contains(loc3)));
                }
            }
        }
        for (Map.Entry<Loc, Boolean> entry : this.emptyLocSet.entrySet()) {
            staggeredPagerLayoutManager.setPlaceHolderVisible(entry.getKey(), entry.getValue().booleanValue(), z5, false);
        }
        LogUtil.i$default(LogUtil.TAG_QS, TAG, MultiSelectionLayout$$ExternalSyntheticOutline0.m(System.nanoTime() - jNanoTime, "onDragLocation time="), null, 8);
    }

    public final void onDragStart(Context context, boolean z, StaggeredPagerLayoutManager staggeredPagerLayoutManager, float f, float f2, float f3, float f4, int i, int i2, int i3) {
        this.context = context;
        System.currentTimeMillis();
        this.touchToStartDX = (int) (f3 - f);
        this.touchToTopDY = (int) (f4 - f2);
        View viewFindChildViewUnder = this.recyclerView.findChildViewUnder(f3 - r3.getLeft(), f4 - this.recyclerView.getTop());
        this.dragViewPosition = i;
        this.dragView = viewFindChildViewUnder;
        this.cellWidth = staggeredPagerLayoutManager.getLayoutConfig().getCellWidth();
        this.cellHeight = staggeredPagerLayoutManager.getLayoutConfig().getCellHeight();
        this.colCount = staggeredPagerLayoutManager.getLayoutConfig().getColCount();
        this.rowCount = staggeredPagerLayoutManager.getLayoutConfig().getRowCount();
        this.dragViewWidth = i2;
        this.dragViewHeight = i3;
        this.dragViewStartX = adjustedX(f, this.recyclerView.getLayoutDirection() == 1);
        this.dragViewStartY = f2;
        Loc itemLoc = staggeredPagerLayoutManager.getItemLoc(i);
        this.lastDragLoc = itemLoc;
        this.lastStartDragLoc = itemLoc;
        SpanSize itemSpanSize = getItemSpanSize(this.dragViewPosition);
        Loc itemLoc2 = staggeredPagerLayoutManager.getItemLoc(this.dragViewPosition);
        if (this.dragViewPosition != -1) {
            SeparateQSStatisicUtil.getSeparateDragTileData().setStartAreaIsA(z);
            SeparateQSStatisicUtil.getSeparateDragTileData().setQsStartDragLoc(itemLoc2.toString());
            this.startLocSet.clear();
            int iMin = Math.min(itemSpanSize.getColSpan() + itemLoc2.getStartCol(), this.colCount);
            for (int startCol = itemLoc2.getStartCol(); startCol < iMin; startCol++) {
                int iMin2 = Math.min(itemSpanSize.getRowSpan() + itemLoc2.getStartRow(), this.rowCount);
                for (int startRow = itemLoc2.getStartRow(); startRow < iMin2; startRow++) {
                    this.startLocSet.add(LocCache.INSTANCE.loc(itemLoc2.getPageIndex(), startCol, startRow));
                }
            }
        }
        this.lastNLoc = this.lastDragLoc;
        int i4 = this.dragViewPosition;
        int i5 = this.touchToStartDX;
        int i6 = this.touchToTopDY;
        View view = this.dragView;
        StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("onDragStart, x: ", f, ", y: ", f2, ", dragX: ");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f3, ", dragY: ", f4, ", dragViewPosition: ");
        RectList$$ExternalSyntheticOutline0.m(i4, i5, ", touchToStartDX=", " touchToTopDY=", sbM);
        sbM.append(i6);
        sbM.append(" dragView: ");
        sbM.append(view);
        LogUtil.i$default(LogUtil.TAG_QS, TAG, sbM.toString(), null, 8);
    }

    public final void onMove(int i, StaggeredPagerLayoutManager staggeredPagerLayoutManager) {
        this.dragViewPosition = i;
        SpanSize itemSpanSize = getItemSpanSize(i);
        Loc itemLoc = staggeredPagerLayoutManager.getItemLoc(this.dragViewPosition);
        if (!Intrinsics.areEqual(itemLoc, this.lastStartDragLoc)) {
            int iMin = Math.min(itemSpanSize.getColSpan() + this.lastStartDragLoc.getStartCol(), this.colCount);
            for (int startCol = this.lastStartDragLoc.getStartCol(); startCol < iMin; startCol++) {
                int iMin2 = Math.min(itemSpanSize.getRowSpan() + this.lastStartDragLoc.getStartRow(), this.rowCount);
                for (int startRow = this.lastStartDragLoc.getStartRow(); startRow < iMin2; startRow++) {
                    Loc loc = LocCache.INSTANCE.loc(this.lastStartDragLoc.getPageIndex(), startCol, startRow);
                    staggeredPagerLayoutManager.setPlaceHolderVisible(loc, staggeredPagerLayoutManager.isEmptyCell(loc), true, false);
                }
            }
        }
        this.startLocSet.clear();
        int iMin3 = Math.min(itemSpanSize.getColSpan() + itemLoc.getStartCol(), this.colCount);
        for (int startCol2 = itemLoc.getStartCol(); startCol2 < iMin3; startCol2++) {
            int iMin4 = Math.min(itemSpanSize.getRowSpan() + itemLoc.getStartRow(), this.rowCount);
            for (int startRow2 = itemLoc.getStartRow(); startRow2 < iMin4; startRow2++) {
                this.startLocSet.add(LocCache.INSTANCE.loc(itemLoc.getPageIndex(), startCol2, startRow2));
            }
        }
        this.lastStartDragLoc = itemLoc;
    }

    public final void updateDragViewPosition(float f, float f2) {
        this.dragViewStartX = adjustedX(f, this.recyclerView.getLayoutDirection() == 1);
        this.dragViewStartY = f2;
    }

    public final boolean isNeedDisableDrag(float f) {
        return (f + ((float) this.dragViewHeight)) - ((float) this.recyclerView.getBottom()) > ((float) this.dragViewHeight) / 2.0f;
    }
}
