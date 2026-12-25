package com.coui.appcompat.animation;

import com.oplus.wrapper.os.SystemProperties;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class COUIAnimatorMonitor {
    public static final boolean DEBUG_ANIMTRACE;

    static {
        boolean z = false;
        try {
            z = SystemProperties.getBoolean("debug.sys.animtrace.enable", false);
        } catch (Error | Exception unused) {
        }
        DEBUG_ANIMTRACE = z;
    }
}
