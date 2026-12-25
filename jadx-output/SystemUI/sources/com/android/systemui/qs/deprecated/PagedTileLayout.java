package com.android.systemui.qs.deprecated;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Scroller;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.R;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.qs.QSTileView;
import com.android.systemui.qs.QSEvent;
import com.android.systemui.qs.QSEvents;
import com.android.systemui.qs.deprecated.QSPanel;
import com.android.systemui.qs.deprecated.QSPanelControllerBase;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.util.JankUtils;
import com.coui.appcompat.indicator.COUIPageIndicator;
import com.oplus.systemui.qs.OplusQSAnimator;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.PerformanceUtils;
import com.oplusos.systemui.qs.util.QsStatisticUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class PagedTileLayout extends ViewPager implements QSPanel.QSTileLayout {
    public static final PagedTileLayout$$ExternalSyntheticLambda1 SCROLL_CUBIC = new PagedTileLayout$$ExternalSyntheticLambda1();
    public final AnonymousClass3 mAdapter;
    public int mCompensationHeight;
    public boolean mDistributeTiles;
    public int mLastCompensationHeight;
    public float mLastExpansion;
    public int mLastMaxHeight;
    public int mLastPageToRestore;
    public int mLayoutDirection;
    public int mLayoutOrientation;
    public boolean mListening;
    public QSLogger mLogger;
    public int mMaxColumns;
    public int mMinRows;
    public final AnonymousClass2 mOnPageChangeListener;
    public COUIPageIndicator mPageIndicator;
    public PageListener mPageListener;
    public int mPageToRestore;
    public final ArrayList mPages;
    public int mPosition;
    Scroller mScroller;
    public final ArrayList mTiles;
    public final UiEventLogger mUiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.deprecated.PagedTileLayout$2, reason: invalid class name */
    public final class AnonymousClass2 implements ViewPager.OnPageChangeListener {
        public int mCurrentScrollState;
        public boolean mIsScrollJankTraceBegin;
        public /* synthetic */ PagedTileLayout this$0;

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrollStateChanged(int i) {
            if (i != this.mCurrentScrollState && i == 0) {
                JankUtils.gfxSceneEnd(this.this$0.getContext(), 20);
                Trace.asyncTraceEnd(8L, "QS_scroll", System.identityHashCode(this));
                InteractionJankMonitor.getInstance().end(6);
                this.mIsScrollJankTraceBegin = false;
            }
            this.mCurrentScrollState = i;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrolled(int i, float f, int i2) {
            PagedTileLayout pagedTileLayout = this.this$0;
            if (!this.mIsScrollJankTraceBegin && this.mCurrentScrollState == 1) {
                JankUtils.callGcSupression(800);
                JankUtils.gfxSceneBegin(pagedTileLayout.getContext(), 20, JankUtils.LOCKPATTERN_QS_SCROLL_DESC, 0L, 4L, false);
                Trace.asyncTraceBegin(8L, "QS_scroll", System.identityHashCode(this));
                PerformanceUtils.notifySFAnimating(400);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                    Log.d("SystemUi--Common", "PerformanceUtils-->PagedTileLayout notifySFAnimating done");
                }
                InteractionJankMonitor.getInstance().begin(pagedTileLayout, 6);
                this.mIsScrollJankTraceBegin = true;
            }
            if (pagedTileLayout.mPageIndicator == null) {
                return;
            }
            PagedTileLayout$$ExternalSyntheticLambda1 pagedTileLayout$$ExternalSyntheticLambda1 = PagedTileLayout.SCROLL_CUBIC;
            PagedTileLayout$2$$ExternalSyntheticOutline0.m(i, "mOnPageChangeListener.onPageScrolled: position=", LogUtil.TAG_QS, "PagedTileLayout");
            try {
                pagedTileLayout.mPageIndicator.setCurrentPosition(f, i);
                pagedTileLayout.mPosition = i;
            } catch (NullPointerException unused) {
                PagedTileLayout$$ExternalSyntheticLambda1 pagedTileLayout$$ExternalSyntheticLambda12 = PagedTileLayout.SCROLL_CUBIC;
                LogUtil.w(LogUtil.TAG_QS, "PagedTileLayout", "mOnPageChangeListener.onPageScrolled NullPointerException");
            }
            if (f == 0.0f && i2 == 0) {
                COUIPageIndicator cOUIPageIndicator = pagedTileLayout.mPageIndicator;
                PagedTileLayout$$ExternalSyntheticLambda0 pagedTileLayout$$ExternalSyntheticLambda0 = new PagedTileLayout$$ExternalSyntheticLambda0(2);
                pagedTileLayout$$ExternalSyntheticLambda0.f$0 = this;
                pagedTileLayout$$ExternalSyntheticLambda0.f$1 = i;
                VarHandle.storeStoreFence();
                cOUIPageIndicator.post(pagedTileLayout$$ExternalSyntheticLambda0);
            }
            if (pagedTileLayout.mPageListener != null) {
                if (pagedTileLayout.isLayoutRtl()) {
                    i = (pagedTileLayout.mPages.size() - 1) - i;
                }
                ((OplusQSAnimator) pagedTileLayout.mPageListener).onPageChanged(i2 == 0 && i == 0);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageSelected(int i) {
            PagedTileLayout pagedTileLayout = this.this$0;
            PagedTileLayout$$ExternalSyntheticLambda1 pagedTileLayout$$ExternalSyntheticLambda1 = PagedTileLayout.SCROLL_CUBIC;
            pagedTileLayout.updateSelected();
            if (pagedTileLayout.mPageIndicator == null) {
                return;
            }
            PagedTileLayout$2$$ExternalSyntheticOutline0.m(i, "mOnPageChangeListener.onPageSelected:", LogUtil.TAG_QS, "PagedTileLayout");
            try {
                pagedTileLayout.mPageIndicator.mModel.mAccessCurrentIndex = i;
                pagedTileLayout.mPosition = i;
            } catch (NullPointerException unused) {
                PagedTileLayout$$ExternalSyntheticLambda1 pagedTileLayout$$ExternalSyntheticLambda12 = PagedTileLayout.SCROLL_CUBIC;
                LogUtil.w(LogUtil.TAG_QS, "PagedTileLayout", "mOnPageChangeListener.onPageSelected NullPointerException");
            }
            if (pagedTileLayout.mPageListener != null) {
                if (pagedTileLayout.isLayoutRtl()) {
                    i = (pagedTileLayout.mPages.size() - 1) - i;
                }
                ((OplusQSAnimator) pagedTileLayout.mPageListener).onPageChanged(i == 0);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.deprecated.PagedTileLayout$3, reason: invalid class name */
    public final class AnonymousClass3 extends PagerAdapter {
        public /* synthetic */ PagedTileLayout this$0;

        @Override // androidx.viewpager.widget.PagerAdapter
        public final void destroyItem(ViewPager viewPager, int i, Object obj) {
            PagedTileLayout pagedTileLayout = this.this$0;
            pagedTileLayout.mLogger.d("Destantiating page at", Integer.valueOf(i));
            viewPager.removeView((View) obj);
            pagedTileLayout.updateListening();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.this$0.mPages.size();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface PageListener {
    }

    public PagedTileLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mTiles = new ArrayList();
        this.mPages = new ArrayList();
        this.mDistributeTiles = false;
        this.mPageToRestore = -1;
        this.mLastPageToRestore = -1;
        this.mPosition = 0;
        this.mUiEventLogger = QSEvents.INSTANCE.getQsUiEventsLogger();
        this.mMinRows = 1;
        this.mMaxColumns = 100;
        ActivityManager.isRunningInTestHarness();
        this.mLastMaxHeight = -1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.mCurrentScrollState = 0;
        anonymousClass2.mIsScrollJankTraceBegin = false;
        VarHandle.storeStoreFence();
        this.mOnPageChangeListener = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        anonymousClass3.mObservable = new DataSetObservable();
        VarHandle.storeStoreFence();
        this.mAdapter = anonymousClass3;
        this.mScroller = new Scroller(context, SCROLL_CUBIC);
        setAdapter(anonymousClass3);
        setOnPageChangeListener(anonymousClass2);
        this.mLayoutOrientation = getResources().getConfiguration().orientation;
        this.mLayoutDirection = getLayoutDirection();
    }

    private int getCurrentPageNumber() {
        boolean zIsLayoutRtl = isLayoutRtl();
        int currentItem = getCurrentItem();
        return zIsLayoutRtl ? (this.mPages.size() - 1) - currentItem : currentItem;
    }

    @Override // com.android.systemui.qs.deprecated.QSPanel.QSTileLayout
    public final void addTile(QSPanelControllerBase.TileRecord tileRecord) {
        this.mTiles.add(tileRecord);
        forceTilesRedistribution("adding new tile");
        requestLayout();
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final void computeScroll() {
        if (!this.mScroller.isFinished() && this.mScroller.computeScrollOffset()) {
            if (!this.mFakeDragging && !this.mIsBeingDragged) {
                this.mFakeDragging = true;
                setScrollState(1);
                this.mLastMotionX = 0.0f;
                this.mInitialMotionX = 0.0f;
                VelocityTracker velocityTracker = this.mVelocityTracker;
                if (velocityTracker == null) {
                    this.mVelocityTracker = VelocityTracker.obtain();
                } else {
                    velocityTracker.clear();
                }
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, 0.0f, 0.0f, 0);
                this.mVelocityTracker.addMovement(motionEventObtain);
                motionEventObtain.recycle();
                this.mFakeDragBeginTime = jUptimeMillis;
            }
            try {
                super.fakeDragBy(getScrollX() - this.mScroller.getCurrX());
                postInvalidateOnAnimation();
            } catch (NullPointerException e) {
                this.mLogger.logException("FakeDragBy called before begin", e);
                int size = this.mPages.size() - 1;
                PagedTileLayout$$ExternalSyntheticLambda0 pagedTileLayout$$ExternalSyntheticLambda0 = new PagedTileLayout$$ExternalSyntheticLambda0(0);
                pagedTileLayout$$ExternalSyntheticLambda0.f$0 = this;
                pagedTileLayout$$ExternalSyntheticLambda0.f$1 = size;
                VarHandle.storeStoreFence();
                post(pagedTileLayout$$ExternalSyntheticLambda0);
            }
        } else if (this.mFakeDragging) {
            try {
                super.endFakeDrag();
            } catch (NullPointerException e2) {
                this.mLogger.logException("endFakeDrag called without velocityTracker", e2);
            }
            setOffscreenPageLimit(1);
        }
        super.computeScroll();
    }

    public final TileLayout createTileLayout() {
        TileLayout tileLayout = (TileLayout) LayoutInflater.from(getContext()).inflate(R.layout.qs_paged_page, (ViewGroup) this, false);
        tileLayout.setMinRows(this.mMinRows);
        tileLayout.setMaxColumns(this.mMaxColumns);
        tileLayout.setSelected(false);
        tileLayout.setSquishinessFraction(this.mPages.isEmpty() ? 1.0f : ((TileLayout) this.mPages.get(0)).getSquishinessFraction());
        return tileLayout;
    }

    public final void forceTilesRedistribution(String str) {
        this.mLogger.d("forcing tile redistribution across pages, reason", str);
        this.mDistributeTiles = true;
    }

    public int getColumnCount() {
        if (this.mPages.size() == 0) {
            return 0;
        }
        return ((TileLayout) this.mPages.get(0)).mColumns;
    }

    @Override // com.android.systemui.qs.deprecated.QSPanel.QSTileLayout
    public int getMaxColumns() {
        return this.mMaxColumns;
    }

    public int getMaxNumInFirstPage() {
        if (this.mPages.isEmpty()) {
            return 0;
        }
        return ((TileLayout) this.mPages.get(0)).mRecords.size();
    }

    @Override // com.android.systemui.qs.deprecated.QSPanel.QSTileLayout
    public int getMinRows() {
        return this.mMinRows;
    }

    public int getNumPages() {
        int size = this.mTiles.size();
        TileLayout tileLayout = (TileLayout) this.mPages.get(0);
        int iMax = Math.max(size / Math.max(tileLayout.mColumns * tileLayout.mRows, 1), 1);
        TileLayout tileLayout2 = (TileLayout) this.mPages.get(0);
        return size > Math.max(tileLayout2.mColumns * tileLayout2.mRows, 1) * iMax ? iMax + 1 : iMax;
    }

    public int getNumTilesFirstPage() {
        if (this.mPages.size() == 0) {
            return 0;
        }
        return ((TileLayout) this.mPages.get(0)).mRecords.size();
    }

    @Override // com.android.systemui.qs.deprecated.QSPanel.QSTileLayout
    public int getNumVisibleTiles() {
        if (this.mPages.size() == 0) {
            return 0;
        }
        return ((TileLayout) this.mPages.get(getCurrentPageNumber())).mRecords.size();
    }

    @Override // com.android.systemui.qs.deprecated.QSPanel.QSTileLayout
    public int getTilesHeight() {
        TileLayout tileLayout = (TileLayout) this.mPages.get(0);
        if (tileLayout == null) {
            return 0;
        }
        return getPaddingTop() + tileLayout.getTilesHeight();
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // com.android.systemui.qs.deprecated.QSPanel.QSTileLayout
    public final boolean needUpdateResources() {
        if (this.mPages.size() == 0) {
            return false;
        }
        return ((TileLayout) this.mPages.get(0)).needUpdateResources();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int size = this.mPages.size();
        for (int i = 0; i < size; i++) {
            View view = (View) this.mPages.get(i);
            if (view.getParent() == null) {
                view.dispatchConfigurationChanged(configuration);
            }
        }
        int i2 = this.mLayoutOrientation;
        int i3 = configuration.orientation;
        if (i2 == i3) {
            this.mLogger.d("Orientation didn't change, tiles might be not redistributed, new config", configuration);
            return;
        }
        this.mLayoutOrientation = i3;
        forceTilesRedistribution("orientation changed to " + this.mLayoutOrientation);
        setCurrentItem(0, false);
        this.mPageToRestore = 0;
        this.mLastPageToRestore = 0;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        setCurrentItem(0, false);
        super.onFinishInflate();
        this.mPages.add(createTileLayout());
        AnonymousClass3 anonymousClass3 = this.mAdapter;
        synchronized (anonymousClass3) {
            try {
                DataSetObserver dataSetObserver = anonymousClass3.mViewPagerObserver;
                if (dataSetObserver != null) {
                    dataSetObserver.onChanged();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        anonymousClass3.mObservable.notifyChanged();
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f;
        float axisValue;
        if ((motionEvent.getSource() & 2) != 0 && motionEvent.getAction() == 8) {
            if ((motionEvent.getMetaState() & 1) != 0) {
                axisValue = motionEvent.getAxisValue(9);
                f = 0.0f;
            } else {
                f = -motionEvent.getAxisValue(9);
                axisValue = motionEvent.getAxisValue(10);
            }
            if (axisValue != 0.0f || f != 0.0f) {
                int width = 0;
                boolean z = !isLayoutRtl() ? !(axisValue > 0.0f || f > 0.0f) : !(axisValue < 0.0f || f < 0.0f);
                if (this.mScroller.isFinished()) {
                    if (!z && getCurrentItem() != 0) {
                        width = -getWidth();
                    } else if (z && getCurrentItem() != this.mPages.size() - 1) {
                        width = getWidth();
                    }
                    int i = width;
                    if (i != 0) {
                        this.mScroller.startScroll(getScrollX(), getScrollY(), i, 0, 300);
                        postInvalidateOnAnimation();
                    }
                }
                return true;
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        AnonymousClass3 anonymousClass3 = this.mAdapter;
        if (anonymousClass3 == null || anonymousClass3.getCount() <= 0) {
            return;
        }
        accessibilityEvent.setItemCount(this.mAdapter.getCount());
        accessibilityEvent.setFromIndex(getCurrentPageNumber());
        accessibilityEvent.setToIndex(getCurrentPageNumber());
    }

    public final void onInitializeAccessibilityNodeInfoInternal(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfoInternal(accessibilityNodeInfo);
        if (getCurrentItem() != 0) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT);
        }
        if (getCurrentItem() != this.mPages.size() - 1) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (((TileLayout) this.mPages.get(0)).getParent() == null) {
            ((TileLayout) this.mPages.get(0)).layout(i, i2, i3, i4);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = this.mTiles.size();
        if (this.mDistributeTiles || this.mLastMaxHeight != View.MeasureSpec.getSize(i2) || this.mLastCompensationHeight != this.mCompensationHeight) {
            int size2 = View.MeasureSpec.getSize(i2);
            this.mLastMaxHeight = size2;
            int i3 = this.mCompensationHeight;
            this.mLastCompensationHeight = i3;
            int i4 = size2 - i3;
            TileLayout tileLayout = (TileLayout) this.mPages.get(0);
            tileLayout.getClass();
            int size3 = View.MeasureSpec.getSize(i4) + tileLayout.mCellMarginVertical;
            int i5 = tileLayout.mRows;
            tileLayout.mRows = size3 / (tileLayout.getCellHeight() + tileLayout.mCellMarginVertical);
            QsStatisticUtil.getTileInfoData().setQsTilesRows(tileLayout.mRows);
            int i6 = tileLayout.mRows;
            int i7 = tileLayout.mMinRows;
            if (i6 < i7) {
                tileLayout.mRows = i7;
            } else {
                int i8 = tileLayout.mMaxAllowedRows;
                if (i6 >= i8) {
                    tileLayout.mRows = i8;
                }
            }
            int i9 = tileLayout.mRows;
            int i10 = tileLayout.mColumns;
            int i11 = 1;
            int i12 = ((size + i10) - 1) / i10;
            if (i9 > i12) {
                tileLayout.mRows = i12;
            }
            boolean z = i5 != tileLayout.mRows;
            if (z) {
                this.mPageToRestore = this.mLastPageToRestore;
            }
            if (z || this.mDistributeTiles) {
                this.mDistributeTiles = false;
                int numPages = getNumPages();
                int size4 = this.mPages.size();
                for (int i13 = 0; i13 < size4; i13++) {
                    ((TileLayout) this.mPages.get(i13)).removeAllViews();
                }
                COUIPageIndicator cOUIPageIndicator = this.mPageIndicator;
                if (cOUIPageIndicator != null) {
                    PagedTileLayout$$ExternalSyntheticLambda0 pagedTileLayout$$ExternalSyntheticLambda0 = new PagedTileLayout$$ExternalSyntheticLambda0(i11);
                    pagedTileLayout$$ExternalSyntheticLambda0.f$0 = this;
                    pagedTileLayout$$ExternalSyntheticLambda0.f$1 = numPages;
                    VarHandle.storeStoreFence();
                    cOUIPageIndicator.post(pagedTileLayout$$ExternalSyntheticLambda0);
                }
                if (size4 != numPages) {
                    if (LogUtil.getNormalDebug()) {
                        MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(numPages, "emptyAndInflateOrRemovePages: numPages=", LogUtil.TAG_QS, "PagedTileLayout");
                    }
                    while (this.mPages.size() < numPages) {
                        this.mLogger.d("Adding new page");
                        this.mPages.add(createTileLayout());
                    }
                    while (this.mPages.size() > numPages) {
                        this.mLogger.d("Removing page");
                        ArrayList arrayList = this.mPages;
                        arrayList.remove(arrayList.size() - 1);
                    }
                    setAdapter(this.mAdapter);
                    AnonymousClass3 anonymousClass3 = this.mAdapter;
                    synchronized (anonymousClass3) {
                        try {
                            DataSetObserver dataSetObserver = anonymousClass3.mViewPagerObserver;
                            if (dataSetObserver != null) {
                                dataSetObserver.onChanged();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    anonymousClass3.mObservable.notifyChanged();
                    int i14 = this.mPageToRestore;
                    if (i14 != -1) {
                        setCurrentItem(i14, false);
                        this.mPageToRestore = -1;
                    } else if (isLayoutRtl()) {
                        setCurrentItem(0, false);
                    }
                }
                TileLayout tileLayout2 = (TileLayout) this.mPages.get(0);
                int iMax = Math.max(tileLayout2.mColumns * tileLayout2.mRows, 1);
                int size5 = this.mTiles.size();
                this.mLogger.logTileDistributionInProgress(iMax, size5);
                int i15 = 0;
                int i16 = 0;
                while (true) {
                    if (i15 >= size5) {
                        break;
                    }
                    QSPanelControllerBase.TileRecord tileRecord = (QSPanelControllerBase.TileRecord) this.mTiles.get(i15);
                    if (((TileLayout) this.mPages.get(i16)).mRecords.size() == iMax) {
                        i16++;
                    }
                    this.mLogger.logTileDistributed(tileRecord.tile.getClass().getSimpleName(), i16);
                    int size6 = this.mPages.size();
                    ArrayList arrayList2 = this.mPages;
                    if (i16 >= size6) {
                        LogUtil.e(LogUtil.TAG_QS, "PagedTileLayout", "IndexOutOfBounds mPages.size() = " + arrayList2.size() + "totalTilesCount = " + size5 + " mMaxColumns = " + this.mMaxColumns + "mMinRows = " + this.mMinRows);
                        break;
                    }
                    ((TileLayout) arrayList2.get(i16)).addTile(tileRecord);
                    i15++;
                }
            }
            int i17 = ((TileLayout) this.mPages.get(0)).mRows;
            for (int i18 = 0; i18 < this.mPages.size(); i18++) {
                ((TileLayout) this.mPages.get(i18)).mRows = i17;
            }
        }
        super.onMeasure(i, i2);
        int childCount = getChildCount();
        int i19 = 0;
        for (int i20 = 0; i20 < childCount; i20++) {
            int measuredHeight = getChildAt(i20).getMeasuredHeight();
            if (measuredHeight > i19) {
                i19 = measuredHeight;
            }
        }
        if (((TileLayout) this.mPages.get(0)).getParent() == null) {
            ((TileLayout) this.mPages.get(0)).measure(i, i2);
            int measuredHeight2 = ((TileLayout) this.mPages.get(0)).getMeasuredHeight();
            if (measuredHeight2 > i19) {
                i19 = measuredHeight2;
            }
        }
        setMeasuredDimension(getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + i19);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        boolean z = this.mLayoutDirection == 1;
        getCurrentItem();
        if (z) {
            this.mPages.size();
        }
        super.onRtlPropertiesChanged(i);
        if (this.mLayoutDirection != i) {
            this.mLayoutDirection = i;
            setAdapter(this.mAdapter);
            setCurrentItem(0, false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
    
        r5 = 4096;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean performAccessibilityAction(int r5, android.os.Bundle r6) {
        /*
            r4 = this;
            android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction r0 = android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT
            int r0 = r0.getId()
            android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction r1 = android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT
            int r1 = r1.getId()
            r2 = 4096(0x1000, float:5.74E-42)
            r3 = 8192(0x2000, float:1.148E-41)
            if (r5 == r0) goto L14
            if (r5 != r1) goto L23
        L14:
            boolean r1 = r4.isLayoutRtl()
            if (r1 != 0) goto L20
            if (r5 != r0) goto L1e
        L1c:
            r5 = r3
            goto L23
        L1e:
            r5 = r2
            goto L23
        L20:
            if (r5 != r0) goto L1c
            goto L1e
        L23:
            boolean r6 = super.performAccessibilityAction(r5, r6)
            if (r6 == 0) goto L30
            if (r5 == r3) goto L2d
            if (r5 != r2) goto L30
        L2d:
            r4.requestAccessibilityFocus()
        L30:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.deprecated.PagedTileLayout.performAccessibilityAction(int, android.os.Bundle):boolean");
    }

    @Override // com.android.systemui.qs.deprecated.QSPanel.QSTileLayout
    public final void removeTile(QSPanelControllerBase.TileRecord tileRecord) {
        if (this.mTiles.remove(tileRecord)) {
            forceTilesRedistribution("removing tile");
            requestLayout();
        }
    }

    @Override // com.android.systemui.qs.deprecated.QSPanel.QSTileLayout
    public final void restoreInstanceState(Bundle bundle) {
        int i = bundle.getInt("current_page", -1);
        this.mPageToRestore = i;
        this.mLastPageToRestore = i;
    }

    @Override // com.android.systemui.qs.deprecated.QSPanel.QSTileLayout
    public final void saveInstanceState(Bundle bundle) {
        int currentPageNumber = this.mPageToRestore;
        if (currentPageNumber == -1) {
            currentPageNumber = getCurrentPageNumber();
        }
        bundle.putInt("current_page", currentPageNumber);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public final void setCurrentItem(int i, boolean z) {
        if (isLayoutRtl()) {
            i = (this.mPages.size() - 1) - i;
        }
        if (LogUtil.getNormalDebug()) {
            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i, "setCurrentItem: item=", LogUtil.TAG_QS, "PagedTileLayout");
        }
        super.setCurrentItem(i, z);
    }

    @Override // com.android.systemui.qs.deprecated.QSPanel.QSTileLayout
    public final void setExpansion(float f) {
        this.mLastExpansion = f;
        updateSelected();
    }

    @Override // com.android.systemui.qs.deprecated.QSPanel.QSTileLayout
    public final void setListening(boolean z, UiEventLogger uiEventLogger) {
        if (this.mListening == z) {
            return;
        }
        this.mListening = z;
        updateListening();
    }

    @Override // com.android.systemui.qs.deprecated.QSPanel.QSTileLayout
    public void setLogger(QSLogger qSLogger) {
        this.mLogger = qSLogger;
    }

    @Override // com.android.systemui.qs.deprecated.QSPanel.QSTileLayout
    public boolean setMaxColumns(int i) {
        this.mMaxColumns = i;
        boolean z = false;
        for (int i2 = 0; i2 < this.mPages.size(); i2++) {
            if (((TileLayout) this.mPages.get(i2)).setMaxColumns(i)) {
                forceTilesRedistribution("maxColumns in pages changed");
                z = true;
            }
        }
        return z;
    }

    @Override // com.android.systemui.qs.deprecated.QSPanel.QSTileLayout
    public boolean setMinRows(int i) {
        this.mMinRows = i;
        boolean z = false;
        for (int i2 = 0; i2 < this.mPages.size(); i2++) {
            if (((TileLayout) this.mPages.get(i2)).setMinRows(i)) {
                forceTilesRedistribution("minRows changed in page");
                z = true;
            }
        }
        return z;
    }

    public void setPageIndicator(COUIPageIndicator cOUIPageIndicator) {
        this.mPageIndicator = cOUIPageIndicator;
    }

    public void setPageListener(PageListener pageListener) {
        this.mPageListener = pageListener;
    }

    @Override // com.android.systemui.qs.deprecated.QSPanel.QSTileLayout
    public void setSquishinessFraction(float f) {
        int size = this.mPages.size();
        for (int i = 0; i < size; i++) {
            ((TileLayout) this.mPages.get(i)).setSquishinessFraction(f);
        }
    }

    @Override // com.android.systemui.qs.deprecated.QSPanel.QSTileLayout
    public final void updateColor() {
        QSTile qSTile;
        ArrayList arrayList = this.mTiles;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            QSPanelControllerBase.TileRecord tileRecord = (QSPanelControllerBase.TileRecord) obj;
            QSTileView qSTileView = tileRecord.tileView;
            if (qSTileView != null && (qSTile = tileRecord.tile) != null) {
                qSTileView.onQsColorStateChanged(qSTile.getState());
            }
        }
    }

    public final void updateListening() {
        ArrayList arrayList = this.mPages;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TileLayout tileLayout = (TileLayout) obj;
            tileLayout.setListening(tileLayout.getParent() != null && this.mListening);
        }
    }

    @Override // com.android.systemui.qs.deprecated.QSPanel.QSTileLayout
    public final boolean updateResources() throws Resources.NotFoundException {
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.qs_pager_padding_top_offset);
        if (getPaddingTop() != dimensionPixelSize) {
            setPaddingRelative(getPaddingStart(), dimensionPixelSize, getPaddingEnd(), getPaddingBottom());
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int i = -dimensionPixelSize;
            if (marginLayoutParams.topMargin != i) {
                marginLayoutParams.topMargin = i;
                setLayoutParams(marginLayoutParams);
            }
            this.mCompensationHeight = dimensionPixelSize;
        }
        boolean zUpdateResources = false;
        for (int i2 = 0; i2 < this.mPages.size(); i2++) {
            zUpdateResources |= ((TileLayout) this.mPages.get(i2)).updateResources();
        }
        if (!zUpdateResources) {
            this.mLogger.d("resource in pages didn't change, tiles might be not redistributed");
            return zUpdateResources;
        }
        forceTilesRedistribution("resources in pages changed");
        requestLayout();
        return zUpdateResources;
    }

    public final void updateSelected() {
        float f = this.mLastExpansion;
        if (f <= 0.0f || f >= 1.0f) {
            boolean z = f == 1.0f;
            setImportantForAccessibility(4);
            int currentPageNumber = getCurrentPageNumber();
            int i = 0;
            while (i < this.mPages.size()) {
                TileLayout tileLayout = (TileLayout) this.mPages.get(i);
                tileLayout.setSelected(i == currentPageNumber ? z : false);
                if (tileLayout.isSelected()) {
                    for (int i2 = 0; i2 < tileLayout.mRecords.size(); i2++) {
                        QSTile qSTile = ((QSPanelControllerBase.TileRecord) tileLayout.mRecords.get(i2)).tile;
                        this.mUiEventLogger.logWithInstanceId(QSEvent.QS_TILE_VISIBLE, 0, qSTile.getMetricsSpec(), qSTile.getInstanceId());
                    }
                }
                i++;
            }
            setImportantForAccessibility(2);
        }
    }
}
