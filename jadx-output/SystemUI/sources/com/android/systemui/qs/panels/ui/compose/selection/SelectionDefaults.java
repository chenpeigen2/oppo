package com.android.systemui.qs.panels.ui.compose.selection;

import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SelectionDefaults {
    public static final SelectionDefaults INSTANCE = new SelectionDefaults();
    public static final float SelectedBorderWidth = Dp.m4514constructorimpl(2.0f);
    public static final float BadgeSize = Dp.m4514constructorimpl(24.0f);
    public static final long BadgeIconSize = TextUnitKt.getSp(16);
    public static final float BadgeXOffset = Dp.m4514constructorimpl(-Dp.m4514constructorimpl(4.0f));
    public static final float BadgeYOffset = Dp.m4514constructorimpl(4.0f);
    public static final float ResizingPillWidth = Dp.m4514constructorimpl(8.0f);
    public static final float ResizingPillHeight = Dp.m4514constructorimpl(16.0f);
    public static final float ResizingPillRippleRadius = Dp.m4514constructorimpl(16.0f);

    public final Decoration decoration(TileState tileState, Composer composer, int i) {
        Decoration decorationRemovalBadge;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1457219079, i, -1, "com.android.systemui.qs.panels.ui.compose.selection.SelectionDefaults.decoration (Selection.kt:470)");
        }
        int iOrdinal = tileState.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            composer.startReplaceGroup(-228187195);
            composer.endReplaceGroup();
            decorationRemovalBadge = NoDecoration.INSTANCE;
        } else if (iOrdinal == 2) {
            composer.startReplaceGroup(-228192089);
            decorationRemovalBadge = removalBadge(composer, (i >> 3) & 14);
            composer.endReplaceGroup();
        } else if (iOrdinal == 3) {
            composer.startReplaceGroup(-228190839);
            decorationRemovalBadge = resizingHandle(composer, (i >> 3) & 14);
            composer.endReplaceGroup();
        } else if (iOrdinal != 4) {
            if (iOrdinal != 5) {
                throw TextFieldImplKt$$ExternalSyntheticOutline0.m(composer, -228193137);
            }
            composer.startReplaceGroup(-228187195);
            composer.endReplaceGroup();
            decorationRemovalBadge = NoDecoration.INSTANCE;
        } else {
            composer.startReplaceGroup(-228189500);
            decorationRemovalBadge = placeable(composer, (i >> 3) & 14);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return decorationRemovalBadge;
    }

    /* renamed from: getBadgeIconSize-XSAIIZE, reason: not valid java name */
    public final long m6472getBadgeIconSizeXSAIIZE() {
        return BadgeIconSize;
    }

    /* renamed from: getBadgeSize-D9Ej5fM, reason: not valid java name */
    public final float m6473getBadgeSizeD9Ej5fM() {
        return BadgeSize;
    }

    /* renamed from: getBadgeXOffset-D9Ej5fM, reason: not valid java name */
    public final float m6474getBadgeXOffsetD9Ej5fM() {
        return BadgeXOffset;
    }

    /* renamed from: getBadgeYOffset-D9Ej5fM, reason: not valid java name */
    public final float m6475getBadgeYOffsetD9Ej5fM() {
        return BadgeYOffset;
    }

    /* renamed from: getResizingPillHeight-D9Ej5fM, reason: not valid java name */
    public final float m6476getResizingPillHeightD9Ej5fM() {
        return ResizingPillHeight;
    }

    /* renamed from: getResizingPillRippleRadius-D9Ej5fM, reason: not valid java name */
    public final float m6477getResizingPillRippleRadiusD9Ej5fM() {
        return ResizingPillRippleRadius;
    }

    /* renamed from: getResizingPillWidth-D9Ej5fM, reason: not valid java name */
    public final float m6478getResizingPillWidthD9Ej5fM() {
        return ResizingPillWidth;
    }

    /* renamed from: getSelectedBorderWidth-D9Ej5fM, reason: not valid java name */
    public final float m6479getSelectedBorderWidthD9Ej5fM() {
        return SelectedBorderWidth;
    }

    public final VisibleDecoration placeable(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1810200077, i, -1, "com.android.systemui.qs.panels.ui.compose.selection.SelectionDefaults.placeable (Selection.kt:515)");
        }
        VisibleDecoration visibleDecoration = new VisibleDecoration(0.0f, 1.0f, Size.Companion.m2879getZeroNHjbRc(), Dp.m4514constructorimpl(0.0f), Offset.Companion.m2843getZeroF1C5BW0(), MaterialTheme.INSTANCE.getColorScheme(composer, 0).m1180getPrimary0d7_KjU(), 0.0f);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return visibleDecoration;
    }

    public final VisibleDecoration removalBadge(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-442578757, i, -1, "com.android.systemui.qs.panels.ui.compose.selection.SelectionDefaults.removalBadge (Selection.kt:483)");
        }
        composer.startReplaceGroup(-116419707);
        Density density = (Density) composer.consume(CompositionLocalsKt.getLocalDensity());
        long jM1181getPrimaryContainer0d7_KjU = MaterialTheme.INSTANCE.getColorScheme(composer, 0).m1181getPrimaryContainer0d7_KjU();
        float f = BadgeSize;
        long jFloatToRawIntBits = (Float.floatToRawIntBits(r0) & 4294967295L) | (Float.floatToRawIntBits(density.mo239toPx0680j_4(f)) << 32);
        float fM4514constructorimpl = Dp.m4514constructorimpl(f / 2.0f);
        float fMo239toPx0680j_4 = density.mo239toPx0680j_4(BadgeXOffset);
        float fMo239toPx0680j_42 = density.mo239toPx0680j_4(BadgeYOffset);
        VisibleDecoration visibleDecoration = new VisibleDecoration(1.0f, 0.0f, jFloatToRawIntBits, fM4514constructorimpl, (Float.floatToRawIntBits(fMo239toPx0680j_4) << 32) | (4294967295L & Float.floatToRawIntBits(fMo239toPx0680j_42)), jM1181getPrimaryContainer0d7_KjU, -0.8f);
        composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return visibleDecoration;
    }

    public final VisibleDecoration resizingHandle(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(445589145, i, -1, "com.android.systemui.qs.panels.ui.compose.selection.SelectionDefaults.resizingHandle (Selection.kt:499)");
        }
        composer.startReplaceGroup(-1285557689);
        Density density = (Density) composer.consume(CompositionLocalsKt.getLocalDensity());
        long jM1180getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColorScheme(composer, 0).m1180getPrimary0d7_KjU();
        float fMo239toPx0680j_4 = density.mo239toPx0680j_4(ResizingPillWidth);
        float fMo239toPx0680j_42 = density.mo239toPx0680j_4(ResizingPillHeight);
        VisibleDecoration visibleDecoration = new VisibleDecoration(0.0f, 1.0f, (Float.floatToRawIntBits(fMo239toPx0680j_4) << 32) | (Float.floatToRawIntBits(fMo239toPx0680j_42) & 4294967295L), ResizingPillRippleRadius, (Float.floatToRawIntBits(-density.mo239toPx0680j_4(SelectedBorderWidth)) << 32) | (4294967295L & Float.floatToRawIntBits(0.0f)), jM1180getPrimary0d7_KjU, 0.0f);
        composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return visibleDecoration;
    }
}
