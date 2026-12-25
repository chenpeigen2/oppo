package kotlin.collections.builders;

import androidx.compose.foundation.content.TransferableContent$Source$$ExternalSyntheticOutline0;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SerializedCollection implements Externalizable {
    public static final Companion Companion = new Companion();
    private static final long serialVersionUID = 0;
    private Collection<?> collection;
    private final int tag;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public SerializedCollection() {
        this(CollectionsKt__CollectionsKt.emptyList(), 0);
    }

    private final Object readResolve() {
        return this.collection;
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws InvalidObjectException {
        List listBuild;
        byte b = objectInput.readByte();
        int i = b & 1;
        if ((b & (-2)) != 0) {
            throw new InvalidObjectException(TransferableContent$Source$$ExternalSyntheticOutline0.m("Unsupported flags value: ", b, '.'));
        }
        int i2 = objectInput.readInt();
        if (i2 < 0) {
            throw new InvalidObjectException(TransferableContent$Source$$ExternalSyntheticOutline0.m("Illegal size value: ", i2, '.'));
        }
        int i3 = 0;
        if (i == 0) {
            List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder(i2);
            while (i3 < i2) {
                listCreateListBuilder.add(objectInput.readObject());
                i3++;
            }
            listBuild = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
        } else {
            if (i != 1) {
                throw new InvalidObjectException(TransferableContent$Source$$ExternalSyntheticOutline0.m("Unsupported collection type tag: ", i, '.'));
            }
            Set setCreateSetBuilder = SetsKt__SetsJVMKt.createSetBuilder(i2);
            while (i3 < i2) {
                setCreateSetBuilder.add(objectInput.readObject());
                i3++;
            }
            listBuild = SetsKt__SetsJVMKt.build(setCreateSetBuilder);
        }
        this.collection = listBuild;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeByte(this.tag);
        objectOutput.writeInt(this.collection.size());
        Iterator<?> it = this.collection.iterator();
        while (it.hasNext()) {
            objectOutput.writeObject(it.next());
        }
    }

    public SerializedCollection(Collection<?> collection, int i) {
        this.collection = collection;
        this.tag = i;
    }
}
