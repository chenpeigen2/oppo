package io.grpc.internal;

import com.oplus.ocs.icdf.grpcchannel.inner.i;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface StreamListener {
    void messagesAvailable(i iVar);

    void onReady();
}
