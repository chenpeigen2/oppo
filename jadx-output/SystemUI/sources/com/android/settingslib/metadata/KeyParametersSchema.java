package com.android.settingslib.metadata;

import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.settingslib.metadata.preferencesapi.types.ApiType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class KeyParametersSchema {
    private final Map<String, ParameterDefinition> schema;

    public KeyParametersSchema(Map map) {
        this.schema = map;
    }

    public final boolean containsKey(String str) {
        return this.schema.containsKey(str);
    }

    public final Map<String, ParameterDefinition> getParameters() {
        return this.schema;
    }

    public final boolean isRequiredParameter$frameworks__base__packages__SettingsLib__Metadata__android_common__SettingsLibMetadata(String str) {
        ParameterDefinition parameterDefinition = this.schema.get(str);
        if (parameterDefinition != null) {
            return parameterDefinition.getRequired();
        }
        return false;
    }

    public final ValidatedKeyParameters prepare(Map<String, String> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ParameterDefinition> entry : this.schema.entrySet()) {
            String key = entry.getKey();
            ParameterDefinition value = entry.getValue();
            String str = map.get(key);
            if (str != null) {
                linkedHashMap.put(key, str);
            } else if (value.getRequired()) {
                Path$$ExternalSyntheticBUOutline0.m(Bundler$$ExternalSyntheticOutline0.m("Required parameter '", key, "' is missing."));
                return null;
            }
        }
        return new ValidatedKeyParameters(this, linkedHashMap);
    }

    public final ValidatedKeyParameters prepareEmpty() {
        return new ValidatedKeyParameters(this, MapsKt__MapsKt.emptyMap());
    }

    public final ValidatedKeyParameters prepareWith(ValidatedKeyParameters validatedKeyParameters, Map<String, String> map) {
        Map<String, String> linkedHashMap;
        Map<String, String> values;
        if (validatedKeyParameters == null || (values = validatedKeyParameters.getValues()) == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(values)) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        linkedHashMap.putAll(map);
        return prepare(linkedHashMap);
    }

    public final String toJsonString(Context context) {
        Map<String, ParameterDefinition> map = this.schema;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), ((ParameterDefinition) entry.getValue()).toParameterSchemaMap(context));
        }
        return new JSONObject(linkedHashMap).toString();
    }

    public String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("KeyParametersSchema(schema: ", toUnresolvedJsonString(), ")");
    }

    public final String toUnresolvedJsonString() {
        Map<String, ParameterDefinition> map = this.schema;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), ((ParameterDefinition) entry.getValue()).toUnresolvedParameterSchemaMap$frameworks__base__packages__SettingsLib__Metadata__android_common__SettingsLibMetadata());
        }
        return new JSONObject(linkedHashMap).toString();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ParameterDefinition {
        public static final Companion Companion = new Companion();
        public static final String PURPOSE_KEY = "purpose";
        public static final String REQUIRED_KEY = "required";
        private final String name;
        public final int purpose;
        private final HashMap<Integer, String> purposeHashMap;
        public final boolean required;
        private final ApiType type;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
        }

        public ParameterDefinition(String str, String str2, boolean z, ApiType apiType) {
            this(str, str2.hashCode(), z, apiType);
            this.purposeHashMap.put(Integer.valueOf(str2.hashCode()), str2);
        }

        public final String component1() {
            return this.name;
        }

        public final ApiType component4() {
            return null;
        }

        public final ParameterDefinition copy(String str, int i, boolean z, ApiType apiType) {
            return new ParameterDefinition(str, i, z, apiType);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ParameterDefinition)) {
                return false;
            }
            ParameterDefinition parameterDefinition = (ParameterDefinition) obj;
            return Intrinsics.areEqual(this.name, parameterDefinition.name) && this.purpose == parameterDefinition.purpose && this.required == parameterDefinition.required;
        }

        public final String getName() {
            return this.name;
        }

        public final int getPurpose() {
            return this.purpose;
        }

        public final boolean getRequired() {
            return this.required;
        }

        public final ApiType getType() {
            return null;
        }

        public final int hashCode() {
            this.name.hashCode();
            Integer.hashCode(this.purpose);
            Boolean.hashCode(this.required);
            throw null;
        }

        public final Map<String, Object> toParameterSchemaMap(Context context) {
            HashMap<Integer, String> map = this.purposeHashMap;
            int i = this.purpose;
            String string = map.get(Integer.valueOf(i));
            if (string == null) {
                string = context.getString(i);
            }
            return MapsKt__MapsKt.mapOf(TuplesKt.to(PURPOSE_KEY, string), TuplesKt.to(REQUIRED_KEY, Boolean.valueOf(this.required)));
        }

        public String toString() {
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(", type=null)", ConstraintSet$$ExternalSyntheticOutline0.m4621m(this.purpose, "ParameterDefinition(name=", this.name, ", purpose=", ", required="), this.required);
        }

        public final Map<String, Object> toUnresolvedParameterSchemaMap$frameworks__base__packages__SettingsLib__Metadata__android_common__SettingsLibMetadata() {
            return MapsKt__MapsKt.mapOf(TuplesKt.to(PURPOSE_KEY, Integer.valueOf(this.purpose)), TuplesKt.to(REQUIRED_KEY, Boolean.valueOf(this.required)));
        }

        public ParameterDefinition(String str, int i, boolean z, ApiType apiType) {
            this.name = str;
            this.purpose = i;
            this.required = z;
            this.purposeHashMap = new HashMap<>();
        }
    }

    public final ValidatedKeyParameters prepareWith(ValidatedKeyParameters validatedKeyParameters, Pair<String, String>... pairArr) {
        return prepareWith(validatedKeyParameters, MapsKt__MapsKt.toMap(pairArr));
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        private final Map<String, ParameterDefinition> parameters = new LinkedHashMap();

        public final KeyParametersSchema build$frameworks__base__packages__SettingsLib__Metadata__android_common__SettingsLibMetadata() {
            return new KeyParametersSchema(MapsKt__MapsKt.toMap(this.parameters));
        }

        public final Builder parameter(String str, int i, boolean z, ApiType apiType) {
            if (this.parameters.containsKey(str)) {
                Path$$ExternalSyntheticBUOutline0.m(Bundler$$ExternalSyntheticOutline0.m("Parameter '", str, "' is already defined."));
                return null;
            }
            this.parameters.put(str, new ParameterDefinition(str, i, z, apiType));
            return this;
        }

        public final Builder parameter(String str, String str2, boolean z, ApiType apiType) {
            if (!this.parameters.containsKey(str)) {
                this.parameters.put(str, new ParameterDefinition(str, str2, z, apiType));
                return this;
            }
            Path$$ExternalSyntheticBUOutline0.m(Bundler$$ExternalSyntheticOutline0.m("Parameter '", str, "' is already defined."));
            return null;
        }
    }

    public final ValidatedKeyParameters prepare(Pair<?, ?>... pairArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Pair<?, ?> pair : pairArr) {
            Object objComponent1 = pair.component1();
            Object objComponent2 = pair.component2();
            if (objComponent1 instanceof String) {
                String str = (String) objComponent1;
                if (objComponent2 instanceof String) {
                    linkedHashMap.put(str, (String) objComponent2);
                } else {
                    Path$$ExternalSyntheticBUOutline0.m$1("Value is not a string or SafetyAnnotated<String>");
                    return null;
                }
            } else {
                Path$$ExternalSyntheticBUOutline0.m$1("Key is not a string or SafetyAnnotated<String>");
                return null;
            }
        }
        return prepare(linkedHashMap);
    }

    public final ValidatedKeyParameters prepare(Bundle bundle) {
        Set<String> setKeySet = bundle.keySet();
        ArrayList arrayList = new ArrayList();
        for (String str : setKeySet) {
            String string = bundle.getString(str);
            Pair pair = string != null ? TuplesKt.to(str, string) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return prepare(MapsKt__MapsKt.toMap(arrayList));
    }

    public final ValidatedKeyParameters prepare(KeyParameters keyParameters) {
        return prepare(keyParameters.getValues());
    }

    public final ValidatedKeyParameters prepare(String str) {
        return prepare(MapStringsKt.deserializeToMap(str));
    }
}
