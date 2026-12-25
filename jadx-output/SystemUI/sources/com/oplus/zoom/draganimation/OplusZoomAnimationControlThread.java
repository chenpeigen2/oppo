package com.oplus.zoom.draganimation;

import android.os.HandlerThread;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusZoomAnimationControlThread extends HandlerThread {
    private static final String NAME = "Zoom Animation Control";
    public static boolean sRemindMode;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class ThreadHolder {
        private static final OplusZoomAnimationControlThread INSTANCE = new OplusZoomAnimationControlThread(0);

        private ThreadHolder() {
        }
    }

    private OplusZoomAnimationControlThread() {
        super(NAME);
        start();
    }

    public static final OplusZoomAnimationControlThread getInstance() {
        return ThreadHolder.INSTANCE;
    }

    public static boolean getRemindMode() {
        return sRemindMode;
    }

    public static void setRemindMode(boolean z) {
        sRemindMode = z;
    }

    public /* synthetic */ OplusZoomAnimationControlThread(int i) {
        this();
    }
}
