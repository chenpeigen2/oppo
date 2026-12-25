package com.android.systemui.flashlight.ui.composable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderState;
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
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class VerticalFlashlightSliderKt$$ExternalSyntheticLambda10 implements Function3 {
    public /* synthetic */ MutableInteractionSource f$0;
    public /* synthetic */ SliderColors f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        float fM4514constructorimpl;
        MutableInteractionSource mutableInteractionSource = this.f$0;
        SliderColors sliderColors = this.f$1;
        SliderState sliderState = (SliderState) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= (iIntValue & 8) == 0 ? composer.changed(sliderState) : composer.changedInstance(sliderState) ? 4 : 2;
        }
        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-794704003, iIntValue, -1, "com.android.systemui.flashlight.ui.composable.VerticalFlashlightSlider.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VerticalFlashlightSlider.kt:207)");
            }
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            Modifier.Companion companion = Modifier.Companion;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            float value = sliderState.getValue() / ((Number) sliderState.getValueRange().getEndInclusive()).floatValue();
            boolean zIsDragging = sliderState.isDragging();
            if (value != 1.0f || zIsDragging) {
                Specs specs = Specs.INSTANCE;
                fM4514constructorimpl = Dp.m4514constructorimpl(specs.m5769getTHUMB_MIN_HEIGHTD9Ej5fM() + Dp.m4514constructorimpl(Dp.m4514constructorimpl(specs.m5768getTHUMB_MAX_HEIGHTD9Ej5fM() - specs.m5769getTHUMB_MIN_HEIGHTD9Ej5fM()) * value));
            } else {
                fM4514constructorimpl = Specs.INSTANCE.m5773getTRACK_LENGTHD9Ej5fM();
            }
            VerticalFlashlightSliderKt.m5775Thumb_ngmBi8(mutableInteractionSource, sliderColors, DpKt.m4523DpSizeYgX7TsA(Specs.INSTANCE.m5770getTHUMB_WIDTHD9Ej5fM(), ((Dp) AnimateAsStateKt.m91animateDpAsStateAjpBEmI(fM4514constructorimpl, null, null, null, composer, 0, 14).getValue()).value), null, false, composer, 6, 24);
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
