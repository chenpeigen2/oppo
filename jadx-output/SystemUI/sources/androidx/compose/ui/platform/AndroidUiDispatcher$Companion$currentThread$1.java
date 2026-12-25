package androidx.compose.ui.platform;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AndroidUiDispatcher$Companion$currentThread$1 extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        Choreographer choreographer = Choreographer.getInstance();
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null) {
            AndroidUiDispatcher androidUiDispatcher = new AndroidUiDispatcher(Handler.createAsync(looperMyLooper), choreographer);
            return androidUiDispatcher.plus(androidUiDispatcher.getFrameClock());
        }
        Path$$ExternalSyntheticBUOutline0.m$1("no Looper on this thread");
        return null;
    }
}
