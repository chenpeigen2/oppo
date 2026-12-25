package com.oplus.systemui.media.seedling.livealert;

import android.content.Context;
import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MediaLiveAlertController$createLiveAlertMediaData$2 implements Callable {
    public /* synthetic */ List $dataList;
    public /* synthetic */ Context $userContext;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return "debug: createLiveAlertMediaData, userid:" + this.$userContext.getUserId() + ", playArray=" + this.$dataList;
    }
}
