package com.oplus.flashback.settings;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.UserManager;
import android.provider.Settings;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import androidx.preference.Preference;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.android.systemui.R;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.grid.COUIPercentWidthRecyclerView;
import com.coui.appcompat.preference.COUISwitchPreference;
import com.coui.appcompat.slideview.COUISlideDeleteAnimation$$ExternalSyntheticOutline0;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.compatui.FantasyWindowDBConstants;
import com.oplus.coreapp.appfeature.AppFeatureProviderUtils;
import com.oplus.flashback.manager.ConfigurationManager;
import com.oplus.flashback.manager.ConfigurationManager$$ExternalSyntheticOutline0;
import com.oplus.flashback.settings.base.BaseSettingsFragment;
import com.oplus.flashback.settings.utils.FlashBackAnimationGuidePreference;
import com.oplus.flashback.settings.utils.FlashBackJumpPreference;
import com.oplus.flashback.settings.utils.FlashBackTopTipsPreference;
import com.oplus.flashback.settings.utils.GuideSettingsHelper;
import com.oplus.flashback.settings.utils.SettingsUtils;
import com.oplus.flashback.settings.utils.SupportedPackagesListManager;
import com.oplus.flashback.utils.FlashViewUtil;
import com.oplus.flashback.utils.LogUtils;
import com.oplus.providers.AppSettings;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class MainSettingsFragment extends BaseSettingsFragment implements Preference.OnPreferenceChangeListener, Preference.OnPreferenceClickListener, ViewTreeObserver.OnGlobalLayoutListener {
    public View contentView;
    public Context mContext;
    public SharedPreferences.Editor mEditor;
    public FlashBackAnimationGuidePreference mFlashBackAnimationGuidePreference;
    public FlashBackTopTipsPreference mFlashbackTopTips;
    public boolean mIsAodInstalled;
    public COUIRecyclerView mList;
    public COUISwitchPreference mPreferenceMainToggles;
    public Preference mPreferenceSupportAppJump;
    public SharedPreferences mSharedPreferences;
    public SupportedPackagesListManager mSupportedPkgListManager;
    public List mTeachItems;
    public int mTouchSlop;
    public int startX = 0;
    public int startY = 0;
    public final AnonymousClass2 mHandler = new Handler(Looper.getMainLooper()) { // from class: com.oplus.flashback.settings.MainSettingsFragment.2
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            MainSettingsFragment.this.mPreferenceMainToggles.setTitle(R.string.flashback_view_name);
        }
    };

    public static void PreferenceSupportAppJumpAnimation(final Preference preference, final boolean z) {
        if (preference == null) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(preference, "alpha", z ? 0.0f : 1.0f, z ? 1.0f : 0.0f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.33f, 0.0f, 0.67f, 1.0f, objectAnimatorOfFloat);
        objectAnimatorOfFloat.setDuration(200L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.flashback.settings.MainSettingsFragment.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                preference.setVisible(z);
            }
        });
        animatorSet.playTogether(objectAnimatorOfFloat);
        animatorSet.start();
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment
    public String getTitle() {
        return getResources().getString(R.string.flashback_view_name);
    }

    public final void handleJumpPreferenceShowMaybe() throws Resources.NotFoundException {
        if (!this.mPreferenceMainToggles.mChecked) {
            LogUtils.d("MainSettingsFragment", "handleJumpPreferenceShowMaybe() false");
            PreferenceSupportAppJumpAnimation(this.mPreferenceSupportAppJump, false);
            return;
        }
        LogUtils.d("MainSettingsFragment", "handleJumpPreferenceShowMaybe() true");
        PreferenceSupportAppJumpAnimation(this.mPreferenceSupportAppJump, true);
        int size = this.mSupportedPkgListManager.getSupportAppList().size();
        if (this.mSupportedPkgListManager.getSupportAppList().contains(ConfigurationManager.PACKAGENAME_MINIMAP)) {
            size--;
        }
        if (this.mSupportedPkgListManager.getSupportAppList().contains(ConfigurationManager.PACKAGENAME_MEITUAN)) {
            size--;
        }
        if (this.mSupportedPkgListManager.getSupportAppList().contains(ConfigurationManager.PACKAGENAME_SWIGGY)) {
            size--;
        }
        if (this.mSupportedPkgListManager.getSupportAppList().contains(ConfigurationManager.PACKAGENAME_ZOMATO)) {
            size--;
        }
        this.mPreferenceSupportAppJump.setSummary(getResources().getQuantityString(R.plurals.flashback_support_app_unit, size, Integer.valueOf(size)));
    }

    @Override // com.oplus.flashback.settings.base.BaseSettingsFragment
    public final void initActionBar(View view) {
        super.initActionBar(view);
        this.contentView = view;
        view.getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        COUIRecyclerView cOUIRecyclerView;
        ViewPager2 viewPager2;
        super.onConfigurationChanged(configuration);
        FlashBackAnimationGuidePreference flashBackAnimationGuidePreference = this.mFlashBackAnimationGuidePreference;
        if (flashBackAnimationGuidePreference != null && (viewPager2 = flashBackAnimationGuidePreference.mViewPager) != null) {
            viewPager2.setCurrentItem(0);
        }
        boolean zHasOplusFeature = SettingsUtils.hasOplusFeature(FantasyWindowDBConstants.FEATURE_COMPACT_WINDOW);
        ConfigurationManager$$ExternalSyntheticOutline0.m("onConfigurationChanged isSupportCompactWindow = ", "MainSettingsFragment", zHasOplusFeature);
        if (zHasOplusFeature && (cOUIRecyclerView = this.mList) != null && (cOUIRecyclerView instanceof COUIPercentWidthRecyclerView)) {
            boolean zIsActivityEmbedded = FlashViewUtil.isActivityEmbedded(getActivity());
            ConfigurationManager$$ExternalSyntheticOutline0.m("onConfigurationChanged isActivityEmbedded = ", "MainSettingsFragment", zIsActivityEmbedded);
            ((COUIPercentWidthRecyclerView) this.mList).setIsParentChildHierarchy(zIsActivityEmbedded);
        }
    }

    @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        addPreferencesFromResource(R.xml.fb_activity_main_settings);
        Context context = getContext();
        this.mContext = context;
        SharedPreferences sharedPreferences = context.getSharedPreferences("sharePreference", 0);
        this.mSharedPreferences = sharedPreferences;
        this.mEditor = sharedPreferences.edit();
        if (!this.mSharedPreferences.contains("firstEnter")) {
            LogUtils.d("MainSettingsFragment", "initSharedPreferences() firstEnter");
            this.mEditor.putBoolean("firstEnter", false);
            this.mEditor.commit();
        }
        LogUtils.d("MainSettingsFragment", "initPreference()");
        Configuration configuration = this.mContext.getResources().getConfiguration();
        Configuration configuration2 = this.mContext.getApplicationContext().getResources().getConfiguration();
        if (configuration.fontScale != configuration2.fontScale) {
            this.mContext.getResources().updateConfiguration(configuration2, this.mContext.getResources().getDisplayMetrics());
        }
        getPreferenceScreen();
        this.mSupportedPkgListManager = new SupportedPackagesListManager(this.mContext, this.mContext.getPackageManager());
        this.mPreferenceMainToggles = (COUISwitchPreference) findPreference("flashback_toggle");
        this.mPreferenceSupportAppJump = findPreference("flashback_support_apps");
        this.mFlashbackTopTips = (FlashBackTopTipsPreference) findPreference("flashback_top_tips");
        FlashBackAnimationGuidePreference flashBackAnimationGuidePreference = (FlashBackAnimationGuidePreference) findPreference("setting_flashback_guide_key");
        this.mFlashBackAnimationGuidePreference = flashBackAnimationGuidePreference;
        if (this.mPreferenceMainToggles == null || this.mPreferenceSupportAppJump == null || flashBackAnimationGuidePreference == null || this.mFlashbackTopTips == null) {
            LogUtils.d("MainSettingsFragment", "initPreference fail for flashback_toggle or flashback_support_apps or setting_flashback_guide_key or flashback_top_tips");
            return;
        }
        this.mSupportedPkgListManager.getClass();
        this.mPreferenceMainToggles.setChecked(ConfigurationManager.mFeatureEnable);
        handleJumpPreferenceShowMaybe();
        List<GuideSettingsHelper.TeachItem> teachItems = GuideSettingsHelper.getInstance(this.mContext.getApplicationContext()).getTeachItems();
        this.mTeachItems = teachItems;
        if (teachItems.isEmpty()) {
            LogUtils.d("MainSettingsFragment", "mTeachItems is empty");
            return;
        }
        for (int size = this.mTeachItems.size() - 1; size >= 0; size--) {
            List list = this.mTeachItems;
            String str = ((GuideSettingsHelper.TeachItem) list.get(size)).preferenceKey;
            FlashBackJumpPreference flashBackJumpPreference = (FlashBackJumpPreference) findPreference(str);
            if (flashBackJumpPreference == null) {
                LogUtils.d("MainSettingsFragment", "initPreference fail for ".concat(str));
            } else {
                flashBackJumpPreference.setTitle(((GuideSettingsHelper.TeachItem) list.get(size)).title);
                flashBackJumpPreference.setSummary(((GuideSettingsHelper.TeachItem) list.get(size)).summary);
                flashBackJumpPreference.setImageView(((GuideSettingsHelper.TeachItem) list.get(size)).resId);
                MainSettingsFragment$$ExternalSyntheticLambda1 mainSettingsFragment$$ExternalSyntheticLambda1 = new MainSettingsFragment$$ExternalSyntheticLambda1();
                mainSettingsFragment$$ExternalSyntheticLambda1.f$0 = this;
                mainSettingsFragment$$ExternalSyntheticLambda1.f$1 = size;
                VarHandle.storeStoreFence();
                flashBackJumpPreference.setOnPreferenceClickListener(mainSettingsFragment$$ExternalSyntheticLambda1);
            }
        }
        this.mTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment, com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat
    public final RecyclerView onCreateRecyclerView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RecyclerView recyclerViewOnCreateRecyclerView = super.onCreateRecyclerView(layoutInflater, viewGroup, bundle);
        this.mList = (COUIRecyclerView) recyclerViewOnCreateRecyclerView;
        recyclerViewOnCreateRecyclerView.setItemAnimator(null);
        boolean zHasOplusFeature = SettingsUtils.hasOplusFeature(FantasyWindowDBConstants.FEATURE_COMPACT_WINDOW);
        ConfigurationManager$$ExternalSyntheticOutline0.m("onCreateRecyclerView isSupportCompactWindow = ", "MainSettingsFragment", zHasOplusFeature);
        if (zHasOplusFeature && (this.mList instanceof COUIPercentWidthRecyclerView)) {
            boolean zIsActivityEmbedded = FlashViewUtil.isActivityEmbedded(getActivity());
            ConfigurationManager$$ExternalSyntheticOutline0.m("onCreateRecyclerView isActivityEmbedded = ", "MainSettingsFragment", zIsActivityEmbedded);
            ((COUIPercentWidthRecyclerView) this.mList).setIsParentChildHierarchy(zIsActivityEmbedded);
        }
        return this.mList;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        LogUtils.d("MainSettingsFragment", "onDestroy()");
        FlashBackAnimationGuidePreference flashBackAnimationGuidePreference = this.mFlashBackAnimationGuidePreference;
        if (flashBackAnimationGuidePreference != null) {
            LogUtils.d("FlashBackAnimationGuidePreference", "stopAnimation()");
            if (flashBackAnimationGuidePreference.mPageAdapter != null) {
                flashBackAnimationGuidePreference.mHandler.removeCallbacksAndMessages(null);
                int itemCount = flashBackAnimationGuidePreference.mPageAdapter.getItemCount();
                if (itemCount > 0) {
                    for (int i = 0; i < itemCount; i++) {
                        View item = flashBackAnimationGuidePreference.mPageAdapter.getItem(i);
                        if (item != null) {
                            ((EffectiveAnimationView) item.findViewById(R.id.GuidePicture)).cancelAnimation();
                        }
                    }
                }
            }
        }
        removeCallbacksAndMessages(null);
        super.onDestroy();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        sendEmptyMessage(0);
        this.contentView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }

    @Override // androidx.preference.Preference.OnPreferenceChangeListener
    public final boolean onPreferenceChange(Preference preference, Object obj) {
        LogUtils.d("MainSettingsFragment", "onPreferenceChange()");
        return true;
    }

    @Override // androidx.preference.Preference.OnPreferenceClickListener
    public final void onPreferenceClick(Preference preference) {
        LogUtils.d("MainSettingsFragment", "onPreferenceClick()");
    }

    @Override // androidx.preference.PreferenceFragmentCompat, androidx.preference.PreferenceManager.OnPreferenceTreeClickListener
    public final boolean onPreferenceTreeClick(Preference preference) throws Resources.NotFoundException {
        LogUtils.d("MainSettingsFragment", "onPreferenceTreeClick()");
        LogUtils.d("MainSettingsFragment", "onPreferenceTreeClick() key is " + preference.getKey());
        String key = preference.getKey();
        key.getClass();
        if (key.equals("flashback_support_apps")) {
            LogUtils.d("MainSettingsFragment", "onPreferenceTreeClick: flashback_support_apps");
            Intent intent = new Intent(this.mContext, (Class<?>) AllowedPackagesSettingsActivity.class);
            intent.addFlags(1073741824);
            this.mContext.startActivity(intent);
            return true;
        }
        if (!key.equals("flashback_toggle")) {
            return true;
        }
        LogUtils.d("MainSettingsFragment", "onPreferenceTreeClick: flashback_toggle");
        if (this.mPreferenceMainToggles.mChecked) {
            boolean z = AppFeatureProviderUtils.getBoolean(this.mContext.getContentResolver(), "com.oplus.aod.scene_info_enable", false);
            ConfigurationManager$$ExternalSyntheticOutline0.m("checkAppFeature: com.oplus.aod.scene_info_enable : ", "SettingsUtils", z);
            if (z) {
                int i = Settings.Secure.getInt(this.mContext.getContentResolver(), "Setting_AodSceneInfoSwitchEnable", 0);
                LogUtils.d("SettingsUtils", "Setting_AodSceneInfoSwitchEnable:value = " + i);
                if (i == 0) {
                    boolean zIsSystemUser = ((UserManager) this.mContext.getSystemService("user")).isSystemUser();
                    ConfigurationManager$$ExternalSyntheticOutline0.m("isSystemUser? ", "SettingsUtils", zIsSystemUser);
                    if (zIsSystemUser) {
                        if (SettingsUtils.sIsAodSupported == null) {
                            SettingsUtils.sIsAodSupported = Boolean.valueOf(SettingsUtils.hasOplusFeature("oplus.software.display.aod_support"));
                        }
                        if (LogUtils.DEBUG_ALL) {
                            LogUtils.d("SettingsUtils", "isAodSupported : " + SettingsUtils.sIsAodSupported);
                        }
                        if (SettingsUtils.sIsAodSupported.booleanValue()) {
                            if (SettingsUtils.sIsRamlessAodSupported == null) {
                                SettingsUtils.sIsRamlessAodSupported = Boolean.valueOf(SettingsUtils.hasOplusFeature("oplus.software.display.aod_ramless_support"));
                            }
                            if (!SettingsUtils.sIsRamlessAodSupported.booleanValue() && this.mIsAodInstalled) {
                                LogUtils.d("MainSettingsFragment", "Could show AOD dialog");
                                COUIAlertDialogBuilder message = new COUIAlertDialogBuilder(this.mContext).setTitle(R.string.flashback_aod_dialog_title).setMessage(R.string.flashback_aod_dialog_message);
                                MainSettingsFragment$$ExternalSyntheticLambda0 mainSettingsFragment$$ExternalSyntheticLambda0 = new MainSettingsFragment$$ExternalSyntheticLambda0();
                                mainSettingsFragment$$ExternalSyntheticLambda0.f$0 = this;
                                VarHandle.storeStoreFence();
                                message.m8901setPositiveButton(R.string.flashback_aod_dialog_pos_button, (DialogInterface.OnClickListener) mainSettingsFragment$$ExternalSyntheticLambda0);
                                message.m8897setNegativeButton(R.string.flashback_aod_dialog_neg_button, (DialogInterface.OnClickListener) null);
                                AlertDialog alertDialogCreate = message.create();
                                FragmentActivity activity = getActivity();
                                if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
                                    LogUtils.d("MainSettingsFragment", "dialog host activity is not alive, will not show dialog");
                                } else {
                                    alertDialogCreate.show();
                                }
                            }
                        }
                    }
                }
            }
        }
        handleJumpPreferenceShowMaybe();
        this.mSupportedPkgListManager.setFeatureEnabledOnClick(this.mPreferenceMainToggles.mChecked);
        this.mSupportedPkgListManager.getClass();
        this.mPreferenceMainToggles.setChecked(ConfigurationManager.mFeatureEnable);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NumberFormatException {
        int i;
        super.onResume();
        this.mSupportedPkgListManager.getClass();
        this.mPreferenceMainToggles.setChecked(ConfigurationManager.mFeatureEnable);
        LogUtils.d("MainSettingsFragment", "onResume,holder = " + this.mFlashBackAnimationGuidePreference.getHolder());
        String stringForUser = AppSettings.System.sNameValueCache.getStringForUser(this.mContext.getContentResolver(), "key_com_oplus_cosa", -100);
        if (stringForUser != null) {
            try {
                i = Integer.parseInt(stringForUser);
            } catch (NumberFormatException e) {
                Log.e("AppSettings", "System getInt has Exception: " + e.getMessage());
            }
        } else {
            i = 1;
        }
        LogUtils.d("SettingsUtils", "isCOSAEnable:value = " + i);
        FlashBackTopTipsPreference flashBackTopTipsPreference = this.mFlashbackTopTips;
        boolean z = false;
        if (i == 1) {
            if (flashBackTopTipsPreference != null) {
                flashBackTopTipsPreference.setVisible(false);
            }
        } else if (flashBackTopTipsPreference != null) {
            flashBackTopTipsPreference.setVisible(true);
        }
        Context context = this.mContext;
        if (context != null) {
            try {
                z = context.getPackageManager().getApplicationInfo("com.oplus.aod", 0) != null;
            } catch (PackageManager.NameNotFoundException e2) {
                LogUtils.e("MainSettingsFragment", "isAodApkInstalled error: " + e2.getMessage());
            }
            if (LogUtils.DEBUG_ALL) {
                ConfigurationManager$$ExternalSyntheticOutline0.m("isAodApkInstalled: ", "MainSettingsFragment", z);
            }
        }
        this.mIsAodInstalled = z;
    }

    @Override // com.oplus.flashback.settings.base.BaseSettingsFragment
    public final int setToolBarTitle() {
        return R.string.flashback_view_name;
    }
}
