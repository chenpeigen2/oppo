package com.oplus.keyguard.plugin;

import android.os.Bundle;
import com.oplus.keyguard.IOplusStyleBaseCallback;
import com.oplus.keyguard.IOplusStyleKeyguard;
import java.util.Iterator;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardPlugin$pluginCallback$1 implements IOplusStyleBaseCallback {
    public /* synthetic */ KeyguardPlugin this$0;

    @Override // com.oplus.keyguard.IOplusStyleBaseCallback
    public Bundle onCall(String str, Bundle bundle) {
        Iterator it = CollectionsKt___CollectionsKt.toList(this.this$0.callbacks).iterator();
        while (it.hasNext()) {
            ((IOplusStyleKeyguard.Callback) it.next()).getClass();
        }
        return null;
    }
}
