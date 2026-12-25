package com.coui.appcompat.toolbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.google.android.material.appbar.COUIAppBarLayout;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class AppBarBlurOverlayBehavior extends CoordinatorLayout.Behavior {
    private static final float ALPHA_SCROLL_THRESHOLD_DP = 30.0f;
    private static final float ALPHA_UNSET = -1.0f;
    private int mAccumulatedContentScrollPx;
    private float mAlphaScrollThresholdPx;
    private COUIAppBarLayout mAppBarLayout;
    private int mAppBarVerticalOffset;
    private int mContentScrollBaselinePx;
    private View.OnScrollChangeListener mContentScrollChangeListener;
    private CoordinatorLayout mCoordinatorLayout;
    private float mLastAppliedAlpha;
    private final COUIAppBarLayout.OnOffsetChangedListener mOffsetChangedListener;
    private boolean mOffsetListenerAdded;
    private AppBarBlurOverlayView mOverlayView;
    private ViewTreeObserver.OnGlobalLayoutListener mPendingScrollTargetListener;
    private final RecyclerView.OnScrollListener mRecyclerScrollListener;
    private boolean mScrollListenerAttached;
    private View mScrollTarget;

    public AppBarBlurOverlayBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mContentScrollBaselinePx = -1;
        this.mLastAppliedAlpha = -1.0f;
        AppBarBlurOverlayBehavior$$ExternalSyntheticLambda0 appBarBlurOverlayBehavior$$ExternalSyntheticLambda0 = new AppBarBlurOverlayBehavior$$ExternalSyntheticLambda0();
        appBarBlurOverlayBehavior$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOffsetChangedListener = appBarBlurOverlayBehavior$$ExternalSyntheticLambda0;
        this.mRecyclerScrollListener = new RecyclerView.OnScrollListener() { // from class: com.coui.appcompat.toolbar.AppBarBlurOverlayBehavior.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                AppBarBlurOverlayBehavior.this.applyRecyclerViewScrollDelta(recyclerView, i2);
            }
        };
        initThresholdPx(context);
    }

    private void applyContentScrollPx(int i) {
        COUIAppBarLayout cOUIAppBarLayout;
        if (this.mAccumulatedContentScrollPx == i) {
            return;
        }
        this.mAccumulatedContentScrollPx = i;
        AppBarBlurOverlayView appBarBlurOverlayView = this.mOverlayView;
        if (appBarBlurOverlayView == null || (cOUIAppBarLayout = this.mAppBarLayout) == null) {
            return;
        }
        updateOverlayAlpha(appBarBlurOverlayView, cOUIAppBarLayout);
    }

    private void applyOverlayBlurVisibility(AppBarBlurOverlayView appBarBlurOverlayView, float f) {
        this.mLastAppliedAlpha = f;
        appBarBlurOverlayView.setAlpha(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applyRecyclerViewScrollDelta(RecyclerView recyclerView, int i) {
        if (recyclerView.getScrollY() != 0) {
            refreshOverlayAlphaFromScroll();
            return;
        }
        if (i == 0) {
            refreshOverlayAlphaFromScroll();
        } else if (i >= 0 || this.mAccumulatedContentScrollPx != 0) {
            applyContentScrollPx(Math.max(0, this.mAccumulatedContentScrollPx + i));
        }
    }

    private void attachContentScrollChangeListener(View view) {
        if (this.mContentScrollChangeListener == null) {
            AppBarBlurOverlayBehavior$$ExternalSyntheticLambda2 appBarBlurOverlayBehavior$$ExternalSyntheticLambda2 = new AppBarBlurOverlayBehavior$$ExternalSyntheticLambda2();
            appBarBlurOverlayBehavior$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            this.mContentScrollChangeListener = appBarBlurOverlayBehavior$$ExternalSyntheticLambda2;
        }
        view.setOnScrollChangeListener(this.mContentScrollChangeListener);
    }

    private void attachContentScrollTracking(View view) {
        View viewResolveScrollableTarget = resolveScrollableTarget(view);
        if (isScrollableView(viewResolveScrollableTarget)) {
            if (this.mScrollTarget == viewResolveScrollableTarget && this.mScrollListenerAttached) {
                return;
            }
            detachContentScrollTracking();
            this.mScrollTarget = viewResolveScrollableTarget;
            if (viewResolveScrollableTarget instanceof RecyclerView) {
                RecyclerView recyclerView = (RecyclerView) viewResolveScrollableTarget;
                recyclerView.addOnScrollListener(this.mRecyclerScrollListener);
                attachContentScrollChangeListener(recyclerView);
                applyRecyclerViewScrollDelta(recyclerView, 0);
            } else {
                attachContentScrollChangeListener(viewResolveScrollableTarget);
                syncContentScrollFromTarget(viewResolveScrollableTarget);
            }
            this.mScrollListenerAttached = true;
        }
    }

    private void bindAppBar(CoordinatorLayout coordinatorLayout, AppBarBlurOverlayView appBarBlurOverlayView, COUIAppBarLayout cOUIAppBarLayout) {
        this.mOverlayView = appBarBlurOverlayView;
        this.mCoordinatorLayout = coordinatorLayout;
        if (this.mAppBarLayout == cOUIAppBarLayout && this.mOffsetListenerAdded) {
            return;
        }
        removeOffsetListener();
        this.mAppBarLayout = cOUIAppBarLayout;
        this.mAppBarVerticalOffset = 0;
        cOUIAppBarLayout.addOnOffsetChangedListener(this.mOffsetChangedListener);
        this.mOffsetListenerAdded = true;
    }

    private int computeContentScrollOffsetPx(View view) {
        if (view instanceof NestedScrollView) {
            return ((NestedScrollView) view).computeVerticalScrollOffset();
        }
        if (view instanceof ScrollView) {
            return ((ScrollView) view).getScrollY();
        }
        return 0;
    }

    private float computeOverlayAlpha(AppBarBlurOverlayView appBarBlurOverlayView, COUIAppBarLayout cOUIAppBarLayout) {
        int iResolveScrollDistancePx;
        if (!appBarBlurOverlayView.isScrollDrivenAlphaEnabled()) {
            return appBarBlurOverlayView.getAlpha();
        }
        if (isVerticallyScrollable(cOUIAppBarLayout) && (iResolveScrollDistancePx = resolveScrollDistancePx(cOUIAppBarLayout)) > 0) {
            return Math.min(1.0f, iResolveScrollDistancePx / this.mAlphaScrollThresholdPx);
        }
        return 0.0f;
    }

    private void detachContentScrollTracking() {
        View view;
        if (this.mScrollListenerAttached && (view = this.mScrollTarget) != null) {
            if (view instanceof RecyclerView) {
                ((RecyclerView) view).removeOnScrollListener(this.mRecyclerScrollListener);
            }
            this.mScrollTarget.setOnScrollChangeListener(null);
        }
        this.mScrollListenerAttached = false;
        this.mScrollTarget = null;
        this.mAccumulatedContentScrollPx = 0;
        this.mContentScrollBaselinePx = -1;
    }

    private void discoverScrollTarget(CoordinatorLayout coordinatorLayout) {
        View viewFindScrollingDescendant;
        View view = this.mScrollTarget;
        if (view != null && !isScrollTargetUsable(view)) {
            detachContentScrollTracking();
        }
        int childCount = coordinatorLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = coordinatorLayout.getChildAt(i);
            if (!(childAt instanceof COUIAppBarLayout) && !(childAt instanceof AppBarBlurOverlayView) && isScrollTargetUsable(childAt) && (viewFindScrollingDescendant = findScrollingDescendant(childAt)) != null) {
                attachContentScrollTracking(viewFindScrollingDescendant);
                return;
            }
        }
    }

    private boolean ensureInitialized(CoordinatorLayout coordinatorLayout, AppBarBlurOverlayView appBarBlurOverlayView) {
        this.mCoordinatorLayout = coordinatorLayout;
        this.mOverlayView = appBarBlurOverlayView;
        COUIAppBarLayout cOUIAppBarLayoutFindAppBar = findAppBar(coordinatorLayout, appBarBlurOverlayView);
        if (cOUIAppBarLayoutFindAppBar == null) {
            scheduleDiscoverAppBar(coordinatorLayout, appBarBlurOverlayView);
            return false;
        }
        bindAppBar(coordinatorLayout, appBarBlurOverlayView, cOUIAppBarLayoutFindAppBar);
        boolean zUpdateOverlayAlpha = updateOverlayAlpha(appBarBlurOverlayView, cOUIAppBarLayoutFindAppBar) | updateOverlayBounds(appBarBlurOverlayView, cOUIAppBarLayoutFindAppBar);
        View view = this.mScrollTarget;
        if (view != null && isScrollTargetUsable(view)) {
            return zUpdateOverlayAlpha;
        }
        scheduleDiscoverScrollTarget(coordinatorLayout, appBarBlurOverlayView);
        return zUpdateOverlayAlpha;
    }

    private COUIAppBarLayout findAppBar(CoordinatorLayout coordinatorLayout, AppBarBlurOverlayView appBarBlurOverlayView) {
        List dependencies = coordinatorLayout.getDependencies(appBarBlurOverlayView);
        int size = dependencies.size();
        for (int i = 0; i < size; i++) {
            View view = (View) dependencies.get(i);
            if (view instanceof COUIAppBarLayout) {
                return (COUIAppBarLayout) view;
            }
        }
        return findAppBarDescendant(coordinatorLayout);
    }

    private COUIAppBarLayout findAppBarDescendant(View view) {
        if (view instanceof COUIAppBarLayout) {
            return (COUIAppBarLayout) view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            COUIAppBarLayout cOUIAppBarLayoutFindAppBarDescendant = findAppBarDescendant(viewGroup.getChildAt(i));
            if (cOUIAppBarLayoutFindAppBarDescendant != null) {
                return cOUIAppBarLayoutFindAppBarDescendant;
            }
        }
        return null;
    }

    private View findScrollingDescendant(View view) {
        if (!isScrollTargetUsable(view)) {
            return null;
        }
        if (isScrollableView(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewFindScrollingDescendant = findScrollingDescendant(viewGroup.getChildAt(i));
                if (viewFindScrollingDescendant != null) {
                    return viewFindScrollingDescendant;
                }
            }
        }
        return null;
    }

    private int getEffectiveRecyclerScrollPx(RecyclerView recyclerView) {
        int scrollY = recyclerView.getScrollY();
        int i = this.mAccumulatedContentScrollPx;
        return scrollY != 0 ? Math.max(0, i + scrollY) : i;
    }

    private void initThresholdPx(Context context) {
        this.mAlphaScrollThresholdPx = RowView$$ExternalSyntheticOutline0.m(context, 1, ALPHA_SCROLL_THRESHOLD_DP);
    }

    private boolean isContentScrollInteractionCapable(View view) {
        if (view.canScrollVertically(1) || view.canScrollVertically(-1)) {
            return true;
        }
        if (view instanceof RecyclerView) {
            return isRecyclerOverscrollCapable((RecyclerView) view);
        }
        return false;
    }

    private static boolean isRecyclerOverscrollCapable(RecyclerView recyclerView) {
        return recyclerView.getOverScrollMode() != 2;
    }

    private boolean isScrollTargetUsable(View view) {
        return view.getVisibility() == 0 && view.isAttachedToWindow();
    }

    private boolean isScrollableView(View view) {
        return (view instanceof RecyclerView) || (view instanceof NestedScrollView) || (view instanceof ScrollView);
    }

    private boolean isVerticallyScrollable(COUIAppBarLayout cOUIAppBarLayout) {
        if (cOUIAppBarLayout.getTotalScrollRange() > 0) {
            return true;
        }
        View view = this.mScrollTarget;
        if (view != null) {
            return isContentScrollInteractionCapable(view);
        }
        CoordinatorLayout coordinatorLayout = this.mCoordinatorLayout;
        if (coordinatorLayout == null) {
            return false;
        }
        discoverScrollTarget(coordinatorLayout);
        View view2 = this.mScrollTarget;
        if (view2 != null) {
            return isContentScrollInteractionCapable(view2);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$attachContentScrollChangeListener$3(View view, int i, int i2, int i3, int i4) {
        if (i2 == i4) {
            return;
        }
        if (view instanceof RecyclerView) {
            applyRecyclerViewScrollDelta((RecyclerView) view, 0);
        } else if (isScrollableView(view)) {
            syncContentScrollFromTarget(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(COUIAppBarLayout cOUIAppBarLayout, int i) {
        this.mAppBarVerticalOffset = i;
        AppBarBlurOverlayView appBarBlurOverlayView = this.mOverlayView;
        if (appBarBlurOverlayView != null) {
            updateOverlayAlpha(appBarBlurOverlayView, cOUIAppBarLayout);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scheduleDiscoverAppBar$1(CoordinatorLayout coordinatorLayout, AppBarBlurOverlayView appBarBlurOverlayView) {
        COUIAppBarLayout cOUIAppBarLayoutFindAppBar = findAppBar(coordinatorLayout, appBarBlurOverlayView);
        if (cOUIAppBarLayoutFindAppBar == null) {
            return;
        }
        removePendingScrollTargetListener();
        bindAppBar(coordinatorLayout, appBarBlurOverlayView, cOUIAppBarLayoutFindAppBar);
        updateOverlayBounds(appBarBlurOverlayView, cOUIAppBarLayoutFindAppBar);
        updateOverlayAlpha(appBarBlurOverlayView, cOUIAppBarLayoutFindAppBar);
        scheduleDiscoverScrollTarget(coordinatorLayout, appBarBlurOverlayView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scheduleDiscoverScrollTarget$2(CoordinatorLayout coordinatorLayout) {
        discoverScrollTarget(coordinatorLayout);
        View view = this.mScrollTarget;
        if (view != null) {
            syncContentScrollFromTarget(view);
        }
    }

    private void refreshOverlayAlphaFromScroll() {
        COUIAppBarLayout cOUIAppBarLayout;
        AppBarBlurOverlayView appBarBlurOverlayView = this.mOverlayView;
        if (appBarBlurOverlayView == null || (cOUIAppBarLayout = this.mAppBarLayout) == null) {
            return;
        }
        updateOverlayAlpha(appBarBlurOverlayView, cOUIAppBarLayout);
    }

    private void removeOffsetListener() {
        COUIAppBarLayout cOUIAppBarLayout = this.mAppBarLayout;
        if (cOUIAppBarLayout != null && this.mOffsetListenerAdded) {
            cOUIAppBarLayout.removeOnOffsetChangedListener(this.mOffsetChangedListener);
        }
        this.mOffsetListenerAdded = false;
        this.mAppBarVerticalOffset = 0;
    }

    private void removePendingScrollTargetListener() {
        AppBarBlurOverlayView appBarBlurOverlayView;
        if (this.mPendingScrollTargetListener == null || (appBarBlurOverlayView = this.mOverlayView) == null) {
            this.mPendingScrollTargetListener = null;
            return;
        }
        ViewTreeObserver viewTreeObserver = appBarBlurOverlayView.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnGlobalLayoutListener(this.mPendingScrollTargetListener);
        }
        this.mPendingScrollTargetListener = null;
    }

    private int resolveContentScrollDistancePx() {
        View view = this.mScrollTarget;
        return view instanceof RecyclerView ? getEffectiveRecyclerScrollPx((RecyclerView) view) : (view == null || (view instanceof RecyclerView)) ? this.mAccumulatedContentScrollPx : resolveNonRecyclerContentScrollPx(view);
    }

    private int resolveNonRecyclerContentScrollPx(View view) {
        int iComputeContentScrollOffsetPx = computeContentScrollOffsetPx(view);
        int i = this.mContentScrollBaselinePx;
        return i >= 0 ? Math.max(0, iComputeContentScrollOffsetPx - i) : iComputeContentScrollOffsetPx;
    }

    private int resolveScrollDistancePx(COUIAppBarLayout cOUIAppBarLayout) {
        if (cOUIAppBarLayout.getTotalScrollRange() > 0) {
            int iAbs = Math.abs(this.mAppBarVerticalOffset);
            return iAbs > 0 ? iAbs : resolveContentScrollDistancePx();
        }
        if (this.mScrollTarget != null) {
            return resolveContentScrollDistancePx();
        }
        return 0;
    }

    private View resolveScrollableTarget(View view) {
        View viewFindScrollingDescendant;
        return (isScrollableView(view) || (viewFindScrollingDescendant = findScrollingDescendant(view)) == null) ? view : viewFindScrollingDescendant;
    }

    private void scheduleDiscoverAppBar(CoordinatorLayout coordinatorLayout, AppBarBlurOverlayView appBarBlurOverlayView) {
        removePendingScrollTargetListener();
        AppBarBlurOverlayBehavior$$ExternalSyntheticLambda1 appBarBlurOverlayBehavior$$ExternalSyntheticLambda1 = new AppBarBlurOverlayBehavior$$ExternalSyntheticLambda1();
        appBarBlurOverlayBehavior$$ExternalSyntheticLambda1.f$0 = this;
        appBarBlurOverlayBehavior$$ExternalSyntheticLambda1.f$1 = coordinatorLayout;
        appBarBlurOverlayBehavior$$ExternalSyntheticLambda1.f$2 = appBarBlurOverlayView;
        VarHandle.storeStoreFence();
        this.mPendingScrollTargetListener = appBarBlurOverlayBehavior$$ExternalSyntheticLambda1;
        appBarBlurOverlayView.getViewTreeObserver().addOnGlobalLayoutListener(this.mPendingScrollTargetListener);
    }

    private void scheduleDiscoverScrollTarget(CoordinatorLayout coordinatorLayout, AppBarBlurOverlayView appBarBlurOverlayView) {
        COUIAppBarLayout cOUIAppBarLayout = this.mAppBarLayout;
        if (cOUIAppBarLayout == null || cOUIAppBarLayout.getTotalScrollRange() <= 0 || Math.abs(this.mAppBarVerticalOffset) <= 0) {
            discoverScrollTarget(coordinatorLayout);
            View view = this.mScrollTarget;
            if (view != null) {
                syncContentScrollFromTarget(view);
                return;
            }
            AppBarBlurOverlayBehavior$$ExternalSyntheticLambda3 appBarBlurOverlayBehavior$$ExternalSyntheticLambda3 = new AppBarBlurOverlayBehavior$$ExternalSyntheticLambda3();
            appBarBlurOverlayBehavior$$ExternalSyntheticLambda3.f$0 = this;
            appBarBlurOverlayBehavior$$ExternalSyntheticLambda3.f$1 = coordinatorLayout;
            VarHandle.storeStoreFence();
            appBarBlurOverlayView.post(appBarBlurOverlayBehavior$$ExternalSyntheticLambda3);
        }
    }

    private void syncContentScrollFromTarget(View view) {
        if (isScrollableView(view)) {
            if (view instanceof RecyclerView) {
                applyRecyclerViewScrollDelta((RecyclerView) view, 0);
                return;
            }
            int iComputeContentScrollOffsetPx = computeContentScrollOffsetPx(view);
            if (!view.canScrollVertically(-1)) {
                this.mContentScrollBaselinePx = iComputeContentScrollOffsetPx;
            }
            int i = this.mContentScrollBaselinePx;
            if (i >= 0) {
                iComputeContentScrollOffsetPx = Math.max(0, iComputeContentScrollOffsetPx - i);
            }
            applyContentScrollPx(iComputeContentScrollOffsetPx);
        }
    }

    private boolean updateOverlayAlpha(AppBarBlurOverlayView appBarBlurOverlayView, COUIAppBarLayout cOUIAppBarLayout) {
        float fComputeOverlayAlpha = computeOverlayAlpha(appBarBlurOverlayView, cOUIAppBarLayout);
        if (this.mLastAppliedAlpha == fComputeOverlayAlpha) {
            return false;
        }
        applyOverlayBlurVisibility(appBarBlurOverlayView, fComputeOverlayAlpha);
        return true;
    }

    private boolean updateOverlayBounds(AppBarBlurOverlayView appBarBlurOverlayView, View view) {
        int top = view.getTop();
        int extraHeightPx = appBarBlurOverlayView.getExtraHeightPx() + view.getBottom();
        if (appBarBlurOverlayView.getLeft() == view.getLeft() && appBarBlurOverlayView.getRight() == view.getRight() && appBarBlurOverlayView.getTop() == top && appBarBlurOverlayView.getBottom() == extraHeightPx) {
            return false;
        }
        appBarBlurOverlayView.layout(view.getLeft(), top, view.getRight(), extraHeightPx);
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, AppBarBlurOverlayView appBarBlurOverlayView, View view) {
        if (view instanceof COUIAppBarLayout) {
            return ensureInitialized(coordinatorLayout, appBarBlurOverlayView);
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onDetachedFromLayoutParams() {
        removeOffsetListener();
        detachContentScrollTracking();
        removePendingScrollTargetListener();
        this.mOverlayView = null;
        this.mAppBarLayout = null;
        this.mCoordinatorLayout = null;
        this.mLastAppliedAlpha = -1.0f;
        super.onDetachedFromLayoutParams();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, AppBarBlurOverlayView appBarBlurOverlayView, int i) {
        ensureInitialized(coordinatorLayout, appBarBlurOverlayView);
        return this.mAppBarLayout != null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, AppBarBlurOverlayView appBarBlurOverlayView, View view, View view2, int i, int i2) {
        if ((i & 2) == 0) {
            return false;
        }
        this.mOverlayView = appBarBlurOverlayView;
        this.mCoordinatorLayout = coordinatorLayout;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, AppBarBlurOverlayView appBarBlurOverlayView, View view) {
        return view instanceof COUIAppBarLayout;
    }

    public AppBarBlurOverlayBehavior(Context context) {
        this.mContentScrollBaselinePx = -1;
        this.mLastAppliedAlpha = -1.0f;
        AppBarBlurOverlayBehavior$$ExternalSyntheticLambda0 appBarBlurOverlayBehavior$$ExternalSyntheticLambda0 = new AppBarBlurOverlayBehavior$$ExternalSyntheticLambda0();
        appBarBlurOverlayBehavior$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOffsetChangedListener = appBarBlurOverlayBehavior$$ExternalSyntheticLambda0;
        this.mRecyclerScrollListener = new RecyclerView.OnScrollListener() { // from class: com.coui.appcompat.toolbar.AppBarBlurOverlayBehavior.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                AppBarBlurOverlayBehavior.this.applyRecyclerViewScrollDelta(recyclerView, i2);
            }
        };
        initThresholdPx(context);
    }
}
