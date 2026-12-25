package com.android.systemui.unfold.updates;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import androidx.core.util.Consumer;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.LifecycleScreenStatusProvider;
import com.android.systemui.unfold.config.UnfoldTransitionConfig;
import com.android.systemui.unfold.system.ActivityManagerActivityTypeProvider;
import com.android.systemui.unfold.updates.FoldProvider;
import com.android.systemui.unfold.updates.FoldStateProvider;
import com.android.systemui.unfold.updates.RotationChangeProvider;
import com.android.systemui.unfold.updates.hinge.HingeAngleProvider;
import com.android.systemui.unfold.updates.screen.ScreenStatusProvider;
import com.android.systemui.unfold.util.CurrentActivityTypeProvider;
import com.android.systemui.unfold.util.UnfoldKeyguardVisibilityProvider;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DeviceFoldStateProvider implements FoldStateProvider {
    private final CurrentActivityTypeProvider activityTypeProvider;
    private final Context context;
    private final FoldProvider foldProvider;
    private final FoldStateListener foldStateListener;
    public final int halfOpenedTimeoutMillis;
    private final HingeAngleListener hingeAngleListener;
    private final HingeAngleProvider hingeAngleProvider;
    public boolean isFolded;
    public boolean isScreenOn;
    public boolean isStarted;
    public boolean isUnfoldHandled;
    private Integer lastFoldUpdate;
    public float lastHingeAngle;
    public float lastHingeAngleBeforeTransition;
    private final CopyOnWriteArrayList<FoldStateProvider.FoldUpdatesListener> outputListeners = new CopyOnWriteArrayList<>();
    private final Executor progressExecutor;
    private final Handler progressHandler;
    private final RotationChangeProvider rotationChangeProvider;
    private final FoldRotationListener rotationListener;
    private final ScreenStatusListener screenListener;
    private final ScreenStatusProvider screenStatusProvider;
    private final Runnable timeoutRunnable;
    private final UnfoldKeyguardVisibilityProvider unfoldKeyguardVisibilityProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        DeviceFoldStateProvider create(HingeAngleProvider hingeAngleProvider, RotationChangeProvider rotationChangeProvider, Handler handler);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FoldRotationListener implements RotationChangeProvider.RotationListener {
        public /* synthetic */ DeviceFoldStateProvider this$0;

        @Override // com.android.systemui.unfold.updates.RotationChangeProvider.RotationListener
        public final void onRotationChanged(int i) {
            DeviceFoldStateProvider deviceFoldStateProvider = this.this$0;
            deviceFoldStateProvider.assertInProgressThread$2();
            if (deviceFoldStateProvider.isTransitionInProgress()) {
                deviceFoldStateProvider.notifyFoldUpdate(deviceFoldStateProvider.lastHingeAngle, 2);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FoldStateListener implements FoldProvider.FoldCallback {
        public /* synthetic */ DeviceFoldStateProvider this$0;

        @Override // com.android.systemui.unfold.updates.FoldProvider.FoldCallback
        public final void onFoldUpdated(boolean z) {
            DeviceFoldStateProvider deviceFoldStateProvider = this.this$0;
            deviceFoldStateProvider.assertInProgressThread$2();
            deviceFoldStateProvider.isFolded = z;
            deviceFoldStateProvider.lastHingeAngle = 0.0f;
            if (!z) {
                deviceFoldStateProvider.notifyFoldUpdate(0.0f, 0);
                deviceFoldStateProvider.rescheduleAbortAnimationTimeout();
                deviceFoldStateProvider.hingeAngleProvider.start();
            } else {
                deviceFoldStateProvider.hingeAngleProvider.stop();
                deviceFoldStateProvider.notifyFoldUpdate(deviceFoldStateProvider.lastHingeAngle, 4);
                deviceFoldStateProvider.cancelTimeout();
                deviceFoldStateProvider.isUnfoldHandled = false;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class HingeAngleListener implements Consumer {
        public /* synthetic */ DeviceFoldStateProvider this$0;

        @Override // androidx.core.util.Consumer
        public final void accept(Object obj) {
            float fFloatValue = ((Number) obj).floatValue();
            DeviceFoldStateProvider deviceFoldStateProvider = this.this$0;
            deviceFoldStateProvider.assertInProgressThread$2();
            DeviceFoldStateProvider.access$onHingeAngle(deviceFoldStateProvider, fFloatValue);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ScreenStatusListener implements ScreenStatusProvider.ScreenListener {
        public /* synthetic */ DeviceFoldStateProvider this$0;

        public final void executeInProgressThread(Function0 function0) {
            Handler handler = this.this$0.progressHandler;
            DeviceFoldStateProvider$timeoutRunnable$1 deviceFoldStateProvider$timeoutRunnable$1 = new DeviceFoldStateProvider$timeoutRunnable$1(1);
            deviceFoldStateProvider$timeoutRunnable$1.this$0 = function0;
            VarHandle.storeStoreFence();
            handler.post(deviceFoldStateProvider$timeoutRunnable$1);
        }
    }

    public DeviceFoldStateProvider(UnfoldTransitionConfig unfoldTransitionConfig, Context context, ScreenStatusProvider screenStatusProvider, CurrentActivityTypeProvider currentActivityTypeProvider, UnfoldKeyguardVisibilityProvider unfoldKeyguardVisibilityProvider, FoldProvider foldProvider, HingeAngleProvider hingeAngleProvider, RotationChangeProvider rotationChangeProvider, Handler handler) {
        this.context = context;
        this.screenStatusProvider = screenStatusProvider;
        this.activityTypeProvider = currentActivityTypeProvider;
        this.unfoldKeyguardVisibilityProvider = unfoldKeyguardVisibilityProvider;
        this.foldProvider = foldProvider;
        this.hingeAngleProvider = hingeAngleProvider;
        this.rotationChangeProvider = rotationChangeProvider;
        this.progressHandler = handler;
        HingeAngleListener hingeAngleListener = new HingeAngleListener();
        hingeAngleListener.this$0 = this;
        VarHandle.storeStoreFence();
        this.hingeAngleListener = hingeAngleListener;
        ScreenStatusListener screenStatusListener = new ScreenStatusListener();
        screenStatusListener.this$0 = this;
        VarHandle.storeStoreFence();
        this.screenListener = screenStatusListener;
        FoldStateListener foldStateListener = new FoldStateListener();
        foldStateListener.this$0 = this;
        VarHandle.storeStoreFence();
        this.foldStateListener = foldStateListener;
        DeviceFoldStateProvider$timeoutRunnable$1 deviceFoldStateProvider$timeoutRunnable$1 = new DeviceFoldStateProvider$timeoutRunnable$1(0);
        deviceFoldStateProvider$timeoutRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.timeoutRunnable = deviceFoldStateProvider$timeoutRunnable$1;
        FoldRotationListener foldRotationListener = new FoldRotationListener();
        foldRotationListener.this$0 = this;
        VarHandle.storeStoreFence();
        this.rotationListener = foldRotationListener;
        DeviceFoldStateProvider$progressExecutor$1 deviceFoldStateProvider$progressExecutor$1 = new DeviceFoldStateProvider$progressExecutor$1();
        deviceFoldStateProvider$progressExecutor$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.progressExecutor = deviceFoldStateProvider$progressExecutor$1;
        this.halfOpenedTimeoutMillis = unfoldTransitionConfig.getHalfFoldedTimeoutMillis();
        this.isUnfoldHandled = true;
    }

    public static final void access$onHingeAngle(DeviceFoldStateProvider deviceFoldStateProvider, float f) {
        Integer closingThreshold;
        Integer num;
        deviceFoldStateProvider.assertInProgressThread$2();
        if (DeviceFoldStateProviderKt.DEBUG) {
            StringBuilder sb = new StringBuilder("Hinge angle: ");
            sb.append(f);
            sb.append(", lastHingeAngle: ");
            sb.append(deviceFoldStateProvider.lastHingeAngle);
            sb.append(", lastHingeAngleBeforeTransition: ");
            ChildHelper$$ExternalSyntheticOutline0.m(deviceFoldStateProvider.lastHingeAngleBeforeTransition, "DeviceFoldProvider", sb);
        }
        boolean z = deviceFoldStateProvider.isTransitionInProgress() && ((num = deviceFoldStateProvider.lastFoldUpdate) == null || ((f > deviceFoldStateProvider.lastHingeAngle ? 1 : (f == deviceFoldStateProvider.lastHingeAngle ? 0 : -1)) < 0 ? 1 : 0) != num.intValue());
        boolean z2 = f - deviceFoldStateProvider.lastHingeAngleBeforeTransition > 7.5f;
        if (z || z2) {
            deviceFoldStateProvider.lastHingeAngleBeforeTransition = deviceFoldStateProvider.lastHingeAngle;
        }
        float f2 = deviceFoldStateProvider.lastHingeAngleBeforeTransition;
        int i = f < f2 ? 1 : 0;
        boolean z3 = Math.abs(f - f2) > 7.5f;
        boolean z4 = 180.0f - f < 15.0f;
        Integer num2 = deviceFoldStateProvider.lastFoldUpdate;
        boolean z5 = num2 == null || num2.intValue() != i;
        boolean z6 = deviceFoldStateProvider.isUnfoldHandled;
        boolean z7 = deviceFoldStateProvider.context.getApplicationContext().getResources().getConfiguration().smallestScreenWidthDp > 600;
        if (z3 && z5 && !z4 && z6 && (((closingThreshold = deviceFoldStateProvider.getClosingThreshold()) == null || f < closingThreshold.intValue()) && z7)) {
            deviceFoldStateProvider.notifyFoldUpdate(f, i);
        }
        if (deviceFoldStateProvider.isTransitionInProgress()) {
            if (z4) {
                deviceFoldStateProvider.notifyFoldUpdate(f, 3);
                deviceFoldStateProvider.cancelTimeout();
            } else {
                deviceFoldStateProvider.rescheduleAbortAnimationTimeout();
            }
        }
        deviceFoldStateProvider.lastHingeAngle = f;
        Iterator<T> it = deviceFoldStateProvider.outputListeners.iterator();
        while (it.hasNext()) {
            ((FoldStateProvider.FoldUpdatesListener) it.next()).onHingeAngleUpdate(f);
        }
    }

    public static final void access$updateHingeAngleProviderState(DeviceFoldStateProvider deviceFoldStateProvider) {
        deviceFoldStateProvider.assertInProgressThread$2();
        if (!deviceFoldStateProvider.isScreenOn || deviceFoldStateProvider.isFolded) {
            deviceFoldStateProvider.hingeAngleProvider.stop();
        } else {
            deviceFoldStateProvider.hingeAngleProvider.start();
        }
    }

    private final Integer getClosingThreshold() {
        Boolean boolIsHomeActivity = this.activityTypeProvider.isHomeActivity();
        if (boolIsHomeActivity != null) {
            boolean zBooleanValue = boolIsHomeActivity.booleanValue();
            boolean zAreEqual = Intrinsics.areEqual(this.unfoldKeyguardVisibilityProvider.isKeyguardVisible(), Boolean.TRUE);
            if (DeviceFoldStateProviderKt.DEBUG) {
                Log.d("DeviceFoldProvider", "isHomeActivity=" + zBooleanValue + ", isOnKeyguard=" + zAreEqual);
            }
            if (!zBooleanValue && !zAreEqual) {
                return 60;
            }
        }
        return null;
    }

    private static /* synthetic */ void getLastFoldUpdate$annotations() {
    }

    public void addCallback(FoldStateProvider.FoldUpdatesListener foldUpdatesListener) {
        this.outputListeners.add(foldUpdatesListener);
    }

    @Override // com.android.systemui.unfold.util.CallbackController
    public final /* bridge */ /* synthetic */ void addCallback(Object obj) {
        throw null;
    }

    public final void assertInProgressThread$2() {
        if (this.progressHandler.getLooper().isCurrentThread()) {
            return;
        }
        Thread thread = this.progressHandler.getLooper().getThread();
        Thread threadCurrentThread = Thread.currentThread();
        Path$$ExternalSyntheticBUOutline0.m((Object) StringsKt__IndentKt.trimMargin("should be called from the progress thread.\n                progressThread=" + thread + " tid=" + thread.getId() + "\n                Thread.currentThread()=" + threadCurrentThread + " tid=" + threadCurrentThread.getId(), "|"));
    }

    public final void cancelTimeout() {
        this.progressHandler.removeCallbacks(this.timeoutRunnable);
    }

    public final boolean isFinishedOpening() {
        if (this.isFolded) {
            return false;
        }
        Integer num = this.lastFoldUpdate;
        if (num != null && num.intValue() == 3) {
            return true;
        }
        Integer num2 = this.lastFoldUpdate;
        return num2 != null && num2.intValue() == 2;
    }

    public final boolean isTransitionInProgress() {
        Integer num;
        Integer num2 = this.lastFoldUpdate;
        return (num2 != null && num2.intValue() == 0) || ((num = this.lastFoldUpdate) != null && num.intValue() == 1);
    }

    public final void notifyFoldUpdate(float f, int i) {
        if (DeviceFoldStateProviderKt.DEBUG) {
            Log.d("DeviceFoldProvider", DeviceFoldStateProviderKt.name(i));
        }
        boolean zIsTransitionInProgress = isTransitionInProgress();
        Iterator<T> it = this.outputListeners.iterator();
        while (it.hasNext()) {
            ((FoldStateProvider.FoldUpdatesListener) it.next()).onFoldUpdate(i);
        }
        this.lastFoldUpdate = Integer.valueOf(i);
        if (zIsTransitionInProgress != isTransitionInProgress()) {
            this.lastHingeAngleBeforeTransition = f;
        }
    }

    public void removeCallback(FoldStateProvider.FoldUpdatesListener foldUpdatesListener) {
        this.outputListeners.remove(foldUpdatesListener);
    }

    @Override // com.android.systemui.unfold.util.CallbackController
    public final /* bridge */ /* synthetic */ void removeCallback(Object obj) {
        throw null;
    }

    public final void rescheduleAbortAnimationTimeout() {
        if (isTransitionInProgress()) {
            cancelTimeout();
        }
        this.progressHandler.postDelayed(this.timeoutRunnable, this.halfOpenedTimeoutMillis);
    }

    public final void start() {
        if (this.isStarted) {
            return;
        }
        this.foldProvider.registerCallback(this.foldStateListener, this.progressExecutor);
        ScreenStatusProvider screenStatusProvider = this.screenStatusProvider;
        ScreenStatusListener screenStatusListener = this.screenListener;
        LifecycleScreenStatusProvider lifecycleScreenStatusProvider = (LifecycleScreenStatusProvider) screenStatusProvider;
        lifecycleScreenStatusProvider.getClass();
        lifecycleScreenStatusProvider.addCallback((ScreenStatusProvider.ScreenListener) screenStatusListener);
        this.hingeAngleProvider.addCallback(this.hingeAngleListener);
        this.rotationChangeProvider.addCallback((RotationChangeProvider.RotationListener) this.rotationListener);
        ((ActivityManagerActivityTypeProvider) this.activityTypeProvider).init();
        this.isStarted = true;
    }
}
