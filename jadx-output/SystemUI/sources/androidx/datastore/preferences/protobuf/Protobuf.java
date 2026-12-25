package androidx.datastore.preferences.protobuf;

import java.lang.invoke.VarHandle;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Protobuf {
    public static final Protobuf INSTANCE;
    public ConcurrentMap schemaCache;
    public ManifestSchemaFactory schemaFactory;

    static {
        Protobuf protobuf = new Protobuf();
        protobuf.schemaCache = new ConcurrentHashMap();
        protobuf.schemaFactory = new ManifestSchemaFactory();
        VarHandle.storeStoreFence();
        INSTANCE = protobuf;
    }

    public static Protobuf getInstance() {
        return INSTANCE;
    }

    public int getTotalSchemaSize() {
        int schemaSize = 0;
        for (Schema schema : this.schemaCache.values()) {
            if (schema instanceof MessageSchema) {
                schemaSize = ((MessageSchema) schema).getSchemaSize() + schemaSize;
            }
        }
        return schemaSize;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Schema schemaFor(Class cls) {
        ExtensionSchemaLite extensionSchemaLite;
        MessageSchema messageSchemaNewSchema;
        Internal.checkNotNull(cls, "messageType");
        Schema schema = (Schema) this.schemaCache.get(cls);
        if (schema != null) {
            return schema;
        }
        ManifestSchemaFactory manifestSchemaFactory = this.schemaFactory;
        manifestSchemaFactory.getClass();
        Class cls2 = SchemaUtil.GENERATED_MESSAGE_CLASS;
        if (!GeneratedMessageLite.class.isAssignableFrom(cls)) {
            Class cls3 = Android.MEMORY_CLASS;
            Class cls4 = SchemaUtil.GENERATED_MESSAGE_CLASS;
            if (cls4 != null && !cls4.isAssignableFrom(cls)) {
                Path$$ExternalSyntheticBUOutline0.m("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                return null;
            }
        }
        MessageInfo messageInfoMessageInfoFor = manifestSchemaFactory.messageInfoFactory.messageInfoFor(cls);
        if ((((RawMessageInfo) messageInfoMessageInfoFor).flags & 2) == 2) {
            Class cls5 = Android.MEMORY_CLASS;
            if (GeneratedMessageLite.class.isAssignableFrom(cls)) {
                UnknownFieldSetLiteSchema unknownFieldSetLiteSchema = SchemaUtil.UNKNOWN_FIELD_SET_LITE_SCHEMA;
                ExtensionSchemaLite extensionSchemaLite2 = ExtensionSchemas.LITE_SCHEMA;
                MessageLite defaultInstance = ((RawMessageInfo) messageInfoMessageInfoFor).getDefaultInstance();
                MessageSetSchema messageSetSchema = new MessageSetSchema();
                messageSetSchema.unknownFieldSchema = unknownFieldSetLiteSchema;
                messageSetSchema.extensionSchema = extensionSchemaLite2;
                messageSetSchema.defaultInstance = defaultInstance;
                VarHandle.storeStoreFence();
                messageSchemaNewSchema = messageSetSchema;
            } else {
                UnknownFieldSchema unknownFieldSchema = SchemaUtil.UNKNOWN_FIELD_SET_FULL_SCHEMA;
                ExtensionSchemaLite extensionSchemaLite3 = ExtensionSchemas.FULL_SCHEMA;
                if (extensionSchemaLite3 == null) {
                    Path$$ExternalSyntheticBUOutline0.m$1("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                MessageLite defaultInstance2 = ((RawMessageInfo) messageInfoMessageInfoFor).getDefaultInstance();
                MessageSetSchema messageSetSchema2 = new MessageSetSchema();
                messageSetSchema2.unknownFieldSchema = unknownFieldSchema;
                messageSetSchema2.extensionSchema = extensionSchemaLite3;
                messageSetSchema2.defaultInstance = defaultInstance2;
                VarHandle.storeStoreFence();
                messageSchemaNewSchema = messageSetSchema2;
            }
        } else {
            Class cls6 = Android.MEMORY_CLASS;
            if (GeneratedMessageLite.class.isAssignableFrom(cls)) {
                messageSchemaNewSchema = MessageSchema.newSchema(messageInfoMessageInfoFor, NewInstanceSchemas.LITE_SCHEMA, ListFieldSchemas.LITE_SCHEMA, SchemaUtil.UNKNOWN_FIELD_SET_LITE_SCHEMA, ((RawMessageInfo) messageInfoMessageInfoFor).getSyntax().ordinal() != 1 ? ExtensionSchemas.LITE_SCHEMA : null, MapFieldSchemas.LITE_SCHEMA);
            } else {
                NewInstanceSchemaLite newInstanceSchemaLite = NewInstanceSchemas.FULL_SCHEMA;
                ListFieldSchemaLite listFieldSchemaLite = ListFieldSchemas.FULL_SCHEMA;
                UnknownFieldSchema unknownFieldSchema2 = SchemaUtil.UNKNOWN_FIELD_SET_FULL_SCHEMA;
                if (((RawMessageInfo) messageInfoMessageInfoFor).getSyntax().ordinal() != 1) {
                    ExtensionSchemaLite extensionSchemaLite4 = ExtensionSchemas.FULL_SCHEMA;
                    if (extensionSchemaLite4 == null) {
                        Path$$ExternalSyntheticBUOutline0.m$1("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                    extensionSchemaLite = extensionSchemaLite4;
                } else {
                    extensionSchemaLite = null;
                }
                messageSchemaNewSchema = MessageSchema.newSchema(messageInfoMessageInfoFor, newInstanceSchemaLite, listFieldSchemaLite, unknownFieldSchema2, extensionSchemaLite, MapFieldSchemas.FULL_SCHEMA);
            }
        }
        Schema schema2 = (Schema) ((ConcurrentHashMap) this.schemaCache).putIfAbsent(cls, messageSchemaNewSchema);
        return schema2 != null ? schema2 : messageSchemaNewSchema;
    }
}
