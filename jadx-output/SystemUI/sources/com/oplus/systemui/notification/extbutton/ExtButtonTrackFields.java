package com.oplus.systemui.notification.extbutton;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ExtButtonTrackFields {
    private final String channelId;
    private final String groupKey;
    private final String packageName;

    public ExtButtonTrackFields(String str, String str2, String str3) {
        this.packageName = str;
        this.groupKey = str2;
        this.channelId = str3;
    }

    public final String component1() {
        return this.packageName;
    }

    public final String component2() {
        return this.groupKey;
    }

    public final String component3() {
        return this.channelId;
    }

    public final ExtButtonTrackFields copy(String str, String str2, String str3) {
        return new ExtButtonTrackFields(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExtButtonTrackFields)) {
            return false;
        }
        ExtButtonTrackFields extButtonTrackFields = (ExtButtonTrackFields) obj;
        return Intrinsics.areEqual(this.packageName, extButtonTrackFields.packageName) && Intrinsics.areEqual(this.groupKey, extButtonTrackFields.groupKey) && Intrinsics.areEqual(this.channelId, extButtonTrackFields.channelId);
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final String getGroupKey() {
        return this.groupKey;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final int hashCode() {
        return this.channelId.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.packageName.hashCode() * 31, 31, this.groupKey);
    }

    public String toString() {
        String str = this.packageName;
        String str2 = this.groupKey;
        return DebugInfo$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("ExtButtonTrackFields(packageName=", str, ", groupKey=", str2, ", channelId="), this.channelId, ")");
    }
}
