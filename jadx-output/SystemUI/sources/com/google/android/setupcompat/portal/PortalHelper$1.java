package com.google.android.setupcompat.portal;

import android.content.ServiceConnection;
import android.os.Bundle;
import com.google.android.setupcompat.portal.IPortalRegisterResultListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class PortalHelper$1 implements ServiceConnection {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.android.setupcompat.portal.PortalHelper$1$1, reason: invalid class name */
    class AnonymousClass1 extends IPortalRegisterResultListener.Stub {
        final /* synthetic */ PortalHelper$1 this$0;
        final /* synthetic */ ServiceConnection val$serviceConnection;

        public AnonymousClass1(PortalHelper$1 portalHelper$1, ServiceConnection serviceConnection) {
            this.val$serviceConnection = serviceConnection;
        }

        @Override // com.google.android.setupcompat.portal.IPortalRegisterResultListener
        public void onResult(Bundle bundle) {
            if (!bundle.getBoolean("Result", false)) {
                throw null;
            }
            throw null;
        }
    }
}
