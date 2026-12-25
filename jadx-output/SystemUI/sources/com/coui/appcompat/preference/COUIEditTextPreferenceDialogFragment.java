package com.coui.appcompat.preference;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.appcompat.app.AlertDialog;
import androidx.preference.DialogPreference;
import androidx.preference.EditTextPreferenceDialogFragmentCompat;
import com.android.systemui.R;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.uiutil.AnimLevel;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIEditTextPreferenceDialogFragment extends EditTextPreferenceDialogFragmentCompat {
    public boolean mBlurBackground = false;
    public AnimLevel mBlurMinAnimLevel = AnimLevel.MID_END;
    public COUIAlertDialogBuilder mBuilder;
    public COUIEditText mEditText;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.preference.COUIEditTextPreferenceDialogFragment$1, reason: invalid class name */
    public final class AnonymousClass1 implements TextWatcher {
        public /* synthetic */ AlertDialog val$dialog;
        public /* synthetic */ boolean val$supportEmptyInput;

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            Button button = this.val$dialog.mAlert.mButtonPositive;
            if (button == null || this.val$supportEmptyInput) {
                return;
            }
            button.setEnabled(!TextUtils.isEmpty(editable));
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        getActivity();
        COUIAlertDialogBuilder message = new COUIAlertDialogBuilder(requireContext(), R.style.COUIAlertDialog_BottomAssignment).setTitle(getPreference().getDialogTitle()).setMessage(getPreference().getDialogMessage());
        message.m8902setPositiveButton(getPreference().getPositiveButtonText(), (DialogInterface.OnClickListener) this);
        message.m8898setNegativeButton(getPreference().getNegativeButtonText(), (DialogInterface.OnClickListener) this);
        this.mBuilder = message;
        int i = this.mDialogLayoutRes;
        COUIEditTextPreference cOUIEditTextPreference = null;
        View viewInflate = i == 0 ? null : getLayoutInflater().inflate(i, (ViewGroup) null);
        if (viewInflate == null) {
            Log.d("COUIEditTextPreferenceDialogFragment", "COUIEditTextPreferenceDialogFragment  contentView == null ");
            return this.mBuilder.create();
        }
        this.mEditText = (COUIEditText) viewInflate.findViewById(android.R.id.edit);
        onBindDialogView(viewInflate);
        this.mBuilder.setView(viewInflate);
        if (getPreference() != null) {
            onBindDialogView(viewInflate);
        }
        DialogPreference preference = getPreference();
        if (preference != null && (preference instanceof COUIEditTextPreference)) {
            cOUIEditTextPreference = (COUIEditTextPreference) preference;
            this.mBlurBackground = cOUIEditTextPreference.mBlurBackground;
            this.mBlurMinAnimLevel = cOUIEditTextPreference.getBlurMinAnimLevel();
        }
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = this.mBuilder;
        cOUIAlertDialogBuilder.mBackgroundBlurBuilder.setUseBackgroundBlur(this.mBlurBackground, this.mBlurMinAnimLevel);
        AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.create();
        boolean z = cOUIEditTextPreference != null ? cOUIEditTextPreference.mSupportEmptyInput : false;
        COUIEditText cOUIEditText = this.mEditText;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.val$dialog = alertDialogCreate;
        anonymousClass1.val$supportEmptyInput = z;
        VarHandle.storeStoreFence();
        cOUIEditText.addTextChangedListener(anonymousClass1);
        return alertDialogCreate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        COUIEditText cOUIEditText = this.mEditText;
        if (cOUIEditText != null) {
            cOUIEditText.setFocusable(true);
            this.mEditText.requestFocus();
            if (getDialog() != null) {
                getDialog().getWindow().setSoftInputMode(5);
            }
        }
    }

    @Override // androidx.preference.EditTextPreferenceDialogFragmentCompat, androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        COUIEditText cOUIEditText = this.mEditText;
        if (cOUIEditText != null) {
            bundle.putCharSequence("EditTextPreferenceDialogFragment.text", cOUIEditText.getText());
            bundle.putBoolean("ListPreferenceDialogFragment.SAVE_STATE_BLUR_BACKGROUND", this.mBlurBackground);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        if (getPreference() == null) {
            dismissInternal(false, false, false);
            return;
        }
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = this.mBuilder;
        if (cOUIAlertDialogBuilder != null) {
            cOUIAlertDialogBuilder.updateViewAfterShown();
        }
    }
}
