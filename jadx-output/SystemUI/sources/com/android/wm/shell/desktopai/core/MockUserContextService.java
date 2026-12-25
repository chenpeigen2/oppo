package com.android.wm.shell.desktopai.core;

import com.android.wm.shell.desktopai.api.AggregatedContext;
import com.android.wm.shell.desktopai.api.ContextQuery;
import com.android.wm.shell.desktopai.api.IUserContextService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MockUserContextService implements IUserContextService {
    @Override // com.android.wm.shell.desktopai.api.IUserContextService
    public AggregatedContext getContext(ContextQuery contextQuery) {
        return new AggregatedContext();
    }
}
