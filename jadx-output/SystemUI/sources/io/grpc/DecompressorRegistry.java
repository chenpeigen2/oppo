package io.grpc;

import com.google.common.base.Joiner;
import com.google.common.base.Preconditions;
import io.grpc.Codec;
import java.lang.invoke.VarHandle;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DecompressorRegistry {
    public static final Joiner ACCEPT_ENCODING_JOINER;
    public static final DecompressorRegistry DEFAULT_INSTANCE;
    public byte[] advertisedDecompressors;
    public Map decompressors;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DecompressorInfo {
        public final boolean advertised;
        public final Codec decompressor;

        public DecompressorInfo(Codec codec, boolean z) {
            this.decompressor = codec;
            this.advertised = z;
        }
    }

    static {
        String strValueOf = String.valueOf(',');
        Joiner joiner = new Joiner();
        strValueOf.getClass();
        joiner.separator = strValueOf;
        ACCEPT_ENCODING_JOINER = joiner;
        DecompressorRegistry decompressorRegistry = new DecompressorRegistry();
        decompressorRegistry.decompressors = new LinkedHashMap(0);
        decompressorRegistry.advertisedDecompressors = new byte[0];
        VarHandle.storeStoreFence();
        DEFAULT_INSTANCE = decompressorRegistry.with(new Codec.Gzip(), true).with(Codec.Identity.NONE, false);
    }

    public static DecompressorRegistry getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public Set<String> getAdvertisedMessageEncodings() {
        HashSet hashSet = new HashSet(this.decompressors.size());
        for (Map.Entry entry : this.decompressors.entrySet()) {
            if (((DecompressorInfo) entry.getValue()).advertised) {
                hashSet.add((String) entry.getKey());
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    public Set<String> getKnownMessageEncodings() {
        return this.decompressors.keySet();
    }

    public byte[] getRawAdvertisedMessageEncodings() {
        return this.advertisedDecompressors;
    }

    public final DecompressorRegistry with(Codec codec, boolean z) {
        DecompressorRegistry decompressorRegistry = new DecompressorRegistry();
        String messageEncoding = codec.getMessageEncoding();
        Preconditions.checkArgument(!messageEncoding.contains(","), "Comma is currently not allowed in message encoding");
        int size = this.decompressors.size();
        if (!this.decompressors.containsKey(codec.getMessageEncoding())) {
            size++;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(size);
        for (DecompressorInfo decompressorInfo : this.decompressors.values()) {
            String messageEncoding2 = decompressorInfo.decompressor.getMessageEncoding();
            if (!messageEncoding2.equals(messageEncoding)) {
                linkedHashMap.put(messageEncoding2, new DecompressorInfo(decompressorInfo.decompressor, decompressorInfo.advertised));
            }
        }
        linkedHashMap.put(messageEncoding, new DecompressorInfo(codec, z));
        decompressorRegistry.decompressors = Collections.unmodifiableMap(linkedHashMap);
        Set<String> advertisedMessageEncodings = decompressorRegistry.getAdvertisedMessageEncodings();
        Joiner joiner = ACCEPT_ENCODING_JOINER;
        joiner.getClass();
        Iterator it = advertisedMessageEncodings.iterator();
        StringBuilder sb = new StringBuilder();
        joiner.appendTo(sb, it);
        decompressorRegistry.advertisedDecompressors = sb.toString().getBytes(Charset.forName("US-ASCII"));
        return decompressorRegistry;
    }
}
