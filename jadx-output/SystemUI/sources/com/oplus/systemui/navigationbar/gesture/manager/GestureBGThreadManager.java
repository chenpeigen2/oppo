package com.oplus.systemui.navigationbar.gesture.manager;

import android.os.Handler;
import com.oplus.dispatch.OCDHandler;
import com.oplus.dispatch.OCDMessageQueue;
import com.oplus.dispatch.QueueAttr;
import com.oplusos.systemui.common.concurrency.OplusThreadFactoryImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class GestureBGThreadManager {
    public static final GestureBGThreadManager INSTANCE = new GestureBGThreadManager();
    private static final String THREAD_NAME = "GestureBg";
    private static final OCDHandler gestureBGHandler;
    private static final OCDMessageQueue gestureBGMessageQueue;

    static {
        OCDMessageQueue oCDMessageQueueBuildOCDMessageQueue = OplusThreadFactoryImpl.INSTANCE.buildOCDMessageQueue(THREAD_NAME, QueueAttr.QUEUE_BG_TIME);
        gestureBGMessageQueue = oCDMessageQueueBuildOCDMessageQueue;
        gestureBGHandler = new OCDHandler(oCDMessageQueueBuildOCDMessageQueue);
    }

    public final Handler getGestureBGHandler() {
        return gestureBGHandler;
    }
}
