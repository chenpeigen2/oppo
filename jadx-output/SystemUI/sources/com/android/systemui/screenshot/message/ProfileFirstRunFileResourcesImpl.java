package com.android.systemui.screenshot.message;

import android.content.ComponentName;
import android.content.Context;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ProfileFirstRunFileResourcesImpl implements ProfileFirstRunFileResources {
    private final Context context;

    public ProfileFirstRunFileResourcesImpl(Context context) {
        this.context = context;
    }

    @Override // com.android.systemui.screenshot.message.ProfileFirstRunFileResources
    public LabeledIcon defaultFileApp() {
        return new LabeledIcon(this.context.getString(R.string.screenshot_default_files_app_name), null);
    }

    @Override // com.android.systemui.screenshot.message.ProfileFirstRunFileResources
    public ComponentName fileManagerComponentName() {
        return ComponentName.unflattenFromString(this.context.getString(R.string.config_screenshotFilesApp));
    }
}
