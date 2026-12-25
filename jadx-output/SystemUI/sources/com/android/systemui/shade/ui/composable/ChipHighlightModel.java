package com.android.systemui.shade.ui.composable;

import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ChipHighlightModel {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Strong implements ChipHighlightModel {
        public static final Strong INSTANCE = new Strong();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Strong);
        }

        @Override // com.android.systemui.shade.ui.composable.ChipHighlightModel
        public long getBackgroundColor(Composer composer, int i) {
            composer.startReplaceGroup(-1446183012);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1446183012, i, -1, "com.android.systemui.shade.ui.composable.ChipHighlightModel.Strong.<get-backgroundColor> (ShadeHighlightChip.kt:86)");
            }
            long jM1185getSecondary0d7_KjU = MaterialTheme.INSTANCE.getColorScheme(composer, 0).m1185getSecondary0d7_KjU();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return jM1185getSecondary0d7_KjU;
        }

        @Override // com.android.systemui.shade.ui.composable.ChipHighlightModel
        public long getForegroundColor(Composer composer, int i) {
            composer.startReplaceGroup(-380924110);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-380924110, i, -1, "com.android.systemui.shade.ui.composable.ChipHighlightModel.Strong.<get-foregroundColor> (ShadeHighlightChip.kt:89)");
            }
            long jM1168getOnSecondary0d7_KjU = MaterialTheme.INSTANCE.getColorScheme(composer, 0).m1168getOnSecondary0d7_KjU();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return jM1168getOnSecondary0d7_KjU;
        }

        @Override // com.android.systemui.shade.ui.composable.ChipHighlightModel
        public long getHoverBackgroundColor(Composer composer, int i) {
            composer.startReplaceGroup(-615472130);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-615472130, i, -1, "com.android.systemui.shade.ui.composable.ChipHighlightModel.Strong.<get-hoverBackgroundColor> (ShadeHighlightChip.kt:92)");
            }
            long backgroundColor = getBackgroundColor(composer, i & 14);
            long jColor = ColorKt.Color(Color.m3002getRedimpl(backgroundColor), Color.m3001getGreenimpl(backgroundColor), Color.m2999getBlueimpl(backgroundColor), 0.89f, Color.m3000getColorSpaceimpl(backgroundColor));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return jColor;
        }

        @Override // com.android.systemui.shade.ui.composable.ChipHighlightModel
        public long getRippleColor(Composer composer, int i) {
            composer.startReplaceGroup(1671153816);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1671153816, i, -1, "com.android.systemui.shade.ui.composable.ChipHighlightModel.Strong.<get-rippleColor> (ShadeHighlightChip.kt:95)");
            }
            long backgroundColor = getBackgroundColor(composer, i & 14);
            long jColor = ColorKt.Color(Color.m3002getRedimpl(backgroundColor), Color.m3001getGreenimpl(backgroundColor), Color.m2999getBlueimpl(backgroundColor), 0.85f, Color.m3000getColorSpaceimpl(backgroundColor));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return jColor;
        }

        public final int hashCode() {
            return -917278627;
        }

        public String toString() {
            return "Strong";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Transparent implements ChipHighlightModel {
        public static final Transparent INSTANCE = new Transparent();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Transparent);
        }

        @Override // com.android.systemui.shade.ui.composable.ChipHighlightModel
        public long getBackgroundColor(Composer composer, int i) {
            composer.startReplaceGroup(1541999707);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1541999707, i, -1, "com.android.systemui.shade.ui.composable.ChipHighlightModel.Transparent.<get-backgroundColor> (ShadeHighlightChip.kt:100)");
            }
            long jM3027getTransparent0d7_KjU = Color.Companion.m3027getTransparent0d7_KjU();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return jM3027getTransparent0d7_KjU;
        }

        @Override // com.android.systemui.shade.ui.composable.ChipHighlightModel
        public long getForegroundColor(Composer composer, int i) {
            composer.startReplaceGroup(539150981);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(539150981, i, -1, "com.android.systemui.shade.ui.composable.ChipHighlightModel.Transparent.<get-foregroundColor> (ShadeHighlightChip.kt:103)");
            }
            long jM1172getOnSurface0d7_KjU = MaterialTheme.INSTANCE.getColorScheme(composer, 0).m1172getOnSurface0d7_KjU();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return jM1172getOnSurface0d7_KjU;
        }

        @Override // com.android.systemui.shade.ui.composable.ChipHighlightModel
        public long getHoverBackgroundColor(Composer composer, int i) {
            composer.startReplaceGroup(642176313);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(642176313, i, -1, "com.android.systemui.shade.ui.composable.ChipHighlightModel.Transparent.<get-hoverBackgroundColor> (ShadeHighlightChip.kt:106)");
            }
            long foregroundColor = getForegroundColor(composer, i & 14);
            long jColor = ColorKt.Color(Color.m3002getRedimpl(foregroundColor), Color.m3001getGreenimpl(foregroundColor), Color.m2999getBlueimpl(foregroundColor), 0.22f, Color.m3000getColorSpaceimpl(foregroundColor));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return jColor;
        }

        @Override // com.android.systemui.shade.ui.composable.ChipHighlightModel
        public long getRippleColor(Composer composer, int i) {
            composer.startReplaceGroup(-1977843489);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1977843489, i, -1, "com.android.systemui.shade.ui.composable.ChipHighlightModel.Transparent.<get-rippleColor> (ShadeHighlightChip.kt:109)");
            }
            long foregroundColor = getForegroundColor(composer, i & 14);
            long jColor = ColorKt.Color(Color.m3002getRedimpl(foregroundColor), Color.m3001getGreenimpl(foregroundColor), Color.m2999getBlueimpl(foregroundColor), 0.26f, Color.m3000getColorSpaceimpl(foregroundColor));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return jColor;
        }

        public final int hashCode() {
            return 1498517324;
        }

        public String toString() {
            return "Transparent";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Weak implements ChipHighlightModel {
        public static final Weak INSTANCE = new Weak();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Weak);
        }

        @Override // com.android.systemui.shade.ui.composable.ChipHighlightModel
        public long getBackgroundColor(Composer composer, int i) {
            composer.startReplaceGroup(686955419);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(686955419, i, -1, "com.android.systemui.shade.ui.composable.ChipHighlightModel.Weak.<get-backgroundColor> (ShadeHighlightChip.kt:72)");
            }
            long jM3029getWhite0d7_KjU = Color.Companion.m3029getWhite0d7_KjU();
            long jColor = ColorKt.Color(Color.m3002getRedimpl(jM3029getWhite0d7_KjU), Color.m3001getGreenimpl(jM3029getWhite0d7_KjU), Color.m2999getBlueimpl(jM3029getWhite0d7_KjU), DarkThemeKt.isSystemInDarkTheme(composer, 0) ? 0.1f : 0.4f, Color.m3000getColorSpaceimpl(jM3029getWhite0d7_KjU));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return jColor;
        }

        @Override // com.android.systemui.shade.ui.composable.ChipHighlightModel
        public long getForegroundColor(Composer composer, int i) {
            composer.startReplaceGroup(-1126459215);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1126459215, i, -1, "com.android.systemui.shade.ui.composable.ChipHighlightModel.Weak.<get-foregroundColor> (ShadeHighlightChip.kt:75)");
            }
            long jM3029getWhite0d7_KjU = DarkThemeKt.isSystemInDarkTheme(composer, 0) ? Color.Companion.m3029getWhite0d7_KjU() : Color.Companion.m3018getBlack0d7_KjU();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return jM3029getWhite0d7_KjU;
        }

        @Override // com.android.systemui.shade.ui.composable.ChipHighlightModel
        public long getHoverBackgroundColor(Composer composer, int i) {
            composer.startReplaceGroup(-1502121859);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1502121859, i, -1, "com.android.systemui.shade.ui.composable.ChipHighlightModel.Weak.<get-hoverBackgroundColor> (ShadeHighlightChip.kt:78)");
            }
            long backgroundColor = getBackgroundColor(composer, i & 14);
            long jColor = ColorKt.Color(Color.m3002getRedimpl(backgroundColor), Color.m3001getGreenimpl(backgroundColor), Color.m2999getBlueimpl(backgroundColor), 0.89f, Color.m3000getColorSpaceimpl(backgroundColor));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return jColor;
        }

        @Override // com.android.systemui.shade.ui.composable.ChipHighlightModel
        public long getRippleColor(Composer composer, int i) {
            composer.startReplaceGroup(949416855);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(949416855, i, -1, "com.android.systemui.shade.ui.composable.ChipHighlightModel.Weak.<get-rippleColor> (ShadeHighlightChip.kt:81)");
            }
            long backgroundColor = getBackgroundColor(composer, i & 14);
            long jColor = ColorKt.Color(Color.m3002getRedimpl(backgroundColor), Color.m3001getGreenimpl(backgroundColor), Color.m2999getBlueimpl(backgroundColor), 0.85f, Color.m3000getColorSpaceimpl(backgroundColor));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return jColor;
        }

        public final int hashCode() {
            return 1330991806;
        }

        public String toString() {
            return "Weak";
        }
    }

    long getBackgroundColor(Composer composer, int i);

    long getForegroundColor(Composer composer, int i);

    long getHoverBackgroundColor(Composer composer, int i);

    long getRippleColor(Composer composer, int i);
}
