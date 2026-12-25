package com.android.systemui.qs.tiles.dialog;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyManager;
import android.telephony.satellite.SatelliteManager;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Switch;
import android.widget.TextView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.internal.logging.UiEventLogger;
import com.android.settingslib.wifi.WifiEnterpriseRestrictionUtils;
import com.android.systemui.R;
import com.android.systemui.accessibility.floatingmenu.AnnotationLinkSpan;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.qs.tiles.dialog.InternetDetailsContentController;
import com.android.systemui.retail.domain.interactor.RetailModeInteractor;
import com.android.systemui.retail.domain.interactor.impl.RetailModeInteractorImpl;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.statusbar.connectivity.AccessPointControllerImpl;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.wifitrackerlib.WifiEntry;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class InternetDialogDelegateLegacy implements SystemUIDialog.Delegate, InternetDetailsContentController.InternetDialogCallback {
    public static final boolean DEBUG = Log.isLoggable("InternetDialog", 3);
    public final boolean mAboveStatusBar;
    protected InternetAdapter mAdapter;
    public Button mAirplaneModeButton;
    public TextView mAirplaneModeSummaryText;
    public AlertDialog mAlertDialog;
    public final Executor mBackgroundExecutor;
    public Drawable mBackgroundOn;
    public final boolean mCanChangeWifiState;
    public final boolean mCanConfigMobileData;
    protected boolean mCanConfigWifi;
    public Job mClickJob;
    public LinearLayout mConnectedWifListLayout;
    protected WifiEntry mConnectedWifiEntry;
    public ImageView mConnectedWifiIcon;
    public TextView mConnectedWifiSummaryText;
    public TextView mConnectedWifiTitleText;
    public final CoroutineScope mCoroutineScope;
    public int mDefaultDataSubId;
    public SystemUIDialog mDialog;
    public final DialogTransitionAnimator mDialogTransitionAnimator;
    protected View mDialogView;
    public View mDivider;
    public Button mDoneButton;
    public LinearLayout mEthernetLayout;
    public final Handler mHandler;
    protected boolean mHasMoreWifiEntries;
    public final InternetDetailsContentController mInternetDetailsContentController;
    public final InternetDialogManager mInternetDialogManager;
    public TextView mInternetDialogSubTitle;
    public TextView mInternetDialogTitle;
    public boolean mIsProgressBarVisible;
    public final KeyguardStateController mKeyguard;
    LifecycleOwner mLifecycleOwner;
    public LifecycleRegistry mLifecycleRegistry;
    public Switch mMobileDataToggle;
    public LinearLayout mMobileNetworkLayout;
    public TextView mMobileSummaryText;
    public TextView mMobileTitleText;
    public View mMobileToggleDivider;
    public ProgressBar mProgressBar;
    public LinearLayout mSecondaryMobileNetworkLayout;
    public LinearLayout mSeeAllLayout;
    public final ShadeDialogContextInteractor mShadeDialogContextInteractor;
    protected Button mShareWifiButton;
    public ImageView mSignalIcon;
    public final SystemUIDialog.Factory mSystemUIDialogFactory;
    public LinearLayout mTurnWifiOnLayout;
    public final UiEventLogger mUiEventLogger;
    public Switch mWiFiToggle;
    protected int mWifiEntriesCount;
    public int mWifiNetworkHeight;
    public RecyclerView mWifiRecyclerView;
    public LinearLayout mWifiScanNotifyLayout;
    public TextView mWifiScanNotifyText;
    public ImageView mWifiSettingsIcon;
    public TextView mWifiToggleTitleText;
    public Drawable mBackgroundOff = null;
    MutableLiveData mDataInternetContent = new MutableLiveData();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.dialog.InternetDialogDelegateLegacy$1, reason: invalid class name */
    public final class AnonymousClass1 implements LifecycleOwner {
        public /* synthetic */ InternetDialogDelegateLegacy this$0;

        @Override // androidx.lifecycle.LifecycleOwner, androidx.savedstate.SavedStateRegistryOwner, androidx.activity.OnBackPressedDispatcherOwner
        public Lifecycle getLifecycle() {
            return this.this$0.mLifecycleRegistry;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        InternetDialogDelegateLegacy create(boolean z, boolean z2, boolean z3, CoroutineScope coroutineScope);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class InternetContent {
        public CharSequence mInternetDialogTitleString = "";
        public CharSequence mInternetDialogSubTitle = "";
        public boolean mIsAirplaneModeEnabled = false;
        public boolean mHasEthernet = false;
        public boolean mShouldUpdateMobileNetwork = false;
        public boolean mActiveNetworkIsCellular = false;
        public boolean mIsCarrierNetworkActive = false;
        public boolean mIsWifiEnabled = false;
        public boolean mHasActiveSubIdOnDds = false;
        public boolean mIsDeviceLocked = false;
        public boolean mIsWifiScanEnabled = false;
        public int mActiveAutoSwitchNonDdsSubId = -1;
        public int mActiveDataSubId = -1;
        public int mCurrentSatelliteState = 0;
        public Drawable mDefaultSubSignalStrengthIcon = null;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public enum InternetDialogEvent implements UiEventLogger.UiEventEnum {
        INTERNET_DIALOG_SHOW(843),
        SHARE_WIFI_QS_BUTTON_CLICKED(1462);

        private final int mId;

        InternetDialogEvent(int i) {
            this.mId = i;
        }

        public int getId() {
            return this.mId;
        }
    }

    public static /* synthetic */ void $r8$lambda$vQ_vk_Ihhrq3t9pCmpzMKz30ScQ(InternetDialogDelegateLegacy internetDialogDelegateLegacy, boolean z, Boolean bool) {
        if (bool.booleanValue()) {
            internetDialogDelegateLegacy.setWifiEnable(z);
        } else {
            internetDialogDelegateLegacy.mWiFiToggle.setChecked(!z);
        }
    }

    public InternetDialogDelegateLegacy(Context context, InternetDialogManager internetDialogManager, InternetDetailsContentController internetDetailsContentController, boolean z, boolean z2, boolean z3, CoroutineScope coroutineScope, UiEventLogger uiEventLogger, DialogTransitionAnimator dialogTransitionAnimator, Handler handler, Executor executor, KeyguardStateController keyguardStateController, SystemUIDialog.Factory factory, ShadeDialogContextInteractor shadeDialogContextInteractor, ShadeModeInteractor shadeModeInteractor, RetailModeInteractor retailModeInteractor, UserRepository userRepository) {
        boolean z4;
        if (shadeModeInteractor.isDualShade()) {
            ((RetailModeInteractorImpl) retailModeInteractor).isInRetailMode();
        }
        this.mAboveStatusBar = z3;
        this.mSystemUIDialogFactory = factory;
        this.mShadeDialogContextInteractor = shadeDialogContextInteractor;
        if (DEBUG) {
            Log.d("InternetDialog", "Init InternetDialog");
        }
        this.mHandler = handler;
        this.mBackgroundExecutor = executor;
        this.mInternetDialogManager = internetDialogManager;
        this.mInternetDetailsContentController = internetDetailsContentController;
        this.mDefaultDataSubId = internetDetailsContentController.getDefaultDataSubscriptionId();
        this.mCanConfigMobileData = z;
        this.mCanConfigWifi = z2;
        if (WifiEnterpriseRestrictionUtils.hasUserRestrictionFromT(context, "no_change_wifi_state")) {
            Log.w("WifiEntResUtils", "WI-FI state isn't allowed to change due to user restriction.");
            z4 = false;
        } else {
            z4 = true;
        }
        this.mCanChangeWifiState = z4;
        this.mKeyguard = keyguardStateController;
        this.mCoroutineScope = coroutineScope;
        this.mUiEventLogger = uiEventLogger;
        this.mDialogTransitionAnimator = dialogTransitionAnimator;
        this.mAdapter = new InternetAdapter(internetDetailsContentController, coroutineScope, false, userRepository);
    }

    private InternetContent getWifiNetworkContent() {
        InternetContent internetContent = new InternetContent();
        internetContent.mInternetDialogTitleString = getDialogTitleText();
        internetContent.mInternetDialogSubTitle = getSubtitleText();
        InternetDetailsContentController internetDetailsContentController = this.mInternetDetailsContentController;
        internetContent.mIsWifiEnabled = internetDetailsContentController.isWifiEnabled();
        internetContent.mIsDeviceLocked = internetDetailsContentController.isDeviceLocked();
        return internetContent;
    }

    private void setMobileDataLayout(InternetContent internetContent) throws Resources.NotFoundException {
        SystemUIDialog systemUIDialog;
        if (!internetContent.mShouldUpdateMobileNetwork || (systemUIDialog = this.mDialog) == null) {
            return;
        }
        Context context = systemUIDialog.getContext();
        int i = 0;
        int i2 = 1;
        boolean z = internetContent.mActiveNetworkIsCellular || internetContent.mIsCarrierNetworkActive;
        if (DEBUG) {
            ChildHelper$$ExternalSyntheticOutline0.m("InternetDialog", new StringBuilder("setMobileDataLayout, isCarrierNetworkActive = "), internetContent.mIsCarrierNetworkActive);
        }
        if (this.mMobileTitleText.getText().isEmpty()) {
            this.mMobileNetworkLayout.setVisibility(8);
        }
        if (!internetContent.mHasActiveSubIdOnDds && (!internetContent.mIsWifiEnabled || !internetContent.mIsCarrierNetworkActive)) {
            this.mMobileNetworkLayout.setVisibility(8);
            LinearLayout linearLayout = this.mSecondaryMobileNetworkLayout;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
                return;
            }
            return;
        }
        this.mMobileNetworkLayout.setVisibility(0);
        if (internetContent.mCurrentSatelliteState > 0) {
            this.mMobileTitleText.setText(R.string.satellite_network_title_text);
            this.mMobileDataToggle.setVisibility(4);
            this.mMobileToggleDivider.setVisibility(4);
            this.mMobileSummaryText.setText("");
            int i3 = internetContent.mCurrentSatelliteState;
            TextView textView = this.mMobileSummaryText;
            if (i3 == 2) {
                textView.setText(R.string.mobile_data_connection_active);
                this.mMobileSummaryText.setBreakStrategy(0);
                this.mMobileSummaryText.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
            Drawable drawable = context.getResources().getDrawable(internetContent.mCurrentSatelliteState > 1 ? R.drawable.ic_satellite_connected_2 : R.drawable.ic_satellite_not_connected);
            drawable.setTint(context.getColor(R.color.connected_network_primary_color));
            this.mSignalIcon.setImageDrawable(drawable);
            return;
        }
        Switch r6 = this.mMobileDataToggle;
        InternetDetailsContentController internetDetailsContentController = this.mInternetDetailsContentController;
        r6.setChecked(internetDetailsContentController.mIsMobileDataEnabled);
        this.mMobileTitleText.setText(internetDetailsContentController.getMobileNetworkTitle(this.mDefaultDataSubId));
        int i4 = internetContent.mActiveDataSubId;
        int i5 = internetContent.mActiveAutoSwitchNonDdsSubId;
        StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i4, "setMobileDataLayout(), activeDataSubId: ", ", mDefaultDataSubId:");
        sbM.append(this.mDefaultDataSubId);
        sbM.append(", autoSwitchNonDdsSubId: ");
        sbM.append(i5);
        Log.d("InternetDialog", sbM.toString());
        boolean z2 = i4 != -1 && i5 == -1;
        Executor executor = this.mBackgroundExecutor;
        InternetDialogDelegateLegacy$$ExternalSyntheticLambda1 internetDialogDelegateLegacy$$ExternalSyntheticLambda1 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda1();
        internetDialogDelegateLegacy$$ExternalSyntheticLambda1.f$0 = this;
        internetDialogDelegateLegacy$$ExternalSyntheticLambda1.f$1 = z2;
        internetDialogDelegateLegacy$$ExternalSyntheticLambda1.f$2 = i4;
        VarHandle.storeStoreFence();
        executor.execute(internetDialogDelegateLegacy$$ExternalSyntheticLambda1);
        this.mSignalIcon.setImageDrawable(internetContent.mDefaultSubSignalStrengthIcon);
        Switch r62 = this.mMobileDataToggle;
        boolean z3 = this.mCanConfigMobileData;
        r62.setVisibility(z3 ? 0 : 4);
        this.mMobileToggleDivider.setVisibility(z3 ? 0 : 4);
        this.mMobileToggleDivider.setBackgroundColor(context.getColor(z ? R.color.connected_network_primary_color : R.color.disconnected_network_primary_color));
        int i6 = i5 != -1 ? 0 : 8;
        int i7 = z ? R.style.TextAppearance_InternetDialog_Secondary_Active : R.style.TextAppearance_InternetDialog_Secondary;
        int i8 = R.style.TextAppearance_InternetDialog;
        if (i6 == 0) {
            ViewStub viewStub = (ViewStub) this.mDialogView.findViewById(R.id.secondary_mobile_network_stub);
            if (viewStub != null) {
                viewStub.inflate();
            }
            LinearLayout linearLayout2 = (LinearLayout) this.mDialogView.findViewById(R.id.secondary_mobile_network_layout);
            this.mSecondaryMobileNetworkLayout = linearLayout2;
            if (z3) {
                InternetDialogDelegateLegacy$$ExternalSyntheticLambda8 internetDialogDelegateLegacy$$ExternalSyntheticLambda8 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda8(i);
                internetDialogDelegateLegacy$$ExternalSyntheticLambda8.f$0 = this;
                VarHandle.storeStoreFence();
                linearLayout2.setOnClickListener(internetDialogDelegateLegacy$$ExternalSyntheticLambda8);
            }
            this.mSecondaryMobileNetworkLayout.setBackground(this.mBackgroundOn);
            TextView textView2 = (TextView) this.mDialogView.requireViewById(R.id.secondary_mobile_title);
            textView2.setText(internetDetailsContentController.getMobileNetworkTitle(i5));
            textView2.setTextAppearance(R.style.TextAppearance_InternetDialog_Active);
            TextView textView3 = (TextView) this.mDialogView.requireViewById(R.id.secondary_mobile_summary);
            Executor executor2 = this.mBackgroundExecutor;
            InternetDialogDelegateLegacy$$ExternalSyntheticLambda3 internetDialogDelegateLegacy$$ExternalSyntheticLambda3 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda3(i);
            internetDialogDelegateLegacy$$ExternalSyntheticLambda3.f$0 = this;
            internetDialogDelegateLegacy$$ExternalSyntheticLambda3.f$1 = i5;
            internetDialogDelegateLegacy$$ExternalSyntheticLambda3.f$2 = textView3;
            VarHandle.storeStoreFence();
            executor2.execute(internetDialogDelegateLegacy$$ExternalSyntheticLambda3);
            ImageView imageView = (ImageView) this.mDialogView.requireViewById(R.id.secondary_signal_icon);
            Executor executor3 = this.mBackgroundExecutor;
            InternetDialogDelegateLegacy$$ExternalSyntheticLambda3 internetDialogDelegateLegacy$$ExternalSyntheticLambda32 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda3(i2);
            internetDialogDelegateLegacy$$ExternalSyntheticLambda32.f$0 = this;
            internetDialogDelegateLegacy$$ExternalSyntheticLambda32.f$1 = i5;
            internetDialogDelegateLegacy$$ExternalSyntheticLambda32.f$2 = imageView;
            VarHandle.storeStoreFence();
            executor3.execute(internetDialogDelegateLegacy$$ExternalSyntheticLambda32);
            ImageView imageView2 = (ImageView) this.mDialogView.requireViewById(R.id.secondary_settings_icon);
            imageView2.setColorFilter(context.getColor(R.color.connected_network_primary_color));
            imageView2.setVisibility(z3 ? 0 : 4);
            this.mMobileNetworkLayout.setBackground(this.mBackgroundOff);
            this.mMobileTitleText.setTextAppearance(R.style.TextAppearance_InternetDialog);
            this.mMobileSummaryText.setTextAppearance(R.style.TextAppearance_InternetDialog_Secondary);
            this.mSignalIcon.setColorFilter(context.getColor(R.color.connected_network_secondary_color));
        } else {
            this.mMobileNetworkLayout.setBackground(z ? this.mBackgroundOn : this.mBackgroundOff);
            TextView textView4 = this.mMobileTitleText;
            if (z) {
                i8 = 2132018786;
            }
            textView4.setTextAppearance(i8);
            this.mMobileSummaryText.setTextAppearance(i7);
        }
        LinearLayout linearLayout3 = this.mSecondaryMobileNetworkLayout;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(i6);
        }
        boolean z4 = internetContent.mIsAirplaneModeEnabled;
        TextView textView5 = this.mAirplaneModeSummaryText;
        if (!z4) {
            textView5.setVisibility(8);
            return;
        }
        textView5.setVisibility(0);
        this.mAirplaneModeSummaryText.setText(context.getText(R.string.airplane_mode));
        this.mAirplaneModeSummaryText.setTextAppearance(i7);
    }

    private void setOnClickListener(SystemUIDialog systemUIDialog) {
        LinearLayout linearLayout = this.mMobileNetworkLayout;
        int i = 0;
        InternetDialogDelegateLegacy$$ExternalSyntheticLambda6 internetDialogDelegateLegacy$$ExternalSyntheticLambda6 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda6(i);
        internetDialogDelegateLegacy$$ExternalSyntheticLambda6.f$0 = this;
        internetDialogDelegateLegacy$$ExternalSyntheticLambda6.f$1 = systemUIDialog;
        VarHandle.storeStoreFence();
        linearLayout.setOnClickListener(internetDialogDelegateLegacy$$ExternalSyntheticLambda6);
        Switch r0 = this.mMobileDataToggle;
        int i2 = 1;
        InternetDialogDelegateLegacy$$ExternalSyntheticLambda6 internetDialogDelegateLegacy$$ExternalSyntheticLambda62 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda6(i2);
        internetDialogDelegateLegacy$$ExternalSyntheticLambda62.f$0 = this;
        internetDialogDelegateLegacy$$ExternalSyntheticLambda62.f$1 = systemUIDialog;
        VarHandle.storeStoreFence();
        r0.setOnClickListener(internetDialogDelegateLegacy$$ExternalSyntheticLambda62);
        LinearLayout linearLayout2 = this.mConnectedWifListLayout;
        InternetDialogDelegateLegacy$$ExternalSyntheticLambda8 internetDialogDelegateLegacy$$ExternalSyntheticLambda8 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda8(i);
        internetDialogDelegateLegacy$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        linearLayout2.setOnClickListener(internetDialogDelegateLegacy$$ExternalSyntheticLambda8);
        LinearLayout linearLayout3 = this.mSeeAllLayout;
        InternetDialogDelegateLegacy$$ExternalSyntheticLambda8 internetDialogDelegateLegacy$$ExternalSyntheticLambda82 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda8(5);
        internetDialogDelegateLegacy$$ExternalSyntheticLambda82.f$0 = this;
        VarHandle.storeStoreFence();
        linearLayout3.setOnClickListener(internetDialogDelegateLegacy$$ExternalSyntheticLambda82);
        Switch r02 = this.mWiFiToggle;
        InternetDialogDelegateLegacy$$ExternalSyntheticLambda8 internetDialogDelegateLegacy$$ExternalSyntheticLambda83 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda8(2);
        internetDialogDelegateLegacy$$ExternalSyntheticLambda83.f$0 = this;
        VarHandle.storeStoreFence();
        r02.setOnClickListener(internetDialogDelegateLegacy$$ExternalSyntheticLambda83);
        Button button = this.mDoneButton;
        InternetDialogDelegateLegacy$$ExternalSyntheticLambda11 internetDialogDelegateLegacy$$ExternalSyntheticLambda11 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda11(i);
        internetDialogDelegateLegacy$$ExternalSyntheticLambda11.f$0 = systemUIDialog;
        VarHandle.storeStoreFence();
        button.setOnClickListener(internetDialogDelegateLegacy$$ExternalSyntheticLambda11);
        Button button2 = this.mShareWifiButton;
        InternetDialogDelegateLegacy$$ExternalSyntheticLambda8 internetDialogDelegateLegacy$$ExternalSyntheticLambda84 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda8(i2);
        internetDialogDelegateLegacy$$ExternalSyntheticLambda84.f$0 = this;
        VarHandle.storeStoreFence();
        button2.setOnClickListener(internetDialogDelegateLegacy$$ExternalSyntheticLambda84);
        Button button3 = this.mAirplaneModeButton;
        InternetDialogDelegateLegacy$$ExternalSyntheticLambda8 internetDialogDelegateLegacy$$ExternalSyntheticLambda85 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda8(3);
        internetDialogDelegateLegacy$$ExternalSyntheticLambda85.f$0 = this;
        VarHandle.storeStoreFence();
        button3.setOnClickListener(internetDialogDelegateLegacy$$ExternalSyntheticLambda85);
    }

    private void setProgressBarVisible(boolean z) {
        if (this.mIsProgressBarVisible == z) {
            return;
        }
        this.mIsProgressBarVisible = z;
        this.mProgressBar.setVisibility(z ? 0 : 8);
        this.mProgressBar.setIndeterminate(z);
        this.mDivider.setVisibility(z ? 8 : 0);
        this.mInternetDialogSubTitle.setText(getSubtitleText());
    }

    private void setWifiEnable(boolean z) {
        InternetDetailsContentController internetDetailsContentController = this.mInternetDetailsContentController;
        if (internetDetailsContentController.isWifiEnabled() == z) {
            return;
        }
        internetDetailsContentController.setWifiEnabled(z);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void beforeCreate(Dialog dialog, Bundle bundle) {
        super.beforeCreate(dialog, bundle);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void beforeDismiss(Dialog dialog) {
        super.beforeDismiss(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public final SystemUIDialog createDialog() {
        SystemUIDialog systemUIDialogCreate = this.mSystemUIDialogFactory.create(this.mShadeDialogContextInteractor.getContext(), this);
        if (!this.mAboveStatusBar) {
            systemUIDialogCreate.getWindow().setType(2038);
        }
        SystemUIDialog systemUIDialog = this.mDialog;
        if (systemUIDialog != null) {
            systemUIDialog.dismiss();
        }
        this.mDialog = systemUIDialogCreate;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mLifecycleOwner = anonymousClass1;
        this.mLifecycleRegistry = new LifecycleRegistry(anonymousClass1);
        return systemUIDialogCreate;
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void dismissDialog() {
        if (DEBUG) {
            Log.d("InternetDialog", "dismissDialog");
        }
        this.mInternetDialogManager.destroyDialog();
        SystemUIDialog systemUIDialog = this.mDialog;
        if (systemUIDialog != null) {
            systemUIDialog.dismiss();
            this.mDialog = null;
        }
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean dispatchTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.dispatchTouchEvent(dialog, motionEvent);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ BackAnimationSpec getBackAnimationSpec(Function0 function0) {
        return super.getBackAnimationSpec(function0);
    }

    public CharSequence getDialogTitleText() {
        return this.mInternetDetailsContentController.getDialogTitleText();
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ int getHeight(Dialog dialog) {
        return super.getHeight(dialog);
    }

    public CharSequence getSubtitleText() {
        return this.mInternetDetailsContentController.getSubtitleText(this.mIsProgressBarVisible);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ int getWidth(Dialog dialog) {
        return super.getWidth(dialog);
    }

    public int getWifiListMaxCount() {
        int i = this.mEthernetLayout.getVisibility() == 0 ? 3 : 4;
        if (this.mMobileNetworkLayout.getVisibility() == 0) {
            i--;
        }
        int i2 = i <= 3 ? i : 3;
        return this.mConnectedWifListLayout.getVisibility() == 0 ? i2 - 1 : i2;
    }

    public void hideWifiViews() {
        setProgressBarVisible(false);
        this.mTurnWifiOnLayout.setVisibility(8);
        this.mConnectedWifListLayout.setVisibility(8);
        this.mWifiRecyclerView.setVisibility(8);
        this.mSeeAllLayout.setVisibility(8);
        this.mShareWifiButton.setVisibility(8);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onAccessPointsChanged(List list, WifiEntry wifiEntry, boolean z) {
        int visibility = this.mMobileNetworkLayout.getVisibility();
        boolean z2 = false;
        InternetDetailsContentController internetDetailsContentController = this.mInternetDetailsContentController;
        boolean z3 = visibility == 0 && internetDetailsContentController.isAirplaneModeEnabled();
        boolean zEquals = Objects.equals(wifiEntry, this.mConnectedWifiEntry);
        boolean z4 = !zEquals;
        if (!zEquals && wifiEntry != null && internetDetailsContentController.getConfiguratorQrCodeGeneratorIntentOrNull(wifiEntry) != null) {
            z2 = true;
        }
        InternetDialogDelegateLegacy$$ExternalSyntheticLambda5 internetDialogDelegateLegacy$$ExternalSyntheticLambda5 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda5();
        internetDialogDelegateLegacy$$ExternalSyntheticLambda5.f$0 = this;
        internetDialogDelegateLegacy$$ExternalSyntheticLambda5.f$1 = wifiEntry;
        internetDialogDelegateLegacy$$ExternalSyntheticLambda5.f$2 = list;
        internetDialogDelegateLegacy$$ExternalSyntheticLambda5.f$3 = z;
        internetDialogDelegateLegacy$$ExternalSyntheticLambda5.f$4 = z3;
        internetDialogDelegateLegacy$$ExternalSyntheticLambda5.f$5 = z4;
        internetDialogDelegateLegacy$$ExternalSyntheticLambda5.f$6 = z2;
        VarHandle.storeStoreFence();
        this.mHandler.post(internetDialogDelegateLegacy$$ExternalSyntheticLambda5);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onCapabilitiesChanged() {
        updateDialog(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onCarrierNetworkChange() {
        updateDialog(true);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onConfigurationChanged(Dialog dialog, Configuration configuration) {
        super.onConfigurationChanged(dialog, configuration);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public final void onCreate(Dialog dialog, Bundle bundle) {
        SystemUIDialog systemUIDialog = (SystemUIDialog) dialog;
        if (DEBUG) {
            Log.d("InternetDialog", "onCreate");
        }
        Context context = systemUIDialog.getContext();
        this.mUiEventLogger.log(InternetDialogEvent.INTERNET_DIALOG_SHOW);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.internet_connectivity_dialog, (ViewGroup) null);
        this.mDialogView = viewInflate;
        viewInflate.setAccessibilityPaneTitle(context.getText(R.string.accessibility_desc_quick_settings));
        Window window = systemUIDialog.getWindow();
        window.setContentView(this.mDialogView);
        window.setWindowAnimations(R.style.Animation_InternetDialog);
        this.mWifiNetworkHeight = context.getResources().getDimensionPixelSize(R.dimen.internet_dialog_wifi_network_height);
        this.mLifecycleRegistry.setCurrentState(Lifecycle.State.CREATED);
        MutableLiveData mutableLiveData = this.mDataInternetContent;
        LifecycleOwner lifecycleOwner = this.mLifecycleOwner;
        InternetDialogDelegateLegacy$$ExternalSyntheticLambda14 internetDialogDelegateLegacy$$ExternalSyntheticLambda14 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda14();
        internetDialogDelegateLegacy$$ExternalSyntheticLambda14.f$0 = this;
        VarHandle.storeStoreFence();
        mutableLiveData.observe(lifecycleOwner, internetDialogDelegateLegacy$$ExternalSyntheticLambda14);
        this.mInternetDialogTitle = (TextView) this.mDialogView.requireViewById(R.id.internet_dialog_title);
        this.mInternetDialogSubTitle = (TextView) this.mDialogView.requireViewById(R.id.internet_dialog_subtitle);
        this.mDivider = this.mDialogView.requireViewById(R.id.divider);
        this.mProgressBar = (ProgressBar) this.mDialogView.requireViewById(R.id.wifi_searching_progress);
        this.mEthernetLayout = (LinearLayout) this.mDialogView.requireViewById(R.id.ethernet_layout);
        this.mMobileNetworkLayout = (LinearLayout) this.mDialogView.requireViewById(R.id.mobile_network_layout);
        this.mTurnWifiOnLayout = (LinearLayout) this.mDialogView.requireViewById(R.id.turn_on_wifi_layout);
        this.mWifiToggleTitleText = (TextView) this.mDialogView.requireViewById(R.id.wifi_toggle_title);
        this.mWifiScanNotifyLayout = (LinearLayout) this.mDialogView.requireViewById(R.id.wifi_scan_notify_layout);
        this.mWifiScanNotifyText = (TextView) this.mDialogView.requireViewById(R.id.wifi_scan_notify_text);
        this.mConnectedWifListLayout = (LinearLayout) this.mDialogView.requireViewById(R.id.wifi_connected_layout);
        this.mConnectedWifiIcon = (ImageView) this.mDialogView.requireViewById(R.id.wifi_connected_icon);
        this.mConnectedWifiTitleText = (TextView) this.mDialogView.requireViewById(R.id.wifi_connected_title);
        this.mConnectedWifiSummaryText = (TextView) this.mDialogView.requireViewById(R.id.wifi_connected_summary);
        this.mWifiSettingsIcon = (ImageView) this.mDialogView.requireViewById(R.id.wifi_settings_icon);
        this.mWifiRecyclerView = (RecyclerView) this.mDialogView.requireViewById(R.id.wifi_list_layout);
        this.mSeeAllLayout = (LinearLayout) this.mDialogView.requireViewById(R.id.see_all_layout);
        this.mDoneButton = (Button) this.mDialogView.requireViewById(R.id.done_button);
        this.mShareWifiButton = (Button) this.mDialogView.requireViewById(R.id.share_wifi_button);
        this.mAirplaneModeButton = (Button) this.mDialogView.requireViewById(R.id.apm_button);
        this.mSignalIcon = (ImageView) this.mDialogView.requireViewById(R.id.signal_icon);
        this.mMobileTitleText = (TextView) this.mDialogView.requireViewById(R.id.mobile_title);
        this.mMobileSummaryText = (TextView) this.mDialogView.requireViewById(R.id.mobile_summary);
        this.mAirplaneModeSummaryText = (TextView) this.mDialogView.requireViewById(R.id.airplane_mode_summary);
        this.mMobileToggleDivider = this.mDialogView.requireViewById(R.id.mobile_toggle_divider);
        this.mMobileDataToggle = (Switch) this.mDialogView.requireViewById(R.id.mobile_toggle);
        this.mWiFiToggle = (Switch) this.mDialogView.requireViewById(R.id.wifi_toggle);
        this.mBackgroundOn = context.getDrawable(R.drawable.settingslib_switch_bar_bg_on);
        this.mInternetDialogTitle.setText(getDialogTitleText());
        this.mInternetDialogTitle.setGravity(8388627);
        this.mBackgroundOff = context.getDrawable(R.drawable.internet_dialog_selected_effect);
        setOnClickListener(systemUIDialog);
        this.mTurnWifiOnLayout.setBackground(null);
        this.mAirplaneModeButton.setVisibility(this.mInternetDetailsContentController.isAirplaneModeEnabled() ? 0 : 8);
        this.mWifiRecyclerView.setLayoutManager(new LinearLayoutManager(context));
        this.mWifiRecyclerView.setAdapter(this.mAdapter);
        updateDialogUI(getWifiNetworkContent());
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onDataConnectionStateChanged() {
        updateDialog(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onDisplayInfoChanged$1() {
        updateDialog(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onLost() {
        updateDialog(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onRefreshCarrierInfo() {
        updateDialog(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onSatelliteModemStateChanged() {
        updateDialog(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onServiceStateChanged() {
        updateDialog(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onSignalStrengthsChanged() {
        updateDialog(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onSimStateChanged() {
        updateDialog(true);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public final void onStart(Dialog dialog) {
        if (DEBUG) {
            Log.d("InternetDialog", "onStart");
        }
        this.mLifecycleRegistry.setCurrentState(Lifecycle.State.RESUMED);
        this.mInternetDetailsContentController.onStart(this, this.mCanConfigWifi, this.mCoroutineScope);
        if (this.mCanConfigWifi) {
            return;
        }
        hideWifiViews();
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public final void onStop(Dialog dialog) {
        if (DEBUG) {
            Log.d("InternetDialog", "onStop");
        }
        this.mLifecycleRegistry.setCurrentState(Lifecycle.State.DESTROYED);
        this.mMobileNetworkLayout.setOnClickListener(null);
        this.mConnectedWifListLayout.setOnClickListener(null);
        LinearLayout linearLayout = this.mSecondaryMobileNetworkLayout;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(null);
        }
        this.mSeeAllLayout.setOnClickListener(null);
        this.mWiFiToggle.setOnCheckedChangeListener(null);
        this.mDoneButton.setOnClickListener(null);
        this.mShareWifiButton.setOnClickListener(null);
        this.mAirplaneModeButton.setOnClickListener(null);
        boolean z = InternetDetailsContentController.DEBUG;
        InternetDetailsContentController internetDetailsContentController = this.mInternetDetailsContentController;
        if (z) {
            internetDetailsContentController.getClass();
            Log.d("InternetDetailsContentController", "onStop");
        }
        internetDetailsContentController.mBroadcastDispatcher.unregisterReceiver(internetDetailsContentController.mConnectionStateReceiver);
        for (TelephonyManager telephonyManager : internetDetailsContentController.mSubIdTelephonyManagerMap.values()) {
            TelephonyCallback telephonyCallback = internetDetailsContentController.mSubIdTelephonyCallbackMap.get(Integer.valueOf(telephonyManager.getSubscriptionId()));
            if (telephonyCallback != null) {
                telephonyManager.unregisterTelephonyCallback(telephonyCallback);
            } else if (z) {
                Log.e("InternetDetailsContentController", "Unexpected null telephony call back for Sub " + telephonyManager.getSubscriptionId());
            }
        }
        internetDetailsContentController.mSubIdTelephonyManagerMap.clear();
        internetDetailsContentController.mSubIdTelephonyCallbackMap.clear();
        internetDetailsContentController.mSubIdTelephonyDisplayInfoMap.clear();
        internetDetailsContentController.mSubscriptionManager.removeOnSubscriptionsChangedListener(internetDetailsContentController.mOnSubscriptionsChangedListener);
        ((AccessPointControllerImpl) internetDetailsContentController.mAccessPointController).removeAccessPointCallback(internetDetailsContentController);
        internetDetailsContentController.mKeyguardUpdateMonitor.removeCallback(internetDetailsContentController.mKeyguardUpdateCallback);
        internetDetailsContentController.mConnectivityManager.unregisterNetworkCallback(internetDetailsContentController.mConnectivityManagerNetworkCallback);
        InternetDetailsContentController.ConnectedWifiInternetMonitor connectedWifiInternetMonitor = internetDetailsContentController.mConnectedWifiInternetMonitor;
        WifiEntry wifiEntry = connectedWifiInternetMonitor.mWifiEntry;
        if (wifiEntry != null) {
            wifiEntry.setListener(null);
            connectedWifiInternetMonitor.mWifiEntry = null;
        }
        internetDetailsContentController.mCallback = null;
        SatelliteManager satelliteManager = internetDetailsContentController.mSatelliteManager;
        if (satelliteManager != null) {
            try {
                satelliteManager.unregisterForModemStateChanged(internetDetailsContentController.mSatelliteModemStateCallback);
            } catch (IllegalStateException e) {
                Log.w("InternetDetailsContentController", "Unable to unregister callback for modem state changes : " + e);
            }
        }
        this.mInternetDialogManager.destroyDialog();
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onSubscriptionsChanged(int i) {
        this.mDefaultDataSubId = i;
        updateDialog(true);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean onTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.onTouchEvent(dialog, motionEvent);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onUserMobileDataStateChanged() {
        updateDialog(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onWifiScan(boolean z) {
        setProgressBarVisible(z);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public final void onWindowFocusChanged(Dialog dialog, boolean z) {
        SystemUIDialog systemUIDialog = (SystemUIDialog) dialog;
        AlertDialog alertDialog = this.mAlertDialog;
        if (alertDialog == null || alertDialog.isShowing() || z || !systemUIDialog.isShowing()) {
            return;
        }
        systemUIDialog.dismiss();
    }

    public final void updateDialog(boolean z) {
        Executor executor = this.mBackgroundExecutor;
        InternetDialogDelegateLegacy$$ExternalSyntheticLambda0 internetDialogDelegateLegacy$$ExternalSyntheticLambda0 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda0();
        internetDialogDelegateLegacy$$ExternalSyntheticLambda0.f$0 = this;
        internetDialogDelegateLegacy$$ExternalSyntheticLambda0.f$1 = z;
        VarHandle.storeStoreFence();
        executor.execute(internetDialogDelegateLegacy$$ExternalSyntheticLambda0);
    }

    public final void updateDialogUI(InternetContent internetContent) {
        if (DEBUG) {
            Log.d("InternetDialog", "updateDialog ");
        }
        this.mInternetDialogTitle.setText(internetContent.mInternetDialogTitleString);
        this.mInternetDialogSubTitle.setText(internetContent.mInternetDialogSubTitle);
        if (!internetContent.mIsWifiEnabled) {
            setProgressBarVisible(false);
        }
        this.mAirplaneModeButton.setVisibility(internetContent.mIsAirplaneModeEnabled ? 0 : 8);
        this.mEthernetLayout.setVisibility(internetContent.mHasEthernet ? 0 : 8);
        setMobileDataLayout(internetContent);
        if (this.mCanConfigWifi) {
            boolean zIsChecked = this.mWiFiToggle.isChecked();
            boolean z = internetContent.mIsWifiEnabled;
            if (zIsChecked != z) {
                this.mWiFiToggle.setChecked(z);
            }
            if (internetContent.mIsDeviceLocked) {
                this.mWifiToggleTitleText.setTextAppearance(this.mConnectedWifiEntry != null ? R.style.TextAppearance_InternetDialog_Active : R.style.TextAppearance_InternetDialog);
            }
            Drawable drawable = null;
            this.mTurnWifiOnLayout.setBackground((!internetContent.mIsDeviceLocked || this.mConnectedWifiEntry == null) ? null : this.mBackgroundOn);
            if (!this.mCanChangeWifiState && this.mWiFiToggle.isEnabled()) {
                this.mWiFiToggle.setEnabled(false);
                this.mWifiToggleTitleText.setEnabled(false);
                TextView textView = (TextView) this.mDialogView.requireViewById(R.id.wifi_toggle_summary);
                textView.setEnabled(false);
                textView.setVisibility(0);
            }
            SystemUIDialog systemUIDialog = this.mDialog;
            InternetDetailsContentController internetDetailsContentController = this.mInternetDetailsContentController;
            if (systemUIDialog == null || !internetContent.mIsWifiEnabled || this.mConnectedWifiEntry == null || internetContent.mIsDeviceLocked) {
                this.mConnectedWifListLayout.setVisibility(8);
                this.mShareWifiButton.setVisibility(8);
            } else {
                this.mConnectedWifListLayout.setVisibility(0);
                this.mConnectedWifiTitleText.setText(this.mConnectedWifiEntry.getTitle());
                this.mConnectedWifiSummaryText.setText(this.mConnectedWifiEntry.getSummary(false));
                ImageView imageView = this.mConnectedWifiIcon;
                Drawable wifiDrawable = internetDetailsContentController.getWifiDrawable(this.mConnectedWifiEntry);
                if (wifiDrawable != null) {
                    wifiDrawable.setTint(internetDetailsContentController.mContext.getColor(R.color.connected_network_primary_color));
                    drawable = wifiDrawable;
                }
                imageView.setImageDrawable(drawable);
                this.mWifiSettingsIcon.setColorFilter(this.mDialog.getContext().getColor(R.color.connected_network_primary_color));
                LinearLayout linearLayout = this.mSecondaryMobileNetworkLayout;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
            }
            int i = 1;
            if (!internetContent.mIsWifiEnabled || internetContent.mIsDeviceLocked) {
                this.mWifiRecyclerView.setVisibility(8);
                this.mSeeAllLayout.setVisibility(8);
            } else {
                int wifiListMaxCount = getWifiListMaxCount();
                if (this.mAdapter.getItemCount() > wifiListMaxCount) {
                    this.mHasMoreWifiEntries = true;
                }
                this.mAdapter.setMaxEntriesCount(wifiListMaxCount);
                int i2 = this.mWifiNetworkHeight * wifiListMaxCount;
                if (this.mWifiRecyclerView.getMinimumHeight() != i2) {
                    this.mWifiRecyclerView.setMinimumHeight(i2);
                }
                this.mWifiRecyclerView.setVisibility(0);
                this.mSeeAllLayout.setVisibility(this.mHasMoreWifiEntries ? 0 : 4);
            }
            if (this.mDialog == null || internetContent.mIsWifiEnabled || !internetContent.mIsWifiScanEnabled || internetContent.mIsDeviceLocked) {
                this.mWifiScanNotifyLayout.setVisibility(8);
                return;
            }
            if (TextUtils.isEmpty(this.mWifiScanNotifyText.getText())) {
                Objects.requireNonNull(internetDetailsContentController);
                InternetDialogDelegateLegacy$$ExternalSyntheticLambda11 internetDialogDelegateLegacy$$ExternalSyntheticLambda11 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda11(i);
                internetDialogDelegateLegacy$$ExternalSyntheticLambda11.f$0 = internetDetailsContentController;
                VarHandle.storeStoreFence();
                this.mWifiScanNotifyText.setText(AnnotationLinkSpan.linkify(this.mDialog.getContext().getText(R.string.wifi_scan_notify_message), new AnnotationLinkSpan.LinkInfo(internetDialogDelegateLegacy$$ExternalSyntheticLambda11)));
                this.mWifiScanNotifyText.setMovementMethod(LinkMovementMethod.getInstance());
            }
            this.mWifiScanNotifyLayout.setVisibility(0);
        }
    }
}
