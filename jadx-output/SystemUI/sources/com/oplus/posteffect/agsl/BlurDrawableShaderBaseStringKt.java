package com.oplus.posteffect.agsl;

import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.oplus.posteffect.agsl.effects.IShaderEffect;
import com.oplus.posteffect.agsl.effects.ShaderBuildContext;
import com.oplus.posteffect.params.CornerType;
import com.oplus.posteffect.util.TraceUtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringBuilderJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class BlurDrawableShaderBaseStringKt {
    public static final String BLUR_DRAWABLE_SHADER_STRING_FUN_GETCOLOR = "\n    vec4 getColor(CommonDataRect rectData){\n        vec4 resultColor = vec4(0.0);\n\n        float type = u_colorArray[0];\n        float numColor = u_colorArray[1];\n        if(numColor <= 1.5){\n            resultColor = vec4(u_colorArray[2], u_colorArray[3], u_colorArray[4], u_colorArray[5]);\n            return resultColor;\n        }\n\n        vec2 halfSize = rectData.halfSize;\n        vec2 u_size = halfSize*2.0;\n        vec2 pos = rectData.pos;\n\n        vec2 dir = vec2(1.0, 0.0);\n        vec2 origin = vec2(0.0, 0.0);\n\n        if(type < 0.5){\n            dir = vec2(0.0, -u_size.y);\n            origin = vec2(0.0, halfSize.y);\n        }else if(type < 1.5){\n            dir = vec2(-u_size.x, -u_size.y);\n            origin = vec2(halfSize.x, halfSize.y);\n        }else if(type < 2.5){\n            dir = vec2(-u_size.x, 0.0);\n            origin = vec2(halfSize.x, 0.0);\n        }else if(type < 3.5){\n            dir = vec2(-u_size.x, u_size.y);\n            origin = vec2(halfSize.x, -halfSize.y);\n        }else if(type < 4.5){\n            dir = vec2(0.0, u_size.y);\n            origin = vec2(0.0, -halfSize.y);\n        }else if(type < 5.5){\n            dir = vec2(u_size.x, u_size.y);\n            origin = vec2(-halfSize.x, -halfSize.y);\n        }else if(type < 6.5){\n            dir = vec2(u_size.x, 0.0);\n            origin = vec2(-halfSize.x, 0.0);\n        }else if(type < 7.5){\n            dir = vec2(u_size.x, -u_size.y);\n            origin = vec2(-halfSize.x, halfSize.y);\n        }\n\n        float valueDot = dot(pos-origin, normalize(dir))/max(length(dir),0.001)*(numColor-1.0);\n        vec4 col1 = vec4(u_colorArray[2], u_colorArray[3], u_colorArray[4], u_colorArray[5]);\n        vec4 col2 = vec4(u_colorArray[6], u_colorArray[7], u_colorArray[8], u_colorArray[9]);\n        vec4 col3 = vec4(u_colorArray[10], u_colorArray[11], u_colorArray[12], u_colorArray[13]);\n        vec4 col4 = vec4(u_colorArray[14], u_colorArray[15], u_colorArray[16], u_colorArray[17]);\n        if(valueDot<1.0){\n            resultColor = mix(col1,col2,valueDot);\n        }else if(valueDot<2.0){\n            resultColor = mix(col2,col3,valueDot-1.0);\n        }else{\n            resultColor = mix(col3,col4,valueDot-2.0);\n        }\n        // resultColor = vec4(vec3(valueDot), 1.0);\n        return resultColor;\n    }\n";
    public static final String BLUR_DRAWABLE_SHADER_STRING_FUN_RANDOM = "\n    float random(float2 st) {\n        return fract(sin(dot(st.yx,float2(79.1214,78.233)))*43760.5453);\n    }\n";
    public static final String BLUR_DRAWABLE_SHADER_STRING_FUN_SOFT_LIGHT = "\n    float softLight(float A,float B) {\n        float l=B-(1.-2.*A)*B*(1.-B);\n        float h=B+(2.*A-1.)*(sqrt(B)-B);\n        return mix(l,h,step(.5,A));\n    }\n";
    public static final String BLUR_DRAWABLE_SHADER_STRING_GETCOMMONDATARECT_METHOD_PART1 = "\n    CommonDataRect getCommonDataRect(float2 coords) {\n        CommonDataRect rectData;\n        rectData.halfResolution = float2(u_commonArray[0], u_commonArray[1]);\n";
    public static final String BLUR_DRAWABLE_SHADER_STRING_GETCOMMONDATARECT_METHOD_PART2_DISABLEMETABALL = "\n        rectData.pos = coords.xy - float2(u_commonArray[2], u_commonArray[3]);\n            rectData.halfSize = float2(u_commonArray[4], u_commonArray[5]);\n            rectData.coner =  u_commonArray[6];\n            rectData.weight = u_commonArray[7];\n";
    public static final String BLUR_DRAWABLE_SHADER_STRING_GETCOMMONDATARECT_METHOD_PART2_ENABLEMETABALL = "\n        if(u_ballIndex == 1){\n            rectData.pos = coords.xy - float2(u_ball1Array[0], u_ball1Array[1]);\n            rectData.halfSize =  float2(u_ball1Array[2], u_ball1Array[3]);\n            rectData.coner =  u_ball1Array[4];\n            rectData.weight = u_ball1Array[5];\n        } else if(u_ballIndex == 2){\n            rectData.pos = coords.xy - float2(u_ball2Array[0], u_ball2Array[1]);\n            rectData.halfSize =  float2(u_ball2Array[2], u_ball2Array[3]);\n            rectData.coner =  u_ball2Array[4];\n            rectData.weight = u_ball2Array[5];\n        } else if(u_ballIndex == 3){\n            rectData.pos = coords.xy - float2(u_ball3Array[0], u_ball3Array[1]);\n            rectData.halfSize =  float2(u_ball3Array[2], u_ball3Array[3]);\n            rectData.coner =  u_ball3Array[4];\n            rectData.weight = u_ball3Array[5];\n        }\n";
    public static final String BLUR_DRAWABLE_SHADER_STRING_GETCOMMONDATARECT_METHOD_PART3 = "\n        return rectData;}\n";
    public static final String BLUR_DRAWABLE_SHADER_STRING_HEAD_UNIFORMS_NORMAL = "\n    uniform shader uniBDFBitmap;\n    uniform int uEnableMetaBall;\n    uniform float2 u_size;\n    uniform float u_colorArray[20];\n    uniform float u_corner;\n    uniform float u_weight;\n    uniform float u_commonArray[8];\n    uniform int uEnableBlend;\n    uniform float3x3 uMatrix;\n    uniform float4 uMatrixParams;\n";
    public static final String BLUR_DRAWABLE_SHADER_STRING_MAIN_METHOD_BITMAP_SAMPLING = "\n    float2 matrixScale = max(float2(0.0000001), float2(uMatrixParams[0], uMatrixParams[1]));\n    float2 matrixTrans = float2(uMatrixParams[2], uMatrixParams[3]);\n    float2 mapCoords = (uMatrix * float3((position - matrixTrans) / matrixScale / matrixScale, 0.0)).xy;\n    half4 outputCol = half4(uniBDFBitmap.eval(mapCoords).rgb, 1.0);\n";
    public static final String BLUR_DRAWABLE_SHADER_STRING_MAIN_METHOD_COMMON_DATA = "\n    half4 rawCol = outputCol;\n    float2 coords = float2(position.x, u_commonArray[1]*2.0-position.y);\n    CommonDataRect rectData = getCommonDataRect(coords);\n    half4 inputColor = getColor(rectData);\n    outputCol = mix(outputCol, half4(inputColor.rgb, 1.0), inputColor.a);\n";
    public static final String BLUR_DRAWABLE_SHADER_STRING_MAIN_METHOD_SDF_ANTI = "\n     float shape = smoothstep(0.0, -ANTIALIASING, shapeResult.sdf)*shapeResult.mix_c;\n//     return half4((sin(shapeResult.sdf)+1.0)*0.5,shape,0.0,1.0);\n     if(shape < EPS){\n        return half4(0.0);\n     }\n";
    public static final String BLUR_DRAWABLE_SHADER_STRING_MAIN_METHOD_SDF_DISABLEMETABALL_PART1 = "\n    float sdf = 1.0;\n    float mix_c = 1.0;\n";
    public static final String BLUR_DRAWABLE_SHADER_STRING_MAIN_METHOD_SDF_DISABLEMETABALL_PART2_CONIC = "\n    sdf = sdBezierDistance(rectData.pos, rectData.halfSize, rectData.coner, rectData.weight);\n";
    public static final String BLUR_DRAWABLE_SHADER_STRING_MAIN_METHOD_SDF_DISABLEMETABALL_PART2_FULL = "\n    sdf = RBox(rectData.pos, rectData.halfSize, rectData.coner);\n";
    public static final String BLUR_DRAWABLE_SHADER_STRING_MAIN_METHOD_SDF_DISABLEMETABALL_PART2_G2 = "\n    sdf = smoothSDF_D(rectData.pos, rectData.halfSize, rectData.coner, rectData.weight);\n";
    public static final String BLUR_DRAWABLE_SHADER_STRING_MAIN_METHOD_SDF_DISABLEMETABALL_PART3 = "\n    ShapeResult shapeResult = ShapeResult(sdf, mix_c);\n";
    public static final String BLUR_DRAWABLE_SHADER_STRING_MAIN_METHOD_SDF_ENABLEMETABALL = "\n    ShapeResult shapeResult = getRoundedMetaballSDF(coords, rectData);\n";
    public static final String BLUR_DRAWABLE_SHADER_STRING_NORMAL_CONSTANTS = "\n    const float EPS = 1e-6;\n    const float PI = 3.1415926;\n    const float ANTIALIASING = 1.5;\n";
    public static final String BLUR_DRAWABLE_SHADER_STRING_NORMAL_STRUCTS = "\n    struct CommonDataRect{\n        float2 halfResolution;\n        float2 pos;\n        float2 halfSize;\n        float coner;\n        float weight;\n   };\n   struct ShapeResult {float sdf;float mix_c;};\n";
    public static final String BLUR_DRAWABLE_SHADER_UNIFORM_BITMAP = "uniBDFBitmap";
    public static final String BLUR_DRAWABLE_SHADER_UNIFORM_COLOR = "u_colorArray";
    public static final String BLUR_DRAWABLE_SHADER_UNIFORM_COMMON_ARRAY = "u_commonArray";
    public static final String BLUR_DRAWABLE_SHADER_UNIFORM_ENABLE_BLEND = "uEnableBlend";
    public static final String BLUR_DRAWABLE_SHADER_UNIFORM_ENABLE_META_BALL = "uEnableMetaBall";
    public static final String BLUR_DRAWABLE_SHADER_UNIFORM_MATRIX = "uMatrix";
    public static final String BLUR_DRAWABLE_SHADER_UNIFORM_MATRIX_PARAMS = "uMatrixParams";
    public static final String BLUR_DRAWABLE_SHADER_UNIFORM_SIZE = "u_size";
    public static final String STRING_ELSE = "else ";
    public static final String STRING_EMPTY = "";
    private static final String TAG = "BlurDrawableShaderBaseString";

    public static final void appendBaseMethodString(StringBuilder sb, boolean z) {
        ConstraintWidget$$ExternalSyntheticOutline0.m(sb, "vec4 getColor(CommonDataRect rectData){\n    vec4 resultColor = vec4(0.0);\n\n    float type = u_colorArray[0];\n    float numColor = u_colorArray[1];\n    if(numColor <= 1.5){\n        resultColor = vec4(u_colorArray[2], u_colorArray[3], u_colorArray[4], u_colorArray[5]);\n        return resultColor;\n    }\n\n    vec2 halfSize = rectData.halfSize;\n    vec2 u_size = halfSize*2.0;\n    vec2 pos = rectData.pos;\n\n    vec2 dir = vec2(1.0, 0.0);\n    vec2 origin = vec2(0.0, 0.0);\n\n    if(type < 0.5){\n        dir = vec2(0.0, -u_size.y);\n        origin = vec2(0.0, halfSize.y);\n    }else if(type < 1.5){\n        dir = vec2(-u_size.x, -u_size.y);\n        origin = vec2(halfSize.x, halfSize.y);\n    }else if(type < 2.5){\n        dir = vec2(-u_size.x, 0.0);\n        origin = vec2(halfSize.x, 0.0);\n    }else if(type < 3.5){\n        dir = vec2(-u_size.x, u_size.y);\n        origin = vec2(halfSize.x, -halfSize.y);\n    }else if(type < 4.5){\n        dir = vec2(0.0, u_size.y);\n        origin = vec2(0.0, -halfSize.y);\n    }else if(type < 5.5){\n        dir = vec2(u_size.x, u_size.y);\n        origin = vec2(-halfSize.x, -halfSize.y);\n    }else if(type < 6.5){\n        dir = vec2(u_size.x, 0.0);\n        origin = vec2(-halfSize.x, 0.0);\n    }else if(type < 7.5){\n        dir = vec2(u_size.x, -u_size.y);\n        origin = vec2(-halfSize.x, halfSize.y);\n    }\n\n    float valueDot = dot(pos-origin, normalize(dir))/max(length(dir),0.001)*(numColor-1.0);\n    vec4 col1 = vec4(u_colorArray[2], u_colorArray[3], u_colorArray[4], u_colorArray[5]);\n    vec4 col2 = vec4(u_colorArray[6], u_colorArray[7], u_colorArray[8], u_colorArray[9]);\n    vec4 col3 = vec4(u_colorArray[10], u_colorArray[11], u_colorArray[12], u_colorArray[13]);\n    vec4 col4 = vec4(u_colorArray[14], u_colorArray[15], u_colorArray[16], u_colorArray[17]);\n    if(valueDot<1.0){\n        resultColor = mix(col1,col2,valueDot);\n    }else if(valueDot<2.0){\n        resultColor = mix(col2,col3,valueDot-1.0);\n    }else{\n        resultColor = mix(col3,col4,valueDot-2.0);\n    }\n    // resultColor = vec4(vec3(valueDot), 1.0);\n    return resultColor;\n}", "float random(float2 st) {\n    return fract(sin(dot(st.yx,float2(79.1214,78.233)))*43760.5453);\n}", "float softLight(float A,float B) {\n    float l=B-(1.-2.*A)*B*(1.-B);\n    float h=B+(2.*A-1.)*(sqrt(B)-B);\n    return mix(l,h,step(.5,A));\n}", "CommonDataRect getCommonDataRect(float2 coords) {\n    CommonDataRect rectData;\n    rectData.halfResolution = float2(u_commonArray[0], u_commonArray[1]);");
        if (z) {
            sb.append("if(u_ballIndex == 1){\n    rectData.pos = coords.xy - float2(u_ball1Array[0], u_ball1Array[1]);\n    rectData.halfSize =  float2(u_ball1Array[2], u_ball1Array[3]);\n    rectData.coner =  u_ball1Array[4];\n    rectData.weight = u_ball1Array[5];\n} else if(u_ballIndex == 2){\n    rectData.pos = coords.xy - float2(u_ball2Array[0], u_ball2Array[1]);\n    rectData.halfSize =  float2(u_ball2Array[2], u_ball2Array[3]);\n    rectData.coner =  u_ball2Array[4];\n    rectData.weight = u_ball2Array[5];\n} else if(u_ballIndex == 3){\n    rectData.pos = coords.xy - float2(u_ball3Array[0], u_ball3Array[1]);\n    rectData.halfSize =  float2(u_ball3Array[2], u_ball3Array[3]);\n    rectData.coner =  u_ball3Array[4];\n    rectData.weight = u_ball3Array[5];\n}");
        } else {
            sb.append("rectData.pos = coords.xy - float2(u_commonArray[2], u_commonArray[3]);\n    rectData.halfSize = float2(u_commonArray[4], u_commonArray[5]);\n    rectData.coner =  u_commonArray[6];\n    rectData.weight = u_commonArray[7];");
        }
        sb.append("return rectData;}");
    }

    public static final void buildShaderString(StringBuilder sb, int i, int i2, CornerType cornerType, boolean z, List<? extends IShaderEffect> list) {
        String str;
        StringsKt__StringBuilderJVMKt.clear(sb);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((IShaderEffect) obj).isEnabled()) {
                arrayList.add(obj);
            }
        }
        List<IShaderEffect> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new BlurDrawableShaderBaseStringKt$buildShaderString$$inlined$sortedBy$1());
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
        Iterator it = listSortedWith.iterator();
        while (it.hasNext()) {
            arrayList2.add(((IShaderEffect) it.next()).getEffectName());
        }
        ShaderBuildContext shaderBuildContext = new ShaderBuildContext(cornerType, z, CollectionsKt___CollectionsKt.toSet(arrayList2));
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (IShaderEffect iShaderEffect : listSortedWith) {
            Pair pair = TuplesKt.to(iShaderEffect.getEffectName(), iShaderEffect.getStructuralKey());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        ShaderStringCacheKey shaderStringCacheKey = new ShaderStringCacheKey(i, i2, cornerType, z, linkedHashMap);
        String str2 = ShaderStringCache.INSTANCE.get(shaderStringCacheKey);
        if (str2 != null) {
            sb.append(str2);
            TraceUtilsKt.addDebugTrace(8L, "hit cache", new Function0() { // from class: com.oplus.posteffect.agsl.BlurDrawableShaderBaseStringKt$buildShaderString$1$1
                @Override // kotlin.jvm.functions.Function0
                public final /* bridge */ /* synthetic */ Object invoke() {
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        sb.append("uniform shader uniBDFBitmap;\nuniform int uEnableMetaBall;\nuniform float2 u_size;\nuniform float u_colorArray[20];\nuniform float u_corner;\nuniform float u_weight;\nuniform float u_commonArray[8];\nuniform int uEnableBlend;\nuniform float3x3 uMatrix;\nuniform float4 uMatrixParams;");
        if (i2 > 0) {
            sb.append("uniform float[" + (i2 * 5) + "] u_multiBlendParams;");
        }
        if (z) {
            BlurDrawableShaderMetaBallStringKt.appendMetaBallAlgorithmUniformsString(sb);
        }
        Iterator it2 = listSortedWith.iterator();
        while (it2.hasNext()) {
            ((IShaderEffect) it2.next()).appendHeaderUniforms(sb, shaderBuildContext);
        }
        sb.append("const float EPS = 1e-6;\nconst float PI = 3.1415926;\nconst float ANTIALIASING = 1.5;");
        sb.append(" struct CommonDataRect{\n     float2 halfResolution;\n     float2 pos;\n     float2 halfSize;\n     float coner;\n     float weight;\n};\nstruct ShapeResult {float sdf;float mix_c;};");
        BlurDrawableShaderCornerStringKt.appendCornerAlgorithmConstantsString(sb, cornerType);
        if (z) {
            BlurDrawableShaderMetaBallStringKt.appendMetaBallAlgorithmConstantsString(sb);
            BlurDrawableShaderMetaBallStringKt.appendMetaBallAlgorithmStructsString(sb);
        }
        Iterator it3 = listSortedWith.iterator();
        while (it3.hasNext()) {
            ((IShaderEffect) it3.next()).appendConstants(sb, shaderBuildContext);
        }
        Iterator it4 = listSortedWith.iterator();
        while (it4.hasNext()) {
            ((IShaderEffect) it4.next()).appendStructs(sb, shaderBuildContext);
        }
        appendBaseMethodString(sb, z);
        BlurDrawableShaderBlendStringKt.appendBlendAlgorithmMethodString(sb, i);
        BlurDrawableShaderBlendStringKt.appendBlendOptionMethodString(sb, i);
        BlurDrawableShaderCornerStringKt.appendCornerAlgorithmMethodString(sb, cornerType);
        if (z) {
            BlurDrawableShaderMetaBallStringKt.appendMetaBallAlgorithmMethodString(sb, cornerType);
        }
        Iterator it5 = listSortedWith.iterator();
        while (it5.hasNext()) {
            ((IShaderEffect) it5.next()).appendMethodDefinitions(sb, shaderBuildContext);
        }
        sb.append("half4 main(float2 position) {");
        Iterator it6 = listSortedWith.iterator();
        while (it6.hasNext()) {
            ((IShaderEffect) it6.next()).appendMainBeforePublicMainMethod(sb, shaderBuildContext);
        }
        sb.append("float2 matrixScale = max(float2(0.0000001), float2(uMatrixParams[0], uMatrixParams[1]));\nfloat2 matrixTrans = float2(uMatrixParams[2], uMatrixParams[3]);\nfloat2 mapCoords = (uMatrix * float3((position - matrixTrans) / matrixScale / matrixScale, 0.0)).xy;\nhalf4 outputCol = half4(uniBDFBitmap.eval(mapCoords).rgb, 1.0);");
        BlurDrawableShaderBlendStringKt.appendBlendMainMethodString(sb, i, i2);
        sb.append("half4 rawCol = outputCol;\nfloat2 coords = float2(position.x, u_commonArray[1]*2.0-position.y);\nCommonDataRect rectData = getCommonDataRect(coords);\nhalf4 inputColor = getColor(rectData);\noutputCol = mix(outputCol, half4(inputColor.rgb, 1.0), inputColor.a);");
        if (z) {
            sb.append("ShapeResult shapeResult = getRoundedMetaballSDF(coords, rectData);");
        } else {
            sb.append("float sdf = 1.0;\nfloat mix_c = 1.0;");
            int iOrdinal = cornerType.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                str = BLUR_DRAWABLE_SHADER_STRING_MAIN_METHOD_SDF_DISABLEMETABALL_PART2_FULL;
            } else if (iOrdinal == 2) {
                str = BLUR_DRAWABLE_SHADER_STRING_MAIN_METHOD_SDF_DISABLEMETABALL_PART2_CONIC;
            } else {
                if (iOrdinal != 3) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return;
                }
                str = BLUR_DRAWABLE_SHADER_STRING_MAIN_METHOD_SDF_DISABLEMETABALL_PART2_G2;
            }
            sb.append(StringsKt__IndentKt.trimIndent(str));
            sb.append("ShapeResult shapeResult = ShapeResult(sdf, mix_c);");
        }
        CornerType cornerType2 = CornerType.NONE;
        if (cornerType != cornerType2) {
            sb.append("     float shape = smoothstep(0.0, -ANTIALIASING, shapeResult.sdf)*shapeResult.mix_c;\n//     return half4((sin(shapeResult.sdf)+1.0)*0.5,shape,0.0,1.0);\n     if(shape < EPS){\n        return half4(0.0);\n     }");
        }
        Iterator it7 = listSortedWith.iterator();
        while (it7.hasNext()) {
            ((IShaderEffect) it7.next()).appendMainAfterPublicMainMethod(sb, shaderBuildContext);
        }
        Iterator it8 = listSortedWith.iterator();
        while (it8.hasNext()) {
            ((IShaderEffect) it8.next()).appendMainTail(sb, shaderBuildContext);
        }
        if (cornerType == cornerType2) {
            sb.append("return outputCol;}");
        } else {
            sb.append("return outputCol*shape;}");
        }
        ShaderStringCache.INSTANCE.put(shaderStringCacheKey, sb.toString());
    }
}
