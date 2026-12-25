package kotlin.collections.builders;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.foundation.content.TransferableContent$Source$$ExternalSyntheticOutline0;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class SerializedMap implements Externalizable {
    public static final Companion Companion = new Companion();
    private static final long serialVersionUID = 0;
    private Map<?, ?> map;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public SerializedMap() {
        this(MapsKt__MapsKt.emptyMap());
    }

    private final Object readResolve() {
        return this.map;
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws InvalidObjectException {
        byte b = objectInput.readByte();
        if (b != 0) {
            throw new InvalidObjectException(ListPopupWindow$$ExternalSyntheticOutline0.m(b, "Unsupported flags value: "));
        }
        int i = objectInput.readInt();
        if (i < 0) {
            throw new InvalidObjectException(TransferableContent$Source$$ExternalSyntheticOutline0.m("Illegal size value: ", i, '.'));
        }
        Map mapCreateMapBuilder = MapsKt__MapsJVMKt.createMapBuilder(i);
        for (int i2 = 0; i2 < i; i2++) {
            mapCreateMapBuilder.put(objectInput.readObject(), objectInput.readObject());
        }
        this.map = MapsKt__MapsJVMKt.build(mapCreateMapBuilder);
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeByte(0);
        objectOutput.writeInt(this.map.size());
        for (Map.Entry<?, ?> entry : this.map.entrySet()) {
            objectOutput.writeObject(entry.getKey());
            objectOutput.writeObject(entry.getValue());
        }
    }

    public SerializedMap(Map<?, ?> map) {
        this.map = map;
    }
}
