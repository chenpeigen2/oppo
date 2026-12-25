package com.android.systemui.notifications.ui.composable;

import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayContentViewModel;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationsShadeOverlay$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ NotificationsShadeOverlayContentViewModel f$0;
    public /* synthetic */ ContentScope f$1;
    public /* synthetic */ boolean f$2;

    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r11, java.lang.Object r12) {
        /*
            r10 = this;
            com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayContentViewModel r0 = r10.f$0
            com.android.compose.animation.scene.ContentScope r1 = r10.f$1
            boolean r10 = r10.f$2
            r6 = r11
            androidx.compose.runtime.Composer r6 = (androidx.compose.runtime.Composer) r6
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r11 = r12.intValue()
            r12 = r11 & 3
            r2 = 2
            r9 = 1
            if (r12 == r2) goto L17
            r12 = r9
            goto L18
        L17:
            r12 = 0
        L18:
            r2 = r11 & 1
            boolean r12 = r6.shouldExecute(r12, r2)
            if (r12 == 0) goto L9c
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L2f
            r12 = -1
            java.lang.String r2 = "com.android.systemui.notifications.ui.composable.NotificationsShadeOverlay.Content.<anonymous> (NotificationsShadeOverlay.kt:142)"
            r3 = 436265480(0x1a00e208, float:2.6652366E-23)
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r11, r12, r2)
        L2f:
            boolean r11 = r0.getShowHeader()
            if (r11 == 0) goto L8b
            r11 = 213941156(0xcc07ba4, float:2.9656697E-31)
            r6.startReplaceGroup(r11)
            boolean r11 = r6.changedInstance(r0)
            java.lang.Object r12 = r6.rememberedValue()
            if (r11 != 0) goto L4d
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r12 != r11) goto L5a
        L4d:
            com.android.systemui.notifications.ui.composable.NotificationsShadeOverlay$$ExternalSyntheticLambda1 r12 = new com.android.systemui.notifications.ui.composable.NotificationsShadeOverlay$$ExternalSyntheticLambda1
            r12.<init>(r9)
            r12.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.updateRememberedValue(r12)
        L5a:
            r5 = r12
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            r7 = 6
            r8 = 6
            java.lang.String r2 = "NotificationsShadeOverlayHeader"
            r3 = 0
            r4 = 0
            java.lang.Object r11 = com.android.systemui.lifecycle.SysUiViewModelKt.rememberViewModel(r2, r3, r4, r5, r6, r7, r8)
            r2 = r11
            com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel r2 = (com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel) r2
            com.android.systemui.shade.ui.composable.ChipHighlightModel$Strong r3 = com.android.systemui.shade.ui.composable.ChipHighlightModel.Strong.INSTANCE
            com.android.systemui.shade.ui.composable.ChipHighlightModel r4 = r2.getInactiveChipHighlight()
            r5 = r10 ^ 1
            androidx.compose.ui.Modifier$Companion r10 = androidx.compose.ui.Modifier.Companion
            com.android.systemui.notifications.ui.composable.NotificationsShade$Elements r11 = com.android.systemui.notifications.ui.composable.NotificationsShade$Elements.INSTANCE
            com.android.compose.animation.scene.ElementKey r11 = r11.getStatusBar()
            androidx.compose.ui.Modifier r10 = r1.element(r10, r11)
            r8 = 384(0x180, float:5.38E-43)
            r9 = 0
            r7 = r6
            r6 = r10
            com.android.systemui.shade.ui.composable.ShadeHeaderKt.OverlayShadeHeader(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r6 = r7
        L87:
            r6.endReplaceGroup()
            goto L92
        L8b:
            r10 = 207268282(0xc5aa9ba, float:1.6845184E-31)
            r6.startReplaceGroup(r10)
            goto L87
        L92:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L9f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L9f
        L9c:
            r6.skipToGroupEnd()
        L9f:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.ui.composable.NotificationsShadeOverlay$$ExternalSyntheticLambda5.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
