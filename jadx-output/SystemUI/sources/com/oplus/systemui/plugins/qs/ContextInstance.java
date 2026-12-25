package com.oplus.systemui.plugins.qs;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ContextInstance {
    private final Context sysUiContext;

    public ContextInstance(Context context) {
        this.sysUiContext = context;
    }

    public final Context component1() {
        return this.sysUiContext;
    }

    public final ContextInstance copy(Context context) {
        return new ContextInstance(context);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ContextInstance) && Intrinsics.areEqual(this.sysUiContext, ((ContextInstance) obj).sysUiContext);
    }

    public final Context getSysUiContext() {
        return this.sysUiContext;
    }

    public final int hashCode() {
        return this.sysUiContext.hashCode();
    }

    public String toString() {
        return "ContextInstance(sysUiContext=" + this.sysUiContext + ")";
    }
}
