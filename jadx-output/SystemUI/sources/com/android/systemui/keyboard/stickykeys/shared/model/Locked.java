package com.android.systemui.keyboard.stickykeys.shared.model;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class Locked {
    public boolean locked;

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Locked m5932boximpl(boolean z) {
        Locked locked = new Locked();
        locked.locked = z;
        VarHandle.storeStoreFence();
        return locked;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Locked) && this.locked == ((Locked) obj).locked;
    }

    public final boolean getLocked() {
        return this.locked;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.locked);
    }

    public final String toString() {
        return OplusLockIconView$$ExternalSyntheticOutline0.m("Locked(locked=", ")", this.locked);
    }
}
