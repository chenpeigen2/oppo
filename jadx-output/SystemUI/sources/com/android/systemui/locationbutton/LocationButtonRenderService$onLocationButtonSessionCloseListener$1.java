package com.android.systemui.locationbutton;

import com.android.systemui.locationbutton.ui.session.LocationButtonSession;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LocationButtonRenderService$onLocationButtonSessionCloseListener$1 implements LocationButtonSession.OnLocationButtonSessionCloseListener {
    public /* synthetic */ LocationButtonRenderService this$0;

    @Override // com.android.systemui.locationbutton.ui.session.LocationButtonSession.OnLocationButtonSessionCloseListener
    public final void onSessionClose(LocationButtonSession locationButtonSession) {
        this.this$0.activeLocationButtonSessions.remove(locationButtonSession);
    }
}
