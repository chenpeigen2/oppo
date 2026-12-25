package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.screencapture.common.ui.compose.LoadIconKt;
import com.android.systemui.screencapture.common.ui.compose.LoadingIconKt;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsColorPickerViewModel;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RecordDetailsColorPickerKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ RecordDetailsColorPickerViewModel f$1;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.android.systemui.screencapture.record.smallscreen.ui.compose.RecordDetailsColorPickerKt$$ExternalSyntheticLambda4, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r6v2, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier modifier = this.f$0;
        RecordDetailsColorPickerViewModel recordDetailsColorPickerViewModel = this.f$1;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2100715103, iIntValue, -1, "com.android.systemui.screencapture.record.smallscreen.ui.compose.RecordDetailsColorPicker.<anonymous> (RecordDetailsColorPicker.kt:59)");
            }
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            Modifier modifierM491height3ABfNKs = SizeKt.m491height3ABfNKs(ScrollKt.horizontalScroll(modifier, ScrollKt.rememberScrollState(0, composer, 0, 1), true, null, false), Dp.m4514constructorimpl(56.0f));
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer, 54);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM491height3ABfNKs);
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyRowMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            LoadingIconKt.m6584LoadingIconFNF3uiM((Icon) LoadIconKt.loadIcon(recordDetailsColorPickerViewModel, R.drawable.ic_selfie_expressive, null, composer, 384).getValue(), PaddingKt.m464padding3ABfNKs(SizeKt.m504size3ABfNKs(Modifier.Companion, Dp.m4514constructorimpl(48.0f)), Dp.m4514constructorimpl(14.0f)), 0L, composer, 48, 4);
            composer.startReplaceGroup(2092226413);
            Iterator<Integer> it = recordDetailsColorPickerViewModel.getAvailableCameraColors().iterator();
            ?? r6 = composer;
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                long jColor = ColorKt.Color(iIntValue2);
                boolean z = iIntValue2 == recordDetailsColorPickerViewModel.getCameraColor();
                Modifier modifierClip = ClipKt.clip(SizeKt.m504size3ABfNKs(Modifier.Companion, Dp.m4514constructorimpl(48.0f)), RoundedCornerShapeKt.getCircleShape());
                boolean zChangedInstance = r6.changedInstance(recordDetailsColorPickerViewModel) | r6.changed(iIntValue2);
                Function0 function0RememberedValue = r6.rememberedValue();
                if (zChangedInstance || function0RememberedValue == Composer.Companion.getEmpty()) {
                    function0RememberedValue = new RecordDetailsColorPickerKt$$ExternalSyntheticLambda4();
                    function0RememberedValue.f$0 = recordDetailsColorPickerViewModel;
                    function0RememberedValue.f$1 = iIntValue2;
                    VarHandle.storeStoreFence();
                    r6.updateRememberedValue(function0RememberedValue);
                }
                Composer composer2 = r6;
                RecordDetailsColorPickerKt.m6613RecordDetailsColorItemZpE073E(jColor, z, ClickableKt.m161clickableoSLSa3U$default(modifierClip, false, null, null, function0RememberedValue, 15), 0L, composer2, 0, 8);
                r6 = composer2;
            }
            if (ChangeSize$$ExternalSyntheticOutline0.m(r6)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
