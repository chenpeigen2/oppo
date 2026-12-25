package com.oplus.keyguard.settings;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.os.UserHandle;
import android.service.quickaccesswallet.QuickAccessWalletClient;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.preference.Preference;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.controls.dagger.ControlsComponent;
import com.android.systemui.controls.management.ControlsListingController;
import com.android.systemui.controls.management.ControlsListingControllerImpl;
import com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.android.systemui.wallet.controller.QuickAccessWalletController;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.preference.COUIPreferenceFragment;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.data.personalise.PersonalityData;
import com.oplus.systemui.keyguard.data.quickaffordance.snapchat.SnapchatAppData;
import com.oplus.systemui.keyguard.domain.quickaffordance.AffordanceSqlHelper;
import com.oplus.systemui.keyguard.domain.quickaffordance.util.AffordanceStatistic;
import com.oplus.systemui.keyguard.domain.quickaffordance.util.AppInfoUtil;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.statusbar.util.OplusStatusBarUtils;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.WeakHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AffordanceActivity extends AppCompatActivity {
    private static final String ACTION_SHORTCUTS_SETTING = "com.oplus.systemui.action.LOCKSCREEN_SHORTCUTS_SETTING";
    public static final Companion Companion = new Companion();
    private static final String KEY_MESSAGE = "message";
    private static final String TAG = "AffordanceActivity";
    private static final String WALLPAPER_ACTION = "android.service.wallpaper.CROP_AND_SET_WALLPAPER";
    private static final String WALLPAPER_CLASS_NAME = "com.oplus.wallpapers.wallpaperpreview.PreviewStatementActivity";
    private static final String WALLPAPER_FROM_TYPE = "from_type";
    private static final String WALLPAPER_PACGAGE_NAME = "com.oplus.wallpapers";
    private static final String WALLPAPER_SET_TYPE = "image/*";
    public static boolean isSettingChange;
    private String callerPkg = "";
    private final ControlsComponent controlsComponent;
    private AppBarLayout mAppBarLayout;
    private COUIToolbar mToolBar;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public AffordanceActivity(ControlsComponent controlsComponent) {
        this.controlsComponent = controlsComponent;
    }

    public final View getStatusBarView() {
        int statusBarHeight = OplusStatusBarUtils.getStatusBarHeight(getBaseContext());
        ImageView imageView = new ImageView(getBaseContext());
        imageView.setBackground(new ColorDrawable(COUIContextUtil.getAttrColor(this, R.attr.couiColorBackgroundWithCard)));
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, statusBarHeight));
        return imageView;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws ClassNotFoundException {
        Object objM10817constructorimpl;
        COUIThemeOverlay.getInstance().applyThemeOverlays(this);
        setTheme(R.style.DarkForceStyle);
        super.onCreate(null);
        if (!Intrinsics.areEqual(getIntent().getAction(), ACTION_SHORTCUTS_SETTING)) {
            setContentView(R.layout.oplus_affordance_activity);
            OplusStatusBarUtils.setFpQLStatusBarTransparentAndBlackFont(this);
            this.mAppBarLayout = (AppBarLayout) findViewById(R.id.affordance_appbar);
            COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R.id.tb);
            this.mToolBar = cOUIToolbar;
            setSupportActionBar(cOUIToolbar);
            ActionBar supportActionBar = getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.setDisplayHomeAsUpEnabled(true);
            }
            ActionBar supportActionBar2 = getSupportActionBar();
            if (supportActionBar2 != null) {
                supportActionBar2.setTitle(R.string.affordance_settings_title);
            }
            View statusBarView = getStatusBarView();
            AppBarLayout appBarLayout = this.mAppBarLayout;
            if (appBarLayout != null) {
                appBarLayout.addView(statusBarView, 0, statusBarView.getLayoutParams());
            }
            ImageView imageView = (ImageView) findViewById(R.id.lefticon);
            ImageView imageView2 = (ImageView) findViewById(R.id.righticon);
            if (imageView == null || imageView2 == null) {
                return;
            }
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            BackStackRecord backStackRecord = new BackStackRecord(supportFragmentManager);
            backStackRecord.replace(R.id.settings, new SettingsFragment(imageView, imageView2, KeyguardSettingUtil.Companion.getQuickAccessWalletController(), this.controlsComponent), null);
            backStackRecord.commit();
            return;
        }
        boolean zIsDefaultKeyguardInSettings = KeyguardUtils.Companion.isDefaultKeyguardInSettings(this);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("isDefaultKeyguard: ", "AffordanceActivity-->", "SystemUi--Keyguard", zIsDefaultKeyguardInSettings);
        }
        if (zIsDefaultKeyguardInSettings) {
            try {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "AffordanceActivity-->startWallpaper");
                }
                Intent intent = new Intent(WALLPAPER_ACTION);
                intent.putExtra(WALLPAPER_FROM_TYPE, 9);
                intent.addCategory("android.intent.category.DEFAULT");
                intent.setComponent(new ComponentName(WALLPAPER_PACGAGE_NAME, WALLPAPER_CLASS_NAME));
                intent.setType(WALLPAPER_SET_TYPE);
                ((ActivityStarter) Dependency.sDependency.getDependencyInner(ActivityStarter.class)).startActivity(intent, true, (ActivityTransitionAnimator.Controller) null, true);
                objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("Fail to start e:", thM10818exceptionOrNullimpl.getMessage(), TAG);
            }
            Intent intent2 = new Intent();
            intent2.putExtra("message", "Launch Activity successfully");
            setResult(-1, intent2);
        } else {
            Toast.makeText(this, R.string.shortcut_snapchat_not_support_tips, 0).show();
            Intent intent3 = new Intent();
            intent3.putExtra("message", "Fail to launch Activity");
            setResult(0, intent3);
        }
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        if (!TextUtils.isEmpty(this.callerPkg)) {
            AffordanceStatistic.collectShortcutSettingOperationStatistic(this, this.callerPkg, isSettingChange);
        }
        super.onDestroy();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class SettingsFragment extends COUIPreferenceFragment {
        public static final Companion Companion = new Companion();
        private static final String TAG = "AffordanceActivity";
        public boolean hasPanels;
        private String[] mAffordanceKeys;
        private AppBarLayout mAppBarLayout;
        private final ControlsListingController.ControlsListingCallback mCallback;
        private ControlsComponent mControlsComponent;
        public boolean mHasCard;
        private String mInitLeftKey;
        public final ImageView mLeftIcon;
        private String mLeftKey;
        private final Handler mMainHandler;
        private QuickAccessWalletController mQuickAccessWalletController;
        private RecyclerView mRecyclerView;
        public final ImageView mRightIcon;
        private String mRightKey;
        private final QuickAccessWalletClient.OnWalletCardsRetrievedCallback mWalletCardRetriever;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
        }

        public SettingsFragment() {
            this.mLeftKey = PersonalityData.NONE_LIVE_CLOCK;
            this.mRightKey = PersonalityData.NONE_LIVE_CLOCK;
            this.mInitLeftKey = "";
            this.mMainHandler = Handler.getMain();
            AffordanceActivity$SettingsFragment$mWalletCardRetriever$1 affordanceActivity$SettingsFragment$mWalletCardRetriever$1 = new AffordanceActivity$SettingsFragment$mWalletCardRetriever$1();
            affordanceActivity$SettingsFragment$mWalletCardRetriever$1.this$0 = this;
            VarHandle.storeStoreFence();
            this.mWalletCardRetriever = affordanceActivity$SettingsFragment$mWalletCardRetriever$1;
            AffordanceActivity$SettingsFragment$mCallback$1 affordanceActivity$SettingsFragment$mCallback$1 = new AffordanceActivity$SettingsFragment$mCallback$1();
            affordanceActivity$SettingsFragment$mCallback$1.this$0 = this;
            VarHandle.storeStoreFence();
            this.mCallback = affordanceActivity$SettingsFragment$mCallback$1;
        }

        private final int getPictorialTitle() {
            return ((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).hasPictorialSpace() ? R.string.affordance_settings_pictorial_selectcare : R.string.affordance_settings_pictorial;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setLeftSettingValue(String str) {
            if (str != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.mLeftKey = str;
                Companion companion = AffordanceActivity.Companion;
                AffordanceActivity.isSettingChange = !Intrinsics.areEqual(this.mInitLeftKey, str);
                if (str.equals(PersonalityData.NONE_LIVE_CLOCK)) {
                    AffordanceSqlHelper companion2 = AffordanceSqlHelper.Companion.getInstance();
                    Context context = getContext();
                    companion2.deleteStartSelection(context != null ? context.getApplicationContext() : null);
                } else {
                    AffordanceSqlHelper companion3 = AffordanceSqlHelper.Companion.getInstance();
                    Context context2 = getContext();
                    companion3.insertStartSelection(context2 != null ? context2.getApplicationContext() : null, str);
                }
                String str2 = this.mLeftKey;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("setLeftSettingValue ", str2, ", key: ", str, ", cost: ");
                sbM.append(jCurrentTimeMillis2);
                KgdLogUtil.i(TAG, sbM.toString());
            }
        }

        private final void setPreferenceChecked(String str) {
            if (TextUtils.isEmpty(str) || this.mAffordanceKeys == null) {
                return;
            }
            Handler handler = this.mMainHandler;
            AffordanceActivity$SettingsFragment$setPreferenceChecked$1 affordanceActivity$SettingsFragment$setPreferenceChecked$1 = new AffordanceActivity$SettingsFragment$setPreferenceChecked$1();
            affordanceActivity$SettingsFragment$setPreferenceChecked$1.this$0 = this;
            affordanceActivity$SettingsFragment$setPreferenceChecked$1.$selectedKey = str;
            VarHandle.storeStoreFence();
            handler.post(affordanceActivity$SettingsFragment$setPreferenceChecked$1);
        }

        public final void enableOption(String str, boolean z) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                AffordanceActivity$SettingsFragment$enableOption$1 affordanceActivity$SettingsFragment$enableOption$1 = new AffordanceActivity$SettingsFragment$enableOption$1(0);
                affordanceActivity$SettingsFragment$enableOption$1.this$0 = this;
                affordanceActivity$SettingsFragment$enableOption$1.$key = str;
                affordanceActivity$SettingsFragment$enableOption$1.$enable = z;
                VarHandle.storeStoreFence();
                activity.runOnUiThread(affordanceActivity$SettingsFragment$enableOption$1);
            }
        }

        @Override // androidx.fragment.app.Fragment
        public void onAttach(Context context) {
            Optional<ControlsListingController> controlsListingController;
            ControlsListingController controlsListingControllerOrElse;
            super.onAttach(context);
            ControlsComponent controlsComponent = this.mControlsComponent;
            if (controlsComponent == null || controlsComponent == null || (controlsListingController = controlsComponent.getControlsListingController()) == null || (controlsListingControllerOrElse = controlsListingController.orElse(null)) == null) {
                return;
            }
            ((ControlsListingControllerImpl) controlsListingControllerOrElse).addCallback((Object) this.mCallback);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00ba  */
        @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onCreatePreferences(android.os.Bundle r12, java.lang.String r13) throws android.content.res.Resources.NotFoundException {
            /*
                Method dump skipped, instructions count: 368
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.keyguard.settings.AffordanceActivity.SettingsFragment.onCreatePreferences(android.os.Bundle, java.lang.String):void");
        }

        @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat
        public RecyclerView onCreateRecyclerView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
            View viewInflate = layoutInflater.inflate(R.layout.base_preference_fragment_list, viewGroup, false);
            COUIRecyclerView cOUIRecyclerView = viewInflate instanceof COUIRecyclerView ? (COUIRecyclerView) viewInflate : null;
            if (cOUIRecyclerView != null) {
                cOUIRecyclerView.setEnablePointerDownAction(false);
                cOUIRecyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
                cOUIRecyclerView.setForceDarkAllowed(false);
            }
            return cOUIRecyclerView != null ? cOUIRecyclerView : super.onCreateRecyclerView(layoutInflater, viewGroup, bundle);
        }

        @Override // androidx.fragment.app.Fragment
        public final void onDetach() {
            Optional<ControlsListingController> controlsListingController;
            ControlsListingController controlsListingControllerOrElse;
            super.onDetach();
            ControlsComponent controlsComponent = this.mControlsComponent;
            if (controlsComponent == null || controlsComponent == null || (controlsListingController = controlsComponent.getControlsListingController()) == null || (controlsListingControllerOrElse = controlsListingController.orElse(null)) == null) {
                return;
            }
            ((ControlsListingControllerImpl) controlsListingControllerOrElse).removeCallback((Object) this.mCallback);
        }

        @Override // androidx.preference.PreferenceFragmentCompat, androidx.preference.PreferenceManager.OnPreferenceTreeClickListener
        public boolean onPreferenceTreeClick(Preference preference) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("onPreferenceTreeClick ", preference.getKey(), "AffordanceActivity-->", "SystemUi--Keyguard");
            }
            String key = preference.getKey();
            ImageView imageView = this.mLeftIcon;
            if (imageView == null) {
                imageView = null;
            }
            updateView(imageView, key);
            setLeftSettingValue(preference.getKey());
            return super.onPreferenceTreeClick(preference);
        }

        @Override // androidx.fragment.app.Fragment
        public final void onResume() {
            super.onResume();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "AffordanceActivity-->".concat("onResume mQuickAccessWalletController " + this.mQuickAccessWalletController + " mControlsComponent " + this.mControlsComponent));
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            AffordanceSqlHelper companion = AffordanceSqlHelper.Companion.getInstance();
            Context context = getContext();
            String strQueryStartSelection = companion.queryStartSelection(context != null ? context.getApplicationContext() : null);
            this.mLeftKey = strQueryStartSelection;
            if (TextUtils.isEmpty(this.mInitLeftKey)) {
                this.mInitLeftKey = this.mLeftKey;
            }
            String str = this.mLeftKey;
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("updateLeftSettingValue ", str, ", affordanceId: ", strQueryStartSelection, ", cost: ");
            sbM.append(jCurrentTimeMillis2);
            KgdLogUtil.i(TAG, sbM.toString());
            ImageView imageView = this.mLeftIcon;
            updateView(imageView != null ? imageView : null, strQueryStartSelection);
            boolean z = ((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).mPictorialExist;
            FragmentActivity activity = getActivity();
            int i = 1;
            if (activity != null) {
                AffordanceActivity$SettingsFragment$enableOption$1 affordanceActivity$SettingsFragment$enableOption$1 = new AffordanceActivity$SettingsFragment$enableOption$1(i);
                affordanceActivity$SettingsFragment$enableOption$1.this$0 = this;
                affordanceActivity$SettingsFragment$enableOption$1.$key = "pictorial";
                affordanceActivity$SettingsFragment$enableOption$1.$enable = z;
                VarHandle.storeStoreFence();
                activity.runOnUiThread(affordanceActivity$SettingsFragment$enableOption$1);
            }
            boolean zIsSupportShortCut = SnapchatAppData.INSTANCE.isSupportShortCut(getActivity());
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                AffordanceActivity$SettingsFragment$enableOption$1 affordanceActivity$SettingsFragment$enableOption$12 = new AffordanceActivity$SettingsFragment$enableOption$1(i);
                affordanceActivity$SettingsFragment$enableOption$12.this$0 = this;
                affordanceActivity$SettingsFragment$enableOption$12.$key = "snapchat";
                affordanceActivity$SettingsFragment$enableOption$12.$enable = zIsSupportShortCut;
                VarHandle.storeStoreFence();
                activity2.runOnUiThread(affordanceActivity$SettingsFragment$enableOption$12);
            }
            enableOption("pictorial", ((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).isMainSwitchOn() && Process.myUserHandle().equals(UserHandle.SYSTEM));
            QuickAccessWalletController quickAccessWalletController = this.mQuickAccessWalletController;
            if (quickAccessWalletController != null) {
                quickAccessWalletController.updateWalletPreference();
            }
            QuickAccessWalletController quickAccessWalletController2 = this.mQuickAccessWalletController;
            if (quickAccessWalletController2 != null) {
                quickAccessWalletController2.queryWalletCards(this.mWalletCardRetriever, 1);
            }
            updatePreference(BcSmartspaceDataPlugin.UI_SURFACE_HOME_SCREEN);
            if (this.mQuickAccessWalletController == null) {
                updatePreference("wallet");
            }
            updatePreference("qr_code_scanner");
        }

        @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle bundle) {
            super.onViewCreated(view, bundle);
            RecyclerView listView = getListView();
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            listView.setNestedScrollingEnabled(false);
            this.mRecyclerView = listView;
            AppBarLayout appBarLayout = (AppBarLayout) view.findViewById(R.id.appbar_layout);
            this.mAppBarLayout = appBarLayout;
            if (appBarLayout != null) {
                appBarLayout.setVisibility(8);
            }
        }

        public final void updatePreference(String str) {
            boolean z;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", KeyguardSettingProvider$$ExternalSyntheticOutline0.m("updatePreference reason: ", str, ", ControlServicesAvailable: false, HasCard: ", this.mHasCard, "AffordanceActivity-->"));
            }
            if (str.equals(BcSmartspaceDataPlugin.UI_SURFACE_HOME_SCREEN)) {
                ControlsComponent controlsComponent = this.mControlsComponent;
                if (controlsComponent != null) {
                    if (controlsComponent.getVisibility() != ControlsComponent.Visibility.AVAILABLE) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "AffordanceActivity-->shouldEnableHomeControl mControlsComponent is not visibility, return false");
                        }
                    } else if (controlsComponent.featureEnabled) {
                        if (controlsComponent.getControlsListingController().get().getCurrentServices().isEmpty()) {
                            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                                Log.d("SystemUi--Keyguard", "AffordanceActivity-->shouldEnableHomeControl mControlServices is not available, return false");
                            }
                        } else if (((Boolean) controlsComponent.getControlsController().map(AffordanceActivity$SettingsFragment$shouldEnableHomeControl$1$hasFavorites$1.INSTANCE).orElse(Boolean.FALSE)).booleanValue() || this.hasPanels) {
                            z = true;
                            enableOption(BcSmartspaceDataPlugin.UI_SURFACE_HOME_SCREEN, z);
                        } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "AffordanceActivity-->shouldEnableHomeControl has not favorites or has not panels, return false");
                        }
                    } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "AffordanceActivity-->shouldEnableHomeControl mControlServices is not enabled, return false");
                    }
                } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "AffordanceActivity-->shouldEnableHomeControl mControlsComponent is null, return false");
                }
                z = false;
                enableOption(BcSmartspaceDataPlugin.UI_SURFACE_HOME_SCREEN, z);
            }
            if (str.equals("wallet")) {
                if (this.mQuickAccessWalletController != null && LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    QuickAccessWalletController quickAccessWalletController = this.mQuickAccessWalletController;
                    quickAccessWalletController.getClass();
                    Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("updatePreference isWalletEnabled ", " HasCard ", "AffordanceActivity-->", quickAccessWalletController.mWalletEnabled, this.mHasCard));
                }
                QuickAccessWalletController quickAccessWalletController2 = this.mQuickAccessWalletController;
                enableOption("wallet", quickAccessWalletController2 != null && quickAccessWalletController2.mWalletEnabled && this.mHasCard);
            }
            if (str.equals("qr_code_scanner")) {
                enableOption("qr_code_scanner", KeyguardSettingUtil.Companion.getQrScannerAvailable(getContext()));
            }
            FragmentActivity activity = getActivity();
            if (activity != null) {
                AffordanceActivity$SettingsFragment$updatePreference$3 affordanceActivity$SettingsFragment$updatePreference$3 = new AffordanceActivity$SettingsFragment$updatePreference$3();
                affordanceActivity$SettingsFragment$updatePreference$3.this$0 = this;
                VarHandle.storeStoreFence();
                activity.runOnUiThread(affordanceActivity$SettingsFragment$updatePreference$3);
            }
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final void updateView(ImageView imageView, String str) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("updateView ", str, "AffordanceActivity-->", "SystemUi--Keyguard");
            }
            setPreferenceChecked(str == null ? PersonalityData.NONE_LIVE_CLOCK : str);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("updateIcon ", str, "AffordanceActivity-->", "SystemUi--Keyguard");
            }
            int i = 0;
            if (str != null) {
                switch (str.hashCode()) {
                    case -1367751899:
                        if (str.equals("camera")) {
                            i = R.drawable.affordance_camera_new;
                            break;
                        }
                        break;
                    case -1183073498:
                        if (str.equals("flashlight")) {
                            i = R.drawable.affordance_flashlight_new;
                            break;
                        }
                        break;
                    case -1164401753:
                        if (str.equals("pictorial")) {
                            i = R.drawable.affordance_magazine_new;
                            break;
                        }
                        break;
                    case -795192327:
                        if (str.equals("wallet")) {
                            i = R.drawable.affordance_pay_new;
                            break;
                        }
                        break;
                    case 3208415:
                        if (str.equals(BcSmartspaceDataPlugin.UI_SURFACE_HOME_SCREEN)) {
                            i = R.drawable.affordance_homecontrol_new;
                            break;
                        }
                        break;
                    case 3387192:
                        str.equals(PersonalityData.NONE_LIVE_CLOCK);
                        break;
                    case 284397090:
                        if (str.equals("snapchat")) {
                            i = R.drawable.affordance_snapchat_new;
                            break;
                        }
                        break;
                    case 876619530:
                        if (str.equals("qr_code_scanner")) {
                            i = R.drawable.affordance_scanner_new;
                            break;
                        }
                        break;
                    case 1429828318:
                        if (str.equals("assistant")) {
                            if (!AppInfoUtil.isSystemApp(getContext())) {
                                i = R.drawable.affordance_assistant_new;
                                break;
                            } else {
                                i = R.drawable.affordance_digital_assistant_new;
                                break;
                            }
                        }
                        break;
                }
            }
            imageView.setImageResource(i);
        }

        public SettingsFragment(ImageView imageView, ImageView imageView2, QuickAccessWalletController quickAccessWalletController, ControlsComponent controlsComponent) {
            this();
            this.mLeftIcon = imageView;
            this.mRightIcon = imageView2;
            this.mQuickAccessWalletController = quickAccessWalletController;
            this.mControlsComponent = controlsComponent;
        }
    }
}
