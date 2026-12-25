package com.oplus.vfxsdk.common;

import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class COEAGSLTranslater {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final String translateGLSLToAGSLSimple(String str, boolean z, boolean z2) {
            String strReplace;
            String str2;
            String str3;
            String str4;
            Regex regex;
            int i;
            Matcher matcher = Pattern.compile("void\\s+main\\s*\\(.*\\)\\s*\\{").matcher(str);
            String str5 = "";
            int i2 = 0;
            if (matcher.find()) {
                int iEnd = matcher.end();
                int i3 = iEnd;
                int i4 = 1;
                while (i4 > 0 && i3 < str.length()) {
                    char cCharAt = str.charAt(i3);
                    if (cCharAt == '{') {
                        i4++;
                    } else if (cCharAt == '}') {
                        i4--;
                    }
                    i3++;
                }
                String string = StringsKt__StringsKt.trim(str.substring(iEnd, i3 - 1)).toString();
                StringBuilder sb = new StringBuilder("    runtimeShader_uv = (u_matResolution * vec3(FragCoord, 1.0)).xy / u_resolution.xy;\n    runtimeShader_FragCoord = vec4((u_matResolution * vec3(FragCoord, 1.0)).xy, 0.0, 1.0);\n    runtimeShader_FragCoord.y = u_resolution.y - runtimeShader_FragCoord.y; \n");
                sb.append(StringsKt__StringsKt.trim(string).toString());
                if (z) {
                    sb.append("\n    runtimeShader_FragColor.xyz *= runtimeShader_FragColor.a;\n");
                }
                sb.append("\n    return runtimeShader_FragColor;\n");
                strReplace = new Regex("void\\s+main\\s*\\(.*\\)\\s*\\{").replace(StringsKt__StringsJVMKt.replace(str, string, sb.toString(), false), "vec4 main(vec2 FragCoord) {");
            } else {
                strReplace = "";
            }
            List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) StringsKt__StringsKt.lines(strReplace));
            StringBuilder sb2 = new StringBuilder();
            Regex regex2 = new Regex("uniform\\s+mat3\\s+u_matResolution\\s*;");
            Regex regex3 = new Regex("uniform\\s+vec2\\s+u_resolution\\s*;");
            Regex regex4 = new Regex("uniform\\s+float\\s+u_time\\s*;");
            int i5 = 0;
            boolean z3 = false;
            boolean z4 = false;
            boolean z5 = false;
            int i6 = -1;
            int i7 = -1;
            for (String str6 : mutableList) {
                int i8 = i5 + 1;
                if (StringsKt__StringsJVMKt.startsWith(str6, "#version", false)) {
                    i6 = i5;
                } else if (StringsKt__StringsJVMKt.startsWith(str6, "precision", false)) {
                    i7 = i5;
                }
                if (regex3.containsMatchIn(str6)) {
                    z3 = true;
                }
                if (regex4.containsMatchIn(str6)) {
                    z4 = true;
                }
                i5 = i8;
                if (regex2.containsMatchIn(str6)) {
                    z5 = true;
                }
            }
            if (i6 != -1) {
                mutableList.set(i6, "// " + mutableList.get(i6) + "  // version directive is not needed in AGSL");
            }
            if (i7 != -1) {
                mutableList.set(i7, "// " + mutableList.get(i7) + "  // precision directive is not needed in AGSL");
            }
            Regex regex5 = new Regex("uniform\\s+sampler2D\\s+(\\w+);");
            int size = mutableList.size();
            for (int i9 = 0; i9 < size; i9++) {
                if (regex5.containsMatchIn((CharSequence) mutableList.get(i9))) {
                    MatchResult matchResultFind = regex5.find((CharSequence) mutableList.get(i9), 0);
                    matchResultFind.getClass();
                    String str7 = matchResultFind.getGroupValues().get(1);
                    mutableList.set(i9, regex5.replace((CharSequence) mutableList.get(i9), CarZone$$ExternalSyntheticOutline0.m("uniform shader ", str7, ";\nuniform vec2 ", str7, "_size;")));
                }
            }
            if (!z3) {
                mutableList.add(0, "uniform vec2 u_resolution;");
            }
            if (!z4) {
                mutableList.add(0, "uniform float u_time;");
            }
            if (!z5) {
                mutableList.add(0, "uniform mat3 u_matResolution;");
            }
            mutableList.add(0, "vec4 runtimeShader_FragCoord;");
            mutableList.add(0, "vec2 runtimeShader_uv;");
            mutableList.add(0, "vec4 runtimeShader_FragColor;");
            int size2 = mutableList.size();
            for (int i10 = 0; i10 < size2; i10++) {
                mutableList.set(i10, new Regex("gl_FragCoord").replace((CharSequence) mutableList.get(i10), "runtimeShader_FragCoord"));
            }
            Regex regex6 = new Regex("varying\\s+(vec\\d+)\\s+(\\w+);");
            Regex regex7 = new Regex("//\\s*RuntimeShader_uv");
            int size3 = mutableList.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size3) {
                    str2 = null;
                    break;
                }
                String str8 = (String) CollectionsKt___CollectionsKt.getOrNull(mutableList, i11 - 1);
                regex7.containsMatchIn(String.valueOf(str8 != null ? StringsKt__StringsKt.trim(str8).toString() : null));
                MatchResult matchResultMatchEntire = regex6.matchEntire(StringsKt__StringsKt.trim((String) mutableList.get(i11)).toString());
                if (matchResultMatchEntire != null) {
                    str2 = matchResultMatchEntire.getGroupValues().get(2);
                    mutableList.set(i11, "// " + mutableList.get(i11));
                    break;
                }
                i11++;
            }
            Regex regex8 = new Regex("texture2D\\s*\\((\\w+),\\s*([^\\)]+)\\)");
            int size4 = mutableList.size();
            int i12 = 0;
            while (i12 < size4) {
                if (regex8.containsMatchIn((CharSequence) mutableList.get(i12))) {
                    MatchResult matchResultFind2 = regex8.find((CharSequence) mutableList.get(i12), i2);
                    matchResultFind2.getClass();
                    String str9 = matchResultFind2.getGroupValues().get(1);
                    String str10 = matchResultFind2.getGroupValues().get(2);
                    CharSequence charSequence = (CharSequence) mutableList.get(i12);
                    StringBuilder sbM = FontRequest$$ExternalSyntheticOutline0.m(str9, ".eval(", str10, " * ", str9);
                    sbM.append("_size)");
                    mutableList.set(i12, regex8.replace(charSequence, sbM.toString()));
                }
                i12++;
                i2 = 0;
            }
            if (str2 != null) {
                Regex regex9 = new Regex(Bundler$$ExternalSyntheticOutline0.m("\\b", str2, "\\b"));
                int size5 = mutableList.size();
                for (int i13 = 0; i13 < size5; i13++) {
                    mutableList.set(i13, regex9.replace((CharSequence) mutableList.get(i13), "runtimeShader_uv"));
                }
            }
            Regex regex10 = new Regex("\\bgl_FragColor\\b");
            int size6 = mutableList.size();
            for (int i14 = 0; i14 < size6; i14++) {
                mutableList.set(i14, regex10.replace((CharSequence) mutableList.get(i14), "runtimeShader_FragColor"));
            }
            Regex regex11 = new Regex("in\\s+(vec\\d+)\\s+(\\w+);");
            int size7 = mutableList.size();
            int i15 = 0;
            while (true) {
                if (i15 >= size7) {
                    str3 = null;
                    break;
                }
                String str11 = (String) CollectionsKt___CollectionsKt.getOrNull(mutableList, i15 - 1);
                regex7.containsMatchIn(String.valueOf(str11 != null ? StringsKt__StringsKt.trim(str11).toString() : null));
                MatchResult matchResultMatchEntire2 = regex11.matchEntire(StringsKt__StringsKt.trim((String) mutableList.get(i15)).toString());
                if (matchResultMatchEntire2 != null) {
                    str3 = matchResultMatchEntire2.getGroupValues().get(2);
                    mutableList.set(i15, "// " + mutableList.get(i15));
                    break;
                }
                i15++;
            }
            Regex regex12 = new Regex("texture\\s*\\(\\s*(\\w+)\\s*,\\s*([^,)]+)");
            int size8 = mutableList.size();
            int i16 = 0;
            while (i16 < size8) {
                if (regex12.containsMatchIn((CharSequence) mutableList.get(i16))) {
                    String str12 = (String) mutableList.get(i16);
                    Sequence<MatchResult> sequenceFindAll = new Regex("texture\\s*\\(\\s*(\\w+)\\s*,\\s*").findAll(str12, 0);
                    ArrayList arrayList = new ArrayList();
                    for (MatchResult matchResult : sequenceFindAll) {
                        String str13 = str5;
                        String string2 = StringsKt__StringsKt.trim(matchResult.getGroupValues().get(1)).toString();
                        int iIntValue = matchResult.getRange().getEndInclusive().intValue() + 1;
                        Regex regex13 = regex12;
                        int i17 = size8;
                        int i18 = 1;
                        int i19 = iIntValue;
                        while (i19 < str12.length() && i18 > 0) {
                            char cCharAt2 = str12.charAt(i19);
                            int i20 = i19;
                            if (cCharAt2 == '(') {
                                i18++;
                            } else if (cCharAt2 == ')') {
                                i18--;
                            }
                            i19 = i20 + 1;
                        }
                        int i21 = i19;
                        if (i18 == 0) {
                            arrayList.add(TuplesKt.to(string2, StringsKt__StringsKt.trim(str12.substring(iIntValue, i21 - 1)).toString()));
                        }
                        str5 = str13;
                        regex12 = regex13;
                        size8 = i17;
                    }
                    str4 = str5;
                    regex = regex12;
                    i = size8;
                    int size9 = arrayList.size();
                    int i22 = 0;
                    while (i22 < size9) {
                        Object obj = arrayList.get(i22);
                        int i23 = i22 + 1;
                        Pair pair = (Pair) obj;
                        String str14 = (String) pair.component1();
                        String str15 = (String) pair.component2();
                        System.out.println((Object) CursorUtil$$ExternalSyntheticOutline0.m("Texture variable: ", str14, ", TexCoord variable: ", str15));
                        int i24 = size9;
                        ArrayList arrayList2 = arrayList;
                        Regex regex14 = new Regex(CarZone$$ExternalSyntheticOutline0.m("texture\\s*\\(\\s*", str14, "\\s*,\\s*", Regex.Companion.escape(str15), "\\s*\\)"));
                        if (z2) {
                            CharSequence charSequence2 = (CharSequence) mutableList.get(i16);
                            StringBuilder sbM2 = FontRequest$$ExternalSyntheticOutline0.m(str14, ".eval((vec2(0.0,1.0)-(", str15, "))*vec2(-1.0,1.0) * ", str14);
                            sbM2.append("_size)");
                            mutableList.set(i16, regex14.replace(charSequence2, sbM2.toString()));
                        } else {
                            CharSequence charSequence3 = (CharSequence) mutableList.get(i16);
                            StringBuilder sbM3 = FontRequest$$ExternalSyntheticOutline0.m(str14, ".eval((", str15, ") * ", str14);
                            sbM3.append("_size)");
                            mutableList.set(i16, regex14.replace(charSequence3, sbM3.toString()));
                        }
                        size9 = i24;
                        i22 = i23;
                        arrayList = arrayList2;
                    }
                } else {
                    str4 = str5;
                    regex = regex12;
                    i = size8;
                }
                i16++;
                str5 = str4;
                regex12 = regex;
                size8 = i;
            }
            String str16 = str5;
            Regex regex15 = new Regex("textureSize\\s*\\(\\s*([a-zA-Z_]\\w*)\\s*,\\s*\\d+\\s*\\)\\s*(?:\\.([xy]{1,2}))?");
            int size10 = mutableList.size();
            for (int i25 = 0; i25 < size10; i25++) {
                if (regex15.containsMatchIn((CharSequence) mutableList.get(i25))) {
                    MatchResult matchResultFind3 = regex15.find((CharSequence) mutableList.get(i25), 0);
                    matchResultFind3.getClass();
                    String str17 = matchResultFind3.getGroupValues().get(1);
                    String str18 = (String) CollectionsKt___CollectionsKt.getOrNull(matchResultFind3.getGroupValues(), 2);
                    if (str18 == null) {
                        str18 = str16;
                    }
                    mutableList.set(i25, regex15.replace((CharSequence) mutableList.get(i25), str17 + "_size" + (str18.length() > 0 ? ".".concat(str18) : str16)));
                }
            }
            Regex regex16 = new Regex("out\\s+(vec4)\\s+(\\w+);");
            int size11 = mutableList.size();
            String str19 = null;
            for (int i26 = 0; i26 < size11; i26++) {
                MatchResult matchResultMatchEntire3 = regex16.matchEntire(StringsKt__StringsKt.trim((String) mutableList.get(i26)).toString());
                if (matchResultMatchEntire3 != null && Intrinsics.areEqual(matchResultMatchEntire3.getGroupValues().get(1), "vec4")) {
                    mutableList.set(i26, "// " + mutableList.get(i26));
                    str19 = matchResultMatchEntire3.getGroupValues().get(2);
                }
            }
            if (str3 != null) {
                Regex regex17 = new Regex(Bundler$$ExternalSyntheticOutline0.m("\\b", str3, "\\b"));
                int size12 = mutableList.size();
                for (int i27 = 0; i27 < size12; i27++) {
                    mutableList.set(i27, regex17.replace((CharSequence) mutableList.get(i27), "runtimeShader_uv"));
                }
            }
            if (str19 != null) {
                int size13 = mutableList.size();
                for (int i28 = 0; i28 < size13; i28++) {
                    mutableList.set(i28, new Regex(Bundler$$ExternalSyntheticOutline0.m("\\b", str19, "\\b")).replace((CharSequence) mutableList.get(i28), "runtimeShader_FragColor"));
                }
            }
            Iterator it = mutableList.iterator();
            while (it.hasNext()) {
                sb2.append((String) it.next());
                sb2.append(OplusKeyguardSimInputViewController.LINE_BREAKS);
            }
            if (Utils.Companion.getDebugLog()) {
                System.out.println((Object) " ------------ start -------------");
                System.out.println((Object) sb2.toString());
                System.out.println((Object) " ------------ end --------------");
            }
            return sb2.toString();
        }
    }
}
