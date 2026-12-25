package com.android.systemui.shared.rotation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.annotation.NonNull;
import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.SystemProperties;
import android.provider.Settings;
import android.view.IRotationWatcher;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.core.view.OneShotPreDrawListener;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.logging.UiEventLoggerImpl;
import com.android.systemui.R;
import com.android.systemui.navigationbar.views.NavigationBarView$$ExternalSyntheticLambda1;
import com.android.systemui.rotation.RotationPolicyWrapper;
import com.android.systemui.shared.recents.utilities.ViewRippler;
import com.android.systemui.shared.system.QuickStepContract;
import com.android.systemui.shared.system.TaskStackChangeListener;
import com.android.systemui.shared.utils.DeviceUtils;
import com.oplus.flexibletask.utils.FlexibleUtils;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class RotationButtonController {
    public final AccessibilityManager mAccessibilityManager;
    public int mBehavior;
    public Executor mBgExecutor;
    public final RotationButtonController$$ExternalSyntheticLambda0 mCancelPendingRotationProposal;
    public final Context mContext;
    public final int mDarkIconColor;
    public boolean mDocked;
    public final AnonymousClass1 mDockedReceiver;
    public boolean mHomeRotationEnabled;
    public boolean mHoveringRotationSuggestion;
    public int mIconCcwStart0ResId;
    public int mIconCcwStart90ResId;
    public int mIconCwStart0ResId;
    public int mIconCwStart90ResId;
    public int mIconResId;
    public boolean mIsNavigationBarShowing;
    public boolean mIsRecentsAnimationRunning;
    public int mLastRotationSuggestion;
    public final int mLightIconColor;
    public boolean mListenersRegistered;
    public int mNavBarMode;
    public boolean mPendingRotationSuggestion;
    public final RotationButtonController$$ExternalSyntheticLambda0 mRemoveRotationProposal;
    public Animator mRotateHideAnimator;
    public RotationButton mRotationButton;
    public final RotationPolicyWrapper mRotationPolicyWrapper;
    public final RotationWatcher mRotationWatcher;
    public final boolean mRotationWatcherRegistered;
    public boolean mSkipOverrideUserLockPrefsOnce;
    public Consumer mTaskStackChangedConsumer;
    public final TaskStackListenerImpl mTaskStackListener;
    public final UiEventLogger mUiEventLogger = new UiEventLoggerImpl();
    public final Executor mUiExecutor;
    public final Handler mUiHandler;
    public final ViewRippler mViewRippler;
    public final NavigationBarView$$ExternalSyntheticLambda1 mWindowRotationProvider;
    public static final boolean OEM_DISALLOW_ROTATION_IN_SUW = SystemProperties.getBoolean("ro.setupwizard.rotation_locked", false);
    public static final Interpolator LINEAR_INTERPOLATOR = new LinearInterpolator();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    enum RotationButtonEvent implements UiEventLogger.UiEventEnum {
        ROTATION_SUGGESTION_SHOWN(FlexibleUtils.ZOOM_TO_CANVAS_STATE_TWO_APP_MINIMIZED_BIG_LEFT),
        ROTATION_SUGGESTION_ACCEPTED(FlexibleUtils.ZOOM_TO_CANVAS_STATE_TWO_APP_MINIMIZED_BIG_RIGHT);

        private final int mId;

        RotationButtonEvent(int i) {
            this.mId = i;
        }

        public int getId() {
            return this.mId;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TaskStackListenerImpl implements TaskStackChangeListener {
        public /* synthetic */ RotationButtonController this$0;

        @Override // com.android.systemui.shared.system.TaskStackChangeListener
        public final void onActivityRequestedOrientationChanged(int i) {
            Executor executor = this.this$0.mBgExecutor;
            RotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda3 rotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda3 = new RotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda3();
            rotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda3.f$0 = this;
            rotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda3.f$1 = i;
            VarHandle.storeStoreFence();
            executor.execute(rotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda3);
        }

        @Override // com.android.systemui.shared.system.TaskStackChangeListener
        public final void onTaskMovedToFront(int i) {
            Executor executor = this.this$0.mUiExecutor;
            RotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda0 rotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda0 = new RotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda0(1);
            rotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(rotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda0);
        }

        @Override // com.android.systemui.shared.system.TaskStackChangeListener
        public final void onTaskRemoved(int i) {
            Executor executor = this.this$0.mUiExecutor;
            RotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda0 rotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda0 = new RotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda0(2);
            rotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(rotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda0);
        }

        @Override // com.android.systemui.shared.system.TaskStackChangeListener
        public final void onTaskStackChanged() {
            RotationButtonController rotationButtonController = this.this$0;
            Executor executor = rotationButtonController.mUiExecutor;
            RotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda0 rotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda0 = new RotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda0(0);
            rotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(rotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda0);
            Consumer consumer = rotationButtonController.mTaskStackChangedConsumer;
            if (consumer != null) {
                consumer.accept(Boolean.FALSE);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.android.systemui.shared.rotation.RotationButtonController$1] */
    public RotationButtonController(RotationPolicyWrapper rotationPolicyWrapper, Context context, int i, int i2, NavigationBarView$$ExternalSyntheticLambda1 navigationBarView$$ExternalSyntheticLambda1) {
        ViewRippler viewRippler = new ViewRippler();
        ViewRippler.AnonymousClass1 anonymousClass1 = new ViewRippler.AnonymousClass1();
        anonymousClass1.this$0 = viewRippler;
        VarHandle.storeStoreFence();
        viewRippler.mRipple = anonymousClass1;
        VarHandle.storeStoreFence();
        this.mViewRippler = viewRippler;
        this.mListenersRegistered = false;
        this.mRotationWatcherRegistered = false;
        this.mBehavior = 1;
        RotationButtonController$$ExternalSyntheticLambda0 rotationButtonController$$ExternalSyntheticLambda0 = new RotationButtonController$$ExternalSyntheticLambda0(1);
        rotationButtonController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mRemoveRotationProposal = rotationButtonController$$ExternalSyntheticLambda0;
        RotationButtonController$$ExternalSyntheticLambda0 rotationButtonController$$ExternalSyntheticLambda02 = new RotationButtonController$$ExternalSyntheticLambda0(2);
        rotationButtonController$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.mCancelPendingRotationProposal = rotationButtonController$$ExternalSyntheticLambda02;
        this.mDockedReceiver = new BroadcastReceiver() { // from class: com.android.systemui.shared.rotation.RotationButtonController.1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                RotationButtonController rotationButtonController = RotationButtonController.this;
                if (intent == null) {
                    return;
                }
                rotationButtonController.mDocked = intent.getIntExtra("android.intent.extra.DOCK_STATE", 0) != 0;
            }
        };
        this.mRotationWatcher = new RotationWatcher(this, 0);
        this.mContext = context;
        this.mUiHandler = context.getMainThreadHandler();
        this.mUiExecutor = context.getMainExecutor();
        this.mLightIconColor = i;
        this.mDarkIconColor = i2;
        this.mIconCcwStart0ResId = R.drawable.ic_sysbar_rotate_button_ccw_start_0_oplus;
        this.mIconCcwStart90ResId = R.drawable.ic_sysbar_rotate_button_ccw_start_90_oplus;
        this.mIconCwStart0ResId = R.drawable.ic_sysbar_rotate_button_cw_start_0_oplus;
        this.mIconCwStart90ResId = R.drawable.ic_sysbar_rotate_button_cw_start_90_oplus;
        this.mIconResId = R.drawable.ic_sysbar_rotate_button_ccw_start_90_oplus;
        this.mAccessibilityManager = AccessibilityManager.getInstance(context);
        TaskStackListenerImpl taskStackListenerImpl = new TaskStackListenerImpl();
        taskStackListenerImpl.this$0 = this;
        VarHandle.storeStoreFence();
        this.mTaskStackListener = taskStackListenerImpl;
        this.mWindowRotationProvider = navigationBarView$$ExternalSyntheticLambda1;
        this.mRotationPolicyWrapper = rotationPolicyWrapper;
        this.mBgExecutor = context.getMainExecutor();
    }

    @VisibleForTesting
    @SuppressLint({"InlinedApi"})
    public boolean canShowRotationButton() {
        return this.mIsNavigationBarShowing || this.mBehavior == 1 || QuickStepContract.isGesturalMode(this.mNavBarMode);
    }

    public Context getContext() {
        return this.mContext;
    }

    public int getDarkIconColor() {
        return this.mDarkIconColor;
    }

    public int getIconResId() {
        return this.mIconResId;
    }

    public int getLightIconColor() {
        return this.mLightIconColor;
    }

    public RotationButton getRotationButton() {
        return this.mRotationButton;
    }

    public final void onRotationWatcherChanged(int i, Boolean bool) {
        RotationButton rotationButton;
        if (this.mListenersRegistered && bool != null) {
            if (bool.booleanValue() || ((rotationButton = this.mRotationButton) != null && ((FloatingRotationButton) rotationButton).mIsShowing)) {
                if (this.mSkipOverrideUserLockPrefsOnce) {
                    this.mSkipOverrideUserLockPrefsOnce = false;
                } else {
                    DeviceUtils.INSTANCE.getClass();
                    if (DeviceUtils.isTablet()) {
                        ExifInterface$$ExternalSyntheticOutline1.m(i, "skip OverrideUserLock, ", "RotationButtonController");
                    } else if (i == 0 && bool.booleanValue() && !this.mDocked) {
                        this.mRotationPolicyWrapper.setRotationLockAtAngle(true, i, "RotationButtonController#onRotationWatcherChanged");
                    }
                }
                setRotateSuggestionButtonState(false, true);
            }
        }
    }

    public final void rescheduleRotationTimeout(boolean z) {
        Animator animator;
        RotationButton rotationButton;
        if (!z || (((animator = this.mRotateHideAnimator) == null || !animator.isRunning()) && (rotationButton = this.mRotationButton) != null && ((FloatingRotationButton) rotationButton).mIsShowing)) {
            Handler handler = this.mUiHandler;
            RotationButtonController$$ExternalSyntheticLambda0 rotationButtonController$$ExternalSyntheticLambda0 = this.mRemoveRotationProposal;
            handler.removeCallbacks(rotationButtonController$$ExternalSyntheticLambda0);
            handler.postDelayed(rotationButtonController$$ExternalSyntheticLambda0, this.mAccessibilityManager.getRecommendedTimeoutMillis(this.mHoveringRotationSuggestion ? 16000 : 5000, 4));
        }
    }

    public void setBgExecutor(Executor executor) {
        this.mBgExecutor = executor;
    }

    public void setDarkIntensity(float f) {
        RotationButton rotationButton = this.mRotationButton;
        if (rotationButton != null) {
            ((FloatingRotationButton) rotationButton).setDarkIntensity(f);
        }
    }

    public void setHomeRotationEnabled(boolean z) {
        this.mHomeRotationEnabled = z;
        if (!this.mIsRecentsAnimationRunning || z) {
            return;
        }
        setRotateSuggestionButtonState(false, true);
    }

    public void setRecentsAnimationRunning(boolean z) {
        this.mIsRecentsAnimationRunning = z;
        if (!z || this.mHomeRotationEnabled) {
            return;
        }
        setRotateSuggestionButtonState(false, true);
    }

    public final void setRotateSuggestionButtonState(boolean z, boolean z2) {
        View currentView;
        Drawable imageDrawable;
        RotationButton rotationButton = this.mRotationButton;
        if (rotationButton == null) {
            return;
        }
        if ((!z && !((FloatingRotationButton) rotationButton).mIsShowing) || (currentView = ((FloatingRotationButton) rotationButton).getCurrentView()) == null || (imageDrawable = ((FloatingRotationButton) this.mRotationButton).getImageDrawable()) == null) {
            return;
        }
        this.mPendingRotationSuggestion = false;
        this.mUiHandler.removeCallbacks(this.mCancelPendingRotationProposal);
        int i = 1;
        ViewRippler viewRippler = this.mViewRippler;
        if (!z) {
            View view = viewRippler.mRoot;
            if (view != null) {
                view.removeCallbacks(viewRippler.mRipple);
            }
            Animator animator = this.mRotateHideAnimator;
            if (z2) {
                if (animator != null && animator.isRunning()) {
                    this.mRotateHideAnimator.pause();
                }
                ((FloatingRotationButton) this.mRotationButton).hide();
                return;
            }
            if (animator == null || !animator.isRunning()) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(currentView, "alpha", 0.0f);
                objectAnimatorOfFloat.setDuration(100L);
                objectAnimatorOfFloat.setInterpolator(LINEAR_INTERPOLATOR);
                objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.shared.rotation.RotationButtonController.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator2) {
                        RotationButton rotationButton2 = RotationButtonController.this.mRotationButton;
                        if (rotationButton2 != null) {
                            ((FloatingRotationButton) rotationButton2).hide();
                        }
                    }
                });
                this.mRotateHideAnimator = objectAnimatorOfFloat;
                objectAnimatorOfFloat.start();
                return;
            }
            return;
        }
        Animator animator2 = this.mRotateHideAnimator;
        if (animator2 != null && animator2.isRunning()) {
            this.mRotateHideAnimator.cancel();
        }
        this.mRotateHideAnimator = null;
        currentView.setAlpha(1.0f);
        if (imageDrawable instanceof AnimatedVectorDrawable) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) imageDrawable;
            animatedVectorDrawable.reset();
            animatedVectorDrawable.start();
        }
        if (Settings.Secure.getInt(this.mContext.getContentResolver(), "num_rotation_suggestions_accepted", 0) < 3) {
            View view2 = viewRippler.mRoot;
            ViewRippler.AnonymousClass1 anonymousClass1 = viewRippler.mRipple;
            if (view2 != null) {
                view2.removeCallbacks(anonymousClass1);
            }
            viewRippler.mRoot = currentView;
            currentView.postOnAnimationDelayed(anonymousClass1, 50L);
            viewRippler.mRoot.postOnAnimationDelayed(anonymousClass1, 2000L);
            viewRippler.mRoot.postOnAnimationDelayed(anonymousClass1, 4000L);
            viewRippler.mRoot.postOnAnimationDelayed(anonymousClass1, 6000L);
            viewRippler.mRoot.postOnAnimationDelayed(anonymousClass1, 8000L);
        }
        FloatingRotationButton floatingRotationButton = (FloatingRotationButton) this.mRotationButton;
        if (floatingRotationButton.mIsShowing) {
            return;
        }
        floatingRotationButton.mIsShowing = true;
        floatingRotationButton.mWindowManager.addView(floatingRotationButton.mKeyButtonContainer, floatingRotationButton.adjustViewPositionAndCreateLayoutParams());
        AnimatedVectorDrawable animatedVectorDrawable2 = floatingRotationButton.mAnimatedDrawable;
        if (animatedVectorDrawable2 != null) {
            animatedVectorDrawable2.reset();
            floatingRotationButton.mAnimatedDrawable.start();
        }
        FloatingRotationButtonView floatingRotationButtonView = floatingRotationButton.mKeyButtonView;
        FloatingRotationButton$$ExternalSyntheticLambda0 floatingRotationButton$$ExternalSyntheticLambda0 = new FloatingRotationButton$$ExternalSyntheticLambda0(i);
        floatingRotationButton$$ExternalSyntheticLambda0.f$0 = floatingRotationButton;
        VarHandle.storeStoreFence();
        OneShotPreDrawListener.add(floatingRotationButtonView, floatingRotationButton$$ExternalSyntheticLambda0);
    }

    public void setTaskStackChangedConsumer(Consumer<Boolean> consumer) {
        this.mTaskStackChangedConsumer = consumer;
    }

    public final void showAndLogRotationSuggestion() {
        setRotateSuggestionButtonState(true);
        rescheduleRotationTimeout(false);
        this.mUiEventLogger.log(RotationButtonEvent.ROTATION_SUGGESTION_SHOWN);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    class RotationWatcher extends IRotationWatcher.Stub {
        private RotationButtonController mHost;

        private RotationWatcher(@NonNull RotationButtonController rotationButtonController) {
            this.mHost = rotationButtonController;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHost() {
            this.mHost = null;
        }

        public void onRotationChanged(int i) {
            RotationButtonController rotationButtonController = this.mHost;
            if (rotationButtonController == null) {
                return;
            }
            Boolean boolIsRotationLocked = RotationPolicyUtil.isRotationLocked(rotationButtonController.mContext);
            Handler handler = rotationButtonController.mUiHandler;
            RotationButtonController$RotationWatcher$$ExternalSyntheticLambda0 rotationButtonController$RotationWatcher$$ExternalSyntheticLambda0 = new RotationButtonController$RotationWatcher$$ExternalSyntheticLambda0();
            rotationButtonController$RotationWatcher$$ExternalSyntheticLambda0.f$0 = rotationButtonController;
            rotationButtonController$RotationWatcher$$ExternalSyntheticLambda0.f$1 = i;
            rotationButtonController$RotationWatcher$$ExternalSyntheticLambda0.f$2 = boolIsRotationLocked;
            VarHandle.storeStoreFence();
            handler.postAtFrontOfQueue(rotationButtonController$RotationWatcher$$ExternalSyntheticLambda0);
        }

        public /* synthetic */ RotationWatcher(RotationButtonController rotationButtonController, int i) {
            this(rotationButtonController);
        }
    }

    public void setRotateSuggestionButtonState(boolean z) {
        setRotateSuggestionButtonState(z, false);
    }
}
