package com.android.systemui.shade.ui.composable;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.foundation.BasicMarqueeKt;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.DeviceFontFamilyName;
import androidx.compose.ui.text.font.DeviceFontFamilyNameFontKt;
import androidx.compose.ui.text.font.FontFamilyKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitionLayoutState;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.systemui.common.ui.compose.windowinsets.ScreenDecorProviderKt;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.ui.composable.OverlayShade;
import com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel;
import com.android.systemui.statusbar.phone.StatusIconContainer;
import com.android.systemui.statusbar.phone.ui.TintedIconManager;
import com.android.systemui.statusbar.systemstatusicons.ui.compose.SystemStatusIconsLegacyKt;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import java.lang.invoke.VarHandle;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ShadeHeaderKt {
    /* JADX WARN: Removed duplicated region for block: B:100:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007f A[PHI: r15
  0x007f: PHI (r15v20 int) = (r15v0 int), (r15v6 int), (r15v7 int) binds: [B:46:0x007d, B:56:0x0097, B:55:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011a  */
    /* renamed from: BatteryInfo-FHprtrg, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m6676BatteryInfoFHprtrg(com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel r18, boolean r19, boolean r20, androidx.compose.ui.Modifier r21, long r22, com.android.systemui.shade.ui.composable.ChipHighlightModel r24, androidx.compose.runtime.Composer r25, int r26, int r27) {
        /*
            Method dump skipped, instructions count: 555
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.ui.composable.ShadeHeaderKt.m6676BatteryInfoFHprtrg(com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel, boolean, boolean, androidx.compose.ui.Modifier, long, com.android.systemui.shade.ui.composable.ChipHighlightModel, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void CarrierTextNoSubscriptionId(ShadeHeaderViewModel shadeHeaderViewModel, Composer composer, int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(468758763);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(shadeHeaderViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(468758763, i2, -1, "com.android.systemui.shade.ui.composable.CarrierTextNoSubscriptionId (ShadeHeader.kt:727)");
            }
            composer2 = composerStartRestartGroup;
            TextKt.m1734TextNvy7gAk(String.valueOf(shadeHeaderViewModel.getCarrierText()), BasicMarqueeKt.m144basicMarquee1Mj1MLw$default(Modifier.Companion, 0, 0, 63), ShadeHeader$Colors.INSTANCE.getTextColor(composerStartRestartGroup, 6), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, new TextStyle(0L, 0L, null, null, FontFamilyKt.FontFamily(DeviceFontFamilyNameFontKt.m4260Fontvxs03AY$default(DeviceFontFamilyName.m4258constructorimpl("variable-body-medium-emphasized"), null, 14)), TextUnitKt.pack(0.01f, 8589934592L), 0L, 0, 0, 0L, null, null, 16777055), composer2, 48, 24576, 114680);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShadeHeaderKt$$ExternalSyntheticLambda29 shadeHeaderKt$$ExternalSyntheticLambda29 = new ShadeHeaderKt$$ExternalSyntheticLambda29();
            shadeHeaderKt$$ExternalSyntheticLambda29.f$0 = shadeHeaderViewModel;
            shadeHeaderKt$$ExternalSyntheticLambda29.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shadeHeaderKt$$ExternalSyntheticLambda29);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c0  */
    /* renamed from: CarrierTextWithSubscriptionId-9z6LAg8, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m6677CarrierTextWithSubscriptionId9z6LAg8(com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel r17, int r18, long r19, long r21, androidx.compose.runtime.Composer r23, int r24) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.ui.composable.ShadeHeaderKt.m6677CarrierTextWithSubscriptionId9z6LAg8(com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel, int, long, long, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* renamed from: Clock-M8YrEPQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m6678ClockM8YrEPQ(com.android.compose.animation.scene.ContentScope r16, androidx.compose.ui.Modifier r17, kotlin.jvm.functions.Function0 r18, float r19, androidx.compose.ui.graphics.Color r20, androidx.compose.runtime.Composer r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.ui.composable.ShadeHeaderKt.m6678ClockM8YrEPQ(com.android.compose.animation.scene.ContentScope, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, float, androidx.compose.ui.graphics.Color, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CollapsedShadeHeader(com.android.compose.animation.scene.ContentScope r16, com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel r17, boolean r18, androidx.compose.ui.Modifier r19, androidx.compose.runtime.Composer r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.ui.composable.ShadeHeaderKt.CollapsedShadeHeader(com.android.compose.animation.scene.ContentScope, com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel, boolean, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CutoutAwareShadeHeader(int r10, androidx.compose.ui.Modifier r11, kotlin.jvm.functions.Function2 r12, kotlin.jvm.functions.Function2 r13, androidx.compose.runtime.Composer r14, int r15) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.ui.composable.ShadeHeaderKt.CutoutAwareShadeHeader(int, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ExpandedShadeHeader(com.android.compose.animation.scene.ContentScope r28, com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel r29, androidx.compose.ui.Modifier r30, androidx.compose.runtime.Composer r31, int r32, int r33) {
        /*
            Method dump skipped, instructions count: 1147
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.ui.composable.ShadeHeaderKt.ExpandedShadeHeader(com.android.compose.animation.scene.ContentScope, com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void OverlayShadeHeader(ContentScope contentScope, ShadeHeaderViewModel shadeHeaderViewModel, ChipHighlightModel chipHighlightModel, ChipHighlightModel chipHighlightModel2, boolean z, Modifier modifier, Composer composer, int i, int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(1483094637);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(contentScope) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(shadeHeaderViewModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? composerStartRestartGroup.changed(chipHighlightModel) : composerStartRestartGroup.changedInstance(chipHighlightModel) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= (i & 4096) == 0 ? composerStartRestartGroup.changed(chipHighlightModel2) : composerStartRestartGroup.changedInstance(chipHighlightModel2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        int i4 = i2 & 16;
        int i5 = 196608;
        if (i4 != 0) {
            i3 |= i5;
        } else if ((196608 & i) == 0) {
            i5 = composerStartRestartGroup.changed(modifier) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
            i3 |= i5;
        }
        if (composerStartRestartGroup.shouldExecute((74899 & i3) != 74898, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.Companion;
            }
            Modifier modifier2 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1483094637, i3, -1, "com.android.systemui.shade.ui.composable.OverlayShadeHeader (ShadeHeader.kt:378)");
            }
            float f = ((Dp) ComparisonsKt___ComparisonsJvmKt.maxOf(Dp.m4512boximpl(Dp.m4514constructorimpl(((Dp) composerStartRestartGroup.consume(ScreenDecorProviderKt.getLocalScreenCornerRadius())).value / 2.0f)), Dp.m4512boximpl(Shade$Dimensions.INSTANCE.m6670getHorizontalPaddingD9Ej5fM()), Dp.m4512boximpl(OverlayShade.Dimensions.INSTANCE.getPanelPaddingHorizontal(composerStartRestartGroup, 6)))).value;
            int statusBarHeightPx = shadeHeaderViewModel.getStatusBarHeightPx();
            ShadeHeaderKt$$ExternalSyntheticLambda5 shadeHeaderKt$$ExternalSyntheticLambda5 = new ShadeHeaderKt$$ExternalSyntheticLambda5();
            shadeHeaderKt$$ExternalSyntheticLambda5.f$0 = chipHighlightModel;
            shadeHeaderKt$$ExternalSyntheticLambda5.f$1 = shadeHeaderViewModel;
            shadeHeaderKt$$ExternalSyntheticLambda5.f$2 = f;
            shadeHeaderKt$$ExternalSyntheticLambda5.f$3 = z;
            shadeHeaderKt$$ExternalSyntheticLambda5.f$4 = contentScope;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(200347268, true, shadeHeaderKt$$ExternalSyntheticLambda5, composerStartRestartGroup, 54);
            ShadeHeaderKt$$ExternalSyntheticLambda6 shadeHeaderKt$$ExternalSyntheticLambda6 = new ShadeHeaderKt$$ExternalSyntheticLambda6();
            shadeHeaderKt$$ExternalSyntheticLambda6.f$0 = chipHighlightModel2;
            shadeHeaderKt$$ExternalSyntheticLambda6.f$1 = shadeHeaderViewModel;
            shadeHeaderKt$$ExternalSyntheticLambda6.f$2 = f;
            shadeHeaderKt$$ExternalSyntheticLambda6.f$3 = contentScope;
            VarHandle.storeStoreFence();
            CutoutAwareShadeHeader(statusBarHeightPx, modifier2, composableLambdaRememberComposableLambda, ComposableLambdaKt.rememberComposableLambda(-1882204091, true, shadeHeaderKt$$ExternalSyntheticLambda6, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 12) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 3456);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = modifier2;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShadeHeaderKt$$ExternalSyntheticLambda7 shadeHeaderKt$$ExternalSyntheticLambda7 = new ShadeHeaderKt$$ExternalSyntheticLambda7();
            shadeHeaderKt$$ExternalSyntheticLambda7.f$0 = contentScope;
            shadeHeaderKt$$ExternalSyntheticLambda7.f$1 = shadeHeaderViewModel;
            shadeHeaderKt$$ExternalSyntheticLambda7.f$2 = chipHighlightModel;
            shadeHeaderKt$$ExternalSyntheticLambda7.f$3 = chipHighlightModel2;
            shadeHeaderKt$$ExternalSyntheticLambda7.f$4 = z;
            shadeHeaderKt$$ExternalSyntheticLambda7.f$5 = modifier;
            shadeHeaderKt$$ExternalSyntheticLambda7.f$6 = i;
            shadeHeaderKt$$ExternalSyntheticLambda7.f$7 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shadeHeaderKt$$ExternalSyntheticLambda7);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void PrivacyChip(com.android.compose.animation.scene.ContentScope r17, java.util.List r18, kotlin.jvm.functions.Function1 r19, androidx.compose.ui.Modifier r20, boolean r21, androidx.compose.runtime.Composer r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.ui.composable.ShadeHeaderKt.PrivacyChip(com.android.compose.animation.scene.ContentScope, java.util.List, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void QuickSettingsOverlayHeader(com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel r16, androidx.compose.ui.Modifier r17, androidx.compose.runtime.Composer r18, int r19, int r20) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.ui.composable.ShadeHeaderKt.QuickSettingsOverlayHeader(com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void QuickSettingsOverlayPrivacyChip(com.android.compose.animation.scene.ContentScope r17, com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel r18, androidx.compose.ui.Modifier r19, androidx.compose.runtime.Composer r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.ui.composable.ShadeHeaderKt.QuickSettingsOverlayPrivacyChip(com.android.compose.animation.scene.ContentScope, com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ShadeCarrierGroup(com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel r17, androidx.compose.ui.Modifier r18, androidx.compose.runtime.Composer r19, int r20, int r21) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.ui.composable.ShadeHeaderKt.ShadeCarrierGroup(com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void StatusIcons(ContentScope contentScope, ShadeHeaderViewModel shadeHeaderViewModel, boolean z, int i, int i2, Modifier modifier, Composer composer, int i3) {
        Composer composerStartRestartGroup = composer.startRestartGroup(2167675);
        int i4 = (composerStartRestartGroup.changed(contentScope) ? 4 : 2) | i3 | (composerStartRestartGroup.changedInstance(shadeHeaderViewModel) ? 32 : 16);
        if ((i3 & 384) == 0) {
            i4 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        int i5 = i4 | (composerStartRestartGroup.changed(i) ? 2048 : 1024) | (composerStartRestartGroup.changed(i2) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192) | (composerStartRestartGroup.changed(modifier) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS);
        if (composerStartRestartGroup.shouldExecute((74899 & i5) != 74898, i5 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2167675, i5, -1, "com.android.systemui.shade.ui.composable.StatusIcons (ShadeHeader.kt:802)");
            }
            LocalStatusIconContextKt$rememberStatusIconContext$1$1 localStatusIconContextKt$rememberStatusIconContext$1$1 = (LocalStatusIconContextKt$rememberStatusIconContext$1$1) ((StatusIconContext) composerStartRestartGroup.consume(LocalStatusIconContextKt.getLocalStatusIconContext()));
            StatusIconContainer statusIconContainerIconContainer = localStatusIconContextKt$rememberStatusIconContext$1$1.iconContainer(contentScope.getContentKey());
            TintedIconManager tintedIconManagerIconManager = localStatusIconContextKt$rememberStatusIconContext$1$1.iconManager(contentScope.getContentKey());
            boolean zChanged = composerStartRestartGroup.changed(localStatusIconContextKt$rememberStatusIconContext$1$1) | composerStartRestartGroup.changed(tintedIconManagerIconManager);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = localStatusIconContextKt$rememberStatusIconContext$1$1.movableContent(tintedIconManagerIconManager);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.startReplaceGroup(153665485);
            int i6 = i5 << 6;
            SystemStatusIconsLegacyKt.SystemStatusIconsLegacy(shadeHeaderViewModel.getStatusBarIconController(), statusIconContainerIconContainer, tintedIconManagerIconManager, z, contentScope.getLayoutState().isTransitioningBetween(Scenes.Shade, Scenes.QuickSettings), i, i2, shadeHeaderViewModel.isSingleCarrier(), shadeHeaderViewModel.isMicCameraIndicationEnabled(), shadeHeaderViewModel.isPrivacyChipVisible(), shadeHeaderViewModel.isLocationIndicationEnabled(), modifier, (Function6) objRememberedValue, composerStartRestartGroup, ((i5 << 3) & 7168) | (i6 & 458752) | (i6 & 3670016), (i5 >> 12) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT, 0);
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShadeHeaderKt$$ExternalSyntheticLambda23 shadeHeaderKt$$ExternalSyntheticLambda23 = new ShadeHeaderKt$$ExternalSyntheticLambda23();
            shadeHeaderKt$$ExternalSyntheticLambda23.f$0 = contentScope;
            shadeHeaderKt$$ExternalSyntheticLambda23.f$1 = shadeHeaderViewModel;
            shadeHeaderKt$$ExternalSyntheticLambda23.f$2 = z;
            shadeHeaderKt$$ExternalSyntheticLambda23.f$3 = i;
            shadeHeaderKt$$ExternalSyntheticLambda23.f$4 = i2;
            shadeHeaderKt$$ExternalSyntheticLambda23.f$5 = modifier;
            shadeHeaderKt$$ExternalSyntheticLambda23.f$6 = i3;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shadeHeaderKt$$ExternalSyntheticLambda23);
        }
    }

    public static final Modifier bouncy(Modifier.Companion companion, boolean z, Function1 function1, Composer composer) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-215595736, 6, -1, "com.android.systemui.shade.ui.composable.bouncy (ShadeHeader.kt:913)");
        }
        Density density = (Density) composer.consume(CompositionLocalsKt.getLocalDensity());
        Object objRememberedValue = composer.rememberedValue();
        Composer.Companion companion2 = Composer.Companion;
        if (objRememberedValue == companion2.getEmpty()) {
            objRememberedValue = AnimatableKt.Animatable(0.0f, 0.01f);
            composer.updateRememberedValue(objRememberedValue);
        }
        Animatable animatable = (Animatable) objRememberedValue;
        Boolean boolValueOf = Boolean.valueOf(z);
        boolean zChanged = composer.changed(z) | composer.changedInstance(animatable) | composer.changed(density);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged || objRememberedValue2 == companion2.getEmpty()) {
            objRememberedValue2 = new ShadeHeaderKt$bouncy$1$1(z, animatable, density, null);
            composer.updateRememberedValue(objRememberedValue2);
        }
        EffectsKt.LaunchedEffect(boolValueOf, (Function2) objRememberedValue2, composer, 0);
        Modifier modifierThen = companion;
        if (z) {
            Modifier.Companion companion3 = Modifier.Companion;
            ShadeHeaderKt$bouncy$2$1 shadeHeaderKt$bouncy$2$1 = new ShadeHeaderKt$bouncy$2$1(0);
            shadeHeaderKt$bouncy$2$1.$onBoundsChange = function1;
            VarHandle.storeStoreFence();
            Modifier modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(companion3, shadeHeaderKt$bouncy$2$1);
            ShadeHeaderKt$bouncy$2$1 shadeHeaderKt$bouncy$2$12 = new ShadeHeaderKt$bouncy$2$1(1);
            shadeHeaderKt$bouncy$2$12.$onBoundsChange = animatable;
            VarHandle.storeStoreFence();
            modifierThen = companion.then(OffsetKt.offset(modifierOnGloballyPositioned, shadeHeaderKt$bouncy$2$12));
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return modifierThen;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean shouldUseExpandedFormat(SceneTransitionLayoutState sceneTransitionLayoutState) {
        SceneKey sceneKey = Scenes.QuickSettings;
        if (!sceneTransitionLayoutState.isIdle(sceneKey)) {
            if (!(sceneTransitionLayoutState instanceof TransitionState.Transition)) {
                return false;
            }
            TransitionState transitionState = (TransitionState) sceneTransitionLayoutState;
            if ((!TransitionState.isTransitioning$default(transitionState, null, sceneKey, 1) || ((TransitionState.Transition) sceneTransitionLayoutState).getProgress() < 0.5d) && (!TransitionState.isTransitioning$default(transitionState, sceneKey, null, 2) || ((TransitionState.Transition) sceneTransitionLayoutState).getProgress() > 0.5d)) {
                return false;
            }
        }
        return true;
    }
}
