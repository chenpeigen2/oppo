package io.grpc;

import androidx.datastore.preferences.protobuf.ExtensionSchemaLite$$ExternalSyntheticThrowCCEIfNotNull0;
import java.nio.charset.Charset;
import java.util.logging.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class InternalMetadata {
    public static final /* synthetic */ int $r8$clinit = 0;

    static {
        Charset.forName("US-ASCII");
        Logger logger = Metadata.logger;
    }

    public static byte[][] serialize(Metadata metadata) {
        int i = metadata.size * 2;
        byte[][] bArr = new byte[i][];
        Object[] objArr = metadata.namesAndValues;
        if (objArr instanceof byte[][]) {
            System.arraycopy(objArr, 0, bArr, 0, i);
            return bArr;
        }
        for (int i2 = 0; i2 < metadata.size; i2++) {
            int i3 = i2 * 2;
            bArr[i3] = metadata.name(i2);
            int i4 = i3 + 1;
            Object obj = metadata.namesAndValues[i4];
            if (!(obj instanceof byte[])) {
                ExtensionSchemaLite$$ExternalSyntheticThrowCCEIfNotNull0.m(obj);
                throw null;
            }
            bArr[i4] = (byte[]) obj;
        }
        return bArr;
    }
}
