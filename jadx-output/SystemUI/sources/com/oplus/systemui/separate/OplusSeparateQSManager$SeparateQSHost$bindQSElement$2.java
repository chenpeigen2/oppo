package com.oplus.systemui.separate;

import android.content.Context;
import android.view.View;
import com.android.systemui.plugins.qs.QSElement;
import com.android.systemui.plugins.qs.QSSpecialModeUpdateMonitor;
import com.android.systemui.plugins.qs.SpanSizeInPlugin;
import com.oplus.systemui.qs.media.OplusQsBaseMediaPanelView;
import com.oplus.systemui.qs.media.OplusQsMediaPanelViewController;
import com.oplus.systemui.separate.OplusSeparateQSManager;
import java.util.Map;
import kotlin.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusSeparateQSManager$SeparateQSHost$bindQSElement$2 implements QSElement {
    public /* synthetic */ Context $context;
    public OplusQsMediaPanelViewController curOplusQsMediaPanelViewController;
    public Lazy qsMediaPanelViewControllerCache$delegate;
    public /* synthetic */ OplusSeparateQSManager this$0;

    private final Map<SpanSizeInPlugin, OplusQsMediaPanelViewController> getQsMediaPanelViewControllerCache() {
        return (Map) this.qsMediaPanelViewControllerCache$delegate.getValue();
    }

    @Override // com.android.systemui.plugins.qs.QSElement
    public final View createView(SpanSizeInPlugin spanSizeInPlugin, boolean z, boolean z2) {
        OplusQsMediaPanelViewController oplusQsMediaPanelViewControllerCreateQSMediaPanelView = getQsMediaPanelViewControllerCache().get(spanSizeInPlugin);
        if (oplusQsMediaPanelViewControllerCreateQSMediaPanelView == null) {
            oplusQsMediaPanelViewControllerCreateQSMediaPanelView = ((OplusSeparateQSManager.QSMediaFactory) this.this$0.qsMediaFactory.get()).createQSMediaPanelView(this.$context, spanSizeInPlugin);
            oplusQsMediaPanelViewControllerCreateQSMediaPanelView.init();
            getQsMediaPanelViewControllerCache().put(spanSizeInPlugin, oplusQsMediaPanelViewControllerCreateQSMediaPanelView);
        }
        if (z2) {
            this.curOplusQsMediaPanelViewController = oplusQsMediaPanelViewControllerCreateQSMediaPanelView;
            ((OplusQsBaseMediaPanelView) oplusQsMediaPanelViewControllerCreateQSMediaPanelView.mView).updateColor();
        }
        if (z) {
            OplusQsMediaPanelViewController oplusQsMediaPanelViewController = this.curOplusQsMediaPanelViewController;
            oplusQsMediaPanelViewControllerCreateQSMediaPanelView.setMediaPanelData(oplusQsMediaPanelViewController != null ? oplusQsMediaPanelViewController.getMediaData() : null);
            ((OplusQsBaseMediaPanelView) oplusQsMediaPanelViewControllerCreateQSMediaPanelView.mView).updateColor();
        }
        return oplusQsMediaPanelViewControllerCreateQSMediaPanelView.getView();
    }

    @Override // com.android.systemui.plugins.qs.QSElement
    public final void onThemeApplied(boolean z, SpanSizeInPlugin spanSizeInPlugin) {
        OplusQsMediaPanelViewController oplusQsMediaPanelViewController = getQsMediaPanelViewControllerCache().get(spanSizeInPlugin);
        if (oplusQsMediaPanelViewController != null) {
            ((OplusQsBaseMediaPanelView) oplusQsMediaPanelViewController.mView).onThemeApplied(z);
        }
    }

    @Override // com.android.systemui.plugins.qs.QSElement
    public final void recycle(SpanSizeInPlugin spanSizeInPlugin, View view) {
        getQsMediaPanelViewControllerCache().remove(spanSizeInPlugin);
    }

    @Override // com.android.systemui.plugins.qs.QSElement
    public void setIsBeingDragged(boolean z) {
        OplusQsMediaPanelViewController oplusQsMediaPanelViewController = this.curOplusQsMediaPanelViewController;
        if (oplusQsMediaPanelViewController != null) {
            oplusQsMediaPanelViewController.setBeingDragged(z);
        }
    }

    @Override // com.android.systemui.plugins.qs.QSElement
    public final void updateColor(QSSpecialModeUpdateMonitor.ColorType colorType, SpanSizeInPlugin spanSizeInPlugin) {
        OplusQsMediaPanelViewController oplusQsMediaPanelViewController;
        if (colorType != QSSpecialModeUpdateMonitor.ColorType.UI_MODE || (oplusQsMediaPanelViewController = getQsMediaPanelViewControllerCache().get(spanSizeInPlugin)) == null) {
            return;
        }
        ((OplusQsBaseMediaPanelView) oplusQsMediaPanelViewController.mView).updateColor();
    }

    @Override // com.android.systemui.plugins.qs.QSElement
    public final void updateDrawable(boolean z, SpanSizeInPlugin spanSizeInPlugin) {
        OplusQsMediaPanelViewController oplusQsMediaPanelViewController = getQsMediaPanelViewControllerCache().get(spanSizeInPlugin);
        if (oplusQsMediaPanelViewController != null) {
            ((OplusQsBaseMediaPanelView) oplusQsMediaPanelViewController.mView).onDrawableUpdate(z);
        }
    }

    @Override // com.android.systemui.plugins.qs.QSElement
    public final void updateOutline(SpanSizeInPlugin spanSizeInPlugin) {
        OplusQsMediaPanelViewController oplusQsMediaPanelViewController = getQsMediaPanelViewControllerCache().get(spanSizeInPlugin);
        if (oplusQsMediaPanelViewController != null) {
            ((OplusQsBaseMediaPanelView) oplusQsMediaPanelViewController.mView).onOutlineUpdate();
        }
    }
}
