package com.android.systemui.tuner;

import androidx.preference.ListPreference;
import androidx.preference.Preference;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.navigationbar.views.NavigationBarInflaterView;
import com.oplus.synergynotificationsdk.contants.Constants;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class NavBarTuner$$ExternalSyntheticLambda8 implements Runnable {
    public /* synthetic */ NavBarTuner f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ ListPreference f$3;
    public /* synthetic */ ListPreference f$4;
    public /* synthetic */ Preference f$5;

    @Override // java.lang.Runnable
    public final void run() throws NumberFormatException {
        NavBarTuner navBarTuner = this.f$0;
        String str = this.f$1;
        String str2 = this.f$2;
        ListPreference listPreference = this.f$3;
        ListPreference listPreference2 = this.f$4;
        Preference preference = this.f$5;
        int[][] iArr = NavBarTuner.ICONS;
        if (str == null) {
            str = str2;
        }
        String strExtractButton = NavigationBarInflaterView.extractButton(str);
        if (!strExtractButton.startsWith(Constants.KEY)) {
            listPreference.setValue(strExtractButton);
            preference.setVisible(false);
            listPreference2.setVisible(false);
            return;
        }
        listPreference.setValue(Constants.KEY);
        String strSubstring = !strExtractButton.contains(UserA11yQsShortcutsRepository.SETTING_SEPARATOR) ? null : strExtractButton.substring(strExtractButton.indexOf(UserA11yQsShortcutsRepository.SETTING_SEPARATOR) + 1, strExtractButton.indexOf(")"));
        int i = !strExtractButton.contains("(") ? 1 : Integer.parseInt(strExtractButton.substring(strExtractButton.indexOf("(") + 1, strExtractButton.indexOf(UserA11yQsShortcutsRepository.SETTING_SEPARATOR)));
        listPreference2.setValue(strSubstring);
        navBarTuner.updateSummary(listPreference2);
        preference.setSummary(i + "");
        preference.setVisible(true);
        listPreference2.setVisible(true);
    }
}
