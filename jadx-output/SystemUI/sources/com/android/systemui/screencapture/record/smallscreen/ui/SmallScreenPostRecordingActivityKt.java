package com.android.systemui.screencapture.record.smallscreen.ui;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import com.android.compose.PlatformButtonsKt;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class SmallScreenPostRecordingActivityKt {
    public static final void PostRecordButton(Function0 function0, int i, int i2, DrawableLoaderViewModel drawableLoaderViewModel, Modifier modifier, boolean z, Composer composer, int i3, int i4) {
        boolean z2;
        int i5;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1313384475);
        int i6 = i3 | (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | (composerStartRestartGroup.changed(i) ? 32 : 16) | (composerStartRestartGroup.changed(i2) ? 256 : 128) | (composerStartRestartGroup.changed(drawableLoaderViewModel) ? 2048 : 1024) | (composerStartRestartGroup.changed(modifier) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192);
        int i7 = i4 & 32;
        if (i7 != 0) {
            i5 = i6 | 196608;
            z2 = z;
        } else {
            z2 = z;
            i5 = i6 | (composerStartRestartGroup.changed(z2) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS);
        }
        if (composerStartRestartGroup.shouldExecute((74899 & i5) != 74898, i5 & 1)) {
            if (i7 != 0) {
                z2 = true;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1313384475, i5, -1, "com.android.systemui.screencapture.record.smallscreen.ui.PostRecordButton (SmallScreenPostRecordingActivity.kt:340)");
            }
            ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            ButtonColors buttonColorsM1116outlinedButtonColorsro_MJ88 = buttonDefaults.m1116outlinedButtonColorsro_MJ88(0L, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1180getPrimary0d7_KjU(), 0L, 0L, composerStartRestartGroup, 0, 13);
            composer2 = composerStartRestartGroup;
            BorderStroke borderStrokeM156BorderStrokecXLIe8U = BorderStrokeKt.m156BorderStrokecXLIe8U(Dp.m4514constructorimpl(1.0f), materialTheme.getColorScheme(composer2, 0).m1179getOutlineVariant0d7_KjU());
            SmallScreenPostRecordingActivityKt$$ExternalSyntheticLambda0 smallScreenPostRecordingActivityKt$$ExternalSyntheticLambda0 = new SmallScreenPostRecordingActivityKt$$ExternalSyntheticLambda0();
            smallScreenPostRecordingActivityKt$$ExternalSyntheticLambda0.f$0 = drawableLoaderViewModel;
            smallScreenPostRecordingActivityKt$$ExternalSyntheticLambda0.f$1 = i;
            smallScreenPostRecordingActivityKt$$ExternalSyntheticLambda0.f$2 = i2;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1526352186, true, smallScreenPostRecordingActivityKt$$ExternalSyntheticLambda0, composer2, 54);
            int i8 = (i5 & 14) | 196608;
            int i9 = i5 >> 9;
            int i10 = i8 | (i9 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | (i9 & 896);
            boolean z3 = z2;
            PlatformButtonsKt.PlatformOutlinedButton(function0, modifier, z3, buttonColorsM1116outlinedButtonColorsro_MJ88, borderStrokeM156BorderStrokecXLIe8U, composableLambdaRememberComposableLambda, composer2, i10, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z2 = z3;
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SmallScreenPostRecordingActivityKt$$ExternalSyntheticLambda1 smallScreenPostRecordingActivityKt$$ExternalSyntheticLambda1 = new SmallScreenPostRecordingActivityKt$$ExternalSyntheticLambda1();
            smallScreenPostRecordingActivityKt$$ExternalSyntheticLambda1.f$0 = function0;
            smallScreenPostRecordingActivityKt$$ExternalSyntheticLambda1.f$1 = i;
            smallScreenPostRecordingActivityKt$$ExternalSyntheticLambda1.f$2 = i2;
            smallScreenPostRecordingActivityKt$$ExternalSyntheticLambda1.f$3 = drawableLoaderViewModel;
            smallScreenPostRecordingActivityKt$$ExternalSyntheticLambda1.f$4 = modifier;
            smallScreenPostRecordingActivityKt$$ExternalSyntheticLambda1.f$5 = z2;
            smallScreenPostRecordingActivityKt$$ExternalSyntheticLambda1.f$7 = i4;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(smallScreenPostRecordingActivityKt$$ExternalSyntheticLambda1);
        }
    }
}
