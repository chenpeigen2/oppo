package com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm;

import com.google.ux.material.libmonet.temperature.TemperatureCache$$ExternalSyntheticLambda1;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TemperatureCache {
    public final Hct input;
    public Hct precomputedComplement;
    public List precomputedHctsByHue;
    public List precomputedHctsByTemp;
    public Map precomputedTempsByHct;

    public TemperatureCache(Hct hct) {
        this.input = hct;
    }

    private Hct getColdest() {
        return getHctsByTemp().get(0);
    }

    private List<Hct> getHctsByHue() {
        List<Hct> list = this.precomputedHctsByHue;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (double d = 0.0d; d <= 360.0d; d += 1.0d) {
            Hct hct = this.input;
            arrayList.add(Hct.from(d, hct.getChroma(), hct.getTone()));
        }
        List<Hct> listUnmodifiableList = Collections.unmodifiableList(arrayList);
        this.precomputedHctsByHue = listUnmodifiableList;
        return listUnmodifiableList;
    }

    private List<Hct> getHctsByTemp() {
        List<Hct> list = this.precomputedHctsByTemp;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList(getHctsByHue());
        arrayList.add(this.input);
        TemperatureCache$$ExternalSyntheticLambda0 temperatureCache$$ExternalSyntheticLambda0 = new TemperatureCache$$ExternalSyntheticLambda0();
        temperatureCache$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Collections.sort(arrayList, Comparator.comparing(temperatureCache$$ExternalSyntheticLambda0, new TemperatureCache$$ExternalSyntheticLambda1()));
        this.precomputedHctsByTemp = arrayList;
        return arrayList;
    }

    private Map<Hct, Double> getTempsByHct() {
        Map<Hct, Double> map = this.precomputedTempsByHct;
        if (map != null) {
            return map;
        }
        ArrayList arrayList = new ArrayList(getHctsByHue());
        arrayList.add(this.input);
        HashMap map2 = new HashMap();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Hct hct = (Hct) obj;
            double[] dArrLabFromArgb = ColorUtils.labFromArgb(hct.argb);
            double dSanitizeDegreesDouble = MathUtils.sanitizeDegreesDouble(Math.toDegrees(Math.atan2(dArrLabFromArgb[2], dArrLabFromArgb[1])));
            map2.put(hct, Double.valueOf((Math.cos(Math.toRadians(MathUtils.sanitizeDegreesDouble(dSanitizeDegreesDouble - 50.0d))) * (Math.pow(Math.hypot(dArrLabFromArgb[1], dArrLabFromArgb[2]), 1.07d) * 0.02d)) - 0.5d));
        }
        this.precomputedTempsByHct = map2;
        return map2;
    }

    private Hct getWarmest() {
        return getHctsByTemp().get(getHctsByTemp().size() - 1);
    }

    public final List getAnalogousColors(int i, int i2) {
        Hct hct = this.input;
        int iRound = (int) Math.round(hct.getHue());
        Hct hct2 = getHctsByHue().get(iRound);
        double relativeTemperature = getRelativeTemperature(hct2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(hct2);
        int i3 = 0;
        double dAbs = 0.0d;
        while (i3 < 360) {
            int i4 = (iRound + i3) % 360;
            if (i4 < 0) {
                i4 += 360;
            }
            double relativeTemperature2 = getRelativeTemperature(getHctsByHue().get(i4));
            dAbs += Math.abs(relativeTemperature2 - relativeTemperature);
            i3++;
            relativeTemperature = relativeTemperature2;
        }
        double d = dAbs / i2;
        double relativeTemperature3 = getRelativeTemperature(hct2);
        double dAbs2 = 0.0d;
        int i5 = 1;
        while (true) {
            if (arrayList.size() >= i2) {
                break;
            }
            int i6 = (iRound + i5) % 360;
            if (i6 < 0) {
                i6 += 360;
            }
            Hct hct3 = getHctsByHue().get(i6);
            double relativeTemperature4 = getRelativeTemperature(hct3);
            dAbs2 += Math.abs(relativeTemperature4 - relativeTemperature3);
            boolean z = dAbs2 >= ((double) arrayList.size()) * d;
            int i7 = 1;
            while (z && arrayList.size() < i2) {
                arrayList.add(hct3);
                int i8 = iRound;
                z = dAbs2 >= ((double) (arrayList.size() + i7)) * d;
                i7++;
                iRound = i8;
            }
            int i9 = iRound;
            i5++;
            if (i5 > 360) {
                while (arrayList.size() < i2) {
                    arrayList.add(hct3);
                }
            } else {
                iRound = i9;
                relativeTemperature3 = relativeTemperature4;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(hct);
        int iFloor = (int) Math.floor((i - 1.0d) / 2.0d);
        for (int i10 = 1; i10 < iFloor + 1; i10++) {
            int size = 0 - i10;
            while (size < 0) {
                size += arrayList.size();
            }
            if (size >= arrayList.size()) {
                size %= arrayList.size();
            }
            arrayList2.add(0, (Hct) arrayList.get(size));
        }
        int i11 = i - iFloor;
        for (int i12 = 1; i12 < i11; i12++) {
            int size2 = i12;
            while (size2 < 0) {
                size2 += arrayList.size();
            }
            if (size2 >= arrayList.size()) {
                size2 %= arrayList.size();
            }
            arrayList2.add((Hct) arrayList.get(size2));
        }
        return arrayList2;
    }

    public Hct getComplement() {
        double d;
        Hct hct = this.precomputedComplement;
        if (hct != null) {
            return hct;
        }
        double hue = getColdest().getHue();
        double dDoubleValue = getTempsByHct().get(getColdest()).doubleValue();
        double hue2 = getWarmest().getHue();
        double dDoubleValue2 = getTempsByHct().get(getWarmest()).doubleValue() - dDoubleValue;
        Hct hct2 = this.input;
        double hue3 = hct2.getHue();
        boolean z = false;
        if (hue >= hue2 ? hue <= hue3 || hue3 <= hue2 : hue <= hue3 && hue3 <= hue2) {
            z = true;
        }
        double d2 = z ? hue2 : hue;
        if (!z) {
            hue = hue2;
        }
        Hct hct3 = getHctsByHue().get((int) Math.round(hct2.getHue()));
        double d3 = 1.0d;
        double relativeTemperature = 1.0d - getRelativeTemperature(hct2);
        double d4 = 1000.0d;
        double d5 = 0.0d;
        while (d5 <= 360.0d) {
            double dSanitizeDegreesDouble = MathUtils.sanitizeDegreesDouble((d3 * d5) + d2);
            if (d2 >= hue ? d2 <= dSanitizeDegreesDouble || dSanitizeDegreesDouble <= hue : d2 <= dSanitizeDegreesDouble && dSanitizeDegreesDouble <= hue) {
                d = d3;
                Hct hct4 = getHctsByHue().get((int) Math.round(dSanitizeDegreesDouble));
                double dAbs = Math.abs(relativeTemperature - ((getTempsByHct().get(hct4).doubleValue() - dDoubleValue) / dDoubleValue2));
                if (dAbs < d4) {
                    hct3 = hct4;
                    d4 = dAbs;
                }
            } else {
                d = d3;
            }
            d5 += d;
            d3 = d;
        }
        this.precomputedComplement = hct3;
        return hct3;
    }

    public final double getRelativeTemperature(Hct hct) {
        double dDoubleValue = getTempsByHct().get(getWarmest()).doubleValue() - getTempsByHct().get(getColdest()).doubleValue();
        double dDoubleValue2 = getTempsByHct().get(hct).doubleValue() - getTempsByHct().get(getColdest()).doubleValue();
        if (dDoubleValue == 0.0d) {
            return 0.5d;
        }
        return dDoubleValue2 / dDoubleValue;
    }

    public List<Hct> getAnalogousColors() {
        return getAnalogousColors(5, 12);
    }
}
