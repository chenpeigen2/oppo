package com.android.personalcontext.ace.common.wrappers;

import android.service.personalcontext.insight.ContextInsight;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PublishedContextInsightForTesting implements IPublishedContextInsight {
    private final ContextInsight insight;

    public PublishedContextInsightForTesting(ContextInsight contextInsight) {
        this.insight = contextInsight;
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IPublishedContextInsight
    public ContextInsight getInsight() {
        return this.insight;
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IPublishedContextInsight
    public Void unwrap() {
        return null;
    }
}
