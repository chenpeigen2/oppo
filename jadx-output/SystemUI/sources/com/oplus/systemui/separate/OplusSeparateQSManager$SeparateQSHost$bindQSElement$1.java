package com.oplus.systemui.separate;

import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.plugins.qs.QSElement;
import com.android.systemui.plugins.qs.QSSpecialModeUpdateMonitor;
import com.android.systemui.plugins.qs.SpanSizeInPlugin;
import com.oplus.systemui.qs.OplusQuickStatusBarHeaderController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusSeparateQSManager$SeparateQSHost$bindQSElement$1 implements QSElement {
    public /* synthetic */ OplusQuickStatusBarHeaderController $headerController;

    @Override // com.android.systemui.plugins.qs.QSElement
    public final void addIgnoredSlot(String str) {
        this.$headerController.addIgnoredSlot(str);
    }

    @Override // com.android.systemui.plugins.qs.QSElement
    public final View createView(SpanSizeInPlugin spanSizeInPlugin, boolean z, boolean z2) {
        return this.$headerController.getView();
    }

    @Override // com.android.systemui.plugins.qs.QSElement
    public ViewGroup getClockContainer() {
        return this.$headerController.getMClockContainer();
    }

    @Override // com.android.systemui.plugins.qs.QSElement
    public ViewGroup getQsStatusIconsView() {
        return this.$headerController.getMStatusIconsView();
    }

    @Override // com.android.systemui.plugins.qs.QSElement
    public void setListening(boolean z) {
        this.$headerController.setListening(z);
    }

    @Override // com.android.systemui.plugins.qs.QSElement
    public final void updateColor(QSSpecialModeUpdateMonitor.ColorType colorType) {
        this.$headerController.updateColor();
    }
}
