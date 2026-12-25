package com.android.systemui.communal.posturing.domain.model;

import com.android.personalcontext.ace.visualizer.templates.message.MessageTemplateData$$ExternalSyntheticOutline0;
import com.android.systemui.communal.posturing.shared.model.ConfidenceLevel;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AggregatedConfidenceState {
    public final double avgConfidence;
    public final float latestConfidence;
    private final List<ConfidenceLevel> rawWindow;

    /* JADX WARN: Multi-variable type inference failed */
    public AggregatedConfidenceState(List<? extends ConfidenceLevel> list) {
        this.rawWindow = list;
        double dCoerceIn = 0.0d;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            double confidence = 0.0d;
            while (true) {
                if (!it.hasNext()) {
                    dCoerceIn = RangesKt___RangesKt.coerceIn(confidence / this.rawWindow.size(), 0.0d, 1.0d);
                    break;
                }
                if (((ConfidenceLevel) it.next()) instanceof ConfidenceLevel.Negative) {
                    break;
                } else {
                    confidence += r0.getConfidence();
                }
            }
        }
        this.avgConfidence = dCoerceIn;
        ConfidenceLevel confidenceLevel = (ConfidenceLevel) CollectionsKt___CollectionsKt.lastOrNull((List) this.rawWindow);
        float confidence2 = 0.0f;
        if (confidenceLevel != null && !(confidenceLevel instanceof ConfidenceLevel.Negative)) {
            confidence2 = confidenceLevel.getConfidence();
        }
        this.latestConfidence = confidence2;
    }

    public final List<ConfidenceLevel> component1() {
        return this.rawWindow;
    }

    public final AggregatedConfidenceState copy(List<? extends ConfidenceLevel> list) {
        return new AggregatedConfidenceState(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AggregatedConfidenceState) && Intrinsics.areEqual(this.rawWindow, ((AggregatedConfidenceState) obj).rawWindow);
    }

    public final double getAvgConfidence() {
        return this.avgConfidence;
    }

    public final float getLatestConfidence() {
        return this.latestConfidence;
    }

    public final List<ConfidenceLevel> getRawWindow() {
        return this.rawWindow;
    }

    public final int hashCode() {
        return this.rawWindow.hashCode();
    }

    public String toString() {
        return MessageTemplateData$$ExternalSyntheticOutline0.m("AggregatedConfidenceState(rawWindow=", this.rawWindow, ")");
    }
}
