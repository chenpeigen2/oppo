package com.android.wm.shell.compatui.api.events;

import com.android.wm.shell.compatui.api.events.CompatUIBaseEvent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface CompatUICallbackEventConsumer<E extends CompatUIBaseEvent, R> extends ExecutionContextOwner {
    R process(E e);
}
