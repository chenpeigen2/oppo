package com.oplus.systemui.volume;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import android.os.VibrationEffect;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothCallback;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.systemui.DejankUtils;
import com.android.systemui.Dumpable;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.VolumeDialog;
import com.android.systemui.plugins.VolumeDialogController;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.settings.UserContextProvider;
import com.android.systemui.statusbar.policy.AccessibilityManagerWrapper;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.topui.TopUiController;
import com.android.systemui.util.JankUtils;
import com.android.systemui.volume.ConfigurableTexts;
import com.android.systemui.volume.Events;
import com.android.systemui.volume.OplusVolumeControllerEx;
import com.android.wm.shell.hierarchy.updates.HierarchySnapshot;
import com.android.wm.shell.windowdecor.common.ThemeUtilsKt;
import com.coui.appcompat.animation.COUISpringInterpolator;
import com.coui.appcompat.slideview.COUISlideDeleteAnimation$$ExternalSyntheticOutline0;
import com.google.android.setupdesign.view.GradientCircularProgressIndicator;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.osense.OsenseResClient;
import com.oplus.osense.info.OsenseSaRequest;
import com.oplus.systemui.opthreekey.observer.ThreeKeyStealthModeObserver;
import com.oplus.systemui.qs.OplusNoDisturbListener;
import com.oplus.systemui.qs.OplusNoDisturbObserver;
import com.oplus.systemui.volume.OplusSingleAppVolumeButtonViewController;
import com.oplus.systemui.volume.ability.IconAbility;
import com.oplus.systemui.volume.ability.VibrateAbility;
import com.oplus.systemui.volume.manager.VolumeManager;
import com.oplus.systemui.volume.manager.VolumeSupplyExportApi;
import com.oplus.systemui.volume.observer.AnimationScaleSettingsObserver;
import com.oplus.systemui.volume.repository.AudioDataRepository;
import com.oplus.systemui.volume.repository.MultiMediaRepository;
import com.oplus.systemui.volume.repository.OplusVolumeRepository;
import com.oplus.systemui.volume.repository.SafetyWarningRepository;
import com.oplus.systemui.volume.repository.SuperVolumeRepository;
import com.oplus.systemui.volume.repository.VolumeThemeRepository;
import com.oplus.systemui.volume.utils.MultiVolumeKeyStateListener;
import com.oplus.systemui.volume.utils.OplusRMChangeVibrateHelper;
import com.oplus.systemui.volume.utils.VolumeAnimUtil;
import com.oplus.systemui.volume.utils.VolumePropertyAnimationUtil;
import com.oplus.systemui.volume.utils.material.VolumeBlurLightParams;
import com.oplus.systemui.volume.utils.material.VolumeBlurManager;
import com.oplus.systemui.volume.view.OplusVolumeDialogView;
import com.oplus.systemui.volume.view.OplusVolumeRow;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.feature.VolumeFeatureOption;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.Util;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusVolumeDialogImpl implements VolumeDialog, ConfigurationController.ConfigurationListener, BluetoothCallback, Dumpable, OplusNoDisturbObserver, OplusVolumeDialogInterface {
    public static final int RINGER_MODE_MIN_LEVEL;
    public boolean firstShowUI;
    public boolean isAnimationStart;
    public OplusVolumeDialogImpl$$ExternalSyntheticLambda3 mA11yServicesStateChangeListener;
    public AccessibilityManagerWrapper mAccessibilityMgr;
    public int mActiveStream;
    public AudioDataRepository mAudioDataRepository;
    public AudioManager mAudioManager;
    public boolean mAutomute;
    public LocalBluetoothManager mBluetoothManager;
    public boolean mConfigChanged;
    public ConfigurationController mConfigurationController;
    public Context mContext;
    public VolumeDialogController mController;
    public boolean mDelaySliderShowForUserSwitch;
    public DeviceProvisionedController mDeviceProvisionedController;
    public boolean mDialogShowingForMultiMedia;
    public SparseBooleanArray mDynamic;
    public boolean mExpanded;
    public boolean mExternalExpandSystemPanel;
    public H mHandler;
    public boolean mHasSeenODICaptionsTooltip;
    public IconAbility mIconAbility;
    public int mInterruptTimeoutReasonCode;
    public boolean mIsCaptionComponentEnabled;
    public boolean mIsIconClicked;
    public boolean mIsMultiRowShowing;
    public KeyguardManager mKeyguard;
    public KeyguardStateController mKeyguardStateController;
    public AnonymousClass1 mLaunchSoundSettingsAfterDismissDelay;
    public MultiMediaRepository mMultiMediaRepository;
    public int mNowScreenOrientation;
    public OplusRMChangeVibrateHelper mOplusRMChangeVibrateHelper;
    public OplusVolumeControllerEx mOplusVolumeController;
    public OplusVolumeDialogView mOplusVolumeDialogView;
    public OplusVolumeRepository mOplusVolumeRepository;
    public OplusVolumeSnackBarController mOplusVolumeSnackBarController;
    public OplusVolumeTipsControler mOplusVolumeTipsControler;
    public OsenseResClient mOsenseResClient;
    public boolean mPendingLandscapeExpandedSettingsLaunch;
    public int mPrevActiveStream;
    public boolean mPreventSeekBar;
    public long mRequest;
    public List mRows;
    public SafetyWarningRepository mSafetyWarningRepository;
    public SetTopUiRunnable mSetTopUiRunnable;
    public int mSettingsButtonClickCount;
    public String mSettingsButtonClickTime;
    public boolean mShowA11yStream;
    public boolean mSilentMode;
    public OplusSingleAppVolumeButtonViewController mSingleAppVolumeButtonViewController;
    public String mSoundSettingsActivity;
    public VolumeDialogController.State mState;
    public OplusVolumeDialogImpl$$ExternalSyntheticLambda5 mStateChangedListener;
    public SuperVolumeRepository mSuperVolumeRepository;
    public UserContextProvider mUserContextProvider;
    public OplusVolumeDialogImpl$$ExternalSyntheticLambda0 mUserSwitchDelayedSliderShow;
    public VibrateAbility mVibrateAbility;
    public OplusVolumeCaptions mVolumeDialogEx;
    public boolean mVolumeKeyHeldForSideBar;
    public VolumeManager mVolumeManager;
    public VolumeThemeRepository mVolumeThemeRepository;
    public ActivityStarter mactivityStarter;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.OplusVolumeDialogImpl$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ OplusVolumeDialogImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            OplusVolumeDialogImpl oplusVolumeDialogImpl = this.this$0;
            if (oplusVolumeDialogImpl.mPendingLandscapeExpandedSettingsLaunch) {
                oplusVolumeDialogImpl.mPendingLandscapeExpandedSettingsLaunch = false;
                if (!Util.isActivityAtTop(oplusVolumeDialogImpl.mSoundSettingsActivity)) {
                    this.this$0.mactivityStarter.startActivity(new Intent("android.settings.SOUND_SETTINGS"), true);
                } else if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", "mLaunchSoundSettingsAfterDismissDelay top activity name: " + Util.getCurrentTopActivityNameInActivityStack());
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.OplusVolumeDialogImpl$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements OplusSingleAppVolumeButtonViewController.SingleAppVolumeButtonCallback {
        public /* synthetic */ OplusVolumeDialogImpl this$0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class H extends Handler {
        public H() {
            super(Looper.getMainLooper());
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) throws Resources.NotFoundException {
            int i = message.what;
            OplusVolumeDialogImpl oplusVolumeDialogImpl = OplusVolumeDialogImpl.this;
            switch (i) {
                case 1:
                    oplusVolumeDialogImpl.showH(message.arg1, false, null);
                    break;
                case 2:
                    oplusVolumeDialogImpl.dismissH$1(message.arg1);
                    break;
                case 3:
                    oplusVolumeDialogImpl.recheckH(message.obj);
                    break;
                case 4:
                    oplusVolumeDialogImpl.recheckH(null);
                    break;
                case 5:
                    int i2 = message.arg1;
                    boolean z = message.arg2 != 0;
                    for (OplusVolumeRow oplusVolumeRow : oplusVolumeDialogImpl.mRows) {
                        if (oplusVolumeRow.getStream() == i2) {
                            oplusVolumeRow.setImportant(z);
                            break;
                        }
                    }
                    break;
                case 6:
                    oplusVolumeDialogImpl.rescheduleTimeoutH();
                    break;
                case 7:
                    oplusVolumeDialogImpl.onStateChangedH(oplusVolumeDialogImpl.mState);
                    break;
                case 8:
                    oplusVolumeDialogImpl.mVolumeKeyHeldForSideBar = false;
                    if (oplusVolumeDialogImpl.mOplusVolumeDialogView.isSliderShowing()) {
                        oplusVolumeDialogImpl.getVolumeListAdapter().startBackAim();
                    }
                    oplusVolumeDialogImpl.startKeyDownTransAnim(false);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SetTopUiRunnable implements Runnable {
        public boolean mHasTopUi;
        public StatusBarStateController mStatusBarController;
        public TopUiController mTopUiController;

        @Override // java.lang.Runnable
        public final void run() {
            OplusVolumeDialogImpl$$ExternalSyntheticLambda0 oplusVolumeDialogImpl$$ExternalSyntheticLambda0 = new OplusVolumeDialogImpl$$ExternalSyntheticLambda0(7);
            oplusVolumeDialogImpl$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            DejankUtils.whitelistIpcs(oplusVolumeDialogImpl$$ExternalSyntheticLambda0);
        }

        public void setHasTopUi(boolean z) {
            this.mHasTopUi = z;
        }

        public void setTopUiController(TopUiController topUiController) {
            this.mTopUiController = topUiController;
        }
    }

    static {
        FeatureOption.INSTANCE.getClass();
        RINGER_MODE_MIN_LEVEL = FeatureOption.isOplusAlertSlider() ? 1 : 0;
    }

    public static boolean inRangeOfView(MotionEvent motionEvent, View view) {
        if (view == null) {
            return false;
        }
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        view.getGlobalVisibleRect(rect2);
        rect2.inset(rect);
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", "is touch in view viewInfo = " + view + ", view rect = " + rect2 + ", x = " + motionEvent.getRawX() + ", y = " + motionEvent.getRawY());
        }
        return rect2.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
    }

    public final void addRow(int i, int i2, int i3, boolean z, boolean z2) {
        if (LogUtil.getNormalDebug()) {
            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i, "Adding row for stream ", LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl");
        }
        OplusVolumeRow oplusVolumeRow = new OplusVolumeRow(this.mContext, this, i, i2, i3, z, z2);
        oplusVolumeRow.initRow();
        this.mOplusVolumeDialogView.getVolumeListAdapter().addItem(oplusVolumeRow, null);
        this.mRows.add(oplusVolumeRow);
    }

    public final void checkShowGuideUi(OplusVolumeRow oplusVolumeRow) {
        VolumeDialogController.State state = this.mState;
        if (state == null) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", "checkShowGuideUi: mState == null return");
                return;
            }
            return;
        }
        int i = state.states.get(oplusVolumeRow.getStream()).level;
        if (LogUtil.getNormalDebug()) {
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "checkShowGuideUi: currentLevel=", ",lastLevel= ");
            sbM.append(oplusVolumeRow.getLastLevel());
            LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", sbM.toString());
        }
        if (this.mState.ringerModeInternal == 2 && i == oplusVolumeRow.getLastLevel() && oplusVolumeRow.getLastLevel() == RINGER_MODE_MIN_LEVEL) {
            isNeedToShowToastUi(3);
        }
        oplusVolumeRow.setLastLevel(i);
        if (this.mState.ringerModeInternal == 0 && oplusVolumeRow.getSlider().getDisabled()) {
            isNeedToShowToastUi(4);
        }
        if (this.mState.ringerModeInternal == 1 && oplusVolumeRow.getSlider().getDisabled()) {
            if (ThreeKeyStealthModeObserver.getInstance().isStealthModeOn()) {
                isNeedToShowToastUi(4);
            } else {
                isNeedToShowToastUi(5);
            }
        }
    }

    public final int computeTimeoutH$1() {
        if (this.mOplusVolumeDialogView.getMHovering()) {
            return this.mAccessibilityMgr.mAccessibilityManager.getRecommendedTimeoutMillis(16000, 4);
        }
        synchronized (this.mSafetyWarningRepository.getSafetyWarningLock()) {
            try {
                if (this.mSafetyWarningRepository.getSafetyWarning() != null) {
                    return this.mAccessibilityMgr.mAccessibilityManager.getRecommendedTimeoutMillis(5000, 6);
                }
                boolean z = this.mExpanded;
                AccessibilityManagerWrapper accessibilityManagerWrapper = this.mAccessibilityMgr;
                return z ? accessibilityManagerWrapper.mAccessibilityManager.getRecommendedTimeoutMillis(5000, 4) : accessibilityManagerWrapper.mAccessibilityManager.getRecommendedTimeoutMillis(3000, 4);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.systemui.plugins.VolumeDialog
    public final void destroy() {
        this.mHandler.removeCallbacksAndMessages(null);
        OplusNoDisturbListener.getInstance().removeObserver(this.mContext, this);
        this.mConfigurationController.removeCallback(this);
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (VolumeFeatureOption.INSTANCE.getSFlavorOneMultiMediaDevice()) {
            MultiVolumeKeyStateListener.Companion.getInstance(this.mContext).unregisterKeyEvent(this.mContext);
        }
        LocalBluetoothManager localBluetoothManager = this.mBluetoothManager;
        if (localBluetoothManager != null) {
            localBluetoothManager.getEventManager().unregisterCallback(this);
        }
        this.mAudioDataRepository.destroy();
        this.mMultiMediaRepository.destroy();
        OplusSingleAppVolumeButtonViewController oplusSingleAppVolumeButtonViewController = this.mSingleAppVolumeButtonViewController;
        if (oplusSingleAppVolumeButtonViewController != null) {
            oplusSingleAppVolumeButtonViewController.destroy();
        }
        DeviceStateController.getInstance().removeCallback(this.mStateChangedListener);
        AccessibilityManagerWrapper accessibilityManagerWrapper = this.mAccessibilityMgr;
        if (accessibilityManagerWrapper != null) {
            accessibilityManagerWrapper.mAccessibilityManager.removeAccessibilityServicesStateChangeListener(this.mA11yServicesStateChangeListener);
        }
    }

    public final void dismiss(int i) {
        OplusVolumeSeekBar onlyRow;
        if (i == 1 && !this.mExpanded && this.mVolumeKeyHeldForSideBar && (onlyRow = getOnlyRow()) != null && (onlyRow.mThickType == 1 || onlyRow.getHasEnlarge())) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolume-Anim", "dismiss TOUCH_OUTSIDE ignored: volume key held And side thin Anim running");
            }
        } else {
            if (i == 4) {
                this.mInterruptTimeoutReasonCode = i;
            }
            this.mHandler.obtainMessage(2, i, 0).sendToTarget();
        }
    }

    public final void dismissH$1(int i) {
        this.mDelaySliderShowForUserSwitch = false;
        this.mHandler.removeCallbacks(this.mUserSwitchDelayedSliderShow);
        this.mVolumeKeyHeldForSideBar = false;
        synchronized (this.mSafetyWarningRepository.getSafetyWarningLock()) {
            try {
                if (this.mSafetyWarningRepository.getSafetyWarning() != null && this.mSafetyWarningRepository.getSafetyWarning().getSafetyWarningDialog() != null) {
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", "SafetyWarning dismissed");
                    }
                    this.mSafetyWarningRepository.getSafetyWarning().getSafetyWarningDialog().dismiss();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.mSingleAppVolumeButtonViewController.isShowing()) {
            this.mSingleAppVolumeButtonViewController.hide();
        } else {
            this.mOplusVolumeDialogView.dismissH(i);
        }
        this.mHandler.removeMessages(2);
        this.mHandler.removeMessages(1);
        this.mInterruptTimeoutReasonCode = -1;
        this.mExpanded = false;
        VolumeSupplyExportApi.INSTANCE.notifyVolumeDialogIsExpandChanged();
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        H h = this.mHandler;
        final int i = 0;
        if (strArr != null) {
            for (String str : strArr) {
                if ("expand_sys_panel".equals(str)) {
                    h.post(new Runnable() { // from class: com.oplus.systemui.volume.OplusVolumeDialogImpl$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i) {
                                case 0:
                                    VolumeSupplyExportApi.showVolumePanel(0);
                                    break;
                                default:
                                    VolumeSupplyExportApi.showVolumePanel(1);
                                    break;
                            }
                        }
                    });
                    printWriter.println("scheduled VolumeSupplyExportApi.showVolumePanel(PANEL_TYPE_SYSTEM)");
                    return;
                }
            }
        }
        if (strArr != null) {
            for (String str2 : strArr) {
                if ("expand_app_panel".equals(str2)) {
                    final int i2 = 1;
                    h.post(new Runnable() { // from class: com.oplus.systemui.volume.OplusVolumeDialogImpl$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i2) {
                                case 0:
                                    VolumeSupplyExportApi.showVolumePanel(0);
                                    break;
                                default:
                                    VolumeSupplyExportApi.showVolumePanel(1);
                                    break;
                            }
                        }
                    });
                    printWriter.println("scheduled VolumeSupplyExportApi.showVolumePanel(PANEL_TYPE_APP)");
                    return;
                }
            }
        }
        printWriter.println("OplusVolumeDialogImpl state:");
        printWriter.print("  mShowing: ");
        printWriter.println(this.mOplusVolumeDialogView.isSliderShowing());
        printWriter.print("  mActiveStream: ");
        printWriter.println(this.mActiveStream);
        printWriter.print("  mDynamic: ");
        printWriter.println(this.mDynamic);
        printWriter.print("  mAutomute: ");
        printWriter.println(this.mAutomute);
        printWriter.print("  mSilentMode: ");
        printWriter.println(this.mSilentMode);
        printWriter.print(" mExpanded: ");
        printWriter.println(this.mExpanded);
        printWriter.print(" isShouldShow: ");
        printWriter.println(this.mOplusVolumeRepository.shouldShow());
        printWriter.print(" isShowVolumeSeekbar: ");
        printWriter.println(this.mVolumeManager.isShowVolumeSeekbar(false));
        if (this.mState != null) {
            printWriter.print(" mState: ");
            printWriter.println(this.mState.toString());
        }
        printWriter.println("  debug: dumpsys ... OplusVolumeDialogImpl expand_sys_panel");
        printWriter.println("  debug: dumpsys ... OplusVolumeDialogImpl expand_app_panel");
    }

    public final void expandPanel() {
        LogUtil.i(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", "expandPanel");
        if (this.mOplusVolumeDialogView.isDismissing()) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", "already dismiss");
            }
        } else {
            markPanelExpanded();
            this.mOplusVolumeDialogView.performPanelExpand(false, false);
            rescheduleTimeoutH();
        }
    }

    public final void expandPanelFromExternal(boolean z) {
        if (this.mExpanded || this.mOplusVolumeDialogView.isDismissing()) {
            return;
        }
        getVolumeListAdapter().setPanelType(this.mExternalExpandSystemPanel);
        markPanelExpanded();
        this.mOplusVolumeDialogView.performPanelExpand(true, z);
        if (this.mExternalExpandSystemPanel) {
            ArrayList<OplusVolumeRow> panelShowList = getVolumeListAdapter().getPanelShowList();
            if (panelShowList != null && !panelShowList.isEmpty()) {
                ArrayList arrayList = new ArrayList(panelShowList.size());
                int size = panelShowList.size();
                int i = 0;
                while (i < size) {
                    OplusVolumeRow oplusVolumeRow = panelShowList.get(i);
                    i++;
                    arrayList.add(Integer.valueOf(oplusVolumeRow.getStream()));
                }
                this.mOplusVolumeController.updateAudibleStreamVolume(arrayList);
            }
        } else {
            this.mOplusVolumeDialogView.applyAppPanelExpandWindowFlags();
        }
        rescheduleTimeoutH();
    }

    public final OplusVolumeRow findRow(int i) {
        for (OplusVolumeRow oplusVolumeRow : this.mRows) {
            if (oplusVolumeRow.getStream() == i) {
                return oplusVolumeRow;
            }
        }
        return null;
    }

    public OplusVolumeRow getActiveRow() {
        for (OplusVolumeRow oplusVolumeRow : this.mRows) {
            if (oplusVolumeRow.getStream() == this.mActiveStream) {
                return oplusVolumeRow;
            }
        }
        for (OplusVolumeRow oplusVolumeRow2 : this.mRows) {
            if (oplusVolumeRow2.getStream() == 3) {
                return oplusVolumeRow2;
            }
        }
        return (OplusVolumeRow) ((ArrayList) this.mRows).getFirst();
    }

    public LayoutInflater getDialogInflater() {
        return this.mOplusVolumeDialogView.getVolumeDialog().getLayoutInflater();
    }

    public Boolean getExpandedState() {
        return Boolean.valueOf(this.mExpanded);
    }

    public OplusVolumeSeekBar getOnlyRow() {
        ArrayList<View> visRows = this.mOplusVolumeDialogView.getVisRows();
        if (!this.mDialogShowingForMultiMedia || this.mExpanded || visRows.size() != 1) {
            return null;
        }
        View view = (View) visRows.getFirst();
        if (view instanceof ViewGroup) {
            return (OplusVolumeSeekBar) view.findViewById(R.id.row_slider);
        }
        return null;
    }

    public OplusVolumeCaptions getOplusVolumeCaptionEx() {
        if (this.mVolumeDialogEx == null) {
            this.mVolumeDialogEx = new OplusVolumeCaptions();
        }
        return this.mVolumeDialogEx;
    }

    public VolumeListAdapter getVolumeListAdapter() {
        return this.mOplusVolumeDialogView.getVolumeListAdapter();
    }

    @Override // com.android.systemui.plugins.VolumeDialog
    public final void init(int i, VolumeDialog.Callback callback) throws Resources.NotFoundException {
        OplusVolumeDialogView oplusVolumeDialogView = new OplusVolumeDialogView(this.mContext, this);
        this.mOplusVolumeDialogView = oplusVolumeDialogView;
        oplusVolumeDialogView.initDialog();
        AnimationScaleSettingsObserver.Companion.getInstance().registerObserver(this.mContext);
        this.mController.getState();
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", "OplusVolumeDialogImpl init");
        }
        OplusNoDisturbListener.getInstance().addObserver(this.mContext, this);
        this.mConfigurationController.addCallback(this);
        MultiVolumeKeyStateListener.Companion.getInstance(this.mContext).registerKeyEvent(this.mContext);
        LocalBluetoothManager localBluetoothManager = this.mBluetoothManager;
        if (localBluetoothManager != null) {
            localBluetoothManager.getEventManager().registerCallback(this);
        }
        DeviceStateController.getInstance().addCallback(this.mStateChangedListener);
        AccessibilityManagerWrapper accessibilityManagerWrapper = this.mAccessibilityMgr;
        if (accessibilityManagerWrapper != null) {
            accessibilityManagerWrapper.mAccessibilityManager.addAccessibilityServicesStateChangeListener(this.mA11yServicesStateChangeListener);
            H h = this.mHandler;
            OplusVolumeDialogImpl$$ExternalSyntheticLambda0 oplusVolumeDialogImpl$$ExternalSyntheticLambda0 = new OplusVolumeDialogImpl$$ExternalSyntheticLambda0(0);
            oplusVolumeDialogImpl$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            h.post(oplusVolumeDialogImpl$$ExternalSyntheticLambda0);
        }
        OplusSingleAppVolumeButtonViewController oplusSingleAppVolumeButtonViewController = new OplusSingleAppVolumeButtonViewController(this.mContext);
        this.mSingleAppVolumeButtonViewController = oplusSingleAppVolumeButtonViewController;
        if (!oplusSingleAppVolumeButtonViewController.isInitialized) {
            oplusSingleAppVolumeButtonViewController.init();
            OplusSingleAppVolumeButtonViewController oplusSingleAppVolumeButtonViewController2 = this.mSingleAppVolumeButtonViewController;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            oplusSingleAppVolumeButtonViewController2.setCallback(anonymousClass2);
        }
        this.mOplusVolumeDialogView.addSingleAppVolumeButtonController(this.mSingleAppVolumeButtonViewController.getContainerView());
    }

    public final void isNeedToShowToastUi(int i) {
        OplusVolumeTipsControler oplusVolumeTipsControler = this.mOplusVolumeTipsControler;
        Context context = this.mContext;
        if (i == 3) {
            oplusVolumeTipsControler.showToast(context, this.mExpanded, R.string.threekey_volume_guide_dialog_close_ring_msg);
        } else {
            oplusVolumeTipsControler.showToast(context, this.mExpanded, R.string.threekey_volume_guide_dialog_recover_ring_msg);
        }
    }

    public final boolean isShowing() {
        return this.mOplusVolumeDialogView.getVolumeDialog().isShowing();
    }

    public final void markPanelExpanded() {
        this.mExpanded = true;
        this.mOplusVolumeController.setPanelExpandedSysUiFlag(true);
        VolumeSupplyExportApi.INSTANCE.notifyVolumeDialogIsExpandChanged();
        VolumeDialogController.State state = this.mState;
        if (state != null && state.zenMode == 1 && state.disallowMedia) {
            this.mOplusVolumeTipsControler.setLongTip(this.mContext.getString(R.string.do_not_disturb_turned_on), 630L, 0L);
        }
    }

    @Override // com.oplus.systemui.volume.OplusVolumeDialogInterface
    public final void onAccessibilityModeChanged(Boolean bool) {
        this.mShowA11yStream = bool != null && bool.booleanValue();
        if (LogUtil.getNormalDebug()) {
            ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", new StringBuilder("onAccessibilityModeChanged mShowA11yStream="), this.mShowA11yStream);
        }
        if (this.mOplusVolumeDialogView != null && !this.mRows.isEmpty()) {
            OplusVolumeRow activeRow = getActiveRow();
            if (this.mShowA11yStream || 10 != activeRow.getStream()) {
                this.mOplusVolumeDialogView.updateRowsH(activeRow, true);
                return;
            } else {
                dismissH$1(7);
                return;
            }
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", "return mOplusVolumeDialogView=" + this.mOplusVolumeDialogView + " ,mRows:" + ((ArrayList) this.mRows).size());
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        Trace.traceBegin(4096L, "OplusVolumeDialogImpl_onConfigChanged");
        this.mExpanded = false;
        this.mOplusVolumeDialogView.onConfigChanged(configuration);
        Trace.traceEnd(4096L);
    }

    public final void onDistrubModeChange(VolumeDialogController.State state) {
        this.mState = state;
        if (state.zenMode == 1 && state.disallowMedia && this.mExpanded) {
            this.mOplusVolumeTipsControler.setLongTip(this.mContext.getString(R.string.do_not_disturb_turned_on), 200L, 0L);
            return;
        }
        boolean z = this.mExpanded;
        OplusVolumeTipsControler oplusVolumeTipsControler = this.mOplusVolumeTipsControler;
        if (z) {
            oplusVolumeTipsControler.setLongTip(null, 100L, 0L);
        } else {
            oplusVolumeTipsControler.clearTip();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a0  */
    @Override // com.oplus.systemui.volume.OplusVolumeDialogInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStateChangedH(com.android.systemui.plugins.VolumeDialogController.State r13) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.volume.OplusVolumeDialogImpl.onStateChangedH(com.android.systemui.plugins.VolumeDialogController$State):void");
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onThemeChanged() {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", "theme change");
        }
        this.mConfigChanged = true;
        this.mOplusVolumeDialogView.onThemeChanged();
        this.mVolumeThemeRepository.refreshThemeDrawableState();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onUiModeChanged() {
        this.mContext.getTheme().applyStyle(this.mContext.getThemeResId(), true);
    }

    public final void osenseSaRequest() {
        setHasTopUi(true);
        this.mRequest = this.mOsenseResClient.osenseSetSceneAction(new OsenseSaRequest("", "OSENSE_ACTION_SHOW_VOLUME_DIALOG", 0));
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", "showVolumeDialog; mRequest: " + this.mRequest);
        }
    }

    public final void performTouchDownAnim() {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolume-Anim", "onTouchDown: mExpanded:" + this.mExpanded + ",getVisRows().size():" + this.mOplusVolumeDialogView.getVisRows().size());
        }
        startThickAnim(false);
        if (this.mExpanded || this.mOplusVolumeDialogView.getVisRows().size() != 1) {
            return;
        }
        float dimensionPixelOffset = this.mOplusVolumeDialogView.getNewContext().getResources().getDimensionPixelOffset(R.dimen.volume_vertical_seek_bar_height) * 0.33f;
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isOplusVolumeKeyInRight()) {
            dimensionPixelOffset *= -1.0f;
        }
        startTouchScaleAnim(true, dimensionPixelOffset, 1.1f, null);
    }

    public final void performTouchUpAnim() {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolume-Anim", "onTouchUp: mExpanded:" + this.mExpanded + ",getVisRows().size():" + this.mOplusVolumeDialogView.getVisRows().size());
        }
        OplusVolumeDialogImpl$$ExternalSyntheticLambda0 oplusVolumeDialogImpl$$ExternalSyntheticLambda0 = new OplusVolumeDialogImpl$$ExternalSyntheticLambda0(1);
        oplusVolumeDialogImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        if (this.mExpanded || this.mOplusVolumeDialogView.getVisRows().size() != 1) {
            oplusVolumeDialogImpl$$ExternalSyntheticLambda0.run();
        } else {
            startTouchScaleAnim(false, 0.0f, 1.0f, oplusVolumeDialogImpl$$ExternalSyntheticLambda0);
        }
    }

    public final void recheckH(Object obj) {
        IconAbility iconAbility = this.mIconAbility;
        if (obj == null) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", "recheckH ALL");
            }
            trimObsoleteH();
            Iterator it = this.mRows.iterator();
            while (it.hasNext()) {
                iconAbility.updateVolumeRowH((OplusVolumeRow) it.next(), false, this.mState);
            }
            return;
        }
        if (obj instanceof OplusVolumeRow) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", "recheckH " + ((OplusVolumeRow) obj).getStream());
            }
            iconAbility.updateVolumeRowH((OplusVolumeRow) obj, false, this.mState);
        }
    }

    public final void refreshRows(VolumeDialogController.State state) {
        int i = this.mActiveStream;
        int i2 = state.activeStream;
        boolean z = i != i2;
        if (z) {
            this.mPrevActiveStream = i;
            this.mActiveStream = i2;
        }
        OplusVolumeRow activeRow = getActiveRow();
        if (!this.mOplusVolumeDialogView.isSliderShowing()) {
            if (z) {
                this.mOplusVolumeDialogView.updateRowsH(activeRow, true);
            }
        } else {
            this.mOplusVolumeDialogView.updateRowsH(activeRow, true);
            if (z) {
                rescheduleTimeoutH();
            }
        }
    }

    public final void rescheduleTimeoutH() {
        this.mHandler.removeMessages(2);
        int i = this.mInterruptTimeoutReasonCode;
        if (i != -1) {
            dismissH$1(i);
            return;
        }
        int iComputeTimeoutH$1 = computeTimeoutH$1();
        synchronized (this.mSafetyWarningRepository.getSafetyWarningLock()) {
            try {
                if (this.mSafetyWarningRepository.getSafetyWarning() == null) {
                    H h = this.mHandler;
                    h.sendMessageDelayed(h.obtainMessage(2, 3, 0), iComputeTimeoutH$1);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.mController.userActivity();
    }

    public final void resetRowTrackingState() {
        for (OplusVolumeRow oplusVolumeRow : this.mRows) {
            if (oplusVolumeRow.getTracking()) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", "reset row(" + oplusVolumeRow.getStream() + ") tracking to false");
                }
                oplusVolumeRow.setTracking(false);
            }
        }
    }

    public void setAutomute(boolean z) {
        if (this.mAutomute == z) {
            return;
        }
        this.mAutomute = z;
        this.mHandler.sendEmptyMessage(4);
    }

    public void setHasTopUi(boolean z) {
        SetTopUiRunnable setTopUiRunnable = this.mSetTopUiRunnable;
        setTopUiRunnable.setHasTopUi(z);
        H h = this.mHandler;
        h.removeCallbacks(setTopUiRunnable);
        if (z) {
            setTopUiRunnable.run();
        } else {
            h.postDelayed(setTopUiRunnable, 1500L);
        }
    }

    public void setScoMaxLevel(boolean z) {
        this.mOplusVolumeController.setScoMaxLevel(z);
    }

    public void setSilentMode(boolean z) {
        if (this.mSilentMode == z) {
            return;
        }
        this.mSilentMode = z;
        this.mHandler.sendEmptyMessage(4);
    }

    public void setVolumeChangedAndFromKey(Boolean bool) {
        this.mOplusVolumeSnackBarController.setVolumeChangedAndFromKey(bool.booleanValue());
    }

    public final boolean shouldBeVisibleH(OplusVolumeRow oplusVolumeRow, OplusVolumeRow oplusVolumeRow2, boolean z) {
        StringBuilder sb = new StringBuilder("shouldBeVisibleH stream=");
        sb.append(oplusVolumeRow2.getStream());
        sb.append(" ,isMusicActive = ");
        AudioDataRepository audioDataRepository = this.mAudioDataRepository;
        sb.append(((AudioDataRepository.AudioState) audioDataRepository.getAudioState().getValue()).isMusicActive);
        sb.append(" ,row.stream=");
        sb.append(oplusVolumeRow.getStream());
        sb.append(" ,row.important=");
        sb.append(oplusVolumeRow.getImportant());
        sb.append(" ,isExpand=");
        sb.append(z);
        sb.append(" ,mAudioMode=");
        sb.append(((AudioDataRepository.AudioState) audioDataRepository.getAudioState().getValue()).getMode());
        sb.append(" ,mShowA11yStream=");
        sb.append(this.mShowA11yStream);
        sb.append(" ,hasActiveDynamicStream=");
        sb.append(this.mDynamic.get(this.mActiveStream, false));
        sb.append(" ,mIsStreamInBluetoothSco=");
        sb.append(((AudioDataRepository.AudioState) audioDataRepository.getAudioState().getValue()).isStreamInBluetoothSco);
        LogUtil.i(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", sb.toString());
        return oplusVolumeRow.getStream() == 10 ? this.mShowA11yStream : oplusVolumeRow.isMultiMediaVolume || (oplusVolumeRow2.getStream() == 10 && oplusVolumeRow.getStream() == this.mPrevActiveStream) || (!(oplusVolumeRow.getStream() == 4 && z && (audioDataRepository.isAudioCallMode(this.mActiveStream) || this.mShowA11yStream)) && (!(oplusVolumeRow.getStream() == 5 && z && audioDataRepository.isAudioCallMode(this.mActiveStream) && this.mShowA11yStream) && (!(z && oplusVolumeRow.getStream() == 11) && ((!z || oplusVolumeRow.getStream() < 100) && ((oplusVolumeRow.getStream() == oplusVolumeRow2.getStream()) || ((((AudioDataRepository.AudioState) audioDataRepository.getAudioState().getValue()).isMusicActive && ((oplusVolumeRow2.getStream() == 0 && oplusVolumeRow.getStream() == 3) || (oplusVolumeRow2.getStream() == 3 && audioDataRepository.isAudioCallMode(this.mActiveStream) && oplusVolumeRow.getStream() == 0))) || (z && (oplusVolumeRow.getImportant() || (audioDataRepository.isAudioCallMode(this.mActiveStream) && oplusVolumeRow.getStream() == 0)))))))));
    }

    public final void showH(int i, boolean z, OplusVolumeDialogImpl$$ExternalSyntheticLambda0 oplusVolumeDialogImpl$$ExternalSyntheticLambda0) throws Resources.NotFoundException {
        int i2;
        OplusVolumeDialogImpl$$ExternalSyntheticLambda0 oplusVolumeDialogImpl$$ExternalSyntheticLambda02 = this.mUserSwitchDelayedSliderShow;
        IconAbility iconAbility = this.mIconAbility;
        AudioDataRepository audioDataRepository = this.mAudioDataRepository;
        VolumeDialogController volumeDialogController = this.mController;
        H h = this.mHandler;
        this.mIsIconClicked = false;
        boolean zShouldShow = this.mOplusVolumeRepository.shouldShow();
        boolean zIsShowVolumeSeekbar = this.mVolumeManager.isShowVolumeSeekbar(oplusVolumeDialogImpl$$ExternalSyntheticLambda0 != null);
        if (!zShouldShow || !zIsShowVolumeSeekbar) {
            LogUtil.i(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("showH return  shouldShow:", " ,isShowVolumeSeekbar:", zShouldShow, zIsShowVolumeSeekbar));
            return;
        }
        Trace.traceBegin(8L, "OplusVolumeDialogImpl#showH");
        this.mOplusVolumeDialogView.prepareForDialogShow();
        OplusSysUiSchedMgr.getInstance().schedForVolumeDialog(true);
        OplusVolumeRow activeRow = getActiveRow();
        StringBuilder sb = new StringBuilder("showH r=");
        String[] strArr = Events.SHOW_REASONS;
        sb.append(i < strArr.length ? strArr[i] : strArr[0]);
        sb.append(", mExpanded = ");
        sb.append(this.mExpanded);
        sb.append(", activeRow.stream: ");
        sb.append(activeRow.getStream());
        sb.append(", sldierShowing: ");
        sb.append(this.mOplusVolumeDialogView.isSliderShowing());
        sb.append(", singleAppVolumeButtonViewController.isShowing = ");
        sb.append(this.mSingleAppVolumeButtonViewController.isShowing());
        sb.append(", isOplusSuperVolume = ");
        VolumeFeatureOption.INSTANCE.getClass();
        sb.append(VolumeFeatureOption.isOplusSuperVolume());
        sb.append(", mIsMusicActive = ");
        sb.append(((AudioDataRepository.AudioState) audioDataRepository.getAudioState().getValue()).isMusicActive);
        sb.append(", audioMode = ");
        sb.append(((AudioDataRepository.AudioState) audioDataRepository.getAudioState().getValue()).getMode());
        sb.append(", isStreamInBluetoothSco = ");
        KeyguardLogger$$ExternalSyntheticOutline0.m(", preventSeekBar = ", ", expandWhenReady = ", sb, ((AudioDataRepository.AudioState) audioDataRepository.getAudioState().getValue()).isStreamInBluetoothSco, z);
        sb.append(oplusVolumeDialogImpl$$ExternalSyntheticLambda0 != null);
        sb.append(", mVerticalRowIconParent.visible = ");
        sb.append(this.mOplusVolumeDialogView.getMVerticalRowIconParent().getVisibility());
        LogUtil.i(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", sb.toString());
        OplusVolumeControllerEx oplusVolumeControllerEx = this.mOplusVolumeController;
        if (oplusVolumeControllerEx.getUserSwitch()) {
            LogUtil.i(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", "UserSwitch getState");
            this.mSingleAppVolumeButtonViewController.onUserSwitched();
            this.mOplusVolumeSnackBarController.onUserSwitchChange();
            volumeDialogController.getState();
            oplusVolumeControllerEx.setUserSwitch(false);
            i2 = 1;
            this.mDelaySliderShowForUserSwitch = true;
        } else {
            i2 = 1;
            if (this.firstShowUI) {
                LogUtil.i(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", "firstShowUI getState");
                this.firstShowUI = false;
                volumeDialogController.getState();
            }
        }
        h.removeMessages(i2);
        rescheduleTimeoutH();
        if (this.mConfigChanged) {
            this.mOplusVolumeDialogView.initDialog();
            this.mOplusVolumeDialogView.addSingleAppVolumeButtonController(this.mSingleAppVolumeButtonViewController.getContainerView());
            ConfigurableTexts mConfigurableTexts = this.mOplusVolumeDialogView.getMConfigurableTexts();
            if (!mConfigurableTexts.mTexts.isEmpty()) {
                ((TextView) mConfigurableTexts.mTexts.keyAt(0)).post(mConfigurableTexts.mUpdateAll);
            }
            this.mSingleAppVolumeButtonViewController.onConfigurationChanged();
            this.mConfigChanged = false;
        }
        if (!isShowing()) {
            this.mOplusVolumeDialogView.beginGfxScene(this.mContext, oplusVolumeDialogImpl$$ExternalSyntheticLambda0 != null ? 302 : HierarchySnapshot.CHANGED_INSETS);
            this.mOplusVolumeDialogView.getVolumeDialog().show();
        }
        this.mDialogShowingForMultiMedia = true;
        if (oplusVolumeDialogImpl$$ExternalSyntheticLambda0 != null) {
            this.mSingleAppVolumeButtonViewController.hideImmediately(false);
            if (VolumeFeatureOption.isOplusSuperVolume()) {
                iconAbility.updateVolumeRowH(activeRow, false, this.mState);
            }
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isOplusAlertSlider() && (activeRow.getStream() == 2 || activeRow.getStream() == 5)) {
                checkShowGuideUi(activeRow);
            }
            this.mPreventSeekBar = false;
            osenseSaRequest();
            this.mNowScreenOrientation = this.mContext.getResources().getConfiguration().orientation;
            volumeDialogController.getState();
            if (this.mDelaySliderShowForUserSwitch) {
                this.mDelaySliderShowForUserSwitch = false;
                h.removeCallbacks(oplusVolumeDialogImpl$$ExternalSyntheticLambda02);
            }
            this.mOplusVolumeDialogView.prepareDirectPanelExpand(oplusVolumeDialogImpl$$ExternalSyntheticLambda0);
            volumeDialogController.notifyVisible(true);
            volumeDialogController.getCaptionsComponentState(false);
            Events.writeEvent(0, Integer.valueOf(i), Boolean.valueOf(this.mKeyguard.isKeyguardLocked()));
            Trace.traceEnd(8L);
            return;
        }
        if (!z) {
            this.mSingleAppVolumeButtonViewController.hideImmediately(false);
            if (VolumeFeatureOption.isOplusSuperVolume()) {
                iconAbility.updateVolumeRowH(activeRow, false, this.mState);
            }
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isOplusAlertSlider() && (activeRow.getStream() == 2 || activeRow.getStream() == 5)) {
                checkShowGuideUi(activeRow);
            }
            if (this.mOplusVolumeDialogView.isSliderShowing() && !this.mOplusVolumeDialogView.isDismissing()) {
                this.mOplusVolumeDialogView.setSliderState(OplusVolumeDialogView.SliderState.SHOWING);
                this.mOplusVolumeDialogView.ensureBlurForFastReshow();
                this.mVolumeKeyHeldForSideBar = true;
                startThickAnim(true);
                h.removeMessages(8);
                startKeyDownTransAnim(true);
                Message messageObtain = Message.obtain();
                messageObtain.what = 8;
                h.sendMessageDelayed(messageObtain, 300L);
                if (activeRow.getStream() == this.mActiveStream) {
                    boolean z2 = VolumeFeatureOption.isOplusSuperVolume() && activeRow.isSuperVolume && (MultiVolumeKeyStateListener.Companion.getInstance(this.mContext).getVolumeKeyCode() == 24);
                    boolean z3 = !VolumeFeatureOption.isOplusSuperVolume() && activeRow.getSs().level == activeRow.getSs().levelMax;
                    boolean z4 = activeRow.getSs().level == activeRow.getSlider().getMin();
                    if (z2 || z3 || z4) {
                        getVolumeListAdapter().startAnimAndBackAnim(activeRow.getStream());
                        getVolumeListAdapter().setAnimEnableState(true);
                    }
                }
                Trace.traceEnd(8L);
                return;
            }
            this.mPreventSeekBar = false;
            osenseSaRequest();
            this.mNowScreenOrientation = this.mContext.getResources().getConfiguration().orientation;
            if (LogUtil.getNormalDebug()) {
                ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.mNowScreenOrientation, LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", new StringBuilder("showH mNowScreenOrientation:"));
            }
            if (this.mDelaySliderShowForUserSwitch) {
                this.mDelaySliderShowForUserSwitch = false;
                h.removeCallbacks(oplusVolumeDialogImpl$$ExternalSyntheticLambda02);
                h.post(oplusVolumeDialogImpl$$ExternalSyntheticLambda02);
            } else {
                this.mOplusVolumeDialogView.showSliderVolume(activeRow);
                volumeDialogController.notifyVisible(true);
                volumeDialogController.getCaptionsComponentState(false);
            }
        } else if (!this.mOplusVolumeDialogView.isSliderShowing() && !this.mSingleAppVolumeButtonViewController.isShowing()) {
            this.mPreventSeekBar = true;
            this.mSingleAppVolumeButtonViewController.show();
        }
        Events.writeEvent(0, Integer.valueOf(i), Boolean.valueOf(this.mKeyguard.isKeyguardLocked()));
        Trace.traceEnd(8L);
        JankUtils.asyncLatencySceneEnd("system_server", 80, "dialogShow");
    }

    public final void startKeyDownTransAnim(boolean z) {
        OplusVolumeSeekBar onlyRow = getOnlyRow();
        if (onlyRow == null) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolume-Anim", "startKeyDownTransAnim toTrans:" + z + ",[seekbar = null]");
                return;
            }
            return;
        }
        boolean z2 = false;
        if (VolumeAnimUtil.enableComplexAnim(onlyRow.mContext)) {
            if (onlyRow.mTransType != z && ((z && !onlyRow.mIsTouching && onlyRow.getHasEnlarge()) || !z)) {
                z2 = true;
            }
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolume-Anim", PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("shouldTrans toTrans:", ",result:", z, z2));
            }
        } else if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolume-Anim", "shouldTrans enableComplexAnim=false");
        }
        if (z2) {
            if (LogUtil.getNormalDebug()) {
                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m("startKeyDownTransAnim toTrans:", LogUtil.TAG_VOLUME, "OplusVolume-Anim", z);
            }
            float f = (1.0f - this.mOplusVolumeDialogView.getNewContext().getResources().getFloat(R.dimen.volume_vertical_seek_bar_enlarge)) * this.mOplusVolumeDialogView.getNewContext().getResources().getDimensionPixelOffset(R.dimen.volume_vertical_seek_bar_height) * 0.5f;
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isOplusVolumeKeyInRight()) {
                f *= -1.0f;
            }
            onlyRow.doKeyDownTrans(onlyRow, f, z, z ? 1 : 0);
            View view = onlyRow.mIcon;
            if (view != null) {
                onlyRow.doKeyDownTrans(view, f, z, z ? 1 : 0);
            }
        }
    }

    public final void startThickAnim(boolean z) {
        OplusVolumeSeekBar onlyRow = getOnlyRow();
        if (onlyRow == null) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolume-Anim", "startThickAnim toThick:" + z + ",[seekbar = null]");
                return;
            }
            return;
        }
        if (onlyRow.shouldThick(z)) {
            if (LogUtil.getNormalDebug()) {
                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m("startThickAnim toThick:", LogUtil.TAG_VOLUME, "OplusVolume-Anim", z);
            }
            float f = (1.0f - this.mOplusVolumeDialogView.getNewContext().getResources().getFloat(R.dimen.volume_vertical_seek_bar_enlarge)) * this.mOplusVolumeDialogView.getNewContext().getResources().getDimensionPixelOffset(R.dimen.volume_vertical_seek_bar_height) * 0.5f;
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isOplusVolumeKeyInRight()) {
                f *= -1.0f;
            }
            float f2 = f;
            OplusVolumeDialogImpl$$ExternalSyntheticLambda10 oplusVolumeDialogImpl$$ExternalSyntheticLambda10 = new OplusVolumeDialogImpl$$ExternalSyntheticLambda10();
            oplusVolumeDialogImpl$$ExternalSyntheticLambda10.f$0 = this;
            oplusVolumeDialogImpl$$ExternalSyntheticLambda10.f$1 = z;
            VarHandle.storeStoreFence();
            long j = z ? 450L : 600L;
            COUISpringInterpolator cOUISpringInterpolator = z ? VolumeAnimUtil.VOLUME_START_THICK_INTERPOLATOR : VolumeAnimUtil.VOLUME_END_THICK_INTERPOLATOR;
            boolean z2 = false;
            if (z) {
                onlyRow.mShowText = false;
                onlyRow.invalidate();
            }
            onlyRow.startEnlargeAnim(z ? 1 : 0, j, cOUISpringInterpolator);
            int volumeBarBlurStrengthMinPx = VolumeBlurManager.getVolumeBarBlurStrengthMinPx(onlyRow.getContext());
            int volumeBarBlurStrengthMaxPx = VolumeBlurManager.getVolumeBarBlurStrengthMaxPx(onlyRow.getContext());
            float f3 = z ? 0.01f : 1.0f;
            float f4 = z ? 0.125f : 1.0f;
            if (OplusVolumeSeekBar.sIsDefaultVolumeTheme && VolumeBlurLightParams.isLightEnabled(onlyRow.getContext(), OplusVolumeSeekBar.sIsDefaultVolumeTheme)) {
                z2 = true;
            }
            float f5 = onlyRow.mPlatformBlurStrokeWidthScale;
            float f6 = onlyRow.mPlatformOuterShadowScale;
            OplusVolumeSeekBar$$ExternalSyntheticLambda5 oplusVolumeSeekBar$$ExternalSyntheticLambda5 = new OplusVolumeSeekBar$$ExternalSyntheticLambda5();
            oplusVolumeSeekBar$$ExternalSyntheticLambda5.f$0 = onlyRow;
            oplusVolumeSeekBar$$ExternalSyntheticLambda5.f$1 = z2;
            oplusVolumeSeekBar$$ExternalSyntheticLambda5.f$2 = f5;
            oplusVolumeSeekBar$$ExternalSyntheticLambda5.f$3 = f3;
            oplusVolumeSeekBar$$ExternalSyntheticLambda5.f$4 = f6;
            oplusVolumeSeekBar$$ExternalSyntheticLambda5.f$5 = f4;
            oplusVolumeSeekBar$$ExternalSyntheticLambda5.f$6 = f2;
            oplusVolumeSeekBar$$ExternalSyntheticLambda5.f$7 = volumeBarBlurStrengthMinPx;
            oplusVolumeSeekBar$$ExternalSyntheticLambda5.f$8 = volumeBarBlurStrengthMaxPx;
            VarHandle.storeStoreFence();
            OplusVolumeSeekBar$$ExternalSyntheticLambda6 oplusVolumeSeekBar$$ExternalSyntheticLambda6 = new OplusVolumeSeekBar$$ExternalSyntheticLambda6();
            oplusVolumeSeekBar$$ExternalSyntheticLambda6.f$0 = onlyRow;
            oplusVolumeSeekBar$$ExternalSyntheticLambda6.f$1 = oplusVolumeDialogImpl$$ExternalSyntheticLambda10;
            oplusVolumeSeekBar$$ExternalSyntheticLambda6.f$2 = z ? 1 : 0;
            oplusVolumeSeekBar$$ExternalSyntheticLambda6.f$3 = volumeBarBlurStrengthMinPx;
            oplusVolumeSeekBar$$ExternalSyntheticLambda6.f$4 = volumeBarBlurStrengthMaxPx;
            VarHandle.storeStoreFence();
            float f7 = z ? f2 : 0.0f;
            OplusVolumeSeekBar$$ExternalSyntheticLambda2 oplusVolumeSeekBar$$ExternalSyntheticLambda2 = new OplusVolumeSeekBar$$ExternalSyntheticLambda2(1);
            oplusVolumeSeekBar$$ExternalSyntheticLambda2.f$0 = onlyRow;
            oplusVolumeSeekBar$$ExternalSyntheticLambda2.f$1 = z ? 1 : 0;
            VarHandle.storeStoreFence();
            VolumeAnimUtil.startViewPropertyAnimation(onlyRow, 0L, j, cOUISpringInterpolator, f7, 0.0f, 0.0f, 0.0f, oplusVolumeSeekBar$$ExternalSyntheticLambda2, oplusVolumeSeekBar$$ExternalSyntheticLambda6, oplusVolumeSeekBar$$ExternalSyntheticLambda5, 1);
            long j2 = j;
            COUISpringInterpolator cOUISpringInterpolator2 = cOUISpringInterpolator;
            EffectiveAnimationView effectiveAnimationView = onlyRow.mIcon;
            if (effectiveAnimationView != null) {
                VolumeAnimUtil.startViewPropertyAnimation(effectiveAnimationView, 0L, j2, cOUISpringInterpolator2, z ? f2 : 0.0f, 0.0f, z ? 0.0f : 1.0f, z ? 0.0f : 1.0f, null, null, null, 13);
            }
            this.mOplusVolumeDialogView.startBtnThickAnim(f2, z);
        }
    }

    public final void startTouchScaleAnim(boolean z, float f, float f2, OplusVolumeDialogImpl$$ExternalSyntheticLambda0 oplusVolumeDialogImpl$$ExternalSyntheticLambda0) {
        VolumePropertyAnimationUtil.setPivotYTop(this.mOplusVolumeDialogView.getMVerticalRowIconParent());
        VolumeAnimUtil.startViewPropertyAnimation(this.mOplusVolumeDialogView.getMVerticalRowIconParent(), 0L, z ? 600L : 700L, z ? VolumeAnimUtil.VOLUME_TOUCH_DOWN_INTERPOLATOR : VolumeAnimUtil.VOLUME_TOUCH_UP_INTERPOLATOR, z ? -f : 0.0f, 0.0f, z ? f2 : 1.0f, 0.0f, null, null, null, 5);
        if (this.mOplusVolumeDialogView.getVolumeListAdapter().getSideShowList() == null || this.mOplusVolumeDialogView.getVolumeListAdapter().getSideShowList().isEmpty()) {
            if (oplusVolumeDialogImpl$$ExternalSyntheticLambda0 != null) {
                oplusVolumeDialogImpl$$ExternalSyntheticLambda0.run();
            }
        } else {
            View view = this.mOplusVolumeDialogView.getVolumeListAdapter().getSideShowList().get(0).getView();
            VolumePropertyAnimationUtil.setPivotYBottom(view);
            VolumeAnimUtil.startViewPropertyAnimation(view, 0L, z ? 600L : 700L, z ? VolumeAnimUtil.VOLUME_TOUCH_DOWN_INTERPOLATOR : VolumeAnimUtil.VOLUME_TOUCH_UP_INTERPOLATOR, z ? -f : 0.0f, 0.0f, z ? f2 : 1.0f, 0.0f, null, oplusVolumeDialogImpl$$ExternalSyntheticLambda0, null, 5);
        }
    }

    public final void trimObsoleteH() {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", "trimObsoleteH");
        }
        Iterator it = this.mRows.iterator();
        while (it.hasNext()) {
            OplusVolumeRow oplusVolumeRow = (OplusVolumeRow) it.next();
            if (oplusVolumeRow.getSs() != null && oplusVolumeRow.getSs().dynamic && !this.mDynamic.get(oplusVolumeRow.getStream())) {
                this.mOplusVolumeDialogView.getVolumeListAdapter().removeItem(oplusVolumeRow);
                it.remove();
            }
        }
    }

    public final void updateAppVolumeAdjust() {
        if (this.mSingleAppVolumeButtonViewController.isShowing() && this.mMultiMediaRepository.getMultiMediaRows().isEmpty()) {
            this.mSingleAppVolumeButtonViewController.hide();
        } else {
            this.mOplusVolumeDialogView.updateAppVolumeAdjust();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateSuperVolume(com.oplus.systemui.volume.view.OplusVolumeRow r9, boolean r10, int r11, int r12) throws android.content.res.Resources.NotFoundException {
        /*
            r8 = this;
            com.oplus.systemui.volume.repository.SuperVolumeRepository r0 = r8.mSuperVolumeRepository
            com.oplusos.systemui.common.feature.VolumeFeatureOption r1 = com.oplusos.systemui.common.feature.VolumeFeatureOption.INSTANCE
            r1.getClass()
            boolean r1 = com.oplusos.systemui.common.feature.VolumeFeatureOption.isOplusSuperVolume()
            if (r1 == 0) goto L111
            com.oplus.systemui.volume.view.OplusVolumeDialogView r1 = r8.mOplusVolumeDialogView
            com.oplus.systemui.volume.view.OplusVolumeRow r2 = r8.getActiveRow()
            r1.refreshVisibleRow(r2)
            java.lang.String r1 = "OplusVolumeDialogImpl"
            java.lang.String r2 = "Volume"
            if (r10 == 0) goto L65
            com.android.systemui.plugins.VolumeDialogController$StreamState r3 = r9.getSs()
            int r3 = r3.levelMax
            if (r11 != r3) goto L65
            com.oplus.systemui.volume.OplusVolumeSeekBar r3 = r9.getSlider()
            int r3 = r3.getProgress()
            com.oplus.systemui.volume.OplusVolumeSeekBar r4 = r9.getSlider()
            int r4 = r4.getMax()
            if (r3 != r4) goto L65
            int r3 = r9.getStream()
            boolean r3 = r0.getSuperVolumeState(r3, r12)
            if (r3 == 0) goto L65
            int r3 = r9.getStream()
            r4 = 2
            r5 = 1
            if (r3 != 0) goto L4d
            if (r12 == r5) goto L66
            if (r12 != r4) goto L65
            goto L66
        L4d:
            int r3 = r9.getStream()
            android.media.AudioManager r6 = r8.mAudioManager
            int r3 = r6.getDevicesForStream(r3)
            boolean r6 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r6 == 0) goto L62
            java.lang.String r6 = "devicesForStream: "
            com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(r3, r6, r2, r1)
        L62:
            r3 = r3 & r4
            if (r3 != 0) goto L66
        L65:
            r5 = 0
        L66:
            boolean r3 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r3 == 0) goto Ld2
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "row.stream = "
            r3.<init>(r4)
            int r4 = r9.getStream()
            r3.append(r4)
            java.lang.String r4 = ",mActiveStream = "
            r3.append(r4)
            int r4 = r8.mActiveStream
            java.lang.String r6 = ",enable = "
            java.lang.String r7 = ",vlevel = "
            com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(r4, r6, r7, r3, r10)
            java.lang.String r10 = ",shouldShowPercentage = "
            java.lang.String r4 = ",isVerticalLayout = "
            com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(r11, r10, r4, r3, r5)
            com.oplus.systemui.volume.view.OplusVolumeRow r10 = r8.getActiveRow()
            boolean r10 = r10.isVerticalLayout
            r3.append(r10)
            java.lang.String r10 = ",mSuperVolumeRepository.getSuperVolumeState="
            r3.append(r10)
            int r10 = r9.getStream()
            boolean r10 = r0.getSuperVolumeState(r10, r12)
            r3.append(r10)
            java.lang.String r10 = "row.getSlider().getProgress()="
            r3.append(r10)
            com.oplus.systemui.volume.OplusVolumeSeekBar r10 = r9.getSlider()
            int r10 = r10.getProgress()
            r3.append(r10)
            java.lang.String r10 = "row.getSlider().getMax()="
            r3.append(r10)
            com.oplus.systemui.volume.OplusVolumeSeekBar r10 = r9.getSlider()
            int r10 = r10.getMax()
            r3.append(r10)
            java.lang.String r10 = r3.toString()
            com.oplusos.systemui.common.util.LogUtil.d(r2, r1, r10)
        Ld2:
            boolean r10 = r8.mExpanded
            if (r10 != 0) goto L104
            com.oplus.systemui.volume.view.OplusVolumeDialogView r10 = r8.mOplusVolumeDialogView
            boolean r10 = r10.isSliderShowing()
            if (r10 == 0) goto L104
            int r10 = r9.getStream()
            int r11 = r8.mActiveStream
            if (r10 != r11) goto L104
            boolean r10 = r9.isVerticalLayout
            if (r10 == 0) goto L104
            com.oplus.systemui.volume.OplusVolumeSeekBar r10 = r9.getSlider()
            boolean r10 = r10.getIsSuperVolumeOn()
            if (r10 == r5) goto L104
            com.oplus.systemui.volume.OplusVolumeSeekBar r10 = r9.getSlider()
            r10.setIsSuperVolumeOn(r5)
            com.oplus.systemui.volume.view.OplusVolumeDialogView r8 = r8.mOplusVolumeDialogView
            r8.setExpandSuperVolumeAnim(r9, r5)
            r0.showSuperVolume(r5, r9)
            goto L10e
        L104:
            com.oplus.systemui.volume.OplusVolumeSeekBar r8 = r9.getSlider()
            r8.setIsSuperVolumeOn(r5)
            r0.showSuperVolume(r5, r9)
        L10e:
            r9.setSuperVolume(r5)
        L111:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.volume.OplusVolumeDialogImpl.updateSuperVolume(com.oplus.systemui.volume.view.OplusVolumeRow, boolean, int, int):void");
    }

    public final void updateVolumeRowSliderH(final OplusVolumeRow oplusVolumeRow, boolean z, final int i, final int i2, boolean z2) throws Resources.NotFoundException {
        H h = this.mHandler;
        VibrateAbility vibrateAbility = this.mVibrateAbility;
        if (LogUtil.getNormalDebug()) {
            StringBuilder sb = new StringBuilder("updateVolumeRowSliderH, row = ");
            sb.append(oplusVolumeRow.getStream());
            sb.append(", isMultiMediaVolume = ");
            sb.append(oplusVolumeRow.isMultiMediaVolume);
            sb.append(", tracking = ");
            sb.append(oplusVolumeRow.getTracking());
            sb.append(", isIconClicked = ");
            LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", KeyguardLogger$$ExternalSyntheticOutline0.m(sb, this.mIsIconClicked, ", enable = ", z));
        }
        if (oplusVolumeRow.isMultiMediaVolume) {
            return;
        }
        oplusVolumeRow.setEnable(z);
        updateSuperVolume(oplusVolumeRow, z, i, i2);
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (FlavorOneFeatureOption.isFlavorOneDevice()) {
            this.mOplusVolumeDialogView.refreshVisibleRow(getActiveRow());
        }
        if (oplusVolumeRow.getStream() == 5 || oplusVolumeRow.getStream() == 2 || oplusVolumeRow.getStream() == 3) {
            if (z && oplusVolumeRow.getSlider().getDisabled()) {
                oplusVolumeRow.getSlider().setDisabled(false);
            }
            if (!z && !oplusVolumeRow.getSlider().getDisabled()) {
                oplusVolumeRow.getSlider().setDisabled(true);
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", "updateVolumeRowSliderH notification ring music setProgress " + oplusVolumeRow.getNameText().getText().toString() + " 0");
                }
                if (oplusVolumeRow.getAnim() != null && oplusVolumeRow.getAnim().isRunning()) {
                    oplusVolumeRow.getAnim().cancel();
                }
                if (oplusVolumeRow.getSlider().mIsStartTrack) {
                    oplusVolumeRow.getSlider().setStopTrackingTouch();
                }
                oplusVolumeRow.getSlider().setProgress(0);
            }
        }
        oplusVolumeRow.getSlider().setEnabled(z || (this.mExpanded && (oplusVolumeRow.getStream() == 5 || oplusVolumeRow.getStream() == 2 || oplusVolumeRow.getStream() == 3)));
        if (oplusVolumeRow.getStream() == this.mActiveStream) {
            oplusVolumeRow.getSlider().requestFocus();
        }
        if (oplusVolumeRow.getTracking()) {
            return;
        }
        int progress = oplusVolumeRow.getSlider().getProgress();
        int impliedLevel = OplusVolumeRow.Companion.getImpliedLevel(oplusVolumeRow.getSlider(), progress);
        StringBuilder sb2 = new StringBuilder("updateVolumeRowSliderH,vibrateByLMVibrator,row= ");
        sb2.append(oplusVolumeRow.getStream());
        sb2.append(", progress=");
        sb2.append(progress);
        sb2.append(" level = ");
        RectList$$ExternalSyntheticOutline0.m(impliedLevel, i, "  vLevle=", " row.lastVlevel=", sb2);
        sb2.append(oplusVolumeRow.getLastVlevel());
        sb2.append(", isVibrated=");
        sb2.append(z2);
        LogUtil.i(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", sb2.toString());
        boolean z3 = oplusVolumeRow.getView().getVisibility() == 0;
        boolean z4 = SystemClock.uptimeMillis() - oplusVolumeRow.getUserAttempt() < 1000;
        h.removeMessages(3, oplusVolumeRow);
        if (this.mOplusVolumeDialogView.isSliderShowing() && z3 && z4) {
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isOplusAlertSlider() || i != 0) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", "inGracePeriod");
                }
                h.sendMessageAtTime(h.obtainMessage(3, oplusVolumeRow), oplusVolumeRow.getUserAttempt() + 1000);
                return;
            }
        }
        if (i != impliedLevel || (oplusVolumeRow.getAnim() != null && oplusVolumeRow.getAnim().isRunning())) {
            final int i3 = i * 100;
            if (i == impliedLevel && progress == i3 && (oplusVolumeRow.getAnim() == null || !oplusVolumeRow.getAnim().isRunning())) {
                return;
            }
            if (progress != i3) {
                if (oplusVolumeRow.getStream() == this.mActiveStream && this.mOplusVolumeDialogView.isSliderShowing() && oplusVolumeRow.getLastVlevel() != i && !z2) {
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", Fragment$5$$ExternalSyntheticOutline0.m(new StringBuilder("row.ss.levelMin="), oplusVolumeRow.getSs().levelMin, i, " vlevel="));
                    }
                    if (this.mIsIconClicked) {
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", "icon clicked, no need vibrate");
                        }
                        this.mIsIconClicked = false;
                    } else if (oplusVolumeRow.getSs().levelMax == i || oplusVolumeRow.getSs().levelMin == i) {
                        vibrateAbility.vibrateByLMVibrator(ThemeUtilsKt.OPACITY_60, false);
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", "updateVolumeRowSliderH, vibrateByLMVibrator WaveformEffect=153");
                        }
                    } else {
                        FeatureOption.INSTANCE.getClass();
                        if (FeatureOption.isLuxunVibratorSupport()) {
                            VibrateAbility.Companion companion = VibrateAbility.Companion;
                            int i4 = oplusVolumeRow.getSs().levelMax;
                            companion.getClass();
                            int vibratorStrengthWithLimit = VibrateAbility.Companion.getVibratorStrengthWithLimit(i, i4, 200, 2400);
                            vibrateAbility.vibrateByLMVibrator(152, vibratorStrengthWithLimit, true);
                            if (LogUtil.getNormalDebug()) {
                                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(vibratorStrengthWithLimit, "updateVolumeRowSliderH, vibrateByLMVibrator WaveformEffect=152strength =", LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl");
                            }
                        } else {
                            vibrateAbility.vibrateByLMVibrator(152, true);
                            if (LogUtil.getNormalDebug()) {
                                LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", "updateVolumeRowSliderH, vibrateByLMVibrator WaveformEffect=152");
                            }
                        }
                    }
                }
                if (!this.mOplusVolumeDialogView.isSliderShowing() || !z3 || !oplusVolumeRow.getSlider().isShown()) {
                    if (oplusVolumeRow.getAnim() != null) {
                        oplusVolumeRow.getAnim().cancel();
                    }
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", "updateVolumeRowSliderH else setProgress " + oplusVolumeRow.getNameText().getText().toString() + " " + i3);
                    }
                    oplusVolumeRow.getSlider().setProgress(i3);
                    if (i3 == oplusVolumeRow.getSlider().getMax()) {
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", "updateVolumeRowSliderH row " + oplusVolumeRow.getStream() + " " + i3);
                        }
                        updateSuperVolume(oplusVolumeRow, z, i, i2);
                    }
                } else {
                    if (oplusVolumeRow.getAnim() != null && oplusVolumeRow.getAnim().isRunning() && oplusVolumeRow.getAnimTargetProgress() == i3) {
                        return;
                    }
                    if (oplusVolumeRow.getAnim() == null) {
                        oplusVolumeRow.setAnim(ObjectAnimator.ofInt(oplusVolumeRow.getSlider(), GradientCircularProgressIndicator.STATE_PROGRESS, progress, i3));
                        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.17f, 0.17f, 0.0f, 1.0f, oplusVolumeRow.getAnim());
                    } else {
                        oplusVolumeRow.getAnim().removeAllListeners();
                        oplusVolumeRow.getAnim().cancel();
                        oplusVolumeRow.getAnim().setIntValues(progress, i3);
                    }
                    oplusVolumeRow.setAnimTargetProgress(i3);
                    oplusVolumeRow.getAnim().setDuration(VolumeAnimUtil.DURATION_UPDATE_ANIMATION);
                    oplusVolumeRow.getSlider().stopPhysicsMove();
                    oplusVolumeRow.getSlider().endCustomDeformation();
                    oplusVolumeRow.getSlider().setAnimating(true);
                    oplusVolumeRow.getAnim().addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.volume.OplusVolumeDialogImpl.3
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) throws Resources.NotFoundException {
                            oplusVolumeRow.getSlider().setAnimating(false);
                            if (oplusVolumeRow.getAnimTargetProgress() == oplusVolumeRow.getSlider().getMax()) {
                                if (LogUtil.getNormalDebug()) {
                                    StringBuilder sb3 = new StringBuilder("updateVolumeRowSliderH onAnimationEnd row ");
                                    sb3.append(oplusVolumeRow.getStream());
                                    sb3.append(" ");
                                    ClipboardOverlayView$$ExternalSyntheticOutline0.m(i3, LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", sb3);
                                }
                                OplusVolumeDialogImpl oplusVolumeDialogImpl = OplusVolumeDialogImpl.this;
                                OplusVolumeRow oplusVolumeRow2 = oplusVolumeRow;
                                oplusVolumeDialogImpl.updateSuperVolume(oplusVolumeRow2, oplusVolumeRow2.getEnable(), i, i2);
                            }
                        }
                    });
                    oplusVolumeRow.getAnim().start();
                }
            }
            oplusVolumeRow.setLastVlevel(i);
        }
    }

    public final void vibrate() {
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isLinearVibratorSupport()) {
            this.mController.vibrate(VibrationEffect.get(5));
            return;
        }
        this.mVibrateAbility.vibrateByLMVibrator(2, true);
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", "vibrate, vibrateByLMVibrator WaveformEffect=2");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007d  */
    @Override // com.oplus.systemui.volume.OplusVolumeDialogInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStateChangedH(com.android.systemui.plugins.VolumeDialogController.State r6, int r7) {
        /*
            r5 = this;
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            java.lang.String r1 = "OplusVolumeDialogImpl"
            java.lang.String r2 = "Volume"
            if (r0 == 0) goto L17
            java.lang.String r0 = "onstateChangedH : state ,stream: "
            java.lang.String r3 = ", isIconClicked = "
            java.lang.StringBuilder r0 = androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0.m(r7, r0, r3)
            boolean r3 = r5.mIsIconClicked
            com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0.m(r2, r1, r0, r3)
        L17:
            if (r6 != 0) goto L1b
            goto La4
        L1b:
            com.android.systemui.plugins.VolumeDialogController$State r0 = r5.mState
            if (r0 == 0) goto L7d
            int r0 = r0.ringerModeInternal
            int r3 = r6.ringerModeInternal
            if (r0 == r3) goto L7d
            r0 = 1
            if (r3 != r0) goto L7d
            com.oplusos.systemui.common.feature.FeatureOption r3 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r3.getClass()
            boolean r3 = com.oplusos.systemui.common.feature.FeatureOption.isOplusActionButton()
            if (r3 != 0) goto L7d
            boolean r3 = com.oplusos.systemui.common.feature.FeatureOption.isSupportGameHyperButton()
            if (r3 != 0) goto L7d
            com.android.systemui.plugins.VolumeDialogController$State r3 = r5.mState
            int r3 = r3.ringerModeInternal
            r4 = -1
            if (r3 == r4) goto L7d
            boolean r3 = com.oplusos.systemui.common.feature.CustomizeFeatureOption.sIsSupportThreekeyVibration
            if (r3 != 0) goto L7d
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "threekeyFeatureVibrator  isLinearVibratorSupport:"
            r3.<init>(r4)
            boolean r4 = com.oplusos.systemui.common.feature.FeatureOption.isLinearVibratorSupport()
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            com.oplusos.systemui.common.util.LogUtil.i(r2, r1, r3)
            boolean r3 = com.oplusos.systemui.common.feature.FeatureOption.isLinearVibratorSupport()
            if (r3 == 0) goto L72
            com.oplus.systemui.volume.ability.VibrateAbility r3 = r5.mVibrateAbility
            r4 = 2
            r3.vibrateByLMVibrator(r4, r0)
            boolean r3 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r3 == 0) goto L7e
            java.lang.String r3 = "onStateChangedH state, stream, vibrateByLMVibrator WaveformEffect=2"
            com.oplusos.systemui.common.util.LogUtil.d(r2, r1, r3)
            goto L7e
        L72:
            com.android.systemui.plugins.VolumeDialogController r1 = r5.mController
            r2 = 5
            android.os.VibrationEffect r2 = android.os.VibrationEffect.get(r2)
            r1.vibrate(r2)
            goto L7e
        L7d:
            r0 = 0
        L7e:
            r5.onDistrubModeChange(r6)
            r5.refreshRows(r6)
            java.util.List r6 = r5.mRows
            java.util.Iterator r6 = r6.iterator()
        L8a:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto La4
            java.lang.Object r1 = r6.next()
            com.oplus.systemui.volume.view.OplusVolumeRow r1 = (com.oplus.systemui.volume.view.OplusVolumeRow) r1
            int r2 = r1.getStream()
            if (r2 != r7) goto L8a
            com.oplus.systemui.volume.ability.IconAbility r2 = r5.mIconAbility
            com.android.systemui.plugins.VolumeDialogController$State r3 = r5.mState
            r2.updateVolumeRowH(r1, r0, r3)
            goto L8a
        La4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.volume.OplusVolumeDialogImpl.onStateChangedH(com.android.systemui.plugins.VolumeDialogController$State, int):void");
    }
}
