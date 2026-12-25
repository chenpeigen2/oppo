package com.oplus.systemui.keyguard.clockstyle;

import android.content.Context;
import android.os.Handler;
import android.view.Choreographer;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.keyguard.oneshot.OneShotAnimState;
import com.oplus.systemui.keyguard.oneshot.OneShotSurfaceHelper;
import com.oplus.systemui.keyguard.oneshot.data.OneShotState;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OneShotWallpaperLayerCapture {
    public static final Companion Companion = new Companion();
    public static final String HOLDER = "oneShot";
    private static final String TAG = "OneShotWallpaperLayerCapture";
    private final KeyguardWallpaperLayerCaptureController captureController;
    private final Context context;
    private final OneShotWallpaperLayerCapture$idleCheck$1 idleCheck;
    private final Handler mainHandler;
    private final Lazy oneShotAnimStateLazy;
    private Runnable pendingStopCommit;
    private final OneShotWallpaperLayerCapture$sleepObserver$1 sleepObserver;
    public int stopGeneration;
    private final Function0 surfaceHelper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.clockstyle.OneShotWallpaperLayerCapture$start$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.keyguard.clockstyle.OneShotWallpaperLayerCapture$start$1$2, reason: invalid class name */
        public final class AnonymousClass2 implements FlowCollector {
            public /* synthetic */ OneShotWallpaperLayerCapture this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                OneShotWallpaperLayerCapture oneShotWallpaperLayerCapture = this.this$0;
                if (zBooleanValue) {
                    oneShotWallpaperLayerCapture.mainHandler.removeCallbacks(oneShotWallpaperLayerCapture.idleCheck);
                    OneShotWallpaperLayerCapture.access$postStopAfterPresented(oneShotWallpaperLayerCapture);
                } else {
                    oneShotWallpaperLayerCapture.startCapture("state:" + ((OneShotAnimState) oneShotWallpaperLayerCapture.oneShotAnimStateLazy.get()).getOneShotState());
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OneShotWallpaperLayerCapture.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow oneShotStateFlow = ((OneShotAnimState) OneShotWallpaperLayerCapture.this.oneShotAnimStateLazy.get()).getOneShotStateFlow();
                OneShotWallpaperLayerCapture$start$1$invokeSuspend$$inlined$map$1 oneShotWallpaperLayerCapture$start$1$invokeSuspend$$inlined$map$1 = new OneShotWallpaperLayerCapture$start$1$invokeSuspend$$inlined$map$1();
                oneShotWallpaperLayerCapture$start$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = oneShotStateFlow;
                VarHandle.storeStoreFence();
                Flow flowDrop = FlowKt.drop(FlowKt.distinctUntilChanged(oneShotWallpaperLayerCapture$start$1$invokeSuspend$$inlined$map$1), 1);
                OneShotWallpaperLayerCapture oneShotWallpaperLayerCapture = OneShotWallpaperLayerCapture.this;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.this$0 = oneShotWallpaperLayerCapture;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowDrop.collect(anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* renamed from: $r8$lambda$VUjRl-1aSzD_1uWN5CNqUoh3lK8, reason: not valid java name */
    public static Unit m10243$r8$lambda$VUjRl1aSzD_1uWN5CNqUoh3lK8(int i, OneShotWallpaperLayerCapture oneShotWallpaperLayerCapture, String str) {
        if (i != oneShotWallpaperLayerCapture.stopGeneration) {
            return Unit.INSTANCE;
        }
        OneShotWallpaperLayerCapture$stopAfterPresented$1$commit$1 oneShotWallpaperLayerCapture$stopAfterPresented$1$commit$1 = new OneShotWallpaperLayerCapture$stopAfterPresented$1$commit$1();
        oneShotWallpaperLayerCapture$stopAfterPresented$1$commit$1.this$0 = oneShotWallpaperLayerCapture;
        oneShotWallpaperLayerCapture$stopAfterPresented$1$commit$1.$generation = i;
        oneShotWallpaperLayerCapture$stopAfterPresented$1$commit$1.$reason = str;
        VarHandle.storeStoreFence();
        oneShotWallpaperLayerCapture.pendingStopCommit = oneShotWallpaperLayerCapture$stopAfterPresented$1$commit$1;
        Choreographer.getInstance().postCallback(4, oneShotWallpaperLayerCapture$stopAfterPresented$1$commit$1, null);
        return Unit.INSTANCE;
    }

    public OneShotWallpaperLayerCapture(Context context, Handler handler, Lazy lazy, KeyguardWallpaperLayerCaptureController keyguardWallpaperLayerCaptureController, Function0 function0) {
        this.context = context;
        this.mainHandler = handler;
        this.oneShotAnimStateLazy = lazy;
        this.captureController = keyguardWallpaperLayerCaptureController;
        this.surfaceHelper = function0;
        OneShotWallpaperLayerCapture$sleepObserver$1 oneShotWallpaperLayerCapture$sleepObserver$1 = new OneShotWallpaperLayerCapture$sleepObserver$1();
        oneShotWallpaperLayerCapture$sleepObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.sleepObserver = oneShotWallpaperLayerCapture$sleepObserver$1;
        OneShotWallpaperLayerCapture$idleCheck$1 oneShotWallpaperLayerCapture$idleCheck$1 = new OneShotWallpaperLayerCapture$idleCheck$1();
        oneShotWallpaperLayerCapture$idleCheck$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.idleCheck = oneShotWallpaperLayerCapture$idleCheck$1;
    }

    public static final void access$maybeStartForSleep(OneShotWallpaperLayerCapture oneShotWallpaperLayerCapture) {
        if (((OneShotAnimState) oneShotWallpaperLayerCapture.oneShotAnimStateLazy.get()).isOneShotEnabled() && ((OneShotAnimState) oneShotWallpaperLayerCapture.oneShotAnimStateLazy.get()).getOneShotState() == OneShotState.IDLE) {
            AODDisplayUtil aODDisplayUtil = AODDisplayUtil.getInstance(oneShotWallpaperLayerCapture.context);
            if (aODDisplayUtil.isOffWhileDreaming()) {
                return;
            }
            if (aODDisplayUtil.mPerformAodType == 2 || aODDisplayUtil.isPanoramicPerformType()) {
                oneShotWallpaperLayerCapture.startCapture("onStartedGoingToSleep");
            }
        }
    }

    public static final void access$postStopAfterPresented(OneShotWallpaperLayerCapture oneShotWallpaperLayerCapture) {
        int i = oneShotWallpaperLayerCapture.stopGeneration;
        Handler handler = oneShotWallpaperLayerCapture.mainHandler;
        OneShotWallpaperLayerCapture$postStopAfterPresented$1 oneShotWallpaperLayerCapture$postStopAfterPresented$1 = new OneShotWallpaperLayerCapture$postStopAfterPresented$1();
        oneShotWallpaperLayerCapture$postStopAfterPresented$1.$generation = i;
        oneShotWallpaperLayerCapture$postStopAfterPresented$1.this$0 = oneShotWallpaperLayerCapture;
        VarHandle.storeStoreFence();
        handler.post(oneShotWallpaperLayerCapture$postStopAfterPresented$1);
    }

    public static final void access$stopAfterPresented(OneShotWallpaperLayerCapture oneShotWallpaperLayerCapture, String str) {
        oneShotWallpaperLayerCapture.cancelPendingStop();
        int i = oneShotWallpaperLayerCapture.stopGeneration;
        OneShotSurfaceHelper oneShotSurfaceHelper = (OneShotSurfaceHelper) oneShotWallpaperLayerCapture.surfaceHelper.invoke();
        if (oneShotSurfaceHelper == null) {
            oneShotWallpaperLayerCapture.captureController.release(HOLDER, str.concat(" afterCommit"));
            return;
        }
        OneShotWallpaperLayerCapture$$ExternalSyntheticLambda0 oneShotWallpaperLayerCapture$$ExternalSyntheticLambda0 = new OneShotWallpaperLayerCapture$$ExternalSyntheticLambda0();
        oneShotWallpaperLayerCapture$$ExternalSyntheticLambda0.f$0 = i;
        oneShotWallpaperLayerCapture$$ExternalSyntheticLambda0.f$1 = oneShotWallpaperLayerCapture;
        oneShotWallpaperLayerCapture$$ExternalSyntheticLambda0.f$2 = str;
        VarHandle.storeStoreFence();
        oneShotSurfaceHelper.runWhenClockSurfaceSyncIdle(oneShotWallpaperLayerCapture$$ExternalSyntheticLambda0);
    }

    public final void cancelPendingStop() {
        this.stopGeneration++;
        Runnable runnable = this.pendingStopCommit;
        if (runnable != null) {
            Choreographer.getInstance().removeCallbacks(4, runnable, null);
        }
        this.pendingStopCommit = null;
    }

    public final void start(WakefulnessLifecycle wakefulnessLifecycle) {
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob(null).plus(Dispatchers.getMain().getImmediate())), null, null, new AnonymousClass1(null), 3);
        wakefulnessLifecycle.addObserver(this.sleepObserver);
    }

    public final void startCapture(String str) {
        cancelPendingStop();
        long j = ((OneShotAnimState) this.oneShotAnimStateLazy.get()).getOneShotState() == OneShotState.IDLE ? 2000L : 1000L;
        this.mainHandler.removeCallbacks(this.idleCheck);
        this.mainHandler.postDelayed(this.idleCheck, j);
        this.captureController.acquire(HOLDER, str);
    }

    public final void stopCapture(String str) {
        cancelPendingStop();
        this.mainHandler.removeCallbacks(this.idleCheck);
        this.captureController.release(HOLDER, str);
    }
}
