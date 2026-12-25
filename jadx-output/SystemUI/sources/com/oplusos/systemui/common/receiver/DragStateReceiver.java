package com.oplusos.systemui.common.receiver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DragStateReceiver extends AbstractReceiver {
    public static volatile DragStateReceiver sInstance;

    public static DragStateReceiver getInstance() {
        if (sInstance == null) {
            synchronized (DragStateReceiver.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new DragStateReceiver();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    @Override // com.oplusos.systemui.common.receiver.AbstractReceiver
    public String[] getActions() {
        return new String[]{"com.oplus.intent.action.EXIT_DRAG_WINDOW", "com.oplus.intent.action.SUCCESS_DRAG_WINDOW", "com.oplus.intent.action.START_DRAG_WINDOW"};
    }
}
