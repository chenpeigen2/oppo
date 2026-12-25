package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.HorizontalScrollView;
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.log.COUILog;
import com.google.android.material.appbar.COUIAppBarLayout;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIFloatingScrollingViewBehavior extends COUIAppBarLayout.ScrollingViewBehavior {
    private static final boolean COUI_DEBUG;
    private static final String TAG = "COUIFloatingBehavior";
    private int mAppliedHeaderHeight;
    private View mBehaviorChild;
    private boolean mHeaderOffsetEnabled;
    private int mLastAppliedPaddingTop;
    private View.OnAttachStateChangeListener mPendingDetachCleanupListener;
    private boolean mPendingScrollRestore;
    private View.OnLayoutChangeListener mScrollingViewReadyListener;
    private int mTargetScrollOffset;
    private boolean mTransparentBgEnabled;
    private boolean mTransparentBgPending;

    static {
        COUI_DEBUG = COUILog.LOG_DEBUG || Log.isLoggable(TAG, 3);
    }

    public COUIFloatingScrollingViewBehavior() {
        this.mAppliedHeaderHeight = 0;
        this.mTransparentBgEnabled = false;
        this.mTransparentBgPending = false;
        this.mLastAppliedPaddingTop = -1;
        this.mPendingScrollRestore = false;
        this.mTargetScrollOffset = 0;
        this.mHeaderOffsetEnabled = true;
    }

    private boolean applyHeaderOffsetToContent(View view, int i) {
        View viewFindScrollingView = findScrollingView(view);
        if (viewFindScrollingView != null) {
            view = viewFindScrollingView;
        } else {
            if (!(view instanceof ViewGroup) || ((ViewGroup) view).getChildCount() == 0) {
                if (!COUI_DEBUG) {
                    return false;
                }
                COUILog.d(TAG, "applyHeaderOffsetToContent: defer until scrolling view or children");
                return false;
            }
            if (COUI_DEBUG) {
                COUILog.d(TAG, "applyHeaderOffsetToContent: padding behavior child (non-scrollable subtree)");
            }
        }
        if (this.mLastAppliedPaddingTop >= 0 && view.getPaddingTop() == this.mLastAppliedPaddingTop && this.mAppliedHeaderHeight == i) {
            if (COUI_DEBUG) {
                COUILog.d(TAG, "applyHeaderOffsetToContent: padding already correct, skip");
            }
            return true;
        }
        if (COUI_DEBUG) {
            COUILog.d(TAG, "applyHeaderOffsetToContent: headerHeight=" + i);
        }
        applyPaddingHeaderOffset(view, i);
        return true;
    }

    private void applyPaddingHeaderOffset(View view, int i) {
        int paddingTop = view.getPaddingTop();
        int i2 = this.mLastAppliedPaddingTop;
        boolean z = i2 >= 0;
        int i3 = (i2 < 0 || paddingTop != i2) ? paddingTop : i2 - this.mAppliedHeaderHeight;
        int i4 = i3 + i;
        int i5 = i4 - paddingTop;
        if (COUI_DEBUG) {
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("applyPaddingHeaderOffset: basePadding=", i3, i, ", headerHeight=", ", currentPaddingTop=");
            RectList$$ExternalSyntheticOutline0.m(paddingTop, i5, ", paddingDelta=", ", newPaddingTop=", sbM);
            sbM.append(i4);
            COUILog.d(TAG, sbM.toString());
        }
        boolean z2 = z && i5 != 0 && (view instanceof RecyclerView);
        if (z2) {
            this.mTargetScrollOffset = ((RecyclerView) view).computeVerticalScrollOffset();
        }
        view.setPadding(view.getPaddingLeft(), i4, view.getPaddingRight(), view.getPaddingBottom());
        this.mLastAppliedPaddingTop = i4;
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).setClipToPadding(false);
        }
        if (z2) {
            this.mPendingScrollRestore = true;
        }
    }

    private static COUIAppBarLayout findAppBarDependency(CoordinatorLayout coordinatorLayout, View view) {
        List dependencies = coordinatorLayout.getDependencies(view);
        int size = dependencies.size();
        for (int i = 0; i < size; i++) {
            View view2 = (View) dependencies.get(i);
            if (view2 instanceof COUIAppBarLayout) {
                return (COUIAppBarLayout) view2;
            }
        }
        return null;
    }

    private View findScrollingView(View view) {
        if (isScrollableView(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewFindScrollingView = findScrollingView(viewGroup.getChildAt(i));
            if (viewFindScrollingView != null) {
                return viewFindScrollingView;
            }
        }
        return null;
    }

    private boolean isScrollableView(View view) {
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        if ((view instanceof RecyclerView) || (view instanceof NestedScrollView) || (view instanceof ScrollView) || (view instanceof HorizontalScrollView) || (view instanceof ListView) || (view instanceof GridView) || view.canScrollVertically(1)) {
            return true;
        }
        return view.canScrollVertically(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$restorePendingScrollOffset$1(int i, RecyclerView recyclerView) {
        int iComputeVerticalScrollOffset = i - recyclerView.computeVerticalScrollOffset();
        if (COUI_DEBUG) {
            COUILog.d(TAG, "restorePendingScrollOffset: target=" + i + ", scrollBy dy=" + iComputeVerticalScrollOffset);
        }
        if (iComputeVerticalScrollOffset != 0) {
            recyclerView.scrollBy(0, iComputeVerticalScrollOffset);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$watchForScrollingView$0(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int measuredHeight;
        if (COUI_DEBUG) {
            COUILog.d(TAG, "watchForScrollingView: child layout changed, retry offset");
        }
        COUIAppBarLayout cOUIAppBarLayoutFindAppBarDependency = findAppBarDependency(coordinatorLayout, view);
        if (cOUIAppBarLayoutFindAppBarDependency == null || (measuredHeight = cOUIAppBarLayoutFindAppBarDependency.getMeasuredHeight()) <= 0) {
            return;
        }
        syncHeaderOffsetWithAppBar(coordinatorLayout, view, measuredHeight);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeScrollingViewReadyListener(View view) {
        View.OnLayoutChangeListener onLayoutChangeListener = this.mScrollingViewReadyListener;
        if (onLayoutChangeListener != null) {
            view.removeOnLayoutChangeListener(onLayoutChangeListener);
            this.mScrollingViewReadyListener = null;
        }
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.mPendingDetachCleanupListener;
        if (onAttachStateChangeListener != null) {
            view.removeOnAttachStateChangeListener(onAttachStateChangeListener);
            this.mPendingDetachCleanupListener = null;
        }
        this.mBehaviorChild = null;
    }

    private void restorePendingScrollOffset(View view) {
        View viewFindScrollingView = findScrollingView(view);
        if (viewFindScrollingView instanceof RecyclerView) {
            this.mPendingScrollRestore = false;
            RecyclerView recyclerView = (RecyclerView) viewFindScrollingView;
            int i = this.mTargetScrollOffset;
            COUIFloatingScrollingViewBehavior$$ExternalSyntheticLambda1 cOUIFloatingScrollingViewBehavior$$ExternalSyntheticLambda1 = new COUIFloatingScrollingViewBehavior$$ExternalSyntheticLambda1();
            cOUIFloatingScrollingViewBehavior$$ExternalSyntheticLambda1.f$0 = i;
            cOUIFloatingScrollingViewBehavior$$ExternalSyntheticLambda1.f$1 = recyclerView;
            VarHandle.storeStoreFence();
            if (recyclerView.isComputingLayout()) {
                recyclerView.post(cOUIFloatingScrollingViewBehavior$$ExternalSyntheticLambda1);
            } else {
                cOUIFloatingScrollingViewBehavior$$ExternalSyntheticLambda1.run();
            }
        }
    }

    private void setAppBarLayoutTransparent(COUIAppBarLayout cOUIAppBarLayout) throws Resources.NotFoundException {
        cOUIAppBarLayout.setBackgroundColor(0);
        cOUIAppBarLayout.setTargetElevation(0.0f);
    }

    private void syncHeaderOffsetWithAppBar(CoordinatorLayout coordinatorLayout, View view, int i) {
        if (i <= 0) {
            return;
        }
        if (!this.mHeaderOffsetEnabled) {
            this.mAppliedHeaderHeight = i;
            removeScrollingViewReadyListener(view);
        } else if (!applyHeaderOffsetToContent(view, i)) {
            watchForScrollingView(coordinatorLayout, view);
        } else {
            this.mAppliedHeaderHeight = i;
            removeScrollingViewReadyListener(view);
        }
    }

    private void watchForScrollingView(CoordinatorLayout coordinatorLayout, View view) {
        this.mBehaviorChild = view;
        removeScrollingViewReadyListener(view);
        if (COUI_DEBUG) {
            COUILog.d(TAG, "watchForScrollingView: watching child layout changes for scrolling view");
        }
        COUIFloatingScrollingViewBehavior$$ExternalSyntheticLambda0 cOUIFloatingScrollingViewBehavior$$ExternalSyntheticLambda0 = new COUIFloatingScrollingViewBehavior$$ExternalSyntheticLambda0();
        cOUIFloatingScrollingViewBehavior$$ExternalSyntheticLambda0.f$0 = this;
        cOUIFloatingScrollingViewBehavior$$ExternalSyntheticLambda0.f$1 = coordinatorLayout;
        cOUIFloatingScrollingViewBehavior$$ExternalSyntheticLambda0.f$2 = view;
        VarHandle.storeStoreFence();
        this.mScrollingViewReadyListener = cOUIFloatingScrollingViewBehavior$$ExternalSyntheticLambda0;
        view.addOnLayoutChangeListener(cOUIFloatingScrollingViewBehavior$$ExternalSyntheticLambda0);
        View.OnAttachStateChangeListener onAttachStateChangeListener = new View.OnAttachStateChangeListener() { // from class: com.google.android.material.appbar.COUIFloatingScrollingViewBehavior.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view2) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view2) {
                COUIFloatingScrollingViewBehavior.this.removeScrollingViewReadyListener(view2);
            }
        };
        this.mPendingDetachCleanupListener = onAttachStateChangeListener;
        view.addOnAttachStateChangeListener(onAttachStateChangeListener);
    }

    @Override // com.google.android.material.appbar.COUIAppBarLayout.ScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) throws Resources.NotFoundException {
        boolean zOnDependentViewChanged = super.onDependentViewChanged(coordinatorLayout, view, view2);
        if (view2 instanceof COUIAppBarLayout) {
            COUIAppBarLayout cOUIAppBarLayout = (COUIAppBarLayout) view2;
            int measuredHeight = cOUIAppBarLayout.getMeasuredHeight();
            if (this.mTransparentBgEnabled && this.mTransparentBgPending) {
                if (COUI_DEBUG) {
                    COUILog.d(TAG, "onDependentViewChanged: apply transparent AppBar bg (pending cleared)");
                }
                setAppBarLayoutTransparent(cOUIAppBarLayout);
                this.mTransparentBgPending = false;
            }
            if (measuredHeight > 0 && measuredHeight != this.mAppliedHeaderHeight) {
                if (COUI_DEBUG) {
                    COUILog.d(TAG, "onDependentViewChanged: headerHeight change " + this.mAppliedHeaderHeight + " -> " + measuredHeight);
                }
                syncHeaderOffsetWithAppBar(coordinatorLayout, view, measuredHeight);
            }
            if (COUI_DEBUG) {
                View viewFindScrollingView = findScrollingView(view);
                if (viewFindScrollingView instanceof RecyclerView) {
                    RecyclerView recyclerView = (RecyclerView) viewFindScrollingView;
                    StringBuilder sb = new StringBuilder("onDependentViewChanged: paddingTop=");
                    sb.append(recyclerView.getPaddingTop());
                    sb.append(" scrollOffset=");
                    sb.append(recyclerView.computeVerticalScrollOffset());
                    sb.append(" child[0].top=");
                    sb.append(recyclerView.getChildCount() > 0 ? recyclerView.getChildAt(0).getTop() : -1);
                    sb.append(" translationY=");
                    sb.append(view.getTranslationY());
                    COUILog.d(TAG, sb.toString());
                }
            }
        }
        return zOnDependentViewChanged;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onDetachedFromLayoutParams() {
        View view = this.mBehaviorChild;
        if (view != null) {
            removeScrollingViewReadyListener(view);
        }
        this.mBehaviorChild = null;
        super.onDetachedFromLayoutParams();
    }

    @Override // com.google.android.material.appbar.COUIAppBarLayout.ScrollingViewBehavior, com.google.android.material.appbar.COUIViewOffsetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i) {
        int measuredHeight;
        COUIAppBarLayout cOUIAppBarLayoutFindAppBarDependency = findAppBarDependency(coordinatorLayout, view);
        if (cOUIAppBarLayoutFindAppBarDependency != null && (measuredHeight = cOUIAppBarLayoutFindAppBarDependency.getMeasuredHeight()) > 0) {
            syncHeaderOffsetWithAppBar(coordinatorLayout, view, measuredHeight);
        }
        boolean zOnLayoutChild = super.onLayoutChild(coordinatorLayout, view, i);
        if (this.mPendingScrollRestore) {
            restorePendingScrollOffset(view);
        }
        return zOnLayoutChild;
    }

    @Override // com.google.android.material.appbar.COUIAppBarLayout.ScrollingViewBehavior, com.google.android.material.appbar.COUIHeaderScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onMeasureChild(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
        COUIAppBarLayout cOUIAppBarLayoutFindAppBarDependency;
        int measuredHeight;
        if (this.mHeaderOffsetEnabled && (cOUIAppBarLayoutFindAppBarDependency = findAppBarDependency(coordinatorLayout, view)) != null && (measuredHeight = cOUIAppBarLayoutFindAppBarDependency.getMeasuredHeight()) > 0 && ((this.mLastAppliedPaddingTop < 0 || measuredHeight != this.mAppliedHeaderHeight) && applyHeaderOffsetToContent(view, measuredHeight))) {
            this.mAppliedHeaderHeight = measuredHeight;
        }
        return super.onMeasureChild(coordinatorLayout, view, i, i2, i3, i4);
    }

    public void setHeaderOffsetEnabled(boolean z) {
        this.mHeaderOffsetEnabled = z;
    }

    public void setTransparentBg(boolean z, COUIAppBarLayout cOUIAppBarLayout) throws Resources.NotFoundException {
        this.mTransparentBgEnabled = z;
        this.mTransparentBgPending = z;
        if (!z || cOUIAppBarLayout == null || cOUIAppBarLayout.getMeasuredHeight() <= 0) {
            return;
        }
        setAppBarLayoutTransparent(cOUIAppBarLayout);
        this.mTransparentBgPending = false;
    }

    @Override // com.google.android.material.appbar.COUIHeaderScrollingViewBehavior
    public boolean shouldHeaderOverlapScrollingChild() {
        return this.mHeaderOffsetEnabled;
    }

    public COUIFloatingScrollingViewBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mAppliedHeaderHeight = 0;
        this.mTransparentBgEnabled = false;
        this.mTransparentBgPending = false;
        this.mLastAppliedPaddingTop = -1;
        this.mPendingScrollRestore = false;
        this.mTargetScrollOffset = 0;
        this.mHeaderOffsetEnabled = true;
    }

    public void setTransparentBg(boolean z) throws Resources.NotFoundException {
        setTransparentBg(z, null);
    }
}
