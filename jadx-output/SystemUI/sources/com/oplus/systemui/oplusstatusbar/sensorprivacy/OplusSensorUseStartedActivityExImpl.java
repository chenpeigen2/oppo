package com.oplus.systemui.oplusstatusbar.sensorprivacy;

import android.content.Context;
import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import com.android.systemui.sensorprivacy.OplusSensorUseStartedActivityEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSensorUseStartedActivityExImpl extends OplusSensorUseStartedActivityEx {
    public OplusSensorUseStartedActivityExImpl(Context context) {
    }

    @Override // com.android.systemui.sensorprivacy.OplusSensorUseStartedActivityEx
    public AlertDialog createOplusSensorUseDialog(Context context, int i, DialogInterface.OnClickListener onClickListener, DialogInterface.OnDismissListener onDismissListener) {
        return new OplusSensorUseDialog(context, i, onClickListener, onDismissListener).getDialog();
    }
}
