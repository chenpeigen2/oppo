package com.oplus.systemui.statusbar.seeding.anim;

import android.util.FloatProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface CoordAnimIcon {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final FloatProperty<CoordAnimIcon> TRANS_X_FOR_COORD = new CoordAnimIcon$Companion$TRANS_X_FOR_COORD$1("transXForCoord");

        public final FloatProperty<CoordAnimIcon> getTRANS_X_FOR_COORD() {
            return TRANS_X_FOR_COORD;
        }
    }

    float getTransXForCoord();

    void setTransXForCoord(float f);
}
