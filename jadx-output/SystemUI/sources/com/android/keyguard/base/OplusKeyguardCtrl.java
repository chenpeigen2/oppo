package com.android.keyguard.base;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;
import com.oplus.systemui.utils.Util;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ReflectionUtils;
import java.net.URISyntaxException;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class OplusKeyguardCtrl implements IKeyguardCtrl {
    private static final float ANIMATION_HALF_INTERPOLATION = 0.5f;
    private static final int FACE_UNLOCK_AUTH_RESULT_FAILED = 100;
    private static final int FADE_OUT_ANIM_DURATION = 200;
    private static final int SHOW_SECURITY_REASON_BY_FACEUNLOCK_EVENT = 3;
    private static final int SHOW_SECURITY_REASON_BY_FINGERPRINT_EVENT = 2;
    private static final int SHOW_SECURITY_REASON_BY_TOUCH_EVENT = 1;
    private static final int SHOW_SECURITY_REASON_FOR_FBE = 4;
    private static final int SHOW_SECURITY_REASON_IGNORE = 0;
    private static final String TAG = "OplusKeyguardCtrl";
    private static final float VIEW_OPAQUE = 1.0f;
    private static final int ZOOM_IN_ANIM_DURATION = 1000;
    private Drawable mBackground;
    private int mBackgroundId;
    private int mContentViewId;
    protected final Context mContext;
    private long mEndTime;
    private volatile Object mEnginePlugin;
    private AnimatorSet mFadeOutAnimatorSet;
    private HostCallback mHostCallback;
    private KeyguardUtils mKeyguardUtils;
    private FrameLayout.LayoutParams mLockViewLayoutParam;
    private PictorialMediator mPictorialMediator;
    private long mStartTime;
    private View mView;
    private AnimatorSet mZoomInAnimSet;
    private Interpolator mFadeInterpolator = new DecelerateInterpolator();
    private Interpolator mZoomInterpolator = new Interpolator(this) { // from class: com.android.keyguard.base.OplusKeyguardCtrl.1
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return (float) ((f < 0.5f ? Math.cos((f + 1.0f) * 3.141592653589793d) : Math.cos(f * 3.141592653589793d)) + 1.0d);
        }
    };
    private KeyguardUpdateMonitor mUpdateMonitor = (KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class);
    private KeyguardStateControllerImpl mKeyguardStateControllerImpl = (KeyguardStateControllerImpl) Dependency.sDependency.getDependencyInner(KeyguardStateController.class);

    public OplusKeyguardCtrl(Context context) {
        this.mContext = context;
        this.mKeyguardUtils = KeyguardUtils.Companion.getKeyguardUtils(context);
    }

    private static boolean componentNameEqual(String str, ComponentName componentName) {
        if (str != null && componentName != null) {
            try {
                ComponentName component = Intent.parseUri(str, 0).getComponent();
                if (component.getClassName().equals(componentName.getClassName())) {
                    if (component.getPackageName().equals(componentName.getPackageName())) {
                        return true;
                    }
                }
            } catch (URISyntaxException e) {
                KgdLogUtil.e(TAG, "URISyntaxException " + e.getMessage());
            }
        }
        return false;
    }

    private void fadeOutAnim() {
        if (this.mView == null) {
            KgdLogUtil.w(TAG, "fadeOutAnim disable as mView == null");
            return;
        }
        if (this.mFadeOutAnimatorSet == null) {
            this.mFadeOutAnimatorSet = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mView, MultiAnimViewDelegate.PROPERTY_SCALE_X, 1.0f, 1.03f);
            objectAnimatorOfFloat.setInterpolator(this.mFadeInterpolator);
            objectAnimatorOfFloat.setDuration(200L);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.mView, MultiAnimViewDelegate.PROPERTY_SCALE_Y, 1.0f, 1.03f);
            objectAnimatorOfFloat2.setInterpolator(this.mFadeInterpolator);
            objectAnimatorOfFloat2.setDuration(200L);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.mView, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat3.setInterpolator(this.mFadeInterpolator);
            objectAnimatorOfFloat3.setDuration(200L);
            this.mFadeOutAnimatorSet.addListener(new Animator.AnimatorListener() { // from class: com.android.keyguard.base.OplusKeyguardCtrl.2
                boolean mIsCanceled = false;

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    if (LogUtil.getNormalDebug()) {
                        KgdLogUtil.d(OplusKeyguardCtrl.TAG, "onAnimationCancel");
                    }
                    this.mIsCanceled = true;
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (LogUtil.getNormalDebug()) {
                        KgdLogUtil.d(OplusKeyguardCtrl.TAG, "onAnimationEnd");
                    }
                    OplusKeyguardCtrl.this.mView.setAlpha(1.0f);
                    OplusKeyguardCtrl.this.mView.setScaleX(1.0f);
                    OplusKeyguardCtrl.this.mView.setScaleY(1.0f);
                    if (this.mIsCanceled) {
                        return;
                    }
                    OplusKeyguardCtrl.this.onVisibilityChanged(8);
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    this.mIsCanceled = false;
                }
            });
            this.mFadeOutAnimatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        }
        if (this.mFadeOutAnimatorSet.isStarted()) {
            return;
        }
        this.mFadeOutAnimatorSet.start();
    }

    public static int getActionFromCpName(Context context, ComponentName componentName) {
        if (componentName == null) {
            return 0;
        }
        if (componentNameEqual(KeyguardUtils.DAIL_INTENT, componentName)) {
            return 1;
        }
        if (componentNameEqual(KeyguardUtils.MESSAGE_INTENT, componentName)) {
            return 3;
        }
        return componentNameEqual(Util.getInstalledCameraPkgIntentUri(context), componentName) ? 4 : 100;
    }

    private boolean hasSecurityKeyguard() {
        return this.mKeyguardStateControllerImpl.mSecure;
    }

    private void resetState() {
        KgdLogUtil.i(TAG, "reset default operation");
        if (this.mView != null) {
            onVisibilityChanged(0);
        }
    }

    private void zoomInAnim(int i) {
        if (this.mView == null) {
            KgdLogUtil.w(TAG, "zoomInAnim disable as mView == null");
            return;
        }
        if (this.mZoomInAnimSet == null) {
            this.mZoomInAnimSet = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mView, MultiAnimViewDelegate.PROPERTY_SCALE_X, 1.0f, 1.03f);
            objectAnimatorOfFloat.setInterpolator(this.mZoomInterpolator);
            long j = i;
            objectAnimatorOfFloat.setDuration(j);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.mView, MultiAnimViewDelegate.PROPERTY_SCALE_Y, 1.0f, 1.03f);
            objectAnimatorOfFloat2.setInterpolator(this.mZoomInterpolator);
            objectAnimatorOfFloat2.setDuration(j);
            this.mZoomInAnimSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        }
        if (this.mZoomInAnimSet.isStarted()) {
            return;
        }
        this.mZoomInAnimSet.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006b  */
    @Override // com.android.keyguard.base.IKeyguardCtrl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int beInflated(android.content.Context r10, android.view.ViewGroup r11, int r12, android.os.Bundle r13) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.mEnginePlugin
            r1 = 0
            if (r0 == 0) goto L6b
            java.lang.Class<java.lang.Integer> r0 = java.lang.Integer.class
            r2 = 3
            r3 = 2
            r4 = 1
            java.lang.String r5 = "beInflated"
            if (r13 == 0) goto L42
            long r6 = java.lang.System.currentTimeMillis()
            r9.mStartTime = r6
            java.lang.Object r6 = r9.mEnginePlugin
            r7 = 4
            java.lang.Class[] r7 = new java.lang.Class[r7]
            java.lang.Class<android.content.Context> r8 = android.content.Context.class
            r7[r1] = r8
            java.lang.Class<android.view.ViewGroup> r8 = android.view.ViewGroup.class
            r7[r4] = r8
            java.lang.Class r4 = java.lang.Integer.TYPE
            r7[r3] = r4
            java.lang.Class<android.os.Bundle> r3 = android.os.Bundle.class
            r7[r2] = r3
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.Object[] r10 = new java.lang.Object[]{r10, r11, r12, r13}
            java.lang.Object r10 = com.oplusos.systemui.common.util.ReflectionUtils.methodInvoke(r6, r5, r7, r10)
            boolean r12 = r0.isInstance(r10)
            if (r12 == 0) goto L6b
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r10 = r10.intValue()
            goto L6c
        L42:
            java.lang.Object r13 = r9.mEnginePlugin
            java.lang.Class[] r2 = new java.lang.Class[r2]
            java.lang.Class<android.content.Context> r6 = android.content.Context.class
            r2[r1] = r6
            java.lang.Class<android.view.ViewGroup> r6 = android.view.ViewGroup.class
            r2[r4] = r6
            java.lang.Class r4 = java.lang.Integer.TYPE
            r2[r3] = r4
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.Object[] r10 = new java.lang.Object[]{r10, r11, r12}
            java.lang.Object r10 = com.oplusos.systemui.common.util.ReflectionUtils.methodInvoke(r13, r5, r2, r10)
            boolean r12 = r0.isInstance(r10)
            if (r12 == 0) goto L6b
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r10 = r10.intValue()
            goto L6c
        L6b:
            r10 = r1
        L6c:
            android.content.Context r12 = r9.getContext()
            android.view.LayoutInflater r12 = android.view.LayoutInflater.from(r12)
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r0 = "beInflated mContentViewId  = "
            r13.<init>(r0)
            int r0 = r9.mContentViewId
            java.lang.String r2 = "OplusKeyguardCtrl"
            com.android.keyguard.base.OplusKeyguardCtrl$$ExternalSyntheticOutline0.m(r0, r2, r13)
            int r13 = r9.mContentViewId
            if (r13 == 0) goto L8c
            android.view.View r12 = r12.inflate(r13, r11, r1)
            r9.mView = r12
        L8c:
            r9.initLayoutParam()
            android.view.View r12 = r9.mView
            if (r12 == 0) goto L9b
            android.widget.FrameLayout$LayoutParams r13 = r9.mLockViewLayoutParam
            r11.addView(r12, r13)
            r9.onFinishInflate()
        L9b:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.keyguard.base.OplusKeyguardCtrl.beInflated(android.content.Context, android.view.ViewGroup, int, android.os.Bundle):int");
    }

    public boolean checkNeedsChangeWallpaper(boolean z) {
        return false;
    }

    @Override // com.android.keyguard.base.IKeyguardCtrl
    public void checkNeedsInput() {
    }

    @Override // com.android.keyguard.base.IKeyguardCtrl
    public void cleanUp() {
        if (this.mEnginePlugin != null) {
            ReflectionUtils.methodInvoke(this.mEnginePlugin, "cleanUp");
        }
    }

    public void deliverIntent(Intent intent) {
        HostCallback hostCallback = this.mHostCallback;
        if (hostCallback != null) {
            hostCallback.deliverIntent(intent, null);
        }
    }

    @Override // com.android.keyguard.base.IKeyguardCtrl
    public void dismiss() {
    }

    public void doDismissNormalAnim() {
        fadeOutAnim();
    }

    public void doErrorAnim(int i) {
        zoomInAnim(i);
    }

    @Override // com.android.keyguard.base.IKeyguardCtrl
    public void endMoving(float f, int i) {
    }

    public View findViewById(int i) {
        View view = this.mView;
        if (view != null) {
            return view.findViewById(i);
        }
        return null;
    }

    public Context getContext() {
        return this.mContext;
    }

    public Object getEnginePlugin() {
        return this.mEnginePlugin;
    }

    @Override // com.android.keyguard.base.IKeyguardCtrl
    public View getExactLockView() {
        return this.mView;
    }

    @Override // com.android.keyguard.base.IKeyguardCtrl
    public Drawable getExtraWallpaper() {
        if (this.mBackgroundId != 0 && getResources() != null) {
            return getResources().getDrawable(this.mBackgroundId);
        }
        Drawable drawable = this.mBackground;
        if (drawable != null) {
            return drawable;
        }
        return null;
    }

    public Object getFeverExeData() {
        Object obj = this.mEnginePlugin;
        if (obj == null) {
            return null;
        }
        try {
            Object objMethodInvoke = ReflectionUtils.methodInvoke(obj, "getFeverExeData");
            return objMethodInvoke != null ? objMethodInvoke : "N/A";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    @Override // com.android.keyguard.base.IKeyguardCtrl
    public KeyguardUpdateMonitorCallback getKeyguardUpdateMonitorCallback() {
        return new KeyguardUpdateMonitorCallback();
    }

    public Resources getResources() {
        Context context = this.mContext;
        if (context != null) {
            return context.getResources();
        }
        return null;
    }

    @Override // com.android.keyguard.base.IKeyguardCtrl
    public void handleMoving(float f, int i) {
    }

    @Override // com.android.keyguard.base.IKeyguardCtrl
    public void hide() {
        if (this.mEnginePlugin != null) {
            ReflectionUtils.methodInvoke(this.mEnginePlugin, "hide");
        }
    }

    @Override // com.android.keyguard.base.IKeyguardCtrl
    public boolean inNotificationArea(MotionEvent motionEvent) {
        return false;
    }

    public void initLayoutParam() {
        KeyguardUtils.Companion companion = KeyguardUtils.Companion;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(companion.getRealScreenWidth(), companion.getRealScreenHeight());
        this.mLockViewLayoutParam = layoutParams;
        layoutParams.gravity = 80;
    }

    public boolean isVisible() {
        View view = this.mView;
        if (view != null) {
            return view.getVisibility() == 0 && this.mView.isShown();
        }
        KgdLogUtil.w(TAG, "isVisible return false as mView == null");
        return false;
    }

    @Override // com.android.keyguard.base.IKeyguardCtrl
    public int keygaurdType() {
        return 2;
    }

    public void keyguardDone(int i) {
        OplusLockIconView$$ExternalSyntheticOutline0.m(i, "keyguardDone actionAfterKeyguardDonec = ", TAG);
        HostCallback hostCallback = this.mHostCallback;
        if (hostCallback != null) {
            hostCallback.keyguardDone(true, i);
        }
    }

    @Override // com.android.keyguard.base.IKeyguardCtrl
    public void leatherOpen() {
        if (isVisible()) {
            onRemoveWhenDouble();
        }
    }

    @Override // com.android.keyguard.base.IKeyguardCtrl
    public void onFingerprintEvent(int i, int i2) {
        if (i > 0) {
            OplusKeyguardCtrl$$ExternalSyntheticOutline0.m("onFingerprintEvent Fingerprint unLock failed, failedCount = ", i, i2, ", failedReason = ", TAG);
            if (isVisible()) {
                onRemoveWhenDouble(i2 == 100 ? 3 : 2);
            }
        }
    }

    public void onFinishInflate() {
        if (this.mEnginePlugin != null) {
            ReflectionUtils.methodInvoke(this.mEnginePlugin, "onFinishInflate");
        }
    }

    @Override // com.android.keyguard.base.IKeyguardCtrl
    public void onFinishedWakingUp() {
    }

    @Override // com.android.keyguard.base.IKeyguardCtrl
    public void onFirstPointerUp() {
    }

    public void onLockstyleLoadComplete() {
        this.mEndTime = System.currentTimeMillis();
    }

    @Override // com.android.keyguard.base.IKeyguardCtrl
    public void onRemoveWhenDouble(int i) {
        OplusLockIconView$$ExternalSyntheticOutline0.m(i, "onRemoveWhenDouble reason = ", TAG);
        if (hasSecurityKeyguard()) {
            doDismissNormalAnim();
        } else {
            KgdLogUtil.w(TAG, "onRemoveWhenDouble something wrong must happened,so SecurityKeyguard is null ");
        }
    }

    public void onReportMemoryData(Map<String, String> map) {
        PictorialMediator pictorialMediator = this.mPictorialMediator;
        long j = this.mEndTime - this.mStartTime;
        pictorialMediator.getClass();
        Bundle bundle = new Bundle();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            bundle.putString(entry.getKey(), entry.getValue());
        }
        bundle.putLong("dynamic_load_duration", j);
        bundle.putString("dynamic_imageid", pictorialMediator.mPictorialFactory.getPictorialLoader().getCurrentLockScreenWallpaperInfo().getImageId());
        this.mPictorialMediator.reportStatisticData(bundle);
    }

    @Override // com.android.keyguard.base.IKeyguardCtrl
    public void onScreenTurnedOff() {
        AnimatorSet animatorSet = this.mFadeOutAnimatorSet;
        if (animatorSet != null) {
            animatorSet.end();
        }
        if (this.mEnginePlugin != null) {
            ReflectionUtils.methodInvoke(this.mEnginePlugin, "onScreenTurnedOff");
        }
    }

    @Override // com.android.keyguard.base.IKeyguardCtrl
    public void onScreenTurnedOn() {
        AnimatorSet animatorSet = this.mFadeOutAnimatorSet;
        if (animatorSet != null && animatorSet.isRunning()) {
            KgdLogUtil.w(TAG, "onScreenTurnedOn  mFadeOutAnimatorSet isRunning, cancel!");
            this.mFadeOutAnimatorSet.cancel();
        }
        resetState();
        if (this.mEnginePlugin != null) {
            ReflectionUtils.methodInvoke(this.mEnginePlugin, "onScreenTurnedOn");
        }
    }

    @Override // com.android.keyguard.base.IKeyguardCtrl
    public void onStartedGoingToSleep() {
    }

    @Override // com.android.keyguard.base.IKeyguardCtrl
    public void onSystemRebooted() {
    }

    public void onVisibilityChanged(int i) {
        if (this.mEnginePlugin != null) {
            ReflectionUtils.methodInvoke(this.mEnginePlugin, "onVisibilityChanged", new Class[]{Integer.TYPE}, Integer.valueOf(i));
        }
        this.mView.setVisibility(i);
    }

    @Override // com.android.keyguard.base.IKeyguardCtrl
    public void readyMoving(int i) {
    }

    @Override // com.android.keyguard.base.IKeyguardCtrl
    public void reset() {
        KgdLogUtil.i(TAG, "reset");
        AnimatorSet animatorSet = this.mFadeOutAnimatorSet;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        resetState();
    }

    public void setBackground(int i) {
        this.mBackgroundId = i;
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d(TAG, "setBackgroundId:" + this.mBackgroundId);
        }
    }

    public void setContentView(int i) {
        this.mContentViewId = i;
    }

    public void setEnginePlugin(Object obj) {
        this.mEnginePlugin = obj;
    }

    @Override // com.android.keyguard.base.IKeyguardCtrl
    public void setHostCallback(HostCallback hostCallback) {
        this.mHostCallback = hostCallback;
    }

    @Override // com.android.keyguard.base.IKeyguardCtrl
    public void setKeyguardVisibility(int i) {
    }

    @Override // com.android.keyguard.base.IKeyguardCtrl
    public void setOccluded(boolean z) {
    }

    public void setPictorialMediator(PictorialMediator pictorialMediator) {
        this.mPictorialMediator = pictorialMediator;
    }

    @Override // com.android.keyguard.base.IKeyguardCtrl
    public void show() {
        if (this.mEnginePlugin != null) {
            ReflectionUtils.methodInvoke(this.mEnginePlugin, "show");
        }
        AnimatorSet animatorSet = this.mFadeOutAnimatorSet;
        if (animatorSet == null || !animatorSet.isRunning()) {
            return;
        }
        this.mFadeOutAnimatorSet.cancel();
    }

    @Override // com.android.keyguard.base.IKeyguardCtrl
    public void verifyUnlock() {
    }

    public void setContentView(View view) {
        this.mView = view;
    }

    @Override // com.android.keyguard.base.IKeyguardCtrl
    public void onRemoveWhenDouble() {
        onRemoveWhenDouble(0);
    }

    public void setBackground(Drawable drawable) {
        this.mBackground = drawable;
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d(TAG, "setBackground:" + drawable);
        }
    }
}
