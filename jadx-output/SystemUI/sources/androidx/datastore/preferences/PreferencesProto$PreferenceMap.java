package androidx.datastore.preferences;

import androidx.datastore.preferences.protobuf.CodedInputStream;
import androidx.datastore.preferences.protobuf.CodedInputStreamReader;
import androidx.datastore.preferences.protobuf.ExtensionRegistryLite;
import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import androidx.datastore.preferences.protobuf.Internal;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import androidx.datastore.preferences.protobuf.MapEntryLite;
import androidx.datastore.preferences.protobuf.MapFieldLite;
import androidx.datastore.preferences.protobuf.Parser;
import androidx.datastore.preferences.protobuf.Protobuf;
import androidx.datastore.preferences.protobuf.Schema;
import androidx.datastore.preferences.protobuf.UninitializedMessageException;
import androidx.datastore.preferences.protobuf.WireFormat$FieldType;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.VarHandle;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PreferencesProto$PreferenceMap extends GeneratedMessageLite implements PreferencesProto$PreferenceMapOrBuilder {
    private static final PreferencesProto$PreferenceMap DEFAULT_INSTANCE;
    private static volatile Parser PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private MapFieldLite<String, PreferencesProto$Value> preferences_ = MapFieldLite.EMPTY_MAP_FIELD;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder extends GeneratedMessageLite.Builder implements PreferencesProto$PreferenceMapOrBuilder {
        @Override // androidx.datastore.preferences.PreferencesProto$PreferenceMapOrBuilder
        @Deprecated
        public Map<String, PreferencesProto$Value> getPreferences() {
            return getPreferencesMap();
        }

        @Override // androidx.datastore.preferences.PreferencesProto$PreferenceMapOrBuilder
        public int getPreferencesCount() {
            return ((PreferencesProto$PreferenceMap) this.instance).getPreferencesMap().size();
        }

        @Override // androidx.datastore.preferences.PreferencesProto$PreferenceMapOrBuilder
        public Map<String, PreferencesProto$Value> getPreferencesMap() {
            return Collections.unmodifiableMap(((PreferencesProto$PreferenceMap) this.instance).getPreferencesMap());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class PreferencesDefaultEntryHolder {
        public static final MapEntryLite defaultEntry;

        static {
            WireFormat$FieldType wireFormat$FieldType = WireFormat$FieldType.STRING;
            WireFormat$FieldType wireFormat$FieldType2 = WireFormat$FieldType.MESSAGE;
            PreferencesProto$Value defaultInstance = PreferencesProto$Value.getDefaultInstance();
            MapEntryLite mapEntryLite = new MapEntryLite();
            MapEntryLite.Metadata metadata = new MapEntryLite.Metadata();
            metadata.keyType = wireFormat$FieldType;
            metadata.valueType = wireFormat$FieldType2;
            metadata.defaultValue = defaultInstance;
            VarHandle.storeStoreFence();
            mapEntryLite.metadata = metadata;
            mapEntryLite.key = "";
            mapEntryLite.value = defaultInstance;
            VarHandle.storeStoreFence();
            defaultEntry = mapEntryLite;
        }
    }

    static {
        PreferencesProto$PreferenceMap preferencesProto$PreferenceMap = new PreferencesProto$PreferenceMap();
        DEFAULT_INSTANCE = preferencesProto$PreferenceMap;
        GeneratedMessageLite.registerDefaultInstance(PreferencesProto$PreferenceMap.class, preferencesProto$PreferenceMap);
    }

    public static PreferencesProto$PreferenceMap getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, PreferencesProto$Value> getMutablePreferencesMap() {
        if (!this.preferences_.isMutable()) {
            this.preferences_ = this.preferences_.mutableCopy();
        }
        return this.preferences_;
    }

    public static Builder newBuilder() {
        return (Builder) ((GeneratedMessageLite.Builder) DEFAULT_INSTANCE.dynamicMethod(GeneratedMessageLite.MethodToInvoke.NEW_BUILDER));
    }

    public static PreferencesProto$PreferenceMap parseFrom(InputStream inputStream) throws InvalidProtocolBufferException {
        CodedInputStream codedInputStreamNewInstance;
        PreferencesProto$PreferenceMap preferencesProto$PreferenceMap = DEFAULT_INSTANCE;
        if (inputStream == null) {
            byte[] bArr = Internal.EMPTY_BYTE_ARRAY;
            codedInputStreamNewInstance = CodedInputStream.newInstance(bArr, 0, bArr.length, false);
        } else {
            CodedInputStream.StreamDecoder streamDecoder = new CodedInputStream.StreamDecoder();
            streamDecoder.currentLimit = Integer.MAX_VALUE;
            Charset charset = Internal.UTF_8;
            streamDecoder.input = inputStream;
            streamDecoder.buffer = new byte[4096];
            streamDecoder.bufferSize = 0;
            streamDecoder.pos = 0;
            streamDecoder.totalBytesRetired = 0;
            VarHandle.storeStoreFence();
            codedInputStreamNewInstance = streamDecoder;
        }
        ExtensionRegistryLite emptyRegistry = ExtensionRegistryLite.getEmptyRegistry();
        GeneratedMessageLite generatedMessageLiteNewMutableInstance$1 = preferencesProto$PreferenceMap.newMutableInstance$1();
        try {
            Protobuf protobuf = Protobuf.getInstance();
            protobuf.getClass();
            Schema schemaSchemaFor = protobuf.schemaFor(generatedMessageLiteNewMutableInstance$1.getClass());
            schemaSchemaFor.mergeFrom(generatedMessageLiteNewMutableInstance$1, CodedInputStreamReader.forCodedInput(codedInputStreamNewInstance), emptyRegistry);
            schemaSchemaFor.makeImmutable(generatedMessageLiteNewMutableInstance$1);
            if (GeneratedMessageLite.isInitialized(generatedMessageLiteNewMutableInstance$1, true)) {
                return (PreferencesProto$PreferenceMap) generatedMessageLiteNewMutableInstance$1;
            }
            throw new InvalidProtocolBufferException(new UninitializedMessageException().getMessage()).setUnfinishedMessage(generatedMessageLiteNewMutableInstance$1);
        } catch (InvalidProtocolBufferException e) {
            e = e;
            if (e.getThrownFromInputStream()) {
                e = new InvalidProtocolBufferException(e);
            }
            throw e.setUnfinishedMessage(generatedMessageLiteNewMutableInstance$1);
        } catch (UninitializedMessageException e2) {
            throw new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(generatedMessageLiteNewMutableInstance$1);
        } catch (IOException e3) {
            if (e3.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e3.getCause());
            }
            throw new InvalidProtocolBufferException(e3).setUnfinishedMessage(generatedMessageLiteNewMutableInstance$1);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e4.getCause());
            }
            throw e4;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke) {
        Parser defaultInstanceBasedParser;
        int iOrdinal = methodToInvoke.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", PreferencesDefaultEntryHolder.defaultEntry});
        }
        if (iOrdinal == 3) {
            return new PreferencesProto$PreferenceMap();
        }
        if (iOrdinal == 4) {
            return new Builder(DEFAULT_INSTANCE);
        }
        if (iOrdinal == 5) {
            return DEFAULT_INSTANCE;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        Parser parser = PARSER;
        if (parser != null) {
            return parser;
        }
        synchronized (PreferencesProto$PreferenceMap.class) {
            try {
                defaultInstanceBasedParser = PARSER;
                if (defaultInstanceBasedParser == null) {
                    defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser();
                    PARSER = defaultInstanceBasedParser;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return defaultInstanceBasedParser;
    }

    @Override // androidx.datastore.preferences.PreferencesProto$PreferenceMapOrBuilder
    @Deprecated
    public Map<String, PreferencesProto$Value> getPreferences() {
        return getPreferencesMap();
    }

    @Override // androidx.datastore.preferences.PreferencesProto$PreferenceMapOrBuilder
    public int getPreferencesCount() {
        return this.preferences_.size();
    }

    @Override // androidx.datastore.preferences.PreferencesProto$PreferenceMapOrBuilder
    public Map<String, PreferencesProto$Value> getPreferencesMap() {
        return Collections.unmodifiableMap(this.preferences_);
    }
}
