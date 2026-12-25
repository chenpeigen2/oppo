package com.android.systemui.bouncer.ui.composable;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.view.Window;
import android.widget.TextView;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PinInputDisplayKt$$ExternalSyntheticLambda5 implements Function1 {
    public /* synthetic */ Context f$0;
    public /* synthetic */ State f$1;
    public /* synthetic */ MutableState f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Context context = this.f$0;
        State state = this.f$1;
        MutableState mutableState = this.f$2;
        if (((Boolean) state.getValue()).booleanValue()) {
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setMessage(context.getString(R.string.kg_sim_unlock_progress_dialog_message));
            builder.setCancelable(false);
            AlertDialog alertDialogCreate = builder.create();
            Window window = alertDialogCreate.getWindow();
            if (window != null) {
                window.setType(2009);
            }
            alertDialogCreate.show();
            TextView textView = (TextView) alertDialogCreate.findViewById(android.R.id.message);
            if (textView != null) {
                textView.setGravity(17);
            }
            mutableState.setValue(alertDialogCreate);
        } else {
            Dialog dialog = (Dialog) mutableState.getValue();
            if (dialog != null) {
                dialog.hide();
            }
            mutableState.setValue(null);
        }
        PinInputDisplayKt$SimArea$lambda$45$lambda$44$$inlined$onDispose$1 pinInputDisplayKt$SimArea$lambda$45$lambda$44$$inlined$onDispose$1 = new PinInputDisplayKt$SimArea$lambda$45$lambda$44$$inlined$onDispose$1(0);
        pinInputDisplayKt$SimArea$lambda$45$lambda$44$$inlined$onDispose$1.$unlockDialog$delegate$inlined = mutableState;
        VarHandle.storeStoreFence();
        return pinInputDisplayKt$SimArea$lambda$45$lambda$44$$inlined$onDispose$1;
    }
}
