package com.oplus.keyguard.plugin;

import android.os.Bundle;
import com.oplus.keyguard.IOplusStyleBaseCallback;
import java.util.Iterator;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AbstractSubPlugin$pluginCallback$1 implements IOplusStyleBaseCallback {
    public /* synthetic */ AbstractSubPlugin this$0;

    @Override // com.oplus.keyguard.IOplusStyleBaseCallback
    public Bundle onCall(String str, Bundle bundle) {
        AbstractSubPlugin abstractSubPlugin = this.this$0;
        Bundle bundleInterceptPluginCallback = abstractSubPlugin.interceptPluginCallback(str, bundle);
        if (bundleInterceptPluginCallback != null) {
            return bundleInterceptPluginCallback;
        }
        Iterator it = CollectionsKt___CollectionsKt.toList(abstractSubPlugin.callbacks).iterator();
        while (it.hasNext()) {
            Bundle bundleOnCall = ((IOplusStyleBaseCallback) it.next()).onCall(str, bundle);
            if (bundleOnCall != null) {
                return bundleOnCall;
            }
        }
        return null;
    }
}
