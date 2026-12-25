package com.android.systemui.util.kotlin;

import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class FlowDumperImpl extends SimpleFlowDumper {
    private final DumpManager dumpManager;
    private final String dumpManagerName;
    private AtomicBoolean registered;
    private final String tag;

    public FlowDumperImpl(DumpManager dumpManager, String str) {
        this.dumpManager = dumpManager;
        this.tag = str;
        this.dumpManagerName = CursorUtil$$ExternalSyntheticOutline0.m("[", getIdString(this), "] ", str == null ? getClass().getSimpleName() : str);
        this.registered = new AtomicBoolean(false);
    }

    @Override // com.android.systemui.util.kotlin.SimpleFlowDumper
    public final void onMapKeysChanged(boolean z) {
        if (z && this.registered.get()) {
            return;
        }
        synchronized (this.registered) {
            try {
                boolean zIsNotEmpty = isNotEmpty();
                if (this.registered.getAndSet(zIsNotEmpty) != zIsNotEmpty) {
                    DumpManager dumpManager = this.dumpManager;
                    String str = this.dumpManagerName;
                    if (zIsNotEmpty) {
                        dumpManager.registerCriticalDumpable(str, this);
                    } else {
                        dumpManager.unregisterDumpable(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
