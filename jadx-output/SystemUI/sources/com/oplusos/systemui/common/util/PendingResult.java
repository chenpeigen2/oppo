package com.oplusos.systemui.common.util;

import java.util.concurrent.CountDownLatch;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PendingResult {
    public volatile Object mResult = null;
    public final CountDownLatch mLatch = new CountDownLatch(1);

    public Object getResult() {
        return this.mResult;
    }

    public void setResult(Object obj) {
        this.mResult = obj;
        this.mLatch.countDown();
    }
}
