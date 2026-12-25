package com.oplusos.systemui.common.blurability;

import com.oplus.posteffect.params.InnerShadowParams;
import com.oplusos.systemui.common.olivelink.AndroidColor;
import com.oplusos.systemui.common.olivelink.Scalar;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class InnerShadowGroup extends OLiveLinkGroup {
    public final float innerShadowOverallAlpha;
    private final InnerShadowParams innerShadowParams;
    private final Lazy olive$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OliveFields {
        private final Scalar alpha;
        private final Scalar noOffsetShadowAlpha;
        private final Scalar noOffsetShadowMix;
        private final Scalar noOffsetShadowPow;
        private final Scalar noOffsetShadowRange;
        private final Scalar offsetShadowMaxAlpha;
        private final Scalar offsetShadowMinAlpha;
        private final Scalar offsetShadowMix;
        private final Scalar offsetShadowPow;
        private final Scalar offsetShadowRange;
        private final Scalar offsetShadowScaleX;
        private final Scalar offsetShadowScaleY;
        private final Scalar offsetShadowX;
        private final Scalar offsetShadowY;
        private final AndroidColor shadowColor;

        public OliveFields(InnerShadowGroup innerShadowGroup) {
            this.alpha = innerShadowGroup.scalar("00-" + innerShadowGroup.getGroupName() + ":内阴影整体alpha", Float.valueOf(innerShadowGroup.innerShadowOverallAlpha), "内阴影整体alpha");
            this.shadowColor = innerShadowGroup.color("01-" + innerShadowGroup.getGroupName() + ":shadowColor", innerShadowGroup.innerShadowParams.getShadowColor(), "阴影颜色");
            this.offsetShadowMaxAlpha = innerShadowGroup.scalar("02-" + innerShadowGroup.getGroupName() + ":offsetShadowMaxAlpha", Float.valueOf(innerShadowGroup.innerShadowParams.getOffsetShadowMaxAlpha()), "有偏移内阴影：最强强度，边缘区域的alpha值");
            this.offsetShadowMinAlpha = innerShadowGroup.scalar("03-" + innerShadowGroup.getGroupName() + ":offsetShadowMinAlpha", Float.valueOf(innerShadowGroup.innerShadowParams.getOffsetShadowMinAlpha()), "有偏移内阴影：最弱强度，中心区域的alpha值");
            this.noOffsetShadowAlpha = innerShadowGroup.scalar("04-" + innerShadowGroup.getGroupName() + ":noOffsetShadowAlpha", Float.valueOf(innerShadowGroup.innerShadowParams.getNoOffsetShadowAlpha()), "无偏移阴影强度Alpha");
            this.offsetShadowRange = innerShadowGroup.scalar("05-" + innerShadowGroup.getGroupName() + ":offsetShadowRange", Float.valueOf(innerShadowGroup.innerShadowParams.getOffsetShadowRange()), "有偏移·内阴影的作用范围");
            this.offsetShadowX = innerShadowGroup.scalar("06-" + innerShadowGroup.getGroupName() + ":offsetShadowX", Float.valueOf(innerShadowGroup.innerShadowParams.getOffsetShadowX()), "有偏移·内阴影在X上的偏移量");
            this.offsetShadowY = innerShadowGroup.scalar("07-" + innerShadowGroup.getGroupName() + ":offsetShadowY", Float.valueOf(innerShadowGroup.innerShadowParams.getOffsetShadowY()), "有偏移·内阴影在Y上的偏移量");
            this.offsetShadowScaleX = innerShadowGroup.scalar("08-" + innerShadowGroup.getGroupName() + ":offsetShadowScaleX", Float.valueOf(innerShadowGroup.innerShadowParams.getOffsetShadowScaleX()), "有偏移·内阴影在X上的缩放");
            this.offsetShadowScaleY = innerShadowGroup.scalar("09-" + innerShadowGroup.getGroupName() + ":offsetShadowScaleY", Float.valueOf(innerShadowGroup.innerShadowParams.getOffsetShadowScaleY()), "有偏移·内阴影在Y上的缩放");
            this.offsetShadowPow = innerShadowGroup.scalar("10-" + innerShadowGroup.getGroupName() + ":offsetShadowPow", Float.valueOf(innerShadowGroup.innerShadowParams.getOffsetShadowPow()), "调节有偏移阴影渐变POW");
            this.offsetShadowMix = innerShadowGroup.scalar("11-" + innerShadowGroup.getGroupName() + ":offsetShadowMix", Float.valueOf(innerShadowGroup.innerShadowParams.getOffsetShadowMix()), "调节有偏移阴影渐变Mix");
            this.noOffsetShadowRange = innerShadowGroup.scalar("12-" + innerShadowGroup.getGroupName() + ":noOffsetShadowRange", Float.valueOf(innerShadowGroup.innerShadowParams.getNoOffsetShadowRange()), "无偏移·内阴影的作用范围");
            this.noOffsetShadowPow = innerShadowGroup.scalar("13-" + innerShadowGroup.getGroupName() + ":noOffsetShadowPow", Float.valueOf(innerShadowGroup.innerShadowParams.getNoOffsetShadowPow()), "调节无偏移阴影渐变POW");
            this.noOffsetShadowMix = innerShadowGroup.scalar("14-" + innerShadowGroup.getGroupName() + ":noOffsetShadowMix", Float.valueOf(innerShadowGroup.innerShadowParams.getNoOffsetShadowMix()), "调节无偏移阴影渐变·Mix");
        }

        public final Scalar getAlpha() {
            return this.alpha;
        }

        public final Scalar getNoOffsetShadowAlpha() {
            return this.noOffsetShadowAlpha;
        }

        public final Scalar getNoOffsetShadowMix() {
            return this.noOffsetShadowMix;
        }

        public final Scalar getNoOffsetShadowPow() {
            return this.noOffsetShadowPow;
        }

        public final Scalar getNoOffsetShadowRange() {
            return this.noOffsetShadowRange;
        }

        public final Scalar getOffsetShadowMaxAlpha() {
            return this.offsetShadowMaxAlpha;
        }

        public final Scalar getOffsetShadowMinAlpha() {
            return this.offsetShadowMinAlpha;
        }

        public final Scalar getOffsetShadowMix() {
            return this.offsetShadowMix;
        }

        public final Scalar getOffsetShadowPow() {
            return this.offsetShadowPow;
        }

        public final Scalar getOffsetShadowRange() {
            return this.offsetShadowRange;
        }

        public final Scalar getOffsetShadowScaleX() {
            return this.offsetShadowScaleX;
        }

        public final Scalar getOffsetShadowScaleY() {
            return this.offsetShadowScaleY;
        }

        public final Scalar getOffsetShadowX() {
            return this.offsetShadowX;
        }

        public final Scalar getOffsetShadowY() {
            return this.offsetShadowY;
        }

        public final AndroidColor getShadowColor() {
            return this.shadowColor;
        }
    }

    public InnerShadowGroup(String str, String str2, InnerShadowParams innerShadowParams, float f, boolean z) {
        super(str, str2, z);
        this.innerShadowParams = innerShadowParams;
        this.innerShadowOverallAlpha = f;
        InnerShadowGroup$$ExternalSyntheticLambda0 innerShadowGroup$$ExternalSyntheticLambda0 = new InnerShadowGroup$$ExternalSyntheticLambda0();
        innerShadowGroup$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.olive$delegate = LazyKt__LazyJVMKt.lazy(innerShadowGroup$$ExternalSyntheticLambda0);
    }

    private final OliveFields getOlive() {
        return (OliveFields) this.olive$delegate.getValue();
    }

    public final InnerShadowParams createInnerShadowParams() {
        float fResolveAlpha = resolveAlpha();
        InnerShadowParams innerShadowParams = this.innerShadowParams;
        if (this.isDebug) {
            InnerShadowParams innerShadowParamsCopy$default = InnerShadowParams.copy$default(innerShadowParams, getOlive().getShadowColor().get(), getOlive().getOffsetShadowRange().get().floatValue(), getOlive().getOffsetShadowX().get().floatValue(), getOlive().getOffsetShadowY().get().floatValue(), getOlive().getOffsetShadowScaleX().get().floatValue(), getOlive().getOffsetShadowScaleY().get().floatValue(), getOlive().getOffsetShadowPow().get().floatValue(), getOlive().getOffsetShadowMix().get().floatValue(), getOlive().getNoOffsetShadowRange().get().floatValue(), getOlive().getNoOffsetShadowPow().get().floatValue(), getOlive().getNoOffsetShadowMix().get().floatValue(), 14);
            innerShadowParamsCopy$default.setOffsetShadowMaxAlpha(getOlive().getOffsetShadowMaxAlpha().get().floatValue() * fResolveAlpha);
            innerShadowParamsCopy$default.setOffsetShadowMinAlpha(getOlive().getOffsetShadowMinAlpha().get().floatValue() * fResolveAlpha);
            innerShadowParamsCopy$default.setNoOffsetShadowAlpha(getOlive().getNoOffsetShadowAlpha().get().floatValue() * fResolveAlpha);
            return innerShadowParamsCopy$default;
        }
        InnerShadowParams innerShadowParamsCopy$default2 = InnerShadowParams.copy$default(innerShadowParams, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 16383);
        innerShadowParamsCopy$default2.setOffsetShadowMaxAlpha(innerShadowParamsCopy$default2.getOffsetShadowMaxAlpha() * fResolveAlpha);
        innerShadowParamsCopy$default2.setOffsetShadowMinAlpha(innerShadowParamsCopy$default2.getOffsetShadowMinAlpha() * fResolveAlpha);
        innerShadowParamsCopy$default2.setNoOffsetShadowAlpha(innerShadowParamsCopy$default2.getNoOffsetShadowAlpha() * fResolveAlpha);
        return innerShadowParamsCopy$default2;
    }

    public void registerChangeListener(Object obj, Function0 function0) {
        if (this.isDebug) {
            getOlive().getAlpha().registerChangeListener(obj, function0);
            getOlive().getShadowColor().registerChangeListener(obj, function0);
            getOlive().getOffsetShadowMaxAlpha().registerChangeListener(obj, function0);
            getOlive().getOffsetShadowMinAlpha().registerChangeListener(obj, function0);
            getOlive().getNoOffsetShadowAlpha().registerChangeListener(obj, function0);
            getOlive().getOffsetShadowRange().registerChangeListener(obj, function0);
            getOlive().getOffsetShadowX().registerChangeListener(obj, function0);
            getOlive().getOffsetShadowY().registerChangeListener(obj, function0);
            getOlive().getOffsetShadowScaleX().registerChangeListener(obj, function0);
            getOlive().getOffsetShadowScaleY().registerChangeListener(obj, function0);
            getOlive().getOffsetShadowPow().registerChangeListener(obj, function0);
            getOlive().getOffsetShadowMix().registerChangeListener(obj, function0);
            getOlive().getNoOffsetShadowRange().registerChangeListener(obj, function0);
            getOlive().getNoOffsetShadowPow().registerChangeListener(obj, function0);
            getOlive().getNoOffsetShadowMix().registerChangeListener(obj, function0);
        }
    }

    public final float resolveAlpha() {
        return this.isDebug ? getOlive().getAlpha().get().floatValue() : this.innerShadowOverallAlpha;
    }

    public final float resolveNoOffsetShadowAlpha() {
        if (!this.isDebug) {
            return this.innerShadowParams.getNoOffsetShadowAlpha() * this.innerShadowOverallAlpha;
        }
        return resolveAlpha() * getOlive().getNoOffsetShadowAlpha().get().floatValue();
    }

    public final float resolveOffsetShadowMaxAlpha() {
        if (!this.isDebug) {
            return this.innerShadowParams.getOffsetShadowMaxAlpha() * this.innerShadowOverallAlpha;
        }
        return resolveAlpha() * getOlive().getOffsetShadowMaxAlpha().get().floatValue();
    }

    public final float resolveOffsetShadowMinAlpha() {
        if (!this.isDebug) {
            return this.innerShadowParams.getOffsetShadowMinAlpha() * this.innerShadowOverallAlpha;
        }
        return resolveAlpha() * getOlive().getOffsetShadowMinAlpha().get().floatValue();
    }

    public final float resolveOffsetShadowScaleX() {
        return this.isDebug ? getOlive().getOffsetShadowScaleX().get().floatValue() : this.innerShadowParams.getOffsetShadowScaleX();
    }

    public final float resolveOffsetShadowScaleY() {
        return this.isDebug ? getOlive().getOffsetShadowScaleY().get().floatValue() : this.innerShadowParams.getOffsetShadowScaleY();
    }
}
