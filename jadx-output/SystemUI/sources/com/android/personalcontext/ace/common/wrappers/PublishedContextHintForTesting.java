package com.android.personalcontext.ace.common.wrappers;

import android.service.personalcontext.hint.ContextHint;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PublishedContextHintForTesting implements IPublishedContextHint {
    private final ContextHint contextHint;
    private final Set<IRenderToken> renderTokens;

    /* JADX WARN: Multi-variable type inference failed */
    public PublishedContextHintForTesting(ContextHint contextHint, Set<? extends IRenderToken> set) {
        this.contextHint = contextHint;
        this.renderTokens = set;
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IPublishedContextHint
    public ContextHint getContextHint() {
        return this.contextHint;
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IPublishedContextHint
    public Set<IRenderToken> getRenderTokens() {
        return this.renderTokens;
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IPublishedContextHint
    public Void unwrap() {
        return null;
    }
}
