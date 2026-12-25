package com.android.systemui.accessibility.shortcutchooser.ui.composable;

import android.accessibilityservice.AccessibilityServiceInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ServiceWarningDialogContentKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ AccessibilityServiceInfo f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ Function0 f$2;

    /* JADX WARN: Removed duplicated region for block: B:15:0x004a  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r9, java.lang.Object r10) {
        /*
            r8 = this;
            android.accessibilityservice.AccessibilityServiceInfo r0 = r8.f$0
            kotlin.jvm.functions.Function0 r1 = r8.f$1
            kotlin.jvm.functions.Function0 r8 = r8.f$2
            r5 = r9
            androidx.compose.runtime.Composer r5 = (androidx.compose.runtime.Composer) r5
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r9 = r10.intValue()
            r10 = r9 & 3
            r2 = 2
            if (r10 == r2) goto L16
            r10 = 1
            goto L17
        L16:
            r10 = 0
        L17:
            r2 = r9 & 1
            boolean r10 = r5.shouldExecute(r10, r2)
            if (r10 == 0) goto L77
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L2e
            r10 = -1
            java.lang.String r2 = "com.android.systemui.accessibility.shortcutchooser.ui.composable.ServiceWarningDialogContent.<anonymous> (ServiceWarningDialogContent.kt:41)"
            r3 = -570882736(0xffffffffddf90550, float:-2.2429795E18)
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r9, r10, r2)
        L2e:
            boolean r9 = r5.changedInstance(r0)
            boolean r10 = r5.changed(r1)
            r9 = r9 | r10
            boolean r10 = r5.changed(r8)
            r9 = r9 | r10
            java.lang.Object r10 = r5.rememberedValue()
            if (r9 != 0) goto L4a
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r10 != r9) goto L5b
        L4a:
            com.android.systemui.accessibility.shortcutchooser.ui.composable.ServiceWarningDialogContentKt$$ExternalSyntheticLambda2 r10 = new com.android.systemui.accessibility.shortcutchooser.ui.composable.ServiceWarningDialogContentKt$$ExternalSyntheticLambda2
            r10.<init>()
            r10.f$0 = r0
            r10.f$1 = r1
            r10.f$2 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.updateRememberedValue(r10)
        L5b:
            r2 = r10
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            java.lang.String r9 = "service_warning_dialog"
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.platform.TestTagKt.testTag(r8, r9)
            r6 = 48
            r7 = 4
            r4 = 0
            androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(r2, r3, r4, r5, r6, r7)
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L7a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L7a
        L77:
            r5.skipToGroupEnd()
        L7a:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.accessibility.shortcutchooser.ui.composable.ServiceWarningDialogContentKt$$ExternalSyntheticLambda0.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
