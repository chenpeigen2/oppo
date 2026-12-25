package com.android.systemui.dreams.ui.activity;

import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DreamSetupActivity$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DreamSetupActivity f$0;

    public /* synthetic */ DreamSetupActivity$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r7, java.lang.Object r8) {
        /*
            r6 = this;
            int r0 = r6.$r8$classId
            r1 = -1
            r2 = -667866782(0xffffffffd8312962, float:-7.791652E14)
            r3 = 2
            r4 = 0
            r5 = 1
            com.android.systemui.dreams.ui.activity.DreamSetupActivity r6 = r6.f$0
            androidx.compose.runtime.Composer r7 = (androidx.compose.runtime.Composer) r7
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            switch(r0) {
                case 0: goto L65;
                default: goto L16;
            }
        L16:
            int r0 = com.android.systemui.dreams.ui.activity.DreamSetupActivity.$r8$clinit
            r0 = r8 & 3
            if (r0 == r3) goto L1d
            goto L1e
        L1d:
            r5 = r4
        L1e:
            r0 = r8 & 1
            boolean r0 = r7.shouldExecute(r5, r0)
            if (r0 == 0) goto L5f
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L31
            java.lang.String r0 = "com.android.systemui.dreams.ui.activity.DreamSetupActivity.onCreate.<anonymous>.<anonymous> (DreamSetupActivity.kt:43)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r8, r1, r0)
        L31:
            boolean r8 = r7.changedInstance(r6)
            java.lang.Object r0 = r7.rememberedValue()
            if (r8 != 0) goto L43
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            if (r0 != r8) goto L50
        L43:
            com.android.systemui.dreams.ui.activity.DreamSetupActivity$$ExternalSyntheticLambda3 r0 = new com.android.systemui.dreams.ui.activity.DreamSetupActivity$$ExternalSyntheticLambda3
            r0.<init>()
            r0.f$0 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            r7.updateRememberedValue(r0)
        L50:
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            com.android.systemui.dreams.ui.compose.DreamSetupScreenKt.DreamSetupScreen(r0, r7, r4)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L62
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L62
        L5f:
            r7.skipToGroupEnd()
        L62:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L65:
            int r0 = com.android.systemui.dreams.ui.activity.DreamSetupActivity.$r8$clinit
            r0 = r8 & 3
            if (r0 == r3) goto L6d
            r0 = r5
            goto L6e
        L6d:
            r0 = r4
        L6e:
            r3 = r8 & 1
            boolean r0 = r7.shouldExecute(r0, r3)
            if (r0 == 0) goto La3
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L84
            r0 = -632485780(0xffffffffda4d086c, float:-1.4427908E16)
            java.lang.String r3 = "com.android.systemui.dreams.ui.activity.DreamSetupActivity.onCreate.<anonymous> (DreamSetupActivity.kt:42)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r8, r1, r3)
        L84:
            com.android.systemui.dreams.ui.activity.DreamSetupActivity$$ExternalSyntheticLambda1 r8 = new com.android.systemui.dreams.ui.activity.DreamSetupActivity$$ExternalSyntheticLambda1
            r8.<init>(r5)
            r8.f$0 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            r6 = 54
            androidx.compose.runtime.internal.ComposableLambda r6 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r2, r5, r8, r7, r6)
            r8 = 48
            com.android.compose.theme.PlatformThemeKt.PlatformTheme(r4, r6, r7, r8, r5)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto La6
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto La6
        La3:
            r7.skipToGroupEnd()
        La6:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.dreams.ui.activity.DreamSetupActivity$$ExternalSyntheticLambda1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
