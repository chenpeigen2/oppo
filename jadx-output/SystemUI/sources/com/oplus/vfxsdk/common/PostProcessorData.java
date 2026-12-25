package com.oplus.vfxsdk.common;

import androidx.annotation.Keep;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Keep
/* loaded from: classes8.dex */
public final class PostProcessorData {
    private final String id;
    private final HashMap<String, Uniform> properties;

    public PostProcessorData(String str, HashMap<String, Uniform> map) {
        this.id = str;
        this.properties = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PostProcessorData copy$default(PostProcessorData postProcessorData, String str, HashMap map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = postProcessorData.id;
        }
        if ((i & 2) != 0) {
            map = postProcessorData.properties;
        }
        return postProcessorData.copy(str, map);
    }

    public final String component1() {
        return this.id;
    }

    public final HashMap<String, Uniform> component2() {
        return this.properties;
    }

    public final PostProcessorData copy(String str, HashMap<String, Uniform> map) {
        return new PostProcessorData(str, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PostProcessorData)) {
            return false;
        }
        PostProcessorData postProcessorData = (PostProcessorData) obj;
        return Intrinsics.areEqual(this.id, postProcessorData.id) && Intrinsics.areEqual(this.properties, postProcessorData.properties);
    }

    public final String getId() {
        return this.id;
    }

    public final HashMap<String, Uniform> getProperties() {
        return this.properties;
    }

    public int hashCode() {
        return this.properties.hashCode() + (this.id.hashCode() * 31);
    }

    public String toString() {
        return "PostProcessorData(id=" + this.id + ", properties=" + this.properties + ")";
    }
}
