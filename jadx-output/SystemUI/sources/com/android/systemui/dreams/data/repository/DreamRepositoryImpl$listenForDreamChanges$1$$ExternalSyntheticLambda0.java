package com.android.systemui.dreams.data.repository;

import android.app.DreamManager;
import android.os.RemoteException;
import android.util.Log;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DreamRepositoryImpl$listenForDreamChanges$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ DreamManager f$1;
    public /* synthetic */ DreamRepositoryImpl$listenForDreamChanges$1$listener$1 f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Exception {
        try {
            this.f$1.unregisterListener(this.f$2);
        } catch (Exception e) {
            if (!(e instanceof RemoteException) && !(e.getCause() instanceof RemoteException)) {
                throw e;
            }
            Log.e(DreamRepositoryImpl.TAG, "Failed to unregister listener", e);
        }
        return Unit.INSTANCE;
    }
}
