package com.android.systemui.qs.tiles.impl.alarm.domain.model;

import android.app.AlarmManager;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface AlarmTileModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NextAlarmSet implements AlarmTileModel {
        private final AlarmManager.AlarmClockInfo alarmClockInfo;
        public final boolean is24HourFormat;

        public NextAlarmSet(boolean z, AlarmManager.AlarmClockInfo alarmClockInfo) {
            this.is24HourFormat = z;
            this.alarmClockInfo = alarmClockInfo;
        }

        public final AlarmManager.AlarmClockInfo component2() {
            return this.alarmClockInfo;
        }

        public final NextAlarmSet copy(boolean z, AlarmManager.AlarmClockInfo alarmClockInfo) {
            return new NextAlarmSet(z, alarmClockInfo);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NextAlarmSet)) {
                return false;
            }
            NextAlarmSet nextAlarmSet = (NextAlarmSet) obj;
            return this.is24HourFormat == nextAlarmSet.is24HourFormat && Intrinsics.areEqual(this.alarmClockInfo, nextAlarmSet.alarmClockInfo);
        }

        public final AlarmManager.AlarmClockInfo getAlarmClockInfo() {
            return this.alarmClockInfo;
        }

        public final int hashCode() {
            return this.alarmClockInfo.hashCode() + (Boolean.hashCode(this.is24HourFormat) * 31);
        }

        public String toString() {
            return "NextAlarmSet(is24HourFormat=" + this.is24HourFormat + ", alarmClockInfo=" + this.alarmClockInfo + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NoAlarmSet implements AlarmTileModel {
        public static final NoAlarmSet INSTANCE = new NoAlarmSet();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof NoAlarmSet);
        }

        public final int hashCode() {
            return 167450716;
        }

        public String toString() {
            return "NoAlarmSet";
        }
    }
}
