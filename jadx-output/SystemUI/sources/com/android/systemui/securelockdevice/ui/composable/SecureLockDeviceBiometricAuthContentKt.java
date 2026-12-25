package com.android.systemui.securelockdevice.ui.composable;

import android.view.View;
import com.android.internal.jank.InteractionJankMonitor;
import kotlin.jvm.functions.Function0;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class SecureLockDeviceBiometricAuthContentKt {
    public static final long TO_BOUNCER_DURATION;
    public static final long TO_GONE_DURATION;

    static {
        Duration.Companion companion = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        TO_BOUNCER_DURATION = DurationKt.toDuration(400, durationUnit);
        TO_GONE_DURATION = DurationKt.toDuration(500, durationUnit);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0265  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void BiometricIconLottie(com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel r26, androidx.compose.ui.Modifier r27, androidx.compose.runtime.Composer r28, int r29) {
        /*
            Method dump skipped, instructions count: 670
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.securelockdevice.ui.composable.SecureLockDeviceBiometricAuthContentKt.BiometricIconLottie(com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v34 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ButtonArea(com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel r33, androidx.compose.ui.Modifier r34, androidx.compose.runtime.Composer r35, int r36, int r37) {
        /*
            Method dump skipped, instructions count: 728
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.securelockdevice.ui.composable.SecureLockDeviceBiometricAuthContentKt.ButtonArea(com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SecureLockDeviceContent(com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel r20, androidx.compose.ui.Modifier r21, androidx.compose.runtime.Composer r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.securelockdevice.ui.composable.SecureLockDeviceBiometricAuthContentKt.SecureLockDeviceContent(com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void UdfpsA11yOverlay(com.android.systemui.deviceentry.ui.viewmodel.AlternateBouncerUdfpsAccessibilityOverlayViewModel r8, androidx.compose.ui.Modifier r9, androidx.compose.runtime.Composer r10, int r11, int r12) {
        /*
            r0 = -1070274362(0xffffffffc034e8c6, float:-2.8267074)
            androidx.compose.runtime.Composer r4 = r10.startRestartGroup(r0)
            r10 = r11 & 6
            r7 = 2
            if (r10 != 0) goto L17
            boolean r10 = r4.changedInstance(r8)
            if (r10 == 0) goto L14
            r10 = 4
            goto L15
        L14:
            r10 = r7
        L15:
            r10 = r10 | r11
            goto L18
        L17:
            r10 = r11
        L18:
            r1 = r12 & 2
            if (r1 == 0) goto L1f
            r10 = r10 | 48
            goto L2f
        L1f:
            r2 = r11 & 48
            if (r2 != 0) goto L2f
            boolean r2 = r4.changed(r9)
            if (r2 == 0) goto L2c
            r2 = 32
            goto L2e
        L2c:
            r2 = 16
        L2e:
            r10 = r10 | r2
        L2f:
            r2 = r10 & 19
            r3 = 18
            r5 = 0
            if (r2 == r3) goto L38
            r2 = 1
            goto L39
        L38:
            r2 = r5
        L39:
            r3 = r10 & 1
            boolean r2 = r4.shouldExecute(r2, r3)
            if (r2 == 0) goto L86
            if (r1 == 0) goto L45
            androidx.compose.ui.Modifier$Companion r9 = androidx.compose.ui.Modifier.Companion
        L45:
            r2 = r9
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L52
            r9 = -1
            java.lang.String r1 = "com.android.systemui.securelockdevice.ui.composable.UdfpsA11yOverlay (SecureLockDeviceBiometricAuthContent.kt:385)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r10, r9, r1)
        L52:
            boolean r9 = r4.changedInstance(r8)
            java.lang.Object r0 = r4.rememberedValue()
            if (r9 != 0) goto L64
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r0 != r9) goto L71
        L64:
            com.android.systemui.securelockdevice.ui.composable.SecureLockDeviceBiometricAuthContentKt$$ExternalSyntheticLambda0 r0 = new com.android.systemui.securelockdevice.ui.composable.SecureLockDeviceBiometricAuthContentKt$$ExternalSyntheticLambda0
            r0.<init>(r5)
            r0.f$0 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.updateRememberedValue(r0)
        L71:
            r1 = r0
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r5 = r10 & 112(0x70, float:1.57E-43)
            r6 = 4
            r3 = 0
            androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(r1, r2, r3, r4, r5, r6)
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L84
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L84:
            r9 = r2
            goto L89
        L86:
            r4.skipToGroupEnd()
        L89:
            androidx.compose.runtime.ScopeUpdateScope r10 = r4.endRestartGroup()
            if (r10 == 0) goto La2
            com.android.systemui.securelockdevice.ui.composable.SecureLockDeviceBiometricAuthContentKt$$ExternalSyntheticLambda6 r0 = new com.android.systemui.securelockdevice.ui.composable.SecureLockDeviceBiometricAuthContentKt$$ExternalSyntheticLambda6
            r0.<init>(r7)
            r0.f$0 = r8
            r0.f$1 = r9
            r0.f$2 = r11
            r0.f$3 = r12
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.updateScope(r0)
        La2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.securelockdevice.ui.composable.SecureLockDeviceBiometricAuthContentKt.UdfpsA11yOverlay(com.android.systemui.deviceentry.ui.viewmodel.AlternateBouncerUdfpsAccessibilityOverlayViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void handleJankMonitoring(boolean z, boolean z2, boolean z3, boolean z4, InteractionJankMonitor interactionJankMonitor, View view, Function0 function0) {
        if (!z && z3) {
            interactionJankMonitor.begin(view, 149);
            return;
        }
        if (z && z2) {
            interactionJankMonitor.end(149);
            return;
        }
        if (z && !z3) {
            if (z4) {
                interactionJankMonitor.begin(view, 150);
            }
        } else if (!z && z2 && z4) {
            interactionJankMonitor.end(150);
            function0.invoke();
        }
    }
}
