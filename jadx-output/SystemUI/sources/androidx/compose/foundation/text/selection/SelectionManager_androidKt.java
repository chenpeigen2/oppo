package androidx.compose.foundation.text.selection;

import android.view.KeyEvent;
import androidx.compose.foundation.Magnifier_androidKt;
import androidx.compose.foundation.text.KeyCommand;
import androidx.compose.foundation.text.KeyMapping_androidKt;
import androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuModifier_androidKt;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SelectionManager_androidKt {
    public static final Modifier addSelectionContainerTextContextMenuComponents(Modifier modifier, SelectionManager selectionManager) {
        SelectionManager_androidKt$$ExternalSyntheticLambda0 selectionManager_androidKt$$ExternalSyntheticLambda0 = new SelectionManager_androidKt$$ExternalSyntheticLambda0();
        selectionManager_androidKt$$ExternalSyntheticLambda0.f$0 = selectionManager;
        VarHandle.storeStoreFence();
        return TextContextMenuModifier_androidKt.addTextContextMenuComponentsWithContext(modifier, selectionManager_androidKt$$ExternalSyntheticLambda0);
    }

    /* renamed from: isCopyKeyEvent-ZmokQxo, reason: not valid java name */
    public static final boolean m1002isCopyKeyEventZmokQxo(KeyEvent keyEvent) {
        return KeyMapping_androidKt.getPlatformDefaultKeyMapping().mo697mapZmokQxo(keyEvent) == KeyCommand.COPY;
    }

    public static final Modifier selectionMagnifier(Modifier modifier, SelectionManager selectionManager) {
        int i = Magnifier_androidKt.$r8$clinit;
        SelectionManager_androidKt$$ExternalSyntheticLambda1 selectionManager_androidKt$$ExternalSyntheticLambda1 = new SelectionManager_androidKt$$ExternalSyntheticLambda1();
        selectionManager_androidKt$$ExternalSyntheticLambda1.f$0 = selectionManager;
        VarHandle.storeStoreFence();
        return ComposedModifierKt.composed(modifier, InspectableValueKt.getNoInspectorInfo(), selectionManager_androidKt$$ExternalSyntheticLambda1);
    }
}
