package com.android.systemui.qs.tiles.dialog;

import android.app.AlertDialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.text.Html;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewKt$$ExternalSyntheticBUOutline0;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.internal.logging.UiEventLogger;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.settingslib.satellite.SatelliteDialogUtils;
import com.android.settingslib.wifi.WifiEnterpriseRestrictionUtils;
import com.android.systemui.Prefs;
import com.android.systemui.R;
import com.android.systemui.accessibility.floatingmenu.AnnotationLinkSpan;
import com.android.systemui.biometrics.ui.PromptIconState$$ExternalSyntheticOutline0;
import com.android.systemui.controls.management.StructureAdapter$StructureHolder$$ExternalSyntheticOutline0;
import com.android.systemui.qs.tiles.dialog.InternetDetailsContentController;
import com.android.systemui.qs.tiles.dialog.InternetDetailsContentManager$updateMobileUI$1;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.LocationControllerImpl;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.util.ListenerSet;
import com.android.wifitrackerlib.WifiEntry;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class InternetDetailsContentManager {
    public static final String CAN_CONFIG_MOBILE_DATA = "can_config_mobile_data";
    public static final String CAN_CONFIG_WIFI = "can_config_wifi";
    public static final String IS_IN_DIALOG = "is_in_dialog";
    public InternetAdapter adapter;
    private LinearLayout addNetworkButton;
    public View airplaneModeButton;
    public TextView airplaneModeSummaryTextView;
    private AlertDialog alertDialog;
    private final Executor backgroundExecutor;
    public boolean canChangeWifiState;
    public final boolean canConfigMobileData;
    public final boolean canConfigWifi;
    private Job clickJob;
    private LinearLayout connectedMobileLayout;
    private WifiEntry connectedWifiEntry;
    public ImageView connectedWifiIcon;
    public LinearLayout connectedWifiListLayout;
    public TextView connectedWifiSummaryTextView;
    public TextView connectedWifiTitleTextView;
    public View contentView;
    public Context context;
    public CoroutineScope coroutineScope;
    public int defaultDataSubId;
    private SystemUIDialog dialog;
    private View doneButton;
    private Drawable entryBackgroundActive;
    private Drawable entryBackgroundEnd;
    private Drawable entryBackgroundInactive;
    private Drawable entryBackgroundMiddle;
    private Drawable entryBackgroundStart;
    public LinearLayout ethernetLayout;
    private final Handler handler;
    public boolean hasMoreWifiEntries;
    public boolean hasSeeAllClicked;
    private final InternetDetailsContentController.InternetDialogCallback internetDetailsCallback;
    private final InternetDetailsContentController internetDetailsContentController;
    private TextView internetDialogSubTitle;
    private TextView internetDialogTitle;
    public boolean isProgressBarAnimating;
    private final KeyguardStateController keyguard;
    private LifecycleOwner lifecycleOwner;
    public LifecycleRegistry lifecycleRegistry;
    public CompoundButton mobileDataToggle;
    public LinearLayout mobileNetworkLayout;
    public TextView mobileSummaryTextView;
    public TextView mobileTitleTextView;
    private View mobileToggleDivider;
    public ProgressBar progressBar;
    private LinearLayout secondaryMobileNetworkLayout;
    public LinearLayout seeAllLayout;
    public View shareWifiButton;
    public ImageView signalIcon;
    private LinearLayout turnMobileOnLayout;
    public LinearLayout turnWifiOnLayout;
    private final UiEventLogger uiEventLogger;
    private final UserRepository userRepository;
    public ConstraintLayout wifiButtonsContainer;
    public int wifiEntriesCount;
    public int wifiNetworkHeight;
    public RecyclerView wifiRecyclerView;
    public LinearLayout wifiScanNotifyLayout;
    public TextView wifiScanNotifyTextView;
    public CompoundButton wifiToggle;
    public TextView wifiToggleTitleTextView;
    public static final Companion Companion = new Companion();
    private static final String TAG = "InternetDetailsContent";
    public static final boolean DEBUG = Log.isLoggable(TAG, 3);
    private final MutableLiveData internetContentData = new MutableLiveData();
    private final MutableState title$delegate = SnapshotStateKt.mutableStateOf("", SnapshotStateKt.structuralEqualityPolicy());
    private final MutableState subTitle$delegate = SnapshotStateKt.mutableStateOf("", SnapshotStateKt.structuralEqualityPolicy());
    private final ListenerSet listeners = new ListenerSet();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        InternetDetailsContentManager create(boolean z, boolean z2, boolean z3);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class InternetDetailsEvent implements UiEventLogger.UiEventEnum {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ InternetDetailsEvent[] $VALUES;
        public static final InternetDetailsEvent SHARE_WIFI_QS_BUTTON_CLICKED;
        private final int id;

        static {
            InternetDetailsEvent internetDetailsEvent = new InternetDetailsEvent("INTERNET_DETAILS_VISIBLE", 0, 2071);
            InternetDetailsEvent internetDetailsEvent2 = new InternetDetailsEvent("SHARE_WIFI_QS_BUTTON_CLICKED", 1, 1462);
            SHARE_WIFI_QS_BUTTON_CLICKED = internetDetailsEvent2;
            InternetDetailsEvent[] internetDetailsEventArr = {internetDetailsEvent, internetDetailsEvent2};
            $VALUES = internetDetailsEventArr;
            $ENTRIES = EnumEntriesKt.enumEntries(internetDetailsEventArr);
        }

        public InternetDetailsEvent(String str, int i, int i2) {
            this.id = i2;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static InternetDetailsEvent valueOf(String str) {
            return (InternetDetailsEvent) Enum.valueOf(InternetDetailsEvent.class, str);
        }

        public static InternetDetailsEvent[] values() {
            return (InternetDetailsEvent[]) $VALUES.clone();
        }

        public int getId() {
            return this.id;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Listener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.dialog.InternetDetailsContentManager$setButtonAccessibilityRole$1, reason: invalid class name */
    public final class AnonymousClass1 extends AccessibilityDelegateCompat {
        @Override // androidx.core.view.AccessibilityDelegateCompat
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.setClassName("android.widget.Button");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.dialog.InternetDetailsContentManager$setNonDDSActive$5, reason: invalid class name */
    public final class AnonymousClass5 implements Runnable {
        public /* synthetic */ int $autoSwitchNonDdsSubId;
        public /* synthetic */ ImageView $secondarySignalIcon;
        public /* synthetic */ InternetDetailsContentManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            Drawable drawableAccess$getSignalStrengthDrawable = InternetDetailsContentManager.access$getSignalStrengthDrawable(this.this$0, this.$autoSwitchNonDdsSubId);
            Handler handler = this.this$0.handler;
            ImageView imageView = this.$secondarySignalIcon;
            InternetDetailsContentManager$updateMobileUI$1.AnonymousClass1 anonymousClass1 = new InternetDetailsContentManager$updateMobileUI$1.AnonymousClass1(1);
            anonymousClass1.this$0 = imageView;
            anonymousClass1.$drawable = drawableAccess$getSignalStrengthDrawable;
            VarHandle.storeStoreFence();
            handler.post(anonymousClass1);
        }
    }

    /* renamed from: $r8$lambda$-kL1e9un-m9yHzqXLwpqc29ZcVs, reason: not valid java name */
    public static Unit m6529$r8$lambda$kL1e9unm9yHzqXLwpqc29ZcVs(InternetDetailsContentManager internetDetailsContentManager, boolean z, boolean z2) {
        if (z2) {
            internetDetailsContentManager.setWifiEnabled(z);
        } else {
            CompoundButton compoundButton = internetDetailsContentManager.wifiToggle;
            if (compoundButton == null) {
                compoundButton = null;
            }
            compoundButton.setChecked(!z);
        }
        return Unit.INSTANCE;
    }

    public InternetDetailsContentManager(InternetDetailsContentController internetDetailsContentController, boolean z, boolean z2, boolean z3, UiEventLogger uiEventLogger, Handler handler, Executor executor, KeyguardStateController keyguardStateController, UserRepository userRepository) {
        this.internetDetailsContentController = internetDetailsContentController;
        this.canConfigMobileData = z;
        this.canConfigWifi = z2;
        this.uiEventLogger = uiEventLogger;
        this.handler = handler;
        this.backgroundExecutor = executor;
        this.keyguard = keyguardStateController;
        this.userRepository = userRepository;
        this.defaultDataSubId = internetDetailsContentController.getDefaultDataSubscriptionId();
        InternetDetailsContentManager$internetDetailsCallback$1 internetDetailsContentManager$internetDetailsCallback$1 = new InternetDetailsContentManager$internetDetailsCallback$1();
        internetDetailsContentManager$internetDetailsCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.internetDetailsCallback = internetDetailsContentManager$internetDetailsCallback$1;
    }

    public static final InternetContent access$getInternetContent(InternetDetailsContentManager internetDetailsContentManager, boolean z) {
        WifiManager wifiManager;
        boolean z2 = false;
        boolean zActiveNetworkIsCellular = z ? internetDetailsContentManager.internetDetailsContentController.activeNetworkIsCellular() : false;
        boolean zIsCarrierNetworkActive = z ? internetDetailsContentManager.internetDetailsContentController.isCarrierNetworkActive() : false;
        boolean zIsAirplaneModeEnabled = internetDetailsContentManager.internetDetailsContentController.isAirplaneModeEnabled();
        InternetDetailsContentController internetDetailsContentController = internetDetailsContentManager.internetDetailsContentController;
        boolean z3 = internetDetailsContentController.mHasEthernet;
        boolean zIsWifiEnabled = internetDetailsContentController.isWifiEnabled();
        InternetDetailsContentController internetDetailsContentController2 = internetDetailsContentManager.internetDetailsContentController;
        boolean z4 = (internetDetailsContentController2.isAirplaneModeEnabled() || internetDetailsContentController2.mTelephonyManager == null) ? false : internetDetailsContentController2.mHasActiveSubIdOnDds;
        boolean zIsDeviceLocked = internetDetailsContentManager.internetDetailsContentController.isDeviceLocked();
        InternetDetailsContentController internetDetailsContentController3 = internetDetailsContentManager.internetDetailsContentController;
        if (((LocationControllerImpl) internetDetailsContentController3.mLocationController).isLocationEnabled() && (wifiManager = internetDetailsContentController3.mWifiManager) != null && wifiManager.isScanAlwaysAvailable()) {
            z2 = true;
        }
        return new InternetContent(zIsAirplaneModeEnabled, z3, z, zActiveNetworkIsCellular, zIsCarrierNetworkActive, zIsWifiEnabled, z4, zIsDeviceLocked, z2, internetDetailsContentManager.internetDetailsContentController.isHeadlessSystemUser(), internetDetailsContentManager.hasSeeAllClicked, internetDetailsContentManager.internetDetailsContentController.getActiveAutoSwitchNonDdsSubId(), internetDetailsContentManager.internetDetailsContentController.getActiveDataSubId(), internetDetailsContentManager.internetDetailsContentController.getCurrentSatelliteState(), internetDetailsContentManager.internetDetailsContentController.getSignalStrengthDrawable$1(internetDetailsContentManager.defaultDataSubId));
    }

    public static final Drawable access$getSignalStrengthDrawable(InternetDetailsContentManager internetDetailsContentManager, int i) {
        return internetDetailsContentManager.internetDetailsContentController.getSignalStrengthDrawable$1(i);
    }

    public static final void access$handleWifiToggleClicked(InternetDetailsContentManager internetDetailsContentManager, boolean z) {
        Job job = internetDetailsContentManager.clickJob;
        if (job == null || job.isCompleted()) {
            View view = internetDetailsContentManager.contentView;
            if (view == null) {
                view = null;
            }
            Context context = view.getContext();
            CoroutineScope coroutineScope = internetDetailsContentManager.coroutineScope;
            CoroutineScope coroutineScope2 = coroutineScope != null ? coroutineScope : null;
            InternetDetailsContentManager$$ExternalSyntheticLambda0 internetDetailsContentManager$$ExternalSyntheticLambda0 = new InternetDetailsContentManager$$ExternalSyntheticLambda0();
            internetDetailsContentManager$$ExternalSyntheticLambda0.f$0 = internetDetailsContentManager;
            internetDetailsContentManager$$ExternalSyntheticLambda0.f$1 = z;
            VarHandle.storeStoreFence();
            internetDetailsContentManager.clickJob = SatelliteDialogUtils.mayStartSatelliteWarningDialog(context, coroutineScope2, 0, internetDetailsContentManager$$ExternalSyntheticLambda0);
        }
    }

    public static final void access$onClickConnectedWifi(InternetDetailsContentManager internetDetailsContentManager, View view) {
        WifiEntry wifiEntry = internetDetailsContentManager.connectedWifiEntry;
        if (wifiEntry == null) {
            return;
        }
        internetDetailsContentManager.internetDetailsContentController.launchWifiDetailsSetting(view, wifiEntry.getKey());
    }

    public static final void access$onClickSeeMoreButton(InternetDetailsContentManager internetDetailsContentManager, View view) {
        InternetDetailsContentController internetDetailsContentController = internetDetailsContentManager.internetDetailsContentController;
        internetDetailsContentController.startActivity(internetDetailsContentController.getSettingsIntent(), view);
    }

    public static final boolean access$shouldShowMobileDialog(InternetDetailsContentManager internetDetailsContentManager) {
        Context context = internetDetailsContentManager.context;
        if (context == null) {
            context = null;
        }
        return internetDetailsContentManager.internetDetailsContentController.mIsMobileDataEnabled && !Prefs.getBoolean(context, "QsHasTurnedOffMobileData", false);
    }

    public static final void access$showTurnOffAutoDataSwitchDialog(InternetDetailsContentManager internetDetailsContentManager, int i) {
        CharSequence mobileNetworkTitle = internetDetailsContentManager.internetDetailsContentController.getMobileNetworkTitle(internetDetailsContentManager.defaultDataSubId);
        if (TextUtils.isEmpty(mobileNetworkTitle)) {
            mobileNetworkTitle = internetDetailsContentManager.getDefaultCarrierName();
        }
        Context context = internetDetailsContentManager.context;
        if (context == null) {
            context = null;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        Context context2 = internetDetailsContentManager.context;
        if (context2 == null) {
            context2 = null;
        }
        AlertDialog.Builder negativeButton = builder.setTitle(context2.getString(R.string.auto_data_switch_disable_title, mobileNetworkTitle)).setMessage(R.string.auto_data_switch_disable_message).setNegativeButton(R.string.auto_data_switch_dialog_negative_button, InternetDetailsContentManager$showTurnOffAutoDataSwitchDialog$1.INSTANCE);
        InternetDetailsContentManager$showTurnOffAutoDataSwitchDialog$2 internetDetailsContentManager$showTurnOffAutoDataSwitchDialog$2 = new InternetDetailsContentManager$showTurnOffAutoDataSwitchDialog$2();
        internetDetailsContentManager$showTurnOffAutoDataSwitchDialog$2.this$0 = internetDetailsContentManager;
        internetDetailsContentManager$showTurnOffAutoDataSwitchDialog$2.$subId = i;
        VarHandle.storeStoreFence();
        AlertDialog alertDialogCreate = negativeButton.setPositiveButton(R.string.auto_data_switch_dialog_positive_button, internetDetailsContentManager$showTurnOffAutoDataSwitchDialog$2).create();
        internetDetailsContentManager.alertDialog = alertDialogCreate;
        alertDialogCreate.getClass();
        Window window = alertDialogCreate.getWindow();
        if (window != null) {
            window.setType(2009);
        }
        SystemUIDialog.setShowForAllUsers(internetDetailsContentManager.alertDialog, true);
        SystemUIDialog.registerDismissListener(internetDetailsContentManager.alertDialog, null);
        SystemUIDialog.setWindowOnTop(internetDetailsContentManager.alertDialog, ((KeyguardStateControllerImpl) internetDetailsContentManager.keyguard).mShowing);
        AlertDialog alertDialog = internetDetailsContentManager.alertDialog;
        alertDialog.getClass();
        alertDialog.show();
    }

    public static final void access$showTurnOffMobileDialog(InternetDetailsContentManager internetDetailsContentManager) {
        CharSequence mobileNetworkTitle = internetDetailsContentManager.internetDetailsContentController.getMobileNetworkTitle(internetDetailsContentManager.defaultDataSubId);
        boolean zIsVoiceStateInService = internetDetailsContentManager.internetDetailsContentController.isVoiceStateInService(internetDetailsContentManager.defaultDataSubId);
        if (TextUtils.isEmpty(mobileNetworkTitle) || !zIsVoiceStateInService) {
            mobileNetworkTitle = internetDetailsContentManager.getDefaultCarrierName();
        }
        Context context = internetDetailsContentManager.context;
        if (context == null) {
            context = null;
        }
        AlertDialog.Builder title = new AlertDialog.Builder(context).setTitle(R.string.mobile_data_disable_title);
        Context context2 = internetDetailsContentManager.context;
        if (context2 == null) {
            context2 = null;
        }
        AlertDialog.Builder negativeButton = title.setMessage(context2.getString(R.string.mobile_data_disable_message, mobileNetworkTitle)).setNegativeButton(android.R.string.cancel, InternetDetailsContentManager$showTurnOffMobileDialog$1.INSTANCE);
        InternetDetailsContentManager$showTurnOffMobileDialog$2 internetDetailsContentManager$showTurnOffMobileDialog$2 = new InternetDetailsContentManager$showTurnOffMobileDialog$2();
        internetDetailsContentManager$showTurnOffMobileDialog$2.this$0 = internetDetailsContentManager;
        VarHandle.storeStoreFence();
        AlertDialog alertDialogCreate = negativeButton.setPositiveButton(android.R.string.app_streaming_blocked_message_for_permission_request, internetDetailsContentManager$showTurnOffMobileDialog$2).create();
        internetDetailsContentManager.alertDialog = alertDialogCreate;
        alertDialogCreate.getClass();
        Window window = alertDialogCreate.getWindow();
        if (window != null) {
            window.setType(2009);
        }
        SystemUIDialog.setShowForAllUsers(internetDetailsContentManager.alertDialog, true);
        SystemUIDialog.registerDismissListener(internetDetailsContentManager.alertDialog, null);
        SystemUIDialog.setWindowOnTop(internetDetailsContentManager.alertDialog, ((KeyguardStateControllerImpl) internetDetailsContentManager.keyguard).mShowing);
        AlertDialog alertDialog = internetDetailsContentManager.alertDialog;
        alertDialog.getClass();
        alertDialog.show();
    }

    public static /* synthetic */ void getAdapter$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
    }

    public static /* synthetic */ void getConnectedWifiEntry$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
    }

    private final String getDefaultCarrierName() {
        Context context = this.context;
        if (context == null) {
            context = null;
        }
        return context.getString(R.string.mobile_data_disable_message_default_carrier);
    }

    public static /* synthetic */ void getHasMoreWifiEntries$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
    }

    public static /* synthetic */ void getHasSeeAllClicked$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
    }

    public static /* synthetic */ void getInternetContentData$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
    }

    public static /* synthetic */ void getInternetDetailsCallback$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
    }

    public static /* synthetic */ void getLifecycleOwner$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
    }

    private final InternetContent getStartingInternetContent() {
        return new InternetContent(32095, this.internetDetailsContentController.isWifiEnabled(), this.internetDetailsContentController.isDeviceLocked(), this.internetDetailsContentController.isHeadlessSystemUser());
    }

    private final String getSubtitleText() {
        return String.valueOf(this.internetDetailsContentController.getSubtitleText(this.isProgressBarAnimating));
    }

    private final String getTitleText() {
        return this.internetDetailsContentController.getDialogTitleText().toString();
    }

    public static /* synthetic */ void getWifiEntriesCount$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
    }

    public static /* synthetic */ void isProgressBarAnimating$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
    }

    private final void setButtonAccessibilityRole(View view) {
        ViewCompat.setAccessibilityDelegate(view, new AnonymousClass1());
    }

    private final void setEntryMargins(ViewGroup viewGroup) throws Resources.NotFoundException {
        int dimensionPixelSize = viewGroup.getResources().getDimensionPixelSize(R.dimen.tile_details_entry_horizontal_margin);
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams == null) {
            ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMarginStart(dimensionPixelSize);
        marginLayoutParams.setMarginEnd(dimensionPixelSize);
        viewGroup.setLayoutParams(marginLayoutParams);
    }

    private final void setNonDDSActive(int i) {
        if (this.secondaryMobileNetworkLayout == null) {
            View view = this.contentView;
            if (view == null) {
                view = null;
            }
            LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.secondary_mobile_network_layout);
            if (linearLayout == null) {
                View view2 = this.contentView;
                if (view2 == null) {
                    view2 = null;
                }
                ViewStub viewStub = (ViewStub) view2.findViewById(R.id.secondary_mobile_network_stub);
                View viewInflate = viewStub != null ? viewStub.inflate() : null;
                linearLayout = viewInflate instanceof LinearLayout ? (LinearLayout) viewInflate : null;
            }
            this.secondaryMobileNetworkLayout = linearLayout;
        }
        LinearLayout linearLayout2 = this.secondaryMobileNetworkLayout;
        if (linearLayout2 != null) {
            InternetDetailsContentManager$setWifiLayout$5 internetDetailsContentManager$setWifiLayout$5 = new InternetDetailsContentManager$setWifiLayout$5(5);
            internetDetailsContentManager$setWifiLayout$5.$tmp0 = this;
            VarHandle.storeStoreFence();
            linearLayout2.setOnClickListener(internetDetailsContentManager$setWifiLayout$5);
        }
        LinearLayout linearLayout3 = this.secondaryMobileNetworkLayout;
        if (linearLayout3 != null) {
            linearLayout3.setBackground(this.entryBackgroundActive);
        }
        View view3 = this.contentView;
        if (view3 == null) {
            view3 = null;
        }
        TextView textView = (TextView) view3.requireViewById(R.id.secondary_mobile_title);
        textView.setText(this.internetDetailsContentController.getMobileNetworkTitle(i));
        textView.setTextAppearance(R.style.TextAppearance_TileDetailsEntryTitle_Active);
        View view4 = this.contentView;
        if (view4 == null) {
            view4 = null;
        }
        TextView textView2 = (TextView) view4.requireViewById(R.id.secondary_mobile_summary);
        String mobileNetworkSummary = this.internetDetailsContentController.getMobileNetworkSummary(i);
        if (!TextUtils.isEmpty(mobileNetworkSummary)) {
            textView2.setText(Html.fromHtml(mobileNetworkSummary, 0));
            textView2.setBreakStrategy(0);
            textView2.setTextAppearance(R.style.TextAppearance_TileDetailsEntryTitle_Active);
        }
        View view5 = this.contentView;
        if (view5 == null) {
            view5 = null;
        }
        ImageView imageView = (ImageView) view5.requireViewById(R.id.secondary_signal_icon);
        Executor executor = this.backgroundExecutor;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        anonymousClass5.$autoSwitchNonDdsSubId = i;
        anonymousClass5.$secondarySignalIcon = imageView;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass5);
        View view6 = this.contentView;
        if (view6 == null) {
            view6 = null;
        }
        ImageView imageView2 = (ImageView) view6.requireViewById(R.id.secondary_settings_icon);
        imageView2.setColorFilter(imageView2.getContext().getColor(R.color.connected_network_primary_color));
        LinearLayout linearLayout4 = this.connectedMobileLayout;
        if (linearLayout4 != null && linearLayout4 != null) {
            linearLayout4.setBackground(this.entryBackgroundInactive);
        }
        TextView textView3 = this.mobileTitleTextView;
        if (textView3 == null) {
            textView3 = null;
        }
        textView3.setTextAppearance(R.style.TextAppearance_TileDetailsEntryTitle);
        TextView textView4 = this.mobileSummaryTextView;
        if (textView4 == null) {
            textView4 = null;
        }
        textView4.setTextAppearance(R.style.TextAppearance_TileDetailsEntrySubTitle);
        ImageView imageView3 = this.signalIcon;
        if (imageView3 == null) {
            imageView3 = null;
        }
        Context context = this.context;
        imageView3.setColorFilter((context != null ? context : null).getColor(R.color.connected_network_secondary_color));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setProgressBarAnimating(boolean z) {
        if (this.isProgressBarAnimating == z) {
            return;
        }
        this.isProgressBarAnimating = z;
        ProgressBar progressBar = this.progressBar;
        if (z) {
            if (progressBar == null) {
                progressBar = null;
            }
            progressBar.setIndeterminate(true);
            ProgressBar progressBar2 = this.progressBar;
            if (progressBar2 == null) {
                progressBar2 = null;
            }
            progressBar2.setProgressTintList(null);
            return;
        }
        if (progressBar == null) {
            progressBar = null;
        }
        progressBar.setIndeterminate(false);
        ProgressBar progressBar3 = this.progressBar;
        ProgressBar progressBar4 = progressBar3 == null ? null : progressBar3;
        if (progressBar3 == null) {
            progressBar3 = null;
        }
        progressBar4.setProgress(progressBar3.getMax());
        ProgressBar progressBar5 = this.progressBar;
        if (progressBar5 == null) {
            progressBar5 = null;
        }
        Context context = this.context;
        progressBar5.setProgressTintList((context != null ? context : null).getColorStateList(R.color.materialColorSurfaceContainerHigh));
    }

    private final void setSubTitle(String str) {
        this.subTitle$delegate.setValue(str);
    }

    private final void setTitle(String str) {
        this.title$delegate.setValue(str);
    }

    private final void setWifiEnabled(boolean z) {
        if (this.internetDetailsContentController.isWifiEnabled() == z) {
            return;
        }
        this.internetDetailsContentController.setWifiEnabled(z);
    }

    public final void addListener(Listener listener) {
        this.listeners.addIfAbsent(listener);
    }

    public final void bind(View view, SystemUIDialog systemUIDialog, CoroutineScope coroutineScope) throws Resources.NotFoundException {
        boolean z;
        if (DEBUG) {
            Log.d(TAG, "Bind InternetDetailsContentManager");
        }
        this.contentView = view;
        this.dialog = systemUIDialog;
        this.context = view.getContext();
        this.coroutineScope = coroutineScope;
        int i = 1;
        setAdapter$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(new InternetAdapter(this.internetDetailsContentController, coroutineScope, true, this.userRepository));
        Context context = this.context;
        if (context == null) {
            context = null;
        }
        int i2 = 0;
        if (WifiEnterpriseRestrictionUtils.hasUserRestrictionFromT(context, "no_change_wifi_state")) {
            Log.w("WifiEntResUtils", "WI-FI state isn't allowed to change due to user restriction.");
            z = false;
        } else {
            z = true;
        }
        this.canChangeWifiState = z;
        LifecycleRegistry lifecycleRegistry = this.lifecycleRegistry;
        if (lifecycleRegistry != null) {
            lifecycleRegistry.setCurrentState(Lifecycle.State.DESTROYED);
        }
        InternetDetailsContentManager$initializeLifecycle$1 internetDetailsContentManager$initializeLifecycle$1 = new InternetDetailsContentManager$initializeLifecycle$1();
        internetDetailsContentManager$initializeLifecycle$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.lifecycleOwner = internetDetailsContentManager$initializeLifecycle$1;
        LifecycleRegistry lifecycleRegistry2 = new LifecycleRegistry(internetDetailsContentManager$initializeLifecycle$1);
        this.lifecycleRegistry = lifecycleRegistry2;
        lifecycleRegistry2.setCurrentState(Lifecycle.State.CREATED);
        View view2 = this.contentView;
        if (view2 == null) {
            view2 = null;
        }
        Context context2 = this.context;
        if (context2 == null) {
            context2 = null;
        }
        view2.setAccessibilityPaneTitle(context2.getText(R.string.accessibility_desc_quick_settings));
        Context context3 = this.context;
        if (context3 == null) {
            context3 = null;
        }
        this.wifiNetworkHeight = context3.getResources().getDimensionPixelSize(R.dimen.tile_details_entry_height);
        MutableLiveData mutableLiveData = this.internetContentData;
        LifecycleOwner lifecycleOwner = this.lifecycleOwner;
        lifecycleOwner.getClass();
        InternetDetailsContentManager$initializeViews$1 internetDetailsContentManager$initializeViews$1 = new InternetDetailsContentManager$initializeViews$1();
        internetDetailsContentManager$initializeViews$1.this$0 = this;
        VarHandle.storeStoreFence();
        mutableLiveData.observe(lifecycleOwner, internetDetailsContentManager$initializeViews$1);
        View view3 = this.contentView;
        if (view3 == null) {
            view3 = null;
        }
        ProgressBar progressBar = (ProgressBar) view3.requireViewById(R.id.wifi_searching_progress);
        progressBar.setVisibility(0);
        this.progressBar = progressBar;
        Context context4 = this.context;
        if (context4 == null) {
            context4 = null;
        }
        this.entryBackgroundActive = context4.getDrawable(R.drawable.settingslib_entry_bg_on);
        Context context5 = this.context;
        if (context5 == null) {
            context5 = null;
        }
        this.entryBackgroundInactive = context5.getDrawable(R.drawable.settingslib_entry_bg_off);
        Context context6 = this.context;
        if (context6 == null) {
            context6 = null;
        }
        this.entryBackgroundStart = context6.getDrawable(R.drawable.settingslib_entry_bg_off_start);
        Context context7 = this.context;
        if (context7 == null) {
            context7 = null;
        }
        this.entryBackgroundEnd = context7.getDrawable(R.drawable.settingslib_entry_bg_off_end);
        Context context8 = this.context;
        if (context8 == null) {
            context8 = null;
        }
        this.entryBackgroundMiddle = context8.getDrawable(R.drawable.settingslib_entry_bg_off_middle);
        View view4 = this.contentView;
        if (view4 == null) {
            view4 = null;
        }
        this.turnWifiOnLayout = (LinearLayout) view4.requireViewById(R.id.turn_on_wifi_layout);
        View view5 = this.contentView;
        if (view5 == null) {
            view5 = null;
        }
        this.wifiToggleTitleTextView = (TextView) view5.requireViewById(R.id.wifi_toggle_title);
        View view6 = this.contentView;
        if (view6 == null) {
            view6 = null;
        }
        this.wifiScanNotifyLayout = (LinearLayout) view6.requireViewById(R.id.wifi_scan_notify_layout);
        View view7 = this.contentView;
        if (view7 == null) {
            view7 = null;
        }
        this.wifiScanNotifyTextView = (TextView) view7.requireViewById(R.id.wifi_scan_notify_text);
        View view8 = this.contentView;
        if (view8 == null) {
            view8 = null;
        }
        this.connectedWifiListLayout = (LinearLayout) view8.requireViewById(R.id.wifi_connected_layout);
        View view9 = this.contentView;
        if (view9 == null) {
            view9 = null;
        }
        this.connectedWifiIcon = (ImageView) view9.requireViewById(R.id.wifi_connected_icon);
        View view10 = this.contentView;
        if (view10 == null) {
            view10 = null;
        }
        this.connectedWifiTitleTextView = (TextView) view10.requireViewById(R.id.wifi_connected_title);
        View view11 = this.contentView;
        if (view11 == null) {
            view11 = null;
        }
        this.connectedWifiSummaryTextView = (TextView) view11.requireViewById(R.id.wifi_connected_summary);
        View view12 = this.contentView;
        if (view12 == null) {
            view12 = null;
        }
        View view13 = this.contentView;
        if (view13 == null) {
            view13 = null;
        }
        this.wifiToggle = (CompoundButton) view13.requireViewById(R.id.wifi_toggle);
        View view14 = this.contentView;
        if (view14 == null) {
            view14 = null;
        }
        RecyclerView recyclerView = (RecyclerView) view14.requireViewById(R.id.wifi_list_layout);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(getAdapter$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core());
        this.wifiRecyclerView = recyclerView;
        View view15 = this.contentView;
        if (view15 == null) {
            view15 = null;
        }
        int iM = StructureAdapter$StructureHolder$$ExternalSyntheticOutline0.m(R.dimen.tile_details_entry_height, view15);
        LinearLayout linearLayout = this.turnWifiOnLayout;
        if (linearLayout == null) {
            linearLayout = null;
        }
        setEntryMargins(linearLayout);
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        layoutParams.height = iM;
        linearLayout.setLayoutParams(layoutParams);
        Context context9 = this.context;
        if (context9 == null) {
            context9 = null;
        }
        int dimensionPixelSize = context9.getResources().getDimensionPixelSize(R.dimen.tile_details_entry_gap);
        RecyclerView recyclerView2 = this.wifiRecyclerView;
        if (recyclerView2 == null) {
            recyclerView2 = null;
        }
        InternetDetailsContentManager$setWifiLayout$3 internetDetailsContentManager$setWifiLayout$3 = new InternetDetailsContentManager$setWifiLayout$3();
        internetDetailsContentManager$setWifiLayout$3.$verticalSpacing = dimensionPixelSize;
        internetDetailsContentManager$setWifiLayout$3.this$0 = this;
        VarHandle.storeStoreFence();
        recyclerView2.addItemDecoration(internetDetailsContentManager$setWifiLayout$3);
        View view16 = this.contentView;
        if (view16 == null) {
            view16 = null;
        }
        LinearLayout linearLayout2 = (LinearLayout) view16.requireViewById(R.id.see_all_layout);
        setEntryMargins(linearLayout2);
        ViewGroup.LayoutParams layoutParams2 = linearLayout2.getLayoutParams();
        layoutParams2.height = iM;
        linearLayout2.setLayoutParams(layoutParams2);
        this.seeAllLayout = linearLayout2;
        InternetDetailsContentManager$setWifiLayout$5 internetDetailsContentManager$setWifiLayout$5 = new InternetDetailsContentManager$setWifiLayout$5(i2);
        internetDetailsContentManager$setWifiLayout$5.$tmp0 = this;
        VarHandle.storeStoreFence();
        linearLayout2.setOnClickListener(internetDetailsContentManager$setWifiLayout$5);
        View view17 = this.seeAllLayout;
        if (view17 == null) {
            view17 = null;
        }
        setButtonAccessibilityRole(view17);
        LinearLayout linearLayout3 = this.turnWifiOnLayout;
        if (linearLayout3 == null) {
            linearLayout3 = null;
        }
        InternetDetailsContentManager$setWifiLayout$5 internetDetailsContentManager$setWifiLayout$52 = new InternetDetailsContentManager$setWifiLayout$5(6);
        internetDetailsContentManager$setWifiLayout$52.$tmp0 = this;
        VarHandle.storeStoreFence();
        linearLayout3.setOnClickListener(internetDetailsContentManager$setWifiLayout$52);
        LinearLayout linearLayout4 = this.connectedWifiListLayout;
        if (linearLayout4 == null) {
            linearLayout4 = null;
        }
        InternetDetailsContentManager$setWifiLayout$5 internetDetailsContentManager$setWifiLayout$53 = new InternetDetailsContentManager$setWifiLayout$5(7);
        internetDetailsContentManager$setWifiLayout$53.$tmp0 = this;
        VarHandle.storeStoreFence();
        linearLayout4.setOnClickListener(internetDetailsContentManager$setWifiLayout$53);
        LinearLayout linearLayout5 = this.connectedWifiListLayout;
        if (linearLayout5 == null) {
            linearLayout5 = null;
        }
        Context context10 = this.context;
        if (context10 == null) {
            context10 = null;
        }
        linearLayout5.setBackground(context10.getDrawable(R.drawable.settingslib_entry_bg_on));
        View view18 = this.contentView;
        if (view18 == null) {
            view18 = null;
        }
        this.mobileNetworkLayout = (LinearLayout) view18.requireViewById(R.id.mobile_network_layout);
        View view19 = this.contentView;
        if (view19 == null) {
            view19 = null;
        }
        this.turnMobileOnLayout = (LinearLayout) view19.findViewById(R.id.turn_on_mobile_layout);
        View view20 = this.contentView;
        if (view20 == null) {
            view20 = null;
        }
        this.connectedMobileLayout = (LinearLayout) view20.findViewById(R.id.mobile_connected_layout);
        View view21 = this.contentView;
        if (view21 == null) {
            view21 = null;
        }
        this.signalIcon = (ImageView) view21.requireViewById(R.id.signal_icon);
        View view22 = this.contentView;
        if (view22 == null) {
            view22 = null;
        }
        this.mobileTitleTextView = (TextView) view22.requireViewById(R.id.mobile_title);
        View view23 = this.contentView;
        if (view23 == null) {
            view23 = null;
        }
        this.mobileSummaryTextView = (TextView) view23.requireViewById(R.id.mobile_summary);
        View view24 = this.contentView;
        if (view24 == null) {
            view24 = null;
        }
        this.mobileDataToggle = (CompoundButton) view24.requireViewById(R.id.mobile_toggle);
        View view25 = this.contentView;
        if (view25 == null) {
            view25 = null;
        }
        this.mobileToggleDivider = view25.findViewById(R.id.mobile_toggle_divider);
        InternetDetailsContentManager$setWifiLayout$5 internetDetailsContentManager$setWifiLayout$54 = new InternetDetailsContentManager$setWifiLayout$5(3);
        internetDetailsContentManager$setWifiLayout$54.$tmp0 = this;
        VarHandle.storeStoreFence();
        LinearLayout linearLayout6 = this.connectedMobileLayout;
        if (linearLayout6 != null) {
            linearLayout6.setOnClickListener(internetDetailsContentManager$setWifiLayout$54);
        }
        InternetDetailsContentManager$setWifiLayout$5 internetDetailsContentManager$setWifiLayout$55 = new InternetDetailsContentManager$setWifiLayout$5(4);
        internetDetailsContentManager$setWifiLayout$55.$tmp0 = this;
        VarHandle.storeStoreFence();
        LinearLayout linearLayout7 = this.turnMobileOnLayout;
        if (linearLayout7 != null) {
            InternetDetailsContentManager$setMobileLayout$1 internetDetailsContentManager$setMobileLayout$1 = new InternetDetailsContentManager$setMobileLayout$1();
            internetDetailsContentManager$setMobileLayout$1.this$0 = this;
            internetDetailsContentManager$setMobileLayout$1.$mobileToggleClickListener = internetDetailsContentManager$setWifiLayout$55;
            VarHandle.storeStoreFence();
            linearLayout7.setOnClickListener(internetDetailsContentManager$setMobileLayout$1);
        }
        View view26 = this.contentView;
        if (view26 == null) {
            view26 = null;
        }
        LinearLayout linearLayout8 = (LinearLayout) view26.requireViewById(R.id.ethernet_layout);
        setEntryMargins(linearLayout8);
        this.ethernetLayout = linearLayout8;
        View view27 = this.contentView;
        if (view27 == null) {
            view27 = null;
        }
        View viewRequireViewById = view27.requireViewById(R.id.share_wifi_button);
        this.shareWifiButton = viewRequireViewById;
        if (viewRequireViewById == null) {
            viewRequireViewById = null;
        }
        InternetDetailsContentManager$setWifiLayout$5 internetDetailsContentManager$setWifiLayout$56 = new InternetDetailsContentManager$setWifiLayout$5(i);
        internetDetailsContentManager$setWifiLayout$56.$tmp0 = this;
        VarHandle.storeStoreFence();
        viewRequireViewById.setOnClickListener(internetDetailsContentManager$setWifiLayout$56);
        View view28 = this.shareWifiButton;
        if (view28 == null) {
            view28 = null;
        }
        setButtonAccessibilityRole(view28);
        View view29 = this.contentView;
        if (view29 == null) {
            view29 = null;
        }
        this.addNetworkButton = (LinearLayout) view29.findViewById(R.id.add_network_button);
        View view30 = this.contentView;
        if (view30 == null) {
            view30 = null;
        }
        View viewRequireViewById2 = view30.requireViewById(R.id.apm_button);
        this.airplaneModeButton = viewRequireViewById2;
        if (viewRequireViewById2 == null) {
            viewRequireViewById2 = null;
        }
        InternetDetailsContentManager$setWifiLayout$5 internetDetailsContentManager$setWifiLayout$57 = new InternetDetailsContentManager$setWifiLayout$5(2);
        internetDetailsContentManager$setWifiLayout$57.$tmp0 = this;
        VarHandle.storeStoreFence();
        viewRequireViewById2.setOnClickListener(internetDetailsContentManager$setWifiLayout$57);
        View view31 = this.airplaneModeButton;
        if (view31 == null) {
            view31 = null;
        }
        setButtonAccessibilityRole(view31);
        View view32 = this.contentView;
        if (view32 == null) {
            view32 = null;
        }
        this.wifiButtonsContainer = (ConstraintLayout) view32.requireViewById(R.id.wifi_buttons_container);
        View view33 = this.contentView;
        if (view33 == null) {
            view33 = null;
        }
        this.airplaneModeSummaryTextView = (TextView) view33.requireViewById(R.id.airplane_mode_summary);
        updateDetailsUI(getStartingInternetContent());
        LifecycleRegistry lifecycleRegistry3 = this.lifecycleRegistry;
        if (lifecycleRegistry3 == null) {
            lifecycleRegistry3 = null;
        }
        Lifecycle.State currentState = lifecycleRegistry3.getCurrentState();
        Lifecycle.State state = Lifecycle.State.RESUMED;
        if (currentState == state) {
            return;
        }
        LifecycleRegistry lifecycleRegistry4 = this.lifecycleRegistry;
        if (lifecycleRegistry4 == null) {
            lifecycleRegistry4 = null;
        }
        lifecycleRegistry4.setCurrentState(state);
        InternetDetailsContentController internetDetailsContentController = this.internetDetailsContentController;
        InternetDetailsContentController.InternetDialogCallback internetDialogCallback = this.internetDetailsCallback;
        CoroutineScope coroutineScope2 = this.coroutineScope;
        CoroutineScope coroutineScope3 = coroutineScope2 != null ? coroutineScope2 : null;
        boolean z2 = this.canConfigWifi;
        internetDetailsContentController.onStart(internetDialogCallback, z2, coroutineScope3);
        if (z2) {
            return;
        }
        hideWifiViews$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
    }

    public final InternetAdapter getAdapter$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        InternetAdapter internetAdapter = this.adapter;
        if (internetAdapter != null) {
            return internetAdapter;
        }
        return null;
    }

    public final WifiEntry getConnectedWifiEntry$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.connectedWifiEntry;
    }

    public final boolean getHasMoreWifiEntries$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.hasMoreWifiEntries;
    }

    public final boolean getHasSeeAllClicked$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.hasSeeAllClicked;
    }

    public final MutableLiveData getInternetContentData$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.internetContentData;
    }

    public final InternetDetailsContentController.InternetDialogCallback getInternetDetailsCallback$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.internetDetailsCallback;
    }

    public final LifecycleOwner getLifecycleOwner$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.lifecycleOwner;
    }

    public final String getSubTitle() {
        return (String) this.subTitle$delegate.getValue();
    }

    public final String getTitle() {
        return (String) this.title$delegate.getValue();
    }

    public final int getWifiEntriesCount$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.wifiEntriesCount;
    }

    public final int getWifiListMaxCount$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        LinearLayout linearLayout = this.ethernetLayout;
        if (linearLayout == null) {
            linearLayout = null;
        }
        int i = linearLayout.getVisibility() == 0 ? 3 : 4;
        LinearLayout linearLayout2 = this.mobileNetworkLayout;
        if (linearLayout2 == null) {
            linearLayout2 = null;
        }
        if (linearLayout2.getVisibility() == 0) {
            i--;
        }
        int i2 = i <= 3 ? i : 3;
        LinearLayout linearLayout3 = this.connectedWifiListLayout;
        return (linearLayout3 != null ? linearLayout3 : null).getVisibility() == 0 ? i2 - 1 : i2;
    }

    public final void hideWifiViews$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        setProgressBarAnimating(false);
        LinearLayout linearLayout = this.turnWifiOnLayout;
        if (linearLayout == null) {
            linearLayout = null;
        }
        linearLayout.setVisibility(8);
        LinearLayout linearLayout2 = this.connectedWifiListLayout;
        if (linearLayout2 == null) {
            linearLayout2 = null;
        }
        linearLayout2.setVisibility(8);
        RecyclerView recyclerView = this.wifiRecyclerView;
        if (recyclerView == null) {
            recyclerView = null;
        }
        recyclerView.setVisibility(8);
        LinearLayout linearLayout3 = this.seeAllLayout;
        if (linearLayout3 == null) {
            linearLayout3 = null;
        }
        linearLayout3.setVisibility(8);
        View view = this.shareWifiButton;
        (view != null ? view : null).setVisibility(8);
        LinearLayout linearLayout4 = this.addNetworkButton;
        if (linearLayout4 != null) {
            linearLayout4.setVisibility(8);
        }
    }

    public final void removeListener(Listener listener) {
        this.listeners.remove(listener);
    }

    public final void setAdapter$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(InternetAdapter internetAdapter) {
        this.adapter = internetAdapter;
    }

    public final void setConnectedWifiEntry$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(WifiEntry wifiEntry) {
        this.connectedWifiEntry = wifiEntry;
    }

    public final void setHasMoreWifiEntries$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(boolean z) {
        this.hasMoreWifiEntries = z;
    }

    public final void setHasSeeAllClicked$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(boolean z) {
        this.hasSeeAllClicked = z;
    }

    public final void setLifecycleOwner$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(LifecycleOwner lifecycleOwner) {
        this.lifecycleOwner = lifecycleOwner;
    }

    public final void setProgressBarAnimating$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(boolean z) {
        this.isProgressBarAnimating = z;
    }

    public final void setWifiEntriesCount$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(int i) {
        this.wifiEntriesCount = i;
    }

    public final void updateContent$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(boolean z) {
        Executor executor = this.backgroundExecutor;
        InternetDetailsContentManager$updateContent$1 internetDetailsContentManager$updateContent$1 = new InternetDetailsContentManager$updateContent$1();
        internetDetailsContentManager$updateContent$1.this$0 = this;
        internetDetailsContentManager$updateContent$1.$shouldUpdateMobileNetwork = z;
        VarHandle.storeStoreFence();
        executor.execute(internetDetailsContentManager$updateContent$1);
    }

    public final void updateDetailsUI(InternetContent internetContent) throws Resources.NotFoundException {
        boolean z = DEBUG;
        if (z) {
            Log.d(TAG, "updateDetailsUI ");
        }
        if (this.context == null) {
            return;
        }
        setTitle(getTitleText());
        setSubTitle(getSubtitleText());
        boolean z2 = internetContent.isWifiEnabled;
        boolean z3 = internetContent.isAirplaneModeEnabled;
        if (!z2) {
            setProgressBarAnimating(false);
        }
        LinearLayout linearLayout = this.ethernetLayout;
        if (linearLayout == null) {
            linearLayout = null;
        }
        linearLayout.setVisibility(internetContent.getHasEthernet() ? 0 : 8);
        boolean shouldUpdateMobileNetwork = internetContent.getShouldUpdateMobileNetwork();
        boolean z4 = internetContent.isCarrierNetworkActive;
        if (shouldUpdateMobileNetwork) {
            boolean z5 = internetContent.getActiveNetworkIsCellular() || z4;
            if (z) {
                BluetoothUtils$$ExternalSyntheticOutline0.m("updateMobileUI, isCarrierNetworkActive = ", TAG, z4);
            }
            if (internetContent.getHasActiveSubIdOnDds() || (z2 && z4)) {
                LinearLayout linearLayout2 = this.mobileNetworkLayout;
                if (linearLayout2 == null) {
                    linearLayout2 = null;
                }
                linearLayout2.setVisibility(0);
                if (internetContent.getCurrentSatelliteState() > 0) {
                    TextView textView = this.mobileTitleTextView;
                    if (textView == null) {
                        textView = null;
                    }
                    textView.setText(R.string.satellite_network_title_text);
                    CompoundButton compoundButton = this.mobileDataToggle;
                    if (compoundButton == null) {
                        compoundButton = null;
                    }
                    compoundButton.setVisibility(4);
                    View view = this.mobileToggleDivider;
                    if (view != null) {
                        view.setVisibility(4);
                    }
                    TextView textView2 = this.mobileSummaryTextView;
                    if (textView2 == null) {
                        textView2 = null;
                    }
                    textView2.setText("");
                    if (internetContent.getCurrentSatelliteState() == 2) {
                        Context context = this.context;
                        if (context == null) {
                            context = null;
                        }
                        String string = context.getString(R.string.mobile_data_connection_active);
                        TextView textView3 = this.mobileSummaryTextView;
                        if (textView3 == null) {
                            textView3 = null;
                        }
                        textView3.setText(string);
                        TextView textView4 = this.mobileSummaryTextView;
                        if (textView4 == null) {
                            textView4 = null;
                        }
                        textView4.setBreakStrategy(0);
                        TextView textView5 = this.mobileSummaryTextView;
                        if (textView5 == null) {
                            textView5 = null;
                        }
                        textView5.setVisibility(0);
                    } else {
                        TextView textView6 = this.mobileSummaryTextView;
                        if (textView6 == null) {
                            textView6 = null;
                        }
                        textView6.setVisibility(8);
                    }
                    Context context2 = this.context;
                    if (context2 == null) {
                        context2 = null;
                    }
                    Drawable drawable = context2.getResources().getDrawable(internetContent.getCurrentSatelliteState() > 1 ? R.drawable.ic_satellite_connected_2 : R.drawable.ic_satellite_not_connected);
                    Context context3 = this.context;
                    if (context3 == null) {
                        context3 = null;
                    }
                    drawable.setTint(context3.getColor(R.color.connected_network_primary_color));
                    ImageView imageView = this.signalIcon;
                    if (imageView == null) {
                        imageView = null;
                    }
                    imageView.setImageDrawable(drawable);
                } else {
                    CompoundButton compoundButton2 = this.mobileDataToggle;
                    if (compoundButton2 == null) {
                        compoundButton2 = null;
                    }
                    compoundButton2.setChecked(this.internetDetailsContentController.mIsMobileDataEnabled);
                    TextView textView7 = this.mobileTitleTextView;
                    if (textView7 == null) {
                        textView7 = null;
                    }
                    textView7.setText(this.internetDetailsContentController.getMobileNetworkTitle(this.defaultDataSubId));
                    String mobileNetworkSummary = this.internetDetailsContentController.getMobileNetworkSummary(this.defaultDataSubId);
                    boolean zIsEmpty = TextUtils.isEmpty(mobileNetworkSummary);
                    TextView textView8 = this.mobileSummaryTextView;
                    if (zIsEmpty) {
                        if (textView8 == null) {
                            textView8 = null;
                        }
                        textView8.setVisibility(8);
                    } else {
                        if (textView8 == null) {
                            textView8 = null;
                        }
                        textView8.setText(Html.fromHtml(mobileNetworkSummary, 0));
                        TextView textView9 = this.mobileSummaryTextView;
                        if (textView9 == null) {
                            textView9 = null;
                        }
                        textView9.setBreakStrategy(0);
                        TextView textView10 = this.mobileSummaryTextView;
                        if (textView10 == null) {
                            textView10 = null;
                        }
                        textView10.setVisibility(0);
                    }
                    Executor executor = this.backgroundExecutor;
                    InternetDetailsContentManager$updateMobileUI$1 internetDetailsContentManager$updateMobileUI$1 = new InternetDetailsContentManager$updateMobileUI$1();
                    internetDetailsContentManager$updateMobileUI$1.this$0 = this;
                    VarHandle.storeStoreFence();
                    executor.execute(internetDetailsContentManager$updateMobileUI$1);
                    CompoundButton compoundButton3 = this.mobileDataToggle;
                    if (compoundButton3 == null) {
                        compoundButton3 = null;
                    }
                    compoundButton3.setVisibility(this.canConfigMobileData ? 0 : 4);
                    int activeAutoSwitchNonDdsSubId = internetContent.getActiveAutoSwitchNonDdsSubId();
                    int i = activeAutoSwitchNonDdsSubId != -1 ? 0 : 8;
                    int i2 = z5 ? R.style.TextAppearance_TileDetailsEntrySubTitle_Active : R.style.TextAppearance_TileDetailsEntrySubTitle;
                    if (i == 0) {
                        setNonDDSActive(activeAutoSwitchNonDdsSubId);
                    } else {
                        LinearLayout linearLayout3 = this.connectedMobileLayout;
                        if (linearLayout3 != null) {
                            linearLayout3.setBackground(z5 ? this.entryBackgroundActive : this.entryBackgroundInactive);
                            TextView textView11 = this.mobileTitleTextView;
                            if (textView11 == null) {
                                textView11 = null;
                            }
                            textView11.setTextAppearance(z5 ? R.style.TextAppearance_TileDetailsEntryTitle_Active : R.style.TextAppearance_TileDetailsEntryTitle);
                            TextView textView12 = this.mobileSummaryTextView;
                            if (textView12 == null) {
                                textView12 = null;
                            }
                            textView12.setTextAppearance(i2);
                        }
                    }
                    LinearLayout linearLayout4 = this.secondaryMobileNetworkLayout;
                    if (linearLayout4 != null) {
                        linearLayout4.setVisibility(i);
                    }
                    TextView textView13 = this.airplaneModeSummaryTextView;
                    if (z3) {
                        if (textView13 == null) {
                            textView13 = null;
                        }
                        textView13.setVisibility(0);
                        textView13.setText(textView13.getContext().getText(R.string.airplane_mode));
                        textView13.setTextAppearance(i2);
                    } else {
                        if (textView13 == null) {
                            textView13 = null;
                        }
                        textView13.setVisibility(8);
                    }
                }
            } else {
                LinearLayout linearLayout5 = this.mobileNetworkLayout;
                if (linearLayout5 == null) {
                    linearLayout5 = null;
                }
                linearLayout5.setVisibility(8);
                LinearLayout linearLayout6 = this.secondaryMobileNetworkLayout;
                if (linearLayout6 != null) {
                    linearLayout6.setVisibility(8);
                }
            }
        }
        if (this.canConfigWifi) {
            CompoundButton compoundButton4 = this.wifiToggle;
            if (compoundButton4 == null) {
                compoundButton4 = null;
            }
            boolean zIsChecked = compoundButton4.isChecked();
            boolean z6 = internetContent.isHeadlessSystemUser;
            boolean z7 = internetContent.isDeviceLocked;
            if (zIsChecked != z2) {
                CompoundButton compoundButton5 = this.wifiToggle;
                if (compoundButton5 == null) {
                    compoundButton5 = null;
                }
                compoundButton5.setChecked(z2);
            }
            if (!this.canChangeWifiState) {
                CompoundButton compoundButton6 = this.wifiToggle;
                if (compoundButton6 == null) {
                    compoundButton6 = null;
                }
                if (compoundButton6.isEnabled()) {
                    CompoundButton compoundButton7 = this.wifiToggle;
                    if (compoundButton7 == null) {
                        compoundButton7 = null;
                    }
                    compoundButton7.setEnabled(false);
                    TextView textView14 = this.wifiToggleTitleTextView;
                    if (textView14 == null) {
                        textView14 = null;
                    }
                    textView14.setEnabled(false);
                    View view2 = this.contentView;
                    if (view2 == null) {
                        view2 = null;
                    }
                    TextView textView15 = (TextView) view2.requireViewById(R.id.wifi_toggle_summary);
                    textView15.setEnabled(false);
                    textView15.setVisibility(0);
                }
            }
            if (!z2 || this.connectedWifiEntry == null || z7 || z6) {
                LinearLayout linearLayout7 = this.connectedWifiListLayout;
                if (linearLayout7 == null) {
                    linearLayout7 = null;
                }
                linearLayout7.setVisibility(8);
                View view3 = this.shareWifiButton;
                if (view3 == null) {
                    view3 = null;
                }
                view3.setVisibility(8);
            } else {
                LinearLayout linearLayout8 = this.connectedWifiListLayout;
                if (linearLayout8 == null) {
                    linearLayout8 = null;
                }
                linearLayout8.setVisibility(0);
                TextView textView16 = this.connectedWifiTitleTextView;
                if (textView16 == null) {
                    textView16 = null;
                }
                WifiEntry wifiEntry = this.connectedWifiEntry;
                wifiEntry.getClass();
                textView16.setText(wifiEntry.getTitle());
                TextView textView17 = this.connectedWifiSummaryTextView;
                if (textView17 == null) {
                    textView17 = null;
                }
                WifiEntry wifiEntry2 = this.connectedWifiEntry;
                wifiEntry2.getClass();
                textView17.setText(wifiEntry2.getSummary(false));
                ImageView imageView2 = this.connectedWifiIcon;
                if (imageView2 == null) {
                    imageView2 = null;
                }
                InternetDetailsContentController internetDetailsContentController = this.internetDetailsContentController;
                WifiEntry wifiEntry3 = this.connectedWifiEntry;
                wifiEntry3.getClass();
                Drawable wifiDrawable = internetDetailsContentController.getWifiDrawable(wifiEntry3);
                if (wifiDrawable == null) {
                    wifiDrawable = null;
                } else {
                    wifiDrawable.setTint(internetDetailsContentController.mContext.getColor(R.color.connected_network_primary_color));
                }
                imageView2.setImageDrawable(wifiDrawable);
                boolean z8 = this.internetDetailsContentController.getConfiguratorQrCodeGeneratorIntentOrNull(this.connectedWifiEntry) != null;
                View view4 = this.shareWifiButton;
                if (view4 == null) {
                    view4 = null;
                }
                view4.setVisibility(z8 ? 0 : 8);
                LinearLayout linearLayout9 = this.secondaryMobileNetworkLayout;
                if (linearLayout9 != null) {
                    linearLayout9.setVisibility(8);
                }
            }
            if (!z2 || z7 || z6) {
                RecyclerView recyclerView = this.wifiRecyclerView;
                if (recyclerView == null) {
                    recyclerView = null;
                }
                recyclerView.setVisibility(8);
                LinearLayout linearLayout10 = this.seeAllLayout;
                if (linearLayout10 == null) {
                    linearLayout10 = null;
                }
                linearLayout10.setVisibility(8);
                LinearLayout linearLayout11 = this.addNetworkButton;
                if (linearLayout11 != null) {
                    linearLayout11.setVisibility(8);
                }
            } else {
                int wifiListMaxCount$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = getWifiListMaxCount$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
                if (getAdapter$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().getItemCount() > wifiListMaxCount$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core) {
                    this.hasMoreWifiEntries = true;
                }
                getAdapter$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().setMaxEntriesCount(wifiListMaxCount$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core);
                int i3 = this.wifiNetworkHeight * wifiListMaxCount$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core;
                RecyclerView recyclerView2 = this.wifiRecyclerView;
                if (recyclerView2 == null) {
                    recyclerView2 = null;
                }
                if (recyclerView2.getMinimumHeight() != i3) {
                    RecyclerView recyclerView3 = this.wifiRecyclerView;
                    if (recyclerView3 == null) {
                        recyclerView3 = null;
                    }
                    recyclerView3.setMinimumHeight(i3);
                }
                LinearLayout linearLayout12 = this.seeAllLayout;
                if (linearLayout12 == null) {
                    linearLayout12 = null;
                }
                linearLayout12.setVisibility(this.hasMoreWifiEntries ? 0 : 4);
                RecyclerView recyclerView4 = this.wifiRecyclerView;
                if (recyclerView4 == null) {
                    recyclerView4 = null;
                }
                recyclerView4.invalidateItemDecorations();
                LinearLayout linearLayout13 = this.seeAllLayout;
                if (linearLayout13 == null) {
                    linearLayout13 = null;
                }
                linearLayout13.setBackgroundResource(R.drawable.settingslib_entry_bg_off_end);
                RecyclerView recyclerView5 = this.wifiRecyclerView;
                if (recyclerView5 == null) {
                    recyclerView5 = null;
                }
                recyclerView5.setVisibility(0);
            }
            if (z2 || !internetContent.isWifiScanEnabled || z7) {
                LinearLayout linearLayout14 = this.wifiScanNotifyLayout;
                if (linearLayout14 == null) {
                    linearLayout14 = null;
                }
                linearLayout14.setVisibility(8);
            } else {
                TextView textView18 = this.wifiScanNotifyTextView;
                if (textView18 == null) {
                    textView18 = null;
                }
                if (TextUtils.isEmpty(textView18.getText())) {
                    InternetDetailsContentManager$setWifiLayout$5 internetDetailsContentManager$setWifiLayout$5 = new InternetDetailsContentManager$setWifiLayout$5(i);
                    internetDetailsContentManager$setWifiLayout$5.$tmp0 = this;
                    VarHandle.storeStoreFence();
                    AnnotationLinkSpan.LinkInfo linkInfo = new AnnotationLinkSpan.LinkInfo(internetDetailsContentManager$setWifiLayout$5);
                    TextView textView19 = this.wifiScanNotifyTextView;
                    if (textView19 == null) {
                        textView19 = null;
                    }
                    Context context4 = this.context;
                    if (context4 == null) {
                        context4 = null;
                    }
                    textView19.setText(AnnotationLinkSpan.linkify(context4.getText(R.string.wifi_scan_notify_message), linkInfo));
                    TextView textView20 = this.wifiScanNotifyTextView;
                    if (textView20 == null) {
                        textView20 = null;
                    }
                    textView20.setMovementMethod(LinkMovementMethod.getInstance());
                }
                LinearLayout linearLayout15 = this.wifiScanNotifyLayout;
                if (linearLayout15 == null) {
                    linearLayout15 = null;
                }
                linearLayout15.setVisibility(0);
            }
        }
        View view5 = this.airplaneModeButton;
        if (view5 == null) {
            view5 = null;
        }
        view5.setVisibility(z3 ? 0 : 8);
        View view6 = this.airplaneModeButton;
        if (view6 == null) {
            view6 = null;
        }
        boolean z9 = view6.getVisibility() == 0;
        View view7 = this.shareWifiButton;
        if (view7 == null) {
            view7 = null;
        }
        boolean z10 = view7.getVisibility() == 0;
        if (z9 || z10) {
            View view8 = this.shareWifiButton;
            if (view8 == null) {
                view8 = null;
            }
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) view8.getLayoutParams();
            View view9 = this.shareWifiButton;
            if (view9 == null) {
                view9 = null;
            }
            view9.setMinimumWidth(0);
            if (z9) {
                layoutParams.matchConstraintDefaultWidth = 1;
            } else {
                layoutParams.matchConstraintDefaultWidth = 0;
                View view10 = this.shareWifiButton;
                if (view10 == null) {
                    view10 = null;
                }
                ConstraintLayout constraintLayout = this.wifiButtonsContainer;
                if (constraintLayout == null) {
                    constraintLayout = null;
                }
                view10.setMinimumWidth(constraintLayout.getWidth());
            }
            View view11 = this.shareWifiButton;
            (view11 != null ? view11 : null).setLayoutParams(layoutParams);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class InternetContent {
        public final int activeAutoSwitchNonDdsSubId;
        public final int activeDataSubId;
        public final boolean activeNetworkIsCellular;
        public final int currentSatelliteState;
        private final Drawable defaultSubSignalStrengthIcon;
        public final boolean hasActiveSubIdOnDds;
        public final boolean hasEthernet;
        public final boolean isAirplaneModeEnabled;
        public final boolean isCarrierNetworkActive;
        public final boolean isDeviceLocked;
        public final boolean isHeadlessSystemUser;
        public final boolean isWifiEnabled;
        public final boolean isWifiScanEnabled;
        public final boolean shouldUpdateMobileNetwork;
        public final boolean showAllWifiInList;

        public /* synthetic */ InternetContent(int i, boolean z, boolean z2, boolean z3) {
            this(false, false, false, false, false, (i & 32) != 0 ? false : z, false, (i & 128) != 0 ? false : z2, false, (i & 512) != 0 ? false : z3, false, -1, -1, 0, null);
        }

        public final Drawable component15() {
            return this.defaultSubSignalStrengthIcon;
        }

        public final InternetContent copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, int i, int i2, int i3, Drawable drawable) {
            return new InternetContent(z, z2, z3, z4, z5, z6, z7, z8, z9, z10, z11, i, i2, i3, drawable);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InternetContent)) {
                return false;
            }
            InternetContent internetContent = (InternetContent) obj;
            return this.isAirplaneModeEnabled == internetContent.isAirplaneModeEnabled && this.hasEthernet == internetContent.hasEthernet && this.shouldUpdateMobileNetwork == internetContent.shouldUpdateMobileNetwork && this.activeNetworkIsCellular == internetContent.activeNetworkIsCellular && this.isCarrierNetworkActive == internetContent.isCarrierNetworkActive && this.isWifiEnabled == internetContent.isWifiEnabled && this.hasActiveSubIdOnDds == internetContent.hasActiveSubIdOnDds && this.isDeviceLocked == internetContent.isDeviceLocked && this.isWifiScanEnabled == internetContent.isWifiScanEnabled && this.isHeadlessSystemUser == internetContent.isHeadlessSystemUser && this.showAllWifiInList == internetContent.showAllWifiInList && this.activeAutoSwitchNonDdsSubId == internetContent.activeAutoSwitchNonDdsSubId && this.activeDataSubId == internetContent.activeDataSubId && this.currentSatelliteState == internetContent.currentSatelliteState && Intrinsics.areEqual(this.defaultSubSignalStrengthIcon, internetContent.defaultSubSignalStrengthIcon);
        }

        public final int getActiveAutoSwitchNonDdsSubId() {
            return this.activeAutoSwitchNonDdsSubId;
        }

        public final int getActiveDataSubId() {
            return this.activeDataSubId;
        }

        public final boolean getActiveNetworkIsCellular() {
            return this.activeNetworkIsCellular;
        }

        public final int getCurrentSatelliteState() {
            return this.currentSatelliteState;
        }

        public final Drawable getDefaultSubSignalStrengthIcon() {
            return this.defaultSubSignalStrengthIcon;
        }

        public final boolean getHasActiveSubIdOnDds() {
            return this.hasActiveSubIdOnDds;
        }

        public final boolean getHasEthernet() {
            return this.hasEthernet;
        }

        public final boolean getShouldUpdateMobileNetwork() {
            return this.shouldUpdateMobileNetwork;
        }

        public final boolean getShowAllWifiInList() {
            return this.showAllWifiInList;
        }

        public final int hashCode() {
            int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.currentSatelliteState, MonoSpline$$ExternalSyntheticOutline0.m(this.activeDataSubId, MonoSpline$$ExternalSyntheticOutline0.m(this.activeAutoSwitchNonDdsSubId, ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isAirplaneModeEnabled) * 31, 31, this.hasEthernet), 31, this.shouldUpdateMobileNetwork), 31, this.activeNetworkIsCellular), 31, this.isCarrierNetworkActive), 31, this.isWifiEnabled), 31, this.hasActiveSubIdOnDds), 31, this.isDeviceLocked), 31, this.isWifiScanEnabled), 31, this.isHeadlessSystemUser), 31, this.showAllWifiInList), 31), 31), 31);
            Drawable drawable = this.defaultSubSignalStrengthIcon;
            return iM + (drawable == null ? 0 : drawable.hashCode());
        }

        public String toString() {
            Drawable drawable = this.defaultSubSignalStrengthIcon;
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("InternetContent(isAirplaneModeEnabled=", ", hasEthernet=", ", shouldUpdateMobileNetwork=", this.isAirplaneModeEnabled, this.hasEthernet);
            KeyguardLogger$$ExternalSyntheticOutline0.m(", activeNetworkIsCellular=", ", isCarrierNetworkActive=", sbM, this.shouldUpdateMobileNetwork, this.activeNetworkIsCellular);
            KeyguardLogger$$ExternalSyntheticOutline0.m(", isWifiEnabled=", ", hasActiveSubIdOnDds=", sbM, this.isCarrierNetworkActive, this.isWifiEnabled);
            KeyguardLogger$$ExternalSyntheticOutline0.m(", isDeviceLocked=", ", isWifiScanEnabled=", sbM, this.hasActiveSubIdOnDds, this.isDeviceLocked);
            KeyguardLogger$$ExternalSyntheticOutline0.m(", isHeadlessSystemUser=", ", showAllWifiInList=", sbM, this.isWifiScanEnabled, this.isHeadlessSystemUser);
            PromptIconState$$ExternalSyntheticOutline0.m(this.activeAutoSwitchNonDdsSubId, ", activeAutoSwitchNonDdsSubId=", ", activeDataSubId=", sbM, this.showAllWifiInList);
            RectList$$ExternalSyntheticOutline0.m(this.activeDataSubId, this.currentSatelliteState, ", currentSatelliteState=", ", defaultSubSignalStrengthIcon=", sbM);
            sbM.append(drawable);
            sbM.append(")");
            return sbM.toString();
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public InternetContent() {
            boolean z = false;
            this(32767, z, z, z);
        }

        public InternetContent(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, int i, int i2, int i3, Drawable drawable) {
            this.isAirplaneModeEnabled = z;
            this.hasEthernet = z2;
            this.shouldUpdateMobileNetwork = z3;
            this.activeNetworkIsCellular = z4;
            this.isCarrierNetworkActive = z5;
            this.isWifiEnabled = z6;
            this.hasActiveSubIdOnDds = z7;
            this.isDeviceLocked = z8;
            this.isWifiScanEnabled = z9;
            this.isHeadlessSystemUser = z10;
            this.showAllWifiInList = z11;
            this.activeAutoSwitchNonDdsSubId = i;
            this.activeDataSubId = i2;
            this.currentSatelliteState = i3;
            this.defaultSubSignalStrengthIcon = drawable;
        }
    }
}
