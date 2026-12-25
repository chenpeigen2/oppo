package androidx.compose.foundation.text.selection;

import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SelectionManager_androidKt$$ExternalSyntheticLambda1 implements Function3 {
    public /* synthetic */ SelectionManager f$0;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0078  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            r4 = this;
            androidx.compose.foundation.text.selection.SelectionManager r4 = r4.f$0
            androidx.compose.ui.Modifier r5 = (androidx.compose.ui.Modifier) r5
            androidx.compose.runtime.Composer r6 = (androidx.compose.runtime.Composer) r6
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            r0 = -1914520728(0xffffffff8de2bb68, float:-1.3973442E-30)
            r6.startReplaceGroup(r0)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L1e
            r1 = -1
            java.lang.String r2 = "androidx.compose.foundation.text.selection.selectionMagnifier.<anonymous> (SelectionManager.android.kt:51)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r7, r1, r2)
        L1e:
            androidx.compose.runtime.ProvidableCompositionLocal r7 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            java.lang.Object r7 = r6.consume(r7)
            androidx.compose.ui.unit.Density r7 = (androidx.compose.ui.unit.Density) r7
            java.lang.Object r0 = r6.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r1.getEmpty()
            if (r0 != r2) goto L45
            androidx.compose.ui.unit.IntSize$Companion r0 = androidx.compose.ui.unit.IntSize.Companion
            long r2 = r0.m4577getZeroYbymL2g()
            androidx.compose.ui.unit.IntSize r0 = androidx.compose.ui.unit.IntSize.m4573boximpl(r2)
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0)
            r6.updateRememberedValue(r0)
        L45:
            androidx.compose.runtime.MutableState r0 = (androidx.compose.runtime.MutableState) r0
            boolean r2 = r6.changedInstance(r4)
            java.lang.Object r3 = r6.rememberedValue()
            if (r2 != 0) goto L57
            java.lang.Object r2 = r1.getEmpty()
            if (r3 != r2) goto L66
        L57:
            androidx.compose.foundation.text.selection.SelectionManager_androidKt$$ExternalSyntheticLambda3 r3 = new androidx.compose.foundation.text.selection.SelectionManager_androidKt$$ExternalSyntheticLambda3
            r3.<init>()
            r3.f$0 = r4
            r3.f$1 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.updateRememberedValue(r3)
        L66:
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            boolean r4 = r6.changed(r7)
            java.lang.Object r2 = r6.rememberedValue()
            if (r4 != 0) goto L78
            java.lang.Object r4 = r1.getEmpty()
            if (r2 != r4) goto L88
        L78:
            androidx.compose.foundation.text.selection.SelectionManager_androidKt$$ExternalSyntheticLambda4 r2 = new androidx.compose.foundation.text.selection.SelectionManager_androidKt$$ExternalSyntheticLambda4
            r4 = 0
            r2.<init>(r4)
            r2.f$0 = r7
            r2.f$1 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.updateRememberedValue(r2)
        L88:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.ui.Modifier r4 = androidx.compose.foundation.text.selection.SelectionMagnifierKt.animatedSelectionMagnifier(r5, r3, r2)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L97
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L97:
            r6.endReplaceGroup()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.SelectionManager_androidKt$$ExternalSyntheticLambda1.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
