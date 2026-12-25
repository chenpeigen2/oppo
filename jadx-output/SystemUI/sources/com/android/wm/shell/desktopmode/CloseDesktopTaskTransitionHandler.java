package com.android.wm.shell.desktopmode;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.RectEvaluator;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.IBinder;
import android.view.Choreographer;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.transition.Transitions;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CloseDesktopTaskTransitionHandler implements Transitions.TransitionHandler {

    @Deprecated
    public static final long CLOSE_ANIM_DURATION_ALPHA = 100;

    @Deprecated
    public static final long CLOSE_ANIM_DURATION_BOUNDS = 200;

    @Deprecated
    public static final float CLOSE_ANIM_OFFSET_Y = 36.0f;

    @Deprecated
    public static final float CLOSE_ANIM_SCALE = 0.95f;
    private static final Companion Companion = new Companion(null);
    private final ShellExecutor animExecutor;
    private final Handler animHandler;
    private final Context context;
    private final InteractionJankMonitor interactionJankMonitor;
    private final ShellExecutor mainExecutor;
    private final Map<IBinder, List<Animator>> runningAnimations;
    private final Supplier<SurfaceControl.Transaction> transactionSupplier;

    public CloseDesktopTaskTransitionHandler(Context context, ShellExecutor shellExecutor, ShellExecutor shellExecutor2, Supplier<SurfaceControl.Transaction> supplier, Handler handler) {
        this.context = context;
        this.mainExecutor = shellExecutor;
        this.animExecutor = shellExecutor2;
        this.transactionSupplier = supplier;
        this.animHandler = handler;
        this.runningAnimations = new LinkedHashMap();
        this.interactionJankMonitor = InteractionJankMonitor.getInstance();
    }

    private final Animator createAlphaCloseAnimation(final TransitionInfo.Change change) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(100L);
        valueAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.desktopmode.CloseDesktopTaskTransitionHandler$createAlphaCloseAnimation$1$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ((SurfaceControl.Transaction) this.this$0.transactionSupplier.get()).setAlpha(change.getLeash(), ((Float) valueAnimator.getAnimatedValue()).floatValue()).apply();
            }
        });
        return valueAnimatorOfFloat;
    }

    private final Animator createBoundsCloseAnimation(final TransitionInfo.Change change) {
        Rect startAbsBounds = change.getStartAbsBounds();
        Rect rect = new Rect(startAbsBounds);
        rect.inset((int) ((startAbsBounds.width() * 0.050000012f) / 2.0f), (int) ((startAbsBounds.height() * 0.050000012f) / 2.0f));
        rect.offset(0, (int) RowView$$ExternalSyntheticOutline0.m(this.context, 1, 36.0f));
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new RectEvaluator(), startAbsBounds, rect);
        valueAnimatorOfObject.setDuration(200L);
        valueAnimatorOfObject.setInterpolator(Interpolators.STANDARD_ACCELERATE);
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.desktopmode.CloseDesktopTaskTransitionHandler$createBoundsCloseAnimation$1$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                Rect rect2 = (Rect) valueAnimator.getAnimatedValue();
                float animatedFraction = 1.0f - (valueAnimator.getAnimatedFraction() * 0.050000012f);
                ((SurfaceControl.Transaction) this.this$0.transactionSupplier.get()).setPosition(change.getLeash(), rect2.left, rect2.top).setScale(change.getLeash(), animatedFraction, animatedFraction).setFrameTimeline(Choreographer.getInstance().getVsyncId()).apply();
            }
        });
        return valueAnimatorOfObject;
    }

    private final Animator createCloseAnimation(TransitionInfo.Change change, SurfaceControl.Transaction transaction, final Function1 function1) {
        transaction.hide(change.getLeash());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(createBoundsCloseAnimation(change), createAlphaCloseAnimation(change));
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.android.wm.shell.desktopmode.CloseDesktopTaskTransitionHandler$createCloseAnimation$lambda$4$$inlined$addListener$default$1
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
        return animatorSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startAnimation$lambda$0(final CloseDesktopTaskTransitionHandler closeDesktopTaskTransitionHandler, final List list, final IBinder iBinder, final Transitions.TransitionFinishCallback transitionFinishCallback, final Animator animator) {
        closeDesktopTaskTransitionHandler.mainExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.CloseDesktopTaskTransitionHandler$startAnimation$onAnimFinish$1$1
            @Override // java.lang.Runnable
            public final void run() {
                list.remove(animator);
                if (list.isEmpty()) {
                    closeDesktopTaskTransitionHandler.runningAnimations.remove(iBinder);
                    transitionFinishCallback.onTransitionFinished(null);
                    closeDesktopTaskTransitionHandler.interactionJankMonitor.end(AFConstants.ACTION_DEVICE_INTERNAL_CONNECT);
                }
            }
        });
        return Unit.INSTANCE;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        SurfaceControl leash;
        ActivityManager.RunningTaskInfo taskInfo;
        if (transitionInfo.getType() != 2) {
            return false;
        }
        final ArrayList arrayList = new ArrayList();
        CloseDesktopTaskTransitionHandler$$ExternalSyntheticLambda0 closeDesktopTaskTransitionHandler$$ExternalSyntheticLambda0 = new CloseDesktopTaskTransitionHandler$$ExternalSyntheticLambda0();
        closeDesktopTaskTransitionHandler$$ExternalSyntheticLambda0.f$0 = this;
        closeDesktopTaskTransitionHandler$$ExternalSyntheticLambda0.f$1 = arrayList;
        closeDesktopTaskTransitionHandler$$ExternalSyntheticLambda0.f$2 = iBinder;
        closeDesktopTaskTransitionHandler$$ExternalSyntheticLambda0.f$3 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        List changes = transitionInfo.getChanges();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : changes) {
            TransitionInfo.Change change = (TransitionInfo.Change) obj;
            if (change.getMode() == 2 && (taskInfo = change.getTaskInfo()) != null && taskInfo.getWindowingMode() == 5) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList2.get(i);
            i++;
            TransitionInfo.Change change2 = (TransitionInfo.Change) obj2;
            change2.getClass();
            arrayList3.add(createCloseAnimation(change2, transaction2, closeDesktopTaskTransitionHandler$$ExternalSyntheticLambda0));
        }
        CollectionsKt__MutableCollectionsKt.addAll(arrayList, arrayList3);
        if (arrayList.isEmpty()) {
            return false;
        }
        transaction.apply();
        this.runningAnimations.put(iBinder, arrayList);
        TransitionInfo.Change change3 = (TransitionInfo.Change) CollectionsKt___CollectionsKt.lastOrNull((List) arrayList2);
        if (change3 != null && (leash = change3.getLeash()) != null) {
            this.interactionJankMonitor.begin(leash, this.context, this.animHandler, AFConstants.ACTION_DEVICE_INTERNAL_CONNECT);
        }
        this.animExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.CloseDesktopTaskTransitionHandler.startAnimation.3
            @Override // java.lang.Runnable
            public final void run() {
                Iterator<T> it = arrayList.iterator();
                while (it.hasNext()) {
                    ((Animator) it.next()).start();
                }
            }
        });
        return true;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public CloseDesktopTaskTransitionHandler(Context context, ShellExecutor shellExecutor, ShellExecutor shellExecutor2, Handler handler) {
        this(context, shellExecutor, shellExecutor2, null, handler, 8, null);
    }

    public /* synthetic */ CloseDesktopTaskTransitionHandler(Context context, ShellExecutor shellExecutor, ShellExecutor shellExecutor2, Supplier supplier, Handler handler, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, shellExecutor, shellExecutor2, (i & 8) != 0 ? new Supplier() { // from class: com.android.wm.shell.desktopmode.CloseDesktopTaskTransitionHandler.1
            @Override // java.util.function.Supplier
            public final SurfaceControl.Transaction get() {
                return new SurfaceControl.Transaction();
            }
        } : supplier, handler);
    }
}
