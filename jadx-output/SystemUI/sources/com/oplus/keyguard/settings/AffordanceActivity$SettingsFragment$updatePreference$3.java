package com.oplus.keyguard.settings;

import android.widget.ImageView;
import com.oplus.keyguard.settings.AffordanceActivity;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AffordanceActivity$SettingsFragment$updatePreference$3 implements Runnable {
    public /* synthetic */ AffordanceActivity.SettingsFragment this$0;

    @Override // java.lang.Runnable
    public final void run() {
        AffordanceActivity.SettingsFragment settingsFragment = this.this$0;
        String str = settingsFragment.mLeftKey;
        ImageView imageView = this.this$0.mLeftIcon;
        if (imageView == null) {
            imageView = null;
        }
        settingsFragment.updateView(imageView, str);
    }
}
