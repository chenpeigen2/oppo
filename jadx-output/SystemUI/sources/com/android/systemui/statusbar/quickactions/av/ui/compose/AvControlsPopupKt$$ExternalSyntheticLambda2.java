package com.android.systemui.statusbar.quickactions.av.ui.compose;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.AvControlsPopupViewModel;
import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.PageType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class AvControlsPopupKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ AvControlsPopupViewModel f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ MutableState f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Composer composer;
        AvControlsPopupViewModel avControlsPopupViewModel = this.f$0;
        Function1 function1 = this.f$1;
        Function0 function0 = this.f$2;
        MutableState mutableState = this.f$3;
        Composer composer2 = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer2.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1178196410, iIntValue, -1, "com.android.systemui.statusbar.quickactions.av.ui.compose.AvControlsChipPopup.<anonymous> (AvControlsPopup.kt:60)");
            }
            Modifier modifierM464padding3ABfNKs = PaddingKt.m464padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), Dp.m4514constructorimpl(14.0f));
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM464padding3ABfNKs);
            ComposeUiNode.Companion companion = ComposeUiNode.Companion;
            Function0 constructor = companion.getConstructor();
            if (composer2.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor);
            } else {
                composer2.useNode();
            }
            Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composer2);
            ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            int iOrdinal = ((PageType) mutableState.getValue()).ordinal();
            if (iOrdinal == 0) {
                composer = composer2;
                composer.startReplaceGroup(343203031);
                AvControlsPanelContentKt.AvControlsPanelContent(avControlsPopupViewModel.getAvControlsPanelContentViewModelFactory(), function1, null, composer, 48, 4);
                composer.endReplaceGroup();
            } else if (iOrdinal == 1) {
                composer2.startReplaceGroup(343740137);
                BlurDrillInKt.BlurDrillIn(avControlsPopupViewModel.getBlurDrillInViewModelFactory(), function0, null, composer2, 48, 4);
                composer = composer2;
                composer.endReplaceGroup();
            } else if (iOrdinal == 2) {
                composer2.startReplaceGroup(343997437);
                StudioLookDrillInKt.StudioLookDrillIn(avControlsPopupViewModel.getStudioLookDrillInViewModelFactory(), function0, null, composer2, 48, 4);
                composer = composer2;
                composer.endReplaceGroup();
            } else {
                if (iOrdinal != 3) {
                    throw TextFieldImplKt$$ExternalSyntheticOutline0.m(composer2, 1673638341);
                }
                composer2.startReplaceGroup(343481504);
                composer = composer2;
                SensorActivityDrillInKt.SensorActivityDrillIn(avControlsPopupViewModel.getSensorActivityViewModelFactory(), function1, null, composer, 48, 4);
                composer.endReplaceGroup();
            }
            composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
