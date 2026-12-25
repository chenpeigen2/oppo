package com.android.systemui.keyguard;

import android.app.ActivityManager;
import android.os.IBinder;
import android.util.Log;
import android.util.RotationUtils;
import android.view.SurfaceControl;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.TransitionInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.systemui.animation.RemoteTransitionHelper;
import com.android.wm.shell.shared.CounterRotator;
import com.android.wm.shell.shared.TransitionUtil;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardTransitionHelper implements RemoteTransitionHelper {
    public static final Companion Companion = new Companion();
    private static final String TAG = "DefaultTransitionHelper";
    private final Map<IBinder, Function1> finishCallbacks = new LinkedHashMap();
    private final ReentrantLock finishCallbacksLock = new ReentrantLock();
    private final Map<IBinder, CounterRotator> wallpaperRotators = new LinkedHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public static Unit $r8$lambda$wTivyvA4ERMFdcGrkAwN0f3G2vQ(KeyguardTransitionHelper keyguardTransitionHelper, IBinder iBinder, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback, SurfaceControl.Transaction transaction) {
        SurfaceControl surface;
        CounterRotator counterRotatorRemove = keyguardTransitionHelper.wallpaperRotators.remove(iBinder);
        if (counterRotatorRemove != null && (surface = counterRotatorRemove.getSurface()) != null && surface.isValid()) {
            counterRotatorRemove.cleanUp(transaction);
        }
        if (iRemoteTransitionFinishedCallback != null) {
            iRemoteTransitionFinishedCallback.onTransitionFinished((WindowContainerTransaction) null, transaction);
        } else {
            transaction.apply();
        }
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.animation.RemoteTransitionHelper
    public boolean cleanUpAnimation(IBinder iBinder, SurfaceControl.Transaction transaction) {
        if (transaction == null) {
            transaction = new SurfaceControl.Transaction();
        }
        ReentrantLock reentrantLock = this.finishCallbacksLock;
        reentrantLock.lock();
        try {
            Function1 function1Remove = this.finishCallbacks.remove(iBinder);
            if (function1Remove != null) {
                function1Remove.invoke(transaction);
            }
            reentrantLock.unlock();
            return true;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // com.android.systemui.animation.RemoteTransitionHelper
    public boolean mergeAnimation(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IBinder iBinder) {
        if (iBinder != null) {
            return cleanUpAnimation(iBinder, transaction);
        }
        return false;
    }

    @Override // com.android.systemui.animation.RemoteTransitionHelper
    public /* bridge */ /* synthetic */ void onTransitionConsumed(IBinder iBinder) {
        super.onTransitionConsumed(iBinder);
    }

    @Override // com.android.systemui.animation.RemoteTransitionHelper
    public void setUpAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
        ActivityManager.RunningTaskInfo taskInfo;
        ReentrantLock reentrantLock = this.finishCallbacksLock;
        reentrantLock.lock();
        try {
            Map<IBinder, Function1> map = this.finishCallbacks;
            KeyguardTransitionHelper$$ExternalSyntheticLambda0 keyguardTransitionHelper$$ExternalSyntheticLambda0 = new KeyguardTransitionHelper$$ExternalSyntheticLambda0();
            keyguardTransitionHelper$$ExternalSyntheticLambda0.f$0 = this;
            keyguardTransitionHelper$$ExternalSyntheticLambda0.f$1 = iBinder;
            keyguardTransitionHelper$$ExternalSyntheticLambda0.f$2 = iRemoteTransitionFinishedCallback;
            VarHandle.storeStoreFence();
            map.put(iBinder, keyguardTransitionHelper$$ExternalSyntheticLambda0);
            reentrantLock.unlock();
            TransitionUtil.LeafTaskFilter leafTaskFilter = new TransitionUtil.LeafTaskFilter(transitionInfo);
            for (TransitionInfo.Change change : transitionInfo.getChanges()) {
                boolean zTest = leafTaskFilter.test(change);
                boolean zIsWallpaper = TransitionUtil.isWallpaper(change);
                if (zIsWallpaper) {
                    int iDeltaRotation = RotationUtils.deltaRotation(change.getStartRotation(), change.getEndRotation());
                    WindowContainerToken parent = change.getParent();
                    if (parent != null && iDeltaRotation != 0 && change.getMode() == 4) {
                        TransitionInfo.Change change2 = transitionInfo.getChange(parent);
                        if (change2 != null) {
                            CounterRotator counterRotator = new CounterRotator();
                            counterRotator.setup(transaction, change2.getLeash(), iDeltaRotation, change2.getEndAbsBounds().width(), change2.getEndAbsBounds().height());
                            transaction.setLayer(counterRotator.getSurface(), -1);
                            counterRotator.addChild(transaction, change.getLeash());
                            this.wallpaperRotators.put(iBinder, counterRotator);
                        } else {
                            Log.e(TAG, "Malformed: " + change + " has parent=" + parent + ", which is not part of the transition info=" + transitionInfo + ".");
                        }
                    }
                }
                if ((zTest || zIsWallpaper) && RemoteTransitionHelper.Companion.getOPENING_MODES().contains(Integer.valueOf(change.getMode()))) {
                    transaction.setAlpha(change.getLeash(), 0.0f);
                } else if (TransitionInfo.isIndependent(change, transitionInfo)) {
                    transaction.setAlpha(change.getLeash(), 1.0f);
                }
                if ((change.getFlags() & 256) != 0 && (taskInfo = change.getTaskInfo()) != null && taskInfo.getActivityType() == 5 && RemoteTransitionHelper.Companion.getCLOSING_MODES().contains(Integer.valueOf(change.getMode()))) {
                    transaction.hide(change.getLeash());
                }
            }
            transaction.apply();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
