package com.google.gson;

import com.google.gson.internal.LinkedTreeMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class JsonObject extends JsonElement {
    public final LinkedTreeMap members;

    public JsonObject() {
        LinkedTreeMap.AnonymousClass1 anonymousClass1 = LinkedTreeMap.NATURAL_ORDER;
        this.members = new LinkedTreeMap(false);
    }

    public final void addProperty(String str, String str2) {
        JsonPrimitive jsonPrimitive = new JsonPrimitive();
        jsonPrimitive.value = str2;
        this.members.put(str, jsonPrimitive);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof JsonObject) && ((JsonObject) obj).members.equals(this.members);
        }
        return true;
    }

    public final JsonElement get(String str) {
        return (JsonElement) this.members.get(str);
    }

    public final int hashCode() {
        return this.members.hashCode();
    }
}
