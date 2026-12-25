package com.android.systemui.notifications.ui.composable.row;

import com.android.compose.animation.scene.AnimatedState;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationRowPrimitivesKt$$ExternalSyntheticLambda6 implements Function3 {
    public /* synthetic */ AnimatedState f$0;
    public /* synthetic */ long f$1;

    /* JADX WARN: Removed duplicated region for block: B:15:0x004d  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r10, java.lang.Object r11, java.lang.Object r12) {
        /*
            r9 = this;
            com.android.compose.animation.scene.AnimatedState r0 = r9.f$0
            long r4 = r9.f$1
            com.android.compose.animation.scene.ElementContentScope r10 = (com.android.compose.animation.scene.ElementContentScope) r10
            r6 = r11
            androidx.compose.runtime.Composer r6 = (androidx.compose.runtime.Composer) r6
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r9 = r12.intValue()
            r10 = r9 & 17
            r11 = 16
            if (r10 == r11) goto L17
            r10 = 1
            goto L18
        L17:
            r10 = 0
        L18:
            r11 = r9 & 1
            boolean r10 = r6.shouldExecute(r10, r11)
            if (r10 == 0) goto L71
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L2f
            r10 = -1
            java.lang.String r11 = "com.android.systemui.notifications.ui.composable.row.Chevron.<anonymous>.<anonymous> (NotificationRowPrimitives.kt:167)"
            r12 = -91831653(0xfffffffffa86c29b, float:-3.4985742E35)
            androidx.compose.runtime.ComposerKt.traceEventStart(r12, r9, r10, r11)
        L2f:
            androidx.compose.material.icons.Icons r9 = androidx.compose.material.icons.Icons.INSTANCE
            androidx.compose.material.icons.Icons$Filled r9 = r9.getDefault()
            androidx.compose.ui.graphics.vector.ImageVector r1 = androidx.compose.material.icons.filled.ExpandMoreKt.getExpandMore(r9)
            androidx.compose.ui.Modifier$Companion r9 = androidx.compose.ui.Modifier.Companion
            boolean r10 = r6.changed(r0)
            java.lang.Object r11 = r6.rememberedValue()
            if (r10 != 0) goto L4d
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r11 != r10) goto L5a
        L4d:
            com.android.systemui.notifications.ui.composable.row.NotificationRowPrimitivesKt$$ExternalSyntheticLambda8 r11 = new com.android.systemui.notifications.ui.composable.row.NotificationRowPrimitivesKt$$ExternalSyntheticLambda8
            r11.<init>()
            r11.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.updateRememberedValue(r11)
        L5a:
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(r9, r11)
            r7 = 48
            r8 = 0
            r2 = 0
            androidx.compose.material3.IconKt.m1372Iconww6aTOc(r1, r2, r3, r4, r6, r7, r8)
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L74
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L74
        L71:
            r6.skipToGroupEnd()
        L74:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.ui.composable.row.NotificationRowPrimitivesKt$$ExternalSyntheticLambda6.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
