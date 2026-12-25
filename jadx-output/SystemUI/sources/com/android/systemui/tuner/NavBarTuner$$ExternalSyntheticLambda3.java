package com.android.systemui.tuner;

import android.R;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Handler;
import android.widget.EditText;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class NavBarTuner$$ExternalSyntheticLambda3 implements Preference.OnPreferenceChangeListener, Preference.OnPreferenceClickListener {
    public /* synthetic */ NavBarTuner f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ ListPreference f$2;
    public /* synthetic */ Preference f$3;
    public /* synthetic */ ListPreference f$4;

    @Override // androidx.preference.Preference.OnPreferenceChangeListener
    public boolean onPreferenceChange(Preference preference, Object obj) {
        NavBarTuner navBarTuner = this.f$0;
        String str = this.f$1;
        ListPreference listPreference = this.f$2;
        Preference preference2 = this.f$3;
        ListPreference listPreference2 = this.f$4;
        Handler handler = navBarTuner.mHandler;
        NavBarTuner$$ExternalSyntheticLambda7 navBarTuner$$ExternalSyntheticLambda7 = new NavBarTuner$$ExternalSyntheticLambda7();
        navBarTuner$$ExternalSyntheticLambda7.f$0 = navBarTuner;
        navBarTuner$$ExternalSyntheticLambda7.f$1 = str;
        navBarTuner$$ExternalSyntheticLambda7.f$2 = listPreference;
        navBarTuner$$ExternalSyntheticLambda7.f$3 = preference2;
        navBarTuner$$ExternalSyntheticLambda7.f$4 = listPreference2;
        VarHandle.storeStoreFence();
        handler.post(navBarTuner$$ExternalSyntheticLambda7);
        return true;
    }

    @Override // androidx.preference.Preference.OnPreferenceClickListener
    public void onPreferenceClick(Preference preference) {
        NavBarTuner navBarTuner = this.f$0;
        Preference preference2 = this.f$3;
        String str = this.f$1;
        ListPreference listPreference = this.f$2;
        ListPreference listPreference2 = this.f$4;
        int[][] iArr = NavBarTuner.ICONS;
        EditText editText = new EditText(navBarTuner.getContext());
        AlertDialog.Builder negativeButton = new AlertDialog.Builder(navBarTuner.getContext()).setTitle(preference.getTitle()).setView(editText).setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) null);
        NavBarTuner$$ExternalSyntheticLambda9 navBarTuner$$ExternalSyntheticLambda9 = new NavBarTuner$$ExternalSyntheticLambda9();
        navBarTuner$$ExternalSyntheticLambda9.f$0 = navBarTuner;
        navBarTuner$$ExternalSyntheticLambda9.f$1 = editText;
        navBarTuner$$ExternalSyntheticLambda9.f$2 = preference2;
        navBarTuner$$ExternalSyntheticLambda9.f$3 = str;
        navBarTuner$$ExternalSyntheticLambda9.f$4 = listPreference;
        navBarTuner$$ExternalSyntheticLambda9.f$5 = listPreference2;
        VarHandle.storeStoreFence();
        negativeButton.setPositiveButton(R.string.ok, navBarTuner$$ExternalSyntheticLambda9).show();
    }
}
