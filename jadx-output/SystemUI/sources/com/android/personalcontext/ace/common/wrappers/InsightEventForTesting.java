package com.android.personalcontext.ace.common.wrappers;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class InsightEventForTesting implements IInsightEvent {
    public final int eventType;
    private final IPublishedContextInsight insight;
    private final IRenderToken renderToken;
    public final long timestamp;

    public InsightEventForTesting(int i, IPublishedContextInsight iPublishedContextInsight, long j, IRenderToken iRenderToken) {
        this.eventType = i;
        this.insight = iPublishedContextInsight;
        this.timestamp = j;
        this.renderToken = iRenderToken;
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IInsightEvent
    public int getEventType() {
        return this.eventType;
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IInsightEvent
    public IPublishedContextInsight getInsight() {
        return this.insight;
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IInsightEvent
    public IRenderToken getRenderToken() {
        return this.renderToken;
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IInsightEvent
    public long getTimestamp() {
        return this.timestamp;
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IInsightEvent
    public Void unwrap() {
        return null;
    }
}
