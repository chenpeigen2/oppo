package com.android.wm.shell.windowdecor;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Slog;
import android.view.View;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.row.RowInflaterTask$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellMainThread;
import com.oplus.vfxsdk.common.AnimEndListener;
import com.oplus.vfxsdk.common.Animator;
import com.oplus.vfxsdk.rsview.COERuntimeShaderView;
import com.oplus.vfxsdk.rsview.RuntimeShaderOptions;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class FullScreenCornerCoeAnimator {
    private static final String COE_ANIM_KEY_END = "end";
    private static final String COE_ANIM_KEY_START = "start";
    private static final String COE_ASSET_NAME = "gesture_corner_to_flexible_animal_260107-v1.coz";
    private static final String KEY_COE_CORNER_RADIUS = "uArcRadius";
    private static final String KEY_COE_DENSITY = "u_density";
    private static final int MAX_PLAY_ANIMATION_TIMES = 3;
    private static final int MSG_INTERRUPT = 2;
    private static final int MSG_START = 1;
    private static final String TAG = "FullScreenCornerGuideTipManager_coe";
    private COERuntimeShaderView mCoeView;
    private final Context mContext;
    private FullscreenTaskWindowDecoration mDecoration;
    private FullscreenTaskImageView mFullscreenTaskImageView;
    private final View mRootView;
    private FullScreenCornerGuideTipManager mTipManager;
    private CoeState mCoeState = null;
    private boolean mIsPlaying = false;
    private int animationPlayingTimes = 0;
    private boolean mIsInterrupt = false;
    private View.OnAttachStateChangeListener mAttachStateChangeListener = new View.OnAttachStateChangeListener() { // from class: com.android.wm.shell.windowdecor.FullScreenCornerCoeAnimator.1
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            FullScreenCornerCoeAnimator.this.logD("onViewAttachedToWindow");
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if ((view != null ? view.getId() : -1) == R.id.fullscreen_caption) {
                FullScreenCornerCoeAnimator.this.logD("onViewDetachedFromWindow ");
            }
        }
    };
    private AnimEndListener mFirstEndListener = new AnimEndListener() { // from class: com.android.wm.shell.windowdecor.FullScreenCornerCoeAnimator.2
        @Override // com.oplus.vfxsdk.common.AnimEndListener
        public void onEnd() {
            FullScreenCornerCoeAnimator.this.logD("mFirst:onEnd ");
            FullScreenCornerCoeAnimator.this.mCoeState.mFirst.removeAnimEndListener(FullScreenCornerCoeAnimator.this.mFirstEndListener);
            FullScreenCornerCoeAnimator.this.playSecondAnimator();
        }
    };
    private AnimEndListener mSecondEndListener = new AnimEndListener() { // from class: com.android.wm.shell.windowdecor.FullScreenCornerCoeAnimator.3
        @Override // com.oplus.vfxsdk.common.AnimEndListener
        public void onEnd() {
            if (FullScreenCornerCoeAnimator.this.mCoeState == null || FullScreenCornerCoeAnimator.this.mCoeState.mSecond == null) {
                return;
            }
            FullScreenCornerCoeAnimator.this.mCoeState.mSecond.removeAnimEndListener(FullScreenCornerCoeAnimator.this.mSecondEndListener);
            FullScreenCornerCoeAnimator.this.animationPlayingTimes++;
            FullScreenCornerCoeAnimator.this.logD("mSecond:onEnd animationPlayingTimes: " + FullScreenCornerCoeAnimator.this.animationPlayingTimes + " mIsInterrupt: " + FullScreenCornerCoeAnimator.this.mIsInterrupt);
            if (FullScreenCornerCoeAnimator.this.animationPlayingTimes < 3 && !FullScreenCornerCoeAnimator.this.mIsInterrupt) {
                FullScreenCornerCoeAnimator.this.playFirstAnimator();
                return;
            }
            if (FullScreenCornerCoeAnimator.this.animationPlayingTimes == 3 || FullScreenCornerCoeAnimator.this.mIsInterrupt) {
                FullScreenCornerCoeAnimator.this.releaseInner();
                if (FullScreenCornerCoeAnimator.this.mDecoration != null) {
                    FullScreenCornerCoeAnimator.this.mDecoration.onIndicatorTransitionFinished();
                }
            }
        }
    };
    private RuntimeShaderOptions mOptions = new RuntimeShaderOptions(false, false, false, true, false);
    private CoeAnimatorHandler mCoeAnimatorHandler = new CoeAnimatorHandler(ShellMainThread.getHandler().getLooper());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class CoeAnimatorHandler extends Handler {
        public CoeAnimatorHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                FullScreenCornerCoeAnimator.this.startAnimatorInner();
            } else {
                if (i != 2) {
                    return;
                }
                FullScreenCornerCoeAnimator.this.stopAnimatorInner("post_interrupt");
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class CoeState {
        float mDensity;
        Animator mFirst;
        boolean mIsDark;
        float mRadius;
        Animator mSecond;

        public CoeState(FullScreenCornerCoeAnimator fullScreenCornerCoeAnimator, Animator animator, Animator animator2, float f, float f2, boolean z) {
            this.mFirst = animator;
            this.mSecond = animator2;
            this.mDensity = f;
            this.mRadius = f2;
            this.mIsDark = z;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("CoeState{,density:");
            sb.append(this.mDensity);
            sb.append(",radius:");
            sb.append(this.mRadius);
            sb.append(",dark:");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m("}", sb, this.mIsDark);
        }
    }

    public FullScreenCornerCoeAnimator(View view, Context context, FullscreenTaskImageView fullscreenTaskImageView, FullScreenCornerGuideTipManager fullScreenCornerGuideTipManager, FullscreenTaskWindowDecoration fullscreenTaskWindowDecoration) {
        this.mContext = context;
        this.mRootView = view;
        this.mTipManager = fullScreenCornerGuideTipManager;
        this.mDecoration = fullscreenTaskWindowDecoration;
        this.mFullscreenTaskImageView = fullscreenTaskImageView;
        this.mCoeView = (COERuntimeShaderView) view.requireViewById(R.id.gesture_corner_to_flexible_tip_animal);
        view.addOnAttachStateChangeListener(this.mAttachStateChangeListener);
    }

    private boolean isDark() {
        return (this.mContext.getResources().getConfiguration().uiMode & 48) == 32;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Float[], java.lang.Object[]] */
    private CoeState loadCoe() {
        ?? r6;
        Exception exc;
        CoeState coeState;
        FullScreenCornerCoeAnimator fullScreenCornerCoeAnimator;
        try {
            float f = this.mContext.getResources().getDisplayMetrics().density;
            float cornerRadius = this.mFullscreenTaskImageView.getCornerRadius();
            this.mCoeView.load(COE_ASSET_NAME, true, false, this.mOptions);
            this.mCoeView.setParameter(KEY_COE_DENSITY, Float.valueOf(f));
            COERuntimeShaderView cOERuntimeShaderView = this.mCoeView;
            r6 = new Float[]{Float.valueOf(cornerRadius)};
            cOERuntimeShaderView.setParameter(KEY_COE_CORNER_RADIUS, r6);
            HashMap<String, Animator> animators = this.mCoeView.getAnimators();
            try {
                if (animators == null || animators.isEmpty()) {
                    logD("loadCoe: file un valid." + animators);
                    return null;
                }
                boolean zIsDark = isDark();
                Animator animator = animators.get("start");
                Animator animator2 = animators.get(COE_ANIM_KEY_END);
                if (animator == null || animator2 == null) {
                    logD("loadCoe: no animator.first:" + animator + ",second:" + animator2);
                    return null;
                }
                FullScreenCornerCoeAnimator fullScreenCornerCoeAnimator2 = this;
                coeState = new CoeState(fullScreenCornerCoeAnimator2, animator, animator2, f, cornerRadius, zIsDark);
                try {
                    fullScreenCornerCoeAnimator2.logD("loadCoe:  success:" + coeState + ",radius=" + cornerRadius);
                    return coeState;
                } catch (Exception e) {
                    exc = e;
                    fullScreenCornerCoeAnimator = fullScreenCornerCoeAnimator2;
                    fullScreenCornerCoeAnimator.mCoeState = null;
                    fullScreenCornerCoeAnimator.logD(RowInflaterTask$$ExternalSyntheticOutline0.m("loadCoe:  Exception:", exc));
                    return coeState;
                }
            } catch (Exception e2) {
                e = e2;
                exc = e;
                coeState = null;
                fullScreenCornerCoeAnimator = r6;
                fullScreenCornerCoeAnimator.mCoeState = null;
                fullScreenCornerCoeAnimator.logD(RowInflaterTask$$ExternalSyntheticOutline0.m("loadCoe:  Exception:", exc));
                return coeState;
            }
        } catch (Exception e3) {
            e = e3;
            r6 = this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logD(String str) {
        Slog.d(TAG, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playFirstAnimator() {
        CoeState coeState;
        Animator animator;
        if (this.animationPlayingTimes >= 3 || (coeState = this.mCoeState) == null || (animator = coeState.mFirst) == null) {
            return;
        }
        animator.seekTo(0.0d);
        this.mCoeState.mFirst.addAnimEndListener(this.mFirstEndListener);
        this.mCoeState.mFirst.play();
        this.mIsPlaying = true;
        logD("playFirstAnimator mFirst:" + this.mCoeState.mFirst);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playSecondAnimator() {
        CoeState coeState;
        Animator animator;
        if (this.animationPlayingTimes >= 3 || (coeState = this.mCoeState) == null || (animator = coeState.mSecond) == null) {
            return;
        }
        animator.addAnimEndListener(this.mSecondEndListener);
        this.mCoeState.mSecond.play();
        logD("playSecondAnimator mSecond:" + this.mCoeState.mSecond);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releaseInner() {
        CoeState coeState;
        logD("releaseInner ");
        COERuntimeShaderView cOERuntimeShaderView = this.mCoeView;
        if (cOERuntimeShaderView == null || (coeState = this.mCoeState) == null || coeState.mSecond == null || coeState.mFirst == null) {
            return;
        }
        cOERuntimeShaderView.setVisibility(8);
        this.mCoeState.mSecond.removeAnimEndListener(this.mSecondEndListener);
        this.mCoeState.mFirst.removeAnimEndListener(this.mFirstEndListener);
        this.mCoeState = null;
        this.mIsPlaying = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startAnimatorInner() {
        this.mCoeView.setVisibility(0);
        CoeState coeStateLoadCoe = loadCoe();
        this.mCoeState = coeStateLoadCoe;
        if (coeStateLoadCoe == null) {
            logD("startAnimator loadCoe failed.");
            this.mCoeView.setVisibility(8);
        } else {
            this.mCoeView.start();
            playFirstAnimator();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopAnimatorInner(String str) {
        CoeState coeState = this.mCoeState;
        if (coeState == null) {
            return;
        }
        boolean zIsPlay = coeState.mFirst.isPlay();
        boolean zIsPlay2 = this.mCoeState.mSecond.isPlay();
        this.mIsInterrupt = true;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("stopAnimatorInner  reason=", str, ",FirstPlaying:", zIsPlay, ",SecondPlaying:");
        sbM.append(zIsPlay2);
        logD(sbM.toString());
        if (zIsPlay) {
            this.mCoeState.mFirst.removeAnimEndListener(this.mFirstEndListener);
            this.mCoeState.mFirst.stop();
            playSecondAnimator();
        }
    }

    public boolean isPlaying() {
        return this.mIsPlaying;
    }

    public void postInterrupt(String str) {
        if (this.mCoeState == null) {
            return;
        }
        logD(FileProvider$$ExternalSyntheticOutline0.m("postInterrupt  reason:", str));
        this.mRootView.removeOnAttachStateChangeListener(this.mAttachStateChangeListener);
        this.mCoeAnimatorHandler.removeMessages(2);
        this.mCoeAnimatorHandler.sendEmptyMessage(2);
    }

    public void postStart() {
        logD("postStart ");
        this.mCoeAnimatorHandler.removeMessages(1);
        this.mCoeAnimatorHandler.sendEmptyMessage(1);
    }
}
