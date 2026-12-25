package com.android.systemui.inputdevice.tutorial.ui.composable;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.ColorKt;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.compose.LottieDynamicPropertiesKt;
import com.airbnb.lottie.compose.LottieDynamicProperty;
import com.android.systemui.log.table.TableChange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class LottieHelpersKt {
    /* renamed from: rememberColorFilterProperty-RPmYEkk, reason: not valid java name */
    public static final LottieDynamicProperty m5806rememberColorFilterPropertyRPmYEkk(String str, long j, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-886109170, i, -1, "com.android.systemui.inputdevice.tutorial.ui.composable.rememberColorFilterProperty (LottieHelpers.kt:32)");
        }
        LottieDynamicProperty lottieDynamicPropertyRememberLottieDynamicProperty = LottieDynamicPropertiesKt.rememberLottieDynamicProperty((PorterDuffColorFilter) LottieProperty.COLOR_FILTER, new PorterDuffColorFilter(ColorKt.m3041toArgb8_81llA(j), PorterDuff.Mode.SRC_ATOP), new String[]{TableChange.IS_INITIAL_PREFIX, str, TableChange.IS_INITIAL_PREFIX}, composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return lottieDynamicPropertyRememberLottieDynamicProperty;
    }
}
