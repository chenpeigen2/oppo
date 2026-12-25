package androidx.core.view;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ViewKt$postDelayed$runnable$1 implements Runnable {
    public /* synthetic */ Function0 $action;

    @Override // java.lang.Runnable
    public final void run() {
        this.$action.invoke();
    }
}
