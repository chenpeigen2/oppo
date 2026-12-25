package com.android.personalcontext.ace.common.wrappers;

import android.service.personalcontext.insight.ContextInsight;
import android.service.personalcontext.insight.PublishedContextInsight;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PublishedContextInsightWrapper implements IPublishedContextInsight {
    private final PublishedContextInsight original;

    public PublishedContextInsightWrapper(PublishedContextInsight publishedContextInsight) {
        this.original = publishedContextInsight;
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IPublishedContextInsight
    public ContextInsight getInsight() {
        return this.original.getInsight();
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IPublishedContextInsight
    public PublishedContextInsight unwrap() {
        return this.original;
    }
}
