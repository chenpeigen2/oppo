package com.android.systemui.statusbar.pipeline.shared.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.TextUnit;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.ui.compose.ContentDescriptionKt;
import com.android.systemui.statusbar.pipeline.mobile.data.OplusNetworkTypeText;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.OplusNetworkTypeTextModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class OplusStackedMobileIconLayoutStrategyKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ OplusNetworkTypeTextModel f$0;
    public /* synthetic */ OplusNetworkTypeText f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ FontFamily f$4;
    public /* synthetic */ FontWeight f$5;
    public /* synthetic */ TextUnit f$6;
    public /* synthetic */ OplusStackedMobileIconDimensions f$7;
    public /* synthetic */ TextUnit f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String strLoad;
        OplusNetworkTypeTextModel oplusNetworkTypeTextModel = this.f$0;
        OplusNetworkTypeText oplusNetworkTypeText = this.f$1;
        long j = this.f$2;
        Modifier modifier = this.f$3;
        FontFamily fontFamily = this.f$4;
        FontWeight fontWeight = this.f$5;
        TextUnit textUnit = this.f$6;
        OplusStackedMobileIconDimensions oplusStackedMobileIconDimensions = this.f$7;
        TextUnit textUnit2 = this.f$8;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-591043937, iIntValue, -1, "com.android.systemui.statusbar.pipeline.shared.ui.composable.NetworkTypeText.<anonymous> (OplusStackedMobileIconLayoutStrategy.kt:212)");
            }
            if (oplusNetworkTypeTextModel.getContentDescription() != 0) {
                composer.startReplaceGroup(1576070786);
                strLoad = ContentDescriptionKt.load(new ContentDescription.Resource(oplusNetworkTypeTextModel.getContentDescription()), composer, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1576200767);
                composer.endReplaceGroup();
                strLoad = "";
            }
            String str = strLoad;
            OplusStackedMobileIconLayoutStrategyKt.m6842StackedMobileTextwW3Lq_U(oplusNetworkTypeText.getPrefix(), j, modifier, fontFamily, fontWeight, oplusNetworkTypeText.getSuffix(), textUnit != null ? textUnit.packedValue : oplusStackedMobileIconDimensions.m6831getNetworkTypeTextPrefixFontSizeXSAIIZE(), textUnit2 != null ? textUnit2.packedValue : oplusStackedMobileIconDimensions.m6833getNetworkTypeTextSuffixFontSizeXSAIIZE(), oplusNetworkTypeText.getBaselineShift(), str != null ? str : "", composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
