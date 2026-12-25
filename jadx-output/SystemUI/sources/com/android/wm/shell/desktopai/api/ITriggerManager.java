package com.android.wm.shell.desktopai.api;

import com.android.wm.shell.desktopai.api.config.TriggerStrategy;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface ITriggerManager {
    void registerTrigger(TriggerStrategy triggerStrategy, Function1 function1);
}
