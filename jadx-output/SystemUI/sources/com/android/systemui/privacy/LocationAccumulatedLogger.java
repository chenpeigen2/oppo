package com.android.systemui.privacy;

import android.text.format.DateUtils;
import android.util.IndentingPrintWriter;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.internal.annotations.GuardedBy;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LocationAccumulatedLogger {
    private final SystemClock clock;
    private final Object lock = new Object();
    public long loggingStartTime = -1;

    @GuardedBy({"lock"})
    private final Map<LocationLogType, LocationIndicatorLog> locationLogs = MapsKt__MapsKt.mapOf(TuplesKt.to(LocationLogType.NON_SYSTEM_FG, new LocationIndicatorLog()), TuplesKt.to(LocationLogType.SYSTEM, new LocationIndicatorLog()), TuplesKt.to(LocationLogType.BACKGROUND, new LocationIndicatorLog()), TuplesKt.to(LocationLogType.ALL, new LocationIndicatorLog()));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LocationLogType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LocationLogType[] $VALUES;
        public static final LocationLogType ALL;
        public static final LocationLogType BACKGROUND;
        public static final LocationLogType NON_SYSTEM_FG;
        public static final LocationLogType SYSTEM;

        static {
            LocationLogType locationLogType = new LocationLogType("NON_SYSTEM_FG", 0);
            NON_SYSTEM_FG = locationLogType;
            LocationLogType locationLogType2 = new LocationLogType("SYSTEM", 1);
            SYSTEM = locationLogType2;
            LocationLogType locationLogType3 = new LocationLogType("BACKGROUND", 2);
            BACKGROUND = locationLogType3;
            LocationLogType locationLogType4 = new LocationLogType("ALL", 3);
            ALL = locationLogType4;
            LocationLogType[] locationLogTypeArr = {locationLogType, locationLogType2, locationLogType3, locationLogType4};
            $VALUES = locationLogTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(locationLogTypeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static LocationLogType valueOf(String str) {
            return (LocationLogType) Enum.valueOf(LocationLogType.class, str);
        }

        public static LocationLogType[] values() {
            return (LocationLogType[]) $VALUES.clone();
        }
    }

    public LocationAccumulatedLogger(SystemClock systemClock) {
        this.clock = systemClock;
    }

    public final void logForType(LocationLogType locationLogType, boolean z) {
        synchronized (this.lock) {
            try {
                LocationIndicatorLog locationIndicatorLog = this.locationLogs.get(locationLogType);
                if (locationIndicatorLog == null) {
                    return;
                }
                if (z) {
                    locationIndicatorLog.setBlinkCount(locationIndicatorLog.getBlinkCount() + 1);
                    ((SystemClockImpl) this.clock).getClass();
                    locationIndicatorLog.setOnStartTime(android.os.SystemClock.elapsedRealtime());
                } else {
                    ((SystemClockImpl) this.clock).getClass();
                    long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
                    if (locationIndicatorLog.getOnStartTime() != -1) {
                        locationIndicatorLog.setOnDuration((jElapsedRealtime - locationIndicatorLog.getOnStartTime()) + locationIndicatorLog.getOnDuration());
                        locationIndicatorLog.setOnStartTime(-1L);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void startLogging() {
        if (this.loggingStartTime == -1) {
            ((SystemClockImpl) this.clock).getClass();
            this.loggingStartTime = android.os.SystemClock.elapsedRealtime();
        }
    }

    public final void writeToPrintWriter(IndentingPrintWriter indentingPrintWriter) {
        if (this.loggingStartTime != -1) {
            ((SystemClockImpl) this.clock).getClass();
            long jElapsedRealtime = android.os.SystemClock.elapsedRealtime() - this.loggingStartTime;
            indentingPrintWriter.println("Location Indicator logging:");
            indentingPrintWriter.increaseIndent();
            try {
                indentingPrintWriter.println("Total logging duration: " + DateUtils.formatDuration(jElapsedRealtime, 50).toString());
                for (Map.Entry<LocationLogType, LocationIndicatorLog> entry : this.locationLogs.entrySet()) {
                    LocationLogType key = entry.getKey();
                    LocationIndicatorLog value = entry.getValue();
                    indentingPrintWriter.println(key + ": blinks=" + value.getBlinkCount() + ", onDuration=" + DateUtils.formatDuration(value.getOnDuration(), 50).toString());
                }
            } finally {
                indentingPrintWriter.decreaseIndent();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LocationIndicatorLog {
        public int blinkCount;
        public long onDuration;
        public long onStartTime;

        public /* synthetic */ LocationIndicatorLog() {
            this(0, 0L, -1L);
        }

        public final LocationIndicatorLog copy(int i, long j, long j2) {
            return new LocationIndicatorLog(i, j, j2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LocationIndicatorLog)) {
                return false;
            }
            LocationIndicatorLog locationIndicatorLog = (LocationIndicatorLog) obj;
            return this.blinkCount == locationIndicatorLog.blinkCount && this.onDuration == locationIndicatorLog.onDuration && this.onStartTime == locationIndicatorLog.onStartTime;
        }

        public final int getBlinkCount() {
            return this.blinkCount;
        }

        public final long getOnDuration() {
            return this.onDuration;
        }

        public final long getOnStartTime() {
            return this.onStartTime;
        }

        public final int hashCode() {
            return Long.hashCode(this.onStartTime) + ChangeSize$$ExternalSyntheticOutline0.m(Integer.hashCode(this.blinkCount) * 31, 31, this.onDuration);
        }

        public final void setBlinkCount(int i) {
            this.blinkCount = i;
        }

        public final void setOnDuration(long j) {
            this.onDuration = j;
        }

        public final void setOnStartTime(long j) {
            this.onStartTime = j;
        }

        public String toString() {
            return "LocationIndicatorLog(blinkCount=" + this.blinkCount + ", onDuration=" + this.onDuration + ", onStartTime=" + this.onStartTime + ")";
        }

        public LocationIndicatorLog(int i, long j, long j2) {
            this.blinkCount = i;
            this.onDuration = j;
            this.onStartTime = j2;
        }
    }
}
