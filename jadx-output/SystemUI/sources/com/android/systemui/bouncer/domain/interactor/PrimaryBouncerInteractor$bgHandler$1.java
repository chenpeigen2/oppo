package com.android.systemui.bouncer.domain.interactor;

import android.os.Message;
import com.oplus.dispatch.OCDHandler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PrimaryBouncerInteractor$bgHandler$1 extends OCDHandler {
    public final void handleMessage(Message message) {
        if (message.what == 1) {
            System.gc();
            System.runFinalization();
            System.gc();
        }
    }
}
