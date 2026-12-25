package com.oplus.keyguard.security.view;

import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.android.systemui.R;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.keyguard.security.widget.EditInputWidget;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class OplusKeyguardSimInputView extends OplusKeyguardPinBaseInputView {
    public static final Companion Companion = new Companion();
    public boolean isProgressAnimPlaying;
    private AlertDialog mAlertDialog;
    private EditInputWidget mEditInputWidget;
    private AlertDialog mUnlockDialog;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.security.view.OplusKeyguardSimInputView$showAlertDialog$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            if (dialogInterface != null) {
                dialogInterface.dismiss();
            }
        }
    }

    public OplusKeyguardSimInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final void dismissUnlockDialog() {
        AlertDialog alertDialog = this.mUnlockDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.mUnlockDialog = null;
    }

    public final String getEntry() {
        CharSequence entry;
        String string;
        EditInputWidget editInputWidget = this.mEditInputWidget;
        return (editInputWidget == null || (entry = editInputWidget.getEntry()) == null || (string = entry.toString()) == null) ? "" : string;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardPinBaseInputView
    public int getKeyboardWidgetId() {
        return R.id.simKeyboard;
    }

    public final EditInputWidget getMEditInputWidget() {
        return this.mEditInputWidget;
    }

    public final void hideUnlockDialog() {
        AlertDialog alertDialog = this.mUnlockDialog;
        if (alertDialog != null) {
            alertDialog.hide();
        }
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardPinBaseInputView, com.oplus.keyguard.security.view.OplusKeyguardInputView, com.android.keyguard.KeyguardInputView, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        EditInputWidget editInputWidget = (EditInputWidget) findViewById(R.id.securityEditInputWidget);
        this.mEditInputWidget = editInputWidget;
        if (editInputWidget != null) {
            editInputWidget.setInputFilterLength$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic(8);
        }
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardPinBaseInputView, com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputView
    public void resetPasswordText(boolean z, boolean z2, WrongAnimationType wrongAnimationType) {
        super.resetPasswordText(z, z2, wrongAnimationType);
        EditInputWidget editInputWidget = this.mEditInputWidget;
        if (editInputWidget != null) {
            editInputWidget.resetPasswordText(z);
        }
    }

    public final void setMEditInputWidget(EditInputWidget editInputWidget) {
        this.mEditInputWidget = editInputWidget;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardPinBaseInputView, com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputView
    public final void setPasswordEntryEnabled(boolean z, boolean z2) {
        EditInputWidget editInputWidget = this.mEditInputWidget;
        if (editInputWidget != null) {
            editInputWidget.setPasswordEntryEnabled(z, z2);
        }
    }

    public final void showAlertDialog() {
        Window window;
        AlertDialog alertDialog = this.mAlertDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext(), android.R.style.Theme.DeviceDefault.Dialog.Alert);
        builder.setMessage(R.string.error_disable_esim_msg);
        builder.setTitle(R.string.error_disable_esim_title);
        builder.setCancelable(false);
        builder.setPositiveButton(R.string.ok, new AnonymousClass1());
        AlertDialog alertDialogCreate = builder.create();
        this.mAlertDialog = alertDialogCreate;
        if (alertDialogCreate != null && (window = alertDialogCreate.getWindow()) != null) {
            window.setType(2009);
        }
        AlertDialog alertDialog2 = this.mAlertDialog;
        if (alertDialog2 != null) {
            alertDialog2.show();
        }
    }

    public final void showUnlockDialog() {
        Window window;
        AlertDialog alertDialog = this.mUnlockDialog;
        if (alertDialog != null) {
            alertDialog.show();
            updateMessageAndProgressAnimState(this.mUnlockDialog);
            return;
        }
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(getContext(), R.style.COUIAlertDialog_Rotating);
        AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.create();
        this.mUnlockDialog = alertDialogCreate;
        if (alertDialogCreate != null && (window = alertDialogCreate.getWindow()) != null) {
            window.setType(2009);
        }
        AlertDialog alertDialog2 = this.mUnlockDialog;
        if (alertDialog2 != null) {
            alertDialog2.show();
        }
        cOUIAlertDialogBuilder.updateViewAfterShown();
        updateMessageAndProgressAnimState(this.mUnlockDialog);
    }

    public final void updateMessageAndProgressAnimState(AlertDialog alertDialog) {
        Window window;
        View decorView;
        if (alertDialog == null || (window = alertDialog.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        View viewFindViewById = decorView.findViewById(R.id.progress);
        EffectiveAnimationView effectiveAnimationView = viewFindViewById instanceof EffectiveAnimationView ? (EffectiveAnimationView) viewFindViewById : null;
        View viewFindViewById2 = decorView.findViewById(R.id.progress_tips);
        TextView textView = viewFindViewById2 instanceof TextView ? (TextView) viewFindViewById2 : null;
        if (textView != null) {
            COUIChangeTextUtil.adaptFontSize(textView, 4);
            textView.setText(decorView.getContext().getString(R.string.kg_sim_unlock_progress_dialog_message));
        }
        ViewTreeObserver viewTreeObserver = decorView.getViewTreeObserver();
        if (viewTreeObserver != null) {
            OplusKeyguardSimInputView$updateMessageAndProgressAnimState$1$2 oplusKeyguardSimInputView$updateMessageAndProgressAnimState$1$2 = new OplusKeyguardSimInputView$updateMessageAndProgressAnimState$1$2();
            oplusKeyguardSimInputView$updateMessageAndProgressAnimState$1$2.this$0 = this;
            oplusKeyguardSimInputView$updateMessageAndProgressAnimState$1$2.$rotatingView = effectiveAnimationView;
            oplusKeyguardSimInputView$updateMessageAndProgressAnimState$1$2.$this_apply = decorView;
            VarHandle.storeStoreFence();
            viewTreeObserver.addOnWindowAttachListener(oplusKeyguardSimInputView$updateMessageAndProgressAnimState$1$2);
        }
    }
}
