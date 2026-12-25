package com.oplus.systemui.scenario.host.impl.domain.binder;

import android.content.Context;
import android.os.Trace;
import android.view.View;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextOverflow;
import com.android.systemui.R;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.oplus.systemui.scenario.host.api.data.model.ScenarioInfo;
import com.oplus.systemui.scenario.host.impl.domain.viewmodel.PrivacyScenarioDialogViewModel;
import com.oplus.systemui.scenario.host.impl.ui.composable.DensityExKt;
import com.oplus.systemui.scenario.host.impl.ui.composable.ModifierExKt;
import com.oplusos.systemui.common.viewdialog.model.DialogPage;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ScenarioDialogViewBinder$$ExternalSyntheticLambda6 implements Function4 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ float f$2;

    public /* synthetic */ ScenarioDialogViewBinder$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.$r8$classId) {
            case 0:
                View view = (View) this.f$0;
                View view2 = (View) this.f$1;
                float f = this.f$2;
                AnimatedContentScope animatedContentScope = (AnimatedContentScope) obj;
                DialogPage dialogPage = (DialogPage) obj2;
                Composer composer = (Composer) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1213542820, iIntValue, -1, "com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder.DialogContent.<anonymous>.<anonymous> (ScenarioDialogViewBinder.kt:291)");
                }
                Modifier modifierInterceptInputDuringAnimation = ModifierExKt.interceptInputDuringAnimation(Modifier.Companion, animatedContentScope.getTransition(), "ScenarioDialogContent", composer, 390, 0);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierInterceptInputDuringAnimation);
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
                ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
                Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
                composer.startReplaceGroup(-2032204409);
                Trace.traceBegin(8L, "ScenarioDialogTargetPage:" + dialogPage);
                try {
                    if (dialogPage == null) {
                        composer.startReplaceGroup(-2065423258);
                        ScenarioDialogViewBinder.INSTANCE.m10457HomePageLayoutTDGSqEk(view, view2, f, composer, 4096);
                        composer.endReplaceGroup();
                    } else {
                        composer.startReplaceGroup(-2065420217);
                        ScenarioDialogViewBinder.INSTANCE.DetailPageLayout(dialogPage, composer, ((iIntValue >> 3) & 14) | 64);
                        composer.endReplaceGroup();
                    }
                    Trace.traceEnd(8L);
                    composer.endReplaceGroup();
                    composer.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    Trace.traceEnd(8L);
                    throw th;
                }
            default:
                PrivacyScenarioDialogViewModel privacyScenarioDialogViewModel = (PrivacyScenarioDialogViewModel) this.f$0;
                Context context = (Context) this.f$1;
                float f2 = this.f$2;
                String str = (String) obj2;
                Composer composer2 = (Composer) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(572257137, iIntValue2, -1, "com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder.HomeScenarioHeader.<anonymous> (ScenarioDialogViewBinder.kt:456)");
                }
                if (str == null) {
                    composer2.startReplaceGroup(1387223462);
                    ScenarioDialogViewBinder scenarioDialogViewBinder = ScenarioDialogViewBinder.INSTANCE;
                    Integer numValueOf = Integer.valueOf(R.drawable.scenario_assistant_icon);
                    ScenarioInfo scenarioInfo = privacyScenarioDialogViewModel.getScenarioInfo();
                    scenarioDialogViewBinder.DialogHeader("ScenarioHeader", numValueOf, scenarioInfo != null ? scenarioInfo.getScenarioName() : null, null, composer2, 32774, 8);
                    composer2.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(1387482064);
                    TextKt.m1734TextNvy7gAk(str, PaddingKt.m466paddingVpY3zN4$default(SizeKt.wrapContentHeight$default(SizeKt.m491height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), PrimitiveResources_androidKt.dimensionResource(R.dimen.scenario_dialog_header_height, composer2, 0)), Alignment.Companion.getCenterVertically(), false, 2, null), f2, 0.0f, 2, null), ColorKt.Color(COUIContextUtil.getAttrColor(context, R.attr.couiColorLabelPrimary)), null, DensityExKt.lockDpiToSp(R.dimen.scenario_dialog_tip_text_size, composer2, 0), null, FontWeight.Companion.getNormal(), null, 0L, null, TextAlign.m4450boximpl(TextAlign.Companion.m4452getCentere0LSkKk()), DensityExKt.lockDpiToSp(R.dimen.scenario_dialog_tip_line_height, composer2, 0), TextOverflow.Companion.m4485getEllipsisgIe3tQ8(), false, 2, 0, null, null, composer2, ((iIntValue2 >> 3) & 14) | 1572864, 24960, 238504);
                    composer2.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                return Unit.INSTANCE;
        }
    }
}
