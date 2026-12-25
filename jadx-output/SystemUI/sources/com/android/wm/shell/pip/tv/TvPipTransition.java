package com.android.wm.shell.pip.tv;

import android.animation.AnimationHandler;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.TaskInfo;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.IBinder;
import android.os.Trace;
import android.util.Slog;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.internal.graphics.SfVsyncFrameCallbackProvider;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.pip.PipAnimationController;
import com.android.wm.shell.pip.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.pip.PipTransitionState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.pip.PipFlags;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class TvPipTransition extends PipTransitionController {
    private static final String TAG = "TvPipTransition";
    private static final float ZOOM_ANIMATION_SCALE_FACTOR = 0.97f;
    private Animator mCurrentAnimator;
    private WindowContainerToken mCurrentPipTaskToken;
    private final long mEnterFadeInDuration;
    private final long mEnterFadeOutDuration;
    private final long mExitFadeInDuration;
    private final long mExitFadeOutDuration;
    private IBinder mPendingExitTransition;
    private final PipAnimationController mPipAnimationController;
    private final PipDisplayLayoutState mPipDisplayLayoutState;
    private final PipTransitionState mPipTransitionState;
    private final ThreadLocal<AnimationHandler> mSfAnimationHandlerThreadLocal;
    private final PipSurfaceTransactionHelper mSurfaceTransactionHelper;
    private final PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory mTransactionFactory;
    private final TvPipMenuController mTvPipMenuController;

    public TvPipTransition(Context context, ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, Transitions transitions, TvPipBoundsState tvPipBoundsState, TvPipMenuController tvPipMenuController, TvPipBoundsAlgorithm tvPipBoundsAlgorithm, PipTransitionState pipTransitionState, PipAnimationController pipAnimationController, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, PipDisplayLayoutState pipDisplayLayoutState) {
        super(shellInit, shellTaskOrganizer, transitions, tvPipBoundsState, tvPipMenuController, tvPipBoundsAlgorithm);
        this.mSfAnimationHandlerThreadLocal = ThreadLocal.withInitial(new TvPipTransition$$ExternalSyntheticLambda0());
        this.mPipTransitionState = pipTransitionState;
        this.mPipAnimationController = pipAnimationController;
        this.mSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        this.mTvPipMenuController = tvPipMenuController;
        this.mPipDisplayLayoutState = pipDisplayLayoutState;
        this.mTransactionFactory = new PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory();
        this.mEnterFadeOutDuration = context.getResources().getInteger(R.integer.config_tvPipEnterFadeOutDuration);
        this.mEnterFadeInDuration = context.getResources().getInteger(R.integer.config_tvPipEnterFadeInDuration);
        this.mExitFadeOutDuration = context.getResources().getInteger(R.integer.config_tvPipExitFadeOutDuration);
        this.mExitFadeInDuration = context.getResources().getInteger(R.integer.config_tvPipExitFadeInDuration);
    }

    private TvPipTransitionAnimatorUpdateListener animationUpdateListener(SurfaceControl surfaceControl) {
        return new TvPipTransitionAnimatorUpdateListener(surfaceControl, this.mTvPipMenuController, this.mTransactionFactory.getTransaction(), this.mSurfaceTransactionHelper);
    }

    private ValueAnimator createAnimator() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setAnimationHandler(this.mSfAnimationHandlerThreadLocal.get());
        return valueAnimatorOfFloat;
    }

    private TransitionInfo.Change findCurrentPipTaskChange(TransitionInfo transitionInfo) {
        if (this.mCurrentPipTaskToken == null) {
            return null;
        }
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (this.mCurrentPipTaskToken.equals(change.getContainer())) {
                return change;
            }
        }
        return null;
    }

    private boolean isCloseTransition(TransitionInfo transitionInfo) {
        return findCurrentPipTaskChange(transitionInfo) != null && transitionInfo.getType() == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ AnimationHandler lambda$new$0() {
        AnimationHandler animationHandler = new AnimationHandler();
        animationHandler.setProvider(new SfVsyncFrameCallbackProvider());
        return animationHandler;
    }

    private void removePipImmediately(TransitionInfo transitionInfo, TaskInfo taskInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 9217772097723841614L, 0L, TAG);
        }
        cancelAnimations();
        transaction.apply();
        transaction2.setWindowCrop(((TransitionInfo.Change) transitionInfo.getChanges().get(0)).getLeash(), this.mPipDisplayLayoutState.getDisplayBounds());
        this.mTvPipMenuController.detach();
        this.mPipOrganizer.onExitPipFinished(taskInfo);
        transitionFinishCallback.onTransitionFinished(null);
        this.mPipTransitionState.setTransitionState(0);
        sendOnPipTransitionFinished(5);
    }

    private static Rect scaledRect(Rect rect, float f) {
        Rect rect2 = new Rect(rect);
        float f2 = 1.0f - f;
        rect2.inset((int) ((rect.width() * f2) / 2.0f), (int) ((rect.height() * f2) / 2.0f));
        return rect2;
    }

    private void startCloseAnimation(TransitionInfo transitionInfo, final SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, final Transitions.TransitionFinishCallback transitionFinishCallback) {
        TransitionInfo.Change changeFindCurrentPipTaskChange = findCurrentPipTaskChange(transitionInfo);
        SurfaceControl leash = changeFindCurrentPipTaskChange.getLeash();
        final ArrayList arrayList = new ArrayList();
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            if (TransitionUtil.isClosingType(change.getMode()) && change != changeFindCurrentPipTaskChange) {
                arrayList.add(change.getLeash());
            }
        }
        Rect bounds = this.mPipBoundsState.getBounds();
        int i = 0;
        this.mSurfaceTransactionHelper.resetScale(transaction, leash, bounds).cropAndPosition(transaction, leash, bounds).shadow(transaction, leash, false);
        final SurfaceControl.Transaction transaction3 = this.mTransactionFactory.getTransaction();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            this.mSurfaceTransactionHelper.shadow(transaction, (SurfaceControl) obj, false);
        }
        ValueAnimator valueAnimatorCreateAnimator = createAnimator();
        valueAnimatorCreateAnimator.setInterpolator(TvPipInterpolators.EXIT);
        valueAnimatorCreateAnimator.setDuration(this.mExitFadeOutDuration);
        valueAnimatorCreateAnimator.addUpdateListener(animationUpdateListener(leash).fadingOut().withMenu());
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            valueAnimatorCreateAnimator.addUpdateListener(animationUpdateListener((SurfaceControl) obj2).fadingOut());
        }
        valueAnimatorCreateAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.pip.tv.TvPipTransition.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 2409373532670538204L, 0L, TvPipTransition.TAG);
                }
                TvPipTransition.this.sendOnPipTransitionCancelled(5);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 41436811724012926L, 0L, TvPipTransition.TAG);
                }
                TvPipTransition.this.mTvPipMenuController.detach();
                transitionFinishCallback.onTransitionFinished(null);
                transaction3.close();
                TvPipTransition.this.mPipTransitionState.setTransitionState(0);
                TvPipTransition.this.sendOnPipTransitionFinished(5);
                TvPipTransition.this.mCurrentAnimator = null;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 4020495757683605440L, 0L, TvPipTransition.TAG);
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    TvPipTransition.this.mSurfaceTransactionHelper.shadow(transaction, (SurfaceControl) it.next(), false);
                }
                transaction.apply();
                TvPipTransition.this.mPipTransitionState.setTransitionState(5);
                TvPipTransition.this.sendOnPipTransitionStarted(5);
            }
        });
        valueAnimatorCreateAnimator.start();
        this.mCurrentAnimator = valueAnimatorCreateAnimator;
    }

    private void startExitAnimation(final TaskInfo taskInfo, SurfaceControl surfaceControl, Rect rect, final Rect rect2, final SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, final Transitions.TransitionFinishCallback transitionFinishCallback) {
        Rect rectScaledRect = scaledRect(rect2, ZOOM_ANIMATION_SCALE_FACTOR);
        ValueAnimator valueAnimatorCreateAnimator = createAnimator();
        valueAnimatorCreateAnimator.setInterpolator(TvPipInterpolators.EXIT);
        valueAnimatorCreateAnimator.setDuration(this.mExitFadeOutDuration);
        valueAnimatorCreateAnimator.addUpdateListener(animationUpdateListener(surfaceControl).fadingOut().withMenu().atBounds(rect));
        valueAnimatorCreateAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.pip.tv.TvPipTransition.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -7031139270690394077L, 0L, TvPipTransition.TAG);
                }
                transaction.apply();
                ((PipTransitionController) TvPipTransition.this).mPipMenuController.detach();
            }
        });
        ValueAnimator valueAnimatorCreateAnimator2 = createAnimator();
        valueAnimatorCreateAnimator2.setInterpolator(TvPipInterpolators.ENTER);
        valueAnimatorCreateAnimator2.setDuration(this.mExitFadeInDuration);
        valueAnimatorCreateAnimator2.addUpdateListener(animationUpdateListener(surfaceControl).fadingIn().animateBounds(rectScaledRect, rect2, rect2));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(valueAnimatorCreateAnimator, valueAnimatorCreateAnimator2);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.pip.tv.TvPipTransition.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 4199503510535878206L, 0L, TvPipTransition.TAG);
                }
                TvPipTransition.this.sendOnPipTransitionCancelled(3);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 688574863064576973L, 0L, TvPipTransition.TAG);
                }
                ((PipTransitionController) TvPipTransition.this).mPipOrganizer.onExitPipFinished(taskInfo);
                WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                windowContainerTransaction.setWindowingMode(taskInfo.token, 0);
                windowContainerTransaction.setActivityWindowingMode(taskInfo.token, 0);
                windowContainerTransaction.setBounds(taskInfo.token, rect2);
                transitionFinishCallback.onTransitionFinished(windowContainerTransaction);
                TvPipTransition.this.mPipTransitionState.setTransitionState(0);
                TvPipTransition.this.sendOnPipTransitionFinished(3);
                TvPipTransition.this.mCurrentAnimator = null;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -7351217056706382756L, 0L, TvPipTransition.TAG);
                }
                TvPipTransition.this.mPipTransitionState.setTransitionState(5);
                TvPipTransition.this.sendOnPipTransitionStarted(3);
            }
        });
        animatorSet.start();
        this.mCurrentAnimator = animatorSet;
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public void augmentRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo, WindowContainerTransaction windowContainerTransaction) {
        if (requestHasPipEnter(transitionRequestInfo)) {
            windowContainerTransaction.setActivityWindowingMode(transitionRequestInfo.getTriggerTask().token, 0);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Called PiP augmentRequest when request has no PiP");
        }
    }

    public void cancelAnimations() {
        if (this.mPipAnimationController.isAnimating()) {
            this.mPipAnimationController.getCurrentAnimator().cancel();
            this.mPipAnimationController.resetAnimatorState();
        }
        Animator animator = this.mCurrentAnimator;
        if (animator != null) {
            animator.cancel();
        }
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public void end() {
        Animator animator = this.mCurrentAnimator;
        if (animator != null) {
            animator.end();
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        if (requestHasPipEnter(transitionRequestInfo)) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 4945047214293659722L, 0L, TAG);
            }
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            augmentRequest(iBinder, transitionRequestInfo, windowContainerTransaction);
            return windowContainerTransaction;
        }
        if (transitionRequestInfo.getType() != 4 || transitionRequestInfo.getTriggerTask() == null || transitionRequestInfo.getTriggerTask().getWindowingMode() != 2) {
            return null;
        }
        this.mPendingExitTransition = iBinder;
        this.mPipTransitionState.setTransitionState(5);
        return new WindowContainerTransaction();
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public boolean isEnteringPip(TransitionInfo.Change change, int i) {
        if (change.getTaskInfo() == null || change.getTaskInfo().getWindowingMode() != 2 || Objects.equals(change.getContainer(), this.mCurrentPipTaskToken)) {
            return false;
        }
        if (i == 10 || i == 1 || i == 6) {
            return true;
        }
        Slog.e(TAG, "Found new PIP in transition with mis-matched type=" + Transitions.transitTypeToString(i), new Throwable());
        return false;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 6773298959580413115L, 0L, TAG);
        }
        Animator animator = this.mCurrentAnimator;
        if (animator == null || !animator.isRunning()) {
            return;
        }
        this.mCurrentAnimator.end();
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public void onInit() {
        if (PipFlags.isPip2ExperimentEnabled()) {
            return;
        }
        this.mTransitions.addHandler(this);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        SurfaceControl leash;
        SurfaceControl surfaceControlBuild;
        TvPipTransition tvPipTransition = this;
        SurfaceControl.Transaction transaction3 = transaction;
        SurfaceControl.Transaction transaction4 = transaction2;
        Transitions.TransitionFinishCallback transitionFinishCallback2 = transitionFinishCallback;
        TransitionInfo.Change change = null;
        if (tvPipTransition.isCloseTransition(transitionInfo)) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 4071087536451762865L, 0L, TAG);
            }
            tvPipTransition.cancelAnimations();
            tvPipTransition.startCloseAnimation(transitionInfo, transaction3, transaction4, transitionFinishCallback2);
            tvPipTransition.mCurrentPipTaskToken = null;
            return true;
        }
        if (!iBinder.equals(tvPipTransition.mPendingExitTransition)) {
            if (tvPipTransition.isEnteringPip(transitionInfo)) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                    ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -7615891863949330343L, 0L, TAG);
                }
                for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
                    TransitionInfo.Change change2 = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
                    if (change2.getTaskInfo() != null && change2.getTaskInfo().getWindowingMode() == 2) {
                        change = change2;
                    }
                }
                if (change != null) {
                    for (int iM2 = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM2 >= 0; iM2--) {
                        TransitionInfo.Change change3 = (TransitionInfo.Change) transitionInfo.getChanges().get(iM2);
                        if (change3 != change && TransitionUtil.isOpeningType(change3.getMode())) {
                            SurfaceControl leash2 = change3.getLeash();
                            transaction3.show(leash2).setAlpha(leash2, 1.0f);
                        }
                    }
                    tvPipTransition.cancelAnimations();
                    tvPipTransition.startEnterAnimation(change, transaction3, transaction4, transitionFinishCallback2);
                    return true;
                }
                Path$$ExternalSyntheticBUOutline0.m$1("Trying to start PiP animation without a pipparticipant");
            }
            return false;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 2023296082688095208L, 0L, TAG);
        }
        TransitionInfo.Change changeFindCurrentPipTaskChange = tvPipTransition.findCurrentPipTaskChange(transitionInfo);
        tvPipTransition.mPendingExitTransition = null;
        ActivityManager.RunningTaskInfo taskInfo = changeFindCurrentPipTaskChange != null ? changeFindCurrentPipTaskChange.getTaskInfo() : tvPipTransition.mPipOrganizer.getTaskInfo();
        if (taskInfo == null) {
            a$$ExternalSyntheticBUOutline0.m("Cannot find the pip task for exit-pip transition.");
            return false;
        }
        int type = transitionInfo.getType();
        if (type == 4) {
            tvPipTransition = this;
            transaction3 = transaction;
            transaction4 = transaction2;
            transitionFinishCallback2 = transitionFinishCallback;
        } else {
            if (type == 1001) {
                if (tvPipTransition.mCurrentPipTaskToken != null) {
                    if (changeFindCurrentPipTaskChange == null) {
                        for (int iM3 = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM3 >= 0; iM3--) {
                            TransitionInfo.Change change4 = (TransitionInfo.Change) transitionInfo.getChanges().get(iM3);
                            if (tvPipTransition.mCurrentPipTaskToken.equals(change4.getLastParent())) {
                                leash = change4.getLeash();
                                changeFindCurrentPipTaskChange = change4;
                                break;
                            }
                        }
                    }
                    tvPipTransition.mCurrentPipTaskToken = null;
                    return true;
                }
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                    ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -4685619937540426989L, 0L, TAG);
                }
                leash = null;
                if (changeFindCurrentPipTaskChange == null) {
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                        ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 5795356515080417786L, 0L, TAG);
                    }
                    tvPipTransition.removePipImmediately(transitionInfo, taskInfo, transaction3, transaction4, transitionFinishCallback2);
                    return true;
                }
                TransitionInfo.Root rootFor = TransitionUtil.getRootFor(changeFindCurrentPipTaskChange, transitionInfo);
                if (leash != null) {
                    SurfaceControl leash3 = changeFindCurrentPipTaskChange.getLeash();
                    surfaceControlBuild = new SurfaceControl.Builder().setName(leash + "_pip-leash").setContainerLayer().setHidden(false).setParent(rootFor.getLeash()).setCallsite("TvPipTransition.startAnimation").build();
                    transaction3.reparent(leash3, surfaceControlBuild);
                    Point endRelOffset = changeFindCurrentPipTaskChange.getEndRelOffset();
                    transaction3.setPosition(leash, (float) endRelOffset.x, (float) endRelOffset.y);
                } else {
                    SurfaceControl leash4 = changeFindCurrentPipTaskChange.getLeash();
                    transaction3.reparent(leash4, rootFor.getLeash());
                    surfaceControlBuild = leash4;
                }
                transaction3.setLayer(surfaceControlBuild, Integer.MAX_VALUE);
                Rect bounds = tvPipTransition.mPipBoundsState.getBounds();
                Rect rect = new Rect(changeFindCurrentPipTaskChange.getEndAbsBounds());
                tvPipTransition.cancelAnimations();
                tvPipTransition.startExitAnimation(taskInfo, surfaceControlBuild, bounds, rect, transaction, transaction2, transitionFinishCallback);
                tvPipTransition = this;
                tvPipTransition.mCurrentPipTaskToken = null;
                return true;
            }
            if (type != 1003) {
                return false;
            }
        }
        tvPipTransition.removePipImmediately(transitionInfo, taskInfo, transaction3, transaction4, transitionFinishCallback2);
        tvPipTransition.mCurrentPipTaskToken = null;
        return true;
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public void startEnterAnimation(TransitionInfo.Change change, final SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, final Transitions.TransitionFinishCallback transitionFinishCallback) {
        this.mCurrentPipTaskToken = change.getContainer();
        final ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        final SurfaceControl leash = change.getLeash();
        this.mTvPipMenuController.attach(leash);
        setBoundsStateForEntry(taskInfo.topActivity, taskInfo.pictureInPictureParams, taskInfo.topActivityInfo);
        final Rect entryDestinationBoundsIgnoringKeepClearAreas = this.mPipBoundsAlgorithm.getEntryDestinationBoundsIgnoringKeepClearAreas();
        this.mPipBoundsState.setBounds(entryDestinationBoundsIgnoringKeepClearAreas);
        this.mTvPipMenuController.movePipMenu(null, entryDestinationBoundsIgnoringKeepClearAreas, 0.0f);
        final WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setWindowingMode(taskInfo.token, 2);
        windowContainerTransaction.setActivityWindowingMode(taskInfo.token, 2);
        windowContainerTransaction.setBounds(taskInfo.token, entryDestinationBoundsIgnoringKeepClearAreas);
        this.mSurfaceTransactionHelper.resetScale(transaction2, leash, entryDestinationBoundsIgnoringKeepClearAreas).cropAndPosition(transaction2, leash, entryDestinationBoundsIgnoringKeepClearAreas).shadow(transaction2, leash, false);
        Rect startAbsBounds = change.getStartAbsBounds();
        Rect rectScaledRect = scaledRect(startAbsBounds, ZOOM_ANIMATION_SCALE_FACTOR);
        ValueAnimator valueAnimatorCreateAnimator = createAnimator();
        valueAnimatorCreateAnimator.setInterpolator(TvPipInterpolators.EXIT);
        valueAnimatorCreateAnimator.setDuration(this.mEnterFadeOutDuration);
        valueAnimatorCreateAnimator.addUpdateListener(animationUpdateListener(leash).fadingOut().animateBounds(startAbsBounds, rectScaledRect, startAbsBounds));
        valueAnimatorCreateAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.pip.tv.TvPipTransition.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            @SuppressLint({"MissingPermission"})
            public void onAnimationEnd(Animator animator) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -6562456633709871910L, 0L, TvPipTransition.TAG);
                }
                SurfaceControl.Transaction transaction3 = TvPipTransition.this.mTransactionFactory.getTransaction();
                TvPipTransition.this.mSurfaceTransactionHelper.resetScale(transaction3, leash, entryDestinationBoundsIgnoringKeepClearAreas).cropAndPosition(transaction3, leash, entryDestinationBoundsIgnoringKeepClearAreas).shadow(transaction3, leash, false);
                ((PipTransitionController) TvPipTransition.this).mShellTaskOrganizer.applyTransaction(windowContainerTransaction);
                transaction3.apply();
            }
        });
        final ValueAnimator valueAnimatorCreateAnimator2 = createAnimator();
        valueAnimatorCreateAnimator2.setInterpolator(TvPipInterpolators.ENTER);
        valueAnimatorCreateAnimator2.setDuration(this.mEnterFadeInDuration);
        valueAnimatorCreateAnimator2.addUpdateListener(animationUpdateListener(leash).fadingIn().withMenu().atBounds(entryDestinationBoundsIgnoringKeepClearAreas));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(valueAnimatorCreateAnimator2).after(500L).after(valueAnimatorCreateAnimator);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.pip.tv.TvPipTransition.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -5597157904171516685L, 0L, TvPipTransition.TAG);
                }
                valueAnimatorCreateAnimator2.setCurrentFraction(1.0f);
                TvPipTransition.this.sendOnPipTransitionCancelled(2);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -5826928725670217806L, 0L, TvPipTransition.TAG);
                }
                WindowContainerTransaction windowContainerTransaction2 = new WindowContainerTransaction();
                windowContainerTransaction2.setActivityWindowingMode(taskInfo.token, 0);
                windowContainerTransaction2.setBounds(taskInfo.token, entryDestinationBoundsIgnoringKeepClearAreas);
                transitionFinishCallback.onTransitionFinished(windowContainerTransaction2);
                TvPipTransition.this.mPipTransitionState.setTransitionState(4);
                TvPipTransition.this.sendOnPipTransitionFinished(2);
                TvPipTransition.this.mCurrentAnimator = null;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -4373676582383109123L, 0L, TvPipTransition.TAG);
                }
                transaction.apply();
                TvPipTransition.this.mPipTransitionState.setTransitionState(3);
                TvPipTransition.this.sendOnPipTransitionStarted(2);
            }
        });
        animatorSet.start();
        this.mCurrentAnimator = animatorSet;
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public void startExitTransition(int i, WindowContainerTransaction windowContainerTransaction, Rect rect) {
        cancelAnimations();
        this.mPendingExitTransition = this.mTransitions.startTransition(i, windowContainerTransaction, this);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class TvPipTransitionAnimatorUpdateListener implements ValueAnimator.AnimatorUpdateListener {
        private Rect mEndBounds;
        private final SurfaceControl mLeash;
        private boolean mShowMenu;
        private Rect mStartBounds;
        private final PipSurfaceTransactionHelper mSurfaceTransactionHelper;
        private final SurfaceControl.Transaction mTransaction;
        private final TvPipMenuController mTvPipMenuController;
        private Rect mWindowContainerBounds;
        private final RectF mTmpRectF = new RectF();
        private final Rect mTmpRect = new Rect();
        private float mStartAlpha = -1.0f;
        private float mEndAlpha = -1.0f;

        public TvPipTransitionAnimatorUpdateListener(SurfaceControl surfaceControl, TvPipMenuController tvPipMenuController, SurfaceControl.Transaction transaction, PipSurfaceTransactionHelper pipSurfaceTransactionHelper) {
            this.mLeash = surfaceControl;
            this.mTvPipMenuController = tvPipMenuController;
            this.mTransaction = transaction;
            this.mSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        }

        private void applyAnimatedValue(float f, RectF rectF) {
            Trace.beginSection("applyAnimatedValue");
            SurfaceControl.Transaction transaction = this.mTransaction;
            Trace.beginSection("leash scale and alpha");
            if (f != -1.0f) {
                this.mSurfaceTransactionHelper.alpha(transaction, this.mLeash, f);
            }
            if (rectF != null) {
                this.mSurfaceTransactionHelper.scale(transaction, this.mLeash, this.mWindowContainerBounds, rectF);
            }
            this.mSurfaceTransactionHelper.shadow(transaction, this.mLeash, false);
            transaction.show(this.mLeash);
            Trace.endSection();
            if (this.mShowMenu) {
                Trace.beginSection("movePipMenu");
                if (rectF != null) {
                    this.mTmpRect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                    this.mTvPipMenuController.movePipMenu(transaction, this.mTmpRect, f);
                } else {
                    this.mTvPipMenuController.movePipMenu(transaction, null, f);
                }
                Trace.endSection();
            } else {
                this.mTvPipMenuController.movePipMenu(transaction, null, 0.0f);
            }
            transaction.apply();
            Trace.endSection();
        }

        private void lerp(Rect rect, Rect rect2, float f, RectF rectF) {
            float f2 = 1.0f - f;
            rectF.set((rect2.left * f) + (rect.left * f2), (rect2.top * f) + (rect.top * f2), (rect2.right * f) + (rect.right * f2), (rect2.bottom * f) + (rect.bottom * f2));
        }

        public TvPipTransitionAnimatorUpdateListener animateAlpha(float f, float f2) {
            this.mStartAlpha = f;
            this.mEndAlpha = f2;
            return this;
        }

        public TvPipTransitionAnimatorUpdateListener animateBounds(Rect rect, Rect rect2, Rect rect3) {
            this.mStartBounds = rect;
            this.mEndBounds = rect2;
            this.mWindowContainerBounds = rect3;
            return this;
        }

        public TvPipTransitionAnimatorUpdateListener atBounds(Rect rect) {
            return animateBounds(rect, rect, rect);
        }

        public TvPipTransitionAnimatorUpdateListener fadingIn() {
            return animateAlpha(0.0f, 1.0f);
        }

        public TvPipTransitionAnimatorUpdateListener fadingOut() {
            return animateAlpha(1.0f, 0.0f);
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            Rect rect;
            float animatedFraction = valueAnimator.getAnimatedFraction();
            float fLerp = lerp(this.mStartAlpha, this.mEndAlpha, animatedFraction);
            Rect rect2 = this.mStartBounds;
            if (rect2 == null || (rect = this.mEndBounds) == null) {
                applyAnimatedValue(fLerp, null);
            } else {
                lerp(rect2, rect, animatedFraction, this.mTmpRectF);
                applyAnimatedValue(fLerp, this.mTmpRectF);
            }
        }

        public TvPipTransitionAnimatorUpdateListener withMenu() {
            this.mShowMenu = true;
            return this;
        }

        private float lerp(float f, float f2, float f3) {
            return (f2 * f3) + ((1.0f - f3) * f);
        }
    }

    private boolean isEnteringPip(TransitionInfo transitionInfo) {
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            if (isEnteringPip((TransitionInfo.Change) transitionInfo.getChanges().get(iM), transitionInfo.getType())) {
                return true;
            }
        }
        return false;
    }
}
