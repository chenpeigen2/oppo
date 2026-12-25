package io.grpc;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface Codec extends Compressor, Decompressor {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Gzip implements Codec {
        @Override // io.grpc.Codec, io.grpc.Compressor, io.grpc.Decompressor
        public String getMessageEncoding() {
            return "gzip";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Identity implements Codec {
        public static final Identity NONE = new Identity();

        @Override // io.grpc.Codec, io.grpc.Compressor, io.grpc.Decompressor
        public String getMessageEncoding() {
            return "identity";
        }
    }

    @Override // io.grpc.Compressor, io.grpc.Decompressor
    /* synthetic */ String getMessageEncoding();
}
