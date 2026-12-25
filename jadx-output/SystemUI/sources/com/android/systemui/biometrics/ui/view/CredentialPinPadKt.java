package com.android.systemui.biometrics.ui.view;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class CredentialPinPadKt {
    /* JADX WARN: Removed duplicated region for block: B:51:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /* renamed from: CredentialPinPad-nbWgWpA, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m5494CredentialPinPadnbWgWpA(kotlin.jvm.functions.Function1 r17, kotlin.jvm.functions.Function0 r18, kotlin.jvm.functions.Function0 r19, boolean r20, com.android.systemui.bouncer.ui.viewmodel.ActionButtonAppearance r21, float r22, float r23, androidx.compose.runtime.Composer r24, int r25, int r26) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.view.CredentialPinPadKt.m5494CredentialPinPadnbWgWpA(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, boolean, com.android.systemui.bouncer.ui.viewmodel.ActionButtonAppearance, float, float, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void PinDisplay(String str, boolean z, Modifier modifier, Composer composer, int i, int i2) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1142966015);
        int i3 = (i & 6) == 0 ? (composerStartRestartGroup.changed(str) ? 4 : 2) | i : i;
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 131) != 130, i3 & 1)) {
            if ((i2 & 2) != 0) {
                z = false;
            }
            if (i4 != 0) {
                modifier = Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1142966015, i3, -1, "com.android.systemui.biometrics.ui.view.PinDisplay (CredentialPinPad.kt:173)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM384spacedBy0680j_4 = Arrangement.INSTANCE.m384spacedBy0680j_4(Dp.m4514constructorimpl(16.0f));
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            Modifier modifierM491height3ABfNKs = SizeKt.m491height3ABfNKs(modifier, Dp.m4514constructorimpl(30.0f));
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM384spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM491height3ABfNKs);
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
            composerStartRestartGroup.startReplaceGroup(1614343942);
            int length = str.length();
            for (int i5 = 0; i5 < length; i5++) {
                BoxKt.Box(BackgroundKt.m138backgroundbw27NRU(SizeKt.m504size3ABfNKs(Modifier.Companion, Dp.m4514constructorimpl(16.0f)), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m1180getPrimary0d7_KjU(), RoundedCornerShapeKt.getCircleShape()), composerStartRestartGroup, 0);
            }
            if (ChangeSize$$ExternalSyntheticOutline0.m(composerStartRestartGroup)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CredentialPinPadKt$$ExternalSyntheticLambda6 credentialPinPadKt$$ExternalSyntheticLambda6 = new CredentialPinPadKt$$ExternalSyntheticLambda6();
            credentialPinPadKt$$ExternalSyntheticLambda6.f$0 = str;
            credentialPinPadKt$$ExternalSyntheticLambda6.f$1 = z;
            credentialPinPadKt$$ExternalSyntheticLambda6.f$2 = modifier;
            credentialPinPadKt$$ExternalSyntheticLambda6.f$3 = i;
            credentialPinPadKt$$ExternalSyntheticLambda6.f$4 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(credentialPinPadKt$$ExternalSyntheticLambda6);
        }
    }
}
