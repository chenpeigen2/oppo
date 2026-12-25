package androidx.datastore.preferences.protobuf;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CodedOutputStreamWriter {
    public CodedOutputStream output;

    public int getTotalBytesWritten() {
        return this.output.getTotalBytesWritten();
    }

    public final void writeMessage(int i, Object obj, Schema schema) {
        AbstractMessageLite abstractMessageLite = (AbstractMessageLite) obj;
        CodedOutputStream codedOutputStream = this.output;
        codedOutputStream.writeTag(i, 2);
        codedOutputStream.writeUInt32NoTag(abstractMessageLite.getSerializedSize(schema));
        schema.writeTo(abstractMessageLite, this);
    }
}
