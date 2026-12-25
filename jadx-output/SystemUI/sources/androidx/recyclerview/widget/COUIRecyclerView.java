package androidx.recyclerview.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Interpolator;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroupAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.R;
import com.coui.appcompat.animation.COUIPhysicalAnimationUtil;
import com.coui.appcompat.appbar.SnapNestedScrollIdleProvider;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.preference.ListSelectedItemLayout;
import com.coui.appcompat.scroll.COUIFlingLocateHelper;
import com.coui.appcompat.scroll.COUIGradualStopHelper;
import com.coui.appcompat.scroll.COUIGradualStopOverScroller;
import com.coui.appcompat.scroll.COUIIOverScroller;
import com.coui.appcompat.scroll.COUILocateOverScroller;
import com.coui.appcompat.scroll.SpringOverScroller;
import com.coui.appcompat.scrollbar.COUIScrollBar;
import com.coui.appcompat.slideview.COUISlideView;
import com.coui.appcompat.uiutil.UIUtil;
import com.coui.appcompat.view.ViewNative;
import com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppInfo;
import com.support.recyclerview.R$styleable;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.WeakHashMap;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class COUIRecyclerView extends RecyclerView implements COUIScrollBar.COUIScrollable, SnapNestedScrollIdleProvider {
    public static final int CENTER_ALIGN = 2;
    private static final boolean COUI_DEBUG;
    private static final int CUSTOM_TOUCH_SLOP = 2;
    private static final int DEBUG_PAINT_TEXT_OFFSET_Y = 50;
    private static final int DEBUG_PAINT_TEXT_SIZE = 30;
    private static final float DEFAULT_INTERACTING_NESTED_SCROLL_ANGLE = 20.0f;
    private static final int DEFAULT_INTERACTING_NESTED_SCROLL_VELOCITY_THRESHOLD = 2500;
    private static final double DEGREE_TO_ARC_CONSTANT = 0.017453292519943295d;
    private static final int FLING_SCROLL_THRESHOLD = 1000;
    private static final int FLING_SCROLL_THRESHOLD_WHILE_OVER_SCROLLING = 6000;
    private static final float HORIZONTAL_SPRING_BACK_TENSION_MULTIPLE = 3.2f;
    private static final int INVALID_POINTER = -1;
    private static final int OVER_SCROLL_TOUCH_DURATION_THRESHOLD;
    private static final int OVER_SCROLL_TOUCH_OFFSET_THRESHOLD = 10;
    private static final int SLOW_SCROLL_THRESHOLD = 2500;
    public static final int START_ALIGN = 1;
    static final String TAG = "COUIRecyclerView";
    private static final float VERTICAL_SPRING_BACK_TENSION_MULTIPLE = 2.15f;
    final int FLING;
    final int OVER_FLING;
    final int OVER_SCROLLING;
    private final int SCROLLBARS_NONE;
    private final int SCROLLBARS_VERTICAL;
    final int SCROLLING;
    private float mAbortVelocityX;
    private float mAbortVelocityY;
    private boolean mAvoidAccidentalTouch;
    private COUILocateOverScroller mCOUILocateOverScroller;
    private COUIRecyclerDividerManager mCOUIRecyclerDividerManager;
    private COUIScrollBar mCOUIScrollBar;
    private float mClickVelocityX;
    private float mClickVelocityY;
    private float mDebugAbortVelocityX;
    private float mDebugAbortVelocityY;
    private Paint mDebugPaint;
    private int mDispatchEventVelocityThreshold;
    private boolean mEnableDispatchEventWhileOverScrolling;
    private boolean mEnableDispatchEventWhileScrolling;
    private boolean mEnableFlingSpeedIncrease;
    private boolean mEnableOptimizedScroll;
    private boolean mEnablePointerDown;
    private boolean mEnableVibrator;
    private float mEventFilterAngle;
    private float mFastFlingVelocity;
    private boolean mFixScrollTypeForOverScrolling;
    private float mFlingRatio;
    private float mFlingVelocityX;
    private float mFlingVelocityY;
    private COUIGradualStopHelper mGradualStopHelper;
    private boolean mIgnoreMotionEventTillDown;
    private int mInitialTouchX;
    private int mInitialTouchY;
    private RecyclerView.OnItemTouchListener mInterceptingOnItemTouchListener;
    private boolean mIsOverScrollingReverseFling;
    private boolean mIsTouchDownWhileOverScrolling;
    private boolean mIsTouchDownWhileSlowScrolling;
    private boolean mIsUseNativeOverScroll;
    private boolean mItemClickableWhileOverScrolling;
    private boolean mItemClickableWhileSlowScrolling;
    private int mLastTouchX;
    private int mLastTouchY;
    private COUIFlingLocateHelper mLocateHelper;
    private final int mMaxFlingVelocity;
    private final int mMinFlingVelocity;
    private final int[] mNestedOffsets;
    private RecyclerView.OnFlingListener mOnFlingListener;
    private ArrayList<RecyclerView.OnItemTouchListener> mOnItemTouchListeners;
    boolean mOverScrollEnable;
    private COUIIOverScroller mOverScroller;
    private int mOverflingDistance;
    private int mOverscrollDistance;
    private int mScreenHeight;
    private int mScreenWidth;
    private final int[] mScrollOffset;
    private int mScrollPointerId;
    private int mScrollState;
    private int mScrollType;
    private Drawable mScrollbarThumbVertical;
    private int mScrollbars;
    private int mScrollbarsSize;
    private int mSlowScrollThreshold;
    private boolean mSmoothScrollFlag;
    private SpringOverScroller mSpringOverScroller;
    private int mStyle;
    private int mTouchSlop;
    private long mTouchTime;
    private VelocityTracker mVelocityTracker;
    private float mVerticalSpringOverTension;
    private ViewFlinger mViewFlinger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public class COUIDividerItemDecoration extends RecyclerView.ItemDecoration {
        public final int mDividerColor;
        public final int mDividerStrokeWidth;
        public final int mOriginAlpha;
        public final Paint mPaint;
        public int mPressDividerAlpha;
        public int mPressDividerPos;
        public int mPrevTop;

        public COUIDividerItemDecoration(Context context) {
            this.mDividerColor = COUIContextUtil.getAttrColor(context, R.attr.couiColorDivider);
            this.mDividerStrokeWidth = Math.round(context.getResources().getDimension(R.dimen.coui_list_divider_height));
            Paint paint = new Paint(1);
            this.mPaint = paint;
            paint.setColor(this.mDividerColor);
            int alpha = this.mPaint.getAlpha();
            this.mOriginAlpha = alpha;
            this.mPressDividerAlpha = alpha;
        }

        public Drawable getDivider() {
            return null;
        }

        public int getDividerColor() {
            return this.mDividerColor;
        }

        public int getDividerInsetEnd(int i, RecyclerView recyclerView) {
            return 0;
        }

        public int getDividerInsetStart(int i, RecyclerView recyclerView) {
            return 0;
        }

        public int getDividerStrokeWidth() {
            return this.mDividerStrokeWidth;
        }

        public Paint getPaint() {
            return this.mPaint;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
            int childCount = recyclerView.getChildCount();
            this.mPrevTop = -1;
            int i = 0;
            while (i < childCount) {
                View childAt = recyclerView.getChildAt(i);
                if (shouldDrawDivider(i, recyclerView)) {
                    boolean z = childAt.getLayoutDirection() == 1;
                    int y = (int) (childAt.getY() + childAt.getHeight());
                    if (this.mPrevTop != y) {
                        this.mPrevTop = y;
                        int iMax = Math.max(1, this.mDividerStrokeWidth) + y;
                        int x = (int) (childAt.getX() + (z ? getDividerInsetEnd(i, recyclerView) : getDividerInsetStart(i, recyclerView)));
                        int x2 = (int) ((childAt.getX() + childAt.getWidth()) - (z ? getDividerInsetStart(i, recyclerView) : getDividerInsetEnd(i, recyclerView)));
                        int i2 = this.mPressDividerPos;
                        this.mPaint.setAlpha((i2 == i || i2 + (-1) == i) ? this.mPressDividerAlpha : this.mOriginAlpha);
                        canvas.drawRect(x, y, x2, iMax, this.mPaint);
                    }
                }
                i++;
            }
        }

        public void setPressDividerAlpha(int i) {
            this.mPressDividerAlpha = i;
        }

        public void setPressDividerPos(int i) {
            this.mPressDividerPos = i;
        }

        public boolean shouldDrawDivider(int i, RecyclerView recyclerView) {
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            return adapter == null || adapter.getItemCount() - 1 != i;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public interface ICOUIDividerDecorationInterface {
        boolean drawDivider();

        default View getDividerEndAlignView() {
            return null;
        }

        default int getDividerEndInset() {
            return 0;
        }

        default View getDividerStartAlignView() {
            return null;
        }

        default int getDividerStartInset() {
            return 0;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ViewFlinger implements Runnable {
        public boolean mEatRunOnAnimationRequest;
        public Interpolator mInterpolator;
        public int mLastFlingX;
        public int mLastFlingY;
        public boolean mReSchedulePostAnimationCallback;
        public /* synthetic */ COUIRecyclerView this$0;

        public final void postOnAnimation() {
            if (this.mEatRunOnAnimationRequest) {
                this.mReSchedulePostAnimationCallback = true;
                return;
            }
            this.this$0.removeCallbacks(this);
            COUIRecyclerView cOUIRecyclerView = this.this$0;
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            cOUIRecyclerView.postOnAnimation(this);
        }

        /* JADX WARN: Removed duplicated region for block: B:55:0x0162  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() {
            /*
                Method dump skipped, instructions count: 631
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.COUIRecyclerView.ViewFlinger.run():void");
        }

        public final void smoothScrollBy(int i, int i2, Interpolator interpolator, int i3) {
            int iRound;
            if (i3 == Integer.MIN_VALUE) {
                int iAbs = Math.abs(i);
                int iAbs2 = Math.abs(i2);
                boolean z = iAbs > iAbs2;
                int iSqrt = (int) Math.sqrt(0.0d);
                int iSqrt2 = (int) Math.sqrt((i2 * i2) + (i * i));
                COUIRecyclerView cOUIRecyclerView = this.this$0;
                int width = z ? cOUIRecyclerView.getWidth() : cOUIRecyclerView.getHeight();
                int i4 = width / 2;
                float f = width;
                float f2 = i4;
                float fSin = (((float) Math.sin((Math.min(1.0f, (iSqrt2 * 1.0f) / f) - 0.5f) * 0.47123894f)) * f2) + f2;
                if (iSqrt > 0) {
                    iRound = Math.round(Math.abs(fSin / iSqrt) * 1000.0f) * 4;
                } else {
                    if (!z) {
                        iAbs = iAbs2;
                    }
                    iRound = (int) (((iAbs / f) + 1.0f) * 300.0f);
                }
                i3 = Math.min(iRound, 2000);
            }
            int i5 = i3;
            if (interpolator == null) {
                interpolator = RecyclerView.sQuinticInterpolator;
            }
            if (this.mInterpolator != interpolator) {
                this.mInterpolator = interpolator;
                if (this.this$0.mOverScroller != null) {
                    this.this$0.mOverScroller.setInterpolator(interpolator);
                }
            }
            this.mLastFlingY = 0;
            this.mLastFlingX = 0;
            this.this$0.setScrollState(2);
            if (this.this$0.mOverScroller != null) {
                this.this$0.mOverScroller.startScroll(0, 0, i, i2, i5);
            }
            postOnAnimation();
        }

        public final void stop() {
            this.this$0.removeCallbacks(this);
            COUIRecyclerView cOUIRecyclerView = this.this$0;
            cOUIRecyclerView.initOverScroller(cOUIRecyclerView.getContext());
            COUIRecyclerView cOUIRecyclerView2 = this.this$0;
            float f = 0.0f;
            cOUIRecyclerView2.mAbortVelocityX = (cOUIRecyclerView2.mOverScroller == null || this.this$0.mOverScroller.getCurrVelocityX() == 0.0f) ? 0.0f : this.this$0.mFlingVelocityX;
            COUIRecyclerView cOUIRecyclerView3 = this.this$0;
            if (cOUIRecyclerView3.mOverScroller != null && this.this$0.mOverScroller.getCurrVelocityY() != 0.0f) {
                f = this.this$0.mFlingVelocityY;
            }
            cOUIRecyclerView3.mAbortVelocityY = f;
            if (this.this$0.mOverScroller != null) {
                this.this$0.mOverScroller.abortAnimation();
            }
            if (this.this$0.mSpringOverScroller != null) {
                this.this$0.mSpringOverScroller.abortAnimation();
            }
        }
    }

    /* renamed from: $r8$lambda$X8GlrLhaWlVnwo-nyyXmy8frEqE, reason: not valid java name */
    public static void m4693$r8$lambda$X8GlrLhaWlVnwonyyXmy8frEqE(COUIRecyclerView cOUIRecyclerView) {
        COUIFlingLocateHelper cOUIFlingLocateHelper = cOUIRecyclerView.mLocateHelper;
        if (cOUIFlingLocateHelper.mHorizontalItemAlign != 0) {
            cOUIFlingLocateHelper.snapToTargetExistingView();
        }
    }

    static {
        COUI_DEBUG = COUILog.LOG_DEBUG || Log.isLoggable(TAG, 3);
        OVER_SCROLL_TOUCH_DURATION_THRESHOLD = ViewConfiguration.getLongPressTimeout();
    }

    public COUIRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.SCROLLBARS_NONE = 0;
        this.SCROLLBARS_VERTICAL = 512;
        this.mFixScrollTypeForOverScrolling = true;
        this.mOverScrollEnable = true;
        this.SCROLLING = 0;
        this.FLING = 1;
        this.OVER_SCROLLING = 2;
        this.OVER_FLING = 3;
        this.mIsOverScrollingReverseFling = false;
        this.mScreenHeight = 0;
        this.mScreenWidth = 0;
        this.mItemClickableWhileSlowScrolling = true;
        this.mItemClickableWhileOverScrolling = true;
        this.mFastFlingVelocity = 1000.0f;
        this.mAvoidAccidentalTouch = true;
        this.mDebugPaint = new Paint();
        this.mEnableFlingSpeedIncrease = true;
        this.mEnableOptimizedScroll = true;
        this.mSmoothScrollFlag = false;
        this.mEnableDispatchEventWhileScrolling = false;
        this.mEnableDispatchEventWhileOverScrolling = false;
        this.mDispatchEventVelocityThreshold = 2500;
        this.mEventFilterAngle = DEFAULT_INTERACTING_NESTED_SCROLL_ANGLE;
        this.mScrollbars = 0;
        this.mSlowScrollThreshold = 2500;
        this.mScrollState = 0;
        this.mScrollPointerId = -1;
        this.mScrollOffset = new int[2];
        this.mNestedOffsets = new int[2];
        this.mVerticalSpringOverTension = VERTICAL_SPRING_BACK_TENSION_MULTIPLE;
        this.mEnablePointerDown = true;
        this.mFlingRatio = 1.0f;
        this.mEnableVibrator = true;
        if (attributeSet == null || attributeSet.getStyleAttribute() == 0) {
            this.mStyle = i;
        } else {
            this.mStyle = attributeSet.getStyleAttribute();
        }
        if (context != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.COUIRecyclerView, i, 0);
            this.mScrollbars = typedArrayObtainStyledAttributes.getInteger(3, 0);
            this.mScrollbarsSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
            this.mScrollbarThumbVertical = typedArrayObtainStyledAttributes.getDrawable(2);
            this.mEnableVibrator = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.mViewFlinger == null) {
            ViewFlinger viewFlinger = new ViewFlinger();
            viewFlinger.this$0 = this;
            viewFlinger.mInterpolator = RecyclerView.sQuinticInterpolator;
            viewFlinger.mEatRunOnAnimationRequest = false;
            viewFlinger.mReSchedulePostAnimationCallback = false;
            VarHandle.storeStoreFence();
            this.mViewFlinger = viewFlinger;
        }
        if (this.mOnItemTouchListeners == null) {
            this.mOnItemTouchListeners = new ArrayList<>();
        }
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mMinFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mMaxFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        setSlowScrollThreshold(2500);
        int i2 = context.getResources().getDisplayMetrics().heightPixels;
        this.mOverscrollDistance = i2;
        this.mOverflingDistance = i2;
        if (COUI_DEBUG) {
            StringBuilder sb = new StringBuilder("COUIRecyclerView: overscroll_mode: ");
            sb.append(getOverScrollMode());
            sb.append(" mOverScrollEnable: ");
            ChildHelper$$ExternalSyntheticOutline0.m(TAG, sb, this.mOverScrollEnable);
        }
        initOverScroller(context);
        COUIFlingLocateHelper cOUIFlingLocateHelper = new COUIFlingLocateHelper();
        cOUIFlingLocateHelper.mHorizontalItemAlign = 0;
        cOUIFlingLocateHelper.mEnableSnapToCenter = true;
        COUIFlingLocateHelper.AnonymousClass1 anonymousClass1 = new COUIFlingLocateHelper.AnonymousClass1();
        anonymousClass1.this$0 = cOUIFlingLocateHelper;
        anonymousClass1.mScrolled = false;
        VarHandle.storeStoreFence();
        cOUIFlingLocateHelper.mAlignScrollListener = anonymousClass1;
        this.mLocateHelper = cOUIFlingLocateHelper;
        cOUIFlingLocateHelper.mRecyclerView = this;
        cOUIFlingLocateHelper.mContext = getContext();
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        this.mScreenWidth = displayMetrics.widthPixels;
        this.mScreenHeight = displayMetrics.heightPixels;
        int i3 = this.mTouchSlop;
        COUIRecyclerDividerManager cOUIRecyclerDividerManager = new COUIRecyclerDividerManager();
        cOUIRecyclerDividerManager.mPressDividerChildIndex = -1;
        cOUIRecyclerDividerManager.mRecyclerView = this;
        cOUIRecyclerDividerManager.mTouchSlop = i3;
        cOUIRecyclerDividerManager.setEnablePressHideDivider(true);
        this.mCOUIRecyclerDividerManager = cOUIRecyclerDividerManager;
        if (this.mScrollbars == 512) {
            COUIScrollBar cOUIScrollBarBuild = new COUIScrollBar.Builder(this).build();
            this.mCOUIScrollBar = cOUIScrollBarBuild;
            int i4 = this.mScrollbarsSize;
            if (i4 != 0) {
                cOUIScrollBarBuild.setThumbSize(i4);
            }
            Drawable drawable = this.mScrollbarThumbVertical;
            if (drawable != null) {
                this.mCOUIScrollBar.setThumbDrawable(drawable);
            }
        }
    }

    public static boolean access$1300(COUIRecyclerView cOUIRecyclerView, View view, int i) {
        COUIRecyclerDividerManager cOUIRecyclerDividerManager = cOUIRecyclerView.mCOUIRecyclerDividerManager;
        if (cOUIRecyclerDividerManager.mEnablePressHideDivider) {
            View childAt = cOUIRecyclerDividerManager.mRecyclerView.getChildAt(i + 1);
            if ((childAt instanceof COUISlideView) && !((COUISlideView) childAt).drawDivider()) {
                return false;
            }
            if ((view instanceof COUISlideView) && !((COUISlideView) view).drawDivider()) {
                return false;
            }
        }
        return true;
    }

    public static void access$300(COUIRecyclerView cOUIRecyclerView) {
        if (cOUIRecyclerView.mEnableVibrator) {
            cOUIRecyclerView.performHapticFeedback(307);
        }
    }

    private float getVelocityAlongScrollableDirection() {
        COUIIOverScroller cOUIIOverScroller;
        COUIIOverScroller cOUIIOverScroller2;
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (!(layoutManager instanceof LinearLayoutManager)) {
            return 0.0f;
        }
        if (layoutManager.canScrollHorizontally() && (cOUIIOverScroller2 = this.mOverScroller) != null) {
            return cOUIIOverScroller2.getCurrVelocityX();
        }
        if (!layoutManager.canScrollVertically() || (cOUIIOverScroller = this.mOverScroller) == null) {
            return 0.0f;
        }
        return cOUIIOverScroller.getCurrVelocityY();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void addOnItemTouchListener(RecyclerView.OnItemTouchListener onItemTouchListener) {
        if (this.mOnItemTouchListeners == null) {
            this.mOnItemTouchListeners = new ArrayList<>();
        }
        this.mOnItemTouchListeners.add(onItemTouchListener);
    }

    @Override // android.view.View
    public boolean awakenScrollBars() {
        COUIScrollBar cOUIScrollBar = this.mCOUIScrollBar;
        if (cOUIScrollBar == null) {
            return super.awakenScrollBars();
        }
        cOUIScrollBar.awakenScrollBars(2000L);
        return false;
    }

    public void cancelHorizontalItemAlign() {
        COUIFlingLocateHelper cOUIFlingLocateHelper = this.mLocateHelper;
        cOUIFlingLocateHelper.mHorizontalItemAlign = 0;
        cOUIFlingLocateHelper.mRecyclerView.removeOnScrollListener(cOUIFlingLocateHelper.mAlignScrollListener);
    }

    public final void cancelScroll() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        stopNestedScroll(0);
        setScrollState(0);
        ViewNative.setScrollX(0, this);
        ViewNative.setScrollY(0, this);
        this.mScrollType = 0;
    }

    @Override // android.view.View
    public void computeScroll() {
        SpringOverScroller springOverScroller;
        if (this.mIsOverScrollingReverseFling) {
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            if (scrollX == 0 && scrollY == 0) {
                overScrollBy(-scrollX, -scrollY, scrollX, scrollY, 0, 0, 0, 0, false);
                onScrollChanged(getScrollX(), getScrollY(), scrollX, scrollY);
                this.mIsOverScrollingReverseFling = false;
                SpringOverScroller springOverScroller2 = this.mSpringOverScroller;
                int currVelocityX = springOverScroller2 != null ? (int) springOverScroller2.getCurrVelocityX() : 0;
                SpringOverScroller springOverScroller3 = this.mSpringOverScroller;
                int currVelocityY = springOverScroller3 != null ? (int) springOverScroller3.getCurrVelocityY() : 0;
                SpringOverScroller springOverScroller4 = this.mSpringOverScroller;
                if (springOverScroller4 != null) {
                    springOverScroller4.abortAnimation();
                }
                setScrollState(0);
                fling(currVelocityX, currVelocityY);
                return;
            }
        }
        if (this.mOverScrollEnable) {
            int i = this.mScrollType;
            if ((i == 2 || i == 3) && (springOverScroller = this.mSpringOverScroller) != null && springOverScroller.computeScrollOffset()) {
                int scrollX2 = getScrollX();
                int scrollY2 = getScrollY();
                int cOUICurrX = springOverScroller.getCOUICurrX();
                int cOUICurrY = springOverScroller.getCOUICurrY();
                if (scrollX2 != cOUICurrX || scrollY2 != cOUICurrY) {
                    int i2 = this.mOverflingDistance;
                    overScrollBy(cOUICurrX - scrollX2, cOUICurrY - scrollY2, scrollX2, scrollY2, 0, 0, i2, i2, false);
                    onScrollChanged(getScrollX(), getScrollY(), scrollX2, scrollY2);
                }
                if (springOverScroller.isCOUIFinished()) {
                    setScrollState(0);
                } else {
                    setScrollState(2);
                }
                if (awakenScrollBars()) {
                    return;
                }
                postInvalidateOnAnimation();
            }
        }
    }

    public boolean disallowInterceptWhenIsOverScrolling() {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (COUI_DEBUG) {
            this.mDebugPaint.setTextSize(30.0f);
            this.mDebugPaint.setColor(-65536);
            canvas.drawText("isOverScrolling: " + isOverScrolling$1(), getWidth() / 2.0f, (getHeight() / 2.0f) - 50.0f, this.mDebugPaint);
            canvas.drawText("X: FlingVX: " + this.mFlingVelocityX + ", ClickVX: " + this.mClickVelocityX, getWidth() / 2.0f, getHeight() / 2.0f, this.mDebugPaint);
            canvas.drawText("Y: FlingVY: " + this.mFlingVelocityY + ", ClickVY: " + this.mClickVelocityY, getWidth() / 2.0f, (getHeight() / 2.0f) + 50.0f, this.mDebugPaint);
            canvas.drawText("AbortVX:" + this.mDebugAbortVelocityX + ", AbortVY:" + this.mDebugAbortVelocityY, getWidth() / 2.0f, (getHeight() / 2.0f) + 100.0f, this.mDebugPaint);
        }
        COUIScrollBar cOUIScrollBar = this.mCOUIScrollBar;
        if (cOUIScrollBar != null) {
            cOUIScrollBar.dispatchDrawOver(canvas);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        COUIRecyclerDividerManager cOUIRecyclerDividerManager = this.mCOUIRecyclerDividerManager;
        float f = 0.0f;
        if (cOUIRecyclerDividerManager.mEnablePressHideDivider) {
            if (motionEvent.getAction() == 0) {
                cOUIRecyclerDividerManager.mIsPress = true;
                cOUIRecyclerDividerManager.mInitialTouchY = (int) (motionEvent.getY() + 0.5f);
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                COUIRecyclerView cOUIRecyclerView = cOUIRecyclerDividerManager.mRecyclerView;
                View viewFindChildViewUnder = cOUIRecyclerView.findChildViewUnder(x, y);
                if (viewFindChildViewUnder == 0) {
                    cOUIRecyclerDividerManager.mPressDividerChildIndex = -1;
                } else {
                    if (!(viewFindChildViewUnder instanceof ListSelectedItemLayout ? ((ListSelectedItemLayout) viewFindChildViewUnder).mBackgroundAnimationEnabled : true)) {
                        cOUIRecyclerDividerManager.mPressDividerChildIndex = -1;
                    } else if (cOUIRecyclerView.getAdapter() instanceof PreferenceGroupAdapter) {
                        Preference item = ((PreferenceGroupAdapter) cOUIRecyclerView.getAdapter()).getItem(cOUIRecyclerView.getChildAdapterPosition(viewFindChildViewUnder));
                        if (item == null || !item.isEnabled()) {
                            cOUIRecyclerDividerManager.mPressDividerChildIndex = -1;
                        } else {
                            cOUIRecyclerDividerManager.mPressDividerChildIndex = cOUIRecyclerView.indexOfChild(viewFindChildViewUnder);
                            cOUIRecyclerDividerManager.ensureSpringAnimation();
                            cOUIRecyclerDividerManager.mSpringAnimation.setStartValue(cOUIRecyclerDividerManager.mDividerAlpha);
                            cOUIRecyclerDividerManager.mSpringAnimation.animateToFinalPosition(0.0f);
                        }
                    } else if (!(viewFindChildViewUnder instanceof ICOUIBaseListItemView) || ((ICOUIBaseListItemView) viewFindChildViewUnder).getItemEnabled()) {
                        cOUIRecyclerDividerManager.mPressDividerChildIndex = cOUIRecyclerView.indexOfChild(viewFindChildViewUnder);
                        cOUIRecyclerDividerManager.ensureSpringAnimation();
                        cOUIRecyclerDividerManager.mSpringAnimation.setStartValue(cOUIRecyclerDividerManager.mDividerAlpha);
                        cOUIRecyclerDividerManager.mSpringAnimation.animateToFinalPosition(0.0f);
                    } else {
                        cOUIRecyclerDividerManager.mPressDividerChildIndex = -1;
                    }
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                cOUIRecyclerDividerManager.executeDividerShowAnim();
            } else if (motionEvent.getAction() == 2 && Math.abs(((int) (motionEvent.getY() + 0.5f)) - cOUIRecyclerDividerManager.mInitialTouchY) > cOUIRecyclerDividerManager.mTouchSlop && cOUIRecyclerDividerManager.mIsPress) {
                cOUIRecyclerDividerManager.executeDividerShowAnim();
            }
        }
        if (motionEvent.getActionMasked() == 1 && isOverScrolling$1() && this.mScrollType == 3) {
            this.mScrollType = 2;
        }
        if (this.mEnableDispatchEventWhileScrolling || (this.mEnableDispatchEventWhileOverScrolling && isOverScrolling$1())) {
            float velocityAlongScrollableDirection = getVelocityAlongScrollableDirection();
            if (motionEvent.getActionMasked() == 0 && this.mDispatchEventVelocityThreshold >= Math.abs(velocityAlongScrollableDirection)) {
                COUIIOverScroller cOUIIOverScroller = this.mOverScroller;
                this.mAbortVelocityX = (cOUIIOverScroller == null || cOUIIOverScroller.getCurrVelocityX() == 0.0f) ? 0.0f : this.mFlingVelocityX;
                COUIIOverScroller cOUIIOverScroller2 = this.mOverScroller;
                if (cOUIIOverScroller2 != null && cOUIIOverScroller2.getCurrVelocityY() != 0.0f) {
                    f = this.mFlingVelocityY;
                }
                this.mAbortVelocityY = f;
                COUIIOverScroller cOUIIOverScroller3 = this.mOverScroller;
                if (cOUIIOverScroller3 != null) {
                    cOUIIOverScroller3.abortAnimation();
                }
                stopScroll();
            }
        }
        if (isOverScrolling$1() && (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3)) {
            SpringOverScroller springOverScroller = this.mSpringOverScroller;
            if (springOverScroller != null && springOverScroller.springBack(getScrollX(), getScrollY(), 0, 0, 0, 0) && this.mScrollState != 0) {
                this.mScrollState = 0;
                dispatchOnScrollStateChanged(0);
            }
            if (!isClickEvent$1(motionEvent) && this.mEnableVibrator) {
                performHapticFeedback(307);
            }
            postInvalidateOnAnimation();
        }
        if (motionEvent.getActionMasked() != 5 || this.mEnablePointerDown) {
            return super.dispatchTouchEvent(motionEvent);
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        return true;
    }

    public void enableFrameRate(boolean z) {
        this.mSpringOverScroller.mFrameRateHelper.enableFrameRate(z);
        this.mCOUILocateOverScroller.mFrameRateHelper.enableFrameRate(z);
    }

    public final boolean findInterceptingOnItemTouchListener(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.mOnItemTouchListeners.size();
        for (int i = 0; i < size; i++) {
            RecyclerView.OnItemTouchListener onItemTouchListener = this.mOnItemTouchListeners.get(i);
            if (onItemTouchListener.onInterceptTouchEvent(this, motionEvent) && action != 3) {
                this.mInterceptingOnItemTouchListener = onItemTouchListener;
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v22 */
    @Override // androidx.recyclerview.widget.RecyclerView
    public boolean fling(int i, int i2) {
        RecyclerView.LayoutManager layoutManager = this.mLayout;
        if (layoutManager == null) {
            Log.e(TAG, "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (!this.mLayoutSuppressed) {
            int iCanScrollHorizontally = layoutManager.canScrollHorizontally();
            boolean zCanScrollVertically = this.mLayout.canScrollVertically();
            int i3 = (iCanScrollHorizontally == 0 || Math.abs(i) < this.mMinFlingVelocity) ? 0 : i;
            int i4 = (!zCanScrollVertically || Math.abs(i2) < this.mMinFlingVelocity) ? 0 : i2;
            if (i3 != 0 || i4 != 0) {
                float f = i3;
                float f2 = i4;
                if (!dispatchNestedPreFling(f, f2)) {
                    this.mScrollType = 1;
                    boolean z = iCanScrollHorizontally != 0 || zCanScrollVertically;
                    dispatchNestedFling(f, f2, z);
                    RecyclerView.OnFlingListener onFlingListener = this.mOnFlingListener;
                    if (onFlingListener != null && onFlingListener.onFling(i3, i4)) {
                        return true;
                    }
                    if (z) {
                        if (zCanScrollVertically) {
                            iCanScrollHorizontally = (iCanScrollHorizontally == true ? 1 : 0) | 2;
                        }
                        startNestedScroll(iCanScrollHorizontally, 1);
                        int i5 = this.mMaxFlingVelocity;
                        int iMax = Math.max(-i5, Math.min(i3, i5));
                        int i6 = this.mMaxFlingVelocity;
                        int iMax2 = Math.max(-i6, Math.min(i4, i6));
                        ViewFlinger viewFlinger = this.mViewFlinger;
                        viewFlinger.this$0.mFlingVelocityX = iMax;
                        viewFlinger.this$0.mFlingVelocityY = iMax2;
                        viewFlinger.this$0.setScrollState(2);
                        viewFlinger.mLastFlingY = 0;
                        viewFlinger.mLastFlingX = 0;
                        Interpolator interpolator = viewFlinger.mInterpolator;
                        Interpolator interpolator2 = RecyclerView.sQuinticInterpolator;
                        if (interpolator != interpolator2) {
                            viewFlinger.mInterpolator = interpolator2;
                            if (viewFlinger.this$0.mOverScroller != null) {
                                viewFlinger.this$0.mOverScroller.setInterpolator(interpolator2);
                            }
                        }
                        if (viewFlinger.this$0.mOverScroller != null) {
                            viewFlinger.this$0.mOverScroller.fling(0, 0, iMax, iMax2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                            viewFlinger.this$0.mOverScroller.setFinalX(viewFlinger.this$0.mLocateHelper.getTargetViewDistance(viewFlinger.this$0.mOverScroller.getCOUIFinalX()));
                        }
                        viewFlinger.postOnAnimation();
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.coui.appcompat.scrollbar.COUIScrollBar.COUIScrollable
    public COUIScrollBar getCOUIScrollDelegate() {
        return this.mCOUIScrollBar;
    }

    @Override // com.coui.appcompat.scrollbar.COUIScrollBar.COUIScrollable
    public View getCOUIScrollableView() {
        return this;
    }

    public int getHorizontalItemAlign() {
        return this.mLocateHelper.getHorizontalItemAlign();
    }

    public boolean getIsUseNativeOverScroll() {
        return this.mIsUseNativeOverScroll;
    }

    public COUIFlingLocateHelper getLocateHelper() {
        return this.mLocateHelper;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public int getMaxFlingVelocity() {
        return this.mMaxFlingVelocity;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public int getMinFlingVelocity() {
        return this.mMinFlingVelocity;
    }

    public COUILocateOverScroller getNativeOverScroller() {
        return this.mCOUILocateOverScroller;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public RecyclerView.OnFlingListener getOnFlingListener() {
        return this.mOnFlingListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public int getScrollState() {
        return this.mScrollState;
    }

    @Override // com.coui.appcompat.appbar.SnapNestedScrollIdleProvider
    public int getSnapNestedScrollOffset() {
        return computeVerticalScrollOffset();
    }

    public ViewFlinger getViewFlinger() {
        return this.mViewFlinger;
    }

    public final boolean hookIfNeedInterceptMoveEvent$1(float f, float f2) {
        return !(this.mEnableDispatchEventWhileScrolling || (this.mEnableDispatchEventWhileOverScrolling && isOverScrolling$1())) || f == 0.0f || ((double) Math.abs(f2 / f)) > Math.tan(((double) this.mEventFilterAngle) * DEGREE_TO_ARC_CONSTANT);
    }

    public final void initOverScroller(Context context) {
        if (this.mOverScroller == null) {
            this.mVerticalSpringOverTension = VERTICAL_SPRING_BACK_TENSION_MULTIPLE;
            this.mSpringOverScroller = new SpringOverScroller(context);
            this.mCOUILocateOverScroller = new COUILocateOverScroller(context);
            enableFrameRate(true);
            setIsUseNativeOverScroll(false);
            setEnableFlingSpeedIncrease(this.mEnableFlingSpeedIncrease);
        }
    }

    public void invalidateParentIfNeeded() {
        if (isHardwareAccelerated() && (getParent() instanceof View)) {
            ((View) getParent()).invalidate();
        }
    }

    public final boolean isClickEvent$1(MotionEvent motionEvent) {
        int x = (int) (motionEvent.getX() - this.mInitialTouchX);
        int y = (int) (motionEvent.getY() - this.mInitialTouchY);
        int iSqrt = (int) Math.sqrt((y * y) + (x * x));
        long jCurrentTimeMillis = System.currentTimeMillis() - this.mTouchTime;
        if (COUI_DEBUG) {
            Log.d(TAG, "onTouchEvent: ACTION_UP. touchDuration = " + jCurrentTimeMillis + ", offset = " + iSqrt);
        }
        return jCurrentTimeMillis < ((long) OVER_SCROLL_TOUCH_DURATION_THRESHOLD) && iSqrt < 10;
    }

    public boolean isEnableFlingSpeedIncrease() {
        SpringOverScroller springOverScroller = this.mSpringOverScroller;
        if (springOverScroller != null) {
            return springOverScroller.mEnableFlingSpeedIncrease;
        }
        return false;
    }

    public final boolean isOverScrolling$1() {
        if (!this.mOverScrollEnable) {
            return false;
        }
        int i = this.mScrollType;
        return (i == 2 || i == 3) && isOverScrollingInScrollableDirection();
    }

    public final boolean isOverScrollingInScrollableDirection() {
        RecyclerView.LayoutManager layoutManager = this.mLayout;
        if (layoutManager == null) {
            return false;
        }
        return (layoutManager.canScrollVertically() && this.mLayout.canScrollHorizontally()) ? (getScrollY() == 0 || getScrollX() == 0) ? false : true : this.mLayout.canScrollVertically() ? getScrollY() != 0 : this.mLayout.canScrollHorizontally() && getScrollX() != 0;
    }

    public boolean isSnapNestedScrollIdle() {
        return getScrollState() == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        cancelScroll();
        COUIScrollBar cOUIScrollBar = this.mCOUIScrollBar;
        if (cOUIScrollBar != null) {
            cOUIScrollBar.onAttachedToWindow();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        SpringOverScroller springOverScroller = this.mSpringOverScroller;
        if (springOverScroller != null) {
            springOverScroller.mCancelCallback = true;
        }
        COUIScrollBar cOUIScrollBar = this.mCOUIScrollBar;
        if (cOUIScrollBar != null) {
            cOUIScrollBar.mView = null;
            this.mCOUIScrollBar = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0017  */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 620
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.COUIRecyclerView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        if (getScrollY() == i2 && getScrollX() == i) {
            return;
        }
        if (COUI_DEBUG) {
            ExifInterface$$ExternalSyntheticOutline1.m("onOverScrolled: scrollX: ", i, i2, " scrollY: ", TAG);
        }
        if (this.mScrollType == 3) {
            i = (int) (COUIPhysicalAnimationUtil.calcOverFlingDecelerateDist(0, i, this.mScreenWidth) * this.mFlingRatio);
            i2 = (int) (COUIPhysicalAnimationUtil.calcOverFlingDecelerateDist(0, i2, this.mScreenHeight) * this.mFlingRatio);
        }
        onScrollChanged(i, i2, getScrollX(), getScrollY());
        ViewNative.setScrollX(i, this);
        ViewNative.setScrollY(i2, this);
        invalidateParentIfNeeded();
        awakenScrollBars();
    }

    public final void onPointerUp(MotionEvent motionEvent) {
        int adjustmentPointerIndex = UIUtil.getAdjustmentPointerIndex(motionEvent, motionEvent.getActionIndex());
        if (motionEvent.getPointerId(adjustmentPointerIndex) == this.mScrollPointerId) {
            int i = adjustmentPointerIndex == 0 ? 1 : 0;
            this.mScrollPointerId = motionEvent.getPointerId(i);
            int x = (int) (motionEvent.getX(i) + 0.5f);
            this.mLastTouchX = x;
            this.mInitialTouchX = x;
            int y = (int) (motionEvent.getY(i) + 0.5f);
            this.mLastTouchY = y;
            this.mInitialTouchY = y;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        this.mScreenWidth = displayMetrics.widthPixels;
        this.mScreenHeight = displayMetrics.heightPixels;
        if ((this.mOverScroller instanceof COUIGradualStopOverScroller) || this.mLocateHelper == null) {
            return;
        }
        COUIRecyclerView$$ExternalSyntheticLambda3 cOUIRecyclerView$$ExternalSyntheticLambda3 = new COUIRecyclerView$$ExternalSyntheticLambda3(1);
        cOUIRecyclerView$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        post(cOUIRecyclerView$$ExternalSyntheticLambda3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0169  */
    /* JADX WARN: Type inference failed for: r8v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v2 */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r22) {
        /*
            Method dump skipped, instructions count: 1005
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.COUIRecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i != 0) {
            cancelScroll();
            SpringOverScroller springOverScroller = this.mSpringOverScroller;
            if (springOverScroller != null) {
                springOverScroller.abortAnimation();
            }
        }
        COUIScrollBar cOUIScrollBar = this.mCOUIScrollBar;
        if (cOUIScrollBar != null) {
            cOUIScrollBar.onVisibilityChanged(i);
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        COUIScrollBar cOUIScrollBar = this.mCOUIScrollBar;
        if (cOUIScrollBar != null && cOUIScrollBar.mIfShowWhenStateChange && i == 0) {
            cOUIScrollBar.awakenScrollBars(cOUIScrollBar.mScrollCache.scrollBarDefaultDelayBeforeFade * 4);
        }
    }

    @Override // android.view.View
    public boolean overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        int i9 = i + i3;
        int i10 = i2 + i4;
        if ((i3 < 0 && i9 > 0) || (i3 > 0 && i9 < 0)) {
            i9 = 0;
        }
        if ((i4 < 0 && i10 > 0) || (i4 > 0 && i10 < 0)) {
            i10 = 0;
        }
        onOverScrolled(i9, i10, false, false);
        return false;
    }

    public void refresh() {
        TypedArray typedArrayObtainStyledAttributes = null;
        String resourceTypeName = this.mStyle == 0 ? null : getResources().getResourceTypeName(this.mStyle);
        if (!TextUtils.isEmpty(resourceTypeName) && PictorialAppInfo.STYLE.equals(resourceTypeName)) {
            typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, R$styleable.COUIRecyclerView, 0, this.mStyle);
        }
        if (typedArrayObtainStyledAttributes != null) {
            this.mScrollbarThumbVertical = typedArrayObtainStyledAttributes.getDrawable(2);
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.mScrollbars == 512) {
            Drawable drawable = this.mScrollbarThumbVertical;
            COUIScrollBar cOUIScrollBar = this.mCOUIScrollBar;
            if (drawable != null) {
                cOUIScrollBar.setThumbDrawable(drawable);
            } else {
                cOUIScrollBar.refreshScrollBarColor();
            }
        }
        invalidate();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void removeOnItemTouchListener(RecyclerView.OnItemTouchListener onItemTouchListener) {
        this.mOnItemTouchListeners.remove(onItemTouchListener);
        if (this.mInterceptingOnItemTouchListener == onItemTouchListener) {
            this.mInterceptingOnItemTouchListener = null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        int size = this.mOnItemTouchListeners.size();
        for (int i = 0; i < size; i++) {
            this.mOnItemTouchListeners.get(i).onRequestDisallowInterceptTouchEvent(z);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void scrollBy(int i, int i2) {
        RecyclerView.LayoutManager layoutManager = this.mLayout;
        if (layoutManager == null) {
            Log.e(TAG, "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.mLayoutSuppressed) {
            return;
        }
        boolean zCanScrollHorizontally = layoutManager.canScrollHorizontally();
        boolean zCanScrollVertically = this.mLayout.canScrollVertically();
        if (zCanScrollHorizontally || zCanScrollVertically) {
            if (!zCanScrollHorizontally) {
                i = 0;
            }
            if (!zCanScrollVertically) {
                i2 = 0;
            }
            scrollByInternal(i, i2, null);
        }
    }

    public boolean scrollByInternal(int i, int i2, MotionEvent motionEvent) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        consumePendingUpdateOperations();
        if (this.mAdapter == null || (i == 0 && i2 == 0)) {
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
        } else {
            if (!this.mOverScrollEnable || ((getScrollY() >= 0 || i2 <= 0) && ((getScrollY() <= 0 || i2 >= 0) && ((getScrollX() >= 0 || i <= 0) && (getScrollX() <= 0 || i >= 0))))) {
                int[] iArr = this.mReusableIntPair;
                iArr[0] = 0;
                iArr[1] = 0;
                scrollStep(i, i2, iArr);
                int[] iArr2 = this.mReusableIntPair;
                i7 = iArr2[0];
                i8 = iArr2[1];
                i5 = i - i7;
                i6 = i2 - i8;
            } else {
                i8 = 0;
                i7 = 0;
                i5 = 0;
                i6 = 0;
            }
            if (COUI_DEBUG) {
                Fragment$5$$ExternalSyntheticOutline0.m(i6, TAG, FloatList$$ExternalSyntheticOutline0.m("scrollByInternal: y: ", i2, i8, " consumedY: ", " unconsumedY: "));
            }
            int i9 = i7;
            i4 = i8;
            i3 = i9;
        }
        if (!this.mItemDecorations.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.mReusableIntPair;
        iArr3[0] = 0;
        iArr3[1] = 0;
        dispatchNestedScroll(i3, i4, i5, i6, this.mScrollOffset, 0, iArr3);
        int i10 = i3;
        int i11 = i4;
        int[] iArr4 = this.mReusableIntPair;
        int i12 = i5 - iArr4[0];
        int i13 = i6 - iArr4[1];
        int i14 = this.mLastTouchX;
        int[] iArr5 = this.mScrollOffset;
        int i15 = iArr5[0];
        this.mLastTouchX = i14 - i15;
        int i16 = this.mLastTouchY;
        int i17 = iArr5[1];
        this.mLastTouchY = i16 - i17;
        if (motionEvent != null) {
            motionEvent.offsetLocation(i15, i17);
        }
        int[] iArr6 = this.mNestedOffsets;
        int i18 = iArr6[0];
        int[] iArr7 = this.mScrollOffset;
        iArr6[0] = i18 + iArr7[0];
        iArr6[1] = iArr6[1] + iArr7[1];
        if (getOverScrollMode() != 2 && motionEvent != null && this.mOverScrollEnable && (MotionEventCompat.isFromSource(motionEvent, 4098) || MotionEventCompat.isFromSource(motionEvent, 8194))) {
            if (i13 != 0 || i12 != 0) {
                this.mScrollType = 2;
            }
            if (Math.abs(i13) == 0 && Math.abs(i11) < 2 && Math.abs(i2) < 2 && Math.abs(getScrollY()) > 2) {
                this.mScrollType = 2;
            }
            if (i13 == 0 && i11 == 0 && Math.abs(i2) > 2) {
                this.mScrollType = 2;
            }
            if (Math.abs(i12) == 0 && Math.abs(i10) < 2 && Math.abs(i) < 2 && Math.abs(getScrollX()) > 2) {
                this.mScrollType = 2;
            }
            if (i12 == 0 && i10 == 0 && Math.abs(i) > 2) {
                this.mScrollType = 2;
            }
            if (this.mFixScrollTypeForOverScrolling && (getScrollX() != 0 || getScrollY() != 0)) {
                this.mScrollType = 2;
            }
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int iCalcRealOverScrollDist = (int) (COUIPhysicalAnimationUtil.calcRealOverScrollDist(i13, scrollY, this.mOverscrollDistance) * this.mFlingRatio);
            int iCalcRealOverScrollDist2 = (int) (COUIPhysicalAnimationUtil.calcRealOverScrollDist(i12, scrollX, this.mOverscrollDistance) * this.mFlingRatio);
            if ((scrollY < 0 && i2 > 0) || (scrollY > 0 && i2 < 0)) {
                iCalcRealOverScrollDist = (int) (COUIPhysicalAnimationUtil.calcRealOverScrollDist(i2, scrollX, this.mOverscrollDistance) * this.mFlingRatio);
            }
            if ((scrollX < 0 && i > 0) || (scrollX > 0 && i < 0)) {
                iCalcRealOverScrollDist2 = (int) (COUIPhysicalAnimationUtil.calcRealOverScrollDist(i, scrollX, this.mOverscrollDistance) * this.mFlingRatio);
            }
            if (iCalcRealOverScrollDist != 0 || iCalcRealOverScrollDist2 != 0) {
                int i19 = this.mOverscrollDistance;
                overScrollBy(iCalcRealOverScrollDist2, iCalcRealOverScrollDist, scrollX, scrollY, 0, 0, i19, i19, true);
            }
        }
        if (i10 != 0 || i11 != 0) {
            dispatchOnScrolled(i10, i11);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (i10 == 0 && i11 == 0) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void scrollToPosition(int i) {
        cancelScroll();
        super.scrollToPosition(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter adapter) {
        super.setAdapter(adapter);
    }

    public void setAvoidAccidentalTouch(boolean z) {
        this.mAvoidAccidentalTouch = z;
    }

    public void setCustomTouchSlop(int i) {
        Log.w(TAG, "setTouchSlop: set touchSlop from " + this.mTouchSlop + " to " + i);
        this.mTouchSlop = i;
    }

    public void setDispatchEventWhileOverScrolling(boolean z) {
        this.mEnableDispatchEventWhileOverScrolling = z;
    }

    public void setDispatchEventWhileScrolling(boolean z) {
        this.mEnableDispatchEventWhileScrolling = z;
    }

    public void setDispatchEventWhileScrollingThreshold(int i) {
        this.mDispatchEventVelocityThreshold = i;
    }

    public void setEnableFlingSpeedIncrease(boolean z) {
        SpringOverScroller springOverScroller = this.mSpringOverScroller;
        if (springOverScroller != null) {
            springOverScroller.setEnableFlingSpeedIncrease(z);
        }
    }

    public void setEnablePointerDownAction(boolean z) {
        this.mEnablePointerDown = z;
    }

    public void setEnableVibrator(boolean z) {
        this.mEnableVibrator = z;
    }

    public void setEventFilterTangent(float f) {
        this.mEventFilterAngle = f;
    }

    public void setFastFlingThreshold(float f) {
        this.mFastFlingVelocity = Math.max(f, 0.0f);
    }

    public void setFlingRatio(float f) {
        this.mFlingRatio = f;
    }

    public void setHorizontalFlingDurationRatio(float f) {
        this.mCOUILocateOverScroller.setDurationRatio(f);
    }

    public void setHorizontalFlingFriction(float f) {
        COUILocateOverScroller cOUILocateOverScroller = this.mCOUILocateOverScroller;
        if (cOUILocateOverScroller != null) {
            cOUILocateOverScroller.setFlingFriction(f);
        }
    }

    public void setHorizontalFlingVelocityRatio(float f) {
        this.mCOUILocateOverScroller.setVelocityXRatio(f);
        this.mCOUILocateOverScroller.setVelocityYRatio(f);
    }

    public void setHorizontalItemAlign(int i) {
        if (getLayoutManager() != null && (getLayoutManager() instanceof LinearLayoutManager) && ((LinearLayoutManager) getLayoutManager()).getOrientation() == 0) {
            setIsUseNativeOverScroll(true);
            this.mLocateHelper.setHorizontalItemAlign(i);
        }
    }

    public void setIsUseNativeOverScroll(boolean z) {
        this.mIsUseNativeOverScroll = z;
        if (z) {
            this.mOverScroller = this.mCOUILocateOverScroller;
        } else {
            this.mOverScroller = this.mSpringOverScroller;
        }
    }

    public void setIsUseOptimizedScroll(boolean z) {
        this.mEnableOptimizedScroll = z;
    }

    public void setItemClickableWhileOverScrolling(boolean z) {
        this.mItemClickableWhileOverScrolling = z;
    }

    public void setItemClickableWhileSlowScrolling(boolean z) {
        this.mItemClickableWhileSlowScrolling = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        super.setLayoutManager(layoutManager);
        if (layoutManager == null || this.mSpringOverScroller == null) {
            return;
        }
        boolean zCanScrollHorizontally = layoutManager.canScrollHorizontally();
        SpringOverScroller springOverScroller = this.mSpringOverScroller;
        if (zCanScrollHorizontally) {
            springOverScroller.setSpringBackTensionMultiple(HORIZONTAL_SPRING_BACK_TENSION_MULTIPLE);
        } else {
            springOverScroller.setSpringBackTensionMultiple(this.mVerticalSpringOverTension);
        }
    }

    public void setNativeOverScroller(COUILocateOverScroller cOUILocateOverScroller) {
        this.mCOUILocateOverScroller = cOUILocateOverScroller;
        if (this.mIsUseNativeOverScroll) {
            this.mOverScroller = cOUILocateOverScroller;
        }
    }

    @Override // com.coui.appcompat.scrollbar.COUIScrollBar.COUIScrollable
    public void setNewCOUIScrollDelegate(COUIScrollBar cOUIScrollBar) {
        if (cOUIScrollBar == null) {
            Path$$ExternalSyntheticBUOutline0.m("setNewCOUIScrollDelegate must NOT be NULL.");
        } else {
            this.mCOUIScrollBar = cOUIScrollBar;
            cOUIScrollBar.onAttachedToWindow();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setOnFlingListener(RecyclerView.OnFlingListener onFlingListener) {
        this.mOnFlingListener = onFlingListener;
    }

    public void setOverScrollEnable(boolean z) {
        this.mOverScrollEnable = z;
    }

    public void setOverScrollingFixed(boolean z) {
        this.mFixScrollTypeForOverScrolling = z;
    }

    public void setPressHideDivider(boolean z) {
        this.mCOUIRecyclerDividerManager.setEnablePressHideDivider(z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setScrollState(int i) {
        if (i == this.mScrollState) {
            return;
        }
        this.mScrollState = i;
        if (i != 2) {
            if (this.mViewFlinger == null) {
                ViewFlinger viewFlinger = new ViewFlinger();
                viewFlinger.this$0 = this;
                viewFlinger.mInterpolator = RecyclerView.sQuinticInterpolator;
                viewFlinger.mEatRunOnAnimationRequest = false;
                viewFlinger.mReSchedulePostAnimationCallback = false;
                VarHandle.storeStoreFence();
                this.mViewFlinger = viewFlinger;
            }
            this.mViewFlinger.stop();
            RecyclerView.LayoutManager layoutManager = this.mLayout;
            if (layoutManager != null) {
                layoutManager.stopSmoothScroller();
            }
        }
        super.setScrollState(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setScrollingTouchSlop(int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i != 0) {
            if (i == 1) {
                this.mTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            ChildHelper$$ExternalSyntheticOutline0.m(i, "setScrollingTouchSlop(): bad argument constant ", "; using default value", TAG);
        }
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
    }

    public void setSlowScrollThreshold(int i) {
        ExifInterface$$ExternalSyntheticOutline1.m(i, "Slow scroll threshold set to ", TAG);
        this.mSlowScrollThreshold = i;
    }

    public void setSpringBackFriction(float f) {
        SpringOverScroller springOverScroller = this.mSpringOverScroller;
        if (springOverScroller != null) {
            springOverScroller.setSpringBackFriction(f);
        }
    }

    public void setSpringBackTension(float f) {
        this.mVerticalSpringOverTension = f;
        SpringOverScroller springOverScroller = this.mSpringOverScroller;
        if (springOverScroller != null) {
            springOverScroller.setSpringBackTensionMultiple(f);
        }
    }

    public void setSpringOverScrollerDebug(boolean z) {
        SpringOverScroller springOverScroller = this.mSpringOverScroller;
        if (springOverScroller != null) {
            springOverScroller.setDebug(z);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void smoothScrollBy(int i, int i2, Interpolator interpolator, int i3, boolean z) {
        if (isOverScrolling$1()) {
            cancelScroll();
        }
        this.mSmoothScrollFlag = true;
        RecyclerView.LayoutManager layoutManager = this.mLayout;
        if (layoutManager == null) {
            Log.e(TAG, "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.mLayoutSuppressed) {
            return;
        }
        if (!layoutManager.canScrollHorizontally()) {
            i = 0;
        }
        if (!this.mLayout.canScrollVertically()) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        this.mScrollType = 0;
        if (i3 != Integer.MIN_VALUE && i3 <= 0) {
            scrollBy(i, i2);
            return;
        }
        if (z) {
            int i4 = i != 0 ? 1 : 0;
            if (i2 != 0) {
                i4 |= 2;
            }
            startNestedScroll(i4, 1);
        }
        this.mViewFlinger.smoothScrollBy(i, i2, interpolator, i3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void smoothScrollToPosition(int i) {
        cancelScroll();
        super.smoothScrollToPosition(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void stopScroll() {
        super.stopScroll();
        setScrollState(0);
        if (this.mViewFlinger == null) {
            ViewFlinger viewFlinger = new ViewFlinger();
            viewFlinger.this$0 = this;
            viewFlinger.mInterpolator = RecyclerView.sQuinticInterpolator;
            viewFlinger.mEatRunOnAnimationRequest = false;
            viewFlinger.mReSchedulePostAnimationCallback = false;
            VarHandle.storeStoreFence();
            this.mViewFlinger = viewFlinger;
        }
        this.mViewFlinger.stop();
        RecyclerView.LayoutManager layoutManager = this.mLayout;
        if (layoutManager != null) {
            layoutManager.stopSmoothScroller();
        }
    }

    @Override // com.coui.appcompat.scrollbar.COUIScrollBar.COUIScrollable
    public int superComputeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // com.coui.appcompat.scrollbar.COUIScrollBar.COUIScrollable
    public int superComputeVerticalScrollOffset() {
        return super.computeVerticalScrollOffset();
    }

    @Override // com.coui.appcompat.scrollbar.COUIScrollBar.COUIScrollable
    public int superComputeVerticalScrollRange() {
        return super.computeVerticalScrollRange();
    }

    @Override // com.coui.appcompat.scrollbar.COUIScrollBar.COUIScrollable
    public void superOnTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public class COUIRecyclerViewItemDecoration extends COUIDividerItemDecoration {
        public final int[] mChildLocation;
        public final int[] mItemLocation;

        public COUIRecyclerViewItemDecoration(Context context) {
            super(context);
            this.mItemLocation = new int[2];
            this.mChildLocation = new int[2];
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int getDividerInsetEnd(RecyclerView.ViewHolder viewHolder) {
            if (!(viewHolder instanceof ICOUIDividerDecorationInterface)) {
                return 0;
            }
            View view = viewHolder.itemView;
            boolean z = view.getLayoutDirection() == 1;
            ICOUIDividerDecorationInterface iCOUIDividerDecorationInterface = (ICOUIDividerDecorationInterface) viewHolder;
            View dividerEndAlignView = iCOUIDividerDecorationInterface.getDividerEndAlignView();
            if (dividerEndAlignView == null) {
                return iCOUIDividerDecorationInterface.getDividerEndInset();
            }
            int[] iArr = this.mItemLocation;
            view.getLocationInWindow(iArr);
            int[] iArr2 = this.mChildLocation;
            dividerEndAlignView.getLocationInWindow(iArr2);
            if (z) {
                return (dividerEndAlignView.getPaddingEnd() + iArr2[0]) - iArr[0];
            }
            return (view.getWidth() + iArr[0]) - ((dividerEndAlignView.getWidth() + iArr2[0]) - dividerEndAlignView.getPaddingEnd());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int getDividerInsetStart(RecyclerView.ViewHolder viewHolder) {
            if (!(viewHolder instanceof ICOUIDividerDecorationInterface)) {
                return 0;
            }
            View view = viewHolder.itemView;
            boolean z = view.getLayoutDirection() == 1;
            ICOUIDividerDecorationInterface iCOUIDividerDecorationInterface = (ICOUIDividerDecorationInterface) viewHolder;
            View dividerStartAlignView = iCOUIDividerDecorationInterface.getDividerStartAlignView();
            if (dividerStartAlignView == null) {
                return iCOUIDividerDecorationInterface.getDividerStartInset();
            }
            int[] iArr = this.mItemLocation;
            view.getLocationInWindow(iArr);
            int[] iArr2 = this.mChildLocation;
            dividerStartAlignView.getLocationInWindow(iArr2);
            if (z) {
                return (view.getWidth() + iArr[0]) - ((dividerStartAlignView.getWidth() + iArr2[0]) - dividerStartAlignView.getPaddingStart());
            }
            return (dividerStartAlignView.getPaddingStart() + iArr2[0]) - iArr[0];
        }

        @Override // androidx.recyclerview.widget.COUIRecyclerView.COUIDividerItemDecoration
        public final boolean shouldDrawDivider(int i, RecyclerView recyclerView) {
            View childAt = recyclerView.getChildAt(i);
            if (childAt == null) {
                return true;
            }
            if ((recyclerView instanceof COUIRecyclerView) && !COUIRecyclerView.access$1300((COUIRecyclerView) recyclerView, childAt, i)) {
                return false;
            }
            Object childViewHolder = recyclerView.getChildViewHolder(childAt);
            if (childViewHolder instanceof ICOUIDividerDecorationInterface) {
                return ((ICOUIDividerDecorationInterface) childViewHolder).drawDivider();
            }
            return true;
        }

        @Override // androidx.recyclerview.widget.COUIRecyclerView.COUIDividerItemDecoration
        public final int getDividerInsetEnd(int i, RecyclerView recyclerView) {
            View childAt = recyclerView.getChildAt(i);
            if (childAt != null) {
                return getDividerInsetEnd(recyclerView.getChildViewHolder(childAt));
            }
            return 0;
        }

        @Override // androidx.recyclerview.widget.COUIRecyclerView.COUIDividerItemDecoration
        public final int getDividerInsetStart(int i, RecyclerView recyclerView) {
            View childAt = recyclerView.getChildAt(i);
            if (childAt != null) {
                return getDividerInsetStart(recyclerView.getChildViewHolder(childAt));
            }
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void smoothScrollBy(int i, int i2, Interpolator interpolator) {
        smoothScrollBy(i, i2, interpolator, Integer.MIN_VALUE);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void smoothScrollBy(int i, int i2, Interpolator interpolator, int i3) {
        smoothScrollBy(i, i2, interpolator, i3, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void smoothScrollBy(int i, int i2) {
        smoothScrollBy(i, i2, null);
    }

    public COUIRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIRecyclerView(Context context) {
        this(context, null);
    }
}
