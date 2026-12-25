package com.android.systemui.statusbar.phone;

import com.android.systemui.Dumpable;
import com.android.systemui.plugins.DarkIconDispatcher;
import java.util.ArrayList;
import java.util.Collection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface SysuiDarkIconDispatcher extends DarkIconDispatcher, Dumpable {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class DarkChange {
        public static final DarkChange EMPTY = new DarkChange(new ArrayList(), DarkIconDispatcher.DEFAULT_ICON_TINT, 0.0f);
        public final Collection areas;
        public final float darkIntensity;
        public final int tint;

        public DarkChange(Collection collection, int i, float f) {
            this.areas = collection;
            this.darkIntensity = f;
            this.tint = i;
        }
    }

    LightBarTransitionsController getTransitionsController();
}
