package com.android.systemui.shade.ui.composable;

import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeSceneKt$$ExternalSyntheticLambda16 implements Function2 {
    public /* synthetic */ float f$0;
    public /* synthetic */ ContentScope f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ ShadeSceneContentViewModel f$4;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r19, java.lang.Object r20) {
        /*
            r18 = this;
            r0 = r18
            float r1 = r0.f$0
            com.android.compose.animation.scene.ContentScope r2 = r0.f$1
            kotlin.jvm.functions.Function1 r3 = r0.f$2
            boolean r6 = r0.f$3
            com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel r0 = r0.f$4
            r8 = r19
            androidx.compose.runtime.Composer r8 = (androidx.compose.runtime.Composer) r8
            r4 = r20
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            r5 = r4 & 3
            r7 = 0
            r9 = 1
            r10 = 2
            if (r5 == r10) goto L21
            r5 = r9
            goto L22
        L21:
            r5 = r7
        L22:
            r11 = r4 & 1
            boolean r5 = r8.shouldExecute(r5, r11)
            if (r5 == 0) goto Lc7
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L39
            r5 = -1
            java.lang.String r11 = "com.android.systemui.shade.ui.composable.SingleShade.<anonymous>.<anonymous> (ShadeScene.kt:371)"
            r12 = -2109765305(0xffffffff823f8947, float:-1.407186E-37)
            androidx.compose.runtime.ComposerKt.traceEventStart(r12, r4, r5, r11)
        L39:
            r4 = 1098907648(0x41800000, float:16.0)
            float r15 = androidx.compose.ui.unit.Dp.m4514constructorimpl(r4)
            r4 = 2131171981(0x7f071a8d, float:1.7958364E38)
            float r4 = androidx.compose.ui.res.PrimitiveResources_androidKt.dimensionResource(r4, r8, r7)
            float r4 = r4 + r1
            float r1 = androidx.compose.ui.unit.Dp.m4514constructorimpl(r4)
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            com.android.systemui.qs.shared.ui.QuickSettings$Elements r5 = com.android.systemui.qs.shared.ui.QuickSettings$Elements.INSTANCE
            com.android.compose.animation.scene.ElementKey r5 = r5.getQuickQuickSettingsAndMedia()
            androidx.compose.ui.Modifier r4 = r2.element(r4, r5)
            boolean r5 = r8.changed(r3)
            java.lang.Object r7 = r8.rememberedValue()
            if (r5 != 0) goto L69
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r7 != r5) goto L76
        L69:
            com.android.systemui.shade.ui.composable.ShadeSceneKt$$ExternalSyntheticLambda4 r7 = new com.android.systemui.shade.ui.composable.ShadeSceneKt$$ExternalSyntheticLambda4
            r7.<init>(r10)
            r7.f$0 = r3
            java.lang.invoke.VarHandle.storeStoreFence()
            r8.updateRememberedValue(r7)
        L76:
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            androidx.compose.ui.Modifier r11 = androidx.compose.foundation.layout.OffsetKt.offset(r4, r7)
            r16 = 7
            r17 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.layout.PaddingKt.m468paddingqDBjuR0$default(r11, r12, r13, r14, r15, r16, r17)
            r4 = 0
            r5 = 0
            androidx.compose.ui.Modifier r7 = androidx.compose.foundation.layout.PaddingKt.m466paddingVpY3zN4$default(r3, r1, r4, r10, r5)
            com.android.systemui.shade.ui.composable.ShadeSceneKt$$ExternalSyntheticLambda15 r1 = new com.android.systemui.shade.ui.composable.ShadeSceneKt$$ExternalSyntheticLambda15
            r1.<init>(r9)
            r1.f$1 = r0
            r1.f$0 = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            r3 = -1401243226(0xffffffffac7ab9a6, float:-3.5630192E-12)
            r4 = 54
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r3, r9, r1, r8, r4)
            com.android.systemui.shade.ui.composable.ShadeSceneKt$$ExternalSyntheticLambda24 r3 = new com.android.systemui.shade.ui.composable.ShadeSceneKt$$ExternalSyntheticLambda24
            r3.<init>()
            r3.f$0 = r2
            r3.f$1 = r0
            r3.f$2 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            r0 = 375492549(0x16618fc5, float:1.8220721E-25)
            androidx.compose.runtime.internal.ComposableLambda r5 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r0, r9, r3, r8, r4)
            r9 = 54
            r4 = r1
            com.android.systemui.shade.ui.composable.ShadeSceneKt.MediaAndQqsLayout(r4, r5, r6, r7, r8, r9)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lca
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lca
        Lc7:
            r8.skipToGroupEnd()
        Lca:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.ui.composable.ShadeSceneKt$$ExternalSyntheticLambda16.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
