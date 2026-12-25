package com.android.systemui.settings.brightness;

import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;
import com.android.systemui.brightness.ui.compose.BrightnessSliderDimensions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ComposeDialogComposableProviderKt {
    private static final BrightnessSliderDimensions expandedAudioDialogDimensions = new BrightnessSliderDimensions(DpKt.m4523DpSizeYgX7TsA(Dp.m4514constructorimpl(24.0f), Dp.m4514constructorimpl(24.0f)), Dp.m4514constructorimpl(40.0f), Dp.m4514constructorimpl(3.0f), Dp.m4514constructorimpl(32.0f), Dp.m4514constructorimpl(-4.0f), Dp.m4514constructorimpl(28.0f), Dp.m4514constructorimpl(12.0f), Dp.m4514constructorimpl(4.0f));

    /* JADX WARN: Removed duplicated region for block: B:27:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void BrightnessSliderForDialog(com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel.Factory r9, com.android.systemui.brightness.ui.compose.BrightnessSliderDimensions r10, androidx.compose.runtime.Composer r11, int r12) {
        /*
            r0 = 960079065(0x3939a4d9, float:1.7704385E-4)
            androidx.compose.runtime.Composer r5 = r11.startRestartGroup(r0)
            boolean r11 = r5.changed(r9)
            r1 = 4
            if (r11 == 0) goto L10
            r11 = r1
            goto L11
        L10:
            r11 = 2
        L11:
            r11 = r11 | r12
            boolean r12 = r5.changed(r10)
            if (r12 == 0) goto L1b
            r12 = 32
            goto L1d
        L1b:
            r12 = 16
        L1d:
            r11 = r11 | r12
            r12 = r11 & 19
            r2 = 18
            r3 = 0
            r8 = 1
            if (r12 == r2) goto L28
            r12 = r8
            goto L29
        L28:
            r12 = r3
        L29:
            r2 = r11 & 1
            boolean r12 = r5.shouldExecute(r12, r2)
            if (r12 == 0) goto L9f
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L3d
            r12 = -1
            java.lang.String r2 = "com.android.systemui.settings.brightness.BrightnessSliderForDialog (ComposeDialogComposableProvider.kt:47)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r11, r12, r2)
        L3d:
            r12 = r11 & 14
            if (r12 == r1) goto L42
            goto L43
        L42:
            r3 = r8
        L43:
            java.lang.Object r12 = r5.rememberedValue()
            if (r3 != 0) goto L51
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r12 != r0) goto L5e
        L51:
            com.android.systemui.settings.brightness.ComposeDialogComposableProviderKt$$ExternalSyntheticLambda0 r12 = new com.android.systemui.settings.brightness.ComposeDialogComposableProviderKt$$ExternalSyntheticLambda0
            r12.<init>()
            r12.f$0 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.updateRememberedValue(r12)
        L5e:
            r4 = r12
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r6 = 6
            r7 = 6
            java.lang.String r1 = "BrightnessDialog.viewModel"
            r2 = 0
            r3 = 0
            java.lang.Object r12 = com.android.systemui.lifecycle.SysUiViewModelKt.rememberViewModel(r1, r2, r3, r4, r5, r6, r7)
            r1 = r12
            com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel r1 = (com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel) r1
            com.android.systemui.brightness.ui.compose.ContainerColors$Companion r12 = com.android.systemui.brightness.ui.compose.ContainerColors.Companion
            r0 = 6
            long r2 = r12.getDefaultContainerColor(r5, r0)
            com.android.systemui.brightness.ui.compose.ContainerColors r3 = r12.m5550singleColor8_81llA(r2)
            androidx.compose.ui.Modifier$Companion r12 = androidx.compose.ui.Modifier.Companion
            r2 = 0
            r4 = 0
            androidx.compose.ui.Modifier r12 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r12, r2, r8, r4)
            r2 = 1090519040(0x41000000, float:8.0)
            float r2 = androidx.compose.ui.unit.Dp.m4514constructorimpl(r2)
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.PaddingKt.m464padding3ABfNKs(r12, r2)
            int r11 = r11 << r0
            r11 = r11 & 7168(0x1c00, float:1.0045E-41)
            r6 = r11 | 48
            r7 = 0
            r4 = r10
            com.android.systemui.brightness.ui.compose.BrightnessSliderKt.BrightnessSliderContainer(r1, r2, r3, r4, r5, r6, r7)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto La3
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto La3
        L9f:
            r4 = r10
            r5.skipToGroupEnd()
        La3:
            androidx.compose.runtime.ScopeUpdateScope r10 = r5.endRestartGroup()
            if (r10 == 0) goto Lb8
            com.android.systemui.settings.brightness.ComposeDialogComposableProviderKt$$ExternalSyntheticLambda1 r11 = new com.android.systemui.settings.brightness.ComposeDialogComposableProviderKt$$ExternalSyntheticLambda1
            r11.<init>()
            r11.f$0 = r9
            r11.f$1 = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.updateScope(r11)
        Lb8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.settings.brightness.ComposeDialogComposableProviderKt.BrightnessSliderForDialog(com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel$Factory, com.android.systemui.brightness.ui.compose.BrightnessSliderDimensions, androidx.compose.runtime.Composer, int):void");
    }
}
