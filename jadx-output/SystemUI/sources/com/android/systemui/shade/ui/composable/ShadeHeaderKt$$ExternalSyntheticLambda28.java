package com.android.systemui.shade.ui.composable;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.LayoutDirection;
import com.android.compose.animation.scene.AnimatedState;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeHeaderKt$$ExternalSyntheticLambda28 implements Function3 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ AnimatedState f$1;
    public /* synthetic */ LayoutDirection f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ Color f$4;

    /* JADX WARN: Removed duplicated region for block: B:15:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c2  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r17, java.lang.Object r18, java.lang.Object r19) {
        /*
            r16 = this;
            r0 = r16
            androidx.compose.ui.Modifier r1 = r0.f$0
            com.android.compose.animation.scene.AnimatedState r2 = r0.f$1
            androidx.compose.ui.unit.LayoutDirection r3 = r0.f$2
            kotlin.jvm.functions.Function0 r4 = r0.f$3
            androidx.compose.ui.graphics.Color r0 = r0.f$4
            r5 = r17
            com.android.compose.animation.scene.ElementContentScope r5 = (com.android.compose.animation.scene.ElementContentScope) r5
            r9 = r18
            androidx.compose.runtime.Composer r9 = (androidx.compose.runtime.Composer) r9
            r5 = r19
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            r6 = r5 & 17
            r7 = 16
            r8 = 1
            if (r6 == r7) goto L25
            r6 = r8
            goto L26
        L25:
            r6 = 0
        L26:
            r7 = r5 & 1
            boolean r6 = r9.shouldExecute(r6, r7)
            if (r6 == 0) goto Le2
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L3d
            r6 = -1
            java.lang.String r7 = "com.android.systemui.shade.ui.composable.Clock.<anonymous>.<anonymous> (ShadeHeader.kt:607)"
            r10 = 56892680(0x3641d08, float:6.7036504E-37)
            androidx.compose.runtime.ComposerKt.traceEventStart(r10, r5, r6, r7)
        L3d:
            r5 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.wrapContentWidth$default(r1, r5, r8, r8, r5)
            boolean r5 = r9.changed(r2)
            int r6 = r3.ordinal()
            boolean r6 = r9.changed(r6)
            r5 = r5 | r6
            java.lang.Object r6 = r9.rememberedValue()
            if (r5 != 0) goto L5d
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r6 != r5) goto L6c
        L5d:
            com.android.systemui.shade.ui.composable.ShadeHeaderKt$$ExternalSyntheticLambda33 r6 = new com.android.systemui.shade.ui.composable.ShadeHeaderKt$$ExternalSyntheticLambda33
            r6.<init>()
            r6.f$0 = r3
            r6.f$1 = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateRememberedValue(r6)
        L6c:
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(r1, r6)
            if (r4 == 0) goto L8d
            androidx.compose.ui.Modifier$Companion r10 = androidx.compose.ui.Modifier.Companion
            com.android.systemui.shade.ui.composable.ShadeHeaderKt$Clock$2$1$2$1 r14 = new com.android.systemui.shade.ui.composable.ShadeHeaderKt$Clock$2$1$2$1
            r14.<init>()
            r14.$onClick = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            r15 = 15
            r11 = 0
            r12 = 0
            r13 = 0
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.ClickableKt.m161clickableoSLSa3U$default(r10, r11, r12, r13, r14, r15)
            androidx.compose.ui.Modifier r1 = r1.then(r2)
        L8d:
            r7 = r1
            boolean r1 = r9.changed(r4)
            java.lang.Object r2 = r9.rememberedValue()
            if (r1 != 0) goto La0
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto Lad
        La0:
            com.android.systemui.shade.ui.composable.ShadeHeaderKt$$ExternalSyntheticLambda13 r2 = new com.android.systemui.shade.ui.composable.ShadeHeaderKt$$ExternalSyntheticLambda13
            r2.<init>(r8)
            r2.f$0 = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateRememberedValue(r2)
        Lad:
            r6 = r2
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            boolean r1 = r9.changed(r0)
            java.lang.Object r2 = r9.rememberedValue()
            if (r1 != 0) goto Lc2
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto Ld0
        Lc2:
            com.android.systemui.shade.ui.composable.ShadeHeaderKt$$ExternalSyntheticLambda13 r2 = new com.android.systemui.shade.ui.composable.ShadeHeaderKt$$ExternalSyntheticLambda13
            r1 = 2
            r2.<init>(r1)
            r2.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateRememberedValue(r2)
        Ld0:
            r8 = r2
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            r10 = 0
            r11 = 0
            androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(r6, r7, r8, r9, r10, r11)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Le5
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Le5
        Le2:
            r9.skipToGroupEnd()
        Le5:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.ui.composable.ShadeHeaderKt$$ExternalSyntheticLambda28.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
