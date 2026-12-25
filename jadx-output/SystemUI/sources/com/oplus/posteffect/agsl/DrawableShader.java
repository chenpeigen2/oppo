package com.oplus.posteffect.agsl;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.os.SystemProperties;
import com.oplus.graphics.OplusRuntimeShader;
import com.oplus.os.OplusBuild;
import com.oplus.posteffect.BlendParam;
import com.oplus.posteffect.ForegroundBlurParam;
import com.oplus.posteffect.agsl.effects.CustomClipEffect;
import com.oplus.posteffect.agsl.effects.GradientStrokeEffect;
import com.oplus.posteffect.agsl.effects.IShaderEffect;
import com.oplus.posteffect.agsl.effects.InnerShadowEffect;
import com.oplus.posteffect.agsl.effects.OpticsEffect;
import com.oplus.posteffect.params.ClipShaderParams;
import com.oplus.posteffect.params.CornerParams;
import com.oplus.posteffect.params.CornerType;
import com.oplus.posteffect.params.CustomClip;
import com.oplus.posteffect.params.GradientStrokeLineParams;
import com.oplus.posteffect.params.InnerShadowParams;
import com.oplus.posteffect.params.MetaBallParams;
import com.oplus.posteffect.params.MetaBallParamsKt;
import com.oplus.posteffect.params.OpticsParams;
import com.oplus.posteffect.util.Log;
import com.oplus.posteffect.util.TraceUtilsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringBuilderJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DrawableShader {
    public static final String TAG = "BlurDrawableShader";
    public static final boolean supportsCachedRuntimeShader;
    private BlendParam bgBlendParam;
    public int blendAlgorithmMask;
    private float[] commonArray;
    public float drawHeight;
    public float drawWidth;
    public final int drawableId;
    public boolean drawingBitmapNeedRotate;
    private final LinkedHashMap<String, IShaderEffect> effects;
    public boolean enableBlend;
    private ForegroundBlurParam fgBlendParam;
    public float height;
    public float imageHeight;
    public float imageWidth;
    private BitmapShader inputBitmapShader;
    public boolean isValid;
    private Matrix localMatrix;
    private PointF localMatrixScalePointF;
    private CornerParams mCornerParams;
    public final int metaBallExtension;
    private MetaBallParams metaBallParams;
    private ArrayList<ShaderBlendParam> multiBlendParam;
    private RuntimeShader shader;
    private StringBuilder shaderStringBuilder;
    private ArrayList<ShaderBlendParam> summaryBlendParam;
    public boolean viewAxisRemapEnabled;
    public int viewAxisRemapRotation;
    public float width;
    public static final Companion Companion = new Companion();
    private static final Lazy emptyBitmapShader$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.posteffect.agsl.DrawableShader$Companion$emptyBitmapShader$2
        @Override // kotlin.jvm.functions.Function0
        public final BitmapShader invoke() {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            return new BitmapShader(bitmapCreateBitmap, tileMode, tileMode);
        }
    });
    public static boolean USE_RUNTIME_SHADER_CACHED = SystemProperties.getBoolean("persist.debug.post.effect.runtime_shader_use_cached", true);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* JADX INFO: Access modifiers changed from: private */
        public final BitmapShader getEmptyBitmapShader() {
            return (BitmapShader) DrawableShader.emptyBitmapShader$delegate.getValue();
        }

        public final boolean getUSE_RUNTIME_SHADER_CACHED() {
            return DrawableShader.USE_RUNTIME_SHADER_CACHED;
        }

        public final void setUSE_RUNTIME_SHADER_CACHED(boolean z) {
            DrawableShader.USE_RUNTIME_SHADER_CACHED = z;
        }
    }

    static {
        boolean z = true;
        boolean z2 = false;
        try {
            int i = OplusBuild.VERSION.SDK_VERSION;
            int i2 = OplusBuild.VERSION.SDK_SUB_VERSION;
            if (i <= 40 && (i != 40 || i2 < 8)) {
                z = false;
            }
            z2 = z;
        } catch (Throwable th) {
            Log.w(TAG, "checkOSDKVersion fail, fallback to RuntimeShader. " + th);
        }
        supportsCachedRuntimeShader = z2;
    }

    public DrawableShader(int i) {
        this.drawableId = i;
        Matrix matrix = new Matrix();
        matrix.reset();
        this.localMatrix = matrix;
        this.localMatrixScalePointF = new PointF(1.0f, 1.0f);
        this.enableBlend = true;
        this.bgBlendParam = new BlendParam();
        this.fgBlendParam = new ForegroundBlurParam(0, 0, 0);
        this.summaryBlendParam = new ArrayList<>();
        this.mCornerParams = new CornerParams(7);
        this.metaBallParams = new MetaBallParams();
        this.height = 1.0f;
        this.metaBallExtension = 100;
        this.commonArray = new float[8];
        this.shaderStringBuilder = new StringBuilder();
        LinkedHashMap<String, IShaderEffect> linkedHashMap = new LinkedHashMap<>();
        this.effects = linkedHashMap;
        GradientStrokeEffect gradientStrokeEffect = new GradientStrokeEffect();
        linkedHashMap.put(gradientStrokeEffect.getEffectName(), gradientStrokeEffect);
        InnerShadowEffect innerShadowEffect = new InnerShadowEffect();
        linkedHashMap.put(innerShadowEffect.getEffectName(), innerShadowEffect);
        OpticsEffect opticsEffect = new OpticsEffect();
        linkedHashMap.put(opticsEffect.getEffectName(), opticsEffect);
        CustomClipEffect customClipEffect = new CustomClipEffect();
        linkedHashMap.put(customClipEffect.getEffectName(), customClipEffect);
        BlurDrawableShaderBaseStringKt.buildShaderString(this.shaderStringBuilder, 0, 0, CornerType.NONE, false, getAllEffects());
        RuntimeShader runtimeShader = new RuntimeShader(this.shaderStringBuilder.toString());
        setBaseUniform(runtimeShader);
        this.shader = runtimeShader;
        StringsKt__StringBuilderJVMKt.clear(this.shaderStringBuilder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<IShaderEffect> getAllEffects() {
        return CollectionsKt___CollectionsKt.toList(this.effects.values());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBaseUniform(RuntimeShader runtimeShader) {
        if (this.isValid) {
            runtimeShader.setInputShader(BlurDrawableShaderBaseStringKt.BLUR_DRAWABLE_SHADER_UNIFORM_BITMAP, this.inputBitmapShader);
        }
        setSize(runtimeShader, this.width, this.height);
        setCorner(runtimeShader, this.mCornerParams);
        setMatrix(runtimeShader, this.localMatrix, this.localMatrixScalePointF);
        MetaBallParamsKt.setEnableMetaBall(runtimeShader, false);
        MetaBallParamsKt.setMetaBallGradientColorUniform(runtimeShader, this.metaBallParams.getGradientColor());
    }

    private final void setCommonArray(RuntimeShader runtimeShader) {
        CornerType type = this.mCornerParams.getType();
        float radius = this.mCornerParams.getRadius();
        CornerType cornerType = CornerType.CONIC;
        if (type == cornerType) {
            radius *= 1.5f;
        }
        float fMax = Math.max(0.0f, this.mCornerParams.getWeight());
        if (type == cornerType) {
            fMax = (8.0f * fMax) / ((fMax * 3.0f) + 3.0f);
        }
        CornerParams cornerParams = new CornerParams(type, radius, fMax);
        float[] fArr = this.commonArray;
        float f = this.width * 0.5f;
        fArr[0] = f;
        float f2 = this.height * 0.5f;
        fArr[1] = f2;
        fArr[2] = f;
        fArr[3] = f2;
        fArr[4] = this.drawWidth * 0.5f;
        fArr[5] = this.drawHeight * 0.5f;
        float fMin = Math.min(1.0f, cornerParams.getRadius()) + cornerParams.getRadius();
        float[] fArr2 = this.commonArray;
        fArr[6] = Math.min(fMin, Math.min(fArr2[4], fArr2[5]));
        this.commonArray[7] = cornerParams.getWeight();
        runtimeShader.setFloatUniform(BlurDrawableShaderBaseStringKt.BLUR_DRAWABLE_SHADER_UNIFORM_COMMON_ARRAY, this.commonArray);
    }

    private final void setShaderBlendParams(float[] fArr) {
        RuntimeShader runtimeShader;
        if (fArr.length == 0 || (runtimeShader = this.shader) == null) {
            return;
        }
        runtimeShader.setFloatUniform(BlurDrawableShaderBlendStringKt.BLUR_DRAWABLE_SHADER_UNIFORM_MULTI_BLEND_PARAMS, fArr);
    }

    public final void copyAllEffectsFrom(DrawableShader drawableShader) {
        LinkedHashMap<String, IShaderEffect> linkedHashMap = this.effects;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
        Iterator<T> it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap2.put(entry.getKey(), ((IShaderEffect) entry.getValue()).getStructuralKey());
        }
        for (Map.Entry<String, IShaderEffect> entry2 : drawableShader.effects.entrySet()) {
            String key = entry2.getKey();
            IShaderEffect value = entry2.getValue();
            IShaderEffect iShaderEffect = this.effects.get(key);
            if (iShaderEffect != null) {
                iShaderEffect.copyFrom(value);
            }
        }
        LinkedHashMap<String, IShaderEffect> linkedHashMap3 = this.effects;
        LinkedHashMap linkedHashMap4 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap3.size()));
        Iterator<T> it2 = linkedHashMap3.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry3 = (Map.Entry) it2.next();
            linkedHashMap4.put(entry3.getKey(), ((IShaderEffect) entry3.getValue()).getStructuralKey());
        }
        if (!linkedHashMap2.equals(linkedHashMap4)) {
            updateShaderBlendParams(true);
            return;
        }
        RuntimeShader runtimeShader = this.shader;
        if (runtimeShader != null) {
            Collection<IShaderEffect> collectionValues = this.effects.values();
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                if (((IShaderEffect) obj).isEnabled()) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                ((IShaderEffect) obj2).pushUniforms(runtimeShader);
            }
        }
    }

    public final CornerParams getCornerParams() {
        return this.mCornerParams;
    }

    public final CustomClip getCustomClipParams() {
        CustomClip customClip;
        CustomClipEffect customClipEffect = (CustomClipEffect) getEffect("customClip");
        return (customClipEffect == null || (customClip = customClipEffect.getCustomClip()) == null) ? new CustomClip() : customClip;
    }

    public final <T extends IShaderEffect> T getEffect(String str) {
        IShaderEffect iShaderEffect = this.effects.get(str);
        if (iShaderEffect instanceof IShaderEffect) {
            return (T) iShaderEffect;
        }
        return null;
    }

    public final GradientStrokeLineParams getGradientStrokeLineParams() {
        GradientStrokeLineParams params;
        GradientStrokeEffect gradientStrokeEffect = (GradientStrokeEffect) getEffect("gradientStroke");
        return (gradientStrokeEffect == null || (params = gradientStrokeEffect.getParams()) == null) ? new GradientStrokeLineParams() : params;
    }

    public final InnerShadowParams getInnerShadowParams() {
        InnerShadowParams params;
        InnerShadowEffect innerShadowEffect = (InnerShadowEffect) getEffect("innerShadow");
        return (innerShadowEffect == null || (params = innerShadowEffect.getParams()) == null) ? new InnerShadowParams() : params;
    }

    public final MetaBallParams getMetaBallParams() {
        return this.metaBallParams;
    }

    public final OpticsParams getOpticsParams() {
        OpticsParams params;
        OpticsEffect opticsEffect = (OpticsEffect) getEffect("optics");
        return (opticsEffect == null || (params = opticsEffect.getParams()) == null) ? new OpticsParams() : params;
    }

    public final RuntimeShader getShaderDirect() {
        return this.shader;
    }

    public final RuntimeShader getShaderOrNull() {
        if (this.isValid) {
            return this.shader;
        }
        return null;
    }

    public final void setBgAndFgBlendParams(BlendParam blendParam, ForegroundBlurParam foregroundBlurParam) {
        this.bgBlendParam.copyFrom(blendParam);
        this.fgBlendParam = new ForegroundBlurParam(foregroundBlurParam != null ? foregroundBlurParam.getBlendMode() : blendParam.getFgBlendMode(), foregroundBlurParam != null ? foregroundBlurParam.getBlendColorA() : blendParam.getFgBlendColorA(), foregroundBlurParam != null ? foregroundBlurParam.getBlendColorB() : blendParam.getFgBlendColorB());
        updateShaderBlendParams(false);
    }

    public final void setBitmapShader(BitmapShader bitmapShader) {
        boolean z = false;
        if (this.shader != null) {
            if (bitmapShader == null) {
                bitmapShader = Companion.getEmptyBitmapShader();
            }
            this.inputBitmapShader = bitmapShader;
            RuntimeShader runtimeShader = this.shader;
            if (runtimeShader != null) {
                runtimeShader.setInputShader(BlurDrawableShaderBaseStringKt.BLUR_DRAWABLE_SHADER_UNIFORM_BITMAP, bitmapShader);
            }
            if (!Intrinsics.areEqual(this.inputBitmapShader, Companion.getEmptyBitmapShader())) {
                z = true;
            }
        } else {
            this.inputBitmapShader = null;
        }
        this.isValid = z;
    }

    public final void setCorner(RuntimeShader runtimeShader, CornerParams cornerParams) {
        boolean z = this.mCornerParams.getType() != cornerParams.getType();
        this.mCornerParams.copyFrom(cornerParams);
        if (z) {
            updateShaderBlendParams(true);
        } else {
            setCommonArray(runtimeShader);
        }
    }

    public final boolean setCustomClip(CustomClip customClip, boolean z) {
        RuntimeShader runtimeShader;
        CustomClipEffect customClipEffect = (CustomClipEffect) getEffect("customClip");
        if (customClipEffect == null) {
            return false;
        }
        Object structuralKey = customClipEffect.getStructuralKey();
        customClipEffect.updateClip(customClip);
        boolean zAreEqual = Intrinsics.areEqual(structuralKey, customClipEffect.getStructuralKey());
        if (!zAreEqual) {
            updateShaderBlendParams(true);
        }
        if ((!zAreEqual || z) && (runtimeShader = this.shader) != null) {
            customClipEffect.pushUniforms(runtimeShader);
        }
        return !zAreEqual || z;
    }

    public final boolean setCustomClipParams(ClipShaderParams clipShaderParams) {
        CustomClipEffect customClipEffect = (CustomClipEffect) getEffect("customClip");
        if (customClipEffect == null) {
            Log.w(TAG, "setCustomClipParams(" + this.drawableId + "): ignored, no CustomClip effect");
            return false;
        }
        boolean zAreEqual = Intrinsics.areEqual(customClipEffect.getCustomClip().getClipShaderParams(), clipShaderParams);
        boolean z = !zAreEqual;
        if (!zAreEqual) {
            customClipEffect.updateClipParams(clipShaderParams);
            RuntimeShader runtimeShader = this.shader;
            if (runtimeShader != null) {
                customClipEffect.pushUniforms(runtimeShader);
            }
        }
        return z;
    }

    public final void setEnableBlend(boolean z) {
        this.enableBlend = z;
        RuntimeShader runtimeShader = this.shader;
        if (runtimeShader != null) {
            runtimeShader.setIntUniform(BlurDrawableShaderBaseStringKt.BLUR_DRAWABLE_SHADER_UNIFORM_ENABLE_BLEND, z ? 1 : 0);
        }
    }

    public final boolean setGradientStrokeParams(final GradientStrokeLineParams gradientStrokeLineParams) {
        final GradientStrokeEffect gradientStrokeEffect = (GradientStrokeEffect) getEffect("gradientStroke");
        if (gradientStrokeEffect == null) {
            return false;
        }
        return updateEffectIfNeeded(gradientStrokeEffect, new Function0() { // from class: com.oplus.posteffect.agsl.DrawableShader.setGradientStrokeParams.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                gradientStrokeEffect.updateParams(gradientStrokeLineParams);
                return Unit.INSTANCE;
            }
        });
    }

    public final boolean setInnerShadowParams(final InnerShadowParams innerShadowParams) {
        final InnerShadowEffect innerShadowEffect = (InnerShadowEffect) getEffect("innerShadow");
        if (innerShadowEffect != null) {
            return updateEffectIfNeeded(innerShadowEffect, new Function0() { // from class: com.oplus.posteffect.agsl.DrawableShader.setInnerShadowParams.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    innerShadowEffect.updateParams(innerShadowParams);
                    return Unit.INSTANCE;
                }
            });
        }
        if (!Log.DEBUG) {
            return false;
        }
        Log.d(TAG, "setInnerShadowParams(" + this.drawableId + "): ignored, no InnerShadowParams effect");
        return false;
    }

    public final void setMatrix(RuntimeShader runtimeShader, Matrix matrix, PointF pointF) {
        Matrix matrix2;
        char c;
        Pair pair;
        if (matrix == null) {
            matrix2 = new Matrix();
            matrix2.reset();
        } else {
            matrix2 = matrix;
        }
        this.localMatrix = matrix2;
        this.localMatrixScalePointF.set(pointF.x, pointF.y);
        boolean z = this.viewAxisRemapEnabled;
        Matrix matrix3 = this.localMatrix;
        if (!z) {
            float[] fArr = new float[9];
            matrix3.getValues(fArr);
            float f = pointF.x;
            float f2 = pointF.y;
            float f3 = fArr[2];
            float f4 = fArr[5];
            runtimeShader.setFloatUniform(BlurDrawableShaderBaseStringKt.BLUR_DRAWABLE_SHADER_UNIFORM_MATRIX, fArr);
            runtimeShader.setFloatUniform(BlurDrawableShaderBaseStringKt.BLUR_DRAWABLE_SHADER_UNIFORM_MATRIX_PARAMS, f, f2, f3, f4);
            return;
        }
        float[] fArr2 = new float[9];
        matrix3.getValues(fArr2);
        float f5 = pointF.x;
        float f6 = pointF.y;
        float f7 = fArr2[2];
        float f8 = fArr2[5];
        int i = this.viewAxisRemapRotation;
        float f9 = this.imageWidth;
        float f10 = this.imageHeight;
        if (i == 0) {
            pair = TuplesKt.to(fArr2, new float[]{f5, f6, f7, f8});
            c = 0;
        } else {
            c = 0;
            float f11 = fArr2[0];
            float f12 = fArr2[4];
            float f13 = -f7;
            float f14 = -f8;
            pair = this.drawingBitmapNeedRotate ? i != 1 ? i != 3 ? TuplesKt.to(fArr2, new float[]{f5, f6, f7, f8}) : TuplesKt.to(new float[]{-f12, 0.0f, 0.0f, 0.0f, -f11, 0.0f, 0.0f, 0.0f, 1.0f}, new float[]{f5, f6, (f14 + this.width) - (f9 * f12), -f13}) : TuplesKt.to(new float[]{-f12, 0.0f, 0.0f, 0.0f, f11, 0.0f, 0.0f, 0.0f, 1.0f}, new float[]{f5, f6, -f14, (f13 + this.height) - (f10 * f12)}) : i != 1 ? i != 3 ? TuplesKt.to(fArr2, new float[]{f5, f6, f7, f8}) : TuplesKt.to(new float[]{0.0f, f12, 0.0f, -f11, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f}, new float[]{f5, f6, f14 + this.width, -f13}) : TuplesKt.to(new float[]{0.0f, -f12, 0.0f, f11, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f}, new float[]{f5, f6, -f14, f13 + this.height});
        }
        float[] fArr3 = (float[]) pair.component1();
        float[] fArr4 = (float[]) pair.component2();
        if (Log.DEBUG) {
            Log.d(TAG, "[AxisRemap] drawable=" + this.drawableId + " landscapeView=true viewAxisRemapRotation=" + this.viewAxisRemapRotation + " viewSize=" + this.width + 'x' + this.height + " rawParams=(" + f5 + ',' + f6 + ',' + f7 + ',' + f8 + ") finalMatrix=[" + ArraysKt___ArraysKt.joinToString$default(fArr3, null, 63) + "] finalParams=[" + ArraysKt___ArraysKt.joinToString$default(fArr4, null, 63) + "] drawingBitmapNeedRotate=" + this.drawingBitmapNeedRotate);
        }
        runtimeShader.setFloatUniform(BlurDrawableShaderBaseStringKt.BLUR_DRAWABLE_SHADER_UNIFORM_MATRIX, fArr3);
        runtimeShader.setFloatUniform(BlurDrawableShaderBaseStringKt.BLUR_DRAWABLE_SHADER_UNIFORM_MATRIX_PARAMS, fArr4[c], fArr4[1], fArr4[2], fArr4[3]);
    }

    public final boolean setMetaBallParams(MetaBallParams metaBallParams) {
        MetaBallParams metaBallParams2 = this.metaBallParams;
        boolean z = metaBallParams2.valid != (metaBallParams != null ? metaBallParams.valid : false);
        boolean zAreEqual = Intrinsics.areEqual(metaBallParams2, metaBallParams);
        this.metaBallParams.copyFrom(metaBallParams);
        if (z) {
            updateShaderBlendParams(true);
        }
        RuntimeShader runtimeShader = this.shader;
        if (runtimeShader != null) {
            setCommonArray(runtimeShader);
        }
        RuntimeShader runtimeShader2 = this.shader;
        if (runtimeShader2 != null) {
            MetaBallParamsKt.setMetaBallUniform(runtimeShader2, this.metaBallParams, this.commonArray);
        }
        return z || !zAreEqual;
    }

    public final void setMultiBlendParams(ArrayList<ShaderBlendParam> arrayList) {
        this.multiBlendParam = arrayList;
        updateShaderBlendParams(false);
    }

    public final boolean setOpticsParams(final OpticsParams opticsParams) {
        final OpticsEffect opticsEffect = (OpticsEffect) getEffect("optics");
        if (opticsEffect != null) {
            return updateEffectIfNeeded(opticsEffect, new Function0() { // from class: com.oplus.posteffect.agsl.DrawableShader$setOpticsParams$result$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    opticsEffect.updateParams(opticsParams);
                    return Unit.INSTANCE;
                }
            });
        }
        Log.w(TAG, "setOpticsParams(" + this.drawableId + "): ignored, no Optics effect");
        return false;
    }

    public final void setSize(RuntimeShader runtimeShader, float f, float f2) {
        this.width = f;
        this.height = f2;
        runtimeShader.setFloatUniform(BlurDrawableShaderBaseStringKt.BLUR_DRAWABLE_SHADER_UNIFORM_SIZE, f, f2);
        if (this.metaBallParams.valid) {
            float blendShape = this.metaBallParams.getBallParamsList().get(RangesKt___RangesKt.coerceIn(((int) r0.getIndex()) - 1, 0, CollectionsKt__CollectionsKt.getLastIndex(this.metaBallParams.getBallParamsList()))).getBlendShape() * 2.0f;
            float mode = this.metaBallParams.getMode();
            int i = this.metaBallExtension;
            if (mode == 0.0f) {
                this.drawWidth = (f - i) - blendShape;
                this.drawHeight = f2;
            } else if (mode == 1.0f) {
                this.drawWidth = f;
                this.drawHeight = (f2 - i) - blendShape;
            }
        } else {
            this.drawWidth = f;
            this.drawHeight = f2;
        }
        setCommonArray(runtimeShader);
        MetaBallParams metaBallParams = this.metaBallParams;
        if (metaBallParams.valid) {
            MetaBallParamsKt.setMetaBallUniform(runtimeShader, metaBallParams, this.commonArray);
        }
    }

    public final void setValid(boolean z) {
        this.isValid = z;
    }

    public final boolean updateEffectIfNeeded(IShaderEffect iShaderEffect, Function0 function0) {
        Object structuralKey = iShaderEffect.getStructuralKey();
        Object uniformStateKey = iShaderEffect.getUniformStateKey();
        function0.invoke();
        Object structuralKey2 = iShaderEffect.getStructuralKey();
        Object uniformStateKey2 = iShaderEffect.getUniformStateKey();
        boolean zAreEqual = Intrinsics.areEqual(structuralKey, structuralKey2);
        boolean zAreEqual2 = Intrinsics.areEqual(uniformStateKey, uniformStateKey2);
        if (!zAreEqual) {
            updateShaderBlendParams(true);
        }
        RuntimeShader runtimeShader = this.shader;
        if (runtimeShader != null) {
            iShaderEffect.pushUniforms(runtimeShader);
        }
        return (zAreEqual && zAreEqual2) ? false : true;
    }

    public final void updateShaderBlendParams(boolean z) {
        int i;
        int i2 = this.blendAlgorithmMask;
        int size = this.summaryBlendParam.size();
        this.summaryBlendParam.clear();
        int i3 = 0;
        this.blendAlgorithmMask = 0;
        int blendMode = this.bgBlendParam.getBlendMode();
        if (blendMode == 1) {
            this.blendAlgorithmMask |= 1;
            this.summaryBlendParam.add(new ShaderBlendParam(1, this.bgBlendParam.getBlendColorA()));
        } else if (blendMode == 2) {
            this.blendAlgorithmMask |= 20;
            this.summaryBlendParam.add(new ShaderBlendParam(5, this.bgBlendParam.getBlendColorA()));
            this.summaryBlendParam.add(new ShaderBlendParam(3, this.bgBlendParam.getBlendColorB()));
        } else if (blendMode == 3) {
            this.blendAlgorithmMask |= 5;
            this.summaryBlendParam.add(new ShaderBlendParam(1, this.bgBlendParam.getBlendColorA()));
            this.summaryBlendParam.add(new ShaderBlendParam(3, this.bgBlendParam.getBlendColorB()));
        } else if (blendMode == 4) {
            this.blendAlgorithmMask |= 3;
            this.summaryBlendParam.add(new ShaderBlendParam(1, this.bgBlendParam.getBlendColorA()));
            this.summaryBlendParam.add(new ShaderBlendParam(2, this.bgBlendParam.getBlendColorB()));
        } else if (blendMode == 5) {
            this.blendAlgorithmMask |= 18;
            this.summaryBlendParam.add(new ShaderBlendParam(5, this.bgBlendParam.getBlendColorA()));
            this.summaryBlendParam.add(new ShaderBlendParam(2, this.bgBlendParam.getBlendColorB()));
        }
        int blendMode2 = this.fgBlendParam.getBlendMode();
        if (blendMode2 == 1) {
            this.blendAlgorithmMask |= 24;
            this.summaryBlendParam.add(new ShaderBlendParam(5, this.fgBlendParam.getBlendColorA()));
            this.summaryBlendParam.add(new ShaderBlendParam(4, this.fgBlendParam.getBlendColorB()));
        } else if (blendMode2 == 2) {
            this.blendAlgorithmMask |= 20;
            this.summaryBlendParam.add(new ShaderBlendParam(3, this.fgBlendParam.getBlendColorA()));
            this.summaryBlendParam.add(new ShaderBlendParam(5, this.fgBlendParam.getBlendColorB()));
        } else if (blendMode2 == 3) {
            this.blendAlgorithmMask |= 18;
            this.summaryBlendParam.add(new ShaderBlendParam(2, this.fgBlendParam.getBlendColorA()));
            this.summaryBlendParam.add(new ShaderBlendParam(5, this.fgBlendParam.getBlendColorB()));
        } else if (blendMode2 == 4) {
            this.blendAlgorithmMask |= 18;
            this.summaryBlendParam.add(new ShaderBlendParam(5, this.fgBlendParam.getBlendColorA()));
            this.summaryBlendParam.add(new ShaderBlendParam(2, this.fgBlendParam.getBlendColorB()));
        }
        ArrayList<ShaderBlendParam> arrayList = this.multiBlendParam;
        if (arrayList != null) {
            this.summaryBlendParam.addAll(arrayList);
            int size2 = arrayList.size();
            i = 0;
            int i4 = 0;
            while (i4 < size2) {
                ShaderBlendParam shaderBlendParam = arrayList.get(i4);
                i4++;
                switch (shaderBlendParam.getMode()) {
                    case 1:
                        i |= 1;
                        break;
                    case 2:
                        i |= 2;
                        break;
                    case 3:
                        i |= 4;
                        break;
                    case 4:
                        i |= 8;
                        break;
                    case 5:
                        i |= 16;
                        break;
                    case 6:
                        i |= 32;
                        break;
                    case 7:
                        i |= 64;
                        break;
                    case 8:
                        i |= 128;
                        break;
                    case 9:
                        i |= 256;
                        break;
                    case 10:
                        i |= 512;
                        break;
                }
            }
        } else {
            i = 0;
        }
        int i5 = this.blendAlgorithmMask | i;
        this.blendAlgorithmMask = i5;
        if (i5 != i2 || this.summaryBlendParam.size() != size || z) {
            try {
                try {
                    TraceUtilsKt.addDebugTrace(8L, "updateShader(" + this.drawableId + ')', new Function0() { // from class: com.oplus.posteffect.agsl.DrawableShader$rebuildShader$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            RuntimeShader runtimeShader;
                            StringBuilder sb = this.this$0.shaderStringBuilder;
                            DrawableShader drawableShader = this.this$0;
                            BlurDrawableShaderBaseStringKt.buildShaderString(sb, drawableShader.blendAlgorithmMask, drawableShader.summaryBlendParam.size(), this.this$0.mCornerParams.getType(), this.this$0.metaBallParams.valid, this.this$0.getAllEffects());
                            DrawableShader drawableShader2 = this.this$0;
                            if (DrawableShader.supportsCachedRuntimeShader) {
                                runtimeShader = OplusRuntimeShader.createRuntimeShader(drawableShader2.shaderStringBuilder.toString(), DrawableShader.Companion.getUSE_RUNTIME_SHADER_CACHED());
                                this.this$0.setBaseUniform(runtimeShader);
                            } else {
                                Log.w(DrawableShader.TAG, "Lower than target osdk version, potential performance risk.");
                                runtimeShader = new RuntimeShader(this.this$0.shaderStringBuilder.toString());
                                this.this$0.setBaseUniform(runtimeShader);
                            }
                            drawableShader2.shader = runtimeShader;
                            return Unit.INSTANCE;
                        }
                    });
                } catch (IllegalArgumentException e) {
                    Log.e(TAG, "rebuildShader fail. e = " + e.getMessage() + ", ShaderString = " + ((Object) this.shaderStringBuilder));
                } catch (NullPointerException e2) {
                    Log.e(TAG, "rebuildShader fail. e = " + e2.getMessage());
                }
            } finally {
                StringsKt__StringBuilderJVMKt.clear(this.shaderStringBuilder);
            }
        }
        setEnableBlend(this.enableBlend);
        setShaderBlendParams(ShaderBlendParam.Companion.toFloatArray(this.summaryBlendParam));
        setMetaBallParams(this.metaBallParams);
        RuntimeShader runtimeShader = this.shader;
        if (runtimeShader == null) {
            return;
        }
        Collection<IShaderEffect> collectionValues = this.effects.values();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : collectionValues) {
            if (((IShaderEffect) obj).isEnabled()) {
                arrayList2.add(obj);
            }
        }
        int size3 = arrayList2.size();
        while (i3 < size3) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            ((IShaderEffect) obj2).pushUniforms(runtimeShader);
        }
    }

    public final boolean setCorner(CornerParams cornerParams) {
        if (Intrinsics.areEqual(this.mCornerParams, cornerParams)) {
            return false;
        }
        RuntimeShader runtimeShader = this.shader;
        if (runtimeShader == null) {
            return true;
        }
        setCorner(runtimeShader, cornerParams);
        return true;
    }

    public final void setSize(float f, float f2) {
        RuntimeShader runtimeShader = this.shader;
        if (runtimeShader != null) {
            setSize(runtimeShader, f, f2);
        }
    }

    public final void setMatrix(Matrix matrix, PointF pointF) {
        RuntimeShader shaderOrNull = getShaderOrNull();
        if (shaderOrNull != null) {
            setMatrix(shaderOrNull, matrix, pointF);
        }
    }
}
