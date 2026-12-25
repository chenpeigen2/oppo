package com.android.settingslib.inputmethod;

import android.R;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.icu.text.ListFormatter;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.app.LocaleHelper;
import com.android.settingslib.PrimarySwitchPreference;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class InputMethodPreference extends PrimarySwitchPreference implements Preference.OnPreferenceClickListener, Preference.OnPreferenceChangeListener {
    public static final /* synthetic */ int $r8$clinit = 0;
    public AlertDialog mDialog;
    public final InputMethodInfo mImi;
    public final int mUserId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnSavePreferenceListener {
    }

    /* renamed from: $r8$lambda$DDa-M3KmbqduEbt6gX03jI_gY8U, reason: not valid java name */
    public static /* synthetic */ void m5360$r8$lambda$DDaM3KmbqduEbt6gX03jI_gY8U(InputMethodPreference inputMethodPreference) {
        if (inputMethodPreference.mImi.getServiceInfo().directBootAware || inputMethodPreference.isTv$1()) {
            inputMethodPreference.setCheckedInternal(true);
        } else {
            inputMethodPreference.showDirectBootWarnDialog();
        }
    }

    @VisibleForTesting
    public InputMethodPreference(Context context, InputMethodInfo inputMethodInfo, CharSequence charSequence, boolean z, OnSavePreferenceListener onSavePreferenceListener, int i) {
        super(context);
        this.mDialog = null;
        setPersistent(false);
        this.mImi = inputMethodInfo;
        setKey(inputMethodInfo.getId());
        setTitle(charSequence);
        String settingsActivity = inputMethodInfo.getSettingsActivity();
        if (TextUtils.isEmpty(settingsActivity)) {
            setIntent(null);
        } else {
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.setClassName(inputMethodInfo.getPackageName(), settingsActivity);
            setIntent(intent);
        }
        context = i != UserHandle.myUserId() ? getContext().createContextAsUser(UserHandle.of(i), 0) : context;
        Object obj = InputMethodSettingValuesWrapper.sInstanceMapLock;
        int userId = context.getUserId();
        synchronized (InputMethodSettingValuesWrapper.sInstanceMapLock) {
            try {
                SparseArray sparseArray = InputMethodSettingValuesWrapper.sInstanceMap;
                if (sparseArray.size() == 0) {
                    sparseArray.put(userId, new InputMethodSettingValuesWrapper(context));
                } else if (sparseArray.indexOfKey(userId) >= 0) {
                } else {
                    sparseArray.put(context.getUserId(), new InputMethodSettingValuesWrapper(context));
                }
            } finally {
            }
        }
        this.mUserId = i;
        if (inputMethodInfo.isSystem()) {
            InputMethodAndSubtypeUtil.isValidNonAuxAsciiCapableIme(inputMethodInfo);
        }
        setOnPreferenceClickListener(this);
        setOnPreferenceChangeListener(this);
    }

    private InputMethodManager getInputMethodManager() {
        return (InputMethodManager) getContext().getSystemService("input_method");
    }

    private String getSummaryString() {
        Configuration configuration;
        Locale locale;
        List<InputMethodSubtype> enabledInputMethodSubtypeList = getInputMethodManager().getEnabledInputMethodSubtypeList(this.mImi, true);
        Context context = getContext();
        InputMethodInfo inputMethodInfo = this.mImi;
        TextUtils.SimpleStringSplitter simpleStringSplitter = InputMethodAndSubtypeUtil.sStringInputMethodSplitter;
        if (enabledInputMethodSubtypeList.isEmpty()) {
            return "";
        }
        if (context == null || context.getResources() == null || (configuration = context.getResources().getConfiguration()) == null || (locale = configuration.getLocales().get(0)) == null) {
            locale = Locale.getDefault();
        }
        int size = enabledInputMethodSubtypeList.size();
        CharSequence[] charSequenceArr = new CharSequence[size];
        for (int i = 0; i < size; i++) {
            charSequenceArr[i] = enabledInputMethodSubtypeList.get(i).getDisplayName(context, inputMethodInfo.getPackageName(), inputMethodInfo.getServiceInfo().applicationInfo);
        }
        return LocaleHelper.toSentenceCase(ListFormatter.getInstance(locale).format(charSequenceArr), locale);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCheckedInternal(boolean z) {
        super.setChecked(z);
        throw null;
    }

    public InputMethodInfo getInputMethodInfo() {
        return this.mImi;
    }

    public final boolean isTv$1() {
        return (getContext().getResources().getConfiguration().uiMode & 15) == 4;
    }

    @Override // com.android.settingslib.PrimarySwitchPreference, com.android.settingslib.RestrictedPreference, com.android.settingslib.widget.TwoTargetPreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) throws Resources.NotFoundException {
        super.onBindViewHolder(preferenceViewHolder);
        CompoundButton compoundButton = getSwitch();
        if (compoundButton != null) {
            InputMethodPreference$$ExternalSyntheticLambda5 inputMethodPreference$$ExternalSyntheticLambda5 = new InputMethodPreference$$ExternalSyntheticLambda5();
            inputMethodPreference$$ExternalSyntheticLambda5.f$0 = this;
            inputMethodPreference$$ExternalSyntheticLambda5.f$1 = compoundButton;
            VarHandle.storeStoreFence();
            compoundButton.setOnClickListener(inputMethodPreference$$ExternalSyntheticLambda5);
        }
        ImageView imageView = (ImageView) preferenceViewHolder.itemView.findViewById(R.id.icon);
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(com.android.systemui.R.dimen.secondary_app_icon_size);
        if (imageView == null || dimensionPixelSize <= 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.height = dimensionPixelSize;
        layoutParams.width = dimensionPixelSize;
        imageView.setLayoutParams(layoutParams);
    }

    @Override // androidx.preference.Preference.OnPreferenceChangeListener
    public final boolean onPreferenceChange(Preference preference, Object obj) {
        if (this.mSwitch != null && this.mChecked) {
            setCheckedInternal(false);
            return false;
        }
        if (this.mImi.isSystem()) {
            if (this.mImi.getServiceInfo().directBootAware || isTv$1()) {
                setCheckedInternal(true);
                return false;
            }
            if (!isTv$1()) {
                showDirectBootWarnDialog();
            }
            return false;
        }
        AlertDialog alertDialog = this.mDialog;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.mDialog.dismiss();
        }
        Context context = getContext();
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setCancelable(true);
        builder.setTitle(R.string.dialog_alert_title);
        builder.setMessage(context.getString(com.android.systemui.R.string.ime_security_warning, this.mImi.getServiceInfo().applicationInfo.loadLabel(context.getPackageManager())));
        InputMethodPreference$$ExternalSyntheticLambda0 inputMethodPreference$$ExternalSyntheticLambda0 = new InputMethodPreference$$ExternalSyntheticLambda0(2);
        inputMethodPreference$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        builder.setPositiveButton(R.string.ok, inputMethodPreference$$ExternalSyntheticLambda0);
        InputMethodPreference$$ExternalSyntheticLambda0 inputMethodPreference$$ExternalSyntheticLambda02 = new InputMethodPreference$$ExternalSyntheticLambda0(3);
        inputMethodPreference$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        builder.setNegativeButton(R.string.cancel, inputMethodPreference$$ExternalSyntheticLambda02);
        InputMethodPreference$$ExternalSyntheticLambda4 inputMethodPreference$$ExternalSyntheticLambda4 = new InputMethodPreference$$ExternalSyntheticLambda4();
        inputMethodPreference$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        builder.setOnCancelListener(inputMethodPreference$$ExternalSyntheticLambda4);
        AlertDialog alertDialogCreate = builder.create();
        this.mDialog = alertDialogCreate;
        alertDialogCreate.show();
        return false;
    }

    @Override // androidx.preference.Preference.OnPreferenceClickListener
    public final void onPreferenceClick(Preference preference) {
        Context context = getContext();
        try {
            Intent intent = getIntent();
            if (intent != null) {
                context.startActivityAsUser(intent, UserHandle.of(this.mUserId));
            }
        } catch (ActivityNotFoundException e) {
            Log.d("InputMethodPreference", "IME's Settings Activity Not Found", e);
            Toast.makeText(context, context.getString(com.android.systemui.R.string.failed_to_open_app_settings_toast, this.mImi.loadLabel(context.getPackageManager())), 1).show();
        }
    }

    public final void showDirectBootWarnDialog() {
        AlertDialog alertDialog = this.mDialog;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.mDialog.dismiss();
        }
        Context context = getContext();
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setCancelable(true);
        builder.setMessage(context.getText(com.android.systemui.R.string.direct_boot_unaware_dialog_message));
        InputMethodPreference$$ExternalSyntheticLambda0 inputMethodPreference$$ExternalSyntheticLambda0 = new InputMethodPreference$$ExternalSyntheticLambda0(0);
        inputMethodPreference$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        builder.setPositiveButton(R.string.ok, inputMethodPreference$$ExternalSyntheticLambda0);
        InputMethodPreference$$ExternalSyntheticLambda0 inputMethodPreference$$ExternalSyntheticLambda02 = new InputMethodPreference$$ExternalSyntheticLambda0(1);
        inputMethodPreference$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        builder.setNegativeButton(R.string.cancel, inputMethodPreference$$ExternalSyntheticLambda02);
        AlertDialog alertDialogCreate = builder.create();
        this.mDialog = alertDialogCreate;
        alertDialogCreate.show();
    }
}
