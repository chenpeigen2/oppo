package com.oplus.keyguard;

import android.os.Bundle;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IOplusStyleBase {
    View getView(int i);

    Bundle onCall(String str, Bundle bundle);

    void registerCallback(IOplusStyleBaseCallback iOplusStyleBaseCallback);

    void unregisterCallback(IOplusStyleBaseCallback iOplusStyleBaseCallback);
}
