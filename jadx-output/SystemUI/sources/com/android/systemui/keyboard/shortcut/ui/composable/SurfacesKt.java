package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.android.systemui.keyboard.shortcut.ui.model.IconSource;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import kotlin.ULong;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class SurfacesKt {
    /* renamed from: ClickableShortcutSurface-9FW6N_Y, reason: not valid java name */
    public static final void m5924ClickableShortcutSurface9FW6N_Y(Function0 function0, Modifier modifier, boolean z, Shape shape, long j, long j2, float f, float f2, BorderStroke borderStroke, MutableInteractionSource mutableInteractionSource, InteractionsConfig interactionsConfig, Function2 function2, Composer composer, int i, int i2, int i3) {
        long j3;
        Modifier modifier2 = (i3 & 2) != 0 ? Modifier.Companion : modifier;
        boolean z2 = (i3 & 4) != 0 ? true : z;
        Shape rectangleShape = (i3 & 8) != 0 ? RectangleShapeKt.getRectangleShape() : shape;
        long jM1189getSurface0d7_KjU = (i3 & 16) != 0 ? MaterialTheme.INSTANCE.getColorScheme(composer, 0).m1189getSurface0d7_KjU() : j;
        long jM1205contentColorForek8zF_U = (i3 & 32) != 0 ? ColorSchemeKt.m1205contentColorForek8zF_U(jM1189getSurface0d7_KjU, composer, (i >> 12) & 14) : j2;
        float fM4514constructorimpl = (i3 & 64) != 0 ? Dp.m4514constructorimpl(0.0f) : f;
        float fM4514constructorimpl2 = (i3 & 128) != 0 ? Dp.m4514constructorimpl(0.0f) : f2;
        BorderStroke borderStroke2 = (i3 & 256) != 0 ? null : borderStroke;
        MutableInteractionSource mutableInteractionSource2 = (i3 & 512) == 0 ? mutableInteractionSource : null;
        InteractionsConfig interactionsConfig2 = (i3 & 1024) != 0 ? new InteractionsConfig(0L, 0L, 0L, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 2047) : interactionsConfig;
        if (ComposerKt.isTraceInProgress()) {
            j3 = jM1205contentColorForek8zF_U;
            ComposerKt.traceEventStart(732300793, i, i2, "com.android.systemui.keyboard.shortcut.ui.composable.ClickableShortcutSurface (Surfaces.kt:162)");
        } else {
            j3 = jM1205contentColorForek8zF_U;
        }
        if (mutableInteractionSource2 == null) {
            composer.startReplaceGroup(1834662978);
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                composer.updateRememberedValue(objRememberedValue);
            }
            mutableInteractionSource2 = (MutableInteractionSource) objRememberedValue;
        } else {
            composer.startReplaceGroup(-633554635);
        }
        composer.endReplaceGroup();
        float fM4514constructorimpl3 = Dp.m4514constructorimpl(((Dp) composer.consume(SurfaceKt.getLocalAbsoluteTonalElevation())).value + fM4514constructorimpl);
        ProvidedValue[] providedValueArr = {ContentColorKt.getLocalContentColor().provides(Color.m2994boximpl(j3)), SurfaceKt.getLocalAbsoluteTonalElevation().provides(Dp.m4512boximpl(fM4514constructorimpl3))};
        SurfacesKt$$ExternalSyntheticLambda4 surfacesKt$$ExternalSyntheticLambda4 = new SurfacesKt$$ExternalSyntheticLambda4();
        surfacesKt$$ExternalSyntheticLambda4.f$0 = modifier2;
        surfacesKt$$ExternalSyntheticLambda4.f$1 = rectangleShape;
        surfacesKt$$ExternalSyntheticLambda4.f$2 = jM1189getSurface0d7_KjU;
        surfacesKt$$ExternalSyntheticLambda4.f$3 = fM4514constructorimpl3;
        surfacesKt$$ExternalSyntheticLambda4.f$4 = borderStroke2;
        surfacesKt$$ExternalSyntheticLambda4.f$5 = mutableInteractionSource2;
        surfacesKt$$ExternalSyntheticLambda4.f$6 = interactionsConfig2;
        surfacesKt$$ExternalSyntheticLambda4.f$7 = z2;
        surfacesKt$$ExternalSyntheticLambda4.f$8 = function0;
        surfacesKt$$ExternalSyntheticLambda4.f$9 = fM4514constructorimpl2;
        surfacesKt$$ExternalSyntheticLambda4.f$10 = function2;
        VarHandle.storeStoreFence();
        CompositionLocalKt.CompositionLocalProvider(providedValueArr, ComposableLambdaKt.rememberComposableLambda(-117290311, true, surfacesKt$$ExternalSyntheticLambda4, composer, 54), composer, 56);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    public static final void ProvideShortcutHelperIndication(InteractionsConfig interactionsConfig, Function2 function2, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(490602238);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(interactionsConfig) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(490602238, i2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.ProvideShortcutHelperIndication (Surfaces.kt:446)");
            }
            CompositionLocalKt.CompositionLocalProvider(IndicationKt.getLocalIndication().provides(rememberShortcutHelperIndication(interactionsConfig, composerStartRestartGroup, i2 & 14)), function2, composerStartRestartGroup, (i2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SurfacesKt$$ExternalSyntheticLambda5 surfacesKt$$ExternalSyntheticLambda5 = new SurfacesKt$$ExternalSyntheticLambda5();
            surfacesKt$$ExternalSyntheticLambda5.f$0 = interactionsConfig;
            surfacesKt$$ExternalSyntheticLambda5.f$1 = function2;
            surfacesKt$$ExternalSyntheticLambda5.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(surfacesKt$$ExternalSyntheticLambda5);
        }
    }

    /* renamed from: SelectableShortcutSurface-OEDXJ1M, reason: not valid java name */
    public static final void m5925SelectableShortcutSurfaceOEDXJ1M(boolean z, Function0 function0, Modifier modifier, boolean z2, Shape shape, long j, long j2, float f, float f2, BorderStroke borderStroke, MutableInteractionSource mutableInteractionSource, InteractionsConfig interactionsConfig, Function2 function2, Composer composer, int i, int i2, int i3) {
        long j3;
        Modifier modifier2 = (i3 & 4) != 0 ? Modifier.Companion : modifier;
        boolean z3 = (i3 & 8) != 0 ? true : z2;
        Shape rectangleShape = (i3 & 16) != 0 ? RectangleShapeKt.getRectangleShape() : shape;
        long jM1189getSurface0d7_KjU = (i3 & 32) != 0 ? MaterialTheme.INSTANCE.getColorScheme(composer, 0).m1189getSurface0d7_KjU() : j;
        long jM1205contentColorForek8zF_U = (i3 & 64) != 0 ? ColorSchemeKt.m1205contentColorForek8zF_U(jM1189getSurface0d7_KjU, composer, (i >> 15) & 14) : j2;
        float fM4514constructorimpl = (i3 & 128) != 0 ? Dp.m4514constructorimpl(0.0f) : f;
        float fM4514constructorimpl2 = (i3 & 256) != 0 ? Dp.m4514constructorimpl(0.0f) : f2;
        BorderStroke borderStroke2 = (i3 & 512) != 0 ? null : borderStroke;
        MutableInteractionSource mutableInteractionSource2 = (i3 & 1024) == 0 ? mutableInteractionSource : null;
        InteractionsConfig interactionsConfig2 = (i3 & 2048) != 0 ? new InteractionsConfig(0L, 0L, 0L, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 2047) : interactionsConfig;
        if (ComposerKt.isTraceInProgress()) {
            j3 = jM1205contentColorForek8zF_U;
            ComposerKt.traceEventStart(-612515667, i, i2, "com.android.systemui.keyboard.shortcut.ui.composable.SelectableShortcutSurface (Surfaces.kt:106)");
        } else {
            j3 = jM1205contentColorForek8zF_U;
        }
        if (mutableInteractionSource2 == null) {
            composer.startReplaceGroup(1862464014);
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                composer.updateRememberedValue(objRememberedValue);
            }
            mutableInteractionSource2 = (MutableInteractionSource) objRememberedValue;
        } else {
            composer.startReplaceGroup(-217015831);
        }
        composer.endReplaceGroup();
        float fM4514constructorimpl3 = Dp.m4514constructorimpl(((Dp) composer.consume(SurfaceKt.getLocalAbsoluteTonalElevation())).value + fM4514constructorimpl);
        ProvidedValue[] providedValueArr = {ContentColorKt.getLocalContentColor().provides(Color.m2994boximpl(j3)), SurfaceKt.getLocalAbsoluteTonalElevation().provides(Dp.m4512boximpl(fM4514constructorimpl3))};
        SurfacesKt$$ExternalSyntheticLambda0 surfacesKt$$ExternalSyntheticLambda0 = new SurfacesKt$$ExternalSyntheticLambda0();
        surfacesKt$$ExternalSyntheticLambda0.f$0 = mutableInteractionSource2;
        surfacesKt$$ExternalSyntheticLambda0.f$1 = modifier2;
        surfacesKt$$ExternalSyntheticLambda0.f$2 = rectangleShape;
        surfacesKt$$ExternalSyntheticLambda0.f$3 = jM1189getSurface0d7_KjU;
        surfacesKt$$ExternalSyntheticLambda0.f$4 = fM4514constructorimpl3;
        surfacesKt$$ExternalSyntheticLambda0.f$5 = borderStroke2;
        surfacesKt$$ExternalSyntheticLambda0.f$6 = z;
        surfacesKt$$ExternalSyntheticLambda0.f$7 = interactionsConfig2;
        surfacesKt$$ExternalSyntheticLambda0.f$8 = z3;
        surfacesKt$$ExternalSyntheticLambda0.f$9 = function0;
        surfacesKt$$ExternalSyntheticLambda0.f$10 = fM4514constructorimpl2;
        surfacesKt$$ExternalSyntheticLambda0.f$11 = function2;
        VarHandle.storeStoreFence();
        CompositionLocalKt.CompositionLocalProvider(providedValueArr, ComposableLambdaKt.rememberComposableLambda(247649261, true, surfacesKt$$ExternalSyntheticLambda0, composer, 54), composer, 56);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:191:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010a  */
    /* renamed from: ShortcutHelperButton-01TuoB8, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m5926ShortcutHelperButton01TuoB8(kotlin.jvm.functions.Function0 r35, long r36, long r38, androidx.compose.ui.Modifier r40, androidx.compose.ui.graphics.Shape r41, com.android.systemui.keyboard.shortcut.ui.model.IconSource r42, java.lang.String r43, float r44, float r45, boolean r46, androidx.compose.foundation.BorderStroke r47, java.lang.String r48, androidx.compose.runtime.Composer r49, int r50, int r51, int r52) {
        /*
            Method dump skipped, instructions count: 856
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.composable.SurfacesKt.m5926ShortcutHelperButton01TuoB8(kotlin.jvm.functions.Function0, long, long, androidx.compose.ui.Modifier, androidx.compose.ui.graphics.Shape, com.android.systemui.keyboard.shortcut.ui.model.IconSource, java.lang.String, float, float, boolean, androidx.compose.foundation.BorderStroke, java.lang.String, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* renamed from: ShortcutHelperButtonContent-3IgeMak, reason: not valid java name */
    public static final void m5927ShortcutHelperButtonContent3IgeMak(IconSource iconSource, long j, String str, String str2, Composer composer, int i) {
        long j2 = j;
        String str3 = str;
        Composer composerStartRestartGroup = composer.startRestartGroup(-408906921);
        int i2 = i | (composerStartRestartGroup.changedInstance(iconSource) ? 4 : 2) | (composerStartRestartGroup.changed(j2) ? 32 : 16) | (composerStartRestartGroup.changed(str3) ? 256 : 128) | (composerStartRestartGroup.changed(str2) ? 2048 : 1024);
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-408906921, i2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperButtonContent (Surfaces.kt:272)");
            }
            if (iconSource.getImageVector() != null) {
                composerStartRestartGroup.startReplaceGroup(-1218624043);
                IconKt.m1372Iconww6aTOc(iconSource.getImageVector(), str2, SizeKt.wrapContentSize$default(SizeKt.m504size3ABfNKs(Modifier.Companion, Dp.m4514constructorimpl(20.0f)), Alignment.Companion.getCenter(), false, 2, null), j2, composerStartRestartGroup, ((i2 >> 6) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 384 | ((i2 << 6) & 7168), 0);
            } else {
                composerStartRestartGroup.startReplaceGroup(-1229886901);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (iconSource.getImageVector() == null || str3 == null) {
                composerStartRestartGroup.startReplaceGroup(-1229886901);
            } else {
                composerStartRestartGroup.startReplaceGroup(-2117510914);
                SpacerKt.Spacer(SizeKt.m509width3ABfNKs(Modifier.Companion, Dp.m4514constructorimpl(8.0f)), composerStartRestartGroup, 6);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (str3 != null) {
                composerStartRestartGroup.startReplaceGroup(-1218258832);
                j2 = j;
                TextKt.m1734TextNvy7gAk(str, SizeKt.wrapContentSize$default(Modifier.Companion, Alignment.Companion.getCenter(), false, 2, null), j2, null, TextUnitKt.getSp(14), null, null, null, 0L, null, null, 0L, TextOverflow.Companion.m4485getEllipsisgIe3tQ8(), false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 0).getLabelLarge(), composerStartRestartGroup, (14 & (i2 >> 6)) | 24624 | ((i2 << 3) & 896), 384, 126952);
                str3 = str;
                composerStartRestartGroup = composerStartRestartGroup;
            } else {
                j2 = j;
                composerStartRestartGroup.startReplaceGroup(-1229886901);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SurfacesKt$$ExternalSyntheticLambda6 surfacesKt$$ExternalSyntheticLambda6 = new SurfacesKt$$ExternalSyntheticLambda6();
            surfacesKt$$ExternalSyntheticLambda6.f$0 = iconSource;
            surfacesKt$$ExternalSyntheticLambda6.f$1 = j2;
            surfacesKt$$ExternalSyntheticLambda6.f$2 = str3;
            surfacesKt$$ExternalSyntheticLambda6.f$3 = str2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(surfacesKt$$ExternalSyntheticLambda6);
        }
    }

    /* renamed from: applyTonalElevation-RFCenO8, reason: not valid java name */
    public static final long m5928applyTonalElevationRFCenO8(ColorScheme colorScheme, long j, float f, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2055033482, i, -1, "com.android.systemui.keyboard.shortcut.ui.composable.applyTonalElevation (Surfaces.kt:305)");
        }
        boolean zBooleanValue = ((Boolean) composer.consume(ColorSchemeKt.getLocalTonalElevationEnabled())).booleanValue();
        long jM1189getSurface0d7_KjU = colorScheme.m1189getSurface0d7_KjU();
        Color.Companion companion = Color.Companion;
        if (ULong.m10838equalsimpl0(j, jM1189getSurface0d7_KjU) && zBooleanValue) {
            j = ColorSchemeKt.m1210surfaceColorAtElevation3ABfNKs(colorScheme, f);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return j;
    }

    public static final Indication rememberShortcutHelperIndication(InteractionsConfig interactionsConfig, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1978196445, i, -1, "com.android.systemui.keyboard.shortcut.ui.composable.rememberShortcutHelperIndication (Surfaces.kt:454)");
        }
        boolean z = (((i & 14) ^ 6) > 4 && composer.changed(interactionsConfig)) || (i & 6) == 4;
        Object objRememberedValue = composer.rememberedValue();
        if (z || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new ShortcutHelperIndication(interactionsConfig);
            composer.updateRememberedValue(objRememberedValue);
        }
        ShortcutHelperIndication shortcutHelperIndication = (ShortcutHelperIndication) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return shortcutHelperIndication;
    }

    /* renamed from: surface-XO-JAsU, reason: not valid java name */
    public static final Modifier m5929surfaceXOJAsU(Modifier modifier, Shape shape, long j, BorderStroke borderStroke, float f) {
        Modifier modifierThen = f > 0.0f ? modifier.then(GraphicsLayerModifierKt.m3066graphicsLayer_6ThJ44$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f, 0.0f, shape, false, 0, 518111)) : modifier;
        if (borderStroke != null) {
            Modifier.Companion companion = Modifier.Companion;
            borderStroke.getClass();
            modifierThen = modifierThen.then(BorderKt.border(companion, borderStroke, shape));
        }
        return BackgroundKt.m138backgroundbw27NRU(modifierThen, j, shape);
    }

    /* renamed from: surfaceColorAtElevation-CLU3JFs, reason: not valid java name */
    public static final long m5930surfaceColorAtElevationCLU3JFs(long j, float f, Composer composer) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1038469993, 0, -1, "com.android.systemui.keyboard.shortcut.ui.composable.surfaceColorAtElevation (Surfaces.kt:300)");
        }
        long jM5928applyTonalElevationRFCenO8 = m5928applyTonalElevationRFCenO8(MaterialTheme.INSTANCE.getColorScheme(composer, 0), j, f, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return jM5928applyTonalElevationRFCenO8;
    }
}
