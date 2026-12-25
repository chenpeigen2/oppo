package com.oplus.systemui.notification.debug;

import com.android.systemui.CoreStartable;
import com.android.systemui.InitController;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusNotificationDebug implements CoreStartable {
    private final InitController initController;
    private final LogBuffer loggerBuffer;
    private final NotifPipeline pipeline;
    public static final Companion Companion = new Companion();
    private static final List<String> BLACK_LIST = CollectionsKt__CollectionsJVMKt.listOf("com.oplus.olc");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusNotificationDebug(NotifPipeline notifPipeline, InitController initController, LogBuffer logBuffer) {
        this.pipeline = notifPipeline;
        this.initController = initController;
        this.loggerBuffer = logBuffer;
    }

    public final boolean getSkipCheckPostedBeforeLock() {
        return false;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
