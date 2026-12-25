package com.android.keyguard;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.admin.DevicePolicyManager;
import android.app.admin.DevicePolicyResourcesManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Trace;
import android.text.TextUtils;
import android.transition.TransitionManager;
import android.util.AttributeSet;
import android.util.Log;
import android.util.MathUtils;
import android.util.Property;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import androidx.appcompat.app.AlertDialog;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import com.android.app.animation.Interpolators;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.logging.UiEventLogger;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.settingslib.Utils;
import com.android.systemui.R;
import com.android.systemui.bouncer.domain.interactor.BouncerInteractor;
import com.android.systemui.bouncer.ui.BouncerColors;
import com.android.systemui.classifier.FalsingA11yDelegate;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.shade.TouchLogger;
import com.android.systemui.shared.system.SysUiStatsLog;
import com.android.systemui.statusbar.policy.BaseUserSwitcherAdapter;
import com.android.systemui.statusbar.policy.UserSwitcherController;
import com.android.systemui.user.data.source.UserRecord;
import com.android.systemui.util.settings.GlobalSettings;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.stream.Stream;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class KeyguardSecurityContainer extends ConstraintLayout {
    static final float MIN_BACK_SCALE = 0.9f;
    public int mActivePointerId;
    public AlertDialog mAlertDialog;
    public final AnonymousClass2 mBackCallback;
    public Executor mBgExecutor;
    public BouncerInteractor mBouncerInteractor;
    public int mCurrentMode;
    public boolean mDisappearAnimRunning;
    public final GestureDetector mDoubleTapDetector;
    public FalsingA11yDelegate mFalsingA11yDelegate;
    public FalsingManager mFalsingManager;
    public GlobalSettings mGlobalSettings;
    public boolean mIsAppearAnimationDelayed;
    public boolean mIsDragging;
    public boolean mIsInteractable;
    public final List mMotionEventListeners;
    KeyguardSecurityViewFlipper mSecurityViewFlipper;
    public float mStartTouchY;
    public SwipeListener mSwipeListener;
    public boolean mSwipeUpToRetry;
    public boolean mTransparentModeEnabled;
    public UserSwitcherController mUserSwitcherController;
    public final VelocityTracker mVelocityTracker;
    public final ViewConfiguration mViewConfiguration;
    public ViewMediatorCallback mViewMediatorCallback;
    public ViewMode mViewMode;
    public int mWidth;
    public final AnonymousClass1 mWindowInsetsAnimationCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardSecurityContainer$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass2 implements OnBackAnimationCallback {
        public /* synthetic */ KeyguardSecurityContainer this$0;

        @Override // android.window.OnBackAnimationCallback
        public final void onBackCancelled() {
            this.this$0.resetScale();
        }

        @Override // android.window.OnBackInvokedCallback
        public final void onBackInvoked() {
        }

        @Override // android.window.OnBackAnimationCallback
        public final void onBackProgressed(BackEvent backEvent) {
            this.this$0.setScale(((1.0f - backEvent.getProgress()) * 0.100000024f) + 0.9f);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public enum BouncerUiEvent implements UiEventLogger.UiEventEnum {
        UNKNOWN(0),
        BOUNCER_DISMISS_EXTENDED_ACCESS(413),
        BOUNCER_DISMISS_BIOMETRIC(414),
        BOUNCER_DISMISS_NONE_SECURITY(415),
        BOUNCER_DISMISS_PASSWORD(416),
        BOUNCER_DISMISS_SIM(417),
        BOUNCER_PASSWORD_SUCCESS(418),
        BOUNCER_PASSWORD_FAILURE(419);

        private final int mId;

        BouncerUiEvent(int i) {
            this.mId = i;
        }

        public int getId() {
            return this.mId;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class DefaultViewMode implements ViewMode {
        public KeyguardSecurityContainer mView;
        public KeyguardSecurityViewFlipper mViewFlipper;

        @Override // com.android.keyguard.KeyguardSecurityContainer.ViewMode
        public final void init(KeyguardSecurityContainer keyguardSecurityContainer, GlobalSettings globalSettings, KeyguardSecurityViewFlipper keyguardSecurityViewFlipper, FalsingManager falsingManager, UserSwitcherController userSwitcherController, FalsingA11yDelegate falsingA11yDelegate, BouncerInteractor bouncerInteractor) {
            this.mView = keyguardSecurityContainer;
            this.mViewFlipper = keyguardSecurityViewFlipper;
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.connect(this.mViewFlipper.getId(), 6, 0, 6);
            constraintSet.connect(this.mViewFlipper.getId(), 7, 0, 7);
            constraintSet.connect(this.mViewFlipper.getId(), 4, 0, 4);
            constraintSet.connect(this.mViewFlipper.getId(), 3, 0, 3);
            constraintSet.constrainHeight(this.mViewFlipper.getId(), 0);
            constraintSet.constrainWidth(this.mViewFlipper.getId(), 0);
            constraintSet.applyTo(this.mView);
        }

        @Override // com.android.keyguard.KeyguardSecurityContainer.ViewMode
        public final void onDestroy() {
            if (this.mView == null) {
                return;
            }
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(this.mView);
            constraintSet.clear(this.mViewFlipper.getId());
            constraintSet.applyTo(this.mView);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class DoubleTapListener extends GestureDetector.SimpleOnGestureListener {
        public DoubleTapListener() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTap(MotionEvent motionEvent) {
            return KeyguardSecurityContainer.this.handleDoubleTap(motionEvent);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public abstract class SidedSecurityMode implements ViewMode {
        public int mDefaultSideSetting;
        public GlobalSettings mGlobalSettings;
        public KeyguardSecurityContainer mView;

        @Override // com.android.keyguard.KeyguardSecurityContainer.ViewMode
        public final void handleDoubleTap(MotionEvent motionEvent) {
            boolean zIsLeftAligned = isLeftAligned();
            if (isTouchOnTheOtherSideOfSecurity(motionEvent, zIsLeftAligned)) {
                boolean z = !zIsLeftAligned;
                this.mGlobalSettings.putInt("one_handed_keyguard_side", zIsLeftAligned ? 1 : 0);
                SysUiStatsLog.write(63, !zIsLeftAligned ? 5 : 6);
                updateSecurityViewLocation(z, true);
            }
        }

        public final boolean isLeftAligned() {
            return this.mGlobalSettings.getInt("one_handed_keyguard_side", this.mDefaultSideSetting) == 0;
        }

        public final boolean isTouchOnTheOtherSideOfSecurity(MotionEvent motionEvent, boolean z) {
            float x = motionEvent.getX();
            if (!z || x <= this.mView.getWidth() / 2.0f) {
                return !z && x < ((float) this.mView.getWidth()) / 2.0f;
            }
            return true;
        }

        public abstract void updateSecurityViewLocation(boolean z, boolean z2);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface SwipeListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ViewMode {
        default void handleDoubleTap(MotionEvent motionEvent) {
        }

        void init(KeyguardSecurityContainer keyguardSecurityContainer, GlobalSettings globalSettings, KeyguardSecurityViewFlipper keyguardSecurityViewFlipper, FalsingManager falsingManager, UserSwitcherController userSwitcherController, FalsingA11yDelegate falsingA11yDelegate, BouncerInteractor bouncerInteractor);

        default void onDensityOrFontScaleChanged() {
        }

        void onDestroy();

        default void reloadColors() {
        }

        default void reset() {
        }

        default void startAppearAnimation(KeyguardSecurityModel.SecurityMode securityMode) {
        }

        default void startDisappearAnimation(KeyguardSecurityModel.SecurityMode securityMode) {
        }

        default void updatePositionByTouchX(float f) {
        }

        default void updateSecurityViewLocation() {
        }
    }

    /* JADX WARN: Type inference failed for: r3v5, types: [com.android.keyguard.KeyguardSecurityContainer$1] */
    public KeyguardSecurityContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mTransparentModeEnabled = false;
        this.mVelocityTracker = VelocityTracker.obtain();
        this.mMotionEventListeners = new ArrayList();
        this.mActivePointerId = -1;
        this.mStartTouchY = -1.0f;
        this.mViewMode = new DefaultViewMode();
        this.mCurrentMode = -1;
        this.mWidth = -1;
        this.mWindowInsetsAnimationCallback = new WindowInsetsAnimation.Callback() { // from class: com.android.keyguard.KeyguardSecurityContainer.1
            public final Rect mInitialBounds = new Rect();
            public final Rect mFinalBounds = new Rect();

            @Override // android.view.WindowInsetsAnimation.Callback
            public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                if (KeyguardSecurityContainer.this.mDisappearAnimRunning) {
                    InteractionJankMonitor.getInstance().end(20);
                    KeyguardSecurityContainer.this.setAlpha(0.0f);
                } else {
                    InteractionJankMonitor.getInstance().end(17);
                }
                KeyguardSecurityContainer.this.updateChildren(1.0f, 0);
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                KeyguardSecurityContainer.this.mSecurityViewFlipper.getBoundsOnScreen(this.mInitialBounds);
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
                boolean z = KeyguardSecurityContainer.this.mDisappearAnimRunning;
                float f = z ? -(this.mFinalBounds.bottom - this.mInitialBounds.bottom) : this.mInitialBounds.bottom - this.mFinalBounds.bottom;
                float f2 = z ? -((this.mFinalBounds.bottom - this.mInitialBounds.bottom) * 0.75f) : 0.0f;
                Iterator it = list.iterator();
                int iLerp = 0;
                float interpolatedFraction = 1.0f;
                while (it.hasNext()) {
                    WindowInsetsAnimation windowInsetsAnimation = (WindowInsetsAnimation) it.next();
                    if ((windowInsetsAnimation.getTypeMask() & WindowInsets.Type.ime()) != 0) {
                        interpolatedFraction = windowInsetsAnimation.getInterpolatedFraction();
                        iLerp += (int) MathUtils.lerp(f, f2, interpolatedFraction);
                    }
                }
                KeyguardSecurityContainer keyguardSecurityContainer = KeyguardSecurityContainer.this;
                KeyguardSecurityContainer.this.updateChildren(keyguardSecurityContainer.mDisappearAnimRunning ? 1.0f - interpolatedFraction : Math.max(interpolatedFraction, keyguardSecurityContainer.getAlpha()), iLerp);
                return windowInsets;
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
                KeyguardSecurityContainer keyguardSecurityContainer = KeyguardSecurityContainer.this;
                boolean z = keyguardSecurityContainer.mDisappearAnimRunning;
                KeyguardSecurityViewFlipper keyguardSecurityViewFlipper = keyguardSecurityContainer.mSecurityViewFlipper;
                if (z) {
                    KeyguardInputView securityView = keyguardSecurityViewFlipper.getSecurityView();
                    if (securityView != null) {
                        InteractionJankMonitor.getInstance().begin(securityView, 20);
                    }
                } else {
                    KeyguardInputView securityView2 = keyguardSecurityViewFlipper.getSecurityView();
                    if (securityView2 != null) {
                        InteractionJankMonitor.getInstance().begin(securityView2, 17);
                    }
                }
                KeyguardSecurityContainer.this.mSecurityViewFlipper.getBoundsOnScreen(this.mFinalBounds);
                return bounds;
            }
        };
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mBackCallback = anonymousClass2;
        new SpringAnimation(DynamicAnimation.TRANSLATION_Y, this);
        this.mViewConfiguration = ViewConfiguration.get(context);
        this.mDoubleTapDetector = new GestureDetector(context, new DoubleTapListener());
        setPadding(getPaddingLeft(), getResources().getDimensionPixelSize(R.dimen.keyguard_security_container_padding_top) + getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    public static String modeToString(int i) {
        if (i == -1) {
            return "Uninitialized";
        }
        if (i == 0) {
            return "Default";
        }
        if (i == 1) {
            return "OneHanded";
        }
        if (i == 2) {
            return "UserSwitcher";
        }
        Path$$ExternalSyntheticBUOutline0.m(ActionsConstraints$$ExternalSyntheticOutline0.m(i, "mode: ", " not supported"));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScale(float f) {
        setScaleX(f);
        setScaleY(f);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) throws NumberFormatException {
        super.dispatchDraw(canvas);
        ViewMediatorCallback viewMediatorCallback = this.mViewMediatorCallback;
        if (viewMediatorCallback != null) {
            Trace.beginSection("KeyguardViewMediator.mViewMediatorCallback#keyguardDoneDrawing");
            ((KeyguardViewMediator.AnonymousClass5) viewMediatorCallback).this$0.mHandler.sendEmptyMessage(8);
            Trace.endSection();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Stream stream = this.mMotionEventListeners.stream();
        KeyguardSecurityContainer$$ExternalSyntheticLambda0 keyguardSecurityContainer$$ExternalSyntheticLambda0 = new KeyguardSecurityContainer$$ExternalSyntheticLambda0(2);
        keyguardSecurityContainer$$ExternalSyntheticLambda0.f$0 = motionEvent;
        VarHandle.storeStoreFence();
        stream.anyMatch(keyguardSecurityContainer$$ExternalSyntheticLambda0);
        return TouchLogger.logDispatchTouch("KeyguardSecurityView", motionEvent, super.dispatchTouchEvent(motionEvent));
    }

    public OnBackAnimationCallback getBackCallback() {
        return this.mBackCallback;
    }

    public int getMode() {
        return this.mCurrentMode;
    }

    public CharSequence getTitle() {
        return this.mSecurityViewFlipper.getTitle();
    }

    public boolean handleDoubleTap(MotionEvent motionEvent) {
        if (this.mIsDragging) {
            return false;
        }
        this.mViewMode.handleDoubleTap(motionEvent);
        return true;
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        return windowInsets.inset(0, 0, 0, Integer.max(windowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.systemBars()).bottom, windowInsets.getInsets(WindowInsets.Type.ime()).bottom));
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.mViewMode.updateSecurityViewLocation();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        GlobalSettings globalSettings;
        FalsingManager falsingManager;
        UserSwitcherController userSwitcherController;
        super.onFinishInflate();
        KeyguardSecurityViewFlipper keyguardSecurityViewFlipper = (KeyguardSecurityViewFlipper) findViewById(R.id.view_flipper);
        this.mSecurityViewFlipper = keyguardSecurityViewFlipper;
        if (keyguardSecurityViewFlipper == null || (globalSettings = this.mGlobalSettings) == null || (falsingManager = this.mFalsingManager) == null || (userSwitcherController = this.mUserSwitcherController) == null) {
            return;
        }
        this.mViewMode.init(this, globalSettings, keyguardSecurityViewFlipper, falsingManager, userSwitcherController, this.mFalsingA11yDelegate, this.mBouncerInteractor);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0033, code lost:
    
        if (r3 != 3) goto L37;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            boolean r0 = r5.mIsInteractable
            r1 = 1
            if (r0 != 0) goto L6
            goto L3a
        L6:
            java.util.List r0 = r5.mMotionEventListeners
            java.util.stream.Stream r0 = r0.stream()
            com.android.keyguard.KeyguardSecurityContainer$$ExternalSyntheticLambda0 r2 = new com.android.keyguard.KeyguardSecurityContainer$$ExternalSyntheticLambda0
            r2.<init>(r1)
            r2.f$0 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            boolean r0 = r0.anyMatch(r2)
            r2 = 0
            if (r0 != 0) goto L26
            boolean r0 = super.onInterceptTouchEvent(r6)
            if (r0 == 0) goto L24
            goto L26
        L24:
            r0 = r2
            goto L27
        L26:
            r0 = r1
        L27:
            int r3 = r6.getActionMasked()
            if (r3 == 0) goto L7a
            if (r3 == r1) goto L77
            r4 = 2
            if (r3 == r4) goto L36
            r6 = 3
            if (r3 == r6) goto L77
            goto L76
        L36:
            boolean r3 = r5.mIsDragging
            if (r3 == 0) goto L3b
        L3a:
            return r1
        L3b:
            boolean r3 = r5.mSwipeUpToRetry
            if (r3 != 0) goto L40
            goto L54
        L40:
            com.android.keyguard.KeyguardSecurityViewFlipper r3 = r5.mSecurityViewFlipper
            com.android.keyguard.KeyguardInputView r3 = r3.getSecurityView()
            if (r3 == 0) goto L55
            com.android.keyguard.KeyguardSecurityViewFlipper r3 = r5.mSecurityViewFlipper
            com.android.keyguard.KeyguardInputView r3 = r3.getSecurityView()
            boolean r3 = r3.disallowInterceptTouch(r6)
            if (r3 == 0) goto L55
        L54:
            return r2
        L55:
            int r2 = r5.mActivePointerId
            int r2 = r6.findPointerIndex(r2)
            android.view.ViewConfiguration r3 = r5.mViewConfiguration
            int r3 = r3.getScaledTouchSlop()
            float r3 = (float) r3
            r4 = 1082130432(0x40800000, float:4.0)
            float r3 = r3 * r4
            r4 = -1
            if (r2 == r4) goto L76
            float r4 = r5.mStartTouchY
            float r6 = r6.getY(r2)
            float r4 = r4 - r6
            int r6 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r6 <= 0) goto L76
            r5.mIsDragging = r1
            return r1
        L76:
            return r0
        L77:
            r5.mIsDragging = r2
            return r0
        L7a:
            int r1 = r6.getActionIndex()
            float r2 = r6.getY(r1)
            r5.mStartTouchY = r2
            int r6 = r6.getPointerId(r1)
            r5.mActivePointerId = r6
            android.view.VelocityTracker r5 = r5.mVelocityTracker
            r5.clear()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.keyguard.KeyguardSecurityContainer.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        if (!z || this.mWidth == i5) {
            return;
        }
        this.mWidth = i5;
        this.mViewMode.updateSecurityViewLocation();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r0 = r7.getActionMasked()
            java.util.List r1 = r6.mMotionEventListeners
            java.util.stream.Stream r1 = r1.stream()
            com.android.keyguard.KeyguardSecurityContainer$$ExternalSyntheticLambda0 r2 = new com.android.keyguard.KeyguardSecurityContainer$$ExternalSyntheticLambda0
            r3 = 0
            r2.<init>(r3)
            r2.f$0 = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            boolean r1 = r1.anyMatch(r2)
            if (r1 != 0) goto L1f
            boolean r1 = super.onTouchEvent(r7)
        L1f:
            android.view.GestureDetector r1 = r6.mDoubleTapDetector
            r1.onTouchEvent(r7)
            r1 = -1
            r2 = 1
            if (r0 == r2) goto L5c
            r4 = 2
            if (r0 == r4) goto L4b
            r4 = 3
            if (r0 == r4) goto L5c
            r1 = 6
            if (r0 == r1) goto L32
            goto L60
        L32:
            int r1 = r7.getActionIndex()
            int r4 = r7.getPointerId(r1)
            int r5 = r6.mActivePointerId
            if (r4 != r5) goto L60
            if (r1 != 0) goto L41
            r3 = r2
        L41:
            r7.getY(r3)
            int r7 = r7.getPointerId(r3)
            r6.mActivePointerId = r7
            goto L60
        L4b:
            android.view.VelocityTracker r3 = r6.mVelocityTracker
            r3.addMovement(r7)
            int r3 = r6.mActivePointerId
            int r3 = r7.findPointerIndex(r3)
            if (r3 == r1) goto L60
            r7.getY(r3)
            goto L60
        L5c:
            r6.mActivePointerId = r1
            r6.mIsDragging = r3
        L60:
            if (r0 != r2) goto Ldb
            com.android.systemui.plugins.FalsingManager r7 = r6.mFalsingManager
            r0 = 22
            boolean r7 = r7.isFalseTouch(r0)
            if (r7 != 0) goto Ldb
            float r7 = r6.getTranslationY()
            float r7 = -r7
            android.content.res.Resources r0 = r6.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            r1 = 1092616192(0x41200000, float:10.0)
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r7 <= 0) goto Lac
            com.android.keyguard.KeyguardSecurityContainer$SwipeListener r6 = r6.mSwipeListener
            if (r6 == 0) goto Ldb
            com.android.keyguard.KeyguardSecurityContainerController$3 r6 = (com.android.keyguard.KeyguardSecurityContainerController.AnonymousClass3) r6
            com.android.keyguard.KeyguardSecurityContainerController r6 = r6.this$0
            com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor r7 = r6.mDeviceEntryFaceAuthInteractor
            boolean r0 = r7.canFaceAuthRun()
            if (r0 == 0) goto L98
            com.android.keyguard.KeyguardSecurityContainerController$3 r0 = r6.mKeyguardSecurityCallback
            r0.userActivity()
        L98:
            r7.onSwipeUpOnBouncer()
            boolean r7 = r7.isFaceAuthEnabledAndEnrolled()
            if (r7 == 0) goto Ldb
            com.android.keyguard.KeyguardUpdateMonitor r6 = r6.mUpdateMonitor
            com.android.keyguard.ActiveUnlockConfig$ActiveUnlockRequestOrigin r7 = com.android.keyguard.ActiveUnlockConfig.ActiveUnlockRequestOrigin.UNLOCK_INTENT_LEGACY
            java.lang.String r0 = "swipeUpOnBouncer"
            r6.requestActiveUnlock(r7, r0)
            return r2
        Lac:
            float r7 = r6.getTranslationY()
            android.content.res.Resources r0 = r6.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r7 <= 0) goto Ldb
            com.android.keyguard.KeyguardSecurityContainer$SwipeListener r6 = r6.mSwipeListener
            if (r6 == 0) goto Ldb
            com.android.keyguard.KeyguardSecurityContainerController$3 r6 = (com.android.keyguard.KeyguardSecurityContainerController.AnonymousClass3) r6
            com.android.keyguard.KeyguardSecurityContainerController r6 = r6.this$0
            com.android.keyguard.ViewMediatorCallback r6 = r6.mViewMediatorCallback
            com.android.systemui.keyguard.KeyguardViewMediator$5 r6 = (com.android.systemui.keyguard.KeyguardViewMediator.AnonymousClass5) r6
            com.android.systemui.keyguard.KeyguardViewMediator r6 = r6.this$0
            dagger.Lazy r6 = r6.mKeyguardViewControllerLazy
            java.lang.Object r6 = r6.get()
            com.android.keyguard.KeyguardViewController r6 = (com.android.keyguard.KeyguardViewController) r6
            com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager r6 = (com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager) r6
            r6.reset(r2)
        Ldb:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.keyguard.KeyguardSecurityContainer.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void reloadBackgroundColor() {
        if (this.mTransparentModeEnabled) {
            setBackgroundColor(0);
        } else {
            setBackgroundColor(BouncerColors.surfaceColor(((ViewGroup) this).mContext, false));
        }
        invalidate();
    }

    public final void resetScale() {
        setScale(1.0f);
    }

    public void setBackgroundExecutor(Executor executor) {
        this.mBgExecutor = executor;
    }

    public void setInteractable(boolean z) {
        this.mIsInteractable = z;
    }

    public void setIsAppearAnimationDelayed(boolean z) {
        this.mIsAppearAnimationDelayed = z;
    }

    public void setSwipeListener(SwipeListener swipeListener) {
        this.mSwipeListener = swipeListener;
    }

    public void setViewMediatorCallback(ViewMediatorCallback viewMediatorCallback) {
        this.mViewMediatorCallback = viewMediatorCallback;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    public final void showAlmostAtWipeDialog(int i, int i2, int i3) {
        String string;
        if (i3 == 1) {
            string = ((ViewGroup) this).mContext.getString(R.string.kg_failed_attempts_almost_at_wipe, Integer.valueOf(i), Integer.valueOf(i2));
        } else if (i3 != 2) {
            string = i3 != 3 ? null : ((ViewGroup) this).mContext.getString(R.string.kg_failed_attempts_almost_at_erase_user, Integer.valueOf(i), Integer.valueOf(i2));
        } else {
            DevicePolicyResourcesManager resources = ((DevicePolicyManager) ((ViewGroup) this).mContext.getSystemService(DevicePolicyManager.class)).getResources();
            KeyguardSecurityContainer$$ExternalSyntheticLambda2 keyguardSecurityContainer$$ExternalSyntheticLambda2 = new KeyguardSecurityContainer$$ExternalSyntheticLambda2();
            keyguardSecurityContainer$$ExternalSyntheticLambda2.f$0 = this;
            keyguardSecurityContainer$$ExternalSyntheticLambda2.f$1 = i;
            keyguardSecurityContainer$$ExternalSyntheticLambda2.f$2 = i2;
            VarHandle.storeStoreFence();
            string = resources.getString("SystemUi.KEYGUARD_DIALOG_FAILED_ATTEMPTS_ALMOST_ERASING_PROFILE", keyguardSecurityContainer$$ExternalSyntheticLambda2, Integer.valueOf(i), Integer.valueOf(i2));
        }
        showDialog(string);
    }

    public final void showDialog(String str) {
        AlertDialog alertDialog = this.mAlertDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        String string = ((ViewGroup) this).mContext.getString(R.string.kg_wrong_password);
        if (!TextUtils.isEmpty(null)) {
            string = null;
        }
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(((ViewGroup) this).mContext, R.style.COUIAlertDialog_BottomWarning);
        AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.setTitle((CharSequence) string).setMessage((CharSequence) str).setCancelable(false).setNeutralButton(R.string.ok, (DialogInterface.OnClickListener) null).create();
        this.mAlertDialog = alertDialogCreate;
        if (!(((ViewGroup) this).mContext instanceof Activity)) {
            alertDialogCreate.getWindow().setType(2009);
        }
        this.mAlertDialog.show();
        cOUIAlertDialogBuilder.updateViewAfterShown();
    }

    public final void showWipeDialog(int i, int i2) {
        String string;
        if (i2 == 1) {
            string = ((ViewGroup) this).mContext.getString(R.string.kg_failed_attempts_now_wiping, Integer.valueOf(i));
        } else if (i2 != 2) {
            string = i2 != 3 ? null : ((ViewGroup) this).mContext.getString(R.string.kg_failed_attempts_now_erasing_user, Integer.valueOf(i));
        } else {
            DevicePolicyResourcesManager resources = ((DevicePolicyManager) ((ViewGroup) this).mContext.getSystemService(DevicePolicyManager.class)).getResources();
            KeyguardSecurityContainer$$ExternalSyntheticLambda3 keyguardSecurityContainer$$ExternalSyntheticLambda3 = new KeyguardSecurityContainer$$ExternalSyntheticLambda3();
            keyguardSecurityContainer$$ExternalSyntheticLambda3.f$0 = this;
            keyguardSecurityContainer$$ExternalSyntheticLambda3.f$1 = i;
            VarHandle.storeStoreFence();
            string = resources.getString("SystemUi.KEYGUARD_DIALOG_FAILED_ATTEMPTS_ERASING_PROFILE", keyguardSecurityContainer$$ExternalSyntheticLambda3, Integer.valueOf(i));
        }
        showDialog(string);
    }

    public final void updateChildren(float f, int i) {
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            childAt.setTranslationY(i);
            childAt.setAlpha(f);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class OneHandedViewMode extends SidedSecurityMode {
        public KeyguardSecurityContainer mView;
        public KeyguardSecurityViewFlipper mViewFlipper;

        @Override // com.android.keyguard.KeyguardSecurityContainer.ViewMode
        public final void init(KeyguardSecurityContainer keyguardSecurityContainer, GlobalSettings globalSettings, KeyguardSecurityViewFlipper keyguardSecurityViewFlipper, FalsingManager falsingManager, UserSwitcherController userSwitcherController, FalsingA11yDelegate falsingA11yDelegate, BouncerInteractor bouncerInteractor) {
            super.mView = keyguardSecurityContainer;
            this.mGlobalSettings = globalSettings;
            this.mDefaultSideSetting = 0;
            this.mView = keyguardSecurityContainer;
            this.mViewFlipper = keyguardSecurityViewFlipper;
            updateSecurityViewLocation(isLeftAligned(), false);
        }

        @Override // com.android.keyguard.KeyguardSecurityContainer.ViewMode
        public final void onDestroy() {
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(this.mView);
            constraintSet.clear(this.mViewFlipper.getId());
            constraintSet.applyTo(this.mView);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.android.keyguard.KeyguardSecurityContainer.ViewMode
        public final void updatePositionByTouchX(float f) {
            boolean z = f <= ((float) this.mView.getWidth()) / 2.0f ? 1 : 0;
            this.mGlobalSettings.putInt("one_handed_keyguard_side", !z);
            updateSecurityViewLocation(z, false);
        }

        @Override // com.android.keyguard.KeyguardSecurityContainer.SidedSecurityMode
        public final void updateSecurityViewLocation(boolean z, boolean z2) {
            if (z2) {
                TransitionManager.beginDelayedTransition(this.mView, new KeyguardSecurityViewTransition());
            }
            ConstraintSet constraintSet = new ConstraintSet();
            KeyguardSecurityViewFlipper keyguardSecurityViewFlipper = this.mViewFlipper;
            if (z) {
                constraintSet.connect(keyguardSecurityViewFlipper.getId(), 1, 0, 1);
            } else {
                constraintSet.connect(keyguardSecurityViewFlipper.getId(), 2, 0, 2);
            }
            constraintSet.connect(this.mViewFlipper.getId(), 3, 0, 3);
            constraintSet.connect(this.mViewFlipper.getId(), 4, 0, 4);
            constraintSet.constrainPercentWidth(this.mViewFlipper.getId(), 0.5f);
            constraintSet.applyTo(this.mView);
        }

        @Override // com.android.keyguard.KeyguardSecurityContainer.ViewMode
        public final void updateSecurityViewLocation() {
            updateSecurityViewLocation(isLeftAligned(), false);
        }
    }

    public KeyguardSecurityContainer(Context context) {
        this(context, null, 0);
    }

    public KeyguardSecurityContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class UserSwitcherViewMode extends SidedSecurityMode {
        public Executor mBgExecutor;
        public FalsingA11yDelegate mFalsingA11yDelegate;
        public FalsingManager mFalsingManager;
        public KeyguardUserSwitcherPopupMenu mPopup;
        public Resources mResources;
        public KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda2 mUserSwitchCallback;
        public TextView mUserSwitcher;
        public KeyguardSecurityContainerController$$ExternalSyntheticLambda6 mUserSwitcherCallback;
        public UserSwitcherController mUserSwitcherController;
        public ViewGroup mUserSwitcherViewGroup;
        public KeyguardSecurityContainer mView;
        public KeyguardSecurityViewFlipper mViewFlipper;

        public final void inflateUserSwitcher() {
            LayoutInflater.from(this.mView.getContext()).inflate(R.layout.keyguard_bouncer_user_switcher, (ViewGroup) this.mView, true);
            this.mUserSwitcherViewGroup = (ViewGroup) this.mView.findViewById(R.id.keyguard_bouncer_user_switcher);
            TextView textView = (TextView) this.mView.findViewById(R.id.user_switcher_header);
            this.mUserSwitcher = textView;
            textView.setTypeface(Typeface.create("variable-label-medium", 0));
        }

        @Override // com.android.keyguard.KeyguardSecurityContainer.ViewMode
        public final void init(KeyguardSecurityContainer keyguardSecurityContainer, GlobalSettings globalSettings, KeyguardSecurityViewFlipper keyguardSecurityViewFlipper, FalsingManager falsingManager, UserSwitcherController userSwitcherController, FalsingA11yDelegate falsingA11yDelegate, BouncerInteractor bouncerInteractor) throws Resources.NotFoundException {
            super.mView = keyguardSecurityContainer;
            this.mGlobalSettings = globalSettings;
            this.mDefaultSideSetting = 1;
            this.mView = keyguardSecurityContainer;
            this.mViewFlipper = keyguardSecurityViewFlipper;
            this.mFalsingManager = falsingManager;
            this.mUserSwitcherController = userSwitcherController;
            this.mResources = keyguardSecurityContainer.getContext().getResources();
            this.mFalsingA11yDelegate = falsingA11yDelegate;
            if (this.mUserSwitcherViewGroup == null) {
                inflateUserSwitcher();
                setupUserSwitcher();
                this.mUserSwitcherController.addUserSwitchCallback(this.mUserSwitchCallback);
            }
            updateSecurityViewLocation();
        }

        @Override // com.android.keyguard.KeyguardSecurityContainer.ViewMode
        public final void onDensityOrFontScaleChanged() {
            this.mView.removeView(this.mUserSwitcherViewGroup);
            this.mView.removeView(this.mUserSwitcher);
            inflateUserSwitcher();
        }

        @Override // com.android.keyguard.KeyguardSecurityContainer.ViewMode
        public final void onDestroy() {
            this.mUserSwitcherController.removeUserSwitchCallback(this.mUserSwitchCallback);
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(this.mView);
            constraintSet.clear(this.mUserSwitcherViewGroup.getId());
            constraintSet.clear(this.mViewFlipper.getId());
            constraintSet.applyTo(this.mView);
            this.mView.removeView(this.mUserSwitcherViewGroup);
            this.mView.removeView(this.mUserSwitcher);
            this.mUserSwitcher = null;
            this.mUserSwitcherViewGroup = null;
        }

        @Override // com.android.keyguard.KeyguardSecurityContainer.ViewMode
        public final void reloadColors() {
            TextView textView = (TextView) this.mView.findViewById(R.id.user_switcher_header);
            if (textView != null) {
                textView.setTextColor(Utils.getColorAttrDefaultColor(android.R.attr.textColorPrimary, 0, this.mView.getContext()));
                textView.setBackground(this.mView.getContext().getDrawable(R.drawable.bouncer_user_switcher_header_bg));
                ((LayerDrawable) textView.getBackground().mutate()).findDrawableByLayerId(R.id.user_switcher_key_down).setTintList(Utils.getColorAttr(android.R.attr.textColorPrimary, this.mView.getContext()));
            }
        }

        @Override // com.android.keyguard.KeyguardSecurityContainer.ViewMode
        public final void reset() {
            KeyguardUserSwitcherPopupMenu keyguardUserSwitcherPopupMenu = this.mPopup;
            if (keyguardUserSwitcherPopupMenu != null) {
                keyguardUserSwitcherPopupMenu.dismiss();
                this.mPopup = null;
            }
            setupUserSwitcher();
        }

        /* JADX WARN: Type inference failed for: r2v6, types: [com.android.keyguard.KeyguardSecurityContainer$UserSwitcherViewMode$2] */
        public final void setupUserSwitcher() {
            final UserRecord currentUserRecord = this.mUserSwitcherController.getCurrentUserRecord();
            if (currentUserRecord == null) {
                Log.e("KeyguardSecurityView", "Current user in user switcher is null.");
                return;
            }
            if (this.mUserSwitcher == null) {
                Log.w("KeyguardSecurityView", "User switcher is not inflated, cannot setupUserSwitcher");
                return;
            }
            String currentUserName = this.mUserSwitcherController.getCurrentUserName();
            int i = currentUserRecord.info.id;
            KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda0 keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda0 = new KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda0();
            keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            Executor executor = this.mBgExecutor;
            KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda6 keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda6 = new KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda6();
            keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda6.f$0 = this;
            keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda6.f$1 = i;
            keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda6.f$2 = keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            executor.execute(keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda6);
            this.mUserSwitcher.setText(currentUserName);
            KeyguardUserSwitcherAnchor keyguardUserSwitcherAnchor = (KeyguardUserSwitcherAnchor) this.mView.findViewById(R.id.user_switcher_anchor);
            keyguardUserSwitcherAnchor.setAccessibilityDelegate(this.mFalsingA11yDelegate);
            ?? r2 = new BaseUserSwitcherAdapter(this.mUserSwitcherController) { // from class: com.android.keyguard.KeyguardSecurityContainer.UserSwitcherViewMode.2
                @Override // android.widget.Adapter
                public final View getView(int i2, View view, ViewGroup viewGroup) throws Resources.NotFoundException {
                    Drawable layerDrawable;
                    UserRecord item = getItem(i2);
                    FrameLayout frameLayout = (FrameLayout) view;
                    if (frameLayout == null) {
                        frameLayout = (FrameLayout) OplusLockIconView$$ExternalSyntheticOutline0.m(viewGroup, R.layout.keyguard_bouncer_user_switcher_item, viewGroup, false);
                    }
                    TextView textView = (TextView) frameLayout.getChildAt(0);
                    textView.setText(getName(viewGroup.getContext(), item));
                    Bitmap bitmap = item.picture;
                    boolean z = item.isSwitchToEnabled;
                    if (bitmap != null) {
                        layerDrawable = new BitmapDrawable(item.picture);
                    } else {
                        Context context = frameLayout.getContext();
                        Drawable drawable = (item.isCurrent && item.isGuest) ? context.getDrawable(R.drawable.ic_avatar_guest_user) : BaseUserSwitcherAdapter.getIconDrawable(context, item);
                        drawable.setTint(z ? Utils.getColorAttrDefaultColor(android.R.^attr-private.closeItemLayout, 0, context) : context.getResources().getColor(R.color.kg_user_switcher_restricted_avatar_icon_color, context.getTheme()));
                        Drawable drawable2 = context.getDrawable(R.drawable.user_avatar_bg);
                        drawable2.setTintBlendMode(BlendMode.DST);
                        drawable2.setTint(Utils.getColorAttrDefaultColor(android.R.^attr-private.colorSurfaceHeader, 0, context));
                        layerDrawable = new LayerDrawable(new Drawable[]{drawable2, drawable});
                    }
                    int dimensionPixelSize = frameLayout.getResources().getDimensionPixelSize(R.dimen.bouncer_user_switcher_item_icon_size);
                    int dimensionPixelSize2 = frameLayout.getResources().getDimensionPixelSize(R.dimen.bouncer_user_switcher_item_icon_padding);
                    layerDrawable.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                    textView.setCompoundDrawablePadding(dimensionPixelSize2);
                    textView.setCompoundDrawablesRelative(layerDrawable, null, null, null);
                    if (item == currentUserRecord) {
                        textView.setBackground(frameLayout.getContext().getDrawable(R.drawable.bouncer_user_switcher_item_selected_bg));
                    } else {
                        textView.setBackground(null);
                    }
                    textView.setSelected(item == currentUserRecord);
                    frameLayout.setEnabled(z);
                    UserSwitcherController.setSelectableAlpha(frameLayout);
                    return frameLayout;
                }
            };
            KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda1 keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda1 = new KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda1();
            keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda1.f$0 = this;
            keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda1.f$1 = keyguardUserSwitcherAnchor;
            keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda1.f$2 = r2;
            VarHandle.storeStoreFence();
            keyguardUserSwitcherAnchor.setOnClickListener(keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda1);
        }

        @Override // com.android.keyguard.KeyguardSecurityContainer.ViewMode
        public final void startAppearAnimation(KeyguardSecurityModel.SecurityMode securityMode) throws Resources.NotFoundException {
            ViewGroup viewGroup;
            if (securityMode == KeyguardSecurityModel.SecurityMode.Password || (viewGroup = this.mUserSwitcherViewGroup) == null) {
                return;
            }
            viewGroup.setAlpha(0.0f);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            int dimensionPixelSize = this.mView.getResources().getDimensionPixelSize(R.dimen.pin_view_trans_y_entry);
            valueAnimatorOfFloat.setInterpolator(Interpolators.STANDARD_DECELERATE);
            valueAnimatorOfFloat.setDuration(650L);
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.keyguard.KeyguardSecurityContainer.UserSwitcherViewMode.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    ViewGroup viewGroup2 = UserSwitcherViewMode.this.mUserSwitcherViewGroup;
                    if (viewGroup2 != null) {
                        viewGroup2.setAlpha(1.0f);
                        UserSwitcherViewMode.this.mUserSwitcherViewGroup.setTranslationY(0.0f);
                    }
                }
            });
            KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda3 keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda3 = new KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda3();
            keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda3.f$0 = this;
            keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda3.f$1 = dimensionPixelSize;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda3);
            valueAnimatorOfFloat.start();
        }

        @Override // com.android.keyguard.KeyguardSecurityContainer.ViewMode
        public final void startDisappearAnimation(KeyguardSecurityModel.SecurityMode securityMode) throws Resources.NotFoundException {
            if (securityMode == KeyguardSecurityModel.SecurityMode.Password) {
                return;
            }
            int dimensionPixelSize = this.mResources.getDimensionPixelSize(R.dimen.disappear_y_translation);
            AnimatorSet animatorSet = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mViewFlipper, (Property<KeyguardSecurityViewFlipper, Float>) View.TRANSLATION_Y, dimensionPixelSize);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.mUserSwitcherViewGroup, (Property<ViewGroup, Float>) View.ALPHA, 0.0f);
            animatorSet.setInterpolator(Interpolators.STANDARD_ACCELERATE);
            animatorSet.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat);
            animatorSet.start();
        }

        @Override // com.android.keyguard.KeyguardSecurityContainer.SidedSecurityMode
        public final void updateSecurityViewLocation(boolean z, boolean z2) throws Resources.NotFoundException {
            if (z2) {
                TransitionManager.beginDelayedTransition(this.mView, new KeyguardSecurityViewTransition());
            }
            int dimensionPixelSize = this.mResources.getDimensionPixelSize(R.dimen.bouncer_user_switcher_y_trans);
            int dimensionPixelSize2 = this.mResources.getDimensionPixelSize(R.dimen.bouncer_user_switcher_view_mode_view_flipper_bottom_margin);
            int dimensionPixelSize3 = this.mResources.getDimensionPixelSize(R.dimen.bouncer_user_switcher_view_mode_user_switcher_bottom_margin);
            if (this.mResources.getConfiguration().orientation == 1) {
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.connect(this.mUserSwitcherViewGroup.getId(), 3, 0, 3, dimensionPixelSize);
                constraintSet.connect(this.mUserSwitcherViewGroup.getId(), 4, this.mViewFlipper.getId(), 3, dimensionPixelSize3);
                constraintSet.connect(this.mViewFlipper.getId(), 3, this.mUserSwitcherViewGroup.getId(), 4);
                constraintSet.connect(this.mViewFlipper.getId(), 4, 0, 4, dimensionPixelSize2);
                constraintSet.centerHorizontally(this.mViewFlipper.getId(), 0);
                constraintSet.centerHorizontally(this.mUserSwitcherViewGroup.getId(), 0);
                constraintSet.setVerticalChainStyle(this.mViewFlipper.getId(), 0);
                constraintSet.setVerticalChainStyle(this.mUserSwitcherViewGroup.getId(), 0);
                constraintSet.constrainHeight(this.mUserSwitcherViewGroup.getId(), -2);
                constraintSet.constrainWidth(this.mUserSwitcherViewGroup.getId(), -2);
                constraintSet.constrainHeight(this.mViewFlipper.getId(), 0);
                constraintSet.applyTo(this.mView);
                return;
            }
            int id = z ? this.mViewFlipper.getId() : this.mUserSwitcherViewGroup.getId();
            int id2 = z ? this.mUserSwitcherViewGroup.getId() : this.mViewFlipper.getId();
            ConstraintSet constraintSet2 = new ConstraintSet();
            constraintSet2.connect(id, 6, 0, 6);
            constraintSet2.connect(id, 7, id2, 6);
            constraintSet2.connect(id2, 6, id, 7);
            constraintSet2.connect(id2, 7, 0, 7);
            constraintSet2.connect(this.mUserSwitcherViewGroup.getId(), 3, 0, 3);
            constraintSet2.connect(this.mUserSwitcherViewGroup.getId(), 4, 0, 4);
            constraintSet2.connect(this.mViewFlipper.getId(), 3, 0, 3);
            constraintSet2.connect(this.mViewFlipper.getId(), 4, 0, 4);
            constraintSet2.setHorizontalChainStyle(this.mUserSwitcherViewGroup.getId(), 0);
            constraintSet2.setHorizontalChainStyle(this.mViewFlipper.getId(), 0);
            constraintSet2.constrainHeight(this.mUserSwitcherViewGroup.getId(), 0);
            constraintSet2.constrainWidth(this.mUserSwitcherViewGroup.getId(), 0);
            constraintSet2.constrainWidth(this.mViewFlipper.getId(), 0);
            constraintSet2.constrainHeight(this.mViewFlipper.getId(), 0);
            constraintSet2.applyTo(this.mView);
        }

        @Override // com.android.keyguard.KeyguardSecurityContainer.ViewMode
        public final void updateSecurityViewLocation() throws Resources.NotFoundException {
            updateSecurityViewLocation(isLeftAligned(), false);
        }
    }
}
