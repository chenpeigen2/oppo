package com.android.systemui.unfold;

import android.os.SystemProperties;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.os.Vibrator;
import com.android.systemui.unfold.UnfoldTransitionProgressProvider;
import com.android.systemui.unfold.config.ResourceUnfoldTransitionConfig;
import com.android.systemui.unfold.config.UnfoldTransitionConfig;
import com.android.systemui.unfold.updates.FoldProvider;
import com.oplus.compatui.FantasyWindowDBConstants;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class UnfoldHapticsPlayer implements UnfoldTransitionProgressProvider.TransitionProgressListener {
    private final Lazy effect$delegate;
    public boolean isFirstAnimationAfterUnfold;
    public float lastTransitionProgress;
    private final Executor mainExecutor;
    private final VibrationAttributes touchVibrationAttributes = VibrationAttributes.createForUsage(50);
    private final Vibrator vibrator;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.UnfoldHapticsPlayer$1, reason: invalid class name */
    public final class AnonymousClass1 implements FoldProvider.FoldCallback {
        public /* synthetic */ UnfoldHapticsPlayer this$0;

        @Override // com.android.systemui.unfold.updates.FoldProvider.FoldCallback
        public final void onFoldUpdated(boolean z) {
            if (z) {
                this.this$0.isFirstAnimationAfterUnfold = true;
            }
        }
    }

    /* renamed from: $r8$lambda$A3HzS-OyJYUsW1ixgscYAqr6r8U, reason: not valid java name */
    public static VibrationEffect m6887$r8$lambda$A3HzSOyJYUsW1ixgscYAqr6r8U(UnfoldHapticsPlayer unfoldHapticsPlayer) {
        VibrationEffect.Composition compositionAddPrimitive = VibrationEffect.startComposition().addPrimitive(7, 0.0f, 0);
        int primitivesCount = unfoldHapticsPlayer.getPrimitivesCount();
        for (int i = 0; i < primitivesCount; i++) {
            compositionAddPrimitive.addPrimitive(8, unfoldHapticsPlayer.getHapticsScale(), 0);
        }
        return compositionAddPrimitive.addPrimitive(7, unfoldHapticsPlayer.getHapticsScaleTick()).compose();
    }

    public UnfoldHapticsPlayer(UnfoldTransitionProgressProvider unfoldTransitionProgressProvider, FoldProvider foldProvider, UnfoldTransitionConfig unfoldTransitionConfig, Executor executor, Vibrator vibrator) {
        this.mainExecutor = executor;
        this.vibrator = vibrator;
        if (vibrator != null && ((ResourceUnfoldTransitionConfig) unfoldTransitionConfig).isHapticsEnabled()) {
            unfoldTransitionProgressProvider.addCallback(this);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            foldProvider.registerCallback(anonymousClass1, executor);
        }
        this.lastTransitionProgress = 1.0f;
        UnfoldHapticsPlayer$$ExternalSyntheticLambda0 unfoldHapticsPlayer$$ExternalSyntheticLambda0 = new UnfoldHapticsPlayer$$ExternalSyntheticLambda0();
        unfoldHapticsPlayer$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.effect$delegate = LazyKt__LazyJVMKt.lazy(unfoldHapticsPlayer$$ExternalSyntheticLambda0);
    }

    private final VibrationEffect getEffect() {
        return (VibrationEffect) this.effect$delegate.getValue();
    }

    private final float getHapticsScale() {
        Float floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(SystemProperties.get("persist.unfold.haptics_scale", "0.5"));
        if (floatOrNull != null) {
            return floatOrNull.floatValue();
        }
        return 0.5f;
    }

    private final float getHapticsScaleTick() {
        Float floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(SystemProperties.get("persist.unfold.haptics_scale_end_tick", FantasyWindowDBConstants.PARALLEL_WINDOW_VERSION));
        if (floatOrNull != null) {
            return floatOrNull.floatValue();
        }
        return 1.0f;
    }

    private final int getPrimitivesCount() {
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(SystemProperties.get("persist.unfold.primitives_count", "18"));
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        return 18;
    }

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionFinished() {
        this.lastTransitionProgress = 1.0f;
    }

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionFinishing() {
        Vibrator vibrator;
        if (this.isFirstAnimationAfterUnfold) {
            this.isFirstAnimationAfterUnfold = false;
            if (this.lastTransitionProgress >= 0.9f || (vibrator = this.vibrator) == null) {
                return;
            }
            vibrator.vibrate(getEffect(), this.touchVibrationAttributes);
        }
    }

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionProgress(float f) {
        this.lastTransitionProgress = f;
    }

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionStarted() {
        this.lastTransitionProgress = 0.0f;
    }
}
