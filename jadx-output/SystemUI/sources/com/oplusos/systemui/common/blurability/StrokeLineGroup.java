package com.oplusos.systemui.common.blurability;

import com.oplus.posteffect.params.GradientStrokeLineParams;
import com.oplusos.systemui.common.olivelink.AndroidColor;
import com.oplusos.systemui.common.olivelink.Scalar;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class StrokeLineGroup extends OLiveLinkGroup {
    private final GradientStrokeLineParams gradientStrokeLineParams;
    private final Lazy olive$delegate;
    public final float strokeLineOverallAlpha;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class OliveFields {
        private final Scalar alpha;
        private final Scalar ratio;
        private final Scalar strokeLineAlphaFar;
        private final Scalar strokeLineAlphaNear;
        private final AndroidColor strokeLineColor;
        private final Scalar strokeLineMix;
        private final Scalar strokeLinePow;
        private final Scalar strokeLineTransverseFarFade;
        private final Scalar strokeLineTransverseFarSolid;
        private final Scalar strokeLineTransverseNearFade;
        private final Scalar strokeLineTransverseNearSolid;
        private final Scalar strokeLineVerticalFarFade;
        private final Scalar strokeLineVerticalFarSolid;
        private final Scalar strokeLineVerticalNearFade;
        private final Scalar strokeLineVerticalNearSolid;

        public OliveFields(StrokeLineGroup strokeLineGroup) {
            this.alpha = strokeLineGroup.scalar("00-" + strokeLineGroup.getGroupName() + ":描边整体alpha", Float.valueOf(strokeLineGroup.strokeLineOverallAlpha), "描边整体alpha");
            this.strokeLineColor = strokeLineGroup.color("01-" + strokeLineGroup.getGroupName() + ":strokeLineColor", strokeLineGroup.gradientStrokeLineParams.getStrokeLineColor(), "描边颜色");
            this.strokeLineVerticalNearSolid = strokeLineGroup.scalar("02-" + strokeLineGroup.getGroupName() + ":strokeLineVerticalNearSolid", Float.valueOf(strokeLineGroup.gradientStrokeLineParams.getStrokeLineVerticalNearSolid()), "纵向·顶部·实部描边粗细");
            this.strokeLineVerticalNearFade = strokeLineGroup.scalar("03-" + strokeLineGroup.getGroupName() + ":strokeLineVerticalNearFade", Float.valueOf(strokeLineGroup.gradientStrokeLineParams.getStrokeLineVerticalNearFade()), "纵向·顶部·虚部描边粗细");
            this.strokeLineVerticalFarSolid = strokeLineGroup.scalar("04-" + strokeLineGroup.getGroupName() + ":strokeLineVerticalFarSolid", Float.valueOf(strokeLineGroup.gradientStrokeLineParams.getStrokeLineVerticalFarSolid()), "纵向·底部·实部描边粗细");
            this.strokeLineVerticalFarFade = strokeLineGroup.scalar("05-" + strokeLineGroup.getGroupName() + ":strokeLineVerticalFarFade", Float.valueOf(strokeLineGroup.gradientStrokeLineParams.getStrokeLineVerticalFarFade()), "纵向·底部·虚部描边粗细");
            this.strokeLineAlphaNear = strokeLineGroup.scalar("06-" + strokeLineGroup.getGroupName() + ":strokeLineAlphaNear", Float.valueOf(strokeLineGroup.gradientStrokeLineParams.getStrokeLineAlphaNear()), "顶部描边Alpha");
            this.strokeLineAlphaFar = strokeLineGroup.scalar("07-" + strokeLineGroup.getGroupName() + ":strokeLineAlphaFar", Float.valueOf(strokeLineGroup.gradientStrokeLineParams.getStrokeLineAlphaFar()), "底部描边Alpha");
            this.strokeLineTransverseNearSolid = strokeLineGroup.scalar("08-" + strokeLineGroup.getGroupName() + ":strokeLineTransverseNearSolid", Float.valueOf(strokeLineGroup.gradientStrokeLineParams.getStrokeLineTransverseNearSolid()), "横向·顶部·实部描边长度占周长比例");
            this.strokeLineTransverseNearFade = strokeLineGroup.scalar("09-" + strokeLineGroup.getGroupName() + ":strokeLineTransverseNearFade", Float.valueOf(strokeLineGroup.gradientStrokeLineParams.getStrokeLineTransverseNearFade()), "横向·顶部·虚部描边长度占周长比例");
            this.strokeLineTransverseFarSolid = strokeLineGroup.scalar("10-" + strokeLineGroup.getGroupName() + ":strokeLineTransverseFarSolid", Float.valueOf(strokeLineGroup.gradientStrokeLineParams.getStrokeLineTransverseFarSolid()), "横向·底部·实部描边长度占周长比例");
            this.strokeLineTransverseFarFade = strokeLineGroup.scalar("11-" + strokeLineGroup.getGroupName() + ":strokeLineTransverseFarFade", Float.valueOf(strokeLineGroup.gradientStrokeLineParams.getStrokeLineTransverseFarFade()), "横向·底部·虚部描边长度占周长比例");
            this.ratio = strokeLineGroup.scalar("12-" + strokeLineGroup.getGroupName() + ":ratio", Float.valueOf(strokeLineGroup.gradientStrokeLineParams.getRatio()), "旋转角度");
            this.strokeLinePow = strokeLineGroup.scalar("13-" + strokeLineGroup.getGroupName() + ":strokeLinePow", Float.valueOf(strokeLineGroup.gradientStrokeLineParams.getStrokeLinePow()), "渐变Pow");
            this.strokeLineMix = strokeLineGroup.scalar("14-" + strokeLineGroup.getGroupName() + ":strokeLineMix", Float.valueOf(strokeLineGroup.gradientStrokeLineParams.getStrokeLineMix()), "渐变Mix");
        }

        public final Scalar getAlpha() {
            return this.alpha;
        }

        public final Scalar getRatio() {
            return this.ratio;
        }

        public final Scalar getStrokeLineAlphaFar() {
            return this.strokeLineAlphaFar;
        }

        public final Scalar getStrokeLineAlphaNear() {
            return this.strokeLineAlphaNear;
        }

        public final AndroidColor getStrokeLineColor() {
            return this.strokeLineColor;
        }

        public final Scalar getStrokeLineMix() {
            return this.strokeLineMix;
        }

        public final Scalar getStrokeLinePow() {
            return this.strokeLinePow;
        }

        public final Scalar getStrokeLineTransverseFarFade() {
            return this.strokeLineTransverseFarFade;
        }

        public final Scalar getStrokeLineTransverseFarSolid() {
            return this.strokeLineTransverseFarSolid;
        }

        public final Scalar getStrokeLineTransverseNearFade() {
            return this.strokeLineTransverseNearFade;
        }

        public final Scalar getStrokeLineTransverseNearSolid() {
            return this.strokeLineTransverseNearSolid;
        }

        public final Scalar getStrokeLineVerticalFarFade() {
            return this.strokeLineVerticalFarFade;
        }

        public final Scalar getStrokeLineVerticalFarSolid() {
            return this.strokeLineVerticalFarSolid;
        }

        public final Scalar getStrokeLineVerticalNearFade() {
            return this.strokeLineVerticalNearFade;
        }

        public final Scalar getStrokeLineVerticalNearSolid() {
            return this.strokeLineVerticalNearSolid;
        }
    }

    public StrokeLineGroup(String str, String str2, GradientStrokeLineParams gradientStrokeLineParams, float f, boolean z) {
        super(str, str2, z);
        this.gradientStrokeLineParams = gradientStrokeLineParams;
        this.strokeLineOverallAlpha = f;
        StrokeLineGroup$$ExternalSyntheticLambda0 strokeLineGroup$$ExternalSyntheticLambda0 = new StrokeLineGroup$$ExternalSyntheticLambda0();
        strokeLineGroup$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.olive$delegate = LazyKt__LazyJVMKt.lazy(strokeLineGroup$$ExternalSyntheticLambda0);
    }

    private final OliveFields getOlive() {
        return (OliveFields) this.olive$delegate.getValue();
    }

    public final GradientStrokeLineParams createStrokeLineParams() {
        float fResolveAlpha = resolveAlpha();
        GradientStrokeLineParams gradientStrokeLineParams = this.gradientStrokeLineParams;
        if (this.isDebug) {
            GradientStrokeLineParams gradientStrokeLineParamsCopy$default = GradientStrokeLineParams.copy$default(gradientStrokeLineParams, getOlive().getStrokeLineColor().get(), getOlive().getStrokeLineVerticalNearSolid().get().floatValue(), getOlive().getStrokeLineVerticalNearFade().get().floatValue(), getOlive().getStrokeLineVerticalFarSolid().get().floatValue(), getOlive().getStrokeLineVerticalFarFade().get().floatValue(), getOlive().getStrokeLineTransverseNearSolid().get().floatValue(), getOlive().getStrokeLineTransverseNearFade().get().floatValue(), getOlive().getStrokeLineTransverseFarSolid().get().floatValue(), getOlive().getStrokeLineTransverseFarFade().get().floatValue(), getOlive().getRatio().get().floatValue(), getOlive().getStrokeLinePow().get().floatValue(), getOlive().getStrokeLineMix().get().floatValue(), 96);
            gradientStrokeLineParamsCopy$default.setStrokeLineAlphaNear(getOlive().getStrokeLineAlphaNear().get().floatValue() * fResolveAlpha);
            gradientStrokeLineParamsCopy$default.setStrokeLineAlphaFar(getOlive().getStrokeLineAlphaFar().get().floatValue() * fResolveAlpha);
            return gradientStrokeLineParamsCopy$default;
        }
        GradientStrokeLineParams gradientStrokeLineParamsCopy$default2 = GradientStrokeLineParams.copy$default(gradientStrokeLineParams, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 16383);
        gradientStrokeLineParamsCopy$default2.setStrokeLineAlphaNear(gradientStrokeLineParamsCopy$default2.getStrokeLineAlphaNear() * fResolveAlpha);
        gradientStrokeLineParamsCopy$default2.setStrokeLineAlphaFar(gradientStrokeLineParamsCopy$default2.getStrokeLineAlphaFar() * fResolveAlpha);
        return gradientStrokeLineParamsCopy$default2;
    }

    public void registerChangeListener(Object obj, Function0 function0) {
        if (this.isDebug) {
            getOlive().getStrokeLineColor().registerChangeListener(obj, function0);
            getOlive().getStrokeLineVerticalNearSolid().registerChangeListener(obj, function0);
            getOlive().getStrokeLineVerticalNearFade().registerChangeListener(obj, function0);
            getOlive().getStrokeLineTransverseNearSolid().registerChangeListener(obj, function0);
            getOlive().getStrokeLineTransverseNearFade().registerChangeListener(obj, function0);
            getOlive().getStrokeLineAlphaNear().registerChangeListener(obj, function0);
            getOlive().getAlpha().registerChangeListener(obj, function0);
            getOlive().getStrokeLineAlphaFar().registerChangeListener(obj, function0);
            getOlive().getStrokeLineVerticalFarSolid().registerChangeListener(obj, function0);
            getOlive().getStrokeLineVerticalFarFade().registerChangeListener(obj, function0);
            getOlive().getStrokeLineTransverseFarSolid().registerChangeListener(obj, function0);
            getOlive().getStrokeLineTransverseFarFade().registerChangeListener(obj, function0);
            getOlive().getRatio().registerChangeListener(obj, function0);
            getOlive().getStrokeLinePow().registerChangeListener(obj, function0);
            getOlive().getStrokeLineMix().registerChangeListener(obj, function0);
        }
    }

    public final float resolveAlpha() {
        return this.isDebug ? getOlive().getAlpha().get().floatValue() : this.strokeLineOverallAlpha;
    }

    public final float resolveStrokeLineAlphaFar() {
        if (!this.isDebug) {
            return this.gradientStrokeLineParams.getStrokeLineAlphaFar() * this.strokeLineOverallAlpha;
        }
        return resolveAlpha() * getOlive().getStrokeLineAlphaFar().get().floatValue();
    }

    public final float resolveStrokeLineAlphaNear() {
        if (!this.isDebug) {
            return this.gradientStrokeLineParams.getStrokeLineAlphaNear() * this.strokeLineOverallAlpha;
        }
        return resolveAlpha() * getOlive().getStrokeLineAlphaNear().get().floatValue();
    }

    public final float resolveStrokeLineTransverseFarFade() {
        return this.isDebug ? getOlive().getStrokeLineTransverseFarFade().get().floatValue() : this.gradientStrokeLineParams.getStrokeLineTransverseFarFade();
    }

    public final float resolveStrokeLineTransverseFarSolid() {
        return this.isDebug ? getOlive().getStrokeLineTransverseFarSolid().get().floatValue() : this.gradientStrokeLineParams.getStrokeLineTransverseFarSolid();
    }

    public final float resolveStrokeLineTransverseNearFade() {
        return this.isDebug ? getOlive().getStrokeLineTransverseNearFade().get().floatValue() : this.gradientStrokeLineParams.getStrokeLineTransverseNearFade();
    }

    public final float resolveStrokeLineTransverseNearSolid() {
        return this.isDebug ? getOlive().getStrokeLineTransverseNearSolid().get().floatValue() : this.gradientStrokeLineParams.getStrokeLineTransverseNearSolid();
    }
}
