package com.oplus.channel.client.utils;

import android.util.Log;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LogUtil$logInterface$1 implements LogInterface {
    @Override // com.oplus.channel.client.utils.LogInterface
    public void d(String str, String str2, Throwable th) {
        if (LogUtil.debuggable) {
            String strStringPlus = Intrinsics.stringPlus(th == null ? "" : th.getMessage(), " exception:");
            Log.d(Intrinsics.stringPlus(str, LogUtil.head), "(" + ((Object) Thread.currentThread().getName()) + ')' + str2 + strStringPlus);
        }
    }

    @Override // com.oplus.channel.client.utils.LogInterface
    public void e(String str, String str2, Throwable th) {
        String strStringPlus = Intrinsics.stringPlus(th == null ? "" : th.getMessage(), " exception:");
        if (!LogUtil.debuggable) {
            Log.e(Intrinsics.stringPlus(str, LogUtil.head), Intrinsics.stringPlus(strStringPlus, str2));
            return;
        }
        Log.e(Intrinsics.stringPlus(str, LogUtil.head), "(" + ((Object) Thread.currentThread().getName()) + ')' + str2 + strStringPlus);
    }

    @Override // com.oplus.channel.client.utils.LogInterface
    public void i(String str, String str2, Throwable th) {
        String strStringPlus = Intrinsics.stringPlus(th == null ? "" : th.getMessage(), " exception:");
        if (!LogUtil.debuggable) {
            Log.i(Intrinsics.stringPlus(str, LogUtil.head), Intrinsics.stringPlus(strStringPlus, str2));
            return;
        }
        Log.i(Intrinsics.stringPlus(str, LogUtil.head), "(" + ((Object) Thread.currentThread().getName()) + ')' + str2 + strStringPlus);
    }

    @Override // com.oplus.channel.client.utils.LogInterface
    public void v(String str, String str2, Throwable th) {
        if (LogUtil.debuggable) {
            Intrinsics.stringPlus(th == null ? "" : th.getMessage(), " exception:");
            Intrinsics.stringPlus(str, LogUtil.head);
            Thread.currentThread().getName();
        }
    }

    @Override // com.oplus.channel.client.utils.LogInterface
    public void w(String str, String str2, Throwable th) {
        String strStringPlus = Intrinsics.stringPlus(th == null ? "" : th.getMessage(), " exception:");
        if (!LogUtil.debuggable) {
            Log.w(Intrinsics.stringPlus(str, LogUtil.head), Intrinsics.stringPlus(strStringPlus, str2));
            return;
        }
        Log.w(Intrinsics.stringPlus(str, LogUtil.head), "(" + ((Object) Thread.currentThread().getName()) + ')' + str2 + strStringPlus);
    }

    @Override // com.oplus.channel.client.utils.LogInterface
    public void v(String str, String str2) {
        if (LogUtil.debuggable) {
            Intrinsics.stringPlus(str, LogUtil.head);
            Thread.currentThread().getName();
        }
    }

    @Override // com.oplus.channel.client.utils.LogInterface
    public void d(String str, String str2) {
        if (LogUtil.debuggable) {
            Log.d(Intrinsics.stringPlus(str, LogUtil.head), "(" + ((Object) Thread.currentThread().getName()) + ')' + str2);
        }
    }

    @Override // com.oplus.channel.client.utils.LogInterface
    public void e(String str, String str2) {
        if (LogUtil.debuggable) {
            Log.e(Intrinsics.stringPlus(str, LogUtil.head), "(" + ((Object) Thread.currentThread().getName()) + ')' + str2);
            return;
        }
        Log.e(Intrinsics.stringPlus(str, LogUtil.head), str2);
    }

    @Override // com.oplus.channel.client.utils.LogInterface
    public void i(String str, String str2) {
        if (LogUtil.debuggable) {
            Log.i(Intrinsics.stringPlus(str, LogUtil.head), "(" + ((Object) Thread.currentThread().getName()) + ')' + str2);
            return;
        }
        Log.i(Intrinsics.stringPlus(str, LogUtil.head), str2);
    }

    @Override // com.oplus.channel.client.utils.LogInterface
    public void w(String str, String str2) {
        if (LogUtil.debuggable) {
            Log.w(Intrinsics.stringPlus(str, LogUtil.head), "(" + ((Object) Thread.currentThread().getName()) + ')' + str2);
            return;
        }
        Log.w(Intrinsics.stringPlus(str, LogUtil.head), str2);
    }
}
