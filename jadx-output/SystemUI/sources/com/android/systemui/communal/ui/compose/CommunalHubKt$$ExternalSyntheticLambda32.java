package com.android.systemui.communal.ui.compose;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda32 implements Function3 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Function1 f$1;

    /* JADX WARN: Removed duplicated region for block: B:9:0x0048  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r17, java.lang.Object r18, java.lang.Object r19) {
        /*
            r16 = this;
            r0 = r16
            boolean r1 = r0.f$0
            kotlin.jvm.functions.Function1 r0 = r0.f$1
            r2 = r17
            androidx.compose.animation.AnimatedVisibilityScope r2 = (androidx.compose.animation.AnimatedVisibilityScope) r2
            r13 = r18
            androidx.compose.runtime.Composer r13 = (androidx.compose.runtime.Composer) r13
            r2 = r19
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L25
            r3 = -1
            java.lang.String r4 = "com.android.systemui.communal.ui.compose.Toolbar.<anonymous>.<anonymous> (CommunalHub.kt:1371)"
            r5 = 2123476210(0x7e91acf2, float:9.681802E37)
            androidx.compose.runtime.ComposerKt.traceEventStart(r5, r2, r3, r4)
        L25:
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            com.android.systemui.communal.ui.compose.Dimensions$Companion r3 = com.android.systemui.communal.ui.compose.Dimensions.Companion
            float r3 = r3.m5635getToolbarHeightD9Ej5fM()
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.SizeKt.m491height3ABfNKs(r2, r3)
            boolean r3 = r13.changed(r1)
            boolean r4 = r13.changed(r0)
            r3 = r3 | r4
            java.lang.Object r4 = r13.rememberedValue()
            if (r3 != 0) goto L48
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r4 != r3) goto L58
        L48:
            com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda49 r4 = new com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda49
            r3 = 1
            r4.<init>(r3)
            r4.f$0 = r1
            r4.f$1 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r13.updateRememberedValue(r4)
        L58:
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(r2, r4)
            androidx.compose.material3.ButtonDefaults r0 = androidx.compose.material3.ButtonDefaults.INSTANCE
            r1 = 0
            androidx.compose.ui.graphics.Shape r4 = r0.getShape(r13, r1)
            androidx.compose.material3.MaterialTheme r0 = androidx.compose.material3.MaterialTheme.INSTANCE
            androidx.compose.material3.ColorScheme r2 = r0.getColorScheme(r13, r1)
            long r5 = r2.m1180getPrimary0d7_KjU()
            androidx.compose.material3.ColorScheme r0 = r0.getColorScheme(r13, r1)
            long r7 = r0.m1164getOnPrimary0d7_KjU()
            com.android.systemui.communal.ui.compose.ComposableSingletons$CommunalHubKt r0 = com.android.systemui.communal.ui.compose.ComposableSingletons$CommunalHubKt.INSTANCE
            kotlin.jvm.functions.Function2 r12 = r0.getLambda$1023936589$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core()
            r14 = 12582912(0xc00000, float:1.7632415E-38)
            r15 = 112(0x70, float:1.57E-43)
            r9 = 0
            r10 = 0
            r11 = 0
            androidx.compose.material3.SurfaceKt.m1638SurfaceT9BRK9s(r3, r4, r5, r7, r9, r10, r11, r12, r13, r14, r15)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L90
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L90:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda32.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
