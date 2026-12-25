package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.MessageLite;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class AbstractMessageLite implements MessageLite {
    protected int memoizedHashCode;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Builder implements MessageLite.Builder {
        public static void resetListAndThrow(List list, int i) {
            String str = "Element at index " + (list.size() - i) + " is null.";
            for (int size = list.size() - 1; size >= i; size--) {
                list.remove(size);
            }
            throw new NullPointerException(str);
        }

        @Override // androidx.datastore.preferences.protobuf.MessageLite.Builder, androidx.datastore.preferences.protobuf.MessageLiteOrBuilder
        public abstract /* synthetic */ MessageLite getDefaultInstanceForType();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface InternalOneOfEnum {
        int getNumber();
    }

    @Override // androidx.datastore.preferences.protobuf.MessageLite, androidx.datastore.preferences.protobuf.MessageLiteOrBuilder
    public abstract /* synthetic */ MessageLite getDefaultInstanceForType();

    public int getMemoizedSerializedSize() {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.datastore.preferences.protobuf.MessageLite
    public abstract /* synthetic */ Parser getParserForType();

    @Override // androidx.datastore.preferences.protobuf.MessageLite
    public abstract /* synthetic */ int getSerializedSize();

    public abstract int getSerializedSize(Schema schema);

    public void setMemoizedSerializedSize(int i) {
        throw new UnsupportedOperationException();
    }
}
