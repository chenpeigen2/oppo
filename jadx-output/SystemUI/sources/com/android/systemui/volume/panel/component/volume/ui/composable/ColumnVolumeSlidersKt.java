package com.android.systemui.volume.panel.component.volume.ui.composable;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.SceneTransitionLayoutImpl$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.constant.FastPairConstants;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class ColumnVolumeSlidersKt {
    /* JADX WARN: Removed duplicated region for block: B:103:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ColumnVolumeSliders(java.util.List<? extends com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderViewModel> r24, boolean r25, kotlin.jvm.functions.Function1 r26, com.android.compose.PlatformSliderColors r27, boolean r28, androidx.compose.ui.Modifier r29, androidx.compose.runtime.Composer r30, int r31, int r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 826
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.volume.ui.composable.ColumnVolumeSlidersKt.ColumnVolumeSliders(java.util.List, boolean, kotlin.jvm.functions.Function1, com.android.compose.PlatformSliderColors, boolean, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:118)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
     */
    public static final void ExpandButton(RowScope rowScope, boolean z, boolean z2, Function1 function1, Modifier modifier, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1679502043);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(rowScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1679502043, i2, -1, "com.android.systemui.volume.panel.component.volume.ui.composable.ExpandButton (ColumnVolumeSliders.kt:234)");
            }
            String strM = z ? SceneTransitionLayoutImpl$$ExternalSyntheticOutline0.m(composerStartRestartGroup, -1971088433, R.string.volume_panel_expanded_sliders, composerStartRestartGroup, 0) : SceneTransitionLayoutImpl$$ExternalSyntheticOutline0.m(composerStartRestartGroup, -1971005074, R.string.volume_panel_collapsed_sliders, composerStartRestartGroup, 0);
            EnterTransition enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(350, 350, null, 4), 2).plus(EnterExitTransitionKt.m54scaleInL8ZKhE$default(AnimationSpecKt.tween$default(350, 350, null, 4), 0.8f, 0L, 4));
            ExitTransition exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(350, 500, null, 4), 2).plus(EnterExitTransitionKt.m56scaleOutL8ZKhE$default(AnimationSpecKt.tween$default(350, 500, null, 4), 0.8f, 0L, 4));
            ColumnVolumeSlidersKt$$ExternalSyntheticLambda11 columnVolumeSlidersKt$$ExternalSyntheticLambda11 = new ColumnVolumeSlidersKt$$ExternalSyntheticLambda11();
            columnVolumeSlidersKt$$ExternalSyntheticLambda11.f$0 = strM;
            columnVolumeSlidersKt$$ExternalSyntheticLambda11.f$1 = z;
            columnVolumeSlidersKt$$ExternalSyntheticLambda11.f$2 = function1;
            VarHandle.storeStoreFence();
            AnimatedVisibilityKt.AnimatedVisibility(rowScope, z2, modifier, enterTransitionPlus, exitTransitionPlus, (String) null, ComposableLambdaKt.rememberComposableLambda(493464397, true, columnVolumeSlidersKt$$ExternalSyntheticLambda11, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & 14) | 1572864 | ((i2 >> 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | ((i2 >> 6) & 896), 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ColumnVolumeSlidersKt$$ExternalSyntheticLambda12 columnVolumeSlidersKt$$ExternalSyntheticLambda12 = new ColumnVolumeSlidersKt$$ExternalSyntheticLambda12();
            columnVolumeSlidersKt$$ExternalSyntheticLambda12.f$0 = rowScope;
            columnVolumeSlidersKt$$ExternalSyntheticLambda12.f$1 = z;
            columnVolumeSlidersKt$$ExternalSyntheticLambda12.f$2 = z2;
            columnVolumeSlidersKt$$ExternalSyntheticLambda12.f$3 = function1;
            columnVolumeSlidersKt$$ExternalSyntheticLambda12.f$4 = modifier;
            columnVolumeSlidersKt$$ExternalSyntheticLambda12.f$5 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(columnVolumeSlidersKt$$ExternalSyntheticLambda12);
        }
    }
}
