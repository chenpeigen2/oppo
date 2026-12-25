package com.oplus.pantaconnect.sdk.connection;

import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.oplus.pantaconnect.sdk.carambola;
import java.io.InputStream;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class Payload {
    private final int id;
    private Object payload;
    private final Type type;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Type {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        public static final Type BYTES = new Type("BYTES", 0);
        public static final Type FILE = new Type("FILE", 1);
        public static final Type STREAM = new Type("STREAM", 2);

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{BYTES, FILE, STREAM};
        }

        static {
            Type[] typeArr$values = $values();
            $VALUES = typeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr$values);
        }

        private Type(String str, int i) {
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }
    }

    public /* synthetic */ Payload(Type type, Object obj, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(type, (i2 & 2) != 0 ? null : obj, (i2 & 4) != 0 ? -1 : i);
    }

    public static /* synthetic */ Payload copy$default(Payload payload, Type type, Object obj, int i, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            type = payload.type;
        }
        if ((i2 & 2) != 0) {
            obj = payload.payload;
        }
        if ((i2 & 4) != 0) {
            i = payload.id;
        }
        return payload.copy(type, obj, i);
    }

    public final byte[] asBytes() {
        return (byte[]) this.payload;
    }

    public final ParcelFileDescriptor asParcelFileDescriptor() {
        return (ParcelFileDescriptor) this.payload;
    }

    public final InputStream asStream() {
        return (InputStream) this.payload;
    }

    public final Uri asUri() {
        return (Uri) this.payload;
    }

    public final Type component1() {
        return this.type;
    }

    public final Object component2() {
        return this.payload;
    }

    public final int component3() {
        return this.id;
    }

    public final Payload copy(Type type, Object obj, int i) {
        return new Payload(type, obj, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Payload)) {
            return false;
        }
        Payload payload = (Payload) obj;
        return this.type == payload.type && Intrinsics.areEqual(this.payload, payload.payload) && this.id == payload.id;
    }

    public final Payload fromBytes(byte[] bArr) {
        this.payload = bArr;
        return this;
    }

    public final Payload fromParcelFileDescriptor(ParcelFileDescriptor parcelFileDescriptor) {
        this.payload = parcelFileDescriptor;
        return this;
    }

    public final Payload fromStream(InputStream inputStream) {
        this.payload = inputStream;
        return this;
    }

    public final Payload fromUri(Uri uri) {
        this.payload = uri;
        return this;
    }

    public final int getId() {
        return this.id;
    }

    public final Object getPayload() {
        return this.payload;
    }

    public final Type getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        Object obj = this.payload;
        return Integer.hashCode(this.id) + ((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31);
    }

    public final void setPayload(Object obj) {
        this.payload = obj;
    }

    public String toString() {
        StringBuilder sbCarambola = carambola.carambola("Payload(type=");
        sbCarambola.append(this.type);
        sbCarambola.append(", payload=");
        sbCarambola.append(this.payload);
        sbCarambola.append(", id=");
        return FloatList$$ExternalSyntheticOutline0.m(sbCarambola, this.id, ')');
    }

    public Payload(Type type, Object obj) {
        this(type, obj, 0, 4, null);
    }

    public Payload(Type type, Object obj, int i) {
        this.type = type;
        this.payload = obj;
        this.id = i;
    }

    public Payload(Type type) {
        this(type, null, 0, 6, null);
    }
}
