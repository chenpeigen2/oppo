package androidx.compose.material3.internal;

import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BasicTooltipKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ String f$0;
    public /* synthetic */ Function2 f$1;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r8, java.lang.Object r9) {
        /*
            r7 = this;
            java.lang.String r0 = r7.f$0
            kotlin.jvm.functions.Function2 r7 = r7.f$1
            androidx.compose.runtime.Composer r8 = (androidx.compose.runtime.Composer) r8
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r9 = r9.intValue()
            r1 = r9 & 3
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == r2) goto L15
            r1 = r3
            goto L16
        L15:
            r1 = r4
        L16:
            r2 = r9 & 1
            boolean r1 = r8.shouldExecute(r1, r2)
            if (r1 == 0) goto Lab
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L2d
            r1 = -1
            java.lang.String r2 = "androidx.compose.material3.internal.TooltipPopup.<anonymous> (BasicTooltip.kt:200)"
            r5 = -1287705660(0xffffffffb33f2bc4, float:-4.4510458E-8)
            androidx.compose.runtime.ComposerKt.traceEventStart(r5, r9, r1, r2)
        L2d:
            androidx.compose.ui.Modifier$Companion r9 = androidx.compose.ui.Modifier.Companion
            boolean r1 = r8.changed(r0)
            java.lang.Object r2 = r8.rememberedValue()
            if (r1 != 0) goto L41
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L4e
        L41:
            androidx.compose.material3.internal.BasicTooltipKt$$ExternalSyntheticLambda0 r2 = new androidx.compose.material3.internal.BasicTooltipKt$$ExternalSyntheticLambda0
            r2.<init>(r3)
            r2.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r8.updateRememberedValue(r2)
        L4e:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.ui.Modifier r9 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics(r9, r4, r2)
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r0 = r0.getTopStart()
            androidx.compose.ui.layout.MeasurePolicy r0 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r0, r4)
            long r1 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHashCode(r8, r4)
            int r1 = java.lang.Long.hashCode(r1)
            androidx.compose.runtime.CompositionLocalMap r2 = r8.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r9 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r8, r9)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r5 = r3.getConstructor()
            androidx.compose.runtime.Applier r6 = r8.getApplier()
            if (r6 == 0) goto La6
            r8.startReusableNode()
            boolean r6 = r8.getInserting()
            if (r6 == 0) goto L87
            r8.createNode(r5)
            goto L8a
        L87:
            r8.useNode()
        L8a:
            androidx.compose.runtime.Composer r5 = androidx.compose.runtime.Updater.m2598constructorimpl(r8)
            androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0.m(r3, r5, r0, r5, r2)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            kotlin.jvm.functions.Function2 r0 = androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0.m(r3, r5, r0, r5)
            androidx.compose.runtime.Updater.m2602setimpl(r5, r9, r0)
            boolean r7 = androidx.compose.foundation.layout.FlowLayoutKt$$ExternalSyntheticOutline0.m(r7, r8, r4)
            if (r7 == 0) goto Lae
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lae
        La6:
            androidx.compose.runtime.ComposablesKt.invalidApplier()
            r7 = 0
            throw r7
        Lab:
            r8.skipToGroupEnd()
        Lae:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.internal.BasicTooltipKt$$ExternalSyntheticLambda3.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
