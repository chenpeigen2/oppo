package com.oplus.flashback.settings;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.preference.PreferenceFragmentCompat;
import com.android.systemui.R;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.oplus.flashback.settings.utils.GuideSettingsHelper;
import com.oplus.flashback.settings.utils.StatusBarUtils;
import com.oplus.flashback.utils.LogUtils;
import com.oplus.systemui.seedlingservice.utils.SeedlingMediaDataHandleUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class GuideSettingsFragment extends PreferenceFragmentCompat {
    public int mIndex;
    public COUIToolbar mToolbar;

    @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.mIndex = arguments.getInt(SeedlingMediaDataHandleUtils.PARAM_INDEX, 0);
            GuideSettingsHelper.getInstance(getContext().getApplicationContext()).setIndex(this.mIndex);
            LogUtils.d("FlashBackSettingGuideFragment", "view index is " + this.mIndex);
        }
    }

    @Override // androidx.preference.PreferenceFragmentCompat
    public final void onCreatePreferences(Bundle bundle, String str) {
        addPreferencesFromResource(R.xml.fb_guide_settings_fragment);
    }

    @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.mToolbar = (COUIToolbar) viewOnCreateView.findViewById(R.id.toolbar);
        AppBarLayout appBarLayout = (AppBarLayout) viewOnCreateView.findViewById(R.id.appbar_layout);
        COUIToolbar cOUIToolbar = this.mToolbar;
        if (cOUIToolbar == null || appBarLayout == null) {
            Log.w("FlashBackSettingGuideFragment", "view is null");
            return viewOnCreateView;
        }
        cOUIToolbar.setBackgroundColor(-657931);
        this.mToolbar.setVisibility(8);
        Space space = (Space) viewOnCreateView.findViewById(R.id.settingSpace);
        if (space != null) {
            space.setBackgroundColor(-657931);
            Context context = getContext();
            if (context == null) {
                context = viewOnCreateView.getContext();
            }
            space.setMinimumHeight(StatusBarUtils.getStatusBarHeightValue(context));
        }
        return viewOnCreateView;
    }
}
