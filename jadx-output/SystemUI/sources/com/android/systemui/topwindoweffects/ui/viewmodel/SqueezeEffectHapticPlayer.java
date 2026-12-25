package com.android.systemui.topwindoweffects.ui.viewmodel;

import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.os.Vibrator;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.statusbar.VibratorHelper$$ExternalSyntheticLambda1;
import com.android.systemui.statusbar.VibratorHelper$$ExternalSyntheticLambda4;
import com.android.systemui.topwindoweffects.ui.viewmodel.SqueezeEffectHapticsBuilder;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SqueezeEffectHapticPlayer {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SqueezeEffectHapticPlayer";
    private final CoroutineScope applicationScope;
    private final SqueezeEffectHapticsBuilder.SqueezeEffectHaptics defaultAssistantEffect;
    private final SqueezeEffectHapticsBuilder.SqueezeEffectHaptics lppIndicationEffect;
    public final int[] primitiveDurations;
    private Job vibrationJob;
    private final VibratorHelper vibratorHelper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory {
        SqueezeEffectHapticPlayer create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.topwindoweffects.ui.viewmodel.SqueezeEffectHapticPlayer$startZoomOutEffect$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ SqueezeEffectHapticsBuilder.SqueezeEffectHaptics $zoomOutHaptics;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ SqueezeEffectHapticPlayer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SqueezeEffectHapticsBuilder.SqueezeEffectHaptics squeezeEffectHaptics, SqueezeEffectHapticPlayer squeezeEffectHapticPlayer, Continuation continuation) {
            super(2, continuation);
            this.$zoomOutHaptics = squeezeEffectHaptics;
            this.this$0 = squeezeEffectHapticPlayer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$zoomOutHaptics, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long initialDelay = this.$zoomOutHaptics.getInitialDelay();
                this.L$0 = coroutineScope;
                this.label = 1;
                if (DelayKt.delay(initialDelay, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            if (CoroutineScopeKt.isActive(coroutineScope)) {
                this.this$0.vibrate(this.$zoomOutHaptics);
            }
            this.this$0.vibrationJob = null;
            return Unit.INSTANCE;
        }
    }

    public SqueezeEffectHapticPlayer(VibratorHelper vibratorHelper, CoroutineScope coroutineScope) {
        this.vibratorHelper = vibratorHelper;
        this.applicationScope = coroutineScope;
        int[] primitiveDurations = vibratorHelper.mVibrator.getPrimitiveDurations(8, 4, 7);
        this.primitiveDurations = primitiveDurations;
        SqueezeEffectHapticsBuilder squeezeEffectHapticsBuilder = SqueezeEffectHapticsBuilder.INSTANCE;
        this.lppIndicationEffect = squeezeEffectHapticsBuilder.createLppIndicatorEffect();
        this.defaultAssistantEffect = squeezeEffectHapticsBuilder.createDefaultAssistantEffect((primitiveDurations[1] == 0 || primitiveDurations[2] == 0) ? false : true);
    }

    public final void cancel() {
        Job job = this.vibrationJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.vibrationJob = null;
        VibratorHelper vibratorHelper = this.vibratorHelper;
        if (vibratorHelper.hasVibrator()) {
            Executor executor = vibratorHelper.mExecutor;
            Vibrator vibrator = vibratorHelper.mVibrator;
            Objects.requireNonNull(vibrator);
            VibratorHelper$$ExternalSyntheticLambda4 vibratorHelper$$ExternalSyntheticLambda4 = new VibratorHelper$$ExternalSyntheticLambda4();
            vibratorHelper$$ExternalSyntheticLambda4.f$0 = vibrator;
            VarHandle.storeStoreFence();
            executor.execute(vibratorHelper$$ExternalSyntheticLambda4);
        }
    }

    public final void playDefaultAssistantEffect() {
        vibrate(this.defaultAssistantEffect);
    }

    public final void playLppIndicator() {
        VibratorHelper vibratorHelper = this.vibratorHelper;
        if (vibratorHelper.hasVibrator()) {
            Executor executor = vibratorHelper.mExecutor;
            Vibrator vibrator = vibratorHelper.mVibrator;
            Objects.requireNonNull(vibrator);
            VibratorHelper$$ExternalSyntheticLambda4 vibratorHelper$$ExternalSyntheticLambda4 = new VibratorHelper$$ExternalSyntheticLambda4();
            vibratorHelper$$ExternalSyntheticLambda4.f$0 = vibrator;
            VarHandle.storeStoreFence();
            executor.execute(vibratorHelper$$ExternalSyntheticLambda4);
        }
        vibrate(this.lppIndicationEffect);
    }

    public final void startZoomOutEffect(int i) {
        cancel();
        SqueezeEffectHapticsBuilder squeezeEffectHapticsBuilder = SqueezeEffectHapticsBuilder.INSTANCE;
        int[] iArr = this.primitiveDurations;
        SqueezeEffectHapticsBuilder.SqueezeEffectHaptics squeezeEffectHapticsCreateZoomOutEffect = squeezeEffectHapticsBuilder.createZoomOutEffect(iArr[0], iArr[1], iArr[2], i);
        if (squeezeEffectHapticsCreateZoomOutEffect.getInitialDelay() <= 0) {
            vibrate(squeezeEffectHapticsCreateZoomOutEffect);
        } else {
            this.vibrationJob = BuildersKt.launch$default(this.applicationScope, null, null, new AnonymousClass1(squeezeEffectHapticsCreateZoomOutEffect, this, null), 3);
        }
    }

    public final void vibrate(SqueezeEffectHapticsBuilder.SqueezeEffectHaptics squeezeEffectHaptics) {
        if (squeezeEffectHaptics != null) {
            VibratorHelper vibratorHelper = this.vibratorHelper;
            VibrationEffect vibration = squeezeEffectHaptics.getVibration();
            VibrationAttributes vibration_attributes = SqueezeEffectHapticsBuilder.INSTANCE.getVIBRATION_ATTRIBUTES();
            if (vibratorHelper.hasVibrator()) {
                Executor executor = vibratorHelper.mExecutor;
                VibratorHelper$$ExternalSyntheticLambda1 vibratorHelper$$ExternalSyntheticLambda1 = new VibratorHelper$$ExternalSyntheticLambda1(1);
                vibratorHelper$$ExternalSyntheticLambda1.f$0 = vibratorHelper;
                vibratorHelper$$ExternalSyntheticLambda1.f$1 = vibration;
                vibratorHelper$$ExternalSyntheticLambda1.f$2 = vibration_attributes;
                VarHandle.storeStoreFence();
                executor.execute(vibratorHelper$$ExternalSyntheticLambda1);
            }
        }
    }
}
