package com.google.ux.material.libmonet.dynamiccolor;

import android.annotation.NonNull;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.systemui.monet.CustomDynamicColors$$ExternalSyntheticOutline0;
import com.android.wm.shell.RootDisplayAreaOrganizer$$ExternalSyntheticBUOutline0;
import com.google.ux.material.libmonet.dynamiccolor.ColorSpec;
import com.google.ux.material.libmonet.hct.Hct;
import com.google.ux.material.libmonet.palettes.TonalPalette;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.function.Function;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DynamicColor {
    public final Function background;
    public final Function chromaMultiplier;
    public final Function contrastCurve;
    public final HashMap hctCache = new HashMap();
    public final boolean isBackground;
    public final String name;
    public final Function opacity;
    public final Function palette;
    public final Function secondBackground;
    public final Function tone;
    public final Function toneDeltaPair;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public Function background;
        public Function chromaMultiplier;
        public Function contrastCurve;
        public boolean isBackground;
        public String name;
        public Function opacity;
        public Function palette;
        public Function secondBackground;
        public Function tone;
        public Function toneDeltaPair;

        public final DynamicColor build() {
            Function function = this.background;
            if (function == null && this.secondBackground != null) {
                Path$$ExternalSyntheticBUOutline0.m(DebugInfo$$ExternalSyntheticOutline0.m(new StringBuilder("Color "), this.name, " has secondBackground defined, but background is not defined."));
                return null;
            }
            if (function == null && this.contrastCurve != null) {
                Path$$ExternalSyntheticBUOutline0.m(DebugInfo$$ExternalSyntheticOutline0.m(new StringBuilder("Color "), this.name, " has contrastCurve defined, but background is not defined."));
                return null;
            }
            if (function != null && this.contrastCurve == null) {
                Path$$ExternalSyntheticBUOutline0.m(DebugInfo$$ExternalSyntheticOutline0.m(new StringBuilder("Color "), this.name, " has background defined, but contrastCurve is not defined."));
                return null;
            }
            String str = this.name;
            Function function2 = this.palette;
            Function function3 = this.tone;
            Function dynamicColor$$ExternalSyntheticLambda0 = function3;
            if (function3 == null) {
                if (function == null) {
                    dynamicColor$$ExternalSyntheticLambda0 = new DynamicColor$$ExternalSyntheticLambda0(0);
                } else {
                    DynamicColor$$ExternalSyntheticLambda1 dynamicColor$$ExternalSyntheticLambda1 = new DynamicColor$$ExternalSyntheticLambda1();
                    dynamicColor$$ExternalSyntheticLambda1.f$0 = function;
                    VarHandle.storeStoreFence();
                    dynamicColor$$ExternalSyntheticLambda0 = dynamicColor$$ExternalSyntheticLambda1;
                }
            }
            return new DynamicColor(str, function2, dynamicColor$$ExternalSyntheticLambda0, this.isBackground, this.chromaMultiplier, function, this.secondBackground, this.contrastCurve, this.toneDeltaPair, this.opacity);
        }

        public final Builder extendSpecVersion(ColorSpec.SpecVersion specVersion, DynamicColor dynamicColor) {
            String str = this.name;
            String str2 = dynamicColor.name;
            boolean z = dynamicColor.isBackground;
            if (!str.equals(str2)) {
                StringBuilder sb = new StringBuilder("Attempting to extend color ");
                ConstraintWidget$$ExternalSyntheticOutline0.m(sb, this.name, " with color ", str2, " of different name for spec version ");
                RootDisplayAreaOrganizer$$ExternalSyntheticBUOutline0.m(sb, specVersion, ".");
                return null;
            }
            boolean z2 = this.isBackground;
            String str3 = this.name;
            if (z2 != z) {
                StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("Attempting to extend color ", str3, " as a ");
                ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, this.isBackground ? "background" : "foreground", " with color ", str2, " as a ");
                sbM.append(z ? "background" : "foreground");
                sbM.append(" for spec version ");
                sbM.append(specVersion);
                sbM.append(".");
                throw new IllegalArgumentException(sbM.toString());
            }
            Builder isBackground = CustomDynamicColors$$ExternalSyntheticOutline0.m(str3).setIsBackground(this.isBackground);
            DynamicColor$Builder$$ExternalSyntheticLambda0 dynamicColor$Builder$$ExternalSyntheticLambda0 = new DynamicColor$Builder$$ExternalSyntheticLambda0(0);
            dynamicColor$Builder$$ExternalSyntheticLambda0.f$0 = this;
            dynamicColor$Builder$$ExternalSyntheticLambda0.f$1 = specVersion;
            dynamicColor$Builder$$ExternalSyntheticLambda0.f$2 = dynamicColor;
            VarHandle.storeStoreFence();
            Builder palette = isBackground.setPalette(dynamicColor$Builder$$ExternalSyntheticLambda0);
            DynamicColor$Builder$$ExternalSyntheticLambda0 dynamicColor$Builder$$ExternalSyntheticLambda02 = new DynamicColor$Builder$$ExternalSyntheticLambda0(1);
            dynamicColor$Builder$$ExternalSyntheticLambda02.f$0 = this;
            dynamicColor$Builder$$ExternalSyntheticLambda02.f$1 = specVersion;
            dynamicColor$Builder$$ExternalSyntheticLambda02.f$2 = dynamicColor;
            VarHandle.storeStoreFence();
            Builder tone = palette.setTone(dynamicColor$Builder$$ExternalSyntheticLambda02);
            DynamicColor$Builder$$ExternalSyntheticLambda0 dynamicColor$Builder$$ExternalSyntheticLambda03 = new DynamicColor$Builder$$ExternalSyntheticLambda0(2);
            dynamicColor$Builder$$ExternalSyntheticLambda03.f$0 = this;
            dynamicColor$Builder$$ExternalSyntheticLambda03.f$1 = specVersion;
            dynamicColor$Builder$$ExternalSyntheticLambda03.f$2 = dynamicColor;
            VarHandle.storeStoreFence();
            Builder chromaMultiplier = tone.setChromaMultiplier(dynamicColor$Builder$$ExternalSyntheticLambda03);
            DynamicColor$Builder$$ExternalSyntheticLambda0 dynamicColor$Builder$$ExternalSyntheticLambda04 = new DynamicColor$Builder$$ExternalSyntheticLambda0(3);
            dynamicColor$Builder$$ExternalSyntheticLambda04.f$0 = this;
            dynamicColor$Builder$$ExternalSyntheticLambda04.f$1 = specVersion;
            dynamicColor$Builder$$ExternalSyntheticLambda04.f$2 = dynamicColor;
            VarHandle.storeStoreFence();
            Builder background = chromaMultiplier.setBackground(dynamicColor$Builder$$ExternalSyntheticLambda04);
            DynamicColor$Builder$$ExternalSyntheticLambda0 dynamicColor$Builder$$ExternalSyntheticLambda05 = new DynamicColor$Builder$$ExternalSyntheticLambda0(4);
            dynamicColor$Builder$$ExternalSyntheticLambda05.f$0 = this;
            dynamicColor$Builder$$ExternalSyntheticLambda05.f$1 = specVersion;
            dynamicColor$Builder$$ExternalSyntheticLambda05.f$2 = dynamicColor;
            VarHandle.storeStoreFence();
            Builder secondBackground = background.setSecondBackground(dynamicColor$Builder$$ExternalSyntheticLambda05);
            DynamicColor$Builder$$ExternalSyntheticLambda0 dynamicColor$Builder$$ExternalSyntheticLambda06 = new DynamicColor$Builder$$ExternalSyntheticLambda0(5);
            dynamicColor$Builder$$ExternalSyntheticLambda06.f$0 = this;
            dynamicColor$Builder$$ExternalSyntheticLambda06.f$1 = specVersion;
            dynamicColor$Builder$$ExternalSyntheticLambda06.f$2 = dynamicColor;
            VarHandle.storeStoreFence();
            Builder contrastCurve = secondBackground.setContrastCurve(dynamicColor$Builder$$ExternalSyntheticLambda06);
            DynamicColor$Builder$$ExternalSyntheticLambda0 dynamicColor$Builder$$ExternalSyntheticLambda07 = new DynamicColor$Builder$$ExternalSyntheticLambda0(6);
            dynamicColor$Builder$$ExternalSyntheticLambda07.f$0 = this;
            dynamicColor$Builder$$ExternalSyntheticLambda07.f$1 = specVersion;
            dynamicColor$Builder$$ExternalSyntheticLambda07.f$2 = dynamicColor;
            VarHandle.storeStoreFence();
            Builder toneDeltaPair = contrastCurve.setToneDeltaPair(dynamicColor$Builder$$ExternalSyntheticLambda07);
            DynamicColor$Builder$$ExternalSyntheticLambda0 dynamicColor$Builder$$ExternalSyntheticLambda08 = new DynamicColor$Builder$$ExternalSyntheticLambda0(7);
            dynamicColor$Builder$$ExternalSyntheticLambda08.f$0 = this;
            dynamicColor$Builder$$ExternalSyntheticLambda08.f$1 = specVersion;
            dynamicColor$Builder$$ExternalSyntheticLambda08.f$2 = dynamicColor;
            VarHandle.storeStoreFence();
            return toneDeltaPair.setOpacity(dynamicColor$Builder$$ExternalSyntheticLambda08);
        }

        public Builder setBackground(@NonNull Function<DynamicScheme, DynamicColor> function) {
            this.background = function;
            return this;
        }

        public Builder setChromaMultiplier(@NonNull Function<DynamicScheme, Double> function) {
            this.chromaMultiplier = function;
            return this;
        }

        public Builder setContrastCurve(@NonNull Function<DynamicScheme, ContrastCurve> function) {
            this.contrastCurve = function;
            return this;
        }

        public Builder setIsBackground(boolean z) {
            this.isBackground = z;
            return this;
        }

        public Builder setName(@NonNull String str) {
            this.name = str;
            return this;
        }

        public Builder setOpacity(@NonNull Function<DynamicScheme, Double> function) {
            this.opacity = function;
            return this;
        }

        public Builder setPalette(@NonNull Function<DynamicScheme, TonalPalette> function) {
            this.palette = function;
            return this;
        }

        public Builder setSecondBackground(@NonNull Function<DynamicScheme, DynamicColor> function) {
            this.secondBackground = function;
            return this;
        }

        public Builder setTone(@NonNull Function<DynamicScheme, Double> function) {
            this.tone = function;
            return this;
        }

        public Builder setToneDeltaPair(@NonNull Function<DynamicScheme, ToneDeltaPair> function) {
            this.toneDeltaPair = function;
            return this;
        }
    }

    public DynamicColor(String str, Function function, Function function2, boolean z, Function function3, Function function4, Function function5, Function function6, Function function7, Function function8) {
        this.name = str;
        this.palette = function;
        this.tone = function2;
        this.isBackground = z;
        this.chromaMultiplier = function3;
        this.background = function4;
        this.secondBackground = function5;
        this.contrastCurve = function6;
        this.toneDeltaPair = function7;
        this.opacity = function8;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0050 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0051 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static double foregroundTone(double r10, double r12) {
        /*
            double r0 = com.google.ux.material.libmonet.contrast.Contrast.lighter(r10, r12)
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 >= 0) goto Lc
            r0 = 4636737291354636288(0x4059000000000000, double:100.0)
        Lc:
            double r4 = com.google.ux.material.libmonet.contrast.Contrast.darker(r10, r12)
            double r2 = java.lang.Math.max(r2, r4)
            double r4 = com.google.ux.material.libmonet.contrast.Contrast.ratioOfTones(r0, r10)
            double r6 = com.google.ux.material.libmonet.contrast.Contrast.ratioOfTones(r2, r10)
            boolean r10 = tonePrefersLightForeground(r10)
            if (r10 == 0) goto L47
            double r10 = r4 - r6
            double r10 = java.lang.Math.abs(r10)
            r8 = 4591870180066957722(0x3fb999999999999a, double:0.1)
            int r10 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r10 >= 0) goto L3b
            int r10 = (r4 > r12 ? 1 : (r4 == r12 ? 0 : -1))
            if (r10 >= 0) goto L3b
            int r10 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
            if (r10 >= 0) goto L3b
            r10 = 1
            goto L3c
        L3b:
            r10 = 0
        L3c:
            int r11 = (r4 > r12 ? 1 : (r4 == r12 ? 0 : -1))
            if (r11 >= 0) goto L50
            int r11 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r11 >= 0) goto L50
            if (r10 == 0) goto L51
            goto L50
        L47:
            int r10 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
            if (r10 >= 0) goto L51
            int r10 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r10 < 0) goto L50
            goto L51
        L50:
            return r0
        L51:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ux.material.libmonet.dynamiccolor.DynamicColor.foregroundTone(double, double):double");
    }

    public static boolean tonePrefersLightForeground(double d) {
        return Math.round(d) < 60;
    }

    public final int getArgb(DynamicScheme dynamicScheme) {
        Hct hct = (Hct) this.hctCache.get(dynamicScheme);
        if (hct == null) {
            hct = ColorSpecs.get(dynamicScheme.specVersion).getHct(dynamicScheme, this);
            if (this.hctCache.size() > 4) {
                this.hctCache.clear();
            }
            this.hctCache.put(dynamicScheme, hct);
        }
        int i = hct.argb;
        Function function = this.opacity;
        if (function == null || function.apply(dynamicScheme) == null) {
            return i;
        }
        int iRound = (int) Math.round(((Double) this.opacity.apply(dynamicScheme)).doubleValue() * 255.0d);
        if (iRound < 0) {
            iRound = 0;
        } else if (iRound > 255) {
            iRound = 255;
        }
        return (iRound << 24) | (16777215 & i);
    }

    public final double getTone(DynamicScheme dynamicScheme) {
        return ColorSpecs.get(dynamicScheme.specVersion).getTone(dynamicScheme, this);
    }

    public final Builder toBuilder() {
        return new Builder().setName(this.name).setPalette(this.palette).setTone(this.tone).setIsBackground(this.isBackground).setChromaMultiplier(this.chromaMultiplier).setBackground(this.background).setSecondBackground(this.secondBackground).setContrastCurve(this.contrastCurve).setToneDeltaPair(this.toneDeltaPair).setOpacity(this.opacity);
    }
}
