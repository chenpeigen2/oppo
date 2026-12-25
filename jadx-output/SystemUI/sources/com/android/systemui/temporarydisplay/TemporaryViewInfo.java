package com.android.systemui.temporarydisplay;

import com.android.internal.logging.InstanceId;
import com.android.wm.shell.splitscreen.StageCoordinatorExt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class TemporaryViewInfo {
    public abstract String getId();

    public abstract InstanceId getInstanceId();

    public abstract ViewPriority getPriority();

    public int getTimeoutMs() {
        return StageCoordinatorExt.MIRAGE_ID_BASE;
    }

    public abstract String getWakeReason();

    public abstract String getWindowTitle();
}
