package com.oplus.flashback.settings.base;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.R;
import com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.oplus.flashback.settings.utils.SettingsUtils;
import com.oplus.flashback.settings.utils.StatusBarUtils;
import java.lang.invoke.VarHandle;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BaseSettingsFragment extends COUIPreferenceWithAppbarFragment {
    public FragmentActivity mActivity;
    public AppBarLayout mAppBarLayout;
    public Context mContext;
    public boolean mIsDefaultTheme = true;
    public COUIToolbar mToolbar;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flashback.settings.base.BaseSettingsFragment$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ BaseSettingsFragment this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.this$0.mActivity.finish();
        }
    }

    public void initActionBar(View view) {
        this.mToolbar = (COUIToolbar) view.findViewById(R.id.toolbar);
        AppBarLayout appBarLayout = (AppBarLayout) view.findViewById(R.id.appbar_layout);
        this.mAppBarLayout = appBarLayout;
        if (this.mToolbar == null || appBarLayout == null) {
            Log.w("BaseSettingFragment", "view is null");
            return;
        }
        FragmentActivity activity = getActivity();
        this.mActivity = activity;
        if (activity == null) {
            Log.w("BaseSettingFragment", "Activity is null");
            return;
        }
        Context applicationContext = activity.getApplicationContext();
        this.mContext = applicationContext;
        if (applicationContext == null) {
            Log.w("BaseSettingFragment", "Context is null");
            return;
        }
        Log.d("BaseSettingFragment", "BarTitle is " + setToolBarTitle());
        this.mToolbar.setTitleTextAppearance(this.mContext, R.style.FlashbackTitleAppearance);
        this.mIsDefaultTheme = SettingsUtils.isDefaultTheme();
        boolean zIsFoldDevice = SettingsUtils.isFoldDevice();
        ChildHelper$$ExternalSyntheticOutline0.m("BaseSettingFragment", new StringBuilder("mIsDefaultTheme : "), this.mIsDefaultTheme);
        if (this.mIsDefaultTheme || zIsFoldDevice) {
            this.mAppBarLayout.setBackgroundColor(this.mContext.getColor(R.color.flash_setting_action_bar_background));
        }
        FragmentActivity fragmentActivity = this.mActivity;
        if (fragmentActivity instanceof AppCompatActivity) {
            ((AppCompatActivity) fragmentActivity).setSupportActionBar(this.mToolbar);
            ActionBar supportActionBar = ((AppCompatActivity) this.mActivity).getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.setDisplayHomeAsUpEnabled(true);
            }
        }
        COUIToolbar cOUIToolbar = this.mToolbar;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        cOUIToolbar.setNavigationOnClickListener(anonymousClass1);
        RecyclerView listView = getListView();
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        listView.setNestedScrollingEnabled(true);
        Space space = (Space) view.findViewById(R.id.settingSpace);
        if (space != null) {
            if (this.mIsDefaultTheme || zIsFoldDevice) {
                space.setBackgroundColor(this.mContext.getColor(R.color.flash_setting_action_bar_background));
            }
            Context context = getContext();
            if (context == null) {
                context = view.getContext();
            }
            int statusBarHeightValue = StatusBarUtils.getStatusBarHeightValue(context);
            Log.d("BaseSettingFragment", "statusBarHeight is " + statusBarHeightValue);
            space.setMinimumHeight(statusBarHeightValue);
        }
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment, com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        initActionBar(viewOnCreateView);
        return viewOnCreateView;
    }

    public abstract int setToolBarTitle();
}
