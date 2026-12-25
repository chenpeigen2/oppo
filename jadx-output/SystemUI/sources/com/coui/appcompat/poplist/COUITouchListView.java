package com.coui.appcompat.poplist;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.AbsListView;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.android.systemui.R;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.list.COUIForegroundListView;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.scrollbar.COUIScrollBar;
import com.coui.appcompat.state.COUIMaskEffectDrawable;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUITouchListView extends COUIForegroundListView implements COUIScrollBar.COUIScrollable {
    public static final boolean COUI_DEBUG;
    public boolean mAllowDispatchEvent;
    public boolean mAllowScroll;
    public COUIScrollBar mCOUIScrollBar;
    public Rect mChildRectTemp;
    public final DividerAnimationController mDividerAnimationController;
    public View mDownView;
    public int mDownY;
    public boolean mInTalkbackMode;
    public boolean mIsDynamicSelection;
    public boolean mIsNeedVibrate;
    public List mItemHeightMap;
    public int mLastMotion;
    public int mLastTouchTarget;
    public Rect mParentRectTemp;
    public int mScrollY;
    public final int mScrollbarVerticalPadding;
    public int mTotalHeight;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.poplist.COUITouchListView$1, reason: invalid class name */
    public final class AnonymousClass1 implements AbsListView.OnScrollListener {
        public /* synthetic */ COUITouchListView this$0;

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
            List list = this.this$0.mItemHeightMap;
            if (list != null) {
                int iIntValue = ((Integer) ((ArrayList) list).get(i)).intValue();
                View childAt = absListView.getChildAt(0);
                if (childAt != null) {
                    iIntValue = (iIntValue - childAt.getHeight()) - childAt.getTop();
                }
                this.this$0.mScrollY = iIntValue;
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScrollStateChanged(AbsListView absListView, int i) {
            DividerAnimationController dividerAnimationController = this.this$0.mDividerAnimationController;
            if (dividerAnimationController.mScrollState != i) {
                if ((i == 1 || i == 2) && !dividerAnimationController.this$0.mIsDynamicSelection) {
                    for (Map.Entry entry : ((HashMap) dividerAnimationController.mDividerAnimations).entrySet()) {
                        COUISpringAnimation cOUISpringAnimation = (COUISpringAnimation) entry.getValue();
                        if (cOUISpringAnimation.mRunning) {
                            cOUISpringAnimation.cancelComplete();
                            ((View) entry.getKey()).setAlpha(1.0f);
                        }
                    }
                    dividerAnimationController.mNoNeedDoDividerAnimation = true;
                } else {
                    dividerAnimationController.mNoNeedDoDividerAnimation = false;
                }
                dividerAnimationController.mScrollState = i;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DividerAnimationController {
        public Map mDividerAnimations;
        public boolean mForceStopDividerAnimation;
        public boolean mNoNeedDoDividerAnimation;
        public int mScrollState;
        public /* synthetic */ COUITouchListView this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.coui.appcompat.poplist.COUITouchListView$DividerAnimationController$1, reason: invalid class name */
        public final class AnonymousClass1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
            public /* synthetic */ View val$dividerView;

            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
            public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
                this.val$dividerView.setAlpha(f);
            }
        }

        public final void dividerAnim(int i, boolean z) {
            COUITouchListView cOUITouchListView = this.this$0;
            int i2 = cOUITouchListView.mLastTouchTarget;
            if (i2 != -1 && COUITouchListView.canSelect(cOUITouchListView.getChildAt(i2 - cOUITouchListView.getFirstVisiblePosition()))) {
                float f = z ? 1.0f : 0.0f;
                int i3 = cOUITouchListView.mLastTouchTarget;
                if (i3 > 0 && (!z || i != -2)) {
                    startDividerAnimation(f, (i3 - 1) - cOUITouchListView.getFirstVisiblePosition());
                }
                if (cOUITouchListView.mLastTouchTarget < cOUITouchListView.getCount() - 1) {
                    if (z && i == 2) {
                        return;
                    }
                    startDividerAnimation(f, (cOUITouchListView.mLastTouchTarget + 1) - cOUITouchListView.getFirstVisiblePosition());
                }
            }
        }

        public final void startDividerAnimation(float f, int i) {
            COUITouchListView cOUITouchListView = this.this$0;
            View childAt = cOUITouchListView.getChildAt(i);
            if (childAt == null || this.mNoNeedDoDividerAnimation || this.mForceStopDividerAnimation || childAt.getAlpha() == f) {
                return;
            }
            int firstVisiblePosition = cOUITouchListView.getFirstVisiblePosition() + i;
            if (firstVisiblePosition < 0 || firstVisiblePosition >= cOUITouchListView.getAdapter().getCount()) {
                Log.e("COUITouchListView", "startDividerAnimation adapterPosition in error range！,getAdapter().getCount():" + cOUITouchListView.getAdapter().getCount() + ",position:" + i + ",getFirstVisiblePosition():" + cOUITouchListView.getFirstVisiblePosition());
                return;
            }
            if (cOUITouchListView.getAdapter().getItemViewType(firstVisiblePosition) == 2) {
                return;
            }
            COUISpringAnimation cOUISpringAnimation = (COUISpringAnimation) this.mDividerAnimations.get(childAt);
            if (cOUISpringAnimation == null) {
                cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
                COUISpringForce cOUISpringForce = new COUISpringForce();
                cOUISpringForce.setBounce(0.0f);
                cOUISpringForce.setResponse(0.25f);
                cOUISpringAnimation.setSpring(cOUISpringForce);
                cOUISpringAnimation.setMinimumVisibleChange(0.002f);
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.val$dividerView = childAt;
                VarHandle.storeStoreFence();
                cOUISpringAnimation.addUpdateListener(anonymousClass1);
                cOUISpringAnimation.setStartValue(1.0f);
                this.mDividerAnimations.put(childAt, cOUISpringAnimation);
            }
            cOUISpringAnimation.animateToFinalPosition(f);
        }
    }

    static {
        COUI_DEBUG = COUILog.LOG_DEBUG || Log.isLoggable("COUITouchListView", 3);
    }

    public COUITouchListView(Context context, AttributeSet attributeSet, int i, int i2) throws Resources.NotFoundException {
        super(context, attributeSet, i, i2);
        this.mAllowDispatchEvent = true;
        this.mAllowScroll = true;
        this.mIsNeedVibrate = true;
        this.mIsDynamicSelection = true;
        this.mTotalHeight = 0;
        this.mScrollY = 0;
        this.mLastMotion = -1;
        setVerticalFadingEdgeEnabled(true);
        setFadingEdgeLength(context.getResources().getDimensionPixelOffset(R.dimen.coui_popup_list_window_fade_edge_length));
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.coui_popup_list_window_scrollbar_vertical_padding);
        this.mScrollbarVerticalPadding = dimensionPixelOffset;
        DividerAnimationController dividerAnimationController = new DividerAnimationController();
        dividerAnimationController.this$0 = this;
        dividerAnimationController.mScrollState = 0;
        dividerAnimationController.mDividerAnimations = new HashMap();
        dividerAnimationController.mNoNeedDoDividerAnimation = false;
        dividerAnimationController.mForceStopDividerAnimation = false;
        VarHandle.storeStoreFence();
        this.mDividerAnimationController = dividerAnimationController;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        setOnScrollListener(anonymousClass1);
        COUIScrollBar.Builder builder = new COUIScrollBar.Builder(this);
        builder.scroller_margin_top = dimensionPixelOffset;
        builder.scroller_margin_bottom = dimensionPixelOffset;
        this.mCOUIScrollBar = builder.build();
        setDefaultFocusHighlightEnabled(false);
    }

    public static boolean canSelect(View view) {
        return view != null && (view.getBackground() instanceof COUIMaskEffectDrawable) && view.isEnabled();
    }

    @Override // android.view.View
    public final boolean awakenScrollBars() {
        COUIScrollBar cOUIScrollBar = this.mCOUIScrollBar;
        if (cOUIScrollBar == null) {
            return super.awakenScrollBars();
        }
        cOUIScrollBar.awakenScrollBars(2000L);
        return false;
    }

    public final void cancelLastItemSelect(MotionEvent motionEvent, int i) {
        View childAt = getChildAt(this.mLastTouchTarget - getFirstVisiblePosition());
        if (canSelect(childAt)) {
            dispatchTargetEvent(3, motionEvent, childAt);
            ((COUIMaskEffectDrawable) childAt.getBackground()).setTouchSelectExited();
            this.mDividerAnimationController.dividerAnim(i, true);
        }
        this.mLastTouchTarget = -1;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        COUIScrollBar cOUIScrollBar = this.mCOUIScrollBar;
        if (cOUIScrollBar != null) {
            cOUIScrollBar.dispatchDrawOver(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (this.mAllowDispatchEvent) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return false;
    }

    public final void dispatchTargetEvent(int i, MotionEvent motionEvent, View view) {
        this.mChildRectTemp = new Rect();
        this.mParentRectTemp = new Rect();
        getChildVisibleRect(view, this.mChildRectTemp, null);
        getLocalVisibleRect(this.mParentRectTemp);
        Rect rect = this.mChildRectTemp;
        int i2 = rect.left;
        Rect rect2 = this.mParentRectTemp;
        int i3 = i2 - rect2.left;
        int i4 = rect.top - rect2.top;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.setSource(-1);
        motionEventObtain.setLocation(x - i3, y - i4);
        motionEventObtain.setAction(i);
        view.dispatchTouchEvent(motionEventObtain);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        View childAt;
        if (!this.mAllowDispatchEvent) {
            return false;
        }
        if (!this.mAllowScroll && motionEvent.getActionMasked() == 2) {
            return true;
        }
        if (canScrollVertically(1) || canScrollVertically(-1)) {
            this.mIsDynamicSelection = false;
        } else {
            this.mIsDynamicSelection = true;
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (COUI_DEBUG) {
            Log.d("COUITouchListView", "dispatchTouchEvent actionMasked:" + MotionEvent.actionToString(actionMasked) + ",actionIndex:" + actionIndex + ",getPointerCount:" + motionEvent.getPointerCount());
        }
        if (actionMasked == 0) {
            this.mDownY = y;
            this.mInTalkbackMode = COUIAccessibilityUtil.isTalkbackEnabled(getContext());
            int iPointToPosition = pointToPosition(x, y);
            this.mLastTouchTarget = iPointToPosition;
            View childAt2 = getChildAt(iPointToPosition - getFirstVisiblePosition());
            this.mDownView = childAt2;
            if (canSelect(childAt2)) {
                this.mDividerAnimationController.dividerAnim(0, false);
                ((COUIMaskEffectDrawable) this.mDownView.getBackground()).setTouchEntered();
            }
        } else if (actionMasked == 1) {
            int i = this.mLastTouchTarget;
            if ((i != -1 && !this.mInTalkbackMode) || this.mLastMotion == 0) {
                View childAt3 = getChildAt(i - getFirstVisiblePosition());
                if (childAt3 != null) {
                    COUILog.d("COUITouchListView", "target = " + childAt3 + " lastTouchTarget = " + this.mLastTouchTarget + " item id at position = " + this.mLastTouchTarget);
                    int i2 = this.mLastTouchTarget;
                    performItemClick(childAt3, i2, getItemIdAtPosition(i2));
                    dispatchTargetEvent(1, motionEvent, childAt3);
                }
                this.mDividerAnimationController.dividerAnim(0, true);
                this.mLastTouchTarget = -1;
                this.mLastMotion = actionMasked;
                return false;
            }
            this.mDividerAnimationController.dividerAnim(0, true);
            this.mLastTouchTarget = -1;
        } else if (actionMasked == 2) {
            if (this.mLastTouchTarget != -1 && !this.mIsDynamicSelection && Math.abs(y - this.mDownY) > ViewConfiguration.get(getContext()).getScaledTouchSlop() && canSelect(this.mDownView)) {
                ((COUIMaskEffectDrawable) this.mDownView.getBackground()).setTouchExited();
                this.mDividerAnimationController.dividerAnim(0, true);
                this.mLastTouchTarget = -1;
            }
            int iPointToPosition2 = pointToPosition(x, y);
            if (iPointToPosition2 == -1 || motionEvent.getPointerCount() > 1 || this.mInTalkbackMode) {
                this.mLastMotion = actionMasked;
                cancelLastItemSelect(motionEvent, 0);
                return true;
            }
            if (iPointToPosition2 != this.mLastTouchTarget && DefaultAdapter.isDataIndex(iPointToPosition2) && this.mIsDynamicSelection && (childAt = getChildAt(iPointToPosition2 - getFirstVisiblePosition())) != null) {
                cancelLastItemSelect(motionEvent, canSelect(childAt) ? iPointToPosition2 - this.mLastTouchTarget : 0);
                if (canSelect(childAt)) {
                    dispatchTargetEvent(0, motionEvent, childAt);
                    ((COUIMaskEffectDrawable) childAt.getBackground()).setTouchSelectEntered();
                    if (this.mIsNeedVibrate) {
                        performHapticFeedback(302);
                    }
                    this.mLastTouchTarget = iPointToPosition2;
                    this.mDividerAnimationController.dividerAnim(0, false);
                }
            }
        } else if (actionMasked == 3) {
            cancelLastItemSelect(motionEvent, 0);
        } else if (actionMasked == 5) {
            this.mLastMotion = actionMasked;
            cancelLastItemSelect(motionEvent, 0);
            return true;
        }
        this.mLastMotion = actionMasked;
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.coui.appcompat.scrollbar.COUIScrollBar.COUIScrollable
    public COUIScrollBar getCOUIScrollDelegate() {
        return this.mCOUIScrollBar;
    }

    @Override // com.coui.appcompat.scrollbar.COUIScrollBar.COUIScrollable
    public View getCOUIScrollableView() {
        return this;
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        COUIScrollBar cOUIScrollBar = this.mCOUIScrollBar;
        if (cOUIScrollBar != null) {
            cOUIScrollBar.onAttachedToWindow();
            return;
        }
        COUIScrollBar.Builder builder = new COUIScrollBar.Builder(this);
        int i = this.mScrollbarVerticalPadding;
        builder.scroller_margin_top = i;
        builder.scroller_margin_bottom = i;
        this.mCOUIScrollBar = builder.build();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        COUIScrollBar cOUIScrollBar = this.mCOUIScrollBar;
        if (cOUIScrollBar != null) {
            cOUIScrollBar.mView = null;
            this.mCOUIScrollBar = null;
        }
        Iterator it = ((HashMap) this.mDividerAnimationController.mDividerAnimations).entrySet().iterator();
        while (it.hasNext()) {
            ((COUISpringAnimation) ((Map.Entry) it.next()).getValue()).cancel();
            it.remove();
        }
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        COUIScrollBar cOUIScrollBar = this.mCOUIScrollBar;
        if (cOUIScrollBar != null) {
            if (motionEvent.getActionMasked() == 0 ? cOUIScrollBar.onTouchEventInternal(motionEvent) : false) {
                return true;
            }
        }
        if (this.mIsDynamicSelection) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        COUIScrollBar cOUIScrollBar = this.mCOUIScrollBar;
        if (cOUIScrollBar == null || !cOUIScrollBar.onTouchEventInternal(motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        COUIScrollBar cOUIScrollBar = this.mCOUIScrollBar;
        if (cOUIScrollBar != null) {
            cOUIScrollBar.onVisibilityChanged(i);
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        COUIScrollBar cOUIScrollBar = this.mCOUIScrollBar;
        if (cOUIScrollBar != null && cOUIScrollBar.mIfShowWhenStateChange && i == 0) {
            cOUIScrollBar.awakenScrollBars(cOUIScrollBar.mScrollCache.scrollBarDefaultDelayBeforeFade * 4);
        }
    }

    public void setForceStopDividerAnimation(boolean z) {
        this.mDividerAnimationController.mForceStopDividerAnimation = z;
    }

    public void setIsNeedVibrate(boolean z) {
        this.mIsNeedVibrate = z;
    }

    @Override // com.coui.appcompat.scrollbar.COUIScrollBar.COUIScrollable
    public void setNewCOUIScrollDelegate(COUIScrollBar cOUIScrollBar) {
        if (cOUIScrollBar == null) {
            Path$$ExternalSyntheticBUOutline0.m("setNewFastScrollDelegate must NOT be NULL.");
        } else {
            this.mCOUIScrollBar = cOUIScrollBar;
            cOUIScrollBar.onAttachedToWindow();
        }
    }

    @Override // com.coui.appcompat.scrollbar.COUIScrollBar.COUIScrollable
    public final int superComputeVerticalScrollOffset() {
        return this.mScrollY;
    }

    @Override // com.coui.appcompat.scrollbar.COUIScrollBar.COUIScrollable
    public final int superComputeVerticalScrollRange() {
        return this.mTotalHeight;
    }

    @Override // com.coui.appcompat.scrollbar.COUIScrollBar.COUIScrollable
    public final void superOnTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
    }

    public COUITouchListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUITouchListView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public COUITouchListView(Context context) {
        this(context, null);
    }
}
