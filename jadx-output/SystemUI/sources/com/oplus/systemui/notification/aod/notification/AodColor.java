package com.oplus.systemui.notification.aod.notification;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class AodColor {
    public static final Companion Companion = new Companion();
    private static final AodColor EMPTY = new AodColor(2);
    public int state;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final AodColor getEMPTY() {
            return AodColor.EMPTY;
        }
    }

    public AodColor(int i) {
        this.state = i;
    }

    public int getState() {
        return this.state;
    }

    public void setState(int i) {
        this.state = i;
    }
}
