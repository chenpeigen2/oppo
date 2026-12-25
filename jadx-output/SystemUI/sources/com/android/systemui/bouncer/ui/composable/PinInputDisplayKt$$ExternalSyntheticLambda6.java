package com.android.systemui.bouncer.ui.composable;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.Window;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.android.systemui.R;
import com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PinInputDisplayKt$$ExternalSyntheticLambda6 implements Function1 {
    public /* synthetic */ Context f$0;
    public /* synthetic */ State f$1;
    public /* synthetic */ PinBouncerViewModel f$2;
    public /* synthetic */ MutableState f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Context context = this.f$0;
        State state = this.f$1;
        PinBouncerViewModel pinBouncerViewModel = this.f$2;
        MutableState mutableState = this.f$3;
        if (((String) state.getValue()) != null) {
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setMessage((String) state.getValue());
            builder.setCancelable(false);
            builder.setNeutralButton(R.string.ok, (DialogInterface.OnClickListener) null);
            AlertDialog alertDialogCreate = builder.create();
            Window window = alertDialogCreate.getWindow();
            if (window != null) {
                window.setType(2009);
            }
            PinInputDisplayKt$SimArea$2$1$1$1 pinInputDisplayKt$SimArea$2$1$1$1 = new PinInputDisplayKt$SimArea$2$1$1$1();
            pinInputDisplayKt$SimArea$2$1$1$1.$viewModel = pinBouncerViewModel;
            VarHandle.storeStoreFence();
            alertDialogCreate.setOnDismissListener(pinInputDisplayKt$SimArea$2$1$1$1);
            alertDialogCreate.show();
            mutableState.setValue(alertDialogCreate);
        } else {
            Dialog dialog = (Dialog) mutableState.getValue();
            if (dialog != null) {
                dialog.hide();
            }
            mutableState.setValue(null);
        }
        PinInputDisplayKt$SimArea$lambda$45$lambda$44$$inlined$onDispose$1 pinInputDisplayKt$SimArea$lambda$45$lambda$44$$inlined$onDispose$1 = new PinInputDisplayKt$SimArea$lambda$45$lambda$44$$inlined$onDispose$1(1);
        pinInputDisplayKt$SimArea$lambda$45$lambda$44$$inlined$onDispose$1.$unlockDialog$delegate$inlined = mutableState;
        VarHandle.storeStoreFence();
        return pinInputDisplayKt$SimArea$lambda$45$lambda$44$$inlined$onDispose$1;
    }
}
