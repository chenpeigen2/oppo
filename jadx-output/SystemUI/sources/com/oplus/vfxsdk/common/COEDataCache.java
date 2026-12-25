package com.oplus.vfxsdk.common;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class COEDataCache {
    public static final COEDataCache INSTANCE = new COEDataCache();
    private static final Lazy dataCacheMap$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.vfxsdk.common.COEDataCache$dataCacheMap$2
        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<String, COEData> invoke() {
            return new ConcurrentHashMap<>();
        }
    });

    private final ConcurrentHashMap<String, COEData> getDataCacheMap() {
        return (ConcurrentHashMap) dataCacheMap$delegate.getValue();
    }

    public final COEData getCache(String str) {
        return getDataCacheMap().get(str);
    }

    public final void preloadFromAssets(Context context, String str) throws IOException {
        if (getCache(str) != null) {
            return;
        }
        InputStream inputStreamOpen = context.getAssets().open(str);
        try {
            COEParse cOEParse = new COEParse();
            inputStreamOpen.getClass();
            COEData cOEData = cOEParse.parse(ByteStreamsKt.readBytes(inputStreamOpen), StringsKt__StringsJVMKt.endsWith(str, ".coz", false));
            COEDataCache cOEDataCache = INSTANCE;
            cOEData.getClass();
            cOEDataCache.putCache(str, cOEData);
            CloseableKt.closeFinally(inputStreamOpen, null);
        } finally {
        }
    }

    public final void putCache(String str, COEData cOEData) {
        getDataCacheMap().put(str, cOEData);
    }
}
