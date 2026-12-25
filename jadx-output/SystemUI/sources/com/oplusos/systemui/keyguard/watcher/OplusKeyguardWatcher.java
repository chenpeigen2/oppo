package com.oplusos.systemui.keyguard.watcher;

import android.graphics.drawable.Drawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusKeyguardWatcher {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Inner {
        public static final OplusKeyguardWatcher INSTANCE = new OplusKeyguardWatcher(0);
    }

    public /* synthetic */ OplusKeyguardWatcher(int i) {
        this();
    }

    public static OplusKeyguardWatcher getInstance() {
        return Inner.INSTANCE;
    }

    public void dispatchSetBackground(Drawable drawable) {
        com.oplus.systemui.keyguard.watcher.OplusKeyguardWatcher.Companion.getInstance().dispatchSetBackground(drawable);
    }

    private OplusKeyguardWatcher() {
    }
}
