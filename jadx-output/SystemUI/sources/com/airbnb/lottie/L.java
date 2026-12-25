package com.airbnb.lottie;

import android.content.Context;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.os.Trace;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import com.airbnb.lottie.configurations.reducemotion.ReducedMotionOption;
import com.airbnb.lottie.configurations.reducemotion.SystemReducedMotionOption;
import com.airbnb.lottie.network.LottieNetworkCacheProvider;
import com.airbnb.lottie.network.LottieNetworkFetcher;
import com.airbnb.lottie.network.NetworkCache;
import com.airbnb.lottie.network.NetworkFetcher;
import com.airbnb.lottie.utils.LottieTrace;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class L {
    public static LottieNetworkCacheProvider cacheProvider = null;
    public static boolean disablePathInterpolatorCache = true;
    public static LottieNetworkFetcher fetcher = null;
    public static ThreadLocal lottieTrace = null;
    public static volatile NetworkCache networkCache = null;
    public static boolean networkCacheEnabled = true;
    public static volatile NetworkFetcher networkFetcher;
    public static boolean traceEnabled;
    public static AsyncUpdates defaultAsyncUpdates = AsyncUpdates.AUTOMATIC;
    public static ReducedMotionOption reducedMotionOption = new SystemReducedMotionOption();

    public static void beginSection(String str) {
        if (traceEnabled) {
            LottieTrace trace = getTrace();
            int i = trace.traceDepth;
            if (i == 5) {
                trace.depthPastMaxDepth++;
                return;
            }
            trace.sections[i] = str;
            trace.startTimeNs[i] = System.nanoTime();
            Trace.beginSection(str);
            trace.traceDepth++;
        }
    }

    public static float endSection(String str) {
        if (!traceEnabled) {
            return 0.0f;
        }
        LottieTrace trace = getTrace();
        String[] strArr = trace.sections;
        int i = trace.depthPastMaxDepth;
        if (i > 0) {
            trace.depthPastMaxDepth = i - 1;
            return 0.0f;
        }
        int i2 = trace.traceDepth - 1;
        trace.traceDepth = i2;
        if (i2 == -1) {
            Path$$ExternalSyntheticBUOutline0.m$1("Can't end trace section. There are none.");
            return 0.0f;
        }
        if (str.equals(strArr[i2])) {
            Trace.endSection();
            return (System.nanoTime() - trace.startTimeNs[trace.traceDepth]) / 1000000.0f;
        }
        Path$$ExternalSyntheticBUOutline0.m$1(DebugInfo$$ExternalSyntheticOutline0.m(ActivityResultRegistry$$ExternalSyntheticOutline0.m("Unbalanced trace call ", str, ". Expected "), strArr[trace.traceDepth], "."));
        return 0.0f;
    }

    public static AsyncUpdates getDefaultAsyncUpdates() {
        return defaultAsyncUpdates;
    }

    public static boolean getDisablePathInterpolatorCache() {
        return disablePathInterpolatorCache;
    }

    public static ReducedMotionOption getReducedMotionOption() {
        return reducedMotionOption;
    }

    private static LottieTrace getTrace() {
        LottieTrace lottieTrace2 = (LottieTrace) lottieTrace.get();
        if (lottieTrace2 != null) {
            return lottieTrace2;
        }
        LottieTrace lottieTrace3 = new LottieTrace();
        lottieTrace3.sections = new String[5];
        lottieTrace3.startTimeNs = new long[5];
        lottieTrace3.traceDepth = 0;
        lottieTrace3.depthPastMaxDepth = 0;
        VarHandle.storeStoreFence();
        lottieTrace.set(lottieTrace3);
        return lottieTrace3;
    }

    public static NetworkCache networkCache(Context context) {
        NetworkCache networkCache2;
        LottieNetworkCacheProvider lottieNetworkCacheProvider;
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
                    LottieNetworkCacheProvider lottieNetworkCacheProvider2 = cacheProvider;
                    if (lottieNetworkCacheProvider2 != null) {
                        lottieNetworkCacheProvider = lottieNetworkCacheProvider2;
                    } else {
                        L$$ExternalSyntheticLambda0 l$$ExternalSyntheticLambda0 = new L$$ExternalSyntheticLambda0();
                        l$$ExternalSyntheticLambda0.f$0 = applicationContext;
                        VarHandle.storeStoreFence();
                        lottieNetworkCacheProvider = l$$ExternalSyntheticLambda0;
                    }
                    networkCache2 = new NetworkCache();
                    networkCache2.cacheProvider = lottieNetworkCacheProvider;
                    VarHandle.storeStoreFence();
                    networkCache = networkCache2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return networkCache2;
    }

    public static void setCacheProvider(LottieNetworkCacheProvider lottieNetworkCacheProvider) {
        LottieNetworkCacheProvider lottieNetworkCacheProvider2 = cacheProvider;
        if (lottieNetworkCacheProvider2 == null && lottieNetworkCacheProvider == null) {
            return;
        }
        if (lottieNetworkCacheProvider2 == null || !lottieNetworkCacheProvider2.equals(lottieNetworkCacheProvider)) {
            cacheProvider = lottieNetworkCacheProvider;
            networkCache = null;
        }
    }

    public static void setDefaultAsyncUpdates(AsyncUpdates asyncUpdates) {
        defaultAsyncUpdates = asyncUpdates;
    }

    public static void setDisablePathInterpolatorCache(boolean z) {
        disablePathInterpolatorCache = z;
    }

    public static void setFetcher(LottieNetworkFetcher lottieNetworkFetcher) {
        LottieNetworkFetcher lottieNetworkFetcher2 = fetcher;
        if (lottieNetworkFetcher2 == null && lottieNetworkFetcher == null) {
            return;
        }
        if (lottieNetworkFetcher2 == null || !lottieNetworkFetcher2.equals(lottieNetworkFetcher)) {
            fetcher = lottieNetworkFetcher;
            networkFetcher = null;
        }
    }

    public static void setNetworkCacheEnabled(boolean z) {
        networkCacheEnabled = z;
    }

    public static void setReducedMotionOption(ReducedMotionOption reducedMotionOption2) {
        reducedMotionOption = reducedMotionOption2;
    }

    public static void setTraceEnabled(boolean z) {
        if (traceEnabled == z) {
            return;
        }
        traceEnabled = z;
        if (z && lottieTrace == null) {
            lottieTrace = new ThreadLocal();
        }
    }
}
