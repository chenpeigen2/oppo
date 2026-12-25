package com.google.gson.internal.bind;

import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.compose.animation.scene.ElementKt$$ExternalSyntheticBUOutline0;
import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.FieldNamingStrategy;
import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.Since;
import com.google.gson.annotations.Until;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.internal.ReflectionAccessFilterHelper;
import com.google.gson.internal.reflect.ReflectionHelper;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageViewInfo;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ReflectiveTypeAdapterFactory implements TypeAdapterFactory {
    public ConstructorConstructor constructorConstructor;
    public Excluder excluder;
    public FieldNamingStrategy fieldNamingPolicy;
    public JsonAdapterAnnotationTypeAdapterFactory jsonAdapterFactory;
    public List reflectionFilters;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$1, reason: invalid class name */
    public final class AnonymousClass1 {
        public boolean deserialized;
        public Field field;
        public String fieldName;
        public String name;
        public boolean serialized;
        public /* synthetic */ Method val$accessor;
        public /* synthetic */ Gson val$context;
        public /* synthetic */ TypeToken val$fieldType;
        public /* synthetic */ boolean val$isPrimitive;
        public /* synthetic */ boolean val$isStaticFinalField;
        public /* synthetic */ boolean val$jsonAdapterPresent;
        public /* synthetic */ TypeAdapter val$typeAdapter;

        public final void write(JsonWriter jsonWriter, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            Object objInvoke;
            TypeAdapter typeAdapterRuntimeTypeWrapper = this.val$typeAdapter;
            if (this.serialized) {
                Method method = this.val$accessor;
                if (method != null) {
                    try {
                        objInvoke = method.invoke(obj, null);
                    } catch (InvocationTargetException e) {
                        throw new JsonIOException(Bundler$$ExternalSyntheticOutline0.m("Accessor ", ReflectionHelper.getAccessibleObjectDescription(this.val$accessor, false), " threw exception"), e.getCause());
                    }
                } else {
                    objInvoke = this.field.get(obj);
                }
                if (objInvoke == obj) {
                    return;
                }
                jsonWriter.name(this.name);
                if (!this.val$jsonAdapterPresent) {
                    typeAdapterRuntimeTypeWrapper = new TypeAdapterRuntimeTypeWrapper(this.val$context, typeAdapterRuntimeTypeWrapper, this.val$fieldType.getType());
                }
                typeAdapterRuntimeTypeWrapper.write(jsonWriter, objInvoke);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Adapter<T, A> extends TypeAdapter {
        public final Map boundFields;

        public Adapter(Map map) {
            this.boundFields = map;
        }

        public abstract Object createAccumulator();

        public abstract Object finalize(Object obj);

        @Override // com.google.gson.TypeAdapter
        public final Object read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            Object objCreateAccumulator = createAccumulator();
            try {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    AnonymousClass1 anonymousClass1 = (AnonymousClass1) this.boundFields.get(jsonReader.nextName());
                    if (anonymousClass1 == null || !anonymousClass1.deserialized) {
                        jsonReader.skipValue();
                    } else {
                        readField(objCreateAccumulator, jsonReader, anonymousClass1);
                    }
                }
                jsonReader.endObject();
                return finalize(objCreateAccumulator);
            } catch (IllegalAccessException e) {
                ReflectionHelper.RecordHelper recordHelper = ReflectionHelper.RECORD_HELPER;
                Status$$ExternalSyntheticBUOutline0.m("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
                return null;
            } catch (IllegalStateException e2) {
                throw new JsonSyntaxException(e2);
            }
        }

        public abstract void readField(Object obj, JsonReader jsonReader, AnonymousClass1 anonymousClass1);

        @Override // com.google.gson.TypeAdapter
        public final void write(JsonWriter jsonWriter, Object obj) throws IOException, IllegalArgumentException, InvocationTargetException {
            if (obj == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            try {
                Iterator it = this.boundFields.values().iterator();
                while (it.hasNext()) {
                    ((AnonymousClass1) it.next()).write(jsonWriter, obj);
                }
                jsonWriter.endObject();
            } catch (IllegalAccessException e) {
                ReflectionHelper.RecordHelper recordHelper = ReflectionHelper.RECORD_HELPER;
                Status$$ExternalSyntheticBUOutline0.m("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    final class FieldReflectionAdapter<T> extends Adapter<T, T> {
        public ObjectConstructor constructor;

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final Object createAccumulator() {
            return this.constructor.construct();
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final Object finalize(Object obj) {
            return obj;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final void readField(Object obj, JsonReader jsonReader, AnonymousClass1 anonymousClass1) throws IllegalAccessException, IllegalArgumentException {
            Object obj2 = anonymousClass1.val$typeAdapter.read(jsonReader);
            if (obj2 == null && anonymousClass1.val$isPrimitive) {
                return;
            }
            boolean z = anonymousClass1.val$isStaticFinalField;
            Field field = anonymousClass1.field;
            if (z) {
                throw new JsonIOException("Cannot set value of 'static final' ".concat(ReflectionHelper.getAccessibleObjectDescription(field, false)));
            }
            field.set(obj, obj2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class RecordAdapter<T> extends Adapter<T, Object[]> {
        public static final Map PRIMITIVE_DEFAULTS;
        public Map componentIndices;
        public Constructor constructor;
        public Object[] constructorArgsDefaults;

        static {
            HashMap map = new HashMap();
            map.put(Byte.TYPE, (byte) 0);
            map.put(Short.TYPE, (short) 0);
            map.put(Integer.TYPE, 0);
            map.put(Long.TYPE, 0L);
            map.put(Float.TYPE, Float.valueOf(0.0f));
            map.put(Double.TYPE, Double.valueOf(0.0d));
            map.put(Character.TYPE, (char) 0);
            map.put(Boolean.TYPE, Boolean.FALSE);
            PRIMITIVE_DEFAULTS = map;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final Object createAccumulator() {
            return (Object[]) this.constructorArgsDefaults.clone();
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final Object finalize(Object obj) {
            Object[] objArr = (Object[]) obj;
            try {
                return this.constructor.newInstance(objArr);
            } catch (IllegalAccessException e) {
                ReflectionHelper.RecordHelper recordHelper = ReflectionHelper.RECORD_HELPER;
                Status$$ExternalSyntheticBUOutline0.m("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
                return null;
            } catch (IllegalArgumentException | InstantiationException e2) {
                throw new RuntimeException("Failed to invoke constructor '" + ReflectionHelper.constructorToString(this.constructor) + "' with args " + Arrays.toString(objArr), e2);
            } catch (InvocationTargetException e3) {
                Status$$ExternalSyntheticBUOutline0.m("Failed to invoke constructor '" + ReflectionHelper.constructorToString(this.constructor) + "' with args " + Arrays.toString(objArr), e3.getCause());
                return null;
            }
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final void readField(Object obj, JsonReader jsonReader, AnonymousClass1 anonymousClass1) {
            Object[] objArr = (Object[]) obj;
            Map map = this.componentIndices;
            String str = anonymousClass1.fieldName;
            Integer num = (Integer) map.get(str);
            if (num == null) {
                ElementKt$$ExternalSyntheticBUOutline0.m$1("Could not find the index in the constructor '", ReflectionHelper.constructorToString(this.constructor), "' for field with name '", str, "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
                return;
            }
            int iIntValue = num.intValue();
            Object obj2 = anonymousClass1.val$typeAdapter.read(jsonReader);
            if (obj2 != null || !anonymousClass1.val$isPrimitive) {
                objArr[iIntValue] = obj2;
            } else {
                StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("null is not allowed as value for record component '", str, "' of primitive type; at path ");
                sbM.append(jsonReader.getPath());
                throw new JsonParseException(sbM.toString());
            }
        }
    }

    @Override // com.google.gson.TypeAdapterFactory
    public final TypeAdapter create(Gson gson, TypeToken typeToken) throws NoSuchMethodException, SecurityException {
        Class rawType = typeToken.getRawType();
        if (!Object.class.isAssignableFrom(rawType)) {
            return null;
        }
        ReflectionAccessFilterHelper.getFilterResult(this.reflectionFilters);
        ReflectionHelper.RecordHelper recordHelper = ReflectionHelper.RECORD_HELPER;
        if (!recordHelper.isRecord(rawType)) {
            ObjectConstructor objectConstructor = this.constructorConstructor.get(typeToken);
            FieldReflectionAdapter fieldReflectionAdapter = new FieldReflectionAdapter(getBoundFields(gson, typeToken, rawType, false));
            fieldReflectionAdapter.constructor = objectConstructor;
            VarHandle.storeStoreFence();
            return fieldReflectionAdapter;
        }
        RecordAdapter recordAdapter = new RecordAdapter(getBoundFields(gson, typeToken, rawType, true));
        recordAdapter.componentIndices = new HashMap();
        Constructor canonicalRecordConstructor = recordHelper.getCanonicalRecordConstructor(rawType);
        recordAdapter.constructor = canonicalRecordConstructor;
        ReflectionHelper.makeAccessible(canonicalRecordConstructor);
        String[] recordComponentNames = recordHelper.getRecordComponentNames(rawType);
        for (int i = 0; i < recordComponentNames.length; i++) {
            recordAdapter.componentIndices.put(recordComponentNames[i], Integer.valueOf(i));
        }
        Class<?>[] parameterTypes = recordAdapter.constructor.getParameterTypes();
        recordAdapter.constructorArgsDefaults = new Object[parameterTypes.length];
        for (int i2 = 0; i2 < parameterTypes.length; i2++) {
            recordAdapter.constructorArgsDefaults[i2] = RecordAdapter.PRIMITIVE_DEFAULTS.get(parameterTypes[i2]);
        }
        VarHandle.storeStoreFence();
        return recordAdapter;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x019a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x018b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map getBoundFields(com.google.gson.Gson r26, com.google.gson.reflect.TypeToken r27, java.lang.Class r28, boolean r29) throws java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.getBoundFields(com.google.gson.Gson, com.google.gson.reflect.TypeToken, java.lang.Class, boolean):java.util.Map");
    }

    public final boolean includeField(Field field, boolean z) {
        Excluder excluder = this.excluder;
        if (excluder.excludeClassChecks(field.getType())) {
            return false;
        }
        excluder.excludeClassInStrategy(z);
        if ((136 & field.getModifiers()) != 0) {
            return false;
        }
        if (excluder.version != -1.0d) {
            Since since = (Since) field.getAnnotation(Since.class);
            Until until = (Until) field.getAnnotation(Until.class);
            if (since != null) {
                if (excluder.version < since.value()) {
                    return false;
                }
            }
            if (until != null) {
                if (excluder.version >= until.value()) {
                    return false;
                }
            }
        }
        if (field.isSynthetic() || Excluder.isAnonymousOrNonStaticLocal(field.getType())) {
            return false;
        }
        List list = z ? excluder.serializationStrategies : excluder.deserializationStrategies;
        if (list.isEmpty()) {
            return true;
        }
        FieldAttributes fieldAttributes = new FieldAttributes();
        fieldAttributes.field = field;
        VarHandle.storeStoreFence();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((PictorialMessageViewInfo.SkipStrategy) ((ExclusionStrategy) it.next())).getClass();
            if (fieldAttributes.getName().equals("mEntryDrawable")) {
                return false;
            }
        }
        return true;
    }
}
