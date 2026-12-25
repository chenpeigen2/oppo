package com.android.systemui.headline.ui.compose;

import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class HeadlineImplKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Modifier f$1;

    public /* synthetic */ HeadlineImplKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0098  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r15, java.lang.Object r16) {
        /*
            r14 = this;
            int r0 = r14.$r8$classId
            r1 = 1
            switch(r0) {
                case 0: goto L20;
                default: goto L6;
            }
        L6:
            androidx.compose.ui.Modifier r0 = r14.f$1
            java.lang.Object r14 = r14.f$0
            kotlin.jvm.functions.Function0 r14 = (kotlin.jvm.functions.Function0) r14
            r2 = r15
            androidx.compose.runtime.Composer r2 = (androidx.compose.runtime.Composer) r2
            r3 = r16
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.getClass()
            int r1 = androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(r1)
            com.android.systemui.headline.ui.compose.HeadlineImplKt.StatusBarIcon(r0, r14, r2, r1)
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        L20:
            java.lang.Object r0 = r14.f$0
            com.android.systemui.headline.ui.viewmodel.HeadlineViewModel r0 = (com.android.systemui.headline.ui.viewmodel.HeadlineViewModel) r0
            androidx.compose.ui.Modifier r14 = r14.f$1
            r11 = r15
            androidx.compose.runtime.Composer r11 = (androidx.compose.runtime.Composer) r11
            r2 = r16
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r3 = r2 & 3
            r4 = 2
            r5 = 0
            if (r3 == r4) goto L38
            goto L39
        L38:
            r1 = r5
        L39:
            r3 = r2 & 1
            boolean r1 = r11.shouldExecute(r1, r3)
            if (r1 == 0) goto Lc4
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L50
            r1 = -1
            java.lang.String r3 = "com.android.systemui.headline.ui.compose.Headline.<anonymous> (HeadlineImpl.kt:103)"
            r4 = 1199426578(0x477dcc12, float:64972.07)
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r2, r1, r3)
        L50:
            java.util.List r1 = r0.getItems()
            com.android.compose.animation.scene.HoistedSceneTransitionLayoutState r2 = r0.getState()
            com.android.compose.animation.scene.SceneTransitions r4 = com.android.systemui.headline.ui.compose.HeadlineTransitionsKt.getHeadlineTransitions()
            boolean r3 = r11.changedInstance(r0)
            java.lang.Object r6 = r11.rememberedValue()
            if (r3 != 0) goto L6e
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r6 != r3) goto L7b
        L6e:
            com.android.systemui.headline.ui.compose.HeadlineImplKt$$ExternalSyntheticLambda2 r6 = new com.android.systemui.headline.ui.compose.HeadlineImplKt$$ExternalSyntheticLambda2
            r6.<init>(r5)
            r6.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r11.updateRememberedValue(r6)
        L7b:
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.layout.OnPlacedModifierKt.onPlaced(r14, r6)
            boolean r14 = r11.changedInstance(r1)
            boolean r6 = r11.changedInstance(r0)
            r14 = r14 | r6
            java.lang.Object r6 = r11.rememberedValue()
            if (r14 != 0) goto L98
            androidx.compose.runtime.Composer$Companion r14 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r14 = r14.getEmpty()
            if (r6 != r14) goto La7
        L98:
            com.android.systemui.headline.ui.compose.HeadlineImplKt$$ExternalSyntheticLambda3 r6 = new com.android.systemui.headline.ui.compose.HeadlineImplKt$$ExternalSyntheticLambda3
            r6.<init>(r5)
            r6.f$0 = r1
            r6.f$1 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r11.updateRememberedValue(r6)
        La7:
            r10 = r6
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            com.android.compose.animation.scene.SceneTransitions$Companion r14 = com.android.compose.animation.scene.SceneTransitions.Companion
            r12 = 12583424(0xc00200, float:1.7633133E-38)
            r13 = 120(0x78, float:1.68E-43)
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            java.lang.String r9 = "Headline"
            com.android.compose.animation.scene.SceneTransitionLayoutKt.SceneTransitionLayout(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            boolean r14 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r14 == 0) goto Lc7
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lc7
        Lc4:
            r11.skipToGroupEnd()
        Lc7:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.headline.ui.compose.HeadlineImplKt$$ExternalSyntheticLambda0.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
