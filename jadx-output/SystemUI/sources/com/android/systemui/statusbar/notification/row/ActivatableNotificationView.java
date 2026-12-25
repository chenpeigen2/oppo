package com.android.systemui.statusbar.notification.row;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Point;
import android.util.AttributeSet;
import android.util.MathUtils;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.DependencyEx;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.R;
import com.android.systemui.shade.TouchLogger;
import com.android.systemui.statusbar.notification.FakeShadowView;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.SourceType;
import com.android.systemui.statusbar.notification.animation.RowAppearAnimationEx;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.StackStateAnimator$$ExternalSyntheticLambda1;
import com.android.systemui.statusbar.notification.stack.ViewState;
import com.android.systemui.util.ColorUtilKt;
import com.android.systemui.util.DumpUtilsKt;
import com.oplus.systemui.notification.NotificationExtFlag;
import com.oplus.systemui.statusbar.notification.row.NotificationBackgroundViewExtImp;
import com.oplus.systemui.statusbar.notification.row.OplusActivatableNotificationViewExImpl;
import com.oplusos.systemui.common.BaseViewBinder;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ActivatableNotificationView extends ExpandableOutlineView {
    public static final /* synthetic */ int $r8$clinit = 0;
    public OplusActivatableNotificationViewEx mActivatableViewEx;
    public float mAnimationTranslationY;
    public float mAppearAnimationFraction;
    public float mAppearAnimationTranslation;
    public ValueAnimator mAppearAnimator;
    public ValueAnimator mBackgroundColorAnimator;
    public NotificationBackgroundView mBackgroundNormal;
    public int mBgTint;
    public Interpolator mCurrentAppearInterpolator;
    public int mCurrentBackgroundTint;
    public boolean mDismissed;
    public boolean mDrawingAppearAnimation;
    public FakeShadowView mFakeShadow;
    public ActivatableNotificationView$$ExternalSyntheticLambda4 mFakeStartAppearAnimation;
    public boolean mIsHeadsUpAnimation;
    public boolean mIsHeadsUpCycling;
    public long mLastActionUpTime;
    public Configuration mLastInitRowBgConfiguration;
    public int mNormalColor;
    public int mNormalRippleColor;
    public final Set mOnDetachResetRoundness;
    public boolean mOnKeyguard;
    public int mOpaqueColor;
    public float mOverrideAmount;
    public int mOverrideTint;
    public boolean mRefocusOnDismiss;
    public final RowAppearAnimationEx mRowAppearAnimationEx;
    public boolean mShadowHidden;
    public int mStartTint;
    public Point mTargetPoint;
    public int mTargetTint;
    public int mTintedRippleColor;
    public Gefingerpoken mTouchHandler;

    /* renamed from: -$$Nest$mgetCujType, reason: not valid java name */
    public static int m6751$$Nest$mgetCujType(ActivatableNotificationView activatableNotificationView, boolean z) {
        return activatableNotificationView.mIsHeadsUpAnimation ? z ? 12 : 13 : z ? 14 : 15;
    }

    public ActivatableNotificationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mOnDetachResetRoundness = new HashSet();
        this.mBgTint = 0;
        this.mAppearAnimationFraction = -1.0f;
        this.mFakeStartAppearAnimation = null;
        this.mActivatableViewEx = (OplusActivatableNotificationViewEx) makeEx();
        this.mRowAppearAnimationEx = (RowAppearAnimationEx) DependencyEx.sDependency.getDependency(RowAppearAnimationEx.class);
        setClipChildren(false);
        setClipToPadding(false);
        updateColors$1();
    }

    private int getRippleColor() {
        return this.mBgTint != 0 ? this.mTintedRippleColor : this.mNormalRippleColor;
    }

    private void setContentAlpha(float f) {
        View contentView = getContentView();
        if (contentView.hasOverlappingRendering()) {
            contentView.setLayerType((f == 0.0f || f == 1.0f) ? 0 : 2, null);
        }
        contentView.setAlpha(f);
        if (f == 1.0f) {
            resetAllContentAlphas();
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.Roundable
    public void applyRoundnessAndInvalidate() {
        this.mBackgroundNormal.setRadius(getTopCornerRadius(), getBottomCornerRadius(), this.mOutlineViewEx.shouldUseSmoothClip());
        super.applyRoundnessAndInvalidate();
    }

    public final int calculateBgColor(boolean z, boolean z2) {
        int i;
        return (!z2 || this.mOverrideTint == 0) ? (!z || (i = this.mBgTint) == 0) ? usesTransparentBackground() ? this.mNormalColor : this.mOpaqueColor : i : NotificationUtils.interpolateColors(this.mOverrideAmount, calculateBgColor(z, false), this.mOverrideTint);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView
    public boolean childNeedsClipping(View view) {
        if (this.mActivatableViewEx.shouldClipBackgroundView(view)) {
            return true;
        }
        return super.childNeedsClipping(view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        this.mActivatableViewEx.getClass();
        ActivatableNotificationView activatableNotificationView = (ActivatableNotificationView) ((OplusActivatableNotificationViewExImpl) this.mActivatableViewEx).getView();
        if (activatableNotificationView != null) {
            if (activatableNotificationView.getClipBottomAmount() + activatableNotificationView.getClipTopAmount() > activatableNotificationView.getActualHeight()) {
                return;
            }
        }
        if (this.mDrawingAppearAnimation) {
            canvas.save();
            canvas.translate(0.0f, this.mAppearAnimationTranslation);
        }
        OplusActivatableNotificationViewEx oplusActivatableNotificationViewEx = this.mActivatableViewEx;
        float f = this.mDrawingAppearAnimation ? this.mAppearAnimationTranslation : 0.0f;
        OplusActivatableNotificationViewExImpl oplusActivatableNotificationViewExImpl = (OplusActivatableNotificationViewExImpl) oplusActivatableNotificationViewEx;
        NotificationBackgroundView notiBgView = oplusActivatableNotificationViewExImpl.getNotiBgView();
        if ((notiBgView != null ? notiBgView.getExt() : null) instanceof NotificationBackgroundViewExtImp) {
            NotificationBackgroundView notiBgView2 = oplusActivatableNotificationViewExImpl.getNotiBgView();
            notiBgView2.getClass();
            ((NotificationBackgroundViewExtImp) notiBgView2.getExt()).setAppearTranslation(f);
        }
        super.dispatchDraw(canvas);
        if (!this.mActivatableViewEx.getSkipNotificationSpotLightForCapture()) {
            this.mActivatableViewEx.drawNotificationSpotLightIfInstalled(this, canvas);
        }
        if (this.mDrawingAppearAnimation) {
            canvas.restore();
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return TouchLogger.logDispatchTouch(getClass().getSimpleName(), motionEvent, super.dispatchTouchEvent(motionEvent));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        this.mBackgroundNormal.setState(getDrawableState());
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        super.dump(DumpUtilsKt.asIndenting(printWriter), strArr);
    }

    public final void enableAppearDrawing(boolean z) {
        NotificationBackgroundViewExt ext;
        if (z != this.mDrawingAppearAnimation) {
            this.mDrawingAppearAnimation = z;
            NotificationBackgroundView notiBgView = ((OplusActivatableNotificationViewExImpl) this.mActivatableViewEx).getNotiBgView();
            if (notiBgView != null && (ext = notiBgView.getExt()) != null) {
                ext.setDrawingAppearAnimation(z);
            }
            if (!z) {
                RowAppearAnimationEx rowAppearAnimationEx = this.mRowAppearAnimationEx;
                if (rowAppearAnimationEx != null) {
                    rowAppearAnimationEx.resetAppearAnimation(this);
                }
                setContentAlpha(1.0f);
                this.mAppearAnimationFraction = -1.0f;
                setOutlineRect(null);
            }
            invalidate();
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final void fakeStartAppearAnimation(StackStateAnimator$$ExternalSyntheticLambda1 stackStateAnimator$$ExternalSyntheticLambda1) {
        this.mIsHeadsUpAnimation = true;
        Runnable runnable = this.mFakeStartAppearAnimation;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.mFakeStartAppearAnimation = null;
        }
        if (this.mAppearAnimator != null) {
            if (stackStateAnimator$$ExternalSyntheticLambda1 != null) {
                stackStateAnimator$$ExternalSyntheticLambda1.run();
            }
        } else {
            ActivatableNotificationView$$ExternalSyntheticLambda4 activatableNotificationView$$ExternalSyntheticLambda4 = new ActivatableNotificationView$$ExternalSyntheticLambda4();
            activatableNotificationView$$ExternalSyntheticLambda4.f$0 = this;
            activatableNotificationView$$ExternalSyntheticLambda4.f$1 = stackStateAnimator$$ExternalSyntheticLambda1;
            VarHandle.storeStoreFence();
            this.mFakeStartAppearAnimation = activatableNotificationView$$ExternalSyntheticLambda4;
            postDelayed(activatableNotificationView$$ExternalSyntheticLambda4, 400L);
        }
    }

    public long getAndResetLastActionUpTime() {
        long j = this.mLastActionUpTime;
        this.mLastActionUpTime = 0L;
        return j;
    }

    public float getAppearAnimationFraction() {
        return this.mAppearAnimationFraction;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView
    public int getBackgroundBottom() {
        int backgroundBottom = super.getBackgroundBottom();
        return this.mDrawingAppearAnimation ? backgroundBottom + ((int) this.mAppearAnimationTranslation) : backgroundBottom;
    }

    public int getBackgroundColorWithoutTint() {
        return calculateBgColor(false, false);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getBottomCornerRadius() {
        return super.getBottomCornerRadius();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getBottomRoundness() {
        return super.getBottomRoundness();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ Set getBottomRoundnessSources() {
        return super.getBottomRoundnessSources();
    }

    public abstract View getContentView();

    public int getCurrentBackgroundTint() {
        return this.mCurrentBackgroundTint;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public int getHeadsUpHeightWithoutHeader() {
        return getHeight();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getMaxRadius() {
        return super.getMaxRadius();
    }

    public int getNormalBgColor() {
        return this.mNormalColor;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getTopCornerRadius() {
        return super.getTopCornerRadius();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getTopRoundness() {
        return super.getTopRoundness();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ Set getTopRoundnessSources() {
        return super.getTopRoundnessSources();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float[] getUpdatedRadii() {
        return super.getUpdatedRadii();
    }

    public final void initBackground() {
        NotificationBackgroundView notificationBackgroundView = this.mBackgroundNormal;
        notificationBackgroundView.setCustomBackground(this.mExpandableViewEx.getCustomBackground(notificationBackgroundView.getContext()));
        NotificationBackgroundView notificationBackgroundView2 = this.mBackgroundNormal;
        usesTransparentBackground();
        notificationBackgroundView2.setBlurBackgroundEnabled(false);
        this.mActivatableViewEx.initRowBg(this.mBackgroundNormal);
    }

    public final void invalidate(boolean z) {
        ActivatableNotificationView activatableNotificationView;
        OplusActivatableNotificationViewEx oplusActivatableNotificationViewEx = this.mActivatableViewEx;
        if (oplusActivatableNotificationViewEx != null && (activatableNotificationView = (ActivatableNotificationView) ((OplusActivatableNotificationViewExImpl) oplusActivatableNotificationViewEx).getView()) != null) {
            if (activatableNotificationView.getClipBottomAmount() + activatableNotificationView.getClipTopAmount() > activatableNotificationView.getActualHeight()) {
                return;
            }
        }
        super.invalidate(z);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean isBackgroundOpaque() {
        return Color.alpha(this.mCurrentBackgroundTint) == 255;
    }

    public boolean isHeadsUp() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean isHeadsUpAppearAnimationRunning() {
        return !isHeadsUpAnimatingAway() && isHeadsUp() && isPinned() && ViewState.isAnimatingY(this);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean isHeadsUpDisappearAnimationRunning() {
        return isHeadsUpAnimatingAway() && !isHeadsUp() && ViewState.isAnimatingY(this);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView
    public BaseViewBinder makeEx() {
        if (this.mActivatableViewEx == null) {
            OplusActivatableNotificationViewEx oplusActivatableNotificationViewEx = (OplusActivatableNotificationViewEx) DependencyEx.sDependency.createNewInstance(OplusActivatableNotificationViewEx.class);
            this.mActivatableViewEx = oplusActivatableNotificationViewEx;
            oplusActivatableNotificationViewEx.bind(this);
        }
        return this.mActivatableViewEx;
    }

    public void onAppearAnimationFinished(boolean z, boolean z2) {
    }

    public void onAppearAnimationSkipped(boolean z) {
    }

    public void onAppearAnimationStarted(boolean z) {
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Configuration configuration2 = this.mLastInitRowBgConfiguration;
        if (configuration2 == null || !configuration2.equals(configuration)) {
            this.mLastInitRowBgConfiguration = new Configuration(configuration);
            this.mActivatableViewEx.initRowBg(this.mBackgroundNormal);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.mOnDetachResetRoundness.isEmpty()) {
            return;
        }
        Iterator it = ((HashSet) this.mOnDetachResetRoundness).iterator();
        while (it.hasNext()) {
            requestRoundnessReset((SourceType) it.next());
        }
        this.mOnDetachResetRoundness.clear();
    }

    public void onFakeAppearAnimationFinished() {
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.mBackgroundNormal = (NotificationBackgroundView) findViewById(R.id.backgroundNormal);
        FakeShadowView fakeShadowView = (FakeShadowView) findViewById(R.id.fake_shadow);
        this.mFakeShadow = fakeShadowView;
        this.mShadowHidden = fakeShadowView.getVisibility() != 0;
        initBackground();
        updateBackgroundTint();
        setOutlineAlpha(0.7f);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Gefingerpoken gefingerpoken = this.mTouchHandler;
        if (gefingerpoken == null || !gefingerpoken.onInterceptTouchEvent(motionEvent)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setPivotX(getWidth() / 2);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public void performAddAnimation(long j, long j2, boolean z, boolean z2, Runnable runnable) {
        enableAppearDrawing(true);
        this.mIsHeadsUpAnimation = z;
        this.mIsHeadsUpCycling = z2;
        if (this.mDrawingAppearAnimation) {
            startAppearAnimation(true, z ? 0.0f : -1.0f, j, j2, null, null, null, ExpandableView.ClipSide.BOTTOM);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public long performRemoveAnimation(long j, long j2, float f, boolean z, boolean z2, Runnable runnable, Runnable runnable2, AnimatorListenerAdapter animatorListenerAdapter, ExpandableView.ClipSide clipSide) {
        enableAppearDrawing(true);
        this.mIsHeadsUpAnimation = z;
        this.mIsHeadsUpCycling = z2;
        if (this.mDrawingAppearAnimation) {
            startAppearAnimation(false, f, 0L, j, runnable, runnable2, animatorListenerAdapter, clipSide);
            return 0L;
        }
        if (runnable != null) {
            runnable.run();
        }
        runnable2.run();
        return 0L;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestBottomRoundness(float f, SourceType sourceType) {
        return super.requestBottomRoundness(f, sourceType);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestRoundness(float f, float f2, SourceType sourceType) {
        return super.requestRoundness(f, f2, sourceType);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ void requestRoundnessReset(SourceType sourceType) {
        super.requestRoundnessReset(sourceType);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestTopRoundness(float f, SourceType sourceType) {
        return super.requestTopRoundness(f, sourceType);
    }

    public void resetAllContentAlphas() {
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView
    public void setActualHeight(int i, boolean z) {
        super.setActualHeight(i, z);
        setPivotY(i / 2);
        this.mBackgroundNormal.setActualHeight(i);
    }

    public void setAppearAnimationFraction(float f) {
        this.mAppearAnimationFraction = f;
    }

    public void setBackgroundTintColor(int i) {
        if (i != this.mCurrentBackgroundTint) {
            if (this instanceof ExpandableNotificationRow) {
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) this;
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_NOTIFICATION, "ActivatableNotificationView", "setBackgroundTintColor: " + ColorUtilKt.hexColorString(Integer.valueOf(i)) + ", key=" + expandableNotificationRow.getKey());
                }
            } else if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "ActivatableNotificationView", "setBackgroundTintColor: " + ColorUtilKt.hexColorString(Integer.valueOf(i)));
            }
            this.mCurrentBackgroundTint = i;
            this.mBackgroundNormal.setTint(i);
        }
    }

    public void setBackgroundWidth(int i) {
        NotificationBackgroundView notificationBackgroundView = this.mBackgroundNormal;
        if (notificationBackgroundView == null) {
            return;
        }
        notificationBackgroundView.setActualWidth(i);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView
    public void setBottomOverlap(int i) {
        super.setBottomOverlap(i);
        this.mBackgroundNormal.setBottomOverlap(i);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView
    public void setClipBottomAmount(int i) {
        super.setClipBottomAmount(i);
        this.mBackgroundNormal.setClipBottomAmount(i);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView
    public void setClipTopAmount(int i) {
        if (getClipTopAmount() == i) {
            return;
        }
        super.setClipTopAmount(i);
        this.mBackgroundNormal.setClipTopAmount(i);
    }

    public void setCurrentAppearInterpolator(Interpolator interpolator) {
        this.mCurrentAppearInterpolator = interpolator;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public void setFakeShadowIntensity(float f, float f2, int i, int i2) {
        boolean z = this.mShadowHidden;
        boolean z2 = f == 0.0f;
        this.mShadowHidden = z2;
        if (z2 && z) {
            return;
        }
        FakeShadowView fakeShadowView = this.mFakeShadow;
        float translationZ = (getTranslationZ() + 0.1f) * f;
        View view = fakeShadowView.mFakeShadow;
        if (translationZ == 0.0f) {
            view.setVisibility(4);
            return;
        }
        view.setVisibility(0);
        fakeShadowView.mFakeShadow.setTranslationZ(Math.max(fakeShadowView.mShadowMinHeight, translationZ));
        fakeShadowView.mFakeShadow.setTranslationX(i2);
        fakeShadowView.mFakeShadow.setTranslationY(i - r4.getHeight());
        if (f2 != fakeShadowView.mOutlineAlpha) {
            fakeShadowView.mOutlineAlpha = f2;
            fakeShadowView.mFakeShadow.invalidateOutline();
        }
    }

    public void setIsBlurSupported(boolean z) {
        this.mRowAppearAnimationEx.getClass();
    }

    public void setLastActionUpTime(long j) {
        this.mLastActionUpTime = j;
    }

    public void setOnKeyguard(boolean z) {
        if (this.mOnKeyguard == z) {
            return;
        }
        this.mOnKeyguard = z;
        this.mBackgroundNormal.setOnKeyguard(z);
        updateBackgroundTint();
    }

    public final void setOverrideTintColor(float f, int i) {
        this.mOverrideTint = i;
        this.mOverrideAmount = f;
        setBackgroundTintColor(calculateBgColor(true, true));
    }

    public void setTintColor(int i) {
        if (i != this.mBgTint) {
            this.mBgTint = i;
            updateBackgroundTint(false);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView
    public void setTopOverlap(int i) {
        super.setTopOverlap(i);
        this.mBackgroundNormal.setTopOverlap(i);
    }

    public void setTouchHandler(Gefingerpoken gefingerpoken) {
        this.mTouchHandler = gefingerpoken;
    }

    public final void startAppearAnimation(final boolean z, float f, long j, long j2, final Runnable runnable, final Runnable runnable2, AnimatorListenerAdapter animatorListenerAdapter, ExpandableView.ClipSide clipSide) {
        this.mAnimationTranslationY = f * getActualHeight();
        ValueAnimator valueAnimator = this.mAppearAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.mAppearAnimator = null;
        }
        float f2 = 1.0f;
        if (this.mAppearAnimationFraction == -1.0f) {
            if (z) {
                this.mAppearAnimationFraction = 0.0f;
                this.mAppearAnimationTranslation = this.mAnimationTranslationY;
            } else {
                this.mAppearAnimationFraction = 1.0f;
                this.mAppearAnimationTranslation = 0.0f;
            }
        }
        if (z) {
            this.mCurrentAppearInterpolator = Interpolators.FAST_OUT_SLOW_IN;
        } else {
            this.mCurrentAppearInterpolator = Interpolators.FAST_OUT_SLOW_IN_REVERSE;
            f2 = 0.0f;
        }
        if (this.mIsHeadsUpCycling) {
            NotificationExtFlag notificationExtFlag = NotificationExtFlag.INSTANCE;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.mAppearAnimationFraction, f2);
        this.mAppearAnimator = valueAnimatorOfFloat;
        if (this.mIsHeadsUpCycling) {
            NotificationExtFlag notificationExtFlag2 = NotificationExtFlag.INSTANCE;
        }
        valueAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
        if (this.mRowAppearAnimationEx != null && !this.mIsHeadsUpAnimation) {
            j2 = 600;
        }
        this.mAppearAnimator.setDuration((long) (Math.abs(this.mAppearAnimationFraction - f2) * j2));
        ValueAnimator valueAnimator2 = this.mAppearAnimator;
        ActivatableNotificationView$$ExternalSyntheticLambda2 activatableNotificationView$$ExternalSyntheticLambda2 = new ActivatableNotificationView$$ExternalSyntheticLambda2();
        activatableNotificationView$$ExternalSyntheticLambda2.f$0 = this;
        activatableNotificationView$$ExternalSyntheticLambda2.f$1 = z;
        activatableNotificationView$$ExternalSyntheticLambda2.f$2 = clipSide;
        VarHandle.storeStoreFence();
        valueAnimator2.addUpdateListener(activatableNotificationView$$ExternalSyntheticLambda2);
        if (animatorListenerAdapter != null) {
            this.mAppearAnimator.addListener(animatorListenerAdapter);
        }
        RowAppearAnimationEx rowAppearAnimationEx = this.mRowAppearAnimationEx;
        if (rowAppearAnimationEx != null) {
            rowAppearAnimationEx.doAppearAnimation(z, this.mIsHeadsUpAnimation, this.mAppearAnimationFraction, this);
            this.mRowAppearAnimationEx.doAppearBoost(this, this.mAppearAnimator, z, this.mIsHeadsUpAnimation);
        }
        updateAppearAnimationAlpha();
        updateAppearRect(clipSide, getWidth(), getActualHeight());
        this.mAppearAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.notification.row.ActivatableNotificationView.2
            public boolean mRunWithoutInterruptions;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                this.mRunWithoutInterruptions = false;
                ActivatableNotificationView activatableNotificationView = ActivatableNotificationView.this;
                RowAppearAnimationEx rowAppearAnimationEx2 = activatableNotificationView.mRowAppearAnimationEx;
                if (rowAppearAnimationEx2 != null) {
                    rowAppearAnimationEx2.resetAppearAnimation(activatableNotificationView);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Runnable runnable3 = runnable2;
                if (runnable3 != null) {
                    runnable3.run();
                }
                if (this.mRunWithoutInterruptions) {
                    ActivatableNotificationView activatableNotificationView = ActivatableNotificationView.this;
                    int i = ActivatableNotificationView.$r8$clinit;
                    activatableNotificationView.enableAppearDrawing(false);
                }
                ActivatableNotificationView.this.onAppearAnimationFinished(z, !this.mRunWithoutInterruptions);
                if (this.mRunWithoutInterruptions) {
                    InteractionJankMonitor.getInstance().end(ActivatableNotificationView.m6751$$Nest$mgetCujType(ActivatableNotificationView.this, z));
                } else {
                    InteractionJankMonitor.getInstance().cancel(ActivatableNotificationView.m6751$$Nest$mgetCujType(ActivatableNotificationView.this, z));
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Runnable runnable3 = runnable;
                if (runnable3 != null) {
                    runnable3.run();
                }
                ActivatableNotificationView.this.onAppearAnimationStarted(z);
                this.mRunWithoutInterruptions = true;
                InteractionJankMonitor.getInstance().begin(InteractionJankMonitor.Configuration.Builder.withView(ActivatableNotificationView.m6751$$Nest$mgetCujType(ActivatableNotificationView.this, z), ActivatableNotificationView.this));
            }
        });
        ValueAnimator valueAnimator3 = this.mAppearAnimator;
        Choreographer choreographer = Choreographer.getInstance();
        ActivatableNotificationView$$ExternalSyntheticLambda3 activatableNotificationView$$ExternalSyntheticLambda3 = new ActivatableNotificationView$$ExternalSyntheticLambda3();
        activatableNotificationView$$ExternalSyntheticLambda3.f$0 = this;
        activatableNotificationView$$ExternalSyntheticLambda3.f$1 = valueAnimator3;
        activatableNotificationView$$ExternalSyntheticLambda3.f$2 = z;
        VarHandle.storeStoreFence();
        choreographer.postFrameCallbackDelayed(activatableNotificationView$$ExternalSyntheticLambda3, j);
    }

    public final void updateAppearAnimationAlpha() {
        float f = this.mAppearAnimationFraction;
        Interpolator interpolator = this.mCurrentAppearInterpolator;
        if (this.mRowAppearAnimationEx != null) {
            setContentAlpha(1.0f);
        } else {
            setContentAlpha(interpolator.getInterpolation((MathUtils.constrain(f, 0.55f, 1.0f) - 0.55f) / 0.45f));
        }
    }

    public void updateAppearRect(ExpandableView.ClipSide clipSide, int i, int i2) {
        if (this.mRowAppearAnimationEx != null) {
            this.mAppearAnimationTranslation = 0.0f;
            setOutlineRect(null);
            return;
        }
        if (this.mIsHeadsUpCycling) {
            NotificationExtFlag notificationExtFlag = NotificationExtFlag.INSTANCE;
        }
        float interpolation = this.mCurrentAppearInterpolator.getInterpolation(this.mAppearAnimationFraction);
        this.mAppearAnimationTranslation = (1.0f - interpolation) * this.mAnimationTranslationY;
        float f = i2;
        float f2 = interpolation * f;
        if (this.mTargetPoint == null) {
            if (clipSide == ExpandableView.ClipSide.TOP) {
                setOutlineRect(0.0f, f - f2, i, f);
                return;
            } else {
                if (clipSide == ExpandableView.ClipSide.BOTTOM) {
                    setOutlineRect(0.0f, 0.0f, i, f2);
                    return;
                }
                return;
            }
        }
        getWidth();
        float f3 = 1.0f - this.mAppearAnimationFraction;
        Point point = this.mTargetPoint;
        int i3 = point.x;
        float f4 = this.mAnimationTranslationY;
        setOutlineRect(i3 * f3, DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f4, point.y, f3, f4), i - ((i - i3) * f3), f - ((i2 - r7) * f3));
    }

    public void updateBackgroundColors() {
        updateColors$1();
        initBackground();
        updateBackgroundTint();
    }

    public final void updateBackgroundTint(boolean z) {
        ValueAnimator valueAnimator = this.mBackgroundColorAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.mBackgroundNormal.setRippleColor(getRippleColor());
        int iCalculateBgColor = calculateBgColor(true, true);
        if (!z) {
            setBackgroundTintColor(iCalculateBgColor);
            return;
        }
        int i = this.mCurrentBackgroundTint;
        if (iCalculateBgColor != i) {
            this.mStartTint = i;
            this.mTargetTint = iCalculateBgColor;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.mBackgroundColorAnimator = valueAnimatorOfFloat;
            ActivatableNotificationView$$ExternalSyntheticLambda0 activatableNotificationView$$ExternalSyntheticLambda0 = new ActivatableNotificationView$$ExternalSyntheticLambda0();
            activatableNotificationView$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(activatableNotificationView$$ExternalSyntheticLambda0);
            this.mBackgroundColorAnimator.setDuration(360L);
            this.mBackgroundColorAnimator.setInterpolator(Interpolators.LINEAR);
            this.mBackgroundColorAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.notification.row.ActivatableNotificationView.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    ActivatableNotificationView.this.mBackgroundColorAnimator = null;
                }
            });
            this.mBackgroundColorAnimator.start();
        }
    }

    public final void updateColors$1() {
        int normalColor = this.mActivatableViewEx.getNormalColor(((FrameLayout) this).mContext);
        this.mNormalColor = normalColor;
        this.mOpaqueColor = normalColor;
        this.mTintedRippleColor = ((FrameLayout) this).mContext.getColor(R.color.notification_ripple_tinted_color);
        this.mNormalRippleColor = ((FrameLayout) this).mContext.getColor(R.color.notification_ripple_untinted_color);
        this.mActivatableViewEx.getClass();
        this.mOverrideTint = 0;
        this.mOverrideAmount = 0.0f;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ void updateRadii(float f, float f2, float[] fArr) {
        super.updateRadii(f, f2, fArr);
    }

    public boolean usesTransparentBackground() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ void requestRoundnessReset(SourceType sourceType, boolean z) {
        super.requestRoundnessReset(sourceType, z);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestRoundness(float f, float f2, SourceType sourceType, boolean z) {
        return super.requestRoundness(f, f2, sourceType, z);
    }

    public void updateBackgroundTint() {
        updateBackgroundTint(false);
    }
}
