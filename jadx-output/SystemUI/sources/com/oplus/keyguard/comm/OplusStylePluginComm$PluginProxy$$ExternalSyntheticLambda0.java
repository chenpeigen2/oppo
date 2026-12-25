package com.oplus.keyguard.comm;

import android.os.Bundle;
import com.oplus.keyguard.IOplusStyleBaseCallback;
import java.util.function.BiFunction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OplusStylePluginComm$PluginProxy$$ExternalSyntheticLambda0 implements BiFunction {
    public /* synthetic */ IOplusStyleBaseCallback f$0;

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        String str = (String) obj;
        str.getClass();
        Bundle bundleOnCall = this.f$0.onCall(str, (Bundle) obj2);
        if (bundleOnCall != null) {
            return bundleOnCall.deepCopy();
        }
        return null;
    }
}
