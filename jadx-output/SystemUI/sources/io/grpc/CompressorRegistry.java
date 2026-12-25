package io.grpc;

import io.grpc.Codec;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CompressorRegistry {
    public static final CompressorRegistry DEFAULT_INSTANCE;
    public ConcurrentMap compressors;

    static {
        Compressor[] compressorArr = {new Codec.Gzip(), Codec.Identity.NONE};
        CompressorRegistry compressorRegistry = new CompressorRegistry();
        compressorRegistry.compressors = new ConcurrentHashMap();
        for (int i = 0; i < 2; i++) {
            Compressor compressor = compressorArr[i];
            compressorRegistry.compressors.put(compressor.getMessageEncoding(), compressor);
        }
        VarHandle.storeStoreFence();
        DEFAULT_INSTANCE = compressorRegistry;
    }

    public static CompressorRegistry getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }
}
