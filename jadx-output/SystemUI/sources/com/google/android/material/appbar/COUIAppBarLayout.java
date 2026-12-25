package com.google.android.material.appbar;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.math.MathUtils;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.customview.view.AbsSavedState;
import com.android.systemui.R;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.toolbar.AppBarBlurHelper;
import com.google.android.material.R$styleable;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.COUICoordinatorScrollingViewAnimator;
import com.google.android.material.appbar.COUIViewOffsetHelper;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIAppBarLayout extends LinearLayout implements CoordinatorLayout.AttachedBehavior {
    private static final boolean DEBUG;
    private static final float DEFAULT_BOUNCE = 0.0f;
    private static final float DEFAULT_RESPONSE = 0.0f;
    private static final int DEF_STYLE_RES;
    private static final int INVALID_SCROLL_RANGE = -1;
    static final int PENDING_ACTION_ANIMATE_ENABLED = 4;
    static final int PENDING_ACTION_COLLAPSED = 2;
    static final int PENDING_ACTION_EXPANDED = 1;
    static final int PENDING_ACTION_FORCE = 8;
    static final int PENDING_ACTION_NONE = 0;
    public static final int SCROLL_SOURCE_DRAG_HEADER = 1;
    public static final int SCROLL_SOURCE_NESTED_LIST = 0;
    private static final String TAG = "COUIAppBarLayout";
    private Behavior behavior;
    private int currentOffset;
    private int downPreScrollRange;
    private int downScrollRange;
    private ValueAnimator elevationOverlayAnimator;
    private boolean haveChildWithInterpolator;
    private WindowInsetsCompat lastInsets;
    private boolean liftOnScroll;
    private final List<LiftOnScrollListener> liftOnScrollListeners;
    private WeakReference<View> liftOnScrollTargetView;
    private int liftOnScrollTargetViewId;
    private boolean liftable;
    private boolean liftableOverride;
    private boolean lifted;
    private List<BaseOnOffsetChangedListener> listeners;
    private View mExpandableContent;
    private boolean mGradientBlurEnabled;
    private boolean mHasExpandableArea;
    private boolean mNormalBlurEnabled;
    private int pendingAction;
    private Drawable statusBarForeground;
    private int[] tmpStatesArray;
    private int totalScrollRange;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface BaseOnOffsetChangedListener<T extends COUIAppBarLayout> {
        void onOffsetChanged(T t, int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class ChildScrollEffect {
        public abstract void onOffsetChanged(COUIAppBarLayout cOUIAppBarLayout, View view, float f);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class CompressChildScrollEffect extends ChildScrollEffect {
        private static final float COMPRESS_DISTANCE_FACTOR = 0.3f;
        private final Rect relativeRect = new Rect();
        private final Rect ghostRect = new Rect();

        private static void updateRelativeRect(Rect rect, COUIAppBarLayout cOUIAppBarLayout, View view) {
            view.getDrawingRect(rect);
            cOUIAppBarLayout.offsetDescendantRectToMyCoords(view, rect);
            rect.offset(0, -cOUIAppBarLayout.getTopInset());
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.ChildScrollEffect
        public void onOffsetChanged(COUIAppBarLayout cOUIAppBarLayout, View view, float f) {
            updateRelativeRect(this.relativeRect, cOUIAppBarLayout, view);
            float fAbs = this.relativeRect.top - Math.abs(f);
            if (fAbs > 0.0f) {
                WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                view.setClipBounds(null);
                view.setTranslationY(0.0f);
                return;
            }
            float fClamp = 1.0f - MathUtils.clamp(Math.abs(fAbs / this.relativeRect.height()), 0.0f, 1.0f);
            float fHeight = (-fAbs) - ((this.relativeRect.height() * 0.3f) * (1.0f - (fClamp * fClamp)));
            view.setTranslationY(fHeight);
            view.getDrawingRect(this.ghostRect);
            this.ghostRect.offset(0, (int) (-fHeight));
            Rect rect = this.ghostRect;
            WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
            view.setClipBounds(rect);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface LiftOnScrollListener {
        void onUpdate(float f, int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnOffsetChangedListener extends BaseOnOffsetChangedListener<COUIAppBarLayout> {
        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseOnOffsetChangedListener
        void onOffsetChanged(COUIAppBarLayout cOUIAppBarLayout, int i);
    }

    static {
        DEBUG = COUILog.LOG_DEBUG || Log.isLoggable(TAG, 3);
        DEF_STYLE_RES = R.style.Widget_Design_AppBarLayout;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public COUIAppBarLayout(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        int i2 = DEF_STYLE_RES;
        super(MaterialThemeOverlay.wrap(context, attributeSet, i, i2), attributeSet, i);
        this.totalScrollRange = -1;
        this.downPreScrollRange = -1;
        this.downScrollRange = -1;
        this.pendingAction = 0;
        this.liftOnScrollListeners = new ArrayList();
        Context context2 = getContext();
        setOrientation(1);
        if (getOutlineProvider() == ViewOutlineProvider.BACKGROUND) {
            ViewUtilsLollipop.setBoundsViewOutlineProvider(this);
        }
        ViewUtilsLollipop.setStateListAnimatorFromAttrs(this, attributeSet, i, i2);
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context2, attributeSet, R$styleable.AppBarLayout, i, i2, new int[0]);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        setBackground(drawable);
        if (getBackground() instanceof ColorDrawable) {
            ColorDrawable colorDrawable = (ColorDrawable) getBackground();
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
            materialShapeDrawable.setFillColor(ColorStateList.valueOf(colorDrawable.getColor()));
            materialShapeDrawable.initializeElevationOverlay(context2);
            setBackground(materialShapeDrawable);
        }
        if (typedArrayObtainStyledAttributes.hasValue(4)) {
            setExpanded(typedArrayObtainStyledAttributes.getBoolean(4, false), false, false);
        }
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            ViewUtilsLollipop.setDefaultAppBarLayoutStateListAnimator(this, typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            setKeyboardNavigationCluster(typedArrayObtainStyledAttributes.getBoolean(2, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            setTouchscreenBlocksFocus(typedArrayObtainStyledAttributes.getBoolean(1, false));
        }
        this.liftOnScroll = typedArrayObtainStyledAttributes.getBoolean(5, false);
        this.liftOnScrollTargetViewId = typedArrayObtainStyledAttributes.getResourceId(7, -1);
        setStatusBarForeground(typedArrayObtainStyledAttributes.getDrawable(8));
        typedArrayObtainStyledAttributes.recycle();
        ViewCompat.Api21Impl.setOnApplyWindowInsetsListener(this, new OnApplyWindowInsetsListener() { // from class: com.google.android.material.appbar.COUIAppBarLayout.1
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return COUIAppBarLayout.this.onWindowInsetChanged(windowInsetsCompat);
            }
        });
    }

    private void clearLiftOnScrollTargetView() {
        WeakReference<View> weakReference = this.liftOnScrollTargetView;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.liftOnScrollTargetView = null;
    }

    private View findLiftOnScrollTargetView(View view) {
        int i;
        if (this.liftOnScrollTargetView == null && (i = this.liftOnScrollTargetViewId) != -1) {
            View viewFindViewById = view != null ? view.findViewById(i) : null;
            if (viewFindViewById == null && (getParent() instanceof ViewGroup)) {
                viewFindViewById = ((ViewGroup) getParent()).findViewById(this.liftOnScrollTargetViewId);
            }
            if (viewFindViewById != null) {
                this.liftOnScrollTargetView = new WeakReference<>(viewFindViewById);
            }
        }
        WeakReference<View> weakReference = this.liftOnScrollTargetView;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    private boolean hasCollapsibleChild() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (((LayoutParams) getChildAt(i).getLayoutParams()).isCollapsible()) {
                return true;
            }
        }
        return false;
    }

    private void invalidateScrollRanges() {
        Behavior behavior = this.behavior;
        BaseBehavior.SavedState savedStateSaveScrollState = (behavior == null || this.totalScrollRange == -1 || this.pendingAction != 0) ? null : behavior.saveScrollState(AbsSavedState.EMPTY_STATE, this);
        this.totalScrollRange = -1;
        this.downPreScrollRange = -1;
        this.downScrollRange = -1;
        if (savedStateSaveScrollState != null) {
            this.behavior.restoreScrollState(savedStateSaveScrollState, false);
        }
    }

    private void setExpanded(boolean z, boolean z2, boolean z3) {
        if (DEBUG) {
            COUILog.d(TAG, "setExpanded : " + z);
        }
        this.pendingAction = (z ? 1 : 2) | (z2 ? 4 : 0) | (z3 ? 8 : 0);
        requestLayout();
    }

    private boolean setLiftableState(boolean z) {
        if (this.liftable == z) {
            return false;
        }
        this.liftable = z;
        refreshDrawableState();
        return true;
    }

    private boolean shouldDrawStatusBarForeground() {
        return this.statusBarForeground != null && getTopInset() > 0;
    }

    private boolean shouldOffsetFirstChild() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt.getVisibility() != 8) {
                WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                if (!childAt.getFitsSystemWindows()) {
                    return true;
                }
            }
        }
        return false;
    }

    private void startLiftOnScrollElevationOverlayAnimation(final MaterialShapeDrawable materialShapeDrawable, boolean z) throws Resources.NotFoundException {
        float dimension = getResources().getDimension(R.dimen.design_appbar_elevation);
        float f = z ? 0.0f : dimension;
        if (!z) {
            dimension = 0.0f;
        }
        ValueAnimator valueAnimator = this.elevationOverlayAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, dimension);
        this.elevationOverlayAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(getResources().getInteger(R.integer.app_bar_elevation_anim_duration));
        this.elevationOverlayAnimator.setInterpolator(AnimationUtils.LINEAR_INTERPOLATOR);
        this.elevationOverlayAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.COUIAppBarLayout.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float fFloatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                materialShapeDrawable.setElevation(fFloatValue);
                if (COUIAppBarLayout.this.statusBarForeground instanceof MaterialShapeDrawable) {
                    ((MaterialShapeDrawable) COUIAppBarLayout.this.statusBarForeground).setElevation(fFloatValue);
                }
                Iterator it = COUIAppBarLayout.this.liftOnScrollListeners.iterator();
                while (it.hasNext()) {
                    ((LiftOnScrollListener) it.next()).onUpdate(fFloatValue, materialShapeDrawable.getResolvedTintColor());
                }
            }
        });
        this.elevationOverlayAnimator.start();
    }

    private void updateWillNotDraw() {
        setWillNotDraw(!shouldDrawStatusBarForeground());
    }

    public void addLiftOnScrollListener(LiftOnScrollListener liftOnScrollListener) {
        this.liftOnScrollListeners.add(liftOnScrollListener);
    }

    public void addOnOffsetChangedListener(BaseOnOffsetChangedListener baseOnOffsetChangedListener) {
        if (this.listeners == null) {
            this.listeners = new ArrayList();
        }
        if (baseOnOffsetChangedListener == null || this.listeners.contains(baseOnOffsetChangedListener)) {
            return;
        }
        this.listeners.add(baseOnOffsetChangedListener);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public void clearExpandableContent() {
        View view = this.mExpandableContent;
        if (view != null && view.getParent() == this) {
            removeView(this.mExpandableContent);
        }
        this.mExpandableContent = null;
    }

    public void clearLiftOnScrollListener() {
        this.liftOnScrollListeners.clear();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (shouldDrawStatusBarForeground()) {
            int iSave = canvas.save();
            canvas.translate(0.0f, -this.currentOffset);
            this.statusBarForeground.draw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.statusBarForeground;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LinearLayout.LayoutParams ? new LayoutParams((LinearLayout.LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AttachedBehavior
    public CoordinatorLayout.Behavior getBehavior() {
        Behavior behavior = new Behavior();
        this.behavior = behavior;
        return behavior;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int getDownNestedPreScrollRange() {
        /*
            r9 = this;
            int r0 = r9.downPreScrollRange
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            int r0 = r9.getChildCount()
            int r0 = r0 + (-1)
            r1 = 0
            r2 = r1
        Le:
            if (r0 < 0) goto L60
            android.view.View r3 = r9.getChildAt(r0)
            android.view.ViewGroup$LayoutParams r4 = r3.getLayoutParams()
            com.google.android.material.appbar.COUIAppBarLayout$LayoutParams r4 = (com.google.android.material.appbar.COUIAppBarLayout.LayoutParams) r4
            int r5 = r3.getMeasuredHeight()
            int r6 = r4.scrollFlags
            r7 = r6 & 5
            r8 = 5
            if (r7 != r8) goto L5a
            int r7 = r4.topMargin
            int r4 = r4.bottomMargin
            int r7 = r7 + r4
            r4 = r6 & 8
            if (r4 == 0) goto L36
            java.util.WeakHashMap r4 = androidx.core.view.ViewCompat.sViewPropertyAnimatorMap
            int r4 = r3.getMinimumHeight()
        L34:
            int r4 = r4 + r7
            goto L45
        L36:
            r4 = r6 & 2
            if (r4 == 0) goto L43
            java.util.WeakHashMap r4 = androidx.core.view.ViewCompat.sViewPropertyAnimatorMap
            int r4 = r3.getMinimumHeight()
            int r4 = r5 - r4
            goto L34
        L43:
            int r4 = r7 + r5
        L45:
            if (r0 != 0) goto L58
            java.util.WeakHashMap r6 = androidx.core.view.ViewCompat.sViewPropertyAnimatorMap
            boolean r3 = r3.getFitsSystemWindows()
            if (r3 == 0) goto L58
            int r3 = r9.getTopInset()
            int r5 = r5 - r3
            int r4 = java.lang.Math.min(r4, r5)
        L58:
            int r2 = r2 + r4
            goto L5d
        L5a:
            if (r2 <= 0) goto L5d
            goto L60
        L5d:
            int r0 = r0 + (-1)
            goto Le
        L60:
            int r0 = java.lang.Math.max(r1, r2)
            r9.downPreScrollRange = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.COUIAppBarLayout.getDownNestedPreScrollRange():int");
    }

    public int getDownNestedScrollRange() {
        int i = this.downScrollRange;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int i2 = 0;
        int minimumHeight = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = getChildAt(i2);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            int measuredHeight = ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin + childAt.getMeasuredHeight();
            int i3 = layoutParams.scrollFlags;
            if ((i3 & 1) == 0) {
                break;
            }
            minimumHeight += measuredHeight;
            if ((i3 & 2) != 0) {
                WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                minimumHeight -= childAt.getMinimumHeight();
                break;
            }
            i2++;
        }
        int iMax = Math.max(0, minimumHeight);
        this.downScrollRange = iMax;
        return iMax;
    }

    public View getExpandableContent() {
        return this.mExpandableContent;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.liftOnScrollTargetViewId;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        int minimumHeight = getMinimumHeight();
        if (minimumHeight == 0) {
            int childCount = getChildCount();
            minimumHeight = childCount >= 1 ? getChildAt(childCount - 1).getMinimumHeight() : 0;
            if (minimumHeight == 0) {
                return getHeight() / 3;
            }
        }
        return (minimumHeight * 2) + topInset;
    }

    public int getPendingAction() {
        return this.pendingAction;
    }

    public Drawable getStatusBarForeground() {
        return this.statusBarForeground;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    public final int getTopInset() {
        WindowInsetsCompat windowInsetsCompat = this.lastInsets;
        if (windowInsetsCompat != null) {
            return windowInsetsCompat.getSystemWindowInsetTop();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i = this.totalScrollRange;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int i2 = 0;
        int minimumHeight = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = getChildAt(i2);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i3 = layoutParams.scrollFlags;
            if ((i3 & 1) == 0) {
                break;
            }
            int topInset = measuredHeight + ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin + minimumHeight;
            if (i2 == 0) {
                WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                if (childAt.getFitsSystemWindows()) {
                    topInset -= getTopInset();
                }
            }
            minimumHeight = topInset;
            if ((i3 & 2) != 0) {
                WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
                minimumHeight -= childAt.getMinimumHeight();
                break;
            }
            i2++;
        }
        int iMax = Math.max(0, minimumHeight);
        this.totalScrollRange = iMax;
        return iMax;
    }

    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    public boolean hasChildWithInterpolator() {
        return this.haveChildWithInterpolator;
    }

    public boolean hasScrollableChildren() {
        return getTotalScrollRange() != 0;
    }

    public boolean isGradientBlurEnabled() {
        return this.mGradientBlurEnabled;
    }

    public boolean isLiftOnScroll() {
        return this.liftOnScroll;
    }

    public boolean isLifted() {
        return this.lifted;
    }

    public boolean isNormalBackgroundBlurEnabled() {
        return this.mNormalBlurEnabled;
    }

    public void loadExpandableContent(int i) {
        clearExpandableContent();
        View viewInflate = LayoutInflater.from(getContext()).inflate(i, (ViewGroup) this, false);
        this.mExpandableContent = viewInflate;
        addView(viewInflate);
        this.mHasExpandableArea = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        MaterialShapeUtils.setParentAbsoluteElevation(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        if (this.tmpStatesArray == null) {
            this.tmpStatesArray = new int[4];
        }
        int[] iArr = this.tmpStatesArray;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + iArr.length);
        boolean z = this.liftable;
        int i2 = R.attr.state_liftable;
        if (!z) {
            i2 = -R.attr.state_liftable;
        }
        iArr[0] = i2;
        int i3 = R.attr.state_lifted;
        if (!z || !this.lifted) {
            i3 = -R.attr.state_lifted;
        }
        iArr[1] = i3;
        int i4 = R.attr.state_collapsible;
        if (!z) {
            i4 = -R.attr.state_collapsible;
        }
        iArr[2] = i4;
        int i5 = R.attr.state_collapsed;
        if (!z || !this.lifted) {
            i5 = -R.attr.state_collapsed;
        }
        iArr[3] = i5;
        return LinearLayout.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        clearLiftOnScrollTargetView();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        boolean z2 = true;
        if (getFitsSystemWindows() && shouldOffsetFirstChild()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                getChildAt(childCount).offsetTopAndBottom(topInset);
            }
        }
        invalidateScrollRanges();
        this.haveChildWithInterpolator = false;
        int childCount2 = getChildCount();
        int i5 = 0;
        while (true) {
            if (i5 >= childCount2) {
                break;
            }
            if (((LayoutParams) getChildAt(i5).getLayoutParams()).getScrollInterpolator() != null) {
                this.haveChildWithInterpolator = true;
                break;
            }
            i5++;
        }
        Drawable drawable = this.statusBarForeground;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (this.liftableOverride) {
            return;
        }
        if (!this.liftOnScroll && !hasCollapsibleChild()) {
            z2 = false;
        }
        setLiftableState(z2);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        if (mode != 1073741824) {
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            if (getFitsSystemWindows() && shouldOffsetFirstChild()) {
                int measuredHeight = getMeasuredHeight();
                if (mode == Integer.MIN_VALUE) {
                    measuredHeight = MathUtils.clamp(getTopInset() + getMeasuredHeight(), 0, View.MeasureSpec.getSize(i2));
                } else if (mode == 0) {
                    measuredHeight += getTopInset();
                }
                setMeasuredDimension(getMeasuredWidth(), measuredHeight);
            }
        }
        invalidateScrollRanges();
    }

    public void onOffsetChanged(int i) {
        this.currentOffset = i;
        if (!willNotDraw()) {
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            postInvalidateOnAnimation();
        }
        List<BaseOnOffsetChangedListener> list = this.listeners;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                BaseOnOffsetChangedListener baseOnOffsetChangedListener = this.listeners.get(i2);
                if (baseOnOffsetChangedListener != null) {
                    baseOnOffsetChangedListener.onOffsetChanged(this, i);
                }
            }
        }
    }

    public WindowInsetsCompat onWindowInsetChanged(WindowInsetsCompat windowInsetsCompat) {
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        WindowInsetsCompat windowInsetsCompat2 = getFitsSystemWindows() ? windowInsetsCompat : null;
        if (!Objects.equals(this.lastInsets, windowInsetsCompat2)) {
            this.lastInsets = windowInsetsCompat2;
            updateWillNotDraw();
            requestLayout();
        }
        return windowInsetsCompat;
    }

    public boolean removeLiftOnScrollListener(LiftOnScrollListener liftOnScrollListener) {
        return this.liftOnScrollListeners.remove(liftOnScrollListener);
    }

    public void removeOnOffsetChangedListener(BaseOnOffsetChangedListener baseOnOffsetChangedListener) {
        List<BaseOnOffsetChangedListener> list = this.listeners;
        if (list == null || baseOnOffsetChangedListener == null) {
            return;
        }
        list.remove(baseOnOffsetChangedListener);
    }

    public void resetPendingAction() {
        this.pendingAction = 0;
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        MaterialShapeUtils.setElevation(f, this);
    }

    public void setExpandableContent(View view) {
        clearExpandableContent();
        this.mExpandableContent = view;
        if (view != null) {
            this.mHasExpandableArea = true;
            addView(view);
            requestLayout();
        }
    }

    public void setGradientBlurEnabled(boolean z) {
        if (this.mGradientBlurEnabled == z) {
            return;
        }
        if (z && this.mNormalBlurEnabled) {
            this.mNormalBlurEnabled = false;
            AppBarBlurHelper.clearNormalBlurForAppBar(this);
        }
        this.mGradientBlurEnabled = z;
        if (z) {
            AppBarBlurHelper.setUpGradientBlurBackground(this);
        } else {
            if (z) {
                return;
            }
            AppBarBlurHelper.clearGradientBlurForAppBar(this);
        }
    }

    public void setHasExpandableArea(boolean z) {
        if (this.mHasExpandableArea != z) {
            this.mHasExpandableArea = z;
            if (!z) {
                clearExpandableContent();
            }
            requestLayout();
        }
    }

    public void setLiftOnScroll(boolean z) {
        this.liftOnScroll = z;
    }

    public void setLiftOnScrollTargetViewId(int i) {
        this.liftOnScrollTargetViewId = i;
        clearLiftOnScrollTargetView();
    }

    public boolean setLiftable(boolean z) {
        this.liftableOverride = true;
        return setLiftableState(z);
    }

    public void setLiftableOverrideEnabled(boolean z) {
        this.liftableOverride = z;
    }

    public boolean setLifted(boolean z) {
        return setLiftedState(z, true);
    }

    public boolean setLiftedState(boolean z, boolean z2) throws Resources.NotFoundException {
        if (!z2 || this.lifted == z) {
            return false;
        }
        this.lifted = z;
        refreshDrawableState();
        if (!this.liftOnScroll || !(getBackground() instanceof MaterialShapeDrawable)) {
            return true;
        }
        startLiftOnScrollElevationOverlayAnimation((MaterialShapeDrawable) getBackground(), z);
        return true;
    }

    public void setNormalBackgroundBlurEnabled(boolean z) {
        if (this.mNormalBlurEnabled == z) {
            return;
        }
        if (z && this.mGradientBlurEnabled) {
            this.mGradientBlurEnabled = false;
            AppBarBlurHelper.clearGradientBlurForAppBar(this);
        }
        this.mNormalBlurEnabled = z;
        if (z) {
            AppBarBlurHelper.setUpNormalBlurBackground(this);
        } else {
            if (z) {
                return;
            }
            AppBarBlurHelper.clearNormalBlurForAppBar(this);
        }
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i) {
        if (i == 1) {
            super.setOrientation(i);
        } else {
            Path$$ExternalSyntheticBUOutline0.m("AppBarLayout is always vertical and does not support horizontal orientation");
        }
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.statusBarForeground;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.statusBarForeground = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.statusBarForeground.setState(getDrawableState());
                }
                Drawable drawable3 = this.statusBarForeground;
                WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                drawable3.setLayoutDirection(getLayoutDirection());
                this.statusBarForeground.setVisible(getVisibility() == 0, false);
                this.statusBarForeground.setCallback(this);
            }
            updateWillNotDraw();
            WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarForegroundColor(int i) {
        setStatusBarForeground(new ColorDrawable(i));
    }

    public void setStatusBarForegroundResource(int i) {
        setStatusBarForeground(AppCompatResources.getDrawable(getContext(), i));
    }

    @Deprecated
    public void setTargetElevation(float f) throws Resources.NotFoundException {
        ViewUtilsLollipop.setDefaultAppBarLayoutStateListAnimator(this, f);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.statusBarForeground;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
    }

    public boolean shouldLift(View view) {
        View viewFindLiftOnScrollTargetView = findLiftOnScrollTargetView(view);
        if (viewFindLiftOnScrollTargetView != null) {
            view = viewFindLiftOnScrollTargetView;
        }
        if (view != null) {
            return view.canScrollVertically(-1) || view.getScrollY() > 0;
        }
        return false;
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.statusBarForeground;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Behavior extends BaseBehavior<COUIAppBarLayout> {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public abstract class DragCallback extends BaseBehavior.BaseDragCallback<COUIAppBarLayout> {
        }

        public Behavior() {
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean animateTopAndBottomOffset(int i, float f, float f2, boolean z) {
            return super.animateTopAndBottomOffset(i, f, f2, z);
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ void cancelAnimateOffset() {
            super.cancelAnimateOffset();
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ int getAnimateTopAndBottomOffset() {
            return super.getAnimateTopAndBottomOffset();
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ int getLeftAndRightOffset() {
            return super.getLeftAndRightOffset();
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ int getTopAndBottomOffset() {
            return super.getTopAndBottomOffset();
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean isAnimatingOffset() {
            return super.isAnimatingOffset();
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean isHorizontalOffsetEnabled() {
            return super.isHorizontalOffsetEnabled();
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean isVerticalOffsetEnabled() {
            return super.isVerticalOffsetEnabled();
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean layoutRequestTopAndBottomOffset(int i) {
            return super.layoutRequestTopAndBottomOffset(i);
        }

        @Override // com.google.android.material.appbar.COUIHeaderBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return super.onInterceptTouchEvent(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ boolean onLayoutChild(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, int i) {
            return super.onLayoutChild(coordinatorLayout, (CoordinatorLayout) cOUIAppBarLayout, i);
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ boolean onMeasureChild(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, int i, int i2, int i3, int i4) {
            return super.onMeasureChild(coordinatorLayout, (CoordinatorLayout) cOUIAppBarLayout, i, i2, i3, i4);
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void onNestedPreScroll(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, View view, int i, int i2, int[] iArr, int i3) {
            super.onNestedPreScroll(coordinatorLayout, (CoordinatorLayout) cOUIAppBarLayout, view, i, i2, iArr, i3);
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void onNestedScroll(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
            super.onNestedScroll(coordinatorLayout, (CoordinatorLayout) cOUIAppBarLayout, view, i, i2, i3, i4, i5, iArr);
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, Parcelable parcelable) {
            super.onRestoreInstanceState(coordinatorLayout, (CoordinatorLayout) cOUIAppBarLayout, parcelable);
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout) {
            return super.onSaveInstanceState(coordinatorLayout, (CoordinatorLayout) cOUIAppBarLayout);
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, View view, View view2, int i, int i2) {
            return super.onStartNestedScroll(coordinatorLayout, (CoordinatorLayout) cOUIAppBarLayout, view, view2, i, i2);
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void onStopNestedScroll(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, View view, int i) {
            super.onStopNestedScroll(coordinatorLayout, (CoordinatorLayout) cOUIAppBarLayout, view, i);
        }

        @Override // com.google.android.material.appbar.COUIHeaderBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ boolean onTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return super.onTouchEvent(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void setDragCallback(BaseBehavior.BaseDragCallback baseDragCallback) {
            super.setDragCallback(baseDragCallback);
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ void setHorizontalOffsetEnabled(boolean z) {
            super.setHorizontalOffsetEnabled(z);
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean setLeftAndRightOffset(int i) {
            return super.setLeftAndRightOffset(i);
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ void setOnAnimateUpdateListener(COUIViewOffsetHelper.OnAnimateUpdateListener onAnimateUpdateListener) {
            super.setOnAnimateUpdateListener(onAnimateUpdateListener);
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean setTopAndBottomOffset(int i) {
            return super.setTopAndBottomOffset(i);
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ void setVerticalOffsetEnabled(boolean z) {
            super.setVerticalOffsetEnabled(z);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class BaseBehavior<T extends COUIAppBarLayout> extends COUIHeaderBehavior<T> {
        private static final int MAX_OFFSET_ANIMATION_DURATION = 600;
        private WeakReference<View> lastNestedScrollingChildRef;
        private int lastStartedType;
        private int mSpringDispatchDirection;
        private boolean mSpringDispatchListenerInstalled;
        private ValueAnimator offsetAnimator;
        private int offsetDelta;
        private BaseDragCallback onDragCallback;
        private SavedState savedState;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public abstract class BaseDragCallback<T extends COUIAppBarLayout> {
            public abstract boolean canDrag(T t);
        }

        public BaseBehavior() {
            this.mSpringDispatchDirection = 1;
        }

        private void addAccessibilityScrollActions(final CoordinatorLayout coordinatorLayout, final T t, final View view) {
            if (getTopBottomOffsetForScrollingSibling() != (-t.getTotalScrollRange()) && view.canScrollVertically(1)) {
                addActionToExpand(coordinatorLayout, t, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_FORWARD, false);
            }
            if (getTopBottomOffsetForScrollingSibling() != 0) {
                if (!view.canScrollVertically(-1)) {
                    addActionToExpand(coordinatorLayout, t, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_BACKWARD, true);
                    return;
                }
                final int i = -t.getDownNestedPreScrollRange();
                if (i != 0) {
                    ViewCompat.replaceAccessibilityAction(coordinatorLayout, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_BACKWARD, null, new AccessibilityViewCommand() { // from class: com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior.2
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // androidx.core.view.accessibility.AccessibilityViewCommand
                        public boolean perform(View view2, AccessibilityViewCommand.CommandArguments commandArguments) {
                            BaseBehavior.this.onNestedPreScroll(coordinatorLayout, (CoordinatorLayout) t, view, 0, i, new int[]{0, 0}, 1);
                            return true;
                        }
                    });
                }
            }
        }

        private void addActionToExpand(CoordinatorLayout coordinatorLayout, final T t, AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat, final boolean z) {
            ViewCompat.replaceAccessibilityAction(coordinatorLayout, accessibilityActionCompat, null, new AccessibilityViewCommand() { // from class: com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior.3
                @Override // androidx.core.view.accessibility.AccessibilityViewCommand
                public boolean perform(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
                    t.setExpanded(z);
                    return true;
                }
            });
        }

        private int calculateSnapOffset(int i, int i2, int i3) {
            return i < (i2 + i3) / 2 ? i2 : i3;
        }

        private boolean canScrollChildren(CoordinatorLayout coordinatorLayout, T t, View view) {
            return t.hasScrollableChildren() && coordinatorLayout.getHeight() - view.getHeight() <= t.getHeight();
        }

        private void cancelOffsetAnimation() {
            ValueAnimator valueAnimator = this.offsetAnimator;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                return;
            }
            this.offsetAnimator.cancel();
        }

        private static boolean checkFlag(int i, int i2) {
            return (i & i2) == i2;
        }

        private View findFirstScrollingChild(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if ((childAt instanceof NestedScrollingChild) || (childAt instanceof ListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        private static View getAppBarChildOnOffset(COUIAppBarLayout cOUIAppBarLayout, int i) {
            int iAbs = Math.abs(i);
            int childCount = cOUIAppBarLayout.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = cOUIAppBarLayout.getChildAt(i2);
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    return childAt;
                }
            }
            return null;
        }

        private int getChildIndexOnOffset(T t, int i) {
            int childCount = t.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = t.getChildAt(i2);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (checkFlag(layoutParams.getScrollFlags(), 32)) {
                    top -= ((LinearLayout.LayoutParams) layoutParams).topMargin;
                    bottom += ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                }
                int i3 = -i;
                if (top <= i3 && bottom >= i3) {
                    return i2;
                }
            }
            return -1;
        }

        private void installSpringDispatchListener(CoordinatorLayout coordinatorLayout, T t, int i, int i2) {
            COUIViewOffsetHelper cOUIViewOffsetHelper;
            this.mSpringDispatchDirection = i < i2 ? -1 : 1;
            if (this.mSpringDispatchListenerInstalled || (cOUIViewOffsetHelper = this.mViewOffsetHelper) == null) {
                return;
            }
            COUIAppBarLayout$BaseBehavior$$ExternalSyntheticLambda0 cOUIAppBarLayout$BaseBehavior$$ExternalSyntheticLambda0 = new COUIAppBarLayout$BaseBehavior$$ExternalSyntheticLambda0();
            cOUIAppBarLayout$BaseBehavior$$ExternalSyntheticLambda0.f$0 = this;
            cOUIAppBarLayout$BaseBehavior$$ExternalSyntheticLambda0.f$1 = t;
            cOUIAppBarLayout$BaseBehavior$$ExternalSyntheticLambda0.f$2 = coordinatorLayout;
            VarHandle.storeStoreFence();
            cOUIViewOffsetHelper.setOnAnimateUpdateListener(cOUIAppBarLayout$BaseBehavior$$ExternalSyntheticLambda0);
            this.mSpringDispatchListenerInstalled = true;
        }

        private int interpolateOffset(T t, int i) {
            int iAbs = Math.abs(i);
            int childCount = t.getChildCount();
            int topInset = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= childCount) {
                    break;
                }
                View childAt = t.getChildAt(i2);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                Interpolator scrollInterpolator = layoutParams.getScrollInterpolator();
                if (iAbs < childAt.getTop() || iAbs > childAt.getBottom()) {
                    i2++;
                } else if (scrollInterpolator != null) {
                    int scrollFlags = layoutParams.getScrollFlags();
                    if ((scrollFlags & 1) != 0) {
                        topInset = childAt.getHeight() + ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                        if ((scrollFlags & 2) != 0) {
                            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                            topInset -= childAt.getMinimumHeight();
                        }
                    }
                    WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
                    if (childAt.getFitsSystemWindows()) {
                        topInset -= t.getTopInset();
                    }
                    if (topInset > 0) {
                        float f = topInset;
                        return (childAt.getTop() + Math.round(scrollInterpolator.getInterpolation((iAbs - childAt.getTop()) / f) * f)) * Integer.signum(i);
                    }
                }
            }
            return i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$installSpringDispatchListener$0(COUIAppBarLayout cOUIAppBarLayout, CoordinatorLayout coordinatorLayout, COUIViewOffsetHelper cOUIViewOffsetHelper, int i) {
            if (COUIAppBarLayout.DEBUG) {
                COUILog.d(COUIAppBarLayout.TAG, "mSpringDispatchListenerInstalled currentOffset: " + i);
            }
            for (int i2 = 0; i2 < cOUIAppBarLayout.getChildCount(); i2++) {
                LayoutParams layoutParams = (LayoutParams) cOUIAppBarLayout.getChildAt(i2).getLayoutParams();
                ChildScrollEffect scrollEffect = layoutParams.getScrollEffect();
                if (scrollEffect != null && (layoutParams.getScrollFlags() & 1) != 0) {
                    scrollEffect.onOffsetChanged(cOUIAppBarLayout, cOUIAppBarLayout.getChildAt(i2), i);
                }
            }
            cOUIAppBarLayout.onOffsetChanged(i);
            updateAppBarLayoutDrawableState(coordinatorLayout, cOUIAppBarLayout, i, this.mSpringDispatchDirection, false);
        }

        private boolean shouldJumpElevationState(CoordinatorLayout coordinatorLayout, T t) {
            List dependents = coordinatorLayout.getDependents(t);
            int size = dependents.size();
            for (int i = 0; i < size; i++) {
                CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) ((View) dependents.get(i)).getLayoutParams()).getBehavior();
                if (behavior instanceof ScrollingViewBehavior) {
                    return ((ScrollingViewBehavior) behavior).getOverlayTop() != 0;
                }
            }
            return false;
        }

        private void updateAccessibilityActions(CoordinatorLayout coordinatorLayout, T t) {
            ViewCompat.removeAccessibilityAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_FORWARD.getId(), coordinatorLayout);
            ViewCompat.removeActionWithId(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_BACKWARD.getId(), coordinatorLayout);
            ViewCompat.notifyViewAccessibilityStateChangedIfNeeded(0, coordinatorLayout);
            View viewFindFirstScrollingChild = findFirstScrollingChild(coordinatorLayout);
            if (viewFindFirstScrollingChild == null || t.getTotalScrollRange() == 0 || !(((CoordinatorLayout.LayoutParams) viewFindFirstScrollingChild.getLayoutParams()).getBehavior() instanceof ScrollingViewBehavior)) {
                return;
            }
            addAccessibilityScrollActions(coordinatorLayout, t, viewFindFirstScrollingChild);
        }

        private void updateAppBarLayoutDrawableState(CoordinatorLayout coordinatorLayout, T t, int i, int i2, boolean z) {
            View appBarChildOnOffset = getAppBarChildOnOffset(t, i);
            boolean zShouldLift = false;
            if (appBarChildOnOffset != null) {
                int scrollFlags = ((LayoutParams) appBarChildOnOffset.getLayoutParams()).getScrollFlags();
                if ((scrollFlags & 1) != 0) {
                    WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                    int minimumHeight = appBarChildOnOffset.getMinimumHeight();
                    if (i2 <= 0 || (scrollFlags & 12) == 0 ? !((scrollFlags & 2) == 0 || (-i) < (appBarChildOnOffset.getBottom() - minimumHeight) - t.getTopInset()) : (-i) >= (appBarChildOnOffset.getBottom() - minimumHeight) - t.getTopInset()) {
                        zShouldLift = true;
                    }
                }
            }
            if (t.isLiftOnScroll()) {
                zShouldLift = t.shouldLift(findFirstScrollingChild(coordinatorLayout));
            }
            boolean liftedState = t.setLiftedState(zShouldLift);
            if (z || (liftedState && shouldJumpElevationState(coordinatorLayout, t))) {
                t.jumpDrawablesToCurrentState();
            }
        }

        public void animateOffsetTo(CoordinatorLayout coordinatorLayout, T t, int i, float f) {
            int iAbs = Math.abs(getTopBottomOffsetForScrollingSibling() - i);
            float fAbs = Math.abs(f);
            animateOffsetWithDuration(coordinatorLayout, t, i, fAbs > 0.0f ? Math.round((iAbs / fAbs) * 1000.0f) * 3 : (int) (((iAbs / t.getHeight()) + 1.0f) * 150.0f));
        }

        public void animateOffsetWithDuration(final CoordinatorLayout coordinatorLayout, final T t, int i, int i2) {
            int topBottomOffsetForScrollingSibling = getTopBottomOffsetForScrollingSibling();
            cancelOffsetAnimation();
            if (COUIAppBarLayout.DEBUG) {
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("animateOffsetWithDuration offset: ", i, i2, " (valueAnimator; duration=", ") currentOffset:");
                sbM.append(topBottomOffsetForScrollingSibling);
                COUILog.d(COUIAppBarLayout.TAG, sbM.toString());
            }
            if (topBottomOffsetForScrollingSibling == i) {
                return;
            }
            if (this.offsetAnimator == null) {
                ValueAnimator valueAnimator = new ValueAnimator();
                this.offsetAnimator = valueAnimator;
                valueAnimator.setInterpolator(AnimationUtils.DECELERATE_INTERPOLATOR);
                this.offsetAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        BaseBehavior.this.setHeaderTopBottomOffset(coordinatorLayout, t, ((Integer) valueAnimator2.getAnimatedValue()).intValue());
                    }
                });
            }
            this.offsetAnimator.setDuration(Math.min(i2, 600));
            this.offsetAnimator.setIntValues(topBottomOffsetForScrollingSibling, i);
            this.offsetAnimator.start();
        }

        @Override // com.google.android.material.appbar.COUIHeaderBehavior
        public boolean canDragView(T t) {
            BaseDragCallback baseDragCallback = this.onDragCallback;
            if (baseDragCallback != null) {
                return baseDragCallback.canDrag(t);
            }
            WeakReference<View> weakReference = this.lastNestedScrollingChildRef;
            if (weakReference == null) {
                return true;
            }
            View view = weakReference.get();
            return (view == null || !view.isShown() || view.canScrollVertically(-1)) ? false : true;
        }

        @Override // com.google.android.material.appbar.COUIHeaderBehavior
        public int getTopBottomOffsetForScrollingSibling() {
            return getTopAndBottomOffset() + this.offsetDelta;
        }

        public boolean isOffsetAnimatorRunning() {
            ValueAnimator valueAnimator = this.offsetAnimator;
            return (valueAnimator != null && valueAnimator.isRunning()) || isAnimatingOffset();
        }

        public boolean isUseSpring() {
            return false;
        }

        @Override // com.google.android.material.appbar.COUIHeaderBehavior
        public int layoutRequestHeaderTopBottomOffset(CoordinatorLayout coordinatorLayout, T t, int i) {
            return setHeaderTopBottomOffset(coordinatorLayout, t, i, Integer.MIN_VALUE, Integer.MAX_VALUE, false, 0.0f, 0.0f, true);
        }

        @Override // com.google.android.material.appbar.COUIHeaderBehavior
        public void onFlingFinished(CoordinatorLayout coordinatorLayout, T t) {
            snapToChildIfNeeded(coordinatorLayout, t);
            if (t.isLiftOnScroll()) {
                t.setLiftedState(t.shouldLift(findFirstScrollingChild(coordinatorLayout)));
            }
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, T t, int i) {
            int iRound;
            boolean zOnLayoutChild = super.onLayoutChild(coordinatorLayout, (CoordinatorLayout) t, i);
            int pendingAction = t.getPendingAction();
            SavedState savedState = this.savedState;
            if (savedState == null || (pendingAction & 8) != 0) {
                if (pendingAction != 0) {
                    boolean z = (pendingAction & 4) != 0;
                    if ((pendingAction & 2) != 0) {
                        int i2 = -t.getUpNestedPreScrollRange();
                        if (z) {
                            animateOffsetTo(coordinatorLayout, t, i2, 0.0f);
                        } else {
                            layoutRequestHeaderTopBottomOffset(coordinatorLayout, (CoordinatorLayout) t, i2);
                        }
                    } else if ((pendingAction & 1) != 0) {
                        if (z) {
                            animateOffsetTo(coordinatorLayout, t, 0, 0.0f);
                        } else {
                            layoutRequestHeaderTopBottomOffset(coordinatorLayout, (CoordinatorLayout) t, 0);
                        }
                    }
                }
            } else if (savedState.fullyScrolled) {
                layoutRequestHeaderTopBottomOffset(coordinatorLayout, (CoordinatorLayout) t, -t.getTotalScrollRange());
            } else if (savedState.fullyExpanded) {
                layoutRequestHeaderTopBottomOffset(coordinatorLayout, (CoordinatorLayout) t, 0);
            } else {
                View childAt = t.getChildAt(savedState.firstVisibleChildIndex);
                int i3 = -childAt.getBottom();
                if (this.savedState.firstVisibleChildAtMinimumHeight) {
                    WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                    iRound = t.getTopInset() + childAt.getMinimumHeight() + i3;
                } else {
                    iRound = Math.round(childAt.getHeight() * this.savedState.firstVisibleChildPercentageShown) + i3;
                }
                layoutRequestHeaderTopBottomOffset(coordinatorLayout, (CoordinatorLayout) t, iRound);
            }
            t.resetPendingAction();
            this.savedState = null;
            layoutRequestTopAndBottomOffset(MathUtils.clamp(getTopAndBottomOffset(), -t.getTotalScrollRange(), 0));
            updateAppBarLayoutDrawableState(coordinatorLayout, t, getAnimateTopAndBottomOffset(), 0, true);
            t.onOffsetChanged(getAnimateTopAndBottomOffset());
            updateAccessibilityActions(coordinatorLayout, t);
            return zOnLayoutChild;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean onMeasureChild(CoordinatorLayout coordinatorLayout, T t, int i, int i2, int i3, int i4) {
            if (((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.LayoutParams) t.getLayoutParams())).height != -2) {
                return super.onMeasureChild(coordinatorLayout, (View) t, i, i2, i3, i4);
            }
            coordinatorLayout.onMeasureChild(t, i, i2, View.MeasureSpec.makeMeasureSpec(0, 0), i4);
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onNestedPreScroll(androidx.coordinatorlayout.widget.CoordinatorLayout r8, T r9, android.view.View r10, int r11, int r12, int[] r13, int r14) {
            /*
                r7 = this;
                if (r12 == 0) goto L27
                if (r12 >= 0) goto L11
                int r11 = r9.getTotalScrollRange()
                int r11 = -r11
                int r14 = r9.getDownNestedPreScrollRange()
                int r14 = r14 + r11
            Le:
                r4 = r11
                r5 = r14
                goto L18
            L11:
                int r11 = r9.getUpNestedPreScrollRange()
                int r11 = -r11
                r14 = 0
                goto Le
            L18:
                if (r4 == r5) goto L27
                r6 = 0
                r0 = r7
                r1 = r8
                r2 = r9
                r3 = r12
                int r7 = r0.scroll(r1, r2, r3, r4, r5, r6)
                r8 = 1
                r13[r8] = r7
                goto L28
            L27:
                r2 = r9
            L28:
                boolean r7 = r2.isLiftOnScroll()
                if (r7 == 0) goto L35
                boolean r7 = r2.shouldLift(r10)
                r2.setLiftedState(r7)
            L35:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior.onNestedPreScroll(androidx.coordinatorlayout.widget.CoordinatorLayout, com.google.android.material.appbar.COUIAppBarLayout, android.view.View, int, int, int[], int):void");
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public void onNestedScroll(CoordinatorLayout coordinatorLayout, T t, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
            if (i4 < 0) {
                iArr[1] = scroll(coordinatorLayout, t, i4, -t.getDownNestedScrollRange(), 0, 0);
            }
            if (i4 == 0) {
                updateAccessibilityActions(coordinatorLayout, t);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, T t, Parcelable parcelable) {
            if (parcelable instanceof SavedState) {
                restoreScrollState((SavedState) parcelable, true);
                super.onRestoreInstanceState(coordinatorLayout, (View) t, this.savedState.getSuperState());
            } else {
                super.onRestoreInstanceState(coordinatorLayout, (View) t, parcelable);
                this.savedState = null;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, T t) {
            Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState(coordinatorLayout, (View) t);
            SavedState savedStateSaveScrollState = saveScrollState(parcelableOnSaveInstanceState, t);
            return savedStateSaveScrollState == null ? parcelableOnSaveInstanceState : savedStateSaveScrollState;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, T t, View view, View view2, int i, int i2) {
            boolean z = (i & 2) != 0 && (t.isLiftOnScroll() || canScrollChildren(coordinatorLayout, t, view));
            if (z) {
                cancelOffsetAnimation();
            }
            this.lastNestedScrollingChildRef = null;
            this.lastStartedType = i2;
            return z;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, T t, View view, int i) {
            if (this.lastStartedType == 0 || i == 1) {
                snapToChildIfNeeded(coordinatorLayout, t);
                if (t.isLiftOnScroll()) {
                    t.setLiftedState(t.shouldLift(view));
                }
            }
            this.lastNestedScrollingChildRef = new WeakReference<>(view);
        }

        public void restoreScrollState(SavedState savedState, boolean z) {
            if (this.savedState == null || z) {
                this.savedState = savedState;
            }
        }

        public SavedState saveScrollState(Parcelable parcelable, T t) {
            int topAndBottomOffset = getTopAndBottomOffset();
            int childCount = t.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = t.getChildAt(i);
                int bottom = childAt.getBottom() + topAndBottomOffset;
                if (childAt.getTop() + topAndBottomOffset <= 0 && bottom >= 0) {
                    if (parcelable == null) {
                        parcelable = AbsSavedState.EMPTY_STATE;
                    }
                    SavedState savedState = new SavedState(parcelable);
                    boolean z = topAndBottomOffset == 0;
                    savedState.fullyExpanded = z;
                    savedState.fullyScrolled = !z && (-topAndBottomOffset) >= t.getTotalScrollRange();
                    savedState.firstVisibleChildIndex = i;
                    WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                    savedState.firstVisibleChildAtMinimumHeight = bottom == t.getTopInset() + childAt.getMinimumHeight();
                    savedState.firstVisibleChildPercentageShown = bottom / childAt.getHeight();
                    return savedState;
                }
            }
            return null;
        }

        public void setDragCallback(BaseDragCallback baseDragCallback) {
            this.onDragCallback = baseDragCallback;
        }

        public final int setHeaderTopBottomOffset(CoordinatorLayout coordinatorLayout, T t, int i, int i2, int i3, boolean z, float f, float f2, boolean z2) {
            return setHeaderTopBottomOffsetInternal(coordinatorLayout, t, i, i2, i3, z, f, f2, false, z2);
        }

        public final int setHeaderTopBottomOffsetInternal(CoordinatorLayout coordinatorLayout, T t, int i, int i2, int i3, boolean z, float f, float f2, boolean z2, boolean z3) {
            int topBottomOffsetForScrollingSibling = getTopBottomOffsetForScrollingSibling();
            if (COUIAppBarLayout.DEBUG) {
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("setHeaderTopBottomOffset.start newOffset: ", i, topBottomOffsetForScrollingSibling, " curOffset=", " minOffset=");
                RectList$$ExternalSyntheticOutline0.m(i2, i3, " maxOffset=", " isSpring=", sbM);
                sbM.append(z);
                COUILog.d(COUIAppBarLayout.TAG, sbM.toString());
            }
            int i4 = 0;
            if (i2 == 0 || topBottomOffsetForScrollingSibling < i2 || topBottomOffsetForScrollingSibling > i3) {
                this.offsetDelta = 0;
            } else {
                i = MathUtils.clamp(i, i2, i3);
                if (topBottomOffsetForScrollingSibling != i) {
                    int iInterpolateOffset = t.hasChildWithInterpolator() ? interpolateOffset(t, i) : i;
                    if (z) {
                        installSpringDispatchListener(coordinatorLayout, t, i, topBottomOffsetForScrollingSibling);
                        animateTopAndBottomOffset(iInterpolateOffset, f, f2, z2);
                        this.offsetDelta = i - iInterpolateOffset;
                        i4 = topBottomOffsetForScrollingSibling - i;
                    } else {
                        boolean zLayoutRequestTopAndBottomOffset = z3 ? layoutRequestTopAndBottomOffset(iInterpolateOffset) : setTopAndBottomOffset(iInterpolateOffset);
                        int i5 = topBottomOffsetForScrollingSibling - i;
                        this.offsetDelta = i - iInterpolateOffset;
                        if (zLayoutRequestTopAndBottomOffset) {
                            while (i4 < t.getChildCount()) {
                                LayoutParams layoutParams = (LayoutParams) t.getChildAt(i4).getLayoutParams();
                                ChildScrollEffect scrollEffect = layoutParams.getScrollEffect();
                                if (scrollEffect != null && (layoutParams.getScrollFlags() & 1) != 0) {
                                    scrollEffect.onOffsetChanged(t, t.getChildAt(i4), getTopAndBottomOffset());
                                }
                                i4++;
                            }
                        }
                        if (!zLayoutRequestTopAndBottomOffset && t.hasChildWithInterpolator()) {
                            coordinatorLayout.dispatchDependentViewsChanged(t);
                        }
                        t.onOffsetChanged(getTopAndBottomOffset());
                        updateAppBarLayoutDrawableState(coordinatorLayout, t, i, i < topBottomOffsetForScrollingSibling ? -1 : 1, false);
                        i4 = i5;
                    }
                }
            }
            updateAccessibilityActions(coordinatorLayout, t);
            if (COUIAppBarLayout.DEBUG) {
                StringBuilder sbM2 = ListPopupWindow$$ExternalSyntheticOutline0.m(i4, "setHeaderTopBottomOffset.end consumed: ", " offsetDelta=");
                sbM2.append(this.offsetDelta);
                sbM2.append(" newOffset=");
                sbM2.append(i);
                COUILog.d(COUIAppBarLayout.TAG, sbM2.toString());
            }
            return i4;
        }

        public void snapToChildIfNeeded(CoordinatorLayout coordinatorLayout, T t) {
            int paddingTop = t.getPaddingTop() + t.getTopInset();
            int topBottomOffsetForScrollingSibling = getTopBottomOffsetForScrollingSibling() - paddingTop;
            int childIndexOnOffset = getChildIndexOnOffset(t, topBottomOffsetForScrollingSibling);
            if (childIndexOnOffset >= 0) {
                View childAt = t.getChildAt(childIndexOnOffset);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int scrollFlags = layoutParams.getScrollFlags();
                if ((scrollFlags & 17) == 17) {
                    int topInset = -childAt.getTop();
                    int minimumHeight = -childAt.getBottom();
                    if (childIndexOnOffset == 0) {
                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                        if (t.getFitsSystemWindows() && childAt.getFitsSystemWindows()) {
                            topInset -= t.getTopInset();
                        }
                    }
                    if (checkFlag(scrollFlags, 2)) {
                        WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
                        minimumHeight += childAt.getMinimumHeight();
                    } else if (checkFlag(scrollFlags, 5)) {
                        WeakHashMap weakHashMap3 = ViewCompat.sViewPropertyAnimatorMap;
                        int minimumHeight2 = childAt.getMinimumHeight() + minimumHeight;
                        if (topBottomOffsetForScrollingSibling < minimumHeight2) {
                            topInset = minimumHeight2;
                        } else {
                            minimumHeight = minimumHeight2;
                        }
                    }
                    if (checkFlag(scrollFlags, 32)) {
                        topInset += ((LinearLayout.LayoutParams) layoutParams).topMargin;
                        minimumHeight -= ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                    }
                    animateOffsetTo(coordinatorLayout, t, MathUtils.clamp(calculateSnapOffset(topBottomOffsetForScrollingSibling, minimumHeight, topInset) + paddingTop, -t.getTotalScrollRange(), 0), 0.0f);
                }
            }
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.mSpringDispatchDirection = 1;
        }

        @Override // com.google.android.material.appbar.COUIHeaderBehavior
        public int getMaxDragOffset(T t) {
            return -t.getDownNestedScrollRange();
        }

        @Override // com.google.android.material.appbar.COUIHeaderBehavior
        public int getScrollRangeForDragFling(T t) {
            return t.getTotalScrollRange();
        }

        @Override // com.google.android.material.appbar.COUIHeaderBehavior
        public int setHeaderTopBottomOffset(CoordinatorLayout coordinatorLayout, T t, int i, int i2, int i3) {
            return setHeaderTopBottomOffset(coordinatorLayout, t, i, i2, i3, false, 0.0f, 0.0f, false);
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public class SavedState extends AbsSavedState {
            public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior.SavedState.1
                @Override // android.os.Parcelable.Creator
                public SavedState createFromParcel(Parcel parcel) {
                    return new SavedState(parcel, null);
                }

                @Override // android.os.Parcelable.Creator
                public SavedState[] newArray(int i) {
                    return new SavedState[i];
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.ClassLoaderCreator
                public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return new SavedState(parcel, classLoader);
                }
            };
            boolean firstVisibleChildAtMinimumHeight;
            int firstVisibleChildIndex;
            float firstVisibleChildPercentageShown;
            boolean fullyExpanded;
            boolean fullyScrolled;

            public SavedState(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.fullyScrolled = parcel.readByte() != 0;
                this.fullyExpanded = parcel.readByte() != 0;
                this.firstVisibleChildIndex = parcel.readInt();
                this.firstVisibleChildPercentageShown = parcel.readFloat();
                this.firstVisibleChildAtMinimumHeight = parcel.readByte() != 0;
            }

            @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                super.writeToParcel(parcel, i);
                parcel.writeByte(this.fullyScrolled ? (byte) 1 : (byte) 0);
                parcel.writeByte(this.fullyExpanded ? (byte) 1 : (byte) 0);
                parcel.writeInt(this.firstVisibleChildIndex);
                parcel.writeFloat(this.firstVisibleChildPercentageShown);
                parcel.writeByte(this.firstVisibleChildAtMinimumHeight ? (byte) 1 : (byte) 0);
            }

            public SavedState(Parcelable parcelable) {
                super(parcelable);
            }
        }
    }

    public void removeOnOffsetChangedListener(OnOffsetChangedListener onOffsetChangedListener) {
        removeOnOffsetChangedListener((BaseOnOffsetChangedListener) onOffsetChangedListener);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class ScrollingViewBehavior extends COUIHeaderScrollingViewBehavior {
        private COUICoordinatorScrollingViewAnimator mCoordinatorLayoutAnimator;

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ScrollingViewBehavior_Layout);
            setOverlayTop(typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0));
            typedArrayObtainStyledAttributes.recycle();
        }

        private void appBarOffsetChildAsNeeded(View view, View view2) {
            CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) view2.getLayoutParams()).getBehavior();
            if (behavior instanceof AppBarLayout.BaseBehavior) {
                AppBarLayout.BaseBehavior baseBehavior = (AppBarLayout.BaseBehavior) behavior;
                int bottom = (((view2.getBottom() - view.getTop()) + (baseBehavior.getTopBottomOffsetForScrollingSibling() - baseBehavior.getTopAndBottomOffset())) + getVerticalLayoutGap()) - getOverlapPixelsForOffset(view2);
                WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                view.offsetTopAndBottom(bottom);
            }
        }

        private void couiAppBarOffsetChildAsNeeded(View view, final View view2) {
            CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) view2.getLayoutParams()).getBehavior();
            if (behavior instanceof BaseBehavior) {
                final BaseBehavior baseBehavior = (BaseBehavior) behavior;
                if (!baseBehavior.isUseSpring()) {
                    int bottom = ((baseBehavior.offsetDelta + (view2.getBottom() - view.getTop())) + getVerticalLayoutGap()) - getOverlapPixelsForOffset(view2);
                    WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                    view.offsetTopAndBottom(bottom);
                    return;
                }
                COUICoordinatorScrollingViewAnimator cOUICoordinatorScrollingViewAnimator = this.mCoordinatorLayoutAnimator;
                if (cOUICoordinatorScrollingViewAnimator != null) {
                    if (view2 instanceof COUIAppBarLayout) {
                        cOUICoordinatorScrollingViewAnimator.updateChildLayoutTop(view2);
                    }
                    this.mCoordinatorLayoutAnimator.applyChildOffset();
                    return;
                }
                COUIViewOffsetHelper cOUIViewOffsetHelper = baseBehavior.mViewOffsetHelper;
                COUIViewOffsetHelper cOUIViewOffsetHelper2 = this.mViewOffsetHelper;
                if (cOUIViewOffsetHelper != null && cOUIViewOffsetHelper2 != null) {
                    COUICoordinatorScrollingViewAnimator cOUICoordinatorScrollingViewAnimator2 = new COUICoordinatorScrollingViewAnimator(view2, view, cOUIViewOffsetHelper, cOUIViewOffsetHelper2, new COUICoordinatorScrollingViewAnimator.OffsetParamsProvider() { // from class: com.google.android.material.appbar.COUIAppBarLayout.ScrollingViewBehavior.1
                        @Override // com.google.android.material.appbar.COUICoordinatorScrollingViewAnimator.OffsetParamsProvider
                        public int getOffsetDelta() {
                            return baseBehavior.offsetDelta;
                        }

                        @Override // com.google.android.material.appbar.COUICoordinatorScrollingViewAnimator.OffsetParamsProvider
                        public int getOverlapPixels() {
                            return ScrollingViewBehavior.this.getOverlapPixelsForOffset(view2);
                        }

                        @Override // com.google.android.material.appbar.COUICoordinatorScrollingViewAnimator.OffsetParamsProvider
                        public int getVerticalLayoutGap() {
                            return ScrollingViewBehavior.this.getVerticalLayoutGap();
                        }
                    });
                    this.mCoordinatorLayoutAnimator = cOUICoordinatorScrollingViewAnimator2;
                    cOUICoordinatorScrollingViewAnimator2.initialize();
                } else {
                    int bottom2 = ((baseBehavior.offsetDelta + (view2.getBottom() - view.getTop())) + getVerticalLayoutGap()) - getOverlapPixelsForOffset(view2);
                    WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
                    view.offsetTopAndBottom(bottom2);
                }
            }
        }

        private View findAppBarDependency(CoordinatorLayout coordinatorLayout, View view) {
            List dependencies = coordinatorLayout.getDependencies(view);
            int size = dependencies.size();
            for (int i = 0; i < size; i++) {
                View view2 = (View) dependencies.get(i);
                if ((view2 instanceof COUIAppBarLayout) || (view2 instanceof AppBarLayout)) {
                    return view2;
                }
            }
            return null;
        }

        private static int getAppBarLayoutOffset(View view) {
            CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) view.getLayoutParams()).getBehavior();
            if (behavior instanceof BaseBehavior) {
                return ((BaseBehavior) behavior).getTopBottomOffsetForScrollingSibling();
            }
            if (behavior instanceof AppBarLayout.BaseBehavior) {
                return ((AppBarLayout.BaseBehavior) behavior).getTopBottomOffsetForScrollingSibling();
            }
            return 0;
        }

        private void offsetChildAsNeeded(View view, View view2) {
            if (COUIAppBarLayout.DEBUG) {
                COUILog.d(COUIAppBarLayout.TAG, "offsetChildAsNeeded: " + view.getTop() + "child ScrollY = " + view.getScrollY() + " SimpleName: " + view.getClass().getSimpleName() + view);
            }
            if (view2 instanceof AppBarLayout) {
                appBarOffsetChildAsNeeded(view, view2);
            } else {
                couiAppBarOffsetChildAsNeeded(view, view2);
            }
        }

        private void updateLiftedStateIfNeeded(View view, View view2) {
            if (view2 instanceof COUIAppBarLayout) {
                COUIAppBarLayout cOUIAppBarLayout = (COUIAppBarLayout) view2;
                if (cOUIAppBarLayout.isLiftOnScroll()) {
                    cOUIAppBarLayout.setLiftedState(cOUIAppBarLayout.shouldLift(view));
                    return;
                }
                return;
            }
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.isLiftOnScroll()) {
                    appBarLayout.setLiftedState(appBarLayout.shouldLift(view));
                }
            }
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean animateTopAndBottomOffset(int i, float f, float f2, boolean z) {
            return super.animateTopAndBottomOffset(i, f, f2, z);
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ void cancelAnimateOffset() {
            super.cancelAnimateOffset();
        }

        @Override // com.google.android.material.appbar.COUIHeaderScrollingViewBehavior
        public View findFirstDependency(List<View> list) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                View view = list.get(i);
                if ((view instanceof COUIAppBarLayout) || (view instanceof AppBarLayout)) {
                    return view;
                }
            }
            return null;
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ int getAnimateTopAndBottomOffset() {
            return super.getAnimateTopAndBottomOffset();
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ int getLeftAndRightOffset() {
            return super.getLeftAndRightOffset();
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
        
            if (r4 == 0) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0023, code lost:
        
            return (r5 / r4) + 1.0f;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x003e, code lost:
        
            if (r4 == 0) goto L23;
         */
        @Override // com.google.android.material.appbar.COUIHeaderScrollingViewBehavior
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public float getOverlapRatioForOffset(android.view.View r5) {
            /*
                r4 = this;
                boolean r4 = r5 instanceof com.google.android.material.appbar.COUIAppBarLayout
                r0 = 1065353216(0x3f800000, float:1.0)
                r1 = 0
                if (r4 == 0) goto L24
                com.google.android.material.appbar.COUIAppBarLayout r5 = (com.google.android.material.appbar.COUIAppBarLayout) r5
                int r4 = r5.getTotalScrollRange()
                int r2 = r5.getDownNestedPreScrollRange()
                int r5 = getAppBarLayoutOffset(r5)
                if (r2 == 0) goto L1c
                int r3 = r4 + r5
                if (r3 > r2) goto L1c
                return r1
            L1c:
                int r4 = r4 - r2
                if (r4 == 0) goto L41
            L1f:
                float r5 = (float) r5
                float r4 = (float) r4
                float r5 = r5 / r4
                float r5 = r5 + r0
                return r5
            L24:
                boolean r4 = r5 instanceof com.google.android.material.appbar.AppBarLayout
                if (r4 == 0) goto L41
                com.google.android.material.appbar.AppBarLayout r5 = (com.google.android.material.appbar.AppBarLayout) r5
                int r4 = r5.getTotalScrollRange()
                int r2 = r5.getDownNestedPreScrollRange()
                int r5 = getAppBarLayoutOffset(r5)
                if (r2 == 0) goto L3d
                int r3 = r4 + r5
                if (r3 > r2) goto L3d
                return r1
            L3d:
                int r4 = r4 - r2
                if (r4 == 0) goto L41
                goto L1f
            L41:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.COUIAppBarLayout.ScrollingViewBehavior.getOverlapRatioForOffset(android.view.View):float");
        }

        @Override // com.google.android.material.appbar.COUIHeaderScrollingViewBehavior
        public int getScrollRange(View view) {
            return view instanceof COUIAppBarLayout ? ((COUIAppBarLayout) view).getTotalScrollRange() : view instanceof AppBarLayout ? ((AppBarLayout) view).getTotalScrollRange() : super.getScrollRange(view);
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ int getTopAndBottomOffset() {
            return super.getTopAndBottomOffset();
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean isAnimatingOffset() {
            return super.isAnimatingOffset();
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean isHorizontalOffsetEnabled() {
            return super.isHorizontalOffsetEnabled();
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean isVerticalOffsetEnabled() {
            return super.isVerticalOffsetEnabled();
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return (view2 instanceof COUIAppBarLayout) || (view2 instanceof AppBarLayout);
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean layoutRequestTopAndBottomOffset(int i) {
            return super.layoutRequestTopAndBottomOffset(i);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
            offsetChildAsNeeded(view, view2);
            updateLiftedStateIfNeeded(view, view2);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public void onDependentViewRemoved(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if ((view2 instanceof COUIAppBarLayout) || (view2 instanceof AppBarLayout)) {
                ViewCompat.removeAccessibilityAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_FORWARD.getId(), coordinatorLayout);
                ViewCompat.removeActionWithId(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_BACKWARD.getId(), coordinatorLayout);
                ViewCompat.notifyViewAccessibilityStateChangedIfNeeded(0, coordinatorLayout);
            }
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i) {
            if (COUIAppBarLayout.DEBUG) {
                COUILog.d(COUIAppBarLayout.TAG, "ScrollingViewBehavior.onLayoutChild child Bottom = " + view.getBottom() + " SimpleName = " + view.getClass().getSimpleName());
            }
            View viewFindAppBarDependency = findAppBarDependency(coordinatorLayout, view);
            if (viewFindAppBarDependency instanceof AppBarLayout) {
                return super.onLayoutChild(coordinatorLayout, view, i);
            }
            layoutChild(coordinatorLayout, view, i);
            if (this.mViewOffsetHelper == null) {
                this.mViewOffsetHelper = new COUIViewOffsetHelper(view);
            }
            CoordinatorLayout.Behavior behavior = viewFindAppBarDependency != null ? ((CoordinatorLayout.LayoutParams) viewFindAppBarDependency.getLayoutParams()).getBehavior() : null;
            if (behavior == null || !(behavior instanceof BaseBehavior)) {
                this.mViewOffsetHelper.onViewLayout();
                boolean zIsAnimatingOffset = this.mViewOffsetHelper.isAnimatingOffset();
                COUIViewOffsetHelper cOUIViewOffsetHelper = this.mViewOffsetHelper;
                if (zIsAnimatingOffset) {
                    cOUIViewOffsetHelper.applyOffsets(cOUIViewOffsetHelper.getAnimateTopAndBottomOffset());
                } else {
                    cOUIViewOffsetHelper.applyOffsets();
                }
            } else {
                COUIAppBarLayout cOUIAppBarLayout = (COUIAppBarLayout) viewFindAppBarDependency;
                COUIViewOffsetHelper cOUIViewOffsetHelper2 = ((BaseBehavior) behavior).mViewOffsetHelper;
                this.mViewOffsetHelper.onViewLayout(cOUIAppBarLayout, cOUIViewOffsetHelper2 != null ? cOUIViewOffsetHelper2.getLayoutTop() : viewFindAppBarDependency.getTop());
                if (this.mViewOffsetHelper.isAnimatingOffset()) {
                    COUIViewOffsetHelper cOUIViewOffsetHelper3 = this.mViewOffsetHelper;
                    cOUIViewOffsetHelper3.applyOffsets(cOUIViewOffsetHelper3.getAnimateTopAndBottomOffset());
                } else {
                    COUICoordinatorScrollingViewAnimator cOUICoordinatorScrollingViewAnimator = this.mCoordinatorLayoutAnimator;
                    if (cOUICoordinatorScrollingViewAnimator != null) {
                        cOUICoordinatorScrollingViewAnimator.applyChildOffset();
                    } else {
                        this.mViewOffsetHelper.applyOffsets();
                    }
                }
            }
            if (getTempTopBottomOffset() != 0) {
                this.mViewOffsetHelper.layoutRequestTopAndBottomOffset(getTempTopBottomOffset());
                setTempTopBottomOffset(0);
            }
            if (getTempLeftRightOffset() != 0) {
                this.mViewOffsetHelper.setLeftAndRightOffset(getTempLeftRightOffset());
                setTempLeftRightOffset(0);
            }
            if (!COUIAppBarLayout.DEBUG) {
                return true;
            }
            COUILog.d(COUIAppBarLayout.TAG, "after ScrollingViewBehavior.onLayoutChild child Bottom = " + view.getBottom() + " SimpleName = " + view.getClass().getSimpleName());
            return true;
        }

        @Override // com.google.android.material.appbar.COUIHeaderScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ boolean onMeasureChild(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
            return super.onMeasureChild(coordinatorLayout, view, i, i2, i3, i4);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean onRequestChildRectangleOnScreen(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z) {
            View viewFindFirstDependency = findFirstDependency(coordinatorLayout.getDependencies(view));
            if (viewFindFirstDependency != null) {
                if (shouldHeaderOverlapScrollingChild() && (viewFindFirstDependency instanceof COUIAppBarLayout)) {
                    this.tempRect2.set(rect);
                    this.tempRect2.offset(Math.round(view.getX()), Math.round(view.getY()));
                    this.tempRect1.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                    if (!this.tempRect1.contains(this.tempRect2)) {
                        ((COUIAppBarLayout) viewFindFirstDependency).setExpanded(false, !z);
                        return true;
                    }
                } else {
                    rect.offset(view.getLeft(), view.getTop());
                    Rect rect2 = this.tempRect1;
                    rect2.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                    if (!rect2.contains(rect)) {
                        if (viewFindFirstDependency instanceof COUIAppBarLayout) {
                            ((COUIAppBarLayout) viewFindFirstDependency).setExpanded(false, !z);
                        } else if (viewFindFirstDependency instanceof AppBarLayout) {
                            ((AppBarLayout) viewFindFirstDependency).setExpanded(false, !z);
                        }
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ void setHorizontalOffsetEnabled(boolean z) {
            super.setHorizontalOffsetEnabled(z);
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean setLeftAndRightOffset(int i) {
            return super.setLeftAndRightOffset(i);
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ void setOnAnimateUpdateListener(COUIViewOffsetHelper.OnAnimateUpdateListener onAnimateUpdateListener) {
            super.setOnAnimateUpdateListener(onAnimateUpdateListener);
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean setTopAndBottomOffset(int i) {
            return super.setTopAndBottomOffset(i);
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ void setVerticalOffsetEnabled(boolean z) {
            super.setVerticalOffsetEnabled(z);
        }

        public ScrollingViewBehavior() {
        }
    }

    public void addOnOffsetChangedListener(OnOffsetChangedListener onOffsetChangedListener) {
        addOnOffsetChangedListener((BaseOnOffsetChangedListener) onOffsetChangedListener);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public boolean setLiftedState(boolean z) {
        return setLiftedState(z, !this.liftableOverride);
    }

    public void setExpanded(boolean z, boolean z2) {
        setExpanded(z, z2, true);
    }

    public void setExpanded(boolean z) {
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        setExpanded(z, isLaidOut());
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class LayoutParams extends LinearLayout.LayoutParams {
        static final int COLLAPSIBLE_FLAGS = 10;
        static final int FLAG_QUICK_RETURN = 5;
        static final int FLAG_SNAP = 17;
        private static final int SCROLL_EFFECT_COMPRESS = 1;
        private static final int SCROLL_EFFECT_NONE = 0;
        public static final int SCROLL_FLAG_ENTER_ALWAYS = 4;
        public static final int SCROLL_FLAG_ENTER_ALWAYS_COLLAPSED = 8;
        public static final int SCROLL_FLAG_EXIT_UNTIL_COLLAPSED = 2;
        public static final int SCROLL_FLAG_NO_SCROLL = 0;
        public static final int SCROLL_FLAG_SCROLL = 1;
        public static final int SCROLL_FLAG_SNAP = 16;
        public static final int SCROLL_FLAG_SNAP_MARGINS = 32;
        private ChildScrollEffect scrollEffect;
        int scrollFlags;
        Interpolator scrollInterpolator;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        @Retention(RetentionPolicy.SOURCE)
        public @interface ScrollFlags {
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.scrollFlags = 1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.AppBarLayout_Layout);
            this.scrollFlags = typedArrayObtainStyledAttributes.getInt(1, 0);
            setScrollEffect(createScrollEffectFromInt(typedArrayObtainStyledAttributes.getInt(0, 0)));
            if (typedArrayObtainStyledAttributes.hasValue(2)) {
                this.scrollInterpolator = android.view.animation.AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        private ChildScrollEffect createScrollEffectFromInt(int i) {
            if (i != 1) {
                return null;
            }
            return new CompressChildScrollEffect();
        }

        public ChildScrollEffect getScrollEffect() {
            return this.scrollEffect;
        }

        public int getScrollFlags() {
            return this.scrollFlags;
        }

        public Interpolator getScrollInterpolator() {
            return this.scrollInterpolator;
        }

        public boolean isCollapsible() {
            int i = this.scrollFlags;
            return (i & 1) == 1 && (i & 10) != 0;
        }

        public void setScrollEffect(ChildScrollEffect childScrollEffect) {
            this.scrollEffect = childScrollEffect;
        }

        public void setScrollFlags(int i) {
            this.scrollFlags = i;
        }

        public void setScrollInterpolator(Interpolator interpolator) {
            this.scrollInterpolator = interpolator;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.scrollFlags = 1;
        }

        public LayoutParams(int i, int i2, float f) {
            super(i, i2, f);
            this.scrollFlags = 1;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.scrollFlags = 1;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.scrollFlags = 1;
        }

        public LayoutParams(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.scrollFlags = 1;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((LinearLayout.LayoutParams) layoutParams);
            this.scrollFlags = 1;
            this.scrollFlags = layoutParams.scrollFlags;
            this.scrollInterpolator = layoutParams.scrollInterpolator;
        }
    }

    public COUIAppBarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.appBarLayoutStyle);
    }

    public COUIAppBarLayout(Context context) {
        this(context, null);
    }
}
