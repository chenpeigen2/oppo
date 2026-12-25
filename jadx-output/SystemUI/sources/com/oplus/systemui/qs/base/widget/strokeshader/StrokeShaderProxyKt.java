package com.oplus.systemui.qs.base.widget.strokeshader;

import com.oplus.posteffect.params.GradientStrokeLineParams;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class StrokeShaderProxyKt {
    public static final GradientStrokeLineParams access$deepCopy(GradientStrokeLineParams gradientStrokeLineParams) {
        return new GradientStrokeLineParams(gradientStrokeLineParams.getStrokeLineColor(), gradientStrokeLineParams.getStrokeLineVerticalNearSolid(), gradientStrokeLineParams.getStrokeLineVerticalNearFade(), gradientStrokeLineParams.getStrokeLineVerticalFarSolid(), gradientStrokeLineParams.getStrokeLineVerticalFarFade(), gradientStrokeLineParams.getStrokeLineAlphaNear(), gradientStrokeLineParams.getStrokeLineAlphaFar(), gradientStrokeLineParams.getStrokeLineTransverseNearSolid(), gradientStrokeLineParams.getStrokeLineTransverseNearFade(), gradientStrokeLineParams.getStrokeLineTransverseFarSolid(), gradientStrokeLineParams.getStrokeLineTransverseFarFade(), gradientStrokeLineParams.getRatio(), gradientStrokeLineParams.getStrokeLinePow(), gradientStrokeLineParams.getStrokeLineMix());
    }
}
