package com.effects.lingguang;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import com.effects.lingguang.LingguangAnimator;
import com.effects.lingguang.LingguangManager;
import com.effects.lingguang.sysfx.SysFXEffect;
import com.effects.lingguang.sysfx.Utils;
import com.innopeaktech.olivelink.server.OliveLink;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class LingguangEffect implements SysFXEffect {
    float[] mAnimatedValues;
    RuntimeShader mBarGlowShader;
    String mBarGlowShaderSrc;
    RuntimeShader mChromaticShader;
    String mChromaticShaderSrc;
    DisplayMetrics mDisplayMetrics;
    BitmapShader mGradientShader;
    Bitmap mGradientTexture;
    int mHeight;
    View mTarget;
    int mWidth;
    public EffectTargets mShaderControls = new EffectTargets();
    Paint mPaint = new Paint();
    private boolean mChromaticGradient = true;
    Vector<LingguangManager.PositionsListener> mPositionUpdateListeners = new Vector<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.effects.lingguang.LingguangEffect$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$effects$lingguang$LingguangEffect$barGlowChromaticAberrationChannelsOptions;

        static {
            int[] iArr = new int[barGlowChromaticAberrationChannelsOptions.values().length];
            $SwitchMap$com$effects$lingguang$LingguangEffect$barGlowChromaticAberrationChannelsOptions = iArr;
            try {
                iArr[barGlowChromaticAberrationChannelsOptions.RedAndBlue.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$effects$lingguang$LingguangEffect$barGlowChromaticAberrationChannelsOptions[barGlowChromaticAberrationChannelsOptions.GreenAndBlue.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$effects$lingguang$LingguangEffect$barGlowChromaticAberrationChannelsOptions[barGlowChromaticAberrationChannelsOptions.RedAndGreen.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class EffectTargets {
        public OliveLink.Scalar<Float> barGlowChromaticAberrationAmount;
        public OliveLink.Selector<barGlowChromaticAberrationChannelsOptions> barGlowChromaticAberrationChannels;
        public OliveLink.Condition barGlowChromaticAberrationEnable;
        public OliveLink.Scalar<Float> baseBend;
        public AtomicBoolean dirty = new AtomicBoolean(true);
        public OliveLink.FixedSizeVector<Float> glowCenter;
        public OliveLink.Color glowColor;
        public OliveLink.Scalar<Float> glowIntensity;
        public OliveLink.Scalar<Float> glowThickness;
        public OliveLink.Scalar<Float> glowWidth;
        public OliveLink.Scalar<Float> textureChromaticAberrationAmount;
        public OliveLink.Selector<barGlowChromaticAberrationChannelsOptions> textureChromaticAberrationChannels;
        public OliveLink.Condition textureEnableChromaticAberration;

        public EffectTargets() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public enum barGlowChromaticAberrationChannelsOptions {
        RedAndBlue,
        GreenAndBlue,
        RedAndGreen
    }

    public LingguangEffect(Context context, View view, OliveLink.Server server) {
        this.mWidth = 0;
        this.mHeight = 0;
        try {
            AssetManager assets = context.getAssets();
            this.mBarGlowShaderSrc = Utils.inputStreamToString(assets.open("barglow.agsl"));
            this.mChromaticShaderSrc = Utils.inputStreamToString(assets.open("chromatic.agsl"));
        } catch (IOException e) {
            Log.e("LingguangEffect", "Failed to load shader source files.", e);
        }
        this.mBarGlowShader = new RuntimeShader(this.mBarGlowShaderSrc);
        this.mChromaticShader = new RuntimeShader(this.mChromaticShaderSrc);
        try {
            this.mGradientTexture = Utils.getBitmapFromAssets(context, "gradient.png");
            Bitmap bitmap = this.mGradientTexture;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
            this.mGradientShader = bitmapShader;
            this.mBarGlowShader.setInputShader("texIn", bitmapShader);
            this.mBarGlowShader.setFloatUniform("texIn_dims", this.mGradientTexture.getWidth(), this.mGradientTexture.getHeight());
            this.mPaint.setShader(this.mBarGlowShader);
        } catch (IOException unused) {
            Log.e("LingguangEffect", "Failed to load gradient texture.");
        }
        this.mWidth = view.getWidth();
        this.mHeight = view.getHeight();
        this.mTarget = view;
        this.mDisplayMetrics = context.getResources().getDisplayMetrics();
        initializeOliveLink(context, server);
    }

    public boolean GetUseChromaticGradient() {
        return this.mChromaticGradient;
    }

    public void SetUseChromaticGradient(boolean z) {
        this.mChromaticGradient = z;
    }

    public void addPositionsListener(LingguangManager.PositionsListener positionsListener) {
        this.mPositionUpdateListeners.add(positionsListener);
    }

    public void assignValues() {
        onOliveLinkPropertyChanged(null, this.mShaderControls.glowWidth);
        onOliveLinkPropertyChanged(null, this.mShaderControls.baseBend);
        onOliveLinkPropertyChanged(null, this.mShaderControls.glowColor);
        onOliveLinkPropertyChanged(null, this.mShaderControls.glowCenter);
        onOliveLinkPropertyChanged(null, this.mShaderControls.barGlowChromaticAberrationEnable);
        onOliveLinkPropertyChanged(null, this.mShaderControls.textureEnableChromaticAberration);
    }

    public void callPositionListeners() {
        if (this.mPositionUpdateListeners.size() <= 0) {
            return;
        }
        if (this.mAnimatedValues == null) {
            Log.w("LingguangEffect", "Called callPositionListeners with null animated values. Exiting early.");
            return;
        }
        float[] fArr = {(1.0f - ((Float) this.mShaderControls.glowCenter.get(1)).floatValue()) + this.mAnimatedValues[LingguangAnimator.AnimatableValues.BarGlowOffsetY.ordinal()], -(((Float) this.mShaderControls.baseBend.get()).floatValue() + this.mAnimatedValues[LingguangAnimator.AnimatableValues.BendAmount.ordinal()]), ((Float) this.mShaderControls.glowThickness.get()).floatValue(), ((Float) this.mShaderControls.barGlowChromaticAberrationAmount.get()).floatValue()};
        for (int i = 0; i < this.mPositionUpdateListeners.size(); i++) {
            this.mPositionUpdateListeners.elementAt(i).positionsUpdated(fArr);
        }
    }

    public void initializeOliveLink(Context context, OliveLink.Server server) {
        EffectTargets effectTargets = this.mShaderControls;
        Float fValueOf = Float.valueOf(0.16f);
        Float fValueOf2 = Float.valueOf(0.0f);
        Float fValueOf3 = Float.valueOf(1.0f);
        Float fValueOf4 = Float.valueOf(0.05f);
        effectTargets.glowWidth = server.createScalar("uv_glowWidth", fValueOf, fValueOf2, fValueOf3, fValueOf4, "导航栏发光的宽度(左右宽度)");
        EffectTargets effectTargets2 = this.mShaderControls;
        Float fValueOf5 = Float.valueOf(-0.1f);
        Float fValueOf6 = Float.valueOf(0.1f);
        Float fValueOf7 = Float.valueOf(0.002f);
        effectTargets2.baseBend = server.createScalar("uv_baseBend", fValueOf2, fValueOf5, fValueOf6, fValueOf7, "导航栏基础弯曲程度");
        this.mShaderControls.glowThickness = server.createScalar("uv_glowThickness", fValueOf7, fValueOf2, Float.valueOf(0.2f), Float.valueOf(5.0E-4f), "导航栏发光的厚度(上下厚度)");
        this.mShaderControls.glowColor = server.createColor("glowColor", Color.valueOf(1.0f, 1.0f, 1.0f, 1.0f), "引导栏发光颜色");
        this.mShaderControls.glowCenter = server.createFixedSizeVector("uv_glowCenter", new Float[]{Float.valueOf(0.5f), Float.valueOf(0.23f)}, fValueOf2, fValueOf3, fValueOf4, "导航栏发光中心的x,y位置");
        this.mShaderControls.barGlowChromaticAberrationEnable = server.createCondition("barGlowChromaticAberrationEnable", true, "引导栏发光色散开关");
        EffectTargets effectTargets3 = this.mShaderControls;
        Float fValueOf8 = Float.valueOf(0.005f);
        effectTargets3.barGlowChromaticAberrationAmount = server.createScalar("uv_barGlowChromaticAberrationAmount", fValueOf8, fValueOf5, fValueOf6, fValueOf8, "引导栏发光色散偏移距离");
        EffectTargets effectTargets4 = this.mShaderControls;
        barGlowChromaticAberrationChannelsOptions barglowchromaticaberrationchannelsoptions = barGlowChromaticAberrationChannelsOptions.RedAndBlue;
        effectTargets4.barGlowChromaticAberrationChannels = server.createSelector("barGlowChromaticAberrationChannels", barglowchromaticaberrationchannelsoptions, "引导栏发光色散颜色选项");
        this.mShaderControls.glowIntensity = server.createScalar("glowIntensity", Float.valueOf(0.6f), fValueOf2, fValueOf3, Float.valueOf(0.01f), "引导栏发光强度");
        this.mShaderControls.textureEnableChromaticAberration = server.createCondition("textureEnableChromaticAberration", true, "背景光晕色散开关");
        this.mShaderControls.textureChromaticAberrationAmount = server.createScalar("uv_textureChromaticAberrationAmount", Float.valueOf(-0.01f), fValueOf5, fValueOf6, fValueOf8, "背景光晕色散偏移距离");
        this.mShaderControls.textureChromaticAberrationChannels = server.createSelector("textureChromaticAberrationChannels", barglowchromaticaberrationchannelsoptions, "背景光晕色散颜色选项");
        LingguangEffect$$ExternalSyntheticLambda0 lingguangEffect$$ExternalSyntheticLambda0 = new LingguangEffect$$ExternalSyntheticLambda0();
        lingguangEffect$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        server.registerChangeListener(context, lingguangEffect$$ExternalSyntheticLambda0);
        assignValues();
    }

    @Override // com.effects.lingguang.sysfx.SysFXEffect
    public void onDraw(Canvas canvas) {
        updateAnimatedUniforms();
        this.mPaint.setShader(this.mBarGlowShader);
        canvas.drawPaint(this.mPaint);
    }

    public void onOliveLinkPropertyChanged(Object obj, Object obj2) {
        boolean z;
        EffectTargets effectTargets = this.mShaderControls;
        OliveLink.Scalar<Float> scalar = effectTargets.glowWidth;
        if (obj2 == scalar || obj2 == effectTargets.glowThickness || obj2 == effectTargets.baseBend) {
            this.mBarGlowShader.setFloatUniform("paraboladims", ((Float) scalar.get()).floatValue(), ((Float) this.mShaderControls.baseBend.get()).floatValue(), ((Float) this.mShaderControls.glowThickness.get()).floatValue());
            callPositionListeners();
            z = true;
        } else {
            z = false;
        }
        OliveLink.Color color = this.mShaderControls.glowColor;
        if (obj2 == color) {
            float[] components = color.toAndroidColor().getComponents();
            this.mBarGlowShader.setFloatUniform("glowcolor", components[0], components[1], components[2], components[3]);
            z = true;
        }
        OliveLink.FixedSizeVector<Float> fixedSizeVector = this.mShaderControls.glowCenter;
        if (obj2 == fixedSizeVector) {
            this.mBarGlowShader.setFloatUniform("center", ((Float) fixedSizeVector.get(0)).floatValue(), 1.0f - ((Float) this.mShaderControls.glowCenter.get(1)).floatValue());
            callPositionListeners();
            z = true;
        }
        EffectTargets effectTargets2 = this.mShaderControls;
        if (obj2 == effectTargets2.barGlowChromaticAberrationEnable || obj2 == effectTargets2.barGlowChromaticAberrationAmount || obj2 == effectTargets2.barGlowChromaticAberrationChannels) {
            Utils.jsonUtils.ChromaticAberrationConfig chromaticAberrationConfig = new Utils.jsonUtils.ChromaticAberrationConfig();
            if (this.mShaderControls.barGlowChromaticAberrationEnable.get()) {
                float fFloatValue = ((Float) this.mShaderControls.barGlowChromaticAberrationAmount.get()).floatValue();
                barGlowChromaticAberrationChannelsOptions barglowchromaticaberrationchannelsoptions = (barGlowChromaticAberrationChannelsOptions) this.mShaderControls.barGlowChromaticAberrationChannels.get();
                chromaticAberrationConfig.offset = fFloatValue;
                int i = AnonymousClass1.$SwitchMap$com$effects$lingguang$LingguangEffect$barGlowChromaticAberrationChannelsOptions[barglowchromaticaberrationchannelsoptions.ordinal()];
                if (i == 1) {
                    chromaticAberrationConfig.channels = Utils.jsonUtils.ChromaticAberrationChannels.R_B;
                } else if (i == 2) {
                    chromaticAberrationConfig.channels = Utils.jsonUtils.ChromaticAberrationChannels.G_B;
                } else if (i == 3) {
                    chromaticAberrationConfig.channels = Utils.jsonUtils.ChromaticAberrationChannels.R_G;
                }
            }
            float[] fArrUpShiftColor = chromaticAberrationConfig.upShiftColor();
            float[] fArrDownShiftColor = chromaticAberrationConfig.downShiftColor();
            this.mBarGlowShader.setFloatUniform("upShiftColor", fArrUpShiftColor[0], fArrUpShiftColor[1], fArrUpShiftColor[2], fArrUpShiftColor[3]);
            this.mBarGlowShader.setFloatUniform("downShiftColor", fArrDownShiftColor[0], fArrDownShiftColor[1], fArrDownShiftColor[2], fArrDownShiftColor[3]);
            this.mBarGlowShader.setFloatUniform("glowparams", chromaticAberrationConfig.offset, ((Float) this.mShaderControls.glowIntensity.get()).floatValue());
            z = true;
        }
        EffectTargets effectTargets3 = this.mShaderControls;
        if (obj2 == effectTargets3.textureEnableChromaticAberration || obj2 == effectTargets3.textureChromaticAberrationAmount || obj2 == effectTargets3.textureChromaticAberrationChannels) {
            Utils.jsonUtils.ChromaticAberrationConfig chromaticAberrationConfig2 = new Utils.jsonUtils.ChromaticAberrationConfig();
            if (this.mShaderControls.textureEnableChromaticAberration.get()) {
                float fFloatValue2 = ((Float) this.mShaderControls.textureChromaticAberrationAmount.get()).floatValue();
                barGlowChromaticAberrationChannelsOptions barglowchromaticaberrationchannelsoptions2 = (barGlowChromaticAberrationChannelsOptions) this.mShaderControls.textureChromaticAberrationChannels.get();
                chromaticAberrationConfig2.offset = fFloatValue2;
                int i2 = AnonymousClass1.$SwitchMap$com$effects$lingguang$LingguangEffect$barGlowChromaticAberrationChannelsOptions[barglowchromaticaberrationchannelsoptions2.ordinal()];
                if (i2 == 1) {
                    chromaticAberrationConfig2.channels = Utils.jsonUtils.ChromaticAberrationChannels.R_B;
                } else if (i2 == 2) {
                    chromaticAberrationConfig2.channels = Utils.jsonUtils.ChromaticAberrationChannels.G_B;
                } else if (i2 == 3) {
                    chromaticAberrationConfig2.channels = Utils.jsonUtils.ChromaticAberrationChannels.R_G;
                }
            }
            float[] fArrUpShiftColor2 = chromaticAberrationConfig2.upShiftColor();
            float[] fArrDownShiftColor2 = chromaticAberrationConfig2.downShiftColor();
            boolean z2 = chromaticAberrationConfig2.offset != 0.0f;
            if (z2 != this.mChromaticGradient) {
                SetUseChromaticGradient(z2);
            }
            this.mChromaticShader.setFloatUniform("negShiftColor", fArrUpShiftColor2[0], fArrUpShiftColor2[1], fArrUpShiftColor2[2], fArrUpShiftColor2[3]);
            this.mChromaticShader.setFloatUniform("posShiftColor", fArrDownShiftColor2[0], fArrDownShiftColor2[1], fArrDownShiftColor2[2], fArrDownShiftColor2[3]);
            this.mChromaticShader.setFloatUniform("aberrationOffset", 0.0f, chromaticAberrationConfig2.offset);
            z = true;
        }
        if (z) {
            this.mShaderControls.dirty.set(true);
        }
    }

    @Override // com.effects.lingguang.sysfx.SysFXEffect
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        boolean z = (this.mWidth == i && this.mHeight == i2) ? false : true;
        this.mWidth = i;
        this.mHeight = i2;
        float f = i;
        float f2 = i2;
        this.mBarGlowShader.setFloatUniform("viewport", f, f2);
        this.mChromaticShader.setFloatUniform("viewport", f, f2);
        updateAnimatedUniforms();
        if (z) {
            assignValues();
        }
    }

    @Override // com.effects.lingguang.sysfx.SysFXEffect
    public void release() {
        this.mAnimatedValues = null;
        this.mPositionUpdateListeners.clear();
        this.mDisplayMetrics = null;
        this.mTarget = null;
        this.mGradientShader = null;
        this.mBarGlowShader = null;
        this.mChromaticShader = null;
        this.mPaint = null;
        this.mShaderControls = null;
        this.mChromaticShaderSrc = null;
        this.mBarGlowShaderSrc = null;
        this.mGradientTexture.recycle();
        this.mGradientTexture = null;
    }

    public void updateAnimatedUniforms() {
        if (this.mAnimatedValues == null) {
            Log.w("GlowEffectView", "Attempted to update uniforms, but the animated value array is null.");
        }
        this.mBarGlowShader.setFloatUniform("glow_alpha", this.mAnimatedValues[LingguangAnimator.AnimatableValues.BarGlowAlpha.ordinal()]);
        this.mBarGlowShader.setFloatUniform("bar_alpha", this.mAnimatedValues[LingguangAnimator.AnimatableValues.BarAlpha.ordinal()]);
        this.mBarGlowShader.setFloatUniform("bend", this.mAnimatedValues[LingguangAnimator.AnimatableValues.BendAmount.ordinal()]);
        this.mBarGlowShader.setFloatUniform("offsets_bar_gradient", 0.0f, this.mAnimatedValues[LingguangAnimator.AnimatableValues.BarGlowOffsetY.ordinal()], 0.0f, this.mAnimatedValues[LingguangAnimator.AnimatableValues.GradientOffsetY.ordinal()]);
        this.mBarGlowShader.setFloatUniform("gradient_alpha", this.mAnimatedValues[LingguangAnimator.AnimatableValues.GradientAlpha.ordinal()]);
    }

    @Override // com.effects.lingguang.sysfx.SysFXEffect
    public void updateAnimations(float[] fArr, boolean z) {
        float[] fArr2 = this.mAnimatedValues;
        if (fArr2 == null) {
            this.mAnimatedValues = fArr;
        } else {
            LingguangAnimator.AnimatableValues animatableValues = LingguangAnimator.AnimatableValues.BarAlpha;
            if (fArr2[animatableValues.ordinal()] != 0.0f && this.mAnimatedValues[animatableValues.ordinal()] - fArr[animatableValues.ordinal()] > 0.2f) {
                Log.i("LingguangEffect", "Got zero bar alpha with this stacktrace: " + Log.getStackTraceString(new Exception()));
            }
            if (z) {
                callPositionListeners();
            }
        }
        this.mTarget.invalidate();
    }
}
