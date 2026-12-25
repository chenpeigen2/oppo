package androidx.remotecallback;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class RemoteCallback {
    public Bundle mArguments;
    public Context mContext;
    public Intent mIntent;
    public String mReceiverClass;

    public Bundle getArgumentBundle() {
        return this.mArguments;
    }

    public String getMethodName() {
        return this.mArguments.getString("remotecallback.method");
    }

    public String getReceiverClass() {
        return this.mReceiverClass;
    }

    public int getType() {
        return 1;
    }
}
