package com.android.systemui.common.usagestats.data.model;

import android.os.UserHandle;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class UsageStatsQuery {
    public final long endTime;
    private final List<String> packageNames;
    public final long startTime;
    private final UserHandle user;

    public UsageStatsQuery(UserHandle userHandle, long j, long j2, List<String> list) {
        this.user = userHandle;
        this.startTime = j;
        this.endTime = j2;
        this.packageNames = list;
    }

    public final UserHandle component1() {
        return this.user;
    }

    public final List<String> component4() {
        return this.packageNames;
    }

    public final UsageStatsQuery copy(UserHandle userHandle, long j, long j2, List<String> list) {
        return new UsageStatsQuery(userHandle, j, j2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UsageStatsQuery)) {
            return false;
        }
        UsageStatsQuery usageStatsQuery = (UsageStatsQuery) obj;
        return Intrinsics.areEqual(this.user, usageStatsQuery.user) && this.startTime == usageStatsQuery.startTime && this.endTime == usageStatsQuery.endTime && Intrinsics.areEqual(this.packageNames, usageStatsQuery.packageNames);
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final List<String> getPackageNames() {
        return this.packageNames;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final UserHandle getUser() {
        return this.user;
    }

    public final int hashCode() {
        return this.packageNames.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.user.hashCode() * 31, 31, this.startTime), 31, this.endTime);
    }

    public String toString() {
        UserHandle userHandle = this.user;
        List<String> list = this.packageNames;
        StringBuilder sb = new StringBuilder("UsageStatsQuery(user=");
        sb.append(userHandle);
        sb.append(", startTime=");
        sb.append(this.startTime);
        DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sb, ", endTime=", this.endTime, ", packageNames=");
        return CarZone$$ExternalSyntheticOutline0.m(sb, list, ")");
    }
}
