package com.oplus.utrace.sdk;

import com.oplus.utrace.utils.ILogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IULogger extends ILogger {
    boolean available();

    @Override // com.oplus.utrace.utils.ILogger
    /* synthetic */ int d(String str, String str2);

    @Override // com.oplus.utrace.utils.ILogger
    /* synthetic */ int d(String str, String str2, Throwable th);

    void deleteLog();

    @Override // com.oplus.utrace.utils.ILogger
    /* synthetic */ int e(String str, String str2);

    @Override // com.oplus.utrace.utils.ILogger
    /* synthetic */ int e(String str, String str2, Throwable th);

    @Override // com.oplus.utrace.utils.ILogger
    /* synthetic */ int i(String str, String str2);

    @Override // com.oplus.utrace.utils.ILogger
    /* synthetic */ int i(String str, String str2, Throwable th);

    @Override // com.oplus.utrace.utils.ILogger
    /* synthetic */ int println(int i, String str, String str2);

    void release();

    void upload(String str, String str2, long j, long j2, boolean z, String str3);

    @Override // com.oplus.utrace.utils.ILogger
    /* synthetic */ int v(String str, String str2);

    @Override // com.oplus.utrace.utils.ILogger
    /* synthetic */ int v(String str, String str2, Throwable th);

    @Override // com.oplus.utrace.utils.ILogger
    /* synthetic */ int w(String str, String str2);

    @Override // com.oplus.utrace.utils.ILogger
    /* synthetic */ int w(String str, String str2, Throwable th);
}
