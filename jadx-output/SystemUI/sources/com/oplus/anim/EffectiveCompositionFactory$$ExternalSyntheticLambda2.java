package com.oplus.anim;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class EffectiveCompositionFactory$$ExternalSyntheticLambda2 implements Callable {
    public /* synthetic */ WeakReference f$0;
    public /* synthetic */ Context f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ String f$3;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        WeakReference weakReference = this.f$0;
        Context context = this.f$1;
        int i = this.f$2;
        String str = this.f$3;
        Context context2 = (Context) weakReference.get();
        if (context2 != null) {
            context = context2;
        }
        return EffectiveCompositionFactory.fromRawResSync(context, i, str);
    }
}
