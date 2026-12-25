package com.google.ux.material.libmonet.dynamiccolor;

import com.google.ux.material.libmonet.hct.Hct;
import com.google.ux.material.libmonet.palettes.TonalPalette;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface ColorSpec {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SpecVersion {
        public static final /* synthetic */ SpecVersion[] $VALUES;
        public static final SpecVersion SPEC_2021;
        public static final SpecVersion SPEC_2025;
        public static final SpecVersion SPEC_2026;

        static {
            SpecVersion specVersion = new SpecVersion("SPEC_2021", 0);
            SPEC_2021 = specVersion;
            SpecVersion specVersion2 = new SpecVersion("SPEC_2025", 1);
            SPEC_2025 = specVersion2;
            SpecVersion specVersion3 = new SpecVersion("SPEC_2026", 2);
            SPEC_2026 = specVersion3;
            $VALUES = new SpecVersion[]{specVersion, specVersion2, specVersion3};
        }

        public static SpecVersion valueOf(String str) {
            return (SpecVersion) Enum.valueOf(SpecVersion.class, str);
        }

        public static SpecVersion[] values() {
            return (SpecVersion[]) $VALUES.clone();
        }
    }

    Optional getErrorPalette(Variant variant, Hct hct, boolean z, double d);

    Hct getHct(DynamicScheme dynamicScheme, DynamicColor dynamicColor);

    TonalPalette getNeutralPalette(Variant variant, Hct hct, boolean z, double d);

    TonalPalette getNeutralVariantPalette(Variant variant, Hct hct, boolean z, double d);

    TonalPalette getPrimaryPalette(Variant variant, Hct hct, boolean z, double d);

    TonalPalette getSecondaryPalette(Variant variant, Hct hct, boolean z, double d);

    TonalPalette getTertiaryPalette(Variant variant, Hct hct, boolean z, double d);

    double getTone(DynamicScheme dynamicScheme, DynamicColor dynamicColor);
}
