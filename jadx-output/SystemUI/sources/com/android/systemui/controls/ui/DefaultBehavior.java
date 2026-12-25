package com.android.systemui.controls.ui;

import android.content.res.Resources;
import android.service.controls.Control;
import com.android.systemui.controls.ui.ControlViewHolder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DefaultBehavior implements Behavior {
    public ControlViewHolder cvh;

    @Override // com.android.systemui.controls.ui.Behavior
    public void bind(ControlWithState controlWithState, int i) throws Resources.NotFoundException {
        CharSequence statusText;
        ControlViewHolder cvh = getCvh();
        Control control = controlWithState.getControl();
        if (control == null || (statusText = control.getStatusText()) == null) {
            statusText = "";
        }
        ControlViewHolder.Companion companion = ControlViewHolder.Companion;
        cvh.setStatusText(statusText, false);
        getCvh().applyRenderInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(i, false, true);
    }

    public final ControlViewHolder getCvh() {
        ControlViewHolder controlViewHolder = this.cvh;
        if (controlViewHolder != null) {
            return controlViewHolder;
        }
        return null;
    }

    @Override // com.android.systemui.controls.ui.Behavior
    public void initialize(ControlViewHolder controlViewHolder) {
        setCvh(controlViewHolder);
    }

    public final void setCvh(ControlViewHolder controlViewHolder) {
        this.cvh = controlViewHolder;
    }
}
