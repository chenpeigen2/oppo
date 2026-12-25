package com.android.systemui.screencapture.common.ui.compose;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonDefaults;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PostCaptureToastBarKt$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ List f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        List<ActionButtonGroupItem> list = this.f$0;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            int i = -1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(510604995, iIntValue, -1, "com.android.systemui.screencapture.common.ui.compose.PostCaptureToastBar.<anonymous> (PostCaptureToastBar.kt:50)");
            }
            Modifier modifierM464padding3ABfNKs = PaddingKt.m464padding3ABfNKs(Modifier.Companion, Dp.m4514constructorimpl(8.0f));
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.m384spacedBy0680j_4(Dp.m4514constructorimpl(8.0f)), Alignment.Companion.getTop(), composer, 6);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM464padding3ABfNKs);
            ComposeUiNode.Companion companion = ComposeUiNode.Companion;
            Function0 constructor = companion.getConstructor();
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composer);
            ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyRowMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            composer.startReplaceGroup(-2048555738);
            for (ActionButtonGroupItem actionButtonGroupItem : list) {
                Function0 onClick = actionButtonGroupItem.getOnClick();
                boolean z = actionButtonGroupItem.getIcon() != null;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1818984128, 0, i, "com.android.systemui.screencapture.common.ui.compose.defaultColors (PostCaptureToastBar.kt:78)");
                }
                IconButtonDefaults iconButtonDefaults = IconButtonDefaults.INSTANCE;
                MaterialTheme materialTheme = MaterialTheme.INSTANCE;
                int i2 = i;
                Composer composer2 = composer;
                IconButtonColors iconButtonColorsM1351filledTonalIconButtonColorsro_MJ88 = iconButtonDefaults.m1351filledTonalIconButtonColorsro_MJ88(materialTheme.getColorScheme(composer, 0).m1185getSecondary0d7_KjU(), materialTheme.getColorScheme(composer, 0).m1168getOnSecondary0d7_KjU(), 0L, 0L, composer2, 0, 12);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                Modifier modifierM504size3ABfNKs = SizeKt.m504size3ABfNKs(Modifier.Companion, Dp.m4514constructorimpl(48.0f));
                PostCaptureToastBarKt$$ExternalSyntheticLambda2 postCaptureToastBarKt$$ExternalSyntheticLambda2 = new PostCaptureToastBarKt$$ExternalSyntheticLambda2();
                postCaptureToastBarKt$$ExternalSyntheticLambda2.f$0 = actionButtonGroupItem;
                VarHandle.storeStoreFence();
                composer = composer2;
                IconButtonKt.FilledTonalIconButton(onClick, modifierM504size3ABfNKs, z, (Shape) null, iconButtonColorsM1351filledTonalIconButtonColorsro_MJ88, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-374517552, true, postCaptureToastBarKt$$ExternalSyntheticLambda2, composer2, 54), composer, 1572912, 40);
                i = i2;
            }
            if (ChangeSize$$ExternalSyntheticOutline0.m(composer)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
