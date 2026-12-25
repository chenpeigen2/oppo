package com.coui.appcompat.poplist;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.dynamicanimation.animation.FloatValueHolder;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.coui.appcompat.COUIMaterialStateManager;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.roundRect.COUIShapePath;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.scrollbar.COUIScrollBar;
import com.coui.appcompat.state.COUIMaskEffectDrawable;
import com.coui.appcompat.uiutil.AnimLevel;
import com.coui.appcompat.uiutil.UIUtil;
import com.coui.appcompat.version.COUIVersionUtil;
import com.oplus.graphics.OplusPathAdapter;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUITouchRecyclerView extends COUIRecyclerView {
    public static final boolean COUI_DEBUG;
    public static final int[] MASK_PRESSED;
    public boolean mAllowDispatchEvent;
    public boolean mAllowScroll;
    public boolean mClearMaskOnDown;
    public View mDownView;
    public boolean mDownViewIsDirectTouch;
    public int mDownY;
    public final int mHorizontalIconOnlyMaskHeight;
    public boolean mInTalkbackMode;
    public boolean mIsNeedVibrate;
    public int mLastMotion;
    public int mLastSlideSelectionPosition;
    public final int mMaskCornerRadius;
    public final int mMaskCornerRadiusHorizontalIconOnly;
    public final int mMaskCornerRadiusHorizontalWithText;
    public final float[] mMaskCornerRadiusScratch;
    public final int mMaskHorizontalMargin;
    public final float mMaskSmoothWeightNormal;
    public int mPendingPrepareAdapterPosition;
    public final int mScrollbarVerticalPadding;
    public final Rect mSharedMaskAnimEnd;
    public final Rect mSharedMaskAnimStart;
    public final Rect mSharedMaskBounds;
    public AnonymousClass2 mSharedMaskBoundsPreDrawListener;
    public COUIPopupListWindow$$ExternalSyntheticLambda8 mSharedMaskBoundsReadyAction;
    public float mSharedMaskCurrentCornerRadius;
    public float mSharedMaskCurrentWeight;
    public final COUIMaskEffectDrawable mSharedMaskDrawable;
    public float mSharedMaskEndCornerRadius;
    public float mSharedMaskEndWeight;
    public boolean mSharedMaskIsExiting;
    public OplusPathAdapter mSharedMaskOplusPathAdapter;
    public final Path mSharedMaskPath;
    public final RectF mSharedMaskRectF;
    public COUISpringAnimation mSharedMaskSpringAnim;
    public COUISpringForce mSharedMaskSpringForce;
    public float mSharedMaskStartCornerRadius;
    public float mSharedMaskStartWeight;
    public int mSharedMaskTargetPosition;
    public View mSharedMaskTargetView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.poplist.COUITouchRecyclerView$1, reason: invalid class name */
    public final class AnonymousClass1 implements ViewTreeObserver.OnGlobalLayoutListener {
        public /* synthetic */ COUITouchRecyclerView this$0;

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            COUITouchRecyclerView cOUITouchRecyclerView = this.this$0;
            boolean z = COUITouchRecyclerView.COUI_DEBUG;
            boolean z2 = true;
            if (!cOUITouchRecyclerView.canScrollVertically(1) && !cOUITouchRecyclerView.canScrollVertically(-1)) {
                z2 = false;
            }
            cOUITouchRecyclerView.setOverScrollEnable(z2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.poplist.COUITouchRecyclerView$2, reason: invalid class name */
    public final class AnonymousClass2 implements ViewTreeObserver.OnPreDrawListener {
        public /* synthetic */ COUITouchRecyclerView this$0;

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() throws ClassNotFoundException {
            View view;
            boolean zIsAttachedToWindow = this.this$0.isAttachedToWindow();
            COUITouchRecyclerView cOUITouchRecyclerView = this.this$0;
            if (!zIsAttachedToWindow) {
                boolean z = COUITouchRecyclerView.COUI_DEBUG;
                cOUITouchRecyclerView.unregisterSharedMaskBoundsPreDrawListener();
                cOUITouchRecyclerView.mPendingPrepareAdapterPosition = -1;
                cOUITouchRecyclerView.mSharedMaskBoundsReadyAction = null;
                return true;
            }
            int i = cOUITouchRecyclerView.mPendingPrepareAdapterPosition;
            if (i == -1) {
                cOUITouchRecyclerView.unregisterSharedMaskBoundsPreDrawListener();
                return true;
            }
            RecyclerView.Adapter adapter = cOUITouchRecyclerView.getAdapter();
            int itemCount = adapter != null ? adapter.getItemCount() : 0;
            int iMax = Math.max(0, i);
            while (true) {
                if (iMax >= itemCount) {
                    break;
                }
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = cOUITouchRecyclerView.findViewHolderForAdapterPosition(iMax);
                if (viewHolderFindViewHolderForAdapterPosition != null && (view = viewHolderFindViewHolderForAdapterPosition.itemView) != null && view.isEnabled() && cOUITouchRecyclerView.isSelectableMenuItem(iMax, view) && cOUITouchRecyclerView.computeSharedMaskEndForItem(view, iMax, cOUITouchRecyclerView.mSharedMaskAnimEnd, cOUITouchRecyclerView.mMaskCornerRadiusScratch)) {
                    cOUITouchRecyclerView.mSharedMaskIsExiting = false;
                    cOUITouchRecyclerView.mSharedMaskTargetView = view;
                    cOUITouchRecyclerView.mSharedMaskTargetPosition = iMax;
                    cOUITouchRecyclerView.syncMaskRect(cOUITouchRecyclerView.mMaskCornerRadiusScratch[0], cOUITouchRecyclerView.mSharedMaskAnimEnd);
                    this.this$0.unregisterSharedMaskBoundsPreDrawListener();
                    COUITouchRecyclerView cOUITouchRecyclerView2 = this.this$0;
                    cOUITouchRecyclerView2.mPendingPrepareAdapterPosition = -1;
                    COUIPopupListWindow$$ExternalSyntheticLambda8 cOUIPopupListWindow$$ExternalSyntheticLambda8 = cOUITouchRecyclerView2.mSharedMaskBoundsReadyAction;
                    cOUITouchRecyclerView2.mSharedMaskBoundsReadyAction = null;
                    cOUITouchRecyclerView2.invalidate();
                    if (cOUIPopupListWindow$$ExternalSyntheticLambda8 != null) {
                        cOUIPopupListWindow$$ExternalSyntheticLambda8.run();
                        return true;
                    }
                } else {
                    iMax++;
                }
            }
            return true;
        }
    }

    static {
        COUI_DEBUG = COUILog.LOG_DEBUG || Log.isLoggable("COUITouchRecyclerView", 3);
        MASK_PRESSED = new int[]{R.attr.state_pressed, R.attr.state_enabled};
    }

    public COUITouchRecyclerView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException, ClassNotFoundException {
        int color;
        super(context, attributeSet, i);
        this.mMaskCornerRadiusScratch = new float[1];
        this.mSharedMaskBounds = new Rect();
        this.mSharedMaskRectF = new RectF();
        this.mSharedMaskPath = new Path();
        this.mSharedMaskAnimStart = new Rect();
        this.mSharedMaskAnimEnd = new Rect();
        this.mAllowDispatchEvent = true;
        this.mAllowScroll = true;
        this.mIsNeedVibrate = true;
        this.mSharedMaskIsExiting = false;
        this.mLastMotion = -1;
        this.mSharedMaskTargetPosition = -1;
        this.mLastSlideSelectionPosition = -1;
        this.mPendingPrepareAdapterPosition = -1;
        float f = COUIContextUtil.getFloat(com.android.systemui.R.dimen.coui_popup_list_window_shared_mask_smooth_round_corner_weight, context);
        this.mMaskSmoothWeightNormal = f;
        this.mSharedMaskCurrentWeight = f;
        this.mMaskHorizontalMargin = context.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_mask_margin_horizontal);
        this.mScrollbarVerticalPadding = context.getResources().getDimensionPixelOffset(com.android.systemui.R.dimen.coui_popup_list_window_scrollbar_vertical_padding_new);
        int oSVersionCode = COUIVersionUtil.getOSVersionCode();
        AnimLevel animLevel = AnimLevel.MID_END;
        if (oSVersionCode <= 37 || !UIUtil.confirmLevelAnim(animLevel)) {
            this.mMaskCornerRadius = context.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_vertical_mask_radius);
        } else {
            this.mMaskCornerRadius = context.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_vertical_mask_radius_16_1);
        }
        if (COUIVersionUtil.getOSVersionCode() <= 37 || !UIUtil.confirmLevelAnim(animLevel)) {
            this.mMaskCornerRadiusHorizontalIconOnly = context.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_horizontal_mask_radius_icon_only);
        } else {
            this.mMaskCornerRadiusHorizontalIconOnly = context.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_horizontal_mask_radius_icon_only_16_1);
        }
        if (COUIVersionUtil.getOSVersionCode() <= 37 || !UIUtil.confirmLevelAnim(animLevel)) {
            this.mMaskCornerRadiusHorizontalWithText = context.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_horizontal_mask_radius_with_text);
        } else {
            this.mMaskCornerRadiusHorizontalWithText = context.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_horizontal_mask_radius_with_text_16_1);
        }
        this.mHorizontalIconOnlyMaskHeight = context.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.coui_popup_list_window_horizontal_item_icon_only_height);
        COUIMaskEffectDrawable cOUIMaskEffectDrawable = new COUIMaskEffectDrawable(context, 0);
        this.mSharedMaskDrawable = cOUIMaskEffectDrawable;
        cOUIMaskEffectDrawable.mEnableFocusedState = false;
        cOUIMaskEffectDrawable.setIsRoundStyle(false);
        if (COUIMaterialStateManager.INSTANCE.checkThemeEnable(context)) {
            color = context.getColor(COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context) ? com.android.systemui.R.color.coui_color_hover_dark : com.android.systemui.R.color.coui_color_hover_light);
        } else {
            color = context.getColor(com.android.systemui.R.color.coui_color_hover);
        }
        this.mSharedMaskDrawable.setPressEndMaskColor(color);
        this.mSharedMaskDrawable.setCallback(this);
        setDefaultFocusHighlightEnabled(false);
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        viewTreeObserver.addOnGlobalLayoutListener(anonymousClass1);
    }

    private float getMaskSpringResponse() {
        RecyclerView.Adapter adapter = getAdapter();
        if (!(adapter instanceof MixedPopupListAdapter)) {
            return 0.15f;
        }
        MixedPopupListAdapter mixedPopupListAdapter = (MixedPopupListAdapter) adapter;
        int itemCount = mixedPopupListAdapter.getItemCount();
        for (int i = 0; i < itemCount; i++) {
            if (mixedPopupListAdapter.getItemViewType(i) == 0) {
                return 0.2f;
            }
        }
        return 0.15f;
    }

    private float getTargetSharedMaskSmoothWeight() {
        if (isSingleLineVerticalItem(this.mSharedMaskTargetView)) {
            return 1.0f;
        }
        return this.mMaskSmoothWeightNormal;
    }

    public static boolean isSingleLineVerticalItem(View view) {
        TextView textView;
        if (view == null || (textView = (TextView) view.findViewById(com.android.systemui.R.id.popup_list_window_item_title)) == null || textView.getLineCount() != 1) {
            return false;
        }
        TextView textView2 = (TextView) view.findViewById(com.android.systemui.R.id.popup_list_window_item_description);
        return textView2 == null || textView2.getVisibility() != 0 || TextUtils.isEmpty(textView2.getText());
    }

    public final void attachSharedMaskToView(int i, View view) throws ClassNotFoundException {
        boolean z = this.mSharedMaskIsExiting;
        this.mSharedMaskIsExiting = false;
        int i2 = this.mSharedMaskTargetPosition;
        this.mSharedMaskTargetView = view;
        this.mSharedMaskTargetPosition = i;
        if (computeSharedMaskEndForItem(view, i, this.mSharedMaskAnimEnd, this.mMaskCornerRadiusScratch)) {
            float f = this.mMaskCornerRadiusScratch[0];
            if (z) {
                this.mSharedMaskBounds.setEmpty();
            }
            boolean z2 = i == i2;
            boolean zEquals = this.mSharedMaskBounds.equals(this.mSharedMaskAnimEnd);
            if (this.mSharedMaskBounds.isEmpty()) {
                syncMaskRect(f, this.mSharedMaskAnimEnd);
                maskPressed();
                this.mSharedMaskDrawable.setTouchEntered();
                return;
            }
            if (z2 && zEquals) {
                maskPressed();
                this.mSharedMaskDrawable.setTouchEntered();
                return;
            }
            Rect rect = this.mSharedMaskBounds;
            Rect rect2 = this.mSharedMaskAnimEnd;
            if (rect == null || rect2 == null) {
                if (COUI_DEBUG) {
                    Log.w("COUITouchRecyclerView", "startSharedMaskAnim: start or end is null");
                    return;
                }
                return;
            }
            if (rect.equals(rect2)) {
                syncMaskRect(f, rect2);
                return;
            }
            this.mSharedMaskAnimStart.set(rect);
            this.mSharedMaskAnimEnd.set(rect2);
            this.mSharedMaskStartCornerRadius = this.mSharedMaskCurrentCornerRadius;
            this.mSharedMaskStartWeight = this.mSharedMaskCurrentWeight;
            this.mSharedMaskEndCornerRadius = f;
            this.mSharedMaskEndWeight = getTargetSharedMaskSmoothWeight();
            maskPressed();
            if (!this.mSharedMaskIsExiting) {
                this.mSharedMaskDrawable.setTouchEntered();
            }
            if (this.mSharedMaskSpringAnim == null) {
                COUISpringForce cOUISpringForce = new COUISpringForce();
                this.mSharedMaskSpringForce = cOUISpringForce;
                cOUISpringForce.setBounce(0.0f);
                this.mSharedMaskSpringForce.setResponse(getMaskSpringResponse());
                COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder(0.0f));
                this.mSharedMaskSpringAnim = cOUISpringAnimation;
                cOUISpringAnimation.setSpring(this.mSharedMaskSpringForce);
                COUISpringAnimation cOUISpringAnimation2 = this.mSharedMaskSpringAnim;
                COUITouchRecyclerView$$ExternalSyntheticLambda0 cOUITouchRecyclerView$$ExternalSyntheticLambda0 = new COUITouchRecyclerView$$ExternalSyntheticLambda0();
                cOUITouchRecyclerView$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                cOUISpringAnimation2.addUpdateListener(cOUITouchRecyclerView$$ExternalSyntheticLambda0);
                COUISpringAnimation cOUISpringAnimation3 = this.mSharedMaskSpringAnim;
                COUITouchRecyclerView$$ExternalSyntheticLambda1 cOUITouchRecyclerView$$ExternalSyntheticLambda1 = new COUITouchRecyclerView$$ExternalSyntheticLambda1();
                cOUITouchRecyclerView$$ExternalSyntheticLambda1.f$0 = this;
                VarHandle.storeStoreFence();
                cOUISpringAnimation3.addEndListener(cOUITouchRecyclerView$$ExternalSyntheticLambda1);
            }
            if (this.mSharedMaskSpringForce != null) {
                this.mSharedMaskSpringForce.setResponse(getMaskSpringResponse());
            }
            float f2 = (rect.left + rect.right) / 2.0f;
            float f3 = (rect.top + rect.bottom) / 2.0f;
            float f4 = (rect2.left + rect2.right) / 2.0f;
            float fSqrt = (float) Math.sqrt(Math.pow(((rect2.top + rect2.bottom) / 2.0f) - f3, 2.0d) + Math.pow(f4 - f2, 2.0d));
            if (COUI_DEBUG) {
                Log.d("COUITouchRecyclerView", "startSharedMaskAnim: start=" + rect + ", end=" + rect2 + ", distance=" + fSqrt + ", startCornerRadius=" + this.mSharedMaskStartCornerRadius + ", targetCornerRadius=" + f);
            }
            if (fSqrt <= 0.0f) {
                syncMaskRect(f, rect2);
            } else {
                this.mSharedMaskSpringAnim.setStartValue(0.0f);
                this.mSharedMaskSpringAnim.animateToFinalPosition(fSqrt);
            }
        }
    }

    public final void cancelLastItemSelect(MotionEvent motionEvent) {
        int childAdapterPosition;
        View view;
        View view2 = this.mDownView;
        if (view2 != null && (childAdapterPosition = getChildAdapterPosition(view2)) != -1 && (view = this.mDownView) != null && view.isEnabled() && isSelectableMenuItem(childAdapterPosition, view)) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.setAction(3);
            this.mDownView.dispatchTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
        }
        this.mDownView = null;
    }

    public final void clearSharedMask(boolean z) {
        COUIMaskEffectDrawable cOUIMaskEffectDrawable = this.mSharedMaskDrawable;
        if (cOUIMaskEffectDrawable == null) {
            return;
        }
        boolean zIsStateLocked = cOUIMaskEffectDrawable.mDrawableStateManager.isStateLocked(1);
        boolean zIsStateLocked2 = this.mSharedMaskDrawable.mDrawableStateManager.isStateLocked(R.attr.state_hovered);
        if (zIsStateLocked || zIsStateLocked2) {
            if (COUI_DEBUG) {
                Log.d("COUITouchRecyclerView", IconProvider$$ExternalSyntheticOutline0.m("clearSharedMask: State is locked (touchEntered=", ", hovered=", "), skip clearing", zIsStateLocked, zIsStateLocked2));
                return;
            }
            return;
        }
        unregisterSharedMaskBoundsPreDrawListener();
        this.mPendingPrepareAdapterPosition = -1;
        this.mSharedMaskBoundsReadyAction = null;
        this.mClearMaskOnDown = false;
        COUISpringAnimation cOUISpringAnimation = this.mSharedMaskSpringAnim;
        if (cOUISpringAnimation != null && cOUISpringAnimation.mRunning && !this.mSharedMaskIsExiting && !z) {
            cOUISpringAnimation.cancel();
            if (!this.mSharedMaskBounds.isEmpty()) {
                this.mSharedMaskDrawable.setBounds(this.mSharedMaskBounds);
            }
        }
        if (z) {
            this.mSharedMaskIsExiting = true;
            this.mSharedMaskDrawable.setTouchExited();
            this.mSharedMaskTargetView = null;
            this.mSharedMaskTargetPosition = -1;
        } else {
            this.mSharedMaskIsExiting = false;
            this.mSharedMaskDrawable.setState(new int[0]);
            this.mSharedMaskDrawable.setTouchExited();
            this.mSharedMaskTargetView = null;
            this.mSharedMaskTargetPosition = -1;
            this.mSharedMaskBounds.setEmpty();
        }
        invalidate();
    }

    public final boolean computeSharedMaskEndForItem(View view, int i, Rect rect, float[] fArr) {
        int i2;
        float fHeight;
        PopupListItem item;
        this.mSharedMaskAnimStart.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        if (this.mSharedMaskAnimStart.isEmpty()) {
            return false;
        }
        RecyclerView.Adapter adapter = getAdapter();
        boolean z = adapter instanceof MixedPopupListAdapter;
        boolean z2 = z && ((MixedPopupListAdapter) adapter).getItemViewType(i) == 0;
        boolean z3 = z2 && z && (item = ((MixedPopupListAdapter) adapter).getItem(i)) != null && TextUtils.isEmpty(item.getTitle());
        Rect rect2 = this.mSharedMaskAnimStart;
        if (!z2) {
            int i3 = rect2.left;
            int i4 = this.mMaskHorizontalMargin;
            rect.set(new Rect(i3 + i4, rect2.top, rect2.right - i4, rect2.bottom));
        } else if (z3) {
            int iMin = Math.min(rect2.bottom, rect2.top + this.mHorizontalIconOnlyMaskHeight);
            Rect rect3 = this.mSharedMaskAnimStart;
            rect.set(rect3.left, rect3.top, rect3.right, iMin);
        } else {
            rect.set(rect2);
        }
        if (z2) {
            i2 = z3 ? this.mMaskCornerRadiusHorizontalIconOnly : this.mMaskCornerRadiusHorizontalWithText;
        } else {
            if (isSingleLineVerticalItem(view)) {
                fHeight = rect.height() / 2.0f;
                fArr[0] = fHeight;
                return true;
            }
            i2 = this.mMaskCornerRadius;
        }
        fHeight = i2;
        fArr[0] = fHeight;
        return true;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.mSharedMaskDrawable != null) {
            if (!this.mSharedMaskBounds.isEmpty() || this.mSharedMaskIsExiting) {
                this.mSharedMaskDrawable.setBounds(this.mSharedMaskBounds);
                this.mSharedMaskDrawable.draw(canvas);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x010e  */
    @Override // androidx.recyclerview.widget.COUIRecyclerView, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r14) throws java.lang.ClassNotFoundException {
        /*
            Method dump skipped, instructions count: 596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.poplist.COUITouchRecyclerView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public COUIMaskEffectDrawable getSharedMaskDrawable() {
        return this.mSharedMaskDrawable;
    }

    public float getSharedMaskPressProgress() {
        COUIMaskEffectDrawable cOUIMaskEffectDrawable = this.mSharedMaskDrawable;
        if (cOUIMaskEffectDrawable == null) {
            return 0.0f;
        }
        return cOUIMaskEffectDrawable.getPressProgressFraction();
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        super.invalidateDrawable(drawable);
        if (drawable != this.mSharedMaskDrawable || this.mSharedMaskBounds.isEmpty()) {
            return;
        }
        invalidate(this.mSharedMaskBounds);
    }

    public final boolean isSelectableMenuItem(int i, View view) {
        PopupListItem item;
        if (view == null) {
            return false;
        }
        RecyclerView.Adapter adapter = getAdapter();
        if (!(adapter instanceof MixedPopupListAdapter)) {
            return true;
        }
        MixedPopupListAdapter mixedPopupListAdapter = (MixedPopupListAdapter) adapter;
        int itemViewType = mixedPopupListAdapter.getItemViewType(i);
        return (itemViewType == 4 || itemViewType == 3 || ((item = mixedPopupListAdapter.getItem(i)) != null && item.getItemType() == 3)) ? false : true;
    }

    public final void maskPressed() {
        this.mSharedMaskDrawable.setState(MASK_PRESSED);
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        COUIScrollBar cOUIScrollDelegate = getCOUIScrollDelegate();
        COUIScrollBar.Builder builder = new COUIScrollBar.Builder(this);
        int i = this.mScrollbarVerticalPadding;
        builder.scroller_margin_top = i;
        builder.scroller_margin_bottom = i;
        setNewCOUIScrollDelegate(builder.build());
        if (cOUIScrollDelegate != null) {
            cOUIScrollDelegate.mView = null;
        }
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        unregisterSharedMaskBoundsPreDrawListener();
        this.mPendingPrepareAdapterPosition = -1;
        this.mSharedMaskBoundsReadyAction = null;
        this.mClearMaskOnDown = false;
        COUISpringAnimation cOUISpringAnimation = this.mSharedMaskSpringAnim;
        if (cOUISpringAnimation == null || !cOUISpringAnimation.mRunning) {
            return;
        }
        cOUISpringAnimation.cancel();
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0 || (getScrollY() == 0 && getScrollX() == 0)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    public void setIsNeedVibrate(boolean z) {
        this.mIsNeedVibrate = z;
    }

    public final boolean shouldAttachSharedMask(int i) {
        PopupListItem item;
        RecyclerView.Adapter adapter = getAdapter();
        if (!(adapter instanceof MixedPopupListAdapter)) {
            return true;
        }
        MixedPopupListAdapter mixedPopupListAdapter = (MixedPopupListAdapter) adapter;
        return mixedPopupListAdapter.getItemViewType(i) != 5 || (item = mixedPopupListAdapter.getItem(i)) == null || item.mSharedPressedStateEnabled;
    }

    public final void syncMaskRect(float f, Rect rect) throws ClassNotFoundException {
        this.mSharedMaskBounds.set(rect);
        this.mSharedMaskCurrentCornerRadius = f;
        this.mSharedMaskCurrentWeight = getTargetSharedMaskSmoothWeight();
        updateSharedMaskPath();
        this.mSharedMaskDrawable.setBounds(this.mSharedMaskBounds);
    }

    public final void unregisterSharedMaskBoundsPreDrawListener() {
        if (this.mSharedMaskBoundsPreDrawListener != null) {
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.mSharedMaskBoundsPreDrawListener);
            }
            this.mSharedMaskBoundsPreDrawListener = null;
        }
    }

    public final void updateSharedMaskPath() throws ClassNotFoundException {
        if (this.mSharedMaskBounds.isEmpty()) {
            this.mSharedMaskPath.reset();
            this.mSharedMaskDrawable.setMaskPath(null);
            return;
        }
        this.mSharedMaskRectF.set(this.mSharedMaskBounds);
        RectF rectF = this.mSharedMaskRectF;
        float f = this.mSharedMaskCurrentCornerRadius;
        float f2 = this.mSharedMaskCurrentWeight;
        this.mSharedMaskPath.reset();
        if (!rectF.isEmpty()) {
            if (RoundCornerUtil.isPathSupportSingleCorner() && RoundCornerUtil.isSmoothRoundRectOn() && UIUtil.confirmLevelAnim(AnimLevel.MID_END)) {
                int smoothStyleType = RoundCornerUtil.getSmoothStyleType();
                if (smoothStyleType == 1) {
                    if (this.mSharedMaskOplusPathAdapter == null) {
                        this.mSharedMaskOplusPathAdapter = new OplusPathAdapter(this.mSharedMaskPath, 1);
                    }
                    int oSVersionCode = COUIVersionUtil.getOSVersionCode();
                    OplusPathAdapter oplusPathAdapter = this.mSharedMaskOplusPathAdapter;
                    if (oSVersionCode > 37) {
                        oplusPathAdapter.addSmoothRoundRect(rectF, f, f, f2, Path.Direction.CCW);
                    } else {
                        oplusPathAdapter.addSmoothRoundRect(rectF, f, f, Path.Direction.CCW);
                    }
                } else {
                    Path path = this.mSharedMaskPath;
                    if (smoothStyleType == 0) {
                        COUIShapePath.getRoundRectPath(path, rectF, f);
                    } else {
                        path.addRoundRect(rectF, f, f, Path.Direction.CCW);
                    }
                }
            } else {
                this.mSharedMaskPath.addRoundRect(rectF, f, f, Path.Direction.CCW);
            }
        }
        this.mSharedMaskDrawable.setMaskPath(this.mSharedMaskPath);
    }

    public COUITouchRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUITouchRecyclerView(Context context) {
        this(context, null);
    }
}
