package com.android.systemui.flags;

import android.provider.DeviceConfig;
import com.android.systemui.flags.ServerFlagReader;
import com.android.systemui.util.DeviceConfigProxy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Pair;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ServerFlagReaderImpl implements ServerFlagReader {
    private final DeviceConfigProxy deviceConfig;
    private final Executor executor;
    public final boolean isTestHarness;
    private final String namespace;
    private final ServerFlagReaderImpl$onPropertiesChangedListener$1 onPropertiesChangedListener;
    private final String TAG = "ServerFlagReader";
    private final List<Pair<ServerFlagReader.ChangeListener, Collection<Flag>>> listeners = new ArrayList();

    public ServerFlagReaderImpl(String str, DeviceConfigProxy deviceConfigProxy, Executor executor, boolean z) {
        this.namespace = str;
        this.deviceConfig = deviceConfigProxy;
        this.executor = executor;
        this.isTestHarness = z;
        ServerFlagReaderImpl$onPropertiesChangedListener$1 serverFlagReaderImpl$onPropertiesChangedListener$1 = new ServerFlagReaderImpl$onPropertiesChangedListener$1();
        serverFlagReaderImpl$onPropertiesChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.onPropertiesChangedListener = serverFlagReaderImpl$onPropertiesChangedListener$1;
    }

    @Override // com.android.systemui.flags.ServerFlagReader
    public boolean hasOverride(String str, String str2) {
        if (StringsKt__StringsKt.isBlank(str) || StringsKt__StringsKt.isBlank(str2)) {
            return false;
        }
        this.deviceConfig.getClass();
        return DeviceConfig.getProperty(str, str2) != null;
    }

    @Override // com.android.systemui.flags.ServerFlagReader
    public void listenForChanges(Collection<? extends Flag> collection, ServerFlagReader.ChangeListener changeListener) {
        if (this.listeners.isEmpty()) {
            DeviceConfigProxy deviceConfigProxy = this.deviceConfig;
            String str = this.namespace;
            Executor executor = this.executor;
            ServerFlagReaderImpl$onPropertiesChangedListener$1 serverFlagReaderImpl$onPropertiesChangedListener$1 = this.onPropertiesChangedListener;
            deviceConfigProxy.getClass();
            DeviceConfig.addOnPropertiesChangedListener(str, executor, serverFlagReaderImpl$onPropertiesChangedListener$1);
        }
        this.listeners.add(new Pair<>(changeListener, collection));
    }

    @Override // com.android.systemui.flags.ServerFlagReader
    public boolean readServerOverride(String str, String str2, boolean z) {
        if (StringsKt__StringsKt.isBlank(str) || StringsKt__StringsKt.isBlank(str2)) {
            return false;
        }
        this.deviceConfig.getClass();
        return DeviceConfig.getBoolean(str, str2, z);
    }
}
