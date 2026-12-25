package com.coui.appcompat.viewpager;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.media3.common.Timeline$$ExternalSyntheticBUOutline0;
import androidx.recyclerview.widget.COUILinearSmoothScroller;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.R$styleable;
import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.scroll.COUlFrameRateScrollSceneHelper;
import com.coui.appcompat.viewpager.COUIScrollEventAdapter;
import com.coui.appcompat.viewpager.adapter.COUIFragmentStateAdapter;
import java.lang.invoke.VarHandle;
import java.util.WeakHashMap;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIViewPager2 extends ViewGroup {
    public PageAwareAccessibilityProvider mAccessibilityProvider;
    public AnimationConfig mAnimationConfig;
    public int mCurrentItem;
    public final AnonymousClass1 mCurrentItemDataSetChangeObserver;
    public boolean mCurrentItemDirty;
    public int mDuration;
    public final COUICompositeOnPageChangeCallback mExternalPageChangeCallbacks;
    public COUIFakeDrag mFakeDragger;
    public COUlFrameRateScrollSceneHelper mFrameRateHelper;
    public Interpolator mInterpolator;
    public LinearLayoutManagerImpl mLayoutManager;
    public int mOffscreenPageLimit;
    public COUICompositeOnPageChangeCallback mPageChangeEventDispatcher;
    public COUIPageTransformerAdapter mPageTransformerAdapter;
    public PagerSnapHelperImpl mPagerSnapHelper;
    public Parcelable mPendingAdapterState;
    public int mPendingCurrentItem;
    public RecyclerViewImpl mRecyclerView;
    public RecyclerView.ItemAnimator mSavedItemAnimator;
    public boolean mSavedItemAnimatorPresent;
    public COUIScrollEventAdapter mScrollEventAdapter;
    public final Rect mTmpChildRect;
    public final Rect mTmpContainerRect;
    public boolean mUserInputEnabled;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.viewpager.COUIViewPager2$2, reason: invalid class name */
    public final class AnonymousClass2 extends ViewPager2.OnPageChangeCallback {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ COUIViewPager2 this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrollStateChanged(int i) {
            switch (this.$r8$classId) {
                case 0:
                    if (i == 0) {
                        this.this$0.updateCurrentItem();
                        break;
                    }
                    break;
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public final void onPageSelected(int i) {
            switch (this.$r8$classId) {
                case 0:
                    COUIViewPager2 cOUIViewPager2 = this.this$0;
                    if (cOUIViewPager2.mCurrentItem != i) {
                        cOUIViewPager2.mCurrentItem = i;
                        cOUIViewPager2.mAccessibilityProvider.updatePageAccessibilityActions();
                        break;
                    }
                    break;
                default:
                    COUIViewPager2 cOUIViewPager22 = this.this$0;
                    cOUIViewPager22.clearFocus();
                    if (cOUIViewPager22.hasFocus()) {
                        cOUIViewPager22.mRecyclerView.requestFocus(2);
                        break;
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.viewpager.COUIViewPager2$4, reason: invalid class name */
    public final class AnonymousClass4 implements RecyclerView.OnChildAttachStateChangeListener {
        @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
        public final void onChildViewAttachedToWindow(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            if (((ViewGroup.MarginLayoutParams) layoutParams).width == -1 && ((ViewGroup.MarginLayoutParams) layoutParams).height == -1) {
                return;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("Pages must fill the whole ViewPager2 (use match_parent)");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
        public final void onChildViewDetachedFromWindow(View view) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AnimationConfig {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public abstract class FlingScrollConfig {
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public abstract class ProgramScrollConfig {
        }

        public FlingScrollConfig getFlingScrollConfig() {
            return null;
        }

        public ProgramScrollConfig getProgramScrollConfig() {
            return null;
        }

        public AnimationConfig setFlingScrollConfig(FlingScrollConfig flingScrollConfig) {
            return this;
        }

        public AnimationConfig setProgramScrollConfig(ProgramScrollConfig programScrollConfig) {
            return this;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class COUILinearSmoothScrollerImpl extends COUILinearSmoothScroller {
        public COUILinearSmoothScrollerImpl(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.COUILinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
        public void onTargetFound(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
            int iCalculateDxToMakeVisible = calculateDxToMakeVisible(getHorizontalSnapPreference(), view);
            int iCalculateDyToMakeVisible = calculateDyToMakeVisible(view, getVerticalSnapPreference());
            int iSqrt = (int) Math.sqrt((iCalculateDyToMakeVisible * iCalculateDyToMakeVisible) + (iCalculateDxToMakeVisible * iCalculateDxToMakeVisible));
            COUIViewPager2 cOUIViewPager2 = COUIViewPager2.this;
            cOUIViewPager2.mAnimationConfig.getProgramScrollConfig();
            int iCalculateTimeForDeceleration = calculateTimeForDeceleration(iSqrt);
            if (iCalculateTimeForDeceleration > 0) {
                boolean z = action instanceof COUILinearSmoothScroller.COUIAction;
                int i = cOUIViewPager2.mDuration;
                if (!z) {
                    action.update(-iCalculateDxToMakeVisible, -iCalculateDyToMakeVisible, cOUIViewPager2.mInterpolator, i);
                } else if (i == Integer.MIN_VALUE) {
                    ((COUILinearSmoothScroller.COUIAction) action).update(-iCalculateDxToMakeVisible, -iCalculateDyToMakeVisible, this.mDecelerateInterpolator, iCalculateTimeForDeceleration);
                } else {
                    ((COUILinearSmoothScroller.COUIAction) action).update(-iCalculateDxToMakeVisible, -iCalculateDyToMakeVisible, cOUIViewPager2.mInterpolator, i);
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LinearLayoutManagerImpl extends LinearLayoutManager {
        public LinearLayoutManagerImpl(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public final void calculateExtraLayoutSpace(RecyclerView.State state, int[] iArr) {
            COUIViewPager2 cOUIViewPager2 = COUIViewPager2.this;
            int offscreenPageLimit = cOUIViewPager2.getOffscreenPageLimit();
            if (offscreenPageLimit == -1) {
                super.calculateExtraLayoutSpace(state, iArr);
                return;
            }
            int pageSize = cOUIViewPager2.getPageSize() * offscreenPageLimit;
            iArr[0] = pageSize;
            iArr[1] = pageSize;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final void onInitializeAccessibilityNodeInfo(RecyclerView.Recycler recycler, RecyclerView.State state, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(recycler, state, accessibilityNodeInfoCompat);
            COUIViewPager2.this.mAccessibilityProvider.getClass();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final void onScrollStateChanged(int i) {
            super.onScrollStateChanged(i);
            if (i == 0) {
                COUIViewPager2.this.mFrameRateHelper.setFrameRate(false);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final boolean performAccessibilityAction(RecyclerView.Recycler recycler, RecyclerView.State state, int i, Bundle bundle) {
            COUIViewPager2.this.mAccessibilityProvider.getClass();
            return super.performAccessibilityAction(recycler, state, i, bundle);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
            return false;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
            COUILinearSmoothScrollerImpl cOUILinearSmoothScrollerImpl = COUIViewPager2.this.new COUILinearSmoothScrollerImpl(recyclerView.getContext());
            cOUILinearSmoothScrollerImpl.setTargetPosition(i);
            startSmoothScroll(cOUILinearSmoothScrollerImpl);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final void startSmoothScroll(RecyclerView.SmoothScroller smoothScroller) {
            super.startSmoothScroll(smoothScroller);
            COUIViewPager2.this.mFrameRateHelper.setFrameRate(true);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PageAwareAccessibilityProvider {
        public AnonymousClass1 mActionPageBackward;
        public AnonymousClass1 mActionPageForward;
        public AnonymousClass1 mAdapterDataObserver;
        public /* synthetic */ COUIViewPager2 this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.coui.appcompat.viewpager.COUIViewPager2$PageAwareAccessibilityProvider$1, reason: invalid class name */
        public final class AnonymousClass1 implements AccessibilityViewCommand {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ PageAwareAccessibilityProvider this$1;

            public /* synthetic */ AnonymousClass1(int i) {
                this.$r8$classId = i;
            }

            @Override // androidx.core.view.accessibility.AccessibilityViewCommand
            public final boolean perform(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
                switch (this.$r8$classId) {
                    case 0:
                        this.this$1.setCurrentItemFromAccessibilityCommand(((COUIViewPager2) view).getCurrentItem() + 1);
                        break;
                    default:
                        this.this$1.setCurrentItemFromAccessibilityCommand(((COUIViewPager2) view).getCurrentItem() - 1);
                        break;
                }
                return true;
            }
        }

        public void setCurrentItemFromAccessibilityCommand(int i) {
            COUIViewPager2 cOUIViewPager2 = this.this$0;
            if (cOUIViewPager2.mUserInputEnabled) {
                cOUIViewPager2.setCurrentItemInternal(i);
            }
        }

        public final void updatePageAccessibilityActions() {
            int itemCount;
            AnonymousClass1 anonymousClass1 = this.mActionPageBackward;
            AnonymousClass1 anonymousClass12 = this.mActionPageForward;
            COUIViewPager2 cOUIViewPager2 = this.this$0;
            int i = R.id.accessibilityActionPageLeft;
            ViewCompat.removeActionWithId(R.id.accessibilityActionPageLeft, cOUIViewPager2);
            boolean z = false;
            ViewCompat.notifyViewAccessibilityStateChangedIfNeeded(0, cOUIViewPager2);
            ViewCompat.removeActionWithId(R.id.accessibilityActionPageRight, cOUIViewPager2);
            ViewCompat.notifyViewAccessibilityStateChangedIfNeeded(0, cOUIViewPager2);
            ViewCompat.removeActionWithId(R.id.accessibilityActionPageUp, cOUIViewPager2);
            ViewCompat.notifyViewAccessibilityStateChangedIfNeeded(0, cOUIViewPager2);
            ViewCompat.removeActionWithId(R.id.accessibilityActionPageDown, cOUIViewPager2);
            ViewCompat.notifyViewAccessibilityStateChangedIfNeeded(0, cOUIViewPager2);
            if (cOUIViewPager2.getAdapter() == null || (itemCount = cOUIViewPager2.getAdapter().getItemCount()) == 0 || !cOUIViewPager2.mUserInputEnabled) {
                return;
            }
            if (cOUIViewPager2.getOrientation() != 0) {
                if (cOUIViewPager2.mCurrentItem < itemCount - 1) {
                    ViewCompat.replaceAccessibilityAction(cOUIViewPager2, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(R.id.accessibilityActionPageDown, (CharSequence) null), null, anonymousClass12);
                }
                if (cOUIViewPager2.mCurrentItem > 0) {
                    ViewCompat.replaceAccessibilityAction(cOUIViewPager2, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(R.id.accessibilityActionPageUp, (CharSequence) null), null, anonymousClass1);
                    return;
                }
                return;
            }
            LinearLayoutManagerImpl linearLayoutManagerImpl = cOUIViewPager2.mLayoutManager;
            if (linearLayoutManagerImpl != null && linearLayoutManagerImpl.getLayoutDirection() == 1) {
                z = true;
            }
            int i2 = z ? 16908360 : 16908361;
            if (z) {
                i = 16908361;
            }
            if (cOUIViewPager2.mCurrentItem < itemCount - 1) {
                ViewCompat.replaceAccessibilityAction(cOUIViewPager2, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(i2, (CharSequence) null), null, anonymousClass12);
            }
            if (cOUIViewPager2.mCurrentItem > 0) {
                ViewCompat.replaceAccessibilityAction(cOUIViewPager2, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(i, (CharSequence) null), null, anonymousClass1);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PagerSnapHelperImpl extends PagerSnapHelper {
        public PagerSnapHelperImpl() {
        }

        @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
        public final RecyclerView.SmoothScroller createScroller(RecyclerView.LayoutManager layoutManager) {
            if (!(layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider)) {
                return null;
            }
            COUIViewPager2 cOUIViewPager2 = COUIViewPager2.this;
            cOUIViewPager2.mAnimationConfig.getFlingScrollConfig();
            return new COUILinearSmoothScrollerImpl(cOUIViewPager2.mRecyclerView.getContext()) { // from class: com.coui.appcompat.viewpager.COUIViewPager2.PagerSnapHelperImpl.2
                {
                    COUIViewPager2 cOUIViewPager22 = COUIViewPager2.this;
                }

                @Override // androidx.recyclerview.widget.COUILinearSmoothScroller
                public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                    return 100.0f / displayMetrics.densityDpi;
                }

                @Override // androidx.recyclerview.widget.COUILinearSmoothScroller
                public final int calculateTimeForScrolling(int i) {
                    return Math.min(100, super.calculateTimeForScrolling(i));
                }

                @Override // com.coui.appcompat.viewpager.COUIViewPager2.COUILinearSmoothScrollerImpl, androidx.recyclerview.widget.COUILinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
                public final void onTargetFound(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
                    PagerSnapHelperImpl pagerSnapHelperImpl = PagerSnapHelperImpl.this;
                    int[] iArrCalculateDistanceToFinalSnap = pagerSnapHelperImpl.calculateDistanceToFinalSnap(COUIViewPager2.this.mRecyclerView.getLayoutManager(), view);
                    int i = iArrCalculateDistanceToFinalSnap[0];
                    int i2 = iArrCalculateDistanceToFinalSnap[1];
                    int iCalculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i), Math.abs(i2)));
                    if (iCalculateTimeForDeceleration > 0) {
                        action.update(i, i2, this.mDecelerateInterpolator, iCalculateTimeForDeceleration);
                    }
                }
            };
        }

        @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
        public final View findSnapView(RecyclerView.LayoutManager layoutManager) {
            COUIScrollEventAdapter cOUIScrollEventAdapter = COUIViewPager2.this.mFakeDragger.mCOUIScrollEventAdapter;
            return super.findSnapView(layoutManager);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RecyclerViewImpl extends COUIRecyclerView {
        public RecyclerViewImpl(Context context) {
            super(context);
            super.setDispatchEventWhileOverScrolling(true);
            setDispatchEventWhileScrollingThreshold(500);
        }

        @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView
        public final boolean fling(int i, int i2) {
            COUIViewPager2.this.mAnimationConfig.getClass();
            return super.fling(i, i2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        public CharSequence getAccessibilityClassName() {
            COUIViewPager2.this.mAccessibilityProvider.getClass();
            return super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setFromIndex(COUIViewPager2.this.mCurrentItem);
            accessibilityEvent.setToIndex(COUIViewPager2.this.mCurrentItem);
            accessibilityEvent.setSource(COUIViewPager2.this.mAccessibilityProvider.this$0);
            accessibilityEvent.setClassName("androidx.viewpager.widget.ViewPager");
        }

        @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return COUIViewPager2.this.mUserInputEnabled && super.onInterceptTouchEvent(motionEvent);
        }

        @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            return COUIViewPager2.this.mUserInputEnabled && super.onTouchEvent(motionEvent);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SmoothScrollToPosition implements Runnable {
        public int mPosition;
        public RecyclerView mRecyclerView;

        @Override // java.lang.Runnable
        public final void run() {
            this.mRecyclerView.smoothScrollToPosition(this.mPosition);
        }
    }

    public COUIViewPager2(Context context) {
        super(context);
        this.mTmpContainerRect = new Rect();
        this.mTmpChildRect = new Rect();
        this.mCurrentItemDirty = false;
        this.mExternalPageChangeCallbacks = new COUICompositeOnPageChangeCallback();
        this.mCurrentItemDataSetChangeObserver = new AnonymousClass1(this);
        this.mPendingCurrentItem = -1;
        this.mSavedItemAnimator = null;
        this.mSavedItemAnimatorPresent = false;
        this.mUserInputEnabled = true;
        this.mOffscreenPageLimit = -1;
        this.mInterpolator = new LinearInterpolator();
        this.mDuration = 500;
        this.mAnimationConfig = new AnimationConfig();
        initialize(context, null);
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.mRecyclerView.canScrollHorizontally(i);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return this.mRecyclerView.canScrollVertically(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        Parcelable parcelable = (Parcelable) sparseArray.get(getId());
        if (parcelable instanceof SavedState) {
            int i = ((SavedState) parcelable).mRecyclerViewId;
            sparseArray.put(this.mRecyclerView.getId(), (Parcelable) sparseArray.get(i));
            sparseArray.remove(i);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        restorePendingState();
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        this.mAccessibilityProvider.getClass();
        this.mAccessibilityProvider.getClass();
        return "androidx.viewpager.widget.ViewPager";
    }

    public RecyclerView.Adapter getAdapter() {
        return this.mRecyclerView.getAdapter();
    }

    public AnimationConfig getAnimationConfig() {
        return this.mAnimationConfig;
    }

    public int getCurrentItem() {
        return this.mCurrentItem;
    }

    public int getDuration() {
        return this.mDuration;
    }

    public Interpolator getInterpolator() {
        return this.mInterpolator;
    }

    public int getItemDecorationCount() {
        return this.mRecyclerView.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.mOffscreenPageLimit;
    }

    @SuppressLint({"WrongConstant"})
    public int getOrientation() {
        return this.mLayoutManager.getOrientation();
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        RecyclerViewImpl recyclerViewImpl = this.mRecyclerView;
        if (getOrientation() == 0) {
            height = recyclerViewImpl.getWidth() - recyclerViewImpl.getPaddingLeft();
            paddingBottom = recyclerViewImpl.getPaddingRight();
        } else {
            height = recyclerViewImpl.getHeight() - recyclerViewImpl.getPaddingTop();
            paddingBottom = recyclerViewImpl.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.mScrollEventAdapter.getScrollState();
    }

    public final void initialize(Context context, AttributeSet attributeSet) {
        PageAwareAccessibilityProvider pageAwareAccessibilityProvider = new PageAwareAccessibilityProvider();
        pageAwareAccessibilityProvider.this$0 = this;
        int i = 0;
        PageAwareAccessibilityProvider.AnonymousClass1 anonymousClass1 = new PageAwareAccessibilityProvider.AnonymousClass1(i);
        anonymousClass1.this$1 = pageAwareAccessibilityProvider;
        VarHandle.storeStoreFence();
        pageAwareAccessibilityProvider.mActionPageForward = anonymousClass1;
        int i2 = 1;
        PageAwareAccessibilityProvider.AnonymousClass1 anonymousClass12 = new PageAwareAccessibilityProvider.AnonymousClass1(i2);
        anonymousClass12.this$1 = pageAwareAccessibilityProvider;
        VarHandle.storeStoreFence();
        pageAwareAccessibilityProvider.mActionPageBackward = anonymousClass12;
        VarHandle.storeStoreFence();
        this.mAccessibilityProvider = pageAwareAccessibilityProvider;
        RecyclerViewImpl recyclerViewImpl = new RecyclerViewImpl(context);
        this.mRecyclerView = recyclerViewImpl;
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        recyclerViewImpl.setId(View.generateViewId());
        this.mRecyclerView.setDescendantFocusability(131072);
        LinearLayoutManagerImpl linearLayoutManagerImpl = new LinearLayoutManagerImpl(context);
        this.mLayoutManager = linearLayoutManagerImpl;
        this.mRecyclerView.setLayoutManager(linearLayoutManagerImpl);
        this.mRecyclerView.setScrollingTouchSlop(1);
        int[] iArr = R$styleable.ViewPager2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(0, 0));
            typedArrayObtainStyledAttributes.recycle();
            this.mRecyclerView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            this.mRecyclerView.addOnChildAttachStateChangeListener(new AnonymousClass4());
            COUIScrollEventAdapter cOUIScrollEventAdapter = new COUIScrollEventAdapter();
            cOUIScrollEventAdapter.mViewPager = this;
            RecyclerViewImpl recyclerViewImpl2 = this.mRecyclerView;
            cOUIScrollEventAdapter.mRecyclerView = recyclerViewImpl2;
            cOUIScrollEventAdapter.mLayoutManager = (LinearLayoutManager) recyclerViewImpl2.getLayoutManager();
            cOUIScrollEventAdapter.mScrollValues = new COUIScrollEventAdapter.ScrollEventValues();
            cOUIScrollEventAdapter.resetState$1();
            VarHandle.storeStoreFence();
            this.mScrollEventAdapter = cOUIScrollEventAdapter;
            COUIFakeDrag cOUIFakeDrag = new COUIFakeDrag();
            cOUIFakeDrag.mCOUIScrollEventAdapter = cOUIScrollEventAdapter;
            VarHandle.storeStoreFence();
            this.mFakeDragger = cOUIFakeDrag;
            PagerSnapHelperImpl pagerSnapHelperImpl = new PagerSnapHelperImpl();
            this.mPagerSnapHelper = pagerSnapHelperImpl;
            pagerSnapHelperImpl.attachToRecyclerView(this.mRecyclerView);
            this.mRecyclerView.addOnScrollListener(this.mScrollEventAdapter);
            COUICompositeOnPageChangeCallback cOUICompositeOnPageChangeCallback = new COUICompositeOnPageChangeCallback();
            this.mPageChangeEventDispatcher = cOUICompositeOnPageChangeCallback;
            this.mScrollEventAdapter.setOnPageChangeCallback(cOUICompositeOnPageChangeCallback);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(i);
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            AnonymousClass2 anonymousClass22 = new AnonymousClass2(i2);
            anonymousClass22.this$0 = this;
            VarHandle.storeStoreFence();
            this.mPageChangeEventDispatcher.mCallbacks.add(anonymousClass2);
            this.mPageChangeEventDispatcher.mCallbacks.add(anonymousClass22);
            PageAwareAccessibilityProvider pageAwareAccessibilityProvider2 = this.mAccessibilityProvider;
            RecyclerViewImpl recyclerViewImpl3 = this.mRecyclerView;
            pageAwareAccessibilityProvider2.getClass();
            recyclerViewImpl3.setImportantForAccessibility(2);
            AnonymousClass1 anonymousClass13 = new AnonymousClass1();
            anonymousClass13.this$0 = pageAwareAccessibilityProvider2;
            VarHandle.storeStoreFence();
            pageAwareAccessibilityProvider2.mAdapterDataObserver = anonymousClass13;
            COUIViewPager2 cOUIViewPager2 = pageAwareAccessibilityProvider2.this$0;
            if (cOUIViewPager2.getImportantForAccessibility() == 0) {
                cOUIViewPager2.setImportantForAccessibility(1);
            }
            COUICompositeOnPageChangeCallback cOUICompositeOnPageChangeCallback2 = this.mPageChangeEventDispatcher;
            cOUICompositeOnPageChangeCallback2.mCallbacks.add(this.mExternalPageChangeCallbacks);
            LinearLayoutManagerImpl linearLayoutManagerImpl2 = this.mLayoutManager;
            COUIPageTransformerAdapter cOUIPageTransformerAdapter = new COUIPageTransformerAdapter();
            cOUIPageTransformerAdapter.mLayoutManager = linearLayoutManagerImpl2;
            VarHandle.storeStoreFence();
            this.mPageTransformerAdapter = cOUIPageTransformerAdapter;
            this.mPageChangeEventDispatcher.mCallbacks.add(cOUIPageTransformerAdapter);
            RecyclerViewImpl recyclerViewImpl4 = this.mRecyclerView;
            attachViewToParent(recyclerViewImpl4, 0, recyclerViewImpl4.getLayoutParams());
            this.mFrameRateHelper = new COUlFrameRateScrollSceneHelper(true);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int itemCount;
        int itemCount2;
        int itemCount3;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        COUIViewPager2 cOUIViewPager2 = this.mAccessibilityProvider.this$0;
        if (cOUIViewPager2.getAdapter() == null) {
            itemCount = 0;
            itemCount2 = 0;
        } else if (cOUIViewPager2.getOrientation() == 1) {
            itemCount = cOUIViewPager2.getAdapter().getItemCount();
            itemCount2 = 0;
        } else {
            itemCount2 = cOUIViewPager2.getAdapter().getItemCount();
            itemCount = 0;
        }
        AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo).setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(itemCount, itemCount2, 0, false));
        RecyclerView.Adapter adapter = cOUIViewPager2.getAdapter();
        if (adapter == null || (itemCount3 = adapter.getItemCount()) == 0 || !cOUIViewPager2.mUserInputEnabled) {
            return;
        }
        if (cOUIViewPager2.mCurrentItem > 0) {
            accessibilityNodeInfo.addAction(8192);
        }
        if (cOUIViewPager2.mCurrentItem < itemCount3 - 1) {
            accessibilityNodeInfo.addAction(4096);
        }
        accessibilityNodeInfo.setScrollable(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = this.mRecyclerView.getMeasuredWidth();
        int measuredHeight = this.mRecyclerView.getMeasuredHeight();
        this.mTmpContainerRect.left = getPaddingLeft();
        this.mTmpContainerRect.right = (i3 - i) - getPaddingRight();
        this.mTmpContainerRect.top = getPaddingTop();
        this.mTmpContainerRect.bottom = (i4 - i2) - getPaddingBottom();
        Gravity.apply(8388659, measuredWidth, measuredHeight, this.mTmpContainerRect, this.mTmpChildRect);
        RecyclerViewImpl recyclerViewImpl = this.mRecyclerView;
        Rect rect = this.mTmpChildRect;
        recyclerViewImpl.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.mCurrentItemDirty) {
            updateCurrentItem();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        measureChild(this.mRecyclerView, i, i2);
        int measuredWidth = this.mRecyclerView.getMeasuredWidth();
        int measuredHeight = this.mRecyclerView.getMeasuredHeight();
        int measuredState = this.mRecyclerView.getMeasuredState();
        int paddingRight = getPaddingRight() + getPaddingLeft() + measuredWidth;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + measuredHeight;
        setMeasuredDimension(ViewGroup.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i, measuredState), ViewGroup.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, measuredState << 16));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.mPendingCurrentItem = savedState.mCurrentItem;
        this.mPendingAdapterState = savedState.mAdapterState;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.mRecyclerViewId = this.mRecyclerView.getId();
        int i = this.mPendingCurrentItem;
        if (i == -1) {
            i = this.mCurrentItem;
        }
        savedState.mCurrentItem = i;
        Parcelable parcelable = this.mPendingAdapterState;
        if (parcelable != null) {
            savedState.mAdapterState = parcelable;
            return savedState;
        }
        RecyclerView.Adapter adapter = this.mRecyclerView.getAdapter();
        if (adapter instanceof COUIFragmentStateAdapter) {
            savedState.mAdapterState = ((COUIFragmentStateAdapter) adapter).saveState();
        }
        return savedState;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        throw new IllegalStateException(getClass().getSimpleName().concat(" does not support direct child views"));
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        View viewFindSnapView;
        super.onVisibilityChanged(view, i);
        if (i != 0 || (viewFindSnapView = this.mPagerSnapHelper.findSnapView(this.mLayoutManager)) == null) {
            return;
        }
        int[] iArrCalculateDistanceToFinalSnap = this.mPagerSnapHelper.calculateDistanceToFinalSnap(this.mLayoutManager, viewFindSnapView);
        int i2 = iArrCalculateDistanceToFinalSnap[0];
        if (i2 == 0 && iArrCalculateDistanceToFinalSnap[1] == 0) {
            return;
        }
        this.mRecyclerView.smoothScrollBy(i2, iArrCalculateDistanceToFinalSnap[1]);
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        this.mAccessibilityProvider.getClass();
        if (i != 8192 && i != 4096) {
            return super.performAccessibilityAction(i, bundle);
        }
        PageAwareAccessibilityProvider pageAwareAccessibilityProvider = this.mAccessibilityProvider;
        pageAwareAccessibilityProvider.getClass();
        if (i != 8192 && i != 4096) {
            Timeline$$ExternalSyntheticBUOutline0.m();
            return false;
        }
        COUIViewPager2 cOUIViewPager2 = pageAwareAccessibilityProvider.this$0;
        pageAwareAccessibilityProvider.setCurrentItemFromAccessibilityCommand(i == 8192 ? cOUIViewPager2.getCurrentItem() - 1 : cOUIViewPager2.getCurrentItem() + 1);
        return true;
    }

    public final void restorePendingState() {
        RecyclerView.Adapter adapter;
        if (this.mPendingCurrentItem == -1 || (adapter = getAdapter()) == null) {
            return;
        }
        Parcelable parcelable = this.mPendingAdapterState;
        if (parcelable != null) {
            if (adapter instanceof COUIFragmentStateAdapter) {
                ((COUIFragmentStateAdapter) adapter).restoreState(parcelable);
            }
            this.mPendingAdapterState = null;
        }
        int iMax = Math.max(0, Math.min(this.mPendingCurrentItem, adapter.getItemCount() - 1));
        this.mCurrentItem = iMax;
        this.mPendingCurrentItem = -1;
        this.mRecyclerView.scrollToPosition(iMax);
        this.mAccessibilityProvider.updatePageAccessibilityActions();
    }

    public void setAdapter(RecyclerView.Adapter adapter) {
        RecyclerView.Adapter adapter2 = this.mRecyclerView.getAdapter();
        PageAwareAccessibilityProvider pageAwareAccessibilityProvider = this.mAccessibilityProvider;
        if (adapter2 != null) {
            adapter2.unregisterAdapterDataObserver(pageAwareAccessibilityProvider.mAdapterDataObserver);
        } else {
            pageAwareAccessibilityProvider.getClass();
        }
        if (adapter2 != null) {
            adapter2.unregisterAdapterDataObserver(this.mCurrentItemDataSetChangeObserver);
        }
        this.mRecyclerView.setAdapter(adapter);
        this.mCurrentItem = 0;
        restorePendingState();
        PageAwareAccessibilityProvider pageAwareAccessibilityProvider2 = this.mAccessibilityProvider;
        pageAwareAccessibilityProvider2.updatePageAccessibilityActions();
        if (adapter != null) {
            adapter.registerAdapterDataObserver(pageAwareAccessibilityProvider2.mAdapterDataObserver);
        }
        if (adapter != null) {
            adapter.registerAdapterDataObserver(this.mCurrentItemDataSetChangeObserver);
        }
    }

    public void setAnimationConfig(AnimationConfig animationConfig) {
        if (animationConfig == null) {
            animationConfig = new AnimationConfig();
        }
        this.mAnimationConfig = animationConfig;
    }

    public void setCurrentItem(int i) {
        COUIScrollEventAdapter cOUIScrollEventAdapter = this.mFakeDragger.mCOUIScrollEventAdapter;
        setCurrentItemInternal(i);
    }

    public final void setCurrentItemInternal(int i) {
        ViewPager2.OnPageChangeCallback onPageChangeCallback;
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter == null) {
            if (this.mPendingCurrentItem != -1) {
                this.mPendingCurrentItem = Math.max(i, 0);
                return;
            }
            return;
        }
        if (adapter.getItemCount() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i, 0), adapter.getItemCount() - 1);
        int i2 = this.mCurrentItem;
        if ((iMin == i2 && this.mScrollEventAdapter.mScrollState == 0) || iMin == i2) {
            return;
        }
        double relativeScrollPosition = i2;
        this.mCurrentItem = iMin;
        this.mAccessibilityProvider.updatePageAccessibilityActions();
        COUIScrollEventAdapter cOUIScrollEventAdapter = this.mScrollEventAdapter;
        if (cOUIScrollEventAdapter.mScrollState != 0) {
            relativeScrollPosition = cOUIScrollEventAdapter.getRelativeScrollPosition();
        }
        COUIScrollEventAdapter cOUIScrollEventAdapter2 = this.mScrollEventAdapter;
        cOUIScrollEventAdapter2.getClass();
        cOUIScrollEventAdapter2.mAdapterState = 2;
        boolean z = cOUIScrollEventAdapter2.mTarget != iMin;
        cOUIScrollEventAdapter2.mTarget = iMin;
        cOUIScrollEventAdapter2.dispatchStateChanged$1(2);
        if (z && (onPageChangeCallback = cOUIScrollEventAdapter2.mCallback) != null) {
            onPageChangeCallback.onPageSelected(iMin);
        }
        double d = iMin;
        double dAbs = Math.abs(d - relativeScrollPosition);
        RecyclerViewImpl recyclerViewImpl = this.mRecyclerView;
        if (dAbs <= 3.0d) {
            recyclerViewImpl.smoothScrollToPosition(iMin);
            return;
        }
        recyclerViewImpl.scrollToPosition(d > relativeScrollPosition ? iMin - 3 : iMin + 3);
        RecyclerViewImpl recyclerViewImpl2 = this.mRecyclerView;
        SmoothScrollToPosition smoothScrollToPosition = new SmoothScrollToPosition();
        smoothScrollToPosition.mPosition = iMin;
        smoothScrollToPosition.mRecyclerView = recyclerViewImpl2;
        VarHandle.storeStoreFence();
        recyclerViewImpl2.post(smoothScrollToPosition);
    }

    @Deprecated
    public void setCurrentItemWithoutAnimation(int i) {
        COUILog.i("COUIViewPager2", "call setCurrentItemWithoutAnimation item=" + i);
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter == null) {
            if (this.mPendingCurrentItem != -1) {
                this.mPendingCurrentItem = Math.max(i, 0);
            }
        } else {
            if (adapter.getItemCount() <= 0) {
                return;
            }
            this.mCurrentItem = Math.min(Math.max(i, 0), adapter.getItemCount() - 1);
        }
    }

    public void setDispatchEventWhileOverScrolling(boolean z) {
        this.mRecyclerView.setDispatchEventWhileOverScrolling(z);
    }

    public void setDispatchEventWhileScrolling(boolean z) {
        RecyclerViewImpl recyclerViewImpl = this.mRecyclerView;
        if (recyclerViewImpl != null) {
            recyclerViewImpl.setDispatchEventWhileScrolling(z);
        }
    }

    public void setDuration(int i) {
        this.mDuration = i;
    }

    public void setInterpolator(Interpolator interpolator) {
        this.mInterpolator = interpolator;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        super.setLayoutDirection(i);
        this.mAccessibilityProvider.updatePageAccessibilityActions();
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1 && i != -1) {
            Path$$ExternalSyntheticBUOutline0.m("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        } else {
            this.mOffscreenPageLimit = i;
            this.mRecyclerView.requestLayout();
        }
    }

    public void setOrientation(int i) {
        this.mLayoutManager.setOrientation(i);
        this.mAccessibilityProvider.updatePageAccessibilityActions();
    }

    public void setOverScrollEnable(boolean z) {
        this.mRecyclerView.setOverScrollEnable(z);
    }

    public void setPageTransformer(ViewPager2.PageTransformer pageTransformer) {
        boolean z = this.mSavedItemAnimatorPresent;
        if (pageTransformer != null) {
            if (!z) {
                this.mSavedItemAnimator = this.mRecyclerView.getItemAnimator();
                this.mSavedItemAnimatorPresent = true;
            }
            this.mRecyclerView.setItemAnimator(null);
        } else if (z) {
            this.mRecyclerView.setItemAnimator(this.mSavedItemAnimator);
            this.mSavedItemAnimator = null;
            this.mSavedItemAnimatorPresent = false;
        }
        if (pageTransformer == this.mPageTransformerAdapter.getPageTransformer()) {
            return;
        }
        this.mPageTransformerAdapter.setPageTransformer(pageTransformer);
        if (this.mPageTransformerAdapter.getPageTransformer() == null) {
            return;
        }
        double relativeScrollPosition = this.mScrollEventAdapter.getRelativeScrollPosition();
        int i = (int) relativeScrollPosition;
        float f = (float) (relativeScrollPosition - i);
        this.mPageTransformerAdapter.onPageScrolled(i, f, Math.round(getPageSize() * f));
    }

    public void setUserInputEnabled(boolean z) {
        this.mUserInputEnabled = z;
        this.mAccessibilityProvider.updatePageAccessibilityActions();
    }

    public final void updateCurrentItem() {
        PagerSnapHelperImpl pagerSnapHelperImpl = this.mPagerSnapHelper;
        if (pagerSnapHelperImpl == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Design assumption violated.");
            return;
        }
        View viewFindSnapView = pagerSnapHelperImpl.findSnapView(this.mLayoutManager);
        if (viewFindSnapView == null) {
            return;
        }
        int position = this.mLayoutManager.getPosition(viewFindSnapView);
        if (position != this.mCurrentItem && getScrollState() == 0) {
            this.mPageChangeEventDispatcher.onPageSelected(position);
        }
        this.mCurrentItemDirty = false;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.viewpager.COUIViewPager2$1, reason: invalid class name */
    public final class AnonymousClass1 extends RecyclerView.AdapterDataObserver {
        public final /* synthetic */ int $r8$classId = 1;
        public /* synthetic */ Object this$0;

        public AnonymousClass1(COUIViewPager2 cOUIViewPager2) {
            this.this$0 = cOUIViewPager2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onChanged() {
            switch (this.$r8$classId) {
                case 0:
                    COUIViewPager2 cOUIViewPager2 = (COUIViewPager2) this.this$0;
                    cOUIViewPager2.mCurrentItemDirty = true;
                    cOUIViewPager2.mScrollEventAdapter.mDataSetChangeHappened = true;
                    break;
                default:
                    ((PageAwareAccessibilityProvider) this.this$0).updatePageAccessibilityActions();
                    break;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i, int i2) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeInserted(int i, int i2) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeMoved(int i, int i2) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeRemoved(int i, int i2) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i, int i2, Object obj) {
            onChanged();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new AnonymousClass1();
        public Parcelable mAdapterState;
        public int mCurrentItem;
        public int mRecyclerViewId;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.mRecyclerViewId);
            parcel.writeInt(this.mCurrentItem);
            parcel.writeParcelable(this.mAdapterState, i);
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.coui.appcompat.viewpager.COUIViewPager2$SavedState$1, reason: invalid class name */
        public final class AnonymousClass1 implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel, null);
                savedState.mRecyclerViewId = parcel.readInt();
                savedState.mCurrentItem = parcel.readInt();
                savedState.mAdapterState = parcel.readParcelable(null);
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new SavedState[i];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
                SavedState savedState = new SavedState(parcel, classLoader);
                savedState.mRecyclerViewId = parcel.readInt();
                savedState.mCurrentItem = parcel.readInt();
                savedState.mAdapterState = parcel.readParcelable(classLoader);
                return savedState;
            }
        }
    }

    public COUIViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mTmpContainerRect = new Rect();
        this.mTmpChildRect = new Rect();
        this.mCurrentItemDirty = false;
        this.mExternalPageChangeCallbacks = new COUICompositeOnPageChangeCallback();
        this.mCurrentItemDataSetChangeObserver = new AnonymousClass1(this);
        this.mPendingCurrentItem = -1;
        this.mSavedItemAnimator = null;
        this.mSavedItemAnimatorPresent = false;
        this.mUserInputEnabled = true;
        this.mOffscreenPageLimit = -1;
        this.mInterpolator = new LinearInterpolator();
        this.mDuration = 500;
        this.mAnimationConfig = new AnimationConfig();
        initialize(context, attributeSet);
    }

    public COUIViewPager2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mTmpContainerRect = new Rect();
        this.mTmpChildRect = new Rect();
        this.mCurrentItemDirty = false;
        this.mExternalPageChangeCallbacks = new COUICompositeOnPageChangeCallback();
        this.mCurrentItemDataSetChangeObserver = new AnonymousClass1(this);
        this.mPendingCurrentItem = -1;
        this.mSavedItemAnimator = null;
        this.mSavedItemAnimatorPresent = false;
        this.mUserInputEnabled = true;
        this.mOffscreenPageLimit = -1;
        this.mInterpolator = new LinearInterpolator();
        this.mDuration = 500;
        this.mAnimationConfig = new AnimationConfig();
        initialize(context, attributeSet);
    }

    public COUIViewPager2(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mTmpContainerRect = new Rect();
        this.mTmpChildRect = new Rect();
        this.mCurrentItemDirty = false;
        this.mExternalPageChangeCallbacks = new COUICompositeOnPageChangeCallback();
        this.mCurrentItemDataSetChangeObserver = new AnonymousClass1(this);
        this.mPendingCurrentItem = -1;
        this.mSavedItemAnimator = null;
        this.mSavedItemAnimatorPresent = false;
        this.mUserInputEnabled = true;
        this.mOffscreenPageLimit = -1;
        this.mInterpolator = new LinearInterpolator();
        this.mDuration = 500;
        this.mAnimationConfig = new AnimationConfig();
        initialize(context, attributeSet);
    }
}
