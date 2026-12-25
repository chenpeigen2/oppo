package com.android.systemui.cursorposition.data.repository;

import com.android.systemui.shared.system.InputChannelCompat$InputEventReceiver;
import com.android.systemui.shared.system.InputMonitorCompat;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SingleDisplayCursorPositionRepositoryImpl$createInputMonitorCallbackFlow$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ InputMonitorCompat f$0;
    public /* synthetic */ InputChannelCompat$InputEventReceiver f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        InputMonitorCompat inputMonitorCompat = this.f$0;
        InputChannelCompat$InputEventReceiver inputChannelCompat$InputEventReceiver = this.f$1;
        inputMonitorCompat.dispose();
        inputChannelCompat$InputEventReceiver.dispose();
        return Unit.INSTANCE;
    }
}
