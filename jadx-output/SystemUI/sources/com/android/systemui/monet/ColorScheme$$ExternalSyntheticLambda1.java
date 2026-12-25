package com.android.systemui.monet;

import android.graphics.Color;
import com.google.ux.material.libmonet.hct.Hct;
import java.util.Map;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ColorScheme$$ExternalSyntheticLambda1 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ColorScheme$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return (Integer) ((Map.Entry) obj).getKey();
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                Hct hct = new Hct(iIntValue);
                return "H".concat(String.format("%4s", Long.valueOf(Math.round(hct.getHue())))) + "C".concat(String.format("%4s", Long.valueOf(Math.round(hct.getChroma())))) + "T".concat(String.format("%4s", Long.valueOf(Math.round(hct.getTone())))) + " = #" + Integer.toHexString(iIntValue & 16777215).toUpperCase();
            case 2:
                return new Hct(((Integer) obj).intValue());
            case 3:
                return (Hct) ((Map.Entry) obj).getValue();
            case 4:
                return Integer.valueOf(((Color) obj).toArgb());
            default:
                return new Hct(((Integer) ((Map.Entry) obj).getKey()).intValue());
        }
    }
}
