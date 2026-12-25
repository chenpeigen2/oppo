package com.android.settingslib.fuelgauge;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import android.util.Log;
import java.time.Duration;
import java.time.Instant;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Estimate {
    public static final Companion Companion = new Companion();
    public static final Duration DURATION_ONE_MINUTE = Duration.ofMinutes(1);
    public static final Duration DURATION_TWO_SECONDS = Duration.ofSeconds(2);
    private static final String TAG = "Estimate";
    public final long averageDischargeTime;
    public final long estimateMillis;
    public final boolean isBasedOnUsage;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Estimate getCachedEstimateIfAvailable(Context context) {
            ContentResolver contentResolver = context.getContentResolver();
            if (Duration.between(getLastCacheUpdateTime(context), Instant.now()).compareTo(Estimate.DURATION_ONE_MINUTE) > 0) {
                return null;
            }
            return new Estimate(Settings.Global.getLong(contentResolver, "time_remaining_estimate_millis", -1L), Settings.Global.getLong(contentResolver, "average_time_to_discharge", -1L), Settings.Global.getInt(contentResolver, "time_remaining_estimate_based_on_usage", 0) == 1);
        }

        public final Instant getLastCacheUpdateTime(Context context) {
            return Instant.ofEpochMilli(Settings.Global.getLong(context.getContentResolver(), "battery_estimates_last_update_time", -1L));
        }

        public final void storeCachedEstimate(Context context, Estimate estimate) {
            ContentResolver contentResolver = context.getContentResolver();
            if ((Settings.Global.getInt(contentResolver, "time_remaining_estimate_based_on_usage", 0) == 1) == estimate.isBasedOnUsage && Duration.between(getLastCacheUpdateTime(context), Instant.now()).compareTo(Estimate.DURATION_TWO_SECONDS) < 0) {
                Log.d(Estimate.TAG, "storeCachedEstimate: skip!");
                return;
            }
            Log.d(Estimate.TAG, "storeCachedEstimate");
            Settings.Global.putLong(contentResolver, "time_remaining_estimate_millis", estimate.getEstimateMillis());
            Settings.Global.putInt(contentResolver, "time_remaining_estimate_based_on_usage", estimate.isBasedOnUsage ? 1 : 0);
            Settings.Global.putLong(contentResolver, "average_time_to_discharge", estimate.getAverageDischargeTime());
            Settings.Global.putLong(contentResolver, "battery_estimates_last_update_time", System.currentTimeMillis());
        }
    }

    public Estimate(long j, long j2, boolean z) {
        this.estimateMillis = j;
        this.isBasedOnUsage = z;
        this.averageDischargeTime = j2;
    }

    public static final Estimate getCachedEstimateIfAvailable(Context context) {
        return Companion.getCachedEstimateIfAvailable(context);
    }

    public static final Instant getLastCacheUpdateTime(Context context) {
        return Companion.getLastCacheUpdateTime(context);
    }

    public static final void storeCachedEstimate(Context context, Estimate estimate) {
        Companion.storeCachedEstimate(context, estimate);
    }

    public final long getAverageDischargeTime() {
        return this.averageDischargeTime;
    }

    public final long getEstimateMillis() {
        return this.estimateMillis;
    }
}
