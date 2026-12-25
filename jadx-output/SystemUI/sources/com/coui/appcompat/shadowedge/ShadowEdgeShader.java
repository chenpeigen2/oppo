package com.coui.appcompat.shadowedge;

import android.graphics.RuntimeShader;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect;
import com.coui.appcompat.shadowedge.agsl.ShadowEdge;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ShadowEdgeShader implements IShadowEdgeEffect {
    private static final String COMMON_ARRAY = "u_commonArray";
    public static final Companion Companion = new Companion();
    private static final String EDGE_ARRAY = "u_edgeArray";
    private static final String EDGE_ENABLE = "u_edge";
    private static final String SHADOW_ARRAY = "u_shadowArray";
    private static final String SHADOW_ENABLE = "u_shadow";
    private static final String TAG = "ShadowEdgeShader";
    private final float[] mCommonUniform;
    private GradientStrokeStyleSpec mEdgeSpec;
    private IShadowEdgeEffect.EdgeStyle mEdgeStyle;
    private final float[] mEdgeUniform;
    public boolean mHasCustomEdgeSpec;
    public boolean mHasCustomShadowSpec;
    public boolean mIsDarkMode;
    public float mLineAngle;
    private RuntimeShader mShader;
    private InnerShadowStyleSpec mShadowSpec;
    private IShadowEdgeEffect.ShadowStyle mShadowStyle;
    private final float[] mShadowUniform;
    private ShadowEdge.CornerType mCornerType = ShadowEdge.CornerType.NEW_G2;
    public boolean mShadowEnable = true;
    public boolean mBusinessShadowEnable = true;
    public boolean mEdgeEnable = true;
    public boolean mBusinessEdgeEnable = true;
    public boolean mCommonUniformDirty = true;
    public boolean mShadowUniformDirty = true;
    public boolean mEdgeUniformDirty = true;
    public float mLineWidth = 1.0f;
    public float mLineAlpha = 1.0f;
    public float mFadeWidthScale = 1.0f;
    private final float[] mFadeAlpha = {1.0f, 1.0f};
    public float mDensity = 3.0f;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ShadowEdgeShader() {
        IShadowEdgeEffect.ShadowStyle shadowStyle = IShadowEdgeEffect.ShadowStyle.SHADOW_STYLE_0;
        this.mShadowStyle = shadowStyle;
        this.mEdgeStyle = IShadowEdgeEffect.EdgeStyle.EDGE_STYLE_0;
        this.mShadowSpec = InnerShadowStylePresets.INSTANCE.forShadowStyle(shadowStyle, this.mIsDarkMode);
        this.mEdgeSpec = GradientStrokeStylePresets.INSTANCE.forEdgeStyle(this.mEdgeStyle, this.mIsDarkMode);
        this.mCommonUniform = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 200.0f, 200.0f, 132.0f, 132.0f, 132.0f, 132.0f, 0.0f, 1.0f};
        this.mShadowUniform = new float[16];
        this.mEdgeUniform = new float[16];
    }

    public final RuntimeShader getRuntimeShader() {
        if (this.mShader == null) {
            Companion companion = Companion;
            ShadowEdge.CornerType cornerType = this.mCornerType;
            companion.getClass();
            this.mShader = new RuntimeShader(ShadowEdge.INSTANCE.buildSource(cornerType));
            this.mCommonUniformDirty = true;
            this.mShadowUniformDirty = true;
            this.mEdgeUniformDirty = true;
        }
        if (this.mCommonUniformDirty) {
            RuntimeShader runtimeShader = this.mShader;
            if (runtimeShader != null) {
                runtimeShader.setFloatUniform("u_commonArray", this.mCommonUniform);
            }
            this.mCommonUniformDirty = false;
        }
        if (this.mShadowUniformDirty) {
            boolean z = this.mBusinessShadowEnable;
            InnerShadowStyleSpec innerShadowStyleSpec = this.mShadowSpec;
            float[] fArr = this.mCommonUniform;
            if (z) {
                InnerShadowStyleMapper innerShadowStyleMapper = InnerShadowStyleMapper.INSTANCE;
                float f = fArr[4];
                float f2 = fArr[5];
                float f3 = this.mFadeWidthScale;
                float[] fArr2 = this.mFadeAlpha;
                innerShadowStyleMapper.toShadowArray16(innerShadowStyleSpec, f, f2, f3, fArr2[0], fArr2[1], this.mDensity, this.mShadowUniform);
            } else {
                InnerShadowStyleMapper.INSTANCE.toShadowArray16Direct(innerShadowStyleSpec, fArr[4], fArr[5], this.mDensity, this.mShadowUniform);
            }
            RuntimeShader runtimeShader2 = this.mShader;
            if (runtimeShader2 != null) {
                runtimeShader2.setFloatUniform(SHADOW_ENABLE, this.mShadowEnable ? 1.0f : 0.0f);
            }
            RuntimeShader runtimeShader3 = this.mShader;
            if (runtimeShader3 != null) {
                runtimeShader3.setFloatUniform("u_shadowArray", this.mShadowUniform);
            }
            this.mShadowUniformDirty = false;
        }
        if (this.mEdgeUniformDirty) {
            boolean z2 = this.mBusinessEdgeEnable;
            GradientStrokeStyleSpec gradientStrokeStyleSpec = this.mEdgeSpec;
            float[] fArr3 = this.mCommonUniform;
            if (z2) {
                GradientStrokeStyleMapper.INSTANCE.toEdgeArray16(gradientStrokeStyleSpec, fArr3[4], fArr3[5], this.mLineWidth, this.mLineAlpha, this.mLineAngle, this.mDensity, this.mEdgeUniform);
            } else {
                GradientStrokeStyleMapper.INSTANCE.toEdgeArray16Direct(gradientStrokeStyleSpec, fArr3[4], fArr3[5], this.mDensity, this.mEdgeUniform);
            }
            RuntimeShader runtimeShader4 = this.mShader;
            if (runtimeShader4 != null) {
                runtimeShader4.setFloatUniform(EDGE_ENABLE, this.mEdgeEnable ? 1.0f : 0.0f);
            }
            RuntimeShader runtimeShader5 = this.mShader;
            if (runtimeShader5 != null) {
                runtimeShader5.setFloatUniform("u_edgeArray", this.mEdgeUniform);
            }
            this.mEdgeUniformDirty = false;
        }
        RuntimeShader runtimeShader6 = this.mShader;
        if (runtimeShader6 != null) {
            return runtimeShader6;
        }
        Companion companion2 = Companion;
        ShadowEdge.CornerType cornerType2 = this.mCornerType;
        companion2.getClass();
        return new RuntimeShader(ShadowEdge.INSTANCE.buildSource(cornerType2));
    }

    @Override // com.coui.appcompat.shadowedge.IShadowEdgeEffect
    public IShadowEdgeEffect setAntiAliasing(float f) {
        this.mCommonUniform[11] = f;
        this.mCommonUniformDirty = true;
        return this;
    }

    @Override // com.coui.appcompat.shadowedge.IShadowEdgeEffect
    public IShadowEdgeEffect setBusinessEdgeEnable(boolean z) {
        this.mBusinessEdgeEnable = z;
        this.mEdgeUniformDirty = true;
        return this;
    }

    @Override // com.coui.appcompat.shadowedge.IShadowEdgeEffect
    public IShadowEdgeEffect setBusinessShadowEnable(boolean z) {
        this.mBusinessShadowEnable = z;
        this.mShadowUniformDirty = true;
        return this;
    }

    @Override // com.coui.appcompat.shadowedge.IShadowEdgeEffect
    public IShadowEdgeEffect setCornerRadius(float f) {
        float[] fArr = this.mCommonUniform;
        fArr[6] = f;
        fArr[7] = f;
        fArr[8] = f;
        fArr[9] = f;
        this.mCommonUniformDirty = true;
        return this;
    }

    @Override // com.coui.appcompat.shadowedge.IShadowEdgeEffect
    public IShadowEdgeEffect setCornerType(int i) {
        ShadowEdge shadowEdge = ShadowEdge.INSTANCE;
        ShadowEdge.CornerType cornerTypeNormalizeCornerType = shadowEdge.normalizeCornerType(i);
        if (this.mCornerType != cornerTypeNormalizeCornerType) {
            this.mCornerType = cornerTypeNormalizeCornerType;
            Companion.getClass();
            this.mShader = new RuntimeShader(shadowEdge.buildSource(cornerTypeNormalizeCornerType));
            this.mCommonUniformDirty = true;
            this.mShadowUniformDirty = true;
            this.mEdgeUniformDirty = true;
        }
        return this;
    }

    @Override // com.coui.appcompat.shadowedge.IShadowEdgeEffect
    public IShadowEdgeEffect setDensity(float f) {
        if (this.mDensity == f) {
            return this;
        }
        this.mDensity = f;
        this.mShadowUniformDirty = true;
        this.mEdgeUniformDirty = true;
        return this;
    }

    @Override // com.coui.appcompat.shadowedge.IShadowEdgeEffect
    public IShadowEdgeEffect setEdgeEnable(boolean z) {
        this.mEdgeEnable = z;
        this.mEdgeUniformDirty = true;
        return this;
    }

    @Override // com.coui.appcompat.shadowedge.IShadowEdgeEffect
    public IShadowEdgeEffect setEdgeSpec(GradientStrokeStyleSpec gradientStrokeStyleSpec) {
        this.mEdgeSpec = gradientStrokeStyleSpec;
        this.mHasCustomEdgeSpec = true;
        this.mEdgeUniformDirty = true;
        return this;
    }

    @Override // com.coui.appcompat.shadowedge.IShadowEdgeEffect
    public IShadowEdgeEffect setEdgeStyle(IShadowEdgeEffect.EdgeStyle edgeStyle) {
        if (this.mEdgeStyle != edgeStyle) {
            this.mEdgeStyle = edgeStyle;
            if (!this.mHasCustomEdgeSpec) {
                this.mEdgeSpec = GradientStrokeStylePresets.INSTANCE.forEdgeStyle(edgeStyle, this.mIsDarkMode);
            }
            this.mEdgeUniformDirty = true;
        }
        return this;
    }

    @Override // com.coui.appcompat.shadowedge.IShadowEdgeEffect
    public IShadowEdgeEffect setFadeAlpha(float f, float f2) {
        float[] fArr = this.mFadeAlpha;
        fArr[0] = f;
        fArr[1] = f2;
        this.mShadowUniformDirty = true;
        return this;
    }

    @Override // com.coui.appcompat.shadowedge.IShadowEdgeEffect
    public IShadowEdgeEffect setFadeWidthScale(float f) {
        this.mFadeWidthScale = f;
        this.mShadowUniformDirty = true;
        return this;
    }

    @Override // com.coui.appcompat.shadowedge.IShadowEdgeEffect
    public IShadowEdgeEffect setIsDarkMode(boolean z) {
        if (this.mIsDarkMode != z) {
            this.mIsDarkMode = z;
            if (!this.mHasCustomShadowSpec) {
                this.mShadowSpec = InnerShadowStylePresets.INSTANCE.forShadowStyle(this.mShadowStyle, z);
            }
            if (!this.mHasCustomEdgeSpec) {
                this.mEdgeSpec = GradientStrokeStylePresets.INSTANCE.forEdgeStyle(this.mEdgeStyle, this.mIsDarkMode);
            }
            this.mEdgeUniformDirty = true;
            this.mShadowUniformDirty = true;
        }
        return this;
    }

    @Override // com.coui.appcompat.shadowedge.IShadowEdgeEffect
    public IShadowEdgeEffect setLineAlpha(float f) {
        this.mLineAlpha = f;
        this.mEdgeUniformDirty = true;
        return this;
    }

    @Override // com.coui.appcompat.shadowedge.IShadowEdgeEffect
    public IShadowEdgeEffect setLineAngle(float f) {
        this.mLineAngle = f;
        this.mEdgeUniformDirty = true;
        return this;
    }

    @Override // com.coui.appcompat.shadowedge.IShadowEdgeEffect
    public IShadowEdgeEffect setLineWidth(float f) {
        this.mLineWidth = f;
        this.mEdgeUniformDirty = true;
        return this;
    }

    @Override // com.coui.appcompat.shadowedge.IShadowEdgeEffect
    public IShadowEdgeEffect setPosition(float f, float f2) {
        float[] fArr = this.mCommonUniform;
        fArr[2] = f;
        fArr[3] = f2;
        this.mCommonUniformDirty = true;
        return this;
    }

    @Override // com.coui.appcompat.shadowedge.IShadowEdgeEffect
    public IShadowEdgeEffect setResolution(float f, float f2) {
        float[] fArr = this.mCommonUniform;
        fArr[0] = f;
        fArr[1] = f2;
        this.mCommonUniformDirty = true;
        return this;
    }

    @Override // com.coui.appcompat.shadowedge.IShadowEdgeEffect
    public IShadowEdgeEffect setShadowEnable(boolean z) {
        this.mShadowEnable = z;
        this.mShadowUniformDirty = true;
        return this;
    }

    @Override // com.coui.appcompat.shadowedge.IShadowEdgeEffect
    public IShadowEdgeEffect setShadowSpec(InnerShadowStyleSpec innerShadowStyleSpec) {
        this.mShadowSpec = innerShadowStyleSpec;
        this.mHasCustomShadowSpec = true;
        this.mShadowUniformDirty = true;
        return this;
    }

    @Override // com.coui.appcompat.shadowedge.IShadowEdgeEffect
    public IShadowEdgeEffect setShadowStyle(IShadowEdgeEffect.ShadowStyle shadowStyle) {
        if (this.mShadowStyle != shadowStyle) {
            this.mShadowStyle = shadowStyle;
            if (!this.mHasCustomShadowSpec) {
                this.mShadowSpec = InnerShadowStylePresets.INSTANCE.forShadowStyle(shadowStyle, this.mIsDarkMode);
            }
            this.mShadowUniformDirty = true;
        }
        return this;
    }

    @Override // com.coui.appcompat.shadowedge.IShadowEdgeEffect
    public IShadowEdgeEffect setSize(float f, float f2) {
        float[] fArr = this.mCommonUniform;
        fArr[4] = f;
        fArr[5] = f2;
        this.mCommonUniformDirty = true;
        this.mShadowUniformDirty = true;
        this.mEdgeUniformDirty = true;
        return this;
    }

    @Override // com.coui.appcompat.shadowedge.IShadowEdgeEffect
    public IShadowEdgeEffect setWeight(float f) {
        this.mCommonUniform[10] = f;
        this.mCommonUniformDirty = true;
        return this;
    }

    @Override // com.coui.appcompat.shadowedge.IShadowEdgeEffect
    public IShadowEdgeEffect setCornerRadius(float f, float f2, float f3, float f4) {
        float[] fArr = this.mCommonUniform;
        fArr[6] = f3;
        fArr[7] = f4;
        fArr[8] = f2;
        fArr[9] = f;
        this.mCommonUniformDirty = true;
        return this;
    }
}
