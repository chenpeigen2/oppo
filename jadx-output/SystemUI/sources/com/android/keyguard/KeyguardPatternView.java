package com.android.keyguard;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.RelativeLayout;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.internal.widget.LockPatternView;
import com.android.keyguard.KeyguardInputView;
import com.android.settingslib.animation.AppearAnimationCreator;
import com.android.settingslib.animation.AppearAnimationUtils;
import com.android.settingslib.animation.DisappearAnimationUtils;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class KeyguardPatternView extends KeyguardInputView implements AppearAnimationCreator {
    public static final /* synthetic */ int $r8$clinit = 0;
    public boolean mAlreadyUsingSplitBouncer;
    public final AppearAnimationUtils mAppearAnimationUtils;
    public ConstraintLayout mContainerConstraintLayout;
    public MotionLayout mContainerMotionLayout;
    public final DisappearAnimationUtils mDisappearAnimationUtils;
    public final DisappearAnimationUtils mDisappearAnimationUtilsLocked;
    public View mEcaView;
    public boolean mIsSmallLockScreenLandscapeEnabled;
    public int mLastDevicePosture;
    public long mLastPokeTime;
    public final Rect mLockPatternScreenBounds;
    public LockPatternView mLockPatternView;
    public BouncerKeyguardMessageArea mSecurityMessageDisplay;
    public final Rect mTempRect;
    public final int[] mTmpPosition;

    public KeyguardPatternView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mTmpPosition = new int[2];
        this.mTempRect = new Rect();
        this.mLockPatternScreenBounds = new Rect();
        this.mLastPokeTime = -7000L;
        this.mAlreadyUsingSplitBouncer = false;
        this.mIsSmallLockScreenLandscapeEnabled = false;
        this.mLastDevicePosture = 0;
        this.mAppearAnimationUtils = new AppearAnimationUtils(context, 220L, 1.5f, 2.0f, AnimationUtils.loadInterpolator(((RelativeLayout) this).mContext, R.interpolator.linear_out_slow_in));
        this.mDisappearAnimationUtils = new DisappearAnimationUtils(context, 125L, 1.2f, 0.6f, AnimationUtils.loadInterpolator(((RelativeLayout) this).mContext, R.interpolator.fast_out_linear_in));
        this.mDisappearAnimationUtilsLocked = new DisappearAnimationUtils(context, 187L, 1.2f, 0.6f, AnimationUtils.loadInterpolator(((RelativeLayout) this).mContext, R.interpolator.fast_out_linear_in));
    }

    @Override // com.android.settingslib.animation.AppearAnimationCreator
    public final void createAnimation(Object obj, long j, long j2, float f, boolean z, Interpolator interpolator, Runnable runnable) {
        LockPatternView.CellState cellState = (LockPatternView.CellState) obj;
        LockPatternView lockPatternView = this.mLockPatternView;
        float f2 = 0.0f;
        float f3 = z ? 1.0f : 0.0f;
        float f4 = 0.0f;
        if (z) {
            f2 = f;
        }
        float f5 = 0.0f;
        if (!z) {
            f4 = f;
        }
        if (!z) {
            f5 = 1.0f;
        }
        lockPatternView.startCellStateAnimation(cellState, 1.0f, f3, f2, f4, f5, 1.0f, j, j2, interpolator, runnable);
        if (runnable != null) {
            AppearAnimationUtils appearAnimationUtils = this.mAppearAnimationUtils;
            View view = this.mEcaView;
            appearAnimationUtils.getClass();
            AppearAnimationUtils.createAnimation(view, j, j2, f, z, interpolator, null, null);
        }
    }

    @Override // com.android.keyguard.KeyguardInputView
    public final boolean disallowInterceptTouch(MotionEvent motionEvent) {
        return !this.mLockPatternView.isEmpty() || this.mLockPatternScreenBounds.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
    }

    public final void enableClipping(boolean z) {
        if (this.mContainerConstraintLayout != null) {
            setClipChildren(z);
            this.mContainerConstraintLayout.setClipToPadding(z);
            this.mContainerConstraintLayout.setClipChildren(z);
        }
        if (this.mContainerMotionLayout != null) {
            setClipChildren(z);
            this.mContainerMotionLayout.setClipToPadding(z);
            this.mContainerMotionLayout.setClipChildren(z);
        }
    }

    @Override // com.android.keyguard.KeyguardInputView
    public CharSequence getTitle() {
        return getResources().getString(R.string.mediasize_japanese_kaku2);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mSecurityMessageDisplay = (BouncerKeyguardMessageArea) findViewById(com.android.systemui.R.id.bouncer_message_area);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        updateMargins$1();
    }

    public final void onDevicePostureChanged(int i) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        if (this.mLastDevicePosture == i) {
            return;
        }
        this.mLastDevicePosture = i;
        if (this.mIsSmallLockScreenLandscapeEnabled) {
            boolean z = i == 1 && getResources().getConfiguration().orientation == 2 && getResources().getBoolean(com.android.systemui.R.bool.update_bouncer_constraints);
            if (this.mAlreadyUsingSplitBouncer != z) {
                updateConstraints(z);
            }
        }
        updateMargins$1();
    }

    @Override // com.android.keyguard.KeyguardInputView, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        LockPatternView lockPatternViewFindViewById = findViewById(com.android.systemui.R.id.lockPatternView);
        this.mLockPatternView = lockPatternViewFindViewById;
        lockPatternViewFindViewById.setDotColors(((RelativeLayout) this).mContext.getColor(R.color.primary_text_holo_light), ((RelativeLayout) this).mContext.getColor(R.color.primary_text_default_material_dark));
        this.mLockPatternView.setColors(((RelativeLayout) this).mContext.getColor(R.color.profile_badge_2), 0, 0);
        this.mLockPatternView.setDotSizes(getResources().getDimensionPixelSize(com.android.systemui.R.dimen.keyguard_pattern_dot_size), getResources().getDimensionPixelSize(com.android.systemui.R.dimen.keyguard_pattern_activated_dot_size));
        this.mLockPatternView.setPathWidth(getResources().getDimensionPixelSize(com.android.systemui.R.dimen.keyguard_pattern_stroke_width));
        this.mEcaView = findViewById(com.android.systemui.R.id.keyguard_selector_fade_container);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.mLockPatternView.getLocationOnScreen(this.mTmpPosition);
        Rect rect = this.mLockPatternScreenBounds;
        int i5 = this.mTmpPosition[0];
        rect.set(i5 - 40, r3[1] - 40, this.mLockPatternView.getWidth() + i5 + 40, this.mLockPatternView.getHeight() + this.mTmpPosition[1] + 40);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.mLastPokeTime;
        if (zOnTouchEvent && jElapsedRealtime > 6900) {
            this.mLastPokeTime = SystemClock.elapsedRealtime();
        }
        this.mTempRect.set(0, 0, 0, 0);
        offsetRectIntoDescendantCoords(this.mLockPatternView, this.mTempRect);
        Rect rect = this.mTempRect;
        motionEvent.offsetLocation(rect.left, rect.top);
        boolean z = this.mLockPatternView.dispatchTouchEvent(motionEvent) || zOnTouchEvent;
        Rect rect2 = this.mTempRect;
        motionEvent.offsetLocation(-rect2.left, -rect2.top);
        return z;
    }

    public void setIsLockScreenLandscapeEnabled(boolean z) {
        this.mIsSmallLockScreenLandscapeEnabled = z;
        if (z) {
            this.mContainerMotionLayout = (MotionLayout) findViewById(com.android.systemui.R.id.pattern_container);
        } else {
            this.mContainerConstraintLayout = (ConstraintLayout) findViewById(com.android.systemui.R.id.pattern_container);
        }
    }

    @Override // com.android.keyguard.KeyguardInputView
    public final void startAppearAnimation() {
        enableClipping(false);
        setAlpha(0.0f);
        setTranslationY(this.mAppearAnimationUtils.getStartTranslation());
        AppearAnimationUtils.startTranslationYAnimation(this, 0L, 500L, 0.0f, this.mAppearAnimationUtils.getInterpolator(), new KeyguardInputView.AnonymousClass1(18));
        LockPatternView lockPatternView = this.mLockPatternView;
        KeyguardPatternView$$ExternalSyntheticLambda0 keyguardPatternView$$ExternalSyntheticLambda0 = new KeyguardPatternView$$ExternalSyntheticLambda0(0);
        keyguardPatternView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        lockPatternView.post(keyguardPatternView$$ExternalSyntheticLambda0);
        if (TextUtils.isEmpty(this.mSecurityMessageDisplay.getText())) {
            return;
        }
        AppearAnimationUtils.createAnimation(this.mSecurityMessageDisplay, 0L, 220L, this.mAppearAnimationUtils.getStartTranslation(), true, this.mAppearAnimationUtils.getInterpolator(), null, null);
    }

    @Override // com.android.keyguard.KeyguardInputView
    public final void updateConstraints(boolean z) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        if (this.mIsSmallLockScreenLandscapeEnabled) {
            this.mAlreadyUsingSplitBouncer = z;
            if (z) {
                this.mContainerMotionLayout.jumpToState(com.android.systemui.R.id.split_constraints);
                this.mContainerMotionLayout.setMaxWidth(Integer.MAX_VALUE);
                return;
            }
            if (this.mLastDevicePosture == 2 && ((RelativeLayout) this).mContext.getResources().getConfiguration().orientation == 1) {
                this.mContainerMotionLayout.jumpToState(com.android.systemui.R.id.half_folded_single_constraints);
            } else {
                this.mContainerMotionLayout.jumpToState(com.android.systemui.R.id.single_constraints);
            }
            this.mContainerMotionLayout.setMaxWidth(getResources().getDimensionPixelSize(com.android.systemui.R.dimen.biometric_auth_pattern_view_max_size));
        }
    }

    public final void updateMargins$1() throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        if (this.mIsSmallLockScreenLandscapeEnabled) {
            if (this.mAlreadyUsingSplitBouncer) {
                return;
            }
            int i = (this.mLastDevicePosture == 2 && ((RelativeLayout) this).mContext.getResources().getConfiguration().orientation == 1) ? com.android.systemui.R.id.half_folded_single_constraints : com.android.systemui.R.id.single_constraints;
            if (this.mContainerMotionLayout.getCurrentState() != i) {
                this.mContainerMotionLayout.transitionToState(i);
                return;
            }
            return;
        }
        float f = ((RelativeLayout) this).mContext.getResources().getFloat(com.android.systemui.R.dimen.half_opened_bouncer_height_ratio);
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(this.mContainerConstraintLayout);
        if (this.mLastDevicePosture != 2) {
            f = 0.0f;
        }
        constraintSet.setGuidelinePercent(com.android.systemui.R.id.pattern_top_guideline, f);
        constraintSet.applyTo(this.mContainerConstraintLayout);
    }

    public KeyguardPatternView(Context context) {
        this(context, null);
    }
}
