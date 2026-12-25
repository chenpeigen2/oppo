package com.android.keyguard;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class OplusLockIconView$$ExternalSyntheticOutline0 {
    public static void m(String str, String str2, String str3, boolean z) {
        Log.d(str3, str2.concat(str + z));
    }

    public static String m(String str, String str2, boolean z) {
        return str + z + str2;
    }

    public static StringBuilder m(String str, int i, String str2, String str3, boolean z) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(z);
        sb.append(str2);
        sb.append(i);
        sb.append(str3);
        return sb;
    }

    public static StringBuilder m(String str, String str2, PrintWriter printWriter) {
        printWriter.println(str);
        return new StringBuilder(str2);
    }

    public static StringBuilder m(StringBuilder sb, float f, PrintWriter printWriter, String str) {
        sb.append(f);
        printWriter.println(sb.toString());
        return new StringBuilder(str);
    }

    public static StringBuilder m(StringBuilder sb, int i, PrintWriter printWriter, String str) {
        sb.append(i);
        printWriter.println(sb.toString());
        return new StringBuilder(str);
    }

    public static StringBuilder m(StringBuilder sb, boolean z, PrintWriter printWriter, String str) {
        sb.append(z);
        printWriter.println(sb.toString());
        return new StringBuilder(str);
    }

    public static void m(int i, String str, String str2) {
        KgdLogUtil.i(str2, str + i);
    }

    public static void m(PrintWriter printWriter, String str, boolean z) {
        printWriter.println(str + z);
    }

    public static View m(ViewGroup viewGroup, int i, ViewGroup viewGroup2, boolean z) {
        return LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup2, z);
    }

    public static void m(String str, String str2, StringBuilder sb, boolean z, boolean z2) {
        sb.append(str);
        sb.append(z);
        sb.append(str2);
        sb.append(z2);
    }

    /* renamed from: m, reason: collision with other method in class */
    public static void m5137m(String str, String str2, boolean z) {
        KgdLogUtil.i(str2, str + z);
    }

    public static void m(StringBuilder sb, int i, PrintWriter printWriter) {
        sb.append(i);
        printWriter.println(sb.toString());
    }

    public static void m(StringBuilder sb, boolean z, PrintWriter printWriter) {
        sb.append(z);
        printWriter.println(sb.toString());
    }
}
