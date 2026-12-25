package androidx.leanback.widget;

import android.content.Context;
import android.graphics.Rect;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.CircularIntArray;
import androidx.collection.LruCache;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.leanback.widget.Grid;
import androidx.leanback.widget.ItemAlignment;
import androidx.leanback.widget.WindowAlignment;
import androidx.recyclerview.widget.GapWorker;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.transition.OplusAnimationController;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Map;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class GridLayoutManager extends RecyclerView.LayoutManager {
    public static final Rect sTempRect = new Rect();
    public static final int[] sTwoInts = new int[2];
    public int mChildVisibility;
    public final ViewsStateBundle mChildrenStates;
    public GridLinearSmoothScroller mCurrentSmoothScroller;
    public int mExtraLayoutSpace;
    public int mFixedRowSizeSecondary;
    public Grid mGrid;
    public final AnonymousClass2 mGridProvider;
    public int mHorizontalSpacing;
    public final ItemAlignment mItemAlignment;
    public int mMaxSizeSecondary;
    public int mNumRows;
    public int mPositionDeltaInPreLayout;
    public RecyclerView.Recycler mRecycler;
    public final AnonymousClass1 mRequestLayoutRunnable;
    public int[] mRowSizeSecondary;
    public int mRowSizeSecondaryRequested;
    public int mSaveContextLevel;
    public int mScrollOffsetSecondary;
    public int mSpacingSecondary;
    public RecyclerView.State mState;
    public int mVerticalSpacing;
    public final WindowAlignment mWindowAlignment;
    public int mOrientation = 0;
    public OrientationHelper mOrientationHelper = new OrientationHelper.AnonymousClass1(this);
    public final SparseIntArray mPositionToRowInPostLayout = new SparseIntArray();
    public int mFlag = 221696;
    public int mFocusPosition = -1;
    public int mFocusPositionOffset = 0;
    public int mNumRowsRequested = 1;
    public int mFocusScrollStrategy = 0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.leanback.widget.GridLayoutManager$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ GridLayoutManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.requestLayout();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.leanback.widget.GridLayoutManager$2, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass2 implements Grid.Provider {
        public /* synthetic */ GridLayoutManager this$0;

        @Override // androidx.leanback.widget.Grid.Provider
        public int getCount() {
            GridLayoutManager gridLayoutManager = this.this$0;
            return gridLayoutManager.mState.getItemCount() + gridLayoutManager.mPositionDeltaInPreLayout;
        }

        public final int getEdge(int i) {
            GridLayoutManager gridLayoutManager = this.this$0;
            View viewFindViewByPosition = gridLayoutManager.findViewByPosition(i - gridLayoutManager.mPositionDeltaInPreLayout);
            int i2 = gridLayoutManager.mFlag & OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION;
            OrientationHelper orientationHelper = gridLayoutManager.mOrientationHelper;
            return i2 != 0 ? orientationHelper.getDecoratedEnd(viewFindViewByPosition) : orientationHelper.getDecoratedStart(viewFindViewByPosition);
        }

        @Override // androidx.leanback.widget.Grid.Provider
        public int getMinIndex() {
            return this.this$0.mPositionDeltaInPreLayout;
        }

        public final int getSize(int i) {
            GridLayoutManager gridLayoutManager = this.this$0;
            View viewFindViewByPosition = gridLayoutManager.findViewByPosition(i - gridLayoutManager.mPositionDeltaInPreLayout);
            Rect rect = GridLayoutManager.sTempRect;
            gridLayoutManager.getDecoratedBoundsWithMargins(viewFindViewByPosition, rect);
            return gridLayoutManager.mOrientation == 0 ? rect.width() : rect.height();
        }

        public final void removeItem(int i) {
            GridLayoutManager gridLayoutManager = this.this$0;
            View viewFindViewByPosition = gridLayoutManager.findViewByPosition(i - gridLayoutManager.mPositionDeltaInPreLayout);
            int i2 = gridLayoutManager.mFlag & 3;
            RecyclerView.Recycler recycler = gridLayoutManager.mRecycler;
            if (i2 == 1) {
                gridLayoutManager.detachAndScrapView(viewFindViewByPosition, recycler);
            } else {
                gridLayoutManager.removeAndRecycleView(viewFindViewByPosition, recycler);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public abstract class GridLinearSmoothScroller extends LinearSmoothScroller {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class LayoutParams extends RecyclerView.LayoutParams {
        public int mAlignX;
        public int mAlignY;

        public int[] getAlignMultiple() {
            return null;
        }

        public int getAlignX() {
            return this.mAlignX;
        }

        public int getAlignY() {
            return this.mAlignY;
        }

        public ItemAlignmentFacet getItemAlignmentFacet() {
            return null;
        }

        public int getOpticalBottomInset() {
            return 0;
        }

        public int getOpticalLeftInset() {
            return 0;
        }

        public int getOpticalRightInset() {
            return 0;
        }

        public int getOpticalTopInset() {
            return 0;
        }

        public void setAlignX(int i) {
            this.mAlignX = i;
        }

        public void setAlignY(int i) {
            this.mAlignY = i;
        }

        public void setItemAlignmentFacet(ItemAlignmentFacet itemAlignmentFacet) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new AnonymousClass1();
        public Bundle mChildStates;
        public int mIndex;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.leanback.widget.GridLayoutManager$SavedState$1, reason: invalid class name */
        public final class AnonymousClass1 implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState();
                savedState.mChildStates = Bundle.EMPTY;
                savedState.mIndex = parcel.readInt();
                savedState.mChildStates = parcel.readBundle(GridLayoutManager.class.getClassLoader());
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new SavedState[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.mIndex);
            parcel.writeBundle(this.mChildStates);
        }
    }

    public GridLayoutManager() {
        WindowAlignment windowAlignment = new WindowAlignment();
        windowAlignment.mOrientation = 0;
        WindowAlignment.Axis axis = new WindowAlignment.Axis();
        windowAlignment.vertical = axis;
        WindowAlignment.Axis axis2 = new WindowAlignment.Axis();
        windowAlignment.horizontal = axis2;
        windowAlignment.mMainAxis = axis2;
        windowAlignment.mSecondAxis = axis;
        VarHandle.storeStoreFence();
        this.mWindowAlignment = windowAlignment;
        ItemAlignment itemAlignment = new ItemAlignment();
        itemAlignment.mOrientation = 0;
        itemAlignment.vertical = new ItemAlignment.Axis(1);
        ItemAlignment.Axis axis3 = new ItemAlignment.Axis(0);
        itemAlignment.horizontal = axis3;
        itemAlignment.mMainAxis = axis3;
        VarHandle.storeStoreFence();
        this.mItemAlignment = itemAlignment;
        ViewsStateBundle viewsStateBundle = new ViewsStateBundle();
        viewsStateBundle.mSavePolicy = 0;
        viewsStateBundle.mLimitNumber = 100;
        this.mChildrenStates = viewsStateBundle;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mRequestLayoutRunnable = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mGridProvider = anonymousClass2;
        this.mChildVisibility = -1;
        setItemPrefetchEnabled(false);
    }

    public static int getAdapterPositionByView(View view) {
        LayoutParams layoutParams;
        if (view == null || (layoutParams = (LayoutParams) view.getLayoutParams()) == null || layoutParams.mViewHolder.isRemoved()) {
            return -1;
        }
        return layoutParams.getAbsoluteAdapterPosition();
    }

    private int getSizeSecondary() {
        int i = (this.mFlag & OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) != 0 ? 0 : this.mNumRows - 1;
        int rowSizeSecondary = 0;
        if ((this.mFlag & OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) != 0) {
            for (int i2 = this.mNumRows - 1; i2 > i; i2--) {
                rowSizeSecondary += getRowSizeSecondary(i2) + this.mSpacingSecondary;
            }
        } else {
            int rowSizeSecondary2 = 0;
            while (rowSizeSecondary < i) {
                rowSizeSecondary2 += getRowSizeSecondary(rowSizeSecondary) + this.mSpacingSecondary;
                rowSizeSecondary++;
            }
            rowSizeSecondary = rowSizeSecondary2;
        }
        return getRowSizeSecondary(i) + rowSizeSecondary;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        return this.mOrientation == 0 || this.mNumRows > 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        return this.mOrientation == 1 || this.mNumRows > 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void collectAdjacentPrefetchPositions(int i, int i2, RecyclerView.State state, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        try {
            saveContext(null, state);
            if (this.mOrientation != 0) {
                i = i2;
            }
            if (getChildCount() != 0 && i != 0) {
                this.mGrid.collectAdjacentPrefetchPositions(i < 0 ? -this.mExtraLayoutSpace : this.mExtraLayoutSpace, i, (GapWorker.LayoutPrefetchRegistryImpl) layoutPrefetchRegistry);
                leaveContext();
            }
        } finally {
            leaveContext();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void collectInitialPrefetchPositions(int i, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : layoutParams instanceof RecyclerView.LayoutParams ? new LayoutParams((RecyclerView.LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public AudioManager getAudioManager() {
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int getColumnCountForAccessibility(RecyclerView.Recycler recycler, RecyclerView.State state) {
        return super.getColumnCountForAccessibility(recycler, state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int getDecoratedBottom(View view) {
        int decoratedBottom = super.getDecoratedBottom(view);
        ((LayoutParams) view.getLayoutParams()).getClass();
        return decoratedBottom + 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void getDecoratedBoundsWithMargins(View view, Rect rect) {
        super.getDecoratedBoundsWithMargins(view, rect);
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i = rect.left;
        layoutParams.getClass();
        rect.left = i + 0;
        rect.top += 0;
        rect.right += 0;
        rect.bottom += 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int getDecoratedLeft(View view) {
        int decoratedLeft = super.getDecoratedLeft(view);
        ((LayoutParams) view.getLayoutParams()).getClass();
        return decoratedLeft + 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int getDecoratedRight(View view) {
        int decoratedRight = super.getDecoratedRight(view);
        ((LayoutParams) view.getLayoutParams()).getClass();
        return decoratedRight + 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int getDecoratedTop(View view) {
        int decoratedTop = super.getDecoratedTop(view);
        ((LayoutParams) view.getLayoutParams()).getClass();
        return decoratedTop + 0;
    }

    public int getExtraLayoutSpace() {
        return this.mExtraLayoutSpace;
    }

    public int getFocusScrollStrategy() {
        return this.mFocusScrollStrategy;
    }

    public int getHorizontalSpacing() {
        return this.mHorizontalSpacing;
    }

    public int getItemAlignmentOffset() {
        return this.mItemAlignment.mMainAxis.getItemAlignmentOffset();
    }

    public float getItemAlignmentOffsetPercent() {
        return this.mItemAlignment.mMainAxis.getItemAlignmentOffsetPercent();
    }

    public int getItemAlignmentViewId() {
        return this.mItemAlignment.mMainAxis.getItemAlignmentViewId();
    }

    public int getNumRows() {
        int i = this.mNumRows;
        return i != 0 ? i : this.mNumRowsRequested;
    }

    public boolean getPruneChild() {
        return (this.mFlag & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int getRowCountForAccessibility(RecyclerView.Recycler recycler, RecyclerView.State state) {
        return super.getRowCountForAccessibility(recycler, state);
    }

    public final int getRowSizeSecondary(int i) {
        int i2 = this.mFixedRowSizeSecondary;
        if (i2 != 0) {
            return i2;
        }
        int[] iArr = this.mRowSizeSecondary;
        if (iArr == null) {
            return 0;
        }
        return iArr[i];
    }

    public int getSelection() {
        return this.mFocusPosition;
    }

    public int getSlideOutDistance() {
        int left;
        int right;
        int top;
        if (this.mOrientation == 1) {
            int i = -getHeight();
            return (getChildCount() <= 0 || (top = getChildAt(0).getTop()) >= 0) ? i : i + top;
        }
        if ((this.mFlag & OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION) != 0) {
            int width = getWidth();
            return (getChildCount() <= 0 || (right = getChildAt(0).getRight()) <= width) ? width : right;
        }
        int i2 = -getWidth();
        return (getChildCount() <= 0 || (left = getChildAt(0).getLeft()) >= 0) ? i2 : i2 + left;
    }

    public int getSubSelection() {
        return 0;
    }

    public String getTag() {
        throw null;
    }

    public int getVerticalSpacing() {
        return this.mVerticalSpacing;
    }

    public int getWindowAlignment() {
        return this.mWindowAlignment.mMainAxis.getWindowAlignment();
    }

    public int getWindowAlignmentOffset() {
        return this.mWindowAlignment.mMainAxis.getWindowAlignmentOffset();
    }

    public float getWindowAlignmentOffsetPercent() {
        return this.mWindowAlignment.mMainAxis.getWindowAlignmentOffsetPercent();
    }

    public final void leaveContext() {
        int i = this.mSaveContextLevel - 1;
        this.mSaveContextLevel = i;
        if (i == 0) {
            this.mRecycler = null;
            this.mState = null;
            this.mPositionDeltaInPreLayout = 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        if (adapter != null) {
            this.mGrid = null;
            this.mRowSizeSecondary = null;
            this.mFlag &= -1025;
            this.mFocusPosition = -1;
            this.mFocusPositionOffset = 0;
            LruCache lruCache = this.mChildrenStates.mChildStates;
            if (lruCache != null) {
                lruCache.trimToSize(-1);
            }
        }
        super.onAdapterChanged(adapter, adapter2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean onAddFocusables(RecyclerView recyclerView, ArrayList arrayList, int i, int i2) {
        if ((this.mFlag & 32768) == 0) {
            if (recyclerView.hasFocus()) {
                int i3 = this.mOrientation;
                recyclerView.findFocus();
                int adapterPositionByView = getAdapterPositionByView(getChildAt(-1));
                View viewFindViewByPosition = adapterPositionByView == -1 ? null : findViewByPosition(adapterPositionByView);
                if (viewFindViewByPosition != null) {
                    viewFindViewByPosition.addFocusables(arrayList, i, i2);
                }
            } else {
                int size = arrayList.size();
                if (this.mFocusScrollStrategy != 0) {
                    WindowAlignment windowAlignment = this.mWindowAlignment;
                    int paddingMin = windowAlignment.mMainAxis.getPaddingMin();
                    int clientSize = windowAlignment.mMainAxis.getClientSize() + paddingMin;
                    int childCount = getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = getChildAt(i4);
                        if (childAt.getVisibility() == 0 && this.mOrientationHelper.getDecoratedStart(childAt) >= paddingMin && this.mOrientationHelper.getDecoratedEnd(childAt) <= clientSize) {
                            childAt.addFocusables(arrayList, i, i2);
                        }
                    }
                    if (arrayList.size() == size) {
                        int childCount2 = getChildCount();
                        for (int i5 = 0; i5 < childCount2; i5++) {
                            View childAt2 = getChildAt(i5);
                            if (childAt2.getVisibility() == 0) {
                                childAt2.addFocusables(arrayList, i, i2);
                            }
                        }
                    }
                } else {
                    View viewFindViewByPosition2 = findViewByPosition(this.mFocusPosition);
                    if (viewFindViewByPosition2 != null) {
                        viewFindViewByPosition2.addFocusables(arrayList, i, i2);
                    }
                }
                if (arrayList.size() == size && recyclerView.isFocusable()) {
                    arrayList.add(recyclerView);
                }
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onInitializeAccessibilityNodeInfo(RecyclerView.Recycler recycler, RecyclerView.State state, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        saveContext(recycler, state);
        int itemCount = state.getItemCount();
        int i = this.mFlag;
        boolean z = (262144 & i) != 0;
        if ((i & 2048) == 0) {
            if (this.mOrientation == 0) {
                accessibilityNodeInfoCompat.addAction(z ? AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_RIGHT : AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_LEFT);
            } else {
                accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_UP);
            }
            accessibilityNodeInfoCompat.setScrollable(true);
        } else if (itemCount > 1) {
            throw null;
        }
        if ((this.mFlag & 4096) == 0) {
            if (this.mOrientation == 0) {
                accessibilityNodeInfoCompat.addAction(z ? AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_LEFT : AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_RIGHT);
            } else {
                accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_DOWN);
            }
            accessibilityNodeInfoCompat.setScrollable(true);
        } else if (itemCount > 1) {
            throw null;
        }
        accessibilityNodeInfoCompat.setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(getRowCountForAccessibility(recycler, state), getColumnCountForAccessibility(recycler, state), getSelectionModeForAccessibility(recycler, state), isLayoutHierarchical(recycler, state)));
        accessibilityNodeInfoCompat.setClassName(GridView.class.getName());
        leaveContext();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onInitializeAccessibilityNodeInfoForItem(RecyclerView.Recycler recycler, RecyclerView.State state, View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        view.getLayoutParams();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final View onInterceptFocusSearch(View view, int i) {
        View viewFindNextFocus;
        View viewFindNextFocus2;
        if ((this.mFlag & 32768) != 0) {
            return view;
        }
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (i == 2 || i == 1) {
            if (canScrollVertically()) {
                viewFindNextFocus = focusFinder.findNextFocus(null, view, i == 2 ? AFConstants.DEVICE_BOND_STATE_NONE : 33);
            } else {
                viewFindNextFocus = null;
            }
            if (canScrollHorizontally()) {
                viewFindNextFocus2 = focusFinder.findNextFocus(null, view, (getLayoutDirection() == 1) ^ (i == 2) ? 66 : 17);
            } else {
                viewFindNextFocus2 = viewFindNextFocus;
            }
        } else {
            viewFindNextFocus2 = focusFinder.findNextFocus(null, view, i);
        }
        viewFindNextFocus2.getClass();
        return viewFindNextFocus2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        LruCache lruCache = this.mChildrenStates.mChildStates;
        if (lruCache != null) {
            lruCache.trimToSize(-1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsChanged(RecyclerView recyclerView) {
        this.mFocusPositionOffset = 0;
        LruCache lruCache = this.mChildrenStates.mChildStates;
        if (lruCache != null) {
            lruCache.trimToSize(-1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        int i4;
        int i5 = this.mFocusPosition;
        if (i5 != -1 && (i4 = this.mFocusPositionOffset) != Integer.MIN_VALUE) {
            int i6 = i5 + i4;
            if (i <= i6 && i6 < i + 1) {
                this.mFocusPositionOffset = (i2 - i) + i4;
            } else if (i < i6 && i2 > i6 - 1) {
                this.mFocusPositionOffset = i4 - 1;
            } else if (i > i6 && i2 < i6) {
                this.mFocusPositionOffset = i4 + 1;
            }
        }
        LruCache lruCache = this.mChildrenStates.mChildStates;
        if (lruCache != null) {
            lruCache.trimToSize(-1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        LruCache lruCache = this.mChildrenStates.mChildStates;
        if (lruCache != null) {
            lruCache.trimToSize(-1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsUpdated(RecyclerView recyclerView, int i, int i2) {
        int i3 = i2 + i;
        while (i < i3) {
            ViewsStateBundle viewsStateBundle = this.mChildrenStates;
            LruCache lruCache = viewsStateBundle.mChildStates;
            if (lruCache != null && lruCache.size() != 0) {
                viewsStateBundle.mChildStates.remove(Integer.toString(i));
            }
            i++;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i;
        if (this.mNumRows != 0 && state.getItemCount() >= 0) {
            if ((this.mFlag & 64) != 0 && getChildCount() > 0) {
                this.mFlag |= 128;
                return;
            }
            int i2 = this.mFlag;
            if ((i2 & 512) == 0) {
                this.mGrid = null;
                this.mRowSizeSecondary = null;
                this.mFlag = i2 & (-1025);
                removeAndRecycleAllViews(recycler);
                return;
            }
            this.mFlag = (i2 & (-4)) | 1;
            saveContext(recycler, state);
            if (state.mInPreLayout) {
                updatePositionDeltaInPreLayout();
                getChildCount();
                this.mFlag &= -4;
                leaveContext();
                return;
            }
            if (state.mRunPredictiveAnimations) {
                this.mPositionToRowInPostLayout.clear();
                if (getChildCount() > 0) {
                    getChildAt(0);
                    throw null;
                }
            }
            if (!isSmoothScrolling()) {
                int i3 = this.mFocusScrollStrategy;
            }
            int i4 = this.mFocusPosition;
            if (i4 != -1 && (i = this.mFocusPositionOffset) != Integer.MIN_VALUE) {
                this.mFocusPosition = i4 + i;
            }
            this.mFocusPositionOffset = 0;
            findViewByPosition(this.mFocusPosition);
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutCompleted(RecyclerView.State state) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onMeasure(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2) {
        int size;
        int size2;
        int mode;
        int paddingLeft;
        int paddingRight;
        int sizeSecondary;
        saveContext(recycler, state);
        if (this.mOrientation == 0) {
            size2 = View.MeasureSpec.getSize(i);
            size = View.MeasureSpec.getSize(i2);
            mode = View.MeasureSpec.getMode(i2);
            paddingLeft = getPaddingTop();
            paddingRight = getPaddingBottom();
        } else {
            size = View.MeasureSpec.getSize(i);
            size2 = View.MeasureSpec.getSize(i2);
            mode = View.MeasureSpec.getMode(i);
            paddingLeft = getPaddingLeft();
            paddingRight = getPaddingRight();
        }
        int i3 = paddingRight + paddingLeft;
        this.mMaxSizeSecondary = size;
        int i4 = this.mRowSizeSecondaryRequested;
        if (i4 == -2) {
            int i5 = this.mNumRowsRequested;
            if (i5 == 0) {
                i5 = 1;
            }
            this.mNumRows = i5;
            this.mFixedRowSizeSecondary = 0;
            int[] iArr = this.mRowSizeSecondary;
            if (iArr == null || iArr.length != i5) {
                this.mRowSizeSecondary = new int[i5];
            }
            if (this.mState.mInPreLayout) {
                updatePositionDeltaInPreLayout();
            }
            processRowSizeSecondary(true);
            if (mode == Integer.MIN_VALUE) {
                size = Math.min(getSizeSecondary() + i3, this.mMaxSizeSecondary);
            } else if (mode == 0) {
                sizeSecondary = getSizeSecondary();
                size = sizeSecondary + i3;
            } else {
                if (mode != 1073741824) {
                    Path$$ExternalSyntheticBUOutline0.m$1("wrong spec");
                    return;
                }
                size = this.mMaxSizeSecondary;
            }
        } else {
            if (mode != Integer.MIN_VALUE) {
                if (mode == 0) {
                    if (i4 == 0) {
                        i4 = size - i3;
                    }
                    this.mFixedRowSizeSecondary = i4;
                    int i6 = this.mNumRowsRequested;
                    if (i6 == 0) {
                        i6 = 1;
                    }
                    this.mNumRows = i6;
                    sizeSecondary = ((i6 - 1) * this.mSpacingSecondary) + (i4 * i6);
                    size = sizeSecondary + i3;
                } else if (mode != 1073741824) {
                    Path$$ExternalSyntheticBUOutline0.m$1("wrong spec");
                    return;
                }
            }
            int i7 = this.mNumRowsRequested;
            if (i7 == 0 && i4 == 0) {
                this.mNumRows = 1;
                this.mFixedRowSizeSecondary = size - i3;
            } else if (i7 == 0) {
                this.mFixedRowSizeSecondary = i4;
                int i8 = this.mSpacingSecondary;
                this.mNumRows = (size + i8) / (i4 + i8);
            } else if (i4 == 0) {
                this.mNumRows = i7;
                this.mFixedRowSizeSecondary = ((size - i3) - ((i7 - 1) * this.mSpacingSecondary)) / i7;
            } else {
                this.mNumRows = i7;
                this.mFixedRowSizeSecondary = i4;
            }
            if (mode == Integer.MIN_VALUE) {
                int i9 = this.mFixedRowSizeSecondary;
                int i10 = this.mNumRows;
                int i11 = ((i10 - 1) * this.mSpacingSecondary) + (i9 * i10) + i3;
                if (i11 < size) {
                    size = i11;
                }
            }
        }
        if (this.mOrientation == 0) {
            setMeasuredDimension(size2, size);
        } else {
            setMeasuredDimension(size, size2);
        }
        leaveContext();
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01b4  */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onRequestChildFocus(androidx.recyclerview.widget.RecyclerView r12, androidx.recyclerview.widget.RecyclerView.State r13, android.view.View r14, android.view.View r15) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.leanback.widget.GridLayoutManager.onRequestChildFocus(androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$State, android.view.View, android.view.View):boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.mFocusPosition = savedState.mIndex;
            this.mFocusPositionOffset = 0;
            Bundle bundle = savedState.mChildStates;
            ViewsStateBundle viewsStateBundle = this.mChildrenStates;
            LruCache lruCache = viewsStateBundle.mChildStates;
            if (lruCache != null && bundle != null) {
                lruCache.trimToSize(-1);
                for (String str : bundle.keySet()) {
                    viewsStateBundle.mChildStates.put(str, bundle.getSparseParcelableArray(str));
                }
            }
            this.mFlag |= 256;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final Parcelable onSaveInstanceState() {
        Bundle bundle;
        SavedState savedState = new SavedState();
        savedState.mChildStates = Bundle.EMPTY;
        savedState.mIndex = getSelection();
        ViewsStateBundle viewsStateBundle = this.mChildrenStates;
        LruCache lruCache = viewsStateBundle.mChildStates;
        if (lruCache == null || lruCache.size() == 0) {
            bundle = null;
        } else {
            Map<Object, Object> mapSnapshot = viewsStateBundle.mChildStates.snapshot();
            bundle = new Bundle();
            for (Map.Entry<Object, Object> entry : mapSnapshot.entrySet()) {
                bundle.putSparseParcelableArray((String) entry.getKey(), (SparseArray) entry.getValue());
            }
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int adapterPositionByView = getAdapterPositionByView(childAt);
            if (adapterPositionByView != -1 && viewsStateBundle.mSavePolicy != 0) {
                String string = Integer.toString(adapterPositionByView);
                SparseArray<Parcelable> sparseArray = new SparseArray<>();
                childAt.saveHierarchyState(sparseArray);
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putSparseParcelableArray(string, sparseArray);
            }
        }
        savedState.mChildStates = bundle;
        return savedState;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0046  */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean performAccessibilityAction(androidx.recyclerview.widget.RecyclerView.Recycler r5, androidx.recyclerview.widget.RecyclerView.State r6, int r7, android.os.Bundle r8) {
        /*
            r4 = this;
            int r8 = r4.mFlag
            r0 = 131072(0x20000, float:1.83671E-40)
            r8 = r8 & r0
            r0 = 1
            if (r8 == 0) goto L82
            r4.saveContext(r5, r6)
            int r5 = r4.mFlag
            r8 = 262144(0x40000, float:3.67342E-40)
            r5 = r5 & r8
            r8 = 0
            if (r5 == 0) goto L15
            r5 = r0
            goto L16
        L15:
            r5 = r8
        L16:
            int r1 = r4.mOrientation
            r2 = 8192(0x2000, float:1.148E-41)
            r3 = 4096(0x1000, float:5.74E-42)
            if (r1 != 0) goto L34
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r1 = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_LEFT
            int r1 = r1.getId()
            if (r7 != r1) goto L29
            if (r5 == 0) goto L3c
            goto L46
        L29:
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r1 = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_RIGHT
            int r1 = r1.getId()
            if (r7 != r1) goto L47
            if (r5 == 0) goto L46
            goto L3c
        L34:
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r5 = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_UP
            int r5 = r5.getId()
            if (r7 != r5) goto L3e
        L3c:
            r7 = r2
            goto L47
        L3e:
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r5 = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_DOWN
            int r5 = r5.getId()
            if (r7 != r5) goto L47
        L46:
            r7 = r3
        L47:
            int r5 = r4.mFocusPosition
            if (r5 != 0) goto L4f
            if (r7 != r2) goto L4f
            r1 = r0
            goto L50
        L4f:
            r1 = r8
        L50:
            int r6 = r6.getItemCount()
            int r6 = r6 - r0
            if (r5 != r6) goto L5a
            if (r7 != r3) goto L5a
            r8 = r0
        L5a:
            r5 = 0
            if (r1 != 0) goto L7e
            if (r8 != 0) goto L7e
            if (r7 == r3) goto L70
            if (r7 == r2) goto L64
            goto L79
        L64:
            int r6 = r4.getItemCount()
            if (r6 != 0) goto L6f
            r5 = -1
            r4.processSelectionMoves(r5)
            goto L79
        L6f:
            throw r5
        L70:
            int r6 = r4.getItemCount()
            if (r6 != 0) goto L7d
            r4.processSelectionMoves(r0)
        L79:
            r4.leaveContext()
            return r0
        L7d:
            throw r5
        L7e:
            android.view.accessibility.AccessibilityEvent.obtain(r3)
            throw r5
        L82:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.leanback.widget.GridLayoutManager.performAccessibilityAction(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State, int, android.os.Bundle):boolean");
    }

    public final void processRowSizeSecondary(boolean z) {
        int decoratedMeasuredWidth;
        int i;
        int childMeasureSpec;
        int childMeasureSpec2;
        if (this.mFixedRowSizeSecondary != 0 || this.mRowSizeSecondary == null) {
            return;
        }
        CircularIntArray circularIntArray = null;
        if (this.mNumRows > 0) {
            int i2 = -1;
            for (int i3 = 0; i3 < 0; i3 += 2) {
                int i4 = circularIntArray.get(i3 + 1);
                for (int i5 = circularIntArray.get(i3); i5 <= i4; i5++) {
                    View viewFindViewByPosition = findViewByPosition(i5 - this.mPositionDeltaInPreLayout);
                    if (viewFindViewByPosition != null) {
                        if (z) {
                            LayoutParams layoutParams = (LayoutParams) viewFindViewByPosition.getLayoutParams();
                            Rect rect = sTempRect;
                            calculateItemDecorationsForChild(viewFindViewByPosition, rect);
                            int i6 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + rect.left + rect.right;
                            int i7 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + rect.top + rect.bottom;
                            int iMakeMeasureSpec = this.mRowSizeSecondaryRequested == -2 ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec(this.mSpacingSecondary * (-1), 1073741824);
                            if (this.mOrientation == 0) {
                                childMeasureSpec = ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(0, 0), i6, ((ViewGroup.MarginLayoutParams) layoutParams).width);
                                childMeasureSpec2 = ViewGroup.getChildMeasureSpec(iMakeMeasureSpec, i7, ((ViewGroup.MarginLayoutParams) layoutParams).height);
                            } else {
                                int childMeasureSpec3 = ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(0, 0), i7, ((ViewGroup.MarginLayoutParams) layoutParams).height);
                                childMeasureSpec = ViewGroup.getChildMeasureSpec(iMakeMeasureSpec, i6, ((ViewGroup.MarginLayoutParams) layoutParams).width);
                                childMeasureSpec2 = childMeasureSpec3;
                            }
                            viewFindViewByPosition.measure(childMeasureSpec, childMeasureSpec2);
                        }
                        if (this.mOrientation == 0) {
                            LayoutParams layoutParams2 = (LayoutParams) viewFindViewByPosition.getLayoutParams();
                            decoratedMeasuredWidth = getDecoratedMeasuredHeight(viewFindViewByPosition) + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
                            i = ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                        } else {
                            LayoutParams layoutParams3 = (LayoutParams) viewFindViewByPosition.getLayoutParams();
                            decoratedMeasuredWidth = getDecoratedMeasuredWidth(viewFindViewByPosition) + ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin;
                            i = ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin;
                        }
                        int i8 = decoratedMeasuredWidth + i;
                        if (i8 > i2) {
                            i2 = i8;
                        }
                    }
                }
            }
            this.mState.getItemCount();
            throw null;
        }
    }

    public final void processSelectionMoves(int i) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void removeAndRecycleAllViews(RecyclerView.Recycler recycler) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            removeAndRecycleViewAt(childCount, recycler);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z) {
        return false;
    }

    public final void saveContext(RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i = this.mSaveContextLevel;
        if (i == 0) {
            this.mRecycler = recycler;
            this.mState = state;
            this.mPositionDeltaInPreLayout = 0;
        }
        this.mSaveContextLevel = i + 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0031 A[PHI: r0
  0x0031: PHI (r0v6 int) = (r0v5 int), (r0v8 int) binds: [B:18:0x002f, B:11:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int scrollDirectionPrimary(int r12) {
        /*
            Method dump skipped, instructions count: 463
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.leanback.widget.GridLayoutManager.scrollDirectionPrimary(int):int");
    }

    public final void scrollDirectionSecondary(int i) {
        if (i == 0) {
            return;
        }
        int i2 = -i;
        int childCount = getChildCount();
        int i3 = 0;
        if (this.mOrientation == 0) {
            while (i3 < childCount) {
                getChildAt(i3).offsetTopAndBottom(i2);
                i3++;
            }
        } else {
            while (i3 < childCount) {
                getChildAt(i3).offsetLeftAndRight(i2);
                i3++;
            }
        }
        this.mScrollOffsetSecondary += i;
        WindowAlignment.Axis axis = this.mWindowAlignment.mSecondAxis;
        int paddingMin = axis.getPaddingMin() - this.mScrollOffsetSecondary;
        int sizeSecondary = getSizeSecondary() + paddingMin;
        axis.updateMinMax(paddingMin, sizeSecondary, paddingMin, sizeSecondary);
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void scrollToPosition(int i) {
        setSelection(i, false);
    }

    public final void scrollToSelection(int i, boolean z) {
        findViewByPosition(i);
        boolean zIsSmoothScrolling = isSmoothScrolling();
        if (!zIsSmoothScrolling) {
            throw null;
        }
        int i2 = this.mFlag;
        if ((i2 & 512) == 0 || (i2 & 64) != 0) {
            this.mFocusPosition = i;
            this.mFocusPositionOffset = Integer.MIN_VALUE;
        } else {
            if (!z && !zIsSmoothScrolling) {
                throw null;
            }
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return 0;
    }

    public void setChildrenVisibility(int i) {
        this.mChildVisibility = i;
        if (i != -1) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                getChildAt(i2).setVisibility(this.mChildVisibility);
            }
        }
    }

    public void setExtraLayoutSpace(int i) {
        int i2 = this.mExtraLayoutSpace;
        if (i2 == i) {
            return;
        }
        if (i2 < 0) {
            Path$$ExternalSyntheticBUOutline0.m("ExtraLayoutSpace must >= 0");
        } else {
            this.mExtraLayoutSpace = i;
            requestLayout();
        }
    }

    public void setFocusScrollStrategy(int i) {
        this.mFocusScrollStrategy = i;
    }

    public void setFocusSearchDisabled(boolean z) {
        this.mFlag = (z ? 32768 : 0) | (this.mFlag & (-32769));
    }

    public void setGravity(int i) {
    }

    public void setGridView(BaseGridView baseGridView) {
        this.mGrid = null;
    }

    public void setHorizontalSpacing(int i) {
        if (this.mOrientation == 0) {
            this.mHorizontalSpacing = i;
        } else {
            this.mHorizontalSpacing = i;
            this.mSpacingSecondary = i;
        }
    }

    public void setItemAlignmentOffset(int i) {
        this.mItemAlignment.mMainAxis.setItemAlignmentOffset(i);
        updateChildAlignments();
    }

    public void setItemAlignmentOffsetPercent(float f) {
        this.mItemAlignment.mMainAxis.setItemAlignmentOffsetPercent(f);
        updateChildAlignments();
    }

    public void setItemAlignmentOffsetWithPadding(boolean z) {
        this.mItemAlignment.mMainAxis.setItemAlignmentOffsetWithPadding(z);
        updateChildAlignments();
    }

    public void setItemAlignmentViewId(int i) {
        this.mItemAlignment.mMainAxis.setItemAlignmentViewId(i);
        updateChildAlignments();
    }

    public void setItemSpacing(int i) {
        this.mHorizontalSpacing = i;
        this.mVerticalSpacing = i;
        this.mSpacingSecondary = i;
    }

    public void setLayoutEnabled(boolean z) {
        int i = this.mFlag;
        if (((i & 512) != 0) != z) {
            this.mFlag = (i & (-513)) | (z ? 512 : 0);
            requestLayout();
        }
    }

    public void setNumRows(int i) {
        if (i >= 0) {
            this.mNumRowsRequested = i;
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1();
        }
    }

    public void setOnChildLaidOutListener(OnChildLaidOutListener onChildLaidOutListener) {
    }

    public void setOnChildSelectedListener(OnChildSelectedListener onChildSelectedListener) {
    }

    public void setOnChildViewHolderSelectedListener(OnChildViewHolderSelectedListener onChildViewHolderSelectedListener) {
    }

    public void setOrientation(int i) {
        if (i == 0 || i == 1) {
            this.mOrientation = i;
            this.mOrientationHelper = OrientationHelper.createOrientationHelper(this, i);
            this.mWindowAlignment.setOrientation(i);
            this.mItemAlignment.setOrientation(i);
            this.mFlag |= 256;
        }
    }

    public void setPruneChild(boolean z) {
        int i = this.mFlag;
        int i2 = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        if (((i & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0) != z) {
            int i3 = i & (-65537);
            if (!z) {
                i2 = 0;
            }
            this.mFlag = i3 | i2;
            if (z) {
                requestLayout();
            }
        }
    }

    public void setRowHeight(int i) {
        if (i >= 0 || i == -2) {
            this.mRowSizeSecondaryRequested = i;
        } else {
            Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Invalid row height: "));
        }
    }

    public void setScrollEnabled(boolean z) {
        int i;
        int i2 = this.mFlag;
        if (((i2 & 131072) != 0) != z) {
            int i3 = (i2 & (-131073)) | (z ? 131072 : 0);
            this.mFlag = i3;
            if ((i3 & 131072) == 0 || this.mFocusScrollStrategy != 0 || (i = this.mFocusPosition) == -1) {
                return;
            }
            scrollToSelection(i, true);
        }
    }

    public final void setSelection(int i, boolean z) {
        if (this.mFocusPosition == i || i == -1) {
            return;
        }
        scrollToSelection(i, z);
    }

    public void setSelectionSmooth(int i) {
        setSelection(i, true);
    }

    public void setVerticalSpacing(int i) {
        if (this.mOrientation == 1) {
            this.mVerticalSpacing = i;
        } else {
            this.mVerticalSpacing = i;
            this.mSpacingSecondary = i;
        }
    }

    public void setWindowAlignment(int i) {
        this.mWindowAlignment.mMainAxis.setWindowAlignment(i);
    }

    public void setWindowAlignmentOffset(int i) {
        this.mWindowAlignment.mMainAxis.setWindowAlignmentOffset(i);
    }

    public void setWindowAlignmentOffsetPercent(float f) {
        this.mWindowAlignment.mMainAxis.setWindowAlignmentOffsetPercent(f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        setSelection(i, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void startSmoothScroll(RecyclerView.SmoothScroller smoothScroller) {
        super.startSmoothScroll(smoothScroller);
        smoothScroller.isRunning();
        this.mCurrentSmoothScroller = (GridLinearSmoothScroller) smoothScroller;
    }

    public final void updateChildAlignments() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            layoutParams.getItemAlignmentFacet();
            ItemAlignment itemAlignment = this.mItemAlignment;
            ItemAlignment.Axis axis = itemAlignment.horizontal;
            layoutParams.setAlignX(ItemAlignmentFacetHelper.getAlignmentPosition(childAt, axis, axis.mOrientation));
            ItemAlignment.Axis axis2 = itemAlignment.vertical;
            layoutParams.setAlignY(ItemAlignmentFacetHelper.getAlignmentPosition(childAt, axis2, axis2.mOrientation));
        }
    }

    public final void updatePositionDeltaInPreLayout() {
        if (getChildCount() <= 0) {
            this.mPositionDeltaInPreLayout = 0;
        } else {
            this.mPositionDeltaInPreLayout = this.mGrid.getFirstVisibleIndex() - ((LayoutParams) getChildAt(0).getLayoutParams()).getViewLayoutPosition();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }
}
