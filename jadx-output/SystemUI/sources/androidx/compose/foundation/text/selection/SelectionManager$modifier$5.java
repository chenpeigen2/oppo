package androidx.compose.foundation.text.selection;

import android.view.KeyEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SelectionManager$modifier$5 implements Function1 {
    public /* synthetic */ SelectionManager this$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z;
        KeyEvent keyEventM3704unboximpl = ((androidx.compose.ui.input.key.KeyEvent) obj).m3704unboximpl();
        SelectionManager selectionManager = this.this$0;
        if (selectionManager.getShouldIgnoreCopyKeyEvent$foundation() || !SelectionManager_androidKt.m1002isCopyKeyEventZmokQxo(keyEventM3704unboximpl)) {
            z = false;
        } else {
            selectionManager.copy$foundation();
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
