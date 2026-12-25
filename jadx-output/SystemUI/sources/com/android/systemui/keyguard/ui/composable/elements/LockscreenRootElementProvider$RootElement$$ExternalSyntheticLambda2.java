package com.android.systemui.keyguard.ui.composable.elements;

import com.android.systemui.keyguard.ui.composable.BurnInTracker;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenRootViewModel;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LockscreenRootElementProvider$RootElement$$ExternalSyntheticLambda2 implements Function4 {
    public /* synthetic */ LockscreenScope f$0;
    public /* synthetic */ LockscreenRootViewModel f$1;
    public /* synthetic */ BurnInTracker f$2;

    /* JADX WARN: Removed duplicated region for block: B:26:0x0084  */
    @Override // kotlin.jvm.functions.Function4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r20, java.lang.Object r21, java.lang.Object r22, java.lang.Object r23) {
        /*
            r19 = this;
            r0 = r19
            com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope r1 = r0.f$0
            com.android.systemui.keyguard.ui.viewmodel.LockscreenRootViewModel r2 = r0.f$1
            com.android.systemui.keyguard.ui.composable.BurnInTracker r0 = r0.f$2
            r3 = r20
            androidx.compose.foundation.layout.BoxScope r3 = (androidx.compose.foundation.layout.BoxScope) r3
            r3 = r21
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r4 = r22
            androidx.compose.runtime.Composer r4 = (androidx.compose.runtime.Composer) r4
            r5 = r23
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            r6 = r5 & 48
            r7 = 32
            if (r6 != 0) goto L2d
            boolean r6 = r4.changedInstance(r3)
            if (r6 == 0) goto L2a
            r6 = r7
            goto L2c
        L2a:
            r6 = 16
        L2c:
            r5 = r5 | r6
        L2d:
            r6 = r5 & 145(0x91, float:2.03E-43)
            r8 = 144(0x90, float:2.02E-43)
            r9 = 0
            r10 = 1
            if (r6 == r8) goto L37
            r6 = r10
            goto L38
        L37:
            r6 = r9
        L38:
            r8 = r5 & 1
            boolean r6 = r4.shouldExecute(r6, r8)
            if (r6 == 0) goto Lc0
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L4f
            r6 = -1
            java.lang.String r8 = "com.android.systemui.keyguard.ui.composable.elements.LockscreenRootElementProvider.RootElement.LockscreenElement.<anonymous> (LockscreenRootElementProvider.kt:88)"
            r11 = -1936270255(0xffffffff8c96dc51, float:-2.3243757E-31)
            androidx.compose.runtime.ComposerKt.traceEventStart(r11, r5, r6, r8)
        L4f:
            com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementContext r12 = r1.getContext()
            androidx.compose.ui.Modifier$Companion r6 = androidx.compose.ui.Modifier.Companion
            com.android.systemui.keyguard.ui.viewmodel.BurnInMovementState r8 = r2.getBurnIn()
            androidx.compose.ui.Modifier r13 = com.android.systemui.keyguard.ui.composable.modifier.BurnInModifiersKt.burnInAware(r6, r8, r9)
            com.android.systemui.keyguard.ui.viewmodel.BurnInMovementState r8 = r2.getBurnIn()
            androidx.compose.ui.Modifier r14 = com.android.systemui.keyguard.ui.composable.modifier.BurnInModifiersKt.burnInAware(r6, r8, r10)
            boolean r6 = r4.changed(r0)
            boolean r8 = r4.changedInstance(r2)
            r6 = r6 | r8
            r5 = r5 & 112(0x70, float:1.57E-43)
            if (r5 != r7) goto L73
            goto L74
        L73:
            r10 = r9
        L74:
            r5 = r6 | r10
            java.lang.Object r6 = r4.rememberedValue()
            if (r5 != 0) goto L84
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r6 != r5) goto L95
        L84:
            com.android.systemui.keyguard.ui.composable.elements.LockscreenRootElementProvider$RootElement$LockscreenElement$1$innerContext$1$1 r6 = new com.android.systemui.keyguard.ui.composable.elements.LockscreenRootElementProvider$RootElement$LockscreenElement$1$innerContext$1$1
            r6.<init>()
            r6.$burnInTracker = r0
            r6.$viewModel = r2
            r6.$onSettingsMenuPlaced = r3
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.updateRememberedValue(r6)
        L95:
            r15 = r6
            kotlin.jvm.functions.Function2 r15 = (kotlin.jvm.functions.Function2) r15
            r17 = 8
            r18 = 0
            r16 = 0
            com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementContext r0 = com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementContext.copy$default(r12, r13, r14, r15, r16, r17, r18)
            com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope$LockscreenScopeFactory r3 = r1.getScopeFactory()
            com.android.compose.animation.scene.BaseContentScope r1 = r1.getContentScope()
            com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope r0 = r3.create(r1, r0)
            boolean r1 = r2.isUdfpsSupported()
            r2 = 0
            com.android.systemui.keyguard.ui.composable.elements.LockscreenRootElementProviderKt.LockscreenSceneLayout(r0, r1, r2, r4, r9)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lc3
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lc3
        Lc0:
            r4.skipToGroupEnd()
        Lc3:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.LockscreenRootElementProvider$RootElement$$ExternalSyntheticLambda2.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
