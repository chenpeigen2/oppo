package com.android.systemui.statusbar.notification.collection.render;

import android.view.LayoutInflater;
import android.view.View;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.notification.stack.SectionHeaderView;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SectionHeaderNodeControllerImpl implements NodeController, SectionHeaderController {
    private SectionHeaderView _view;
    private final ActivityStarter activityStarter;
    public boolean clearAllButtonEnabled;
    private View.OnClickListener clearAllClickListener;
    private final String clickIntentAction;
    public final int headerTextResId;
    private final LayoutInflater layoutInflater;
    private final String nodeLabel;
    private final View.OnClickListener onHeaderClickListener;

    public SectionHeaderNodeControllerImpl(String str, LayoutInflater layoutInflater, int i, ActivityStarter activityStarter, String str2) {
        this.nodeLabel = str;
        this.layoutInflater = layoutInflater;
        this.headerTextResId = i;
        this.activityStarter = activityStarter;
        this.clickIntentAction = str2;
        SectionHeaderNodeControllerImpl$onHeaderClickListener$1 sectionHeaderNodeControllerImpl$onHeaderClickListener$1 = new SectionHeaderNodeControllerImpl$onHeaderClickListener$1();
        sectionHeaderNodeControllerImpl$onHeaderClickListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.onHeaderClickListener = sectionHeaderNodeControllerImpl$onHeaderClickListener$1;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public /* bridge */ /* synthetic */ void addChildAt(NodeController nodeController, int i) {
        super.addChildAt(nodeController, i);
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public /* bridge */ /* synthetic */ View getChildAt(int i) {
        return super.getChildAt(i);
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public /* bridge */ /* synthetic */ int getChildCount() {
        return super.getChildCount();
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.SectionHeaderController
    public SectionHeaderView getHeaderView() {
        return this._view;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public String getNodeLabel() {
        return this.nodeLabel;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public View getView() {
        SectionHeaderView sectionHeaderView = this._view;
        sectionHeaderView.getClass();
        return sectionHeaderView;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public /* bridge */ /* synthetic */ void moveChildTo(NodeController nodeController, int i) {
        super.moveChildTo(nodeController, i);
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public final boolean offerToKeepInParentForAnimation() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public final void onViewAdded() {
        SectionHeaderView headerView = getHeaderView();
        if (headerView != null) {
            headerView.setContentVisibleAnimated(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    @Override // com.android.systemui.statusbar.notification.collection.render.SectionHeaderController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void reinflateView(android.view.ViewGroup r6) {
        /*
            r5 = this;
            com.android.systemui.statusbar.notification.stack.SectionHeaderView r0 = r5._view
            r1 = -1
            if (r0 == 0) goto L16
            r0.removeFromTransientContainer()
            android.view.ViewParent r2 = r0.getParent()
            if (r2 != r6) goto L16
            int r2 = r6.indexOfChild(r0)
            r6.removeView(r0)
            goto L17
        L16:
            r2 = r1
        L17:
            android.view.LayoutInflater r0 = r5.layoutInflater
            r3 = 2131559704(0x7f0d0518, float:1.874476E38)
            r4 = 0
            android.view.View r0 = r0.inflate(r3, r6, r4)
            com.android.systemui.statusbar.notification.stack.SectionHeaderView r0 = (com.android.systemui.statusbar.notification.stack.SectionHeaderView) r0
            int r3 = r5.headerTextResId
            r0.setHeaderText(r3)
            android.view.View$OnClickListener r3 = r5.onHeaderClickListener
            r0.setOnHeaderClickListener(r3)
            android.view.View$OnClickListener r3 = r5.clearAllClickListener
            if (r3 == 0) goto L34
            r0.setOnClearAllClickListener(r3)
        L34:
            if (r2 == r1) goto L39
            r6.addView(r0, r2)
        L39:
            r5._view = r0
            boolean r5 = r5.clearAllButtonEnabled
            r0.setClearSectionButtonEnabled(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.collection.render.SectionHeaderNodeControllerImpl.reinflateView(android.view.ViewGroup):void");
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public /* bridge */ /* synthetic */ void removeChild(NodeController nodeController, boolean z) {
        super.removeChild(nodeController, z);
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public final boolean removeFromParentIfKeptForAnimation() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public final void resetKeepInParentForAnimation() {
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.SectionHeaderController
    public void setClearSectionEnabled(boolean z) {
        this.clearAllButtonEnabled = z;
        SectionHeaderView sectionHeaderView = this._view;
        if (sectionHeaderView != null) {
            sectionHeaderView.setClearSectionButtonEnabled(z);
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.SectionHeaderController
    public void setOnClearSectionClickListener(View.OnClickListener onClickListener) {
        this.clearAllClickListener = onClickListener;
        SectionHeaderView sectionHeaderView = this._view;
        if (sectionHeaderView != null) {
            sectionHeaderView.setOnClearAllClickListener(onClickListener);
        }
    }
}
