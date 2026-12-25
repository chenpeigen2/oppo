package com.oplus.systemui.statusbar.observer;

import android.net.Uri;
import com.oplusos.systemui.common.observer.AbstractObserver;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class BatteryStyleObserver extends AbstractObserver {
    public static final Companion Companion = new Companion();
    private static final String DISPLAY_BATTERY_STYLE = "display_battery_style";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final String getDISPLAY_BATTERY_STYLE() {
            return BatteryStyleObserver.DISPLAY_BATTERY_STYLE;
        }
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return DISPLAY_BATTERY_STYLE;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.Companion.toSystemUri();
    }
}
