package com.google.android.setupcompat.logging.internal;

import android.annotation.TargetApi;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.setupcompat.util.Logger;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FooterBarMixinMetrics {
    public static final String EXTRA_BUTTON_CLICK_ORDER = "ButtonClickOrder";
    public static final String EXTRA_PRIMARY_BUTTON_VISIBILITY = "PrimaryButtonVisibility";
    public static final String EXTRA_SECONDARY_BUTTON_VISIBILITY = "SecondaryButtonVisibility";
    public static final String EXTRA_TERTIARY_BUTTON_VISIBILITY = "TertiaryButtonVisibility";
    public static final Logger LOG = new Logger("FooterBarMixinMetrics");
    public List<String> buttonClickOrder;
    public String primaryButtonVisibility;
    public String secondaryButtonVisibility;
    public String tertiaryButtonVisibility;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface FooterButtonVisibility {
    }

    public static String updateButtonVisibilityState(String str, boolean z) {
        if (!"VisibleUsingXml".equals(str) && !"Visible".equals(str) && !"Invisible".equals(str)) {
            LOG.w("Illegal visibility state: " + str);
        }
        return (z && "Invisible".equals(str)) ? "Invisible_to_Visible" : !z ? "VisibleUsingXml".equals(str) ? "VisibleUsingXml_to_Invisible" : "Visible".equals(str) ? "Visible_to_Invisible" : str : str;
    }

    @TargetApi(Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED)
    public PersistableBundle getMetrics() {
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString(EXTRA_PRIMARY_BUTTON_VISIBILITY, this.primaryButtonVisibility);
        persistableBundle.putString(EXTRA_SECONDARY_BUTTON_VISIBILITY, this.secondaryButtonVisibility);
        persistableBundle.putString(EXTRA_TERTIARY_BUTTON_VISIBILITY, this.tertiaryButtonVisibility);
        persistableBundle.putString(EXTRA_BUTTON_CLICK_ORDER, TextUtils.join(",", this.buttonClickOrder));
        return persistableBundle;
    }
}
