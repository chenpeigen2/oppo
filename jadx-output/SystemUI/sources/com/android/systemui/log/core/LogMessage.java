package com.android.systemui.log.core;

import java.io.PrintWriter;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface LogMessage {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DefaultImpls {
        @Deprecated
        public static void dump(LogMessage logMessage, PrintWriter printWriter) {
            LogMessage.super.dump(printWriter);
        }
    }

    default void dump(PrintWriter printWriter) {
        String str = LogMessageKt.DATE_FORMAT.format(Long.valueOf(getTimestamp()));
        String shortString = getLevel().getShortString();
        String str2 = (String) getMessagePrinter().invoke(this);
        str.getClass();
        LogMessageKt.printLikeLogcat(printWriter, str, shortString, getTag(), str2);
        Throwable exception = getException();
        if (exception != null) {
            exception.printStackTrace(printWriter);
        }
    }

    boolean getBool1();

    boolean getBool2();

    boolean getBool3();

    boolean getBool4();

    boolean getBool5();

    double getDouble1();

    Throwable getException();

    int getInt1();

    int getInt2();

    int getInt3();

    LogLevel getLevel();

    long getLong1();

    long getLong2();

    Function1 getMessagePrinter();

    String getStr1();

    String getStr2();

    String getStr3();

    String getTag();

    long getTimestamp();

    void setBool1(boolean z);

    void setBool2(boolean z);

    void setBool3(boolean z);

    void setBool4(boolean z);

    void setBool5(boolean z);

    void setDouble1(double d);

    void setInt1(int i);

    void setInt2(int i);

    void setInt3(int i);

    void setLong1(long j);

    void setLong2(long j);

    void setStr1(String str);

    void setStr2(String str);

    void setStr3(String str);
}
