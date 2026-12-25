package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarKt$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ Animatable f$0;
    public /* synthetic */ SearchBarColors f$1;
    public /* synthetic */ Function3 f$2;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r12, java.lang.Object r13) {
        /*
            r11 = this;
            androidx.compose.animation.core.Animatable r0 = r11.f$0
            androidx.compose.material3.SearchBarColors r1 = r11.f$1
            kotlin.jvm.functions.Function3 r11 = r11.f$2
            r6 = r12
            androidx.compose.runtime.Composer r6 = (androidx.compose.runtime.Composer) r6
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r12 = r13.intValue()
            r13 = r12 & 3
            r9 = 1
            r10 = 0
            r2 = 2
            if (r13 == r2) goto L18
            r13 = r9
            goto L19
        L18:
            r13 = r10
        L19:
            r3 = r12 & 1
            boolean r13 = r6.shouldExecute(r13, r3)
            if (r13 == 0) goto Lf2
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto L30
            r13 = -1
            java.lang.String r3 = "androidx.compose.material3.SearchBarImpl.<anonymous> (SearchBar.kt:3072)"
            r4 = 1831594093(0x6d2be86d, float:3.3251826E27)
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r12, r13, r3)
        L30:
            androidx.compose.ui.Modifier$Companion r12 = androidx.compose.ui.Modifier.Companion
            boolean r13 = r6.changedInstance(r0)
            java.lang.Object r3 = r6.rememberedValue()
            if (r13 != 0) goto L44
            androidx.compose.runtime.Composer$Companion r13 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r13 = r13.getEmpty()
            if (r3 != r13) goto L51
        L44:
            androidx.compose.material3.SearchBarKt$$ExternalSyntheticLambda55 r3 = new androidx.compose.material3.SearchBarKt$$ExternalSyntheticLambda55
            r3.<init>(r2)
            r3.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.updateRememberedValue(r3)
        L51:
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.ui.Modifier r12 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(r12, r3)
            androidx.compose.foundation.layout.Arrangement r13 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Vertical r13 = r13.getTop()
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r0 = r0.getStart()
            androidx.compose.ui.layout.MeasurePolicy r13 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(r13, r0, r6, r10)
            long r2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHashCode(r6, r10)
            int r0 = java.lang.Long.hashCode(r2)
            androidx.compose.runtime.CompositionLocalMap r2 = r6.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r12 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r6, r12)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r4 = r3.getConstructor()
            androidx.compose.runtime.Applier r5 = r6.getApplier()
            if (r5 == 0) goto Led
            r6.startReusableNode()
            boolean r5 = r6.getInserting()
            if (r5 == 0) goto L90
            r6.createNode(r4)
            goto L93
        L90:
            r6.useNode()
        L93:
            androidx.compose.runtime.Composer r4 = androidx.compose.runtime.Updater.m2598constructorimpl(r6)
            androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0.m(r3, r4, r13, r4, r2)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r0)
            kotlin.jvm.functions.Function2 r13 = androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0.m(r3, r4, r13, r4)
            androidx.compose.runtime.Updater.m2602setimpl(r4, r12, r13)
            androidx.compose.foundation.layout.ColumnScopeInstance r12 = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE
            long r4 = r1.m1564getDividerColor0d7_KjU()
            r7 = 0
            r8 = 3
            r2 = 0
            r3 = 0
            androidx.compose.material3.DividerKt.m1248HorizontalDivider9IZ8Weo(r2, r3, r4, r6, r7, r8)
            androidx.compose.runtime.ProvidableCompositionLocal r13 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            long r0 = r1.m1563getContainerColor0d7_KjU()
            long r0 = androidx.compose.material3.ColorSchemeKt.m1205contentColorForek8zF_U(r0, r6, r10)
            androidx.compose.ui.graphics.Color r0 = androidx.compose.ui.graphics.Color.m2994boximpl(r0)
            androidx.compose.runtime.ProvidedValue r13 = r13.provides(r0)
            androidx.compose.material3.SearchBarKt$$ExternalSyntheticLambda43 r0 = new androidx.compose.material3.SearchBarKt$$ExternalSyntheticLambda43
            r0.<init>(r9)
            r0.f$0 = r11
            r0.f$1 = r12
            java.lang.invoke.VarHandle.storeStoreFence()
            r11 = 54
            r12 = 1144253731(0x4433ed23, float:719.70526)
            androidx.compose.runtime.internal.ComposableLambda r11 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r12, r9, r0, r6, r11)
            r12 = 56
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(r13, r11, r6, r12)
            r6.endNode()
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto Lf5
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lf5
        Led:
            androidx.compose.runtime.ComposablesKt.invalidApplier()
            r11 = 0
            throw r11
        Lf2:
            r6.skipToGroupEnd()
        Lf5:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SearchBarKt$$ExternalSyntheticLambda4.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
