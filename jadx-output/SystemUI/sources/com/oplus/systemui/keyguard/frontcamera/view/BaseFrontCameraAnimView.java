package com.oplus.systemui.keyguard.frontcamera.view;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.Display;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.WindowManager;
import android.widget.LinearLayout;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.base.OplusKeyguardCtrl$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.oplus.systemui.keyguard.frontcamera.FrontCameraAnimController;
import com.oplus.systemui.keyguard.frontcamera.animator.AsyncValueAnimator;
import com.oplus.systemui.keyguard.frontcamera.animator.AsyncValueAnimatorManager;
import com.oplus.systemui.keyguard.helper.ScreenResolutionHelper;
import com.oplus.systemui.navigationbar.observer.SystemFoldModeObserver;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.feature.StatusBarFeatureOption;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class BaseFrontCameraAnimView extends SurfaceView implements SurfaceHolder.Callback {
    public static final /* synthetic */ int $r8$clinit = 0;
    public AsyncValueAnimatorManager mAnimatorManager;
    public int mBottom;
    public KeyguardUpdateMonitorCallback mCallback;
    public volatile int mCurScreenRotation;
    public final AnonymousClass1 mDisplayListener;
    public volatile boolean mDisplayListenerRegistered;
    public final DisplayManager mDisplayManager;
    public float mExpandSize;
    public int mFoldMode;
    public boolean mFollowScreenRotation;
    public final SurfaceHolder mHolder;
    public volatile boolean mIsFadingOut;
    public volatile int mLastScreenRotation;
    public int mLeft;
    public boolean mRequestRemove;
    public int mRight;
    public final AtomicBoolean mRunning;
    public volatile boolean mStayOnWhenDrawEnd;
    public int mTop;
    public final BaseFrontCameraAnimView$$ExternalSyntheticLambda0 mUpdateRunnable;
    public int mVerticalX;
    public int mVerticalY;
    public WindowManager.LayoutParams mWindowLayoutParams;
    public final WindowManager mWindowManager;
    public final Handler mWorkHandler;
    public LinearLayout mWrapLayout;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.frontcamera.view.BaseFrontCameraAnimView$1, reason: invalid class name */
    public final class AnonymousClass1 implements DisplayManager.DisplayListener {
        public /* synthetic */ BaseFrontCameraAnimView this$0;

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayChanged(int i) {
            KeyguardUpdateMonitor keyguardUpdateMonitor;
            LinearLayout linearLayout;
            BaseFrontCameraAnimView baseFrontCameraAnimView = this.this$0;
            int i2 = BaseFrontCameraAnimView.$r8$clinit;
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isLightOs() || (keyguardUpdateMonitor = (KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)) == null || keyguardUpdateMonitor.mKeyguardShowing) {
                return;
            }
            WindowManager windowManager = baseFrontCameraAnimView.mWindowManager;
            Display defaultDisplay = windowManager != null ? windowManager.getDefaultDisplay() : null;
            if (defaultDisplay == null || defaultDisplay.getDisplayId() != i || (linearLayout = baseFrontCameraAnimView.mWrapLayout) == null || linearLayout.getParent() == null) {
                return;
            }
            baseFrontCameraAnimView.checkRotationChangedIfNeed("onDisplayChanged");
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayRemoved(int i) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.frontcamera.view.BaseFrontCameraAnimView$2, reason: invalid class name */
    public final class AnonymousClass2 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ BaseFrontCameraAnimView this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onResolutionChanged() {
            BaseFrontCameraAnimView baseFrontCameraAnimView = this.this$0;
            baseFrontCameraAnimView.mAnimatorManager.mCurrentTime = Long.MAX_VALUE;
            Handler handler = baseFrontCameraAnimView.mWorkHandler;
            BaseFrontCameraAnimView$$ExternalSyntheticLambda0 baseFrontCameraAnimView$$ExternalSyntheticLambda0 = new BaseFrontCameraAnimView$$ExternalSyntheticLambda0(6);
            baseFrontCameraAnimView$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            handler.post(baseFrontCameraAnimView$$ExternalSyntheticLambda0);
            KgdLogUtil.i("BaseFrontCameraAnimView", "onResolutionChanged, stop animation");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.frontcamera.view.BaseFrontCameraAnimView$3, reason: invalid class name */
    public final class AnonymousClass3 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ BaseFrontCameraAnimView this$0;

        public /* synthetic */ AnonymousClass3(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).registerCallback(this.this$0.mCallback);
                    break;
                default:
                    ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).removeCallback(this.this$0.mCallback);
                    break;
            }
        }
    }

    public static void $r8$lambda$cIXGClOrbKoZJ45EPkbLHxnCNpI(BaseFrontCameraAnimView baseFrontCameraAnimView) {
        KeyguardUpdateMonitor keyguardUpdateMonitor;
        boolean z = false;
        try {
            baseFrontCameraAnimView.syncRotationAroundAddView(false);
            baseFrontCameraAnimView.unregisterDisplayRotationListener();
            LinearLayout linearLayout = baseFrontCameraAnimView.mWrapLayout;
            if (linearLayout != null && linearLayout.getParent() != null) {
                baseFrontCameraAnimView.mWindowManager.removeViewImmediate(baseFrontCameraAnimView.mWrapLayout);
                baseFrontCameraAnimView.mWrapLayout = null;
            }
            LinearLayout linearLayout2 = new LinearLayout(((SurfaceView) baseFrontCameraAnimView).mContext);
            baseFrontCameraAnimView.mWrapLayout = linearLayout2;
            linearLayout2.setOrientation(0);
            baseFrontCameraAnimView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
            baseFrontCameraAnimView.mWrapLayout.addView(baseFrontCameraAnimView);
            baseFrontCameraAnimView.mWindowManager.addView(baseFrontCameraAnimView.mWrapLayout, baseFrontCameraAnimView.mWindowLayoutParams);
            baseFrontCameraAnimView.syncRotationAroundAddView(true);
            if (!baseFrontCameraAnimView.mDisplayListenerRegistered && baseFrontCameraAnimView.mDisplayManager != null && baseFrontCameraAnimView.mFollowScreenRotation) {
                FeatureOption.INSTANCE.getClass();
                if (FeatureOption.isLightOs() && (keyguardUpdateMonitor = (KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)) != null && !keyguardUpdateMonitor.mKeyguardShowing) {
                    z = true;
                }
                if (z) {
                    baseFrontCameraAnimView.mDisplayManager.registerDisplayListener(baseFrontCameraAnimView.mDisplayListener, baseFrontCameraAnimView.mWorkHandler);
                    baseFrontCameraAnimView.mDisplayListenerRegistered = true;
                    if (LogUtil.getNormalDebug()) {
                        KgdLogUtil.d("BaseFrontCameraAnimView", "registerDisplayRotationListener");
                    }
                }
            }
        } catch (Exception unused) {
            KgdLogUtil.e("BaseFrontCameraAnimView", "add window fails");
        }
    }

    public BaseFrontCameraAnimView(int i, Context context, AttributeSet attributeSet, boolean z) {
        super(context, attributeSet, i, 0);
        this.mRunning = new AtomicBoolean(false);
        this.mVerticalX = Integer.MIN_VALUE;
        this.mVerticalY = Integer.MIN_VALUE;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDisplayListener = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCallback = anonymousClass2;
        if (z) {
            this.mWindowManager = (WindowManager) ((SurfaceView) this).mContext.getSystemService("window");
            this.mDisplayManager = (DisplayManager) ((SurfaceView) this).mContext.getSystemService("display");
            new Handler(Looper.getMainLooper());
            this.mWorkHandler = FrontCameraAnimController.getInstance(((SurfaceView) this).mContext).getWorkHandler();
            AsyncValueAnimatorManager asyncValueAnimatorManager = new AsyncValueAnimatorManager();
            asyncValueAnimatorManager.mAnimatorList = new ArrayList();
            this.mAnimatorManager = asyncValueAnimatorManager;
            SurfaceHolder holder = getHolder();
            this.mHolder = holder;
            holder.addCallback(this);
            this.mHolder.setFormat(-2);
            setZOrderOnTop(true);
            BaseFrontCameraAnimView$$ExternalSyntheticLambda0 baseFrontCameraAnimView$$ExternalSyntheticLambda0 = new BaseFrontCameraAnimView$$ExternalSyntheticLambda0(1);
            baseFrontCameraAnimView$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.mUpdateRunnable = baseFrontCameraAnimView$$ExternalSyntheticLambda0;
        }
    }

    public static void checkAnimatorsNoNull(AsyncValueAnimator... asyncValueAnimatorArr) {
        for (AsyncValueAnimator asyncValueAnimator : asyncValueAnimatorArr) {
            if (asyncValueAnimator == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("sub animator must be not null");
                return;
            }
        }
    }

    public static boolean isBitmapAvailable(Bitmap bitmap) {
        return (bitmap == null || bitmap.isRecycled()) ? false : true;
    }

    public final Number animateValue(AsyncValueAnimator asyncValueAnimator) {
        checkAnimatorsNoNull(asyncValueAnimator);
        if (!this.mAnimatorManager.mAnimatorList.contains(asyncValueAnimator)) {
            return asyncValueAnimator.getDefaultValue();
        }
        AsyncValueAnimatorManager asyncValueAnimatorManager = this.mAnimatorManager;
        float f = 0.0f;
        if (asyncValueAnimatorManager.mAnimatorList.contains(asyncValueAnimator)) {
            long startDelay = asyncValueAnimator.getStartDelay();
            long duration = asyncValueAnimator.getDuration();
            if (duration > 0) {
                long j = asyncValueAnimatorManager.mCurrentTime - asyncValueAnimatorManager.mStartTime;
                if (j >= startDelay) {
                    long j2 = j - startDelay;
                    f = j2 <= duration ? j2 / duration : 1.0f;
                }
            }
        }
        Number[] numberArr = asyncValueAnimator.mValues;
        if (numberArr != null && numberArr.length != 0 && asyncValueAnimator.mEvaluator != null) {
            float interpolation = asyncValueAnimator.mInterpolator.getInterpolation(f);
            Number[] numberArr2 = asyncValueAnimator.mValues;
            if (numberArr2 != null && numberArr2.length > 1) {
                return (Number) asyncValueAnimator.mEvaluator.evaluate(interpolation, numberArr2[0], numberArr2[1]);
            }
        }
        return 0;
    }

    public final void applyRotationLayoutUpdate() {
        this.mLastScreenRotation = this.mCurScreenRotation;
        updateLayoutParams();
        BaseFrontCameraAnimView$$ExternalSyntheticLambda0 baseFrontCameraAnimView$$ExternalSyntheticLambda0 = new BaseFrontCameraAnimView$$ExternalSyntheticLambda0(5);
        baseFrontCameraAnimView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        if (Thread.currentThread() != this.mWorkHandler.getLooper().getThread()) {
            this.mWorkHandler.post(baseFrontCameraAnimView$$ExternalSyntheticLambda0);
        } else {
            baseFrontCameraAnimView$$ExternalSyntheticLambda0.run();
        }
    }

    public void cancelAnimation() {
        stopAnimation(false);
    }

    public final void checkRotationChangedIfNeed(String str) {
        WindowManager windowManager;
        if (!this.mFollowScreenRotation || this.mWindowLayoutParams == null || (windowManager = this.mWindowManager) == null) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("BaseFrontCameraAnimView", "checkRotationChangedIfNeed skip: follow/lp/wm invalid, reason=".concat(str));
                return;
            }
            return;
        }
        int rotation = windowManager.getDefaultDisplay().getRotation();
        synchronized (this) {
            try {
                if (rotation == this.mLastScreenRotation) {
                    if (LogUtil.getNormalDebug()) {
                        KgdLogUtil.d("BaseFrontCameraAnimView", "checkRotationChangedIfNeed skip: rotation unchanged, reason=" + str + ", displayRot=" + rotation + ", lastRot=" + this.mLastScreenRotation + ", lp=(" + this.mWindowLayoutParams.x + "," + this.mWindowLayoutParams.y + ")");
                    }
                    return;
                }
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("BaseFrontCameraAnimView", "checkRotationChangedIfNeed, reason=" + str + ", attached=" + isAttachedToWindow() + ", " + this.mCurScreenRotation + "/" + this.mLastScreenRotation + " -> " + rotation + ", running=" + this.mRunning.get() + ", lpBefore=(" + this.mWindowLayoutParams.x + "," + this.mWindowLayoutParams.y + ")");
                }
                this.mCurScreenRotation = rotation;
                this.mLastScreenRotation = rotation;
                updateLayoutParams();
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("BaseFrontCameraAnimView", "checkRotationChangedIfNeed applied, reason=" + str + ", lpAfter=(" + this.mWindowLayoutParams.x + "," + this.mWindowLayoutParams.y + "), lastRot=" + this.mLastScreenRotation);
                }
                BaseFrontCameraAnimView$$ExternalSyntheticLambda0 baseFrontCameraAnimView$$ExternalSyntheticLambda0 = new BaseFrontCameraAnimView$$ExternalSyntheticLambda0(0);
                baseFrontCameraAnimView$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                if (Thread.currentThread() != this.mWorkHandler.getLooper().getThread()) {
                    this.mWorkHandler.post(baseFrontCameraAnimView$$ExternalSyntheticLambda0);
                } else {
                    baseFrontCameraAnimView$$ExternalSyntheticLambda0.run();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void drawFrame() {
        Canvas canvasLockCanvas = this.mHolder.lockCanvas();
        if (canvasLockCanvas != null) {
            try {
                if (this.mFollowScreenRotation) {
                    updateScreenRotation(canvasLockCanvas);
                }
                onDrawFrame(canvasLockCanvas);
            } catch (Throwable th) {
                this.mHolder.unlockCanvasAndPost(canvasLockCanvas);
                throw th;
            }
        }
        if (canvasLockCanvas != null) {
            this.mHolder.unlockCanvasAndPost(canvasLockCanvas);
        }
    }

    public abstract AsyncValueAnimator[] getAnimators();

    public AsyncValueAnimatorManager getAsyncValueAnimatorManager() {
        return this.mAnimatorManager;
    }

    public long getCurrentPlayTime() {
        return this.mAnimatorManager.getCurrentPlayTime();
    }

    public abstract WindowManager.LayoutParams getWindowLayoutParams();

    public final void initPositionParamsIfNeed() {
        if (this.mLeft != 0 || this.mTop != 0 || this.mRight != 0 || this.mBottom != 0) {
            OplusKeyguardCtrl$$ExternalSyntheticOutline0.m(this.mFoldMode, "BaseFrontCameraAnimView", new StringBuilder("updatePositionParams foldMode="));
            KeyguardFeatureOption keyguardFeatureOption = KeyguardFeatureOption.INSTANCE;
            keyguardFeatureOption.getClass();
            if (KeyguardFeatureOption.isBoldPinholeFrontCamera()) {
                return;
            }
            try {
                String[] strArrSplit = keyguardFeatureOption.getPinholeFrontCameraPosition(this.mFoldMode).split(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
                String[] strArrSplit2 = strArrSplit[0].split(",");
                String[] strArrSplit3 = strArrSplit[1].split(",");
                this.mLeft = Integer.parseInt(strArrSplit2[0]);
                this.mTop = Integer.parseInt(strArrSplit2[1]);
                this.mRight = Integer.parseInt(strArrSplit3[0]);
                this.mBottom = Integer.parseInt(strArrSplit3[1]);
                return;
            } catch (Exception unused) {
                KgdLogUtil.e("BaseFrontCameraAnimView", "get positon fails");
                return;
            }
        }
        try {
            int globalIntValue = AbsSettingsValueProxy.getGlobalIntValue(((SurfaceView) this).mContext, "oplus_system_folding_mode", -1);
            KeyguardFeatureOption keyguardFeatureOption2 = KeyguardFeatureOption.INSTANCE;
            String[] strArrSplit4 = keyguardFeatureOption2.getPinholeFrontCameraPosition(globalIntValue).split(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
            String[] strArrSplit5 = strArrSplit4[0].split(",");
            String[] strArrSplit6 = strArrSplit4[1].split(",");
            this.mLeft = Integer.parseInt(strArrSplit5[0]);
            this.mTop = Integer.parseInt(strArrSplit5[1]);
            this.mRight = Integer.parseInt(strArrSplit6[0]);
            this.mBottom = Integer.parseInt(strArrSplit6[1]);
            if (KeyguardFeatureOption.isBoldPinholeFrontCamera()) {
                StatusBarFeatureOption.INSTANCE.getClass();
                if (StatusBarFeatureOption.isHideScreenHoleBorder) {
                    return;
                }
                this.mExpandSize = Float.parseFloat(keyguardFeatureOption2.getBoldPinholeFrontCameraBorder());
            }
        } catch (Exception unused2) {
            KgdLogUtil.i("BaseFrontCameraAnimView", "get positon fails");
        }
    }

    public abstract void initView(Context context);

    @Override // android.view.SurfaceView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mRequestRemove) {
            KgdLogUtil.i("BaseFrontCameraAnimView", "need to remove");
            Handler handler = this.mWorkHandler;
            BaseFrontCameraAnimView$$ExternalSyntheticLambda0 baseFrontCameraAnimView$$ExternalSyntheticLambda0 = new BaseFrontCameraAnimView$$ExternalSyntheticLambda0(3);
            baseFrontCameraAnimView$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            handler.post(baseFrontCameraAnimView$$ExternalSyntheticLambda0);
        }
        Handler mainHandler = SystemUIThreadUtil.getMainHandler();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(0);
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        mainHandler.post(anonymousClass3);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        checkRotationChangedIfNeed("onConfigurationChanged");
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        unregisterDisplayRotationListener();
        Handler mainHandler = SystemUIThreadUtil.getMainHandler();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(1);
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        mainHandler.post(anonymousClass3);
    }

    public abstract void onDrawFrame(Canvas canvas);

    public void onFrontCameraAnimationStop() {
    }

    public void setAsyncValueAnimatorManager(AsyncValueAnimatorManager asyncValueAnimatorManager) {
        this.mAnimatorManager = asyncValueAnimatorManager;
    }

    public void setFoldMode(int i) {
        this.mFoldMode = i;
    }

    public void setFollowScreenRotation(boolean z) {
        this.mFollowScreenRotation = z;
    }

    public void setStayOnWhenDrawEnd(boolean z) {
        this.mStayOnWhenDrawEnd = z;
    }

    public final void startAnimation() {
        synchronized (this) {
            try {
                KgdLogUtil.i("BaseFrontCameraAnimView", "startAnimation mRunning " + this.mRunning);
                if (!this.mRunning.get()) {
                    this.mRunning.set(true);
                    this.mAnimatorManager.playTogether(getAnimators());
                    this.mWorkHandler.post(this.mUpdateRunnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void stopAnimation(boolean z) {
        synchronized (this) {
            try {
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("BaseFrontCameraAnimView", "stopAnimation, running: " + this.mRunning + ", force: " + z + ", stayOn: " + this.mStayOnWhenDrawEnd + ", fadingOut: " + this.mIsFadingOut);
                }
                if (this.mRunning.get() || z) {
                    if (this.mRunning.get()) {
                        onFrontCameraAnimationStop();
                    }
                    this.mRunning.set(false);
                    this.mWorkHandler.removeCallbacks(this.mUpdateRunnable);
                    if (!this.mStayOnWhenDrawEnd || z || this.mIsFadingOut) {
                        BaseFrontCameraAnimView$$ExternalSyntheticLambda0 baseFrontCameraAnimView$$ExternalSyntheticLambda0 = new BaseFrontCameraAnimView$$ExternalSyntheticLambda0(2);
                        baseFrontCameraAnimView$$ExternalSyntheticLambda0.f$0 = this;
                        VarHandle.storeStoreFence();
                        this.mWorkHandler.post(baseFrontCameraAnimView$$ExternalSyntheticLambda0);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        int foldMode = SystemFoldModeObserver.Companion.getInstance().getFoldMode();
        StringBuilder sb = new StringBuilder("surface created, attached=");
        sb.append(isAttachedToWindow());
        sb.append(",currentFold=");
        sb.append(foldMode);
        sb.append(",mFoldMode=");
        OplusKeyguardCtrl$$ExternalSyntheticOutline0.m(this.mFoldMode, "BaseFrontCameraAnimView", sb);
        if (this.mFoldMode != foldMode) {
            this.mFoldMode = foldMode;
            initView(((SurfaceView) this).mContext);
        }
        startAnimation();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.mHolder.removeCallback(this);
        unregisterDisplayRotationListener();
        this.mWorkHandler.removeCallbacksAndMessages(null);
        stopAnimation(true);
    }

    public final void syncRotationAroundAddView(boolean z) {
        WindowManager windowManager;
        if (!this.mFollowScreenRotation || (windowManager = this.mWindowManager) == null || this.mWindowLayoutParams == null) {
            return;
        }
        int rotation = windowManager.getDefaultDisplay().getRotation();
        synchronized (this) {
            try {
                if (rotation == this.mCurScreenRotation && rotation == this.mLastScreenRotation) {
                    return;
                }
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("BaseFrontCameraAnimView", "syncRotationAroundAddView, attached=" + z + ", " + this.mCurScreenRotation + "/" + this.mLastScreenRotation + " -> " + rotation + ", lpBefore=(" + this.mWindowLayoutParams.x + "," + this.mWindowLayoutParams.y + ")");
                }
                this.mCurScreenRotation = rotation;
                if (z) {
                    applyRotationLayoutUpdate();
                } else {
                    this.mLastScreenRotation = rotation;
                    updateLayoutParams();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void unregisterDisplayRotationListener() {
        DisplayManager displayManager;
        if (!this.mDisplayListenerRegistered || (displayManager = this.mDisplayManager) == null) {
            return;
        }
        displayManager.unregisterDisplayListener(this.mDisplayListener);
        this.mDisplayListenerRegistered = false;
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("BaseFrontCameraAnimView", "unregisterDisplayRotationListener");
        }
    }

    public final void updateLayoutParams() {
        if (this.mVerticalX == Integer.MIN_VALUE && this.mVerticalY == Integer.MIN_VALUE) {
            WindowManager.LayoutParams layoutParams = this.mWindowLayoutParams;
            this.mVerticalX = layoutParams.x;
            this.mVerticalY = layoutParams.y;
        }
        int i = this.mCurScreenRotation;
        if (i == 0) {
            WindowManager.LayoutParams layoutParams2 = this.mWindowLayoutParams;
            layoutParams2.x = this.mVerticalX;
            layoutParams2.y = this.mVerticalY;
            return;
        }
        if (i == 1) {
            WindowManager.LayoutParams layoutParams3 = this.mWindowLayoutParams;
            layoutParams3.x = this.mVerticalY;
            layoutParams3.y = (ScreenResolutionHelper.Companion.getInstance(((SurfaceView) this).mContext).getBaseDisplayWidth() - this.mVerticalX) - this.mWindowLayoutParams.height;
            return;
        }
        if (i == 2) {
            WindowManager.LayoutParams layoutParams4 = this.mWindowLayoutParams;
            ScreenResolutionHelper.Companion companion = ScreenResolutionHelper.Companion;
            int baseDisplayWidth = companion.getInstance(((SurfaceView) this).mContext).getBaseDisplayWidth() - this.mVerticalX;
            WindowManager.LayoutParams layoutParams5 = this.mWindowLayoutParams;
            layoutParams4.x = baseDisplayWidth - layoutParams5.width;
            layoutParams5.y = (companion.getInstance(((SurfaceView) this).mContext).getBaseDisplayHeight() - this.mVerticalY) - this.mWindowLayoutParams.height;
            return;
        }
        if (i != 3) {
            return;
        }
        WindowManager.LayoutParams layoutParams6 = this.mWindowLayoutParams;
        int baseDisplayHeight = ScreenResolutionHelper.Companion.getInstance(((SurfaceView) this).mContext).getBaseDisplayHeight() - this.mVerticalY;
        WindowManager.LayoutParams layoutParams7 = this.mWindowLayoutParams;
        layoutParams6.x = baseDisplayHeight - layoutParams7.width;
        layoutParams7.y = this.mVerticalX;
    }

    public final void updateScreenRotation(Canvas canvas) {
        if (this.mWindowManager == null || this.mWindowLayoutParams == null) {
            return;
        }
        int i = this.mCurScreenRotation;
        if (i == 1) {
            canvas.rotate(270.0f, canvas.getWidth() / 2, canvas.getHeight() / 2);
        } else if (i == 3) {
            canvas.rotate(90.0f, canvas.getWidth() / 2, canvas.getHeight() / 2);
        }
        if (this.mCurScreenRotation != this.mLastScreenRotation) {
            applyRotationLayoutUpdate();
        }
    }

    public final Number animateValue(AsyncValueAnimator... asyncValueAnimatorArr) {
        checkAnimatorsNoNull(asyncValueAnimatorArr);
        if (asyncValueAnimatorArr.length == 1) {
            return animateValue(asyncValueAnimatorArr[0]);
        }
        AsyncValueAnimator asyncValueAnimator = null;
        for (AsyncValueAnimator asyncValueAnimator2 : asyncValueAnimatorArr) {
            if (asyncValueAnimator2 != null && getCurrentPlayTime() >= asyncValueAnimator2.getStartDelay()) {
                if (getCurrentPlayTime() - asyncValueAnimator2.getStartDelay() <= asyncValueAnimator2.getDuration()) {
                    return animateValue(asyncValueAnimator2);
                }
                asyncValueAnimator = asyncValueAnimator2;
            }
        }
        return asyncValueAnimator == null ? asyncValueAnimatorArr[0].getDefaultValue() : animateValue(asyncValueAnimator);
    }

    public BaseFrontCameraAnimView(Context context, boolean z) {
        this(0, context, null, z);
    }

    public BaseFrontCameraAnimView(Context context, AttributeSet attributeSet, int i) {
        this(i, context, attributeSet, true);
    }

    public BaseFrontCameraAnimView(Context context) {
        this(context, true);
    }
}
