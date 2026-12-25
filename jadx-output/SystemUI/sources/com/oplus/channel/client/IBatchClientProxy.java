package com.oplus.channel.client;

import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IBatchClientProxy {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DefaultImpls {
        public static boolean batchCallback(IBatchClientProxy iBatchClientProxy, String str, List<String> list, byte[] bArr) {
            return false;
        }
    }

    boolean batchCallback(String str, List<String> list, byte[] bArr);
}
