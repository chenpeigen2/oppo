package com.android.systemui.dream.ui.composable;

import androidx.compose.foundation.lazy.LazyListState;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DreamSwitcherDialogKt$$ExternalSyntheticLambda11 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CoroutineScope f$0;
    public /* synthetic */ LazyListState f$1;
    public /* synthetic */ float f$2;

    public /* synthetic */ DreamSwitcherDialogKt$$ExternalSyntheticLambda11(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ae  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r9, java.lang.Object r10, java.lang.Object r11) throws android.content.res.Resources.NotFoundException {
        /*
            r8 = this;
            int r0 = r8.$r8$classId
            r1 = 48
            r2 = 0
            r3 = 2
            r4 = 0
            r5 = -1
            switch(r0) {
                case 0: goto L74;
                default: goto Lb;
            }
        Lb:
            kotlinx.coroutines.CoroutineScope r0 = r8.f$0
            androidx.compose.foundation.lazy.LazyListState r6 = r8.f$1
            float r8 = r8.f$2
            androidx.compose.animation.AnimatedVisibilityScope r9 = (androidx.compose.animation.AnimatedVisibilityScope) r9
            androidx.compose.runtime.Composer r10 = (androidx.compose.runtime.Composer) r10
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r9 = r11.intValue()
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L29
            r11 = -2108018206(0xffffffff825a31e2, float:-1.6030426E-37)
            java.lang.String r7 = "com.android.systemui.dream.ui.composable.DreamCarousel.<anonymous>.<anonymous> (DreamSwitcherDialog.kt:314)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r11, r9, r5, r7)
        L29:
            boolean r9 = r10.changedInstance(r0)
            boolean r11 = r10.changed(r6)
            r9 = r9 | r11
            boolean r11 = r10.changed(r8)
            r9 = r9 | r11
            java.lang.Object r11 = r10.rememberedValue()
            if (r9 != 0) goto L45
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r11 != r9) goto L57
        L45:
            com.android.systemui.dream.ui.composable.DreamSwitcherDialogKt$$ExternalSyntheticLambda14 r11 = new com.android.systemui.dream.ui.composable.DreamSwitcherDialogKt$$ExternalSyntheticLambda14
            r9 = 0
            r11.<init>(r9)
            r11.f$0 = r0
            r11.f$1 = r6
            r11.f$2 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.updateRememberedValue(r11)
        L57:
            kotlin.jvm.functions.Function0 r11 = (kotlin.jvm.functions.Function0) r11
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            com.android.systemui.dream.ui.composable.Dimensions r9 = com.android.systemui.dream.ui.composable.Dimensions.INSTANCE
            float r9 = r9.m5733getScrollArrowPaddingHorizontalD9Ej5fM()
            androidx.compose.ui.Modifier r8 = androidx.compose.foundation.layout.PaddingKt.m466paddingVpY3zN4$default(r8, r9, r4, r3, r2)
            com.android.systemui.dream.ui.composable.DreamSwitcherDialogKt.ScrollHintArrow(r8, r11, r10, r1)
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L71
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L71:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L74:
            kotlinx.coroutines.CoroutineScope r0 = r8.f$0
            androidx.compose.foundation.lazy.LazyListState r6 = r8.f$1
            float r8 = r8.f$2
            androidx.compose.animation.AnimatedVisibilityScope r9 = (androidx.compose.animation.AnimatedVisibilityScope) r9
            androidx.compose.runtime.Composer r10 = (androidx.compose.runtime.Composer) r10
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r9 = r11.intValue()
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L92
            r11 = 1767592761(0x695b5339, float:1.6571735E25)
            java.lang.String r7 = "com.android.systemui.dream.ui.composable.DreamCarousel.<anonymous>.<anonymous> (DreamSwitcherDialog.kt:298)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r11, r9, r5, r7)
        L92:
            boolean r9 = r10.changedInstance(r0)
            boolean r11 = r10.changed(r6)
            r9 = r9 | r11
            boolean r11 = r10.changed(r8)
            r9 = r9 | r11
            java.lang.Object r11 = r10.rememberedValue()
            if (r9 != 0) goto Lae
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r11 != r9) goto Lc0
        Lae:
            com.android.systemui.dream.ui.composable.DreamSwitcherDialogKt$$ExternalSyntheticLambda14 r11 = new com.android.systemui.dream.ui.composable.DreamSwitcherDialogKt$$ExternalSyntheticLambda14
            r9 = 1
            r11.<init>(r9)
            r11.f$0 = r0
            r11.f$1 = r6
            r11.f$2 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.updateRememberedValue(r11)
        Lc0:
            kotlin.jvm.functions.Function0 r11 = (kotlin.jvm.functions.Function0) r11
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            com.android.systemui.dream.ui.composable.Dimensions r9 = com.android.systemui.dream.ui.composable.Dimensions.INSTANCE
            float r9 = r9.m5733getScrollArrowPaddingHorizontalD9Ej5fM()
            androidx.compose.ui.Modifier r8 = androidx.compose.foundation.layout.PaddingKt.m466paddingVpY3zN4$default(r8, r9, r4, r3, r2)
            r9 = 1127481344(0x43340000, float:180.0)
            androidx.compose.ui.Modifier r8 = androidx.compose.ui.draw.RotateKt.rotate(r8, r9)
            com.android.systemui.dream.ui.composable.DreamSwitcherDialogKt.ScrollHintArrow(r8, r11, r10, r1)
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto Le0
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Le0:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.dream.ui.composable.DreamSwitcherDialogKt$$ExternalSyntheticLambda11.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
