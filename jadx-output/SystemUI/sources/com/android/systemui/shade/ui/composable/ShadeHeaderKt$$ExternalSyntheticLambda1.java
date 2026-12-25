package com.android.systemui.shade.ui.composable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.compose.modifiers.SysuiTestTagKt;
import com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KFunction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeHeaderKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ float f$0;
    public /* synthetic */ ShadeHeaderViewModel f$1;
    public /* synthetic */ ContentScope f$2;
    public /* synthetic */ long f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        float f = this.f$0;
        ShadeHeaderViewModel shadeHeaderViewModel = this.f$1;
        ContentScope contentScope = this.f$2;
        long j = this.f$3;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1598974845, iIntValue, -1, "com.android.systemui.shade.ui.composable.CollapsedShadeHeader.<anonymous> (ShadeHeader.kt:205)");
            }
            Alignment.Companion companion = Alignment.Companion;
            Alignment.Vertical centerVertically = companion.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM384spacedBy0680j_4 = Arrangement.INSTANCE.m384spacedBy0680j_4(Dp.m4514constructorimpl(5.0f));
            Modifier.Companion companion2 = Modifier.Companion;
            Modifier modifierLayoutId = LayoutIdKt.layoutId(PaddingKt.m466paddingVpY3zN4$default(companion2, f, 0.0f, 2, null), ShadeHeader$LayoutId.StartContent);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM384spacedBy0680j_4, centerVertically, composer, 54);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierLayoutId);
            ComposeUiNode.Companion companion3 = ComposeUiNode.Companion;
            Function0 constructor = companion3.getConstructor();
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, measurePolicyRowMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            boolean zChangedInstance = composer.changedInstance(shadeHeaderViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                obj3 = null;
                objRememberedValue = new ShadeHeaderKt$CollapsedShadeHeader$1$1$1$1(0, shadeHeaderViewModel, ShadeHeaderViewModel.class, "onClockClicked", "onClockClicked()V", 0);
                composer.updateRememberedValue(objRememberedValue);
            } else {
                obj3 = null;
            }
            ShadeHeaderKt.m6678ClockM8YrEPQ(contentScope, SizeKt.wrapContentSize$default(SizeKt.m489defaultMinSizeVpY3zN4(SysuiTestTagKt.sysuiResTag(companion2, "expanded_header_clock"), Dp.m4514constructorimpl(48.0f), Dp.m4514constructorimpl(48.0f)), companion.getCenterStart(), false, 2, obj3), (Function0) ((KFunction) objRememberedValue), 0.0f, Color.m2994boximpl(j), composer, 48, 4);
            VariableDayDateKt.m6681VariableDayDateT042LqI(shadeHeaderViewModel.getLongerDateText(), shadeHeaderViewModel.getShorterDateText(), j, contentScope.element(companion2, ShadeHeader$Elements.INSTANCE.getCollapsedContentStart()), null, composer, 0, 16);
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
