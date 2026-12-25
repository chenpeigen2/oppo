package com.oplus.posteffect.agsl;

import kotlin.text.StringsKt__IndentKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class BlurDrawableShaderBlendStringKt {
    private static final String BLUR_DRAWABLE_SHADER_STRING_ALGORITHM_DODGE = "\n    vec4 colorDodgeBlend(vec4 src, vec4 dst) {\n        float alpha_out = src.a + dst.a - src.a * dst.a;\n        vec3 color_out = vec3(0.0);\n        for (int i = 0; i < 3; i++) {\n            if (dst[i] == 0.0) {\n                color_out[i] = src[i] * (1.0 - dst.a);\n            } else {\n                float c = abs(src.a - src[i]);\n                if (c == 0.0) {\n                    color_out[i] = src.a * dst.a + src[i] * (1.0 - dst.a) + dst[i] * (1.0 - src.a);\n                } else {\n                    c = min(dst.a, (dst[i] * src.a) / (c + 0.00000001));\n                    color_out[i] = (c * src.a + src[i] * (1.0 - dst.a)) + dst[i] * (1.0 - src.a);\n                }\n            }\n        }\n        return vec4(color_out, alpha_out);\n    }";
    private static final String BLUR_DRAWABLE_SHADER_STRING_ALGORITHM_DODGE_BG = "\n    float colorDodge(float s, float d) {return d / (1.0 - s + 0.00000001);}\n    vec3 colorDodge(vec3 s, vec3 d) {\n        vec3 c;c.x = colorDodge(s.x,d.x);c.y = colorDodge(s.y,d.y);c.z = colorDodge(s.z,d.z);return c;\n    }";
    private static final String BLUR_DRAWABLE_SHADER_STRING_ALGORITHM_LIGHTER = "\n    vec4 lighter(vec4 src, vec4 dst) {\n        float r = (1.0 - dst.a) * src.r + (1.0 - src.a) * dst.r + max(src.r, dst.r);\n        float g = (1.0 - dst.a) * src.g + (1.0 - src.a) * dst.g + max(src.g, dst.g);\n        float b = (1.0 - dst.a) * src.b + (1.0 - src.a) * dst.b + max(src.b, dst.b);\n        float a = src.a + dst.a  - src.a * dst.a;\n        return vec4(r, g, b, a);\n    }";
    private static final String BLUR_DRAWABLE_SHADER_STRING_ALGORITHM_LUMINOSITY = "\n    vec3 luminosity( vec3 s, vec3 d ) {\n        float dLum = dot(d, vec3(0.3, 0.59, 0.11));\n        float sLum = dot(s, vec3(0.3, 0.59, 0.11));\n        float lum = sLum - dLum;\n        vec3 c = d + lum;\n        float minC = min(min(c.x, c.y), c.z);\n        float maxC = max(max(c.x, c.y), c.z);\n        if(minC < 0.0) return sLum + ((c - sLum) * sLum) / (sLum - minC);\n        else if(maxC > 1.0) return sLum + ((c - sLum) * (1.0 - sLum)) / (maxC - sLum);\n        else return c;\n    }";
    private static final String BLUR_DRAWABLE_SHADER_STRING_ALGORITHM_OVERLAY = "\n    float overlay(float s, float d) {\n        return (d < 0.5) ? 2.0 * s * d : 1.0 - 2.0 * (1.0 - s) * (1.0 - d);\n    }\n    vec3 overlay(vec3 s, vec3 d) {\n        vec3 c;c.x = overlay(s.x,d.x);c.y = overlay(s.y,d.y);c.z = overlay(s.z,d.z);return c;\n    }";
    private static final String BLUR_DRAWABLE_SHADER_STRING_ALGORITHM_PLUS_DARKER = "\n    vec4 plusDarker(vec4 src, vec4 dst) {\n        float r = clamp(src.r + dst.r - 1.0, 0.0, 1.0);\n        float g = clamp(src.g + dst.g - 1.0, 0.0, 1.0);\n        float b = clamp(src.b + dst.b - 1.0, 0.0, 1.0);\n        float a = clamp(src.a + dst.a - 1.0, 0.0, 1.0);\n        return vec4(r, g , b, a);\n    }";
    private static final String BLUR_DRAWABLE_SHADER_STRING_ALGORITHM_PLUS_LIGHTER = "\n    vec4 plusLighter(vec4 src, vec4 dst) {\n        float r = clamp(src.r + dst.r, 0.0, 1.0);\n        float g = clamp(src.g + dst.g, 0.0, 1.0);\n        float b = clamp(src.b + dst.b, 0.0, 1.0);\n        float a = clamp(src.a + dst.a, 0.0, 1.0);\n        return vec4(r, g , b, a);\n    }";
    private static final String BLUR_DRAWABLE_SHADER_STRING_ALGORITHM_SATURATION = "\n    vec3 rgb2hsv(vec3 c) {\n        vec4 K = vec4(0.0, -1.0 / 3.0, 2.0 / 3.0, -1.0);\n        vec4 p = mix(vec4(c.bg, K.wz), vec4(c.gb, K.xy), step(c.b, c.g));\n        vec4 q = mix(vec4(p.xyw, c.r), vec4(c.r, p.yzx), step(p.x, c.r));\n        float d = q.x - min(q.w, q.y);\n        float e = 1.0e-10;\n        return vec3(abs(q.z + (q.w - q.y) / (6.0 * d + e)), d / (q.x + e), q.x);\n    }\n    vec3 hsv2rgb(vec3 c) {\n        vec4 K = vec4(1.0, 2.0 / 3.0, 1.0 / 3.0, 3.0);\n        vec3 p = abs(fract(c.xxx + K.xyz) * 6.0 - K.www);\n        return c.z * mix(K.xxx, clamp(p - K.xxx, 0.0, 1.0), c.y);\n    }\n    vec4 saturation(vec4 src, vec4 dst) {\n        float a = src.a + dst.a - src.a * dst.a;\n        vec3 srcHsv = rgb2hsv(src.rgb);\n        vec3 dstHsv = rgb2hsv(dst.rgb);\n        dstHsv.y = srcHsv.y;\n        return vec4(hsv2rgb(dstHsv), a);\n    }";
    private static final String BLUR_DRAWABLE_SHADER_STRING_ALGORITHM_SOFT_LIGHT = "\n    float softLight(vec2 s, vec2 d) {\n        if (2.0*s.x <= s.y) {\n            return (d.x*d.x*(s.y - 2.0*s.x) / (d.y + 0.00000001)) + (1.0 - d.y)*s.x + d.x*(-s.y + 2.0*s.x + 1.0);\n        } else if (4.0 * d.x <= d.y) {\n            float DSqd = d.x*d.x;\n            float DCub = DSqd*d.x;\n            float DaSqd = d.y*d.y;\n            float DaCub = DaSqd*d.y;\n            return (DaSqd*(s.x - d.x*(3.0*s.y - 6.0*s.x - 1.0)) + 12.0*d.y*DSqd*(s.y - 2.0*s.x) - 16.0*DCub * (s.y - 2.0*s.x) - DaCub*s.x) / (DaSqd + 0.00000001);\n        } else {\n            return d.x*(s.y - 2.0*s.x + 1) + s.x - sqrt(d.y*d.x)*(s.y - 2.0*s.x) - d.y*s.x;\n        }\n    }\n    vec4 soft_light(vec4 src, vec4 dst) {\n        if (dst.a == 0.0) { return src; }\n        float a = src.a + (1.0 - src.a) * dst.a;\n        float r = softLight(vec2(src.r, src.a), vec2(dst.r, dst.a));\n        float g = softLight(vec2(src.g, src.a), vec2(dst.g, dst.a));\n        float b = softLight(vec2(src.b, src.a), vec2(dst.b, dst.a));\n        return vec4(clamp(r, 0.0, 1.0), clamp(g, 0.0, 1.0), clamp(b, 0.0, 1.0), a);\n    }";
    public static final String BLUR_DRAWABLE_SHADER_UNIFORM_MULTI_BLEND_PARAMS = "u_multiBlendParams";

    public static final void appendBlendAlgorithmMethodString(StringBuilder sb, int i) {
        if ((i & 2) != 0) {
            sb.append(BLUR_DRAWABLE_SHADER_STRING_ALGORITHM_OVERLAY);
        }
        if ((i & 4) != 0) {
            sb.append(BLUR_DRAWABLE_SHADER_STRING_ALGORITHM_DODGE_BG);
        }
        if ((i & 8) != 0) {
            sb.append(BLUR_DRAWABLE_SHADER_STRING_ALGORITHM_DODGE);
        }
        if ((i & 16) != 0) {
            sb.append(BLUR_DRAWABLE_SHADER_STRING_ALGORITHM_LUMINOSITY);
        }
        if ((i & 32) != 0) {
            sb.append(BLUR_DRAWABLE_SHADER_STRING_ALGORITHM_LIGHTER);
        }
        if ((i & 64) != 0) {
            sb.append(BLUR_DRAWABLE_SHADER_STRING_ALGORITHM_SATURATION);
        }
        if ((i & 128) != 0) {
            sb.append(BLUR_DRAWABLE_SHADER_STRING_ALGORITHM_SOFT_LIGHT);
        }
        if ((i & 256) != 0) {
            sb.append(BLUR_DRAWABLE_SHADER_STRING_ALGORITHM_PLUS_DARKER);
        }
        if ((i & 512) != 0) {
            sb.append(BLUR_DRAWABLE_SHADER_STRING_ALGORITHM_PLUS_LIGHTER);
        }
    }

    public static final void appendBlendMainMethodString(StringBuilder sb, int i, int i2) {
        sb.append("if (uEnableBlend != 0) {");
        if (i != 0 && i2 > 0) {
            sb.append(StringsKt__IndentKt.trimIndent("\n            for (int i = 0; i < " + (i2 * 5) + "; i += 5) {\n                outputCol = doBlend(outputCol, u_multiBlendParams[i], \n                    vec4(u_multiBlendParams[i + 1], u_multiBlendParams[i + 2], u_multiBlendParams[i + 3], u_multiBlendParams[i + 4])\n                );}"));
        }
        sb.append("}");
    }

    public static final void appendBlendOption(String str, StringBuilder sb, boolean z) {
        sb.append(StringsKt__IndentKt.trimIndent((z ? "" : BlurDrawableShaderBaseStringKt.STRING_ELSE).concat(str)));
    }

    public static final void appendBlendOptionMethodString(StringBuilder sb, int i) {
        if (i == 0) {
            return;
        }
        sb.append("vec4 doBlend(vec4 col, float blendMode, vec4 blendColor) {");
        boolean z = true;
        boolean z2 = false;
        if ((i & 1) != 0) {
            appendBlendOption("if (blendMode == 1) { col.xyz = mix(col.xyz, blendColor.xyz, blendColor.w);}", sb, true);
            z = false;
        }
        if ((i & 2) != 0) {
            appendBlendOption("if (blendMode == 2) { col.xyz = mix(col.xyz, overlay(blendColor.xyz, col.xyz), blendColor.w);}", sb, z);
            z = false;
        }
        if ((i & 4) != 0) {
            appendBlendOption("if (blendMode == 3) { col.xyz = mix(col.xyz, colorDodge(blendColor.xyz, col.xyz), blendColor.w);}", sb, z);
            z = false;
        }
        if ((i & 8) != 0) {
            appendBlendOption("if (blendMode == 4) { col = colorDodgeBlend(blendColor, col);}", sb, z);
            z = false;
        }
        if ((i & 16) != 0) {
            appendBlendOption("if (blendMode == 5) { col.xyz = mix(col.xyz, luminosity(blendColor.xyz, col.xyz), blendColor.w);}", sb, z);
            z = false;
        }
        if ((i & 32) != 0) {
            appendBlendOption("if (blendMode == 6) { col = lighter(blendColor, col);}", sb, z);
            z = false;
        }
        if ((i & 64) != 0) {
            appendBlendOption("if (blendMode == 7) { col = saturation(blendColor, col);}", sb, z);
            z = false;
        }
        if ((i & 128) != 0) {
            appendBlendOption("if (blendMode == 8) { col = soft_light(blendColor, col);}", sb, z);
            z = false;
        }
        if ((i & 256) != 0) {
            appendBlendOption("if (blendMode == 9) { col = plusDarker(blendColor, col);}", sb, z);
        } else {
            z2 = z;
        }
        if ((i & 512) != 0) {
            appendBlendOption("if (blendMode == 10) {col = plusLighter(blendColor, col);}", sb, z2);
        }
        sb.append("return col;}");
    }
}
