package androidx.datastore.preferences.protobuf;

import androidx.core.view.ViewKt$$ExternalSyntheticBUOutline0;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class Internal {
    public static final byte[] EMPTY_BYTE_ARRAY;
    public static final Charset UTF_8 = Charset.forName("UTF-8");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ProtobufList extends List, RandomAccess {
    }

    static {
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        EMPTY_BYTE_ARRAY = bArr;
        ByteBuffer.wrap(bArr);
        CodedInputStream.newInstance(bArr, 0, 0, false);
    }

    public static void checkNotNull(Object obj, String str) {
        if (obj != null) {
            return;
        }
        ViewKt$$ExternalSyntheticBUOutline0.m(str);
    }

    public static int hashLong(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
