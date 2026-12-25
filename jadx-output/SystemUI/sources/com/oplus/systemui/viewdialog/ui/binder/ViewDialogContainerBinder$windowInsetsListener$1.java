package com.oplus.systemui.viewdialog.ui.binder;

import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsets;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ViewDialogContainerBinder$windowInsetsListener$1 implements View.OnApplyWindowInsetsListener {
    public static final ViewDialogContainerBinder$windowInsetsListener$1 INSTANCE = new ViewDialogContainerBinder$windowInsetsListener$1();

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Insets insets = windowInsets.getInsets(WindowInsets.Type.navigationBars());
        int paddingLeft = view.getPaddingLeft();
        int paddingTop = view.getPaddingTop();
        int paddingRight = view.getPaddingRight();
        int paddingBottom = view.getPaddingBottom();
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("windowInsetsListener: left=", paddingLeft, paddingTop, " top=", " right=");
        RectList$$ExternalSyntheticOutline0.m(paddingRight, paddingBottom, " bottom=", " insets=", sbM);
        sbM.append(insets);
        LogUtil.i$default(LogUtil.TAG_QS, "ViewDialogContainerBinder", sbM.toString(), null, 8);
        view.setPadding(insets.left, insets.top, insets.right, insets.bottom);
        return WindowInsets.CONSUMED;
    }
}
