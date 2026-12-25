package com.google.android.setupcompat.logging;

import android.annotation.TargetApi;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PersistableBundle;
import androidx.car.app.navigation.model.Maneuver;
import com.android.systemui.communal.widgets.CommunalWidgetHost$$ExternalSyntheticOutline0;
import com.google.android.setupcompat.internal.ClockProvider;
import com.google.android.setupcompat.internal.PersistableBundles;
import com.google.android.setupcompat.internal.Preconditions;
import com.google.android.setupcompat.internal.Validations;
import com.google.android.setupcompat.util.Logger;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@TargetApi(Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED)
/* loaded from: classes7.dex */
public final class CustomEvent implements Parcelable {
    public static final Parcelable.Creator<CustomEvent> CREATOR = new AnonymousClass1();
    public final MetricKey metricKey;
    public final PersistableBundle persistableBundle;
    public final PersistableBundle piiValues;
    public final long timestampMillis;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.android.setupcompat.logging.CustomEvent$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new CustomEvent(parcel.readLong(), (MetricKey) parcel.readParcelable(MetricKey.class.getClassLoader()), parcel.readPersistableBundle(MetricKey.class.getClassLoader()), parcel.readPersistableBundle(MetricKey.class.getClassLoader()));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new CustomEvent[i];
        }
    }

    public CustomEvent(long j, MetricKey metricKey, PersistableBundle persistableBundle, PersistableBundle persistableBundle2) {
        Preconditions.checkArgument("Timestamp cannot be negative.", j >= 0);
        Preconditions.checkNotNull(metricKey, "MetricKey cannot be null.");
        Preconditions.checkNotNull(persistableBundle, "Bundle cannot be null.");
        Preconditions.checkArgument("Bundle cannot be empty.", !persistableBundle.isEmpty());
        Preconditions.checkNotNull(persistableBundle2, "piiValues cannot be null.");
        tryTrimStringOverMaxLengthInPersistableBundle(persistableBundle);
        this.timestampMillis = j;
        this.metricKey = metricKey;
        this.persistableBundle = new PersistableBundle(persistableBundle);
        this.piiValues = new PersistableBundle(persistableBundle2);
    }

    public static CustomEvent create(MetricKey metricKey, PersistableBundle persistableBundle) {
        PersistableBundle persistableBundle2 = PersistableBundle.EMPTY;
        long j = ClockProvider.ticker.read() / 1000000;
        PersistableBundles.assertIsValid(persistableBundle);
        PersistableBundles.assertIsValid(persistableBundle2);
        return new CustomEvent(j, metricKey, persistableBundle, persistableBundle2);
    }

    public static Bundle toBundle(CustomEvent customEvent) {
        Bundle bundleM = CommunalWidgetHost$$ExternalSyntheticOutline0.m(1, "CustomEvent_version");
        bundleM.putLong("CustomEvent_timestamp", customEvent.timestampMillis);
        bundleM.putBundle("CustomEvent_metricKey", MetricKey.fromMetricKey(customEvent.metricKey));
        PersistableBundle persistableBundle = new PersistableBundle(customEvent.persistableBundle);
        Logger logger = PersistableBundles.LOG;
        Bundle bundle = new Bundle();
        bundle.putAll(persistableBundle);
        bundleM.putBundle("CustomEvent_bundleValues", bundle);
        PersistableBundle persistableBundle2 = customEvent.piiValues;
        Bundle bundle2 = new Bundle();
        bundle2.putAll(persistableBundle2);
        bundleM.putBundle("CustomEvent_pii_bundleValues", bundle2);
        return bundleM;
    }

    public static String trimsStringOverMaxLength(String str) {
        return str.length() <= 50 ? str : "truncated.".concat(str.substring(str.length() - 40));
    }

    public static void tryTrimStringOverMaxLengthInPersistableBundle(PersistableBundle persistableBundle) {
        for (String str : persistableBundle.keySet()) {
            Validations.assertLengthInRange(3, 50, str, "bundle key");
            Object obj = persistableBundle.get(str);
            if (obj instanceof String) {
                String str2 = (String) obj;
                if (str2.length() > 50) {
                    persistableBundle.putString(str, trimsStringOverMaxLength(str2));
                }
            }
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CustomEvent) {
            CustomEvent customEvent = (CustomEvent) obj;
            if (this.timestampMillis == customEvent.timestampMillis) {
                MetricKey metricKey = this.metricKey;
                MetricKey metricKey2 = customEvent.metricKey;
                if (metricKey != metricKey2 && (metricKey == null || !metricKey.equals(metricKey2))) {
                    return false;
                }
                PersistableBundle persistableBundle = this.persistableBundle;
                PersistableBundle persistableBundle2 = customEvent.persistableBundle;
                if (persistableBundle == persistableBundle2) {
                    Logger logger = PersistableBundles.LOG;
                } else if (!PersistableBundles.toMap(persistableBundle).equals(PersistableBundles.toMap(persistableBundle2))) {
                    return false;
                }
                PersistableBundle persistableBundle3 = this.piiValues;
                PersistableBundle persistableBundle4 = customEvent.piiValues;
                return persistableBundle3 == persistableBundle4 || PersistableBundles.toMap(persistableBundle3).equals(PersistableBundles.toMap(persistableBundle4));
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.timestampMillis), this.metricKey, this.persistableBundle, this.piiValues});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.timestampMillis);
        parcel.writeParcelable(this.metricKey, i);
        parcel.writePersistableBundle(this.persistableBundle);
        parcel.writePersistableBundle(this.piiValues);
    }
}
