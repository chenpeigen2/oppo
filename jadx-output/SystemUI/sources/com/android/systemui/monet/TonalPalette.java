package com.android.systemui.monet;

import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TonalPalette {
    public static final List SHADE_KEYS = Arrays.asList(0, 10, 50, 100, 200, 300, 400, 500, 600, 700, 800, 900, 1000);
    public final List allShades;
    public final com.google.ux.material.libmonet.palettes.TonalPalette mMaterialTonalPalette;

    public TonalPalette(com.google.ux.material.libmonet.palettes.TonalPalette tonalPalette) {
        this.mMaterialTonalPalette = tonalPalette;
        List list = SHADE_KEYS;
        Stream stream = list.stream();
        TonalPalette$$ExternalSyntheticLambda0 tonalPalette$$ExternalSyntheticLambda0 = new TonalPalette$$ExternalSyntheticLambda0(0);
        tonalPalette$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.allShades = (List) stream.map(tonalPalette$$ExternalSyntheticLambda0).collect(Collectors.toList());
        Stream stream2 = list.stream();
        TonalPalette$$ExternalSyntheticLambda1 tonalPalette$$ExternalSyntheticLambda1 = new TonalPalette$$ExternalSyntheticLambda1();
        TonalPalette$$ExternalSyntheticLambda0 tonalPalette$$ExternalSyntheticLambda02 = new TonalPalette$$ExternalSyntheticLambda0(1);
        tonalPalette$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
    }

    public int getS0() {
        return ((Integer) this.allShades.get(0)).intValue();
    }

    public int getS10() {
        return ((Integer) this.allShades.get(1)).intValue();
    }

    public int getS100() {
        return ((Integer) this.allShades.get(3)).intValue();
    }

    public int getS1000() {
        return ((Integer) this.allShades.get(12)).intValue();
    }

    public int getS200() {
        return ((Integer) this.allShades.get(4)).intValue();
    }

    public int getS300() {
        return ((Integer) this.allShades.get(5)).intValue();
    }

    public int getS400() {
        return ((Integer) this.allShades.get(6)).intValue();
    }

    public int getS50() {
        return ((Integer) this.allShades.get(2)).intValue();
    }

    public int getS500() {
        return ((Integer) this.allShades.get(7)).intValue();
    }

    public int getS600() {
        return ((Integer) this.allShades.get(8)).intValue();
    }

    public int getS700() {
        return ((Integer) this.allShades.get(9)).intValue();
    }

    public int getS800() {
        return ((Integer) this.allShades.get(10)).intValue();
    }

    public int getS900() {
        return ((Integer) this.allShades.get(11)).intValue();
    }
}
