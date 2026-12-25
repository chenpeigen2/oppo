package com.oplus.systemui.subdisplay.security;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.android.systemui.R;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.COUILinearInterpolator;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.support.lockview.R$styleable;
import java.lang.invoke.VarHandle;
import java.util.LinkedList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class SubCOUISimpleLock extends View {
    public int animationMode;
    public boolean fail_lastDraw;
    public boolean fto_lastDraw;
    public boolean isFingerprintMode;
    public ValueAnimator mAddAnimator;
    public int mCodeImageStart;
    public int mCodeNumber;
    public int mContentWidth;
    public String mDecription;
    public ValueAnimator mDeleteAnimator;
    public final COUIEaseInterpolator mDeleteAnimatorInterpolator;
    public boolean mDrawFailedAnimation;
    public Drawable mDrawable;
    public final int mDrawableHeight;
    public final int mDrawableWidth;
    public Animator mFailedAnimator;
    public Drawable mFilledRectangleDrawable;
    public final boolean mIsLinearMotorVersion;
    public boolean mIsVibrator;
    public final LinkedList mNumberStrList;
    public int mOpacity;
    public Drawable mOutlinedRectangleDrawable;
    public int mRectangleNum;
    public int mRectanglePadding;
    public int mRectangleType;
    public int mRectanglesNumber;
    public int mRectanglesWidth;
    public final SimpleLockTouchHelper mTouchHelper;
    public float mTransitionX;
    public boolean otf_lastDraw;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.security.SubCOUISimpleLock$1, reason: invalid class name */
    public final class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ SubCOUISimpleLock this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.setOpacity(((Integer) valueAnimator.getAnimatedValue()).intValue());
                    this.this$0.invalidate();
                    break;
                case 1:
                    this.this$0.setOpacity(((Integer) valueAnimator.getAnimatedValue()).intValue());
                    this.this$0.invalidate();
                    break;
                case 2:
                    this.this$0.setInternalTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    this.this$0.invalidate();
                    break;
                default:
                    this.this$0.setInternalTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.security.SubCOUISimpleLock$2, reason: invalid class name */
    public final class AnonymousClass2 implements Animator.AnimatorListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ SubCOUISimpleLock this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        private final void onAnimationCancel$com$oplus$systemui$subdisplay$security$SubCOUISimpleLock$2(Animator animator) {
        }

        private final void onAnimationCancel$com$oplus$systemui$subdisplay$security$SubCOUISimpleLock$4(Animator animator) {
        }

        private final void onAnimationRepeat$com$oplus$systemui$subdisplay$security$SubCOUISimpleLock$2(Animator animator) {
        }

        private final void onAnimationRepeat$com$oplus$systemui$subdisplay$security$SubCOUISimpleLock$4(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            int i = this.$r8$classId;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    SubCOUISimpleLock subCOUISimpleLock = this.this$0;
                    subCOUISimpleLock.otf_lastDraw = true;
                    subCOUISimpleLock.invalidate();
                    SubCOUISimpleLock subCOUISimpleLock2 = this.this$0;
                    if (subCOUISimpleLock2.mDrawFailedAnimation) {
                        Animator animator2 = subCOUISimpleLock2.mFailedAnimator;
                        if (animator2 != null && animator2.isRunning()) {
                            this.this$0.otf_lastDraw = false;
                            break;
                        } else {
                            SubCOUISimpleLock subCOUISimpleLock3 = this.this$0;
                            subCOUISimpleLock3.animationMode = 5;
                            subCOUISimpleLock3.mFailedAnimator = subCOUISimpleLock3.createFailedAnimator();
                            this.this$0.mFailedAnimator.start();
                            this.this$0.mIsVibrator = true;
                            break;
                        }
                    }
                    break;
                default:
                    SubCOUISimpleLock subCOUISimpleLock4 = this.this$0;
                    subCOUISimpleLock4.fto_lastDraw = true;
                    subCOUISimpleLock4.invalidate();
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
                    this.this$0.otf_lastDraw = false;
                    break;
                default:
                    this.this$0.fto_lastDraw = false;
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.security.SubCOUISimpleLock$7, reason: invalid class name */
    public final class AnonymousClass7 implements Animator.AnimatorListener {
        public /* synthetic */ SubCOUISimpleLock this$0;
        public /* synthetic */ ValueAnimator val$animatorY;

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            this.this$0.setInternalTranslationX(0.0f);
            SubCOUISimpleLock subCOUISimpleLock = this.this$0;
            subCOUISimpleLock.fail_lastDraw = true;
            subCOUISimpleLock.mDrawFailedAnimation = false;
            subCOUISimpleLock.invalidate();
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            SubCOUISimpleLock subCOUISimpleLock = this.this$0;
            subCOUISimpleLock.animationMode = 5;
            subCOUISimpleLock.setInternalTranslationX(0.0f);
            SubCOUISimpleLock subCOUISimpleLock2 = this.this$0;
            subCOUISimpleLock2.fail_lastDraw = false;
            subCOUISimpleLock2.mDrawFailedAnimation = true;
            this.val$animatorY.start();
            SubCOUISimpleLock subCOUISimpleLock3 = this.this$0;
            if (subCOUISimpleLock3.isFingerprintMode) {
                subCOUISimpleLock3.isFingerprintMode = false;
            } else if (subCOUISimpleLock3.mIsVibrator) {
                if (subCOUISimpleLock3.mIsLinearMotorVersion) {
                    subCOUISimpleLock3.performHapticFeedback(304, 3);
                } else {
                    subCOUISimpleLock3.performHapticFeedback(300, 3);
                }
                this.this$0.mIsVibrator = false;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SimpleLockTouchHelper extends ExploreByTouchHelper {
        public final Rect mTempRect;

        public SimpleLockTouchHelper(SubCOUISimpleLock subCOUISimpleLock) {
            super(subCOUISimpleLock);
            this.mTempRect = new Rect();
        }

        public final CharSequence getItemDescription(int i) {
            SubCOUISimpleLock subCOUISimpleLock = SubCOUISimpleLock.this;
            String str = subCOUISimpleLock.mDecription;
            if (str == null || subCOUISimpleLock.mNumberStrList == null) {
                return SimpleLockTouchHelper.class.getSimpleName();
            }
            subCOUISimpleLock.mDecription = str.replace('y', String.valueOf(subCOUISimpleLock.mRectangleNum).charAt(0));
            return subCOUISimpleLock.mDecription.replace('x', String.valueOf(subCOUISimpleLock.mNumberStrList.size()).charAt(0));
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final int getVirtualViewAt(float f, float f2) {
            if (f < 0.0f) {
                return -2;
            }
            SubCOUISimpleLock subCOUISimpleLock = SubCOUISimpleLock.this;
            return (f > ((float) subCOUISimpleLock.mContentWidth) || f2 < 0.0f || f2 > ((float) subCOUISimpleLock.mDrawableHeight)) ? -2 : 0;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void getVisibleVirtualViews(List list) {
            list.add(0);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final boolean onPerformActionForVirtualView(int i, int i2, Bundle bundle) {
            if (i2 != 16) {
                return false;
            }
            sendEventForVirtualView(i, 1);
            return false;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void onPopulateEventForVirtualView(int i, AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.getText().add(getItemDescription(i));
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void onPopulateNodeForVirtualView(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            accessibilityNodeInfoCompat.setContentDescription(getItemDescription(i));
            accessibilityNodeInfoCompat.addAction(16);
            Rect rect = this.mTempRect;
            if (i >= 0 && i < 1) {
                SubCOUISimpleLock subCOUISimpleLock = SubCOUISimpleLock.this;
                rect.set(0, 0, subCOUISimpleLock.mContentWidth, subCOUISimpleLock.mDrawableHeight);
            }
            accessibilityNodeInfoCompat.setBoundsInParent(this.mTempRect);
        }
    }

    public SubCOUISimpleLock(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mCodeNumber = -1;
        this.mRectanglesWidth = 0;
        this.mDrawable = null;
        this.fto_lastDraw = false;
        this.otf_lastDraw = false;
        this.fail_lastDraw = false;
        this.animationMode = 0;
        this.mDrawFailedAnimation = false;
        this.mAddAnimator = null;
        this.mDeleteAnimator = null;
        this.mFailedAnimator = null;
        this.mOpacity = 0;
        this.mTransitionX = 0.0f;
        this.isFingerprintMode = false;
        this.mRectangleType = -1;
        this.mRectangleNum = -1;
        this.mNumberStrList = null;
        this.mTouchHelper = null;
        this.mDecription = null;
        this.mIsVibrator = true;
        this.mDeleteAnimatorInterpolator = new COUIEaseInterpolator();
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            attributeSet.getStyleAttribute();
        }
        setForceDarkAllowed(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISimpleLock, i, 0);
        this.mRectanglePadding = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
        this.mOutlinedRectangleDrawable = typedArrayObtainStyledAttributes.getDrawable(3);
        this.mFilledRectangleDrawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.mRectangleType = typedArrayObtainStyledAttributes.getInteger(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        Drawable drawable = this.mFilledRectangleDrawable;
        if (drawable != null) {
            this.mDrawable = drawable;
            int intrinsicWidth = drawable.getIntrinsicWidth();
            this.mDrawableWidth = intrinsicWidth;
            this.mDrawableHeight = this.mDrawable.getIntrinsicHeight();
            int i2 = this.mRectangleType;
            if (i2 == 0) {
                this.mRectangleNum = 4;
                this.mRectanglesWidth = (this.mRectanglePadding * 3) + (intrinsicWidth * 4);
            } else if (i2 == 1) {
                this.mRectangleNum = 6;
                this.mRectanglesWidth = (this.mRectanglePadding * 5) + (intrinsicWidth * 6);
            }
        }
        SimpleLockTouchHelper simpleLockTouchHelper = new SimpleLockTouchHelper(this);
        this.mTouchHelper = simpleLockTouchHelper;
        ViewCompat.setAccessibilityDelegate(this, simpleLockTouchHelper);
        LinkedList linkedList = new LinkedList();
        this.mNumberStrList = linkedList;
        linkedList.clear();
        this.mDecription = context.getResources().getString(R.string.coui_simple_lock_access_description);
        setImportantForAccessibility(1);
        this.mIsLinearMotorVersion = VibrateUtils.isLinearMotorVersion();
    }

    public final Animator createFailedAnimator() {
        Animator animator = this.mFailedAnimator;
        if (animator != null) {
            return animator;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 30.0f, -28.0f, 14.0f, -8.0f, 4.0f, -3.0f, 0.0f);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(2);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(anonymousClass1);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 250.0f);
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(3);
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat2.addUpdateListener(anonymousClass12);
        valueAnimatorOfFloat.setInterpolator(new COUILinearInterpolator());
        valueAnimatorOfFloat2.setInterpolator(new COUILinearInterpolator());
        valueAnimatorOfFloat.setDuration(800L);
        valueAnimatorOfFloat2.setDuration(800L);
        AnonymousClass7 anonymousClass7 = new AnonymousClass7();
        anonymousClass7.this$0 = this;
        anonymousClass7.val$animatorY = valueAnimatorOfFloat2;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addListener(anonymousClass7);
        this.mFailedAnimator = valueAnimatorOfFloat;
        return valueAnimatorOfFloat;
    }

    public final ValueAnimator createMorphingAnimationFilledToOutLined() {
        ValueAnimator valueAnimator = this.mDeleteAnimator;
        if (valueAnimator != null) {
            return valueAnimator;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(255, 0);
        this.mDeleteAnimator = valueAnimatorOfInt;
        valueAnimatorOfInt.setInterpolator(this.mDeleteAnimatorInterpolator);
        this.mDeleteAnimator.setDuration(230L);
        ValueAnimator valueAnimator2 = this.mDeleteAnimator;
        int i = 1;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator2.addUpdateListener(anonymousClass1);
        ValueAnimator valueAnimator3 = this.mDeleteAnimator;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(i);
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator3.addListener(anonymousClass2);
        return this.mDeleteAnimator;
    }

    public final ValueAnimator createMorphingAnimationOutLinedToFilled() {
        ValueAnimator valueAnimator = this.mAddAnimator;
        if (valueAnimator != null) {
            return valueAnimator;
        }
        int i = 0;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 255);
        this.mAddAnimator = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(230L);
        ValueAnimator valueAnimator2 = this.mAddAnimator;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator2.addUpdateListener(anonymousClass1);
        ValueAnimator valueAnimator3 = this.mAddAnimator;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(i);
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator3.addListener(anonymousClass2);
        return this.mAddAnimator;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        SimpleLockTouchHelper simpleLockTouchHelper = this.mTouchHelper;
        if (simpleLockTouchHelper == null || !simpleLockTouchHelper.dispatchHoverEvent(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public final void drawFilledRectangle(Canvas canvas, int i, int i2, int i3, int i4) {
        Drawable drawableNewDrawable = this.mFilledRectangleDrawable.getConstantState().newDrawable();
        this.mDrawable = drawableNewDrawable;
        float f = this.mTransitionX;
        drawableNewDrawable.setBounds((int) (i + f), 0, (int) (i2 + f), i3);
        this.mDrawable.setAlpha(i4 > 0 ? 255 : 0);
        this.mDrawable.draw(canvas);
    }

    public final void drawFilledRectangleWithAlphaChange(Canvas canvas, int i, int i2, int i3, int i4) {
        Drawable drawableNewDrawable = this.mFilledRectangleDrawable.getConstantState().newDrawable();
        this.mDrawable = drawableNewDrawable;
        float f = this.mTransitionX;
        drawableNewDrawable.setBounds((int) (i + f), 0, (int) (i2 + f), i3);
        this.mDrawable.setAlpha(i4);
        this.mDrawable.draw(canvas);
    }

    public final void drawOutLinedRectangle(Canvas canvas, int i, int i2, int i3) {
        Drawable drawableNewDrawable = this.mOutlinedRectangleDrawable.getConstantState().newDrawable();
        this.mDrawable = drawableNewDrawable;
        float f = this.mTransitionX;
        drawableNewDrawable.setBounds((int) (i + f), 0, (int) (i2 + f), i3);
        this.mDrawable.draw(canvas);
    }

    public final void drawPreviousState(Canvas canvas, int i) {
        int i2 = this.mCodeImageStart;
        int i3 = this.mDrawableHeight;
        int iJudgeType = judgeType();
        for (int i4 = 0; i4 < iJudgeType; i4++) {
            int i5 = this.mDrawableWidth + i2;
            if (i4 <= i) {
                drawFilledRectangle(canvas, i2, i5, i3);
            }
            if (i4 > i) {
                drawOutLinedRectangle(canvas, i2, i5, i3);
            }
            i2 = this.mRectanglePadding + i5;
        }
    }

    public Animator getAddAnimator() {
        return createMorphingAnimationOutLinedToFilled();
    }

    public Animator getDeleteAnimator() {
        return createMorphingAnimationFilledToOutLined();
    }

    public Animator getFailedAnimator() {
        this.mIsVibrator = true;
        return createFailedAnimator();
    }

    public final int judgeType() {
        int i = this.mRectangleNum;
        if (i == 4) {
            return 4;
        }
        return i == 6 ? 6 : -1;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.animationMode;
        if (i6 == 1) {
            int i7 = this.mCodeNumber;
            int i8 = i7 + 1;
            int i9 = this.mCodeImageStart;
            int i10 = this.mDrawableHeight;
            if (this.fto_lastDraw) {
                this.animationMode = 0;
                drawPreviousState(canvas, i7);
                return;
            }
            int iJudgeType = judgeType();
            int i11 = i9;
            int i12 = 0;
            while (i12 < iJudgeType) {
                int i13 = this.mDrawableWidth + i11;
                drawOutLinedRectangle(canvas, i11, i13, i10);
                if (i12 < i8) {
                    drawFilledRectangle(canvas, i11, i13, i10);
                }
                int i14 = i10;
                if (i12 == i8) {
                    drawFilledRectangleWithAlphaChange(canvas, i11, i13, i14, this.mOpacity);
                }
                i11 = i13 + this.mRectanglePadding;
                i12++;
                i10 = i14;
            }
            return;
        }
        if (i6 == 2) {
            int i15 = this.mCodeNumber;
            int i16 = this.mCodeImageStart;
            int i17 = this.mDrawableHeight;
            if (this.otf_lastDraw) {
                this.animationMode = 0;
                drawPreviousState(canvas, i15);
                return;
            }
            int iJudgeType2 = judgeType();
            int i18 = 0;
            while (i18 < iJudgeType2) {
                int i19 = this.mDrawableWidth + i16;
                drawOutLinedRectangle(canvas, i16, i19, i17);
                if (i18 < i15) {
                    drawFilledRectangle(canvas, i16, i19, i17);
                }
                if (i18 == i15) {
                    i = i17;
                    drawFilledRectangle(canvas, i16, i19, i, this.mOpacity);
                } else {
                    i = i17;
                }
                i16 = i16 + this.mDrawableWidth + this.mRectanglePadding;
                i18++;
                i17 = i;
            }
            return;
        }
        if (i6 == 3) {
            int i20 = this.mRectanglesNumber;
            int i21 = this.mCodeImageStart;
            int i22 = this.mDrawableHeight;
            if (this.fto_lastDraw) {
                drawPreviousState(canvas, this.mCodeNumber);
                this.animationMode = 0;
                return;
            }
            int iJudgeType3 = judgeType();
            int i23 = 0;
            while (i23 < iJudgeType3) {
                int i24 = this.mDrawableWidth + i21;
                drawOutLinedRectangle(canvas, i21, i24, i22);
                if (i23 <= i20) {
                    i2 = i22;
                    i3 = i24;
                    drawFilledRectangleWithAlphaChange(canvas, i21, i3, i2, this.mOpacity);
                } else {
                    i2 = i22;
                    i3 = i24;
                }
                i21 = this.mRectanglePadding + i3;
                i23++;
                i22 = i2;
            }
            return;
        }
        if (i6 != 4) {
            int i25 = this.mCodeNumber;
            if (i6 != 5) {
                drawPreviousState(canvas, i25);
                return;
            }
            int i26 = this.mCodeImageStart;
            int i27 = this.mDrawableHeight;
            if (this.fail_lastDraw) {
                this.animationMode = 0;
                this.mDrawFailedAnimation = false;
                this.mCodeNumber = -1;
                drawPreviousState(canvas, -1);
                return;
            }
            int iJudgeType4 = judgeType();
            for (int i28 = 0; i28 < iJudgeType4; i28++) {
                int i29 = this.mDrawableWidth + i26;
                Drawable drawableNewDrawable = this.mOutlinedRectangleDrawable.getConstantState().newDrawable();
                this.mDrawable = drawableNewDrawable;
                float f = this.mTransitionX;
                drawableNewDrawable.setBounds((int) (i26 + f), 0, (int) (i29 + f), i27);
                this.mDrawable.draw(canvas);
                i26 = i26 + this.mDrawableWidth + this.mRectanglePadding;
            }
            return;
        }
        int i30 = this.mRectanglesNumber;
        int i31 = this.mCodeImageStart;
        int i32 = this.mDrawableHeight;
        if (this.otf_lastDraw) {
            drawPreviousState(canvas, this.mCodeNumber);
            this.animationMode = 0;
            return;
        }
        int iJudgeType5 = judgeType();
        int i33 = 0;
        while (i33 < iJudgeType5) {
            int i34 = this.mDrawableWidth + i31;
            drawOutLinedRectangle(canvas, i31, i34, i32);
            if (i33 <= i30) {
                drawFilledRectangle(canvas, i31, i34, i32);
            }
            if (i33 > i30) {
                i4 = i32;
                i5 = i34;
                drawFilledRectangle(canvas, i31, i5, i4, this.mOpacity);
            } else {
                i4 = i32;
                i5 = i34;
            }
            i31 = this.mRectanglePadding + i5;
            i33++;
            i32 = i4;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.mContentWidth = size;
        this.mCodeImageStart = (size - this.mRectanglesWidth) / 2;
        setMeasuredDimension(size, this.mDrawableHeight);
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
            ValueAnimator valueAnimatorCreateMorphingAnimationOutLinedToFilled = createMorphingAnimationOutLinedToFilled();
            this.mAddAnimator = valueAnimatorCreateMorphingAnimationOutLinedToFilled;
            valueAnimatorCreateMorphingAnimationOutLinedToFilled.start();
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
        ValueAnimator valueAnimator2 = this.mAddAnimator;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.mAddAnimator.end();
        }
        LinkedList linkedList = this.mNumberStrList;
        if (linkedList != null) {
            linkedList.clear();
        }
        this.animationMode = 3;
        this.mRectanglesNumber = this.mCodeNumber;
        this.mCodeNumber = -1;
        ValueAnimator valueAnimatorCreateMorphingAnimationFilledToOutLined = createMorphingAnimationFilledToOutLined();
        this.mDeleteAnimator = valueAnimatorCreateMorphingAnimationFilledToOutLined;
        valueAnimatorCreateMorphingAnimationFilledToOutLined.start();
    }

    public void setDeleteLast(boolean z) {
        LinkedList linkedList = this.mNumberStrList;
        if (linkedList != null && !linkedList.isEmpty()) {
            String str = this.mDecription;
            if (str != null && this.mNumberStrList != null) {
                this.mDecription = str.replace('y', String.valueOf(this.mRectangleNum).charAt(0));
                announceForAccessibility(this.mDecription.replace('x', String.valueOf(this.mNumberStrList.size()).charAt(0)));
            }
        }
        int i = this.mRectangleNum;
        if (i == 4) {
            int i2 = this.mCodeNumber;
            if (i2 == -1 || this.mDrawFailedAnimation || i2 >= 3 || !z) {
                return;
            }
            Animator animator = this.mFailedAnimator;
            if (animator != null && animator.isRunning()) {
                return;
            }
        } else if (i == 6) {
            int i3 = this.mCodeNumber;
            if (i3 == -1 || this.mDrawFailedAnimation || i3 >= 5 || !z) {
                return;
            }
            Animator animator2 = this.mFailedAnimator;
            if (animator2 != null && animator2.isRunning()) {
                return;
            }
        }
        int i4 = this.mCodeNumber - 1;
        this.mCodeNumber = i4;
        if (i4 < -1) {
            this.mCodeNumber = -1;
            return;
        }
        ValueAnimator valueAnimator = this.mDeleteAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mDeleteAnimator.end();
        }
        ValueAnimator valueAnimator2 = this.mAddAnimator;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.mAddAnimator.end();
        }
        this.animationMode = 1;
        ValueAnimator valueAnimatorCreateMorphingAnimationFilledToOutLined = createMorphingAnimationFilledToOutLined();
        this.mDeleteAnimator = valueAnimatorCreateMorphingAnimationFilledToOutLined;
        valueAnimatorCreateMorphingAnimationFilledToOutLined.start();
    }

    public void setFailed(boolean z) {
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
    }

    public void setOneCode(int i) {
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
        ValueAnimator valueAnimator = this.mDeleteAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mDeleteAnimator.end();
        }
        ValueAnimator valueAnimator2 = this.mAddAnimator;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.mAddAnimator.end();
        }
        this.animationMode = 2;
        this.mCodeNumber++;
        ValueAnimator valueAnimatorCreateMorphingAnimationOutLinedToFilled = createMorphingAnimationOutLinedToFilled();
        this.mAddAnimator = valueAnimatorCreateMorphingAnimationOutLinedToFilled;
        valueAnimatorCreateMorphingAnimationOutLinedToFilled.start();
        if (this.mNumberStrList != null) {
            String strValueOf = String.valueOf(i);
            int i3 = this.mCodeNumber;
            int i4 = this.mRectangleNum - 1;
            LinkedList linkedList = this.mNumberStrList;
            if (i3 != i4) {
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
    }

    @Override // android.view.View
    public void setScaleY(float f) {
    }

    public void setSimpleLockType(int i) {
        if (i == 0) {
            this.mRectangleNum = 4;
            this.mRectanglesWidth = (this.mRectanglePadding * 3) + (this.mDrawableWidth * 4);
        } else if (i == 1) {
            this.mRectangleNum = 6;
            this.mRectanglesWidth = (this.mRectanglePadding * 5) + (this.mDrawableWidth * 6);
        }
        this.mCodeImageStart = (this.mContentWidth - this.mRectanglesWidth) / 2;
        invalidate();
    }

    public final void drawFilledRectangle(Canvas canvas, int i, int i2, int i3) {
        Drawable drawableNewDrawable = this.mFilledRectangleDrawable.getConstantState().newDrawable();
        this.mDrawable = drawableNewDrawable;
        float f = this.mTransitionX;
        drawableNewDrawable.setBounds((int) (i + f), 0, (int) (i2 + f), i3);
        this.mDrawable.draw(canvas);
    }

    public SubCOUISimpleLock(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.couiSimpleLockStyle);
    }

    public SubCOUISimpleLock(Context context) {
        this(context, null);
    }
}
