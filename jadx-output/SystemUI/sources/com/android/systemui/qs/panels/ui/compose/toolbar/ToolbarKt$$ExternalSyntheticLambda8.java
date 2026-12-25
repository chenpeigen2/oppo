package com.android.systemui.qs.panels.ui.compose.toolbar;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import com.android.compose.theme.AndroidColorScheme;
import com.android.compose.theme.AndroidColorSchemeKt;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ToolbarKt$$ExternalSyntheticLambda8 implements Function3 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ FooterActionsButtonViewModel f$1;
    public /* synthetic */ long f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long jM3027getTransparent0d7_KjU;
        boolean z = this.f$0;
        FooterActionsButtonViewModel footerActionsButtonViewModel = this.f$1;
        long j = this.f$2;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(701673768, iIntValue, -1, "com.android.systemui.qs.panels.ui.compose.toolbar.IconButton.<anonymous> (Toolbar.kt:212)");
        }
        if (z) {
            composer.startReplaceGroup(-42533300);
            jM3027getTransparent0d7_KjU = ((AndroidColorScheme) composer.consume(AndroidColorSchemeKt.getLocalAndroidColorScheme())).m5006getSurfaceEffect10d7_KjU();
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-42450871);
            composer.endReplaceGroup();
            jM3027getTransparent0d7_KjU = Color.Companion.m3027getTransparent0d7_KjU();
        }
        Modifier.Companion companion = Modifier.Companion;
        IconButtonDimensions iconButtonDimensions = IconButtonDimensions.INSTANCE;
        Modifier modifierM138backgroundbw27NRU = BackgroundKt.m138backgroundbw27NRU(SizeKt.m504size3ABfNKs(companion, iconButtonDimensions.getColoredBackgroundSize(composer, 6)), jM3027getTransparent0d7_KjU, RoundedCornerShapeKt.getCircleShape());
        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getCenter(), false);
        int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM138backgroundbw27NRU);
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
        ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
        Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
        ToolbarKt.m6500ToolbarIconFNF3uiM(footerActionsButtonViewModel.getIcon(), SizeKt.m504size3ABfNKs(companion, iconButtonDimensions.getIconSize(composer, 6)), j, composer, 0);
        composer.endNode();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
