package com.android.personalcontext.ace.common.wrappers;

import android.service.personalcontext.RenderToken;
import android.service.personalcontext.hint.ContextHint;
import android.service.personalcontext.hint.PublishedContextHint;
import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PublishedContextHintWrapper implements IPublishedContextHint {
    private final PublishedContextHint original;

    public PublishedContextHintWrapper(PublishedContextHint publishedContextHint) {
        this.original = publishedContextHint;
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IPublishedContextHint
    public ContextHint getContextHint() {
        return this.original.getContextHint();
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IPublishedContextHint
    public Set<IRenderToken> getRenderTokens() {
        Set<RenderToken> renderTokens = this.original.getRenderTokens();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(renderTokens, 10));
        for (RenderToken renderToken : renderTokens) {
            renderToken.getClass();
            arrayList.add(IRenderTokenKt.wrap(renderToken));
        }
        return CollectionsKt___CollectionsKt.toSet(arrayList);
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IPublishedContextHint
    public PublishedContextHint unwrap() {
        return this.original;
    }
}
