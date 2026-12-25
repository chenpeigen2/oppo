package com.android.systemui.shade.ui.composable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.privacy.PrivacyItem;
import com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KFunction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeHeaderKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ ShadeHeaderViewModel f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ ContentScope f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ long f$4;
    public /* synthetic */ State f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ShadeHeaderViewModel shadeHeaderViewModel = this.f$0;
        float f = this.f$1;
        ContentScope contentScope = this.f$2;
        boolean z = this.f$3;
        long j = this.f$4;
        State state = this.f$5;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1608745406, iIntValue, -1, "com.android.systemui.shade.ui.composable.CollapsedShadeHeader.<anonymous> (ShadeHeader.kt:229)");
            }
            if (shadeHeaderViewModel.isPrivacyChipVisible()) {
                composer.startReplaceGroup(-1405599328);
                Modifier.Companion companion = Modifier.Companion;
                Modifier modifierLayoutId = LayoutIdKt.layoutId(PaddingKt.m466paddingVpY3zN4$default(SizeKt.fillMaxSize$default(companion, 0.0f, 1, null), f, 0.0f, 2, null), ShadeHeader$LayoutId.EndContent);
                Alignment.Companion companion2 = Alignment.Companion;
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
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
                ChangeSize$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
                Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                List<PrivacyItem> privacyItems = shadeHeaderViewModel.getPrivacyItems();
                boolean zChangedInstance = composer.changedInstance(shadeHeaderViewModel);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                    ShadeHeaderKt$CollapsedShadeHeader$2$1$1$1 shadeHeaderKt$CollapsedShadeHeader$2$1$1$1 = new ShadeHeaderKt$CollapsedShadeHeader$2$1$1$1(1, shadeHeaderViewModel, ShadeHeaderViewModel.class, "onPrivacyChipClicked", "onPrivacyChipClicked(Lcom/android/systemui/privacy/AbstractOngoingPrivacyChip;)V", 0);
                    composer.updateRememberedValue(shadeHeaderKt$CollapsedShadeHeader$2$1$1$1);
                    objRememberedValue = shadeHeaderKt$CollapsedShadeHeader$2$1$1$1;
                }
                ShadeHeaderKt.PrivacyChip(contentScope, privacyItems, (Function1) ((KFunction) objRememberedValue), boxScopeInstance.align(companion, companion2.getCenterEnd()), false, composer, 0, 8);
                composer.endNode();
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1405009398);
                Arrangement.Horizontal end = Arrangement.INSTANCE.getEnd();
                Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                Modifier modifierLayoutId2 = LayoutIdKt.layoutId(PaddingKt.m466paddingVpY3zN4$default(contentScope.element(Modifier.Companion, ShadeHeader$Elements.INSTANCE.getCollapsedContentEnd()), f, 0.0f, 2, null), ShadeHeader$LayoutId.EndContent);
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(end, centerVertically, composer, 54);
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierLayoutId2);
                ComposeUiNode.Companion companion4 = ComposeUiNode.Companion;
                Function0 constructor2 = companion4.getConstructor();
                if (composer.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                    throw null;
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor2);
                } else {
                    composer.useNode();
                }
                Composer composerM2598constructorimpl2 = Updater.m2598constructorimpl(composer);
                ChangeSize$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl2, measurePolicyRowMeasurePolicy, composerM2598constructorimpl2, currentCompositionLocalMap2);
                Updater.m2602setimpl(composerM2598constructorimpl2, modifierMaterializeModifier2, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl2, Integer.valueOf(iHashCode2), composerM2598constructorimpl2));
                if (z) {
                    composer.startReplaceGroup(973709092);
                    ShadeHeaderKt.ShadeCarrierGroup(shadeHeaderViewModel, null, composer, 0, 2);
                } else {
                    composer.startReplaceGroup(962237852);
                }
                composer.endReplaceGroup();
                boolean zChangedInstance2 = composer.changedInstance(shadeHeaderViewModel);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                    ShadeHeaderKt$CollapsedShadeHeader$2$2$1$1 shadeHeaderKt$CollapsedShadeHeader$2$2$1$1 = new ShadeHeaderKt$CollapsedShadeHeader$2$2$1$1(0, shadeHeaderViewModel, ShadeHeaderViewModel.class, "onSystemIconChipClicked", "onSystemIconChipClicked()V", 0);
                    composer.updateRememberedValue(shadeHeaderKt$CollapsedShadeHeader$2$2$1$1);
                    objRememberedValue2 = shadeHeaderKt$CollapsedShadeHeader$2$2$1$1;
                }
                ShadeHeaderKt$$ExternalSyntheticLambda9 shadeHeaderKt$$ExternalSyntheticLambda9 = new ShadeHeaderKt$$ExternalSyntheticLambda9(1);
                shadeHeaderKt$$ExternalSyntheticLambda9.f$0 = contentScope;
                shadeHeaderKt$$ExternalSyntheticLambda9.f$1 = shadeHeaderViewModel;
                shadeHeaderKt$$ExternalSyntheticLambda9.f$2 = j;
                shadeHeaderKt$$ExternalSyntheticLambda9.f$3 = state;
                VarHandle.storeStoreFence();
                ShadeHighlightChipKt.m6679ShadeHighlightChipRbDyVQ(null, 0L, 0L, 0L, null, false, z, (Function0) ((KFunction) objRememberedValue2), null, ComposableLambdaKt.rememberComposableLambda(-1055639561, true, shadeHeaderKt$$ExternalSyntheticLambda9, composer, 54), composer, 805306368, 319);
                composer.endNode();
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
