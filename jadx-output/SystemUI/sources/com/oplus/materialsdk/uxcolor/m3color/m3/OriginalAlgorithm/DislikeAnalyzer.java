package com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class DislikeAnalyzer {
    public static Hct fixIfDisliked(Hct hct) {
        return (((((double) Math.round(hct.getHue())) > 90.0d ? 1 : (((double) Math.round(hct.getHue())) == 90.0d ? 0 : -1)) >= 0 && (((double) Math.round(hct.getHue())) > 111.0d ? 1 : (((double) Math.round(hct.getHue())) == 111.0d ? 0 : -1)) <= 0) && ((((double) Math.round(hct.getChroma())) > 16.0d ? 1 : (((double) Math.round(hct.getChroma())) == 16.0d ? 0 : -1)) > 0) && (((double) Math.round(hct.getTone())) < 65.0d)) ? Hct.from(hct.getHue(), hct.getChroma(), 70.0d) : hct;
    }
}
