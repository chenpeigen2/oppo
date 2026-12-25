package com.android.wm.shell.desktopmode.data;

import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopDisplay {
    private Integer activeDeskId;
    private final int displayId;
    private final Set<Desk> orderedDesks = new LinkedHashSet();

    public DesktopDisplay(int i) {
        this.displayId = i;
    }

    public final Integer getActiveDeskId() {
        return this.activeDeskId;
    }

    public final int getDisplayId() {
        return this.displayId;
    }

    public final Set<Desk> getOrderedDesks() {
        return this.orderedDesks;
    }

    public final void setActiveDeskId(Integer num) {
        this.activeDeskId = num;
    }
}
