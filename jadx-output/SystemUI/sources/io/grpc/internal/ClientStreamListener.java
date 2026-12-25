package io.grpc.internal;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface ClientStreamListener extends StreamListener {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RpcProgress {
        public static final /* synthetic */ RpcProgress[] $VALUES;
        public static final RpcProgress DROPPED;
        public static final RpcProgress PROCESSED;
        public static final RpcProgress REFUSED;

        static {
            RpcProgress rpcProgress = new RpcProgress("PROCESSED", 0);
            PROCESSED = rpcProgress;
            RpcProgress rpcProgress2 = new RpcProgress("REFUSED", 1);
            REFUSED = rpcProgress2;
            RpcProgress rpcProgress3 = new RpcProgress("DROPPED", 2);
            DROPPED = rpcProgress3;
            $VALUES = new RpcProgress[]{rpcProgress, rpcProgress2, rpcProgress3, new RpcProgress("MISCARRIED", 3)};
        }

        public static RpcProgress valueOf(String str) {
            return (RpcProgress) Enum.valueOf(RpcProgress.class, str);
        }

        public static RpcProgress[] values() {
            return (RpcProgress[]) $VALUES.clone();
        }
    }
}
