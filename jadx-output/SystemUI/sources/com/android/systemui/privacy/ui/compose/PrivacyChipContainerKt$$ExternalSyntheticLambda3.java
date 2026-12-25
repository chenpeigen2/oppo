package com.android.systemui.privacy.ui.compose;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.android.systemui.R;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PrivacyChipContainerKt$$ExternalSyntheticLambda3 implements Function3 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Set f$2;
    public /* synthetic */ boolean f$3;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i;
        boolean z = this.f$0;
        boolean z2 = this.f$1;
        Set set = this.f$2;
        boolean z3 = this.f$3;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(656870507, iIntValue, -1, "com.android.systemui.privacy.ui.compose.PrivacyChipContainer.<anonymous>.<anonymous> (PrivacyChipContainer.kt:87)");
        }
        Modifier.Companion companion = Modifier.Companion;
        Modifier modifierPadding = PaddingKt.padding(companion, z ? PrivacyChipContainer$Dimensions.INSTANCE.getCompressedPadding() : PrivacyChipContainer$Dimensions.INSTANCE.getRegularPadding());
        Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
        Arrangement arrangement = Arrangement.INSTANCE;
        PrivacyChipContainer$Dimensions privacyChipContainer$Dimensions = PrivacyChipContainer$Dimensions.INSTANCE;
        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.m384spacedBy0680j_4(privacyChipContainer$Dimensions.m6387getInterItemSpacingD9Ej5fM()), centerVertically, composer, 54);
        int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierPadding);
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
        if (z2) {
            composer.startReplaceGroup(530000504);
            composer.startMovableGroup(-398544542, "privacy-text");
            i = 2;
            TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(R.string.privacy_chip_container_leading_title, composer, 0), PaddingKt.m466paddingVpY3zN4$default(companion, privacyChipContainer$Dimensions.m6388getPrivacyTextExtraPaddingD9Ej5fM(), 0.0f, 2, null), PrivacyChipContainer$Colors.INSTANCE.getChevronAndText(composer, 6), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 0).getLabelMediumEmphasized(), composer, 48, 0, 131064);
            composer = composer;
            composer.endMovableGroup();
        } else {
            i = 2;
            composer.startReplaceGroup(525997939);
        }
        composer.endReplaceGroup();
        composer.startMovableGroup(-398529879, "nonLocation");
        PrivacyChipsKt.NonLocationPrivacyChip(set, null, composer, 0, i);
        composer.endMovableGroup();
        if (z3) {
            composer.startReplaceGroup(530567618);
            composer.startMovableGroup(-398526248, "location");
            PrivacyChipsKt.LocationPrivacyChip(null, composer, 0, 1);
            composer.endMovableGroup();
        } else {
            composer.startReplaceGroup(525997939);
        }
        composer.endReplaceGroup();
        composer.startMovableGroup(-398523520, "chevron");
        IconKt.m1371Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_chevron_end_round_filed, composer, 0), (String) null, SizeKt.m504size3ABfNKs(companion, privacyChipContainer$Dimensions.m6386getIconSizeD9Ej5fM()), PrivacyChipContainer$Colors.INSTANCE.getChevronAndText(composer, 6), composer, 440, 0);
        composer.endMovableGroup();
        composer.endNode();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
