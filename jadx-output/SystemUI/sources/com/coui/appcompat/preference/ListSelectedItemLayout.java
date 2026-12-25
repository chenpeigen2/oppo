package com.coui.appcompat.preference;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.PathInterpolator;
import com.coui.appcompat.animation.COUILinearInterpolator;
import com.coui.appcompat.list.ConfigurationChangedListener;
import com.coui.appcompat.list.ICardListSelectedItem;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.coui.appcompat.state.COUIMaskEffectDrawable;
import com.coui.appcompat.state.COUIStateEffectDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class ListSelectedItemLayout extends COUICheckedLinearLayout implements ICardListSelectedItem {
    public boolean mBackgroundAnimationEnabled;
    public boolean mConsumeDispatchingEventForState;
    public final RectF mLayoutRect;
    public final COUIMaskEffectDrawable mMaskDrawable;
    public final COUIStateEffectDrawable mStateEffectBackground;

    public ListSelectedItemLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        RectF rectF = new RectF();
        this.mLayoutRect = rectF;
        this.mBackgroundAnimationEnabled = true;
        this.mConsumeDispatchingEventForState = false;
        new PathInterpolator(0.17f, 0.17f, 0.67f, 1.0f);
        new COUILinearInterpolator();
        this.mMaskDrawable = new COUIMaskEffectDrawable(getContext(), 1);
        Path layoutPath = getLayoutPath();
        COUIMaskEffectDrawable cOUIMaskEffectDrawable = this.mMaskDrawable;
        if (layoutPath != null) {
            cOUIMaskEffectDrawable.setMaskPath(layoutPath);
        } else {
            cOUIMaskEffectDrawable.setMaskRect(rectF, 0.0f, 0.0f);
        }
        Drawable[] drawableArr = new Drawable[2];
        drawableArr[0] = getBackground() == null ? new ColorDrawable(0) : getBackground();
        drawableArr[1] = this.mMaskDrawable;
        COUIStateEffectDrawable cOUIStateEffectDrawable = new COUIStateEffectDrawable(drawableArr);
        this.mStateEffectBackground = cOUIStateEffectDrawable;
        cOUIStateEffectDrawable.setAnimateEnabled(this.mBackgroundAnimationEnabled);
        super.setBackground(this.mStateEffectBackground);
        setDefaultFocusHighlightEnabled(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (this.mConsumeDispatchingEventForState) {
            if (isEnabled() && motionEvent.getActionMasked() == 9) {
                this.mMaskDrawable.setStateLocked(R.attr.state_hovered, true, true, true);
            }
            if (motionEvent.getActionMasked() == 10) {
                this.mMaskDrawable.setStateLocked(R.attr.state_hovered, false, false, true);
            }
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.mConsumeDispatchingEventForState) {
            handlePressAnimationInternal(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public Path getLayoutPath() {
        return null;
    }

    public final void handlePressAnimationInternal(MotionEvent motionEvent) {
        if (isEnabled() && isClickable() && this.mBackgroundAnimationEnabled) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1 || action == 3) {
                    startDisAppearAnimationOrNot$1();
                    return;
                }
                return;
            }
            COUIStateEffectDrawable cOUIStateEffectDrawable = this.mStateEffectBackground;
            if (cOUIStateEffectDrawable == null) {
                return;
            }
            cOUIStateEffectDrawable.setTouched(true);
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.mLayoutRect.set(0.0f, 0.0f, i, i2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.mConsumeDispatchingEventForState) {
            handlePressAnimationInternal(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        COUIStateEffectDrawable cOUIStateEffectDrawable = this.mStateEffectBackground;
        if (cOUIStateEffectDrawable == null) {
            super.setBackground(drawable);
        } else if (drawable == null) {
            cOUIStateEffectDrawable.setViewBackground(new ColorDrawable(0));
        } else {
            cOUIStateEffectDrawable.setViewBackground(drawable);
        }
    }

    @Deprecated
    public void setBackgroundAnimationDrawable(Drawable drawable) {
    }

    public void setBackgroundAnimationEnabled(boolean z) {
        this.mBackgroundAnimationEnabled = z;
        COUIStateEffectDrawable cOUIStateEffectDrawable = this.mStateEffectBackground;
        if (cOUIStateEffectDrawable == null) {
            return;
        }
        cOUIStateEffectDrawable.setAnimateEnabled(z);
    }

    public void setConfigurationChangeListener(ConfigurationChangedListener configurationChangedListener) {
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (!z && isEnabled()) {
            startDisAppearAnimationOrNot$1();
        }
        super.setEnabled(z);
    }

    public void setPositionInGroup(int i) {
    }

    public void setPressScaleEffectEnable(boolean z) {
        COUIStateEffectDrawable cOUIStateEffectDrawable = this.mStateEffectBackground;
        if (cOUIStateEffectDrawable == null) {
            return;
        }
        if (!z) {
            cOUIStateEffectDrawable.mEnableScaleEffect = false;
            COUIPressFeedbackHelper cOUIPressFeedbackHelper = cOUIStateEffectDrawable.mScaleHelper;
            if (cOUIPressFeedbackHelper != null) {
                cOUIPressFeedbackHelper.setTargetView(null);
                return;
            }
            return;
        }
        cOUIStateEffectDrawable.mEnableScaleEffect = true;
        COUIPressFeedbackHelper cOUIPressFeedbackHelper2 = cOUIStateEffectDrawable.mScaleHelper;
        if (cOUIPressFeedbackHelper2 == null) {
            cOUIStateEffectDrawable.mScaleHelper = new COUIPressFeedbackHelper(this, 0);
        } else {
            cOUIPressFeedbackHelper2.setTargetView(this);
            cOUIStateEffectDrawable.mScaleHelper.setViewType(0);
        }
    }

    public final void startDisAppearAnimationOrNot$1() {
        COUIStateEffectDrawable cOUIStateEffectDrawable = this.mStateEffectBackground;
        if (cOUIStateEffectDrawable == null) {
            return;
        }
        cOUIStateEffectDrawable.setTouched(false);
    }

    public ListSelectedItemLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ListSelectedItemLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public ListSelectedItemLayout(Context context) {
        this(context, null);
    }
}
