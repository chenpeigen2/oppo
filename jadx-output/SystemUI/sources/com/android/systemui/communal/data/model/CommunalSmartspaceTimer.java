package com.android.systemui.communal.data.model;

import android.widget.RemoteViews;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalSmartspaceTimer {
    public final long createdTimestampMillis;
    private final RemoteViews remoteViews;
    private final String smartspaceTargetId;

    public CommunalSmartspaceTimer(String str, long j, RemoteViews remoteViews) {
        this.smartspaceTargetId = str;
        this.createdTimestampMillis = j;
        this.remoteViews = remoteViews;
    }

    public final String component1() {
        return this.smartspaceTargetId;
    }

    public final RemoteViews component3() {
        return this.remoteViews;
    }

    public final CommunalSmartspaceTimer copy(String str, long j, RemoteViews remoteViews) {
        return new CommunalSmartspaceTimer(str, j, remoteViews);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommunalSmartspaceTimer)) {
            return false;
        }
        CommunalSmartspaceTimer communalSmartspaceTimer = (CommunalSmartspaceTimer) obj;
        return Intrinsics.areEqual(this.smartspaceTargetId, communalSmartspaceTimer.smartspaceTargetId) && this.createdTimestampMillis == communalSmartspaceTimer.createdTimestampMillis && Intrinsics.areEqual(this.remoteViews, communalSmartspaceTimer.remoteViews);
    }

    public final long getCreatedTimestampMillis() {
        return this.createdTimestampMillis;
    }

    public final RemoteViews getRemoteViews() {
        return this.remoteViews;
    }

    public final String getSmartspaceTargetId() {
        return this.smartspaceTargetId;
    }

    public final int hashCode() {
        return this.remoteViews.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.smartspaceTargetId.hashCode() * 31, 31, this.createdTimestampMillis);
    }

    public String toString() {
        String str = this.smartspaceTargetId;
        RemoteViews remoteViews = this.remoteViews;
        StringBuilder sbM = SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(this.createdTimestampMillis, "CommunalSmartspaceTimer(smartspaceTargetId=", str, ", createdTimestampMillis=");
        sbM.append(", remoteViews=");
        sbM.append(remoteViews);
        sbM.append(")");
        return sbM.toString();
    }
}
