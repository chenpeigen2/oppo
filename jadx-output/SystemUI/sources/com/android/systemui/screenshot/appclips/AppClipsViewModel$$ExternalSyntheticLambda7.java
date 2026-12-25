package com.android.systemui.screenshot.appclips;

import android.util.Log;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Collections;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AppClipsViewModel$$ExternalSyntheticLambda7 implements Runnable {
    public /* synthetic */ AppClipsViewModel f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ SettableFuture f$2;

    @Override // java.lang.Runnable
    public final void run() {
        AppClipsViewModel appClipsViewModel = this.f$0;
        int i = this.f$1;
        SettableFuture settableFuture = this.f$2;
        appClipsViewModel.getClass();
        try {
            settableFuture.set(appClipsViewModel.mAtmService.getTasks(Integer.MAX_VALUE, false, false, i).stream().map(new AppClipsViewModel$$ExternalSyntheticLambda11()).toList());
        } catch (Exception e) {
            Log.e("AppClipsViewModel", String.format("Error getting all tasks on displayId %d", Integer.valueOf(i)), e);
            settableFuture.set(Collections.EMPTY_LIST);
        }
    }
}
