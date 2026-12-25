package com.android.systemui.application.impl;

import android.os.Trace;
import com.android.systemui.CoreStartable;
import java.util.Map;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class SystemUIApplicationImpl$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ CoreStartable[] f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ Map.Entry f$3;

    @Override // java.lang.Runnable
    public final void run() {
        CoreStartable[] coreStartableArr = this.f$0;
        int i = this.f$1;
        String str = this.f$2;
        Map.Entry entry = this.f$3;
        int i2 = SystemUIApplicationImpl.$r8$clinit;
        Provider provider = (Provider) entry.getValue();
        if (Trace.isEnabled()) {
            Trace.traceBegin(4096L, "Provider<" + str + ">.get()");
        }
        CoreStartable coreStartable = (CoreStartable) provider.get();
        Trace.endSection();
        SystemUIApplicationImpl.startStartable(coreStartable);
        coreStartableArr[i] = coreStartable;
    }
}
