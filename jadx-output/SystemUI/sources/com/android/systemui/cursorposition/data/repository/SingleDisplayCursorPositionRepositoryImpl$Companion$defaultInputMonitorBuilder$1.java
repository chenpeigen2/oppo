package com.android.systemui.cursorposition.data.repository;

import com.android.systemui.shared.system.InputChannelCompat$InputEventListener;
import com.android.systemui.shared.system.InputMonitorCompat;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.channels.SendChannel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SingleDisplayCursorPositionRepositoryImpl$Companion$defaultInputMonitorBuilder$1 implements InputEventListenerBuilder, InputMonitorBuilder {
    public static final SingleDisplayCursorPositionRepositoryImpl$Companion$defaultInputMonitorBuilder$1 INSTANCE$1 = new SingleDisplayCursorPositionRepositoryImpl$Companion$defaultInputMonitorBuilder$1();
    public static final SingleDisplayCursorPositionRepositoryImpl$Companion$defaultInputMonitorBuilder$1 INSTANCE = new SingleDisplayCursorPositionRepositoryImpl$Companion$defaultInputMonitorBuilder$1();

    @Override // com.android.systemui.cursorposition.data.repository.InputEventListenerBuilder
    public InputChannelCompat$InputEventListener build(SendChannel sendChannel) {
        SingleDisplayCursorPositionRepositoryImpl$Companion$defaultInputEventListenerBuilder$1$1 singleDisplayCursorPositionRepositoryImpl$Companion$defaultInputEventListenerBuilder$1$1 = new SingleDisplayCursorPositionRepositoryImpl$Companion$defaultInputEventListenerBuilder$1$1();
        singleDisplayCursorPositionRepositoryImpl$Companion$defaultInputEventListenerBuilder$1$1.$channel = sendChannel;
        VarHandle.storeStoreFence();
        return singleDisplayCursorPositionRepositoryImpl$Companion$defaultInputEventListenerBuilder$1$1;
    }

    @Override // com.android.systemui.cursorposition.data.repository.InputMonitorBuilder
    public InputMonitorCompat build(String str, int i) {
        return new InputMonitorCompat(str, i);
    }
}
