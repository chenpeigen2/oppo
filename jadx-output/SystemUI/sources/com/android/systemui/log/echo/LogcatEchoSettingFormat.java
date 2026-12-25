package com.android.systemui.log.echo;

import android.util.Log;
import com.android.systemui.log.core.LogLevel;
import com.heytap.mcs.extend.hangviews.HangViewsConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LogcatEchoSettingFormat {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[EchoOverrideType.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                EchoOverrideType echoOverrideType = EchoOverrideType.BUFFER;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[LogLevel.values().length];
            try {
                iArr2[LogLevel.VERBOSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[LogLevel.DEBUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[LogLevel.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[LogLevel.WARNING.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[LogLevel.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[LogLevel.WTF.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public final List<LogcatEchoOverride> parseOverrides(String str) throws NumberFormatException {
        EchoOverrideType echoOverrideType;
        LogLevel logLevel;
        List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{";"}, 2, 2);
        if (listSplit$default.size() != 2) {
            Log.e("EchoFormat", "Unrecognized echo override format: \"" + str + "\"");
            return CollectionsKt__CollectionsKt.emptyList();
        }
        try {
            int i = Integer.parseInt((String) listSplit$default.get(0));
            if (i != 0) {
                Log.e("EchoFormat", "Unrecognized echo override formation version: " + i);
                return CollectionsKt__CollectionsKt.emptyList();
            }
            String str2 = (String) listSplit$default.get(1);
            ArrayList arrayList = new ArrayList();
            List<String> listSplit = new Regex("(?<!\\\\);").split(str2, 0);
            int i2 = 0;
            while (i2 < listSplit.size() && listSplit.size() - i2 >= 3) {
                String str3 = listSplit.get(i2);
                if (!Intrinsics.areEqual(str3, HangViewsConstants.JSON_ITEM_BLACK)) {
                    if (!Intrinsics.areEqual(str3, HangViewsConstants.JSON_ITEM_TOTAL_AMOUNT)) {
                        break;
                    }
                    echoOverrideType = EchoOverrideType.TAG;
                } else {
                    echoOverrideType = EchoOverrideType.BUFFER;
                }
                String strReplace = StringsKt__StringsJVMKt.replace(listSplit.get(i2 + 1), "\\;", ";", false);
                String str4 = listSplit.get(i2 + 2);
                int iHashCode = str4.hashCode();
                if (iHashCode != 33) {
                    if (iHashCode != 105) {
                        if (iHashCode != 100) {
                            if (iHashCode != 101) {
                                if (iHashCode != 118) {
                                    if (iHashCode != 119 || !str4.equals(HangViewsConstants.JSON_ITEM_WHITE)) {
                                        break;
                                    }
                                    logLevel = LogLevel.WARNING;
                                    i2 += 3;
                                    arrayList.add(new LogcatEchoOverride(echoOverrideType, strReplace, logLevel));
                                } else {
                                    if (!str4.equals("v")) {
                                        break;
                                    }
                                    logLevel = LogLevel.VERBOSE;
                                    i2 += 3;
                                    arrayList.add(new LogcatEchoOverride(echoOverrideType, strReplace, logLevel));
                                }
                            } else {
                                if (!str4.equals("e")) {
                                    break;
                                }
                                logLevel = LogLevel.ERROR;
                                i2 += 3;
                                arrayList.add(new LogcatEchoOverride(echoOverrideType, strReplace, logLevel));
                            }
                        } else {
                            if (!str4.equals(HangViewsConstants.JSON_ITEM_INTERVAL)) {
                                break;
                            }
                            logLevel = LogLevel.DEBUG;
                            i2 += 3;
                            arrayList.add(new LogcatEchoOverride(echoOverrideType, strReplace, logLevel));
                        }
                    } else {
                        if (!str4.equals("i")) {
                            break;
                        }
                        logLevel = LogLevel.INFO;
                        i2 += 3;
                        arrayList.add(new LogcatEchoOverride(echoOverrideType, strReplace, logLevel));
                    }
                } else {
                    if (!str4.equals("!")) {
                        break;
                    }
                    logLevel = LogLevel.WTF;
                    i2 += 3;
                    arrayList.add(new LogcatEchoOverride(echoOverrideType, strReplace, logLevel));
                }
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            Log.e("EchoFormat", "Unrecognized echo override formation version: " + listSplit$default.get(0));
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    public final String stringifyOverrides(List<LogcatEchoOverride> list) {
        String str;
        String str2;
        StringJoiner stringJoiner = new StringJoiner(";");
        stringJoiner.add("0");
        for (LogcatEchoOverride logcatEchoOverride : list) {
            int iOrdinal = logcatEchoOverride.getType().ordinal();
            if (iOrdinal == 0) {
                str = HangViewsConstants.JSON_ITEM_BLACK;
            } else {
                if (iOrdinal != 1) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                str = HangViewsConstants.JSON_ITEM_TOTAL_AMOUNT;
            }
            stringJoiner.add(str);
            stringJoiner.add(StringsKt__StringsJVMKt.replace(logcatEchoOverride.getName(), ";", "\\;", false));
            switch (WhenMappings.$EnumSwitchMapping$1[logcatEchoOverride.getLevel().ordinal()]) {
                case 1:
                    str2 = "v";
                    break;
                case 2:
                    str2 = HangViewsConstants.JSON_ITEM_INTERVAL;
                    break;
                case 3:
                    str2 = "i";
                    break;
                case 4:
                    str2 = HangViewsConstants.JSON_ITEM_WHITE;
                    break;
                case 5:
                    str2 = "e";
                    break;
                case 6:
                    str2 = "!";
                    break;
                default:
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
            }
            stringJoiner.add(str2);
        }
        return stringJoiner.toString();
    }
}
