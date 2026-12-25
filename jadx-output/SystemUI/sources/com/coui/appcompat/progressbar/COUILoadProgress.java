package com.coui.appcompat.progressbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatButton;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.core.view.ViewCompat;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.support.progressbar.R$styleable;
import java.lang.invoke.VarHandle;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUILoadProgress extends AppCompatButton {
    public boolean mBroadcasting;
    public Drawable mButtonDrawable;
    public Drawable mButtonDrawableReverseColor;
    public int mButtonResource;
    public boolean mIsUpdateWithAnimation;
    public int mMax;
    public OnStateChangeListener mOnStateChangeListener;
    public OnStateChangeListener mOnStateChangeWidgetListener;
    public int mProgress;
    public int mState;
    public float mVisualProgress;
    public final AnonymousClass1 mVisualProgressProperty;
    public COUISpringAnimation mVisualProgressSpringAnimation;
    public static final int[] DEFAULT_SET = {R.attr.coui_state_default};
    public static final int[] WAIT_SET = {R.attr.coui_state_wait};
    public static final int[] FAIL_SET = {R.attr.coui_state_fail};
    public static final int[] ING_SET = {R.attr.coui_state_ing};

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.progressbar.COUILoadProgress$2, reason: invalid class name */
    public final class AnonymousClass2 implements COUIDynamicAnimation.OnAnimationEndListener {
        public /* synthetic */ COUILoadProgress this$0;

        @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
        public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
            this.this$0.mIsUpdateWithAnimation = false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnProgressAnimationUpdateListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnStateChangeListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new AnonymousClass1();
        public int mProgress;
        public int mState;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.coui.appcompat.progressbar.COUILoadProgress$SavedState$1, reason: invalid class name */
        public final class AnonymousClass1 implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel);
                savedState.mState = ((Integer) parcel.readValue(null)).intValue();
                savedState.mProgress = ((Integer) parcel.readValue(null)).intValue();
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("CompoundButton.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" mState = ");
            sb.append(this.mState);
            sb.append(" mProgress = ");
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.mProgress, "}", sb);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeValue(Integer.valueOf(this.mState));
            parcel.writeValue(Integer.valueOf(this.mProgress));
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.coui.appcompat.progressbar.COUILoadProgress$1] */
    public COUILoadProgress(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        this.mVisualProgressProperty = new FloatPropertyCompat() { // from class: com.coui.appcompat.progressbar.COUILoadProgress.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final /* bridge */ /* synthetic */ float getValue(Object obj) {
                return 0.0f;
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                COUILoadProgress cOUILoadProgress = COUILoadProgress.this;
                cOUILoadProgress.mVisualProgress = f;
                cOUILoadProgress.invalidate();
            }
        };
        this.mIsUpdateWithAnimation = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUILoadProgress, i, i2);
        int integer = typedArrayObtainStyledAttributes.getInteger(4, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        if (drawable != null) {
            setButtonDrawable(drawable);
        }
        setProgress(typedArrayObtainStyledAttributes.getInt(3, this.mProgress));
        setState(integer);
        typedArrayObtainStyledAttributes.recycle();
        this.mProgress = 0;
        this.mMax = 100;
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        if (this.mButtonDrawable != null) {
            this.mButtonDrawable.setState(getDrawableState());
            invalidate();
        }
    }

    public int getMax() {
        return this.mMax;
    }

    public int getProgress() {
        return this.mProgress;
    }

    public int getState() {
        return this.mState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.mButtonDrawable;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (getState() == 0) {
            Button.mergeDrawableStates(iArrOnCreateDrawableState, DEFAULT_SET);
        }
        if (getState() == 1) {
            Button.mergeDrawableStates(iArrOnCreateDrawableState, ING_SET);
        }
        if (getState() == 2) {
            Button.mergeDrawableStates(iArrOnCreateDrawableState, WAIT_SET);
        }
        if (getState() == 3) {
            Button.mergeDrawableStates(iArrOnCreateDrawableState, FAIL_SET);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        COUISpringAnimation cOUISpringAnimation = this.mVisualProgressSpringAnimation;
        if (cOUISpringAnimation != null && cOUISpringAnimation.mRunning) {
            this.mIsUpdateWithAnimation = false;
            boolean zCanSkipToEnd = cOUISpringAnimation.canSkipToEnd();
            COUISpringAnimation cOUISpringAnimation2 = this.mVisualProgressSpringAnimation;
            if (zCanSkipToEnd) {
                cOUISpringAnimation2.skipToEnd();
            } else {
                cOUISpringAnimation2.cancel();
            }
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setState(savedState.mState);
        setProgress(savedState.mProgress);
        requestLayout();
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        setFreezesText(true);
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.mState = getState();
        savedState.mProgress = this.mProgress;
        return savedState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 8 || i == 4) {
            COUISpringAnimation cOUISpringAnimation = this.mVisualProgressSpringAnimation;
            if (cOUISpringAnimation != null && cOUISpringAnimation.mRunning) {
                this.mIsUpdateWithAnimation = false;
                boolean zCanSkipToEnd = cOUISpringAnimation.canSkipToEnd();
                COUISpringAnimation cOUISpringAnimation2 = this.mVisualProgressSpringAnimation;
                if (zCanSkipToEnd) {
                    cOUISpringAnimation2.skipToEnd();
                } else {
                    cOUISpringAnimation2.cancel();
                }
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public final boolean performClick() {
        int i = this.mState;
        if (i == 0) {
            setState(1);
        } else if (i == 1) {
            setState(2);
        } else if (i == 2 || i == 3) {
            setState(1);
        }
        return super.performClick();
    }

    public void setButtonDrawable(Drawable drawable) {
        if (drawable == null) {
            this.mButtonDrawable = null;
            this.mButtonDrawableReverseColor = null;
            this.mButtonResource = 0;
            return;
        }
        Drawable drawable2 = this.mButtonDrawable;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.mButtonDrawable);
        }
        drawable.setCallback(this);
        drawable.setState(getDrawableState());
        drawable.setVisible(getVisibility() == 0, false);
        this.mButtonDrawable = drawable;
        this.mButtonDrawableReverseColor = drawable.getConstantState().newDrawable();
        this.mButtonDrawable.setState(null);
        setMinHeight(this.mButtonDrawable.getIntrinsicHeight());
        refreshDrawableState();
    }

    public void setMax(int i) {
        if (i < 0) {
            i = 0;
        }
        if (i != this.mMax) {
            this.mMax = i;
            if (this.mProgress > i) {
                this.mProgress = i;
            }
            invalidate();
        }
    }

    public void setOnStateChangeListener(OnStateChangeListener onStateChangeListener) {
        this.mOnStateChangeListener = onStateChangeListener;
    }

    public void setOnStateChangeWidgetListener(OnStateChangeListener onStateChangeListener) {
        this.mOnStateChangeWidgetListener = onStateChangeListener;
    }

    public void setProgress(int i) {
        if (i < 0) {
            i = 0;
        }
        int i2 = this.mMax;
        if (i > i2) {
            i = i2;
        }
        int i3 = this.mProgress;
        if (i != i3) {
            this.mProgress = i;
        }
        if (this.mVisualProgressSpringAnimation == null) {
            this.mVisualProgressSpringAnimation = new COUISpringAnimation(this.mVisualProgressProperty, Float.valueOf(this.mVisualProgress));
            this.mVisualProgressSpringAnimation.setSpring(ChildHelper$$ExternalSyntheticOutline0.m(0.0f, 1.0f));
            COUISpringAnimation cOUISpringAnimation = this.mVisualProgressSpringAnimation;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            cOUISpringAnimation.addEndListener(anonymousClass2);
        }
        COUISpringAnimation cOUISpringAnimation2 = this.mVisualProgressSpringAnimation;
        if (cOUISpringAnimation2.mRunning) {
            this.mIsUpdateWithAnimation = true;
            cOUISpringAnimation2.animateToFinalPosition(this.mProgress * 1.0f);
            return;
        }
        float f = i3 * 1.0f;
        this.mVisualProgress = f;
        if (Math.abs(f - this.mProgress) <= 1.0E-7f) {
            this.mIsUpdateWithAnimation = false;
            invalidate();
            return;
        }
        this.mVisualProgressSpringAnimation.setStartValue(this.mVisualProgress);
        this.mVisualProgressSpringAnimation.animateToFinalPosition(this.mProgress * 1.0f);
        this.mVisualProgressSpringAnimation.setStartVelocity(0.0f);
        this.mVisualProgressSpringAnimation.start();
        this.mIsUpdateWithAnimation = true;
    }

    public void setState(int i) {
        if (this.mState != i) {
            this.mState = i;
            refreshDrawableState();
            if (this.mBroadcasting) {
                return;
            }
            this.mBroadcasting = true;
            this.mBroadcasting = false;
        }
    }

    public void setVisualProgressAnimationListener(OnProgressAnimationUpdateListener onProgressAnimationUpdateListener) {
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.mButtonDrawable;
    }

    public void setButtonDrawable(int i) {
        if (i == 0 || i != this.mButtonResource) {
            this.mButtonResource = i;
            setButtonDrawable(i != 0 ? getResources().getDrawable(this.mButtonResource) : null);
        }
    }

    public COUILoadProgress(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.couiLoadProgressStyle);
    }

    public COUILoadProgress(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R.style.Widget_COUI_COUILoadProgress);
    }

    public COUILoadProgress(Context context) {
        this(context, null);
    }
}
