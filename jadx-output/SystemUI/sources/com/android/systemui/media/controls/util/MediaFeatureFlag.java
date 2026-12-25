package com.android.systemui.media.controls.util;

import android.content.Context;
import com.android.systemui.util.Utils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaFeatureFlag {
    private final Context context;

    public MediaFeatureFlag(Context context) {
        this.context = context;
    }

    public final boolean getEnabled() {
        return Utils.useQsMediaPlayer(this.context);
    }
}
