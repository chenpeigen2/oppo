package com.android.systemui.keyguard.data.repository;

import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import androidx.core.animation.ValueAnimator;
import com.android.keyguard.logging.ScrimLogger;
import com.android.systemui.R;
import com.android.systemui.colorextraction.SysuiColorExtractor;
import com.android.systemui.power.data.repository.PowerRepository;
import com.android.systemui.statusbar.CircleReveal;
import com.android.systemui.statusbar.PowerButtonReveal;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LightRevealScrimRepositoryImpl implements LightRevealScrimRepository {
    public static final Companion Companion = new Companion();
    public static final float DEFAULT_MAX_ALPHA;
    private static final String TAG;
    private final SysuiColorExtractor colorExtractor;
    private final Context context;
    private final Flow faceRevealEffect;
    private final Flow fingerprintRevealEffect;
    private final Flow nonBiometricRevealEffect;
    private final Flow powerButtonRevealEffect;
    private final Flow revealAmount;
    private final ValueAnimator revealAmountAnimator;
    private final Flow revealEffect;
    private final ScrimLogger scrimLogger;
    private final Flow tapRevealEffect;
    private final StateFlow useDarkWallpaperScrim;
    private final MutableStateFlow wallpaperSupportsAmbientMode;
    private Boolean willBeOrIsRevealed;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        public final float getDEFAULT_MAX_ALPHA() {
            return LightRevealScrimRepositoryImpl.DEFAULT_MAX_ALPHA;
        }

        public final String getTAG() {
            return LightRevealScrimRepositoryImpl.TAG;
        }
    }

    static {
        String simpleName = Reflection.getOrCreateKotlinClass(LightRevealScrimRepository.class).getSimpleName();
        simpleName.getClass();
        TAG = simpleName;
        DEFAULT_MAX_ALPHA = 1.0f;
    }

    public LightRevealScrimRepositoryImpl(KeyguardRepository keyguardRepository, Context context, PowerRepository powerRepository, ScrimLogger scrimLogger, SysuiColorExtractor sysuiColorExtractor, CoroutineScope coroutineScope) {
        this.context = context;
        this.scrimLogger = scrimLogger;
        this.colorExtractor = sysuiColorExtractor;
        this.powerButtonRevealEffect = FlowKt.flowOf(new PowerButtonReveal(context.getResources().getDimensionPixelSize(R.dimen.physical_power_button_center_screen_location_y)));
        StateFlow lastDozeTapToWakePosition = keyguardRepository.getLastDozeTapToWakePosition();
        LightRevealScrimRepositoryImpl$special$$inlined$map$2 lightRevealScrimRepositoryImpl$special$$inlined$map$2 = new LightRevealScrimRepositoryImpl$special$$inlined$map$2(2);
        lightRevealScrimRepositoryImpl$special$$inlined$map$2.$this_unsafeTransform$inlined = lastDozeTapToWakePosition;
        lightRevealScrimRepositoryImpl$special$$inlined$map$2.this$0 = this;
        VarHandle.storeStoreFence();
        this.tapRevealEffect = lightRevealScrimRepositoryImpl$special$$inlined$map$2;
        Flow fingerprintSensorLocation = keyguardRepository.getFingerprintSensorLocation();
        LightRevealScrimRepositoryImpl$special$$inlined$map$2 lightRevealScrimRepositoryImpl$special$$inlined$map$22 = new LightRevealScrimRepositoryImpl$special$$inlined$map$2(0);
        lightRevealScrimRepositoryImpl$special$$inlined$map$22.$this_unsafeTransform$inlined = fingerprintSensorLocation;
        lightRevealScrimRepositoryImpl$special$$inlined$map$22.this$0 = this;
        VarHandle.storeStoreFence();
        this.fingerprintRevealEffect = lightRevealScrimRepositoryImpl$special$$inlined$map$22;
        Flow faceSensorLocation = keyguardRepository.getFaceSensorLocation();
        LightRevealScrimRepositoryImpl$special$$inlined$map$2 lightRevealScrimRepositoryImpl$special$$inlined$map$23 = new LightRevealScrimRepositoryImpl$special$$inlined$map$2(1);
        lightRevealScrimRepositoryImpl$special$$inlined$map$23.$this_unsafeTransform$inlined = faceSensorLocation;
        lightRevealScrimRepositoryImpl$special$$inlined$map$23.this$0 = this;
        VarHandle.storeStoreFence();
        this.faceRevealEffect = lightRevealScrimRepositoryImpl$special$$inlined$map$23;
        this.nonBiometricRevealEffect = FlowKt.transformLatest(powerRepository.getWakefulness(), new LightRevealScrimRepositoryImpl$special$$inlined$flatMapLatest$1(this, null));
        this.revealAmountAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
        Boolean bool = Boolean.FALSE;
        this.wallpaperSupportsAmbientMode = StateFlowKt.MutableStateFlow(bool);
        this.useDarkWallpaperScrim = FlowKt.stateIn(FlowKt.callbackFlow(new LightRevealScrimRepositoryImpl$useDarkWallpaperScrim$1(this, null)), coroutineScope, SharingStarted.Companion.getEagerly(), bool);
        this.revealAmount = FlowKt.callbackFlow(new LightRevealScrimRepositoryImpl$revealAmount$1(this, null));
        this.revealEffect = FlowKt.distinctUntilChanged(FlowKt.transformLatest(keyguardRepository.getBiometricUnlockState(), new LightRevealScrimRepositoryImpl$special$$inlined$flatMapLatest$2(this, null)));
    }

    public static final CircleReveal access$constructCircleRevealFromPoint(LightRevealScrimRepositoryImpl lightRevealScrimRepositoryImpl, Point point) {
        Display display = lightRevealScrimRepositoryImpl.context.getDisplay();
        if (display != null) {
            int i = point.x;
            return new CircleReveal(i, point.y, 0, Math.max(Math.max(i, display.getWidth() - point.x), Math.max(point.y, display.getHeight() - point.y)));
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
        return null;
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.android.systemui.keyguard.data.repository.LightRevealScrimRepository
    public Flow getRevealAmount() {
        return this.revealAmount;
    }

    @Override // com.android.systemui.keyguard.data.repository.LightRevealScrimRepository
    public Flow getRevealEffect() {
        return this.revealEffect;
    }

    @Override // com.android.systemui.keyguard.data.repository.LightRevealScrimRepository
    public StateFlow getUseDarkWallpaperScrim() {
        return this.useDarkWallpaperScrim;
    }

    @Override // com.android.systemui.keyguard.data.repository.LightRevealScrimRepository
    public MutableStateFlow getWallpaperSupportsAmbientMode() {
        return this.wallpaperSupportsAmbientMode;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startRevealAmountAnimator(long r3, boolean r5) {
        /*
            r2 = this;
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            java.lang.Boolean r1 = r2.willBeOrIsRevealed
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Ld
            return
        Ld:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            r2.willBeOrIsRevealed = r0
            androidx.core.animation.ValueAnimator r0 = r2.revealAmountAnimator
            r0.setDuration(r3)
            if (r5 == 0) goto L24
            androidx.core.animation.ValueAnimator r3 = r2.revealAmountAnimator
            boolean r4 = r3.mRunning
            if (r4 != 0) goto L24
            r3.start()
            goto L29
        L24:
            androidx.core.animation.ValueAnimator r3 = r2.revealAmountAnimator
            r3.reverse()
        L29:
            com.android.keyguard.logging.ScrimLogger r2 = r2.scrimLogger
            java.lang.String r3 = com.android.systemui.keyguard.data.repository.LightRevealScrimRepositoryImpl.TAG
            java.lang.String r4 = "startRevealAmountAnimator, reveal"
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            r2.d(r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.data.repository.LightRevealScrimRepositoryImpl.startRevealAmountAnimator(long, boolean):void");
    }
}
