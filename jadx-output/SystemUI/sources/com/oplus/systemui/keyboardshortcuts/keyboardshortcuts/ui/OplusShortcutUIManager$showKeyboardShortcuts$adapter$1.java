package com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.ui;

import android.widget.ImageView;
import com.oplus.systemui.keyboardshortcuts.OplusTabletShortcutAdapter;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusShortcutUIManager$showKeyboardShortcuts$adapter$1 implements OplusTabletShortcutAdapter.PackageIconListener {
    @Override // com.oplus.systemui.keyboardshortcuts.OplusTabletShortcutAdapter.PackageIconListener
    public final void setPackageIcon(ImageView imageView, String str) {
        BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new OplusShortcutUIManager$showKeyboardShortcuts$adapter$1$setPackageIcon$1(str, imageView, null), 2);
    }
}
