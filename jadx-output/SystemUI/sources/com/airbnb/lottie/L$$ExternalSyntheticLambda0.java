package com.airbnb.lottie;

import android.content.Context;
import com.airbnb.lottie.network.LottieNetworkCacheProvider;
import java.io.File;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class L$$ExternalSyntheticLambda0 implements LottieNetworkCacheProvider {
    public /* synthetic */ Context f$0;

    @Override // com.airbnb.lottie.network.LottieNetworkCacheProvider
    public final File getCacheDir() {
        return new File(this.f$0.getCacheDir(), "lottie_network_cache");
    }
}
