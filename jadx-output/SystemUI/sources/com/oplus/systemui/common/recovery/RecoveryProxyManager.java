package com.oplus.systemui.common.recovery;

import android.content.Context;
import androidx.collection.ArraySet;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class RecoveryProxyManager {
    private final ArraySet mProxies = new ArraySet(0);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.common.recovery.RecoveryProxyManager$handleRecovery$1, reason: invalid class name */
    public final class AnonymousClass1 implements Consumer {
        public /* synthetic */ Context $context;

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            ((AbsRecoveryProxy) obj).doRecoveryOperation(this.$context);
        }
    }

    public final ArraySet getMProxies() {
        return this.mProxies;
    }

    public final boolean handleRecovery(Context context) {
        ArraySet arraySet = this.mProxies;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$context = context;
        VarHandle.storeStoreFence();
        arraySet.forEach(anonymousClass1);
        return true;
    }
}
