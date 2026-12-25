package com.android.settingslib.metadata;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.settingslib.metadata.KeyParametersSchema;
import com.android.systemui.compose.ComposeInitializer$$ExternalSyntheticBUOutline0;
import com.google.protobuf.Internal$$ExternalSyntheticBUOutline0;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ValidatedKeyParameters extends KeyParameters {
    public static final Companion Companion = new Companion();
    private static final ValidatedKeyParameters EMPTY = new ValidatedKeyParameters(KeyParametersKt.KeyParametersSchema(new ValidatedKeyParameters$$ExternalSyntheticLambda0()), MapsKt__MapsKt.emptyMap());
    private final KeyParametersSchema schema;
    private final Map<String, String> values;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ValidatedKeyParameters getEMPTY() {
            return ValidatedKeyParameters.EMPTY;
        }
    }

    public ValidatedKeyParameters(KeyParametersSchema keyParametersSchema, Map<String, String> map) {
        super(map);
        this.schema = keyParametersSchema;
        this.values = map;
    }

    public final Map<String, String> component2() {
        return this.values;
    }

    public final ValidatedKeyParameters copy(KeyParametersSchema keyParametersSchema, Map<String, String> map) {
        return new ValidatedKeyParameters(keyParametersSchema, map);
    }

    @Override // com.android.settingslib.metadata.KeyParameters
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ValidatedKeyParameters)) {
            return false;
        }
        ValidatedKeyParameters validatedKeyParameters = (ValidatedKeyParameters) obj;
        return Intrinsics.areEqual(this.schema, validatedKeyParameters.schema) && Intrinsics.areEqual(this.values, validatedKeyParameters.values);
    }

    @Override // com.android.settingslib.metadata.KeyParameters
    public String get(String str) {
        if (this.schema.containsKey(str)) {
            return getValues().get(str);
        }
        Internal$$ExternalSyntheticBUOutline0.m("Parameter '", str, "' is not defined in the schema (contains ", this.schema.getParameters().keySet(), ").");
        return null;
    }

    public final String getRequired(String str) {
        boolean zContainsKey = this.schema.containsKey(str);
        KeyParametersSchema keyParametersSchema = this.schema;
        if (!zContainsKey) {
            Internal$$ExternalSyntheticBUOutline0.m("Parameter '", str, "' is not defined in the schema. (contains ", keyParametersSchema.getParameters().keySet(), ")");
            return null;
        }
        if (!keyParametersSchema.isRequiredParameter$frameworks__base__packages__SettingsLib__Metadata__android_common__SettingsLibMetadata(str)) {
            Path$$ExternalSyntheticBUOutline0.m(Bundler$$ExternalSyntheticOutline0.m("Parameter '", str, "' is not defined as required in the schema."));
            return null;
        }
        String str2 = getValues().get(str);
        if (str2 != null) {
            return str2;
        }
        ComposeInitializer$$ExternalSyntheticBUOutline0.m("Value for required parameter '", str, "' was null.");
        return null;
    }

    public final <T> T getTyped(String str) {
        KeyParametersSchema.ParameterDefinition parameterDefinition;
        if (get(str) != null && (parameterDefinition = this.schema.getParameters().get(str)) != null) {
            parameterDefinition.getType();
        }
        return null;
    }

    @Override // com.android.settingslib.metadata.KeyParameters
    public Map<String, String> getValues() {
        return this.values;
    }

    @Override // com.android.settingslib.metadata.KeyParameters
    public final int hashCode() {
        return this.values.hashCode() + (this.schema.hashCode() * 31);
    }

    public String toString() {
        return "ValidatedKeyParameters(schema=" + this.schema + ", values=" + this.values + ")";
    }
}
