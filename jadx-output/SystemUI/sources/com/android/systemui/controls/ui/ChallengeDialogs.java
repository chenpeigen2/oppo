package com.android.systemui.controls.ui;

import android.R;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.res.Resources;
import android.service.controls.actions.BooleanAction;
import android.service.controls.actions.CommandAction;
import android.service.controls.actions.ControlAction;
import android.service.controls.actions.FloatAction;
import android.service.controls.actions.ModeAction;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import com.google.gson.Gson$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ChallengeDialogs {
    public static final ChallengeDialogs INSTANCE = new ChallengeDialogs();

    public static final ControlAction access$addChallengeValue(ChallengeDialogs challengeDialogs, ControlAction controlAction, String str) {
        challengeDialogs.getClass();
        String templateId = controlAction.getTemplateId();
        if (controlAction instanceof BooleanAction) {
            return new BooleanAction(templateId, ((BooleanAction) controlAction).getNewState(), str);
        }
        if (controlAction instanceof FloatAction) {
            return new FloatAction(templateId, ((FloatAction) controlAction).getNewValue(), str);
        }
        if (controlAction instanceof CommandAction) {
            return new CommandAction(templateId, str);
        }
        if (controlAction instanceof ModeAction) {
            return new ModeAction(templateId, ((ModeAction) controlAction).getNewMode(), str);
        }
        Gson$$ExternalSyntheticBUOutline0.m$1(controlAction, "'action' is not a known type: ");
        return null;
    }

    public final Dialog createConfirmationDialog(ControlViewHolder controlViewHolder, Function0 function0) {
        ControlAction lastAction = controlViewHolder.getLastAction();
        if (lastAction == null) {
            Log.e("ControlsUiController", "Confirmation Dialog attempted but no last action is set. Will not show");
            return null;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(controlViewHolder.getContext(), R.style.Theme.DeviceDefault.Dialog.Alert);
        builder.setTitle(controlViewHolder.getContext().getResources().getString(com.android.systemui.R.string.controls_confirmation_message, controlViewHolder.getTitle().getText()));
        ChallengeDialogs$createPinDialog$2$1 challengeDialogs$createPinDialog$2$1 = new ChallengeDialogs$createPinDialog$2$1(1);
        challengeDialogs$createPinDialog$2$1.$cvh = controlViewHolder;
        challengeDialogs$createPinDialog$2$1.$lastAction = lastAction;
        VarHandle.storeStoreFence();
        builder.setPositiveButton(R.string.ok, challengeDialogs$createPinDialog$2$1);
        ChallengeDialogs$createPinDialog$2$2 challengeDialogs$createPinDialog$2$2 = new ChallengeDialogs$createPinDialog$2$2(1);
        challengeDialogs$createPinDialog$2$2.$onCancel = function0;
        VarHandle.storeStoreFence();
        builder.setNegativeButton(R.string.cancel, challengeDialogs$createPinDialog$2$2);
        AlertDialog alertDialogCreate = builder.create();
        Window window = alertDialogCreate.getWindow();
        if (window != null) {
            window.setType(2020);
        }
        return alertDialogCreate;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [android.app.AlertDialog, android.app.Dialog, com.android.systemui.controls.ui.ChallengeDialogs$createPinDialog$1] */
    public final Dialog createPinDialog(ControlViewHolder controlViewHolder, boolean z, boolean z2, Function0 function0) {
        ControlAction lastAction = controlViewHolder.getLastAction();
        if (lastAction == null) {
            Log.e("ControlsUiController", "PIN Dialog attempted but no last action is set. Will not show");
            return null;
        }
        Resources resources = controlViewHolder.getContext().getResources();
        Pair pair = z2 ? new Pair(resources.getString(com.android.systemui.R.string.controls_pin_wrong), Integer.valueOf(com.android.systemui.R.string.controls_pin_instructions_retry)) : new Pair(resources.getString(com.android.systemui.R.string.controls_pin_verify, controlViewHolder.getTitle().getText()), Integer.valueOf(com.android.systemui.R.string.controls_pin_instructions));
        String str = (String) pair.component1();
        int iIntValue = ((Number) pair.component2()).intValue();
        ?? r3 = new AlertDialog(controlViewHolder.getContext()) { // from class: com.android.systemui.controls.ui.ChallengeDialogs.createPinDialog.1
            @Override // android.app.Dialog, android.content.DialogInterface
            public final void dismiss() {
                View decorView;
                InputMethodManager inputMethodManager;
                Window window = getWindow();
                if (window != null && (decorView = window.getDecorView()) != null && (inputMethodManager = (InputMethodManager) decorView.getContext().getSystemService(InputMethodManager.class)) != null) {
                    inputMethodManager.hideSoftInputFromWindow(decorView.getWindowToken(), 0);
                }
                super.dismiss();
            }
        };
        r3.setTitle(str);
        r3.setView(LayoutInflater.from(r3.getContext()).inflate(com.android.systemui.R.layout.controls_dialog_pin, (ViewGroup) null));
        CharSequence text = r3.getContext().getText(R.string.ok);
        ChallengeDialogs$createPinDialog$2$1 challengeDialogs$createPinDialog$2$1 = new ChallengeDialogs$createPinDialog$2$1(0);
        challengeDialogs$createPinDialog$2$1.$cvh = controlViewHolder;
        challengeDialogs$createPinDialog$2$1.$lastAction = lastAction;
        VarHandle.storeStoreFence();
        r3.setButton(-1, text, challengeDialogs$createPinDialog$2$1);
        CharSequence text2 = r3.getContext().getText(R.string.cancel);
        ChallengeDialogs$createPinDialog$2$2 challengeDialogs$createPinDialog$2$2 = new ChallengeDialogs$createPinDialog$2$2(0);
        challengeDialogs$createPinDialog$2$2.$onCancel = function0;
        VarHandle.storeStoreFence();
        r3.setButton(-2, text2, challengeDialogs$createPinDialog$2$2);
        Window window = r3.getWindow();
        if (window != null) {
            window.setType(2020);
        }
        Window window2 = r3.getWindow();
        if (window2 != null) {
            window2.setSoftInputMode(4);
        }
        ChallengeDialogs$createPinDialog$2$3 challengeDialogs$createPinDialog$2$3 = new ChallengeDialogs$createPinDialog$2$3();
        challengeDialogs$createPinDialog$2$3.$this_apply = r3;
        challengeDialogs$createPinDialog$2$3.$instructions = iIntValue;
        challengeDialogs$createPinDialog$2$3.$useAlphaNumeric = z;
        VarHandle.storeStoreFence();
        r3.setOnShowListener(challengeDialogs$createPinDialog$2$3);
        return r3;
    }
}
