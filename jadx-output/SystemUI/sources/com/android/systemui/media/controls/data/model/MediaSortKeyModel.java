package com.android.systemui.media.controls.data.model;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.internal.logging.InstanceId;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaSortKeyModel {
    public final boolean active;
    private final InstanceId instanceId;
    private final Boolean isPlaying;
    public final boolean isResume;
    public final long lastActive;
    private final String notificationKey;
    public final int playbackLocation;
    public final long updateTime;

    public MediaSortKeyModel(Boolean bool, int i, boolean z, boolean z2, long j, String str, long j2, InstanceId instanceId) {
        this.isPlaying = bool;
        this.playbackLocation = i;
        this.active = z;
        this.isResume = z2;
        this.lastActive = j;
        this.notificationKey = str;
        this.updateTime = j2;
        this.instanceId = instanceId;
    }

    public final Boolean component1() {
        return this.isPlaying;
    }

    public final String component6() {
        return this.notificationKey;
    }

    public final InstanceId component8() {
        return this.instanceId;
    }

    public final MediaSortKeyModel copy(Boolean bool, int i, boolean z, boolean z2, long j, String str, long j2, InstanceId instanceId) {
        return new MediaSortKeyModel(bool, i, z, z2, j, str, j2, instanceId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaSortKeyModel)) {
            return false;
        }
        MediaSortKeyModel mediaSortKeyModel = (MediaSortKeyModel) obj;
        return Intrinsics.areEqual(this.isPlaying, mediaSortKeyModel.isPlaying) && this.playbackLocation == mediaSortKeyModel.playbackLocation && this.active == mediaSortKeyModel.active && this.isResume == mediaSortKeyModel.isResume && this.lastActive == mediaSortKeyModel.lastActive && Intrinsics.areEqual(this.notificationKey, mediaSortKeyModel.notificationKey) && this.updateTime == mediaSortKeyModel.updateTime && Intrinsics.areEqual(this.instanceId, mediaSortKeyModel.instanceId);
    }

    public final boolean getActive() {
        return this.active;
    }

    public final InstanceId getInstanceId() {
        return this.instanceId;
    }

    public final long getLastActive() {
        return this.lastActive;
    }

    public final String getNotificationKey() {
        return this.notificationKey;
    }

    public final int getPlaybackLocation() {
        return this.playbackLocation;
    }

    public final long getUpdateTime() {
        return this.updateTime;
    }

    public final int hashCode() {
        Boolean bool = this.isPlaying;
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.playbackLocation, (bool == null ? 0 : bool.hashCode()) * 31, 31), 31, this.active), 31, this.isResume), 31, this.lastActive);
        String str = this.notificationKey;
        int iM2 = ChangeSize$$ExternalSyntheticOutline0.m((iM + (str == null ? 0 : str.hashCode())) * 31, 31, this.updateTime);
        InstanceId instanceId = this.instanceId;
        return iM2 + (instanceId != null ? instanceId.hashCode() : 0);
    }

    public final Boolean isPlaying() {
        return this.isPlaying;
    }

    public String toString() {
        Boolean bool = this.isPlaying;
        String str = this.notificationKey;
        InstanceId instanceId = this.instanceId;
        StringBuilder sb = new StringBuilder("MediaSortKeyModel(isPlaying=");
        sb.append(bool);
        sb.append(", playbackLocation=");
        sb.append(this.playbackLocation);
        sb.append(", active=");
        KeyguardLogger$$ExternalSyntheticOutline0.m(", isResume=", ", lastActive=", sb, this.active, this.isResume);
        sb.append(this.lastActive);
        sb.append(", notificationKey=");
        sb.append(str);
        DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sb, ", updateTime=", this.updateTime, ", instanceId=");
        sb.append(instanceId);
        sb.append(")");
        return sb.toString();
    }
}
