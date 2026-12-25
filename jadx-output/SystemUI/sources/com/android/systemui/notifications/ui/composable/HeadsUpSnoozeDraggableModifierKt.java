package com.android.systemui.notifications.ui.composable;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.material3.EnterAlwaysScrollBehavior$$ExternalSyntheticLambda0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.android.compose.gesture.NestedDraggableKt;
import com.heytap.accessory.constant.AFConstants;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class HeadsUpSnoozeDraggableModifierKt {
    public static final Modifier headsUpSnoozeDraggable(Modifier modifier, HeadsUpSnoozeDragController headsUpSnoozeDragController, boolean z) {
        return NestedDraggableKt.nestedDraggable$default(modifier, headsUpSnoozeDragController, Orientation.Vertical, null, z, 20);
    }

    public static final HeadsUpSnoozeDragController rememberHeadsUpSnoozeController(Function0 function0, Function0 function02, Function0 function03, Function1 function1, Composer composer, int i, int i2) {
        if ((i2 & 2) != 0) {
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new EnterAlwaysScrollBehavior$$ExternalSyntheticLambda0();
                composer.updateRememberedValue(objRememberedValue);
            }
            function02 = (Function0) objRememberedValue;
        }
        Function0 function04 = function02;
        if ((i2 & 8) != 0) {
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                objRememberedValue2 = new HeadsUpSnoozeDraggableModifierKt$$ExternalSyntheticLambda0();
                composer.updateRememberedValue(objRememberedValue2);
            }
            function1 = (Function1) objRememberedValue2;
        }
        Function1 function12 = function1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-601933128, i, -1, "com.android.systemui.notifications.ui.composable.rememberHeadsUpSnoozeController (HeadsUpSnoozeDraggableModifier.kt:178)");
        }
        Object objRememberedValue3 = composer.rememberedValue();
        Composer.Companion companion = Composer.Companion;
        if (objRememberedValue3 == companion.getEmpty()) {
            objRememberedValue3 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer);
            composer.updateRememberedValue(objRememberedValue3);
        }
        CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue3;
        Density density = (Density) composer.consume(CompositionLocalsKt.getLocalDensity());
        boolean z = ((((i & 14) ^ 6) > 4 && composer.changed(function0)) || (i & 6) == 4) | ((((i & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) ^ 48) > 32 && composer.changed(function04)) || (i & 48) == 32);
        Object objRememberedValue4 = composer.rememberedValue();
        if (z || objRememberedValue4 == companion.getEmpty()) {
            HeadsUpSnoozeDragController headsUpSnoozeDragController = new HeadsUpSnoozeDragController(function0, function04, function03, function12, coroutineScope, density.mo239toPx0680j_4(Dp.m4514constructorimpl(125.0f)));
            composer.updateRememberedValue(headsUpSnoozeDragController);
            objRememberedValue4 = headsUpSnoozeDragController;
        }
        HeadsUpSnoozeDragController headsUpSnoozeDragController2 = (HeadsUpSnoozeDragController) objRememberedValue4;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return headsUpSnoozeDragController2;
    }
}
