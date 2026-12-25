package androidx.core.content;

import android.content.ServiceConnection;
import androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class UnusedAppRestrictionsBackportServiceConnection implements ServiceConnection {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.core.content.UnusedAppRestrictionsBackportServiceConnection$1, reason: invalid class name */
    class AnonymousClass1 extends IUnusedAppRestrictionsBackportCallback.Stub {
        final /* synthetic */ UnusedAppRestrictionsBackportServiceConnection this$0;

        public AnonymousClass1(UnusedAppRestrictionsBackportServiceConnection unusedAppRestrictionsBackportServiceConnection) {
        }

        @Override // androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback
        public int getInterfaceVersion() {
            return 1;
        }

        @Override // androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback
        public void onIsPermissionRevocationEnabledForAppResult(boolean z, boolean z2) {
            if (z && !z2) {
                throw null;
            }
            throw null;
        }
    }
}
