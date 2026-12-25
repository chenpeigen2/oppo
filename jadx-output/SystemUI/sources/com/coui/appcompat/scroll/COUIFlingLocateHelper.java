package com.coui.appcompat.scroll;

import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class COUIFlingLocateHelper {
    public AnonymousClass1 mAlignScrollListener;
    public Context mContext;
    public boolean mEnableSnapToCenter;
    public OrientationHelper.AnonymousClass1 mHorizontalHelper;
    public int mHorizontalItemAlign;
    public RecyclerView.LayoutManager mLayoutManager;
    public COUIRecyclerView mRecyclerView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.scroll.COUIFlingLocateHelper$1, reason: invalid class name */
    public final class AnonymousClass1 extends RecyclerView.OnScrollListener {
        public boolean mScrolled;
        public /* synthetic */ COUIFlingLocateHelper this$0;

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            if (i == 0 && this.mScrolled) {
                this.mScrolled = false;
                this.this$0.snapToTargetExistingView();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
            if (i == 0 && i2 == 0) {
                return;
            }
            this.mScrolled = true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface OnCalculatePreChildDistanceListener {
    }

    private RecyclerView.LayoutManager getLayoutManager() {
        RecyclerView.LayoutManager layoutManager = this.mLayoutManager;
        if (layoutManager == null || layoutManager != this.mRecyclerView.getLayoutManager()) {
            this.mLayoutManager = this.mRecyclerView.getLayoutManager();
        }
        return this.mLayoutManager;
    }

    public static boolean isRtlMode(Context context) {
        return context != null && ListPopupWindow$$ExternalSyntheticOutline0.m(context) == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View findSnapView(androidx.recyclerview.widget.RecyclerView.LayoutManager r10) {
        /*
            r9 = this;
            boolean r0 = r10.canScrollHorizontally()
            r1 = 0
            if (r0 == 0) goto Lac
            int r0 = r9.mHorizontalItemAlign
            r2 = 0
            r3 = 2147483647(0x7fffffff, float:NaN)
            r4 = 2
            if (r0 != r4) goto L43
            androidx.recyclerview.widget.OrientationHelper r9 = r9.getHorizontalHelper(r10)
            int r0 = r10.getChildCount()
            if (r0 != 0) goto L1c
            goto Lac
        L1c:
            int r5 = r9.getStartAfterPadding()
            int r9 = r9.getTotalSpace()
            int r9 = r9 / r4
            int r9 = r9 + r5
        L26:
            if (r2 >= r0) goto L42
            android.view.View r5 = r10.getChildAt(r2)
            int r6 = r10.getDecoratedLeft(r5)
            int r7 = r10.getDecoratedMeasuredWidth(r5)
            int r7 = r7 / r4
            int r7 = r7 + r6
            int r7 = r7 - r9
            int r6 = java.lang.Math.abs(r7)
            if (r6 >= r3) goto L3f
            r1 = r5
            r3 = r6
        L3f:
            int r2 = r2 + 1
            goto L26
        L42:
            return r1
        L43:
            r4 = 1
            if (r0 != r4) goto Lac
            androidx.recyclerview.widget.OrientationHelper r0 = r9.getHorizontalHelper(r10)
            int r5 = r10.getChildCount()
            if (r5 != 0) goto L51
            goto Lac
        L51:
            boolean r6 = r10 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r6 == 0) goto L78
            r6 = r10
            androidx.recyclerview.widget.LinearLayoutManager r6 = (androidx.recyclerview.widget.LinearLayoutManager) r6
            int r7 = r6.findFirstCompletelyVisibleItemPosition()
            int r8 = r10.getItemCount()
            int r8 = r8 - r4
            if (r7 != r8) goto L65
            r7 = r4
            goto L66
        L65:
            r7 = r2
        L66:
            int r6 = r6.findLastCompletelyVisibleItemPosition()
            int r8 = r10.getItemCount()
            int r8 = r8 - r4
            if (r6 != r8) goto L72
            goto L73
        L72:
            r4 = r2
        L73:
            if (r7 != 0) goto Lac
            if (r4 == 0) goto L78
            goto Lac
        L78:
            android.content.Context r4 = r9.mContext
            boolean r4 = isRtlMode(r4)
            if (r4 == 0) goto L85
            int r4 = r0.getEndAfterPadding()
            goto L89
        L85:
            int r4 = r0.getStartAfterPadding()
        L89:
            if (r2 >= r5) goto Lac
            android.view.View r6 = r10.getChildAt(r2)
            android.content.Context r7 = r9.mContext
            boolean r7 = isRtlMode(r7)
            if (r7 == 0) goto L9c
            int r7 = r0.getDecoratedEnd(r6)
            goto La0
        L9c:
            int r7 = r0.getDecoratedStart(r6)
        La0:
            int r7 = r7 - r4
            int r7 = java.lang.Math.abs(r7)
            if (r7 >= r3) goto La9
            r1 = r6
            r3 = r7
        La9:
            int r2 = r2 + 1
            goto L89
        Lac:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.scroll.COUIFlingLocateHelper.findSnapView(androidx.recyclerview.widget.RecyclerView$LayoutManager):android.view.View");
    }

    public final OrientationHelper getHorizontalHelper(RecyclerView.LayoutManager layoutManager) {
        OrientationHelper.AnonymousClass1 anonymousClass1 = this.mHorizontalHelper;
        if (anonymousClass1 == null || anonymousClass1.getLayoutManager() != layoutManager) {
            this.mHorizontalHelper = new OrientationHelper.AnonymousClass1(layoutManager);
        }
        return this.mHorizontalHelper;
    }

    public int getHorizontalItemAlign() {
        return this.mHorizontalItemAlign;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getTargetViewDistance(int r22) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.scroll.COUIFlingLocateHelper.getTargetViewDistance(int):int");
    }

    public void setEnableSnapToCenter(boolean z) {
        this.mEnableSnapToCenter = z;
    }

    public void setHorizontalItemAlign(int i) {
        this.mHorizontalItemAlign = i;
        this.mRecyclerView.addOnScrollListener(this.mAlignScrollListener);
    }

    public void setOnCalculatePreChildDistanceListener(OnCalculatePreChildDistanceListener onCalculatePreChildDistanceListener) {
    }

    public final void snapToTargetExistingView() {
        RecyclerView.LayoutManager layoutManager;
        View viewFindSnapView;
        int decoratedStart;
        int startAfterPadding;
        if ((!this.mEnableSnapToCenter && this.mHorizontalItemAlign == 2) || (layoutManager = getLayoutManager()) == null || (viewFindSnapView = findSnapView(layoutManager)) == null) {
            return;
        }
        int i = this.mHorizontalItemAlign;
        if (i == 2) {
            int totalSpace = (getHorizontalHelper(layoutManager).getTotalSpace() / 2) + getHorizontalHelper(layoutManager).getStartAfterPadding();
            int itemCount = layoutManager.getItemCount() - 1;
            if (layoutManager.getPosition(viewFindSnapView) == 0) {
                totalSpace = isRtlMode(this.mContext) ? getHorizontalHelper(layoutManager).getEndAfterPadding() - (getHorizontalHelper(layoutManager).getDecoratedMeasurement(viewFindSnapView) / 2) : (getHorizontalHelper(layoutManager).getDecoratedMeasurement(viewFindSnapView) / 2) + getHorizontalHelper(layoutManager).getStartAfterPadding();
            }
            if (layoutManager.getPosition(viewFindSnapView) == itemCount) {
                totalSpace = isRtlMode(this.mContext) ? (getHorizontalHelper(layoutManager).getDecoratedMeasurement(viewFindSnapView) / 2) + getHorizontalHelper(layoutManager).getStartAfterPadding() : getHorizontalHelper(layoutManager).getEndAfterPadding() - (getHorizontalHelper(layoutManager).getDecoratedMeasurement(viewFindSnapView) / 2);
            }
            int decoratedMeasurement = ((getHorizontalHelper(layoutManager).getDecoratedMeasurement(viewFindSnapView) / 2) + getHorizontalHelper(layoutManager).getDecoratedStart(viewFindSnapView)) - totalSpace;
            if (Math.abs(decoratedMeasurement) > 1.0f) {
                this.mRecyclerView.smoothScrollBy(decoratedMeasurement, 0);
                return;
            }
            return;
        }
        if (i == 1) {
            if (isRtlMode(this.mContext)) {
                decoratedStart = getHorizontalHelper(layoutManager).getDecoratedEnd(viewFindSnapView);
                startAfterPadding = getHorizontalHelper(layoutManager).getEndAfterPadding();
            } else {
                decoratedStart = getHorizontalHelper(layoutManager).getDecoratedStart(viewFindSnapView);
                startAfterPadding = getHorizontalHelper(layoutManager).getStartAfterPadding();
            }
            int i2 = decoratedStart - startAfterPadding;
            if (Math.abs(i2) > 1.0f) {
                this.mRecyclerView.smoothScrollBy(i2, 0);
            }
        }
    }
}
