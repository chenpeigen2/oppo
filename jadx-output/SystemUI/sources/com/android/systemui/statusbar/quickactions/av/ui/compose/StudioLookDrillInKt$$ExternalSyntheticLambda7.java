package com.android.systemui.statusbar.quickactions.av.ui.compose;

import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.ButtonViewModel;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StudioLookDrillInKt$$ExternalSyntheticLambda7 implements Function2 {
    public /* synthetic */ ButtonViewModel f$0;
    public /* synthetic */ CoroutineScope f$1;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0049  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r12, java.lang.Object r13) {
        /*
            r11 = this;
            com.android.systemui.statusbar.quickactions.av.ui.viewmodel.ButtonViewModel r0 = r11.f$0
            kotlinx.coroutines.CoroutineScope r11 = r11.f$1
            r8 = r12
            androidx.compose.runtime.Composer r8 = (androidx.compose.runtime.Composer) r8
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r12 = r13.intValue()
            r13 = r12 & 3
            r1 = 2
            if (r13 == r1) goto L14
            r13 = 1
            goto L15
        L14:
            r13 = 0
        L15:
            r1 = r12 & 1
            boolean r13 = r8.shouldExecute(r13, r1)
            if (r13 == 0) goto L70
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto L2c
            r13 = -1
            java.lang.String r1 = "com.android.systemui.statusbar.quickactions.av.ui.compose.StudioLookSwitch.<anonymous> (StudioLookDrillIn.kt:89)"
            r2 = -987325737(0xffffffffc5269ad7, float:-2665.6775)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r12, r13, r1)
        L2c:
            com.android.systemui.statusbar.quickactions.av.ui.viewmodel.ButtonUiState r12 = r0.getState()
            boolean r1 = r12.isEnabled
            boolean r12 = r8.changedInstance(r11)
            boolean r13 = r8.changedInstance(r0)
            r12 = r12 | r13
            java.lang.Object r13 = r8.rememberedValue()
            if (r12 != 0) goto L49
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            if (r13 != r12) goto L58
        L49:
            com.android.systemui.statusbar.quickactions.av.ui.compose.StudioLookDrillInKt$$ExternalSyntheticLambda11 r13 = new com.android.systemui.statusbar.quickactions.av.ui.compose.StudioLookDrillInKt$$ExternalSyntheticLambda11
            r13.<init>()
            r13.f$0 = r11
            r13.f$1 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r8.updateRememberedValue(r13)
        L58:
            r2 = r13
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r9 = 0
            r10 = 124(0x7c, float:1.74E-43)
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            androidx.compose.material3.SwitchKt.Switch(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L73
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L73
        L70:
            r8.skipToGroupEnd()
        L73:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.quickactions.av.ui.compose.StudioLookDrillInKt$$ExternalSyntheticLambda7.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
