package com.android.systemui.accessibility;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.Nullable;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.GradientDrawable;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.util.Log;
import android.util.Property;
import android.view.IRotationWatcher;
import android.view.IWindowManager;
import android.view.LayoutInflater;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.policy.ScreenDecorationsUtils;
import com.android.systemui.util.leak.RotationUtils;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class FullscreenMagnificationController implements ComponentCallbacks {
    public static final boolean DEBUG = Log.isLoggable("FullscreenMagController", 3);
    public static final Region sEmptyRegion = new Region();
    public final AccessibilityManager mAccessibilityManager;
    public int mActivationState;
    public int mBorderOffset;
    public int mBorderStoke;
    public final Configuration mConfiguration;
    public final Context mContext;
    public String mCurrentDisplayUniqueId;
    public final int mDisplayId;
    public final AnonymousClass2 mDisplayListener;
    public final DisplayManager mDisplayManager;
    public final Executor mExecutor;
    public final Handler mHandler;
    public final FullscreenMagnificationController$$ExternalSyntheticLambda1 mHideBorderImmediatelyRunnable;
    public final IWindowManager mIWindowManager;
    public final long mLongAnimationTimeMs;
    public int mRotation;
    public final IRotationWatcher mRotationWatcher;
    public final Supplier mScvhSupplier;
    public boolean mShouldAttachOverlay;
    public final FullscreenMagnificationController$$ExternalSyntheticLambda1 mShowBorderRunnable;

    @VisibleForTesting
    @Nullable
    ValueAnimator mShowHideBorderAnimator;
    public final SurfaceControl.Transaction mTransaction;
    public final Rect mWindowBounds;
    public final WindowManager mWindowManager;
    public SurfaceControlViewHost mSurfaceControlViewHost = null;
    public SurfaceControl mBorderSurfaceControl = null;
    public View mFullscreenBorder = null;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.FullscreenMagnificationController$2, reason: invalid class name */
    public final class AnonymousClass2 implements DisplayManager.DisplayListener {
        public /* synthetic */ FullscreenMagnificationController this$0;

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayChanged(int i) {
            String uniqueId = this.this$0.mContext.getDisplayNoVerify().getUniqueId();
            if (uniqueId.equals(this.this$0.mCurrentDisplayUniqueId)) {
                return;
            }
            FullscreenMagnificationController fullscreenMagnificationController = this.this$0;
            fullscreenMagnificationController.mCurrentDisplayUniqueId = uniqueId;
            Handler handler = fullscreenMagnificationController.mHandler;
            FullscreenMagnificationController$$ExternalSyntheticLambda1 fullscreenMagnificationController$$ExternalSyntheticLambda1 = new FullscreenMagnificationController$$ExternalSyntheticLambda1(3);
            fullscreenMagnificationController$$ExternalSyntheticLambda1.f$0 = fullscreenMagnificationController;
            VarHandle.storeStoreFence();
            handler.post(fullscreenMagnificationController$$ExternalSyntheticLambda1);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayRemoved(int i) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.FullscreenMagnificationController$3, reason: invalid class name */
    public final class AnonymousClass3 extends AnimatorListenerAdapter {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ FullscreenMagnificationController this$0;

        public /* synthetic */ AnonymousClass3(FullscreenMagnificationController fullscreenMagnificationController, int i) {
            this.$r8$classId = i;
            this.this$0 = fullscreenMagnificationController;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    Handler handler = this.this$0.mHandler;
                    FullscreenMagnificationController$3$$ExternalSyntheticLambda0 fullscreenMagnificationController$3$$ExternalSyntheticLambda0 = new FullscreenMagnificationController$3$$ExternalSyntheticLambda0(0);
                    fullscreenMagnificationController$3$$ExternalSyntheticLambda0.f$0 = this;
                    VarHandle.storeStoreFence();
                    handler.post(fullscreenMagnificationController$3$$ExternalSyntheticLambda0);
                    break;
                default:
                    Handler handler2 = this.this$0.mHandler;
                    FullscreenMagnificationController$3$$ExternalSyntheticLambda0 fullscreenMagnificationController$3$$ExternalSyntheticLambda02 = new FullscreenMagnificationController$3$$ExternalSyntheticLambda0(1);
                    fullscreenMagnificationController$3$$ExternalSyntheticLambda02.f$0 = this;
                    VarHandle.storeStoreFence();
                    handler2.post(fullscreenMagnificationController$3$$ExternalSyntheticLambda02);
                    break;
            }
        }
    }

    @VisibleForTesting
    public FullscreenMagnificationController(Context context, Handler handler, Executor executor, DisplayManager displayManager, AccessibilityManager accessibilityManager, WindowManager windowManager, IWindowManager iWindowManager, Supplier<SurfaceControlViewHost> supplier, SurfaceControl.Transaction transaction) {
        FullscreenMagnificationController$$ExternalSyntheticLambda1 fullscreenMagnificationController$$ExternalSyntheticLambda1 = new FullscreenMagnificationController$$ExternalSyntheticLambda1(0);
        fullscreenMagnificationController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mHideBorderImmediatelyRunnable = fullscreenMagnificationController$$ExternalSyntheticLambda1;
        FullscreenMagnificationController$$ExternalSyntheticLambda1 fullscreenMagnificationController$$ExternalSyntheticLambda12 = new FullscreenMagnificationController$$ExternalSyntheticLambda1(1);
        fullscreenMagnificationController$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        this.mShowBorderRunnable = fullscreenMagnificationController$$ExternalSyntheticLambda12;
        this.mRotationWatcher = new IRotationWatcher.Stub() { // from class: com.android.systemui.accessibility.FullscreenMagnificationController.1
            public void onRotationChanged(int i) {
                FullscreenMagnificationController fullscreenMagnificationController = FullscreenMagnificationController.this;
                boolean z = FullscreenMagnificationController.DEBUG;
                fullscreenMagnificationController.handleScreenRotation();
            }
        };
        this.mShouldAttachOverlay = true;
        this.mActivationState = 0;
        this.mContext = context;
        this.mHandler = handler;
        this.mExecutor = executor;
        this.mAccessibilityManager = accessibilityManager;
        this.mWindowManager = windowManager;
        this.mIWindowManager = iWindowManager;
        this.mWindowBounds = windowManager.getCurrentWindowMetrics().getBounds();
        this.mTransaction = transaction;
        this.mScvhSupplier = supplier;
        updateDimensions();
        this.mDisplayId = context.getDisplayId();
        this.mConfiguration = new Configuration(context.getResources().getConfiguration());
        this.mLongAnimationTimeMs = context.getResources().getInteger(R.integer.config_longAnimTime);
        this.mCurrentDisplayUniqueId = context.getDisplayNoVerify().getUniqueId();
        this.mDisplayManager = displayManager;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDisplayListener = anonymousClass2;
    }

    private WindowManager.LayoutParams getBorderLayoutParams() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(this.mWindowBounds.width() + (this.mBorderOffset * 2), this.mWindowBounds.height() + (this.mBorderOffset * 2), 2032, 40, -2);
        layoutParams.setTrustedOverlay();
        return layoutParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setState(int i) {
        if (DEBUG) {
            Log.d("FullscreenMagController", "setState from " + this.mActivationState + " to " + i);
        }
        this.mActivationState = i;
    }

    @VisibleForTesting
    public void applyCornerRadiusToBorder() {
        if (isActivated() && (this.mFullscreenBorder.getBackground() instanceof GradientDrawable)) {
            float windowCornerRadius = ScreenDecorationsUtils.getWindowCornerRadius(this.mContext);
            GradientDrawable gradientDrawable = (GradientDrawable) this.mFullscreenBorder.getBackground();
            gradientDrawable.setStroke(this.mBorderStoke, this.mContext.getResources().getColor(com.android.systemui.R.color.magnification_border_color, this.mContext.getTheme()));
            gradientDrawable.setCornerRadius(windowCornerRadius);
        }
    }

    @VisibleForTesting
    public void cleanUpBorder() {
        this.mContext.unregisterComponentCallbacks(this);
        this.mDisplayManager.unregisterDisplayListener(this.mDisplayListener);
        SurfaceControlViewHost surfaceControlViewHost = this.mSurfaceControlViewHost;
        if (surfaceControlViewHost != null) {
            try {
                this.mTransaction.reparent(surfaceControlViewHost.getSurfacePackage().getSurfaceControl(), null);
                this.mSurfaceControlViewHost.release();
                this.mSurfaceControlViewHost = null;
            } catch (Exception e) {
                Log.e("FullscreenMagController", "surfaceControlViewHost release e:", e);
            }
        }
        SurfaceControl surfaceControl = this.mBorderSurfaceControl;
        if (surfaceControl != null) {
            this.mTransaction.reparent(surfaceControl, null).apply();
            this.mBorderSurfaceControl.release();
            this.mBorderSurfaceControl = null;
        }
        if (this.mFullscreenBorder != null) {
            if (this.mHandler.hasCallbacks(this.mHideBorderImmediatelyRunnable)) {
                this.mHandler.removeCallbacks(this.mHideBorderImmediatelyRunnable);
            }
            if (this.mHandler.hasCallbacks(this.mShowBorderRunnable)) {
                this.mHandler.removeCallbacks(this.mShowBorderRunnable);
            }
            this.mFullscreenBorder = null;
            try {
                this.mIWindowManager.removeRotationWatcher(this.mRotationWatcher);
            } catch (Exception e2) {
                Log.w("FullscreenMagController", "Failed to remove rotation watcher", e2);
            }
        }
        this.mShouldAttachOverlay = true;
        setState(0);
    }

    @VisibleForTesting
    public ValueAnimator createHideTargetAnimator(View view) {
        ValueAnimator valueAnimator = this.mShowHideBorderAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfFloat.setDuration(this.mLongAnimationTimeMs);
        objectAnimatorOfFloat.addListener(new AnonymousClass3(this, 1));
        return objectAnimatorOfFloat;
    }

    @VisibleForTesting
    public ValueAnimator createShowTargetAnimator(View view) {
        ValueAnimator valueAnimator = this.mShowHideBorderAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
        objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        objectAnimatorOfFloat.setDuration(this.mLongAnimationTimeMs);
        objectAnimatorOfFloat.addListener(new AnonymousClass3(this, 0));
        return objectAnimatorOfFloat;
    }

    @VisibleForTesting
    public int getState() {
        return this.mActivationState;
    }

    public final void handleScreenRotation() {
        if (isActivated()) {
            if (this.mHandler.hasCallbacks(this.mShowBorderRunnable)) {
                this.mHandler.removeCallbacks(this.mShowBorderRunnable);
            }
            Handler handler = this.mHandler;
            FullscreenMagnificationController$$ExternalSyntheticLambda1 fullscreenMagnificationController$$ExternalSyntheticLambda1 = new FullscreenMagnificationController$$ExternalSyntheticLambda1(2);
            fullscreenMagnificationController$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            handler.postAtFrontOfQueue(fullscreenMagnificationController$$ExternalSyntheticLambda1);
            this.mHandler.postAtFrontOfQueue(this.mHideBorderImmediatelyRunnable);
            this.mHandler.postDelayed(this.mShowBorderRunnable, this.mLongAnimationTimeMs);
        }
    }

    public final boolean isActivated() {
        return this.mFullscreenBorder != null;
    }

    @VisibleForTesting
    public void onConfigurationChanged(int i) {
        boolean z;
        if ((i & 4096) == 0 && (i & 1024) == 0 && (i & 128) == 0) {
            z = false;
        } else {
            updateDimensions();
            this.mWindowBounds.set(this.mWindowManager.getCurrentWindowMetrics().getBounds());
            z = true;
        }
        if (this.mFullscreenBorder == null) {
            return;
        }
        if (z) {
            this.mSurfaceControlViewHost.relayout((this.mBorderOffset * 2) + this.mWindowBounds.width(), (this.mBorderOffset * 2) + this.mWindowBounds.height());
            SurfaceControl.Transaction transaction = this.mTransaction;
            SurfaceControl surfaceControl = this.mBorderSurfaceControl;
            int i2 = this.mBorderOffset;
            transaction.setPosition(surfaceControl, -i2, -i2).apply();
        }
        int rotation = RotationUtils.getRotation(this.mContext);
        if (rotation != this.mRotation) {
            this.mRotation = rotation;
            handleScreenRotation();
        }
    }

    public final void onFullscreenMagnificationActivationChanged(boolean z) {
        if (!z) {
            int state = getState();
            if (state == 1 || state == 0) {
                return;
            }
            setState(1);
            ValueAnimator valueAnimator = this.mShowHideBorderAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (isActivated()) {
                ValueAnimator valueAnimatorCreateHideTargetAnimator = createHideTargetAnimator(this.mFullscreenBorder);
                this.mShowHideBorderAnimator = valueAnimatorCreateHideTargetAnimator;
                valueAnimatorCreateHideTargetAnimator.start();
                return;
            }
            return;
        }
        int state2 = getState();
        if (state2 == 2 || state2 == 3) {
            return;
        }
        setState(2);
        ValueAnimator valueAnimator2 = this.mShowHideBorderAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        onConfigurationChanged(this.mContext.getResources().getConfiguration());
        this.mContext.registerComponentCallbacks(this);
        if (this.mSurfaceControlViewHost == null) {
            View viewInflate = LayoutInflater.from(this.mContext).inflate(com.android.systemui.R.layout.fullscreen_magnification_border, (ViewGroup) null);
            this.mFullscreenBorder = viewInflate;
            viewInflate.setAlpha(0.0f);
            SurfaceControlViewHost surfaceControlViewHost = (SurfaceControlViewHost) this.mScvhSupplier.get();
            this.mSurfaceControlViewHost = surfaceControlViewHost;
            surfaceControlViewHost.setView(this.mFullscreenBorder, getBorderLayoutParams());
            this.mBorderSurfaceControl = this.mSurfaceControlViewHost.getSurfacePackage().getSurfaceControl();
            try {
                this.mIWindowManager.watchRotation(this.mRotationWatcher, 0);
            } catch (Exception e) {
                Log.w("FullscreenMagController", "Failed to register rotation watcher", e);
            }
            applyCornerRadiusToBorder();
            this.mShouldAttachOverlay = true;
        }
        SurfaceControl.Transaction transaction = this.mTransaction;
        Executor executor = this.mExecutor;
        FullscreenMagnificationController$$ExternalSyntheticLambda3 fullscreenMagnificationController$$ExternalSyntheticLambda3 = new FullscreenMagnificationController$$ExternalSyntheticLambda3();
        fullscreenMagnificationController$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        SurfaceControl.Transaction transactionAddTransactionCommittedListener = transaction.addTransactionCommittedListener(executor, fullscreenMagnificationController$$ExternalSyntheticLambda3);
        SurfaceControl surfaceControl = this.mBorderSurfaceControl;
        float f = -this.mBorderOffset;
        transactionAddTransactionCommittedListener.setPosition(surfaceControl, f, f).setLayer(this.mBorderSurfaceControl, Integer.MAX_VALUE).show(this.mBorderSurfaceControl).apply();
        if (this.mShouldAttachOverlay) {
            this.mAccessibilityManager.attachAccessibilityOverlayToDisplay(this.mDisplayId, this.mBorderSurfaceControl);
            this.mShouldAttachOverlay = false;
        }
        this.mDisplayManager.registerDisplayListener(this.mDisplayListener, this.mHandler);
        if (this.mFullscreenBorder == null) {
            return;
        }
        this.mSurfaceControlViewHost.getRootSurfaceControl().setTouchableRegion(sEmptyRegion);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    public final void updateDimensions() {
        this.mBorderOffset = this.mContext.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.magnifier_border_width_fullscreen_with_offset) - this.mContext.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.magnifier_border_width_fullscreen);
        this.mBorderStoke = this.mContext.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.magnifier_border_width_fullscreen_with_offset);
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        int iDiff = configuration.diff(this.mConfiguration);
        this.mConfiguration.setTo(configuration);
        onConfigurationChanged(iDiff);
    }
}
