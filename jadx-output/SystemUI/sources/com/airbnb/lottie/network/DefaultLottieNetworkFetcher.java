package com.airbnb.lottie.network;

import java.lang.invoke.VarHandle;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DefaultLottieNetworkFetcher implements LottieNetworkFetcher {
    public final DefaultLottieFetchResult fetchSync(String str) throws ProtocolException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        DefaultLottieFetchResult defaultLottieFetchResult = new DefaultLottieFetchResult();
        defaultLottieFetchResult.connection = httpURLConnection;
        VarHandle.storeStoreFence();
        return defaultLottieFetchResult;
    }
}
