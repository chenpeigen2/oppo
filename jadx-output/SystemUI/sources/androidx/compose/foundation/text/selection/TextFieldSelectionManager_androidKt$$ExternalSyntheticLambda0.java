package androidx.compose.foundation.text.selection;

import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ TextFieldSelectionManager f$0;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0079  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r6, java.lang.Object r7, java.lang.Object r8) {
        /*
            r5 = this;
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r5 = r5.f$0
            androidx.compose.ui.Modifier r6 = (androidx.compose.ui.Modifier) r6
            androidx.compose.runtime.Composer r7 = (androidx.compose.runtime.Composer) r7
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            r0 = 1980580247(0x760d4197, float:7.162541E32)
            r7.startReplaceGroup(r0)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L1e
            r1 = -1
            java.lang.String r2 = "androidx.compose.foundation.text.selection.textFieldMagnifier.<anonymous> (TextFieldSelectionManager.android.kt:54)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r8, r1, r2)
        L1e:
            androidx.compose.runtime.ProvidableCompositionLocal r8 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            java.lang.Object r8 = r7.consume(r8)
            androidx.compose.ui.unit.Density r8 = (androidx.compose.ui.unit.Density) r8
            java.lang.Object r0 = r7.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r1.getEmpty()
            if (r0 != r2) goto L45
            androidx.compose.ui.unit.IntSize$Companion r0 = androidx.compose.ui.unit.IntSize.Companion
            long r2 = r0.m4577getZeroYbymL2g()
            androidx.compose.ui.unit.IntSize r0 = androidx.compose.ui.unit.IntSize.m4573boximpl(r2)
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0)
            r7.updateRememberedValue(r0)
        L45:
            androidx.compose.runtime.MutableState r0 = (androidx.compose.runtime.MutableState) r0
            boolean r2 = r7.changedInstance(r5)
            java.lang.Object r3 = r7.rememberedValue()
            r4 = 0
            if (r2 != 0) goto L58
            java.lang.Object r2 = r1.getEmpty()
            if (r3 != r2) goto L67
        L58:
            androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda3 r3 = new androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda3
            r3.<init>(r4)
            r3.f$0 = r5
            r3.f$1 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r7.updateRememberedValue(r3)
        L67:
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            boolean r5 = r7.changed(r8)
            java.lang.Object r2 = r7.rememberedValue()
            if (r5 != 0) goto L79
            java.lang.Object r5 = r1.getEmpty()
            if (r2 != r5) goto L88
        L79:
            androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda4 r2 = new androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda4
            r2.<init>(r4)
            r2.f$0 = r8
            r2.f$1 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r7.updateRememberedValue(r2)
        L88:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.ui.Modifier r5 = androidx.compose.foundation.text.selection.SelectionMagnifierKt.animatedSelectionMagnifier(r6, r3, r2)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L97
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L97:
            r7.endReplaceGroup()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda0.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
