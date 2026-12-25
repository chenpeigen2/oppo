package com.oplus.systemui.people.widget;

import com.android.systemui.people.widget.OplusPeopleSpaceWidgetManagerEx;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusPeopleSpaceWidgetManagerExImpl extends OplusPeopleSpaceWidgetManagerEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "PeopleSpaceWidgetManager";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    @Override // com.android.systemui.people.widget.OplusPeopleSpaceWidgetManagerEx
    public void onUserUnlocked(Executor executor, Runnable runnable) {
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isExpRegion()) {
            executor.execute(runnable);
        } else {
            LogUtil.i$default(LogUtil.TAG_COMMON, TAG, "onUserUnlocked but the region is domestic, skip update", null, 8);
        }
    }
}
