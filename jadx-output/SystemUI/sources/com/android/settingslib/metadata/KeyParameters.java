package com.android.settingslib.metadata;

import android.os.Bundle;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class KeyParameters {
    private final Map<String, String> values;

    public KeyParameters(Map<String, String> map) {
        this.values = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof KeyParameters) {
            return Intrinsics.areEqual(getValues(), ((KeyParameters) obj).getValues());
        }
        return false;
    }

    public String get(String str) {
        return getValues().get(str);
    }

    public Map<String, String> getValues() {
        return this.values;
    }

    public int hashCode() {
        return getValues().hashCode();
    }

    public final Bundle toBundle() {
        return MapStringsKt.toBundle(getValues());
    }

    public final String toParametersString() {
        return MapStringsKt.toSerializableString(getValues());
    }
}
