package androidx.datastore.preferences.core;

import androidx.core.view.ViewKt$$ExternalSyntheticBUOutline0;
import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.Serializer;
import androidx.datastore.preferences.PreferencesMapCompat;
import androidx.datastore.preferences.PreferencesProto$PreferenceMap;
import androidx.datastore.preferences.PreferencesProto$StringSet;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.CodedOutputStream;
import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import androidx.datastore.preferences.protobuf.Internal;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PreferencesFileSerializer implements Serializer {
    public static final PreferencesFileSerializer INSTANCE = new PreferencesFileSerializer();
    public static final String fileExtension = "preferences_pb";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PreferencesProto$Value.ValueCase.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[6] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[2] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[3] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[4] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[5] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[7] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[8] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // androidx.datastore.core.Serializer
    public Object readFrom(InputStream inputStream, Continuation continuation) throws CorruptionException {
        byte[] bArr;
        PreferencesProto$PreferenceMap from = PreferencesMapCompat.Companion.readFrom(inputStream);
        MutablePreferences mutablePreferencesCreateMutable = PreferencesFactory.createMutable(new Preferences.Pair[0]);
        for (Map.Entry<String, PreferencesProto$Value> entry : from.getPreferencesMap().entrySet()) {
            String key = entry.getKey();
            PreferencesProto$Value value = entry.getValue();
            PreferencesFileSerializer preferencesFileSerializer = INSTANCE;
            key.getClass();
            value.getClass();
            preferencesFileSerializer.getClass();
            PreferencesProto$Value.ValueCase valueCase = value.getValueCase();
            switch (valueCase == null ? -1 : WhenMappings.$EnumSwitchMapping$0[valueCase.ordinal()]) {
                case -1:
                    throw new CorruptionException("Value case is null.", null);
                case 0:
                default:
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                case 1:
                    mutablePreferencesCreateMutable.set(PreferencesKeys.booleanKey(key), Boolean.valueOf(value.getBoolean()));
                    break;
                case 2:
                    mutablePreferencesCreateMutable.set(PreferencesKeys.floatKey(key), Float.valueOf(value.getFloat()));
                    break;
                case 3:
                    mutablePreferencesCreateMutable.set(PreferencesKeys.doubleKey(key), Double.valueOf(value.getDouble()));
                    break;
                case 4:
                    mutablePreferencesCreateMutable.set(PreferencesKeys.intKey(key), Integer.valueOf(value.getInteger()));
                    break;
                case 5:
                    mutablePreferencesCreateMutable.set(PreferencesKeys.longKey(key), Long.valueOf(value.getLong()));
                    break;
                case 6:
                    mutablePreferencesCreateMutable.set(PreferencesKeys.stringKey(key), value.getString());
                    break;
                case 7:
                    mutablePreferencesCreateMutable.set(PreferencesKeys.stringSetKey(key), CollectionsKt___CollectionsKt.toSet(value.getStringSet().getStringsList()));
                    break;
                case 8:
                    Preferences.Key keyByteArrayKey = PreferencesKeys.byteArrayKey(key);
                    ByteString bytes = value.getBytes();
                    int size = bytes.size();
                    if (size == 0) {
                        bArr = Internal.EMPTY_BYTE_ARRAY;
                    } else {
                        byte[] bArr2 = new byte[size];
                        bytes.copyToInternal(bArr2, size);
                        bArr = bArr2;
                    }
                    mutablePreferencesCreateMutable.set(keyByteArrayKey, bArr);
                    break;
                case 9:
                    throw new CorruptionException("Value not set.", null);
            }
        }
        return mutablePreferencesCreateMutable.toPreferences();
    }

    @Override // androidx.datastore.core.Serializer
    public Object writeTo(Preferences preferences, OutputStream outputStream, Continuation continuation) throws IOException {
        GeneratedMessageLite generatedMessageLiteBuild;
        Map<Preferences.Key, Object> mapAsMap = preferences.asMap();
        PreferencesProto$PreferenceMap.Builder builderNewBuilder = PreferencesProto$PreferenceMap.newBuilder();
        for (Map.Entry<Preferences.Key, Object> entry : mapAsMap.entrySet()) {
            Preferences.Key key = entry.getKey();
            Object value = entry.getValue();
            String name = key.getName();
            if (value instanceof Boolean) {
                generatedMessageLiteBuild = PreferencesProto$Value.newBuilder().setBoolean(((Boolean) value).booleanValue()).build();
            } else if (value instanceof Float) {
                generatedMessageLiteBuild = PreferencesProto$Value.newBuilder().setFloat(((Number) value).floatValue()).build();
            } else if (value instanceof Double) {
                generatedMessageLiteBuild = PreferencesProto$Value.newBuilder().setDouble(((Number) value).doubleValue()).build();
            } else if (value instanceof Integer) {
                generatedMessageLiteBuild = PreferencesProto$Value.newBuilder().setInteger(((Number) value).intValue()).build();
            } else if (value instanceof Long) {
                generatedMessageLiteBuild = PreferencesProto$Value.newBuilder().setLong(((Number) value).longValue()).build();
            } else if (value instanceof String) {
                generatedMessageLiteBuild = PreferencesProto$Value.newBuilder().setString((String) value).build();
            } else if (value instanceof Set) {
                PreferencesProto$Value.Builder builderNewBuilder2 = PreferencesProto$Value.newBuilder();
                PreferencesProto$StringSet.Builder builderNewBuilder3 = PreferencesProto$StringSet.newBuilder();
                builderNewBuilder3.copyOnWrite();
                PreferencesProto$StringSet.access$2700((PreferencesProto$StringSet) builderNewBuilder3.instance, (Set) value);
                generatedMessageLiteBuild = builderNewBuilder2.setStringSet(builderNewBuilder3).build();
            } else {
                if (!(value instanceof byte[])) {
                    Path$$ExternalSyntheticBUOutline0.m$1("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return null;
                }
                byte[] bArr = (byte[]) value;
                generatedMessageLiteBuild = PreferencesProto$Value.newBuilder().setBytes(ByteString.copyFrom(0, bArr.length, bArr)).build();
            }
            builderNewBuilder.getClass();
            name.getClass();
            builderNewBuilder.copyOnWrite();
            ((PreferencesProto$PreferenceMap) builderNewBuilder.instance).getMutablePreferencesMap().put(name, (PreferencesProto$Value) generatedMessageLiteBuild);
        }
        PreferencesProto$PreferenceMap preferencesProto$PreferenceMap = (PreferencesProto$PreferenceMap) builderNewBuilder.build();
        int serializedSize = preferencesProto$PreferenceMap.getSerializedSize();
        Logger logger = CodedOutputStream.logger;
        if (serializedSize > 4096) {
            serializedSize = 4096;
        }
        CodedOutputStream.OutputStreamEncoder outputStreamEncoder = new CodedOutputStream.OutputStreamEncoder();
        if (serializedSize < 0) {
            Path$$ExternalSyntheticBUOutline0.m("bufferSize must be >= 0");
            return null;
        }
        int iMax = Math.max(serializedSize, 20);
        outputStreamEncoder.buffer = new byte[iMax];
        outputStreamEncoder.limit = iMax;
        if (outputStream == null) {
            ViewKt$$ExternalSyntheticBUOutline0.m("out");
            return null;
        }
        outputStreamEncoder.out = outputStream;
        VarHandle.storeStoreFence();
        preferencesProto$PreferenceMap.writeTo(outputStreamEncoder);
        if (outputStreamEncoder.position > 0) {
            outputStreamEncoder.doFlush();
        }
        return Unit.INSTANCE;
    }

    @Override // androidx.datastore.core.Serializer
    public Preferences getDefaultValue() {
        return PreferencesFactory.createEmpty();
    }
}
