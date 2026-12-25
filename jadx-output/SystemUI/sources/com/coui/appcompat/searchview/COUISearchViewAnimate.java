package com.coui.appcompat.searchview;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.view.CollapsibleActionView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.roundRect.COUIShapePath;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.coui.appcompat.textviewcompatutil.COUITextViewCompatUtil;
import com.google.android.material.resources.MaterialResources;
import com.heytap.accessory.constant.AFConstants;
import com.support.toolbar.R$styleable;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUISearchViewAnimate extends LinearLayout implements CollapsibleActionView {
    public volatile AnimatorHelper mAnimatorHelper;
    public final int mBackgroundEndGap;
    public final int mBackgroundStartGap;
    public final ValueAnimator mButtonAlphaEnterAnimator;
    public final ValueAnimator mButtonAlphaExitAnimator;
    public final ImageView mButtonDivider;
    public final RectF mButtonHitRect;
    public final int[] mButtonLocation;
    public final int mCancelButtonLargeStartMargin;
    public final int mCancelButtonSmallStartMargin;
    public final ImageView mCloseBtn;
    public final int mCollapsedMinHeight;
    public float mCollapsingHeightPercent;
    public int mCurrentBackgroundColor;
    public boolean mDivideBackground;
    public final ArgbEvaluator mEvaluator;
    public int mExtraY;
    public final SearchFunctionalButton mFunctionalButton;
    public int mGravity;
    public final int mHorizontalDividerColor;
    public final int mInitSearchViewAnimateHeight;
    public final int mInitSearchViewWrapperHeight;
    public boolean mInputMethodAnimationEnabled;
    public final int[] mLocation;
    public final ImageView mMainIcon;
    public final Rect mMainIconRect;
    public MenuItem mMenuItem;
    public boolean mNeedUpdateNormalRectPath;
    public boolean mNeedUpdatePressFeedbackRectPath;
    public int mNormalBackgroundColor;
    public final Path mNormalBackgroundPath;
    public final RectF mNormalBackgroundRect;
    public final Paint mNormalPaint;
    public ObjectAnimator mPressFeedbackAnimator;
    public final Path mPressFeedbackBackgroundPath;
    public final RectF mPressFeedbackBackgroundRect;
    public final Paint mPressFeedbackPaint;
    public boolean mPressed;
    public int mPressedBackgroundColor;
    public final Rect mRect;
    public final ImageView mSearchIcon;
    public final COUISearchView mSearchView;
    public final ValueAnimator mSearchViewOffsetEnterAnimator;
    public final ValueAnimator mSearchViewOffsetExitAnimator;
    public final ValueAnimator mSearchViewScaleEnterAnimator;
    public final ValueAnimator mSearchViewScaleExitAnimator;
    public int mSearchViewShrinkWidth;
    public final AnimatorSet mSearchViewSmoothEnterAnimatorSet;
    public final AnimatorSet mSearchViewSmoothExitAnimatorSet;
    public int mSearchViewType;
    public final ConstraintLayout mSearchViewWrapper;
    public int mStartY;
    public final AtomicInteger mState;
    public final ImageView mSubIcon;
    public final Rect mSubIconRect;
    public int mTopOffset;
    public final Rect mWrapperBounds;
    public static final String[] TYPE_NAME = {"TYPE_INSTANT_SEARCH", "TYPE_NON_INSTANT_SEARCH"};
    public static final COUIMoveEaseInterpolator DEFAULT_SEARCH_VIEW_OFFSET_CHANGE_INTERPOLATOR = new COUIMoveEaseInterpolator();
    public static final COUIMoveEaseInterpolator DEFAULT_SEARCH_VIEW_SCALE_CHANGE_INTERPOLATOR = new COUIMoveEaseInterpolator();
    public static final COUIMoveEaseInterpolator DEFAULT_BUTTON_ALPHA_CHANGE_INTERPOLATOR = new COUIMoveEaseInterpolator();
    public static final COUIEaseInterpolator DEFAULT_PRESS_FEEDBACK_INTERPOLATOR = new COUIEaseInterpolator();
    public static final ArgbEvaluator DEFAULT_PRESS_FEEDBACK_EVALUATOR = new ArgbEvaluator();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.searchview.COUISearchViewAnimate$11, reason: invalid class name */
    public final class AnonymousClass11 implements Animator.AnimatorListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ COUISearchViewAnimate this$0;

        public /* synthetic */ AnonymousClass11(int i) {
            this.$r8$classId = i;
        }

        private final void onAnimationCancel$com$coui$appcompat$searchview$COUISearchViewAnimate$11(Animator animator) {
        }

        private final void onAnimationCancel$com$coui$appcompat$searchview$COUISearchViewAnimate$14(Animator animator) {
        }

        private final void onAnimationEnd$com$coui$appcompat$searchview$COUISearchViewAnimate$11(Animator animator) {
        }

        private final void onAnimationRepeat$com$coui$appcompat$searchview$COUISearchViewAnimate$11(Animator animator) {
        }

        private final void onAnimationRepeat$com$coui$appcompat$searchview$COUISearchViewAnimate$12(Animator animator) {
        }

        private final void onAnimationRepeat$com$coui$appcompat$searchview$COUISearchViewAnimate$14(Animator animator) {
        }

        private final void onAnimationRepeat$com$coui$appcompat$searchview$COUISearchViewAnimate$15(Animator animator) {
        }

        private final void onAnimationRepeat$com$coui$appcompat$searchview$COUISearchViewAnimate$19(Animator animator) {
        }

        private final void onAnimationStart$com$coui$appcompat$searchview$COUISearchViewAnimate$12(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    break;
                case 1:
                    COUISearchViewAnimate cOUISearchViewAnimate = this.this$0;
                    String[] strArr = COUISearchViewAnimate.TYPE_NAME;
                    cOUISearchViewAnimate.updateBackgroundRect();
                    break;
                case 2:
                    break;
                case 3:
                    COUISearchViewAnimate cOUISearchViewAnimate2 = this.this$0;
                    String[] strArr2 = COUISearchViewAnimate.TYPE_NAME;
                    cOUISearchViewAnimate2.updateBackgroundRect();
                    break;
                default:
                    COUISearchViewAnimate cOUISearchViewAnimate3 = this.this$0;
                    String[] strArr3 = COUISearchViewAnimate.TYPE_NAME;
                    cOUISearchViewAnimate3.updateBackgroundRect();
                    break;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    break;
                case 1:
                    COUISearchViewAnimate cOUISearchViewAnimate = this.this$0;
                    String[] strArr = COUISearchViewAnimate.TYPE_NAME;
                    cOUISearchViewAnimate.updateBackgroundRect();
                    break;
                case 2:
                    COUISearchViewAnimate cOUISearchViewAnimate2 = this.this$0;
                    if (cOUISearchViewAnimate2.mSearchViewType == 1) {
                        cOUISearchViewAnimate2.mDivideBackground = true;
                        break;
                    }
                    break;
                case 3:
                    COUISearchViewAnimate cOUISearchViewAnimate3 = this.this$0;
                    cOUISearchViewAnimate3.mTopOffset = 0;
                    if (cOUISearchViewAnimate3.mSearchViewType == 1) {
                        cOUISearchViewAnimate3.mDivideBackground = true;
                    }
                    cOUISearchViewAnimate3.updateBackgroundRect();
                    this.this$0.setSearchAutoCompleteFocus();
                    this.this$0.getAnimatorHelper().mAnimatingAtomic.set(false);
                    break;
                default:
                    COUISearchViewAnimate cOUISearchViewAnimate4 = this.this$0;
                    cOUISearchViewAnimate4.mTopOffset = 0;
                    int i = cOUISearchViewAnimate4.mSearchViewType;
                    if (i == 1) {
                        cOUISearchViewAnimate4.mDivideBackground = false;
                        cOUISearchViewAnimate4.mButtonDivider.setVisibility(8);
                        this.this$0.mFunctionalButton.setVisibility(8);
                    } else if (i == 0) {
                        cOUISearchViewAnimate4.mFunctionalButton.setVisibility(4);
                    }
                    this.this$0.updateBackgroundRect();
                    this.this$0.setSearchAutoCompleteUnFocus();
                    this.this$0.getAnimatorHelper().mAnimatingAtomic.set(false);
                    this.this$0.mSearchView.setQuery();
                    break;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
            int i = this.$r8$classId;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    COUISearchViewAnimate cOUISearchViewAnimate = this.this$0;
                    cOUISearchViewAnimate.mTopOffset = 0;
                    cOUISearchViewAnimate.mStartY = cOUISearchViewAnimate.getTop();
                    break;
                case 1:
                    break;
                case 2:
                    COUISearchViewAnimate cOUISearchViewAnimate2 = this.this$0;
                    if (cOUISearchViewAnimate2.mSearchViewType == 1) {
                        cOUISearchViewAnimate2.mButtonDivider.setVisibility(0);
                    }
                    this.this$0.mFunctionalButton.setVisibility(0);
                    break;
                case 3:
                    COUISearchViewAnimate cOUISearchViewAnimate3 = this.this$0;
                    cOUISearchViewAnimate3.mTopOffset = 0;
                    if (cOUISearchViewAnimate3.mSearchViewType == 1) {
                        cOUISearchViewAnimate3.mButtonDivider.setVisibility(0);
                    }
                    this.this$0.mFunctionalButton.setVisibility(0);
                    this.this$0.mState.set(1);
                    this.this$0.setSearchAutoCompleteUnFocus();
                    this.this$0.openSoftInput(true);
                    COUISearchViewAnimate cOUISearchViewAnimate4 = this.this$0;
                    cOUISearchViewAnimate4.mStartY = cOUISearchViewAnimate4.getTop();
                    break;
                default:
                    COUISearchViewAnimate cOUISearchViewAnimate5 = this.this$0;
                    cOUISearchViewAnimate5.mTopOffset = 0;
                    cOUISearchViewAnimate5.mSearchView.getSearchAutoComplete().setText((CharSequence) null);
                    this.this$0.mSearchView.getSearchAutoComplete().clearFocus();
                    this.this$0.openSoftInput(false);
                    this.this$0.mState.set(0);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.searchview.COUISearchViewAnimate$13, reason: invalid class name */
    public final class AnonymousClass13 implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ COUISearchViewAnimate this$0;

        public /* synthetic */ AnonymousClass13(int i) {
            this.$r8$classId = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            switch (this.$r8$classId) {
                case 0:
                    float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    COUISearchViewAnimate cOUISearchViewAnimate = this.this$0;
                    int i = cOUISearchViewAnimate.mSearchViewType;
                    if (i != 0) {
                        if (i == 1) {
                            cOUISearchViewAnimate.mButtonDivider.setAlpha(fFloatValue);
                            this.this$0.mFunctionalButton.setAlpha(fFloatValue);
                            break;
                        }
                    } else {
                        cOUISearchViewAnimate.mFunctionalButton.setAlpha(fFloatValue);
                        break;
                    }
                    break;
                case 1:
                    float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    COUISearchViewAnimate cOUISearchViewAnimate2 = this.this$0;
                    if (cOUISearchViewAnimate2.mSearchViewType == 0) {
                        int i2 = (int) (fFloatValue2 * (cOUISearchViewAnimate2.mStartY - cOUISearchViewAnimate2.mExtraY));
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cOUISearchViewAnimate2.getLayoutParams();
                        int i3 = marginLayoutParams.topMargin;
                        COUISearchViewAnimate cOUISearchViewAnimate3 = this.this$0;
                        marginLayoutParams.topMargin = (i2 - cOUISearchViewAnimate3.mTopOffset) + i3;
                        cOUISearchViewAnimate3.requestLayout();
                        this.this$0.mTopOffset = i2;
                        break;
                    }
                    break;
                case 2:
                    float fFloatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    COUISearchViewAnimate cOUISearchViewAnimate4 = this.this$0;
                    if (cOUISearchViewAnimate4.mSearchViewType == 0) {
                        cOUISearchViewAnimate4.mSearchViewShrinkWidth = (int) ((1.0f - fFloatValue3) * (cOUISearchViewAnimate4.getOriginWidth() - this.this$0.getShrinkWidth()));
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.this$0.mSearchView.getLayoutParams();
                        marginLayoutParams2.setMarginEnd(this.this$0.mSearchViewShrinkWidth);
                        this.this$0.mSearchView.setLayoutParams(marginLayoutParams2);
                        break;
                    }
                    break;
                default:
                    float fFloatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    COUISearchViewAnimate cOUISearchViewAnimate5 = this.this$0;
                    int i4 = cOUISearchViewAnimate5.mSearchViewType;
                    if (i4 != 0) {
                        if (i4 == 1) {
                            float f = 1.0f - fFloatValue4;
                            cOUISearchViewAnimate5.mButtonDivider.setAlpha(f);
                            this.this$0.mFunctionalButton.setAlpha(f);
                            break;
                        }
                    } else {
                        cOUISearchViewAnimate5.mFunctionalButton.setAlpha(1.0f - fFloatValue4);
                        break;
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.searchview.COUISearchViewAnimate$2, reason: invalid class name */
    public final class AnonymousClass2 implements TextWatcher {
        public /* synthetic */ COUISearchViewAnimate this$0;

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            boolean zContentEquals = "".contentEquals(editable);
            ImageView imageView = this.this$0.mMainIcon;
            if (zContentEquals) {
                imageView.setVisibility(0);
                this.this$0.mSubIcon.setVisibility(0);
            } else {
                imageView.setVisibility(8);
                this.this$0.mSubIcon.setVisibility(8);
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.searchview.COUISearchViewAnimate$3, reason: invalid class name */
    public final class AnonymousClass3 implements Runnable {
        public /* synthetic */ COUISearchViewAnimate this$0;

        @Override // java.lang.Runnable
        public final void run() {
            COUISearchViewAnimate cOUISearchViewAnimate = this.this$0;
            cOUISearchViewAnimate.mFunctionalButton.getHitRect(cOUISearchViewAnimate.mWrapperBounds);
            COUISearchViewAnimate cOUISearchViewAnimate2 = this.this$0;
            Rect rect = cOUISearchViewAnimate2.mWrapperBounds;
            rect.right = cOUISearchViewAnimate2.getPaddingStart() + rect.right;
            COUISearchViewAnimate cOUISearchViewAnimate3 = this.this$0;
            Rect rect2 = cOUISearchViewAnimate3.mWrapperBounds;
            rect2.left = cOUISearchViewAnimate3.getPaddingStart() + rect2.left;
            COUISearchViewAnimate cOUISearchViewAnimate4 = this.this$0;
            Rect rect3 = cOUISearchViewAnimate4.mWrapperBounds;
            rect3.top = cOUISearchViewAnimate4.mSearchViewWrapper.getTop() + rect3.top;
            COUISearchViewAnimate cOUISearchViewAnimate5 = this.this$0;
            Rect rect4 = cOUISearchViewAnimate5.mWrapperBounds;
            rect4.bottom = cOUISearchViewAnimate5.mSearchViewWrapper.getTop() + rect4.bottom;
            float fMax = Float.max(0.0f, this.this$0.mSearchViewWrapper.getMeasuredHeight() - this.this$0.mWrapperBounds.height());
            Rect rect5 = this.this$0.mWrapperBounds;
            float f = fMax / 2.0f;
            rect5.top = (int) (rect5.top - f);
            rect5.bottom = (int) (rect5.bottom + f);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AnimatorHelper {
        public volatile AtomicBoolean mAnimatingAtomic;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class COUISavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<COUISavedState> CREATOR = new AnonymousClass1();
        public float mCollapsingHeightPercent;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.coui.appcompat.searchview.COUISearchViewAnimate$COUISavedState$1, reason: invalid class name */
        public final class AnonymousClass1 implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                COUISavedState cOUISavedState = new COUISavedState(parcel);
                cOUISavedState.mCollapsingHeightPercent = parcel.readFloat();
                return cOUISavedState;
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new COUISavedState[i];
            }
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeFloat(this.mCollapsingHeightPercent);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnAnimationListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnDispatchKeyEventPreImeListener {
    }

    public static /* synthetic */ void $r8$lambda$Tgk4gpCZsHWap8v0Tg1oCQ89pR4(COUISearchViewAnimate cOUISearchViewAnimate, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (cOUISearchViewAnimate.mSearchViewType == 0) {
            cOUISearchViewAnimate.mSearchViewShrinkWidth = (int) (fFloatValue * (cOUISearchViewAnimate.getOriginWidth() - cOUISearchViewAnimate.getShrinkWidth()));
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cOUISearchViewAnimate.mSearchView.getLayoutParams();
            marginLayoutParams.setMarginEnd(cOUISearchViewAnimate.mSearchViewShrinkWidth);
            cOUISearchViewAnimate.mSearchView.setLayoutParams(marginLayoutParams);
        }
    }

    public COUISearchViewAnimate(Context context, AttributeSet attributeSet, int i, int i2) {
        Drawable drawable;
        super(context, attributeSet, i, i2);
        this.mPressFeedbackBackgroundPath = new Path();
        this.mNormalBackgroundPath = new Path();
        int i3 = 1;
        this.mPressFeedbackPaint = new Paint(1);
        this.mNormalPaint = new Paint(1);
        int i4 = 2;
        this.mButtonLocation = new int[2];
        this.mLocation = new int[2];
        this.mEvaluator = new ArgbEvaluator();
        this.mButtonHitRect = new RectF();
        Rect rect = new Rect();
        this.mWrapperBounds = rect;
        int i5 = 0;
        this.mState = new AtomicInteger(0);
        this.mInputMethodAnimationEnabled = true;
        this.mTopOffset = 0;
        this.mExtraY = 0;
        this.mSearchViewType = 1;
        this.mCollapsingHeightPercent = 1.0f;
        this.mDivideBackground = false;
        this.mNeedUpdatePressFeedbackRectPath = true;
        this.mNeedUpdateNormalRectPath = true;
        this.mPressed = false;
        this.mGravity = 16;
        setForceDarkAllowed(false);
        LinearLayout.inflate(context, R.layout.coui_search_view_animate_layout, this);
        this.mSearchIcon = (ImageView) findViewById(R.id.animated_search_icon);
        this.mSearchView = (COUISearchView) findViewById(R.id.animated_search_view);
        this.mFunctionalButton = (SearchFunctionalButton) findViewById(R.id.animated_cancel_button);
        this.mButtonDivider = (ImageView) findViewById(R.id.button_divider);
        this.mSearchViewWrapper = (ConstraintLayout) findViewById(R.id.coui_search_view_wrapper);
        if (attributeSet != null) {
            attributeSet.getStyleAttribute();
        }
        this.mBackgroundEndGap = context.getResources().getDimensionPixelOffset(R.dimen.coui_search_view_background_end_gap);
        this.mBackgroundStartGap = context.getResources().getDimensionPixelOffset(R.dimen.coui_search_view_background_start_gap);
        this.mCancelButtonSmallStartMargin = context.getResources().getDimensionPixelOffset(R.dimen.coui_search_view_cancel_margin_small);
        this.mCancelButtonLargeStartMargin = context.getResources().getDimensionPixelOffset(R.dimen.coui_search_view_cancel_margin_large);
        this.mCollapsedMinHeight = context.getResources().getDimensionPixelSize(R.dimen.coui_search_view_collapsed_min_height);
        this.mInitSearchViewWrapperHeight = context.getResources().getDimensionPixelOffset(R.dimen.coui_search_view_wrapper_height);
        this.mInitSearchViewAnimateHeight = context.getResources().getDimensionPixelOffset(R.dimen.coui_search_view_animate_height);
        if (this.mPressFeedbackBackgroundRect == null) {
            this.mPressFeedbackBackgroundRect = new RectF();
        }
        if (this.mNormalBackgroundRect == null) {
            this.mNormalBackgroundRect = new RectF();
        }
        if (this.mRect == null) {
            this.mRect = new Rect();
        }
        if (this.mMainIconRect == null) {
            this.mMainIconRect = new Rect();
        }
        if (this.mSubIconRect == null) {
            this.mSubIconRect = new Rect();
        }
        this.mNormalBackgroundColor = context.getResources().getColor(R.color.coui_search_view_selector_color_normal);
        this.mPressedBackgroundColor = context.getResources().getColor(R.color.coui_search_view_selector_color_pressed);
        this.mCurrentBackgroundColor = this.mNormalBackgroundColor;
        this.mHorizontalDividerColor = context.getResources().getColor(R.color.coui_color_divider);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISearchViewAnimate, i, i2);
        float f = context.getResources().getConfiguration().fontScale;
        this.mSearchView.getSearchAutoComplete().setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(11, getResources().getDimensionPixelSize(R.dimen.coui_search_view_input_text_size)));
        SearchView.SearchAutoComplete searchAutoComplete = this.mSearchView.getSearchAutoComplete();
        searchAutoComplete.setPaddingRelative(0, 0, getResources().getDimensionPixelSize(R.dimen.coui_search_view_auto_complete_padding_end), 0);
        searchAutoComplete.setTextColor(typedArrayObtainStyledAttributes.getColor(10, 0));
        int i6 = 3;
        this.mSearchIcon.setImageDrawable(MaterialResources.getDrawable(context, typedArrayObtainStyledAttributes, 3));
        this.mSearchView.getSearchAutoComplete().setHintTextColor(typedArrayObtainStyledAttributes.getColorStateList(13));
        int i7 = 4;
        this.mSearchViewType = typedArrayObtainStyledAttributes.getInt(4, 0);
        if (typedArrayObtainStyledAttributes.hasValue(15)) {
            setQueryHint(typedArrayObtainStyledAttributes.getString(15));
        }
        if (typedArrayObtainStyledAttributes.hasValue(8)) {
            this.mFunctionalButton.setTextColor(typedArrayObtainStyledAttributes.getColor(8, 0));
        }
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(7);
        SearchFunctionalButton searchFunctionalButton = this.mFunctionalButton;
        if (zHasValue) {
            searchFunctionalButton.setText(typedArrayObtainStyledAttributes.getString(7));
        } else {
            searchFunctionalButton.setText(R.string.coui_search_view_cancel);
        }
        this.mFunctionalButton.setTextSize(0, COUIChangeTextUtil.getSuitableFontSize(this.mFunctionalButton.getTextSize(), f, 2));
        COUITextViewCompatUtil.setPressRippleDrawable((TextView) this.mFunctionalButton);
        if (typedArrayObtainStyledAttributes.hasValue(1) && (drawable = typedArrayObtainStyledAttributes.getDrawable(1)) != null) {
            this.mButtonDivider.setImageDrawable(drawable);
        }
        this.mSearchView.setBackgroundColor(typedArrayObtainStyledAttributes.getColor(14, 0));
        this.mMainIcon = (ImageView) this.mSearchView.findViewById(R.id.search_main_icon_btn);
        this.mSubIcon = (ImageView) this.mSearchView.findViewById(R.id.search_sub_icon_btn);
        this.mMainIcon.setImageDrawable(MaterialResources.getDrawable(context, typedArrayObtainStyledAttributes, 5));
        this.mSubIcon.setImageDrawable(MaterialResources.getDrawable(context, typedArrayObtainStyledAttributes, 6));
        this.mCloseBtn = (ImageView) this.mSearchView.findViewById(R.id.search_close_btn);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(2, 0);
        ImageView imageView = this.mCloseBtn;
        if (imageView != null) {
            imageView.setImageResource(resourceId);
        }
        int i8 = typedArrayObtainStyledAttributes.getInt(0, 16);
        Log.i("COUISearchViewAnimate", "gravity " + i8);
        setGravity(i8);
        typedArrayObtainStyledAttributes.recycle();
        setClipToPadding(false);
        setClipChildren(false);
        setWillNotDraw(false);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mSearchViewOffsetEnterAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(450L);
        ValueAnimator valueAnimator = this.mSearchViewOffsetEnterAnimator;
        COUIMoveEaseInterpolator cOUIMoveEaseInterpolator = DEFAULT_SEARCH_VIEW_OFFSET_CHANGE_INTERPOLATOR;
        valueAnimator.setInterpolator(cOUIMoveEaseInterpolator);
        ValueAnimator valueAnimator2 = this.mSearchViewOffsetEnterAnimator;
        COUISearchViewAnimate$$ExternalSyntheticLambda0 cOUISearchViewAnimate$$ExternalSyntheticLambda0 = new COUISearchViewAnimate$$ExternalSyntheticLambda0(i5);
        cOUISearchViewAnimate$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator2.addUpdateListener(cOUISearchViewAnimate$$ExternalSyntheticLambda0);
        ValueAnimator valueAnimator3 = this.mSearchViewOffsetEnterAnimator;
        AnonymousClass11 anonymousClass11 = new AnonymousClass11(i5);
        anonymousClass11.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator3.addListener(anonymousClass11);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mSearchViewScaleEnterAnimator = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.setDuration(450L);
        this.mSearchViewScaleEnterAnimator.setInterpolator(DEFAULT_SEARCH_VIEW_SCALE_CHANGE_INTERPOLATOR);
        ValueAnimator valueAnimator4 = this.mSearchViewScaleEnterAnimator;
        COUISearchViewAnimate$$ExternalSyntheticLambda0 cOUISearchViewAnimate$$ExternalSyntheticLambda02 = new COUISearchViewAnimate$$ExternalSyntheticLambda0(i3);
        cOUISearchViewAnimate$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator4.addUpdateListener(cOUISearchViewAnimate$$ExternalSyntheticLambda02);
        ValueAnimator valueAnimator5 = this.mSearchViewScaleEnterAnimator;
        AnonymousClass11 anonymousClass112 = new AnonymousClass11(i3);
        anonymousClass112.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator5.addListener(anonymousClass112);
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mSearchViewOffsetExitAnimator = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.setDuration(450L);
        this.mSearchViewOffsetExitAnimator.setInterpolator(cOUIMoveEaseInterpolator);
        ValueAnimator valueAnimator6 = this.mSearchViewOffsetExitAnimator;
        AnonymousClass13 anonymousClass13 = new AnonymousClass13(i3);
        anonymousClass13.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator6.addUpdateListener(anonymousClass13);
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mSearchViewScaleExitAnimator = valueAnimatorOfFloat4;
        valueAnimatorOfFloat4.setDuration(450L);
        this.mSearchViewScaleExitAnimator.setInterpolator(cOUIMoveEaseInterpolator);
        ValueAnimator valueAnimator7 = this.mSearchViewScaleExitAnimator;
        AnonymousClass13 anonymousClass132 = new AnonymousClass13(i4);
        anonymousClass132.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator7.addUpdateListener(anonymousClass132);
        ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mButtonAlphaEnterAnimator = valueAnimatorOfFloat5;
        valueAnimatorOfFloat5.setDuration(this.mSearchViewType == 0 ? 350L : 100L);
        ValueAnimator valueAnimator8 = this.mButtonAlphaEnterAnimator;
        COUIMoveEaseInterpolator cOUIMoveEaseInterpolator2 = DEFAULT_BUTTON_ALPHA_CHANGE_INTERPOLATOR;
        valueAnimator8.setInterpolator(cOUIMoveEaseInterpolator2);
        this.mButtonAlphaEnterAnimator.setStartDelay(this.mSearchViewType == 0 ? 100L : 0L);
        ValueAnimator valueAnimator9 = this.mButtonAlphaEnterAnimator;
        AnonymousClass13 anonymousClass133 = new AnonymousClass13(i5);
        anonymousClass133.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator9.addUpdateListener(anonymousClass133);
        ValueAnimator valueAnimator10 = this.mButtonAlphaEnterAnimator;
        AnonymousClass11 anonymousClass113 = new AnonymousClass11(i4);
        anonymousClass113.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator10.addListener(anonymousClass113);
        ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mButtonAlphaExitAnimator = valueAnimatorOfFloat6;
        valueAnimatorOfFloat6.setDuration(this.mSearchViewType == 0 ? 350L : 100L);
        this.mButtonAlphaExitAnimator.setInterpolator(cOUIMoveEaseInterpolator2);
        ValueAnimator valueAnimator11 = this.mButtonAlphaExitAnimator;
        AnonymousClass13 anonymousClass134 = new AnonymousClass13(i6);
        anonymousClass134.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator11.addUpdateListener(anonymousClass134);
        AnimatorSet animatorSet = new AnimatorSet();
        this.mSearchViewSmoothEnterAnimatorSet = animatorSet;
        AnonymousClass11 anonymousClass114 = new AnonymousClass11(i6);
        anonymousClass114.this$0 = this;
        VarHandle.storeStoreFence();
        animatorSet.addListener(anonymousClass114);
        this.mSearchViewSmoothEnterAnimatorSet.playTogether(this.mSearchViewOffsetEnterAnimator, this.mSearchViewScaleEnterAnimator, this.mButtonAlphaEnterAnimator);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.mSearchViewSmoothExitAnimatorSet = animatorSet2;
        AnonymousClass11 anonymousClass115 = new AnonymousClass11(i7);
        anonymousClass115.this$0 = this;
        VarHandle.storeStoreFence();
        animatorSet2.addListener(anonymousClass115);
        this.mSearchViewSmoothExitAnimatorSet.playTogether(this.mSearchViewOffsetExitAnimator, this.mSearchViewScaleExitAnimator, this.mButtonAlphaExitAnimator);
        setLayoutDirection(3);
        setSearchAnimateType(this.mSearchViewType);
        setTouchDelegate(new TouchDelegate(rect, this.mFunctionalButton));
        SearchView.SearchAutoComplete searchAutoComplete2 = this.mSearchView.getSearchAutoComplete();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        searchAutoComplete2.addTextChangedListener(anonymousClass2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AnimatorHelper getAnimatorHelper() {
        if (this.mAnimatorHelper == null) {
            synchronized (this) {
                try {
                    if (this.mAnimatorHelper == null) {
                        AnimatorHelper animatorHelper = new AnimatorHelper();
                        animatorHelper.mAnimatingAtomic = new AtomicBoolean(false);
                        VarHandle.storeStoreFence();
                        this.mAnimatorHelper = animatorHelper;
                    }
                } finally {
                }
            }
        }
        return this.mAnimatorHelper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getOriginWidth() {
        return (((getMeasuredWidth() - getPaddingStart()) - getPaddingEnd()) - this.mBackgroundStartGap) - this.mBackgroundEndGap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getShrinkWidth() {
        int i = this.mSearchViewType;
        if (i == 0) {
            return this.mFunctionalButton.getPaddingEnd() + ((getOriginWidth() - this.mCancelButtonLargeStartMargin) - this.mFunctionalButton.getMeasuredWidth());
        }
        return i == 1 ? (((getOriginWidth() - this.mCancelButtonSmallStartMargin) - this.mBackgroundEndGap) - this.mFunctionalButton.getMeasuredWidth()) - this.mButtonDivider.getMeasuredWidth() : getOriginWidth();
    }

    private void setCurrentBackgroundColor(int i) {
        this.mCurrentBackgroundColor = i;
        invalidate();
    }

    private void setMenuItem(MenuItem menuItem) {
        this.mMenuItem = menuItem;
        if (menuItem == null || menuItem.getActionView() != this) {
            return;
        }
        this.mMenuItem.setActionView((View) null);
    }

    private void setToolBarAlpha(float f) {
    }

    private void setToolBarChildVisibility(int i) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                if (isInView(motionEvent.getX(), motionEvent.getY()) || this.mPressed) {
                    this.mPressed = false;
                    playReleaseAnimation();
                }
            } else if (!isInView(motionEvent.getX(), motionEvent.getY()) && this.mPressed) {
                this.mPressed = false;
                playReleaseAnimation();
            }
        } else {
            if (motionEvent.getY() < this.mSearchViewWrapper.getTop() || motionEvent.getY() > this.mSearchViewWrapper.getBottom()) {
                return false;
            }
            if (isInView(motionEvent.getX(), motionEvent.getY())) {
                if (!this.mButtonHitRect.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.mPressed = true;
                    ObjectAnimator objectAnimator = this.mPressFeedbackAnimator;
                    if (objectAnimator != null && objectAnimator.isRunning()) {
                        this.mPressFeedbackAnimator.cancel();
                    }
                    ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, "currentBackgroundColor", this.mCurrentBackgroundColor, this.mPressedBackgroundColor);
                    this.mPressFeedbackAnimator = objectAnimatorOfInt;
                    objectAnimatorOfInt.setDuration(150L);
                    this.mPressFeedbackAnimator.setInterpolator(DEFAULT_PRESS_FEEDBACK_INTERPOLATOR);
                    this.mPressFeedbackAnimator.setEvaluator(DEFAULT_PRESS_FEEDBACK_EVALUATOR);
                    this.mPressFeedbackAnimator.start();
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public long getAnimatorDuration() {
        return 150L;
    }

    public boolean getCancelIconAnimating() {
        return false;
    }

    public SearchFunctionalButton getFunctionalButton() {
        return this.mFunctionalButton;
    }

    @Override // android.widget.LinearLayout
    public int getGravity() {
        return this.mGravity;
    }

    public boolean getInputMethodAnimationEnabled() {
        return this.mInputMethodAnimationEnabled;
    }

    public ImageView getMainIconView() {
        return this.mMainIcon;
    }

    public int getSearchState() {
        return this.mState.get();
    }

    public COUISearchView getSearchView() {
        return this.mSearchView;
    }

    public float getSearchViewAnimateHeightPercent() {
        return this.mCollapsingHeightPercent;
    }

    public ImageView getSubIconView() {
        return this.mSubIcon;
    }

    public final boolean isInView(float f, float f2) {
        float f3 = (int) f;
        float f4 = (int) f2;
        return this.mPressFeedbackBackgroundRect.contains(f3, f4) || this.mNormalBackgroundRect.contains(f3, f4);
    }

    @Override // androidx.appcompat.view.CollapsibleActionView
    public final void onActionViewCollapsed() {
    }

    @Override // androidx.appcompat.view.CollapsibleActionView
    public final void onActionViewExpanded() {
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.mNeedUpdateNormalRectPath || this.mNeedUpdatePressFeedbackRectPath) {
            RectF rectF = this.mPressFeedbackBackgroundRect;
            float f = (rectF.bottom - rectF.top) / 2.0f;
            boolean z = getLayoutDirection() == 1;
            if (this.mNeedUpdateNormalRectPath) {
                boolean z2 = !z;
                COUIShapePath.getRoundRectPath(this.mNormalBackgroundPath, this.mNormalBackgroundRect, f, z, z2, z, z2);
                this.mNeedUpdateNormalRectPath = false;
            }
            if (this.mNeedUpdatePressFeedbackRectPath) {
                boolean z3 = this.mDivideBackground;
                Path path = this.mPressFeedbackBackgroundPath;
                RectF rectF2 = this.mPressFeedbackBackgroundRect;
                if (z3) {
                    boolean z4 = z;
                    boolean z5 = !z4;
                    COUIShapePath.getRoundRectPath(path, rectF2, f, z5, z4, z5, z4);
                } else {
                    COUIShapePath.getRoundRectPath(path, rectF2, f, true, true, true, true);
                }
                this.mNeedUpdatePressFeedbackRectPath = false;
            }
        }
        Paint paint = this.mPressFeedbackPaint;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.mNormalPaint.setStyle(style);
        int iSave = canvas.save();
        if (this.mDivideBackground) {
            this.mNormalPaint.setColor(this.mCurrentBackgroundColor);
            canvas.drawPath(this.mNormalBackgroundPath, this.mNormalPaint);
        }
        this.mPressFeedbackPaint.setColor(this.mCurrentBackgroundColor);
        canvas.drawPath(this.mPressFeedbackBackgroundPath, this.mPressFeedbackPaint);
        canvas.restoreToCount(iSave);
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        getGlobalVisibleRect(this.mRect);
        this.mMainIcon.getGlobalVisibleRect(this.mMainIconRect);
        this.mSubIcon.getGlobalVisibleRect(this.mSubIconRect);
        this.mMainIconRect.offset(0, -this.mRect.top);
        this.mSubIconRect.offset(0, -this.mRect.top);
        int i = (int) x;
        int i2 = (int) y;
        if (this.mMainIconRect.contains(i, i2) || this.mSubIconRect.contains(i, i2)) {
            return false;
        }
        if (this.mState.get() == 0) {
            if (!this.mButtonHitRect.contains(motionEvent.getX(), motionEvent.getY())) {
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        updateBackgroundRect();
        this.mFunctionalButton.getLocationOnScreen(this.mButtonLocation);
        getLocationOnScreen(this.mLocation);
        this.mButtonHitRect.set(this.mButtonLocation[0], r4[1] - this.mLocation[1], this.mFunctionalButton.getWidth() + r5, this.mFunctionalButton.getHeight() + (this.mButtonLocation[1] - this.mLocation[1]));
        SearchFunctionalButton searchFunctionalButton = this.mFunctionalButton;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        searchFunctionalButton.post(anonymousClass3);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.mSearchViewType == 1) {
            int measuredWidth = this.mButtonDivider.getMeasuredWidth() + this.mFunctionalButton.getMeasuredWidth() + (this.mBackgroundEndGap * 2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mSearchView.getLayoutParams();
            if (marginLayoutParams.getMarginEnd() != measuredWidth) {
                marginLayoutParams.setMarginEnd(measuredWidth);
                this.mSearchView.setLayoutParams(marginLayoutParams);
            }
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof COUISavedState) {
            setSearchViewAnimateHeightPercent(((COUISavedState) parcelable).mCollapsingHeightPercent);
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        COUISavedState cOUISavedState = new COUISavedState(super.onSaveInstanceState());
        cOUISavedState.mCollapsingHeightPercent = this.mCollapsingHeightPercent;
        return cOUISavedState;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (this.mPressFeedbackBackgroundRect.contains(motionEvent.getX(), motionEvent.getY())) {
            return true;
        }
        return zOnTouchEvent;
    }

    public final void openSoftInput(boolean z) {
        COUISearchView cOUISearchView = this.mSearchView;
        if (cOUISearchView == null || cOUISearchView.getSearchAutoComplete() == null) {
            return;
        }
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        BluetoothUtils$$ExternalSyntheticOutline0.m("openSoftInput: ", "COUISearchViewAnimate", z);
        if (z) {
            setSearchAutoCompleteFocus();
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(this.mSearchView.getSearchAutoComplete(), 0);
                return;
            }
            return;
        }
        if (inputMethodManager == null || !inputMethodManager.isActive()) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(this.mSearchView.getSearchAutoComplete().getWindowToken(), 0);
    }

    public final void playReleaseAnimation() {
        ObjectAnimator objectAnimator = this.mPressFeedbackAnimator;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.mPressFeedbackAnimator.cancel();
        }
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, "currentBackgroundColor", this.mCurrentBackgroundColor, this.mNormalBackgroundColor);
        this.mPressFeedbackAnimator = objectAnimatorOfInt;
        objectAnimatorOfInt.setDuration(150L);
        this.mPressFeedbackAnimator.setInterpolator(DEFAULT_PRESS_FEEDBACK_INTERPOLATOR);
        this.mPressFeedbackAnimator.setEvaluator(DEFAULT_PRESS_FEEDBACK_EVALUATOR);
        this.mPressFeedbackAnimator.start();
    }

    public void setCancelButtonBackground(Drawable drawable) {
        this.mFunctionalButton.setBackground(drawable);
    }

    public void setCancelDividerImageDrawable(Drawable drawable) {
        this.mButtonDivider.setImageDrawable(drawable);
    }

    public void setCloseBtnBackground(Drawable drawable) {
        this.mCloseBtn.setBackground(drawable);
    }

    public void setCloseBtnImageDrawable(Drawable drawable) {
        this.mCloseBtn.setImageDrawable(drawable);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        ImageView imageView = this.mSearchIcon;
        if (imageView != null) {
            imageView.setEnabled(z);
        }
        COUISearchView cOUISearchView = this.mSearchView;
        if (cOUISearchView != null) {
            cOUISearchView.setEnabled(z);
        }
        SearchFunctionalButton searchFunctionalButton = this.mFunctionalButton;
        if (searchFunctionalButton != null) {
            searchFunctionalButton.setEnabled(z);
        }
    }

    public void setExtraActivateMarginTop(int i) {
        this.mExtraY = i;
    }

    public void setFunctionalButtonText(String str) {
        this.mFunctionalButton.setText(str);
    }

    @Override // android.widget.LinearLayout
    public void setGravity(int i) {
        if (this.mGravity != i) {
            if ((8388615 & i) == 0) {
                i |= 8388611;
            }
            if ((i & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) == 0) {
                i |= 16;
            }
            this.mGravity = i;
        }
    }

    @Deprecated
    public void setHintTextViewHintTextColor(int i) {
    }

    @Deprecated
    public void setHintTextViewTextColor(int i) {
    }

    @Deprecated
    public void setHintViewBackground(Drawable drawable) {
    }

    @Deprecated
    public void setHintViewLayoutOnClickListener(View.OnClickListener onClickListener) {
    }

    @Deprecated
    public void setIconCanAnimate(boolean z) {
    }

    public void setInputHintTextColor(int i) {
        this.mSearchView.getSearchAutoComplete().setHintTextColor(i);
    }

    public void setInputMethodAnimationEnabled(boolean z) {
        this.mInputMethodAnimationEnabled = z;
    }

    public void setInputTextColor(int i) {
        this.mSearchView.getSearchAutoComplete().setTextColor(i);
    }

    public void setMainIconDrawable(Drawable drawable) {
        this.mMainIcon.setImageDrawable(drawable);
    }

    public void setOnAnimationListener(OnAnimationListener onAnimationListener) {
    }

    public void setOnDispatchKeyEventPreImeListener(OnDispatchKeyEventPreImeListener onDispatchKeyEventPreImeListener) {
    }

    public void setQueryHint(CharSequence charSequence) {
        COUISearchView cOUISearchView = this.mSearchView;
        if (cOUISearchView != null) {
            cOUISearchView.setQueryHint(charSequence);
        }
    }

    public void setSearchAnimateType(int i) {
        if (this.mState.get() == 1) {
            Log.d("COUISearchViewAnimate", "setSearchAnimateType to " + TYPE_NAME[i] + " is not allowed in STATE_EDIT");
            return;
        }
        this.mSearchViewType = i;
        if (i == 0) {
            this.mButtonDivider.setVisibility(8);
            this.mFunctionalButton.setVisibility(4);
            this.mFunctionalButton.setAlpha(0.0f);
            ((ViewGroup.MarginLayoutParams) this.mFunctionalButton.getLayoutParams()).setMarginStart(this.mCancelButtonLargeStartMargin);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mSearchView.getLayoutParams();
            marginLayoutParams.setMarginEnd(0);
            this.mSearchView.setLayoutParams(marginLayoutParams);
            return;
        }
        if (i == 1) {
            this.mButtonDivider.setVisibility(8);
            this.mFunctionalButton.setVisibility(8);
            ((ViewGroup.MarginLayoutParams) this.mFunctionalButton.getLayoutParams()).setMarginStart(this.mCancelButtonSmallStartMargin);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.mSearchView.getLayoutParams();
            marginLayoutParams2.setMarginEnd(getOriginWidth() - getShrinkWidth());
            this.mSearchView.setLayoutParams(marginLayoutParams2);
        }
    }

    public final void setSearchAutoCompleteFocus() {
        SearchView.SearchAutoComplete searchAutoComplete;
        COUISearchView cOUISearchView = this.mSearchView;
        if (cOUISearchView == null || (searchAutoComplete = cOUISearchView.getSearchAutoComplete()) == null) {
            return;
        }
        searchAutoComplete.setFocusable(true);
        searchAutoComplete.setFocusableInTouchMode(true);
        searchAutoComplete.requestFocus();
    }

    public final void setSearchAutoCompleteUnFocus() {
        COUISearchView cOUISearchView = this.mSearchView;
        if (cOUISearchView != null) {
            cOUISearchView.clearFocus();
            this.mSearchView.setFocusable(false);
            this.mSearchView.onWindowFocusChanged(false);
            SearchView.SearchAutoComplete searchAutoComplete = this.mSearchView.getSearchAutoComplete();
            if (searchAutoComplete != null) {
                searchAutoComplete.setFocusable(false);
            }
        }
    }

    public void setSearchBackgroundColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            int i = this.mNormalBackgroundColor;
            int defaultColor = colorStateList.getDefaultColor();
            this.mNormalBackgroundColor = defaultColor;
            this.mPressedBackgroundColor = colorStateList.getColorForState(new int[]{android.R.attr.state_pressed}, defaultColor);
            if (this.mCurrentBackgroundColor == i) {
                this.mCurrentBackgroundColor = this.mNormalBackgroundColor;
            }
            invalidate();
        }
    }

    public void setSearchViewAnimateHeightPercent(float f) {
        this.mCollapsingHeightPercent = f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getChildAt(0).getLayoutParams();
        marginLayoutParams.height = (int) Float.max(this.mCollapsedMinHeight, ((f / 0.7f) - 0.42857146f) * this.mInitSearchViewWrapperHeight);
        float f2 = f / 0.3f;
        marginLayoutParams.setMarginStart((int) ((1.0f - Math.max(0.0f, Math.min(1.0f, f2))) * getPaddingStart() * (-1.0f)));
        marginLayoutParams.setMarginEnd((int) ((1.0f - Math.max(0.0f, Math.min(1.0f, f2))) * getPaddingEnd() * (-1.0f)));
        getChildAt(0).setLayoutParams(marginLayoutParams);
        setTranslationY((1.0f - f) * (this.mInitSearchViewAnimateHeight / 2.0f));
        float f3 = (f - 0.5f) * 2.0f;
        this.mSearchView.setAlpha(f3);
        this.mSearchIcon.setAlpha(f3);
        this.mCurrentBackgroundColor = ((Integer) this.mEvaluator.evaluate(Math.max(0.0f, Math.min(1.0f, f2)), Integer.valueOf(this.mHorizontalDividerColor), Integer.valueOf(this.mNormalBackgroundColor))).intValue();
    }

    public void setSearchViewBackgroundColor(int i) {
        this.mSearchView.setBackgroundColor(i);
    }

    public void setSearchViewIcon(Drawable drawable) {
        this.mSearchIcon.setImageDrawable(drawable);
    }

    public void setSubIconDrawable(Drawable drawable) {
        this.mSubIcon.setImageDrawable(drawable);
    }

    public final void updateBackgroundRect() {
        boolean z;
        if (!this.mDivideBackground) {
            z = getLayoutDirection() == 1;
            RectF rectF = this.mPressFeedbackBackgroundRect;
            ConstraintLayout constraintLayout = this.mSearchViewWrapper;
            if (z) {
                rectF.right = constraintLayout.getRight();
                int i = this.mSearchViewType;
                if (i == 0) {
                    this.mPressFeedbackBackgroundRect.left = getPaddingEnd() + this.mSearchView.getLeft();
                } else if (i == 1) {
                    this.mPressFeedbackBackgroundRect.left = this.mSearchViewWrapper.getLeft();
                }
            } else {
                rectF.left = constraintLayout.getLeft();
                int i2 = this.mSearchViewType;
                if (i2 == 0) {
                    this.mPressFeedbackBackgroundRect.right = getPaddingStart() + this.mSearchView.getRight();
                } else if (i2 == 1) {
                    this.mPressFeedbackBackgroundRect.right = this.mSearchViewWrapper.getRight();
                }
            }
            this.mPressFeedbackBackgroundRect.top = this.mSearchViewWrapper.getTop();
            this.mPressFeedbackBackgroundRect.bottom = this.mSearchViewWrapper.getBottom();
            this.mNeedUpdatePressFeedbackRectPath = true;
            return;
        }
        boolean z2 = getLayoutDirection() == 1;
        RectF rectF2 = this.mPressFeedbackBackgroundRect;
        ConstraintLayout constraintLayout2 = this.mSearchViewWrapper;
        if (z2) {
            rectF2.right = constraintLayout2.getRight();
            this.mPressFeedbackBackgroundRect.left = this.mSearchViewWrapper.getLeft() + this.mButtonDivider.getRight();
        } else {
            rectF2.left = constraintLayout2.getLeft();
            this.mPressFeedbackBackgroundRect.right = this.mButtonDivider.getLeft() + this.mPressFeedbackBackgroundRect.left;
        }
        this.mPressFeedbackBackgroundRect.top = this.mSearchViewWrapper.getTop();
        this.mPressFeedbackBackgroundRect.bottom = this.mSearchViewWrapper.getBottom();
        this.mNeedUpdatePressFeedbackRectPath = true;
        z = getLayoutDirection() == 1;
        RectF rectF3 = this.mNormalBackgroundRect;
        RectF rectF4 = this.mPressFeedbackBackgroundRect;
        if (z) {
            rectF3.right = rectF4.left;
            rectF3.left = this.mSearchViewWrapper.getLeft();
        } else {
            rectF3.left = rectF4.right;
            rectF3.right = this.mSearchViewWrapper.getRight();
        }
        RectF rectF5 = this.mNormalBackgroundRect;
        RectF rectF6 = this.mPressFeedbackBackgroundRect;
        rectF5.top = rectF6.top;
        rectF5.bottom = rectF6.bottom;
        this.mNeedUpdateNormalRectPath = true;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class SearchFunctionalButton extends AppCompatButton {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public interface PerformClickCallback {
        }

        public SearchFunctionalButton(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            setMaxLines(1);
            setMaxWidth(context.getResources().getDimensionPixelOffset(R.dimen.coui_search_function_button_max_width));
            setEllipsize(TextUtils.TruncateAt.END);
        }

        public void setPerformClickCallback(PerformClickCallback performClickCallback) {
        }

        public void setPerformClicked(boolean z) {
        }

        public SearchFunctionalButton(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, 0);
        }

        public SearchFunctionalButton(Context context) {
            this(context, null);
        }
    }

    public COUISearchViewAnimate(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.couiSearchViewAnimateStyle);
    }

    public COUISearchViewAnimate(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, COUIContextUtil.isCOUIDarkTheme(context) ? R.style.Widget_COUI_COUISearchViewAnimate_Dark : R.style.Widget_COUI_COUISearchViewAnimate);
    }

    public COUISearchViewAnimate(Context context) {
        this(context, null);
    }
}
