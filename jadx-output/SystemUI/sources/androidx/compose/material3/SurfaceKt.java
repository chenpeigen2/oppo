package androidx.compose.material3;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import com.heytap.accessory.constant.FastPairConstants;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SurfaceKt {
    private static final ProvidableCompositionLocal<Dp> LocalAbsoluteTonalElevation = CompositionLocalKt.compositionLocalOf(SnapshotStateKt.structuralEqualityPolicy(), new SurfaceKt$$ExternalSyntheticLambda6());

    /* renamed from: Surface-T9BRK9s, reason: not valid java name */
    public static final void m1638SurfaceT9BRK9s(Modifier modifier, Shape shape, long j, long j2, float f, float f2, BorderStroke borderStroke, Function2 function2, Composer composer, int i, int i2) {
        if ((i2 & 1) != 0) {
            modifier = Modifier.Companion;
        }
        if ((i2 & 2) != 0) {
            shape = RectangleShapeKt.getRectangleShape();
        }
        if ((i2 & 4) != 0) {
            j = MaterialTheme.INSTANCE.getColorScheme(composer, 6).m1189getSurface0d7_KjU();
        }
        if ((i2 & 8) != 0) {
            j2 = ColorSchemeKt.m1205contentColorForek8zF_U(j, composer, (i >> 6) & 14);
        }
        if ((i2 & 16) != 0) {
            f = Dp.m4514constructorimpl(0.0f);
        }
        if ((i2 & 32) != 0) {
            f2 = Dp.m4514constructorimpl(0.0f);
        }
        if ((i2 & 64) != 0) {
            borderStroke = null;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1093433818, i, -1, "androidx.compose.material3.Surface (Surface.kt:106)");
        }
        ProvidableCompositionLocal<Dp> providableCompositionLocal = LocalAbsoluteTonalElevation;
        float fM4514constructorimpl = Dp.m4514constructorimpl(((Dp) composer.consume(providableCompositionLocal)).value + f);
        ProvidedValue[] providedValueArr = {ContentColorKt.getLocalContentColor().provides(Color.m2994boximpl(j2)), providableCompositionLocal.provides(Dp.m4512boximpl(fM4514constructorimpl))};
        SurfaceKt$$ExternalSyntheticLambda1 surfaceKt$$ExternalSyntheticLambda1 = new SurfaceKt$$ExternalSyntheticLambda1();
        surfaceKt$$ExternalSyntheticLambda1.f$0 = modifier;
        surfaceKt$$ExternalSyntheticLambda1.f$1 = shape;
        surfaceKt$$ExternalSyntheticLambda1.f$2 = j;
        surfaceKt$$ExternalSyntheticLambda1.f$3 = fM4514constructorimpl;
        surfaceKt$$ExternalSyntheticLambda1.f$4 = borderStroke;
        surfaceKt$$ExternalSyntheticLambda1.f$5 = f2;
        surfaceKt$$ExternalSyntheticLambda1.f$6 = function2;
        VarHandle.storeStoreFence();
        CompositionLocalKt.CompositionLocalProvider(providedValueArr, ComposableLambdaKt.rememberComposableLambda(421772006, true, surfaceKt$$ExternalSyntheticLambda1, composer, 54), composer, 56);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* renamed from: Surface-d85dljk, reason: not valid java name */
    public static final void m1639Surfaced85dljk(boolean z, Function0 function0, Modifier modifier, boolean z2, Shape shape, long j, long j2, float f, float f2, BorderStroke borderStroke, MutableInteractionSource mutableInteractionSource, Function2 function2, Composer composer, int i, int i2, int i3) {
        Modifier modifier2 = (i3 & 4) != 0 ? Modifier.Companion : modifier;
        boolean z3 = (i3 & 8) != 0 ? true : z2;
        Shape rectangleShape = (i3 & 16) != 0 ? RectangleShapeKt.getRectangleShape() : shape;
        long jM1189getSurface0d7_KjU = (i3 & 32) != 0 ? MaterialTheme.INSTANCE.getColorScheme(composer, 6).m1189getSurface0d7_KjU() : j;
        long jM1205contentColorForek8zF_U = (i3 & 64) != 0 ? ColorSchemeKt.m1205contentColorForek8zF_U(jM1189getSurface0d7_KjU, composer, (i >> 15) & 14) : j2;
        float fM4514constructorimpl = (i3 & 128) != 0 ? Dp.m4514constructorimpl(0.0f) : f;
        float fM4514constructorimpl2 = (i3 & 256) != 0 ? Dp.m4514constructorimpl(0.0f) : f2;
        BorderStroke borderStroke2 = (i3 & 512) != 0 ? null : borderStroke;
        MutableInteractionSource mutableInteractionSource2 = (i3 & 1024) == 0 ? mutableInteractionSource : null;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1416521139, i, i2, "androidx.compose.material3.Surface (Surface.kt:319)");
        }
        if (mutableInteractionSource2 == null) {
            composer.startReplaceGroup(1528105640);
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                composer.updateRememberedValue(objRememberedValue);
            }
            mutableInteractionSource2 = (MutableInteractionSource) objRememberedValue;
        } else {
            composer.startReplaceGroup(-227801585);
        }
        composer.endReplaceGroup();
        ProvidableCompositionLocal<Dp> providableCompositionLocal = LocalAbsoluteTonalElevation;
        float fM4514constructorimpl3 = Dp.m4514constructorimpl(((Dp) composer.consume(providableCompositionLocal)).value + fM4514constructorimpl);
        ProvidedValue[] providedValueArr = {ContentColorKt.getLocalContentColor().provides(Color.m2994boximpl(jM1205contentColorForek8zF_U)), providableCompositionLocal.provides(Dp.m4512boximpl(fM4514constructorimpl3))};
        SurfaceKt$$ExternalSyntheticLambda0 surfaceKt$$ExternalSyntheticLambda0 = new SurfaceKt$$ExternalSyntheticLambda0(0);
        surfaceKt$$ExternalSyntheticLambda0.f$0 = modifier2;
        surfaceKt$$ExternalSyntheticLambda0.f$1 = rectangleShape;
        surfaceKt$$ExternalSyntheticLambda0.f$2 = jM1189getSurface0d7_KjU;
        surfaceKt$$ExternalSyntheticLambda0.f$3 = fM4514constructorimpl3;
        surfaceKt$$ExternalSyntheticLambda0.f$4 = borderStroke2;
        surfaceKt$$ExternalSyntheticLambda0.f$5 = z;
        surfaceKt$$ExternalSyntheticLambda0.f$6 = mutableInteractionSource2;
        surfaceKt$$ExternalSyntheticLambda0.f$7 = z3;
        surfaceKt$$ExternalSyntheticLambda0.f$8 = function0;
        surfaceKt$$ExternalSyntheticLambda0.f$9 = fM4514constructorimpl2;
        surfaceKt$$ExternalSyntheticLambda0.f$10 = function2;
        VarHandle.storeStoreFence();
        CompositionLocalKt.CompositionLocalProvider(providedValueArr, ComposableLambdaKt.rememberComposableLambda(1508735219, true, surfaceKt$$ExternalSyntheticLambda0, composer, 54), composer, 56);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* renamed from: Surface-o_FOJdg, reason: not valid java name */
    public static final void m1641Surfaceo_FOJdg(Function0 function0, Modifier modifier, boolean z, Shape shape, long j, long j2, float f, float f2, BorderStroke borderStroke, MutableInteractionSource mutableInteractionSource, Function2 function2, Composer composer, int i, int i2, int i3) {
        Modifier modifier2 = (i3 & 2) != 0 ? Modifier.Companion : modifier;
        boolean z2 = (i3 & 4) != 0 ? true : z;
        Shape rectangleShape = (i3 & 8) != 0 ? RectangleShapeKt.getRectangleShape() : shape;
        long jM1189getSurface0d7_KjU = (i3 & 16) != 0 ? MaterialTheme.INSTANCE.getColorScheme(composer, 6).m1189getSurface0d7_KjU() : j;
        long jM1205contentColorForek8zF_U = (i3 & 32) != 0 ? ColorSchemeKt.m1205contentColorForek8zF_U(jM1189getSurface0d7_KjU, composer, (i >> 12) & 14) : j2;
        float fM4514constructorimpl = (i3 & 64) != 0 ? Dp.m4514constructorimpl(0.0f) : f;
        float fM4514constructorimpl2 = (i3 & 128) != 0 ? Dp.m4514constructorimpl(0.0f) : f2;
        BorderStroke borderStroke2 = (i3 & 256) != 0 ? null : borderStroke;
        MutableInteractionSource mutableInteractionSource2 = (i3 & 512) == 0 ? mutableInteractionSource : null;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1472753265, i, i2, "androidx.compose.material3.Surface (Surface.kt:211)");
        }
        if (mutableInteractionSource2 == null) {
            composer.startReplaceGroup(-1701074900);
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                composer.updateRememberedValue(objRememberedValue);
            }
            mutableInteractionSource2 = (MutableInteractionSource) objRememberedValue;
        } else {
            composer.startReplaceGroup(2023335947);
        }
        composer.endReplaceGroup();
        ProvidableCompositionLocal<Dp> providableCompositionLocal = LocalAbsoluteTonalElevation;
        float fM4514constructorimpl3 = Dp.m4514constructorimpl(((Dp) composer.consume(providableCompositionLocal)).value + fM4514constructorimpl);
        ProvidedValue[] providedValueArr = {ContentColorKt.getLocalContentColor().provides(Color.m2994boximpl(jM1205contentColorForek8zF_U)), providableCompositionLocal.provides(Dp.m4512boximpl(fM4514constructorimpl3))};
        SurfaceKt$$ExternalSyntheticLambda2 surfaceKt$$ExternalSyntheticLambda2 = new SurfaceKt$$ExternalSyntheticLambda2();
        surfaceKt$$ExternalSyntheticLambda2.f$0 = modifier2;
        surfaceKt$$ExternalSyntheticLambda2.f$1 = rectangleShape;
        surfaceKt$$ExternalSyntheticLambda2.f$2 = jM1189getSurface0d7_KjU;
        surfaceKt$$ExternalSyntheticLambda2.f$3 = fM4514constructorimpl3;
        surfaceKt$$ExternalSyntheticLambda2.f$4 = borderStroke2;
        surfaceKt$$ExternalSyntheticLambda2.f$5 = mutableInteractionSource2;
        surfaceKt$$ExternalSyntheticLambda2.f$6 = z2;
        surfaceKt$$ExternalSyntheticLambda2.f$7 = function0;
        surfaceKt$$ExternalSyntheticLambda2.f$8 = fM4514constructorimpl2;
        surfaceKt$$ExternalSyntheticLambda2.f$9 = function2;
        VarHandle.storeStoreFence();
        CompositionLocalKt.CompositionLocalProvider(providedValueArr, ComposableLambdaKt.rememberComposableLambda(849208527, true, surfaceKt$$ExternalSyntheticLambda2, composer, 54), composer, 56);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* renamed from: Surface-vz2T9sI, reason: not valid java name */
    public static final void m1642Surfacevz2T9sI(ColorProducer colorProducer, Modifier modifier, float f, float f2, Function2 function2, Composer composer, int i, int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1185311536);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(colorProducer) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(f) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(f2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function2) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            if (i4 != 0) {
                f = Dp.m4514constructorimpl(0.0f);
            }
            if (i5 != 0) {
                f2 = Dp.m4514constructorimpl(0.0f);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1185311536, i3, -1, "androidx.compose.material3.Surface (Surface.kt:491)");
            }
            ProvidableCompositionLocal<Dp> providableCompositionLocal = LocalAbsoluteTonalElevation;
            float fM4514constructorimpl = Dp.m4514constructorimpl(((Dp) composerStartRestartGroup.consume(providableCompositionLocal)).value + f);
            boolean zBooleanValue = ((Boolean) composerStartRestartGroup.consume(ColorSchemeKt.getLocalTonalElevationEnabled())).booleanValue();
            ColorScheme colorScheme = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6);
            ProvidedValue providedValueProvides = providableCompositionLocal.provides(Dp.m4512boximpl(fM4514constructorimpl));
            SurfaceKt$$ExternalSyntheticLambda4 surfaceKt$$ExternalSyntheticLambda4 = new SurfaceKt$$ExternalSyntheticLambda4();
            surfaceKt$$ExternalSyntheticLambda4.f$0 = modifier;
            surfaceKt$$ExternalSyntheticLambda4.f$1 = f2;
            surfaceKt$$ExternalSyntheticLambda4.f$2 = colorProducer;
            surfaceKt$$ExternalSyntheticLambda4.f$3 = colorScheme;
            surfaceKt$$ExternalSyntheticLambda4.f$4 = zBooleanValue;
            surfaceKt$$ExternalSyntheticLambda4.f$5 = f;
            surfaceKt$$ExternalSyntheticLambda4.f$6 = function2;
            VarHandle.storeStoreFence();
            CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(85870608, true, surfaceKt$$ExternalSyntheticLambda4, composerStartRestartGroup, 54), composerStartRestartGroup, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SurfaceKt$$ExternalSyntheticLambda5 surfaceKt$$ExternalSyntheticLambda5 = new SurfaceKt$$ExternalSyntheticLambda5();
            surfaceKt$$ExternalSyntheticLambda5.f$0 = colorProducer;
            surfaceKt$$ExternalSyntheticLambda5.f$1 = modifier;
            surfaceKt$$ExternalSyntheticLambda5.f$2 = f;
            surfaceKt$$ExternalSyntheticLambda5.f$3 = f2;
            surfaceKt$$ExternalSyntheticLambda5.f$4 = function2;
            surfaceKt$$ExternalSyntheticLambda5.f$5 = i;
            surfaceKt$$ExternalSyntheticLambda5.f$6 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(surfaceKt$$ExternalSyntheticLambda5);
        }
    }

    public static final ProvidableCompositionLocal<Dp> getLocalAbsoluteTonalElevation() {
        return LocalAbsoluteTonalElevation;
    }

    /* renamed from: surface-XO-JAsU, reason: not valid java name */
    public static final Modifier m1643surfaceXOJAsU(Modifier modifier, Shape shape, long j, BorderStroke borderStroke, float f) {
        Modifier modifierThen = modifier.then(f > 0.0f ? GraphicsLayerModifierKt.m3066graphicsLayer_6ThJ44$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f, 0.0f, shape, false, 0, 518111) : Modifier.Companion);
        Modifier modifierBorder = Modifier.Companion;
        if (borderStroke != null) {
            modifierBorder = BorderKt.border(modifierBorder, borderStroke, shape);
        }
        return ClipKt.clip(BackgroundKt.m138backgroundbw27NRU(modifierThen.then(modifierBorder), j, shape), shape);
    }

    /* renamed from: surfaceColorAtElevation-CLU3JFs, reason: not valid java name */
    public static final long m1644surfaceColorAtElevationCLU3JFs(long j, float f, Composer composer) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2079918090, 0, -1, "androidx.compose.material3.surfaceColorAtElevation (Surface.kt:530)");
        }
        long jM1203applyTonalElevationRFCenO8 = ColorSchemeKt.m1203applyTonalElevationRFCenO8(MaterialTheme.INSTANCE.getColorScheme(composer, 6), j, f, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return jM1203applyTonalElevationRFCenO8;
    }

    /* renamed from: Surface-d85dljk, reason: not valid java name */
    public static final void m1640Surfaced85dljk(boolean z, Function1 function1, Modifier modifier, boolean z2, Shape shape, long j, long j2, float f, float f2, BorderStroke borderStroke, MutableInteractionSource mutableInteractionSource, Function2 function2, Composer composer, int i, int i2, int i3) {
        Modifier modifier2 = (i3 & 4) != 0 ? Modifier.Companion : modifier;
        boolean z3 = (i3 & 8) != 0 ? true : z2;
        Shape rectangleShape = (i3 & 16) != 0 ? RectangleShapeKt.getRectangleShape() : shape;
        long jM1189getSurface0d7_KjU = (i3 & 32) != 0 ? MaterialTheme.INSTANCE.getColorScheme(composer, 6).m1189getSurface0d7_KjU() : j;
        long jM1205contentColorForek8zF_U = (i3 & 64) != 0 ? ColorSchemeKt.m1205contentColorForek8zF_U(jM1189getSurface0d7_KjU, composer, (i >> 15) & 14) : j2;
        float fM4514constructorimpl = (i3 & 128) != 0 ? Dp.m4514constructorimpl(0.0f) : f;
        float fM4514constructorimpl2 = (i3 & 256) != 0 ? Dp.m4514constructorimpl(0.0f) : f2;
        BorderStroke borderStroke2 = (i3 & 512) != 0 ? null : borderStroke;
        MutableInteractionSource mutableInteractionSource2 = (i3 & 1024) == 0 ? mutableInteractionSource : null;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1931279214, i, i2, "androidx.compose.material3.Surface (Surface.kt:428)");
        }
        if (mutableInteractionSource2 == null) {
            composer.startReplaceGroup(643383721);
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                composer.updateRememberedValue(objRememberedValue);
            }
            mutableInteractionSource2 = (MutableInteractionSource) objRememberedValue;
        } else {
            composer.startReplaceGroup(-533435666);
        }
        composer.endReplaceGroup();
        ProvidableCompositionLocal<Dp> providableCompositionLocal = LocalAbsoluteTonalElevation;
        float fM4514constructorimpl3 = Dp.m4514constructorimpl(((Dp) composer.consume(providableCompositionLocal)).value + fM4514constructorimpl);
        ProvidedValue[] providedValueArr = {ContentColorKt.getLocalContentColor().provides(Color.m2994boximpl(jM1205contentColorForek8zF_U)), providableCompositionLocal.provides(Dp.m4512boximpl(fM4514constructorimpl3))};
        SurfaceKt$$ExternalSyntheticLambda0 surfaceKt$$ExternalSyntheticLambda0 = new SurfaceKt$$ExternalSyntheticLambda0(1);
        surfaceKt$$ExternalSyntheticLambda0.f$0 = modifier2;
        surfaceKt$$ExternalSyntheticLambda0.f$1 = rectangleShape;
        surfaceKt$$ExternalSyntheticLambda0.f$2 = jM1189getSurface0d7_KjU;
        surfaceKt$$ExternalSyntheticLambda0.f$3 = fM4514constructorimpl3;
        surfaceKt$$ExternalSyntheticLambda0.f$4 = borderStroke2;
        surfaceKt$$ExternalSyntheticLambda0.f$5 = z;
        surfaceKt$$ExternalSyntheticLambda0.f$6 = mutableInteractionSource2;
        surfaceKt$$ExternalSyntheticLambda0.f$7 = z3;
        surfaceKt$$ExternalSyntheticLambda0.f$8 = function1;
        surfaceKt$$ExternalSyntheticLambda0.f$9 = fM4514constructorimpl2;
        surfaceKt$$ExternalSyntheticLambda0.f$10 = function2;
        VarHandle.storeStoreFence();
        CompositionLocalKt.CompositionLocalProvider(providedValueArr, ComposableLambdaKt.rememberComposableLambda(-1839065134, true, surfaceKt$$ExternalSyntheticLambda0, composer, 54), composer, 56);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
