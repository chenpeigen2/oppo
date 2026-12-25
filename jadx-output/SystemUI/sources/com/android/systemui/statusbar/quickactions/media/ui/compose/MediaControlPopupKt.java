package com.android.systemui.statusbar.quickactions.media.ui.compose;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class MediaControlPopupKt {
    /* JADX WARN: Removed duplicated region for block: B:35:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void MediaControlPopup(com.android.systemui.statusbar.quickactions.media.ui.viewmodel.MediaControlPopupViewModel r9, androidx.compose.ui.Modifier r10, androidx.compose.runtime.Composer r11, int r12, int r13) {
        /*
            r0 = 628258668(0x2572776c, float:2.1030616E-16)
            androidx.compose.runtime.Composer r6 = r11.startRestartGroup(r0)
            r11 = r12 & 6
            if (r11 != 0) goto L16
            boolean r11 = r6.changedInstance(r9)
            if (r11 == 0) goto L13
            r11 = 4
            goto L14
        L13:
            r11 = 2
        L14:
            r11 = r11 | r12
            goto L17
        L16:
            r11 = r12
        L17:
            r1 = r13 & 2
            if (r1 == 0) goto L1e
            r11 = r11 | 48
            goto L2e
        L1e:
            r2 = r12 & 48
            if (r2 != 0) goto L2e
            boolean r2 = r6.changed(r10)
            if (r2 == 0) goto L2b
            r2 = 32
            goto L2d
        L2b:
            r2 = 16
        L2d:
            r11 = r11 | r2
        L2e:
            r2 = r11 & 19
            r3 = 18
            r4 = 0
            if (r2 == r3) goto L37
            r2 = 1
            goto L38
        L37:
            r2 = r4
        L38:
            r3 = r11 & 1
            boolean r2 = r6.shouldExecute(r2, r3)
            if (r2 == 0) goto Lc8
            if (r1 == 0) goto L44
            androidx.compose.ui.Modifier$Companion r10 = androidx.compose.ui.Modifier.Companion
        L44:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L50
            r1 = -1
            java.lang.String r2 = "com.android.systemui.statusbar.quickactions.media.ui.compose.MediaControlPopup (MediaControlPopup.kt:38)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r11, r1, r2)
        L50:
            r11 = -1012443020(0xffffffffc3a75874, float:-334.69104)
            r6.startReplaceGroup(r11)
            r11 = 1137180672(0x43c80000, float:400.0)
            float r11 = androidx.compose.ui.unit.Dp.m4514constructorimpl(r11)
            androidx.compose.ui.Modifier r11 = androidx.compose.foundation.layout.SizeKt.m509width3ABfNKs(r10, r11)
            r0 = 1128792064(0x43480000, float:200.0)
            float r0 = androidx.compose.ui.unit.Dp.m4514constructorimpl(r0)
            androidx.compose.ui.Modifier r11 = androidx.compose.foundation.layout.SizeKt.m491height3ABfNKs(r11, r0)
            r0 = 2131170643(0x7f071553, float:1.795565E38)
            float r0 = androidx.compose.ui.res.PrimitiveResources_androidKt.dimensionResource(r0, r6, r4)
            androidx.compose.foundation.shape.RoundedCornerShape r0 = androidx.compose.foundation.shape.RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(r0)
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.draw.ClipKt.clip(r11, r0)
            boolean r11 = r6.changedInstance(r9)
            java.lang.Object r0 = r6.rememberedValue()
            if (r11 != 0) goto L8b
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r0 != r11) goto L98
        L8b:
            com.android.systemui.statusbar.quickactions.media.ui.compose.MediaControlPopupKt$$ExternalSyntheticLambda0 r0 = new com.android.systemui.statusbar.quickactions.media.ui.compose.MediaControlPopupKt$$ExternalSyntheticLambda0
            r0.<init>()
            r0.f$0 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.updateRememberedValue(r0)
        L98:
            r1 = r0
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            java.lang.Object r11 = r6.rememberedValue()
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r11 != r0) goto Laf
            com.android.systemui.statusbar.quickactions.media.ui.compose.MediaControlPopupKt$$ExternalSyntheticLambda1 r11 = new com.android.systemui.statusbar.quickactions.media.ui.compose.MediaControlPopupKt$$ExternalSyntheticLambda1
            r11.<init>()
            r6.updateRememberedValue(r11)
        Laf:
            r3 = r11
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r7 = 384(0x180, float:5.38E-43)
            r8 = 24
            r4 = 0
            r5 = 0
            androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(r1, r2, r3, r4, r5, r6, r7, r8)
            r6.endReplaceGroup()
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto Lcb
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lcb
        Lc8:
            r6.skipToGroupEnd()
        Lcb:
            androidx.compose.runtime.ScopeUpdateScope r11 = r6.endRestartGroup()
            if (r11 == 0) goto Le4
            com.android.systemui.statusbar.quickactions.media.ui.compose.MediaControlPopupKt$$ExternalSyntheticLambda2 r0 = new com.android.systemui.statusbar.quickactions.media.ui.compose.MediaControlPopupKt$$ExternalSyntheticLambda2
            r0.<init>()
            r0.f$0 = r9
            r0.f$1 = r10
            r0.f$2 = r12
            r0.f$3 = r13
            java.lang.invoke.VarHandle.storeStoreFence()
            r11.updateScope(r0)
        Le4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.quickactions.media.ui.compose.MediaControlPopupKt.MediaControlPopup(com.android.systemui.statusbar.quickactions.media.ui.viewmodel.MediaControlPopupViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }
}
