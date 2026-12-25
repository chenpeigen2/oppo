package com.android.systemui.monet;

import android.app.WallpaperColors;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.graphics.ColorUtils;
import com.google.ux.material.libmonet.dynamiccolor.DynamicScheme;
import com.google.ux.material.libmonet.hct.Hct;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ColorScheme {
    public final TonalPalette mAccent1;
    public final TonalPalette mAccent2;
    public final TonalPalette mAccent3;
    public final TonalPalette mError;
    public final boolean mIsDark;
    public final DynamicScheme mMaterialScheme;
    public final TonalPalette mNeutral1;
    public final TonalPalette mNeutral2;
    public final List mProposedSeedHcts;
    public final List mSeeds;
    public final int mStyle;

    /* JADX WARN: Removed duplicated region for block: B:13:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0130  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ColorScheme(java.util.List r31, boolean r32, int r33, double r34) {
        /*
            Method dump skipped, instructions count: 1598
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.monet.ColorScheme.<init>(java.util.List, boolean, int, double):void");
    }

    public static List getSeedColors(WallpaperColors wallpaperColors, boolean z) {
        Map map;
        double dSum = wallpaperColors.getAllColors().values().stream().mapToInt(new ColorScheme$$ExternalSyntheticLambda0()).sum();
        int i = 4;
        if (dSum == 0.0d) {
            Stream streamDistinct = wallpaperColors.getMainColors().stream().map(new ColorScheme$$ExternalSyntheticLambda1(i)).distinct();
            ColorScheme$$ExternalSyntheticLambda6 colorScheme$$ExternalSyntheticLambda6 = new ColorScheme$$ExternalSyntheticLambda6();
            colorScheme$$ExternalSyntheticLambda6.f$0 = z;
            VarHandle.storeStoreFence();
            List list = (List) streamDistinct.filter(colorScheme$$ExternalSyntheticLambda6).collect(Collectors.toList());
            return list.isEmpty() ? List.of(-14979341) : list;
        }
        Stream stream = wallpaperColors.getAllColors().entrySet().stream();
        int i2 = 0;
        ColorScheme$$ExternalSyntheticLambda1 colorScheme$$ExternalSyntheticLambda1 = new ColorScheme$$ExternalSyntheticLambda1(i2);
        ColorScheme$$ExternalSyntheticLambda7 colorScheme$$ExternalSyntheticLambda7 = new ColorScheme$$ExternalSyntheticLambda7();
        colorScheme$$ExternalSyntheticLambda7.f$0 = dSum;
        VarHandle.storeStoreFence();
        Map map2 = (Map) stream.collect(Collectors.toMap(colorScheme$$ExternalSyntheticLambda1, colorScheme$$ExternalSyntheticLambda7));
        Map map3 = (Map) wallpaperColors.getAllColors().entrySet().stream().collect(Collectors.toMap(new ColorScheme$$ExternalSyntheticLambda1(i2), new ColorScheme$$ExternalSyntheticLambda1(5)));
        ArrayList arrayList = new ArrayList(Collections.nCopies(360, Double.valueOf(0.0d)));
        for (Map.Entry entry : map2.entrySet()) {
            double dDoubleValue = ((Double) entry.getValue()).doubleValue();
            Hct hct = (Hct) map3.get(entry.getKey());
            int iRound = ((int) Math.round(hct.getHue())) % 360;
            if (!z || hct.getChroma() > 5.0d) {
                arrayList.set(iRound, Double.valueOf(((Double) arrayList.get(iRound)).doubleValue() + dDoubleValue));
            }
        }
        Stream stream2 = wallpaperColors.getAllColors().entrySet().stream();
        ColorScheme$$ExternalSyntheticLambda1 colorScheme$$ExternalSyntheticLambda12 = new ColorScheme$$ExternalSyntheticLambda1(i2);
        ColorScheme$$ExternalSyntheticLambda9 colorScheme$$ExternalSyntheticLambda9 = new ColorScheme$$ExternalSyntheticLambda9();
        colorScheme$$ExternalSyntheticLambda9.f$0 = map3;
        colorScheme$$ExternalSyntheticLambda9.f$1 = arrayList;
        VarHandle.storeStoreFence();
        Map map4 = (Map) stream2.collect(Collectors.toMap(colorScheme$$ExternalSyntheticLambda12, colorScheme$$ExternalSyntheticLambda9));
        if (z) {
            Stream stream3 = map3.entrySet().stream();
            ColorScheme$$ExternalSyntheticLambda10 colorScheme$$ExternalSyntheticLambda10 = new ColorScheme$$ExternalSyntheticLambda10();
            colorScheme$$ExternalSyntheticLambda10.f$0 = map4;
            VarHandle.storeStoreFence();
            map = (Map) stream3.filter(colorScheme$$ExternalSyntheticLambda10).collect(Collectors.toMap(new ColorScheme$$ExternalSyntheticLambda1(i2), new ColorScheme$$ExternalSyntheticLambda1(3)));
        } else {
            map = map3;
        }
        Stream stream4 = map.entrySet().stream();
        ColorScheme$$ExternalSyntheticLambda3 colorScheme$$ExternalSyntheticLambda3 = new ColorScheme$$ExternalSyntheticLambda3();
        colorScheme$$ExternalSyntheticLambda3.f$0 = map4;
        VarHandle.storeStoreFence();
        List list2 = (List) stream4.map(colorScheme$$ExternalSyntheticLambda3).sorted(Map.Entry.comparingByValue().reversed()).collect(Collectors.toList());
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 90; i3 >= 15; i3--) {
            arrayList2.clear();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                Integer num = (Integer) ((Map.Entry) it.next()).getKey();
                int iIntValue = num.intValue();
                Stream stream5 = arrayList2.stream();
                ColorScheme$$ExternalSyntheticLambda4 colorScheme$$ExternalSyntheticLambda4 = new ColorScheme$$ExternalSyntheticLambda4();
                colorScheme$$ExternalSyntheticLambda4.f$0 = map3;
                colorScheme$$ExternalSyntheticLambda4.f$1 = iIntValue;
                colorScheme$$ExternalSyntheticLambda4.f$2 = i3;
                VarHandle.storeStoreFence();
                if (!stream5.anyMatch(colorScheme$$ExternalSyntheticLambda4)) {
                    arrayList2.add(num);
                    if (arrayList2.size() >= 4) {
                        break;
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                break;
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(-14979341);
        }
        return arrayList2;
    }

    public static String humanReadable(String str, List list) {
        StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, OplusKeyguardSimInputViewController.LINE_BREAKS);
        sbM16m.append((String) list.stream().map(new ColorScheme$$ExternalSyntheticLambda1(1)).collect(Collectors.joining(OplusKeyguardSimInputViewController.LINE_BREAKS)));
        return sbM16m.toString();
    }

    public TonalPalette getAccent1() {
        return this.mAccent1;
    }

    public TonalPalette getAccent2() {
        return this.mAccent2;
    }

    public TonalPalette getAccent3() {
        return this.mAccent3;
    }

    public int getAccentColor() {
        boolean z = this.mIsDark;
        TonalPalette tonalPalette = this.mAccent1;
        return ColorUtils.setAlphaComponent(z ? tonalPalette.getS100() : tonalPalette.getS500(), 255);
    }

    public int getBackgroundColor() {
        boolean z = this.mIsDark;
        TonalPalette tonalPalette = this.mNeutral1;
        return ColorUtils.setAlphaComponent(z ? tonalPalette.getS700() : tonalPalette.getS10(), 255);
    }

    public TonalPalette getError() {
        return this.mError;
    }

    public DynamicScheme getMaterialScheme() {
        return this.mMaterialScheme;
    }

    public TonalPalette getNeutral1() {
        return this.mNeutral1;
    }

    public TonalPalette getNeutral2() {
        return this.mNeutral2;
    }

    public int getSeed() {
        return ((Integer) this.mSeeds.getFirst()).intValue();
    }

    public double getSeedTone() {
        return 1000.0d - (((Hct) this.mProposedSeedHcts.getFirst()).getTone() * 10.0d);
    }

    public List<Integer> getSeeds() {
        return this.mSeeds;
    }

    public int getStyle() {
        return this.mStyle;
    }

    public final String toString() {
        return "ColorScheme {\n  seed colors: " + ((String) this.mSeeds.stream().map(new ColorScheme$$ExternalSyntheticLambda1(1)).collect(Collectors.joining(", "))) + "\n  style: " + this.mStyle + "\n  palettes: \n  " + humanReadable("PRIMARY", this.mAccent1.allShades) + "\n  " + humanReadable("SECONDARY", this.mAccent2.allShades) + "\n  " + humanReadable("TERTIARY", this.mAccent3.allShades) + "\n  " + humanReadable("NEUTRAL", this.mNeutral1.allShades) + "\n  " + humanReadable("NEUTRAL VARIANT", this.mNeutral2.allShades) + "\n}";
    }

    public ColorScheme(int i, boolean z, int i2, double d) {
        this(List.of(Integer.valueOf(i)), z, i2, d);
    }

    public ColorScheme(WallpaperColors wallpaperColors, boolean z, int i) {
        this(getSeedColors(wallpaperColors, i != 6), z, i, 0.0d);
    }
}
