package com.oplus.systemui.notification.row.menupanel.session.policies;

import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuInterruptSink;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuSessionController$startWatching$sink$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class WindowInsetOverlayMenuPolicy$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OverlayMenuInterruptSink f$0;
    public /* synthetic */ WindowInsetOverlayMenuPolicy f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((OverlayMenuSessionController$startWatching$sink$1) this.f$0).interrupt(this.f$1.getId());
        return Unit.INSTANCE;
    }
}
