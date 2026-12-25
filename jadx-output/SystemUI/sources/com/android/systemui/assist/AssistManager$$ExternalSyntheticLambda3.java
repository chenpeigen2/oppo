package com.android.systemui.assist;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import com.android.internal.app.IVoiceInteractionSessionShowCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AssistManager$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ AssistManager f$0;
    public /* synthetic */ Bundle f$1;
    public /* synthetic */ Context f$2;

    @Override // java.lang.Runnable
    public final void run() {
        AssistManager assistManager = this.f$0;
        assistManager.mAssistUtils.showSessionForActiveService(this.f$1, 4, this.f$2.getAttributionTag(), (IVoiceInteractionSessionShowCallback) null, (IBinder) null);
    }
}
