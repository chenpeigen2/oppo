package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.State;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda31 implements Function3 {
    public /* synthetic */ State f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ Function0 f$3;

    /* JADX WARN: Removed duplicated region for block: B:14:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004f  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r18, java.lang.Object r19, java.lang.Object r20) {
        /*
            r17 = this;
            r0 = r17
            androidx.compose.runtime.State r1 = r0.f$0
            boolean r2 = r0.f$1
            kotlin.jvm.functions.Function1 r3 = r0.f$2
            kotlin.jvm.functions.Function0 r4 = r0.f$3
            r0 = r18
            androidx.compose.animation.AnimatedVisibilityScope r0 = (androidx.compose.animation.AnimatedVisibilityScope) r0
            r14 = r19
            androidx.compose.runtime.Composer r14 = (androidx.compose.runtime.Composer) r14
            r0 = r20
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L29
            r5 = -1
            java.lang.String r6 = "com.android.systemui.communal.ui.compose.Toolbar.<anonymous>.<anonymous> (CommunalHub.kt:1331)"
            r7 = -445256544(0xffffffffe575eca0, float:-7.2584047E22)
            androidx.compose.runtime.ComposerKt.traceEventStart(r7, r0, r5, r6)
        L29:
            androidx.compose.material3.ButtonColors r8 = com.android.systemui.communal.ui.compose.CommunalHubKt.filledButtonColors(r14)
            com.android.systemui.communal.ui.compose.Dimensions$Companion r0 = com.android.systemui.communal.ui.compose.Dimensions.Companion
            androidx.compose.foundation.layout.PaddingValues r11 = r0.getButtonPadding()
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            float r0 = r0.m5635getToolbarHeightD9Ej5fM()
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m491height3ABfNKs(r5, r0)
            boolean r5 = r14.changed(r1)
            java.lang.Object r6 = r14.rememberedValue()
            if (r5 != 0) goto L4f
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r6 != r5) goto L5d
        L4f:
            com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda0 r6 = new com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda0
            r5 = 1
            r6.<init>(r5)
            r6.f$0 = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            r14.updateRememberedValue(r6)
        L5d:
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(r0, r6)
            boolean r1 = r14.changed(r2)
            boolean r5 = r14.changed(r3)
            r1 = r1 | r5
            java.lang.Object r5 = r14.rememberedValue()
            if (r1 != 0) goto L7a
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r5 != r1) goto L8a
        L7a:
            com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda49 r5 = new com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda49
            r1 = 0
            r5.<init>(r1)
            r5.f$0 = r2
            r5.f$1 = r3
            java.lang.invoke.VarHandle.storeStoreFence()
            r14.updateRememberedValue(r5)
        L8a:
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            androidx.compose.ui.Modifier r5 = androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(r0, r5)
            com.android.systemui.communal.ui.compose.ComposableSingletons$CommunalHubKt r0 = com.android.systemui.communal.ui.compose.ComposableSingletons$CommunalHubKt.INSTANCE
            kotlin.jvm.functions.Function3 r13 = r0.m5612xbbd62597()
            r15 = 817889280(0x30c00000, float:1.3969839E-9)
            r16 = 364(0x16c, float:5.1E-43)
            r6 = 0
            r7 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            androidx.compose.material3.ButtonKt.Button(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lab
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lab:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda31.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
