package com.android.systemui.controls.ui;

import android.app.Dialog;
import android.content.DialogInterface;
import android.service.controls.actions.ControlAction;
import android.widget.EditText;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ChallengeDialogs$createPinDialog$2$1 implements DialogInterface.OnClickListener {
    public /* synthetic */ ControlViewHolder $cvh;
    public /* synthetic */ ControlAction $lastAction;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ChallengeDialogs$createPinDialog$2$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$r8$classId) {
            case 0:
                if (dialogInterface instanceof Dialog) {
                    Dialog dialog = (Dialog) dialogInterface;
                    dialog.requireViewById(R.id.controls_pin_input);
                    this.$cvh.action(ChallengeDialogs.access$addChallengeValue(ChallengeDialogs.INSTANCE, this.$lastAction, ((EditText) dialog.requireViewById(R.id.controls_pin_input)).getText().toString()));
                    dialog.dismiss();
                    break;
                }
                break;
            default:
                this.$cvh.action(ChallengeDialogs.access$addChallengeValue(ChallengeDialogs.INSTANCE, this.$lastAction, "true"));
                dialogInterface.dismiss();
                break;
        }
    }
}
