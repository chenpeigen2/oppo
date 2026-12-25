package com.oplus.systemui.notification.row.menupanel.session.policies;

import android.hardware.display.DisplayManager;
import android.view.Display;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuGateResult;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuInterruptSink;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuSessionContext;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OrientationChangeOverlayMenuPolicy implements OverlayMenuPolicy {
    private static final Companion Companion = new Companion();
    private final OrientationChangeOverlayMenuPolicy$displayListener$1 displayListener;
    private DisplayManager displayManager;
    private final String id = "orientation_change";
    public int lastRotation = -1;
    public boolean listening;
    private OverlayMenuInterruptSink sink;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OrientationChangeOverlayMenuPolicy() {
        OrientationChangeOverlayMenuPolicy$displayListener$1 orientationChangeOverlayMenuPolicy$displayListener$1 = new OrientationChangeOverlayMenuPolicy$displayListener$1();
        orientationChangeOverlayMenuPolicy$displayListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.displayListener = orientationChangeOverlayMenuPolicy$displayListener$1;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public boolean appliesTo(OverlayMenuSessionContext overlayMenuSessionContext) {
        return true;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public OverlayMenuGateResult canAllowShow(OverlayMenuSessionContext overlayMenuSessionContext) {
        return OverlayMenuGateResult.Allow.INSTANCE;
    }

    public final int defaultDisplayRotation() {
        Display display;
        DisplayManager displayManager = this.displayManager;
        if (displayManager == null || (display = displayManager.getDisplay(0)) == null) {
            return -1;
        }
        return display.getRotation();
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public String getId() {
        return this.id;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public void startWatching(OverlayMenuSessionContext overlayMenuSessionContext, OverlayMenuInterruptSink overlayMenuInterruptSink) {
        this.sink = overlayMenuInterruptSink;
        if (this.listening) {
            return;
        }
        this.displayManager = (DisplayManager) overlayMenuSessionContext.getOriginView().getContext().getSystemService(DisplayManager.class);
        this.lastRotation = defaultDisplayRotation();
        DisplayManager displayManager = this.displayManager;
        if (displayManager != null) {
            displayManager.registerDisplayListener(this.displayListener, null);
        }
        this.listening = true;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public final void stopWatching() {
        if (this.listening) {
            DisplayManager displayManager = this.displayManager;
            if (displayManager != null) {
                displayManager.unregisterDisplayListener(this.displayListener);
            }
            this.displayManager = null;
            this.sink = null;
            this.listening = false;
            this.lastRotation = -1;
        }
    }
}
