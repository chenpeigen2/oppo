package com.android.systemui.communal.ui.compose.section;

import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalPopupSection$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ AnimatedVisibilityScope f$0;
    public /* synthetic */ FocusRequester f$1;
    public /* synthetic */ MutableInteractionSource f$2;
    public /* synthetic */ Function0 f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AnimatedVisibilityScope animatedVisibilityScope = this.f$0;
        FocusRequester focusRequester = this.f$1;
        MutableInteractionSource mutableInteractionSource = this.f$2;
        Function0 function0 = this.f$3;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1145349246, iIntValue, -1, "com.android.systemui.communal.ui.compose.section.CommunalPopupSection.ButtonToEditWidgets.<anonymous> (CommunalPopupSection.kt:113)");
            }
            ColorScheme colorScheme = MaterialTheme.INSTANCE.getColorScheme(composer, 0);
            Modifier modifierFocusable$default = FocusableKt.focusable$default(FocusRequesterModifierKt.focusRequester(SizeKt.m491height3ABfNKs(Modifier.Companion, Dp.m4514constructorimpl(56.0f)), focusRequester), false, mutableInteractionSource, 1);
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new CommunalPopupSection$$ExternalSyntheticLambda7();
                composer.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierM138backgroundbw27NRU = BackgroundKt.m138backgroundbw27NRU(animatedVisibilityScope.animateEnterExit(GraphicsLayerModifierKt.graphicsLayer(modifierFocusable$default, (Function1) objRememberedValue), EnterExitTransitionKt.fadeIn(AnimationSpecKt.tween$default(83, 0, EasingKt.getLinearEasing(), 2), 0.0f), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween(83, 167, EasingKt.getLinearEasing()), 2), "animateEnterExit"), colorScheme.m1185getSecondary0d7_KjU(), RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(Dp.m4514constructorimpl(50.0f)));
            CommunalPopupSection$$ExternalSyntheticLambda8 communalPopupSection$$ExternalSyntheticLambda8 = new CommunalPopupSection$$ExternalSyntheticLambda8();
            communalPopupSection$$ExternalSyntheticLambda8.f$0 = animatedVisibilityScope;
            communalPopupSection$$ExternalSyntheticLambda8.f$1 = colorScheme;
            VarHandle.storeStoreFence();
            ButtonKt.Button(function0, modifierM138backgroundbw27NRU, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, (Function3) ComposableLambdaKt.rememberComposableLambda(1804176786, true, communalPopupSection$$ExternalSyntheticLambda8, composer, 54), composer, 805306368, 508);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
