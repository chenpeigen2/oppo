package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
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
import com.android.systemui.screencapture.common.ui.compose.RadioButtonGroupKt;
import com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType;
import com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureToolbarViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PreCaptureToolbarKt$$ExternalSyntheticLambda8 implements Function3 {
    public /* synthetic */ PreCaptureToolbarViewModel f$0;
    public /* synthetic */ ScreenCaptureType f$1;
    public /* synthetic */ List f$2;
    public /* synthetic */ List f$3;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        PreCaptureToolbarViewModel preCaptureToolbarViewModel = this.f$0;
        ScreenCaptureType screenCaptureType = this.f$1;
        List list = this.f$2;
        List list2 = this.f$3;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1988883240, iIntValue, -1, "com.android.systemui.screencapture.record.largescreen.ui.compose.PreCaptureToolbar.<anonymous> (PreCaptureToolbar.kt:193)");
            }
            Modifier.Companion companion = Modifier.Companion;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.getTop(), composer, 0);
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
            if (preCaptureToolbarViewModel.getScreenRecordingSupported()) {
                composer.startReplaceGroup(7102367);
                CaptureSettingsMenuKt.CaptureSettingsMenu(preCaptureToolbarViewModel, screenCaptureType == ScreenCaptureType.RECORDING, composer, 0);
            } else {
                composer.startReplaceGroup(-567002);
            }
            composer.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.m504size3ABfNKs(companion, Dp.m4514constructorimpl(8.0f)), composer, 6);
            RadioButtonGroupKt.RadioButtonGroup(list, null, null, composer, 0, 6);
            if (preCaptureToolbarViewModel.getScreenRecordingSupported()) {
                composer.startReplaceGroup(7455240);
                SpacerKt.Spacer(SizeKt.m504size3ABfNKs(companion, Dp.m4514constructorimpl(16.0f)), composer, 6);
                RadioButtonGroupKt.RadioButtonGroup(list2, null, null, composer, 0, 6);
                composer = composer;
            } else {
                composer.startReplaceGroup(-567002);
            }
            composer.endReplaceGroup();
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
