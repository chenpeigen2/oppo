package com.android.systemui.controls.ui;

import android.R;
import android.app.AlertDialog;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.service.controls.Control;
import android.view.ViewGroup;
import android.view.Window;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class StatusBehavior implements Behavior {
    public ControlViewHolder cvh;

    public static final void access$showNotFoundDialog(StatusBehavior statusBehavior, ControlViewHolder controlViewHolder, ControlWithState controlWithState) {
        PackageManager packageManager = controlViewHolder.getContext().getPackageManager();
        CharSequence applicationLabel = packageManager.getApplicationLabel(packageManager.getApplicationInfo(controlWithState.getComponentName().getPackageName(), 128));
        AlertDialog.Builder builder = new AlertDialog.Builder(controlViewHolder.getContext(), R.style.Theme.DeviceDefault.Dialog.Alert);
        Resources resources = controlViewHolder.getContext().getResources();
        builder.setTitle(resources.getString(com.android.systemui.R.string.controls_error_removed_title));
        builder.setMessage(resources.getString(com.android.systemui.R.string.controls_error_removed_message, controlViewHolder.getTitle().getText(), applicationLabel));
        StatusBehavior$showNotFoundDialog$builder$1$1 statusBehavior$showNotFoundDialog$builder$1$1 = new StatusBehavior$showNotFoundDialog$builder$1$1();
        statusBehavior$showNotFoundDialog$builder$1$1.$cws = controlWithState;
        statusBehavior$showNotFoundDialog$builder$1$1.$this_apply = builder;
        statusBehavior$showNotFoundDialog$builder$1$1.$cvh = controlViewHolder;
        VarHandle.storeStoreFence();
        builder.setPositiveButton(com.android.systemui.R.string.controls_open_app, statusBehavior$showNotFoundDialog$builder$1$1);
        builder.setNegativeButton(R.string.cancel, StatusBehavior$showNotFoundDialog$builder$1$2.INSTANCE);
        AlertDialog alertDialogCreate = builder.create();
        Window window = alertDialogCreate.getWindow();
        if (window != null) {
            window.setType(2020);
        }
        alertDialogCreate.show();
        controlViewHolder.setVisibleDialog(alertDialogCreate);
    }

    @Override // com.android.systemui.controls.ui.Behavior
    public void bind(ControlWithState controlWithState, int i) throws Resources.NotFoundException {
        int i2;
        Control control = controlWithState.getControl();
        int status = control != null ? control.getStatus() : 0;
        if (status == 2) {
            ViewGroup layout = getCvh().getLayout();
            StatusBehavior$bind$msg$1 statusBehavior$bind$msg$1 = new StatusBehavior$bind$msg$1();
            statusBehavior$bind$msg$1.this$0 = this;
            statusBehavior$bind$msg$1.$cws = controlWithState;
            VarHandle.storeStoreFence();
            layout.setOnClickListener(statusBehavior$bind$msg$1);
            ViewGroup layout2 = getCvh().getLayout();
            StatusBehavior$bind$msg$2 statusBehavior$bind$msg$2 = new StatusBehavior$bind$msg$2();
            statusBehavior$bind$msg$2.this$0 = this;
            statusBehavior$bind$msg$2.$cws = controlWithState;
            VarHandle.storeStoreFence();
            layout2.setOnLongClickListener(statusBehavior$bind$msg$2);
            i2 = com.android.systemui.R.string.controls_error_removed;
        } else if (status == 3) {
            i2 = com.android.systemui.R.string.controls_error_generic;
        } else if (status != 4) {
            getCvh().setLoading(true);
            i2 = R.string.miniresolver_use_work_browser;
        } else {
            i2 = com.android.systemui.R.string.controls_error_timeout;
        }
        getCvh().setStatusText(getCvh().getContext().getString(i2), false);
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
