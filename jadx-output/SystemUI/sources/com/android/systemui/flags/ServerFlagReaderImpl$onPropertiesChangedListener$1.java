package com.android.systemui.flags;

import android.provider.DeviceConfig;
import android.util.Log;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ServerFlagReaderImpl$onPropertiesChangedListener$1 implements DeviceConfig.OnPropertiesChangedListener {
    public /* synthetic */ ServerFlagReaderImpl this$0;

    public final void onPropertiesChanged(DeviceConfig.Properties properties) {
        ServerFlagReaderImpl serverFlagReaderImpl = this.this$0;
        if (serverFlagReaderImpl.isTestHarness) {
            Log.w(serverFlagReaderImpl.TAG, "Ignore server flag changes in Test Harness mode.");
            return;
        }
        if (Intrinsics.areEqual(properties.getNamespace(), this.this$0.namespace)) {
            for (Pair pair : this.this$0.listeners) {
                if (pair.component1() != null) {
                    Status$$ExternalSyntheticBUOutline0.m();
                    return;
                }
                Collection collection = (Collection) pair.component2();
                for (String str : properties.getKeyset()) {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(str, ((Flag) it.next()).getName())) {
                            properties.getString(str, (String) null);
                            throw null;
                        }
                    }
                }
            }
        }
    }
}
