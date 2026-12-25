package com.oplus.ocs.icdf.grpcchannel.inner;

import java.io.InputStream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class i {
    private InputStream a;

    public i(InputStream inputStream) {
        if (inputStream == null) {
            com.oplus.ocs.icdf.utils.logging.a.c("ICDF.GrpcMessageProducer", "construct OAFMessageProducer for empty message.");
        }
        this.a = inputStream;
    }

    public InputStream next() {
        InputStream inputStream = this.a;
        this.a = null;
        return inputStream;
    }
}
