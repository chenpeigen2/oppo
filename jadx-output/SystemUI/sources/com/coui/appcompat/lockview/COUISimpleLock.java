package com.coui.appcompat.lockview;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.PathInterpolator;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.android.systemui.R;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.COUILinearInterpolator;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.uiutil.UIUtil;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppInfo;
import com.support.lockview.R$styleable;
import java.util.LinkedList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class COUISimpleLock extends View {
    private static final float CIRCLE_MAX_SCALE = 1.2f;
    public static final int DEFAULTTYPE = 0;
    private static final int FOURCIRCLE = 4;
    private static final int FOURINTERVAL = 3;
    private static final float GLOW_FADE_IN_END = 0.4f;
    private static final float GLOW_FADE_IN_START = 0.0f;
    private static final float GLOW_FADE_OUT_PROGRESS = 15.0f;
    private static final float GLOW_FADE_OUT_START = 1.0f;
    private static final float GLOW_MULTIPLIER = 2.0f;
    private static final int MAX_OPACITY = 255;
    private static final int SIXCIRCLE = 6;
    public static final int SIXCIRCLETYPE = 1;
    private static final int SIXINTERVAL = 5;
    private static final float SPRING_BOUNCE = 0.5f;
    private static final float SPRING_RESPONSE = 0.35f;
    private static final String TAG = "COUISimpleLock";
    private final int ADD_ANIMATION;
    private final int CLEAR_ALL_ANIMATION;
    private final float[] DELAY_FOUR;
    private final float[] DELAY_SIX;
    private final int DELETE_ANIMATION;
    private final int DRAW_ALL_ANIMATION;
    private final int FAILED_ANIMATION;
    private final int FALL_HEIGHT;
    private final int FALL_SPEED;
    private final int MORPHING_FILLED_TO_OUTLINED_TIME;
    private final int MORPHING_OUTLINED_TO_FILLED_TIME;
    private final int SHAKE_AND_FALL_TIME;
    private final float[] SHAKE_X_POINT;
    private int animationMode;
    private boolean fail_lastDraw;
    private boolean fto_lastDraw;
    private boolean isFingerprintMode;
    private ValueAnimator mAddAnimator;
    private float[] mAnimaProgresses;
    private float mCircleScale;
    private FloatPropertyCompat[] mCircleScaleTransitions;
    private float[] mCircleScales;
    private int mCodeImageStart;
    public int mCodeNumber;
    private int mContentHeight;
    private int mContentWidth;
    private Context mContext;
    private float mCurValue;
    private String mDecription;
    private ValueAnimator mDeleteAnimator;
    private PathInterpolator mDeleteAnimatorInterpolator;
    private COUISpringAnimation[] mDotSpringAnimations;
    private boolean mDrawFailedAnimation;
    private Drawable mDrawable;
    private int mDrawableHeight;
    private int mDrawableWidth;
    private Animator mFailedAnimator;
    private Drawable mFilledRectangleDrawable;
    private int mGlowBoundsOffset;
    private Drawable mGlowEffectDrawable;
    private boolean mGlowFadeInStarted;
    private boolean mGlowFadeOutStarted;
    private int mGlowOpacity;
    private int[] mGlowOpacitys;
    private ValueAnimator mGlowProgressAnimator;
    private ValueAnimator[] mGlowProgressAnimators;
    private float mGlowScale;
    private float[] mGlowScales;
    private int[] mInitialGlowOpacitys;
    private float[] mInitialGlowScales;
    private boolean[] mIsInputAnimation;
    private boolean mIsLinearMotorVersion;
    private boolean mIsVibrator;
    private float[] mLastValues;
    private float mMinimumVisibleChange;
    private LinkedList<String> mNumberStrList;
    private int mOpacity;
    private int mOpacityMultiplier;
    private int[] mOpacitys;
    private Drawable mOutlinedRectangleDrawable;
    private float mPreValue;
    private int mRectangleNum;
    private int mRectanglePadding;
    private int mRectangleType;
    private int mRectanglesNumber;
    private int mRectanglesWidth;
    private float mScaleX;
    private float mScaleY;
    private COUISpringAnimation mSpringAddAnimator;
    private int mStyle;
    private SimpleLockTouchHelper mTouchHelper;
    private float mTransitionX;
    private float mTransitionY;
    private boolean otf_lastDraw;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class SimpleLockTouchHelper extends ExploreByTouchHelper {
        private Rect mTempRect;

        public SimpleLockTouchHelper(View view) {
            super(view);
            this.mTempRect = new Rect();
        }

        public CharSequence getItemDescription(int i) {
            if (COUISimpleLock.this.mDecription == null || COUISimpleLock.this.mNumberStrList == null) {
                return SimpleLockTouchHelper.class.getSimpleName();
            }
            COUISimpleLock cOUISimpleLock = COUISimpleLock.this;
            cOUISimpleLock.mDecription = cOUISimpleLock.mDecription.replace('y', String.valueOf(COUISimpleLock.this.mRectangleNum).charAt(0));
            return COUISimpleLock.this.mDecription.replace('x', String.valueOf(COUISimpleLock.this.mNumberStrList.size()).charAt(0));
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public int getVirtualViewAt(float f, float f2) {
            return (f < 0.0f || f > ((float) COUISimpleLock.this.mContentWidth) || f2 < 0.0f || f2 > ((float) COUISimpleLock.this.mDrawableHeight)) ? -2 : 0;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void getVisibleVirtualViews(List<Integer> list) {
            list.add(0);
        }

        public boolean onItemClicked(int i) {
            sendEventForVirtualView(i, 1);
            return false;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public boolean onPerformActionForVirtualView(int i, int i2, Bundle bundle) {
            if (i2 != 16) {
                return false;
            }
            return onItemClicked(i);
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void onPopulateEventForVirtualView(int i, AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.getText().add(getItemDescription(i));
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void onPopulateNodeForVirtualView(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            accessibilityNodeInfoCompat.setContentDescription(getItemDescription(i));
            accessibilityNodeInfoCompat.addAction(16);
            setRectBounds(i, this.mTempRect);
            accessibilityNodeInfoCompat.setBoundsInParent(this.mTempRect);
        }

        public void setRectBounds(int i, Rect rect) {
            if (i < 0 || i >= 1) {
                return;
            }
            rect.set(0, 0, COUISimpleLock.this.mContentWidth, COUISimpleLock.this.mDrawableHeight);
        }
    }

    public COUISimpleLock(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mCodeNumber = -1;
        this.DELETE_ANIMATION = 1;
        this.ADD_ANIMATION = 2;
        this.CLEAR_ALL_ANIMATION = 3;
        this.DRAW_ALL_ANIMATION = 4;
        this.FAILED_ANIMATION = 5;
        this.MORPHING_OUTLINED_TO_FILLED_TIME = 230;
        this.MORPHING_FILLED_TO_OUTLINED_TIME = 230;
        this.SHAKE_AND_FALL_TIME = 800;
        this.FALL_SPEED = 250;
        this.FALL_HEIGHT = 150;
        this.SHAKE_X_POINT = new float[]{0.0f, 30.0f, -28.0f, 14.0f, -8.0f, 4.0f, -3.0f, 0.0f};
        this.DELAY_FOUR = new float[]{0.0f, 38.5f, 91.0f, 63.0f};
        this.DELAY_SIX = new float[]{0.0f, 38.5f, 91.0f, 63.0f, 38.5f, 70.0f};
        this.mRectanglesWidth = 0;
        this.mGlowEffectDrawable = null;
        this.mDrawable = null;
        this.mMinimumVisibleChange = 1.0E-4f;
        this.fto_lastDraw = false;
        this.otf_lastDraw = false;
        this.fail_lastDraw = false;
        this.animationMode = 0;
        this.mDrawFailedAnimation = false;
        this.mSpringAddAnimator = null;
        this.mGlowProgressAnimator = null;
        this.mGlowFadeInStarted = false;
        this.mGlowFadeOutStarted = false;
        this.mAddAnimator = null;
        this.mDeleteAnimator = null;
        this.mFailedAnimator = null;
        this.mScaleX = 0.0f;
        this.mScaleY = 0.0f;
        this.mPreValue = 0.0f;
        this.mCurValue = 0.0f;
        this.mCircleScale = 0.0f;
        this.mOpacity = 0;
        this.mGlowScale = 0.0f;
        this.mGlowOpacity = 0;
        this.mTransitionX = 0.0f;
        this.mTransitionY = 0.0f;
        this.isFingerprintMode = false;
        this.mRectangleType = -1;
        this.mRectangleNum = -1;
        this.mNumberStrList = null;
        this.mTouchHelper = null;
        this.mDecription = null;
        this.mIsVibrator = true;
        this.mDeleteAnimatorInterpolator = new COUIEaseInterpolator();
        if (attributeSet == null || attributeSet.getStyleAttribute() == 0) {
            this.mStyle = i;
        } else {
            this.mStyle = attributeSet.getStyleAttribute();
        }
        this.mContext = context;
        setForceDarkAllowed(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISimpleLock, i, i2);
        this.mRectanglePadding = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
        this.mOutlinedRectangleDrawable = typedArrayObtainStyledAttributes.getDrawable(3);
        this.mFilledRectangleDrawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.mGlowEffectDrawable = typedArrayObtainStyledAttributes.getDrawable(2);
        this.mRectangleType = typedArrayObtainStyledAttributes.getInteger(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        Drawable drawable = this.mFilledRectangleDrawable;
        if (drawable != null) {
            this.mDrawable = drawable;
            this.mDrawableWidth = drawable.getIntrinsicWidth();
            this.mDrawableHeight = this.mDrawable.getIntrinsicHeight();
            int i3 = this.mRectangleType;
            if (i3 == 0) {
                this.mRectangleNum = 4;
                this.mRectanglesWidth = (this.mRectanglePadding * 3) + (this.mDrawableWidth * 4);
            } else if (i3 == 1) {
                this.mRectangleNum = 6;
                this.mRectanglesWidth = (this.mRectanglePadding * 5) + (this.mDrawableWidth * 6);
            }
        }
        SimpleLockTouchHelper simpleLockTouchHelper = new SimpleLockTouchHelper(this);
        this.mTouchHelper = simpleLockTouchHelper;
        ViewCompat.setAccessibilityDelegate(this, simpleLockTouchHelper);
        LinkedList<String> linkedList = new LinkedList<>();
        this.mNumberStrList = linkedList;
        linkedList.clear();
        this.mDecription = context.getResources().getString(R.string.coui_simple_lock_access_description);
        setImportantForAccessibility(1);
        this.mIsLinearMotorVersion = VibrateUtils.isLinearMotorVersion();
        this.mGlowBoundsOffset = context.getResources().getDimensionPixelOffset(R.dimen.coui_glow_ball_offset);
        initScaleTransitions();
    }

    private ValueAnimator createMorphingAnimationFilledToOutLined() {
        ValueAnimator valueAnimator = this.mDeleteAnimator;
        if (valueAnimator != null) {
            return valueAnimator;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(255, 0);
        this.mDeleteAnimator = valueAnimatorOfInt;
        valueAnimatorOfInt.setInterpolator(this.mDeleteAnimatorInterpolator);
        this.mDeleteAnimator.setDuration(230L);
        this.mDeleteAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.lockview.COUISimpleLock.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                COUISimpleLock.this.setOpacity(((Integer) valueAnimator2.getAnimatedValue()).intValue());
                COUISimpleLock.this.invalidate();
            }
        });
        this.mDeleteAnimator.addListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.lockview.COUISimpleLock.6
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                COUISimpleLock.this.fto_lastDraw = true;
                COUISimpleLock.this.invalidate();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                COUISimpleLock.this.fto_lastDraw = false;
            }
        });
        return this.mDeleteAnimator;
    }

    private ValueAnimator createMorphingAnimationOutLinedToFilled() {
        ValueAnimator valueAnimator = this.mAddAnimator;
        if (valueAnimator != null) {
            return valueAnimator;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 255);
        this.mAddAnimator = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(230L);
        this.mAddAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.lockview.COUISimpleLock.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                COUISimpleLock.this.setOpacity(((Integer) valueAnimator2.getAnimatedValue()).intValue());
                COUISimpleLock.this.invalidate();
            }
        });
        this.mAddAnimator.addListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.lockview.COUISimpleLock.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                COUISimpleLock.this.otf_lastDraw = true;
                COUISimpleLock.this.invalidate();
                if (COUISimpleLock.this.mDrawFailedAnimation) {
                    if (COUISimpleLock.this.mFailedAnimator != null && COUISimpleLock.this.mFailedAnimator.isRunning()) {
                        COUISimpleLock.this.otf_lastDraw = false;
                        return;
                    }
                    COUISimpleLock.this.animationMode = 5;
                    COUISimpleLock cOUISimpleLock = COUISimpleLock.this;
                    cOUISimpleLock.mFailedAnimator = cOUISimpleLock.createFailedAnimator();
                    COUISimpleLock.this.mFailedAnimator.start();
                    COUISimpleLock.this.mIsVibrator = true;
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                COUISimpleLock.this.otf_lastDraw = false;
            }
        });
        return this.mAddAnimator;
    }

    private COUISpringAnimation createPreAnimationOutLinedToFilled(final int i) {
        if (!isTransparentStyle()) {
            createMorphingAnimationOutLinedToFilled();
            return null;
        }
        COUISpringAnimation cOUISpringAnimation = this.mDotSpringAnimations[i];
        if (cOUISpringAnimation != null && cOUISpringAnimation.mRunning) {
            cOUISpringAnimation.cancel();
        }
        ValueAnimator valueAnimator = this.mGlowProgressAnimators[i];
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mGlowProgressAnimators[i].cancel();
        }
        float[] fArr = this.mAnimaProgresses;
        if (fArr != null && i < fArr.length) {
            fArr[i] = 0.0f;
        }
        if (this.mCircleScaleTransitions == null) {
            initScaleTransitions();
        }
        this.mDotSpringAnimations[i] = new COUISpringAnimation(this.mCircleScaleTransitions[i], this);
        COUISpringForce cOUISpringForce = new COUISpringForce(1.0f);
        cOUISpringForce.setResponse(SPRING_RESPONSE);
        cOUISpringForce.setBounce(0.5f);
        this.mDotSpringAnimations[i].setSpring(cOUISpringForce);
        this.mDotSpringAnimations[i].setMinimumVisibleChange(this.mMinimumVisibleChange);
        ValueAnimator[] valueAnimatorArr = this.mGlowProgressAnimators;
        if (valueAnimatorArr == null || i >= valueAnimatorArr.length) {
            return null;
        }
        valueAnimatorArr[i] = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mGlowProgressAnimators[i].setDuration(230L);
        this.mGlowProgressAnimators[i].addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.lockview.COUISimpleLock.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                if (COUISimpleLock.this.mAnimaProgresses == null || i >= COUISimpleLock.this.mAnimaProgresses.length) {
                    return;
                }
                COUISimpleLock.this.mAnimaProgresses[i] = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
            }
        });
        this.otf_lastDraw = false;
        this.mGlowProgressAnimators[i].start();
        this.mDotSpringAnimations[i].start();
        return this.mDotSpringAnimations[i];
    }

    private void drawAllCodeAnimation(Canvas canvas, int i) {
        int i2 = this.mCodeImageStart;
        int i3 = this.mDrawableHeight;
        if (this.otf_lastDraw) {
            drawPreviousState(canvas, this.mCodeNumber);
            this.animationMode = 0;
            return;
        }
        int iJudgeType = judgeType();
        int i4 = i2;
        int i5 = 0;
        while (i5 < iJudgeType) {
            int i6 = i4 + this.mDrawableWidth;
            COUISimpleLock cOUISimpleLock = this;
            Canvas canvas2 = canvas;
            cOUISimpleLock.drawOutLinedRectangle(canvas2, i4, 0, i6, i3);
            if (i5 <= i) {
                cOUISimpleLock.drawFilledRectangle(canvas2, i4, 0, i6, i3);
            }
            if (i5 > i) {
                cOUISimpleLock.drawFilledRectangle(canvas2, 0, i4, i6, i3, cOUISimpleLock.mOpacity);
            }
            i4 = i6 + cOUISimpleLock.mRectanglePadding;
            i5++;
            this = cOUISimpleLock;
            canvas = canvas2;
        }
    }

    private void drawClearAllAnimation(Canvas canvas, int i) {
        int i2 = this.mCodeImageStart;
        int i3 = this.mDrawableHeight;
        if (this.fto_lastDraw) {
            drawPreviousState(canvas, this.mCodeNumber);
            this.animationMode = 0;
            return;
        }
        int iJudgeType = judgeType();
        int i4 = i2;
        int i5 = 0;
        while (i5 < iJudgeType) {
            int i6 = i4 + this.mDrawableWidth;
            COUISimpleLock cOUISimpleLock = this;
            Canvas canvas2 = canvas;
            cOUISimpleLock.drawOutLinedRectangle(canvas2, i4, 0, i6, i3);
            if (i5 <= i) {
                cOUISimpleLock.drawFilledRectangleWithAlphaChange(canvas2, 0, i4, i6, i3, cOUISimpleLock.mOpacity);
            }
            i4 = i6 + cOUISimpleLock.mRectanglePadding;
            i5++;
            this = cOUISimpleLock;
            canvas = canvas2;
        }
    }

    private void drawFailedAnimation(Canvas canvas, int i) {
        int i2 = this.mCodeImageStart;
        int i3 = this.mDrawableHeight;
        if (this.fail_lastDraw) {
            this.animationMode = 0;
            this.mDrawFailedAnimation = false;
            this.mCodeNumber = -1;
            drawPreviousState(canvas, -1);
            return;
        }
        int iJudgeType = judgeType();
        int i4 = i2;
        int i5 = 0;
        while (i5 < iJudgeType) {
            int i6 = i4 + this.mDrawableWidth;
            COUISimpleLock cOUISimpleLock = this;
            Canvas canvas2 = canvas;
            cOUISimpleLock.drawOutLinedRectangleShake(canvas2, 0, i4, i6, i3, 0.0f, 0.0f);
            if (i5 <= i) {
                cOUISimpleLock.drawFilledRectangleShakeAndFall(canvas2, 0, i4, i6, i3, 0.0f, 0.0f, i5);
            }
            i4 = i4 + cOUISimpleLock.mDrawableWidth + cOUISimpleLock.mRectanglePadding;
            i5++;
            this = cOUISimpleLock;
            canvas = canvas2;
        }
    }

    private void drawFilledRectangle(Canvas canvas, int i, int i2, int i3, int i4, int i5) {
        Drawable drawableNewDrawable = this.mFilledRectangleDrawable.getConstantState().newDrawable();
        this.mDrawable = drawableNewDrawable;
        float f = this.mTransitionX;
        drawableNewDrawable.setBounds((int) (i2 + f), i, (int) (i3 + f), i4);
        this.mDrawable.setAlpha(i5 > 0 ? 255 : 0);
        this.mDrawable.draw(canvas);
    }

    private void drawFilledRectangleShakeAndFall(Canvas canvas, int i, int i2, int i3, int i4, float f, float f2, int i5) {
        this.mDrawable = this.mFilledRectangleDrawable.getConstantState().newDrawable();
        float f3 = this.mTransitionX;
        this.mDrawable.setBounds((int) (i2 + f3), (int) (i + getDelayFallHeight(i5, this.mTransitionY)), (int) (i3 + f3), (int) (i4 + getDelayFallHeight(i5, this.mTransitionY)));
        int delayFallHeight = (int) ((1.0f - (getDelayFallHeight(i5, this.mTransitionY) / 150.0f)) * 255.0f);
        Drawable drawable = this.mDrawable;
        if (delayFallHeight <= 0) {
            delayFallHeight = 0;
        }
        drawable.setAlpha(delayFallHeight);
        this.mDrawable.draw(canvas);
    }

    private void drawFilledRectangleWithAlphaChange(Canvas canvas, int i, int i2, int i3, int i4, int i5) {
        Drawable drawableNewDrawable = this.mFilledRectangleDrawable.getConstantState().newDrawable();
        this.mDrawable = drawableNewDrawable;
        float f = this.mTransitionX;
        drawableNewDrawable.setBounds((int) (i2 + f), i, (int) (i3 + f), i4);
        this.mDrawable.setAlpha(i5);
        this.mDrawable.draw(canvas);
    }

    private void drawFilledRectangleWithScale(Canvas canvas, int i, int i2, int i3, int i4, int i5) {
        if (this.mOpacitys[i5] > 0) {
            float f = this.mCircleScales[i5];
            if (f <= 0.0f) {
                return;
            }
            float fMax = Math.max(0.0f, Math.min(CIRCLE_MAX_SCALE, f));
            float f2 = (i + i3) / 2.0f;
            float f3 = (i2 + i4) / 2.0f;
            int iSave = canvas.save();
            try {
                canvas.translate(this.mTransitionX, 0.0f);
                canvas.scale(fMax, fMax, f2 + this.mTransitionX, f3);
                Drawable drawableNewDrawable = this.mFilledRectangleDrawable.getConstantState().newDrawable();
                this.mDrawable = drawableNewDrawable;
                drawableNewDrawable.setBounds(i, i2, i3, i4);
                this.mDrawable.setAlpha(this.mOpacitys[i5]);
                this.mDrawable.draw(canvas);
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
    }

    private void drawFilledToOutLined(Canvas canvas, int i) {
        int i2;
        int i3 = this.mCodeImageStart;
        int i4 = this.mDrawableHeight;
        if (this.fto_lastDraw) {
            this.animationMode = 0;
            drawPreviousState(canvas, this.mCodeNumber);
            return;
        }
        int iJudgeType = judgeType();
        int i5 = i3;
        int i6 = 0;
        while (i6 < iJudgeType) {
            int i7 = i5 + this.mDrawableWidth;
            COUISimpleLock cOUISimpleLock = this;
            Canvas canvas2 = canvas;
            cOUISimpleLock.drawOutLinedRectangle(canvas2, i5, 0, i7, i4);
            if (cOUISimpleLock.isTransparentStyle()) {
                cOUISimpleLock.drawFilledRectangleWithScale(canvas2, i5, 0, i7, i4, i6);
                cOUISimpleLock.drawGlowEffect(canvas2, i5, 0, i7, i4, i6);
                i2 = i6;
            } else {
                i2 = i6;
                if (i2 < i) {
                    cOUISimpleLock.drawFilledRectangle(canvas2, i5, 0, i7, i4);
                }
                if (i2 == i) {
                    cOUISimpleLock.drawFilledRectangleWithAlphaChange(canvas2, 0, i5, i7, i4, cOUISimpleLock.mOpacity);
                }
            }
            i5 = i7 + cOUISimpleLock.mRectanglePadding;
            i6 = i2 + 1;
            this = cOUISimpleLock;
            canvas = canvas2;
        }
    }

    private void drawGlowEffect(Canvas canvas, int i, int i2, int i3, int i4, int i5) {
        if (UIUtil.getAnimLevel() < 3 && this.mGlowEffectDrawable != null && this.mGlowOpacitys[i5] > 0) {
            float f = (i + i3) / 2.0f;
            float f2 = (i2 + i4) / 2.0f;
            int iSave = canvas.save();
            try {
                canvas.translate(this.mTransitionX, 0.0f);
                float f3 = f + this.mTransitionX;
                float f4 = this.mGlowScales[i5];
                canvas.scale(f4, f4, f3, f2);
                Drawable drawableNewDrawable = this.mGlowEffectDrawable.getConstantState().newDrawable();
                int i6 = this.mGlowBoundsOffset;
                drawableNewDrawable.setBounds(i - i6, i2 - i6, i3 + i6, i4 + i6);
                drawableNewDrawable.setAlpha(this.mGlowOpacitys[i5]);
                drawableNewDrawable.draw(canvas);
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
    }

    private void drawOutLinedRectangle(Canvas canvas, int i, int i2, int i3, int i4) {
        Drawable drawableNewDrawable = this.mOutlinedRectangleDrawable.getConstantState().newDrawable();
        this.mDrawable = drawableNewDrawable;
        float f = this.mTransitionX;
        drawableNewDrawable.setBounds((int) (i + f), i2, (int) (i3 + f), i4);
        this.mDrawable.draw(canvas);
    }

    private void drawOutLinedRectangleShake(Canvas canvas, int i, int i2, int i3, int i4, float f, float f2) {
        Drawable drawableNewDrawable = this.mOutlinedRectangleDrawable.getConstantState().newDrawable();
        this.mDrawable = drawableNewDrawable;
        float f3 = this.mTransitionX;
        drawableNewDrawable.setBounds((int) (i2 + f3), i, (int) (i3 + f3), i4);
        this.mDrawable.draw(canvas);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0049 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void drawOutLinedToFilled(android.graphics.Canvas r13, int r14) {
        /*
            r12 = this;
            int r0 = r12.mCodeImageStart
            int r6 = r12.mDrawableHeight
            int r10 = r12.judgeType()
            r1 = 0
            r3 = r0
            r9 = r1
        Lb:
            if (r9 >= r10) goto L54
            int r0 = r12.mDrawableWidth
            int r5 = r3 + r0
            r4 = 0
            r1 = r12
            r2 = r13
            r1.drawOutLinedRectangle(r2, r3, r4, r5, r6)
            boolean r12 = r1.isTransparentStyle()
            if (r12 != 0) goto L31
            if (r9 >= r14) goto L22
            r1.drawFilledRectangle(r2, r3, r4, r5, r6)
        L22:
            if (r9 != r14) goto L2f
            int r7 = r1.mOpacity
            r11 = r4
            r4 = r3
            r3 = r11
            r1.drawFilledRectangle(r2, r3, r4, r5, r6, r7)
            r11 = r4
            r4 = r3
            r3 = r11
        L2f:
            r7 = r9
            goto L3a
        L31:
            if (r9 > r14) goto L2f
            r7 = r9
            r1.drawFilledRectangleWithScale(r2, r3, r4, r5, r6, r7)
            r1.drawGlowEffect(r2, r3, r4, r5, r6, r7)
        L3a:
            boolean r12 = r1.mDrawFailedAnimation
            if (r12 == 0) goto L49
            r9 = r7
            r7 = 0
            r8 = 0
            r11 = r4
            r4 = r3
            r3 = r11
            r1.drawFilledRectangleShakeAndFall(r2, r3, r4, r5, r6, r7, r8, r9)
            r3 = r4
            r7 = r9
        L49:
            int r12 = r1.mDrawableWidth
            int r3 = r3 + r12
            int r12 = r1.mRectanglePadding
            int r3 = r3 + r12
            int r9 = r7 + 1
            r12 = r1
            r13 = r2
            goto Lb
        L54:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.lockview.COUISimpleLock.drawOutLinedToFilled(android.graphics.Canvas, int):void");
    }

    private void drawPreviousState(Canvas canvas, int i) {
        int i2 = this.mCodeImageStart;
        int i3 = this.mDrawableHeight;
        int iJudgeType = judgeType();
        int i4 = i2;
        int i5 = 0;
        while (i5 < iJudgeType) {
            int i6 = i4 + this.mDrawableWidth;
            COUISimpleLock cOUISimpleLock = this;
            Canvas canvas2 = canvas;
            if (i5 <= i) {
                cOUISimpleLock.drawFilledRectangle(canvas2, i4, 0, i6, i3);
            }
            if (i5 > i) {
                cOUISimpleLock.drawOutLinedRectangle(canvas2, i4, 0, i6, i3);
            }
            i4 = i6 + cOUISimpleLock.mRectanglePadding;
            i5++;
            this = cOUISimpleLock;
            canvas = canvas2;
        }
    }

    private float getDelayFallHeight(int i, float f) {
        int i2 = this.mRectangleNum;
        if (i2 == 4) {
            float f2 = f - this.DELAY_FOUR[i];
            if (f2 >= 0.0f) {
                return f2;
            }
            return 0.0f;
        }
        if (i2 != 6) {
            return f;
        }
        float f3 = f - this.DELAY_SIX[i];
        if (f3 >= 0.0f) {
            return f3;
        }
        return 0.0f;
    }

    private void initArrays() {
        int i = this.mRectangleNum;
        this.mCircleScales = new float[i];
        this.mOpacitys = new int[i];
        this.mGlowScales = new float[i];
        this.mGlowOpacitys = new int[i];
        this.mAnimaProgresses = new float[i];
        this.mLastValues = new float[i];
        this.mInitialGlowScales = new float[i];
        this.mInitialGlowOpacitys = new int[i];
        this.mIsInputAnimation = new boolean[i];
        this.mDotSpringAnimations = new COUISpringAnimation[i];
        this.mGlowProgressAnimators = new ValueAnimator[i];
    }

    private void initScaleData() {
        if (this.mCircleScales == null || this.mOpacitys == null || this.mGlowScales == null || this.mGlowOpacitys == null) {
            return;
        }
        for (int i = 0; i < this.mRectangleNum; i++) {
            this.mCircleScales[i] = 0.0f;
            this.mOpacitys[i] = 0;
            this.mGlowScales[i] = 0.0f;
            this.mGlowOpacitys[i] = 0;
            this.mAnimaProgresses[i] = 0.0f;
            this.mLastValues[i] = 0.0f;
            this.mInitialGlowScales[i] = 0.0f;
            this.mInitialGlowOpacitys[i] = 0;
            this.mIsInputAnimation[i] = false;
        }
    }

    private void initScaleTransitions() {
        if (this.mRectangleNum > 0) {
            initArrays();
            initScaleData();
        }
        this.mCircleScaleTransitions = new FloatPropertyCompat[this.mRectangleNum];
        for (final int i = 0; i < this.mRectangleNum; i++) {
            this.mCircleScaleTransitions[i] = new FloatPropertyCompat(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "circleScale_")) { // from class: com.coui.appcompat.lockview.COUISimpleLock.1
                @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
                public float getValue(COUISimpleLock cOUISimpleLock) {
                    int i2;
                    if (cOUISimpleLock.mCircleScales == null || (i2 = i) < 0 || i2 >= cOUISimpleLock.mCircleScales.length) {
                        return 0.0f;
                    }
                    return cOUISimpleLock.mCircleScales[i];
                }

                @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
                public void setValue(COUISimpleLock cOUISimpleLock, float f) {
                    int i2;
                    if (cOUISimpleLock.mCircleScales == null || (i2 = i) < 0 || i2 >= cOUISimpleLock.mCircleScales.length) {
                        return;
                    }
                    if (cOUISimpleLock.mIsInputAnimation == null || i >= cOUISimpleLock.mIsInputAnimation.length || !cOUISimpleLock.mIsInputAnimation[i]) {
                        float fAbs = Math.abs(f - cOUISimpleLock.mLastValues[i]);
                        cOUISimpleLock.mOpacitys[i] = Math.max(0, cOUISimpleLock.mOpacitys[i] - Math.round(255.0f * fAbs));
                        cOUISimpleLock.mCircleScales[i] = Math.max(0.0f, cOUISimpleLock.mCircleScales[i] - fAbs);
                        cOUISimpleLock.mGlowScales[i] = Math.max(0.0f, cOUISimpleLock.mInitialGlowScales[i] * f);
                        cOUISimpleLock.mGlowOpacitys[i] = Math.max(0, Math.round(cOUISimpleLock.mInitialGlowOpacitys[i] * f));
                        cOUISimpleLock.mLastValues[i] = f;
                    } else {
                        cOUISimpleLock.mCircleScales[i] = Math.max(0.0f, f);
                        cOUISimpleLock.mGlowScales[i] = Math.max(0.0f, f);
                        float f2 = f * 255.0f;
                        cOUISimpleLock.mOpacitys[i] = Math.round(f2);
                        if (0.0f <= cOUISimpleLock.mAnimaProgresses[i] && cOUISimpleLock.mAnimaProgresses[i] <= 0.4f) {
                            cOUISimpleLock.mGlowOpacitys[i] = Math.round(f2);
                        } else if (1.0f <= cOUISimpleLock.mAnimaProgresses[i]) {
                            cOUISimpleLock.mGlowOpacitys[i] = Math.max(0, Math.min(255, cOUISimpleLock.mGlowOpacitys[i] - Math.round(Math.max((Math.abs(f - cOUISimpleLock.mLastValues[i]) * 255.0f) * 2.0f, COUISimpleLock.GLOW_FADE_OUT_PROGRESS))));
                        } else if (cOUISimpleLock.mAnimaProgresses[i] > 0.4f) {
                            cOUISimpleLock.mGlowOpacitys[i] = Math.round(255.0f);
                        }
                        cOUISimpleLock.mLastValues[i] = f;
                    }
                    cOUISimpleLock.invalidate();
                }
            };
        }
    }

    private boolean isTransparentStyle() {
        return this.mGlowEffectDrawable != null;
    }

    private int judgeType() {
        int i = this.mRectangleNum;
        if (i == 4) {
            return 4;
        }
        return i == 6 ? 6 : -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void performFeedback() {
        if (this.mIsLinearMotorVersion) {
            performHapticFeedback(304);
        } else {
            performHapticFeedback(300);
        }
    }

    public Animator createFailedAnimator() {
        Animator animator = this.mFailedAnimator;
        if (animator != null) {
            return animator;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 30.0f, -28.0f, 14.0f, -8.0f, 4.0f, -3.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.lockview.COUISimpleLock.7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                COUISimpleLock.this.setInternalTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                COUISimpleLock.this.invalidate();
            }
        });
        final ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 250.0f);
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.lockview.COUISimpleLock.8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                COUISimpleLock.this.setInternalTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        valueAnimatorOfFloat.setInterpolator(new COUILinearInterpolator());
        valueAnimatorOfFloat2.setInterpolator(new COUILinearInterpolator());
        valueAnimatorOfFloat.setDuration(800L);
        valueAnimatorOfFloat2.setDuration(800L);
        valueAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.lockview.COUISimpleLock.9
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                COUISimpleLock.this.setInternalTranslationX(0.0f);
                COUISimpleLock.this.fail_lastDraw = true;
                COUISimpleLock.this.mDrawFailedAnimation = false;
                COUISimpleLock.this.invalidate();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator2) {
                COUISimpleLock.this.animationMode = 5;
                COUISimpleLock.this.setInternalTranslationX(0.0f);
                COUISimpleLock.this.fail_lastDraw = false;
                COUISimpleLock.this.mDrawFailedAnimation = true;
                valueAnimatorOfFloat2.start();
                boolean z = COUISimpleLock.this.isFingerprintMode;
                COUISimpleLock cOUISimpleLock = COUISimpleLock.this;
                if (z) {
                    cOUISimpleLock.isFingerprintMode = false;
                } else if (cOUISimpleLock.mIsVibrator) {
                    COUISimpleLock.this.performFeedback();
                    COUISimpleLock.this.mIsVibrator = false;
                }
            }
        });
        this.mFailedAnimator = valueAnimatorOfFloat;
        return valueAnimatorOfFloat;
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        SimpleLockTouchHelper simpleLockTouchHelper = this.mTouchHelper;
        if (simpleLockTouchHelper == null || !simpleLockTouchHelper.dispatchHoverEvent(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public Animator getAddAnimator() {
        return createMorphingAnimationOutLinedToFilled();
    }

    public COUISpringAnimation getAddSpringAnimator() {
        return createPreAnimationOutLinedToFilled(0);
    }

    public Animator getDeleteAnimator() {
        return createMorphingAnimationFilledToOutLined();
    }

    public Animator getFailedAnimator() {
        this.mIsVibrator = true;
        return createFailedAnimator();
    }

    public LinkedList<String> getNumberStrList() {
        return this.mNumberStrList;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i = this.animationMode;
        if (i == 1) {
            drawFilledToOutLined(canvas, this.mCodeNumber + 1);
            return;
        }
        if (i == 2) {
            drawOutLinedToFilled(canvas, this.mCodeNumber);
            return;
        }
        if (i == 3) {
            drawClearAllAnimation(canvas, this.mRectanglesNumber);
            return;
        }
        if (i == 4) {
            drawAllCodeAnimation(canvas, this.mRectanglesNumber);
            return;
        }
        int i2 = this.mCodeNumber;
        if (i != 5) {
            drawPreviousState(canvas, i2);
        } else {
            drawFailedAnimation(canvas, i2);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.mContentWidth = size;
        this.mCodeImageStart = (size - this.mRectanglesWidth) / 2;
        setMeasuredDimension(size, this.mDrawableHeight + 150);
    }

    public void refresh() throws Resources.NotFoundException {
        String resourceTypeName = getResources().getResourceTypeName(this.mStyle);
        boolean zEquals = "attr".equals(resourceTypeName);
        int[] iArr = R$styleable.COUISimpleLock;
        TypedArray typedArrayObtainStyledAttributes = null;
        if (zEquals) {
            typedArrayObtainStyledAttributes = this.mContext.obtainStyledAttributes(null, iArr, this.mStyle, 0);
        } else if (PictorialAppInfo.STYLE.equals(resourceTypeName)) {
            typedArrayObtainStyledAttributes = this.mContext.obtainStyledAttributes(null, iArr, 0, this.mStyle);
        }
        if (typedArrayObtainStyledAttributes != null) {
            this.mOutlinedRectangleDrawable = typedArrayObtainStyledAttributes.getDrawable(3);
            this.mFilledRectangleDrawable = typedArrayObtainStyledAttributes.getDrawable(1);
            this.mGlowEffectDrawable = typedArrayObtainStyledAttributes.getDrawable(2);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void reset() {
        ValueAnimator valueAnimator = this.mDeleteAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mDeleteAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.mAddAnimator;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.mAddAnimator.cancel();
        }
        Animator animator = this.mFailedAnimator;
        if (animator != null && animator.isRunning()) {
            this.mFailedAnimator.cancel();
        }
        this.mCodeNumber = -1;
        this.animationMode = 0;
        this.mNumberStrList.clear();
        this.mDrawFailedAnimation = false;
        invalidate();
    }

    public void setAllCode(boolean z) {
        int i = this.mRectangleNum;
        if (i == 4) {
            if (this.mDrawFailedAnimation || this.mCodeNumber >= 3) {
                return;
            }
            Animator animator = this.mFailedAnimator;
            if (animator != null && animator.isRunning()) {
                return;
            }
        } else if (i == 6) {
            if (this.mDrawFailedAnimation || this.mCodeNumber >= 5) {
                return;
            }
            Animator animator2 = this.mFailedAnimator;
            if (animator2 != null && animator2.isRunning()) {
                return;
            }
        }
        if (z) {
            ValueAnimator valueAnimator = this.mDeleteAnimator;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.mDeleteAnimator.end();
            }
            ValueAnimator valueAnimator2 = this.mAddAnimator;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.mAddAnimator.end();
            }
            this.animationMode = 4;
            this.mRectanglesNumber = this.mCodeNumber;
            int i2 = this.mRectangleNum;
            if (i2 == 4) {
                this.mCodeNumber = 3;
            } else if (i2 == 6) {
                this.mCodeNumber = 5;
            }
            initScaleData();
        }
    }

    public void setClearAll(boolean z) {
        int i = this.mRectangleNum;
        if (i == 4) {
            int i2 = this.mCodeNumber;
            if (i2 == -1 || this.mDrawFailedAnimation || i2 > 3 || !z) {
                return;
            }
            Animator animator = this.mFailedAnimator;
            if (animator != null && animator.isRunning()) {
                return;
            }
        } else if (i == 6) {
            int i3 = this.mCodeNumber;
            if (i3 == -1 || this.mDrawFailedAnimation || i3 > 5 || !z) {
                return;
            }
            Animator animator2 = this.mFailedAnimator;
            if (animator2 != null && animator2.isRunning()) {
                return;
            }
        }
        ValueAnimator valueAnimator = this.mDeleteAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mDeleteAnimator.end();
        }
        if (this.mDotSpringAnimations != null) {
            int i4 = 0;
            while (true) {
                COUISpringAnimation[] cOUISpringAnimationArr = this.mDotSpringAnimations;
                if (i4 >= cOUISpringAnimationArr.length) {
                    break;
                }
                COUISpringAnimation cOUISpringAnimation = cOUISpringAnimationArr[i4];
                if (cOUISpringAnimation != null && cOUISpringAnimation.mRunning) {
                    cOUISpringAnimation.cancel();
                }
                i4++;
            }
        }
        if (this.mGlowProgressAnimators != null) {
            int i5 = 0;
            while (true) {
                ValueAnimator[] valueAnimatorArr = this.mGlowProgressAnimators;
                if (i5 >= valueAnimatorArr.length) {
                    break;
                }
                ValueAnimator valueAnimator2 = valueAnimatorArr[i5];
                if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                    this.mGlowProgressAnimators[i5].cancel();
                }
                i5++;
            }
        }
        ValueAnimator valueAnimator3 = this.mAddAnimator;
        if (valueAnimator3 != null && valueAnimator3.isRunning()) {
            this.mAddAnimator.end();
        }
        LinkedList<String> linkedList = this.mNumberStrList;
        if (linkedList != null) {
            linkedList.clear();
        }
        initScaleData();
        this.mOpacity = 0;
        this.animationMode = 3;
        this.mRectanglesNumber = this.mCodeNumber;
        this.mCodeNumber = -1;
        this.mDeleteAnimator = createMorphingAnimationFilledToOutLined();
    }

    public void setDeleteLast(boolean z) {
        int i;
        ValueAnimator valueAnimator;
        Animator animator;
        int i2 = this.mRectangleNum;
        if ((i2 == 4 || i2 == 6) && ((i = this.mCodeNumber) == -1 || !z || i >= i2 - 1)) {
            return;
        }
        LinkedList<String> linkedList = this.mNumberStrList;
        if (linkedList != null && !linkedList.isEmpty()) {
            this.mNumberStrList.removeFirst();
            String str = this.mDecription;
            if (str != null && this.mNumberStrList != null) {
                this.mDecription = str.replace('y', String.valueOf(this.mRectangleNum).charAt(0));
                announceForAccessibility(this.mDecription.replace('x', String.valueOf(this.mNumberStrList.size()).charAt(0)));
            }
        }
        int i3 = this.mCodeNumber;
        this.mCodeNumber = i3 - 1;
        if ((this.mDrawFailedAnimation || ((animator = this.mFailedAnimator) != null && animator.isRunning())) && !this.mIsInputAnimation[i3]) {
            return;
        }
        this.animationMode = 1;
        if (this.mCodeNumber < -1) {
            this.mCodeNumber = -1;
            return;
        }
        ValueAnimator valueAnimator2 = this.mDeleteAnimator;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.mDeleteAnimator.end();
        }
        if (i3 < 0 || i3 >= this.mRectangleNum) {
            return;
        }
        if (!isTransparentStyle()) {
            ValueAnimator valueAnimator3 = this.mAddAnimator;
            if (valueAnimator3 != null && valueAnimator3.isRunning()) {
                this.mAddAnimator.end();
            }
            ValueAnimator valueAnimatorCreateMorphingAnimationFilledToOutLined = createMorphingAnimationFilledToOutLined();
            this.mDeleteAnimator = valueAnimatorCreateMorphingAnimationFilledToOutLined;
            valueAnimatorCreateMorphingAnimationFilledToOutLined.start();
            return;
        }
        this.mIsInputAnimation[i3] = false;
        COUISpringAnimation cOUISpringAnimation = this.mDotSpringAnimations[i3];
        this.fto_lastDraw = false;
        COUISpringForce spring = cOUISpringAnimation.getSpring();
        if (spring != null) {
            spring.setFinalPosition(0.0f);
            spring.setBounce(0.0f);
            this.mDotSpringAnimations[i3].animateToFinalPosition(0.0f);
            ValueAnimator[] valueAnimatorArr = this.mGlowProgressAnimators;
            if (valueAnimatorArr == null || (valueAnimator = valueAnimatorArr[i3]) == null || !valueAnimator.isRunning()) {
                return;
            }
            this.mGlowProgressAnimators[i3].cancel();
        }
    }

    public void setFailed(boolean z) {
        Animator animator = this.mFailedAnimator;
        if (animator != null && animator.isRunning()) {
            this.mFailedAnimator.end();
        }
        initScaleData();
        this.mDrawFailedAnimation = z;
    }

    public void setFilledRectangleDrawable(Drawable drawable) {
        this.mFilledRectangleDrawable = drawable;
    }

    public void setFingerprintRecognition(boolean z) {
        this.isFingerprintMode = z;
    }

    public void setInternalTranslationX(float f) {
        this.mTransitionX = f;
    }

    public void setInternalTranslationY(float f) {
        this.mTransitionY = f;
    }

    public void setOneCode(int i) {
        ValueAnimator valueAnimator;
        int i2 = this.mRectangleNum;
        if (i2 == 4) {
            if (this.mCodeNumber > 3) {
                return;
            }
        } else if (i2 == 6 && this.mCodeNumber > 5) {
            return;
        }
        if (i2 == 4) {
            if (this.mCodeNumber == 3) {
                this.mCodeNumber = -1;
            }
        } else if (i2 == 6 && this.mCodeNumber == 5) {
            this.mCodeNumber = -1;
        }
        int i3 = this.mCodeNumber + 1;
        if (i3 < 0 || i3 >= i2) {
            return;
        }
        ValueAnimator valueAnimator2 = this.mDeleteAnimator;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.mDeleteAnimator.end();
        }
        ValueAnimator valueAnimator3 = this.mAddAnimator;
        if (valueAnimator3 != null && valueAnimator3.isRunning()) {
            this.mAddAnimator.end();
        }
        this.animationMode = 2;
        this.mCodeNumber++;
        this.mIsInputAnimation[i3] = true;
        this.mCircleScales[i3] = 0.0f;
        this.mOpacitys[i3] = 0;
        this.mGlowScales[i3] = 0.0f;
        this.mGlowOpacitys[i3] = 0;
        this.mAnimaProgresses[i3] = 0.0f;
        this.mLastValues[i3] = 0.0f;
        this.mInitialGlowScales[i3] = 0.0f;
        this.mInitialGlowOpacitys[i3] = 0;
        if (createPreAnimationOutLinedToFilled(i3) == null && (valueAnimator = this.mAddAnimator) != null) {
            valueAnimator.start();
        }
        if (this.mNumberStrList != null) {
            String strValueOf = String.valueOf(i);
            int i4 = this.mCodeNumber;
            int i5 = this.mRectangleNum - 1;
            LinkedList<String> linkedList = this.mNumberStrList;
            if (i4 != i5) {
                linkedList.addFirst(strValueOf);
            } else {
                linkedList.clear();
            }
        }
    }

    public void setOpacity(int i) {
        this.mOpacity = i;
    }

    public void setOutlinedRectangleDrawable(Drawable drawable) {
        this.mOutlinedRectangleDrawable = drawable;
    }

    public void setRectanglePadding(int i) {
        this.mRectanglePadding = i;
    }

    public void setRectangleType(int i) {
        this.mRectangleType = i;
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        this.mScaleX = f;
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        this.mScaleY = f;
    }

    public void setSimpleLockType(int i) {
        if (i == 0) {
            this.mRectangleNum = 4;
            this.mRectanglesWidth = (this.mRectanglePadding * 3) + (this.mDrawableWidth * 4);
        } else if (i == 1) {
            this.mRectangleNum = 6;
            this.mRectanglesWidth = (this.mRectanglePadding * 5) + (this.mDrawableWidth * 6);
        }
        initScaleTransitions();
        this.mCodeImageStart = (this.mContentWidth - this.mRectanglesWidth) / 2;
        invalidate();
    }

    private void drawFilledRectangle(Canvas canvas, int i, int i2, int i3, int i4) {
        Drawable drawableNewDrawable = this.mFilledRectangleDrawable.getConstantState().newDrawable();
        this.mDrawable = drawableNewDrawable;
        float f = this.mTransitionX;
        drawableNewDrawable.setBounds((int) (i + f), i2, (int) (i3 + f), i4);
        this.mDrawable.draw(canvas);
    }

    public COUISimpleLock(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.couiSimpleLockStyle);
    }

    public COUISimpleLock(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, COUIContextUtil.isCOUIDarkTheme(context) ? R.style.Widget_COUI_COUISimpleLock_Dark : R.style.Widget_COUI_COUISimpleLock);
    }

    public COUISimpleLock(Context context) {
        this(context, null);
    }
}
