package com.android.systemui.shade.ui.composable;

import com.android.compose.animation.scene.ContentScope;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class OverlayShadeKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ Function2 f$1;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r8, java.lang.Object r9) {
        /*
            r7 = this;
            com.android.compose.animation.scene.ContentScope r0 = r7.f$0
            kotlin.jvm.functions.Function2 r7 = r7.f$1
            androidx.compose.runtime.Composer r8 = (androidx.compose.runtime.Composer) r8
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r9 = r9.intValue()
            r1 = r9 & 3
            r2 = 0
            r3 = 2
            if (r1 == r3) goto L14
            r1 = 1
            goto L15
        L14:
            r1 = r2
        L15:
            r4 = r9 & 1
            boolean r1 = r8.shouldExecute(r1, r4)
            if (r1 == 0) goto Lcb
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L2c
            r1 = -1
            java.lang.String r4 = "com.android.systemui.shade.ui.composable.OverlayShade.<anonymous>.<anonymous>.<anonymous> (OverlayShade.kt:127)"
            r5 = -1998362031(0xffffffff88e36a51, float:-1.368706E-33)
            androidx.compose.runtime.ComposerKt.traceEventStart(r5, r9, r1, r4)
        L2c:
            androidx.compose.ui.Modifier$Companion r9 = androidx.compose.ui.Modifier.Companion
            boolean r1 = r8.changed(r0)
            java.lang.Object r4 = r8.rememberedValue()
            if (r1 != 0) goto L40
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r4 != r1) goto L4d
        L40:
            com.android.systemui.shade.ui.composable.OverlayShadeKt$$ExternalSyntheticLambda7 r4 = new com.android.systemui.shade.ui.composable.OverlayShadeKt$$ExternalSyntheticLambda7
            r4.<init>(r3)
            r4.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r8.updateRememberedValue(r4)
        L4d:
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            boolean r1 = r8.changed(r0)
            java.lang.Object r3 = r8.rememberedValue()
            if (r1 != 0) goto L61
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r3 != r1) goto L6e
        L61:
            com.android.systemui.shade.ui.composable.OverlayShadeKt$$ExternalSyntheticLambda6 r3 = new com.android.systemui.shade.ui.composable.OverlayShadeKt$$ExternalSyntheticLambda6
            r3.<init>()
            r3.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r8.updateRememberedValue(r3)
        L6e:
            kotlin.jvm.functions.Function3 r3 = (kotlin.jvm.functions.Function3) r3
            androidx.compose.ui.Modifier r9 = androidx.compose.ui.layout.LookaheadScopeKt.approachLayout$default(r9, r4, r3)
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r0 = r0.getTopStart()
            androidx.compose.ui.layout.MeasurePolicy r0 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r0, r2)
            long r3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHashCode(r8, r2)
            int r1 = java.lang.Long.hashCode(r3)
            androidx.compose.runtime.CompositionLocalMap r3 = r8.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r9 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r8, r9)
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r5 = r4.getConstructor()
            androidx.compose.runtime.Applier r6 = r8.getApplier()
            if (r6 == 0) goto Lc6
            r8.startReusableNode()
            boolean r6 = r8.getInserting()
            if (r6 == 0) goto La7
            r8.createNode(r5)
            goto Laa
        La7:
            r8.useNode()
        Laa:
            androidx.compose.runtime.Composer r5 = androidx.compose.runtime.Updater.m2598constructorimpl(r8)
            androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0.m(r4, r5, r0, r5, r3)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            kotlin.jvm.functions.Function2 r0 = androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0.m(r4, r5, r0, r5)
            androidx.compose.runtime.Updater.m2602setimpl(r5, r9, r0)
            boolean r7 = androidx.compose.foundation.layout.FlowLayoutKt$$ExternalSyntheticOutline0.m(r7, r8, r2)
            if (r7 == 0) goto Lce
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lce
        Lc6:
            androidx.compose.runtime.ComposablesKt.invalidApplier()
            r7 = 0
            throw r7
        Lcb:
            r8.skipToGroupEnd()
        Lce:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.ui.composable.OverlayShadeKt$$ExternalSyntheticLambda2.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
