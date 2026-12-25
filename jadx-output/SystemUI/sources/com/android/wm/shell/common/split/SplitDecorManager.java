package com.android.wm.shell.common.split;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Binder;
import android.util.Log;
import android.view.IWindow;
import android.view.LayoutInflater;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.WindowlessWindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.window.InputTransferToken;
import com.android.launcher3.icons.IconProvider;
import com.android.wm.shell.R;
import com.android.wm.shell.common.ScreenshotUtils;
import com.android.wm.shell.common.SurfaceUtils;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class SplitDecorManager extends WindowlessWindowManager {
    private static final String GAP_BACKGROUND_SURFACE_NAME = "GapBackground";
    private static final String RESIZING_BACKGROUND_SURFACE_NAME = "ResizingBackground";
    private static final String TAG = "SplitDecorManager";
    private final Map<Consumer<Boolean>, Boolean> mAnimFinishCallbacks;
    private final List<Animator> mAnimators;
    private SurfaceControl mBackgroundLeash;
    private ValueAnimator mFadeAnimator;
    private SurfaceControl mGapBackgroundLeash;
    private SurfaceControl mHostLeash;
    private Drawable mIcon;
    private SurfaceControl mIconLeash;
    private final IconProvider mIconProvider;
    private int mIconSize;
    private final Rect mInstantaneousBounds;
    private boolean mIsCurrentlyChanging;
    private int mOffsetX;
    private int mOffsetY;
    private final Rect mOldMainBounds;
    private final Rect mOldSideBounds;
    private int mRunningAnimationCount;
    private SurfaceControl mScreenshot;
    private ValueAnimator mScreenshotAnimator;
    private boolean mShown;
    private final Rect mTempRect;
    private ImageView mVeilIconView;
    private SurfaceControlViewHost mViewHost;

    public SplitDecorManager(Configuration configuration, IconProvider iconProvider) {
        super(configuration, (SurfaceControl) null, (InputTransferToken) null);
        this.mOldMainBounds = new Rect();
        this.mOldSideBounds = new Rect();
        this.mInstantaneousBounds = new Rect();
        this.mTempRect = new Rect();
        this.mAnimators = new ArrayList();
        this.mRunningAnimationCount = 0;
        this.mAnimFinishCallbacks = new HashMap();
        this.mIconProvider = iconProvider;
    }

    private void animateResized(SurfaceControl.Transaction transaction, final Consumer<Boolean> consumer) {
        ValueAnimator valueAnimator = this.mScreenshotAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mScreenshotAnimator.cancel();
        }
        if (consumer != null) {
            this.mAnimFinishCallbacks.put(consumer, Boolean.FALSE);
        }
        SurfaceControl surfaceControl = this.mScreenshot;
        if (surfaceControl != null) {
            transaction.setPosition(surfaceControl, this.mOffsetX, this.mOffsetY);
            final SurfaceControl.Transaction transaction2 = new SurfaceControl.Transaction();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.mScreenshotAnimator = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(133L);
            ValueAnimator valueAnimator2 = this.mScreenshotAnimator;
            SplitDecorManager$$ExternalSyntheticLambda2 splitDecorManager$$ExternalSyntheticLambda2 = new SplitDecorManager$$ExternalSyntheticLambda2();
            splitDecorManager$$ExternalSyntheticLambda2.f$0 = this;
            splitDecorManager$$ExternalSyntheticLambda2.f$1 = transaction2;
            VarHandle.storeStoreFence();
            valueAnimator2.addUpdateListener(splitDecorManager$$ExternalSyntheticLambda2);
            this.mScreenshotAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.common.split.SplitDecorManager.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    SplitDecorManager splitDecorManager = SplitDecorManager.this;
                    splitDecorManager.mRunningAnimationCount--;
                    transaction2.remove(SplitDecorManager.this.mScreenshot);
                    transaction2.apply();
                    transaction2.close();
                    SplitDecorManager.this.mScreenshot = null;
                    SplitDecorManager.this.mAnimators.remove(SplitDecorManager.this.mScreenshotAnimator);
                    SplitDecorManager.this.mScreenshotAnimator = null;
                    SplitDecorManager.this.updateCallbackStatus(true, consumer);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    SplitDecorManager.this.mRunningAnimationCount++;
                }
            });
            this.mAnimators.add(this.mScreenshotAnimator);
            this.mScreenshotAnimator.start();
        }
        if (this.mVeilIconView == null) {
            updateCallbackStatus(false, consumer);
            return;
        }
        this.mIsCurrentlyChanging = false;
        this.mOffsetX = 0;
        this.mOffsetY = 0;
        this.mOldMainBounds.setEmpty();
        this.mOldSideBounds.setEmpty();
        this.mInstantaneousBounds.setEmpty();
        ValueAnimator valueAnimator3 = this.mFadeAnimator;
        int i = 1;
        if (valueAnimator3 != null && valueAnimator3.isRunning() && !this.mShown) {
            this.mRunningAnimationCount++;
            final SurfaceControl.Transaction transaction3 = new SurfaceControl.Transaction();
            this.mFadeAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.common.split.SplitDecorManager.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    SplitDecorManager splitDecorManager = SplitDecorManager.this;
                    splitDecorManager.mRunningAnimationCount--;
                    SplitDecorManager.this.releaseDecor(transaction3);
                    transaction3.apply();
                    transaction3.close();
                    SplitDecorManager.this.updateCallbackStatus(true, consumer);
                }
            });
        } else if (!this.mShown) {
            releaseDecor(transaction);
            updateCallbackStatus(false, consumer);
        } else {
            if (consumer != null) {
                this.mAnimFinishCallbacks.put(consumer, Boolean.TRUE);
            }
            fadeOutDecor(new SplitDecorManager$$ExternalSyntheticLambda0(i), false);
        }
    }

    private void cancelRunningAnimations() {
        ValueAnimator valueAnimator = this.mFadeAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mFadeAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.mScreenshotAnimator;
        if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
            return;
        }
        this.mScreenshotAnimator.cancel();
    }

    private static float[] getResizingBackgroundColor(ActivityManager.RunningTaskInfo runningTaskInfo) {
        int backgroundColor = runningTaskInfo.taskDescription.getBackgroundColor();
        if (backgroundColor == -1) {
            backgroundColor = -1;
        }
        return Color.valueOf(backgroundColor).getComponents();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateResized$1(SurfaceControl.Transaction transaction, ValueAnimator valueAnimator) {
        transaction.setAlpha(this.mScreenshot, ((Float) valueAnimator.getAnimatedValue()).floatValue());
        transaction.apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$animateResized$2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$fadeOutVeilAndCleanUp$3() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onResized$0(Boolean bool) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startFadeAnimation$4(Runnable runnable, Boolean bool) {
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startFadeAnimation$5(SurfaceControl.Transaction transaction, boolean z, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        SurfaceControl surfaceControl = this.mBackgroundLeash;
        if (surfaceControl != null) {
            transaction.setAlpha(surfaceControl, z ? fFloatValue : 1.0f - fFloatValue);
        }
        SurfaceControl surfaceControl2 = this.mIconLeash;
        if (surfaceControl2 != null) {
            if (!z) {
                fFloatValue = 1.0f - fFloatValue;
            }
            transaction.setAlpha(surfaceControl2, fFloatValue);
        }
        transaction.apply();
    }

    private void startFadeAnimation(final boolean z, final boolean z2, Runnable runnable, boolean z3) {
        final SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        final SplitDecorManager$$ExternalSyntheticLambda4 splitDecorManager$$ExternalSyntheticLambda4 = new SplitDecorManager$$ExternalSyntheticLambda4();
        splitDecorManager$$ExternalSyntheticLambda4.f$0 = runnable;
        VarHandle.storeStoreFence();
        this.mAnimFinishCallbacks.put(splitDecorManager$$ExternalSyntheticLambda4, Boolean.FALSE);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mFadeAnimator = valueAnimatorOfFloat;
        if (z3) {
            valueAnimatorOfFloat.setStartDelay(300L);
        }
        this.mFadeAnimator.setDuration(133L);
        ValueAnimator valueAnimator = this.mFadeAnimator;
        SplitDecorManager$$ExternalSyntheticLambda5 splitDecorManager$$ExternalSyntheticLambda5 = new SplitDecorManager$$ExternalSyntheticLambda5();
        splitDecorManager$$ExternalSyntheticLambda5.f$0 = this;
        splitDecorManager$$ExternalSyntheticLambda5.f$1 = transaction;
        splitDecorManager$$ExternalSyntheticLambda5.f$2 = z;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(splitDecorManager$$ExternalSyntheticLambda5);
        this.mFadeAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.common.split.SplitDecorManager.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                SplitDecorManager splitDecorManager = SplitDecorManager.this;
                splitDecorManager.mRunningAnimationCount--;
                if (!z) {
                    if (SplitDecorManager.this.mBackgroundLeash != null) {
                        transaction.hide(SplitDecorManager.this.mBackgroundLeash);
                    }
                    if (SplitDecorManager.this.mIconLeash != null) {
                        transaction.hide(SplitDecorManager.this.mIconLeash);
                    }
                }
                if (z2) {
                    SplitDecorManager.this.releaseDecor(transaction);
                }
                transaction.apply();
                transaction.close();
                SplitDecorManager.this.mAnimators.remove(SplitDecorManager.this.mFadeAnimator);
                SplitDecorManager.this.mFadeAnimator = null;
                SplitDecorManager.this.updateCallbackStatus(true, splitDecorManager$$ExternalSyntheticLambda4);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                SplitDecorManager.this.mRunningAnimationCount++;
                if (z) {
                    transaction.show(SplitDecorManager.this.mBackgroundLeash).show(SplitDecorManager.this.mIconLeash);
                }
                if (SplitDecorManager.this.mGapBackgroundLeash != null) {
                    transaction.setVisibility(SplitDecorManager.this.mGapBackgroundLeash, z);
                }
                transaction.apply();
            }
        });
        this.mAnimators.add(this.mFadeAnimator);
        this.mFadeAnimator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateCallbackStatus(boolean z, Consumer<Boolean> consumer) {
        if (consumer == null) {
            return;
        }
        if (this.mAnimFinishCallbacks.get(consumer) == null) {
            Log.e(TAG, "Finish callback not found!");
            return;
        }
        this.mAnimFinishCallbacks.put(consumer, Boolean.valueOf(z));
        if (this.mRunningAnimationCount != 0) {
            return;
        }
        for (Map.Entry<Consumer<Boolean>, Boolean> entry : this.mAnimFinishCallbacks.entrySet()) {
            entry.getKey().accept(entry.getValue());
        }
        this.mAnimFinishCallbacks.clear();
    }

    public void drawNextVeilFrameForSwapAnimation(ActivityManager.RunningTaskInfo runningTaskInfo, Rect rect, SurfaceControl.Transaction transaction, boolean z, SurfaceControl surfaceControl, float f, float f2) {
        ActivityInfo activityInfo;
        ValueAnimator valueAnimator;
        if (this.mVeilIconView == null) {
            return;
        }
        if (!this.mIsCurrentlyChanging) {
            this.mIsCurrentlyChanging = true;
        }
        this.mInstantaneousBounds.set(rect);
        this.mOffsetX = (int) f;
        this.mOffsetY = (int) f2;
        transaction.setLayer(surfaceControl, z ? -10 : 20);
        if (!this.mShown && (valueAnimator = this.mFadeAnimator) != null && valueAnimator.isRunning()) {
            this.mFadeAnimator.cancel();
        }
        if (this.mBackgroundLeash == null) {
            SurfaceControl surfaceControlMakeColorLayer = SurfaceUtils.makeColorLayer(this.mHostLeash, RESIZING_BACKGROUND_SURFACE_NAME);
            this.mBackgroundLeash = surfaceControlMakeColorLayer;
            transaction.setColor(surfaceControlMakeColorLayer, getResizingBackgroundColor(runningTaskInfo)).setLayer(this.mBackgroundLeash, SplitLayout.RESTING_DIM_LAYER);
        }
        if (this.mIcon == null && (activityInfo = runningTaskInfo.topActivityInfo) != null) {
            Drawable icon = this.mIconProvider.getIcon(activityInfo);
            this.mIcon = icon;
            this.mVeilIconView.setImageDrawable(icon);
            this.mVeilIconView.setVisibility(0);
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) this.mViewHost.getView().getLayoutParams();
            int i = this.mIconSize;
            layoutParams.width = i;
            layoutParams.height = i;
            this.mViewHost.relayout(layoutParams);
            transaction.setLayer(this.mIconLeash, Integer.MAX_VALUE);
        }
        transaction.setPosition(this.mIconLeash, ((rect.width() / 2) - (this.mIconSize / 2)) - this.mOffsetX, ((rect.height() / 2) - (this.mIconSize / 2)) - this.mOffsetY);
        if (this.mShown) {
            return;
        }
        startFadeAnimation(true, false, null, false);
        this.mShown = true;
    }

    public void fadeOutDecor(Runnable runnable, boolean z) {
        if (!this.mShown) {
            if (runnable != null) {
                runnable.run();
            }
        } else {
            ValueAnimator valueAnimator = this.mFadeAnimator;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.mFadeAnimator.cancel();
            }
            startFadeAnimation(false, true, runnable, z);
            this.mShown = false;
        }
    }

    public void fadeOutVeilAndCleanUp(SurfaceControl.Transaction transaction) {
        if (this.mVeilIconView == null) {
            return;
        }
        transaction.setPosition(this.mIconLeash, (this.mInstantaneousBounds.width() / 2.0f) - (this.mIconSize / 2.0f), (this.mInstantaneousBounds.height() / 2.0f) - (this.mIconSize / 2.0f));
        this.mIsCurrentlyChanging = false;
        this.mOffsetX = 0;
        this.mOffsetY = 0;
        this.mInstantaneousBounds.setEmpty();
        fadeOutDecor(new SplitDecorManager$$ExternalSyntheticLambda0(0), true);
    }

    public List<Animator> getAnimators() {
        return this.mAnimators;
    }

    public SurfaceControl getParentSurface(IWindow iWindow, WindowManager.LayoutParams layoutParams) {
        SurfaceControl surfaceControlBuild = new SurfaceControl.Builder().setContainerLayer().setName(TAG).setHidden(true).setParent(this.mHostLeash).setCallsite("SplitDecorManager#attachToParentSurface").build();
        this.mIconLeash = surfaceControlBuild;
        return surfaceControlBuild;
    }

    public void inflate(Context context, SurfaceControl surfaceControl) {
        if (this.mIconLeash == null || this.mViewHost == null) {
            Context contextCreateWindowContext = context.createWindowContext(context.getDisplay(), 2038, null);
            this.mHostLeash = surfaceControl;
            this.mViewHost = new SurfaceControlViewHost(contextCreateWindowContext, contextCreateWindowContext.getDisplay(), this, "SplitDecorManager");
            this.mIconSize = contextCreateWindowContext.getResources().getDimensionPixelSize(R.dimen.split_icon_size);
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(contextCreateWindowContext).inflate(R.layout.split_decor, (ViewGroup) null);
            this.mVeilIconView = (ImageView) frameLayout.findViewById(R.id.split_resizing_icon);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(0, 0, 2038, 24, -3);
            int i = this.mIconSize;
            layoutParams.width = i;
            layoutParams.height = i;
            layoutParams.token = new Binder();
            layoutParams.setTitle(TAG);
            layoutParams.privateFlags |= 536870976;
            layoutParams.inputFeatures |= 1;
            this.mViewHost.setView(frameLayout, layoutParams);
        }
    }

    public void onResized(SurfaceControl.Transaction transaction, Consumer<Boolean> consumer) {
        SplitDecorManager$$ExternalSyntheticLambda1 splitDecorManager$$ExternalSyntheticLambda1 = (consumer == null || this.mRunningAnimationCount <= 0) ? null : new SplitDecorManager$$ExternalSyntheticLambda1();
        if (splitDecorManager$$ExternalSyntheticLambda1 != null) {
            this.mRunningAnimationCount++;
            this.mAnimFinishCallbacks.put(splitDecorManager$$ExternalSyntheticLambda1, Boolean.FALSE);
        }
        animateResized(transaction, consumer);
        if (splitDecorManager$$ExternalSyntheticLambda1 != null) {
            this.mRunningAnimationCount--;
            updateCallbackStatus(false, splitDecorManager$$ExternalSyntheticLambda1);
        }
    }

    public void onResizing(ActivityManager.RunningTaskInfo runningTaskInfo, Rect rect, Rect rect2, Rect rect3, SurfaceControl.Transaction transaction, int i, int i2, boolean z) {
        ActivityInfo activityInfo;
        ValueAnimator valueAnimator;
        if (this.mVeilIconView == null) {
            return;
        }
        if (!this.mIsCurrentlyChanging) {
            this.mIsCurrentlyChanging = true;
            this.mOldMainBounds.set(rect);
            this.mOldSideBounds.set(rect2);
        }
        this.mInstantaneousBounds.set(rect);
        this.mOffsetX = i;
        this.mOffsetY = i2;
        boolean z2 = rect3.contains(rect) && ((this.mOldSideBounds.width() <= 1 || this.mOldSideBounds.height() <= 1) || (rect.width() > this.mOldMainBounds.width() || rect.height() > this.mOldMainBounds.height()));
        boolean z3 = z2 != this.mShown;
        if (z3 && (valueAnimator = this.mFadeAnimator) != null && valueAnimator.isRunning()) {
            this.mFadeAnimator.cancel();
        }
        if (this.mBackgroundLeash == null) {
            SurfaceControl surfaceControlMakeColorLayer = SurfaceUtils.makeColorLayer(this.mHostLeash, RESIZING_BACKGROUND_SURFACE_NAME);
            this.mBackgroundLeash = surfaceControlMakeColorLayer;
            transaction.setColor(surfaceControlMakeColorLayer, getResizingBackgroundColor(runningTaskInfo)).setLayer(this.mBackgroundLeash, SplitLayout.RESTING_DIM_LAYER);
        }
        if (this.mGapBackgroundLeash == null && !z) {
            boolean z4 = rect.height() == rect2.height();
            int iWidth = z4 ? this.mOldMainBounds.width() : 0;
            int iHeight = z4 ? 0 : this.mOldMainBounds.height();
            SurfaceControl surfaceControlMakeColorLayer2 = SurfaceUtils.makeColorLayer(this.mHostLeash, GAP_BACKGROUND_SURFACE_NAME);
            this.mGapBackgroundLeash = surfaceControlMakeColorLayer2;
            transaction.setColor(surfaceControlMakeColorLayer2, getResizingBackgroundColor(runningTaskInfo)).setLayer(this.mGapBackgroundLeash, 2147483645).setPosition(this.mGapBackgroundLeash, iWidth, iHeight).setWindowCrop(this.mGapBackgroundLeash, rect2.width(), rect2.height());
        }
        if (this.mIcon == null && (activityInfo = runningTaskInfo.topActivityInfo) != null) {
            Drawable icon = this.mIconProvider.getIcon(activityInfo);
            this.mIcon = icon;
            this.mVeilIconView.setImageDrawable(icon);
            this.mVeilIconView.setVisibility(0);
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) this.mViewHost.getView().getLayoutParams();
            int i3 = this.mIconSize;
            layoutParams.width = i3;
            layoutParams.height = i3;
            this.mViewHost.relayout(layoutParams);
            transaction.setLayer(this.mIconLeash, Integer.MAX_VALUE);
        }
        if (z3) {
            if (z) {
                transaction.setAlpha(this.mBackgroundLeash, z2 ? 1.0f : 0.0f);
                transaction.setVisibility(this.mBackgroundLeash, z2);
                transaction.setAlpha(this.mIconLeash, z2 ? 1.0f : 0.0f);
                transaction.setVisibility(this.mIconLeash, z2);
            } else {
                startFadeAnimation(z2, false, null, false);
            }
            this.mShown = z2;
        }
    }

    public void release(SurfaceControl.Transaction transaction) {
        cancelRunningAnimations();
        SurfaceControlViewHost surfaceControlViewHost = this.mViewHost;
        if (surfaceControlViewHost != null) {
            surfaceControlViewHost.release();
            this.mViewHost = null;
        }
        SurfaceControl surfaceControl = this.mIconLeash;
        if (surfaceControl != null) {
            transaction.remove(surfaceControl);
            this.mIconLeash = null;
        }
        SurfaceControl surfaceControl2 = this.mBackgroundLeash;
        if (surfaceControl2 != null) {
            transaction.remove(surfaceControl2);
            this.mBackgroundLeash = null;
        }
        SurfaceControl surfaceControl3 = this.mGapBackgroundLeash;
        if (surfaceControl3 != null) {
            transaction.remove(surfaceControl3);
            this.mGapBackgroundLeash = null;
        }
        SurfaceControl surfaceControl4 = this.mScreenshot;
        if (surfaceControl4 != null) {
            transaction.remove(surfaceControl4);
            this.mScreenshot = null;
        }
        this.mHostLeash = null;
        this.mIcon = null;
        this.mVeilIconView = null;
        this.mIsCurrentlyChanging = false;
        this.mShown = false;
        this.mOldMainBounds.setEmpty();
        this.mOldSideBounds.setEmpty();
        this.mInstantaneousBounds.setEmpty();
    }

    public void releaseDecor(SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControl = this.mBackgroundLeash;
        if (surfaceControl != null) {
            transaction.remove(surfaceControl);
            this.mBackgroundLeash = null;
        }
        SurfaceControl surfaceControl2 = this.mGapBackgroundLeash;
        if (surfaceControl2 != null) {
            transaction.remove(surfaceControl2);
            this.mGapBackgroundLeash = null;
        }
        if (this.mIcon != null) {
            this.mVeilIconView.setVisibility(8);
            this.mVeilIconView.setImageDrawable(null);
            transaction.hide(this.mIconLeash);
            this.mIcon = null;
        }
    }

    public void screenshotIfNeeded(SurfaceControl.Transaction transaction) {
        if (this.mShown || !this.mIsCurrentlyChanging || this.mOldMainBounds.equals(this.mInstantaneousBounds)) {
            return;
        }
        ValueAnimator valueAnimator = this.mScreenshotAnimator;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            SurfaceControl surfaceControl = this.mScreenshot;
            if (surfaceControl != null) {
                transaction.remove(surfaceControl);
            }
        } else {
            this.mScreenshotAnimator.cancel();
        }
        this.mTempRect.set(this.mOldMainBounds);
        this.mTempRect.offsetTo(0, 0);
        this.mScreenshot = ScreenshotUtils.takeScreenshot(transaction, this.mHostLeash, this.mTempRect, SplitLayout.RESTING_DIM_LAYER);
    }

    public void setScreenshotIfNeeded(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
        if (surfaceControl == null || !surfaceControl.isValid() || this.mShown || !this.mIsCurrentlyChanging || this.mOldMainBounds.equals(this.mInstantaneousBounds)) {
            return;
        }
        ValueAnimator valueAnimator = this.mScreenshotAnimator;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            SurfaceControl surfaceControl2 = this.mScreenshot;
            if (surfaceControl2 != null) {
                transaction.remove(surfaceControl2);
            }
        } else {
            this.mScreenshotAnimator.cancel();
        }
        this.mScreenshot = surfaceControl;
        transaction.reparent(surfaceControl, this.mHostLeash);
        transaction.setLayer(surfaceControl, SplitLayout.RESTING_DIM_LAYER);
    }
}
