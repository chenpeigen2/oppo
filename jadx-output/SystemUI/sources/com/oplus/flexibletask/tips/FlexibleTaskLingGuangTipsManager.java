package com.oplus.flexibletask.tips;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Rect;
import android.os.Binder;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.wm.shell.R;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.split.SplitLayout;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.effects.lingguang.LingguangManager;
import com.oplus.flexibletask.common.FlexibleTaskPositionInfo;
import com.oplus.flexibletask.common.FlexibleTaskSharedPrefHelper;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.flexibletask.utils.LogUtils;
import com.oplus.splitscreen.ReflectionHelper;
import java.lang.invoke.VarHandle;
import java.util.UUID;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class FlexibleTaskLingGuangTipsManager {
    public static final float CORRECT_VIEW_MINI_SCALE = 0.6f;
    public static final int FLEXIBLE_TASK_CLOSE_LING_GUANG_FIRST_TIPS = 1;
    public static final int FLEXIBLE_TASK_CLOSE_LING_GUANG_SEC_TIPS = 2;
    public static final int FLEXIBLE_TASK_FULLSCREEN_LING_GUANG_TIPS = 3;
    private static final int FLEXIBLE_TASK_LINGGUANG_TIPS_ALPHA_ANIMATION_TIME = 250;
    private static final int FLEXIBLE_TASK_LINGGUANG_TIPS_ANIMATION_TIME = 6500;
    private static final int FLEXIBLE_TASK_LINGGUANG_TIPS_EFFECTVIEW_DOWN_MARGIN_DP = 123;
    private static final int FLEXIBLE_TASK_LINGGUANG_TIPS_TEXT_MARGIN_BETWEENT_BAR_DP = 16;
    public static final int FLEXIBLE_TASK_NOT_SHOW_LING_GUANG_TIPS = -1;
    public static final int MARGIN_TEXT_BETWEEN_TASK_EDGE_DP = 16;
    private static final String PROPERTIES_CONFIG_PATH = "lingguang/properties.json";
    private static final String TAG = "FlexibleTaskLingGuangTipsManager";
    public static final int TASK_HAS_USED_BOTTOM_CLOSE = 4;
    public static final int TASK_HAS_USED_BOTTOM_FULL = 2;
    public static final int TASK_LAST_USED_MENU_CLOSE = 16;
    public static final int TASK_LAST_USED_MENU_FULL = 8;
    public static final int TASK_LING_GUANG_TIPS_FIRST = 1;
    public static final int TASK_LING_GUANG_TIPS_FULLSCREEN = 64;
    public static final int TASK_LING_GUANG_TIPS_SEC_CLOSE = 32;
    private final Context mContext;
    private FlexibleTaskEffectView mEffectView;
    private long mLingGuangStartTime;
    private final ShellExecutor mMainExecutor;
    private final Handler mMainHandler;
    private TipsController mTipsController;
    private LingguangManager mEffectManager = null;
    private AnimatorSet mEffectAnimators = null;
    private SurfaceControl mFlexibleTaskScaleTextSurface = null;
    private SurfaceControlViewHost mTextViewHost = null;
    private TextView mTextView = null;
    private ImageView mBgView = null;
    private int mCurrTaskId = -1;

    public FlexibleTaskLingGuangTipsManager(Context context, Handler handler, ShellExecutor shellExecutor) {
        this.mContext = context;
        this.mMainHandler = handler;
        this.mMainExecutor = shellExecutor;
    }

    private WindowManager.LayoutParams getLayoutParams(Rect rect, float f) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2038, 24, -3);
        layoutParams.width = ((int) ((rect.width() * 1.0f) / f)) + 1;
        layoutParams.height = ((int) ((rect.height() * 1.0f) / f)) + 1;
        layoutParams.token = new Binder();
        layoutParams.setTitle("FlexibleTaskLingGuangTip");
        return layoutParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: hideLingGuangTipsInMainThread, reason: merged with bridge method [inline-methods] */
    public void lambda$hideLingGuangTips$0(int i) {
        if (i != 1003) {
            LogUtils.d(TAG, "hideLingGuangTipsInMainThread reason:" + i);
            if (this.mFlexibleTaskScaleTextSurface == null) {
                LogUtils.d(TAG, "not need hide mFlexibleTaskScaleTextSurface is null");
                return;
            }
            if (i == 1006) {
                LogUtils.i(TAG, "hideLingGuangTips immediately reason=" + i);
                releaseLingGuang();
            }
            startFlingTipsSurfaceAnim(false, new SurfaceControl.Transaction());
        }
    }

    private void initLingGuangAndStartAnim(Context context, SurfaceControl.Transaction transaction) {
        String string = UUID.randomUUID().toString();
        LogUtils.d(TAG, "showLingGuangTipsIfNeed effectId:" + string);
        LingguangManager lingguangManager = new LingguangManager(this.mEffectView, context, string, "FlexibleTaskLingGuangTip", PROPERTIES_CONFIG_PATH);
        this.mEffectManager = lingguangManager;
        AnimatorSet animators = lingguangManager.getAnimators();
        this.mEffectAnimators = animators;
        this.mLingGuangStartTime = 0L;
        if (animators.getListeners() != null) {
            this.mEffectAnimators.getListeners().clear();
        }
        this.mEffectAnimators.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.flexibletask.tips.FlexibleTaskLingGuangTipsManager.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                LogUtils.d(FlexibleTaskLingGuangTipsManager.TAG, "onAnimationCancel mEffectManager sp:" + FlexibleTaskLingGuangTipsManager.this.mEffectManager);
                FlexibleTaskLingGuangTipsManager.this.startFlingTipsSurfaceAnim(false, new SurfaceControl.Transaction());
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(jCurrentTimeMillis, "onAnimationEnd currTime:", " mLingGuangStartTime=");
                sbM.append(FlexibleTaskLingGuangTipsManager.this.mLingGuangStartTime);
                LogUtils.d(FlexibleTaskLingGuangTipsManager.TAG, sbM.toString());
                long j = jCurrentTimeMillis - FlexibleTaskLingGuangTipsManager.this.mLingGuangStartTime;
                FlexibleTaskLingGuangTipsManager flexibleTaskLingGuangTipsManager = FlexibleTaskLingGuangTipsManager.this;
                if (j < 6500) {
                    flexibleTaskLingGuangTipsManager.mEffectAnimators.start();
                } else {
                    flexibleTaskLingGuangTipsManager.startFlingTipsSurfaceAnim(false, new SurfaceControl.Transaction());
                    FlexibleTaskLingGuangTipsManager.this.mLingGuangStartTime = 0L;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                if (FlexibleTaskLingGuangTipsManager.this.mLingGuangStartTime == 0) {
                    FlexibleTaskLingGuangTipsManager.this.mLingGuangStartTime = System.currentTimeMillis();
                    LogUtils.d(FlexibleTaskLingGuangTipsManager.TAG, "onAnimationStart mLingGuangStartTime:" + FlexibleTaskLingGuangTipsManager.this.mLingGuangStartTime);
                }
                LogUtils.d(FlexibleTaskLingGuangTipsManager.TAG, "onAnimationStart :6500");
            }
        });
        startFlingTipsSurfaceAnim(true, transaction);
        this.mEffectAnimators.start();
        FlexibleUtils.setSystemUIThreadUx(false);
    }

    private void initViewLayoutAndParams(int i, Rect rect, float f, ConstraintLayout constraintLayout, FlexibleTaskPositionInfo flexibleTaskPositionInfo) {
        this.mEffectView = (FlexibleTaskEffectView) constraintLayout.findViewById(R.id.agslview);
        this.mBgView = (ImageView) constraintLayout.findViewById(R.id.flexible_task_bottom_guid_bg);
        TextView textView = (TextView) constraintLayout.findViewById(R.id.flexible_task_bottom_guid_textview);
        this.mTextView = textView;
        if (i == 1 || i == 2) {
            textView.setText(R.string.flexible_task_bottom_quick_swip_up);
        } else if (i == 3) {
            textView.setText(R.string.flexible_task_bottom_quick_swip_down);
        }
        this.mTextView.setMaxWidth((int) ((rect.width() - FlexibleUtils.dip2px(this.mContext, 32.0f)) / f));
        int iDip2px = FlexibleUtils.dip2px(this.mContext, 123.0f);
        this.mEffectView.setTranslationY(iDip2px);
        float flexibleTaskCaptionViewMaxScale = flexibleTaskPositionInfo.getFlexibleTaskCaptionViewMaxScale();
        float f2 = f < 0.6f ? 0.6f / f : f > flexibleTaskCaptionViewMaxScale ? (1.0f / f) * flexibleTaskCaptionViewMaxScale : 1.0f;
        this.mEffectView.setScaleX(f2);
        int iDip2px2 = FlexibleUtils.dip2px(this.mContext, 16.0f);
        LogUtils.d(TAG, "initViewLayoutAndParams textViewTranslationY=" + iDip2px2 + " visibleBounds=" + rect + " transY=" + iDip2px + " currEffectViewScaleX=" + f2);
        this.mTextView.setTranslationY((float) (iDip2px2 * (-1)));
        this.mTextView.setAlpha(1.0f);
        this.mTextView.invalidate();
    }

    public static void notifyFlexibleTaskExitByBottom(Context context, int i) {
        if (context == null) {
            LogUtils.e(TAG, "notifyFlexibleTaskExitByBottom error reason context is null!");
            return;
        }
        String str = TipsManager.getTipsFlagName(105) + "_" + ActivityManager.getCurrentUser();
        int i2 = FlexibleTaskSharedPrefHelper.getInt(context, str, 0);
        if ((i2 & 2) == 0 && i == 2) {
            FlexibleTaskSharedPrefHelper.putInt(context, str, i2 | 2);
        } else if ((i2 & 4) == 0 && i == 3) {
            FlexibleTaskSharedPrefHelper.putInt(context, str, i2 | 4);
        }
    }

    public static void notifyFlexibleTaskExitByMenu(Context context, int i) {
        if (context == null) {
            LogUtils.e(TAG, "notifyFlexibleTaskExitByMenu error reason context is null!");
            return;
        }
        String str = TipsManager.getTipsFlagName(105) + "_" + ActivityManager.getCurrentUser();
        int i2 = FlexibleTaskSharedPrefHelper.getInt(context, str, 0);
        if ((i2 & 8) == 0 && i == 2001) {
            FlexibleTaskSharedPrefHelper.putInt(context, str, i2 | 8);
        } else if ((i2 & 16) == 0 && i == 2003) {
            FlexibleTaskSharedPrefHelper.putInt(context, str, i2 | 16);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releaseLingGuang() {
        LogUtils.d(TAG, "releaseLingGuang ");
        if (this.mFlexibleTaskScaleTextSurface == null) {
            LogUtils.d(TAG, "releaseLingGuang, mFlexibleTaskScaleTextSurface is null");
            return;
        }
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        SurfaceControl surfaceControl = this.mFlexibleTaskScaleTextSurface;
        if (surfaceControl != null && surfaceControl.isValid()) {
            transaction.hide(this.mFlexibleTaskScaleTextSurface).apply();
        }
        if (this.mEffectManager != null) {
            int i = this.mCurrTaskId;
            if (i != -1) {
                ReflectionHelper.FlexibleWindowManager_notifyFlexibleTaskEvent(i, FlexibleUtils.FLEXIBLE_TASK_LINGGUANG_TIP_HIDDEN_EVENT);
            }
            this.mCurrTaskId = -1;
            this.mEffectView.release();
            this.mLingGuangStartTime = 0L;
            this.mTextView = null;
            this.mBgView = null;
            this.mEffectManager.release();
            this.mEffectManager = null;
        }
        SurfaceControlViewHost surfaceControlViewHost = this.mTextViewHost;
        if (surfaceControlViewHost != null) {
            surfaceControlViewHost.release();
            this.mTextViewHost = null;
        }
        SurfaceControl surfaceControl2 = this.mFlexibleTaskScaleTextSurface;
        if (surfaceControl2 != null && surfaceControl2.isValid()) {
            transaction.remove(this.mFlexibleTaskScaleTextSurface).apply();
            this.mFlexibleTaskScaleTextSurface = null;
        }
        LogUtils.d(TAG, "releaseLingGuang end");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startFlingTipsSurfaceAnim(final boolean z, final SurfaceControl.Transaction transaction) {
        if (transaction == null) {
            transaction = new SurfaceControl.Transaction();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(250L);
        valueAnimatorOfFloat.setInterpolator(new COUIEaseInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.flexibletask.tips.FlexibleTaskLingGuangTipsManager.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (FlexibleTaskLingGuangTipsManager.this.mFlexibleTaskScaleTextSurface == null || !FlexibleTaskLingGuangTipsManager.this.mFlexibleTaskScaleTextSurface.isValid()) {
                    return;
                }
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    fFloatValue = 1.0f - fFloatValue;
                }
                transaction.setAlpha(FlexibleTaskLingGuangTipsManager.this.mFlexibleTaskScaleTextSurface, fFloatValue).apply();
            }
        });
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.flexibletask.tips.FlexibleTaskLingGuangTipsManager.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                LogUtils.d(FlexibleTaskLingGuangTipsManager.TAG, "startFlingTipsSurfaceAnim  onAnimationEnd show=" + z);
                FlexibleUtils.setSystemUIThreadUx(false);
                if (z) {
                    return;
                }
                FlexibleTaskLingGuangTipsManager.this.releaseLingGuang();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                FlexibleUtils.setSystemUIThreadUx(true);
            }
        });
        valueAnimatorOfFloat.start();
    }

    private void updateLingGuangTipsNum(int i, int i2, Context context) {
        String str = TipsManager.getTipsFlagName(105) + "_" + i2;
        int i3 = FlexibleTaskSharedPrefHelper.getInt(context, str, 0);
        if (i == 1) {
            i3 |= 1;
        } else if (i == 2) {
            i3 |= 32;
        } else if (i == 3) {
            i3 |= 64;
        }
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("showLingGuangTipsIfNeed bottomHandleTipNum=", i3, i, " tag=", "bottomHandleKey=");
        sbM.append(str);
        LogUtils.i(TAG, sbM.toString());
        FlexibleTaskSharedPrefHelper.putInt(this.mContext, str, i3);
    }

    public int getLingGuangTipsTag(int i, Context context) {
        if (context == null) {
            LogUtils.e(TAG, "getLingGuangTipsTag error reason context is null!");
            return -1;
        }
        int i2 = FlexibleTaskSharedPrefHelper.getInt(context, TipsManager.getTipsFlagName(105) + "_" + i, 0);
        if ((i2 & 1) == 0) {
            return 1;
        }
        return ((i2 & 2) != 0 || (i2 & 8) == 0) ? ((i2 & 4) == 0 && (i2 & 16) != 0 && (i2 & 32) == 0) ? 2 : -1 : (i2 & 64) == 0 ? 3 : -1;
    }

    public void hideLingGuangTips(int i, TipsController tipsController) {
        LogUtils.d(TAG, "hideLingGuangTips =" + i);
        ShellExecutor shellExecutor = this.mMainExecutor;
        FlexibleTaskLingGuangTipsManager$$ExternalSyntheticLambda0 flexibleTaskLingGuangTipsManager$$ExternalSyntheticLambda0 = new FlexibleTaskLingGuangTipsManager$$ExternalSyntheticLambda0();
        flexibleTaskLingGuangTipsManager$$ExternalSyntheticLambda0.f$0 = this;
        flexibleTaskLingGuangTipsManager$$ExternalSyntheticLambda0.f$1 = i;
        VarHandle.storeStoreFence();
        shellExecutor.execute(flexibleTaskLingGuangTipsManager$$ExternalSyntheticLambda0);
        if (tipsController == null || i != 1003 || this.mFlexibleTaskScaleTextSurface == null) {
            return;
        }
        tipsController.updateHideAllTipsTag(1003);
    }

    public void showLingGuangTipsIfNeed(FlexibleTaskPositionInfo flexibleTaskPositionInfo, int i, int i2, TipsController tipsController) {
        SurfaceControlViewHost.SurfacePackage surfacePackage;
        if (flexibleTaskPositionInfo == null || flexibleTaskPositionInfo.getSurfaceControl() == null || !flexibleTaskPositionInfo.getSurfaceControl().isValid()) {
            LogUtils.e(TAG, "showLingGuangTipsIfNeed error reason info is null or surface is null!");
            return;
        }
        try {
            this.mTipsController = tipsController;
            Context context = this.mContext;
            this.mCurrTaskId = flexibleTaskPositionInfo.getTaskId();
            Rect scaleRect = flexibleTaskPositionInfo.getScaleRect();
            if (scaleRect == null) {
                LogUtils.e(TAG, "showLingGuangTipsIfNeed error reason visibleBounds is null!");
                return;
            }
            FlexibleUtils.setSystemUIThreadUx(true);
            updateLingGuangTipsNum(i, i2, context);
            float f = flexibleTaskPositionInfo.mScale;
            if (f == 0.0f) {
                f = 1.0f;
            }
            float f2 = f;
            ReflectionHelper.FlexibleWindowManager_notifyFlexibleTaskEvent(this.mCurrTaskId, FlexibleUtils.FLEXIBLE_TASK_LINGGUANG_TIP_SHOWN_EVENT);
            Context contextCreateWindowContext = context.createWindowContext(context.getDisplay(), 2038, null);
            this.mTextViewHost = new SurfaceControlViewHost(contextCreateWindowContext, contextCreateWindowContext.getDisplay(), null);
            ConstraintLayout constraintLayout = (ConstraintLayout) LayoutInflater.from(contextCreateWindowContext).inflate(R.layout.flexible_task_lingguang_layout, (ViewGroup) null);
            initViewLayoutAndParams(i, scaleRect, f2, constraintLayout, flexibleTaskPositionInfo);
            WindowManager.LayoutParams layoutParams = getLayoutParams(scaleRect, f2);
            SurfaceControlViewHost surfaceControlViewHost = this.mTextViewHost;
            if (surfaceControlViewHost != null) {
                surfaceControlViewHost.setView(constraintLayout, layoutParams);
                surfacePackage = this.mTextViewHost.getSurfacePackage();
            } else {
                surfacePackage = null;
            }
            LogUtils.d(TAG, "showLingGuangTipsIfNeed called sp:" + surfacePackage + " width:" + layoutParams.width + " height=" + layoutParams.height);
            this.mFlexibleTaskScaleTextSurface = null;
            if (surfacePackage != null) {
                this.mFlexibleTaskScaleTextSurface = surfacePackage.getSurfaceControl();
            }
            if (this.mFlexibleTaskScaleTextSurface == null) {
                LogUtils.e(TAG, "showLingGuangTipsIfNeed error reason mFlexibleTaskScaleTextSurface is null!");
                ReflectionHelper.FlexibleWindowManager_notifyFlexibleTaskEvent(this.mCurrTaskId, FlexibleUtils.FLEXIBLE_TASK_LINGGUANG_TIP_HIDDEN_EVENT);
                FlexibleUtils.setSystemUIThreadUx(false);
                return;
            }
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            SurfaceControl surfaceControl = this.mFlexibleTaskScaleTextSurface;
            if (surfaceControl != null && surfaceControl.isValid()) {
                transaction.reparent(this.mFlexibleTaskScaleTextSurface, flexibleTaskPositionInfo.getSurfaceControl());
                transaction.setLayer(this.mFlexibleTaskScaleTextSurface, SplitLayout.RESTING_DIM_LAYER).setAlpha(this.mFlexibleTaskScaleTextSurface, 0.0f);
                transaction.show(this.mFlexibleTaskScaleTextSurface);
            }
            initLingGuangAndStartAnim(contextCreateWindowContext, transaction);
        } catch (Exception e) {
            LogUtils.e(TAG, "showLingGuangTipsIfNeed error e " + e);
        }
    }
}
