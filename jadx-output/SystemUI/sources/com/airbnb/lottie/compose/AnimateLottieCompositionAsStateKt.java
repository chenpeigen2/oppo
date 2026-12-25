package com.airbnb.lottie.compose;

import android.content.Context;
import android.provider.Settings;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.utils.Utils;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.systemui.volume.observer.VolumeSettingsValueProxy;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class AnimateLottieCompositionAsStateKt {
    public static final LottieAnimationState animateLottieCompositionAsState(LottieComposition lottieComposition, boolean z, boolean z2, boolean z3, LottieClipSpec lottieClipSpec, float f, int i, LottieCancellationBehavior lottieCancellationBehavior, boolean z4, boolean z5, Composer composer, int i2, int i3) {
        LottieAnimationState lottieAnimationState;
        MutableState mutableState;
        boolean z6 = (i3 & 2) != 0 ? true : z;
        boolean z7 = (i3 & 4) != 0 ? true : z2;
        boolean z8 = (i3 & 8) != 0 ? false : z3;
        LottieClipSpec lottieClipSpec2 = (i3 & 16) != 0 ? null : lottieClipSpec;
        float f2 = (i3 & 32) != 0 ? 1.0f : f;
        int i4 = (i3 & 64) != 0 ? 1 : i;
        LottieCancellationBehavior lottieCancellationBehavior2 = (i3 & 128) != 0 ? LottieCancellationBehavior.Immediately : lottieCancellationBehavior;
        boolean z9 = (i3 & 256) != 0 ? false : z4;
        boolean z10 = (i3 & 512) != 0 ? false : z5;
        if (ComposerKt.isTraceInProgress()) {
            lottieAnimationState = null;
            ComposerKt.traceEventStart(683659508, i2, -1, "com.airbnb.lottie.compose.animateLottieCompositionAsState (animateLottieCompositionAsState.kt:54)");
        } else {
            lottieAnimationState = null;
        }
        if (i4 <= 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i4, "Iterations must be a positive number (", ")."));
            return lottieAnimationState;
        }
        if (Math.abs(f2) > Float.MAX_VALUE) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(f2, "Speed must be a finite number. It is ", "."));
            return lottieAnimationState;
        }
        LottieAnimatable lottieAnimatableRememberLottieAnimatable = LottieAnimatableKt.rememberLottieAnimatable(composer, 0);
        Object objRememberedValue = composer.rememberedValue();
        Composer.Companion companion = Composer.Companion;
        if (objRememberedValue == companion.getEmpty()) {
            objRememberedValue = SnapshotStateKt.mutableStateOf(Boolean.valueOf(z6), SnapshotStateKt.structuralEqualityPolicy());
            composer.updateRememberedValue(objRememberedValue);
        }
        MutableState mutableState2 = (MutableState) objRememberedValue;
        if (z9) {
            composer.startReplaceGroup(-133180615);
            composer.endReplaceGroup();
            mutableState = mutableState2;
        } else {
            composer.startReplaceGroup(-133180183);
            Context context = (Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            Utils.AnonymousClass1 anonymousClass1 = Utils.threadLocalPathMeasure;
            mutableState = mutableState2;
            f2 /= Settings.Global.getFloat(context.getContentResolver(), VolumeSettingsValueProxy.SETTINGS_ANIMATION_SCALE, 1.0f);
            composer.endReplaceGroup();
        }
        Object[] objArr = {lottieComposition, Boolean.valueOf(z6), lottieClipSpec2, Float.valueOf(f2), Integer.valueOf(i4)};
        boolean z11 = z6;
        boolean zChanged = ((((i2 & 896) ^ 384) > 256 && composer.changed(z7)) || (i2 & 384) == 256) | ((((i2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) ^ 48) > 32 && composer.changed(z6)) || (i2 & 48) == 32) | composer.changed(lottieAnimatableRememberLottieAnimatable) | composer.changedInstance(lottieComposition) | ((((3670016 & i2) ^ 1572864) > 1048576 && composer.changed(i4)) || (i2 & 1572864) == 1048576) | ((((i2 & 7168) ^ 3072) > 2048 && composer.changed(z8)) || (i2 & 3072) == 2048) | composer.changed(f2) | ((((57344 & i2) ^ 24576) > 16384 && composer.changed(lottieClipSpec2)) || (i2 & 24576) == 16384) | ((((29360128 & i2) ^ 12582912) > 8388608 && composer.changed(lottieCancellationBehavior2.ordinal())) || (i2 & 12582912) == 8388608) | ((((1879048192 & i2) ^ 805306368) > 536870912 && composer.changed(z10)) || (i2 & 805306368) == 536870912);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged || objRememberedValue2 == companion.getEmpty()) {
            Object animateLottieCompositionAsStateKt$animateLottieCompositionAsState$3$1 = new AnimateLottieCompositionAsStateKt$animateLottieCompositionAsState$3$1(z11, z7, lottieAnimatableRememberLottieAnimatable, lottieComposition, i4, z8, f2, lottieClipSpec2, lottieCancellationBehavior2, z10, mutableState, null);
            composer.updateRememberedValue(animateLottieCompositionAsStateKt$animateLottieCompositionAsState$3$1);
            objRememberedValue2 = animateLottieCompositionAsStateKt$animateLottieCompositionAsState$3$1;
        }
        EffectsKt.LaunchedEffect(objArr, (Function2) objRememberedValue2, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return lottieAnimatableRememberLottieAnimatable;
    }
}
