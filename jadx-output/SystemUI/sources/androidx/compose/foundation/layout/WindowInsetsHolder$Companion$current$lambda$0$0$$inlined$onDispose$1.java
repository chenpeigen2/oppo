package androidx.compose.foundation.layout;

import android.view.View;
import androidx.compose.runtime.DisposableEffectResult;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class WindowInsetsHolder$Companion$current$lambda$0$0$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ WindowInsetsHolder $insets$inlined;
    public /* synthetic */ View $view$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        this.$insets$inlined.decrementAccessors(this.$view$inlined);
    }
}
