package com.heytap.mcs.extend.hangviews.util;

import com.heytap.mcs.extend.hangviews.HangViewsConstants;
import java.util.concurrent.ThreadFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class HangViewsWorker$$ExternalSyntheticLambda0 implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new Thread(runnable, HangViewsConstants.LOG_TAG);
    }
}
