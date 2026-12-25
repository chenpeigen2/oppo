package com.coui.appcompat.edittext;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Editable;
import android.text.Layout;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;
import android.view.animation.Interpolator;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.edittext.COUICutoutDrawable;
import com.coui.appcompat.edittext.COUIInputView;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class COUIErrorEditTextHelper {
    public static final Rect tmpRect = new Rect();
    public boolean mAnimating;
    public COUICutoutDrawable mBoxBackground;
    public COUICutoutDrawable.COUICollapseTextHelper mCOUICollapseTextHelper;
    public ColorStateList mCollapsedTextColor;
    public COUIEditText mEditText;
    public int mErrorColor;
    public Paint mErrorPaint;
    public boolean mErrorState;
    public AnimatorSet mErrorTrueAnimatorSet;
    public ColorStateList mExpandedTextColor;
    public float mHintColorChangeProgress;
    public boolean mIsFocusedAtAnimateBeginning;
    public ArrayList mOnErrorStateChangedListeners;
    public int mOriginalHighlightColor;
    public ColorStateList mOriginalTextColors;
    public float mSelectionMaskAlpha;
    public Paint mSelectionMaskPaint;
    public float mSingleCOUIEditTextHeight;
    public int mStrokeWidth;
    public float mTextShakeOffset;
    public float mTextWidth;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.edittext.COUIErrorEditTextHelper$1, reason: invalid class name */
    public final class AnonymousClass1 implements TextWatcher {
        public /* synthetic */ COUIErrorEditTextHelper this$0;

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            this.this$0.setErrorState(false, false, false);
            Editable text = this.this$0.mEditText.getText();
            int length = text.length();
            COUIErrorEditTextHelper cOUIErrorEditTextHelper = this.this$0;
            cOUIErrorEditTextHelper.mTextWidth = cOUIErrorEditTextHelper.mEditText.getPaint().measureText(text, 0, length);
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            COUIErrorEditTextHelper cOUIErrorEditTextHelper = this.this$0;
            if (cOUIErrorEditTextHelper.mSingleCOUIEditTextHeight <= 0.0f) {
                cOUIErrorEditTextHelper.mSingleCOUIEditTextHeight = cOUIErrorEditTextHelper.mEditText.getHeight();
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.edittext.COUIErrorEditTextHelper$2, reason: invalid class name */
    public final class AnonymousClass2 implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ COUIErrorEditTextHelper this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.mHintColorChangeProgress = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    break;
                case 1:
                    COUIErrorEditTextHelper cOUIErrorEditTextHelper = this.this$0;
                    if (cOUIErrorEditTextHelper.mIsFocusedAtAnimateBeginning) {
                        cOUIErrorEditTextHelper.mTextShakeOffset = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    }
                    this.this$0.mEditText.invalidate();
                    break;
                default:
                    COUIErrorEditTextHelper cOUIErrorEditTextHelper2 = this.this$0;
                    if (cOUIErrorEditTextHelper2.mIsFocusedAtAnimateBeginning) {
                        cOUIErrorEditTextHelper2.mSelectionMaskAlpha = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        break;
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.edittext.COUIErrorEditTextHelper$5, reason: invalid class name */
    public final class AnonymousClass5 implements Animator.AnimatorListener {
        public /* synthetic */ COUIErrorEditTextHelper this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.coui.appcompat.edittext.COUIErrorEditTextHelper$5$1, reason: invalid class name */
        public final class AnonymousClass1 implements Runnable {
            public /* synthetic */ AnonymousClass5 this$1;

            @Override // java.lang.Runnable
            public final void run() {
                this.this$1.this$0.mSingleCOUIEditTextHeight = r1.mEditText.getHeight();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            this.this$0.setErrorStateEnd(true, true, true);
            COUIErrorEditTextHelper cOUIErrorEditTextHelper = this.this$0;
            if (cOUIErrorEditTextHelper.mOnErrorStateChangedListeners != null) {
                for (int i = 0; i < cOUIErrorEditTextHelper.mOnErrorStateChangedListeners.size(); i++) {
                    ((COUIInputView.AnonymousClass3) cOUIErrorEditTextHelper.mOnErrorStateChangedListeners.get(i)).getClass();
                }
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            COUIEditText cOUIEditText = this.this$0.mEditText;
            cOUIEditText.setSelection(cOUIEditText.length());
            COUIErrorEditTextHelper cOUIErrorEditTextHelper = this.this$0;
            if (cOUIErrorEditTextHelper.mSingleCOUIEditTextHeight <= 0.0f) {
                COUIEditText cOUIEditText2 = cOUIErrorEditTextHelper.mEditText;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$1 = this;
                VarHandle.storeStoreFence();
                cOUIEditText2.post(anonymousClass1);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ShakeInterpolator implements Interpolator {
        public static final int[] DURATIONS;
        public static final float[] OFFSETS = {0.0f, -1.0f, 0.5f, -0.5f, 0.0f};
        public static final float[] progresses;
        public COUIEaseInterpolator mBetweenInterpolator;

        static {
            int[] iArr = {83, 133, 117, 117};
            DURATIONS = iArr;
            progresses = new float[iArr.length + 1];
            int i = 0;
            int i2 = 0;
            while (true) {
                int[] iArr2 = DURATIONS;
                if (i >= iArr2.length) {
                    return;
                }
                i2 += iArr2[i];
                i++;
                progresses[i] = i2 / 450.0f;
            }
        }

        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            int i = 1;
            while (true) {
                float[] fArr = progresses;
                if (i >= fArr.length) {
                    return 0.0f;
                }
                float f2 = fArr[i];
                if (f <= f2) {
                    int i2 = i - 1;
                    float f3 = fArr[i2];
                    float interpolation = this.mBetweenInterpolator.getInterpolation((f - f3) / (f2 - f3));
                    float[] fArr2 = OFFSETS;
                    return (fArr2[i] * interpolation) + ((1.0f - interpolation) * fArr2[i2]);
                }
                i++;
            }
        }
    }

    private Layout.Alignment getAlignment() {
        COUIEditText cOUIEditText = this.mEditText;
        switch (cOUIEditText.getTextAlignment()) {
            case 1:
                int gravity = cOUIEditText.getGravity() & 8388615;
                if (gravity == 1) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                if (gravity == 3) {
                    return isRtlMode() ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
                }
                if (gravity == 5) {
                    return isRtlMode() ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
                }
                if (gravity != 8388611 && gravity == 8388613) {
                    return Layout.Alignment.ALIGN_OPPOSITE;
                }
                return Layout.Alignment.ALIGN_NORMAL;
            case 2:
                return Layout.Alignment.ALIGN_NORMAL;
            case 3:
                return Layout.Alignment.ALIGN_OPPOSITE;
            case 4:
                return Layout.Alignment.ALIGN_CENTER;
            case 5:
                return Layout.Alignment.ALIGN_NORMAL;
            case 6:
                return Layout.Alignment.ALIGN_OPPOSITE;
            default:
                return Layout.Alignment.ALIGN_NORMAL;
        }
    }

    private CharSequence getFullText() {
        COUIEditText cOUIEditText = this.mEditText;
        return ((cOUIEditText.getInputType() & 128) == 128 || (cOUIEditText.getInputType() & 16) == 16) ? getMaskChars() : cOUIEditText.getText();
    }

    public static int getGradientColor(float f, int i, int i2) {
        if (f <= 0.0f) {
            return i;
        }
        if (f >= 1.0f) {
            return i2;
        }
        float f2 = 1.0f - f;
        int iAlpha = (int) ((Color.alpha(i2) * f) + (Color.alpha(i) * f2));
        int iRed = (int) ((Color.red(i2) * f) + (Color.red(i) * f2));
        int iGreen = (int) ((Color.green(i2) * f) + (Color.green(i) * f2));
        int iBlue = (int) ((Color.blue(i2) * f) + (Color.blue(i) * f2));
        if (iAlpha > 255) {
            iAlpha = 255;
        }
        if (iRed > 255) {
            iRed = 255;
        }
        if (iGreen > 255) {
            iGreen = 255;
        }
        if (iBlue > 255) {
            iBlue = 255;
        }
        return Color.argb(iAlpha, iRed, iGreen, iBlue);
    }

    private CharSequence getMaskChars() {
        COUIEditText cOUIEditText = this.mEditText;
        TransformationMethod transformationMethod = cOUIEditText.getTransformationMethod();
        return transformationMethod != null ? transformationMethod.getTransformation(cOUIEditText.getText(), cOUIEditText) : cOUIEditText.getText();
    }

    public final boolean isRtlMode() {
        return this.mEditText.getLayoutDirection() == 1;
    }

    public final void onDraw(Canvas canvas) {
        Layout.Alignment alignment;
        float f;
        float f2;
        COUIEditText cOUIEditText = this.mEditText;
        if (this.mAnimating && this.mErrorState) {
            int iSave = canvas.save();
            boolean zIsRtlMode = isRtlMode();
            float f3 = this.mTextShakeOffset;
            if (zIsRtlMode) {
                canvas.translate(-f3, 0.0f);
            } else {
                canvas.translate(f3, 0.0f);
            }
            int compoundPaddingStart = cOUIEditText.getCompoundPaddingStart();
            int compoundPaddingEnd = cOUIEditText.getCompoundPaddingEnd();
            int width = cOUIEditText.getWidth() - compoundPaddingEnd;
            float x = cOUIEditText.getX() + width + cOUIEditText.getScrollX();
            float f4 = width - compoundPaddingStart;
            float scrollX = (this.mTextWidth - cOUIEditText.getScrollX()) - f4;
            cOUIEditText.getLineBounds(0, tmpRect);
            int iSave2 = canvas.save();
            if (isRtlMode()) {
                canvas.translate(compoundPaddingEnd, r12.top);
            } else {
                canvas.translate(compoundPaddingStart, r12.top);
            }
            int iSave3 = canvas.save();
            if (cOUIEditText.getBottom() - cOUIEditText.getTop() == this.mSingleCOUIEditTextHeight && this.mTextWidth > f4) {
                if (isRtlMode()) {
                    canvas.clipRect(cOUIEditText.getScrollX() + r9, 0.0f, cOUIEditText.getScrollX(), this.mSingleCOUIEditTextHeight);
                } else {
                    canvas.translate(-scrollX, 0.0f);
                    canvas.clipRect(cOUIEditText.getScrollX(), 0.0f, x, this.mSingleCOUIEditTextHeight);
                }
            }
            Layout layout = cOUIEditText.getLayout();
            layout.getPaint().setColor(this.mOriginalTextColors.getDefaultColor());
            layout.draw(canvas);
            canvas.restoreToCount(iSave3);
            canvas.restoreToCount(iSave2);
            Layout.Alignment alignment2 = getAlignment();
            this.mSelectionMaskPaint.setColor(Color.argb((int) (this.mSelectionMaskAlpha * 255.0f), Color.red(this.mErrorColor), Color.green(this.mErrorColor), Color.blue(this.mErrorColor)));
            Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
            if ((alignment2 != alignment3 || isRtlMode()) && (!(alignment2 == (alignment = Layout.Alignment.ALIGN_OPPOSITE) && isRtlMode()) && (!(alignment2 == alignment3 && isRtlMode()) && (alignment2 != alignment || isRtlMode())))) {
                float f5 = ((compoundPaddingStart + r7) - compoundPaddingEnd) / 2.0f;
                float f6 = this.mTextWidth;
                f = f5 - (f6 / 2.0f);
                f2 = f + f6;
            } else {
                f = compoundPaddingStart;
                f2 = f;
            }
            canvas.drawRect(f, r12.top, f2, r12.bottom, this.mSelectionMaskPaint);
            canvas.restoreToCount(iSave);
        }
    }

    public void setErrorColor(int i) {
        this.mErrorColor = i;
    }

    public final void setErrorState(boolean z, boolean z2, boolean z3) {
        COUIEditText cOUIEditText = this.mEditText;
        if (this.mErrorState == z) {
            return;
        }
        this.mErrorState = z;
        if (this.mOnErrorStateChangedListeners != null) {
            for (int i = 0; i < this.mOnErrorStateChangedListeners.size(); i++) {
                COUIInputView cOUIInputView = ((COUIInputView.AnonymousClass3) this.mOnErrorStateChangedListeners.get(i)).this$0;
                cOUIInputView.mEditText.setSelectAllOnFocus(z);
                if (z) {
                    ValueAnimator valueAnimator = cOUIInputView.mHideErrorTextAnimator;
                    if (valueAnimator != null && valueAnimator.isRunning()) {
                        cOUIInputView.mHideErrorTextAnimator.cancel();
                    }
                    cOUIInputView.mErrorText.setVisibility(0);
                    if (cOUIInputView.mShowErrorTextAnimator == null) {
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        cOUIInputView.mShowErrorTextAnimator = valueAnimatorOfFloat;
                        valueAnimatorOfFloat.setDuration(217L).setInterpolator(cOUIInputView.mPathInterpolator);
                        ValueAnimator valueAnimator2 = cOUIInputView.mShowErrorTextAnimator;
                        COUIInputView.AnonymousClass8 anonymousClass8 = new COUIInputView.AnonymousClass8(0);
                        anonymousClass8.this$0 = cOUIInputView;
                        VarHandle.storeStoreFence();
                        valueAnimator2.addUpdateListener(anonymousClass8);
                    }
                    if (cOUIInputView.mShowErrorTextAnimator.isStarted()) {
                        cOUIInputView.mShowErrorTextAnimator.cancel();
                    }
                    cOUIInputView.mShowErrorTextAnimator.start();
                } else {
                    ValueAnimator valueAnimator3 = cOUIInputView.mShowErrorTextAnimator;
                    if (valueAnimator3 != null && valueAnimator3.isRunning()) {
                        cOUIInputView.mShowErrorTextAnimator.cancel();
                    }
                    if (cOUIInputView.mHideErrorTextAnimator == null) {
                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
                        cOUIInputView.mHideErrorTextAnimator = valueAnimatorOfFloat2;
                        valueAnimatorOfFloat2.setDuration(283L).setInterpolator(cOUIInputView.mPathInterpolator);
                        ValueAnimator valueAnimator4 = cOUIInputView.mHideErrorTextAnimator;
                        COUIInputView.AnonymousClass8 anonymousClass82 = new COUIInputView.AnonymousClass8(1);
                        anonymousClass82.this$0 = cOUIInputView;
                        VarHandle.storeStoreFence();
                        valueAnimator4.addUpdateListener(anonymousClass82);
                        cOUIInputView.mHideErrorTextAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.edittext.COUIInputView.10
                            public AnonymousClass10() {
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animator) {
                                COUIInputView.this.mErrorText.setVisibility(8);
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                COUIInputView.this.mErrorText.setVisibility(8);
                            }
                        });
                    }
                    if (cOUIInputView.mHideErrorTextAnimator.isStarted()) {
                        cOUIInputView.mHideErrorTextAnimator.cancel();
                    }
                    cOUIInputView.mHideErrorTextAnimator.start();
                }
            }
        }
        if (!z2) {
            if (!z) {
                setErrorStateEnd(false, false, z3);
                return;
            }
            this.mHintColorChangeProgress = 1.0f;
            this.mTextShakeOffset = 0.0f;
            this.mSelectionMaskAlpha = 0.0f;
            setErrorStateEnd(true, false, z3);
            return;
        }
        AnimatorSet animatorSet = this.mErrorTrueAnimatorSet;
        if (!z) {
            if (animatorSet.isStarted()) {
                this.mErrorTrueAnimatorSet.cancel();
            }
            setErrorStateEnd(false, false, z3);
            return;
        }
        if (animatorSet.isStarted()) {
            this.mErrorTrueAnimatorSet.cancel();
        }
        cOUIEditText.setTextColor(0);
        cOUIEditText.setHighlightColor(0);
        this.mHintColorChangeProgress = 0.0f;
        this.mTextShakeOffset = 0.0f;
        this.mSelectionMaskAlpha = 0.0f;
        this.mAnimating = true;
        this.mIsFocusedAtAnimateBeginning = cOUIEditText.isFocused();
        this.mErrorTrueAnimatorSet.start();
    }

    public final void setErrorStateEnd(boolean z, boolean z2, boolean z3) {
        COUIEditText cOUIEditText = this.mEditText;
        this.mAnimating = false;
        if (!z) {
            cOUIEditText.setTextColor(this.mOriginalTextColors);
            cOUIEditText.setHighlightColor(this.mOriginalHighlightColor);
            return;
        }
        if (z2) {
            cOUIEditText.setTextColor(this.mOriginalTextColors);
        }
        cOUIEditText.setHighlightColor(Color.argb(76, Color.red(this.mErrorColor), Color.green(this.mErrorColor), Color.blue(this.mErrorColor)));
        if (z3) {
            cOUIEditText.setSelection(0, cOUIEditText.getText().length());
        }
    }

    public void setHintInternal(COUICutoutDrawable.COUICollapseTextHelper cOUICollapseTextHelper) {
        this.mCOUICollapseTextHelper.setText(cOUICollapseTextHelper.getText());
    }

    public void setOriginalTextColors(ColorStateList colorStateList) {
        this.mOriginalTextColors = colorStateList;
    }

    public void setErrorState(boolean z) {
        setErrorState(z, true, true);
    }
}
