package com.android.systemui.dream.ui.composable;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DreamSwitcherDialogKt$DreamCarousel$lambda$42$lambda$27$lambda$26$$inlined$items$default$4 implements Function4 {
    public /* synthetic */ List $items;
    public /* synthetic */ Function1 $onDreamSelected$inlined;

    /* JADX WARN: Removed duplicated region for block: B:30:0x0078  */
    @Override // kotlin.jvm.functions.Function4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r5, java.lang.Object r6, java.lang.Object r7, java.lang.Object r8) {
        /*
            r4 = this;
            androidx.compose.foundation.lazy.LazyItemScope r5 = (androidx.compose.foundation.lazy.LazyItemScope) r5
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            androidx.compose.runtime.Composer r7 = (androidx.compose.runtime.Composer) r7
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            kotlin.jvm.functions.Function1 r0 = r4.$onDreamSelected$inlined
            r1 = r8 & 6
            if (r1 != 0) goto L21
            boolean r5 = r7.changed(r5)
            if (r5 == 0) goto L1e
            r5 = 4
            goto L1f
        L1e:
            r5 = 2
        L1f:
            r5 = r5 | r8
            goto L22
        L21:
            r5 = r8
        L22:
            r8 = r8 & 48
            if (r8 != 0) goto L32
            boolean r8 = r7.changed(r6)
            if (r8 == 0) goto L2f
            r8 = 32
            goto L31
        L2f:
            r8 = 16
        L31:
            r5 = r5 | r8
        L32:
            r8 = r5 & 147(0x93, float:2.06E-43)
            r1 = 146(0x92, float:2.05E-43)
            r2 = 0
            if (r8 == r1) goto L3b
            r8 = 1
            goto L3c
        L3b:
            r8 = r2
        L3c:
            r1 = r5 & 1
            boolean r8 = r7.shouldExecute(r8, r1)
            if (r8 == 0) goto L99
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L53
            r8 = -1
            java.lang.String r1 = "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)"
            r3 = 802480018(0x2fd4df92, float:3.8721432E-10)
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r5, r8, r1)
        L53:
            java.util.List r4 = r4.$items
            java.lang.Object r4 = r4.get(r6)
            com.android.systemui.dreams.ui.model.DreamItemUiModel r4 = (com.android.systemui.dreams.ui.model.DreamItemUiModel) r4
            r5 = 1088544018(0x40e1dd12, float:7.058236)
            r7.startReplaceGroup(r5)
            boolean r5 = r7.changed(r0)
            boolean r6 = r7.changed(r4)
            r5 = r5 | r6
            java.lang.Object r6 = r7.rememberedValue()
            if (r5 != 0) goto L78
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r6 != r5) goto L87
        L78:
            com.android.systemui.dream.ui.composable.DreamSwitcherDialogKt$DreamCarousel$1$1$1$2$1$1 r6 = new com.android.systemui.dream.ui.composable.DreamSwitcherDialogKt$DreamCarousel$1$1$1$2$1$1
            r6.<init>()
            r6.$onDreamSelected = r0
            r6.$dreamInfo = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            r7.updateRememberedValue(r6)
        L87:
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
            com.android.systemui.dream.ui.composable.DreamSwitcherDialogKt.DreamCard(r4, r6, r7, r2)
            r7.endReplaceGroup()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L9c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L9c
        L99:
            r7.skipToGroupEnd()
        L9c:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.dream.ui.composable.DreamSwitcherDialogKt$DreamCarousel$lambda$42$lambda$27$lambda$26$$inlined$items$default$4.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
