package com.android.systemui.statusbar.quickactions.screenrecord.ui.compose;

import com.android.systemui.statusbar.quickactions.screenrecord.ui.viewmodel.LargeScreenStopRecordingPopupViewModel2;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class LargeScreenStopRecordingPopupKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ LargeScreenStopRecordingPopupViewModel2 f$0;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00d1  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r10, java.lang.Object r11) {
        /*
            r9 = this;
            com.android.systemui.statusbar.quickactions.screenrecord.ui.viewmodel.LargeScreenStopRecordingPopupViewModel2 r9 = r9.f$0
            androidx.compose.runtime.Composer r10 = (androidx.compose.runtime.Composer) r10
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r11 = r11.intValue()
            r0 = r11 & 3
            r1 = 0
            r2 = 2
            if (r0 == r2) goto L12
            r0 = 1
            goto L13
        L12:
            r0 = r1
        L13:
            r3 = r11 & 1
            boolean r0 = r10.shouldExecute(r0, r3)
            if (r0 == 0) goto L102
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L2a
            r0 = -1
            java.lang.String r3 = "com.android.systemui.statusbar.quickactions.screenrecord.ui.compose.LargeScreenStopRecordingPopup.<anonymous> (LargeScreenStopRecordingPopup.kt:57)"
            r4 = 71723809(0x4466b21, float:2.332398E-36)
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r11, r0, r3)
        L2a:
            androidx.compose.ui.Modifier$Companion r11 = androidx.compose.ui.Modifier.Companion
            r0 = 1115684864(0x42800000, float:64.0)
            float r0 = androidx.compose.ui.unit.Dp.m4514constructorimpl(r0)
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m491height3ABfNKs(r11, r0)
            r3 = 1094713344(0x41400000, float:12.0)
            float r3 = androidx.compose.ui.unit.Dp.m4514constructorimpl(r3)
            r4 = 0
            r5 = 0
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.PaddingKt.m466paddingVpY3zN4$default(r0, r3, r4, r2, r5)
            androidx.compose.ui.Alignment$Companion r2 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r2 = r2.getCenterVertically()
            androidx.compose.foundation.layout.Arrangement r3 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Horizontal r3 = r3.getStart()
            r4 = 48
            androidx.compose.ui.layout.MeasurePolicy r2 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(r3, r2, r10, r4)
            long r6 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHashCode(r10, r1)
            int r1 = java.lang.Long.hashCode(r6)
            androidx.compose.runtime.CompositionLocalMap r3 = r10.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r10, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r7 = r6.getConstructor()
            androidx.compose.runtime.Applier r8 = r10.getApplier()
            if (r8 == 0) goto Lfe
            r10.startReusableNode()
            boolean r8 = r10.getInserting()
            if (r8 == 0) goto L7d
            r10.createNode(r7)
            goto L80
        L7d:
            r10.useNode()
        L80:
            androidx.compose.runtime.Composer r7 = androidx.compose.runtime.Updater.m2598constructorimpl(r10)
            androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0.m(r6, r7, r2, r7, r3)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            kotlin.jvm.functions.Function2 r1 = androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0.m(r6, r7, r1, r7)
            androidx.compose.runtime.Updater.m2602setimpl(r7, r0, r1)
            java.lang.Object r0 = r10.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r1.getEmpty()
            if (r0 != r2) goto La7
            kotlin.coroutines.EmptyCoroutineContext r0 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlinx.coroutines.CoroutineScope r0 = androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(r0, r10)
            r10.updateRememberedValue(r0)
        La7:
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            java.lang.Object r2 = r10.rememberedValue()
            java.lang.Object r3 = r1.getEmpty()
            if (r2 != r3) goto Lba
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r5)
            r10.updateRememberedValue(r2)
        Lba:
            androidx.compose.runtime.MutableState r2 = (androidx.compose.runtime.MutableState) r2
            boolean r3 = r10.changedInstance(r0)
            boolean r5 = r10.changedInstance(r9)
            r3 = r3 | r5
            java.lang.Object r5 = r10.rememberedValue()
            if (r3 != 0) goto Ld1
            java.lang.Object r1 = r1.getEmpty()
            if (r5 != r1) goto Le2
        Ld1:
            com.android.systemui.statusbar.quickactions.screenrecord.ui.compose.LargeScreenStopRecordingPopupKt$$ExternalSyntheticLambda2 r5 = new com.android.systemui.statusbar.quickactions.screenrecord.ui.compose.LargeScreenStopRecordingPopupKt$$ExternalSyntheticLambda2
            r5.<init>()
            r5.f$0 = r0
            r5.f$1 = r2
            r5.f$2 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.updateRememberedValue(r5)
        Le2:
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            r9 = 1109393408(0x42200000, float:40.0)
            float r9 = androidx.compose.ui.unit.Dp.m4514constructorimpl(r9)
            androidx.compose.ui.Modifier r9 = androidx.compose.foundation.layout.SizeKt.m491height3ABfNKs(r11, r9)
            com.android.systemui.statusbar.quickactions.screenrecord.ui.compose.LargeScreenStopRecordingPopupKt.StopRecordingButton(r9, r5, r10, r4)
            r10.endNode()
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L105
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L105
        Lfe:
            androidx.compose.runtime.ComposablesKt.invalidApplier()
            throw r5
        L102:
            r10.skipToGroupEnd()
        L105:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.quickactions.screenrecord.ui.compose.LargeScreenStopRecordingPopupKt$$ExternalSyntheticLambda0.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
