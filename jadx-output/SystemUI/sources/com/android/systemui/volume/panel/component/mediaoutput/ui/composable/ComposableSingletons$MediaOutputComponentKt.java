package com.android.systemui.volume.panel.component.mediaoutput.ui.composable;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.common.ui.compose.ColorKt;
import com.android.systemui.common.ui.compose.IconKt;
import com.android.systemui.compose.modifiers.SysuiTestTagKt;
import com.android.systemui.volume.panel.component.mediaoutput.ui.viewmodel.DeviceIconViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ComposableSingletons$MediaOutputComponentKt {
    public static final ComposableSingletons$MediaOutputComponentKt INSTANCE = new ComposableSingletons$MediaOutputComponentKt();
    private static Function4 lambda$1469905244;
    private static Function4 lambda$291379091;

    static {
        final int i = 0;
        lambda$1469905244 = ComposableLambdaKt.composableLambdaInstance(1469905244, false, new Function4() { // from class: com.android.systemui.volume.panel.component.mediaoutput.ui.composable.ComposableSingletons$MediaOutputComponentKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                DeviceIconViewModel deviceIconViewModel = (DeviceIconViewModel) obj2;
                switch (i) {
                    case 0:
                        Composer composer = (Composer) obj3;
                        int iIntValue = ((Integer) obj4).intValue();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1469905244, iIntValue, -1, "com.android.systemui.volume.panel.component.mediaoutput.ui.composable.ComposableSingletons$MediaOutputComponentKt.lambda$1469905244.<anonymous> (MediaOutputComponent.kt:205)");
                        }
                        SpacerKt.Spacer(SysuiTestTagKt.sysuiResTag(BackgroundKt.m138backgroundbw27NRU(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null), ColorKt.toColor(deviceIconViewModel.getBackgroundColor(), composer, 0), RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(Dp.m4514constructorimpl(16.0f))), deviceIconViewModel instanceof DeviceIconViewModel.IsPlaying ? MediaOutputComponentMotionTestKeys.PLAYING_ICON_BACKGROUND_TAG : MediaOutputComponentMotionTestKeys.IDLE_ICON_BACKGROUND_TAG), composer, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        break;
                    default:
                        Composer composer2 = (Composer) obj3;
                        int iIntValue2 = ((Integer) obj4).intValue();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(291379091, iIntValue2, -1, "com.android.systemui.volume.panel.component.mediaoutput.ui.composable.ComposableSingletons$MediaOutputComponentKt.lambda$291379091.<anonymous> (MediaOutputComponent.kt:239)");
                        }
                        IconKt.m5562IconFNF3uiM(deviceIconViewModel.getIcon(), SysuiTestTagKt.sysuiResTag(SizeKt.m504size3ABfNKs(Modifier.Companion, Dp.m4514constructorimpl(24.0f)), deviceIconViewModel instanceof DeviceIconViewModel.IsPlaying ? MediaOutputComponentMotionTestKeys.PLAYING_ICON_TAG : MediaOutputComponentMotionTestKeys.IDLE_ICON_TAG), ColorKt.toColor(deviceIconViewModel.getIconColor(), composer2, 0), composer2, 0, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        });
        final int i2 = 1;
        lambda$291379091 = ComposableLambdaKt.composableLambdaInstance(291379091, false, new Function4() { // from class: com.android.systemui.volume.panel.component.mediaoutput.ui.composable.ComposableSingletons$MediaOutputComponentKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                DeviceIconViewModel deviceIconViewModel = (DeviceIconViewModel) obj2;
                switch (i2) {
                    case 0:
                        Composer composer = (Composer) obj3;
                        int iIntValue = ((Integer) obj4).intValue();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1469905244, iIntValue, -1, "com.android.systemui.volume.panel.component.mediaoutput.ui.composable.ComposableSingletons$MediaOutputComponentKt.lambda$1469905244.<anonymous> (MediaOutputComponent.kt:205)");
                        }
                        SpacerKt.Spacer(SysuiTestTagKt.sysuiResTag(BackgroundKt.m138backgroundbw27NRU(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null), ColorKt.toColor(deviceIconViewModel.getBackgroundColor(), composer, 0), RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(Dp.m4514constructorimpl(16.0f))), deviceIconViewModel instanceof DeviceIconViewModel.IsPlaying ? MediaOutputComponentMotionTestKeys.PLAYING_ICON_BACKGROUND_TAG : MediaOutputComponentMotionTestKeys.IDLE_ICON_BACKGROUND_TAG), composer, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        break;
                    default:
                        Composer composer2 = (Composer) obj3;
                        int iIntValue2 = ((Integer) obj4).intValue();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(291379091, iIntValue2, -1, "com.android.systemui.volume.panel.component.mediaoutput.ui.composable.ComposableSingletons$MediaOutputComponentKt.lambda$291379091.<anonymous> (MediaOutputComponent.kt:239)");
                        }
                        IconKt.m5562IconFNF3uiM(deviceIconViewModel.getIcon(), SysuiTestTagKt.sysuiResTag(SizeKt.m504size3ABfNKs(Modifier.Companion, Dp.m4514constructorimpl(24.0f)), deviceIconViewModel instanceof DeviceIconViewModel.IsPlaying ? MediaOutputComponentMotionTestKeys.PLAYING_ICON_TAG : MediaOutputComponentMotionTestKeys.IDLE_ICON_TAG), ColorKt.toColor(deviceIconViewModel.getIconColor(), composer2, 0), composer2, 0, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final Function4 getLambda$1469905244$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return lambda$1469905244;
    }

    public final Function4 getLambda$291379091$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return lambda$291379091;
    }
}
