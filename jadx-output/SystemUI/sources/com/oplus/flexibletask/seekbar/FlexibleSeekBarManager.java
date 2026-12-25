package com.oplus.flexibletask.seekbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemProperties;
import android.util.Property;
import android.util.Slog;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.android.systemui.R;
import com.android.systemui.locationbutton.ui.session.LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.animation.COUISpringInterpolator;
import com.oplus.animation.DynamicAnimation;
import com.oplus.animation.FloatValueHolder;
import com.oplus.animation.SpringAnimation;
import com.oplus.animation.SpringForce;
import com.oplus.flexibletask.settings.FlexibleSettingsObserver;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.wrapper.view.SurfaceControl;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class FlexibleSeekBarManager {
    private static final float BAR_ALPHA = 0.6f;
    private static final int DISMISS_ANIM_TME = 150;
    private static final int DISMISS_DELAY = 2000;
    private static final int DISMISS_MSG = 10;
    private static final float MINI_ALPHA = 0.4f;
    private static final float RESPONSE = 0.5f;
    private static final String TAG = "FlexibleSeekBarManager";
    private static volatile FlexibleSeekBarManager sSeekBarManager;
    private Context mContext;
    private SeekBarHandler mHandler;
    private SurfaceControl mLeash;
    private Handler mMainHandler;
    private float mShadowRadius;
    private SpringAnimation mSpringAnimation;
    private Rect mTaskBounds;
    private SeekBarView mView;
    private WindowManager mWm;
    private static final boolean DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static final float DEFAULT_PROGRESS = 100.0f;
    private static final float FLEXIBLE_SHADOW_SPOT_ALPHA_ADJUST_ALPHA = SystemProperties.getInt("persist.flexible.shadows.spotAlpha.adjustAlpha", 15) / DEFAULT_PROGRESS;
    private final COUISpringInterpolator mCOUIMoveEaseInterpolator = new COUISpringInterpolator(40.0d, 1.0d, 0.0d, 1.0f, 6666.0f);
    private final SurfaceControl.Transaction mTransaction = new SurfaceControl.Transaction();
    private final ConcurrentHashMap<Integer, Float> mAlphaMap = new ConcurrentHashMap<>();
    private final AnimatorSet mHideAnimSet = new AnimatorSet();
    private float mAlpha = 1.0f;
    private float mScale = 1.0f;
    private int mProgress = 100;
    private int mTaskId = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flexibletask.seekbar.FlexibleSeekBarManager$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    class AnonymousClass2 extends AnimatorListenerAdapter {
        public AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAnimationEnd$0() {
            FlexibleSeekBarManager.this.dismissViewInner();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            Handler handler = FlexibleSeekBarManager.this.mMainHandler;
            FlexibleSeekBarManager$$ExternalSyntheticLambda3 flexibleSeekBarManager$$ExternalSyntheticLambda3 = new FlexibleSeekBarManager$$ExternalSyntheticLambda3(1);
            flexibleSeekBarManager$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
            handler.postAtFrontOfQueue(flexibleSeekBarManager$$ExternalSyntheticLambda3);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    class SeekBarHandler extends Handler {
        public SeekBarHandler() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 10) {
                FlexibleSeekBarManager.this.dismissView(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAllAlpha(String str) {
        clearAllOrTargetAlpha(str, null);
    }

    private void clearAllOrTargetAlpha(String str, ActivityManager.RunningTaskInfo runningTaskInfo) {
        Bundle bundleOplusExtraBundle = FlexibleUtils.oplusExtraBundle(runningTaskInfo);
        int i = (bundleOplusExtraBundle == null || !bundleOplusExtraBundle.getBoolean("only_reset_alpha_for_target", false)) ? -1 : runningTaskInfo.taskId;
        Iterator<Integer> it = this.mAlphaMap.keySet().iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (i == -1 || iIntValue == i) {
                updateTaskAlpha(iIntValue, 1.0f);
                it.remove();
            }
        }
        Slog.d(TAG, "clearAllOrTargetAlpha for " + str + ", targetTaskId=" + i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissView(boolean z) {
        this.mHandler.removeMessages(10);
        if (this.mView == null) {
            return;
        }
        SpringAnimation springAnimation = this.mSpringAnimation;
        if (springAnimation != null && springAnimation.isRunning()) {
            this.mSpringAnimation.skipToEnd();
        }
        if (this.mHideAnimSet.isRunning()) {
            this.mHideAnimSet.cancel();
            return;
        }
        int i = 0;
        if (!z) {
            Handler handler = this.mMainHandler;
            FlexibleSeekBarManager$$ExternalSyntheticLambda3 flexibleSeekBarManager$$ExternalSyntheticLambda3 = new FlexibleSeekBarManager$$ExternalSyntheticLambda3(i);
            flexibleSeekBarManager$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
            handler.postAtFrontOfQueue(flexibleSeekBarManager$$ExternalSyntheticLambda3);
            return;
        }
        this.mView.getViewRootImpl().setTouchableRegion(new Region(0, 0, 0, 0));
        this.mHideAnimSet.setDuration(150L);
        this.mHideAnimSet.setInterpolator(this.mCOUIMoveEaseInterpolator);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mView, (Property<SeekBarView, Float>) View.ALPHA, 1.0f, 0.0f);
        this.mHideAnimSet.addListener(new AnonymousClass2());
        this.mHideAnimSet.play(objectAnimatorOfFloat);
        this.mHideAnimSet.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissViewInner() {
        SeekBarView seekBarView;
        if (this.mWm == null || (seekBarView = this.mView) == null || !seekBarView.isAttachedToWindow()) {
            return;
        }
        this.mView.setVisibility(8);
        this.mWm.removeView(this.mView);
        this.mView = null;
        FlexibleUtils.notifyFlexibleTaskEvent(this.mTaskId, FlexibleUtils.FLEXIBLE_TASK_SHOW_HANDLE_EVENT, null);
        Slog.d(TAG, "remove seekBar view.");
    }

    public static FlexibleSeekBarManager getInstance() {
        if (sSeekBarManager == null) {
            synchronized (FlexibleSeekBarManager.class) {
                try {
                    if (sSeekBarManager == null) {
                        sSeekBarManager = new FlexibleSeekBarManager();
                    }
                } finally {
                }
            }
        }
        return sSeekBarManager;
    }

    private void initSeekBar(float f) {
        COUISeekBar seekBar = this.mView.getSeekBar();
        float fFloatValue = this.mAlphaMap.getOrDefault(Integer.valueOf(this.mTaskId), Float.valueOf(1.0f)).floatValue();
        this.mAlpha = fFloatValue;
        int i = (int) (((fFloatValue - 0.4f) / 0.6f) * DEFAULT_PROGRESS);
        this.mProgress = i;
        seekBar.setScaleX(f);
        seekBar.setScaleY(f);
        seekBar.setProgress(i);
        seekBar.setOnSeekBarChangeListener(new COUISeekBar.OnSeekBarChangeListener() { // from class: com.oplus.flexibletask.seekbar.FlexibleSeekBarManager.1
            @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
            public void onProgressChanged(COUISeekBar cOUISeekBar, int i2, boolean z) {
                FlexibleSeekBarManager.this.initSpringAnimation(i2);
            }

            @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(COUISeekBar cOUISeekBar) {
                Slog.d(FlexibleSeekBarManager.TAG, "onStartTrackingTouch ***");
                FlexibleSeekBarManager.this.mHandler.removeMessages(10);
            }

            @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(COUISeekBar cOUISeekBar) {
                Slog.d(FlexibleSeekBarManager.TAG, "onStopTrackingTouch ***");
                FlexibleSeekBarManager.this.mHandler.sendMessageDelayed(FlexibleSeekBarManager.this.mHandler.obtainMessage(10), 2000L);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initSpringAnimation(int i) {
        SpringAnimation springAnimation = this.mSpringAnimation;
        if (springAnimation != null && springAnimation.isRunning()) {
            this.mSpringAnimation.animateToFinalPosition(i);
            Slog.d(TAG, "animation is running animate to final position=" + i);
            return;
        }
        SpringForce springForce = new SpringForce();
        springForce.setStiffness(FlexibleUtils.getStiffnessFromResponse(0.5f)).setDampingRatio(1.0f);
        float f = i;
        SpringAnimation springAnimation2 = new SpringAnimation(new FloatValueHolder(f));
        this.mSpringAnimation = springAnimation2;
        springAnimation2.setSpring(springForce);
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction(this.mTransaction);
        FlexibleSeekBarManager$$ExternalSyntheticLambda0 flexibleSeekBarManager$$ExternalSyntheticLambda0 = new FlexibleSeekBarManager$$ExternalSyntheticLambda0();
        flexibleSeekBarManager$$ExternalSyntheticLambda0.f$0 = this;
        flexibleSeekBarManager$$ExternalSyntheticLambda0.f$1 = transaction;
        VarHandle.storeStoreFence();
        FlexibleSeekBarManager$$ExternalSyntheticLambda1 flexibleSeekBarManager$$ExternalSyntheticLambda1 = new FlexibleSeekBarManager$$ExternalSyntheticLambda1();
        flexibleSeekBarManager$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSpringAnimation.addUpdateListener(flexibleSeekBarManager$$ExternalSyntheticLambda0);
        this.mSpringAnimation.addEndListener(flexibleSeekBarManager$$ExternalSyntheticLambda1);
        this.mSpringAnimation.setStartValue(this.mProgress);
        this.mSpringAnimation.animateToFinalPosition(f);
        this.mSpringAnimation.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initSpringAnimation$1(SurfaceControl.Transaction transaction, DynamicAnimation dynamicAnimation, float f, float f2) {
        this.mProgress = (int) f;
        this.mAlpha = (((int) (r8 * 0.6f)) / DEFAULT_PROGRESS) + 0.4f;
        android.view.SurfaceControl surfaceControl = this.mLeash;
        if (surfaceControl != null && surfaceControl.isValid()) {
            transaction.setShadowParams(this.mLeash, this.mShadowRadius, 0.0f, 0.0f, this.mAlpha * FLEXIBLE_SHADOW_SPOT_ALPHA_ADJUST_ALPHA);
            this.mTransaction.setAlpha(this.mLeash, this.mAlpha).apply();
        }
        if (DEBUG) {
            Slog.d(TAG, "updateListener current progress=" + f + " ,alpha=" + this.mAlpha);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initSpringAnimation$2(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        updateTaskAlpha(this.mTaskId, this.mAlpha);
        this.mAlphaMap.put(Integer.valueOf(this.mTaskId), Float.valueOf(this.mAlpha));
        Slog.d(TAG, "endListener ***");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$showSeekBarView$0(View view, MotionEvent motionEvent) {
        dismissView(true);
        return false;
    }

    private void prepareTaskInfo(ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.mTaskId = runningTaskInfo.taskId;
        this.mLeash = FlexibleUtils.getFleixbleTaskSurfaceControl(runningTaskInfo);
        this.mScale = Math.min(1.0f, FlexibleUtils.getFlexibleTaskScale(runningTaskInfo));
        this.mTaskBounds = FlexibleUtils.getFlexibleTaskRealBounds(runningTaskInfo);
        this.mShadowRadius = FlexibleUtils.getFlexibleTaskShadowRadius(runningTaskInfo);
    }

    private void updateTaskAlpha(int i, float f) {
        Bundle bundle = new Bundle();
        bundle.putFloat(FlexibleUtils.KEY_FLEXIBLE_TASK_ALPHA, f);
        FlexibleUtils.notifyFlexibleTaskEvent(i, FlexibleUtils.FLEXIBLE_TASK_ALPHA_EVENT, bundle);
    }

    public void addSettingListener() {
        FlexibleSettingsObserver.getInstance().addCallbackListener(new FlexibleSettingsObserver.CallbackListener() { // from class: com.oplus.flexibletask.seekbar.FlexibleSeekBarManager.3
            @Override // com.oplus.flexibletask.settings.FlexibleSettingsObserver.CallbackListener
            public void onSettingChanged() {
                if (FlexibleSettingsObserver.getInstance().getAlphaAdjustEnable()) {
                    return;
                }
                FlexibleSeekBarManager.this.clearAllAlpha("onSettingChanged");
            }

            @Override // com.oplus.flexibletask.settings.FlexibleSettingsObserver.CallbackListener
            public void onUserSwitched() {
                FlexibleSeekBarManager.this.clearAllAlpha("onUserSwitched");
            }
        });
    }

    public void dismissSeekBar() {
        SeekBarView seekBarView = this.mView;
        if (seekBarView == null || !seekBarView.isAttachedToWindow()) {
            return;
        }
        SeekBarHandler seekBarHandler = this.mHandler;
        seekBarHandler.sendMessage(seekBarHandler.obtainMessage(10));
    }

    public float getAlpha(int i) {
        return this.mAlphaMap.getOrDefault(Integer.valueOf(i), Float.valueOf(1.0f)).floatValue();
    }

    public void init(Context context, Handler handler) {
        this.mContext = context;
        this.mMainHandler = handler;
        this.mHandler = new SeekBarHandler();
        addSettingListener();
    }

    public void notifySystemEvent(ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
        if (runningTaskInfo != null) {
            if (i == 1001) {
                prepareTaskInfo(runningTaskInfo);
            } else if (i == 2203) {
                dismissSeekBar();
            } else {
                if (i != 2204) {
                    return;
                }
                clearAllOrTargetAlpha("onSystemEvent", runningTaskInfo);
            }
        }
    }

    public void removeAlpha(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (runningTaskInfo == null) {
            return;
        }
        this.mAlphaMap.remove(Integer.valueOf(runningTaskInfo.taskId));
        LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(runningTaskInfo.taskId, TAG, new StringBuilder("removeAlpha for taskId="));
    }

    public void showSeekBarView() {
        if (this.mView != null) {
            return;
        }
        this.mContext = new ContextThemeWrapper(this.mContext, R.style.Theme_COUI);
        COUIThemeOverlay.getInstance().applyThemeOverlays(this.mContext);
        this.mWm = (WindowManager) this.mContext.getSystemService("window");
        SeekBarView seekBarView = (SeekBarView) LayoutInflater.from(this.mContext).inflate(com.android.wm.shell.R.layout.seek_bar_view, (ViewGroup) null);
        this.mView = seekBarView;
        seekBarView.initWindowParams(this.mContext, this.mTaskBounds, this.mScale);
        initSeekBar(this.mScale);
        SeekBarView seekBarView2 = this.mView;
        FlexibleSeekBarManager$$ExternalSyntheticLambda2 flexibleSeekBarManager$$ExternalSyntheticLambda2 = new FlexibleSeekBarManager$$ExternalSyntheticLambda2();
        flexibleSeekBarManager$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        seekBarView2.setOnTouchListener(flexibleSeekBarManager$$ExternalSyntheticLambda2);
        if (this.mWm != null && !this.mView.isAttachedToWindow()) {
            WindowManager windowManager = this.mWm;
            SeekBarView seekBarView3 = this.mView;
            windowManager.addView(seekBarView3, seekBarView3.getWindowParams());
            FlexibleUtils.notifyFlexibleTaskEvent(this.mTaskId, FlexibleUtils.FLEXIBLE_TASK_HIDE_HANDLE_EVENT, null);
            Slog.d(TAG, "add seekBar view.");
        }
        this.mHandler.removeMessages(10);
        SeekBarHandler seekBarHandler = this.mHandler;
        seekBarHandler.sendMessageDelayed(seekBarHandler.obtainMessage(10), 2000L);
    }

    public float getAlpha(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (runningTaskInfo != null && FlexibleUtils.isFlexibleTaskAndHasCaption(runningTaskInfo)) {
            return getAlpha(runningTaskInfo.taskId);
        }
        return 1.0f;
    }
}
