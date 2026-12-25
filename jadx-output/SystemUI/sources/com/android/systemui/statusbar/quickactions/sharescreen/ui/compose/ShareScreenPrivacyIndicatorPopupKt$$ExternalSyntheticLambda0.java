package com.android.systemui.statusbar.quickactions.sharescreen.ui.compose;

import com.android.systemui.statusbar.quickactions.sharescreen.ui.viewmodel.ShareScreenPrivacyIndicatorPopupViewModel;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ShareScreenPrivacyIndicatorPopupKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ ShareScreenPrivacyIndicatorPopupViewModel f$0;

    /* JADX WARN: Removed duplicated region for block: B:15:0x008c  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r19, java.lang.Object r20) {
        /*
            r18 = this;
            r0 = r18
            com.android.systemui.statusbar.quickactions.sharescreen.ui.viewmodel.ShareScreenPrivacyIndicatorPopupViewModel r0 = r0.f$0
            r10 = r19
            androidx.compose.runtime.Composer r10 = (androidx.compose.runtime.Composer) r10
            r1 = r20
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r2 = r1 & 3
            r3 = 2
            r4 = 0
            if (r2 == r3) goto L18
            r2 = 1
            goto L19
        L18:
            r2 = r4
        L19:
            r3 = r1 & 1
            boolean r2 = r10.shouldExecute(r2, r3)
            if (r2 == 0) goto Lbd
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L30
            r2 = -1
            java.lang.String r3 = "com.android.systemui.statusbar.quickactions.sharescreen.ui.compose.ShareScreenPrivacyIndicatorPopup.<anonymous> (ShareScreenPrivacyIndicatorPopup.kt:44)"
            r5 = -1142773961(0xffffffffbbe2a737, float:-0.006916906)
            androidx.compose.runtime.ComposerKt.traceEventStart(r5, r1, r2, r3)
        L30:
            r1 = 1101004800(0x41a00000, float:20.0)
            float r1 = androidx.compose.ui.unit.Dp.m4514constructorimpl(r1)
            androidx.compose.foundation.shape.RoundedCornerShape r13 = androidx.compose.foundation.shape.RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(r1)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            r2 = 1090519040(0x41000000, float:8.0)
            float r2 = androidx.compose.ui.unit.Dp.m4514constructorimpl(r2)
            androidx.compose.ui.Modifier r14 = androidx.compose.foundation.layout.PaddingKt.m464padding3ABfNKs(r1, r2)
            r1 = 1094713344(0x41400000, float:12.0)
            float r1 = androidx.compose.ui.unit.Dp.m4514constructorimpl(r1)
            r2 = 1092616192(0x41200000, float:10.0)
            float r2 = androidx.compose.ui.unit.Dp.m4514constructorimpl(r2)
            androidx.compose.foundation.layout.PaddingValues r15 = androidx.compose.foundation.layout.PaddingKt.m459PaddingValuesYgX7TsA(r1, r2)
            androidx.compose.material3.ButtonDefaults r1 = androidx.compose.material3.ButtonDefaults.INSTANCE
            androidx.compose.material3.MaterialTheme r2 = androidx.compose.material3.MaterialTheme.INSTANCE
            androidx.compose.material3.ColorScheme r3 = r2.getColorScheme(r10, r4)
            long r5 = r3.m1156getError0d7_KjU()
            androidx.compose.material3.ColorScheme r2 = r2.getColorScheme(r10, r4)
            long r2 = r2.m1162getOnError0d7_KjU()
            r11 = 0
            r12 = 12
            r16 = r5
            r4 = r2
            r2 = r16
            r6 = 0
            r8 = 0
            androidx.compose.material3.ButtonColors r5 = r1.m1092buttonColorsro_MJ88(r2, r4, r6, r8, r10, r11, r12)
            boolean r1 = r10.changedInstance(r0)
            java.lang.Object r2 = r10.rememberedValue()
            if (r1 != 0) goto L8c
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L99
        L8c:
            com.android.systemui.statusbar.quickactions.sharescreen.ui.compose.ShareScreenPrivacyIndicatorPopupKt$$ExternalSyntheticLambda2 r2 = new com.android.systemui.statusbar.quickactions.sharescreen.ui.compose.ShareScreenPrivacyIndicatorPopupKt$$ExternalSyntheticLambda2
            r2.<init>()
            r2.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.updateRememberedValue(r2)
        L99:
            r1 = r2
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            com.android.systemui.statusbar.quickactions.sharescreen.ui.compose.ComposableSingletons$ShareScreenPrivacyIndicatorPopupKt r0 = com.android.systemui.statusbar.quickactions.sharescreen.ui.compose.ComposableSingletons$ShareScreenPrivacyIndicatorPopupKt.INSTANCE
            kotlin.jvm.functions.Function3 r0 = r0.getLambda$1604708135$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core()
            r12 = 817889328(0x30c00030, float:1.3969892E-9)
            r4 = r13
            r13 = 356(0x164, float:4.99E-43)
            r3 = 0
            r6 = 0
            r7 = 0
            r9 = 0
            r11 = r10
            r2 = r14
            r8 = r15
            r10 = r0
            androidx.compose.material3.ButtonKt.Button(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lc0
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lc0
        Lbd:
            r10.skipToGroupEnd()
        Lc0:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.quickactions.sharescreen.ui.compose.ShareScreenPrivacyIndicatorPopupKt$$ExternalSyntheticLambda0.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
