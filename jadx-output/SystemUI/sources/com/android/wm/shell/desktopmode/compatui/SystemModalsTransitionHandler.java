package com.android.wm.shell.desktopmode.compatui;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.os.IBinder;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.policy.DesktopModeCompatPolicy;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.DesktopWallpaperActivity;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SpreadBuilder;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SystemModalsTransitionHandler implements Transitions.TransitionHandler {
    public static final Companion Companion = new Companion(null);
    private static final long LAUNCH_ANIM_ALPHA_DURATION_MS = 150;
    private static final String TAG = "SystemModalsTransitionHandler";
    private final ShellExecutor animExecutor;
    private final Context context;
    private final DesktopModeCompatPolicy desktopModeCompatPolicy;
    private final DesktopUserRepositories desktopUserRepositories;
    private final ShellExecutor mainExecutor;
    private final ShellInit shellInit;
    private final Set<Integer> showingSystemModalsIds = new LinkedHashSet();
    private final Transitions transitions;

    public SystemModalsTransitionHandler(Context context, ShellExecutor shellExecutor, ShellExecutor shellExecutor2, ShellInit shellInit, Transitions transitions, DesktopUserRepositories desktopUserRepositories, DesktopModeCompatPolicy desktopModeCompatPolicy) {
        this.context = context;
        this.mainExecutor = shellExecutor;
        this.animExecutor = shellExecutor2;
        this.shellInit = shellInit;
        this.transitions = transitions;
        this.desktopUserRepositories = desktopUserRepositories;
        this.desktopModeCompatPolicy = desktopModeCompatPolicy;
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.desktopmode.compatui.SystemModalsTransitionHandler.1
            @Override // java.lang.Runnable
            public final void run() {
                SystemModalsTransitionHandler.this.transitions.addHandler(SystemModalsTransitionHandler.this);
            }
        }, this);
    }

    private final ValueAnimator createAlphaAnimator(final SurfaceControl.Transaction transaction, final SurfaceControl surfaceControl, float f, float f2) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.setDuration(150L);
        valueAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.desktopmode.compatui.SystemModalsTransitionHandler$createAlphaAnimator$1$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                transaction.setAlpha(surfaceControl, ((Float) valueAnimator.getAnimatedValue()).floatValue()).apply();
            }
        });
        return valueAnimatorOfFloat;
    }

    private final TransitionInfo.Change getClosingSystemModal(TransitionInfo transitionInfo) {
        Object next;
        ActivityManager.RunningTaskInfo taskInfo;
        Iterator it = transitionInfo.getChanges().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            TransitionInfo.Change change = (TransitionInfo.Change) next;
            if (TransitionUtil.isClosingMode(change.getMode()) && (taskInfo = change.getTaskInfo()) != null && (isSystemModal(taskInfo) || this.showingSystemModalsIds.contains(Integer.valueOf(taskInfo.taskId)))) {
                break;
            }
        }
        return (TransitionInfo.Change) next;
    }

    private final TransitionInfo.Change getLaunchingSystemModal(TransitionInfo transitionInfo) {
        Object next;
        ActivityManager.RunningTaskInfo taskInfo;
        Iterator it = transitionInfo.getChanges().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            TransitionInfo.Change change = (TransitionInfo.Change) next;
            boolean zIsSystemModal = false;
            if (TransitionUtil.isOpeningMode(change.getMode()) && (taskInfo = change.getTaskInfo()) != null) {
                zIsSystemModal = isSystemModal(taskInfo);
            }
            if (zIsSystemModal) {
                break;
            }
        }
        return (TransitionInfo.Change) next;
    }

    private final boolean isDesktopModeShowing(int i) {
        return this.desktopUserRepositories.getCurrent().isAnyDeskActive(i);
    }

    private final boolean isSystemModal(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return !DesktopWallpaperActivity.Companion.isWallpaperTask(runningTaskInfo) && this.desktopModeCompatPolicy.isTopActivityExemptFromDesktopWindowing(runningTaskInfo);
    }

    private final void logV(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.v(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public final void animateSystemModal(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, final Transitions.TransitionFinishCallback transitionFinishCallback, boolean z) {
        float f = z ? 0.0f : 1.0f;
        final ValueAnimator valueAnimatorCreateAlphaAnimator = createAlphaAnimator(new SurfaceControl.Transaction(), surfaceControl, f, z ? 1.0f : 0.0f);
        valueAnimatorCreateAlphaAnimator.addListener(new Animator.AnimatorListener() { // from class: com.android.wm.shell.desktopmode.compatui.SystemModalsTransitionHandler$animateSystemModal$$inlined$addListener$default$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ShellExecutor shellExecutor = this.this$0.mainExecutor;
                final Transitions.TransitionFinishCallback transitionFinishCallback2 = transitionFinishCallback;
                shellExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.compatui.SystemModalsTransitionHandler$animateSystemModal$1$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        transitionFinishCallback2.onTransitionFinished(null);
                    }
                });
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        if (z) {
            transaction2.show(surfaceControl);
        } else {
            transaction2.hide(surfaceControl);
        }
        transaction.setAlpha(surfaceControl, f);
        transaction.apply();
        this.animExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.compatui.SystemModalsTransitionHandler.animateSystemModal.2
            @Override // java.lang.Runnable
            public final void run() {
                valueAnimatorCreateAlphaAnimator.start();
            }
        });
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        TransitionInfo.Change closingSystemModal;
        if (!isDesktopModeShowing(0)) {
            return false;
        }
        if (TransitionUtil.isOpeningType(transitionInfo.getType())) {
            TransitionInfo.Change launchingSystemModal = getLaunchingSystemModal(transitionInfo);
            if (launchingSystemModal == null) {
                return false;
            }
            ActivityManager.RunningTaskInfo taskInfo = launchingSystemModal.getTaskInfo();
            if (taskInfo == null) {
                Path$$ExternalSyntheticBUOutline0.m("Required value was null.");
                return false;
            }
            logV("Animating system modal launch: taskId=%d", Integer.valueOf(taskInfo.taskId));
            this.showingSystemModalsIds.add(Integer.valueOf(taskInfo.taskId));
            animateSystemModal(launchingSystemModal.getLeash(), transaction, transaction2, transitionFinishCallback, true);
            return true;
        }
        if (!TransitionUtil.isClosingType(transitionInfo.getType()) || (closingSystemModal = getClosingSystemModal(transitionInfo)) == null) {
            return false;
        }
        ActivityManager.RunningTaskInfo taskInfo2 = closingSystemModal.getTaskInfo();
        if (taskInfo2 == null) {
            Path$$ExternalSyntheticBUOutline0.m("Required value was null.");
            return false;
        }
        logV("Animating system modal close: taskId=%d", Integer.valueOf(taskInfo2.taskId));
        this.showingSystemModalsIds.remove(Integer.valueOf(taskInfo2.taskId));
        animateSystemModal(closingSystemModal.getLeash(), transaction, transaction2, transitionFinishCallback, false);
        return true;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
