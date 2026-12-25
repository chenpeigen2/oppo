package com.android.systemui.qs.panels.ui.compose;

import androidx.compose.runtime.State;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.qs.panels.shared.model.SizedTile;
import com.android.systemui.qs.panels.ui.viewmodel.QuickQuickSettingsViewModel;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QuickQuickSettingsKt$$ExternalSyntheticLambda4 implements Function3 {
    public /* synthetic */ SizedTile f$0;
    public /* synthetic */ List f$1;
    public /* synthetic */ CoroutineScope f$10;
    public /* synthetic */ Function0 f$11;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ QuickQuickSettingsViewModel f$7;
    public /* synthetic */ ContentScope f$8;
    public /* synthetic */ State f$9;

    /* JADX WARN: Removed duplicated region for block: B:15:0x007a  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r26, java.lang.Object r27, java.lang.Object r28) {
        /*
            r25 = this;
            r0 = r25
            com.android.systemui.qs.panels.shared.model.SizedTile r1 = r0.f$0
            java.util.List r2 = r0.f$1
            r3 = r2
            int r2 = r0.f$2
            r4 = r3
            int r3 = r0.f$3
            r5 = r4
            int r4 = r0.f$4
            r6 = r5
            boolean r5 = r0.f$5
            r7 = r6
            boolean r6 = r0.f$6
            com.android.systemui.qs.panels.ui.viewmodel.QuickQuickSettingsViewModel r8 = r0.f$7
            com.android.compose.animation.scene.ContentScope r9 = r0.f$8
            androidx.compose.runtime.State r10 = r0.f$9
            kotlinx.coroutines.CoroutineScope r13 = r0.f$10
            kotlin.jvm.functions.Function0 r11 = r0.f$11
            r0 = r26
            androidx.compose.foundation.layout.BoxScope r0 = (androidx.compose.foundation.layout.BoxScope) r0
            r12 = r27
            androidx.compose.runtime.Composer r12 = (androidx.compose.runtime.Composer) r12
            r0 = r28
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r14 = r0 & 17
            r15 = 16
            r16 = r7
            if (r14 == r15) goto L39
            r14 = 1
            goto L3a
        L39:
            r14 = 0
        L3a:
            r15 = r0 & 1
            boolean r14 = r12.shouldExecute(r14, r15)
            if (r14 == 0) goto La9
            boolean r14 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r14 == 0) goto L51
            r14 = -1
            java.lang.String r15 = "com.android.systemui.qs.panels.ui.compose.QuickQuickSettings.<anonymous>.<anonymous>.<anonymous> (QuickQuickSettings.kt:66)"
            r7 = -382661570(0xffffffffe9310c3e, float:-1.3377355E25)
            androidx.compose.runtime.ComposerKt.traceEventStart(r7, r0, r14, r15)
        L51:
            java.lang.Object r0 = r1.getTile()
            r7 = r0
            com.android.systemui.qs.panels.ui.viewmodel.TileViewModel r7 = (com.android.systemui.qs.panels.ui.viewmodel.TileViewModel) r7
            r17 = r11
            boolean r11 = r1.isIcon()
            r0 = r16
            com.android.systemui.qs.panels.ui.compose.BounceableInfo r14 = com.android.systemui.qs.panels.ui.compose.BounceableInfoKt.bounceableInfo(r0, r1, r2, r3, r4, r5, r6)
            com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$Factory r15 = r8.getTileHapticsViewModelFactory()
            boolean r0 = r12.changed(r10)
            java.lang.Object r1 = r12.rememberedValue()
            if (r0 != 0) goto L7a
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L88
        L7a:
            com.android.systemui.qs.panels.ui.compose.QuickQuickSettingsKt$$ExternalSyntheticLambda0 r1 = new com.android.systemui.qs.panels.ui.compose.QuickQuickSettingsKt$$ExternalSyntheticLambda0
            r0 = 1
            r1.<init>(r0)
            r1.f$0 = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            r12.updateRememberedValue(r1)
        L88:
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r23 = 6
            r24 = 1344(0x540, float:1.883E-42)
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r22 = 0
            r10 = r7
            r21 = r12
            r12 = r1
            com.android.systemui.qs.panels.ui.compose.infinitegrid.TileKt.Tile(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lae
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lae
        La9:
            r21 = r12
            r21.skipToGroupEnd()
        Lae:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.QuickQuickSettingsKt$$ExternalSyntheticLambda4.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
