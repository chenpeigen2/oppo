package com.oplusos.systemui.statusbar.util;

import android.os.SystemProperties;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class AnimationDuringFoldingUtil {
    public static final Long RECOVER_ALPHA_DURATION = Long.valueOf(SystemProperties.getLong("systemui.statusbar.fold.recover.duration", 1500));
    public static final Long ALPHA_DURATION = Long.valueOf(SystemProperties.getLong("systemui.statusbar.fold.recover.alpha.duration", 100));
}
