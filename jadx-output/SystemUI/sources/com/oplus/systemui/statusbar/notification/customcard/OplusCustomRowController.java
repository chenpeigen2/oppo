package com.oplus.systemui.statusbar.notification.customcard;

import android.content.Context;
import android.view.View;
import com.android.systemui.plugins.custom.CustomRowEntry;
import com.android.systemui.statusbar.notification.collection.render.NodeController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusCustomRowController implements NodeController {
    private Context context;
    private CustomRowEntry entry;
    private final String nodeLabel = "OplusCustomRowController";
    private OplusCustomRow oplusCustomRow;

    public OplusCustomRowController(Context context) {
        this.context = context;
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

    public final CustomRowEntry getEntry() {
        return this.entry;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public String getNodeLabel() {
        return this.nodeLabel;
    }

    public final OplusCustomRow getOplusCustomRow() {
        return this.oplusCustomRow;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public OplusCustomRow getView() {
        OplusCustomRow oplusCustomRow = this.oplusCustomRow;
        oplusCustomRow.getClass();
        return oplusCustomRow;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public /* bridge */ /* synthetic */ void moveChildTo(NodeController nodeController, int i) {
        super.moveChildTo(nodeController, i);
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public final boolean offerToKeepInParentForAnimation() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void reinflateView(android.view.ViewGroup r6, com.android.systemui.plugins.custom.CustomRowEntry r7) {
        /*
            r5 = this;
            com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow r0 = r5.oplusCustomRow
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
            android.content.Context r0 = r5.context
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            r3 = 2131559211(0x7f0d032b, float:1.874376E38)
            r4 = 0
            android.view.View r0 = r0.inflate(r3, r6, r4)
            com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow r0 = (com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow) r0
            if (r2 == r1) goto L2c
            r6.addView(r0, r2)
        L2c:
            r5.oplusCustomRow = r0
            r0.setEntry(r7)
            r5.entry = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.customcard.OplusCustomRowController.reinflateView(android.view.ViewGroup, com.android.systemui.plugins.custom.CustomRowEntry):void");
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

    public final void setEntry(CustomRowEntry customRowEntry) {
        this.entry = customRowEntry;
    }

    public final void setOplusCustomRow(OplusCustomRow oplusCustomRow) {
        this.oplusCustomRow = oplusCustomRow;
    }
}
