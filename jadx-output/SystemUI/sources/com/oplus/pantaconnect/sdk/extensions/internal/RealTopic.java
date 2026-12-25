package com.oplus.pantaconnect.sdk.extensions.internal;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.oplus.pantaconnect.sdk.extensions.Topic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class RealTopic implements Topic {
    private final String name;
    private final int tag;

    public RealTopic(String str, int i) {
        this.name = str;
        this.tag = i;
    }

    public static /* synthetic */ RealTopic copy$default(RealTopic realTopic, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = realTopic.name;
        }
        if ((i2 & 2) != 0) {
            i = realTopic.tag;
        }
        return realTopic.copy(str, i);
    }

    public final String component1() {
        return this.name;
    }

    public final int component2() {
        return this.tag;
    }

    public final RealTopic copy(String str, int i) {
        return new RealTopic(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RealTopic)) {
            return false;
        }
        RealTopic realTopic = (RealTopic) obj;
        return Intrinsics.areEqual(this.name, realTopic.name) && this.tag == realTopic.tag;
    }

    @Override // com.oplus.pantaconnect.sdk.extensions.Topic
    public String getName() {
        return this.name;
    }

    @Override // com.oplus.pantaconnect.sdk.extensions.Topic
    public int getTag() {
        return this.tag;
    }

    public int hashCode() {
        return Integer.hashCode(this.tag) + (this.name.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RealTopic(name=");
        sb.append(this.name);
        sb.append(", tag=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.tag, ')');
    }
}
