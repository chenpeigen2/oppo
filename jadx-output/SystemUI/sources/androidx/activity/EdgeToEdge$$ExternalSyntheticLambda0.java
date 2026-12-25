package androidx.activity;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class EdgeToEdge$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ EdgeToEdgeImpl f$0;
    public /* synthetic */ SystemBarStyle f$1;
    public /* synthetic */ SystemBarStyle f$2;
    public /* synthetic */ ComponentActivity f$3;
    public /* synthetic */ View f$4;

    @Override // java.lang.Runnable
    public final void run() {
        EdgeToEdgeImpl edgeToEdgeImpl = this.f$0;
        SystemBarStyle systemBarStyle = this.f$1;
        SystemBarStyle systemBarStyle2 = this.f$2;
        ComponentActivity componentActivity = this.f$3;
        View view = this.f$4;
        ((EdgeToEdgeApi35) edgeToEdgeImpl).setUp(systemBarStyle, systemBarStyle2, componentActivity.getWindow(), view, ((Boolean) systemBarStyle.getDetectDarkMode$activity().invoke(view.getResources())).booleanValue(), ((Boolean) systemBarStyle2.getDetectDarkMode$activity().invoke(view.getResources())).booleanValue());
    }
}
