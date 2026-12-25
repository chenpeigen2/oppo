package com.oplus.systemui.seedlingservice.mediaControl;

import com.oplus.systemui.media.seedling.utils.StatisticsManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class MediaActionRunnable implements Runnable {
    private String cardEntrance = StatisticsManager.UPLOAD_VALUE_DEFAULT;

    public final String getCardEntrance() {
        return this.cardEntrance;
    }

    public final void runOn(String str) {
        this.cardEntrance = str;
        run();
    }

    public final void setCardEntrance(String str) {
        this.cardEntrance = str;
    }
}
