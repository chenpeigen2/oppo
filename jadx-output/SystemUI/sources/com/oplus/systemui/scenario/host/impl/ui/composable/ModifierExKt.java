package com.oplus.systemui.scenario.host.impl.ui.composable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class ModifierExKt {
    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> androidx.compose.ui.Modifier interceptInputDuringAnimation(androidx.compose.ui.Modifier r3, androidx.compose.animation.core.Transition r4, java.lang.String r5, androidx.compose.runtime.Composer r6, int r7, int r8) {
        /*
            r8 = r8 & 2
            if (r8 == 0) goto L6
            java.lang.String r5 = "Modifier"
        L6:
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L15
            r8 = -1
            java.lang.String r0 = "com.oplus.systemui.scenario.host.impl.ui.composable.interceptInputDuringAnimation (ModifierEx.kt:33)"
            r1 = -553009965(0xffffffffdf09bcd3, float:-9.92504E18)
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r7, r8, r0)
        L15:
            int r8 = r7 >> 3
            r8 = r8 & 14
            androidx.compose.runtime.State r4 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r4, r6, r8)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            boolean r0 = r6.changed(r4)
            r1 = r7 & 896(0x380, float:1.256E-42)
            r1 = r1 ^ 384(0x180, float:5.38E-43)
            r2 = 256(0x100, float:3.59E-43)
            if (r1 <= r2) goto L31
            boolean r1 = r6.changed(r5)
            if (r1 != 0) goto L35
        L31:
            r7 = r7 & 384(0x180, float:5.38E-43)
            if (r7 != r2) goto L37
        L35:
            r7 = 1
            goto L38
        L37:
            r7 = 0
        L38:
            r7 = r7 | r0
            java.lang.Object r0 = r6.rememberedValue()
            if (r7 != 0) goto L47
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r0 != r7) goto L56
        L47:
            com.oplus.systemui.scenario.host.impl.ui.composable.ModifierExKt$interceptInputDuringAnimation$1$1 r0 = new com.oplus.systemui.scenario.host.impl.ui.composable.ModifierExKt$interceptInputDuringAnimation$1$1
            r0.<init>()
            r0.$label = r5
            r0.$currentTransition$delegate = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.updateRememberedValue(r0)
        L56:
            androidx.compose.ui.input.pointer.PointerInputEventHandler r0 = (androidx.compose.ui.input.pointer.PointerInputEventHandler) r0
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(r3, r8, r0)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L65
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L65:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.scenario.host.impl.ui.composable.ModifierExKt.interceptInputDuringAnimation(androidx.compose.ui.Modifier, androidx.compose.animation.core.Transition, java.lang.String, androidx.compose.runtime.Composer, int, int):androidx.compose.ui.Modifier");
    }
}
