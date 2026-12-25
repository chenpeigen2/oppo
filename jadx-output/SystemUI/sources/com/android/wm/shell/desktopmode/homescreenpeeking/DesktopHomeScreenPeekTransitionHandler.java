package com.android.wm.shell.desktopmode.homescreenpeeking;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.graphics.Rect;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityTokenProvider;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.transition.Transitions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Supplier;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DesktopHomeScreenPeekTransitionHandler implements Transitions.TransitionHandler {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "DesktopHomeScreenPeekTransitionHandler";
    private final DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider;
    private final ShellExecutor mainExecutor;
    private Function0 onTransitionAnimationFinished;
    private final ShellController shellController;
    private final Supplier<SurfaceControl.Transaction> transactionSupplier;
    private final Transitions transitions;
    private final DesktopUserRepositories userRepositories;

    public DesktopHomeScreenPeekTransitionHandler(ShellExecutor shellExecutor, Transitions transitions, Supplier<SurfaceControl.Transaction> supplier, ShellController shellController, DesktopUserRepositories desktopUserRepositories, DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider) {
        this.mainExecutor = shellExecutor;
        this.transitions = transitions;
        this.transactionSupplier = supplier;
        this.shellController = shellController;
        this.userRepositories = desktopUserRepositories;
        this.desktopWallpaperActivityTokenProvider = desktopWallpaperActivityTokenProvider;
    }

    private final ValueAnimator createPeekAnimator(final SurfaceControl.Transaction transaction, final Transitions.TransitionFinishCallback transitionFinishCallback, final List<TransitionInfo.Change> list, final TransitionInfo.Change change, final TransitionInfo.Change change2, final boolean z) {
        final SurfaceControl.Transaction transaction2 = this.transactionSupplier.get();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.desktopmode.homescreenpeeking.DesktopHomeScreenPeekTransitionHandler$createPeekAnimator$1$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SurfaceControl leash;
                SurfaceControl leash2;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                List<TransitionInfo.Change> list2 = list;
                SurfaceControl.Transaction transaction3 = transaction2;
                for (TransitionInfo.Change change3 : list2) {
                    Rect startAbsBounds = change3.getStartAbsBounds();
                    Rect endAbsBounds = change3.getEndAbsBounds();
                    transaction3.setPosition(change3.getLeash(), ((endAbsBounds.left - r5) * animatedFraction) + startAbsBounds.left, startAbsBounds.top);
                }
                TransitionInfo.Change change4 = change;
                if (change4 != null && (leash2 = change4.getLeash()) != null) {
                    transaction2.setAlpha(leash2, z ? animatedFraction : 1.0f - animatedFraction);
                }
                TransitionInfo.Change change5 = change2;
                if (change5 != null && (leash = change5.getLeash()) != null) {
                    boolean z2 = z;
                    SurfaceControl.Transaction transaction4 = transaction2;
                    if (z2) {
                        animatedFraction = 1.0f - animatedFraction;
                    }
                    transaction4.setAlpha(leash, animatedFraction);
                }
                transaction2.apply();
            }
        });
        valueAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.android.wm.shell.desktopmode.homescreenpeeking.DesktopHomeScreenPeekTransitionHandler$createPeekAnimator$lambda$4$$inlined$addListener$default$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                Function0 function0 = this.this$0.onTransitionAnimationFinished;
                if (function0 != null) {
                    function0.invoke();
                }
                this.this$0.onTransitionAnimationFinished = null;
                transaction.apply();
                transitionFinishCallback.onTransitionFinished(null);
                ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "%s: startAnimation finished", new Object[]{"DesktopHomeScreenPeekTransitionHandler"});
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        return valueAnimatorOfFloat;
    }

    private final List<TransitionInfo.Change> getDesktopChanges(TransitionInfo transitionInfo) {
        List changes = transitionInfo.getChanges();
        ArrayList arrayList = new ArrayList();
        for (Object obj : changes) {
            ActivityManager.RunningTaskInfo taskInfo = ((TransitionInfo.Change) obj).getTaskInfo();
            Integer numValueOf = taskInfo != null ? Integer.valueOf(taskInfo.taskId) : null;
            if (numValueOf != null && this.userRepositories.getProfile(this.shellController.getCurrentUserId()).isActiveTask(numValueOf.intValue())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final TransitionInfo.Change getDesktopWallpaperActivityChange(TransitionInfo transitionInfo) {
        Object obj;
        Iterator it = transitionInfo.getChanges().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            ActivityManager.RunningTaskInfo taskInfo = ((TransitionInfo.Change) next).getTaskInfo();
            if (Intrinsics.areEqual(taskInfo != null ? taskInfo.token : null, this.desktopWallpaperActivityTokenProvider.getToken(getDisplayId()))) {
                obj = next;
                break;
            }
        }
        return (TransitionInfo.Change) obj;
    }

    private final TransitionInfo.Change getHomeChange(TransitionInfo transitionInfo) {
        Object next;
        Iterator it = transitionInfo.getChanges().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ActivityManager.RunningTaskInfo taskInfo = ((TransitionInfo.Change) next).getTaskInfo();
            if (taskInfo != null && taskInfo.getActivityType() == 2) {
                break;
            }
        }
        return (TransitionInfo.Change) next;
    }

    private final boolean isChangePeekingHomeScreen(TransitionInfo.Change change) {
        if (change != null) {
            return change.getMode() == 1 || change.getMode() == 3;
        }
        return false;
    }

    private final void setStartAndFinishTransactionValues(SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, List<TransitionInfo.Change> list, TransitionInfo.Change change, TransitionInfo.Change change2, boolean z) {
        SurfaceControl leash;
        SurfaceControl leash2;
        for (TransitionInfo.Change change3 : list) {
            Rect startAbsBounds = change3.getStartAbsBounds();
            Rect endAbsBounds = change3.getEndAbsBounds();
            transaction.setPosition(change3.getLeash(), startAbsBounds.left, startAbsBounds.top);
            transaction2.setPosition(change3.getLeash(), endAbsBounds.left, endAbsBounds.top);
        }
        if (change2 != null && (leash2 = change2.getLeash()) != null) {
            float f = z ? 1.0f : 0.0f;
            transaction.setAlpha(leash2, f);
            transaction2.setAlpha(leash2, 1.0f - f);
        }
        if (change == null || (leash = change.getLeash()) == null) {
            return;
        }
        if (!z) {
            leash = null;
        }
        if (leash != null) {
            transaction.setAlpha(leash, 0.0f);
            transaction2.setAlpha(leash, 1.0f);
        }
    }

    public static /* synthetic */ void startTransition$default(DesktopHomeScreenPeekTransitionHandler desktopHomeScreenPeekTransitionHandler, WindowContainerTransaction windowContainerTransaction, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        desktopHomeScreenPeekTransitionHandler.startTransition(windowContainerTransaction, function0);
    }

    public final int getDisplayId() {
        return 0;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    @Deprecated
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        ProtoLog.v(shellProtoLogGroup, "%s: startAnimation", new Object[]{TAG});
        List<TransitionInfo.Change> desktopChanges = getDesktopChanges(transitionInfo);
        if (desktopChanges.isEmpty()) {
            ProtoLog.w(shellProtoLogGroup, "%s: Not animating transition, as no desktop TransitionInfo.Change exist.", new Object[]{TAG});
            return false;
        }
        TransitionInfo.Change homeChange = getHomeChange(transitionInfo);
        boolean zIsChangePeekingHomeScreen = isChangePeekingHomeScreen(homeChange);
        TransitionInfo.Change desktopWallpaperActivityChange = getDesktopWallpaperActivityChange(transitionInfo);
        final ValueAnimator valueAnimatorCreatePeekAnimator = createPeekAnimator(transaction2, transitionFinishCallback, desktopChanges, homeChange, desktopWallpaperActivityChange, zIsChangePeekingHomeScreen);
        setStartAndFinishTransactionValues(transaction, transaction2, desktopChanges, homeChange, desktopWallpaperActivityChange, zIsChangePeekingHomeScreen);
        transaction.apply();
        this.mainExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.homescreenpeeking.DesktopHomeScreenPeekTransitionHandler.startAnimation.1
            @Override // java.lang.Runnable
            public final void run() {
                valueAnimatorCreatePeekAnimator.start();
            }
        });
        return true;
    }

    public final void startTransition(WindowContainerTransaction windowContainerTransaction, Function0 function0) {
        this.onTransitionAnimationFinished = function0;
        this.transitions.startTransition(6, windowContainerTransaction, this);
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
