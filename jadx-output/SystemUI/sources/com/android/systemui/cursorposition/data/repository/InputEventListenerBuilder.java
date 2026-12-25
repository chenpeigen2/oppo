package com.android.systemui.cursorposition.data.repository;

import com.android.systemui.shared.system.InputChannelCompat$InputEventListener;
import kotlinx.coroutines.channels.SendChannel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface InputEventListenerBuilder {
    InputChannelCompat$InputEventListener build(SendChannel sendChannel);
}
