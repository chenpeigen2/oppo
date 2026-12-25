package com.android.personalcontext.ace.common.wrappers;

import android.service.personalcontext.RenderToken;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class RenderTokenWrapper implements IRenderToken {
    private final RenderToken original;

    public RenderTokenWrapper(RenderToken renderToken) {
        this.original = renderToken;
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IRenderToken
    public RenderToken unwrap() {
        return this.original;
    }
}
