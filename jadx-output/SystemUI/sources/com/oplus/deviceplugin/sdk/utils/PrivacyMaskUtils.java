package com.oplus.deviceplugin.sdk.utils;

import com.android.systemui.log.table.TableChange;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class PrivacyMaskUtils {
    private static final String DOT = ".";
    private static final String HIDE_MULTI = "****";
    private static final Regex MAC_REGEX = new Regex("([A-Fa-f0-9]{2})((:[A-Fa-f0-9]{2}){3})((:[A-Fa-f0-9]{2}){2})");
    public static final Pattern PACKAGE_PATTERN_3_PART_MORE = Pattern.compile("([a-zA-Z_][a-zA-Z0-9_]*(\\.[a-zA-Z_][a-zA-Z0-9_]*){2,})");
    public static final String PATTERN = "$1:**:**:**$4";

    public static final Regex getMAC_REGEX() {
        return MAC_REGEX;
    }

    public static final Pattern getPACKAGE_PATTERN_3_PART_MORE() {
        return PACKAGE_PATTERN_3_PART_MORE;
    }

    public static final String maskMacAddress(String str) {
        if (str.length() == 0) {
            return str;
        }
        try {
            return MAC_REGEX.replace(str, PATTERN);
        } catch (Exception unused) {
            return str;
        }
    }

    public static final String maskName(String str) {
        if (StringsKt__StringsKt.isBlank(str)) {
            return str;
        }
        try {
            int length = str.length();
            if (1 > length || length >= 3) {
                return ((3 > length || length >= 5) ? (5 > length || length >= 8) ? new Regex("(?<=.{2}).*(?=.{4})") : new Regex("(?<=.{2}).*(?=.{2})") : new Regex("(?<=.).*(?=.)")).replace(str, "*");
            }
            return TableChange.IS_INITIAL_PREFIX;
        } catch (Exception unused) {
            return str;
        }
    }

    public static final String maskPkg(String str) {
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            try {
                Matcher matcher = PACKAGE_PATTERN_3_PART_MORE.matcher(str);
                while (matcher.find()) {
                    String strGroup = matcher.group(0);
                    if (strGroup != null) {
                        String[] strArr = (String[]) new Regex("\\.").split(strGroup, 0).toArray(new String[0]);
                        StringBuilder sb = new StringBuilder();
                        sb.append(strArr[0]);
                        sb.append(DOT);
                        sb.append(HIDE_MULTI);
                        int length = strArr.length;
                        for (int i = 2; i < length; i++) {
                            sb.append(DOT);
                            sb.append(strArr[i]);
                        }
                        str = str != null ? StringsKt__StringsJVMKt.replace(str, strGroup, sb.toString(), false) : null;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return str;
    }

    public static final String maskPrivacy(String str, String str2) {
        return replaceWithMaskName(maskMacAddress(str), str2);
    }

    public static final String replaceWithMaskName(String str, List<String> list) {
        if (StringsKt__StringsKt.isBlank(str)) {
            return str;
        }
        try {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (String str2 : list) {
                arrayList.add(new Pair(str2, maskName(str2)));
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Pair pair = (Pair) obj;
                if (!StringsKt__StringsKt.isBlank((CharSequence) pair.getFirst())) {
                    str = StringsKt__StringsJVMKt.replace(str, (String) pair.getFirst(), (String) pair.getSecond(), false);
                }
            }
        } catch (Exception unused) {
        }
        return str;
    }

    public static final String replaceWithMaskName(String str, String str2) {
        return replaceWithMaskName(str, (List<String>) CollectionsKt__CollectionsJVMKt.listOf(str2));
    }
}
