package com.android.systemui.notifications.intelligence.rules.ui.viewmodel;

import com.android.personalcontext.ace.visualizer.templates.message.MessageTemplateData$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RuleDisplayModel {
    private final List<TextChunk> textChunks;

    /* JADX WARN: Multi-variable type inference failed */
    public RuleDisplayModel(List<? extends TextChunk> list) {
        this.textChunks = list;
    }

    public final List<TextChunk> component1() {
        return this.textChunks;
    }

    public final RuleDisplayModel copy(List<? extends TextChunk> list) {
        return new RuleDisplayModel(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RuleDisplayModel) && Intrinsics.areEqual(this.textChunks, ((RuleDisplayModel) obj).textChunks);
    }

    public final List<TextChunk> getTextChunks() {
        return this.textChunks;
    }

    public final int hashCode() {
        return this.textChunks.hashCode();
    }

    public String toString() {
        return MessageTemplateData$$ExternalSyntheticOutline0.m("RuleDisplayModel(textChunks=", this.textChunks, ")");
    }
}
