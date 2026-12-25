package com.android.systemui.screencapture.record.smallscreen.ui.compose;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class RecordDetailsColorPickerKt {
    /* JADX WARN: Removed duplicated region for block: B:185:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:199:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007f  */
    /* renamed from: RecordDetailsColorItem-ZpE073E, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m6613RecordDetailsColorItemZpE073E(long r29, boolean r31, androidx.compose.ui.Modifier r32, long r33, androidx.compose.runtime.Composer r35, int r36, int r37) {
        /*
            Method dump skipped, instructions count: 1044
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.smallscreen.ui.compose.RecordDetailsColorPickerKt.m6613RecordDetailsColorItemZpE073E(long, boolean, androidx.compose.ui.Modifier, long, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void RecordDetailsColorPicker(com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsColorPickerViewModel r17, androidx.compose.ui.Modifier r18, androidx.compose.runtime.Composer r19, int r20, int r21) {
        /*
            r0 = r17
            r1 = r20
            r2 = r21
            r3 = 730738268(0x2b8e2e5c, float:1.0102574E-12)
            r4 = r19
            androidx.compose.runtime.Composer r14 = r4.startRestartGroup(r3)
            r4 = r1 & 6
            if (r4 != 0) goto L1e
            boolean r4 = r14.changedInstance(r0)
            if (r4 == 0) goto L1b
            r4 = 4
            goto L1c
        L1b:
            r4 = 2
        L1c:
            r4 = r4 | r1
            goto L1f
        L1e:
            r4 = r1
        L1f:
            r5 = r2 & 2
            if (r5 == 0) goto L28
            r4 = r4 | 48
        L25:
            r6 = r18
            goto L3a
        L28:
            r6 = r1 & 48
            if (r6 != 0) goto L25
            r6 = r18
            boolean r7 = r14.changed(r6)
            if (r7 == 0) goto L37
            r7 = 32
            goto L39
        L37:
            r7 = 16
        L39:
            r4 = r4 | r7
        L3a:
            r7 = r4 & 19
            r8 = 18
            r9 = 0
            r10 = 1
            if (r7 == r8) goto L44
            r7 = r10
            goto L45
        L44:
            r7 = r9
        L45:
            r8 = r4 & 1
            boolean r7 = r14.shouldExecute(r7, r8)
            if (r7 == 0) goto La6
            if (r5 == 0) goto L52
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            goto L53
        L52:
            r5 = r6
        L53:
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L5f
            r6 = -1
            java.lang.String r7 = "com.android.systemui.screencapture.record.smallscreen.ui.compose.RecordDetailsColorPicker (RecordDetailsColorPicker.kt:53)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r4, r6, r7)
        L5f:
            androidx.compose.material3.MaterialTheme r3 = androidx.compose.material3.MaterialTheme.INSTANCE
            androidx.compose.material3.ColorScheme r3 = r3.getColorScheme(r14, r9)
            long r6 = r3.m1189getSurface0d7_KjU()
            r3 = 1105199104(0x41e00000, float:28.0)
            float r3 = androidx.compose.ui.unit.Dp.m4514constructorimpl(r3)
            androidx.compose.foundation.shape.RoundedCornerShape r3 = androidx.compose.foundation.shape.RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(r3)
            com.android.systemui.screencapture.record.smallscreen.ui.compose.RecordDetailsColorPickerKt$$ExternalSyntheticLambda2 r8 = new com.android.systemui.screencapture.record.smallscreen.ui.compose.RecordDetailsColorPickerKt$$ExternalSyntheticLambda2
            r8.<init>()
            r8.f$0 = r5
            r8.f$1 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r9 = 54
            r11 = -2100715103(0xffffffff82c9a1a1, float:-2.9627066E-37)
            androidx.compose.runtime.internal.ComposableLambda r13 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r11, r10, r8, r14, r9)
            int r4 = r4 >> 3
            r4 = r4 & 14
            r8 = 12582912(0xc00000, float:1.7632415E-38)
            r15 = r4 | r8
            r16 = 120(0x78, float:1.68E-43)
            r8 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r4 = r5
            r5 = r3
            androidx.compose.material3.SurfaceKt.m1638SurfaceT9BRK9s(r4, r5, r6, r8, r10, r11, r12, r13, r14, r15, r16)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto Laa
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Laa
        La6:
            r14.skipToGroupEnd()
            r4 = r6
        Laa:
            androidx.compose.runtime.ScopeUpdateScope r3 = r14.endRestartGroup()
            if (r3 == 0) goto Lc3
            com.android.systemui.screencapture.record.smallscreen.ui.compose.RecordDetailsColorPickerKt$$ExternalSyntheticLambda3 r5 = new com.android.systemui.screencapture.record.smallscreen.ui.compose.RecordDetailsColorPickerKt$$ExternalSyntheticLambda3
            r5.<init>()
            r5.f$0 = r0
            r5.f$1 = r4
            r5.f$2 = r1
            r5.f$3 = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            r3.updateScope(r5)
        Lc3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.smallscreen.ui.compose.RecordDetailsColorPickerKt.RecordDetailsColorPicker(com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsColorPickerViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }
}
