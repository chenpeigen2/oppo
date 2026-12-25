package com.android.systemui.screenshot;

import android.app.assist.AssistContent;
import com.android.systemui.screenshot.AssistContentRequester;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AssistContentRequester$AssistDataReceiver$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ AssistContentRequester.Callback f$0;
    public /* synthetic */ AssistContent f$1;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.onAssistContentAvailable(this.f$1);
    }
}
