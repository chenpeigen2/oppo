package com.android.systemui.screencapture.record.smallscreen.player.ui.compose;

import android.content.res.Resources;
import android.text.format.DateUtils;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextAlign;
import com.android.systemui.R;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class DefaultVideoPlayerControlsKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x010f  */
    /* renamed from: DefaultVideoPlayerControls-eaDK9VM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m6605DefaultVideoPlayerControlseaDK9VM(com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerControlsViewModel r39, androidx.compose.ui.Modifier r40, long r41, long r43, androidx.compose.runtime.Composer r45, int r46, int r47) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 956
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.smallscreen.player.ui.compose.DefaultVideoPlayerControlsKt.m6605DefaultVideoPlayerControlseaDK9VM(com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerControlsViewModel, androidx.compose.ui.Modifier, long, long, androidx.compose.runtime.Composer, int, int):void");
    }

    /* renamed from: ElapsedTimeText-cf5BqRc, reason: not valid java name */
    public static final void m6606ElapsedTimeTextcf5BqRc(int i, int i2, long j, Modifier modifier, Composer composer, int i3) throws Resources.NotFoundException {
        int i4;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1673796255);
        if ((i3 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerStartRestartGroup.changed(j) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerStartRestartGroup.changed(modifier) ? 2048 : 1024;
        }
        if (composerStartRestartGroup.shouldExecute((i4 & 1171) != 1170, i4 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1673796255, i4, -1, "com.android.systemui.screencapture.record.smallscreen.player.ui.compose.ElapsedTimeText (DefaultVideoPlayerControls.kt:177)");
            }
            String strStringResource = StringResources_androidKt.stringResource(R.string.screen_record_video_preview_elapsed_time_template, new Object[]{DateUtils.formatElapsedTime(i / 1000), DateUtils.formatElapsedTime(i2 / 1000)}, composerStartRestartGroup, 0);
            TextStyle labelMedium = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 0).getLabelMedium();
            composer2 = composerStartRestartGroup;
            TextKt.m1734TextNvy7gAk(strStringResource, modifier, j, null, 0L, null, null, null, 0L, null, TextAlign.m4450boximpl(TextAlign.Companion.m4452getCentere0LSkKk()), 0L, 0, false, 0, 0, null, labelMedium.m4232copyp1EtxEg((16645977 & 1) != 0 ? labelMedium.spanStyle.m4189getColor0d7_KjU() : 0L, (16645977 & 2) != 0 ? labelMedium.spanStyle.m4190getFontSizeXSAIIZE() : 0L, (16645977 & 4) != 0 ? labelMedium.spanStyle.getFontWeight() : null, labelMedium.spanStyle.m4191getFontStyle4Lr2A7w(), labelMedium.spanStyle.m4192getFontSynthesisZQGJjVo(), (16645977 & 32) != 0 ? labelMedium.spanStyle.getFontFamily() : null, labelMedium.spanStyle.getFontFeatureSettings(), (16645977 & 128) != 0 ? labelMedium.spanStyle.m4193getLetterSpacingXSAIIZE() : 0L, labelMedium.spanStyle.m4188getBaselineShift5SSeXJ0(), labelMedium.spanStyle.getTextGeometricTransform(), labelMedium.spanStyle.getLocaleList(), labelMedium.spanStyle.m4187getBackground0d7_KjU(), labelMedium.spanStyle.getTextDecoration(), labelMedium.spanStyle.getShadow(), labelMedium.spanStyle.getDrawStyle(), (16645977 & 32768) != 0 ? labelMedium.paragraphStyle.m4161getTextAligne0LSkKk() : 0, (16645977 & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0 ? labelMedium.paragraphStyle.m4163getTextDirections_7Xco() : 0, (16645977 & 131072) != 0 ? labelMedium.paragraphStyle.m4159getLineHeightXSAIIZE() : 0L, labelMedium.paragraphStyle.getTextIndent(), (16645977 & OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) != 0 ? labelMedium.platformStyle : null, (16645977 & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0 ? labelMedium.paragraphStyle.getLineHeightStyle() : null, (16645977 & 2097152) != 0 ? labelMedium.paragraphStyle.m4158getLineBreakrAG3T2k() : 0, (16645977 & 4194304) != 0 ? labelMedium.paragraphStyle.m4156getHyphensvmbZdU8() : 0, labelMedium.paragraphStyle.getTextMotion()), composer2, ((i4 >> 6) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | (i4 & 896), 0, 130040);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            DefaultVideoPlayerControlsKt$$ExternalSyntheticLambda10 defaultVideoPlayerControlsKt$$ExternalSyntheticLambda10 = new DefaultVideoPlayerControlsKt$$ExternalSyntheticLambda10();
            defaultVideoPlayerControlsKt$$ExternalSyntheticLambda10.f$0 = i;
            defaultVideoPlayerControlsKt$$ExternalSyntheticLambda10.f$1 = i2;
            defaultVideoPlayerControlsKt$$ExternalSyntheticLambda10.f$2 = j;
            defaultVideoPlayerControlsKt$$ExternalSyntheticLambda10.f$3 = modifier;
            defaultVideoPlayerControlsKt$$ExternalSyntheticLambda10.f$4 = i3;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(defaultVideoPlayerControlsKt$$ExternalSyntheticLambda10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00f9  */
    /* renamed from: PlayerButton-cd68TDI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m6607PlayerButtoncd68TDI(com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel r22, boolean r23, kotlin.jvm.functions.Function1 r24, int r25, int r26, long r27, androidx.compose.ui.Modifier r29, androidx.compose.runtime.Composer r30, int r31) {
        /*
            Method dump skipped, instructions count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.smallscreen.player.ui.compose.DefaultVideoPlayerControlsKt.m6607PlayerButtoncd68TDI(com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel, boolean, kotlin.jvm.functions.Function1, int, int, long, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }
}
