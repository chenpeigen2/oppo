package com.android.personalcontext.ace.common.wrappers;

import android.service.personalcontext.insight.PublishedContextInsight;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class IPublishedContextInsightKt {
    public static final IPublishedContextInsight wrap(PublishedContextInsight publishedContextInsight) {
        return new PublishedContextInsightWrapper(publishedContextInsight);
    }
}
