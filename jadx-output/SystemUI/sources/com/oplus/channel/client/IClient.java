package com.oplus.channel.client;

import com.oplus.channel.client.ClientProxy;
import java.util.HashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IClient {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DefaultImpls {
        public static void observes(IClient iClient, HashMap<String, byte[]> map) {
        }

        @Deprecated
        public static void observes(IClient iClient, List<String> list) {
        }

        public static void replaceObserve(IClient iClient, String str, byte[] bArr, Function1 function1) {
        }
    }

    ClientProxy.ActionIdentify getRequestActionIdentify(byte[] bArr);

    void observe(String str, byte[] bArr, Function1 function1);

    void observes(HashMap<String, byte[]> map);

    @Deprecated
    void observes(List<String> list);

    void replaceObserve(String str, byte[] bArr, Function1 function1);

    void request(byte[] bArr);

    void requestOnce(byte[] bArr, Function1 function1);

    void unObserve(String str);
}
