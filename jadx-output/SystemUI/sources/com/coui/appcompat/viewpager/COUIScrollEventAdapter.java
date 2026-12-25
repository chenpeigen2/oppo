package com.coui.appcompat.viewpager;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.viewpager.COUIViewPager2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class COUIScrollEventAdapter extends RecyclerView.OnScrollListener {
    public int mAdapterState;
    public ViewPager2.OnPageChangeCallback mCallback;
    public boolean mDataSetChangeHappened;
    public boolean mDispatchSelected;
    public int mDragStartPosition;
    public LinearLayoutManager mLayoutManager;
    public COUIViewPager2.RecyclerViewImpl mRecyclerView;
    public boolean mScrollHappened;
    public int mScrollState;
    public ScrollEventValues mScrollValues;
    public int mTarget;
    public COUIViewPager2 mViewPager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ScrollEventValues {
        public float mOffset;
        public int mOffsetPx;
        public int mPosition;
    }

    private int getPosition() {
        return this.mLayoutManager.findFirstVisibleItemPosition();
    }

    public final void dispatchStateChanged$1(int i) {
        if ((this.mAdapterState == 3 && this.mScrollState == 0) || this.mScrollState == i) {
            return;
        }
        this.mScrollState = i;
        ViewPager2.OnPageChangeCallback onPageChangeCallback = this.mCallback;
        if (onPageChangeCallback != null) {
            onPageChangeCallback.onPageScrollStateChanged(i);
        }
    }

    public double getRelativeScrollPosition() {
        updateScrollEventValues$1();
        ScrollEventValues scrollEventValues = this.mScrollValues;
        return scrollEventValues.mPosition + scrollEventValues.mOffset;
    }

    public int getScrollState() {
        return this.mScrollState;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        ViewPager2.OnPageChangeCallback onPageChangeCallback;
        ViewPager2.OnPageChangeCallback onPageChangeCallback2;
        ScrollEventValues scrollEventValues = this.mScrollValues;
        int i2 = this.mAdapterState;
        if (!(i2 == 1 && this.mScrollState == 1) && i == 1) {
            this.mAdapterState = 1;
            int i3 = this.mTarget;
            if (i3 != -1) {
                this.mDragStartPosition = i3;
                this.mTarget = -1;
            } else if (this.mDragStartPosition == -1) {
                this.mDragStartPosition = getPosition();
            }
            dispatchStateChanged$1(1);
            return;
        }
        if ((i2 == 1 || i2 == 4) && i == 2) {
            if (this.mScrollHappened) {
                dispatchStateChanged$1(2);
                this.mDispatchSelected = true;
                return;
            }
            return;
        }
        if ((i2 == 1 || i2 == 4) && i == 0) {
            updateScrollEventValues$1();
            if (!this.mScrollHappened) {
                int i4 = scrollEventValues.mPosition;
                if (i4 != -1 && (onPageChangeCallback2 = this.mCallback) != null) {
                    onPageChangeCallback2.onPageScrolled(i4, 0.0f, 0);
                }
            } else if (scrollEventValues.mOffsetPx == 0) {
                int i5 = this.mDragStartPosition;
                int i6 = scrollEventValues.mPosition;
                if (i5 != i6 && (onPageChangeCallback = this.mCallback) != null) {
                    onPageChangeCallback.onPageSelected(i6);
                }
            }
            dispatchStateChanged$1(0);
            resetState$1();
        }
        if (this.mAdapterState == 2 && i == 0 && this.mDataSetChangeHappened) {
            updateScrollEventValues$1();
            if (scrollEventValues.mOffsetPx == 0) {
                int i7 = this.mTarget;
                int i8 = scrollEventValues.mPosition;
                if (i7 != i8) {
                    if (i8 == -1) {
                        i8 = 0;
                    }
                    ViewPager2.OnPageChangeCallback onPageChangeCallback3 = this.mCallback;
                    if (onPageChangeCallback3 != null) {
                        onPageChangeCallback3.onPageSelected(i8);
                    }
                }
                dispatchStateChanged$1(0);
                resetState$1();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002b  */
    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onScrolled(androidx.recyclerview.widget.RecyclerView r6, int r7, int r8) {
        /*
            r5 = this;
            com.coui.appcompat.viewpager.COUIScrollEventAdapter$ScrollEventValues r6 = r5.mScrollValues
            r0 = 1
            r5.mScrollHappened = r0
            r5.updateScrollEventValues$1()
            boolean r1 = r5.mDispatchSelected
            r2 = -1
            r3 = 0
            if (r1 == 0) goto L43
            r5.mDispatchSelected = r3
            if (r8 > 0) goto L2b
            if (r8 != 0) goto L33
            if (r7 >= 0) goto L18
            r7 = r0
            goto L19
        L18:
            r7 = r3
        L19:
            com.coui.appcompat.viewpager.COUIViewPager2 r8 = r5.mViewPager
            com.coui.appcompat.viewpager.COUIViewPager2$LinearLayoutManagerImpl r8 = r8.mLayoutManager
            if (r8 != 0) goto L20
            goto L28
        L20:
            int r8 = r8.getLayoutDirection()
            if (r8 != r0) goto L28
            r8 = r0
            goto L29
        L28:
            r8 = r3
        L29:
            if (r7 != r8) goto L33
        L2b:
            int r7 = r6.mOffsetPx
            if (r7 == 0) goto L33
            int r7 = r6.mPosition
            int r7 = r7 + r0
            goto L35
        L33:
            int r7 = r6.mPosition
        L35:
            r5.mTarget = r7
            int r8 = r5.mDragStartPosition
            if (r8 == r7) goto L53
            androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback r8 = r5.mCallback
            if (r8 == 0) goto L53
            r8.onPageSelected(r7)
            goto L53
        L43:
            int r7 = r5.mAdapterState
            if (r7 != 0) goto L53
            int r7 = r6.mPosition
            if (r7 != r2) goto L4c
            r7 = r3
        L4c:
            androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback r8 = r5.mCallback
            if (r8 == 0) goto L53
            r8.onPageSelected(r7)
        L53:
            int r7 = r6.mPosition
            if (r7 != r2) goto L58
            r7 = r3
        L58:
            float r8 = r6.mOffset
            int r1 = r6.mOffsetPx
            androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback r4 = r5.mCallback
            if (r4 == 0) goto L63
            r4.onPageScrolled(r7, r8, r1)
        L63:
            int r7 = r6.mPosition
            int r8 = r5.mTarget
            if (r7 == r8) goto L6b
            if (r8 != r2) goto L79
        L6b:
            int r6 = r6.mOffsetPx
            if (r6 != 0) goto L79
            int r6 = r5.mScrollState
            if (r6 == r0) goto L79
            r5.dispatchStateChanged$1(r3)
            r5.resetState$1()
        L79:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.viewpager.COUIScrollEventAdapter.onScrolled(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    public final void resetState$1() {
        this.mAdapterState = 0;
        this.mScrollState = 0;
        ScrollEventValues scrollEventValues = this.mScrollValues;
        scrollEventValues.mPosition = -1;
        scrollEventValues.mOffset = 0.0f;
        scrollEventValues.mOffsetPx = 0;
        this.mDragStartPosition = -1;
        this.mTarget = -1;
        this.mDispatchSelected = false;
        this.mScrollHappened = false;
        this.mDataSetChangeHappened = false;
    }

    public void setOnPageChangeCallback(ViewPager2.OnPageChangeCallback onPageChangeCallback) {
        this.mCallback = onPageChangeCallback;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x012b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateScrollEventValues$1() {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.viewpager.COUIScrollEventAdapter.updateScrollEventValues$1():void");
    }
}
