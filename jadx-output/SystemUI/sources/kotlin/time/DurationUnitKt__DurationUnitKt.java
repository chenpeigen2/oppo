package kotlin.time;

import com.heytap.mcs.extend.hangviews.HangViewsConstants;
import kotlinx.coroutines.JobSupport$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;
import okio.internal.ByteString$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class DurationUnitKt__DurationUnitKt extends DurationUnitKt__DurationUnitJvmKt {
    public static final DurationUnit durationUnitByIsoChar(char c, boolean z) {
        if (!z) {
            if (c == 'D') {
                return DurationUnit.DAYS;
            }
            ByteString$$ExternalSyntheticBUOutline0.m(c, "Invalid or unsupported duration ISO non-time unit: ");
            return null;
        }
        if (c == 'H') {
            return DurationUnit.HOURS;
        }
        if (c == 'M') {
            return DurationUnit.MINUTES;
        }
        if (c == 'S') {
            return DurationUnit.SECONDS;
        }
        ByteString$$ExternalSyntheticBUOutline0.m(c, "Invalid duration ISO time unit: ");
        return null;
    }

    public static final DurationUnit durationUnitByShortName(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != 100) {
            if (iHashCode != 104) {
                if (iHashCode != 109) {
                    if (iHashCode != 115) {
                        if (iHashCode != 3494) {
                            if (iHashCode != 3525) {
                                if (iHashCode == 3742 && str.equals("us")) {
                                    return DurationUnit.MICROSECONDS;
                                }
                            } else if (str.equals("ns")) {
                                return DurationUnit.NANOSECONDS;
                            }
                        } else if (str.equals("ms")) {
                            return DurationUnit.MILLISECONDS;
                        }
                    } else if (str.equals("s")) {
                        return DurationUnit.SECONDS;
                    }
                } else if (str.equals("m")) {
                    return DurationUnit.MINUTES;
                }
            } else if (str.equals("h")) {
                return DurationUnit.HOURS;
            }
        } else if (str.equals(HangViewsConstants.JSON_ITEM_INTERVAL)) {
            return DurationUnit.DAYS;
        }
        Path$$ExternalSyntheticBUOutline0.m("Unknown duration unit short name: ".concat(str));
        return null;
    }

    public static final String shortName(DurationUnit durationUnit) {
        switch (durationUnit.ordinal()) {
            case 0:
                return "ns";
            case 1:
                return "us";
            case 2:
                return "ms";
            case 3:
                return "s";
            case 4:
                return "m";
            case 5:
                return "h";
            case 6:
                return HangViewsConstants.JSON_ITEM_INTERVAL;
            default:
                JobSupport$$ExternalSyntheticBUOutline0.m(durationUnit, "Unknown unit: ");
                return null;
        }
    }
}
