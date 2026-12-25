package com.android.systemui.common.ui.compose;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class SelectedUserAwareInputConnectionKt {
    /* JADX WARN: Removed duplicated region for block: B:33:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SelectedUserAwareInputConnection(int r7, kotlin.jvm.functions.Function2 r8, androidx.compose.runtime.Composer r9, int r10) {
        /*
            r0 = 1182961154(0x46828e02, float:16711.004)
            androidx.compose.runtime.Composer r9 = r9.startRestartGroup(r0)
            r1 = r10 & 6
            r2 = 4
            if (r1 != 0) goto L17
            boolean r1 = r9.changed(r7)
            if (r1 == 0) goto L14
            r1 = r2
            goto L15
        L14:
            r1 = 2
        L15:
            r1 = r1 | r10
            goto L18
        L17:
            r1 = r10
        L18:
            r3 = r10 & 48
            if (r3 != 0) goto L28
            boolean r3 = r9.changedInstance(r8)
            if (r3 == 0) goto L25
            r3 = 32
            goto L27
        L25:
            r3 = 16
        L27:
            r1 = r1 | r3
        L28:
            r3 = r1 & 19
            r4 = 18
            r5 = 0
            r6 = 1
            if (r3 == r4) goto L32
            r3 = r6
            goto L33
        L32:
            r3 = r5
        L33:
            r4 = r1 & 1
            boolean r3 = r9.shouldExecute(r3, r4)
            if (r3 == 0) goto L8b
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L47
            r3 = -1
            java.lang.String r4 = "com.android.systemui.common.ui.compose.SelectedUserAwareInputConnection (SelectedUserAwareInputConnection.kt:49)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r3, r4)
        L47:
            r0 = r1 & 14
            if (r0 != r2) goto L4c
            r5 = r6
        L4c:
            java.lang.Object r0 = r9.rememberedValue()
            if (r5 != 0) goto L5a
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r0 != r1) goto L67
        L5a:
            com.android.systemui.common.ui.compose.SelectedUserAwareInputConnectionKt$SelectedUserAwareInputConnection$1$1 r0 = new com.android.systemui.common.ui.compose.SelectedUserAwareInputConnectionKt$SelectedUserAwareInputConnection$1$1
            r0.<init>()
            r0.$selectedUserId = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateRememberedValue(r0)
        L67:
            androidx.compose.ui.platform.PlatformTextInputInterceptor r0 = (androidx.compose.ui.platform.PlatformTextInputInterceptor) r0
            com.android.systemui.common.ui.compose.SelectedUserAwareInputConnectionKt$$ExternalSyntheticLambda0 r1 = new com.android.systemui.common.ui.compose.SelectedUserAwareInputConnectionKt$$ExternalSyntheticLambda0
            r1.<init>()
            r1.f$0 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r2 = 54
            r3 = 1346161880(0x503cccd8, float:1.2670165E10)
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r3, r6, r1, r9, r2)
            r2 = 48
            androidx.compose.ui.platform.PlatformTextInputModifierNodeKt.InterceptPlatformTextInput(r0, r1, r9, r2)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L8e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L8e
        L8b:
            r9.skipToGroupEnd()
        L8e:
            androidx.compose.runtime.ScopeUpdateScope r9 = r9.endRestartGroup()
            if (r9 == 0) goto La5
            com.android.systemui.common.ui.compose.SelectedUserAwareInputConnectionKt$$ExternalSyntheticLambda1 r0 = new com.android.systemui.common.ui.compose.SelectedUserAwareInputConnectionKt$$ExternalSyntheticLambda1
            r0.<init>()
            r0.f$0 = r7
            r0.f$1 = r8
            r0.f$2 = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateScope(r0)
        La5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.common.ui.compose.SelectedUserAwareInputConnectionKt.SelectedUserAwareInputConnection(int, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int):void");
    }
}
