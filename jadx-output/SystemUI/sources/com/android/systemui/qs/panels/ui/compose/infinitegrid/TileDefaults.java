package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import com.android.compose.theme.AndroidColorScheme;
import com.android.compose.theme.AndroidColorSchemeKt;
import com.android.systemui.qs.panels.ui.viewmodel.TileUiState;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TileDefaults {
    public static final TileDefaults INSTANCE = new TileDefaults();

    public final TileColors activeDualTargetTileColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(334753343, i, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.TileDefaults.activeDualTargetTileColors (Tile.kt:541)");
        }
        long jM5006getSurfaceEffect10d7_KjU = ((AndroidColorScheme) composer.consume(AndroidColorSchemeKt.getLocalAndroidColorScheme())).m5006getSurfaceEffect10d7_KjU();
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        TileColors tileColors = new TileColors(jM5006getSurfaceEffect10d7_KjU, materialTheme.getColorScheme(composer, 0).m1180getPrimary0d7_KjU(), materialTheme.getColorScheme(composer, 0).m1172getOnSurface0d7_KjU(), materialTheme.getColorScheme(composer, 0).m1172getOnSurface0d7_KjU(), materialTheme.getColorScheme(composer, 0).m1164getOnPrimary0d7_KjU());
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return tileColors;
    }

    public final TileColors activeTileColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1966609684, i, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.TileDefaults.activeTileColors (Tile.kt:529)");
        }
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        TileColors tileColors = new TileColors(materialTheme.getColorScheme(composer, 0).m1180getPrimary0d7_KjU(), materialTheme.getColorScheme(composer, 0).m1180getPrimary0d7_KjU(), materialTheme.getColorScheme(composer, 0).m1164getOnPrimary0d7_KjU(), materialTheme.getColorScheme(composer, 0).m1164getOnPrimary0d7_KjU(), materialTheme.getColorScheme(composer, 0).m1164getOnPrimary0d7_KjU());
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return tileColors;
    }

    public final State animateIconShapeAsState(TileUiState tileUiState, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(370397540, i, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.TileDefaults.animateIconShapeAsState (Tile.kt:628)");
        }
        State stateM6464animateShapeAsStatekHDZbjc = m6464animateShapeAsStatekHDZbjc(m6465iconRadiusccRj1GA(tileUiState, composer, i & 126), "QSTileIconCornerRadius", composer, ((i << 3) & 896) | 48);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return stateM6464animateShapeAsStatekHDZbjc;
    }

    /* renamed from: animateShapeAsState-kHDZbjc, reason: not valid java name */
    public final State m6464animateShapeAsStatekHDZbjc(float f, String str, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(475858651, i, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.TileDefaults.animateShapeAsState (Tile.kt:641)");
        }
        State stateM91animateDpAsStateAjpBEmI = AnimateAsStateKt.m91animateDpAsStateAjpBEmI(f, null, str, null, composer, (i & 14) | ((i << 3) & 896), 10);
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.Companion.getEmpty()) {
            TileDefaults$animateShapeAsState$1$corner$1 tileDefaults$animateShapeAsState$1$corner$1 = new TileDefaults$animateShapeAsState$1$corner$1();
            tileDefaults$animateShapeAsState$1$corner$1.$animatedCornerRadius$delegate = stateM91animateDpAsStateAjpBEmI;
            VarHandle.storeStoreFence();
            objRememberedValue = SnapshotStateKt.mutableStateOf(RoundedCornerShapeKt.RoundedCornerShape(tileDefaults$animateShapeAsState$1$corner$1), SnapshotStateKt.structuralEqualityPolicy());
            composer.updateRememberedValue(objRememberedValue);
        }
        MutableState mutableState = (MutableState) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return mutableState;
    }

    public final State animateTileShapeAsState(TileUiState tileUiState, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1330615089, i, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.TileDefaults.animateTileShapeAsState (Tile.kt:636)");
        }
        State stateM6464animateShapeAsStatekHDZbjc = m6464animateShapeAsStatekHDZbjc(m6466tileRadiusccRj1GA(tileUiState, composer, i & 126), "QSTileCornerRadius", composer, ((i << 3) & 896) | 48);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return stateM6464animateShapeAsStatekHDZbjc;
    }

    public final TileColors getColorForState(TileUiState tileUiState, boolean z, Composer composer, int i) {
        TileColors tileColorsInactiveTileColors;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(892309372, i, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.TileDefaults.getColorForState (Tile.kt:587)");
        }
        int visualState = tileUiState.getVisualState();
        if (visualState == 1) {
            composer.startReplaceGroup(1236338481);
            if (!tileUiState.getHandlesToggleClick() || z) {
                composer.startReplaceGroup(1236471626);
                tileColorsInactiveTileColors = inactiveTileColors(composer, (i >> 6) & 14);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1236396544);
                tileColorsInactiveTileColors = inactiveDualTargetTileColors(composer, (i >> 6) & 14);
                composer.endReplaceGroup();
            }
            composer.endReplaceGroup();
        } else if (visualState != 2) {
            composer.startReplaceGroup(-1484131437);
            tileColorsInactiveTileColors = unavailableTileColors(composer, (i >> 6) & 14);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(1236099285);
            if (!tileUiState.getHandlesToggleClick() || z) {
                composer.startReplaceGroup(1236230508);
                tileColorsInactiveTileColors = activeTileColors(composer, (i >> 6) & 14);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1236157410);
                tileColorsInactiveTileColors = activeDualTargetTileColors(composer, (i >> 6) & 14);
                composer.endReplaceGroup();
            }
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return tileColorsInactiveTileColors;
    }

    /* renamed from: iconRadius-ccRj1GA, reason: not valid java name */
    public final float m6465iconRadiusccRj1GA(TileUiState tileUiState, Composer composer, int i) {
        float inactiveIconCornerRadius;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(457338088, i, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.TileDefaults.iconRadius (Tile.kt:610)");
        }
        int visualState = tileUiState.getVisualState();
        if (visualState == 1) {
            composer.startReplaceGroup(1415244288);
            inactiveIconCornerRadius = CommonTileDefaults.INSTANCE.getInactiveIconCornerRadius(composer, 6);
            composer.endReplaceGroup();
        } else if (visualState != 2) {
            composer.startReplaceGroup(1415245728);
            inactiveIconCornerRadius = CommonTileDefaults.INSTANCE.getInactiveIconCornerRadius(composer, 6);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(1415242590);
            inactiveIconCornerRadius = CommonTileDefaults.INSTANCE.getActiveIconCornerRadius(composer, 6);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return inactiveIconCornerRadius;
    }

    public final TileColors inactiveDualTargetTileColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(12308794, i, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.TileDefaults.inactiveDualTargetTileColors (Tile.kt:552)");
        }
        long jM5006getSurfaceEffect10d7_KjU = ((AndroidColorScheme) composer.consume(AndroidColorSchemeKt.getLocalAndroidColorScheme())).m5006getSurfaceEffect10d7_KjU();
        long jM5007getSurfaceEffect20d7_KjU = ((AndroidColorScheme) composer.consume(AndroidColorSchemeKt.getLocalAndroidColorScheme())).m5007getSurfaceEffect20d7_KjU();
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        TileColors tileColors = new TileColors(jM5006getSurfaceEffect10d7_KjU, jM5007getSurfaceEffect20d7_KjU, materialTheme.getColorScheme(composer, 0).m1172getOnSurface0d7_KjU(), materialTheme.getColorScheme(composer, 0).m1172getOnSurface0d7_KjU(), materialTheme.getColorScheme(composer, 0).m1172getOnSurface0d7_KjU());
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return tileColors;
    }

    public final TileColors inactiveTileColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2095397799, i, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.TileDefaults.inactiveTileColors (Tile.kt:563)");
        }
        long jM5006getSurfaceEffect10d7_KjU = ((AndroidColorScheme) composer.consume(AndroidColorSchemeKt.getLocalAndroidColorScheme())).m5006getSurfaceEffect10d7_KjU();
        long jM3027getTransparent0d7_KjU = Color.Companion.m3027getTransparent0d7_KjU();
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        TileColors tileColors = new TileColors(jM5006getSurfaceEffect10d7_KjU, jM3027getTransparent0d7_KjU, materialTheme.getColorScheme(composer, 0).m1172getOnSurface0d7_KjU(), materialTheme.getColorScheme(composer, 0).m1172getOnSurface0d7_KjU(), materialTheme.getColorScheme(composer, 0).m1172getOnSurface0d7_KjU());
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return tileColors;
    }

    /* renamed from: tileRadius-ccRj1GA, reason: not valid java name */
    public final float m6466tileRadiusccRj1GA(TileUiState tileUiState, Composer composer, int i) {
        float inactiveTileCornerRadius;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(82066717, i, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.TileDefaults.tileRadius (Tile.kt:619)");
        }
        int visualState = tileUiState.getVisualState();
        if (visualState == 1) {
            composer.startReplaceGroup(1556709621);
            inactiveTileCornerRadius = CommonTileDefaults.INSTANCE.getInactiveTileCornerRadius(composer, 6);
            composer.endReplaceGroup();
        } else if (visualState != 2) {
            composer.startReplaceGroup(1556711061);
            inactiveTileCornerRadius = CommonTileDefaults.INSTANCE.getInactiveTileCornerRadius(composer, 6);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(1556707923);
            inactiveTileCornerRadius = CommonTileDefaults.INSTANCE.getActiveTileCornerRadius(composer, 6);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return inactiveTileCornerRadius;
    }

    public final TileColors unavailableTileColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(9550526, i, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.TileDefaults.unavailableTileColors (Tile.kt:573)");
        }
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        long jM1189getSurface0d7_KjU = materialTheme.getColorScheme(composer, 0).m1189getSurface0d7_KjU();
        long jColor = ColorKt.Color(Color.m3002getRedimpl(jM1189getSurface0d7_KjU), Color.m3001getGreenimpl(jM1189getSurface0d7_KjU), Color.m2999getBlueimpl(jM1189getSurface0d7_KjU), 0.18f, Color.m3000getColorSpaceimpl(jM1189getSurface0d7_KjU));
        long jM1173getOnSurfaceVariant0d7_KjU = materialTheme.getColorScheme(composer, 0).m1173getOnSurfaceVariant0d7_KjU();
        long jColor2 = ColorKt.Color(Color.m3002getRedimpl(jM1173getOnSurfaceVariant0d7_KjU), Color.m3001getGreenimpl(jM1173getOnSurfaceVariant0d7_KjU), Color.m2999getBlueimpl(jM1173getOnSurfaceVariant0d7_KjU), 0.38f, Color.m3000getColorSpaceimpl(jM1173getOnSurfaceVariant0d7_KjU));
        TileColors tileColors = new TileColors(jColor, jColor, jColor2, jColor2, jColor2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return tileColors;
    }
}
