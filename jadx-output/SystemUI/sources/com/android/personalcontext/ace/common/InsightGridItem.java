package com.android.personalcontext.ace.common;

import android.service.personalcontext.insight.ContextInsight;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class InsightGridItem {
    public static final Companion Companion = new Companion();
    private final ContextInsight insight;
    public final int span;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public InsightGridItem(ContextInsight contextInsight, int i) {
        this.insight = contextInsight;
        this.span = i;
    }

    public final ContextInsight component1() {
        return this.insight;
    }

    public final InsightGridItem copy(ContextInsight contextInsight, int i) {
        return new InsightGridItem(contextInsight, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InsightGridItem)) {
            return false;
        }
        InsightGridItem insightGridItem = (InsightGridItem) obj;
        return Intrinsics.areEqual(this.insight, insightGridItem.insight) && this.span == insightGridItem.span;
    }

    public final ContextInsight getInsight() {
        return this.insight;
    }

    public final int getSpan() {
        return this.span;
    }

    public final int hashCode() {
        return Integer.hashCode(this.span) + (this.insight.hashCode() * 31);
    }

    public String toString() {
        return "InsightGridItem(insight=" + this.insight + ", span=" + this.span + ")";
    }
}
