package androidx.core.view.insets;

import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.insets.SystemBarStateMonitor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SystemBarStateMonitor$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ SystemBarStateMonitor f$0;

    @Override // java.lang.Runnable
    public final void run() {
        SystemBarStateMonitor.AnonymousClass1 anonymousClass1 = this.f$0.mDetector;
        ViewParent parent = anonymousClass1.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(anonymousClass1);
        }
    }
}
