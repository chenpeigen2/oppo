package com.android.systemui.notifications.ui.composable.row;

import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationRowPrimitivesKt$$ExternalSyntheticLambda4 implements Function3 {
    public /* synthetic */ long f$0;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            r4 = this;
            long r0 = r4.f$0
            com.android.compose.animation.scene.ElementScope r5 = (com.android.compose.animation.scene.ElementScope) r5
            androidx.compose.runtime.Composer r6 = (androidx.compose.runtime.Composer) r6
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r4 = r7.intValue()
            r5 = r4 & 17
            r7 = 16
            r2 = 0
            if (r5 == r7) goto L15
            r5 = 1
            goto L16
        L15:
            r5 = r2
        L16:
            r7 = r4 & 1
            boolean r5 = r6.shouldExecute(r5, r7)
            if (r5 == 0) goto L61
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L2d
            r5 = -1
            java.lang.String r7 = "com.android.systemui.notifications.ui.composable.row.PillBackground.<anonymous> (NotificationRowPrimitives.kt:145)"
            r3 = -1166912559(0xffffffffba7253d1, float:-9.244057E-4)
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r4, r5, r7)
        L2d:
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            boolean r5 = r6.changed(r0)
            java.lang.Object r7 = r6.rememberedValue()
            if (r5 != 0) goto L41
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r7 != r5) goto L4e
        L41:
            com.android.systemui.notifications.ui.composable.row.NotificationRowPrimitivesKt$$ExternalSyntheticLambda7 r7 = new com.android.systemui.notifications.ui.composable.row.NotificationRowPrimitivesKt$$ExternalSyntheticLambda7
            r7.<init>()
            r7.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.updateRememberedValue(r7)
        L4e:
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            androidx.compose.ui.Modifier r4 = androidx.compose.ui.draw.DrawModifierKt.drawBehind(r4, r7)
            androidx.compose.foundation.layout.BoxKt.Box(r4, r6, r2)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L64
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L64
        L61:
            r6.skipToGroupEnd()
        L64:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.ui.composable.row.NotificationRowPrimitivesKt$$ExternalSyntheticLambda4.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
