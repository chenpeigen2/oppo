package androidx.car.app.serialization;

import android.annotation.SuppressLint;
import androidx.car.app.OnDoneCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface ListDelegate {
    int getSize();

    @SuppressLint({"ExecutorRegistration"})
    void requestItemRange(int i, int i2, OnDoneCallback onDoneCallback);
}
