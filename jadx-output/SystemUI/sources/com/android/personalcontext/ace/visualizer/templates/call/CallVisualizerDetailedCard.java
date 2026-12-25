package com.android.personalcontext.ace.visualizer.templates.call;

import android.app.RemoteAction;
import android.service.personalcontext.insight.DisplayInsight;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CallVisualizerDetailedCard {
    private final RemoteAction dataSource;
    private final DisplayInsight feedback;
    private final String listUuid;
    private final List<CallVisualizerRow> rows;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public CallVisualizerDetailedCard(String str, List<? extends CallVisualizerRow> list, RemoteAction remoteAction, String str2, DisplayInsight displayInsight) {
        this.title = str;
        this.rows = list;
        this.dataSource = remoteAction;
        this.listUuid = str2;
        this.feedback = displayInsight;
    }

    public final String component1() {
        return this.title;
    }

    public final List<CallVisualizerRow> component2() {
        return this.rows;
    }

    public final RemoteAction component3() {
        return this.dataSource;
    }

    public final String component4() {
        return this.listUuid;
    }

    public final DisplayInsight component5() {
        return this.feedback;
    }

    public final CallVisualizerDetailedCard copy(String str, List<? extends CallVisualizerRow> list, RemoteAction remoteAction, String str2, DisplayInsight displayInsight) {
        return new CallVisualizerDetailedCard(str, list, remoteAction, str2, displayInsight);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CallVisualizerDetailedCard)) {
            return false;
        }
        CallVisualizerDetailedCard callVisualizerDetailedCard = (CallVisualizerDetailedCard) obj;
        return Intrinsics.areEqual(this.title, callVisualizerDetailedCard.title) && Intrinsics.areEqual(this.rows, callVisualizerDetailedCard.rows) && Intrinsics.areEqual(this.dataSource, callVisualizerDetailedCard.dataSource) && Intrinsics.areEqual(this.listUuid, callVisualizerDetailedCard.listUuid) && Intrinsics.areEqual(this.feedback, callVisualizerDetailedCard.feedback);
    }

    public final RemoteAction getDataSource() {
        return this.dataSource;
    }

    public final DisplayInsight getFeedback() {
        return this.feedback;
    }

    public final String getListUuid() {
        return this.listUuid;
    }

    public final List<CallVisualizerRow> getRows() {
        return this.rows;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.rows);
        RemoteAction remoteAction = this.dataSource;
        int iM2 = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iM + (remoteAction == null ? 0 : remoteAction.hashCode())) * 31, 31, this.listUuid);
        DisplayInsight displayInsight = this.feedback;
        return iM2 + (displayInsight != null ? displayInsight.hashCode() : 0);
    }

    public String toString() {
        return "CallVisualizerDetailedCard(title=" + this.title + ", rows=" + this.rows + ", dataSource=" + this.dataSource + ", listUuid=" + this.listUuid + ", feedback=" + this.feedback + ")";
    }
}
