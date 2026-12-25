package com.android.wm.shell.packageupdate;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.view.Choreographer;
import android.view.SurfaceControl;
import android.window.ActivityTransitionInfo;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.suppliers.TransactionSupplier;
import com.android.wm.shell.keyguard.KeyguardTransitionHandler;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.R;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PackageUpdateTransitionHandler implements Transitions.TransitionHandler {
    public static final Companion Companion = new Companion(null);
    public static final long FADE_IN_DURATION = 200;
    public static final long FADE_OUT_DURATION = 150;
    private final ShellExecutor animExecutor;
    private final Context context;
    private final float cornerRadius;
    private final Map<IBinder, Set<Integer>> expectedTaskIdsByTransition = new LinkedHashMap();
    private final InteractionJankMonitor interactionJankMonitor;
    private final ShellExecutor mainExecutor;
    private final Handler shellMainHandler;
    private final TransactionSupplier transactionProvider;

    public PackageUpdateTransitionHandler(TransactionSupplier transactionSupplier, Context context, ShellExecutor shellExecutor, ShellExecutor shellExecutor2, Handler handler, InteractionJankMonitor interactionJankMonitor) {
        this.transactionProvider = transactionSupplier;
        this.context = context;
        this.animExecutor = shellExecutor;
        this.mainExecutor = shellExecutor2;
        this.shellMainHandler = handler;
        this.interactionJankMonitor = interactionJankMonitor;
        this.cornerRadius = context.getResources().getDimensionPixelSize(R.dimen.desktop_windowing_freeform_rounded_corner_radius);
    }

    private final ValueAnimator createFadeInAnimator(final UpdateChanges updateChanges) {
        final SurfaceControl.Transaction transaction = this.transactionProvider.get();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.packageupdate.PackageUpdateTransitionHandler$createFadeInAnimator$1$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                List<TransitionInfo.Change> openingChanges = updateChanges.getOpeningChanges();
                SurfaceControl.Transaction transaction2 = transaction;
                Iterator<T> it = openingChanges.iterator();
                while (it.hasNext()) {
                    transaction2.setAlpha(((TransitionInfo.Change) it.next()).getLeash(), ((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                transaction.setFrameTimeline(Choreographer.getInstance().getVsyncId()).apply();
            }
        });
        return valueAnimatorOfFloat;
    }

    private final ValueAnimator createFadeOutAnimator(final UpdateChanges updateChanges) {
        final SurfaceControl.Transaction transaction = this.transactionProvider.get();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(150L);
        valueAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.packageupdate.PackageUpdateTransitionHandler$createFadeOutAnimator$1$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                List<TransitionInfo.Change> closingChanges = updateChanges.getClosingChanges();
                SurfaceControl.Transaction transaction2 = transaction;
                Iterator<T> it = closingChanges.iterator();
                while (it.hasNext()) {
                    transaction2.setAlpha(((TransitionInfo.Change) it.next()).getLeash(), ((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                transaction.setFrameTimeline(Choreographer.getInstance().getVsyncId()).apply();
            }
        });
        return valueAnimatorOfFloat;
    }

    private final Integer getTaskId(TransitionInfo.Change change) {
        int taskId;
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if (taskInfo != null) {
            taskId = taskInfo.taskId;
        } else {
            ActivityTransitionInfo activityTransitionInfo = change.getActivityTransitionInfo();
            if (activityTransitionInfo == null) {
                return null;
            }
            taskId = activityTransitionInfo.getTaskId();
        }
        return Integer.valueOf(taskId);
    }

    private final UpdateChanges getUpdateChanges(TransitionInfo transitionInfo, Set<Integer> set) {
        List changes = transitionInfo.getChanges();
        ArrayList arrayList = new ArrayList();
        for (Object obj : changes) {
            TransitionInfo.Change change = (TransitionInfo.Change) obj;
            if (TransitionUtil.isOpeningType(change.getMode()) || TransitionUtil.isClosingType(change.getMode())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            Integer taskId = getTaskId((TransitionInfo.Change) obj2);
            if (taskId != null) {
                arrayList2.add(taskId);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            if (!set.contains(Integer.valueOf(((Number) obj3).intValue()))) {
                arrayList3.add(obj3);
            }
        }
        Set set2 = CollectionsKt___CollectionsKt.toSet(arrayList3);
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size3) {
                    break;
                }
                Object obj4 = arrayList2.get(i4);
                i4++;
                if (set.contains(Integer.valueOf(((Number) obj4).intValue()))) {
                    if (set2.isEmpty()) {
                        ArrayList arrayList4 = new ArrayList();
                        int size4 = arrayList.size();
                        int i5 = 0;
                        while (i5 < size4) {
                            Object obj5 = arrayList.get(i5);
                            i5++;
                            TransitionInfo.Change change2 = (TransitionInfo.Change) obj5;
                            if (TransitionUtil.isOpeningType(change2.getMode()) && CollectionsKt___CollectionsKt.contains(set, getTaskId(change2))) {
                                arrayList4.add(obj5);
                            }
                        }
                        ArrayList arrayList5 = new ArrayList();
                        int size5 = arrayList.size();
                        while (i < size5) {
                            Object obj6 = arrayList.get(i);
                            i++;
                            TransitionInfo.Change change3 = (TransitionInfo.Change) obj6;
                            if (TransitionUtil.isClosingType(change3.getMode()) && CollectionsKt___CollectionsKt.contains(set, getTaskId(change3))) {
                                arrayList5.add(obj6);
                            }
                        }
                        return new UpdateChanges(arrayList5, arrayList4, arrayList4.size());
                    }
                }
            }
        }
        ProtoLog.w(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, "PackageUpdateTransitionHandler: skip transition, expectedTasks=%s, actualTasks=%s", new Object[]{set, arrayList2});
        return null;
    }

    private final void setUpInitialSurfaces(UpdateChanges updateChanges, SurfaceControl.Transaction transaction) {
        boolean z = updateChanges.getTotalTasks() > 1;
        for (TransitionInfo.Change change : updateChanges.getOpeningChanges()) {
            transaction.setAlpha(change.getLeash(), 0.0f);
            if (z) {
                transaction.setWindowCrop(change.getLeash(), change.getEndAbsBounds().width(), change.getEndAbsBounds().height());
                transaction.setCornerRadius(change.getLeash(), this.cornerRadius);
                transaction.setPosition(change.getLeash(), change.getEndAbsBounds().left, change.getEndAbsBounds().top);
            } else {
                transaction.setPosition(change.getLeash(), 0.0f, 0.0f);
            }
        }
        for (TransitionInfo.Change change2 : updateChanges.getClosingChanges()) {
            transaction.setAlpha(change2.getLeash(), 1.0f);
            if (z) {
                transaction.setWindowCrop(change2.getLeash(), change2.getEndAbsBounds().width(), change2.getEndAbsBounds().height());
                transaction.setCornerRadius(change2.getLeash(), this.cornerRadius);
            }
        }
        transaction.setFrameTimeline(Choreographer.getInstance().getVsyncId());
        transaction.apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startAnimation$lambda$3(SurfaceControl.Transaction transaction, final PackageUpdateTransitionHandler packageUpdateTransitionHandler, UpdateChanges updateChanges, final Transitions.TransitionFinishCallback transitionFinishCallback, Animator animator) {
        Iterator<T> it = updateChanges.getOpeningChanges().iterator();
        while (it.hasNext()) {
            transaction.setAlpha(((TransitionInfo.Change) it.next()).getLeash(), 1.0f);
        }
        Iterator<T> it2 = updateChanges.getClosingChanges().iterator();
        while (it2.hasNext()) {
            transaction.setAlpha(((TransitionInfo.Change) it2.next()).getLeash(), 0.0f);
        }
        packageUpdateTransitionHandler.mainExecutor.execute(new Runnable() { // from class: com.android.wm.shell.packageupdate.PackageUpdateTransitionHandler$startAnimation$onAnimationEnd$1$2
            @Override // java.lang.Runnable
            public final void run() {
                transitionFinishCallback.onTransitionFinished(null);
                packageUpdateTransitionHandler.interactionJankMonitor.end(165);
            }
        });
        return Unit.INSTANCE;
    }

    private final void startJankInstrumentation(UpdateChanges updateChanges) {
        String str;
        if (updateChanges.getOpeningChanges().isEmpty()) {
            return;
        }
        TransitionInfo.Change change = updateChanges.getOpeningChanges().get(0);
        SurfaceControl leash = change.getLeash();
        if (PackageUpdateActivity.Companion.isPackageUpdateActivityComponent(change.getActivityComponent())) {
            str = "Opening";
        } else {
            TransitionInfo.Change change2 = (TransitionInfo.Change) CollectionsKt___CollectionsKt.firstOrNull((List) updateChanges.getClosingChanges());
            if (change2 == null) {
                return;
            }
            leash = change2.getLeash();
            str = "Closing";
        }
        this.interactionJankMonitor.begin(leash, this.context, this.shellMainHandler, 165, str);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
        this.expectedTaskIdsByTransition.remove(iBinder);
    }

    public final void registerExpectedTaskIds(IBinder iBinder, Set<Integer> set) {
        this.expectedTaskIdsByTransition.put(iBinder, CollectionsKt___CollectionsKt.toSet(set));
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        Set<Integer> setRemove = this.expectedTaskIdsByTransition.remove(iBinder);
        if (KeyguardTransitionHandler.isKeyguardAppearing(transitionInfo)) {
            ProtoLog.d(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, "PackageUpdateTransitionHandler: skip animation for keyguard/AOD appearing, flags=0x%s", new Object[]{Integer.toHexString(transitionInfo.getFlags())});
            return false;
        }
        if (setRemove == null || setRemove.isEmpty()) {
            ProtoLog.w(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, "PackageUpdateTransitionHandler: skip transition without expected tasks", new Object[0]);
            return false;
        }
        UpdateChanges updateChanges = getUpdateChanges(transitionInfo, setRemove);
        if (updateChanges == null) {
            return false;
        }
        if (updateChanges.getTotalTasks() == 0) {
            transaction.apply();
            transitionFinishCallback.onTransitionFinished(null);
            return true;
        }
        startJankInstrumentation(updateChanges);
        setUpInitialSurfaces(updateChanges, transaction);
        final ValueAnimator valueAnimatorCreateFadeInAnimator = createFadeInAnimator(updateChanges);
        final ValueAnimator valueAnimatorCreateFadeOutAnimator = createFadeOutAnimator(updateChanges);
        final PackageUpdateTransitionHandler$$ExternalSyntheticLambda0 packageUpdateTransitionHandler$$ExternalSyntheticLambda0 = new PackageUpdateTransitionHandler$$ExternalSyntheticLambda0();
        packageUpdateTransitionHandler$$ExternalSyntheticLambda0.f$0 = transaction2;
        packageUpdateTransitionHandler$$ExternalSyntheticLambda0.f$1 = this;
        packageUpdateTransitionHandler$$ExternalSyntheticLambda0.f$2 = updateChanges;
        packageUpdateTransitionHandler$$ExternalSyntheticLambda0.f$3 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        this.animExecutor.execute(new Runnable() { // from class: com.android.wm.shell.packageupdate.PackageUpdateTransitionHandler.startAnimation.1
            @Override // java.lang.Runnable
            public final void run() {
                AnimatorSet animatorSet = new AnimatorSet();
                ValueAnimator valueAnimator = valueAnimatorCreateFadeInAnimator;
                ValueAnimator valueAnimator2 = valueAnimatorCreateFadeOutAnimator;
                final Function1 function1 = packageUpdateTransitionHandler$$ExternalSyntheticLambda0;
                animatorSet.playTogether(valueAnimator, valueAnimator2);
                animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.android.wm.shell.packageupdate.PackageUpdateTransitionHandler$startAnimation$1$run$lambda$0$$inlined$addListener$default$1
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        function1.invoke(animator);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                    }
                });
                animatorSet.start();
            }
        });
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

    private final UpdateChanges getUpdateChanges(TransitionInfo transitionInfo) {
        List changes = transitionInfo.getChanges();
        ArrayList arrayList = new ArrayList();
        for (Object obj : changes) {
            if (TransitionUtil.isOpeningType(((TransitionInfo.Change) obj).getMode())) {
                arrayList.add(obj);
            }
        }
        List changes2 = transitionInfo.getChanges();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : changes2) {
            if (TransitionUtil.isClosingType(((TransitionInfo.Change) obj2).getMode())) {
                arrayList2.add(obj2);
            }
        }
        return new UpdateChanges(arrayList2, arrayList, arrayList.size());
    }
}
