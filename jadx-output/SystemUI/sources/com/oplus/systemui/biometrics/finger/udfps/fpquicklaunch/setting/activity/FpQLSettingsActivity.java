package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Insets;
import android.hardware.fingerprint.FingerprintManager;
import android.hardware.fingerprint.OplusFingerprint;
import android.hardware.fingerprint.OplusMultiUserFingerprintManager;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.os.UserHandle;
import android.os.oplusdevicepolicy.OplusDevicepolicyManager;
import android.text.TextUtils;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.utils.OplusSwitchUserUtilEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.appbar.COUIAppBarLayout;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplus.multiapp.OplusMultiAppManager;
import com.oplus.multiuser.OplusMultiUserManager;
import com.oplus.systemui.biometrics.finger.FingerSwitchHelper;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.FpQLMoldelWriter;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.FpQLSetting;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.adapter.FpQLSettingRecyclerViewAdapter;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.adapter.FpQuickLaunchGuideAdapter;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.DataTransformUtils;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.FpQLHelper;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.ProtectAppHelper;
import com.oplus.systemui.navigationbar.observer.NavStateObserver;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.BuildersKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FpQLSettingsActivity extends FpQLBaseActivity implements ProtectAppHelper.ProtectListener, View.OnApplyWindowInsetsListener {
    private static final String ACTION_FINGER_LOCK = "oplus.intent.action.settings.FINGERPRINT";
    private static final String BIOMETRIC_TYPE_FINGER = "fingerprint";
    public static final Companion Companion = new Companion();
    private static final String PARAM_BIOMETRIC_TYPE = "biometric_type";
    private static final String PARAM_MULTI_SYSTEM_FINTGER = "enroll_multi_system_finger";
    private static final String PARAM_RETURN_HOST = "return_host";
    private static final String PARAM_SETUP_FINGER = "param_setup_finger";
    private static final String PERSIST_QUICK_LAUNCH_POLICY = "persist_quick_launch_policy";
    private static final String PKG_SETTINGS = "com.android.settings";
    private static final String QUICK_LAUNCH_CLOSE = "3";
    private static final String QUICK_LAUNCH_DISABLE_FORCE = "0";
    private static final String QUICK_LAUNCH_ENABLE_FORCE = "1";
    private static final String QUICK_LAUNCH_NORMAL = "2";
    private static final String QUICK_LAUNCH_OPEN = "4";
    private static final String SETTINGS_CLASS_CONFIRM_PASSWORD = "com.android.settings.password.ConfirmLockPassword";
    private static final String SETTINGS_CLASS_CONFIRM_PATTERN = "com.android.settings.password.ConfirmLockPattern";
    public static final String TAG = "FpQLSettingsActivity";
    public boolean dataUpdating;
    private ObjectAnimator mAnimatorFadeIn;
    private ObjectAnimator mAnimatorFadeInEdit;
    private ObjectAnimator mAnimatorFadeOut;
    private ObjectAnimator mAnimatorFadeOutEdit;
    private COUIAppBarLayout mAppBarLayout;
    private RecyclerView mAppPreview;
    private Context mContext;
    private TextView mEditButton;
    private RelativeLayout mEditLayout;
    private ImageView mFpIcon;
    private final Lazy mFpQLMoldelWriter$delegate;
    private final Lazy mFpQLSetting$delegate;
    private final Lazy mFpm$delegate;
    public boolean mGuidePagerHeightInitialized;
    public int mGuidePagerHighestHeight;
    private final FpQLSettingRecyclerViewAdapter.IItemClickListener mItemClickListener;
    private final Lazy mLockPatternUtils$delegate;
    private OplusDevicepolicyManager mOplusDevicepolicyManager;
    private FpQuickLaunchGuideAdapter mPageAdapter;
    private COUICardListSelectedItemLayout mPreviewLayout;
    private FpQLSettingRecyclerViewAdapter mSettingPreviewAdapter;
    private COUISwitch mSwitch;
    private COUICardListSelectedItemLayout mSwitchLayout;
    private COUIToolbar mToolBar;
    private ViewPager2 mViewPager;
    private final ArrayList<ItemInfo> mPreviewAdapterList = new ArrayList<>(5);
    private final Handler mHandler = new Handler(Looper.getMainLooper());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class QlItemDataUpdateTask extends AsyncTask {
        private final WeakReference<FpQLSettingsActivity> mWeakReference;

        public QlItemDataUpdateTask(FpQLSettingsActivity fpQLSettingsActivity) {
            this.mWeakReference = new WeakReference<>(fpQLSettingsActivity);
        }

        /* JADX WARN: Removed duplicated region for block: B:50:0x013f  */
        @Override // android.os.AsyncTask
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.util.ArrayList<com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo> doInBackground(java.lang.Void... r15) {
            /*
                Method dump skipped, instructions count: 393
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLSettingsActivity.QlItemDataUpdateTask.doInBackground(java.lang.Void[]):java.util.ArrayList");
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(ArrayList<ItemInfo> arrayList) {
            FpQLSettingsActivity fpQLSettingsActivity = this.mWeakReference.get();
            if (fpQLSettingsActivity == null || arrayList == null || arrayList.size() != 5) {
                return;
            }
            fpQLSettingsActivity.mPreviewAdapterList.clear();
            fpQLSettingsActivity.mPreviewAdapterList.addAll(arrayList);
            FpQLSettingRecyclerViewAdapter fpQLSettingRecyclerViewAdapter = fpQLSettingsActivity.mSettingPreviewAdapter;
            if (fpQLSettingRecyclerViewAdapter != null) {
                fpQLSettingRecyclerViewAdapter.setItemInfoList(fpQLSettingsActivity.mPreviewAdapterList);
            }
            FpQLSettingRecyclerViewAdapter fpQLSettingRecyclerViewAdapter2 = fpQLSettingsActivity.mSettingPreviewAdapter;
            if (fpQLSettingRecyclerViewAdapter2 != null) {
                fpQLSettingRecyclerViewAdapter2.notifyDataSetChanged();
            }
            fpQLSettingsActivity.dataUpdating = false;
        }

        @Override // android.os.AsyncTask
        public final void onPreExecute() {
            FpQLSettingsActivity fpQLSettingsActivity = this.mWeakReference.get();
            if (fpQLSettingsActivity == null) {
                return;
            }
            fpQLSettingsActivity.dataUpdating = true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLSettingsActivity$onProtectListUpdate$2, reason: invalid class name */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ Ref$BooleanRef $hasChanged;
        public /* synthetic */ FpQLSettingsActivity this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.$hasChanged.element) {
                FpQLSettingRecyclerViewAdapter fpQLSettingRecyclerViewAdapter = this.this$0.mSettingPreviewAdapter;
                if (fpQLSettingRecyclerViewAdapter != null) {
                    fpQLSettingRecyclerViewAdapter.notifyDataSetChanged();
                }
                Ref$BooleanRef ref$BooleanRef = this.$hasChanged;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "FpQLSettingsActivity-->".concat("onProtectListUpdate: adapter refreshed, " + ref$BooleanRef.element + " items changed"));
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLSettingsActivity$onResume$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ FpQLSettingsActivity this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    FpQLSettingsActivity.access$playAnimation(this.this$0);
                    break;
                default:
                    ViewPager2 viewPager2 = this.this$0.mViewPager;
                    if (viewPager2 != null) {
                        ViewPager2 viewPager22 = this.this$0.mViewPager;
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) (viewPager22 != null ? viewPager22.getLayoutParams() : null);
                        layoutParams.height = this.this$0.mGuidePagerHighestHeight;
                        viewPager2.setLayoutParams(layoutParams);
                    }
                    this.this$0.mGuidePagerHeightInitialized = true;
                    break;
            }
        }
    }

    public FpQLSettingsActivity() {
        FpQLSettingsActivity$$ExternalSyntheticLambda0 fpQLSettingsActivity$$ExternalSyntheticLambda0 = new FpQLSettingsActivity$$ExternalSyntheticLambda0(0);
        fpQLSettingsActivity$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mFpQLSetting$delegate = LazyKt__LazyJVMKt.lazy(fpQLSettingsActivity$$ExternalSyntheticLambda0);
        FpQLSettingsActivity$$ExternalSyntheticLambda0 fpQLSettingsActivity$$ExternalSyntheticLambda02 = new FpQLSettingsActivity$$ExternalSyntheticLambda0(1);
        fpQLSettingsActivity$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.mLockPatternUtils$delegate = LazyKt__LazyJVMKt.lazy(fpQLSettingsActivity$$ExternalSyntheticLambda02);
        FpQLSettingsActivity$$ExternalSyntheticLambda0 fpQLSettingsActivity$$ExternalSyntheticLambda03 = new FpQLSettingsActivity$$ExternalSyntheticLambda0(2);
        fpQLSettingsActivity$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.mFpQLMoldelWriter$delegate = LazyKt__LazyJVMKt.lazy(fpQLSettingsActivity$$ExternalSyntheticLambda03);
        FpQLSettingsActivity$$ExternalSyntheticLambda0 fpQLSettingsActivity$$ExternalSyntheticLambda04 = new FpQLSettingsActivity$$ExternalSyntheticLambda0(3);
        fpQLSettingsActivity$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        this.mFpm$delegate = LazyKt__LazyJVMKt.lazy(fpQLSettingsActivity$$ExternalSyntheticLambda04);
        FpQLSettingsActivity$mItemClickListener$1 fpQLSettingsActivity$mItemClickListener$1 = new FpQLSettingsActivity$mItemClickListener$1();
        fpQLSettingsActivity$mItemClickListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mItemClickListener = fpQLSettingsActivity$mItemClickListener$1;
    }

    public static final void access$goToEnableFpUnlock(FpQLSettingsActivity fpQLSettingsActivity) {
        try {
            if (fpQLSettingsActivity.getMLockPatternUtils().isSecure(KeyguardUpdateMonitor.getCurrentUser())) {
                Intent intent = new Intent();
                int keyguardStoredPasswordQuality = fpQLSettingsActivity.getMLockPatternUtils().getKeyguardStoredPasswordQuality(UserHandle.myUserId());
                ComponentName componentName = keyguardStoredPasswordQuality != 65536 ? (keyguardStoredPasswordQuality == 131072 || keyguardStoredPasswordQuality == 196608 || keyguardStoredPasswordQuality == 262144 || keyguardStoredPasswordQuality == 327680 || keyguardStoredPasswordQuality == 393216) ? new ComponentName("com.android.settings", SETTINGS_CLASS_CONFIRM_PASSWORD) : null : new ComponentName("com.android.settings", SETTINGS_CLASS_CONFIRM_PATTERN);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "FpQLSettingsActivity-->".concat("goToEnableFpUnlock, quality:" + keyguardStoredPasswordQuality));
                }
                if (componentName == null) {
                    return;
                }
                intent.setComponent(componentName);
                fpQLSettingsActivity.startActivityForResult(intent, 12);
                fpQLSettingsActivity.overridePendingTransition(R.anim.fp_ql_push_up_enter, R.anim.fp_ql_zoom_fade_exit);
            }
        } catch (Exception unused) {
        }
    }

    public static final ArrayList access$loadOriginalApps(FpQLSettingsActivity fpQLSettingsActivity, FpQLSettingsActivity fpQLSettingsActivity2) {
        int i;
        try {
            ArrayList<ItemInfo> allQuickLaunchStrings = DataTransformUtils.INSTANCE.parseAllQuickLaunchStrings(fpQLSettingsActivity2);
            int size = allQuickLaunchStrings.size();
            while (true) {
                if (size >= 5) {
                    break;
                }
                allQuickLaunchStrings.add(new ItemInfo(0, size));
                size++;
            }
            ArrayList arrayList = new ArrayList(5);
            for (i = 0; i < 5; i++) {
                ItemInfo itemInfo = allQuickLaunchStrings.get(i);
                itemInfo.setClone(Boolean.valueOf(OplusMultiAppManager.getInstance().isMultiAppUserId(itemInfo.getUserId())));
                FpQLHelper.Companion companion = FpQLHelper.Companion;
                itemInfo.setAppIcon(companion.getInstance(fpQLSettingsActivity).getIconByItemInfo(itemInfo));
                if (itemInfo.getViewType() == 4 || itemInfo.getViewType() == 3 || itemInfo.getViewType() == 2) {
                    itemInfo.setShortcutIcon(companion.getInstance(fpQLSettingsActivity).getAppIcon(itemInfo.getPackageName()));
                }
                fpQLSettingsActivity.getMFpQLMoldelWriter().addOrUpdateItemToProvider(itemInfo, i);
                arrayList.add(itemInfo);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "FpQLSettingsActivity-->".concat("loadOriginalApps itemInfo=" + itemInfo));
                }
            }
            return arrayList;
        } catch (Exception unused) {
            Log.d(TAG, "loadOriginalApps fails");
            return fpQLSettingsActivity.loadDefaultApps();
        }
    }

    public static final void access$playAnimation(FpQLSettingsActivity fpQLSettingsActivity) {
        ViewPager2 viewPager2;
        View item;
        FpQuickLaunchGuideAdapter fpQuickLaunchGuideAdapter = fpQLSettingsActivity.mPageAdapter;
        if (fpQuickLaunchGuideAdapter == null || (viewPager2 = fpQLSettingsActivity.mViewPager) == null || (item = fpQuickLaunchGuideAdapter.getItem(viewPager2.getCurrentItem())) == null) {
            return;
        }
        EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) item.findViewById(R.id.GuidePicture);
        if ((effectiveAnimationView == null || !effectiveAnimationView.effectiveDrawable.isAnimating()) && effectiveAnimationView != null) {
            effectiveAnimationView.playAnimation();
        }
    }

    public static final void access$showEnableFpUnlockDialog(FpQLSettingsActivity fpQLSettingsActivity) {
        if (fpQLSettingsActivity.mContext == null) {
            return;
        }
        COUIAlertDialogBuilder title = new COUIAlertDialogBuilder(fpQLSettingsActivity).setTitle(R.string.fingerprint_ql_enable_fp_unlock_title);
        FpQLSettingsActivity$showLockSetDialog$1 fpQLSettingsActivity$showLockSetDialog$1 = new FpQLSettingsActivity$showLockSetDialog$1(1);
        fpQLSettingsActivity$showLockSetDialog$1.this$0 = fpQLSettingsActivity;
        VarHandle.storeStoreFence();
        title.m8901setPositiveButton(R.string.fingerprint_ql_button_enable, (DialogInterface.OnClickListener) fpQLSettingsActivity$showLockSetDialog$1);
        title.m8897setNegativeButton(R.string.fingerprint_ql_button_cancel, (DialogInterface.OnClickListener) null);
        title.setBlurBackgroundDrawable(true).show();
    }

    public static final void access$showLockSetDialog(FpQLSettingsActivity fpQLSettingsActivity, boolean z) {
        if (fpQLSettingsActivity.mContext == null) {
            return;
        }
        COUIAlertDialogBuilder title = new COUIAlertDialogBuilder(fpQLSettingsActivity).setTitle(z ? R.string.fingerprint_ql_set_fp_title : R.string.fingerprint_ql_set_pwd_fp_title);
        FpQLSettingsActivity$showLockSetDialog$1 fpQLSettingsActivity$showLockSetDialog$1 = new FpQLSettingsActivity$showLockSetDialog$1(0);
        fpQLSettingsActivity$showLockSetDialog$1.this$0 = fpQLSettingsActivity;
        VarHandle.storeStoreFence();
        title.m8901setPositiveButton(R.string.fingerprint_ql_button_add, (DialogInterface.OnClickListener) fpQLSettingsActivity$showLockSetDialog$1);
        title.m8897setNegativeButton(R.string.fingerprint_ql_button_cancel, (DialogInterface.OnClickListener) null);
        title.setBlurBackgroundDrawable(true).show();
    }

    public static final void access$startSelectActivity(FpQLSettingsActivity fpQLSettingsActivity) {
        Intent intent = new Intent(fpQLSettingsActivity.mContext, (Class<?>) FpQLSelectAppActivity.class);
        intent.putParcelableArrayListExtra("setttings_item_list", fpQLSettingsActivity.mPreviewAdapterList);
        fpQLSettingsActivity.startActivityForResult(intent, 2020, null);
        fpQLSettingsActivity.overridePendingTransition(R.anim.fp_ql_push_up_enter, R.anim.fp_ql_zoom_fade_exit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FpQLMoldelWriter getMFpQLMoldelWriter() {
        return (FpQLMoldelWriter) this.mFpQLMoldelWriter$delegate.getValue();
    }

    private final FpQLSetting getMFpQLSetting() {
        return (FpQLSetting) this.mFpQLSetting$delegate.getValue();
    }

    private final FingerprintManager getMFpm() {
        return (FingerprintManager) this.mFpm$delegate.getValue();
    }

    private final LockPatternUtils getMLockPatternUtils() {
        return (LockPatternUtils) this.mLockPatternUtils$delegate.getValue();
    }

    private final void setAppPreviewEnable(boolean z) {
        RelativeLayout relativeLayout;
        RelativeLayout relativeLayout2;
        if (this.mPreviewLayout == null) {
            return;
        }
        clearFadeAnim();
        COUICardListSelectedItemLayout cOUICardListSelectedItemLayout = this.mPreviewLayout;
        if (z) {
            if (cOUICardListSelectedItemLayout != null) {
                cOUICardListSelectedItemLayout.setAlpha(0.0f);
            }
            COUICardListSelectedItemLayout cOUICardListSelectedItemLayout2 = this.mPreviewLayout;
            if (cOUICardListSelectedItemLayout2 != null) {
                cOUICardListSelectedItemLayout2.setVisibility(0);
            }
            RelativeLayout relativeLayout3 = this.mEditLayout;
            if (relativeLayout3 != null) {
                relativeLayout3.setVisibility(0);
            }
            COUICardListSelectedItemLayout cOUICardListSelectedItemLayout3 = this.mPreviewLayout;
            if (cOUICardListSelectedItemLayout3 == null || (relativeLayout2 = this.mEditLayout) == null) {
                return;
            }
            relativeLayout2.getClass();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(cOUICardListSelectedItemLayout3, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(180L);
            this.mAnimatorFadeIn = objectAnimatorOfFloat;
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(relativeLayout2, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat2.setDuration(180L);
            this.mAnimatorFadeInEdit = objectAnimatorOfFloat2;
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(this.mAnimatorFadeIn, this.mAnimatorFadeInEdit);
            animatorSet.start();
            return;
        }
        if (cOUICardListSelectedItemLayout != null) {
            cOUICardListSelectedItemLayout.setAlpha(1.0f);
        }
        COUICardListSelectedItemLayout cOUICardListSelectedItemLayout4 = this.mPreviewLayout;
        if (cOUICardListSelectedItemLayout4 != null) {
            cOUICardListSelectedItemLayout4.setVisibility(0);
        }
        RelativeLayout relativeLayout4 = this.mEditLayout;
        if (relativeLayout4 != null) {
            relativeLayout4.setVisibility(0);
        }
        COUICardListSelectedItemLayout cOUICardListSelectedItemLayout5 = this.mPreviewLayout;
        if (cOUICardListSelectedItemLayout5 == null || (relativeLayout = this.mEditLayout) == null) {
            return;
        }
        relativeLayout.getClass();
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLSettingsActivity.setAppPreviewEnable.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                COUICardListSelectedItemLayout cOUICardListSelectedItemLayout6 = FpQLSettingsActivity.this.mPreviewLayout;
                if (cOUICardListSelectedItemLayout6 != null) {
                    cOUICardListSelectedItemLayout6.setVisibility(8);
                }
                RelativeLayout relativeLayout5 = FpQLSettingsActivity.this.mEditLayout;
                if (relativeLayout5 != null) {
                    relativeLayout5.setVisibility(8);
                }
            }
        };
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(cOUICardListSelectedItemLayout5, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat3.setDuration(180L);
        this.mAnimatorFadeOut = objectAnimatorOfFloat3;
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(relativeLayout, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat4.setDuration(180L);
        this.mAnimatorFadeOutEdit = objectAnimatorOfFloat4;
        ObjectAnimator objectAnimator = this.mAnimatorFadeOut;
        if (objectAnimator != null) {
            objectAnimator.addListener(animatorListenerAdapter);
        }
        ObjectAnimator objectAnimator2 = this.mAnimatorFadeOutEdit;
        if (objectAnimator2 != null) {
            objectAnimator2.addListener(animatorListenerAdapter);
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(this.mAnimatorFadeOut, this.mAnimatorFadeOutEdit);
        animatorSet2.start();
    }

    public final boolean checkMainUserToggleSecure() {
        if (OsBinderCacheUtils.getCurrentUserId() != OplusMultiUserManager.getInstance().getMultiSystemUserId()) {
            return true;
        }
        return getMLockPatternUtils().isSecure(0);
    }

    public final boolean checkToggleFpEnrolled() {
        int iNumOfMainUserFingerprints;
        int currentUserId = OsBinderCacheUtils.getCurrentUserId();
        List<OplusFingerprint> enrolledFingerprints = OplusMultiUserFingerprintManager.getInstance().getEnrolledFingerprints(currentUserId, -1);
        if (OplusMultiUserManager.getInstance().isMultiSystemUserId(OsBinderCacheUtils.getCurrentUserId())) {
            OplusSwitchUserUtilEx oplusSwitchUserUtil = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusSwitchUserUtil();
            enrolledFingerprints.getClass();
            iNumOfMainUserFingerprints = oplusSwitchUserUtil.numOfSubUserFingerprints(enrolledFingerprints);
        } else {
            OplusSwitchUserUtilEx oplusSwitchUserUtil2 = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusSwitchUserUtil();
            enrolledFingerprints.getClass();
            iNumOfMainUserFingerprints = oplusSwitchUserUtil2.numOfMainUserFingerprints(enrolledFingerprints);
        }
        return getMFpm().hasEnrolledFingerprints(currentUserId) && iNumOfMainUserFingerprints > 0;
    }

    public final boolean checkToggleFpUnlockEnable() {
        return FingerSwitchHelper.Companion.isFingerprintSwitchOn(this.mContext);
    }

    public final boolean checkToggleSecure() {
        return getMLockPatternUtils().isSecure(OsBinderCacheUtils.getCurrentUserId());
    }

    public final void clearFadeAnim() {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2;
        ObjectAnimator objectAnimator3;
        ObjectAnimator objectAnimator4;
        ObjectAnimator objectAnimator5 = this.mAnimatorFadeIn;
        if (objectAnimator5 != null && objectAnimator5 != null && objectAnimator5.isRunning() && (objectAnimator4 = this.mAnimatorFadeIn) != null) {
            objectAnimator4.cancel();
        }
        ObjectAnimator objectAnimator6 = this.mAnimatorFadeInEdit;
        if (objectAnimator6 != null && objectAnimator6 != null && objectAnimator6.isRunning() && (objectAnimator3 = this.mAnimatorFadeInEdit) != null) {
            objectAnimator3.cancel();
        }
        this.mAnimatorFadeIn = null;
        this.mAnimatorFadeInEdit = null;
        ObjectAnimator objectAnimator7 = this.mAnimatorFadeOut;
        if (objectAnimator7 != null && objectAnimator7 != null && objectAnimator7.isRunning() && (objectAnimator2 = this.mAnimatorFadeOut) != null) {
            objectAnimator2.cancel();
        }
        ObjectAnimator objectAnimator8 = this.mAnimatorFadeOutEdit;
        if (objectAnimator8 != null && objectAnimator8 != null && objectAnimator8.isRunning() && (objectAnimator = this.mAnimatorFadeOutEdit) != null) {
            objectAnimator.cancel();
        }
        this.mAnimatorFadeOut = null;
        this.mAnimatorFadeOutEdit = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01fe  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList loadDefaultApps() {
        /*
            Method dump skipped, instructions count: 535
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLSettingsActivity.loadDefaultApps():java.util.ArrayList");
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        ArrayList parcelableArrayListExtra;
        super.onActivityResult(i, i2, intent);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("onActivityResult,requestCode:", i, i2, ",resultCode:", "FpQLSettingsActivity-->"));
        }
        if ((i == 11 || i == 12) && i2 == -1) {
            Context context = this.mContext;
            if (context != null) {
                FingerSwitchHelper.Companion.getInstance(context).setFingerprintUnlockSwitch(true);
            }
            COUISwitch cOUISwitch = this.mSwitch;
            if (cOUISwitch != null && !cOUISwitch.isChecked() && checkToggleSecure() && checkToggleFpEnrolled() && checkToggleFpUnlockEnable()) {
                toggleSwitchStatus(true);
            }
        }
        if (i == 2020 && i2 == 3 && intent != null) {
            try {
                parcelableArrayListExtra = intent.getParcelableArrayListExtra("select_item_list");
            } catch (Exception unused) {
                parcelableArrayListExtra = null;
            }
            if (parcelableArrayListExtra == null) {
                return;
            }
            if (!this.dataUpdating) {
                FpQLHelper.Companion.getInstance(this).setChangedPreviewAppList(null);
                BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new FpQLSettingsActivity$updateChangedPreviewApps$2(parcelableArrayListExtra, this, null), 3);
            } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "FpQLSettingsActivity-->updateChangedPreviewApps, item is updating and no need to update");
            }
        }
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Insets insets = windowInsets.getInsets(WindowInsets.Type.systemBars());
        if (insets != null) {
            int navState = NavStateObserver.INSTANCE.getNavState();
            int i = (navState == 2 || navState == 3) ? 0 : insets.bottom;
            ViewGroup viewGroup = (ViewGroup) findViewById(android.R.id.content);
            if (viewGroup != null) {
                viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), viewGroup.getPaddingRight(), i);
            }
        }
        return windowInsets;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0135  */
    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r17) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 798
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLSettingsActivity.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        stopAnimation();
        clearFadeAnim();
        ProtectAppHelper.Companion.getInstance(this).removeListener(this);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        finish();
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        stopAnimation();
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.ProtectAppHelper.ProtectListener
    public final void onProtectListUpdate() {
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        int size = this.mPreviewAdapterList.size();
        for (int i = 0; i < size; i++) {
            ItemInfo itemInfo = this.mPreviewAdapterList.get(i);
            String packageName = itemInfo.getPackageName();
            if (packageName != null) {
                if (ProtectAppHelper.Companion.getInstance(this.mContext).isHidden(packageName, OplusMultiAppManager.getInstance().isMultiAppUserId(itemInfo.getUserId()), itemInfo.getUserId())) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "FpQLSettingsActivity-->".concat("onProtectListUpdate: remove hidden app " + packageName + " at position " + i));
                    }
                    if (getMFpQLMoldelWriter().removeItemInProvider(itemInfo) < 0) {
                        Log.i(TAG, "onProtectListUpdate: failed to remove item from provider, pkg=".concat(packageName));
                    } else {
                        ItemInfo itemInfo2 = new ItemInfo(0, itemInfo.getPreviewPosition());
                        this.mPreviewAdapterList.set(i, itemInfo2);
                        getMFpQLMoldelWriter().addOrUpdateItemToProvider(itemInfo2, i);
                        ref$BooleanRef.element = true;
                    }
                }
            }
        }
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$hasChanged = ref$BooleanRef;
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        runOnUiThread(anonymousClass2);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        FpQLSettingRecyclerViewAdapter fpQLSettingRecyclerViewAdapter;
        super.onResume();
        Handler handler = this.mHandler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        handler.postDelayed(anonymousClass1, 100L);
        if (!this.dataUpdating) {
            int size = this.mPreviewAdapterList.size();
            boolean z = false;
            for (int i = 0; i < size; i++) {
                ItemInfo itemInfo = this.mPreviewAdapterList.get(i);
                String packageName = itemInfo.getPackageName();
                boolean zIsMultiAppUserId = OplusMultiAppManager.getInstance().isMultiAppUserId(itemInfo.getUserId());
                String shortcutId = itemInfo.getShortcutId();
                if (TextUtils.isEmpty(packageName) || !FpQLHelper.Companion.getInstance(this).isAppUnavailable(packageName, itemInfo.getClassName(), zIsMultiAppUserId, itemInfo.getUserId())) {
                    if (!TextUtils.isEmpty(shortcutId) && !TextUtils.isEmpty(packageName) && !TextUtils.isEmpty(itemInfo.getClassName())) {
                        FpQLHelper companion = FpQLHelper.Companion.getInstance(this);
                        packageName.getClass();
                        String className = itemInfo.getClassName();
                        className.getClass();
                        if (companion.isShortcutUnavailable(new ComponentName(packageName, className), shortcutId)) {
                            this.mPreviewAdapterList.set(i, new ItemInfo(0, i));
                            getMFpQLMoldelWriter().addOrUpdateItemToProvider(this.mPreviewAdapterList.get(i), i);
                        }
                    }
                } else {
                    this.mPreviewAdapterList.set(i, new ItemInfo(0, i));
                    getMFpQLMoldelWriter().addOrUpdateItemToProvider(this.mPreviewAdapterList.get(i), i);
                }
                z = true;
            }
            if (z && (fpQLSettingRecyclerViewAdapter = this.mSettingPreviewAdapter) != null) {
                fpQLSettingRecyclerViewAdapter.notifyDataSetChanged();
            }
        }
        FpQLHelper.Companion companion2 = FpQLHelper.Companion;
        if (companion2.getInstance(this).getChangedPreviewAppList() != null) {
            new QlItemDataUpdateTask(this).executeOnExecutor(AsyncTask.SERIAL_EXECUTOR, new Void[0]);
            companion2.getInstance(this).setChangedPreviewAppList(null);
        }
    }

    public final void stopAnimation() {
        EffectiveAnimationView effectiveAnimationView;
        if (this.mPageAdapter == null) {
            return;
        }
        this.mHandler.removeCallbacksAndMessages(null);
        FpQuickLaunchGuideAdapter fpQuickLaunchGuideAdapter = this.mPageAdapter;
        int itemCount = fpQuickLaunchGuideAdapter != null ? fpQuickLaunchGuideAdapter.getItemCount() : 0;
        if (itemCount > 0) {
            for (int i = 0; i < itemCount; i++) {
                FpQuickLaunchGuideAdapter fpQuickLaunchGuideAdapter2 = this.mPageAdapter;
                View item = fpQuickLaunchGuideAdapter2 != null ? fpQuickLaunchGuideAdapter2.getItem(i) : null;
                if (item != null && (effectiveAnimationView = (EffectiveAnimationView) item.findViewById(R.id.GuidePicture)) != null && effectiveAnimationView.effectiveDrawable.isAnimating()) {
                    effectiveAnimationView.cancelAnimation();
                }
            }
        }
    }

    public final void toggleSwitchStatus(boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("toggleSwitchStatus,isSwitchEnable:", "FpQLSettingsActivity-->", "SystemUi--Keyguard", z);
        }
        FpQLSetting mFpQLSetting = getMFpQLSetting();
        Context context = this.mContext;
        mFpQLSetting.getClass();
        FpQLSetting.setFpQuickLaunchEnable(context, z);
        COUISwitch cOUISwitch = this.mSwitch;
        if (cOUISwitch != null) {
            cOUISwitch.setTactileFeedbackEnabled(true);
        }
        COUISwitch cOUISwitch2 = this.mSwitch;
        if (cOUISwitch2 != null) {
            cOUISwitch2.setChecked(z);
        }
        setAppPreviewEnable(z);
    }
}
