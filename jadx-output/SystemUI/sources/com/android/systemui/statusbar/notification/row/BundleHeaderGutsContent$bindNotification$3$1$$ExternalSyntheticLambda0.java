package com.android.systemui.statusbar.notification.row;

import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderGutsViewModel;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BundleHeaderGutsContent$bindNotification$3$1$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BundleHeaderGutsViewModel f$0;

    public /* synthetic */ BundleHeaderGutsContent$bindNotification$3$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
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
            r2 = -2045466600(0xffffffff8614a818, float:-2.7959202E-35)
            r3 = 2
            r4 = 0
            r5 = 1
            com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderGutsViewModel r6 = r6.f$0
            androidx.compose.runtime.Composer r7 = (androidx.compose.runtime.Composer) r7
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            switch(r0) {
                case 0: goto L6a;
                default: goto L16;
            }
        L16:
            r0 = r8 & 3
            if (r0 == r3) goto L1c
            r0 = r5
            goto L1d
        L1c:
            r0 = r4
        L1d:
            r3 = r8 & 1
            boolean r0 = r7.shouldExecute(r0, r3)
            if (r0 == 0) goto L64
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L30
            java.lang.String r0 = "com.android.systemui.statusbar.notification.row.BundleHeaderGutsContent.bindNotification.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BundleHeaderGutsContent.kt:69)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r8, r1, r0)
        L30:
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            boolean r0 = r7.changed(r6)
            java.lang.Object r1 = r7.rememberedValue()
            if (r0 != 0) goto L44
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L51
        L44:
            com.android.systemui.statusbar.notification.row.BundleHeaderGutsContent$bindNotification$3$1$$ExternalSyntheticLambda2 r1 = new com.android.systemui.statusbar.notification.row.BundleHeaderGutsContent$bindNotification$3$1$$ExternalSyntheticLambda2
            r1.<init>()
            r1.f$0 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            r7.updateRememberedValue(r1)
        L51:
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.ui.Modifier r8 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics(r8, r5, r1)
            com.android.systemui.notifications.ui.composable.row.BundleHeaderGutsKt.BundleHeaderGuts(r6, r8, r7, r4, r4)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L67
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L67
        L64:
            r7.skipToGroupEnd()
        L67:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L6a:
            r0 = r8 & 3
            if (r0 == r3) goto L70
            r0 = r5
            goto L71
        L70:
            r0 = r4
        L71:
            r3 = r8 & 1
            boolean r0 = r7.shouldExecute(r0, r3)
            if (r0 == 0) goto La6
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L87
            r0 = 1281666594(0x4c64ae22, float:5.9947144E7)
            java.lang.String r3 = "com.android.systemui.statusbar.notification.row.BundleHeaderGutsContent.bindNotification.<anonymous>.<anonymous>.<anonymous> (BundleHeaderGutsContent.kt:68)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r8, r1, r3)
        L87:
            com.android.systemui.statusbar.notification.row.BundleHeaderGutsContent$bindNotification$3$1$$ExternalSyntheticLambda0 r8 = new com.android.systemui.statusbar.notification.row.BundleHeaderGutsContent$bindNotification$3$1$$ExternalSyntheticLambda0
            r8.<init>(r5)
            r8.f$0 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            r6 = 54
            androidx.compose.runtime.internal.ComposableLambda r6 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r2, r5, r8, r7, r6)
            r8 = 48
            com.android.compose.theme.PlatformThemeKt.PlatformTheme(r4, r6, r7, r8, r5)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto La9
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto La9
        La6:
            r7.skipToGroupEnd()
        La9:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.row.BundleHeaderGutsContent$bindNotification$3$1$$ExternalSyntheticLambda0.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
