package com.android.personalcontext.ace.visualizer.templates.utils.trafficshaperqueue;

import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TrafficShaperQueueFactory {
    /* renamed from: createTrafficShaperQueue-HG0u8IE, reason: not valid java name */
    public final TrafficShaperQueue m5340createTrafficShaperQueueHG0u8IE(CoroutineScope coroutineScope, long j) {
        return new TrafficShaperQueueImpl(coroutineScope, j);
    }
}
