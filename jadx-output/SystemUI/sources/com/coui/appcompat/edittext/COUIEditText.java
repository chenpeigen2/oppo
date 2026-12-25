package com.coui.appcompat.edittext;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.android.systemui.R;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.COUIInEaseInterpolator;
import com.coui.appcompat.animation.COUILinearInterpolator;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.edittext.COUICutoutDrawable;
import com.coui.appcompat.edittext.COUIErrorEditTextHelper;
import com.oplus.systemui.shutdown.subdisplay.ShutdownView;
import com.support.appcompat.R$styleable;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIEditText extends AppCompatEditText {
    public static final /* synthetic */ int $r8$clinit = 0;
    public ValueAnimator mAnimator;
    public ValueAnimator mAnimator1;
    public ValueAnimator mAnimator2;
    public GradientDrawable mBoxBackground;
    public int mBoxBackgroundMode;
    public final float mBoxCornerRadiusBottomEnd;
    public final float mBoxCornerRadiusBottomStart;
    public final float mBoxCornerRadiusTopEnd;
    public final float mBoxCornerRadiusTopStart;
    public int mBoxStrokeColor;
    public final COUICutoutDrawable.COUICollapseTextHelper mCOUICollapseTextHelper;
    public COUITextWatcher mCOUITextWatcher;
    public final AnonymousClass1 mCancelDeleteIcon;
    public int mClickSelectionPosition;
    public View.OnTouchListener mCustomEditTextTouchListener;
    public ColorStateList mDefaultHintTextColor;
    public int mDefaultStrokeColor;
    public boolean mDeletable;
    public final String mDeleteButton;
    public int mDeleteIconHeight;
    public int mDeleteIconWidth;
    public Drawable mDeleteNormal;
    public Drawable mDeletePressed;
    public int mDisabledColor;
    public final Paint mDisabledPaint;
    public float mDrawXProgress;
    public View.OnFocusChangeListener mEditFocusChangeListener;
    public final Paint mEmptyTextPaint;
    public int mErrorColor;
    public boolean mErrorState;
    public final COUIErrorEditTextHelper mErrorStateHelper;
    public int mFocusedAlpha;
    public final Paint mFocusedPaint;
    public int mFocusedStrokeColor;
    public ColorStateList mFocusedTextColor;
    public CharSequence mHint;
    public boolean mHintAnimationEnabled;
    public boolean mHintEnabled;
    public boolean mHintExpanded;
    public boolean mInDrawableStateChanged;
    public String mInputText;
    public boolean mIsEllipsis;
    public boolean mIsEllipsisEnabled;
    public boolean mJustShowFocusLine;
    public final int mLabelCutoutPadding;
    public boolean mLineExpanded;
    public final int mLineModePaddingMiddle;
    public final int mLineModePaddingTop;
    public final Paint mNormalPaint;
    public final COUIMoveEaseInterpolator mPathInterpolator1;
    public final COUIInEaseInterpolator mPathInterpolator2;
    public boolean mQuickDelete;
    public final int mRectModePaddingTop;
    public final int mRefreshStyle;
    public final AnonymousClass1 mSetDeleteIcon;
    public boolean mShouldHandleDelete;
    public boolean mShowDeleteIcon;
    public final int mStrokeWidth;
    public final int mStrokeWidthFocused;
    public final TextPaint mTextPaint;
    public final RectF mTmpRectF;
    public final AccessibilityTouchHelper mTouchHelper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.edittext.COUIEditText$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ COUIEditText this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.setCompoundDrawablesRelative(null, null, null, null);
                    break;
                default:
                    COUIEditText cOUIEditText = this.this$0;
                    cOUIEditText.setCompoundDrawables(null, null, cOUIEditText.mDeleteNormal, null);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.edittext.COUIEditText$3, reason: invalid class name */
    public final class AnonymousClass3 implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ COUIEditText this$0;

        public /* synthetic */ AnonymousClass3(int i) {
            this.$r8$classId = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.mDrawXProgress = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    this.this$0.invalidate();
                    break;
                case 1:
                    this.this$0.mFocusedAlpha = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    this.this$0.invalidate();
                    break;
                default:
                    this.this$0.mCOUICollapseTextHelper.setExpansionFraction(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AccessibilityTouchHelper extends ExploreByTouchHelper implements View.OnClickListener {
        public Rect mUninstallRect;

        public AccessibilityTouchHelper(COUIEditText cOUIEditText) {
            super(cOUIEditText);
            this.mUninstallRect = null;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final int getVirtualViewAt(float f, float f2) {
            if (this.mUninstallRect == null) {
                initUninstallRect();
            }
            Rect rect = this.mUninstallRect;
            return (f < ((float) rect.left) || f > ((float) rect.right) || f2 < ((float) rect.top) || f2 > ((float) rect.bottom) || !COUIEditText.this.isDeleteButtonExist()) ? Integer.MIN_VALUE : 0;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void getVisibleVirtualViews(List list) {
            if (COUIEditText.this.isDeleteButtonExist()) {
                list.add(0);
            }
        }

        public final void initUninstallRect() {
            Rect rect = new Rect();
            this.mUninstallRect = rect;
            rect.left = COUIEditText.this.getDeleteButtonLeft();
            this.mUninstallRect.right = COUIEditText.this.getWidth();
            Rect rect2 = this.mUninstallRect;
            rect2.top = 0;
            rect2.bottom = COUIEditText.this.getHeight();
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final boolean onPerformActionForVirtualView(int i, int i2, Bundle bundle) {
            if (i2 != 16) {
                return false;
            }
            if (i != 0 || !COUIEditText.this.isDeleteButtonExist()) {
                return true;
            }
            Editable text = COUIEditText.this.getText();
            text.delete(0, text.length());
            return true;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void onPopulateEventForVirtualView(int i, AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.setContentDescription(COUIEditText.this.mDeleteButton);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void onPopulateNodeForVirtualView(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            Rect rect;
            if (i == 0) {
                accessibilityNodeInfoCompat.setContentDescription(COUIEditText.this.mDeleteButton);
                accessibilityNodeInfoCompat.setClassName(Button.class.getName());
                accessibilityNodeInfoCompat.addAction(16);
            }
            if (i == 0) {
                if (this.mUninstallRect == null) {
                    initUninstallRect();
                }
                rect = this.mUninstallRect;
            } else {
                rect = new Rect();
            }
            accessibilityNodeInfoCompat.setBoundsInParent(rect);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class COUISavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<COUISavedState> CREATOR = new AnonymousClass1();
        public String mText;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.coui.appcompat.edittext.COUIEditText$COUISavedState$1, reason: invalid class name */
        public final class AnonymousClass1 implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                COUISavedState cOUISavedState = new COUISavedState(parcel);
                cOUISavedState.mText = parcel.readString();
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
            parcel.writeString(this.mText);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class COUITextWatcher implements TextWatcher {
        public /* synthetic */ COUIEditText this$0;

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            COUIEditText cOUIEditText = this.this$0;
            boolean zHasFocus = cOUIEditText.hasFocus();
            int i = COUIEditText.$r8$clinit;
            cOUIEditText.updateDeletableStatus(zHasFocus);
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface InputConnectionListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnPasswordDeletedListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnTextDeletedListener {
    }

    @SuppressLint({"WrongConstant"})
    public COUIEditText(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        COUICutoutDrawable.COUICollapseTextHelper cOUICollapseTextHelper = new COUICutoutDrawable.COUICollapseTextHelper(this);
        this.mCOUICollapseTextHelper = cOUICollapseTextHelper;
        int i2 = 0;
        this.mShouldHandleDelete = false;
        this.mQuickDelete = false;
        this.mDeletable = false;
        this.mDeleteButton = null;
        this.mCOUITextWatcher = null;
        int i3 = 1;
        this.mStrokeWidth = 1;
        this.mStrokeWidthFocused = 3;
        this.mTmpRectF = new RectF();
        this.mIsEllipsis = false;
        this.mIsEllipsisEnabled = false;
        this.mInputText = "";
        this.mClickSelectionPosition = 0;
        this.mShowDeleteIcon = true;
        this.mJustShowFocusLine = false;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i2);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCancelDeleteIcon = anonymousClass1;
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(i3);
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSetDeleteIcon = anonymousClass12;
        if (attributeSet != null) {
            this.mRefreshStyle = attributeSet.getStyleAttribute();
        }
        if (this.mRefreshStyle == 0) {
            this.mRefreshStyle = i;
        }
        int[] iArr = R$styleable.COUIEditText;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(19, false);
        this.mErrorColor = typedArrayObtainStyledAttributes.getColor(10, COUIContextUtil.getAttrColor(context, R.attr.couiColorErrorTextBg));
        this.mDeleteNormal = typedArrayObtainStyledAttributes.getDrawable(8);
        this.mDeletePressed = typedArrayObtainStyledAttributes.getDrawable(9);
        this.mIsEllipsisEnabled = typedArrayObtainStyledAttributes.getBoolean(12, true);
        int i4 = typedArrayObtainStyledAttributes.getInt(11, 1);
        cOUICollapseTextHelper.setHintLines(i4);
        typedArrayObtainStyledAttributes.recycle();
        setFastDeletable(z);
        Drawable drawable = this.mDeleteNormal;
        if (drawable != null) {
            this.mDeleteIconWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = this.mDeleteNormal.getIntrinsicHeight();
            this.mDeleteIconHeight = intrinsicHeight;
            this.mDeleteNormal.setBounds(0, 0, this.mDeleteIconWidth, intrinsicHeight);
        }
        Drawable drawable2 = this.mDeletePressed;
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, this.mDeleteIconWidth, this.mDeleteIconHeight);
        }
        cOUICollapseTextHelper.setHintPaddingStart(context.getResources().getDimensionPixelSize(R.dimen.coui_edit_text_hint_start_padding));
        AccessibilityTouchHelper accessibilityTouchHelper = new AccessibilityTouchHelper(this);
        this.mTouchHelper = accessibilityTouchHelper;
        ViewCompat.setAccessibilityDelegate(this, accessibilityTouchHelper);
        setImportantForAccessibility(1);
        this.mDeleteButton = context.getString(R.string.coui_slide_delete);
        accessibilityTouchHelper.invalidateRoot();
        COUIErrorEditTextHelper cOUIErrorEditTextHelper = new COUIErrorEditTextHelper();
        cOUIErrorEditTextHelper.mEditText = this;
        COUICutoutDrawable.COUICollapseTextHelper cOUICollapseTextHelper2 = new COUICutoutDrawable.COUICollapseTextHelper(this);
        cOUIErrorEditTextHelper.mCOUICollapseTextHelper = cOUICollapseTextHelper2;
        cOUICollapseTextHelper2.setHintLines(i4);
        cOUICollapseTextHelper2.setTextSizeInterpolator(new COUILinearInterpolator());
        cOUICollapseTextHelper2.setPositionInterpolator(new COUILinearInterpolator());
        cOUICollapseTextHelper2.setCollapsedTextGravity(8388659);
        VarHandle.storeStoreFence();
        this.mErrorStateHelper = cOUIErrorEditTextHelper;
        cOUICollapseTextHelper.setTextSizeInterpolator(new COUILinearInterpolator());
        cOUICollapseTextHelper.setPositionInterpolator(new COUILinearInterpolator());
        cOUICollapseTextHelper.setCollapsedTextGravity(8388659);
        this.mPathInterpolator1 = new COUIMoveEaseInterpolator();
        this.mPathInterpolator2 = new COUIInEaseInterpolator();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i, R.style.Widget_COUI_EditText_HintAnim_Line);
        this.mHintEnabled = typedArrayObtainStyledAttributes2.getBoolean(16, false);
        setTopHint(typedArrayObtainStyledAttributes2.getText(1));
        if (this.mHintEnabled) {
            this.mHintAnimationEnabled = typedArrayObtainStyledAttributes2.getBoolean(15, true);
        }
        this.mRectModePaddingTop = typedArrayObtainStyledAttributes2.getDimensionPixelOffset(20, 0);
        float dimension = typedArrayObtainStyledAttributes2.getDimension(4, 0.0f);
        this.mBoxCornerRadiusTopStart = dimension;
        this.mBoxCornerRadiusTopEnd = dimension;
        this.mBoxCornerRadiusBottomEnd = dimension;
        this.mBoxCornerRadiusBottomStart = dimension;
        this.mFocusedStrokeColor = typedArrayObtainStyledAttributes2.getColor(17, COUIContextUtil.getAttrColor(R.attr.couiColorPrimary, 0, context));
        this.mStrokeWidth = typedArrayObtainStyledAttributes2.getDimensionPixelSize(18, 0);
        this.mStrokeWidthFocused = typedArrayObtainStyledAttributes2.getDimensionPixelSize(14, this.mStrokeWidthFocused);
        context.getResources().getDimensionPixelOffset(R.dimen.coui_textinput_line_padding);
        if (this.mHintEnabled) {
            this.mLabelCutoutPadding = context.getResources().getDimensionPixelOffset(R.dimen.coui_textinput_label_cutout_padding);
            this.mLineModePaddingTop = context.getResources().getDimensionPixelOffset(R.dimen.coui_textinput_line_padding_top);
            this.mLineModePaddingMiddle = context.getResources().getDimensionPixelOffset(R.dimen.coui_textinput_line_padding_middle);
        }
        int i5 = typedArrayObtainStyledAttributes2.getInt(5, 0);
        setBoxBackgroundMode(i5);
        if (this.mBoxBackgroundMode != 0) {
            setBackgroundDrawable(null);
        }
        if (typedArrayObtainStyledAttributes2.hasValue(0)) {
            ColorStateList colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(0);
            this.mDefaultHintTextColor = colorStateList;
            this.mFocusedTextColor = colorStateList;
        }
        this.mDefaultStrokeColor = typedArrayObtainStyledAttributes2.getColor(6, 0);
        this.mDisabledColor = typedArrayObtainStyledAttributes2.getColor(7, 0);
        String string = typedArrayObtainStyledAttributes2.getString(13);
        this.mInputText = string;
        setText(string);
        int dimensionPixelSize = typedArrayObtainStyledAttributes2.getDimensionPixelSize(3, 0);
        int i6 = 2;
        ColorStateList colorStateList2 = typedArrayObtainStyledAttributes2.getColorStateList(2);
        cOUICollapseTextHelper.mCollapsedTextColor = colorStateList2;
        float f = dimensionPixelSize;
        cOUICollapseTextHelper.mCollapsedTextSize = f;
        cOUICollapseTextHelper.recalculate();
        this.mFocusedTextColor = cOUICollapseTextHelper.getCollapsedTextColor();
        updateLabelState(false, false);
        cOUICollapseTextHelper2.mCollapsedTextColor = colorStateList2;
        cOUICollapseTextHelper2.mCollapsedTextSize = f;
        cOUICollapseTextHelper2.recalculate();
        if (i5 == 2) {
            cOUICollapseTextHelper.setTypefaces(Typeface.create("sans-serif-medium", 0));
        }
        typedArrayObtainStyledAttributes2.recycle();
        this.mEmptyTextPaint = new Paint();
        TextPaint textPaint = new TextPaint();
        this.mTextPaint = textPaint;
        textPaint.setTextSize(getTextSize());
        Paint paint = new Paint();
        this.mNormalPaint = paint;
        paint.setColor(this.mDefaultStrokeColor);
        Paint paint2 = new Paint();
        this.mDisabledPaint = paint2;
        paint2.setColor(this.mDisabledColor);
        Paint paint3 = new Paint();
        this.mFocusedPaint = paint3;
        paint3.setColor(this.mFocusedStrokeColor);
        onApplyBoxBackgroundMode();
        cOUICollapseTextHelper.setExpandedTextSize(getTextSize());
        int gravity = getGravity();
        cOUICollapseTextHelper.setCollapsedTextGravity((gravity & (-113)) | 48);
        cOUICollapseTextHelper.setExpandedTextGravity(gravity);
        if (this.mDefaultHintTextColor == null) {
            this.mDefaultHintTextColor = getHintTextColors();
        }
        boolean zEquals = Locale.getDefault().getLanguage().equals(ShutdownView.CONFIGURATION_MY);
        if (!zEquals) {
            setHint(this.mHintEnabled ? null : "");
        }
        if (TextUtils.isEmpty(this.mHint) && !zEquals) {
            setTopHint(getHint());
            setHint(this.mHintEnabled ? null : "");
        }
        updateLabelState(false, true);
        if (this.mHintEnabled) {
            updateModePadding();
        }
        int i7 = this.mErrorColor;
        int i8 = this.mStrokeWidthFocused;
        int i9 = this.mBoxBackgroundMode;
        float[] cornerRadiiAsArray = getCornerRadiiAsArray();
        cOUIErrorEditTextHelper.mOriginalTextColors = getTextColors();
        cOUIErrorEditTextHelper.mOriginalHighlightColor = getHighlightColor();
        cOUIErrorEditTextHelper.mErrorColor = i7;
        cOUIErrorEditTextHelper.mStrokeWidth = i8;
        if (i9 == 2) {
            cOUICollapseTextHelper2.setTypefaces(Typeface.create("sans-serif-medium", 0));
        }
        cOUICollapseTextHelper2.setExpandedTextSize(cOUICollapseTextHelper.getExpandedTextSize());
        cOUICollapseTextHelper2.setCollapsedTextGravity(cOUICollapseTextHelper.getCollapsedTextGravity());
        cOUICollapseTextHelper2.setExpandedTextGravity(cOUICollapseTextHelper.getExpandedTextGravity());
        COUICutoutDrawable cOUICutoutDrawable = new COUICutoutDrawable();
        cOUIErrorEditTextHelper.mBoxBackground = cOUICutoutDrawable;
        cOUICutoutDrawable.setCornerRadii(cornerRadiiAsArray);
        cOUIErrorEditTextHelper.mErrorPaint = new Paint();
        cOUIErrorEditTextHelper.mSelectionMaskPaint = new Paint();
        float dimension2 = getResources().getDimension(R.dimen.coui_edit_text_shake_amplitude);
        COUIEaseInterpolator cOUIEaseInterpolator = new COUIEaseInterpolator();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(cOUIEaseInterpolator);
        valueAnimatorOfFloat.setDuration(217L);
        COUIErrorEditTextHelper.AnonymousClass2 anonymousClass2 = new COUIErrorEditTextHelper.AnonymousClass2(i2);
        anonymousClass2.this$0 = cOUIErrorEditTextHelper;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(anonymousClass2);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, dimension2);
        COUIErrorEditTextHelper.ShakeInterpolator shakeInterpolator = new COUIErrorEditTextHelper.ShakeInterpolator();
        shakeInterpolator.mBetweenInterpolator = new COUIEaseInterpolator();
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat2.setInterpolator(shakeInterpolator);
        valueAnimatorOfFloat2.setDuration(450L);
        COUIErrorEditTextHelper.AnonymousClass2 anonymousClass22 = new COUIErrorEditTextHelper.AnonymousClass2(i3);
        anonymousClass22.this$0 = cOUIErrorEditTextHelper;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat2.addUpdateListener(anonymousClass22);
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 0.3f);
        valueAnimatorOfFloat3.setInterpolator(cOUIEaseInterpolator);
        valueAnimatorOfFloat3.setDuration(133L);
        valueAnimatorOfFloat3.setStartDelay(80L);
        COUIErrorEditTextHelper.AnonymousClass2 anonymousClass23 = new COUIErrorEditTextHelper.AnonymousClass2(i6);
        anonymousClass23.this$0 = cOUIErrorEditTextHelper;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat3.addUpdateListener(anonymousClass23);
        AnimatorSet animatorSet = new AnimatorSet();
        cOUIErrorEditTextHelper.mErrorTrueAnimatorSet = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3);
        AnimatorSet animatorSet2 = cOUIErrorEditTextHelper.mErrorTrueAnimatorSet;
        COUIErrorEditTextHelper.AnonymousClass5 anonymousClass5 = new COUIErrorEditTextHelper.AnonymousClass5();
        anonymousClass5.this$0 = cOUIErrorEditTextHelper;
        VarHandle.storeStoreFence();
        animatorSet2.addListener(anonymousClass5);
        COUIErrorEditTextHelper.AnonymousClass1 anonymousClass13 = new COUIErrorEditTextHelper.AnonymousClass1();
        anonymousClass13.this$0 = cOUIErrorEditTextHelper;
        VarHandle.storeStoreFence();
        addTextChangedListener(anonymousClass13);
        cOUIErrorEditTextHelper.setHintInternal(cOUICollapseTextHelper);
        cOUIErrorEditTextHelper.mCollapsedTextColor = cOUICollapseTextHelper.getCollapsedTextColor();
        cOUIErrorEditTextHelper.mExpandedTextColor = cOUICollapseTextHelper.getExpandedTextColor();
        cOUICollapseTextHelper2.setCollapsedTextColor(cOUIErrorEditTextHelper.mCollapsedTextColor);
        cOUICollapseTextHelper2.setExpandedTextColor(cOUIErrorEditTextHelper.mExpandedTextColor);
    }

    private int getBoundsTop() {
        int i = this.mBoxBackgroundMode;
        if (i == 1) {
            return this.mLineModePaddingTop;
        }
        if (i == 2 || i == 3) {
            return (int) (this.mCOUICollapseTextHelper.getCollapsedTextHeight() / 2.0f);
        }
        return 0;
    }

    private Drawable getBoxBackground() {
        int i = this.mBoxBackgroundMode;
        if (i == 1 || i == 2) {
            return this.mBoxBackground;
        }
        return null;
    }

    private float[] getCornerRadiiAsArray() {
        float f = this.mBoxCornerRadiusTopEnd;
        float f2 = this.mBoxCornerRadiusTopStart;
        float f3 = this.mBoxCornerRadiusBottomStart;
        float f4 = this.mBoxCornerRadiusBottomEnd;
        return new float[]{f, f, f2, f2, f3, f3, f4, f4};
    }

    private int getModePaddingTop() {
        int hintHeight;
        int collapsedTextHeight;
        int i = this.mBoxBackgroundMode;
        if (i == 1) {
            hintHeight = this.mLineModePaddingTop + ((int) this.mCOUICollapseTextHelper.getHintHeight());
            collapsedTextHeight = this.mLineModePaddingMiddle;
        } else {
            if (i != 2 && i != 3) {
                return 0;
            }
            hintHeight = this.mRectModePaddingTop;
            collapsedTextHeight = (int) (this.mCOUICollapseTextHelper.getCollapsedTextHeight() / 2.0f);
        }
        return hintHeight + collapsedTextHeight;
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.mHint)) {
            return;
        }
        if (Locale.getDefault().getLanguage().equals(ShutdownView.CONFIGURATION_MY)) {
            this.mHint = charSequence;
            super.setHint(charSequence);
            this.mCOUICollapseTextHelper.setText(null);
            return;
        }
        this.mHint = charSequence;
        this.mCOUICollapseTextHelper.setText(charSequence);
        if (!this.mHintExpanded) {
            openCutout();
        }
        COUIErrorEditTextHelper cOUIErrorEditTextHelper = this.mErrorStateHelper;
        if (cOUIErrorEditTextHelper != null) {
            cOUIErrorEditTextHelper.setHintInternal(this.mCOUICollapseTextHelper);
        }
        setContentDescription(charSequence);
    }

    public final void animateToExpansionFraction(float f) {
        if (this.mCOUICollapseTextHelper.getExpansionFraction() == f) {
            return;
        }
        int i = 2;
        if (this.mAnimator == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.mAnimator = valueAnimator;
            valueAnimator.setInterpolator(this.mPathInterpolator1);
            this.mAnimator.setDuration(200L);
            ValueAnimator valueAnimator2 = this.mAnimator;
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(i);
            anonymousClass3.this$0 = this;
            VarHandle.storeStoreFence();
            valueAnimator2.addUpdateListener(anonymousClass3);
        }
        this.mAnimator.setFloatValues(this.mCOUICollapseTextHelper.getExpansionFraction(), f);
        this.mAnimator.start();
    }

    public final void applyBoxAttributes() {
        int i;
        if (this.mBoxBackground == null) {
            return;
        }
        if (this.mBoxBackgroundMode == 2 && this.mFocusedStrokeColor == 0) {
            this.mFocusedStrokeColor = this.mFocusedTextColor.getColorForState(getDrawableState(), this.mFocusedTextColor.getDefaultColor());
        }
        int i2 = this.mStrokeWidth;
        if (i2 > -1 && (i = this.mBoxStrokeColor) != 0) {
            this.mBoxBackground.setStroke(i2, i);
        }
        this.mBoxBackground.setCornerRadii(getCornerRadiiAsArray());
        invalidate();
    }

    public final boolean cutoutEnabled() {
        return this.mHintEnabled && !TextUtils.isEmpty(this.mHint) && (this.mBoxBackground instanceof COUICutoutDrawable);
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        AccessibilityTouchHelper accessibilityTouchHelper;
        if (isDeleteButtonExist() && (accessibilityTouchHelper = this.mTouchHelper) != null && accessibilityTouchHelper.dispatchHoverEvent(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (getMaxLines() < 2 && this.mIsEllipsisEnabled) {
            if (isFocused()) {
                if (this.mIsEllipsis) {
                    setText(this.mInputText);
                    setSelection(this.mClickSelectionPosition >= getSelectionEnd() ? getSelectionEnd() : this.mClickSelectionPosition);
                }
                this.mIsEllipsis = false;
            } else if (this.mTextPaint.measureText(String.valueOf(getText())) > getWidth() && !this.mIsEllipsis) {
                this.mInputText = String.valueOf(getText());
                this.mIsEllipsis = true;
                setText(TextUtils.ellipsize(getText(), this.mTextPaint, getWidth(), TextUtils.TruncateAt.END));
                if (this.mErrorState) {
                    setErrorState(true);
                }
            }
        }
        if (getHintTextColors() != this.mDefaultHintTextColor) {
            updateLabelState(false, false);
        }
        int iSave = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        if (this.mHintEnabled || getText().length() == 0) {
            this.mCOUICollapseTextHelper.draw(canvas);
        } else {
            canvas.drawText(" ", 0.0f, 0.0f, this.mEmptyTextPaint);
        }
        if (this.mBoxBackground != null && this.mBoxBackgroundMode == 2) {
            if (getScrollX() != 0) {
                updateTextInputBoxBounds();
            }
            COUIErrorEditTextHelper cOUIErrorEditTextHelper = this.mErrorStateHelper;
            boolean z = cOUIErrorEditTextHelper.mErrorState;
            GradientDrawable gradientDrawable = this.mBoxBackground;
            if (z) {
                int i = this.mBoxStrokeColor;
                cOUIErrorEditTextHelper.mBoxBackground.setBounds(gradientDrawable.getBounds());
                if (gradientDrawable instanceof COUICutoutDrawable) {
                    cOUIErrorEditTextHelper.mBoxBackground.setCutout(((COUICutoutDrawable) gradientDrawable).getCutout());
                }
                cOUIErrorEditTextHelper.mBoxBackground.setStroke(cOUIErrorEditTextHelper.mStrokeWidth, COUIErrorEditTextHelper.getGradientColor(cOUIErrorEditTextHelper.mHintColorChangeProgress, i, cOUIErrorEditTextHelper.mErrorColor));
                cOUIErrorEditTextHelper.mBoxBackground.draw(canvas);
            } else {
                gradientDrawable.draw(canvas);
            }
        }
        if (this.mBoxBackgroundMode == 1) {
            int height = getHeight();
            this.mFocusedPaint.setAlpha(this.mFocusedAlpha);
            if (isEnabled()) {
                COUIErrorEditTextHelper cOUIErrorEditTextHelper2 = this.mErrorStateHelper;
                if (cOUIErrorEditTextHelper2.mErrorState) {
                    int width = getWidth();
                    int width2 = (int) (this.mDrawXProgress * getWidth());
                    Paint paint = this.mNormalPaint;
                    Paint paint2 = this.mFocusedPaint;
                    cOUIErrorEditTextHelper2.mErrorPaint.setColor(COUIErrorEditTextHelper.getGradientColor(cOUIErrorEditTextHelper2.mHintColorChangeProgress, paint.getColor(), cOUIErrorEditTextHelper2.mErrorColor));
                    float f = height;
                    canvas.drawRect(0.0f, height - cOUIErrorEditTextHelper2.mStrokeWidth, width, f, cOUIErrorEditTextHelper2.mErrorPaint);
                    cOUIErrorEditTextHelper2.mErrorPaint.setColor(COUIErrorEditTextHelper.getGradientColor(cOUIErrorEditTextHelper2.mHintColorChangeProgress, paint2.getColor(), cOUIErrorEditTextHelper2.mErrorColor));
                    canvas.drawRect(0.0f, height - cOUIErrorEditTextHelper2.mStrokeWidth, width2, f, cOUIErrorEditTextHelper2.mErrorPaint);
                } else {
                    if (!this.mJustShowFocusLine) {
                        canvas.drawRect(0.0f, height - this.mStrokeWidth, getWidth(), height, this.mNormalPaint);
                    }
                    if (hasFocus()) {
                        canvas.drawRect(0.0f, height - this.mStrokeWidthFocused, this.mDrawXProgress * getWidth(), height, this.mFocusedPaint);
                    }
                }
            } else if (!this.mJustShowFocusLine) {
                canvas.drawRect(0.0f, height - this.mStrokeWidth, getWidth(), height, this.mDisabledPaint);
            }
        }
        canvas.restoreToCount(iSave);
        super.draw(canvas);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00e2  */
    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void drawableStateChanged() {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.edittext.COUIEditText.drawableStateChanged():void");
    }

    public Rect getBackgroundRect() {
        int i = this.mBoxBackgroundMode;
        if ((i == 1 || i == 2 || i == 3) && getBoxBackground() != null) {
            getBoxBackground().getBounds();
        }
        return null;
    }

    public int getBoxStrokeColor() {
        return this.mFocusedStrokeColor;
    }

    public String getCouiEditTexttNoEllipsisText() {
        return this.mIsEllipsis ? this.mInputText : String.valueOf(getText());
    }

    public int getDeleteButtonLeft() {
        Drawable drawable = this.mDeleteNormal;
        return ((getRight() - getLeft()) - getPaddingRight()) - (drawable != null ? drawable.getIntrinsicWidth() : 0);
    }

    public int getDeleteIconWidth() {
        return this.mDeleteIconWidth;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        if (this.mHintEnabled) {
            return this.mHint;
        }
        return null;
    }

    public int getLabelMarginTop() {
        if (this.mHintEnabled) {
            return (int) (this.mCOUICollapseTextHelper.getCollapsedTextHeight() / 2.0f);
        }
        return 0;
    }

    public OnTextDeletedListener getTextDeleteListener() {
        return null;
    }

    public final boolean isDeleteButtonExist() {
        if (this.mQuickDelete) {
            String string = getText().toString();
            if (!(string == null ? false : TextUtils.isEmpty(string)) && hasFocus()) {
                return true;
            }
        }
        return false;
    }

    public final void onApplyBoxBackgroundMode() {
        int i = this.mBoxBackgroundMode;
        if (i == 0) {
            this.mBoxBackground = null;
        } else if (i == 2 && this.mHintEnabled && !(this.mBoxBackground instanceof COUICutoutDrawable)) {
            this.mBoxBackground = new COUICutoutDrawable();
        } else if (this.mBoxBackground == null) {
            this.mBoxBackground = new GradientDrawable();
        }
        updateTextInputBoxBounds();
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.view.View
    public final void onDetachedFromWindow() {
        AnimatorSet animatorSet;
        super.onDetachedFromWindow();
        COUIErrorEditTextHelper cOUIErrorEditTextHelper = this.mErrorStateHelper;
        if (cOUIErrorEditTextHelper != null && (animatorSet = cOUIErrorEditTextHelper.mErrorTrueAnimatorSet) != null) {
            if (animatorSet.isStarted()) {
                cOUIErrorEditTextHelper.mErrorTrueAnimatorSet.cancel();
            }
            ArrayList<Animator> childAnimations = cOUIErrorEditTextHelper.mErrorTrueAnimatorSet.getChildAnimations();
            int size = childAnimations.size();
            int i = 0;
            while (i < size) {
                Animator animator = childAnimations.get(i);
                i++;
                Animator animator2 = animator;
                if (animator2 instanceof ValueAnimator) {
                    ((ValueAnimator) animator2).removeAllUpdateListeners();
                }
                animator2.removeAllListeners();
            }
            cOUIErrorEditTextHelper.mErrorTrueAnimatorSet.removeAllListeners();
        }
        ValueAnimator valueAnimator = this.mAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.mAnimator.removeAllListeners();
            this.mAnimator.removeAllUpdateListeners();
            this.mAnimator = null;
        }
        ValueAnimator valueAnimator2 = this.mAnimator1;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.mAnimator1.removeAllListeners();
            this.mAnimator1.removeAllUpdateListeners();
            this.mAnimator1 = null;
        }
        ValueAnimator valueAnimator3 = this.mAnimator2;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
            this.mAnimator2.removeAllListeners();
            this.mAnimator2.removeAllUpdateListeners();
            this.mAnimator2 = null;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.mErrorStateHelper.onDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (this.mQuickDelete) {
            updateDeletableStatus(z);
        }
        View.OnFocusChangeListener onFocusChangeListener = this.mEditFocusChangeListener;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(this, z);
        }
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (!this.mQuickDelete || i != 67) {
            return super.onKeyDown(i, keyEvent);
        }
        super.onKeyDown(i, keyEvent);
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.mBoxBackground != null) {
            updateTextInputBoxBounds();
        }
        if (this.mHintEnabled) {
            updateModePadding();
        }
        int compoundPaddingLeft = getCompoundPaddingLeft();
        int width = getWidth() - getCompoundPaddingRight();
        int i5 = this.mBoxBackgroundMode;
        int labelMarginTop = 0;
        if (i5 != 1) {
            if (i5 != 2 && i5 != 3) {
                labelMarginTop = getPaddingTop();
            } else if (getBoxBackground() != null) {
                labelMarginTop = getBoxBackground().getBounds().top - getLabelMarginTop();
            }
        } else if (getBoxBackground() != null) {
            labelMarginTop = getBoxBackground().getBounds().top;
        }
        this.mCOUICollapseTextHelper.setExpandedBounds(compoundPaddingLeft, getCompoundPaddingTop(), width, getHeight() - getCompoundPaddingBottom());
        this.mCOUICollapseTextHelper.setCollapsedBounds(compoundPaddingLeft, labelMarginTop, width, getHeight() - getCompoundPaddingBottom());
        this.mCOUICollapseTextHelper.recalculate();
        if (cutoutEnabled() && !this.mHintExpanded) {
            openCutout();
        }
        COUIErrorEditTextHelper cOUIErrorEditTextHelper = this.mErrorStateHelper;
        COUICutoutDrawable.COUICollapseTextHelper cOUICollapseTextHelper = this.mCOUICollapseTextHelper;
        cOUIErrorEditTextHelper.getClass();
        Rect expandedBounds = cOUICollapseTextHelper.getExpandedBounds();
        Rect collapsedBounds = cOUICollapseTextHelper.getCollapsedBounds();
        COUICutoutDrawable.COUICollapseTextHelper cOUICollapseTextHelper2 = cOUIErrorEditTextHelper.mCOUICollapseTextHelper;
        cOUICollapseTextHelper2.setExpandedBounds(expandedBounds.left, expandedBounds.top, expandedBounds.right, expandedBounds.bottom);
        cOUICollapseTextHelper2.setCollapsedBounds(collapsedBounds.left, collapsedBounds.top, collapsedBounds.right, collapsedBounds.bottom);
        cOUICollapseTextHelper2.recalculate();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        String str;
        if (getMaxLines() < 2 && this.mIsEllipsisEnabled && (parcelable instanceof COUISavedState) && (str = ((COUISavedState) parcelable).mText) != null) {
            setText(str);
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (getMaxLines() >= 2 || !this.mIsEllipsisEnabled || isFocused()) {
            return parcelableOnSaveInstanceState;
        }
        COUISavedState cOUISavedState = new COUISavedState(parcelableOnSaveInstanceState);
        cOUISavedState.mText = getCouiEditTexttNoEllipsisText();
        return cOUISavedState;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.mShowDeleteIcon && this.mQuickDelete && !TextUtils.isEmpty(getText()) && hasFocus()) {
            Rect rect = new Rect();
            int compoundPaddingLeft = getLayoutDirection() == 1 ? (getCompoundPaddingLeft() - this.mDeleteIconWidth) - getCompoundDrawablePadding() : (getWidth() - getCompoundPaddingRight()) + getCompoundDrawablePadding();
            int i = this.mDeleteIconWidth + compoundPaddingLeft;
            int compoundPaddingTop = getCompoundPaddingTop() + ((((getHeight() - getCompoundPaddingTop()) - getCompoundPaddingBottom()) - this.mDeleteIconWidth) / 2);
            rect.set(compoundPaddingLeft, compoundPaddingTop, i, this.mDeleteIconWidth + compoundPaddingTop);
            boolean zContains = rect.contains((int) motionEvent.getX(), (int) motionEvent.getY());
            if (this.mDeletable && zContains) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    this.mShouldHandleDelete = true;
                    return true;
                }
                if (action != 1) {
                    if (action == 2 && this.mShouldHandleDelete) {
                        return true;
                    }
                } else if (this.mShouldHandleDelete) {
                    Editable text = getText();
                    text.delete(0, text.length());
                    this.mShouldHandleDelete = false;
                    return true;
                }
            }
        }
        View.OnTouchListener onTouchListener = this.mCustomEditTextTouchListener;
        if (onTouchListener != null) {
            onTouchListener.onTouch(this, motionEvent);
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        this.mClickSelectionPosition = getSelectionEnd();
        return zOnTouchEvent;
    }

    public final void openCutout() {
        float fMeasureText;
        float f;
        float f2;
        if (cutoutEnabled()) {
            RectF rectF = this.mTmpRectF;
            COUICutoutDrawable.COUICollapseTextHelper cOUICollapseTextHelper = this.mCOUICollapseTextHelper;
            boolean z = cOUICollapseTextHelper.mView.getLayoutDirection() == 1;
            Rect rect = cOUICollapseTextHelper.mCollapsedBounds;
            float fMeasureText2 = 0.0f;
            if (z) {
                float f3 = rect.right;
                if (cOUICollapseTextHelper.mText == null) {
                    fMeasureText = 0.0f;
                } else {
                    cOUICollapseTextHelper.mTmpPaint.setTextSize(cOUICollapseTextHelper.mCollapsedTextSize);
                    TextPaint textPaint = cOUICollapseTextHelper.mTmpPaint;
                    CharSequence charSequence = cOUICollapseTextHelper.mText;
                    fMeasureText = textPaint.measureText(charSequence, 0, charSequence.length());
                }
                f = f3 - fMeasureText;
            } else {
                f = rect.left;
            }
            rectF.left = f;
            Rect rect2 = cOUICollapseTextHelper.mCollapsedBounds;
            rectF.top = rect2.top;
            if (z) {
                f2 = rect2.right;
            } else {
                if (cOUICollapseTextHelper.mText != null) {
                    cOUICollapseTextHelper.mTmpPaint.setTextSize(cOUICollapseTextHelper.mCollapsedTextSize);
                    TextPaint textPaint2 = cOUICollapseTextHelper.mTmpPaint;
                    CharSequence charSequence2 = cOUICollapseTextHelper.mText;
                    fMeasureText2 = textPaint2.measureText(charSequence2, 0, charSequence2.length());
                }
                f2 = fMeasureText2 + f;
            }
            rectF.right = f2;
            float collapsedTextHeight = cOUICollapseTextHelper.getCollapsedTextHeight() + cOUICollapseTextHelper.mCollapsedBounds.top;
            float f4 = rectF.left;
            float f5 = this.mLabelCutoutPadding;
            rectF.left = f4 - f5;
            rectF.top -= f5;
            rectF.right += f5;
            rectF.bottom = collapsedTextHeight + f5;
            ((COUICutoutDrawable) this.mBoxBackground).setCutout(rectF);
        }
    }

    public void setBoxBackgroundMode(int i) {
        if (i == this.mBoxBackgroundMode) {
            return;
        }
        this.mBoxBackgroundMode = i;
        onApplyBoxBackgroundMode();
    }

    public void setBoxStrokeColor(int i) {
        if (this.mFocusedStrokeColor != i) {
            this.mFocusedStrokeColor = i;
            this.mFocusedPaint.setColor(i);
            updateTextInputBoxState();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        if (drawable3 != null) {
            drawable3.getBounds().width();
        }
    }

    public void setCouiEditTexttNoEllipsisText(String str) {
        this.mInputText = str;
        setText(str);
    }

    public void setCustomEditTextOnTouchListener(View.OnTouchListener onTouchListener) {
        this.mCustomEditTextTouchListener = onTouchListener;
    }

    public void setDefaultStrokeColor(int i) {
        if (this.mDefaultStrokeColor != i) {
            this.mDefaultStrokeColor = i;
            this.mNormalPaint.setColor(i);
            updateTextInputBoxState();
        }
    }

    public void setDisabledStrokeColor(int i) {
        if (this.mDisabledColor != i) {
            this.mDisabledColor = i;
            this.mDisabledPaint.setColor(i);
            updateTextInputBoxState();
        }
    }

    public void setEditFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.mEditFocusChangeListener = onFocusChangeListener;
    }

    public void setEditTextColor(int i) {
        setTextColor(i);
        this.mErrorStateHelper.setOriginalTextColors(getTextColors());
    }

    public void setEditTextDeleteIconNormal(Drawable drawable) {
        if (drawable != null) {
            this.mDeleteNormal = drawable;
            this.mDeleteIconWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = this.mDeleteNormal.getIntrinsicHeight();
            this.mDeleteIconHeight = intrinsicHeight;
            this.mDeleteNormal.setBounds(0, 0, this.mDeleteIconWidth, intrinsicHeight);
            invalidate();
        }
    }

    public void setEditTextDeleteIconPressed(Drawable drawable) {
        if (drawable != null) {
            this.mDeletePressed = drawable;
            drawable.setBounds(0, 0, this.mDeleteIconWidth, this.mDeleteIconHeight);
            invalidate();
        }
    }

    public void setEditTextErrorColor(int i) {
        if (i != this.mErrorColor) {
            this.mErrorColor = i;
            this.mErrorStateHelper.setErrorColor(i);
            invalidate();
        }
    }

    public void setErrorState(boolean z) {
        this.mErrorState = z;
        this.mErrorStateHelper.setErrorState(z);
    }

    public void setFastDeletable(boolean z) {
        if (this.mQuickDelete != z) {
            this.mQuickDelete = z;
            if (z && this.mCOUITextWatcher == null) {
                COUITextWatcher cOUITextWatcher = new COUITextWatcher();
                cOUITextWatcher.this$0 = this;
                VarHandle.storeStoreFence();
                this.mCOUITextWatcher = cOUITextWatcher;
                addTextChangedListener(cOUITextWatcher);
            }
        }
    }

    public void setHintEnabled(boolean z) {
        if (z != this.mHintEnabled) {
            this.mHintEnabled = z;
            if (!z) {
                if (!TextUtils.isEmpty(this.mHint) && TextUtils.isEmpty(getHint())) {
                    setHint(this.mHint);
                }
                setHintInternal(null);
                return;
            }
            CharSequence hint = getHint();
            if (TextUtils.isEmpty(hint)) {
                return;
            }
            if (TextUtils.isEmpty(this.mHint)) {
                setTopHint(hint);
            }
            setHint((CharSequence) null);
        }
    }

    public void setInputConnectionListener(InputConnectionListener inputConnectionListener) {
    }

    public void setIsEllipsisEnabled(boolean z) {
        this.mIsEllipsisEnabled = z;
    }

    public void setJustShowFocusLine(boolean z) {
        this.mJustShowFocusLine = z;
    }

    public void setOnTextDeletedListener(OnTextDeletedListener onTextDeletedListener) {
    }

    public void setShowDeleteIcon(boolean z) {
        this.mShowDeleteIcon = z;
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        Selection.setSelection(getText(), length());
    }

    public void setTextDeletedListener(OnPasswordDeletedListener onPasswordDeletedListener) {
    }

    public void setTopHint(CharSequence charSequence) {
        setHintInternal(charSequence);
    }

    public void setmHintAnimationEnabled(boolean z) {
        this.mHintAnimationEnabled = z;
    }

    public final void updateDeletableStatus(boolean z) {
        if (TextUtils.isEmpty(getText().toString())) {
            if ((getGravity() & 7) == 1) {
                setPaddingRelative(0, getPaddingTop(), getPaddingEnd(), getPaddingBottom());
            }
            if (this.mDeletable) {
                setCompoundDrawablesRelative(null, null, null, null);
            } else {
                post(this.mCancelDeleteIcon);
            }
            this.mDeletable = false;
            return;
        }
        if (!z) {
            if (this.mDeletable) {
                if ((getGravity() & 7) == 1) {
                    setPaddingRelative(0, getPaddingTop(), getPaddingEnd(), getPaddingBottom());
                }
                post(this.mCancelDeleteIcon);
                this.mDeletable = false;
                return;
            }
            return;
        }
        if (this.mDeleteNormal == null || this.mDeletable) {
            return;
        }
        if ((getGravity() & 7) == 1) {
            setPaddingRelative(getCompoundDrawablePadding() + this.mDeleteIconWidth, getPaddingTop(), getPaddingEnd(), getPaddingBottom());
        }
        if (this.mQuickDelete && this.mShowDeleteIcon) {
            post(this.mSetDeleteIcon);
        }
        this.mDeletable = true;
    }

    public final void updateLabelState(boolean z, boolean z2) {
        COUICutoutDrawable.COUICollapseTextHelper cOUICollapseTextHelper;
        ColorStateList colorStateList;
        boolean zIsEnabled = isEnabled();
        boolean zIsEmpty = TextUtils.isEmpty(getText());
        if (this.mDefaultHintTextColor != null) {
            this.mDefaultHintTextColor = getHintTextColors();
            COUICutoutDrawable.COUICollapseTextHelper cOUICollapseTextHelper2 = this.mCOUICollapseTextHelper;
            if (cOUICollapseTextHelper2 != null) {
                cOUICollapseTextHelper2.setCollapsedTextColor(this.mFocusedTextColor);
                this.mCOUICollapseTextHelper.setExpandedTextColor(this.mDefaultHintTextColor);
            }
        }
        COUICutoutDrawable.COUICollapseTextHelper cOUICollapseTextHelper3 = this.mCOUICollapseTextHelper;
        if (cOUICollapseTextHelper3 != null) {
            if (!zIsEnabled) {
                cOUICollapseTextHelper3.setCollapsedTextColor(ColorStateList.valueOf(this.mDisabledColor));
                this.mCOUICollapseTextHelper.setExpandedTextColor(ColorStateList.valueOf(this.mDisabledColor));
            } else if (hasFocus() && (colorStateList = this.mFocusedTextColor) != null) {
                this.mCOUICollapseTextHelper.setCollapsedTextColor(colorStateList);
            }
        }
        if (!zIsEmpty || (isEnabled() && hasFocus())) {
            if (z2 || this.mHintExpanded) {
                ValueAnimator valueAnimator = this.mAnimator;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.mAnimator.cancel();
                }
                if (z && this.mHintAnimationEnabled) {
                    animateToExpansionFraction(1.0f);
                } else {
                    this.mCOUICollapseTextHelper.setExpansionFraction(1.0f);
                }
                this.mHintExpanded = false;
                if (cutoutEnabled()) {
                    openCutout();
                }
            }
        } else if ((z2 || !this.mHintExpanded) && this.mHintEnabled) {
            if (this.mBoxBackground != null) {
                Log.d("COUIEditText", "mBoxBackground: " + this.mBoxBackground.getBounds());
            }
            ValueAnimator valueAnimator2 = this.mAnimator;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.mAnimator.cancel();
            }
            if (z && this.mHintAnimationEnabled) {
                animateToExpansionFraction(0.0f);
            } else {
                this.mCOUICollapseTextHelper.setExpansionFraction(0.0f);
            }
            if (cutoutEnabled() && !((COUICutoutDrawable) this.mBoxBackground).mCutoutBounds.isEmpty() && cutoutEnabled()) {
                ((COUICutoutDrawable) this.mBoxBackground).setCutout(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.mHintExpanded = true;
        }
        COUIErrorEditTextHelper cOUIErrorEditTextHelper = this.mErrorStateHelper;
        if (cOUIErrorEditTextHelper == null || (cOUICollapseTextHelper = this.mCOUICollapseTextHelper) == null) {
            return;
        }
        cOUIErrorEditTextHelper.mCollapsedTextColor = cOUICollapseTextHelper.getCollapsedTextColor();
        cOUIErrorEditTextHelper.mExpandedTextColor = cOUICollapseTextHelper.getExpandedTextColor();
        COUICutoutDrawable.COUICollapseTextHelper cOUICollapseTextHelper4 = cOUIErrorEditTextHelper.mCOUICollapseTextHelper;
        cOUICollapseTextHelper4.setCollapsedTextColor(cOUIErrorEditTextHelper.mCollapsedTextColor);
        cOUICollapseTextHelper4.setExpandedTextColor(cOUIErrorEditTextHelper.mExpandedTextColor);
    }

    public final void updateModePadding() {
        int modePaddingTop = getModePaddingTop();
        int paddingRight = getLayoutDirection() == 1 ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = getLayoutDirection() == 1 ? getPaddingLeft() : getPaddingRight();
        int paddingBottom = getPaddingBottom();
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        setPaddingRelative(paddingRight, modePaddingTop, paddingLeft, paddingBottom);
    }

    public final void updateTextInputBoxBounds() {
        if (this.mBoxBackgroundMode == 0 || this.mBoxBackground == null || getRight() == 0) {
            return;
        }
        this.mBoxBackground.setBounds(0, getBoundsTop(), getWidth(), getHeight());
        applyBoxAttributes();
    }

    public final void updateTextInputBoxState() {
        int i;
        if (this.mBoxBackground == null || (i = this.mBoxBackgroundMode) == 0 || i != 2) {
            return;
        }
        if (!isEnabled()) {
            this.mBoxStrokeColor = this.mDisabledColor;
        } else if (hasFocus()) {
            this.mBoxStrokeColor = this.mFocusedStrokeColor;
        } else {
            this.mBoxStrokeColor = this.mDefaultStrokeColor;
        }
        applyBoxAttributes();
    }

    public COUIEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, android.R.attr.editTextStyle);
    }

    public COUIEditText(Context context) {
        this(context, null);
    }
}
