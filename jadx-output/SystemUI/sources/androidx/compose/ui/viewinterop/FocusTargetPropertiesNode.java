package androidx.compose.ui.viewinterop;

import android.view.View;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusInteropUtils_androidKt;
import androidx.compose.ui.focus.FocusProperties;
import androidx.compose.ui.focus.FocusPropertiesModifierNode;
import androidx.compose.ui.geometry.Rect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class FocusTargetPropertiesNode extends Modifier.Node implements FocusPropertiesModifierNode {
    @Override // androidx.compose.ui.focus.FocusPropertiesModifierNode
    public void applyFocusProperties(FocusProperties focusProperties) {
        Rect rectCalculateFocusRectRelativeTo;
        View viewAccess$getEmbeddedView = FocusGroupNode_androidKt.access$getEmbeddedView(this);
        focusProperties.setCanFocus(getNode().isAttached && FocusGroupNode_androidKt.access$getEmbeddedView(this).hasFocusable());
        View viewFindFocus = viewAccess$getEmbeddedView.findFocus();
        if (viewFindFocus == null || (rectCalculateFocusRectRelativeTo = FocusInteropUtils_androidKt.calculateFocusRectRelativeTo(viewFindFocus, viewAccess$getEmbeddedView)) == null) {
            return;
        }
        focusProperties.setFocusRect(rectCalculateFocusRectRelativeTo);
    }
}
