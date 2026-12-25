package com.android.wm.shell.pip.phone;

import com.android.wm.shell.pip.phone.PhonePipMenuController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PhonePipMenuController$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ int f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Runnable f$2;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((PhonePipMenuController.Listener) obj).onPipMenuStateChangeStart(this.f$0, this.f$1, this.f$2);
    }
}
