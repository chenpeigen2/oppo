package com.android.personalcontext.ace.visualizer.templates.message;

import androidx.compose.ui.graphics.ColorKt;
import androidx.core.content.res.CamColor;
import androidx.core.content.res.CamUtils;
import androidx.core.content.res.ViewingConditions;
import androidx.core.graphics.ColorUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class MessageChipAnimationKt {
    /* JADX WARN: Removed duplicated region for block: B:39:0x0122  */
    /* renamed from: animatedActionBorder-SeorhPs, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.ui.Modifier m5312animatedActionBorderSeorhPs(androidx.compose.ui.Modifier r20, float r21, androidx.compose.ui.unit.Dp r22, float r23, androidx.compose.runtime.Composer r24, int r25, int r26) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.personalcontext.ace.visualizer.templates.message.MessageChipAnimationKt.m5312animatedActionBorderSeorhPs(androidx.compose.ui.Modifier, float, androidx.compose.ui.unit.Dp, float, androidx.compose.runtime.Composer, int, int):androidx.compose.ui.Modifier");
    }

    /* renamed from: boostChroma-8_81llA, reason: not valid java name */
    public static final long m5313boostChroma8_81llA(long j) {
        int iM3041toArgb8_81llA = ColorKt.m3041toArgb8_81llA(j);
        ThreadLocal threadLocal = ColorUtils.TEMP_ARRAY;
        float[] fArr = {0.0f, 0.0f, fLStarFromInt};
        CamColor.fromColorInViewingConditions(iM3041toArgb8_81llA, ViewingConditions.DEFAULT, null, fArr);
        float fLStarFromInt = CamUtils.lStarFromInt(iM3041toArgb8_81llA);
        return fArr[1] < 5.0f ? j : ColorKt.Color(CamColor.toColor(fArr[0], 70.0f, fLStarFromInt));
    }
}
