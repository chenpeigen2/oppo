package com.android.compose.gesture.effect;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.OverscrollFactory;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import com.heytap.accessory.constant.AFConstants;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class OffsetOverscrollEffectKt {
    /* renamed from: rememberOffsetOverscrollEffect-rAjV9yQ, reason: not valid java name */
    public static final OffsetOverscrollEffect m4958rememberOffsetOverscrollEffectrAjV9yQ(AnimationSpec animationSpec, float f, Composer composer, int i, int i2) {
        if ((i2 & 1) != 0) {
            animationSpec = MaterialTheme.INSTANCE.getMotionScheme(composer, 0).slowSpatialSpec();
        }
        if ((i2 & 2) != 0) {
            f = OffsetOverscrollEffect.Companion.m4956getDefaultMaxDistanceD9Ej5fM();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1763232719, i, -1, "com.android.compose.gesture.effect.rememberOffsetOverscrollEffect (OffsetOverscrollEffect.kt:46)");
        }
        Object objRememberedValue = composer.rememberedValue();
        Composer.Companion companion = Composer.Companion;
        if (objRememberedValue == companion.getEmpty()) {
            objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer);
            composer.updateRememberedValue(objRememberedValue);
        }
        CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
        boolean zChanged = composer.changed(coroutineScope) | composer.changed(animationSpec) | ((((i & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) ^ 48) > 32 && composer.changed(f)) || (i & 48) == 32);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged || objRememberedValue2 == companion.getEmpty()) {
            objRememberedValue2 = new OffsetOverscrollEffect(coroutineScope, animationSpec, f);
            composer.updateRememberedValue(objRememberedValue2);
        }
        OffsetOverscrollEffect offsetOverscrollEffect = (OffsetOverscrollEffect) objRememberedValue2;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return offsetOverscrollEffect;
    }

    public static final OverscrollFactory rememberOffsetOverscrollEffectFactory(AnimationSpec animationSpec, Composer composer, int i, int i2) {
        if ((i2 & 1) != 0) {
            animationSpec = MaterialTheme.INSTANCE.getMotionScheme(composer, 0).slowSpatialSpec();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-930025661, i, -1, "com.android.compose.gesture.effect.rememberOffsetOverscrollEffectFactory (OffsetOverscrollEffect.kt:57)");
        }
        Object objRememberedValue = composer.rememberedValue();
        Composer.Companion companion = Composer.Companion;
        if (objRememberedValue == companion.getEmpty()) {
            objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer);
            composer.updateRememberedValue(objRememberedValue);
        }
        CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
        boolean zChanged = composer.changed(coroutineScope) | composer.changed(animationSpec);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged || objRememberedValue2 == companion.getEmpty()) {
            objRememberedValue2 = new OffsetOverscrollEffectFactory(coroutineScope, animationSpec);
            composer.updateRememberedValue(objRememberedValue2);
        }
        OffsetOverscrollEffectFactory offsetOverscrollEffectFactory = (OffsetOverscrollEffectFactory) objRememberedValue2;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return offsetOverscrollEffectFactory;
    }
}
