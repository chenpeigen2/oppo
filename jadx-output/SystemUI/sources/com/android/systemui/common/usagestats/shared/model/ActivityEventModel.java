package com.android.systemui.common.usagestats.shared.model;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ActivityEventModel {
    public final int instanceId;
    private final Lifecycle lifecycle;
    private final String packageName;
    public final long timestamp;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Lifecycle {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Lifecycle[] $VALUES;
        public static final Lifecycle DESTROYED;
        public static final Lifecycle PAUSED;
        public static final Lifecycle RESUMED;
        public static final Lifecycle STOPPED;
        public static final Lifecycle UNKNOWN;

        static {
            Lifecycle lifecycle = new Lifecycle("UNKNOWN", 0);
            UNKNOWN = lifecycle;
            Lifecycle lifecycle2 = new Lifecycle("RESUMED", 1);
            RESUMED = lifecycle2;
            Lifecycle lifecycle3 = new Lifecycle("PAUSED", 2);
            PAUSED = lifecycle3;
            Lifecycle lifecycle4 = new Lifecycle("STOPPED", 3);
            STOPPED = lifecycle4;
            Lifecycle lifecycle5 = new Lifecycle("DESTROYED", 4);
            DESTROYED = lifecycle5;
            Lifecycle[] lifecycleArr = {lifecycle, lifecycle2, lifecycle3, lifecycle4, lifecycle5};
            $VALUES = lifecycleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(lifecycleArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Lifecycle valueOf(String str) {
            return (Lifecycle) Enum.valueOf(Lifecycle.class, str);
        }

        public static Lifecycle[] values() {
            return (Lifecycle[]) $VALUES.clone();
        }
    }

    public ActivityEventModel(int i, String str, Lifecycle lifecycle, long j) {
        this.instanceId = i;
        this.packageName = str;
        this.lifecycle = lifecycle;
        this.timestamp = j;
    }

    public final String component2() {
        return this.packageName;
    }

    public final Lifecycle component3() {
        return this.lifecycle;
    }

    public final ActivityEventModel copy(int i, String str, Lifecycle lifecycle, long j) {
        return new ActivityEventModel(i, str, lifecycle, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityEventModel)) {
            return false;
        }
        ActivityEventModel activityEventModel = (ActivityEventModel) obj;
        return this.instanceId == activityEventModel.instanceId && Intrinsics.areEqual(this.packageName, activityEventModel.packageName) && this.lifecycle == activityEventModel.lifecycle && this.timestamp == activityEventModel.timestamp;
    }

    public final int getInstanceId() {
        return this.instanceId;
    }

    public final Lifecycle getLifecycle() {
        return this.lifecycle;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final int hashCode() {
        return Long.hashCode(this.timestamp) + ((this.lifecycle.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Integer.hashCode(this.instanceId) * 31, 31, this.packageName)) * 31);
    }

    public String toString() {
        String str = this.packageName;
        Lifecycle lifecycle = this.lifecycle;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(this.instanceId, "ActivityEventModel(instanceId=", ", packageName=", str, ", lifecycle=");
        sbM.append(lifecycle);
        sbM.append(", timestamp=");
        sbM.append(this.timestamp);
        sbM.append(")");
        return sbM.toString();
    }
}
