package androidx.window.area;

import android.os.IBinder;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class WindowAreaToken {
    public static final Companion Companion = new Companion(0);
    private final IBinder binder;

    public WindowAreaToken(IBinder iBinder) {
        this.binder = iBinder;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (WindowAreaToken.class.equals(obj != null ? obj.getClass() : null)) {
            return Intrinsics.areEqual(this.binder.getInterfaceDescriptor(), ((WindowAreaToken) obj).binder.getInterfaceDescriptor());
        }
        return false;
    }

    public final IBinder getBinder$window() {
        return this.binder;
    }

    public final int hashCode() {
        return this.binder.hashCode();
    }

    public String toString() {
        return "WindowAreaInfoToken: Descriptor: " + this.binder.getInterfaceDescriptor();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public final WindowAreaToken fromBinder(IBinder iBinder) {
            return new WindowAreaToken(iBinder);
        }

        private Companion() {
        }
    }
}
