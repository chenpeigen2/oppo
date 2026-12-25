package com.android.systemui.notifications.intelligence.rules.shared.model;

import com.android.personalcontext.ace.visualizer.templates.message.MessageTemplateData$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeywordsModel {
    private final List<String> keywords;

    public KeywordsModel(List<String> list) {
        this.keywords = list;
        if (list.isEmpty()) {
            Path$$ExternalSyntheticBUOutline0.m$1("keywords list must be non-empty");
            throw null;
        }
    }

    public final List<String> component1() {
        return this.keywords;
    }

    public final KeywordsModel copy(List<String> list) {
        return new KeywordsModel(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof KeywordsModel) && Intrinsics.areEqual(this.keywords, ((KeywordsModel) obj).keywords);
    }

    public final List<String> getKeywords() {
        return this.keywords;
    }

    public final int hashCode() {
        return this.keywords.hashCode();
    }

    public String toString() {
        return MessageTemplateData$$ExternalSyntheticOutline0.m("KeywordsModel(keywords=", this.keywords, ")");
    }
}
