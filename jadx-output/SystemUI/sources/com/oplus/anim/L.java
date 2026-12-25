package com.oplus.anim;

import android.content.Context;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.os.Trace;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import com.oplus.anim.network.EffectiveNetworkCacheProvider;
import com.oplus.anim.network.EffectiveNetworkFetcher;
import com.oplus.anim.network.NetworkCache;
import com.oplus.anim.network.NetworkFetcher;
import java.io.File;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class L {
    public static EffectiveNetworkCacheProvider cacheProvider = null;
    public static int depthPastMaxDepth = 0;
    public static boolean disablePathInterpolatorCache = true;
    public static EffectiveNetworkFetcher fetcher = null;
    public static volatile NetworkCache networkCache = null;
    public static boolean networkCacheEnabled = true;
    public static volatile NetworkFetcher networkFetcher;
    public static String[] sections;
    public static long[] startTimeNs;
    public static int traceDepth;
    public static boolean traceEnabled;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.anim.L$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements EffectiveNetworkCacheProvider {
        public /* synthetic */ Context val$appContext;

        @Override // com.oplus.anim.network.EffectiveNetworkCacheProvider
        public File getCacheDir() {
            return new File(this.val$appContext.getCacheDir(), "anim_network_cache");
        }
    }

    public static void beginSection(String str) {
        if (traceEnabled) {
            int i = traceDepth;
            if (i == 20) {
                depthPastMaxDepth++;
                return;
            }
            sections[i] = str;
            startTimeNs[i] = System.nanoTime();
            Trace.beginSection(str);
            traceDepth++;
        }
    }

    public static float endSection(String str) {
        int i = depthPastMaxDepth;
        if (i > 0) {
            depthPastMaxDepth = i - 1;
            return 0.0f;
        }
        if (!traceEnabled) {
            return 0.0f;
        }
        int i2 = traceDepth - 1;
        traceDepth = i2;
        if (i2 == -1) {
            Path$$ExternalSyntheticBUOutline0.m$1("Can't end trace section. There are none.");
            return 0.0f;
        }
        if (str.equals(sections[i2])) {
            Trace.endSection();
            return (System.nanoTime() - startTimeNs[traceDepth]) / 1000000.0f;
        }
        Path$$ExternalSyntheticBUOutline0.m$1(DebugInfo$$ExternalSyntheticOutline0.m(ActivityResultRegistry$$ExternalSyntheticOutline0.m("Unbalanced trace call ", str, ". Expected "), sections[traceDepth], "."));
        return 0.0f;
    }

    public static boolean getDisablePathInterpolatorCache() {
        return disablePathInterpolatorCache;
    }

    public static NetworkCache networkCache(Context context) {
        NetworkCache networkCache2;
        EffectiveNetworkCacheProvider effectiveNetworkCacheProvider;
        if (!networkCacheEnabled) {
            return null;
        }
        Context applicationContext = context.getApplicationContext();
        NetworkCache networkCache3 = networkCache;
        if (networkCache3 != null) {
            return networkCache3;
        }
        synchronized (NetworkCache.class) {
            try {
                networkCache2 = networkCache;
                if (networkCache2 == null) {
                    EffectiveNetworkCacheProvider effectiveNetworkCacheProvider2 = cacheProvider;
                    if (effectiveNetworkCacheProvider2 != null) {
                        effectiveNetworkCacheProvider = effectiveNetworkCacheProvider2;
                    } else {
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                        anonymousClass1.val$appContext = applicationContext;
                        VarHandle.storeStoreFence();
                        effectiveNetworkCacheProvider = anonymousClass1;
                    }
                    networkCache2 = new NetworkCache();
                    networkCache2.cacheProvider = effectiveNetworkCacheProvider;
                    VarHandle.storeStoreFence();
                    networkCache = networkCache2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return networkCache2;
    }

    public static void setCacheProvider(EffectiveNetworkCacheProvider effectiveNetworkCacheProvider) {
        cacheProvider = effectiveNetworkCacheProvider;
    }

    public static void setDisablePathInterpolatorCache(boolean z) {
        disablePathInterpolatorCache = z;
    }

    public static void setFetcher(EffectiveNetworkFetcher effectiveNetworkFetcher) {
        fetcher = effectiveNetworkFetcher;
    }

    public static void setNetworkCacheEnabled(boolean z) {
        networkCacheEnabled = z;
    }

    public static void setTraceEnabled(boolean z) {
        if (traceEnabled == z) {
            return;
        }
        traceEnabled = z;
        if (z) {
            sections = new String[20];
            startTimeNs = new long[20];
        }
    }
}
