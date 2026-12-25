package com.oplus.posteffect.agsl;

import com.oplus.posteffect.params.CornerType;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.text.StringsKt__IndentKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class BlurDrawableShaderCornerStringKt {
    public static final String BLUR_DRAWABLE_SHADER_STRING_ALGORITHM_CORNER_CONIC = "\n    float cubicBezierDistance(float2 p, float2 p0, float2 p1, float2 p2, float2 p3) {\n        // 将贝塞尔转换为幂基形式：B(t) = c0 + c1 t + c2 t^2 + c3 t^3\n        float2 c0 = p0;\n        float2 c1 = 3.0 * (p1 - p0);\n        float2 c2 = 3.0 * (p2 - 2.0 * p1 + p0);\n        float2 c3 = p3 - 3.0 * p2 + 3.0 * p1 - p0;\n        float t = 0.5; // 初始值\n        for (int i = 0; i < 10; i++) {\n            float2 Bt   = ((c3 * t + c2) * t + c1) * t + c0;\n            float2 dBt  = (3.0 * c3 * t + 2.0 * c2) * t + c1;\n            float2 ddBt = 6.0 * c3 * t + 2.0 * c2;\n            float2 r    = Bt - p;\n            // E(t) = |B(t)-p|^2 的一阶、二阶导\n            float f1 = dot(dBt, r);\n            float f2 = dot(ddBt, r) + dot(dBt, dBt);\n            // 避免除零\n            float denom = max(f2, 1e-4);\n            t = clamp(t - f1 / denom, 0.0, 1.0);\n        }\n        float2 Bt = ((c3 * t + c2) * t + c1) * t + c0;\n        float2 re = Bt - p;\n        float2 tangent = (3.0 * c3 * t + 2.0 * c2) * t + c1;\n        float2 normal = float2(-tangent.y, tangent.x);\n        float2 normalizedNormal = normalize(normal);\n        float dis = length(re);\n        return dot(re, normalizedNormal) > 0.0 ? dis : -dis;\n    }\n    float sdBezierDistance(float2 p, float2 b, float corner, float weight) {\n        float sdf = 0.0;\n        float cc = corner;\n        if(any(lessThanEqual(abs(p), b - cc)) || cc <= 0.01) {\n            sdf = RBox(p, b, cc);\n        }else{\n            float point  = max(cc*weight*0.5,0.001);\n            sdf = cubicBezierDistance(abs(p)-b+cc,float2(cc, 0.0), float2(cc, point), float2(point, cc),float2(0.0, cc));\n        }\n        return sdf;\n    }\n";
    public static final String BLUR_DRAWABLE_SHADER_STRING_ALGORITHM_CORNER_FULL = "\n    float RBox(float2 p,float2 b,float r){\n        float2 q=abs(p)-b+r;\n        return min(max(q.x,q.y),0.)+length(max(q,0.))-r;\n    }\n";
    public static final String BLUR_DRAWABLE_SHADER_STRING_ALGORITHM_CORNER_G2 = "\n    float smoothAbs(float x, float k) {\n        return sqrt(x * x + k * k);\n    }\n    float smoothMaxSqrt(float a, float b, float k) {\n        float d = a - b;\n        return 0.5 * (a + b + sqrt(d * d + k * k));\n    }\n    float sdCapsule(float2 pLocal, float2 halfSize) {\n        bool isVertical = halfSize.x < halfSize.y;\n        float2 hs = isVertical ? halfSize.yx : halfSize;\n        float2 pl = isVertical ? pLocal.yx : pLocal;\n\n        float2 q = float2(smoothAbs(pl.x, kAbs), smoothAbs(pl.y, kAbs));\n        float r = hs.y;\n        float a = max(hs.x - r, 0.0);\n\n        // float scale = r / max(rRef, 1e-3);\n        float scale = r * 0.0125;\n        float kMaxEff = kMax * scale;\n        float xBandEff = junctionXBand * scale;\n        float yBandEff = junctionYBand * scale;\n\n        float s = q.x - a;\n        float xHard = max(s, 0.0);\n        float xSoft = (kMaxEff > 0.0) ? smoothMaxSqrt(s, 0.0, kMaxEff) : xHard;\n        float wx = 1.0 - smoothstep(0.0, max(xBandEff, 1e-3), abs(s));\n        float wy = smoothstep(r - max(yBandEff, 1e-3), r, q.y);\n        // float w = pow(clamp(wx * wy, 0.0, 1.0), junctionPower);\n        float w = clamp(wx * wy, 0.0, 1.0);\n        float x = mix(xHard, xSoft, w);\n        return length(float2(x, q.y)) - r;\n    }\n    float powFast(float x, float n) {\n        // 保护极小值，防止 log2(0)\n        x = max(x, 1e-8);\n        return exp2(log2(x) * n);\n    }\n    float lpNorm(float2 v, float n) {\n        v = abs(v);\n        float m = max(v.x, v.y);\n        if (m < 1e-8) return 0.0;\n        float2 u = v / m;\n        float s = powFast(u.x, n) + powFast(u.y, n);\n        return m * exp2(log2(max(s, EPS)) / n);\n    }\n    float lpNorm4(float2 v) {\n        v = abs(v);\n        float2 v2 = v * v;\n        float2 v4 = v2 * v2;\n        return sqrt(sqrt(max(v4.x + v4.y, 0.0)));\n    }\n    float sdRoundRect(float2 p, float2 halfSize, float r, float n) {\n        float2 q = abs(p) - halfSize + float2(r);\n        float nClamped = max(n, 2.0);\n        float dCorner = (abs(nClamped - 4.0) < 1e-3) ? lpNorm4(max(q, 0.0)) : lpNorm(max(q, 0.0), nClamped);\n        if (q.x > 0.0 && q.y > 0.0) return dCorner - r;\n        else return max(q.x, q.y) - r;\n    }\n    float smoothSDF_D(float2 p, float2 b, float corner, float weight){\n        float rectSdf = 0.0;\n        float d_corner_zone = 0.0;\n        if (weight  < 2.0) {\n            if(weight  > 1.005){\n                float t = smoothstep(2.0, 1.0, weight);\n                float d_G2 = sdRoundRect( p, b, corner, 2.0);\n                float d_Capsule = sdCapsule( p, b);\n                rectSdf = mix(d_G2, d_Capsule, t);\n            }\n            else\n            {\n                rectSdf = sdCapsule( p, b);\n            }\n        } else {\n            rectSdf = sdRoundRect( p, b, corner, weight);\n        }\n        // 计算抗锯齿因子 (注意区间：从直线区走向圆角区)\n        return rectSdf;\n    }\n    ";
    public static final String BLUR_DRAWABLE_SHADER_STRING_ALGORITHM_CORNER_G2_CONSTANTS = "\n    const float DEFAULT_TRANSITION_PIXELS = 4.0;\n    const float kAbs = 1.0;\n    const float rRef = 80.0;\n    const float kMax = 26.6;\n    const float junctionXBand = 70.0;\n    const float junctionYBand = 60.0;\n    const float junctionPower = 1.0;\n";

    public static final void appendCornerAlgorithmConstantsString(StringBuilder sb, CornerType cornerType) {
        String str;
        int iOrdinal = cornerType.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            str = "";
        } else {
            if (iOrdinal != 3) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            str = BLUR_DRAWABLE_SHADER_STRING_ALGORITHM_CORNER_G2_CONSTANTS;
        }
        sb.append(StringsKt__IndentKt.trimIndent(str));
    }

    public static final void appendCornerAlgorithmMethodString(StringBuilder sb, CornerType cornerType) {
        String str;
        sb.append("float RBox(float2 p,float2 b,float r){\n    float2 q=abs(p)-b+r;\n    return min(max(q.x,q.y),0.)+length(max(q,0.))-r;\n}");
        int iOrdinal = cornerType.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            str = "";
        } else if (iOrdinal == 2) {
            str = BLUR_DRAWABLE_SHADER_STRING_ALGORITHM_CORNER_CONIC;
        } else {
            if (iOrdinal != 3) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            str = BLUR_DRAWABLE_SHADER_STRING_ALGORITHM_CORNER_G2;
        }
        sb.append(StringsKt__IndentKt.trimIndent(str));
    }
}
