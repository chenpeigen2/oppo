package com.oplus.flashback.settings.guide;

import android.content.Context;
import android.util.AttributeSet;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class SettingsGuideContentView extends BaseGuideContentView {
    public SettingsGuideContentView(Context context) {
        this(context, null);
    }

    @Override // com.oplus.flashback.settings.guide.BaseGuideContentView
    public int getAnimRepeatDelayConfig() {
        return R.integer.setting_anim_repeat_delay;
    }

    @Override // com.oplus.flashback.settings.guide.BaseGuideContentView
    public int getWidgetLayout() {
        return R.layout.flashback_setting_preference_header;
    }

    public SettingsGuideContentView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SettingsGuideContentView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
