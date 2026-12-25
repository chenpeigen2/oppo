package com.android.settingslib.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.preference.Preference;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class AppPreference extends Preference {
    public AppPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        init$9(context);
    }

    public final void init$9(Context context) {
        setLayoutResource(SettingsThemeHelper.isExpressiveTheme(context) ? R.layout.settingslib_expressive_preference : R.layout.preference_app);
    }

    public AppPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init$9(context);
    }

    public AppPreference(Context context) {
        super(context);
        init$9(context);
    }

    public AppPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init$9(context);
    }
}
