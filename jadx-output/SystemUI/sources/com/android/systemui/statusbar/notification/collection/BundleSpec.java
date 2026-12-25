package com.android.systemui.statusbar.notification.collection;

import android.R;
import android.app.NotificationChannel;
import android.service.notification.DynamicBundle;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BundleSpec {
    public final int bucket;
    public final int bundleType;
    public final int icon;
    private final String key;
    private final String summaryText;
    public final int summaryTextRes;
    public final int titleText;
    public static final Companion Companion = new Companion();
    private static final BundleSpec PROMOTIONS = new BundleSpec(R.string.upload_file, com.android.systemui.R.string.notification_guts_promotions_summary, com.android.systemui.R.drawable.ic_promotions, 13, 1, 8, "android.app.promotions", null);
    private static final BundleSpec SOCIAL_MEDIA = new BundleSpec(17042124, com.android.systemui.R.string.notification_guts_social_summary, com.android.systemui.R.drawable.ic_social, 11, 2, 8, "android.app.social", null);
    private static final BundleSpec NEWS = new BundleSpec(R.string.permdesc_sim_communication, com.android.systemui.R.string.notification_guts_news_summary, com.android.systemui.R.drawable.ic_news, 10, 3, 8, "android.app.news", null);
    private static final BundleSpec RECOMMENDED = new BundleSpec(R.string.usb_ptp_notification_title, com.android.systemui.R.string.notification_guts_recs_summary, com.android.systemui.R.drawable.ic_recs, 12, 4, 8, "android.app.recs", null);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final BundleSpec fromDynamicBundle(DynamicBundle dynamicBundle) {
            String channelIdForBundleType = NotificationChannel.getChannelIdForBundleType(dynamicBundle.getDynamicBundleType());
            channelIdForBundleType.getClass();
            String bundleName = dynamicBundle.getBundleName();
            return new BundleSpec(R.string.upload_file, 0, com.android.systemui.R.drawable.ic_dynamic_bundle, 15, dynamicBundle.getDynamicBundleType(), 4, channelIdForBundleType, bundleName);
        }

        public final BundleSpec getNEWS() {
            return BundleSpec.NEWS;
        }

        public final BundleSpec getPROMOTIONS() {
            return BundleSpec.PROMOTIONS;
        }

        public final BundleSpec getRECOMMENDED() {
            return BundleSpec.RECOMMENDED;
        }

        public final BundleSpec getSOCIAL_MEDIA() {
            return BundleSpec.SOCIAL_MEDIA;
        }
    }

    public /* synthetic */ BundleSpec(int i, int i2, int i3, int i4, int i5, int i6, String str, String str2) {
        this(str, i, (i6 & 4) != 0 ? 0 : i2, (i6 & 8) != 0 ? null : str2, i3, i4, i5);
    }

    public final String component1() {
        return this.key;
    }

    public final String component4() {
        return this.summaryText;
    }

    public final BundleSpec copy(String str, int i, int i2, String str2, int i3, int i4, int i5) {
        return new BundleSpec(str, i, i2, str2, i3, i4, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BundleSpec)) {
            return false;
        }
        BundleSpec bundleSpec = (BundleSpec) obj;
        return Intrinsics.areEqual(this.key, bundleSpec.key) && this.titleText == bundleSpec.titleText && this.summaryTextRes == bundleSpec.summaryTextRes && Intrinsics.areEqual(this.summaryText, bundleSpec.summaryText) && this.icon == bundleSpec.icon && this.bucket == bundleSpec.bucket && this.bundleType == bundleSpec.bundleType;
    }

    public final int getBucket() {
        return this.bucket;
    }

    public final int getBundleType() {
        return this.bundleType;
    }

    public final int getIcon() {
        return this.icon;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getSummaryText() {
        return this.summaryText;
    }

    public final int getSummaryTextRes() {
        return this.summaryTextRes;
    }

    public final int getTitleText() {
        return this.titleText;
    }

    public final int hashCode() {
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.summaryTextRes, MonoSpline$$ExternalSyntheticOutline0.m(this.titleText, this.key.hashCode() * 31, 31), 31);
        String str = this.summaryText;
        return Integer.hashCode(this.bundleType) + MonoSpline$$ExternalSyntheticOutline0.m(this.bucket, MonoSpline$$ExternalSyntheticOutline0.m(this.icon, (iM + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
    }

    public String toString() {
        String str = this.key;
        String str2 = this.summaryText;
        StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(this.titleText, "BundleSpec(key=", str, ", titleText=", ", summaryTextRes=");
        BluetoothUtils$$ExternalSyntheticOutline0.m(this.summaryTextRes, ", summaryText=", str2, ", icon=", sbM4621m);
        RectList$$ExternalSyntheticOutline0.m(this.icon, this.bucket, ", bucket=", ", bundleType=", sbM4621m);
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.bundleType, ")", sbM4621m);
    }

    public BundleSpec(String str, int i, int i2, String str2, int i3, int i4, int i5) {
        this.key = str;
        this.titleText = i;
        this.summaryTextRes = i2;
        this.summaryText = str2;
        this.icon = i3;
        this.bucket = i4;
        this.bundleType = i5;
    }
}
