package com.oplus.flashback.monitor;

import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MessageCompat {
    public AtomicBoolean mCompatHealth;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Singleton {
        public static final MessageCompat INSTANCE;

        static {
            MessageCompat messageCompat = new MessageCompat();
            messageCompat.mCompatHealth = new AtomicBoolean(true);
            VarHandle.storeStoreFence();
            INSTANCE = messageCompat;
        }
    }

    public static MessageCompat getInstance() {
        return Singleton.INSTANCE;
    }

    public void setCompact(boolean z) {
        this.mCompatHealth.set(z);
    }
}
