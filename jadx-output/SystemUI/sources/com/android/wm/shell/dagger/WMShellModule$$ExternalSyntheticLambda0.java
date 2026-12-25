package com.android.wm.shell.dagger;

import com.android.wm.shell.unfold.animation.SplitTaskUnfoldAnimator;
import java.util.List;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class WMShellModule$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ List f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$0.add((SplitTaskUnfoldAnimator) obj);
    }
}
