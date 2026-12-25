package androidx.fragment.app.strictmode;

import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class FragmentStrictMode$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ String f$0;
    public /* synthetic */ Violation f$1;

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f$0;
        Violation violation = this.f$1;
        Log.e("FragmentStrictMode", "Policy violation with PENALTY_DEATH in ".concat(str), violation);
        throw violation;
    }
}
