package com.oplus.flashback.settings;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.preference.Preference;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.R;
import com.coui.appcompat.grid.COUIPercentWidthRecyclerView;
import com.coui.appcompat.preference.COUIPreferenceCategory;
import com.oplus.compatui.FantasyWindowDBConstants;
import com.oplus.flashback.manager.ConfigurationManager$$ExternalSyntheticOutline0;
import com.oplus.flashback.settings.base.BaseSettingsFragment;
import com.oplus.flashback.settings.utils.SettingsUtils;
import com.oplus.flashback.settings.utils.SupportedPackagesListManager;
import com.oplus.flashback.utils.FlashViewUtil;
import com.oplus.flashback.utils.LogUtils;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class AllowedPackageSettingsFragment extends BaseSettingsFragment implements Preference.OnPreferenceChangeListener, Preference.OnPreferenceClickListener {
    public Context mContext;
    public COUIRecyclerView mList;
    public PackageManager mPackageManager;
    public COUIPreferenceCategory mPreferenceSupportAppsCategory;
    public ArrayList mSupportedApps;
    public SupportedPackagesListManager mSupportedPkgListManager;

    @Override // com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment
    public String getTitle() {
        return getResources().getString(R.string.flashback_support_app_title);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        COUIRecyclerView cOUIRecyclerView;
        super.onConfigurationChanged(configuration);
        boolean zHasOplusFeature = SettingsUtils.hasOplusFeature(FantasyWindowDBConstants.FEATURE_COMPACT_WINDOW);
        ConfigurationManager$$ExternalSyntheticOutline0.m("onConfigurationChanged isSupportCompactWindow = ", "AllowedPackageSettingsFragment", zHasOplusFeature);
        if (zHasOplusFeature && (cOUIRecyclerView = this.mList) != null && (cOUIRecyclerView instanceof COUIPercentWidthRecyclerView)) {
            boolean zIsActivityEmbedded = FlashViewUtil.isActivityEmbedded(getActivity());
            ConfigurationManager$$ExternalSyntheticOutline0.m("onConfigurationChanged isActivityEmbedded = ", "AllowedPackageSettingsFragment", zIsActivityEmbedded);
            ((COUIPercentWidthRecyclerView) this.mList).setIsParentChildHierarchy(zIsActivityEmbedded);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0094 A[SYNTHETIC] */
    @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r24) throws android.content.res.Resources.NotFoundException, android.content.pm.PackageManager.NameNotFoundException {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.flashback.settings.AllowedPackageSettingsFragment.onCreate(android.os.Bundle):void");
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment, com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat
    public final RecyclerView onCreateRecyclerView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RecyclerView recyclerViewOnCreateRecyclerView = super.onCreateRecyclerView(layoutInflater, viewGroup, bundle);
        this.mList = (COUIRecyclerView) recyclerViewOnCreateRecyclerView;
        recyclerViewOnCreateRecyclerView.setItemAnimator(null);
        boolean zHasOplusFeature = SettingsUtils.hasOplusFeature(FantasyWindowDBConstants.FEATURE_COMPACT_WINDOW);
        ConfigurationManager$$ExternalSyntheticOutline0.m("onCreateRecyclerView isSupportCompactWindow = ", "AllowedPackageSettingsFragment", zHasOplusFeature);
        if (zHasOplusFeature && (this.mList instanceof COUIPercentWidthRecyclerView)) {
            boolean zIsActivityEmbedded = FlashViewUtil.isActivityEmbedded(getActivity());
            ConfigurationManager$$ExternalSyntheticOutline0.m("onCreateRecyclerView isActivityEmbedded = ", "AllowedPackageSettingsFragment", zIsActivityEmbedded);
            ((COUIPercentWidthRecyclerView) this.mList).setIsParentChildHierarchy(zIsActivityEmbedded);
        }
        return this.mList;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        LogUtils.d("AllowedPackageSettingsFragment", "onDestroy()");
        super.onDestroy();
    }

    @Override // androidx.preference.Preference.OnPreferenceChangeListener
    public final boolean onPreferenceChange(Preference preference, Object obj) {
        return true;
    }

    @Override // androidx.preference.Preference.OnPreferenceClickListener
    public final void onPreferenceClick(Preference preference) throws PackageManager.NameNotFoundException {
        this.mSupportedPkgListManager.setCheckedOnClick(preference.getKey());
    }

    @Override // androidx.preference.PreferenceFragmentCompat, androidx.preference.PreferenceManager.OnPreferenceTreeClickListener
    public final boolean onPreferenceTreeClick(Preference preference) throws PackageManager.NameNotFoundException {
        this.mSupportedPkgListManager.setCheckedOnClick(preference.getKey());
        return true;
    }

    @Override // com.oplus.flashback.settings.base.BaseSettingsFragment
    public final int setToolBarTitle() {
        return R.string.flashback_support_app_title;
    }
}
