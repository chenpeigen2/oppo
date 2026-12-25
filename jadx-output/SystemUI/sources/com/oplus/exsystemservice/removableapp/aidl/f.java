package com.oplus.exsystemservice.removableapp.aidl;

import android.content.Intent;
import android.os.IInterface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface f extends IInterface {
    void onRestoreFinished(int i, String str, Intent intent);
}
