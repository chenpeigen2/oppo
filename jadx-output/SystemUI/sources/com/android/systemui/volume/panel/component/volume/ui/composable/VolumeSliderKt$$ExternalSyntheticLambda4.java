package com.android.systemui.volume.panel.component.volume.ui.composable;

import android.content.res.Resources;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BasicMarqueeKt;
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
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class VolumeSliderKt$$ExternalSyntheticLambda4 implements Function3 {
    public /* synthetic */ String f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Resources.NotFoundException {
        String str = this.f$0;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2110735944, iIntValue, -1, "com.android.systemui.volume.panel.component.volume.ui.composable.VolumeSlider.<anonymous>.<anonymous>.<anonymous> (VolumeSlider.kt:196)");
        }
        Modifier.Companion companion = Modifier.Companion;
        Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m468paddingqDBjuR0$default(companion, 0.0f, 0.0f, 0.0f, Dp.m4514constructorimpl(12.0f), 7, null), VolumeSlidersMotionTestKeys.DISABLED_MESSAGE_TAG);
        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.m384spacedBy0680j_4(Dp.m4514constructorimpl(8.0f)), Alignment.Companion.getCenterVertically(), composer, 54);
        int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierTestTag);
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
        Painter painterPainterResource = PainterResources_androidKt.painterResource(R.drawable.ic_error_outline, composer, 0);
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        IconKt.m1371Iconww6aTOc(painterPainterResource, (String) null, SizeKt.m504size3ABfNKs(companion, Dp.m4514constructorimpl(16.0f)), materialTheme.getColorScheme(composer, 0).m1172getOnSurface0d7_KjU(), composer, 440, 0);
        long jM1172getOnSurface0d7_KjU = materialTheme.getColorScheme(composer, 0).m1172getOnSurface0d7_KjU();
        TextStyle labelSmall = materialTheme.getTypography(composer, 0).getLabelSmall();
        Modifier modifierM144basicMarquee1Mj1MLw$default = BasicMarqueeKt.m144basicMarquee1Mj1MLw$default(companion, 0, 0, 63);
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new VolumeSliderKt$$ExternalSyntheticLambda0(1);
            composer.updateRememberedValue(objRememberedValue);
        }
        TextKt.m1734TextNvy7gAk(str, SemanticsModifierKt.clearAndSetSemantics(modifierM144basicMarquee1Mj1MLw$default, (Function1) objRememberedValue), jM1172getOnSurface0d7_KjU, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, labelSmall, composer, 0, 0, 131064);
        composer.endNode();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
