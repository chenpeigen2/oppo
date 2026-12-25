package com.android.systemui.tuner;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.util.Log;
import android.util.TypedValue;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import androidx.window.reflection.WindowExtensionsConstants;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.oplus.synergynotificationsdk.contants.Constants;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Deprecated
/* loaded from: classes7.dex */
public class NavBarTuner extends TunerPreferenceFragment {
    public static final int[][] ICONS = {new int[]{R.drawable.ic_qs_circle, R.string.tuner_circle}, new int[]{R.drawable.ic_add, R.string.tuner_plus}, new int[]{R.drawable.ic_remove, R.string.tuner_minus}, new int[]{R.drawable.ic_left, R.string.tuner_left}, new int[]{R.drawable.ic_right, R.string.tuner_right}, new int[]{R.drawable.ic_menu, R.string.tuner_menu}};
    public Handler mHandler;
    public final ArrayList mTunables = new ArrayList();

    public static void setValue(String str, ListPreference listPreference, Preference preference, ListPreference listPreference2) throws NumberFormatException {
        int i;
        String value = listPreference.getValue();
        if (Constants.KEY.equals(value)) {
            String value2 = listPreference2.getValue();
            try {
                i = Integer.parseInt(preference.getSummary().toString());
            } catch (Exception unused) {
                i = 66;
            }
            value = value + "(" + i + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + value2 + ")";
        }
        ((TunerService) Dependency.sDependency.getDependencyInner(TunerService.class)).setValue(str, value);
    }

    private void setupIcons(ListPreference listPreference) {
        CharSequence[] charSequenceArr = new CharSequence[6];
        CharSequence[] charSequenceArr2 = new CharSequence[6];
        int iApplyDimension = (int) TypedValue.applyDimension(1, 14.0f, getContext().getResources().getDisplayMetrics());
        int i = 0;
        while (true) {
            int[][] iArr = ICONS;
            if (i >= 6) {
                listPreference.setEntries(charSequenceArr);
                listPreference.setEntryValues(charSequenceArr2);
                return;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Drawable drawableLoadDrawable = Icon.createWithResource(getContext().getPackageName(), iArr[i][0]).loadDrawable(getContext());
            drawableLoadDrawable.setTint(-16777216);
            drawableLoadDrawable.setBounds(0, 0, iApplyDimension, iApplyDimension);
            spannableStringBuilder.append("  ", new ImageSpan(drawableLoadDrawable, 1), 0);
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) getString(iArr[i][1]));
            charSequenceArr[i] = spannableStringBuilder;
            charSequenceArr2[i] = getContext().getPackageName() + "/" + iArr[i][0];
            i++;
        }
    }

    public final void bindButton(String str, String str2, String str3) {
        ListPreference listPreference = (ListPreference) findPreference("type_".concat(str3));
        Preference preferenceFindPreference = findPreference("keycode_".concat(str3));
        ListPreference listPreference2 = (ListPreference) findPreference("icon_".concat(str3));
        setupIcons(listPreference2);
        NavBarTuner$$ExternalSyntheticLambda2 navBarTuner$$ExternalSyntheticLambda2 = new NavBarTuner$$ExternalSyntheticLambda2();
        navBarTuner$$ExternalSyntheticLambda2.f$0 = this;
        navBarTuner$$ExternalSyntheticLambda2.f$1 = str2;
        navBarTuner$$ExternalSyntheticLambda2.f$2 = listPreference;
        navBarTuner$$ExternalSyntheticLambda2.f$3 = listPreference2;
        navBarTuner$$ExternalSyntheticLambda2.f$4 = preferenceFindPreference;
        VarHandle.storeStoreFence();
        this.mTunables.add(navBarTuner$$ExternalSyntheticLambda2);
        ((TunerService) Dependency.sDependency.getDependencyInner(TunerService.class)).addTunable(navBarTuner$$ExternalSyntheticLambda2, str);
        NavBarTuner$$ExternalSyntheticLambda3 navBarTuner$$ExternalSyntheticLambda3 = new NavBarTuner$$ExternalSyntheticLambda3();
        navBarTuner$$ExternalSyntheticLambda3.f$0 = this;
        navBarTuner$$ExternalSyntheticLambda3.f$1 = str;
        navBarTuner$$ExternalSyntheticLambda3.f$2 = listPreference;
        navBarTuner$$ExternalSyntheticLambda3.f$3 = preferenceFindPreference;
        navBarTuner$$ExternalSyntheticLambda3.f$4 = listPreference2;
        VarHandle.storeStoreFence();
        listPreference.setOnPreferenceChangeListener(navBarTuner$$ExternalSyntheticLambda3);
        listPreference2.setOnPreferenceChangeListener(navBarTuner$$ExternalSyntheticLambda3);
        NavBarTuner$$ExternalSyntheticLambda3 navBarTuner$$ExternalSyntheticLambda32 = new NavBarTuner$$ExternalSyntheticLambda3();
        navBarTuner$$ExternalSyntheticLambda32.f$0 = this;
        navBarTuner$$ExternalSyntheticLambda32.f$3 = preferenceFindPreference;
        navBarTuner$$ExternalSyntheticLambda32.f$1 = str;
        navBarTuner$$ExternalSyntheticLambda32.f$2 = listPreference;
        navBarTuner$$ExternalSyntheticLambda32.f$4 = listPreference2;
        VarHandle.storeStoreFence();
        preferenceFindPreference.setOnPreferenceClickListener(navBarTuner$$ExternalSyntheticLambda32);
    }

    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        getActivity().getActionBar().setDisplayHomeAsUpEnabled(true);
    }

    @Override // androidx.preference.PreferenceFragment, android.app.Fragment
    public final void onCreate(Bundle bundle) {
        this.mHandler = new Handler();
        super.onCreate(bundle);
    }

    @Override // androidx.preference.PreferenceFragment
    public final void onCreatePreferences(Bundle bundle, String str) {
        addPreferencesFromResource(R.xml.nav_bar_tuner);
        ListPreference listPreference = (ListPreference) findPreference(WindowExtensionsConstants.LAYOUT_PACKAGE);
        NavBarTuner$$ExternalSyntheticLambda0 navBarTuner$$ExternalSyntheticLambda0 = new NavBarTuner$$ExternalSyntheticLambda0();
        navBarTuner$$ExternalSyntheticLambda0.f$0 = this;
        navBarTuner$$ExternalSyntheticLambda0.f$1 = listPreference;
        VarHandle.storeStoreFence();
        this.mTunables.add(navBarTuner$$ExternalSyntheticLambda0);
        ((TunerService) Dependency.sDependency.getDependencyInner(TunerService.class)).addTunable(navBarTuner$$ExternalSyntheticLambda0, "sysui_nav_bar");
        listPreference.setOnPreferenceChangeListener(new NavBarTuner$$ExternalSyntheticLambda1());
        bindButton("sysui_nav_bar_left", "space", "left");
        bindButton("sysui_nav_bar_right", "menu_ime", "right");
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.mTunables.forEach(new NavBarTuner$$ExternalSyntheticLambda5());
    }

    public final void updateSummary(ListPreference listPreference) throws NumberFormatException {
        try {
            int iApplyDimension = (int) TypedValue.applyDimension(1, 14.0f, getContext().getResources().getDisplayMetrics());
            String str = listPreference.getValue().split("/")[0];
            int i = Integer.parseInt(listPreference.getValue().split("/")[1]);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Drawable drawableLoadDrawable = Icon.createWithResource(str, i).loadDrawable(getContext());
            drawableLoadDrawable.setTint(-16777216);
            drawableLoadDrawable.setBounds(0, 0, iApplyDimension, iApplyDimension);
            spannableStringBuilder.append("  ", new ImageSpan(drawableLoadDrawable, 1), 0);
            spannableStringBuilder.append((CharSequence) " ");
            int i2 = 0;
            while (true) {
                int[][] iArr = ICONS;
                if (i2 >= 6) {
                    listPreference.setSummary(spannableStringBuilder);
                    return;
                }
                int[] iArr2 = iArr[i2];
                if (iArr2[0] == i) {
                    spannableStringBuilder.append((CharSequence) getString(iArr2[1]));
                }
                i2++;
            }
        } catch (Exception e) {
            Log.d("NavButton", "Problem with summary", e);
            listPreference.setSummary((CharSequence) null);
        }
    }
}
