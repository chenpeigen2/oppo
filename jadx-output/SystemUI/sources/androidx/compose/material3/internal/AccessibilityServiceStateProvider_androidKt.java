package androidx.compose.material3.internal;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class AccessibilityServiceStateProvider_androidKt {
    private static final String SwitchAccessActivityName = "SwitchAccess";
    private static final String VoiceAccessActivityName = "VoiceAccess";

    /* JADX WARN: Removed duplicated region for block: B:34:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ObserveState(androidx.lifecycle.LifecycleOwner r7, kotlin.jvm.functions.Function1 r8, kotlin.jvm.functions.Function0 r9, androidx.compose.runtime.Composer r10, int r11) {
        /*
            r0 = -1868327245(0xffffffff90a396b3, float:-6.452435E-29)
            androidx.compose.runtime.Composer r10 = r10.startRestartGroup(r0)
            boolean r1 = r10.changedInstance(r7)
            if (r1 == 0) goto Lf
            r1 = 4
            goto L10
        Lf:
            r1 = 2
        L10:
            r11 = r11 | r1
            boolean r1 = r10.changedInstance(r8)
            r2 = 32
            if (r1 == 0) goto L1b
            r1 = r2
            goto L1d
        L1b:
            r1 = 16
        L1d:
            r11 = r11 | r1
            boolean r1 = r10.changedInstance(r9)
            r3 = 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L28
            r1 = r3
            goto L2a
        L28:
            r1 = 128(0x80, float:1.8E-43)
        L2a:
            r11 = r11 | r1
            r1 = r11 & 147(0x93, float:2.06E-43)
            r4 = 146(0x92, float:2.05E-43)
            r5 = 0
            r6 = 1
            if (r1 == r4) goto L35
            r1 = r6
            goto L36
        L35:
            r1 = r5
        L36:
            r4 = r11 & 1
            boolean r1 = r10.shouldExecute(r1, r4)
            if (r1 == 0) goto L8c
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L4a
            r1 = -1
            java.lang.String r4 = "androidx.compose.material3.internal.ObserveState (AccessibilityServiceStateProvider.android.kt:82)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r11, r1, r4)
        L4a:
            r0 = r11 & 112(0x70, float:1.57E-43)
            if (r0 != r2) goto L50
            r0 = r6
            goto L51
        L50:
            r0 = r5
        L51:
            boolean r1 = r10.changedInstance(r7)
            r0 = r0 | r1
            r1 = r11 & 896(0x380, float:1.256E-42)
            if (r1 != r3) goto L5b
            r5 = r6
        L5b:
            r0 = r0 | r5
            java.lang.Object r1 = r10.rememberedValue()
            if (r0 != 0) goto L6a
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L7b
        L6a:
            androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt$$ExternalSyntheticLambda2 r1 = new androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt$$ExternalSyntheticLambda2
            r1.<init>()
            r1.f$0 = r7
            r1.f$1 = r8
            r1.f$2 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.updateRememberedValue(r1)
        L7b:
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r11 = r11 & 14
            androidx.compose.runtime.EffectsKt.DisposableEffect(r7, r1, r10, r11)
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L8f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L8f
        L8c:
            r10.skipToGroupEnd()
        L8f:
            androidx.compose.runtime.ScopeUpdateScope r10 = r10.endRestartGroup()
            if (r10 == 0) goto La6
            androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt$$ExternalSyntheticLambda3 r11 = new androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt$$ExternalSyntheticLambda3
            r11.<init>()
            r11.f$0 = r7
            r11.f$1 = r8
            r11.f$2 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.updateScope(r11)
        La6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt.ObserveState(androidx.lifecycle.LifecycleOwner, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.runtime.State rememberAccessibilityServiceState(boolean r5, boolean r6, boolean r7, androidx.compose.runtime.Composer r8, int r9, int r10) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt.rememberAccessibilityServiceState(boolean, boolean, boolean, androidx.compose.runtime.Composer, int, int):androidx.compose.runtime.State");
    }
}
