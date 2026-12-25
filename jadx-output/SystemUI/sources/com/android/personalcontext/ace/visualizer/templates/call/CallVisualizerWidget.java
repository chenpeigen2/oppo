package com.android.personalcontext.ace.visualizer.templates.call;

import android.service.personalcontext.insight.DisplayInsight;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CallVisualizerWidget {
    private final DisplayInsight aiDisclaimer;
    private final DisplayInsight ctaDisplayMoreResults;
    private final List<CallVisualizerDetailedCard> detailedCards;
    private final List<CallVisualizerGeneralCard> generalCardsEmails;
    private final List<CallVisualizerGeneralCard> generalCardsMessages;

    public CallVisualizerWidget(List<CallVisualizerGeneralCard> list, List<CallVisualizerGeneralCard> list2, List<CallVisualizerDetailedCard> list3, DisplayInsight displayInsight, DisplayInsight displayInsight2) {
        this.generalCardsEmails = list;
        this.generalCardsMessages = list2;
        this.detailedCards = list3;
        this.ctaDisplayMoreResults = displayInsight;
        this.aiDisclaimer = displayInsight2;
    }

    public final List<CallVisualizerGeneralCard> component1() {
        return this.generalCardsEmails;
    }

    public final List<CallVisualizerGeneralCard> component2() {
        return this.generalCardsMessages;
    }

    public final List<CallVisualizerDetailedCard> component3() {
        return this.detailedCards;
    }

    public final DisplayInsight component4() {
        return this.ctaDisplayMoreResults;
    }

    public final DisplayInsight component5() {
        return this.aiDisclaimer;
    }

    public final CallVisualizerWidget copy(List<CallVisualizerGeneralCard> list, List<CallVisualizerGeneralCard> list2, List<CallVisualizerDetailedCard> list3, DisplayInsight displayInsight, DisplayInsight displayInsight2) {
        return new CallVisualizerWidget(list, list2, list3, displayInsight, displayInsight2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CallVisualizerWidget)) {
            return false;
        }
        CallVisualizerWidget callVisualizerWidget = (CallVisualizerWidget) obj;
        return Intrinsics.areEqual(this.generalCardsEmails, callVisualizerWidget.generalCardsEmails) && Intrinsics.areEqual(this.generalCardsMessages, callVisualizerWidget.generalCardsMessages) && Intrinsics.areEqual(this.detailedCards, callVisualizerWidget.detailedCards) && Intrinsics.areEqual(this.ctaDisplayMoreResults, callVisualizerWidget.ctaDisplayMoreResults) && Intrinsics.areEqual(this.aiDisclaimer, callVisualizerWidget.aiDisclaimer);
    }

    public final DisplayInsight getAiDisclaimer() {
        return this.aiDisclaimer;
    }

    public final DisplayInsight getCtaDisplayMoreResults() {
        return this.ctaDisplayMoreResults;
    }

    public final List<CallVisualizerDetailedCard> getDetailedCards() {
        return this.detailedCards;
    }

    public final List<CallVisualizerGeneralCard> getGeneralCardsEmails() {
        return this.generalCardsEmails;
    }

    public final List<CallVisualizerGeneralCard> getGeneralCardsMessages() {
        return this.generalCardsMessages;
    }

    public final int hashCode() {
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.generalCardsEmails.hashCode() * 31, 31, this.generalCardsMessages), 31, this.detailedCards);
        DisplayInsight displayInsight = this.ctaDisplayMoreResults;
        int iHashCode = (iM + (displayInsight == null ? 0 : displayInsight.hashCode())) * 31;
        DisplayInsight displayInsight2 = this.aiDisclaimer;
        return iHashCode + (displayInsight2 != null ? displayInsight2.hashCode() : 0);
    }

    public String toString() {
        return "CallVisualizerWidget(generalCardsEmails=" + this.generalCardsEmails + ", generalCardsMessages=" + this.generalCardsMessages + ", detailedCards=" + this.detailedCards + ", ctaDisplayMoreResults=" + this.ctaDisplayMoreResults + ", aiDisclaimer=" + this.aiDisclaimer + ")";
    }
}
