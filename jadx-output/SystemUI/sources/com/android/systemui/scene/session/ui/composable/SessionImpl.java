package com.android.systemui.scene.session.ui.composable;

import com.android.systemui.scene.session.shared.SessionStorage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SessionImpl implements Session {
    private final SessionStorage storage;

    public SessionImpl(SessionStorage sessionStorage) {
        this.storage = sessionStorage;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c4  */
    @Override // com.android.systemui.scene.session.ui.composable.Session
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> T rememberSession(java.lang.String r4, java.lang.Object[] r5, kotlin.jvm.functions.Function0 r6, androidx.compose.runtime.Composer r7, int r8) {
        /*
            r3 = this;
            r0 = 371275213(0x162135cd, float:1.3022453E-25)
            r7.startReplaceGroup(r0)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L12
            r1 = -1
            java.lang.String r2 = "com.android.systemui.scene.session.ui.composable.SessionImpl.rememberSession (Session.kt:214)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r8, r1, r2)
        L12:
            com.android.systemui.scene.session.shared.SessionStorage r3 = r3.storage
            java.util.Map r3 = r3.getStorage()
            r8 = 0
            int r0 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r7, r8)
            if (r4 == 0) goto L25
            int r1 = r4.length()
            if (r1 != 0) goto L2e
        L25:
            r4 = 36
            kotlin.text.CharsKt__CharJVMKt.checkRadix(r4)
            java.lang.String r4 = java.lang.Integer.toString(r0, r4)
        L2e:
            boolean r0 = r3.containsKey(r4)
            if (r0 != 0) goto L87
            r0 = 1119583408(0x42bb7cb0, float:93.74353)
            r7.startReplaceGroup(r0)
            java.lang.Object r6 = r6.invoke()
            boolean r0 = r7.changedInstance(r3)
            boolean r1 = r7.changed(r4)
            r0 = r0 | r1
            boolean r1 = r7.changedInstance(r5)
            r0 = r0 | r1
            boolean r1 = r7.changedInstance(r6)
            r0 = r0 | r1
            java.lang.Object r1 = r7.rememberedValue()
            if (r0 != 0) goto L5f
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L72
        L5f:
            com.android.systemui.scene.session.ui.composable.SessionImpl$$ExternalSyntheticLambda0 r1 = new com.android.systemui.scene.session.ui.composable.SessionImpl$$ExternalSyntheticLambda0
            r1.<init>()
            r1.f$0 = r3
            r1.f$1 = r4
            r1.f$2 = r5
            r1.f$3 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            r7.updateRememberedValue(r1)
        L72:
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.runtime.EffectsKt.SideEffect(r1, r7, r8)
            r7.endReplaceGroup()
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L83
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L83:
            r7.endReplaceGroup()
            return r6
        L87:
            r0 = 1110910197(0x423724f5, float:45.78609)
            r7.startReplaceGroup(r0)
            r7.endReplaceGroup()
            java.lang.Object r3 = r3.get(r4)
            r3.getClass()
            com.android.systemui.scene.session.shared.SessionStorage$StorageEntry r3 = (com.android.systemui.scene.session.shared.SessionStorage.StorageEntry) r3
            java.lang.Object[] r4 = r3.getKeys()
            boolean r4 = java.util.Arrays.equals(r5, r4)
            if (r4 != 0) goto Le8
            r4 = 1119964925(0x42c14efd, float:96.654274)
            r7.startReplaceGroup(r4)
            java.lang.Object r4 = r6.invoke()
            boolean r5 = r7.changedInstance(r3)
            boolean r6 = r7.changedInstance(r4)
            r5 = r5 | r6
            java.lang.Object r6 = r7.rememberedValue()
            if (r5 != 0) goto Lc4
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r6 != r5) goto Ld3
        Lc4:
            com.android.systemui.scene.session.ui.composable.SessionImpl$$ExternalSyntheticLambda1 r6 = new com.android.systemui.scene.session.ui.composable.SessionImpl$$ExternalSyntheticLambda1
            r6.<init>()
            r6.f$0 = r3
            r6.f$1 = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            r7.updateRememberedValue(r6)
        Ld3:
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
            androidx.compose.runtime.EffectsKt.SideEffect(r6, r7, r8)
            r7.endReplaceGroup()
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto Le4
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Le4:
            r7.endReplaceGroup()
            return r4
        Le8:
            r7.startReplaceGroup(r0)
            r7.endReplaceGroup()
            java.lang.Object r3 = r3.getStored()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto Lfb
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lfb:
            r7.endReplaceGroup()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.scene.session.ui.composable.SessionImpl.rememberSession(java.lang.String, java.lang.Object[], kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):java.lang.Object");
    }
}
