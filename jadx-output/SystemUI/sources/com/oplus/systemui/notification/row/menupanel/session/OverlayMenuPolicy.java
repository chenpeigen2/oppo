package com.oplus.systemui.notification.row.menupanel.session;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OverlayMenuPolicy {
    boolean appliesTo(OverlayMenuSessionContext overlayMenuSessionContext);

    OverlayMenuGateResult canAllowShow(OverlayMenuSessionContext overlayMenuSessionContext);

    String getId();

    default void startWatching(OverlayMenuSessionContext overlayMenuSessionContext, OverlayMenuInterruptSink overlayMenuInterruptSink) {
    }

    default void stopWatching() {
    }
}
