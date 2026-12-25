package com.android.keyguard.logging;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogMessage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class KeyguardLogger$$ExternalSyntheticOutline0 {
    public static String m(String str, int i, String str2, String str3) {
        return str + i + str2 + str3;
    }

    public static String m(String str, int i, String str2, boolean z) {
        return str + i + str2 + z;
    }

    public static String m(String str, String str2, String str3, int i) {
        return str + str2 + str3 + i;
    }

    public static String m(String str, String str2, String str3, boolean z) {
        return str + str2 + str3 + z;
    }

    public static String m(String str, boolean z) {
        return str + z;
    }

    public static String m(String str, boolean z, String str2, int i) {
        return str + z + str2 + i;
    }

    public static String m(StringBuilder sb, boolean z, String str, boolean z2) {
        sb.append(z);
        sb.append(str);
        sb.append(z2);
        return sb.toString();
    }

    public static StringBuilder m(int i, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb;
    }

    public static StringBuilder m(String str, int i, String str2, String str3, boolean z) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(z);
        sb.append(str3);
        return sb;
    }

    public static StringBuilder m(String str, String str2, String str3, boolean z, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(z);
        sb.append(str4);
        return sb;
    }

    public static void m(LogMessage logMessage, String str, String str2, LogBuffer logBuffer, LogMessage logMessage2) {
        logMessage.setStr1(str);
        logMessage.setStr2(str2);
        logBuffer.commit(logMessage2);
    }

    public static void m(LogMessage logMessage, String str, boolean z, LogBuffer logBuffer, LogMessage logMessage2) {
        logMessage.setStr1(str);
        logMessage.setBool1(z);
        logBuffer.commit(logMessage2);
    }

    public static void m(String str, String str2, StringBuilder sb, boolean z, boolean z2) {
        sb.append(z);
        sb.append(str);
        sb.append(z2);
        sb.append(str2);
    }
}
