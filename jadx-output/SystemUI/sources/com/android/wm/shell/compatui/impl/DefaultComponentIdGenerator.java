package com.android.wm.shell.compatui.impl;

import com.android.wm.shell.compatui.api.CompatUIComponentIdGenerator;
import com.android.wm.shell.compatui.api.CompatUIInfo;
import com.android.wm.shell.compatui.api.CompatUISpec;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DefaultComponentIdGenerator implements CompatUIComponentIdGenerator {
    @Override // com.android.wm.shell.compatui.api.CompatUIComponentIdGenerator
    public String generateId(CompatUIInfo compatUIInfo, CompatUISpec compatUISpec) {
        return compatUIInfo.getTaskInfo().taskId + "-" + compatUISpec.getName();
    }
}
