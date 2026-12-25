package com.android.systemui.statusbar.pipeline.battery.shared.ui;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface BatteryColors {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class DarkTheme implements BatteryColors {
        public static final Companion Companion = new Companion();
        public static final long highAlphaBg;
        public static final long lowAlphaBg;
        public final long attribution;
        public final long backgroundOnly;
        public final long backgroundWithGlyph;
        public final long glyph;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Charging extends DarkTheme {
            public static final Charging INSTANCE = new Charging();
            public static final long fill = ColorKt.Color(4279815239L);

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Charging);
            }

            @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors.DarkTheme, com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
            /* renamed from: getFill-0d7_KjU */
            public long mo6785getFill0d7_KjU() {
                return fill;
            }

            public final int hashCode() {
                return 697650351;
            }

            public String toString() {
                return "Charging";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Default extends DarkTheme {
            public static final Default INSTANCE = new Default();
            public static final long fill = Color.Companion.m3029getWhite0d7_KjU();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Default);
            }

            @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors.DarkTheme, com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
            /* renamed from: getFill-0d7_KjU */
            public long mo6785getFill0d7_KjU() {
                return fill;
            }

            public final int hashCode() {
                return -2081248189;
            }

            public String toString() {
                return "Default";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Error extends DarkTheme {
            public static final Error INSTANCE = new Error();
            public static final long fill = ColorKt.Color(4294905345L);

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Error);
            }

            @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors.DarkTheme, com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
            /* renamed from: getFill-0d7_KjU */
            public long mo6785getFill0d7_KjU() {
                return fill;
            }

            public final int hashCode() {
                return -1140506486;
            }

            public String toString() {
                return "Error";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class PowerSave extends DarkTheme {
            public static final PowerSave INSTANCE = new PowerSave();
            public static final long fill = ColorKt.Color(4294953239L);

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof PowerSave);
            }

            @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors.DarkTheme, com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
            /* renamed from: getFill-0d7_KjU */
            public long mo6785getFill0d7_KjU() {
                return fill;
            }

            public final int hashCode() {
                return -572452444;
            }

            public String toString() {
                return "PowerSave";
            }
        }

        static {
            Color.Companion companion = Color.Companion;
            long jM3029getWhite0d7_KjU = companion.m3029getWhite0d7_KjU();
            lowAlphaBg = ColorKt.Color(Color.m3002getRedimpl(jM3029getWhite0d7_KjU), Color.m3001getGreenimpl(jM3029getWhite0d7_KjU), Color.m2999getBlueimpl(jM3029getWhite0d7_KjU), 0.45f, Color.m3000getColorSpaceimpl(jM3029getWhite0d7_KjU));
            long jM3029getWhite0d7_KjU2 = companion.m3029getWhite0d7_KjU();
            highAlphaBg = ColorKt.Color(Color.m3002getRedimpl(jM3029getWhite0d7_KjU2), Color.m3001getGreenimpl(jM3029getWhite0d7_KjU2), Color.m2999getBlueimpl(jM3029getWhite0d7_KjU2), 0.55f, Color.m3000getColorSpaceimpl(jM3029getWhite0d7_KjU2));
        }

        public DarkTheme() {
            Color.Companion companion = Color.Companion;
            this.attribution = companion.m3029getWhite0d7_KjU();
            this.backgroundOnly = lowAlphaBg;
            this.backgroundWithGlyph = highAlphaBg;
            long jM3018getBlack0d7_KjU = companion.m3018getBlack0d7_KjU();
            this.glyph = ColorKt.Color(Color.m3002getRedimpl(jM3018getBlack0d7_KjU), Color.m3001getGreenimpl(jM3018getBlack0d7_KjU), Color.m2999getBlueimpl(jM3018getBlack0d7_KjU), 0.75f, Color.m3000getColorSpaceimpl(jM3018getBlack0d7_KjU));
        }

        @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
        /* renamed from: getAttribution-0d7_KjU */
        public long mo6782getAttribution0d7_KjU() {
            return this.attribution;
        }

        @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
        /* renamed from: getBackgroundOnly-0d7_KjU */
        public long mo6783getBackgroundOnly0d7_KjU() {
            return this.backgroundOnly;
        }

        @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
        /* renamed from: getBackgroundWithGlyph-0d7_KjU */
        public long mo6784getBackgroundWithGlyph0d7_KjU() {
            return this.backgroundWithGlyph;
        }

        @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
        /* renamed from: getFill-0d7_KjU */
        public abstract /* synthetic */ long mo6785getFill0d7_KjU();

        @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
        /* renamed from: getGlyph-0d7_KjU */
        public long mo6786getGlyph0d7_KjU() {
            return this.glyph;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class LightTheme implements BatteryColors {
        public static final Companion Companion = new Companion();
        public static final long highAlphaBg;
        public static final long lowAlphaBg;
        public final long attribution;
        public final long backgroundOnly;
        public final long backgroundWithGlyph;
        public final long glyph;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Charging extends LightTheme {
            public static final Charging INSTANCE = new Charging();
            public static final long fill = ColorKt.Color(4279815239L);

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Charging);
            }

            @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors.LightTheme, com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
            /* renamed from: getFill-0d7_KjU */
            public long mo6785getFill0d7_KjU() {
                return fill;
            }

            public final int hashCode() {
                return -290372183;
            }

            public String toString() {
                return "Charging";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Default extends LightTheme {
            public static final Default INSTANCE = new Default();
            public static final long backgroundWithGlyph;
            public static final long fill;
            public static final long glyph;

            static {
                Color.Companion companion = Color.Companion;
                long jM3029getWhite0d7_KjU = companion.m3029getWhite0d7_KjU();
                glyph = ColorKt.Color(Color.m3002getRedimpl(jM3029getWhite0d7_KjU), Color.m3001getGreenimpl(jM3029getWhite0d7_KjU), Color.m2999getBlueimpl(jM3029getWhite0d7_KjU), 0.9f, Color.m3000getColorSpaceimpl(jM3029getWhite0d7_KjU));
                fill = companion.m3018getBlack0d7_KjU();
                backgroundWithGlyph = LightTheme.highAlphaBg;
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Default);
            }

            @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors.LightTheme, com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
            /* renamed from: getBackgroundWithGlyph-0d7_KjU */
            public long mo6784getBackgroundWithGlyph0d7_KjU() {
                return backgroundWithGlyph;
            }

            @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors.LightTheme, com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
            /* renamed from: getFill-0d7_KjU */
            public long mo6785getFill0d7_KjU() {
                return fill;
            }

            @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors.LightTheme, com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
            /* renamed from: getGlyph-0d7_KjU */
            public long mo6786getGlyph0d7_KjU() {
                return glyph;
            }

            public final int hashCode() {
                return -1420383223;
            }

            public String toString() {
                return "Default";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Error extends LightTheme {
            public static final Error INSTANCE = new Error();
            public static final long fill = ColorKt.Color(4294905345L);

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Error);
            }

            @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors.LightTheme, com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
            /* renamed from: getFill-0d7_KjU */
            public long mo6785getFill0d7_KjU() {
                return fill;
            }

            public final int hashCode() {
                return 567441872;
            }

            public String toString() {
                return "Error";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class PowerSave extends LightTheme {
            public static final PowerSave INSTANCE = new PowerSave();
            public static final long fill = ColorKt.Color(4294953239L);

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof PowerSave);
            }

            @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors.LightTheme, com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
            /* renamed from: getFill-0d7_KjU */
            public long mo6785getFill0d7_KjU() {
                return fill;
            }

            public final int hashCode() {
                return -1136379926;
            }

            public String toString() {
                return "PowerSave";
            }
        }

        static {
            Color.Companion companion = Color.Companion;
            long jM3018getBlack0d7_KjU = companion.m3018getBlack0d7_KjU();
            lowAlphaBg = ColorKt.Color(Color.m3002getRedimpl(jM3018getBlack0d7_KjU), Color.m3001getGreenimpl(jM3018getBlack0d7_KjU), Color.m2999getBlueimpl(jM3018getBlack0d7_KjU), 0.2f, Color.m3000getColorSpaceimpl(jM3018getBlack0d7_KjU));
            long jM3018getBlack0d7_KjU2 = companion.m3018getBlack0d7_KjU();
            highAlphaBg = ColorKt.Color(Color.m3002getRedimpl(jM3018getBlack0d7_KjU2), Color.m3001getGreenimpl(jM3018getBlack0d7_KjU2), Color.m2999getBlueimpl(jM3018getBlack0d7_KjU2), 0.55f, Color.m3000getColorSpaceimpl(jM3018getBlack0d7_KjU2));
        }

        public LightTheme() {
            Color.Companion companion = Color.Companion;
            this.attribution = companion.m3018getBlack0d7_KjU();
            long jM3018getBlack0d7_KjU = companion.m3018getBlack0d7_KjU();
            this.glyph = ColorKt.Color(Color.m3002getRedimpl(jM3018getBlack0d7_KjU), Color.m3001getGreenimpl(jM3018getBlack0d7_KjU), Color.m2999getBlueimpl(jM3018getBlack0d7_KjU), 0.75f, Color.m3000getColorSpaceimpl(jM3018getBlack0d7_KjU));
            long j = lowAlphaBg;
            this.backgroundOnly = j;
            this.backgroundWithGlyph = j;
        }

        @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
        /* renamed from: getAttribution-0d7_KjU */
        public long mo6782getAttribution0d7_KjU() {
            return this.attribution;
        }

        @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
        /* renamed from: getBackgroundOnly-0d7_KjU */
        public long mo6783getBackgroundOnly0d7_KjU() {
            return this.backgroundOnly;
        }

        @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
        /* renamed from: getBackgroundWithGlyph-0d7_KjU */
        public long mo6784getBackgroundWithGlyph0d7_KjU() {
            return this.backgroundWithGlyph;
        }

        @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
        /* renamed from: getFill-0d7_KjU */
        public abstract /* synthetic */ long mo6785getFill0d7_KjU();

        @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
        /* renamed from: getGlyph-0d7_KjU */
        public long mo6786getGlyph0d7_KjU() {
            return this.glyph;
        }
    }

    /* renamed from: getAttribution-0d7_KjU, reason: not valid java name */
    long mo6782getAttribution0d7_KjU();

    /* renamed from: getBackgroundOnly-0d7_KjU, reason: not valid java name */
    long mo6783getBackgroundOnly0d7_KjU();

    /* renamed from: getBackgroundWithGlyph-0d7_KjU, reason: not valid java name */
    long mo6784getBackgroundWithGlyph0d7_KjU();

    /* renamed from: getFill-0d7_KjU, reason: not valid java name */
    long mo6785getFill0d7_KjU();

    /* renamed from: getGlyph-0d7_KjU, reason: not valid java name */
    long mo6786getGlyph0d7_KjU();
}
