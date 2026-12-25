package com.android.systemui.statusbar.quickactions.ui.compose;

import androidx.compose.material3.ColorScheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.res.ColorResources_androidKt;
import com.android.systemui.R;
import com.heytap.accessory.constant.AFConstants;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface ChipColors {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AvControlsTheme implements ChipColors {
        public static final AvControlsTheme INSTANCE = new AvControlsTheme();

        /* renamed from: privacyBlack-WaAFU9c, reason: not valid java name */
        public static long m6876privacyBlackWaAFU9c(Composer composer, int i) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1959412200, i, -1, "com.android.systemui.statusbar.quickactions.ui.compose.ChipColors.AvControlsTheme.privacyBlack (ChipColors.kt:82)");
            }
            long jColorResource = ColorResources_androidKt.colorResource(R.color.av_controls_chip_icon_fill, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return jColorResource;
        }

        /* renamed from: privacyGreen-WaAFU9c, reason: not valid java name */
        public static long m6877privacyGreenWaAFU9c(Composer composer, int i) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1918853868, i, -1, "com.android.systemui.statusbar.quickactions.ui.compose.ChipColors.AvControlsTheme.privacyGreen (ChipColors.kt:80)");
            }
            long jColorResource = ColorResources_androidKt.colorResource(R.color.av_controls_chip_background, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return jColorResource;
        }

        @Override // com.android.systemui.statusbar.quickactions.ui.compose.ChipColors
        /* renamed from: chipBackground-wmQWz5c */
        public long mo6871chipBackgroundwmQWz5c(boolean z, ColorScheme colorScheme, Composer composer, int i) {
            composer.startReplaceGroup(-831848313);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-831848313, i, -1, "com.android.systemui.statusbar.quickactions.ui.compose.ChipColors.AvControlsTheme.chipBackground (ChipColors.kt:86)");
            }
            long jM6877privacyGreenWaAFU9c = m6877privacyGreenWaAFU9c(composer, (i >> 6) & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return jM6877privacyGreenWaAFU9c;
        }

        @Override // com.android.systemui.statusbar.quickactions.ui.compose.ChipColors
        /* renamed from: chipContent-wmQWz5c */
        public long mo6872chipContentwmQWz5c(boolean z, ColorScheme colorScheme, Composer composer, int i) {
            composer.startReplaceGroup(-1465248496);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1465248496, i, -1, "com.android.systemui.statusbar.quickactions.ui.compose.ChipColors.AvControlsTheme.chipContent (ChipColors.kt:94)");
            }
            long jM6876privacyBlackWaAFU9c = m6876privacyBlackWaAFU9c(composer, (i >> 6) & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return jM6876privacyBlackWaAFU9c;
        }

        @Override // com.android.systemui.statusbar.quickactions.ui.compose.ChipColors
        /* renamed from: chipOutline-wmQWz5c */
        public long mo6873chipOutlinewmQWz5c(boolean z, ColorScheme colorScheme, Composer composer, int i) {
            composer.startReplaceGroup(1926211111);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1926211111, i, -1, "com.android.systemui.statusbar.quickactions.ui.compose.ChipColors.AvControlsTheme.chipOutline (ChipColors.kt:90)");
            }
            long jM6877privacyGreenWaAFU9c = m6877privacyGreenWaAFU9c(composer, (i >> 6) & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return jM6877privacyGreenWaAFU9c;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof AvControlsTheme);
        }

        public final int hashCode() {
            return 1471003440;
        }

        @Override // com.android.systemui.statusbar.quickactions.ui.compose.ChipColors
        /* renamed from: icon-JlNiLsg */
        public long mo6874iconJlNiLsg(boolean z, boolean z2, ColorScheme colorScheme, Composer composer, int i) {
            composer.startReplaceGroup(1669727340);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1669727340, i, -1, "com.android.systemui.statusbar.quickactions.ui.compose.ChipColors.AvControlsTheme.icon (ChipColors.kt:106)");
            }
            long jM6876privacyBlackWaAFU9c = m6876privacyBlackWaAFU9c(composer, (i >> 9) & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return jM6876privacyBlackWaAFU9c;
        }

        @Override // com.android.systemui.statusbar.quickactions.ui.compose.ChipColors
        /* renamed from: iconBackground-wmQWz5c */
        public long mo6875iconBackgroundwmQWz5c(boolean z, ColorScheme colorScheme, Composer composer, int i) {
            composer.startReplaceGroup(-504445702);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-504445702, i, -1, "com.android.systemui.statusbar.quickactions.ui.compose.ChipColors.AvControlsTheme.iconBackground (ChipColors.kt:99)");
            }
            long jM6876privacyBlackWaAFU9c = m6876privacyBlackWaAFU9c(composer, (i >> 6) & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return jM6876privacyBlackWaAFU9c;
        }

        public String toString() {
            return "AvControlsTheme";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SystemTheme implements ChipColors {
        public static final SystemTheme INSTANCE = new SystemTheme();

        @Override // com.android.systemui.statusbar.quickactions.ui.compose.ChipColors
        /* renamed from: chipBackground-wmQWz5c */
        public long mo6871chipBackgroundwmQWz5c(boolean z, ColorScheme colorScheme, Composer composer, int i) {
            composer.startReplaceGroup(-1343594069);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1343594069, i, -1, "com.android.systemui.statusbar.quickactions.ui.compose.ChipColors.SystemTheme.chipBackground (ChipColors.kt:51)");
            }
            long jM1180getPrimary0d7_KjU = z ? colorScheme.m1180getPrimary0d7_KjU() : colorScheme.m1196getSurfaceDim0d7_KjU();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return jM1180getPrimary0d7_KjU;
        }

        @Override // com.android.systemui.statusbar.quickactions.ui.compose.ChipColors
        /* renamed from: chipContent-wmQWz5c */
        public long mo6872chipContentwmQWz5c(boolean z, ColorScheme colorScheme, Composer composer, int i) {
            composer.startReplaceGroup(770908852);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(770908852, i, -1, "com.android.systemui.statusbar.quickactions.ui.compose.ChipColors.SystemTheme.chipContent (ChipColors.kt:55)");
            }
            long jM1164getOnPrimary0d7_KjU = z ? colorScheme.m1164getOnPrimary0d7_KjU() : colorScheme.m1172getOnSurface0d7_KjU();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return jM1164getOnPrimary0d7_KjU;
        }

        @Override // com.android.systemui.statusbar.quickactions.ui.compose.ChipColors
        /* renamed from: chipOutline-wmQWz5c */
        public long mo6873chipOutlinewmQWz5c(boolean z, ColorScheme colorScheme, Composer composer, int i) {
            composer.startReplaceGroup(113432395);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(113432395, i, -1, "com.android.systemui.statusbar.quickactions.ui.compose.ChipColors.SystemTheme.chipOutline (ChipColors.kt:59)");
            }
            long jM1179getOutlineVariant0d7_KjU = colorScheme.m1179getOutlineVariant0d7_KjU();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return jM1179getOutlineVariant0d7_KjU;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof SystemTheme);
        }

        public final int hashCode() {
            return -807232884;
        }

        @Override // com.android.systemui.statusbar.quickactions.ui.compose.ChipColors
        /* renamed from: icon-JlNiLsg */
        public long mo6874iconJlNiLsg(boolean z, boolean z2, ColorScheme colorScheme, Composer composer, int i) {
            long jMo6872chipContentwmQWz5c;
            composer.startReplaceGroup(-419094512);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-419094512, i, -1, "com.android.systemui.statusbar.quickactions.ui.compose.ChipColors.SystemTheme.icon (ChipColors.kt:67)");
            }
            if (z2) {
                composer.startReplaceGroup(225519952);
                int i2 = i & 14;
                int i3 = i >> 3;
                jMo6872chipContentwmQWz5c = mo6871chipBackgroundwmQWz5c(z, colorScheme, composer, i2 | (i3 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | (i3 & 896));
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(225623027);
                int i4 = i & 14;
                int i5 = i >> 3;
                jMo6872chipContentwmQWz5c = mo6872chipContentwmQWz5c(z, colorScheme, composer, i4 | (i5 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | (i5 & 896));
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return jMo6872chipContentwmQWz5c;
        }

        @Override // com.android.systemui.statusbar.quickactions.ui.compose.ChipColors
        /* renamed from: iconBackground-wmQWz5c */
        public long mo6875iconBackgroundwmQWz5c(boolean z, ColorScheme colorScheme, Composer composer, int i) {
            composer.startReplaceGroup(-737126498);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-737126498, i, -1, "com.android.systemui.statusbar.quickactions.ui.compose.ChipColors.SystemTheme.iconBackground (ChipColors.kt:75)");
            }
            long jM1164getOnPrimary0d7_KjU = z ? colorScheme.m1164getOnPrimary0d7_KjU() : colorScheme.m1172getOnSurface0d7_KjU();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return jM1164getOnPrimary0d7_KjU;
        }

        public String toString() {
            return "SystemTheme";
        }
    }

    /* renamed from: chipBackground-wmQWz5c, reason: not valid java name */
    long mo6871chipBackgroundwmQWz5c(boolean z, ColorScheme colorScheme, Composer composer, int i);

    /* renamed from: chipContent-wmQWz5c, reason: not valid java name */
    long mo6872chipContentwmQWz5c(boolean z, ColorScheme colorScheme, Composer composer, int i);

    /* renamed from: chipOutline-wmQWz5c, reason: not valid java name */
    long mo6873chipOutlinewmQWz5c(boolean z, ColorScheme colorScheme, Composer composer, int i);

    /* renamed from: icon-JlNiLsg, reason: not valid java name */
    long mo6874iconJlNiLsg(boolean z, boolean z2, ColorScheme colorScheme, Composer composer, int i);

    /* renamed from: iconBackground-wmQWz5c, reason: not valid java name */
    long mo6875iconBackgroundwmQWz5c(boolean z, ColorScheme colorScheme, Composer composer, int i);
}
