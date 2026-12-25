package com.android.settingslib.applications;

import android.content.res.Configuration;
import android.content.res.Resources;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class InterestingConfigChanges {
    public final int mFlags;
    public final Configuration mLastConfiguration = new Configuration();

    public InterestingConfigChanges(int i) {
        this.mFlags = i;
    }

    public final boolean applyNewConfig(Configuration configuration) {
        Configuration configuration2 = this.mLastConfiguration;
        return (this.mFlags & configuration2.updateFrom(Configuration.generateDelta(configuration2, configuration))) != 0;
    }

    public final boolean applyNewConfig(Resources resources) {
        return applyNewConfig(resources.getConfiguration());
    }
}
