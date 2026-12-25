package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda8 implements Function3 {
    public /* synthetic */ State f$0;
    public /* synthetic */ ContentListState f$1;
    public /* synthetic */ BaseCommunalViewModel f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ Function0 f$4;
    public /* synthetic */ State f$5;
    public /* synthetic */ State f$6;
    public /* synthetic */ MutableState f$7;
    public /* synthetic */ MutableState f$8;
    public /* synthetic */ MutableState f$9;

    /* JADX WARN: Removed duplicated region for block: B:9:0x0063  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r15, java.lang.Object r16, java.lang.Object r17) {
        /*
            r14 = this;
            androidx.compose.runtime.State r0 = r14.f$0
            com.android.systemui.communal.ui.compose.ContentListState r1 = r14.f$1
            com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel r2 = r14.f$2
            kotlin.jvm.functions.Function0 r7 = r14.f$3
            kotlin.jvm.functions.Function0 r8 = r14.f$4
            androidx.compose.runtime.State r3 = r14.f$5
            androidx.compose.runtime.State r4 = r14.f$6
            androidx.compose.runtime.MutableState r5 = r14.f$7
            androidx.compose.runtime.MutableState r6 = r14.f$8
            androidx.compose.runtime.MutableState r14 = r14.f$9
            r9 = r15
            androidx.compose.animation.AnimatedVisibilityScope r9 = (androidx.compose.animation.AnimatedVisibilityScope) r9
            r11 = r16
            androidx.compose.runtime.Composer r11 = (androidx.compose.runtime.Composer) r11
            r9 = r17
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r9 = r9.intValue()
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L32
            r10 = -1
            java.lang.String r12 = "com.android.systemui.communal.ui.compose.CommunalHub.<anonymous>.<anonymous> (CommunalHub.kt:521)"
            r13 = 83634137(0x4fc27d9, float:5.928151E-36)
            androidx.compose.runtime.ComposerKt.traceEventStart(r13, r9, r10, r12)
        L32:
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            java.lang.Object r4 = r4.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r9 = r4.booleanValue()
            boolean r4 = r11.changed(r0)
            boolean r10 = r11.changedInstance(r1)
            r4 = r4 | r10
            boolean r10 = r11.changedInstance(r2)
            r4 = r4 | r10
            java.lang.Object r10 = r11.rememberedValue()
            r12 = 2
            if (r4 != 0) goto L63
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r10 != r4) goto L74
        L63:
            com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda18 r10 = new com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda18
            r10.<init>(r12)
            r10.f$0 = r0
            r10.f$1 = r1
            r10.f$2 = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            r11.updateRememberedValue(r10)
        L74:
            r4 = r10
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            java.lang.Object r0 = r11.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r1.getEmpty()
            if (r0 != r2) goto L91
            com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda21 r0 = new com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda21
            r2 = 0
            r0.<init>(r2)
            r0.f$0 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r11.updateRememberedValue(r0)
        L91:
            r5 = r0
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            java.lang.Object r0 = r11.rememberedValue()
            java.lang.Object r2 = r1.getEmpty()
            if (r0 != r2) goto Lac
            com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda21 r0 = new com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda21
            r2 = 1
            r0.<init>(r2)
            r0.f$0 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            r11.updateRememberedValue(r0)
        Lac:
            r6 = r0
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            java.lang.Object r0 = r11.rememberedValue()
            java.lang.Object r1 = r1.getEmpty()
            if (r0 != r1) goto Lc6
            com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda21 r0 = new com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda21
            r0.<init>(r12)
            r0.f$0 = r14
            java.lang.invoke.VarHandle.storeStoreFence()
            r11.updateRememberedValue(r0)
        Lc6:
            r10 = r0
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            r12 = 12586368(0xc00d80, float:1.7637258E-38)
            com.android.systemui.communal.ui.compose.CommunalHubKt.Toolbar(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            boolean r14 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r14 == 0) goto Ld8
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Ld8:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda8.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
