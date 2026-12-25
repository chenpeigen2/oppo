package com.android.systemui.screencapture.sharescreen.largescreen.ui.compose;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.R;
import com.android.systemui.screencapture.common.ui.viewmodel.AppContentsViewModel;
import com.android.systemui.screencapture.common.ui.viewmodel.DisplaysViewModel;
import com.android.systemui.screencapture.common.ui.viewmodel.RecentTasksViewModel;
import com.android.systemui.screencapture.common.ui.viewmodel.TargetsViewModel;
import com.android.systemui.screencapture.sharescreen.ui.viewmodel.ScreenCaptureShareScreenViewModel;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ShareContentSelectorKt {
    /* JADX WARN: Removed duplicated region for block: B:40:0x019c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void AudioSwitch(com.android.systemui.screencapture.common.ui.viewmodel.TargetsViewModel r36, androidx.compose.runtime.Composer r37, int r38) {
        /*
            Method dump skipped, instructions count: 512
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.sharescreen.largescreen.ui.compose.ShareContentSelectorKt.AudioSwitch(com.android.systemui.screencapture.common.ui.viewmodel.TargetsViewModel, androidx.compose.runtime.Composer, int):void");
    }

    public static final void DisclaimerText(TargetsViewModel targetsViewModel, String str, Composer composer, int i) {
        Composer composer2;
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1554483731);
        int i3 = i | (composerStartRestartGroup.changed(targetsViewModel) ? 4 : 2) | (composerStartRestartGroup.changed(str) ? 32 : 16);
        if (composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1554483731, i3, -1, "com.android.systemui.screencapture.sharescreen.largescreen.ui.compose.DisclaimerText (ShareContentSelector.kt:153)");
            }
            if (targetsViewModel instanceof AppContentsViewModel) {
                i2 = R.string.screen_share_disclaimer_tab_sharing;
            } else if (targetsViewModel instanceof RecentTasksViewModel) {
                i2 = R.string.screen_share_disclaimer_app_sharing;
            } else {
                if (!(targetsViewModel instanceof DisplaysViewModel)) {
                    Path$$ExternalSyntheticBUOutline0.m("Unknown TargetsViewModel type");
                    return;
                }
                i2 = R.string.screen_share_disclaimer_full_screen_sharing;
            }
            composer2 = composerStartRestartGroup;
            TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(i2, new Object[]{str}, composerStartRestartGroup, 0), SizeKt.fillMaxWidth$default(PaddingKt.m466paddingVpY3zN4$default(Modifier.Companion, Dp.m4514constructorimpl(4.0f), 0.0f, 2, null), 0.0f, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 0).getLabelMedium(), composer2, 48, 0, 131068);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShareContentSelectorKt$$ExternalSyntheticLambda5 shareContentSelectorKt$$ExternalSyntheticLambda5 = new ShareContentSelectorKt$$ExternalSyntheticLambda5();
            shareContentSelectorKt$$ExternalSyntheticLambda5.f$0 = targetsViewModel;
            shareContentSelectorKt$$ExternalSyntheticLambda5.f$1 = str;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shareContentSelectorKt$$ExternalSyntheticLambda5);
        }
    }

    public static final void ItemPreview(ImageBitmap imageBitmap, Modifier modifier, boolean z, String str, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(131648945);
        int i2 = i | (composerStartRestartGroup.changedInstance(imageBitmap) ? 4 : 2) | (composerStartRestartGroup.changed(z) ? 256 : 128) | (composerStartRestartGroup.changed(str) ? 2048 : 1024);
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(131648945, i2, -1, "com.android.systemui.screencapture.sharescreen.largescreen.ui.compose.ItemPreview (ShareContentSelector.kt:124)");
            }
            Modifier modifierClip = ClipKt.clip(modifier, RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(Dp.m4514constructorimpl(20.0f)));
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            Modifier modifierM138backgroundbw27NRU = BackgroundKt.m138backgroundbw27NRU(modifierClip, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1198getSurfaceVariant0d7_KjU(), RectangleShapeKt.getRectangleShape());
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getCenter(), false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM138backgroundbw27NRU);
            ComposeUiNode.Companion companion = ComposeUiNode.Companion;
            Function0 constructor = companion.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composerStartRestartGroup);
            ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            if (z) {
                composerStartRestartGroup.startReplaceGroup(-699067647);
                if (imageBitmap != null) {
                    composerStartRestartGroup.startReplaceGroup(-699034322);
                    ImageKt.m171Image5hnEew(imageBitmap, null, boxScopeInstance.matchParentSize(Modifier.Companion), null, ContentScale.Companion.getFit(), 0.0f, null, 0, composerStartRestartGroup, (i2 & 14) | 24624, 232);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-705189589);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-698765893);
                long jM1165getOnPrimaryContainer0d7_KjU = materialTheme.getColorScheme(composerStartRestartGroup, 0).m1165getOnPrimaryContainer0d7_KjU();
                TextStyle labelMedium = materialTheme.getTypography(composerStartRestartGroup, 0).getLabelMedium();
                TextKt.m1734TextNvy7gAk(str, PaddingKt.m466paddingVpY3zN4$default(Modifier.Companion, Dp.m4514constructorimpl(52.0f), 0.0f, 2, null), jM1165getOnPrimaryContainer0d7_KjU, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, labelMedium.m4232copyp1EtxEg((16645977 & 1) != 0 ? labelMedium.spanStyle.m4189getColor0d7_KjU() : 0L, (16645977 & 2) != 0 ? labelMedium.spanStyle.m4190getFontSizeXSAIIZE() : 0L, (16645977 & 4) != 0 ? labelMedium.spanStyle.getFontWeight() : null, labelMedium.spanStyle.m4191getFontStyle4Lr2A7w(), labelMedium.spanStyle.m4192getFontSynthesisZQGJjVo(), (16645977 & 32) != 0 ? labelMedium.spanStyle.getFontFamily() : null, labelMedium.spanStyle.getFontFeatureSettings(), (16645977 & 128) != 0 ? labelMedium.spanStyle.m4193getLetterSpacingXSAIIZE() : 0L, labelMedium.spanStyle.m4188getBaselineShift5SSeXJ0(), labelMedium.spanStyle.getTextGeometricTransform(), labelMedium.spanStyle.getLocaleList(), labelMedium.spanStyle.m4187getBackground0d7_KjU(), labelMedium.spanStyle.getTextDecoration(), labelMedium.spanStyle.getShadow(), labelMedium.spanStyle.getDrawStyle(), (16645977 & 32768) != 0 ? labelMedium.paragraphStyle.m4161getTextAligne0LSkKk() : TextAlign.Companion.m4452getCentere0LSkKk(), (16645977 & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0 ? labelMedium.paragraphStyle.m4163getTextDirections_7Xco() : 0, (16645977 & 131072) != 0 ? labelMedium.paragraphStyle.m4159getLineHeightXSAIIZE() : 0L, labelMedium.paragraphStyle.getTextIndent(), (16645977 & OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) != 0 ? labelMedium.platformStyle : null, (16645977 & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0 ? labelMedium.paragraphStyle.getLineHeightStyle() : null, (16645977 & 2097152) != 0 ? labelMedium.paragraphStyle.m4158getLineBreakrAG3T2k() : 0, (16645977 & 4194304) != 0 ? labelMedium.paragraphStyle.m4156getHyphensvmbZdU8() : 0, labelMedium.paragraphStyle.getTextMotion()), composerStartRestartGroup, ((i2 >> 9) & 14) | 48, 0, 131064);
                composerStartRestartGroup.endReplaceGroup();
            }
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShareContentSelectorKt$$ExternalSyntheticLambda4 shareContentSelectorKt$$ExternalSyntheticLambda4 = new ShareContentSelectorKt$$ExternalSyntheticLambda4();
            shareContentSelectorKt$$ExternalSyntheticLambda4.f$0 = imageBitmap;
            shareContentSelectorKt$$ExternalSyntheticLambda4.f$1 = modifier;
            shareContentSelectorKt$$ExternalSyntheticLambda4.f$2 = z;
            shareContentSelectorKt$$ExternalSyntheticLambda4.f$3 = str;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shareContentSelectorKt$$ExternalSyntheticLambda4);
        }
    }

    public static final void ShareContentSelector(ScreenCaptureShareScreenViewModel screenCaptureShareScreenViewModel, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1534195972);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(screenCaptureShareScreenViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1534195972, i2, -1, "com.android.systemui.screencapture.sharescreen.largescreen.ui.compose.ShareContentSelector (ShareContentSelector.kt:61)");
            }
            TargetsViewModel currentTargetsModel = screenCaptureShareScreenViewModel.getCurrentTargetsModel();
            boolean z = currentTargetsModel instanceof DisplaysViewModel;
            float fM4514constructorimpl = Dp.m4514constructorimpl(!z ? 250.0f : 214.0f);
            float fM4514constructorimpl2 = Dp.m4514constructorimpl(!z ? 524.0f : 488.0f);
            long jM1190getSurfaceBright0d7_KjU = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m1190getSurfaceBright0d7_KjU();
            RoundedCornerShape roundedCornerShapeM637RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(Dp.m4514constructorimpl(20.0f));
            ShareContentSelectorKt$$ExternalSyntheticLambda0 shareContentSelectorKt$$ExternalSyntheticLambda0 = new ShareContentSelectorKt$$ExternalSyntheticLambda0();
            shareContentSelectorKt$$ExternalSyntheticLambda0.f$0 = fM4514constructorimpl2;
            shareContentSelectorKt$$ExternalSyntheticLambda0.f$1 = currentTargetsModel;
            shareContentSelectorKt$$ExternalSyntheticLambda0.f$2 = screenCaptureShareScreenViewModel;
            shareContentSelectorKt$$ExternalSyntheticLambda0.f$3 = fM4514constructorimpl;
            VarHandle.storeStoreFence();
            SurfaceKt.m1638SurfaceT9BRK9s(null, roundedCornerShapeM637RoundedCornerShape0680j_4, jM1190getSurfaceBright0d7_KjU, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-888112703, true, shareContentSelectorKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, 12582912, AFConstants.ACTION_DEVICE_RECONNECT);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShareContentSelectorKt$$ExternalSyntheticLambda1 shareContentSelectorKt$$ExternalSyntheticLambda1 = new ShareContentSelectorKt$$ExternalSyntheticLambda1();
            shareContentSelectorKt$$ExternalSyntheticLambda1.f$0 = screenCaptureShareScreenViewModel;
            shareContentSelectorKt$$ExternalSyntheticLambda1.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shareContentSelectorKt$$ExternalSyntheticLambda1);
        }
    }
}
