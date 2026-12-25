package com.android.personalcontext.ace.client.prototype.example;

import android.os.Bundle;
import android.service.personalcontext.hint.PublishedContextHint;
import android.service.personalcontext.insight.ContextInsight;
import com.android.personalcontext.ace.client.prototype.PrototypeInsight;
import com.android.personalcontext.ace.client.prototype.PrototypeInsightId;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ExampleEmbeddedInsight extends PrototypeInsight {
    public static final Companion Companion = new Companion();
    private final String contactName;
    private final Set<PublishedContextHint> originHints;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion implements PrototypeInsight.Creator {
        @Override // com.android.personalcontext.ace.client.prototype.PrototypeInsight.Creator
        public PrototypeInsight create(Bundle bundle, List<? extends ContextInsight> list, Set<PublishedContextHint> set) {
            String string = bundle.getString("contactName");
            string.getClass();
            return new ExampleEmbeddedInsight(string, set);
        }
    }

    public ExampleEmbeddedInsight(String str, Set<PublishedContextHint> set) {
        super(PrototypeInsightId.ExampleEmbeddedInsightId, Companion);
        this.contactName = str;
        this.originHints = set;
    }

    public final String component1() {
        return this.contactName;
    }

    public final Set<PublishedContextHint> component2() {
        return this.originHints;
    }

    public final ExampleEmbeddedInsight copy(String str, Set<PublishedContextHint> set) {
        return new ExampleEmbeddedInsight(str, set);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExampleEmbeddedInsight)) {
            return false;
        }
        ExampleEmbeddedInsight exampleEmbeddedInsight = (ExampleEmbeddedInsight) obj;
        return Intrinsics.areEqual(this.contactName, exampleEmbeddedInsight.contactName) && Intrinsics.areEqual(this.originHints, exampleEmbeddedInsight.originHints);
    }

    @Override // com.android.personalcontext.ace.client.prototype.PrototypeInsight
    public void exportDataToBundle(Bundle bundle) {
        bundle.putString("contactName", this.contactName);
    }

    public final String getContactName() {
        return this.contactName;
    }

    @Override // com.android.personalcontext.ace.client.prototype.PrototypeInsight
    public Set<PublishedContextHint> getOriginHints() {
        return this.originHints;
    }

    public final int hashCode() {
        return this.originHints.hashCode() + (this.contactName.hashCode() * 31);
    }
}
