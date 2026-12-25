package com.android.systemui.keyboard.shortcut.ui.composable;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda10 implements Function3 {
    public /* synthetic */ Function1 f$0;

    /* JADX WARN: Removed duplicated region for block: B:15:0x007e  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r21, java.lang.Object r22, java.lang.Object r23) {
        /*
            r20 = this;
            r0 = r20
            kotlin.jvm.functions.Function1 r0 = r0.f$0
            r1 = r21
            androidx.compose.foundation.lazy.LazyItemScope r1 = (androidx.compose.foundation.lazy.LazyItemScope) r1
            r1 = r22
            androidx.compose.runtime.Composer r1 = (androidx.compose.runtime.Composer) r1
            r2 = r23
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r3 = r2 & 17
            r4 = 16
            r5 = 0
            if (r3 == r4) goto L1d
            r3 = 1
            goto L1e
        L1d:
            r3 = r5
        L1e:
            r4 = r2 & 1
            boolean r3 = r1.shouldExecute(r3, r4)
            if (r3 == 0) goto Lac
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L35
            r3 = -1
            java.lang.String r4 = "com.android.systemui.keyboard.shortcut.ui.composable.EndSidePanel.<anonymous>.<anonymous>.<anonymous> (ShortcutHelperEndSidePanel.kt:115)"
            r6 = -593284338(0xffffffffdca3330e, float:-3.6749245E17)
            androidx.compose.runtime.ComposerKt.traceEventStart(r6, r2, r3, r4)
        L35:
            androidx.compose.material3.MaterialTheme r2 = androidx.compose.material3.MaterialTheme.INSTANCE
            androidx.compose.material3.ColorScheme r3 = r2.getColorScheme(r1, r5)
            long r3 = r3.m1169getOnSecondaryContainer0d7_KjU()
            androidx.compose.material3.ColorScheme r2 = r2.getColorScheme(r1, r5)
            long r6 = r2.m1186getSecondaryContainer0d7_KjU()
            com.android.systemui.keyboard.shortcut.ui.model.IconSource r9 = new com.android.systemui.keyboard.shortcut.ui.model.IconSource
            androidx.compose.material.icons.Icons r2 = androidx.compose.material.icons.Icons.INSTANCE
            androidx.compose.material.icons.Icons$Filled r2 = r2.getDefault()
            androidx.compose.ui.graphics.vector.ImageVector r2 = androidx.compose.material.icons.filled.AddKt.getAdd(r2)
            r8 = 0
            r10 = 2
            r9.<init>(r2, r8, r10)
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            r11 = 1109393408(0x42200000, float:40.0)
            float r11 = androidx.compose.ui.unit.Dp.m4514constructorimpl(r11)
            r12 = 0
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.SizeKt.m493heightInVpY3zN4$default(r2, r11, r12, r10, r8)
            r8 = 2131956343(0x7f131277, float:1.954924E38)
            java.lang.String r10 = androidx.compose.ui.res.StringResources_androidKt.stringResource(r8, r1, r5)
            boolean r5 = r1.changed(r0)
            java.lang.Object r8 = r1.rememberedValue()
            if (r5 != 0) goto L7e
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r8 != r5) goto L8b
        L7e:
            com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda2 r8 = new com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda2
            r8.<init>()
            r8.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r1.updateRememberedValue(r8)
        L8b:
            kotlin.jvm.functions.Function0 r8 = (kotlin.jvm.functions.Function0) r8
            r18 = 0
            r19 = 3984(0xf90, float:5.583E-42)
            r5 = r6
            r7 = r2
            r2 = r8
            r8 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 265216(0x40c00, float:3.71647E-40)
            r16 = r1
            com.android.systemui.keyboard.shortcut.ui.composable.SurfacesKt.m5926ShortcutHelperButton01TuoB8(r2, r3, r5, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lb1
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lb1
        Lac:
            r16 = r1
            r16.skipToGroupEnd()
        Lb1:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda10.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
