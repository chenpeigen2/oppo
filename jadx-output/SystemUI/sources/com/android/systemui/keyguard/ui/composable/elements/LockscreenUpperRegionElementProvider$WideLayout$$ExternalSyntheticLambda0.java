package com.android.systemui.keyguard.ui.composable.elements;

import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bf  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
        /*
            r3 = this;
            int r0 = r3.$r8$classId
            r1 = -1
            java.lang.Object r3 = r3.f$0
            switch(r0) {
                case 0: goto L8e;
                case 1: goto L3c;
                default: goto L8;
            }
        L8:
            com.android.systemui.keyguard.ui.viewmodel.LockscreenUpperRegionViewModel r3 = (com.android.systemui.keyguard.ui.viewmodel.LockscreenUpperRegionViewModel) r3
            androidx.compose.runtime.Composer r4 = (androidx.compose.runtime.Composer) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            r0 = -817017464(0xffffffffcf4d4d88, float:-3.4444104E9)
            r4.startReplaceGroup(r0)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L23
            java.lang.String r2 = "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.UpperRegionElement.LockscreenElement.<anonymous> (LockscreenUpperRegionElementProvider.kt:100)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r5, r1, r2)
        L23:
            com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider$Companion r5 = com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.Companion
            com.android.systemui.shade.shared.model.ShadeMode r3 = r3.getShadeMode()
            r0 = 48
            com.android.systemui.keyguard.ui.viewmodel.LockscreenUpperRegionViewModel$Decision r3 = r5.getLayoutDecision(r3, r4, r0)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L38
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L38:
            r4.endReplaceGroup()
            return r3
        L3c:
            com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider$NarrowLayout r3 = (com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.NarrowLayout) r3
            androidx.compose.runtime.Composer r4 = (androidx.compose.runtime.Composer) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            r0 = 574760352(0x224225a0, float:2.6311821E-18)
            r4.startReplaceGroup(r0)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L57
            java.lang.String r2 = "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.NarrowLayout.Layout.<anonymous> (LockscreenUpperRegionElementProvider.kt:209)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r5, r1, r2)
        L57:
            com.android.systemui.keyguard.ui.viewmodel.LockscreenUpperRegionViewModel r5 = r3.getViewModel()
            boolean r0 = r4.changedInstance(r3)
            java.lang.Object r1 = r4.rememberedValue()
            if (r0 != 0) goto L6d
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L7b
        L6d:
            com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda13 r1 = new com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda13
            r0 = 1
            r1.<init>(r0)
            r1.f$0 = r3
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.updateRememberedValue(r1)
        L7b:
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            com.android.systemui.keyguard.ui.viewmodel.LockscreenUpperRegionViewModel$Decision r3 = r5.evaluateClockSize(r1)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L8a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L8a:
            r4.endReplaceGroup()
            return r3
        L8e:
            com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider$WideLayout r3 = (com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout) r3
            androidx.compose.runtime.Composer r4 = (androidx.compose.runtime.Composer) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            r0 = -909896472(0xffffffffc9c414e8, float:-1606301.0)
            r4.startReplaceGroup(r0)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto La9
            java.lang.String r2 = "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.Layout.<anonymous> (LockscreenUpperRegionElementProvider.kt:269)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r5, r1, r2)
        La9:
            com.android.systemui.keyguard.ui.viewmodel.LockscreenUpperRegionViewModel r5 = r3.getViewModel()
            boolean r0 = r4.changedInstance(r3)
            java.lang.Object r1 = r4.rememberedValue()
            if (r0 != 0) goto Lbf
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto Lcd
        Lbf:
            com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda13 r1 = new com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda13
            r0 = 0
            r1.<init>(r0)
            r1.f$0 = r3
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.updateRememberedValue(r1)
        Lcd:
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            com.android.systemui.keyguard.ui.viewmodel.LockscreenUpperRegionViewModel$Decision r3 = r5.evaluateClockSize(r1)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto Ldc
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Ldc:
            r4.endReplaceGroup()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda0.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
