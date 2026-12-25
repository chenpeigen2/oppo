package com.android.settingslib.metadata;

import com.android.settingslib.metadata.KeyParametersSchema;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class KeyParametersKt {
    public static final String KEY_PACKAGE_NAME = "pkg";

    public static final KeyParametersSchema KeyParametersSchema(Function1 function1) {
        KeyParametersSchema.Builder builder = new KeyParametersSchema.Builder();
        function1.invoke(builder);
        return builder.build$frameworks__base__packages__SettingsLib__Metadata__android_common__SettingsLibMetadata();
    }

    public static final String getPackageName(ValidatedKeyParameters validatedKeyParameters) {
        return validatedKeyParameters.get("pkg");
    }

    public static final ValidatedKeyParameters prepareForApp(KeyParametersSchema keyParametersSchema, String str) {
        return keyParametersSchema.prepare(TuplesKt.to("pkg", str));
    }
}
