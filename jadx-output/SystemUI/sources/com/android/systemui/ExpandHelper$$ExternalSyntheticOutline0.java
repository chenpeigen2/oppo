package com.android.systemui;

import android.util.IndentingPrintWriter;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.ReflectionFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class ExpandHelper$$ExternalSyntheticOutline0 {
    public static void m(String str, boolean z, IndentingPrintWriter indentingPrintWriter) {
        indentingPrintWriter.println(str + z);
    }

    public static void m$1(String str, String str2, StringBuilder sb, boolean z) {
        sb.append(z);
        LogUtil.i(str, str2, sb.toString());
    }

    public static void m(String str, String str2, StringBuilder sb, boolean z) {
        sb.append(z);
        LogUtil.d(str, str2, sb.toString());
    }

    public static PropertyReference1Impl m(ReflectionFactory reflectionFactory, Class cls, String str, String str2, int i) {
        reflectionFactory.getClass();
        return new PropertyReference1Impl(cls, str, str2, i);
    }
}
