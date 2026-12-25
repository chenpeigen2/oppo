package com.android.systemui.communal.ui.compose.section;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.TouchAppKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ComposableSingletons$CommunalPopupSectionKt$$ExternalSyntheticLambda0 implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-900706228, iIntValue, -1, "com.android.systemui.communal.ui.compose.section.ComposableSingletons$CommunalPopupSectionKt.lambda$-900706228.<anonymous> (CommunalPopupSection.kt:183)");
            }
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            ColorScheme colorScheme = materialTheme.getColorScheme(composer, 0);
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifierM464padding3ABfNKs = PaddingKt.m464padding3ABfNKs(BackgroundKt.m138backgroundbw27NRU(SizeKt.m491height3ABfNKs(companion, Dp.m4514constructorimpl(56.0f)), colorScheme.m1185getSecondary0d7_KjU(), RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(Dp.m4514constructorimpl(50.0f))), Dp.m4514constructorimpl(16.0f));
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getCenter(), Alignment.Companion.getCenterVertically(), composer, 54);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM464padding3ABfNKs);
            ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
            Function0 constructor = companion2.getConstructor();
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicyRowMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            IconKt.m1372Iconww6aTOc(TouchAppKt.getTouchApp(Icons.Outlined.INSTANCE), StringResources_androidKt.stringResource(R.string.popup_on_dismiss_cta_tile_text, composer, 0), SizeKt.m504size3ABfNKs(companion, Dp.m4514constructorimpl(20.0f)), colorScheme.m1168getOnSecondary0d7_KjU(), composer, 384, 0);
            SpacerKt.Spacer(SizeKt.m504size3ABfNKs(companion, Dp.m4514constructorimpl(8.0f)), composer, 6);
            TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(R.string.popup_on_dismiss_cta_tile_text, composer, 0), null, colorScheme.m1168getOnSecondary0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, materialTheme.getTypography(composer, 0).getTitleSmall(), composer, 0, 0, 131066);
            composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
