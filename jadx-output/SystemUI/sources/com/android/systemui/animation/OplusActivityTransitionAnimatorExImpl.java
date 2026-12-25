package com.android.systemui.animation;

import android.app.ActivityManager;
import android.app.TaskInfo;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.view.SyncRtSurfaceTransactionApplier;
import android.view.View;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.OplusTransitionAnimatorExImpl;
import com.android.systemui.animation.TransitionAnimator;
import com.android.wm.shell.shared.compat.AnimatedSurface;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.view.OplusSmoothRoundedManager;
import com.oplus.wrapper.view.SurfaceControl;
import com.oplusos.systemui.common.feature.NotificationFeatureOption;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusActivityTransitionAnimatorExImpl implements OplusActivityTransitionAnimatorEx {
    public static final Companion Companion = new Companion();
    private static final Lazy FLEXIBLE_SHADOW_OFFSET_X$delegate = LazyKt__LazyJVMKt.lazy(new OplusActivityTransitionAnimatorExImpl$$ExternalSyntheticLambda0(1));
    private static final Lazy FLEXIBLE_SHADOW_OFFSET_Y$delegate = LazyKt__LazyJVMKt.lazy(new OplusActivityTransitionAnimatorExImpl$$ExternalSyntheticLambda0(2));
    private static final Lazy FLEXIBLE_SHADOW_SPOT_ALPHA$delegate = LazyKt__LazyJVMKt.lazy(new OplusActivityTransitionAnimatorExImpl$$ExternalSyntheticLambda0(3));
    private Object base;
    private WeakReference<SurfaceControl> originSurfaceControlRef;
    private Function1 remoteCallback;
    public boolean zoomAnimationTimeout;
    private final Handler timeoutHandler = new Handler(Looper.getMainLooper());
    public int zoomShadowRadius = 200;
    private final TransitionAnimator.Timings timingsToZoom = new TransitionAnimator.Timings(1217, 0, 150, 150, 183);
    private final OplusTransitionAnimatorExImpl.ZoomTimings timingsZoom = new OplusTransitionAnimatorExImpl.ZoomTimings(0.6162695f, 0.13722268f, 0.08216927f, 0.27444535f, 0.19227609f, 0.6162695f, 0.38373047f);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        /* JADX INFO: Access modifiers changed from: private */
        public final int getFLEXIBLE_SHADOW_OFFSET_X() {
            return ((Number) OplusActivityTransitionAnimatorExImpl.FLEXIBLE_SHADOW_OFFSET_X$delegate.getValue()).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int getFLEXIBLE_SHADOW_OFFSET_Y() {
            return ((Number) OplusActivityTransitionAnimatorExImpl.FLEXIBLE_SHADOW_OFFSET_Y$delegate.getValue()).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final float getFLEXIBLE_SHADOW_SPOT_ALPHA() {
            return ((Number) OplusActivityTransitionAnimatorExImpl.FLEXIBLE_SHADOW_SPOT_ALPHA$delegate.getValue()).floatValue();
        }
    }

    /* renamed from: $r8$lambda$5lwWGpUYHZeLpdSOCLlHhQx9G-Y, reason: not valid java name */
    public static Unit m5468$r8$lambda$5lwWGpUYHZeLpdSOCLlHhQx9GY(OplusActivityTransitionAnimatorExImpl oplusActivityTransitionAnimatorExImpl) {
        Function1 function1 = oplusActivityTransitionAnimatorExImpl.remoteCallback;
        if (function1 != null) {
            function1.invoke(null);
        }
        oplusActivityTransitionAnimatorExImpl.remoteCallback = null;
        return Unit.INSTANCE;
    }

    public static SurfaceControl.Transaction applyShadowParams(SurfaceControl surfaceControl, int i, float f) {
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        transaction.setMetadata(surfaceControl, 100, 1);
        float f2 = f != 0.0f ? i : 0.0f;
        SurfaceControl.Transaction.setShadowParams(transaction, surfaceControl, f2, r7.getFLEXIBLE_SHADOW_OFFSET_X(), r7.getFLEXIBLE_SHADOW_OFFSET_Y(), Companion.getFLEXIBLE_SHADOW_SPOT_ALPHA() * f);
        return transaction;
    }

    @Override // com.android.systemui.animation.OplusActivityTransitionAnimatorEx
    public SurfaceControl.Transaction applySmoothCornerG2Radius(android.view.SurfaceControl surfaceControl, float f, float f2) {
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        SurfaceControl.Transaction.setSmoothCornerRadius(transaction, surfaceControl, f, f2, OplusSmoothRoundedManager.getG2CornerType());
        return transaction;
    }

    @Override // com.android.systemui.animation.OplusActivityTransitionAnimatorEx
    public SurfaceControl.Transaction applySmoothCornerRadius(android.view.SurfaceControl surfaceControl, float f, float f2) {
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        new SurfaceControl.Transaction(transaction).setSmoothCornerRadius(surfaceControl, f, f2);
        return transaction;
    }

    @Override // com.android.systemui.animation.OplusActivityTransitionAnimatorEx
    public boolean applyStateToZoomWindow(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f, SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier, Matrix matrix, View view, float f2) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        android.view.SurfaceControl surfaceControl;
        if (animatedSurface != null && animatedSurface.leash != null) {
            if (f >= 1.0f && view.getViewRootImpl() != null && animatedSurface.leash.isValid()) {
                Rect rect = animatedSurface.screenSpaceBounds;
                int i = rect.right - rect.left;
                int i2 = rect.bottom - rect.top;
                if (i != 0 && i2 != 0 && animatedSurface.startBounds.isValid()) {
                    float fMax = Math.max(i / animatedSurface.startBounds.width(), i2 / animatedSurface.startBounds.height());
                    matrix.reset();
                    matrix.postScale(fMax, fMax);
                    float left = state.getLeft();
                    float top = state.getTop();
                    matrix.postTranslate(left, top);
                    Log.d("OplusActivityTransitionAnimatorEx", "applyStateToZoomWindow translationX=" + left + " translationY=" + top + " window=" + animatedSurface);
                    float fMax2 = Math.max(state.getTopCornerRadius(), state.getBottomCornerRadius()) / fMax;
                    ActivityManager.RunningTaskInfo runningTaskInfo = animatedSurface.taskInfo;
                    Bundle bundle = null;
                    if (runningTaskInfo != null) {
                        try {
                            Field declaredField = TaskInfo.class.getDeclaredField("mOplusExtraBundle");
                            declaredField.setAccessible(true);
                            Object obj = declaredField.get(runningTaskInfo);
                            if (obj instanceof Bundle) {
                                bundle = (Bundle) obj;
                            }
                        } catch (Exception e) {
                            Log.w("OplusActivityTransitionAnimatorEx", "getOplusExtraBundle empty", e);
                        }
                    }
                    SyncRtSurfaceTransactionApplier.SurfaceParams.Builder builderWithVisibility = new SyncRtSurfaceTransactionApplier.SurfaceParams.Builder(animatedSurface.leash).withAlpha(bundle != null ? bundle.getFloat(FlexibleUtils.KEY_FLEXIBLE_TASK_ALPHA, 1.0f) : 1.0f).withMatrix(matrix).withCornerRadius(fMax2).withVisibility(true);
                    try {
                        WeakReference<android.view.SurfaceControl> originSurfaceControlRef = getOriginSurfaceControlRef();
                        if (originSurfaceControlRef != null && (surfaceControl = originSurfaceControlRef.get()) != null && surfaceControl.isValid()) {
                            builderWithVisibility.withMergeTransaction(applyShadowParams(surfaceControl, this.zoomShadowRadius, f2));
                        }
                        syncRtSurfaceTransactionApplier.scheduleApply(new SyncRtSurfaceTransactionApplier.SurfaceParams[]{builderWithVisibility.build()});
                        return true;
                    } catch (Exception e2) {
                        Log.w("OplusActivityTransitionAnimatorEx", "scheduleApply failed, target view may be detached", e2);
                    }
                }
            }
        }
        return false;
    }

    @Override // com.android.systemui.animation.OplusActivityTransitionAnimatorEx
    public void checkIfNeedPauseAnimator(AnimatedSurface animatedSurface, ActivityTransitionAnimator.Controller controller, float f, TransitionAnimator.Animation animation, Function0 function0) {
        if (f == 1.0f) {
            if (!(controller != null ? Intrinsics.areEqual(controller.isFlingToZoomAnimator(), Boolean.TRUE) : false) || this.zoomAnimationTimeout) {
                return;
            }
            if ((animatedSurface != null ? animatedSurface.taskInfo : null) != null || animation == null || animation.isPause()) {
                return;
            }
            animation.pause();
            OplusActivityTransitionAnimatorExImpl$checkIfNeedPauseAnimator$timeoutRunnable$1 oplusActivityTransitionAnimatorExImpl$checkIfNeedPauseAnimator$timeoutRunnable$1 = new OplusActivityTransitionAnimatorExImpl$checkIfNeedPauseAnimator$timeoutRunnable$1();
            oplusActivityTransitionAnimatorExImpl$checkIfNeedPauseAnimator$timeoutRunnable$1.this$0 = this;
            oplusActivityTransitionAnimatorExImpl$checkIfNeedPauseAnimator$timeoutRunnable$1.$animation = animation;
            VarHandle.storeStoreFence();
            NotificationFeatureOption.INSTANCE.getClass();
            boolean z = NotificationFeatureOption.isLightOsZoomTimeoutEnabled;
            long j = z ? 3000L : 1500L;
            StringBuilder sb = new StringBuilder("isLightOsZoomTimeoutEnabled=");
            sb.append(z);
            sb.append(" zoomInPauseTimeout=");
            sb.append(j);
            ExifInterface$$ExternalSyntheticOutline1.m(sb, "ms", "OplusActivityTransitionAnimatorEx");
            this.timeoutHandler.postDelayed(oplusActivityTransitionAnimatorExImpl$checkIfNeedPauseAnimator$timeoutRunnable$1, 1, j);
            function0.invoke();
            Log.w("OplusActivityTransitionAnimatorEx", "Pause zoom animation because window is not ready");
        }
    }

    @Override // com.android.systemui.animation.OplusActivityTransitionAnimatorEx
    public boolean checkIfNeedResumeAnimator(AnimatedSurface animatedSurface, ActivityTransitionAnimator.Controller controller, TransitionAnimator.Animation animation) {
        if (animatedSurface == null || animatedSurface.taskInfo == null || animation == null || !animation.isRunning() || !animation.isPause()) {
            return false;
        }
        this.timeoutHandler.removeMessages(1);
        if (animation != null) {
            animation.resume();
        }
        Log.w("OplusActivityTransitionAnimatorEx", "Resume zoom animation because window is ready");
        return true;
    }

    @Override // com.android.systemui.animation.OplusActivityTransitionAnimatorEx
    public Object getBase() {
        return this.base;
    }

    @Override // com.android.systemui.animation.OplusActivityTransitionAnimatorEx
    public boolean getOplusStyle() {
        return true;
    }

    @Override // com.android.systemui.animation.OplusActivityTransitionAnimatorEx
    public WeakReference<android.view.SurfaceControl> getOriginSurfaceControlRef() {
        return this.originSurfaceControlRef;
    }

    @Override // com.android.systemui.animation.OplusActivityTransitionAnimatorEx
    public TransitionAnimator.Timings getTimingsToZoom() {
        return this.timingsToZoom;
    }

    @Override // com.android.systemui.animation.OplusActivityTransitionAnimatorEx
    public OplusTransitionAnimatorExImpl.ZoomTimings getTimingsZoom() {
        return this.timingsZoom;
    }

    @Override // com.android.systemui.animation.OplusActivityTransitionAnimatorEx
    public boolean isDesiredRemoteAnimationTarget(ActivityTransitionAnimator.Controller controller, RemoteAnimationTarget remoteAnimationTarget) {
        if (controller != null && remoteAnimationTarget != null && Intrinsics.areEqual(controller.isFlingToZoomAnimator(), Boolean.TRUE) && !remoteAnimationTarget.hasAnimatingParent) {
            Bundle zoomBundle = controller.getZoomBundle();
            Rect rect = zoomBundle != null ? (Rect) zoomBundle.getParcelable("androidx.flexible.LaunchBounds", Rect.class) : null;
            Rect rect2 = remoteAnimationTarget.screenSpaceBounds;
            if (rect2 != null && rect2.equals(rect)) {
                Log.d("OplusActivityTransitionAnimatorEx", "Get matched candidate: " + remoteAnimationTarget.leash);
                return true;
            }
            Log.d("OplusActivityTransitionAnimatorEx", "incorrect candidate: " + remoteAnimationTarget.leash + ", expect bounds:" + rect + ", target bound: " + remoteAnimationTarget.screenSpaceBounds);
        }
        return false;
    }

    @Override // com.android.systemui.animation.OplusActivityTransitionAnimatorEx
    public boolean isNeedCancelAnimator(ActivityTransitionAnimator.AnimationDelegateInternal animationDelegateInternal, ActivityTransitionAnimator.Controller controller) {
        if (controller == null || !controller.isWidgetAnimator() || !controller.isCancelAnimator()) {
            return false;
        }
        Log.d("OplusActivityTransitionAnimatorEx", "need cancel animator");
        animationDelegateInternal.onAnimationCancelled();
        return true;
    }

    @Override // com.android.systemui.animation.OplusActivityTransitionAnimatorEx
    public boolean isNeedInterruptAnimator(Context context, ActivityTransitionAnimator.AnimationDelegateInternal animationDelegateInternal, ActivityTransitionAnimator.Callback callback, ActivityTransitionAnimator.Controller controller, int i) {
        if (!(controller != null ? Intrinsics.areEqual(controller.isFlingToZoomAnimator(), Boolean.TRUE) : false) || (!callback.isOnKeyguard() && !callback.isTransitionInterrupt() && i == context.getApplicationContext().getResources().getConfiguration().orientation)) {
            return false;
        }
        animationDelegateInternal.onAnimationCancelled();
        Fragment$5$$ExternalSyntheticOutline0.m(context.getApplicationContext().getResources().getConfiguration().orientation, "OplusActivityTransitionAnimatorEx", OplusLockIconView$$ExternalSyntheticOutline0.m("cancel isOnKeyguard:", i, " ori:", " nowOri:", callback.isOnKeyguard()));
        return true;
    }

    @Override // com.android.systemui.animation.OplusActivityTransitionAnimatorEx
    public void onAnimationFinished(Function1 function1, Function1 function12, ActivityTransitionAnimator.Controller controller) {
        if (Intrinsics.areEqual(controller.isFlingToZoomAnimator(), Boolean.TRUE)) {
            Log.d("OplusActivityTransitionAnimatorEx", "callbackInvoke call remote finish callbackLocal=" + function1 + " callback=" + function12);
            this.remoteCallback = function1 == function12 ? null : function12;
            if (function1 != null) {
                function1.invoke(null);
            } else if (function12 != null) {
                function12.invoke(null);
            }
        }
    }

    @Override // com.android.systemui.animation.OplusActivityTransitionAnimatorEx
    public void onAnimationStartForZoomWithOutWindowReadyDelegate(ActivityTransitionAnimator.Controller controller, boolean z, ActivityTransitionAnimator.AnimationDelegateInternal animationDelegateInternal) {
        if (controller != null ? Intrinsics.areEqual(controller.isFlingToZoomAnimator(), Boolean.TRUE) : false) {
            if (z) {
                Log.d("OplusActivityTransitionAnimatorEx", "onAnimationStartForZoomWithOutWindowReadyDelegate cancelled");
                return;
            }
            this.zoomAnimationTimeout = false;
            OplusActivityTransitionAnimatorExImpl$$ExternalSyntheticLambda0 oplusActivityTransitionAnimatorExImpl$$ExternalSyntheticLambda0 = new OplusActivityTransitionAnimatorExImpl$$ExternalSyntheticLambda0(0);
            OplusActivityTransitionAnimatorExImpl$$ExternalSyntheticLambda1 oplusActivityTransitionAnimatorExImpl$$ExternalSyntheticLambda1 = new OplusActivityTransitionAnimatorExImpl$$ExternalSyntheticLambda1();
            oplusActivityTransitionAnimatorExImpl$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            ActivityTransitionAnimator.AnimationDelegateInternal.onAnimationStart$default(animationDelegateInternal, oplusActivityTransitionAnimatorExImpl$$ExternalSyntheticLambda0, null, oplusActivityTransitionAnimatorExImpl$$ExternalSyntheticLambda1, true, 2);
        }
    }

    @Override // com.android.systemui.animation.OplusActivityTransitionAnimatorEx
    public void onAnimationStartForZoomWithOutWindowReadyRunner(Context context, ActivityTransitionAnimator.LegacyAnimationDelegate legacyAnimationDelegate, ActivityTransitionAnimator.Controller controller) {
        if (controller != null ? Intrinsics.areEqual(controller.isFlingToZoomAnimator(), Boolean.TRUE) : false) {
            OplusActivityTransitionAnimatorExImpl$onAnimationStartForZoomWithOutWindowReadyRunner$runnable$1 oplusActivityTransitionAnimatorExImpl$onAnimationStartForZoomWithOutWindowReadyRunner$runnable$1 = new OplusActivityTransitionAnimatorExImpl$onAnimationStartForZoomWithOutWindowReadyRunner$runnable$1();
            oplusActivityTransitionAnimatorExImpl$onAnimationStartForZoomWithOutWindowReadyRunner$runnable$1.$delegate = legacyAnimationDelegate;
            VarHandle.storeStoreFence();
            if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                oplusActivityTransitionAnimatorExImpl$onAnimationStartForZoomWithOutWindowReadyRunner$runnable$1.run();
            } else {
                context.getMainExecutor().execute(oplusActivityTransitionAnimatorExImpl$onAnimationStartForZoomWithOutWindowReadyRunner$runnable$1);
            }
            Bundle zoomBundle = controller.getZoomBundle();
            this.zoomShadowRadius = zoomBundle != null ? zoomBundle.getInt("androidx.activity.LaunchShadowRadius") : 200;
        }
    }

    @Override // com.android.systemui.animation.OplusActivityTransitionAnimatorEx
    public void setBase(Object obj) {
        this.base = obj;
    }

    @Override // com.android.systemui.animation.OplusActivityTransitionAnimatorEx
    public void setOriginSurfaceControlRef(WeakReference<android.view.SurfaceControl> weakReference) {
        this.originSurfaceControlRef = weakReference;
    }

    @Override // com.android.systemui.animation.OplusActivityTransitionAnimatorEx
    public RemoteAnimationTarget setParamsForLocal(Context context, ActivityTransitionAnimator.Controller controller, AnimatedSurface animatedSurface, TransitionAnimator.Animation animation, Function1 function1) {
        if (!(controller != null ? Intrinsics.areEqual(controller.isFlingToZoomAnimator(), Boolean.TRUE) : false)) {
            Log.d("OplusActivityTransitionAnimatorEx", "setParamsForLocal isFlingToZoomAnimator error");
            return null;
        }
        if (animatedSurface != null) {
            Log.d("OplusActivityTransitionAnimatorEx", "setParamsForLocal last animation may still running callback=" + function1);
            if (animation != null) {
                animation.cancel();
            }
            if (function1 != null) {
                function1.invoke(null);
            }
        }
        if (controller.getZoomBundle() == null) {
            Log.d("OplusActivityTransitionAnimatorEx", "fwk may error callback=" + function1);
            return null;
        }
        Bundle zoomBundle = controller.getZoomBundle();
        Rect rect = zoomBundle != null ? (Rect) zoomBundle.getParcelable("androidx.flexible.LaunchBounds", Rect.class) : null;
        Bundle zoomBundle2 = controller.getZoomBundle();
        Float fValueOf = zoomBundle2 != null ? Float.valueOf(zoomBundle2.getFloat(FlexibleUtils.KEY_LAUNCH_TASK_SCALE, 1.0f)) : null;
        Integer numValueOf = rect != null ? Integer.valueOf(rect.left) : null;
        Integer numValueOf2 = rect != null ? Integer.valueOf(rect.top) : null;
        Rect rect2 = new Rect(rect);
        if (fValueOf != null && numValueOf != null && numValueOf2 != null) {
            rect2.scale(fValueOf.floatValue());
            rect2.offsetTo(numValueOf.intValue(), numValueOf2.intValue());
        }
        Log.d("OplusActivityTransitionAnimatorEx", "setParamsForLocal screenSpaceBounds=" + rect2);
        return new RemoteAnimationTarget(-1, -1, (android.view.SurfaceControl) null, false, (Rect) null, (Rect) null, 0, (Point) null, (Rect) null, rect2, context.getResources().getConfiguration().windowConfiguration, true, (android.view.SurfaceControl) null, rect, (ActivityManager.RunningTaskInfo) null, false);
    }

    @Override // com.android.systemui.animation.OplusActivityTransitionAnimatorEx
    public AnimatedSurface setParamsForRemote(AnimatedSurface animatedSurface, SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier, ActivityTransitionAnimator.Controller controller, TransitionAnimator.Animation animation, AnimatedSurface animatedSurface2) {
        if (!(controller != null ? Intrinsics.areEqual(controller.isFlingToZoomAnimator(), Boolean.TRUE) : false)) {
            Log.d("OplusActivityTransitionAnimatorEx", "setParamsForRemote isFlingToZoomAnimator error");
            return animatedSurface;
        }
        if (animatedSurface2 == null || animatedSurface == null || animation == null || !animation.isRunning()) {
            Log.d("OplusActivityTransitionAnimatorEx", "remote may start too late window=" + animatedSurface2 + " res=" + animatedSurface + " isRunning=" + (animation != null ? Boolean.valueOf(animation.isRunning()) : null));
            return null;
        }
        animatedSurface.screenSpaceBounds.set(animatedSurface2.screenSpaceBounds);
        Log.d("OplusActivityTransitionAnimatorEx", "setParamsForRemote res=" + animatedSurface.leash);
        android.view.SurfaceControl surfaceControl = animatedSurface.leash;
        if (surfaceControl != null && surfaceControl.isValid()) {
            try {
                syncRtSurfaceTransactionApplier.scheduleApply(new SyncRtSurfaceTransactionApplier.SurfaceParams[]{new SyncRtSurfaceTransactionApplier.SurfaceParams.Builder(animatedSurface.leash).withVisibility(false).withCornerRadius(0.0f).build()});
                return animatedSurface;
            } catch (Exception e) {
                Log.w("OplusActivityTransitionAnimatorEx", "scheduleApply failed, target view may be detached", e);
            }
        }
        return animatedSurface;
    }

    @Override // com.android.systemui.animation.OplusActivityTransitionAnimatorEx
    public boolean shouldFinishTransitionForLateRemote(AnimatedSurface animatedSurface, TransitionAnimator.Animation animation, AnimatedSurface animatedSurface2, Function1 function1) {
        if ((animation != null && animation.isRunning()) || animatedSurface != null || animatedSurface2 == null) {
            return false;
        }
        Log.w("OplusActivityTransitionAnimatorEx", "call onAnimationStart after animation ended");
        function1.invoke(null);
        return true;
    }
}
