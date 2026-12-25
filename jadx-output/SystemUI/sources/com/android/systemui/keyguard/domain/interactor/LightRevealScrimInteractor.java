package com.android.systemui.keyguard.domain.interactor;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.logging.ScrimLogger;
import com.android.systemui.keyguard.data.repository.LightRevealScrimRepository;
import com.android.systemui.minmode.MinModeManager;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.ScreenPowerState;
import com.android.systemui.power.shared.model.WakeSleepReason;
import com.android.systemui.power.shared.model.WakefulnessModel;
import com.android.systemui.util.kotlin.FlowKt;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LightRevealScrimInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG;
    private final Flow lightRevealEffect;
    private final Flow maxAlpha;
    private final Optional<MinModeManager> minModeManagerOptional;
    private final Lazy powerInteractor;
    private final LightRevealScrimRepository repository;
    private final Flow revealAmount;
    private final CoroutineScope scope;
    private final ScrimLogger scrimLogger;
    private final KeyguardTransitionInteractor transitionInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final String getTAG() {
            return LightRevealScrimInteractor.TAG;
        }
    }

    static {
        String simpleName = Reflection.getOrCreateKotlinClass(LightRevealScrimInteractor.class).getSimpleName();
        simpleName.getClass();
        TAG = simpleName;
    }

    public LightRevealScrimInteractor(KeyguardTransitionInteractor keyguardTransitionInteractor, LightRevealScrimRepository lightRevealScrimRepository, CoroutineScope coroutineScope, ScrimLogger scrimLogger, Lazy lazy, CoroutineDispatcher coroutineDispatcher, Optional<MinModeManager> optional) {
        this.transitionInteractor = keyguardTransitionInteractor;
        this.repository = lightRevealScrimRepository;
        this.scope = coroutineScope;
        this.scrimLogger = scrimLogger;
        this.powerInteractor = lazy;
        this.minModeManagerOptional = optional;
        optional.orElse(null);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new LightRevealScrimInteractor$listenForStartedKeyguardTransitionStep$1(this, null), 7);
        this.lightRevealEffect = FlowKt.sample(keyguardTransitionInteractor.getStartedKeyguardTransitionStep(), lightRevealScrimRepository.getRevealEffect());
        this.maxAlpha = kotlinx.coroutines.flow.FlowKt.flowOn(kotlinx.coroutines.flow.FlowKt.transformLatest(lightRevealScrimRepository.getWallpaperSupportsAmbientMode(), new LightRevealScrimInteractor$special$$inlined$flatMapLatest$1(this, null)), coroutineDispatcher);
        Flow revealAmount = lightRevealScrimRepository.getRevealAmount();
        LightRevealScrimInteractor$special$$inlined$filter$1 lightRevealScrimInteractor$special$$inlined$filter$1 = new LightRevealScrimInteractor$special$$inlined$filter$1();
        lightRevealScrimInteractor$special$$inlined$filter$1.$this_unsafeTransform$inlined = revealAmount;
        lightRevealScrimInteractor$special$$inlined$filter$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.revealAmount = lightRevealScrimInteractor$special$$inlined$filter$1;
    }

    public static final boolean access$isLastSleepDueToFold(LightRevealScrimInteractor lightRevealScrimInteractor) {
        return ((WakefulnessModel) ((PowerInteractor) lightRevealScrimInteractor.powerInteractor.get()).getDetailedWakefulness().getValue()).getLastSleepReason() == WakeSleepReason.FOLD;
    }

    public static final boolean access$screenIsShowingContent(LightRevealScrimInteractor lightRevealScrimInteractor) {
        return (((PowerInteractor) lightRevealScrimInteractor.powerInteractor.get()).getScreenPowerState().getValue() == ScreenPowerState.SCREEN_OFF || ((PowerInteractor) lightRevealScrimInteractor.powerInteractor.get()).getScreenPowerState().getValue() == ScreenPowerState.SCREEN_TURNING_ON) ? false : true;
    }

    public final Flow getLightRevealEffect() {
        return this.lightRevealEffect;
    }

    public final Flow getMaxAlpha() {
        return this.maxAlpha;
    }

    public final Flow getRevealAmount() {
        return this.revealAmount;
    }

    public final void setWallpaperSupportsAmbientMode(boolean z) {
        this.repository.getWallpaperSupportsAmbientMode().setValue(Boolean.valueOf(z));
    }
}
