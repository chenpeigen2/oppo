package com.android.systemui.communal.ui.compose;

import androidx.compose.material3.ColorScheme;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.widgets.WidgetConfigurator;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda12 implements Function3 {
    public /* synthetic */ ColorScheme f$0;
    public /* synthetic */ CoroutineScope f$1;
    public /* synthetic */ WidgetConfigurator f$2;
    public /* synthetic */ CommunalContentModel.WidgetContent.Widget f$3;

    /* JADX WARN: Removed duplicated region for block: B:9:0x0074  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r23, java.lang.Object r24, java.lang.Object r25) {
        /*
            r22 = this;
            r0 = r22
            androidx.compose.material3.ColorScheme r1 = r0.f$0
            kotlinx.coroutines.CoroutineScope r2 = r0.f$1
            com.android.systemui.communal.widgets.WidgetConfigurator r3 = r0.f$2
            com.android.systemui.communal.domain.model.CommunalContentModel$WidgetContent$Widget r0 = r0.f$3
            r4 = r23
            androidx.compose.animation.AnimatedVisibilityScope r4 = (androidx.compose.animation.AnimatedVisibilityScope) r4
            r12 = r24
            androidx.compose.runtime.Composer r12 = (androidx.compose.runtime.Composer) r12
            r4 = r25
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L29
            r5 = -1
            java.lang.String r6 = "com.android.systemui.communal.ui.compose.WidgetConfigureButton.<anonymous> (CommunalHub.kt:1853)"
            r7 = -635566206(0xffffffffda1e0782, float:-1.1120325E16)
            androidx.compose.runtime.ComposerKt.traceEventStart(r7, r4, r5, r6)
        L29:
            com.android.systemui.communal.util.DensityUtils$Companion r4 = com.android.systemui.communal.util.DensityUtils.Companion
            r5 = 16
            float r5 = r4.m5671getAdjustedDpu2uoSUM(r5)
            androidx.compose.foundation.shape.RoundedCornerShape r8 = androidx.compose.foundation.shape.RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(r5)
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            r6 = 48
            float r4 = r4.m5671getAdjustedDpu2uoSUM(r6)
            androidx.compose.ui.Modifier r6 = androidx.compose.foundation.layout.SizeKt.m504size3ABfNKs(r5, r4)
            androidx.compose.material3.IconButtonColors r13 = new androidx.compose.material3.IconButtonColors
            long r14 = r1.m1180getPrimary0d7_KjU()
            long r16 = r1.m1164getOnPrimary0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r18 = r1.m3027getTransparent0d7_KjU()
            long r20 = r1.m3027getTransparent0d7_KjU()
            r13.<init>(r14, r16, r18, r20)
            boolean r1 = r12.changedInstance(r2)
            boolean r4 = r12.changedInstance(r3)
            r1 = r1 | r4
            boolean r4 = r12.changedInstance(r0)
            r1 = r1 | r4
            java.lang.Object r4 = r12.rememberedValue()
            if (r1 != 0) goto L74
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r4 != r1) goto L86
        L74:
            com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda18 r4 = new com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda18
            r1 = 0
            r4.<init>(r1)
            r4.f$0 = r2
            r4.f$1 = r3
            r4.f$2 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r12.updateRememberedValue(r4)
        L86:
            r5 = r4
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            com.android.systemui.communal.ui.compose.ComposableSingletons$CommunalHubKt r0 = com.android.systemui.communal.ui.compose.ComposableSingletons$CommunalHubKt.INSTANCE
            kotlin.jvm.functions.Function2 r11 = r0.m5615x84a35086()
            r9 = r13
            r13 = 1572864(0x180000, float:2.204052E-39)
            r14 = 36
            r7 = 0
            r10 = 0
            androidx.compose.material3.IconButtonKt.FilledIconButton(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto La2
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        La2:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda12.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
