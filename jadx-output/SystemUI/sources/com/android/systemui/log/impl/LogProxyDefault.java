package com.android.systemui.log.impl;

import android.util.Log;
import com.android.systemui.log.LogProxy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LogProxyDefault implements LogProxy {
    @Override // com.android.systemui.log.LogProxy
    public void d(String str, String str2) {
        Log.d(str, str2);
    }

    @Override // com.android.systemui.log.LogProxy
    public void e(String str, String str2) {
        Log.e(str, str2);
    }

    @Override // com.android.systemui.log.LogProxy
    public void i(String str, String str2) {
        Log.i(str, str2);
    }

    @Override // com.android.systemui.log.LogProxy
    public void v(String str, String str2) {
    }

    @Override // com.android.systemui.log.LogProxy
    public void w(String str, String str2) {
        Log.w(str, str2);
    }

    @Override // com.android.systemui.log.LogProxy
    public void wtf(String str, String str2) {
        Log.wtf(str, str2);
    }
}
