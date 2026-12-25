package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.SmallSortedMap;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FieldSet {
    public static final /* synthetic */ int $r8$clinit = 0;
    public SmallSortedMap.AnonymousClass1 fields;
    public boolean isImmutable;

    static {
        int i = SmallSortedMap.$r8$clinit;
        SmallSortedMap.AnonymousClass1 anonymousClass1 = new SmallSortedMap.AnonymousClass1();
        FieldSet fieldSet = new FieldSet();
        fieldSet.fields = anonymousClass1;
        fieldSet.makeImmutable();
        fieldSet.makeImmutable();
        VarHandle.storeStoreFence();
    }

    public static void writeElement(CodedOutputStream codedOutputStream, WireFormat$FieldType wireFormat$FieldType, int i, Object obj) {
        if (wireFormat$FieldType == WireFormat$FieldType.GROUP) {
            codedOutputStream.writeTag(i, 3);
            ((GeneratedMessageLite) ((MessageLite) obj)).writeTo(codedOutputStream);
            codedOutputStream.writeTag(i, 4);
        }
        codedOutputStream.writeTag(i, wireFormat$FieldType.getWireType());
        switch (wireFormat$FieldType.ordinal()) {
            case 0:
                codedOutputStream.writeFixed64NoTag(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                codedOutputStream.writeFixed32NoTag(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                codedOutputStream.writeUInt64NoTag(((Long) obj).longValue());
                break;
            case 3:
                codedOutputStream.writeUInt64NoTag(((Long) obj).longValue());
                break;
            case 4:
                codedOutputStream.writeInt32NoTag(((Integer) obj).intValue());
                break;
            case 5:
                codedOutputStream.writeFixed64NoTag(((Long) obj).longValue());
                break;
            case 6:
                codedOutputStream.writeFixed32NoTag(((Integer) obj).intValue());
                break;
            case 7:
                codedOutputStream.write(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof ByteString)) {
                    codedOutputStream.writeStringNoTag((String) obj);
                    break;
                } else {
                    codedOutputStream.writeBytesNoTag((ByteString) obj);
                    break;
                }
            case 9:
                ((GeneratedMessageLite) ((MessageLite) obj)).writeTo(codedOutputStream);
                break;
            case 10:
                codedOutputStream.writeMessageNoTag((MessageLite) obj);
                break;
            case 11:
                if (!(obj instanceof ByteString)) {
                    byte[] bArr = (byte[]) obj;
                    codedOutputStream.writeByteArrayNoTag(bArr, bArr.length);
                    break;
                } else {
                    codedOutputStream.writeBytesNoTag((ByteString) obj);
                    break;
                }
            case 12:
                codedOutputStream.writeUInt32NoTag(((Integer) obj).intValue());
                break;
            case 13:
                codedOutputStream.writeInt32NoTag(((Integer) obj).intValue());
                break;
            case 14:
                codedOutputStream.writeFixed32NoTag(((Integer) obj).intValue());
                break;
            case 15:
                codedOutputStream.writeFixed64NoTag(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                codedOutputStream.writeUInt32NoTag((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                codedOutputStream.writeUInt64NoTag((jLongValue >> 63) ^ (jLongValue << 1));
                break;
        }
    }

    public final Object clone() {
        FieldSet fieldSet = new FieldSet();
        int i = SmallSortedMap.$r8$clinit;
        fieldSet.fields = new SmallSortedMap.AnonymousClass1();
        SmallSortedMap.AnonymousClass1 anonymousClass1 = this.fields;
        if (anonymousClass1.getNumArrayEntries() > 0) {
            SmallSortedMap.Entry arrayEntryAt = anonymousClass1.getArrayEntryAt(0);
            if (arrayEntryAt.getKey() != null) {
                Status$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            arrayEntryAt.getValue();
            throw null;
        }
        Iterator<Map.Entry<Comparable<Object>, Object>> it = anonymousClass1.getOverflowEntries().iterator();
        if (!it.hasNext()) {
            return fieldSet;
        }
        Map.Entry<Comparable<Object>, Object> next = it.next();
        if (next.getKey() != null) {
            Status$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        next.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FieldSet) {
            return this.fields.equals(((FieldSet) obj).fields);
        }
        return false;
    }

    public Map<Object, Object> getAllFields() {
        SmallSortedMap.AnonymousClass1 anonymousClass1 = this.fields;
        return anonymousClass1.isImmutable ? anonymousClass1 : Collections.unmodifiableMap(anonymousClass1);
    }

    public int getMessageSetSerializedSize() {
        SmallSortedMap.AnonymousClass1 anonymousClass1 = this.fields;
        if (anonymousClass1.getNumArrayEntries() > 0) {
            SmallSortedMap.Entry arrayEntryAt = anonymousClass1.getArrayEntryAt(0);
            if (arrayEntryAt.getKey() != null) {
                Status$$ExternalSyntheticBUOutline0.m();
                return 0;
            }
            arrayEntryAt.getValue();
            throw null;
        }
        Iterator<Map.Entry<Comparable<Object>, Object>> it = anonymousClass1.getOverflowEntries().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry<Comparable<Object>, Object> next = it.next();
        if (next.getKey() != null) {
            Status$$ExternalSyntheticBUOutline0.m();
            return 0;
        }
        next.getValue();
        throw null;
    }

    public int getSerializedSize() {
        SmallSortedMap.AnonymousClass1 anonymousClass1 = this.fields;
        if (anonymousClass1.getNumArrayEntries() > 0) {
            SmallSortedMap.Entry arrayEntryAt = anonymousClass1.getArrayEntryAt(0);
            if (arrayEntryAt.getKey() != null) {
                Status$$ExternalSyntheticBUOutline0.m();
                return 0;
            }
            arrayEntryAt.getValue();
            throw null;
        }
        Iterator<Map.Entry<Comparable<Object>, Object>> it = anonymousClass1.getOverflowEntries().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry<Comparable<Object>, Object> next = it.next();
        if (next.getKey() != null) {
            Status$$ExternalSyntheticBUOutline0.m();
            return 0;
        }
        next.getValue();
        throw null;
    }

    public final int hashCode() {
        return this.fields.hashCode();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void makeImmutable() {
        /*
            r6 = this;
            androidx.datastore.preferences.protobuf.SmallSortedMap$1 r0 = r6.fields
            boolean r1 = r6.isImmutable
            if (r1 == 0) goto L7
            return
        L7:
            int r1 = r0.getNumArrayEntries()
            r2 = 0
            r3 = r2
        Ld:
            if (r3 >= r1) goto L23
            androidx.datastore.preferences.protobuf.SmallSortedMap$Entry r4 = r0.getArrayEntryAt(r3)
            java.lang.Object r4 = r4.getValue()
            boolean r5 = r4 instanceof androidx.datastore.preferences.protobuf.GeneratedMessageLite
            if (r5 == 0) goto L20
            androidx.datastore.preferences.protobuf.GeneratedMessageLite r4 = (androidx.datastore.preferences.protobuf.GeneratedMessageLite) r4
            r4.makeImmutable()
        L20:
            int r3 = r3 + 1
            goto Ld
        L23:
            java.lang.Iterable r1 = r0.getOverflowEntries()
            java.util.Iterator r1 = r1.iterator()
        L2b:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L45
            java.lang.Object r3 = r1.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r3 = r3.getValue()
            boolean r4 = r3 instanceof androidx.datastore.preferences.protobuf.GeneratedMessageLite
            if (r4 == 0) goto L2b
            androidx.datastore.preferences.protobuf.GeneratedMessageLite r3 = (androidx.datastore.preferences.protobuf.GeneratedMessageLite) r3
            r3.makeImmutable()
            goto L2b
        L45:
            boolean r1 = r0.isImmutable
            r3 = 1
            if (r1 != 0) goto L7f
            int r1 = r0.getNumArrayEntries()
            if (r1 > 0) goto L70
            java.lang.Iterable r1 = r0.getOverflowEntries()
            java.util.Iterator r1 = r1.iterator()
            boolean r2 = r1.hasNext()
            if (r2 != 0) goto L5f
            goto L7f
        L5f:
            java.lang.Object r0 = r1.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getKey()
            r0.getClass()
            io.grpc.Status$$ExternalSyntheticBUOutline0.m()
            goto Lab
        L70:
            androidx.datastore.preferences.protobuf.SmallSortedMap$Entry r0 = r0.getArrayEntryAt(r2)
            java.lang.Object r0 = r0.getKey()
            r0.getClass()
            io.grpc.Status$$ExternalSyntheticBUOutline0.m()
            goto Lab
        L7f:
            boolean r1 = r0.isImmutable
            if (r1 != 0) goto Lab
            java.util.Map r1 = r0.overflowEntries
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L8e
            java.util.Map r1 = java.util.Collections.EMPTY_MAP
            goto L94
        L8e:
            java.util.Map r1 = r0.overflowEntries
            java.util.Map r1 = java.util.Collections.unmodifiableMap(r1)
        L94:
            r0.overflowEntries = r1
            java.util.Map r1 = r0.overflowEntriesDescending
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto La1
            java.util.Map r1 = java.util.Collections.EMPTY_MAP
            goto La7
        La1:
            java.util.Map r1 = r0.overflowEntriesDescending
            java.util.Map r1 = java.util.Collections.unmodifiableMap(r1)
        La7:
            r0.overflowEntriesDescending = r1
            r0.isImmutable = r3
        Lab:
            r6.isImmutable = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.FieldSet.makeImmutable():void");
    }
}
