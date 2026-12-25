package com.android.systemui.animation;

import android.app.ActivityManager;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import android.util.RotationUtils;
import android.view.SurfaceControl;
import android.window.DesktopModeFlags;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.TransitionInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.shared.CounterRotator;
import com.android.wm.shell.shared.TransitionUtil;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DefaultTransitionHelper implements RemoteTransitionHelper {
    public static final Companion Companion = new Companion();
    private final Map<IBinder, Function1> finishCallbacks = new LinkedHashMap();
    private final ReentrantLock finishCallbacksLock = new ReentrantLock();
    private final Map<IBinder, CounterRotator> launcherRotators = new LinkedHashMap();
    private final Map<IBinder, CounterRotator> wallpaperRotators = new LinkedHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final void invoke(IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction) {
            if (transaction == null) {
                transaction = new SurfaceControl.Transaction();
            }
            if (transitionInfo != null) {
                transitionInfo.releaseAllSurfaces();
            }
            try {
                iRemoteTransitionFinishedCallback.onTransitionFinished((WindowContainerTransaction) null, transaction);
            } catch (RemoteException e) {
                Log.e("DefaultTransitionHelper", "Failed to call transition finished callback", e);
            } finally {
                transaction.close();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Launcher {
        private final TransitionInfo.Change change;
        public final boolean isOpening;
        public final int layer;
        private final TransitionInfo.Change parent;

        public Launcher(TransitionInfo.Change change, int i, boolean z, WindowContainerToken windowContainerToken, TransitionInfo transitionInfo) {
            this.change = change;
            this.layer = i;
            this.isOpening = z;
            this.parent = windowContainerToken != null ? transitionInfo.getChange(windowContainerToken) : null;
        }

        public final TransitionInfo.Change getChange() {
            return this.change;
        }

        public final int getLayer() {
            return this.layer;
        }

        public final TransitionInfo.Change getParent() {
            return this.parent;
        }
    }

    /* renamed from: $r8$lambda$nzdubKLuNuCP9vzM-WZnUFowe14, reason: not valid java name */
    public static Unit m5465$r8$lambda$nzdubKLuNuCP9vzMWZnUFowe14(DefaultTransitionHelper defaultTransitionHelper, IBinder iBinder, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction) {
        SurfaceControl surface;
        Map[] mapArr = {defaultTransitionHelper.launcherRotators, defaultTransitionHelper.wallpaperRotators};
        for (int i = 0; i < 2; i++) {
            CounterRotator counterRotator = (CounterRotator) mapArr[i].remove(iBinder);
            if (counterRotator != null && (surface = counterRotator.getSurface()) != null && surface.isValid()) {
                counterRotator.cleanUp(transaction);
            }
        }
        if (iRemoteTransitionFinishedCallback != null) {
            Companion.invoke(iRemoteTransitionFinishedCallback, transitionInfo, transaction);
        }
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.animation.RemoteTransitionHelper
    public boolean cleanUpAnimation(IBinder iBinder, SurfaceControl.Transaction transaction) {
        ReentrantLock reentrantLock = this.finishCallbacksLock;
        reentrantLock.lock();
        try {
            Function1 function1Remove = this.finishCallbacks.remove(iBinder);
            if (function1Remove == null) {
                return false;
            }
            if (transaction == null) {
                transaction = new SurfaceControl.Transaction();
            }
            function1Remove.invoke(transaction);
            return true;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.android.systemui.animation.RemoteTransitionHelper
    public boolean mergeAnimation(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IBinder iBinder) {
        if (transaction != null) {
            transaction.close();
        }
        if (transitionInfo != null) {
            transitionInfo.releaseAllSurfaces();
        }
        if (iBinder != null) {
            return cleanUpAnimation(iBinder, null);
        }
        return false;
    }

    @Override // com.android.systemui.animation.RemoteTransitionHelper
    public void onTransitionConsumed(IBinder iBinder) {
        ReentrantLock reentrantLock = this.finishCallbacksLock;
        reentrantLock.lock();
        try {
            this.finishCallbacks.remove(iBinder);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.android.systemui.animation.RemoteTransitionHelper
    public void setUpAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
        SurfaceControl.Transaction transaction2;
        int i;
        CounterRotator counterRotator;
        int i2;
        float f;
        float f2;
        TransitionInfo transitionInfo2;
        Object next;
        ActivityManager.RunningTaskInfo taskInfo;
        TransitionInfo transitionInfo3 = transitionInfo;
        ReentrantLock reentrantLock = this.finishCallbacksLock;
        reentrantLock.lock();
        try {
            Map<IBinder, Function1> map = this.finishCallbacks;
            DefaultTransitionHelper$$ExternalSyntheticLambda1 defaultTransitionHelper$$ExternalSyntheticLambda1 = new DefaultTransitionHelper$$ExternalSyntheticLambda1();
            defaultTransitionHelper$$ExternalSyntheticLambda1.f$0 = this;
            defaultTransitionHelper$$ExternalSyntheticLambda1.f$1 = iBinder;
            defaultTransitionHelper$$ExternalSyntheticLambda1.f$2 = iRemoteTransitionFinishedCallback;
            defaultTransitionHelper$$ExternalSyntheticLambda1.f$3 = transitionInfo3;
            VarHandle.storeStoreFence();
            map.put(iBinder, defaultTransitionHelper$$ExternalSyntheticLambda1);
            reentrantLock.unlock();
            CounterRotator counterRotator2 = new CounterRotator();
            this.launcherRotators.put(iBinder, counterRotator2);
            CounterRotator counterRotator3 = new CounterRotator();
            this.wallpaperRotators.put(iBinder, counterRotator3);
            int i3 = 0;
            float fWidth = 0.0f;
            float fHeight = 0.0f;
            int i4 = 0;
            int iDeltaRotation = 0;
            Launcher launcher = null;
            for (Object obj : transitionInfo3.getChanges()) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                TransitionInfo.Change change = (TransitionInfo.Change) obj;
                if (launcher != null && iDeltaRotation != 0) {
                    return;
                }
                ActivityManager.RunningTaskInfo taskInfo2 = change.getTaskInfo();
                if (taskInfo2 != null && taskInfo2.getActivityType() == 2) {
                    boolean zContains = RemoteTransitionHelper.Companion.getOPENING_MODES().contains(Integer.valueOf(change.getMode()));
                    launcher = new Launcher(change, zContains ? transitionInfo3.getChanges().size() * 3 : DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo3, i4), zContains, change.getParent(), transitionInfo3);
                }
                if (change.getParent() == null && iDeltaRotation == 0) {
                    iDeltaRotation = RotationUtils.deltaRotation(change.getStartRotation(), change.getEndRotation());
                    fWidth = change.getEndAbsBounds().width();
                    fHeight = change.getEndAbsBounds().height();
                }
                transitionInfo3 = transitionInfo;
                i4 = i5;
            }
            if ((launcher != null ? launcher.getParent() : null) == null || iDeltaRotation == 0) {
                transaction2 = transaction;
                i = 2;
                counterRotator = counterRotator2;
                i2 = iDeltaRotation;
                f = fWidth;
                f2 = fHeight;
                transitionInfo2 = transitionInfo;
            } else {
                launcher.getClass();
                TransitionInfo.Change parent = launcher.getParent();
                parent.getClass();
                SurfaceControl leash = parent.getLeash();
                transaction2 = transaction;
                i = 2;
                i2 = iDeltaRotation;
                f = fWidth;
                f2 = fHeight;
                counterRotator = counterRotator2;
                transitionInfo2 = transitionInfo;
                counterRotator.setup(transaction2, leash, i2, f, f2);
                transaction2.setLayer(counterRotator.getSurface(), launcher.getLayer());
            }
            if (launcher != null && launcher.isOpening) {
                launcher.getClass();
                for (Object obj2 : transitionInfo2.getChanges()) {
                    int i6 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                        throw null;
                    }
                    TransitionInfo.Change change2 = (TransitionInfo.Change) obj2;
                    if (TransitionInfo.isIndependent(change2, transitionInfo2)) {
                        if (RemoteTransitionHelper.Companion.getCLOSING_MODES().contains(Integer.valueOf(change2.getMode()))) {
                            transaction2.setLayer(change2.getLeash(), (transitionInfo2.getChanges().size() * 3) - i3);
                            counterRotator.addChild(transaction2, change2.getLeash());
                        }
                        if ((change2.getFlags() & i) != 0) {
                            transaction2.show(change2.getLeash());
                            transaction2.setAlpha(change2.getLeash(), 1.0f);
                        }
                        if (DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_EXIT_TRANSITIONS_BUGFIX.isTrue() && TransitionUtil.isClosingMode(change2.getMode()) && (((taskInfo = change2.getTaskInfo()) != null && taskInfo.isFreeform()) || (change2.getFlags() & 268435456) != 0)) {
                            transaction2.setAlpha(launcher.getChange().getLeash(), 0.0f);
                        }
                    }
                    i3 = i6;
                }
                return;
            }
            if (launcher != null) {
                counterRotator.addChild(transaction2, launcher.getChange().getLeash());
            }
            Iterator it = transitionInfo2.getChanges().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if ((((TransitionInfo.Change) next).getFlags() & i) != 0) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            TransitionInfo.Change change3 = (TransitionInfo.Change) next;
            WindowContainerToken parent2 = change3 != null ? change3.getParent() : null;
            if (parent2 == null || i2 == 0) {
                return;
            }
            TransitionInfo.Change change4 = transitionInfo2.getChange(parent2);
            if (change4 != null) {
                counterRotator3.setup(transaction2, change4.getLeash(), i2, f, f2);
                transaction2.setLayer(counterRotator3.getSurface(), -1);
                counterRotator3.addChild(transaction2, change3.getLeash());
                return;
            }
            Log.e("DefaultTransitionHelper", "Malformed: " + change3 + " has parent=" + parent2 + ", which is not part of the transition info=" + transitionInfo2 + ".");
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
