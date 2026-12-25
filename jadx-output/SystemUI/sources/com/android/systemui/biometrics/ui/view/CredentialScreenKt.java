package com.android.systemui.biometrics.ui.view;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class CredentialScreenKt {
    /* JADX WARN: Removed duplicated region for block: B:135:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CredentialScreen(com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel.Factory r37, kotlin.jvm.functions.Function0 r38, kotlin.jvm.functions.Function2 r39, kotlin.jvm.functions.Function1 r40, kotlin.jvm.functions.Function0 r41, androidx.compose.runtime.Composer r42, int r43, int r44) {
        /*
            Method dump skipped, instructions count: 1100
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.view.CredentialScreenKt.CredentialScreen(com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel$Factory, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void LandscapeCredentialLayout(CredentialHeaderViewModel credentialHeaderViewModel, Function2 function2, Function2 function22, Function0 function0, boolean z, Function0 function02, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1718444226);
        int i2 = 2;
        int i3 = i | (composerStartRestartGroup.changed(credentialHeaderViewModel) ? 4 : 2) | (composerStartRestartGroup.changedInstance(function0) ? 2048 : 1024) | (composerStartRestartGroup.changed(z) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192) | (composerStartRestartGroup.changedInstance(function02) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS);
        if (composerStartRestartGroup.shouldExecute((74899 & i3) != 74898, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1718444226, i3, -1, "com.android.systemui.biometrics.ui.view.LandscapeCredentialLayout (CredentialScreen.kt:306)");
            }
            Modifier modifierM511widthInVpY3zN4$default = SizeKt.m511widthInVpY3zN4$default(PaddingKt.m464padding3ABfNKs(WindowInsetsPadding_androidKt.navigationBarsPadding(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), 0.0f, 1, null)), Dp.m4514constructorimpl(24.0f)), 0.0f, Dp.m4514constructorimpl(800.0f), 1);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getSpaceEvenly(), Alignment.Companion.getTop(), composerStartRestartGroup, 54);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM511widthInVpY3zN4$default);
            ComposeUiNode.Companion companion = ComposeUiNode.Companion;
            Function0 constructor = companion.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composerStartRestartGroup);
            ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyRowMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            CredentialScreenKt$$ExternalSyntheticLambda17 credentialScreenKt$$ExternalSyntheticLambda17 = new CredentialScreenKt$$ExternalSyntheticLambda17(i2);
            credentialScreenKt$$ExternalSyntheticLambda17.f$2 = rowScopeInstance;
            credentialScreenKt$$ExternalSyntheticLambda17.f$4 = z;
            credentialScreenKt$$ExternalSyntheticLambda17.f$3 = function0;
            credentialScreenKt$$ExternalSyntheticLambda17.f$1 = function22;
            credentialScreenKt$$ExternalSyntheticLambda17.f$0 = credentialHeaderViewModel;
            credentialScreenKt$$ExternalSyntheticLambda17.f$5 = function02;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1207116661, true, credentialScreenKt$$ExternalSyntheticLambda17, composerStartRestartGroup, 54);
            CredentialScreenKt$$ExternalSyntheticLambda20 credentialScreenKt$$ExternalSyntheticLambda20 = new CredentialScreenKt$$ExternalSyntheticLambda20();
            credentialScreenKt$$ExternalSyntheticLambda20.f$0 = rowScopeInstance;
            credentialScreenKt$$ExternalSyntheticLambda20.f$1 = function2;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-495653632, true, credentialScreenKt$$ExternalSyntheticLambda20, composerStartRestartGroup, 54);
            if (z) {
                composerStartRestartGroup.startReplaceGroup(-905388224);
                ((ComposableLambdaImpl) composableLambdaRememberComposableLambda2).invoke((Object) composerStartRestartGroup, (Object) 6);
                ((ComposableLambdaImpl) composableLambdaRememberComposableLambda).invoke((Object) composerStartRestartGroup, (Object) 6);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-905322752);
                ((ComposableLambdaImpl) composableLambdaRememberComposableLambda).invoke((Object) composerStartRestartGroup, (Object) 6);
                ((ComposableLambdaImpl) composableLambdaRememberComposableLambda2).invoke((Object) composerStartRestartGroup, (Object) 6);
                composerStartRestartGroup.endReplaceGroup();
            }
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CredentialScreenKt$$ExternalSyntheticLambda17 credentialScreenKt$$ExternalSyntheticLambda172 = new CredentialScreenKt$$ExternalSyntheticLambda17(1);
            credentialScreenKt$$ExternalSyntheticLambda172.f$0 = credentialHeaderViewModel;
            credentialScreenKt$$ExternalSyntheticLambda172.f$1 = function2;
            credentialScreenKt$$ExternalSyntheticLambda172.f$2 = function22;
            credentialScreenKt$$ExternalSyntheticLambda172.f$3 = function0;
            credentialScreenKt$$ExternalSyntheticLambda172.f$4 = z;
            credentialScreenKt$$ExternalSyntheticLambda172.f$5 = function02;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(credentialScreenKt$$ExternalSyntheticLambda172);
        }
    }

    public static final void PortraitCredentialLayout(CredentialHeaderViewModel credentialHeaderViewModel, Function2 function2, Function2 function22, Function0 function0, boolean z, Function0 function02, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1735597762);
        int i2 = i | (composerStartRestartGroup.changed(credentialHeaderViewModel) ? 4 : 2) | (composerStartRestartGroup.changedInstance(function0) ? 2048 : 1024) | (composerStartRestartGroup.changed(z) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192) | (composerStartRestartGroup.changedInstance(function02) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS);
        int i3 = 0;
        if (composerStartRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1735597762, i2, -1, "com.android.systemui.biometrics.ui.view.PortraitCredentialLayout (CredentialScreen.kt:246)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null);
            CredentialScreenKt$$ExternalSyntheticLambda16 credentialScreenKt$$ExternalSyntheticLambda16 = new CredentialScreenKt$$ExternalSyntheticLambda16();
            credentialScreenKt$$ExternalSyntheticLambda16.f$0 = function0;
            credentialScreenKt$$ExternalSyntheticLambda16.f$1 = z;
            credentialScreenKt$$ExternalSyntheticLambda16.f$2 = function2;
            credentialScreenKt$$ExternalSyntheticLambda16.f$3 = function22;
            credentialScreenKt$$ExternalSyntheticLambda16.f$4 = credentialHeaderViewModel;
            credentialScreenKt$$ExternalSyntheticLambda16.f$5 = function02;
            VarHandle.storeStoreFence();
            BoxWithConstraintsKt.BoxWithConstraints(modifierFillMaxWidth$default, null, false, ComposableLambdaKt.rememberComposableLambda(-1892267992, true, credentialScreenKt$$ExternalSyntheticLambda16, composerStartRestartGroup, 54), composerStartRestartGroup, 3078, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CredentialScreenKt$$ExternalSyntheticLambda17 credentialScreenKt$$ExternalSyntheticLambda17 = new CredentialScreenKt$$ExternalSyntheticLambda17(i3);
            credentialScreenKt$$ExternalSyntheticLambda17.f$0 = credentialHeaderViewModel;
            credentialScreenKt$$ExternalSyntheticLambda17.f$1 = function2;
            credentialScreenKt$$ExternalSyntheticLambda17.f$2 = function22;
            credentialScreenKt$$ExternalSyntheticLambda17.f$3 = function0;
            credentialScreenKt$$ExternalSyntheticLambda17.f$4 = z;
            credentialScreenKt$$ExternalSyntheticLambda17.f$5 = function02;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(credentialScreenKt$$ExternalSyntheticLambda17);
        }
    }
}
