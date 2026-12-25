package com.android.systemui.locationbutton.ui.compose;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ButtonShapes;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import com.android.systemui.locationbutton.ui.viewmodel.ButtonViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LocationButtonKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ ButtonViewModel f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ LayoutDirection f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        PaddingValues paddingValuesM460PaddingValuesYgX7TsA$default;
        ButtonViewModel buttonViewModel = this.f$0;
        Modifier modifier = this.f$1;
        Function0 function0 = this.f$2;
        LayoutDirection layoutDirection = this.f$3;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-972859723, iIntValue, -1, "com.android.systemui.locationbutton.ui.compose.LocationButton.<anonymous>.<anonymous> (LocationButton.kt:85)");
            }
            float fM4514constructorimpl = Dp.m4514constructorimpl(Dp.m4514constructorimpl(buttonViewModel.m6079getWidthD9Ej5fM() - buttonViewModel.m6072getPaddingLeftD9Ej5fM()) - buttonViewModel.m6073getPaddingRightD9Ej5fM());
            float fM4514constructorimpl2 = Dp.m4514constructorimpl(Dp.m4514constructorimpl(buttonViewModel.m6069getHeightD9Ej5fM() - buttonViewModel.m6074getPaddingTopD9Ej5fM()) - buttonViewModel.m6071getPaddingBottomD9Ej5fM());
            float f = ((Dp) ComparisonsKt___ComparisonsJvmKt.minOf(Dp.m4512boximpl(fM4514constructorimpl), Dp.m4512boximpl(fM4514constructorimpl2))).value;
            boolean zChanged = composer.changed(buttonViewModel.getTextResId()) | composer.changed(f);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                if (buttonViewModel.getTextResId() != null) {
                    PaddingValues paddingValuesM1094contentPaddingFor8Feqmps = ButtonDefaults.INSTANCE.m1094contentPaddingFor8Feqmps(f, false, false);
                    paddingValuesM460PaddingValuesYgX7TsA$default = PaddingKt.m461PaddingValuesa9UjIt4(PaddingKt.calculateStartPadding(paddingValuesM1094contentPaddingFor8Feqmps, layoutDirection), Dp.m4514constructorimpl(0.0f), PaddingKt.calculateEndPadding(paddingValuesM1094contentPaddingFor8Feqmps, layoutDirection), Dp.m4514constructorimpl(0.0f));
                } else {
                    paddingValuesM460PaddingValuesYgX7TsA$default = PaddingKt.m460PaddingValuesYgX7TsA$default(0.0f, 0.0f, 3);
                }
                objRememberedValue = paddingValuesM460PaddingValuesYgX7TsA$default;
                composer.updateRememberedValue(objRememberedValue);
            }
            PaddingValues paddingValues = (PaddingValues) objRememberedValue;
            ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
            ButtonShapes buttonShapesM1117shapesFor8Feqmps = buttonDefaults.m1117shapesFor8Feqmps(f, composer, 0);
            Shape shapeM637RoundedCornerShape0680j_4 = buttonViewModel.m6068getCornerRadiuslTKBWiU() != null ? RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(buttonViewModel.m6068getCornerRadiuslTKBWiU().value) : buttonShapesM1117shapesFor8Feqmps.getShape();
            Shape shapeM637RoundedCornerShape0680j_42 = buttonViewModel.m6075getPressedCornerRadiuslTKBWiU() != null ? RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(buttonViewModel.m6075getPressedCornerRadiuslTKBWiU().value) : buttonShapesM1117shapesFor8Feqmps.getPressedShape();
            Modifier modifierM506sizeVpY3zN4 = SizeKt.m506sizeVpY3zN4(PaddingKt.m463absolutePaddingqDBjuR0(modifier, buttonViewModel.m6072getPaddingLeftD9Ej5fM(), buttonViewModel.m6074getPaddingTopD9Ej5fM(), buttonViewModel.m6073getPaddingRightD9Ej5fM(), buttonViewModel.m6071getPaddingBottomD9Ej5fM()), fM4514constructorimpl, fM4514constructorimpl2);
            ButtonShapes buttonShapes = new ButtonShapes(shapeM637RoundedCornerShape0680j_4, shapeM637RoundedCornerShape0680j_42);
            ButtonColors buttonColorsM1092buttonColorsro_MJ88 = buttonDefaults.m1092buttonColorsro_MJ88(buttonViewModel.m6067getBackgroundColor0d7_KjU(), buttonViewModel.m6078getTextColor0d7_KjU(), 0L, 0L, composer, 0, 12);
            BorderStroke borderStrokeM156BorderStrokecXLIe8U = BorderStrokeKt.m156BorderStrokecXLIe8U(buttonViewModel.m6077getStrokeWidthD9Ej5fM(), buttonViewModel.m6076getStrokeColor0d7_KjU());
            LocationButtonKt$$ExternalSyntheticLambda4 locationButtonKt$$ExternalSyntheticLambda4 = new LocationButtonKt$$ExternalSyntheticLambda4();
            locationButtonKt$$ExternalSyntheticLambda4.f$0 = f;
            locationButtonKt$$ExternalSyntheticLambda4.f$1 = buttonViewModel;
            VarHandle.storeStoreFence();
            ButtonKt.Button(function0, buttonShapes, modifierM506sizeVpY3zN4, false, buttonColorsM1092buttonColorsro_MJ88, (ButtonElevation) null, borderStrokeM156BorderStrokecXLIe8U, paddingValues, (MutableInteractionSource) null, (Function3) ComposableLambdaKt.rememberComposableLambda(881979045, true, locationButtonKt$$ExternalSyntheticLambda4, composer, 54), composer, 805306368, 296);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
