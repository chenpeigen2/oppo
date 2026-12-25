package com.google.ux.material.libmonet.dynamiccolor;

import com.google.ux.material.libmonet.dynamiccolor.ColorSpec;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class ColorSpecs {
    public static final ColorSpec2021 SPEC_2021 = new ColorSpec2021();
    public static final ColorSpec2025 SPEC_2025 = new ColorSpec2025();
    public static final ColorSpec2026 SPEC_2026 = new ColorSpec2026();

    public static final ColorSpec2021 get(ColorSpec.SpecVersion specVersion) {
        int iOrdinal = specVersion.ordinal();
        return iOrdinal != 1 ? iOrdinal != 2 ? SPEC_2021 : SPEC_2026 : SPEC_2025;
    }

    public static final ColorSpec get() {
        return get(ColorSpec.SpecVersion.SPEC_2021);
    }
}
