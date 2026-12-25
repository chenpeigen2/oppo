package com.oplus.systemui.common.manager;

import android.animation.ValueAnimator;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardOrientationManager {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusKeyguardOrientationManager";
    private Job animationJob;
    private final CopyOnWriteArrayList<OrientationAnimationListener> callbacks;
    private final ConfigurationController configurationController;
    private final ConfigurationController.ConfigurationListener configurationListener;
    private final Context context;
    public int currentRotation;
    private final Lazy displayManager$delegate;
    private ValueAnimator fadeInAnimator;
    private final dagger.Lazy keyguardStateController;
    private final Lazy keyguardUpdateMonitor$delegate;
    private final KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback;
    private final CoroutineScope mainScope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OrientationAnimationListener {
        void onAppearAnimationCancel();

        void onAppearAnimationEnd();

        void onAppearAnimationProgress(float f);

        void onOrientationChangedStart(int i);
    }

    /* renamed from: $r8$lambda$8QWRL-Vz5fh_hY-72a9hYLSGpzg, reason: not valid java name */
    public static DisplayManager m10171$r8$lambda$8QWRLVz5fh_hY72a9hYLSGpzg(OplusKeyguardOrientationManager oplusKeyguardOrientationManager) {
        Object systemService = oplusKeyguardOrientationManager.context.getSystemService("display");
        if (systemService instanceof DisplayManager) {
            return (DisplayManager) systemService;
        }
        return null;
    }

    public OplusKeyguardOrientationManager(Context context, dagger.Lazy lazy, ConfigurationController configurationController) {
        this.context = context;
        this.keyguardStateController = lazy;
        this.configurationController = configurationController;
        OplusKeyguardOrientationManager$$ExternalSyntheticLambda0 oplusKeyguardOrientationManager$$ExternalSyntheticLambda0 = new OplusKeyguardOrientationManager$$ExternalSyntheticLambda0();
        oplusKeyguardOrientationManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.displayManager$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardOrientationManager$$ExternalSyntheticLambda0);
        this.keyguardUpdateMonitor$delegate = LazyKt__LazyJVMKt.lazy(new OplusKeyguardOrientationManager$$ExternalSyntheticLambda1());
        this.callbacks = new CopyOnWriteArrayList<>();
        this.mainScope = CoroutineScopeKt.MainScope();
        OplusKeyguardOrientationManager$configurationListener$1 oplusKeyguardOrientationManager$configurationListener$1 = new OplusKeyguardOrientationManager$configurationListener$1();
        oplusKeyguardOrientationManager$configurationListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configurationListener = oplusKeyguardOrientationManager$configurationListener$1;
        OplusKeyguardOrientationManager$keyguardUpdateMonitorCallback$1 oplusKeyguardOrientationManager$keyguardUpdateMonitorCallback$1 = new OplusKeyguardOrientationManager$keyguardUpdateMonitorCallback$1();
        oplusKeyguardOrientationManager$keyguardUpdateMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardUpdateMonitorCallback = oplusKeyguardOrientationManager$keyguardUpdateMonitorCallback$1;
        this.currentRotation = getCurrentRotation();
        OplusKeyguardOrientationManager$enable$1 oplusKeyguardOrientationManager$enable$1 = new OplusKeyguardOrientationManager$enable$1();
        oplusKeyguardOrientationManager$enable$1.this$0 = this;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThread(oplusKeyguardOrientationManager$enable$1);
    }

    public static final void access$cancelAnimation(OplusKeyguardOrientationManager oplusKeyguardOrientationManager) {
        Job job;
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2 = oplusKeyguardOrientationManager.fadeInAnimator;
        if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = oplusKeyguardOrientationManager.fadeInAnimator) != null) {
            valueAnimator.cancel();
        }
        oplusKeyguardOrientationManager.fadeInAnimator = null;
        Job job2 = oplusKeyguardOrientationManager.animationJob;
        if (job2 != null && job2.isActive() && (job = oplusKeyguardOrientationManager.animationJob) != null) {
            job.cancel(null);
        }
        oplusKeyguardOrientationManager.animationJob = null;
    }

    public static final void access$executeFadeAnimation(OplusKeyguardOrientationManager oplusKeyguardOrientationManager, int i) {
        Job job = oplusKeyguardOrientationManager.animationJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        oplusKeyguardOrientationManager.animationJob = BuildersKt.launch$default(oplusKeyguardOrientationManager.mainScope, Dispatchers.getMain().getImmediate(), null, new OplusKeyguardOrientationManager$executeFadeAnimation$1(oplusKeyguardOrientationManager, i, null), 2);
    }

    public static final boolean access$isOnKeyguard(OplusKeyguardOrientationManager oplusKeyguardOrientationManager) {
        KeyguardStateController keyguardStateController = (KeyguardStateController) oplusKeyguardOrientationManager.keyguardStateController.get();
        return keyguardStateController.isVisible() && !((KeyguardStateControllerImpl) keyguardStateController).mPrimaryBouncerShowing;
    }

    public static final void access$notifyFadeIn(OplusKeyguardOrientationManager oplusKeyguardOrientationManager) {
        oplusKeyguardOrientationManager.getClass();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(200L);
        OplusKeyguardOrientationManager$notifyFadeIn$lambda$9$$inlined$doOnEnd$1 oplusKeyguardOrientationManager$notifyFadeIn$lambda$9$$inlined$doOnEnd$1 = new OplusKeyguardOrientationManager$notifyFadeIn$lambda$9$$inlined$doOnEnd$1(2);
        oplusKeyguardOrientationManager$notifyFadeIn$lambda$9$$inlined$doOnEnd$1.this$0 = oplusKeyguardOrientationManager;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addListener(oplusKeyguardOrientationManager$notifyFadeIn$lambda$9$$inlined$doOnEnd$1);
        OplusKeyguardOrientationManager$notifyFadeIn$lambda$9$$inlined$doOnEnd$1 oplusKeyguardOrientationManager$notifyFadeIn$lambda$9$$inlined$doOnEnd$12 = new OplusKeyguardOrientationManager$notifyFadeIn$lambda$9$$inlined$doOnEnd$1(0);
        oplusKeyguardOrientationManager$notifyFadeIn$lambda$9$$inlined$doOnEnd$12.this$0 = oplusKeyguardOrientationManager;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addListener(oplusKeyguardOrientationManager$notifyFadeIn$lambda$9$$inlined$doOnEnd$12);
        OplusKeyguardOrientationManager$notifyFadeIn$lambda$9$$inlined$doOnEnd$1 oplusKeyguardOrientationManager$notifyFadeIn$lambda$9$$inlined$doOnEnd$13 = new OplusKeyguardOrientationManager$notifyFadeIn$lambda$9$$inlined$doOnEnd$1(1);
        oplusKeyguardOrientationManager$notifyFadeIn$lambda$9$$inlined$doOnEnd$13.this$0 = oplusKeyguardOrientationManager;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addListener(oplusKeyguardOrientationManager$notifyFadeIn$lambda$9$$inlined$doOnEnd$13);
        OplusKeyguardOrientationManager$notifyFadeIn$1$4 oplusKeyguardOrientationManager$notifyFadeIn$1$4 = new OplusKeyguardOrientationManager$notifyFadeIn$1$4();
        oplusKeyguardOrientationManager$notifyFadeIn$1$4.this$0 = oplusKeyguardOrientationManager;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(oplusKeyguardOrientationManager$notifyFadeIn$1$4);
        oplusKeyguardOrientationManager.fadeInAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
        LogUtil.i$default(LogUtil.TAG_COMMON, TAG, "doFadeIn", null, 8);
    }

    public static final void access$notifyFadeOut(OplusKeyguardOrientationManager oplusKeyguardOrientationManager, int i) {
        Iterator<T> it = oplusKeyguardOrientationManager.callbacks.iterator();
        while (it.hasNext()) {
            ((OrientationAnimationListener) it.next()).onOrientationChangedStart(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getCurrentRotation() {
        Display display;
        DisplayManager displayManager = getDisplayManager();
        if (displayManager == null || (display = displayManager.getDisplay(0)) == null) {
            return 0;
        }
        return display.getRotation();
    }

    private final DisplayManager getDisplayManager() {
        return (DisplayManager) this.displayManager$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final KeyguardUpdateMonitor getKeyguardUpdateMonitor() {
        return (KeyguardUpdateMonitor) this.keyguardUpdateMonitor$delegate.getValue();
    }

    public final void registerCallback(OrientationAnimationListener orientationAnimationListener) {
        this.callbacks.add(orientationAnimationListener);
    }

    public final void unregisterCallback(OrientationAnimationListener orientationAnimationListener) {
        this.callbacks.remove(orientationAnimationListener);
    }
}
