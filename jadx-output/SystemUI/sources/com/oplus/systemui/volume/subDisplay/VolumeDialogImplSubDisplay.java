package com.oplus.systemui.volume.subDisplay;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.hardware.display.DisplayManager;
import android.media.AudioManager;
import android.media.AudioSystem;
import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import android.os.SystemClock;
import android.os.UserHandle;
import android.os.VibrationEffect;
import android.provider.Settings;
import android.util.Log;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.OplusBaseLayoutParamsAddon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewPropertyAnimator;
import android.view.ViewRootImpl;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.window.OnBackInvokedCallback;
import android.window.WindowOnBackInvokedDispatcher;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.internal.graphics.drawable.BackgroundBlurDrawable;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.model.SysUiState;
import com.android.systemui.model.SysUiStateImpl;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$$ExternalSyntheticOutline0;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.plugins.VolumeDialogController;
import com.android.systemui.statusbar.policy.AccessibilityManagerWrapper;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.volume.Events;
import com.android.systemui.volume.OplusVolumeControllerEx;
import com.coui.appcompat.roundRect.COUIRoundDrawable;
import com.oplus.anim.EffectiveAnimationListener;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.onehanded.OneHandedConstant;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.utils.OplusOSAodManager;
import com.oplus.systemui.navigationbar.utils.OplusNavBarUtils;
import com.oplus.systemui.opthreekey.observer.ThreeKeyStateListener;
import com.oplus.systemui.opthreekey.observer.ThreeKeyStateObserver;
import com.oplus.systemui.opthreekey.utils.OpVolumeUtils;
import com.oplus.systemui.qs.SubDisplayQSController;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplus.systemui.subdisplay.dialog.DialogContentUpdateToSecondaryHomeController;
import com.oplus.systemui.volume.VolumeSeekBar;
import com.oplus.systemui.volume.ability.VibrateAbility;
import com.oplus.systemui.volume.repository.RingModeRepository;
import com.oplus.systemui.volume.utils.material.VolumeBlurManager;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.VolumeFeatureOption;
import com.oplusos.systemui.common.util.GlobalActionsUtils;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import com.oplusos.systemui.util.OpUtils;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class VolumeDialogImplSubDisplay implements ConfigurationController.ConfigurationListener, View.OnClickListener, ThreeKeyStateObserver {
    public static final int mRingerModeMinLevel;
    public VolumeDialogImplSubDisplay$$ExternalSyntheticLambda1 mA11yServicesStateChangeListener;
    public AccessibilityManagerWrapper mAccessibilityMgr;
    public int mActiveStream;
    public AudioManager mAudioManager;
    public boolean mAutomute;
    public ColorDrawable mBackgroundColorDrawable;
    public VolumeDialogImplSubDisplay$$ExternalSyntheticLambda3 mBlurEnabledListener;
    public int mBlurRadius;
    public ConfigurationController mConfigurationController;
    public Context mContext;
    public VolumeDialogController mController;
    public AnonymousClass6 mControllerCallbackH;
    public boolean mCrossWindowBlurEnabled;
    public DialogContentUpdateToSecondaryHomeController mDialogContentUpdateToSecondaryHomeController;
    public VolumeDialogViewSubDisplay mDialogView;
    public boolean mDismissAnimPlaying;
    public DisplayChangeListener mDisplayChangeListener;
    public DisplayManager mDisplayManager;
    public H mHandler;
    public View mHearing;
    public KeyguardManager mKeyguard;
    public OplusSubDisplayUtils mOplusSubDisplayUtils;
    public OplusVolumeControllerEx mOplusVolumeController;
    public WindowManager.LayoutParams mParams;
    public PowerManager mPowerManager;
    public int mPrevActiveStream;
    public Context mResourceContext;
    public List mRows;
    public Object mSafetyWarningLock;
    public boolean mShowA11yStream;
    public boolean mShowAnimPlaying;
    public boolean mShowing;
    public boolean mSilentMode;
    public VolumeDialogController.State mState;
    public VolumeDialogImplSubDisplay$$ExternalSyntheticLambda2 mStateChangedListener;
    public int mSubDisplayRotation;
    public SysUiState mSysUiState;
    public int mTempImportantStrem;
    public int mThemeBgColor;
    public int mThemeIconColor;
    public int mThemeTextColor;
    public BackgroundBlurDrawable mThreeKeyBlurDrawable;
    public Dialog mThreeKeyDialog;
    public ViewGroup mThreeKeyDialogView;
    public ImageView mThreeKeyIcon;
    public LayerDrawable mThreeKeyLayerDrawable;
    public TextView mThreeKeyText;
    public Window mThreeKeyWindow;
    public int mThreeKeystate;
    public long mUpdateSliderTime;
    public ValueAnimator mValueAnimator;
    public LinearLayout mVerticalRowsContainer;
    public VibrateAbility mVibrateAbility;
    public VolumeRowAnimSubDisplay mVolumeRowAnimSubDisplay;
    public Context mWindowContext;
    public WindowManager.LayoutParams mWindowLayoutParams;
    public AnonymousClass1 viewOutlineProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.subDisplay.VolumeDialogImplSubDisplay$1, reason: invalid class name */
    public final class AnonymousClass1 extends ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), GlobalActionsUtils.dp2px(view.getContext(), R.dimen.op_threekey_dialog_radius));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.subDisplay.VolumeDialogImplSubDisplay$2, reason: invalid class name */
    public final class AnonymousClass2 implements View.OnTouchListener {
        public /* synthetic */ VolumeDialogImplSubDisplay this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.volume.subDisplay.VolumeDialogImplSubDisplay$2$1, reason: invalid class name */
        public final class AnonymousClass1 implements Runnable {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ Object this$1;

            public /* synthetic */ AnonymousClass1(int i) {
                this.$r8$classId = i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (this.$r8$classId) {
                    case 0:
                        VolumeDialogImplSubDisplay volumeDialogImplSubDisplay = ((AnonymousClass2) this.this$1).this$0;
                        Toast.makeText(volumeDialogImplSubDisplay.getSubdisplayContext(volumeDialogImplSubDisplay.mContext), R.string.threekey_volume_guide_dialog_recover_ring_msg, 1).show();
                        break;
                    default:
                        VolumeDialogImplSubDisplay volumeDialogImplSubDisplay2 = ((VolumeSeekBarChangeListener) this.this$1).this$0;
                        Toast.makeText(volumeDialogImplSubDisplay2.getSubdisplayContext(volumeDialogImplSubDisplay2.mContext), R.string.threekey_volume_guide_dialog_close_ring_msg, 1).show();
                        break;
                }
            }
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            VolumeRow volumeRowFindRow = this.this$0.findRow(2);
            VolumeRow volumeRowFindRow2 = this.this$0.findRow(5);
            int i = 0;
            if (volumeRowFindRow != null && volumeRowFindRow2 != null) {
                FeatureOption.INSTANCE.getClass();
                if (FeatureOption.isOplusAlertSlider() && motionEvent.getAction() == 0) {
                    VolumeDialogImplSubDisplay volumeDialogImplSubDisplay = this.this$0;
                    int i2 = volumeDialogImplSubDisplay.mState.ringerModeInternal;
                    if ((i2 == 0 || i2 == 1) && (VolumeDialogImplSubDisplay.m10610$$Nest$minRangeOfView(volumeDialogImplSubDisplay, volumeRowFindRow2.slider, motionEvent) || VolumeDialogImplSubDisplay.m10610$$Nest$minRangeOfView(this.this$0, volumeRowFindRow.slider, motionEvent))) {
                        this.this$0.dismissH$1(0);
                        H h = this.this$0.mHandler;
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
                        anonymousClass1.this$1 = this;
                        VarHandle.storeStoreFence();
                        h.postDelayed(anonymousClass1, 440L);
                        return true;
                    }
                }
            }
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.subDisplay.VolumeDialogImplSubDisplay$3, reason: invalid class name */
    public final class AnonymousClass3 implements OnBackInvokedCallback {
        public /* synthetic */ VolumeDialogImplSubDisplay this$0;

        @Override // android.window.OnBackInvokedCallback
        public final void onBackInvoked() {
            this.this$0.dismissH$1(0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.subDisplay.VolumeDialogImplSubDisplay$4, reason: invalid class name */
    public final class AnonymousClass4 implements View.OnAttachStateChangeListener {
        public /* synthetic */ VolumeDialogImplSubDisplay this$0;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) throws Resources.NotFoundException {
            LogUtil.i(LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", "mThreeKeyDialogView onViewAttachedToWindow");
            if (this.this$0.mThreeKeyDialogView != null) {
                int i = OpUtils.isPacManVersion() ? R.drawable.dialog_threekey_middle_pm_bg : R.drawable.dialog_threekey_middle_bg;
                if (VolumeBlurManager.INSTANCE.isGaussianBlurDisable(this.this$0.mContext)) {
                    VolumeDialogImplSubDisplay volumeDialogImplSubDisplay = this.this$0;
                    ViewGroup viewGroup = volumeDialogImplSubDisplay.mThreeKeyDialogView;
                    GradientDrawable gradientDrawable = (GradientDrawable) ((LayerDrawable) volumeDialogImplSubDisplay.mContext.getResources().getDrawable(i)).getDrawable(0);
                    gradientDrawable.setColor(volumeDialogImplSubDisplay.mThemeBgColor);
                    viewGroup.setBackgroundDrawable(gradientDrawable);
                    this.this$0.mThreeKeyDialogView.requestLayout();
                    LogUtil.i(LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", "sub three key dialog disable blur");
                    return;
                }
                int dimensionPixelOffset = view.getContext().getResources().getDimensionPixelOffset(R.dimen.op_threekey_dialog_radius);
                int iDp2px = GlobalActionsUtils.dp2px(view.getContext(), 120.0f);
                this.this$0.mThreeKeyBlurDrawable = view.getViewRootImpl().createBackgroundBlurDrawable();
                this.this$0.mThreeKeyBlurDrawable.setCornerRadius(dimensionPixelOffset);
                this.this$0.mThreeKeyBlurDrawable.setBlurRadius(iDp2px);
                this.this$0.mThemeBgColor = view.getContext().getColor(R.color.sub_threekey_dialog_blur_background);
                VolumeDialogImplSubDisplay volumeDialogImplSubDisplay2 = this.this$0;
                GradientDrawable gradientDrawable2 = (GradientDrawable) ((LayerDrawable) volumeDialogImplSubDisplay2.mContext.getResources().getDrawable(i)).getDrawable(0);
                gradientDrawable2.setColor(volumeDialogImplSubDisplay2.mThemeBgColor);
                this.this$0.mThreeKeyLayerDrawable = new LayerDrawable(new Drawable[]{this.this$0.mThreeKeyBlurDrawable, gradientDrawable2});
                VolumeDialogImplSubDisplay volumeDialogImplSubDisplay3 = this.this$0;
                LayerDrawable layerDrawable = volumeDialogImplSubDisplay3.mThreeKeyLayerDrawable;
                if (layerDrawable != null) {
                    volumeDialogImplSubDisplay3.mThreeKeyDialogView.setBackground(layerDrawable);
                    VolumeDialogImplSubDisplay volumeDialogImplSubDisplay4 = this.this$0;
                    volumeDialogImplSubDisplay4.mThreeKeyDialogView.setOutlineProvider(volumeDialogImplSubDisplay4.viewOutlineProvider);
                    this.this$0.mThreeKeyDialogView.requestLayout();
                    LogUtil.i(LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", "sub three key dialog set blur");
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            LogUtil.i(LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", "mThreeKeyDialogView onViewDetachedFromWindow");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.subDisplay.VolumeDialogImplSubDisplay$5, reason: invalid class name */
    public final class AnonymousClass5 implements EffectiveAnimationListener {
        @Override // com.oplus.anim.EffectiveAnimationListener
        public final /* bridge */ /* synthetic */ void onResult(Object obj) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DisplayChangeListener implements DisplayManager.DisplayListener {
        public /* synthetic */ VolumeDialogImplSubDisplay this$0;

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayChanged(int i) {
            if (i != 1) {
                return;
            }
            int rotation = this.this$0.getDisplay().getRotation();
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", Fragment$5$$ExternalSyntheticOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, " displayId = ", "   mSubDisplayRotation = "), this.this$0.mSubDisplayRotation, rotation, "  tempSubDisplayRotation = "));
            }
            Dialog dialog = this.this$0.mThreeKeyDialog;
            if (dialog != null && dialog.isShowing()) {
                VolumeDialogImplSubDisplay volumeDialogImplSubDisplay = this.this$0;
                if (rotation != volumeDialogImplSubDisplay.mSubDisplayRotation) {
                    volumeDialogImplSubDisplay.mThreeKeyDialog.dismiss();
                    this.this$0.mHandler.obtainMessage(9, 0, 0).sendToTarget();
                }
            }
            this.this$0.mSubDisplayRotation = rotation;
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayRemoved(int i) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class H extends Handler {
        public H() {
            super(Looper.getMainLooper());
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) throws Resources.NotFoundException {
            ImageView imageView;
            int i;
            int i2;
            int i3 = message.what;
            VolumeDialogImplSubDisplay volumeDialogImplSubDisplay = VolumeDialogImplSubDisplay.this;
            switch (i3) {
                case 1:
                    VolumeDialogImplSubDisplay.m10611$$Nest$mshowH(volumeDialogImplSubDisplay, message.arg1);
                    break;
                case 2:
                    volumeDialogImplSubDisplay.dismissH$1(message.arg1);
                    break;
                case 3:
                    VolumeRow volumeRow = (VolumeRow) message.obj;
                    if (volumeRow != null) {
                        volumeDialogImplSubDisplay.updateVolumeRowH(volumeRow);
                        break;
                    } else {
                        Iterator it = volumeDialogImplSubDisplay.mRows.iterator();
                        while (it.hasNext()) {
                            volumeDialogImplSubDisplay.updateVolumeRowH((VolumeRow) it.next());
                        }
                        break;
                    }
                case 4:
                    Iterator it2 = volumeDialogImplSubDisplay.mRows.iterator();
                    while (it2.hasNext()) {
                        volumeDialogImplSubDisplay.updateVolumeRowH((VolumeRow) it2.next());
                    }
                    break;
                case 6:
                    volumeDialogImplSubDisplay.rescheduleTimeoutH();
                    break;
                case 7:
                    volumeDialogImplSubDisplay.onStateChangedH(volumeDialogImplSubDisplay.mState);
                    break;
                case 8:
                    volumeDialogImplSubDisplay.mHandler.removeMessages(9);
                    volumeDialogImplSubDisplay.mHandler.removeMessages(8);
                    Dialog dialog = volumeDialogImplSubDisplay.mThreeKeyDialog;
                    if (dialog != null && dialog.isShowing()) {
                        volumeDialogImplSubDisplay.mThreeKeyDialog.dismiss();
                        LogUtil.i(LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", "mThreeKeyDialog.dismiss()");
                        break;
                    }
                    break;
                case 9:
                    if (volumeDialogImplSubDisplay.shouldShow$1()) {
                        volumeDialogImplSubDisplay.mHandler.obtainMessage(2, 0, 0).sendToTarget();
                        if ("1".equals(VolumeFeatureOption.INSTANCE.getVolumeThreekeyLocation())) {
                            volumeDialogImplSubDisplay.updateThreeKeyDialogLayoutY();
                            ViewGroup viewGroup = volumeDialogImplSubDisplay.mThreeKeyDialogView;
                            if (viewGroup != null) {
                                viewGroup.requestLayout();
                            }
                            if (volumeDialogImplSubDisplay.mContext != null) {
                                if (volumeDialogImplSubDisplay.mThreeKeyDialogView == null || (imageView = volumeDialogImplSubDisplay.mThreeKeyIcon) == null || volumeDialogImplSubDisplay.mThreeKeyText == null) {
                                    Log.i("VolumeDialogImplSubDisplay", " mDialogView:" + volumeDialogImplSubDisplay.mDialogView + ", mThreeKeyIcon:" + volumeDialogImplSubDisplay.mThreeKeyIcon + ", mThreeKeyText:" + volumeDialogImplSubDisplay.mThreeKeyText);
                                } else {
                                    int i4 = volumeDialogImplSubDisplay.mThreeKeystate;
                                    if (i4 == 1) {
                                        i = R.drawable.op_ic_silence;
                                        i2 = R.string.volume_footer_slient;
                                    } else if (i4 == 2) {
                                        i = R.drawable.op_ic_vibrate;
                                        i2 = R.string.volume_vibrate;
                                    } else if (i4 != 3) {
                                        i = 0;
                                        i2 = 0;
                                    } else {
                                        i = R.drawable.op_ic_ring;
                                        i2 = R.string.volume_footer_ring;
                                    }
                                    if (i4 != -1) {
                                        imageView.setImageResource(i);
                                        String string = volumeDialogImplSubDisplay.mResourceContext.getResources().getString(i2);
                                        volumeDialogImplSubDisplay.mThreeKeyText.setTypeface(Typeface.DEFAULT);
                                        volumeDialogImplSubDisplay.mThreeKeyText.setText(string);
                                    }
                                    volumeDialogImplSubDisplay.mHandler.removeMessages(8);
                                    int recommendedTimeoutMillis = volumeDialogImplSubDisplay.mAccessibilityMgr.mAccessibilityManager.getRecommendedTimeoutMillis(1950, 4);
                                    H h = volumeDialogImplSubDisplay.mHandler;
                                    h.sendMessageDelayed(h.obtainMessage(8, 3, 0), recommendedTimeoutMillis);
                                }
                            }
                            volumeDialogImplSubDisplay.mThreeKeyDialog.show();
                            LogUtil.i(LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", "mThreeKeyDialog.show()");
                            break;
                        }
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class VolumeRow {
        public ObjectAnimator anim;
        public int animTargetProgress;
        public EffectiveAnimationView icon;
        public int iconMuteRes;
        public int iconRes;
        public int iconState;
        public View iconWrapper;
        public String jsonRes;
        public int lastAudibleLevel;
        public int lastIconRes;
        public int lastLevel;
        public int preLevel;
        public int requestedLevel;
        public VolumeSeekBarSubDisplay slider;
        public VolumeDialogController.StreamState ss;
        public int stream;
        public boolean tracking;
        public long userAttempt;
        public View view;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class VolumeSeekBarChangeListener implements VolumeSeekBar.OnSeekBarChangeListener {
        public long mAdjustCount;
        public int mRecordProgressWhenStartTouch;
        public VolumeRow mRow;
        public /* synthetic */ VolumeDialogImplSubDisplay this$0;

        public final void onProgressChanged(VolumeSeekBar volumeSeekBar, int i, boolean z) {
            int i2;
            VolumeDialogImplSubDisplay volumeDialogImplSubDisplay = this.this$0;
            VolumeRow volumeRow = this.mRow;
            if (volumeRow.ss == null) {
                return;
            }
            if (LogUtil.getNormalDebug()) {
                StringBuilder sb = new StringBuilder();
                sb.append(AudioSystem.streamToString(volumeRow.stream));
                sb.append(" onProgressChanged ");
                sb.append(i);
                sb.append(" fromUser=");
                ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", sb, z);
            }
            int impliedLevel = VolumeDialogImplSubDisplay.getImpliedLevel(volumeSeekBar, i);
            long jUptimeMillis = SystemClock.uptimeMillis() - volumeRow.userAttempt;
            if (z) {
                if (this.mAdjustCount > 60 && volumeRow.stream == 2 && jUptimeMillis < 60) {
                    VolumeDialogController.StreamState streamState = volumeRow.ss;
                    if (streamState.levelMin != impliedLevel && streamState.levelMax != impliedLevel) {
                        return;
                    }
                }
                int i3 = volumeRow.ss.levelMin;
                if (i3 > 0 && i < (i2 = i3 * 100)) {
                    volumeSeekBar.setProgress(i2);
                }
                VolumeDialogController.StreamState streamState2 = volumeRow.ss;
                if (streamState2.level != impliedLevel || (streamState2.muted && impliedLevel > 0)) {
                    volumeRow.userAttempt = SystemClock.uptimeMillis();
                    if (volumeRow.requestedLevel != impliedLevel) {
                        volumeDialogImplSubDisplay.mController.setActiveStream(volumeRow.stream, false);
                        volumeDialogImplSubDisplay.mController.setStreamVolume(volumeRow.stream, impliedLevel, false);
                        volumeRow.preLevel = impliedLevel;
                        volumeRow.requestedLevel = impliedLevel;
                        VolumeDialogController.StreamState streamState3 = volumeRow.ss;
                        if (streamState3.levelMax == impliedLevel || streamState3.levelMin == impliedLevel) {
                            volumeDialogImplSubDisplay.mVibrateAbility.vibrateByLMVibrator(154, false);
                        } else {
                            volumeDialogImplSubDisplay.mVibrateAbility.vibrateByLMVibrator(152, true);
                        }
                        this.mAdjustCount++;
                        Events.writeEvent(9, Integer.valueOf(volumeRow.stream), Integer.valueOf(impliedLevel));
                    }
                }
                volumeDialogImplSubDisplay.rescheduleTimeoutH();
            }
        }

        public final void onStopTrackingTouch(VolumeSeekBar volumeSeekBar, boolean z) {
            int i;
            VolumeDialogImplSubDisplay volumeDialogImplSubDisplay = this.this$0;
            VolumeRow volumeRow = this.mRow;
            if (volumeRow.ss == null) {
                return;
            }
            volumeDialogImplSubDisplay.mVolumeRowAnimSubDisplay.stopTouchEffect();
            if (LogUtil.getNormalDebug()) {
                ClipboardOverlayView$$ExternalSyntheticOutline0.m(volumeRow.stream, LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", new StringBuilder("onStopTrackingTouch "));
            }
            int impliedLevel = VolumeDialogImplSubDisplay.getImpliedLevel(volumeSeekBar, volumeSeekBar.getProgress());
            if (LogUtil.getNormalDebug()) {
                StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(impliedLevel, "onStopTrackingTouch userLevel = ", " , mRow.ss.level = ");
                sbM.append(volumeRow.ss.level);
                sbM.append(" , mController.removeSetStreamMessage(mRow.stream) = ");
                sbM.append(volumeDialogImplSubDisplay.mController.removeSetStreamMessage(volumeRow.stream));
                LogUtil.d(LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", sbM.toString());
            }
            int i2 = 1;
            if (volumeDialogImplSubDisplay.mController.removeSetStreamMessage(volumeRow.stream) && impliedLevel == 0) {
                volumeDialogImplSubDisplay.mController.setStreamVolume(volumeRow.stream, 1, false);
            }
            volumeDialogImplSubDisplay.mController.setStreamVolume(volumeRow.stream, impliedLevel, false);
            volumeRow.tracking = false;
            volumeRow.userAttempt = SystemClock.uptimeMillis();
            this.mAdjustCount = 0L;
            Events.writeEvent(16, Integer.valueOf(volumeRow.stream), Integer.valueOf(impliedLevel));
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isOplusAlertSlider() && z && ((i = volumeRow.stream) == 2 || i == 5)) {
                int progress = volumeSeekBar.getProgress();
                int i3 = VolumeDialogImplSubDisplay.mRingerModeMinLevel * 100;
                if (progress == i3) {
                    if (this.mRecordProgressWhenStartTouch == i3) {
                        volumeDialogImplSubDisplay.dismissH$1(0);
                        H h = volumeDialogImplSubDisplay.mHandler;
                        AnonymousClass2.AnonymousClass1 anonymousClass1 = new AnonymousClass2.AnonymousClass1(i2);
                        anonymousClass1.this$1 = this;
                        VarHandle.storeStoreFence();
                        h.postDelayed(anonymousClass1, 440L);
                    }
                    volumeSeekBar.setProgress(i3);
                }
            }
            if (volumeRow.ss.level != impliedLevel) {
                H h2 = volumeDialogImplSubDisplay.mHandler;
                h2.sendMessageDelayed(h2.obtainMessage(3, volumeRow), 1000L);
            }
            volumeDialogImplSubDisplay.mVibrateAbility.removeVibrate();
            volumeDialogImplSubDisplay.rescheduleTimeoutH();
        }
    }

    /* renamed from: -$$Nest$minRangeOfView, reason: not valid java name */
    public static boolean m10610$$Nest$minRangeOfView(VolumeDialogImplSubDisplay volumeDialogImplSubDisplay, VolumeSeekBarSubDisplay volumeSeekBarSubDisplay, MotionEvent motionEvent) {
        if (volumeSeekBarSubDisplay != null) {
            int[] iArr = new int[2];
            volumeSeekBarSubDisplay.getLocationOnScreen(iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            if (motionEvent.getRawX() >= i && motionEvent.getRawX() <= volumeSeekBarSubDisplay.getHeight() + i && motionEvent.getRawY() <= i2 && motionEvent.getRawY() >= i2 - volumeSeekBarSubDisplay.getWidth()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: -$$Nest$mshowH, reason: not valid java name */
    public static void m10611$$Nest$mshowH(VolumeDialogImplSubDisplay volumeDialogImplSubDisplay, int i) {
        try {
            ((SysUiStateImpl) volumeDialogImplSubDisplay.mSysUiState.setFlag(32768L, true)).commitUpdate(0);
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", "showH setFlag SYSUI_STATE_DIALOG_SHOWING true");
            }
        } catch (IllegalArgumentException e) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", "showH setFlag IllegalArgumentException: " + e);
            }
        } catch (Exception e2) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", "showH setFlag Exception: " + e2);
            }
        }
        if (!volumeDialogImplSubDisplay.shouldShow$1() || volumeDialogImplSubDisplay.mShowAnimPlaying) {
            return;
        }
        volumeDialogImplSubDisplay.mHandler.obtainMessage(8, 0, 0).sendToTarget();
        VolumeRow activeRow = volumeDialogImplSubDisplay.getActiveRow();
        if (LogUtil.getNormalDebug()) {
            StringBuilder sb = new StringBuilder("showH r=");
            String[] strArr = Events.SHOW_REASONS;
            sb.append(i < strArr.length ? strArr[i] : strArr[0]);
            sb.append(", activeRow.stream: ");
            sb.append(activeRow.stream);
            sb.append(", showing: ");
            ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", sb, volumeDialogImplSubDisplay.mShowing);
        }
        if (volumeDialogImplSubDisplay.mOplusVolumeController.getUserSwitch()) {
            volumeDialogImplSubDisplay.mController.getState();
            volumeDialogImplSubDisplay.mOplusVolumeController.setUserSwitch(false);
        }
        volumeDialogImplSubDisplay.mHandler.removeMessages(1);
        volumeDialogImplSubDisplay.rescheduleTimeoutH();
        if (volumeDialogImplSubDisplay.mShowing) {
            if (activeRow.stream != volumeDialogImplSubDisplay.mActiveStream || volumeDialogImplSubDisplay.mShowA11yStream) {
                return;
            }
            VolumeDialogController.StreamState streamState = activeRow.ss;
            int i2 = streamState.level;
            if (i2 == streamState.levelMin || i2 == streamState.levelMax) {
                boolean z = i2 == streamState.levelMax;
                volumeDialogImplSubDisplay.mVolumeRowAnimSubDisplay.startTouchEffect(true, z, z, false);
            } else {
                volumeDialogImplSubDisplay.mVolumeRowAnimSubDisplay.startTouchEffect(false, i2 > activeRow.preLevel, false, false);
            }
            activeRow.preLevel = activeRow.ss.level;
            return;
        }
        activeRow.preLevel = activeRow.ss.level;
        volumeDialogImplSubDisplay.mTempImportantStrem = -1;
        boolean z2 = volumeDialogImplSubDisplay.mCrossWindowBlurEnabled;
        ColorDrawable colorDrawable = volumeDialogImplSubDisplay.mBackgroundColorDrawable;
        Context context = volumeDialogImplSubDisplay.mWindowContext;
        if (z2) {
            colorDrawable.setColor(context.getColor(R.color.volume_dragonfly_bg_color));
        } else {
            colorDrawable.setColor(context.getColor(R.color.volume_dragonfly_bg_color_no_blur));
        }
        volumeDialogImplSubDisplay.updateRowsH(activeRow);
        if (volumeDialogImplSubDisplay.mWindowContext.getUserId() != OsBinderCacheUtils.getCurrentUserId()) {
            volumeDialogImplSubDisplay.mWindowContext = volumeDialogImplSubDisplay.mContext.createDisplayContext(volumeDialogImplSubDisplay.getDisplay()).createWindowContext(2038, null).createContextAsUser(new UserHandle(OsBinderCacheUtils.getCurrentUserId()), 1);
            volumeDialogImplSubDisplay.removeDialogViewFromWindow();
            ((WindowManager) volumeDialogImplSubDisplay.mWindowContext.getSystemService(WindowManager.class)).addView(volumeDialogImplSubDisplay.mDialogView, volumeDialogImplSubDisplay.mParams);
        }
        volumeDialogImplSubDisplay.mShowing = true;
        volumeDialogImplSubDisplay.mDialogView.setVisibility(0);
        if (volumeDialogImplSubDisplay.mVerticalRowsContainer.getVisibility() != 0) {
            volumeDialogImplSubDisplay.mVerticalRowsContainer.setVisibility(0);
        }
        volumeDialogImplSubDisplay.mDialogView.requestFocus();
        volumeDialogImplSubDisplay.mShowAnimPlaying = true;
        volumeDialogImplSubDisplay.mDismissAnimPlaying = false;
        volumeDialogImplSubDisplay.mValueAnimator.cancel();
        volumeDialogImplSubDisplay.mValueAnimator.start();
        volumeDialogImplSubDisplay.mVolumeRowAnimSubDisplay.startEnterAnim();
        Events.writeEvent(0, Integer.valueOf(i), Boolean.valueOf(volumeDialogImplSubDisplay.mKeyguard.isKeyguardLocked()));
        volumeDialogImplSubDisplay.mController.notifyVisible(true);
        volumeDialogImplSubDisplay.mController.getCaptionsComponentState(false);
        SubDisplayQSController.INSTANCE.setQsWindowDisable(volumeDialogImplSubDisplay.mContext, true, "volume");
    }

    static {
        FeatureOption.INSTANCE.getClass();
        mRingerModeMinLevel = FeatureOption.isOplusAlertSlider() ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public VolumeRow getActiveRow() {
        for (VolumeRow volumeRow : this.mRows) {
            if (volumeRow.stream == this.mActiveStream) {
                return volumeRow;
            }
        }
        for (VolumeRow volumeRow2 : this.mRows) {
            if (volumeRow2.stream == 3) {
                return volumeRow2;
            }
        }
        return (VolumeRow) ((ArrayList) this.mRows).get(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Display getDisplay() {
        return this.mDisplayManager.getDisplay(this.mOplusSubDisplayUtils.getSecondaryDisplayId());
    }

    public static int getImpliedLevel(VolumeSeekBar volumeSeekBar, int i) {
        int max = volumeSeekBar.getMax();
        int i2 = max / 100;
        int i3 = i2 - 1;
        if (i == 0) {
            return 0;
        }
        return i == max ? i2 : ((int) ((i / max) * i3)) + 1;
    }

    private void setSystemGestureExclusion(View view) {
        VolumeDialogImplSubDisplay$$ExternalSyntheticLambda4 volumeDialogImplSubDisplay$$ExternalSyntheticLambda4 = new VolumeDialogImplSubDisplay$$ExternalSyntheticLambda4(2);
        volumeDialogImplSubDisplay$$ExternalSyntheticLambda4.f$0 = view;
        VarHandle.storeStoreFence();
        view.post(volumeDialogImplSubDisplay$$ExternalSyntheticLambda4);
    }

    public final void addRow$1(int i, int i2, int i3) {
        VolumeRow volumeRow = new VolumeRow();
        volumeRow.requestedLevel = -1;
        volumeRow.jsonRes = "";
        volumeRow.lastAudibleLevel = 1;
        volumeRow.lastLevel = 0;
        volumeRow.preLevel = 0;
        volumeRow.stream = i;
        volumeRow.iconRes = i2;
        volumeRow.iconMuteRes = i3;
        volumeRow.lastIconRes = i2;
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.dragonfly_volume_row, (ViewGroup) null);
        volumeRow.view = viewInflate;
        viewInflate.setId(volumeRow.stream);
        volumeRow.view.setTag(volumeRow);
        VolumeSeekBarSubDisplay volumeSeekBarSubDisplay = (VolumeSeekBarSubDisplay) volumeRow.view.findViewById(R.id.row_slider);
        volumeRow.slider = volumeSeekBarSubDisplay;
        VolumeSeekBarChangeListener volumeSeekBarChangeListener = new VolumeSeekBarChangeListener();
        volumeSeekBarChangeListener.this$0 = this;
        volumeSeekBarChangeListener.mAdjustCount = 0L;
        volumeSeekBarChangeListener.mRecordProgressWhenStartTouch = -1;
        volumeSeekBarChangeListener.mRow = volumeRow;
        VarHandle.storeStoreFence();
        volumeSeekBarSubDisplay.setOnSeekBarChangeListener(volumeSeekBarChangeListener);
        volumeRow.anim = null;
        EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) volumeRow.view.findViewById(R.id.volume_row_icon);
        volumeRow.icon = effectiveAnimationView;
        effectiveAnimationView.setFailureListener(new AnonymousClass5());
        View viewFindViewById = volumeRow.view.findViewById(R.id.volume_row_icon_wrapper);
        volumeRow.iconWrapper = viewFindViewById;
        viewFindViewById.setEnabled(false);
        Drawable drawable = this.mWindowContext.getDrawable(i2);
        if (drawable != null) {
            drawable.setTint(-16777216);
            volumeRow.icon.setImageDrawable(drawable);
        }
        if (volumeRow.stream != 10) {
            VolumeSeekBarSubDisplay volumeSeekBarSubDisplay2 = volumeRow.slider;
            VolumeDialogImplSubDisplay$$ExternalSyntheticLambda9 volumeDialogImplSubDisplay$$ExternalSyntheticLambda9 = new VolumeDialogImplSubDisplay$$ExternalSyntheticLambda9();
            volumeDialogImplSubDisplay$$ExternalSyntheticLambda9.f$0 = this;
            volumeDialogImplSubDisplay$$ExternalSyntheticLambda9.f$1 = volumeRow;
            volumeDialogImplSubDisplay$$ExternalSyntheticLambda9.f$2 = i;
            VarHandle.storeStoreFence();
            volumeSeekBarSubDisplay2.setOnClickListener(volumeDialogImplSubDisplay$$ExternalSyntheticLambda9);
        } else {
            volumeRow.icon.setImportantForAccessibility(2);
        }
        volumeRow.icon.setScaleType(ListPopupWindow$$ExternalSyntheticOutline0.m(this.mContext) == 1 ? ImageView.ScaleType.FIT_END : ImageView.ScaleType.FIT_START);
        volumeRow.lastLevel = 0;
        volumeRow.jsonRes = "";
        this.mRows.add(volumeRow);
    }

    public final void dismissH$1(int i) {
        if (LogUtil.getNormalDebug()) {
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "mDialog.dismiss() reason: ", " from: ");
            sbM.append(Debug.getCaller());
            sbM.append(" mShowing = ");
            sbM.append(this.mShowing);
            sbM.append(" , ");
            ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", sbM, this.mDismissAnimPlaying);
        }
        try {
            ((SysUiStateImpl) this.mSysUiState.setFlag(32768L, false)).commitUpdate(0);
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", "showH setFlag SYSUI_STATE_DIALOG_SHOWING false");
            }
        } catch (IllegalArgumentException e) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", "dismissH setFlag IllegalArgumentException: " + e);
            }
        } catch (Exception e2) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", " dismissH setFlag Exception: " + e2);
            }
        }
        if (this.mDismissAnimPlaying || !this.mShowing) {
            return;
        }
        if (this.mHearing.getVisibility() == 0) {
            this.mHearing.setVisibility(8);
        }
        this.mShowing = false;
        this.mHandler.removeMessages(2);
        this.mHandler.removeMessages(1);
        this.mShowAnimPlaying = false;
        this.mDismissAnimPlaying = true;
        this.mValueAnimator.cancel();
        this.mValueAnimator.start();
        this.mVolumeRowAnimSubDisplay.startExitAnim();
        Events.writeEvent(1, Integer.valueOf(i));
        SubDisplayQSController.INSTANCE.setQsWindowDisable(this.mContext, false, "volume");
        DialogContentUpdateToSecondaryHomeController dialogContentUpdateToSecondaryHomeController = this.mDialogContentUpdateToSecondaryHomeController;
        if (dialogContentUpdateToSecondaryHomeController != null) {
            dialogContentUpdateToSecondaryHomeController.updateDialogContent("volume_dialog", false);
        }
        AccessibilityManagerWrapper accessibilityManagerWrapper = this.mAccessibilityMgr;
        if (accessibilityManagerWrapper != null) {
            accessibilityManagerWrapper.mAccessibilityManager.removeAccessibilityServicesStateChangeListener(this.mA11yServicesStateChangeListener);
        }
    }

    public final VolumeRow findRow(int i) {
        for (VolumeRow volumeRow : this.mRows) {
            if (volumeRow.stream == i) {
                return volumeRow;
            }
        }
        return null;
    }

    public final Context getSubdisplayContext(Context context) {
        return context.createDisplayContext(getDisplay());
    }

    public final void init() throws Resources.NotFoundException {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", "init  VolumeDialogImplSubDisplay : ");
        }
        initDialog$1();
        this.mController.addCallback(this.mControllerCallbackH, this.mHandler);
        this.mController.getState();
        this.mConfigurationController.addCallback(this);
        int i = 0;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f);
        this.mValueAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(this.mVolumeRowAnimSubDisplay.getEaseInterpolator());
        this.mValueAnimator.setDuration(550L);
        ValueAnimator valueAnimator = this.mValueAnimator;
        VolumeDialogImplSubDisplay$$ExternalSyntheticLambda5 volumeDialogImplSubDisplay$$ExternalSyntheticLambda5 = new VolumeDialogImplSubDisplay$$ExternalSyntheticLambda5();
        volumeDialogImplSubDisplay$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(volumeDialogImplSubDisplay$$ExternalSyntheticLambda5);
        DeviceStateController.getInstance().addCallback(this.mStateChangedListener);
        if ("1".equals(VolumeFeatureOption.INSTANCE.getVolumeThreekeyLocation())) {
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isOplusAlertSlider()) {
                this.mThreeKeystate = Settings.Global.getInt(this.mContext.getContentResolver(), RingModeRepository.ALERT_SLIDER_MODE, -1);
                ThreeKeyStateListener.getInstance().addObserver(this.mContext, this);
                DisplayChangeListener displayChangeListener = new DisplayChangeListener();
                displayChangeListener.this$0 = this;
                VarHandle.storeStoreFence();
                this.mDisplayChangeListener = displayChangeListener;
                initThreeKeyDialog();
                this.mSubDisplayRotation = getDisplay().getRotation();
                if (LogUtil.getNormalDebug()) {
                    ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.mSubDisplayRotation, LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", new StringBuilder("init mSubDisplayRotation = "));
                }
                this.mDisplayManager.registerDisplayListener(this.mDisplayChangeListener, this.mHandler, 4L);
            }
        }
        AccessibilityManagerWrapper accessibilityManagerWrapper = this.mAccessibilityMgr;
        if (accessibilityManagerWrapper != null) {
            accessibilityManagerWrapper.mAccessibilityManager.addAccessibilityServicesStateChangeListener(this.mA11yServicesStateChangeListener);
            H h = this.mHandler;
            VolumeDialogImplSubDisplay$$ExternalSyntheticLambda4 volumeDialogImplSubDisplay$$ExternalSyntheticLambda4 = new VolumeDialogImplSubDisplay$$ExternalSyntheticLambda4(i);
            volumeDialogImplSubDisplay$$ExternalSyntheticLambda4.f$0 = this;
            VarHandle.storeStoreFence();
            h.post(volumeDialogImplSubDisplay$$ExternalSyntheticLambda4);
        }
    }

    public final void initDialog$1() {
        removeDialogViewFromWindow();
        this.mShowing = false;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.mParams = layoutParams;
        layoutParams.screenOrientation = 2;
        layoutParams.flags = (layoutParams.flags & (-65539)) | 17696004;
        layoutParams.format = -3;
        layoutParams.gravity = 17;
        layoutParams.setBlurBehindRadius(this.mBlurRadius);
        WindowManager.LayoutParams layoutParams2 = this.mParams;
        layoutParams2.height = -1;
        layoutParams2.width = -1;
        layoutParams2.type = 2020;
        layoutParams2.layoutInDisplayCutoutMode = 1;
        OplusBaseLayoutParamsAddon.setOplusFlags(layoutParams2, 8);
        Context contextCreateContextAsUser = this.mContext.createDisplayContext(getDisplay()).createWindowContext(2038, null).createContextAsUser(new UserHandle(OsBinderCacheUtils.getCurrentUserId()), 1);
        this.mWindowContext = contextCreateContextAsUser;
        VolumeDialogViewSubDisplay volumeDialogViewSubDisplay = (VolumeDialogViewSubDisplay) LayoutInflater.from(contextCreateContextAsUser).inflate(R.layout.oplus_volume_dialog_dragonfly, (ViewGroup) null);
        this.mDialogView = volumeDialogViewSubDisplay;
        volumeDialogViewSubDisplay.setVisibility(8);
        VolumeDialogViewSubDisplay volumeDialogViewSubDisplay2 = this.mDialogView;
        VolumeDialogImplSubDisplay$$ExternalSyntheticLambda7 volumeDialogImplSubDisplay$$ExternalSyntheticLambda7 = new VolumeDialogImplSubDisplay$$ExternalSyntheticLambda7();
        volumeDialogImplSubDisplay$$ExternalSyntheticLambda7.f$0 = this;
        VarHandle.storeStoreFence();
        volumeDialogViewSubDisplay2.setOnCancelListener(volumeDialogImplSubDisplay$$ExternalSyntheticLambda7);
        this.mHearing = this.mDialogView.findViewById(R.id.hearing);
        LinearLayout linearLayout = (LinearLayout) this.mDialogView.findViewById(R.id.vertical_volume_row_container);
        this.mVerticalRowsContainer = linearLayout;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        linearLayout.setOnTouchListener(anonymousClass2);
        this.mVolumeRowAnimSubDisplay = new VolumeRowAnimSubDisplay(this.mVerticalRowsContainer);
        this.mDialogView.findViewById(R.id.btn_ok).setOnClickListener(this);
        this.mDialogView.setClickable(true);
        this.mDialogView.setOnClickListener(this);
        ((TextView) this.mDialogView.findViewById(R.id.tv1)).setText(this.mWindowContext.getText(R.string.safe_media_volume_hearing_reminder_title));
        ((TextView) this.mDialogView.findViewById(R.id.tv2)).setText(this.mWindowContext.getText(R.string.safe_media_headphone_volume_is_high_warning_dragonfly));
        ((TextView) this.mDialogView.findViewById(R.id.btn_ok)).setText(this.mWindowContext.getText(R.string.safety_volume_confirm_yes_know));
        ((WindowManager) this.mWindowContext.getSystemService(WindowManager.class)).addView(this.mDialogView, this.mParams);
        ViewRootImpl parent = this.mDialogView.getRootView().getParent();
        if (parent != null) {
            VolumeDialogViewSubDisplay volumeDialogViewSubDisplay3 = this.mDialogView;
            WindowOnBackInvokedDispatcher onBackInvokedDispatcher = parent.getOnBackInvokedDispatcher();
            AnonymousClass3 anonymousClass3 = new AnonymousClass3();
            anonymousClass3.this$0 = this;
            VarHandle.storeStoreFence();
            OplusNavBarUtils.invokedCallback(volumeDialogViewSubDisplay3, onBackInvokedDispatcher, anonymousClass3);
        }
        COUIRoundDrawable cOUIRoundDrawable = new COUIRoundDrawable();
        cOUIRoundDrawable.setFillColor(this.mWindowContext.getColor(R.color.coui_color_primary_blue));
        cOUIRoundDrawable.setRadius(GlobalActionsUtils.dp2px(this.mContext, 22.0f));
        this.mDialogView.findViewById(R.id.btn_ok).setBackground(cOUIRoundDrawable);
        ColorDrawable colorDrawable = new ColorDrawable(this.mWindowContext.getColor(R.color.volume_dragonfly_bg_color));
        this.mBackgroundColorDrawable = colorDrawable;
        this.mDialogView.setBackground(colorDrawable);
        View viewFindViewById = this.mDialogView.findViewById(R.id.view_content);
        VolumeDialogImplSubDisplay$$ExternalSyntheticLambda8 volumeDialogImplSubDisplay$$ExternalSyntheticLambda8 = new VolumeDialogImplSubDisplay$$ExternalSyntheticLambda8();
        volumeDialogImplSubDisplay$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        viewFindViewById.setOnTouchListener(volumeDialogImplSubDisplay$$ExternalSyntheticLambda8);
        if (this.mRows.isEmpty()) {
            if (!AudioSystem.isSingleVolume(this.mContext)) {
                addRow$1(10, R.drawable.systemui_icon_volume_accessibility, R.drawable.systemui_icon_volume_accessibility);
            }
            addRow$1(3, R.drawable.systemui_icon_volume_media, R.drawable.systemui_icon_volume_media_mute);
            LogUtil.i(LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", "isOplusAssistantVolumeSupport: " + FeatureOption.isOplusAssistantVolumeSupport());
            if (FeatureOption.isOplusAssistantVolumeSupport()) {
                addRow$1(11, R.drawable.systemui_icon_volume_assistant, R.drawable.systemui_icon_volume_assistant_mute);
            }
            if (!AudioSystem.isSingleVolume(this.mContext)) {
                addRow$1(2, R.drawable.systemui_icon_volume_ringer, R.drawable.systemui_icon_volume_ringer_mute);
                addRow$1(5, R.drawable.systemui_icon_volume_notification_multi_app, R.drawable.systemui_icon_volume_notification_mute_multi_app);
                addRow$1(4, R.drawable.systemui_icon_volume_alarm, R.drawable.systemui_icon_volume_alarm);
                addRow$1(0, R.drawable.systemui_icon_volume_voice, R.drawable.systemui_icon_volume_voice);
                addRow$1(6, R.drawable.systemui_icon_volume_bt_sco, R.drawable.systemui_icon_volume_bt_sco);
                addRow$1(1, R.drawable.systemui_icon_volume_ringer, R.drawable.systemui_icon_volume_ringer_mute);
            }
        }
        ((WindowManager) this.mWindowContext.getSystemService(WindowManager.class)).addCrossWindowBlurEnabledListener(this.mBlurEnabledListener);
        updateRowsH(getActiveRow());
    }

    public final void initThreeKeyDialog() throws Resources.NotFoundException {
        LogUtil.i(LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", "initThreeKeyDialog");
        Dialog dialog = new Dialog(getSubdisplayContext(this.mContext));
        this.mThreeKeyDialog = dialog;
        Window window = dialog.getWindow();
        this.mThreeKeyWindow = window;
        window.requestFeature(1);
        this.mThreeKeyWindow.setBackgroundDrawable(new ColorDrawable(0));
        this.mThreeKeyWindow.clearFlags(2);
        this.mThreeKeyWindow.addFlags(17564008);
        this.mThreeKeyDialog.setCanceledOnTouchOutside(false);
        this.mThreeKeyWindow.setWindowAnimations(-1);
        WindowManager.LayoutParams attributes = this.mThreeKeyWindow.getAttributes();
        this.mWindowLayoutParams = attributes;
        attributes.screenOrientation = 2;
        attributes.type = 2020;
        attributes.format = -3;
        OplusBaseLayoutParamsAddon.setOplusFlags(attributes, 8);
        updateThreeKeyDialogLayoutY();
        this.mThreeKeyWindow.setAttributes(this.mWindowLayoutParams);
        this.mThreeKeyWindow.setSoftInputMode(48);
        this.mThreeKeyDialog.setContentView(R.layout.op_threekey_dialog);
        this.mThreeKeyDialogView = (ViewGroup) this.mThreeKeyDialog.findViewById(R.id.threekey_layout);
        updateThreeKeyDialogLayoutY();
        this.mThreeKeyIcon = (ImageView) this.mThreeKeyDialog.findViewById(R.id.threekey_icon);
        this.mThreeKeyText = (TextView) this.mThreeKeyDialog.findViewById(R.id.threekey_text);
        Resources resources = this.mContext.getResources();
        this.mThemeTextColor = resources.getColor(R.color.oplus_contorl_text_color_primary_light);
        this.mThemeBgColor = resources.getColor(R.color.op_control_bg_color_control_light);
        this.mThemeIconColor = -16777216;
        TextView textView = this.mThreeKeyText;
        if (textView != null) {
            textView.setTextColor(this.mThemeTextColor);
        }
        ImageView imageView = this.mThreeKeyIcon;
        if (imageView != null) {
            imageView.setColorFilter(this.mThemeIconColor);
        }
        ViewGroup viewGroup = this.mThreeKeyDialogView;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        viewGroup.addOnAttachStateChangeListener(anonymousClass4);
    }

    public final boolean isStreamMuted(VolumeDialogController.StreamState streamState) {
        return (this.mAutomute && streamState.level == 0) || streamState.muted;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.getId() != R.id.btn_ok) {
            this.mHandler.obtainMessage(2, 1, 0).sendToTarget();
        } else {
            showSafetyWaring(false);
            this.mAudioManager.disableSafeMediaVolume();
        }
    }

    public final void onStateChangedH(VolumeDialogController.State state, int i) {
        int i2;
        int i3;
        if (state == null) {
            return;
        }
        VolumeDialogController.State state2 = this.mState;
        if (state2 != null && (i2 = state2.ringerModeInternal) != (i3 = state.ringerModeInternal) && i3 == 1 && i2 != -1) {
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isLinearVibratorSupport()) {
                this.mVibrateAbility.vibrateByLMVibrator(2, true);
            } else {
                this.mController.vibrate(VibrationEffect.get(5));
            }
        }
        this.mState = state;
        int i4 = this.mActiveStream;
        int i5 = state.activeStream;
        if (i4 != i5) {
            this.mPrevActiveStream = i4;
            this.mActiveStream = i5;
            updateRowsH(getActiveRow());
            rescheduleTimeoutH();
        }
        for (VolumeRow volumeRow : this.mRows) {
            if (volumeRow.stream == i) {
                updateVolumeRowH(volumeRow);
            }
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onUiModeChanged() {
        this.mWindowContext.getTheme().applyStyle(this.mWindowContext.getThemeResId(), true);
    }

    public final void removeDialogViewFromWindow() {
        if (this.mDialogView != null) {
            try {
                ((WindowManager) this.mWindowContext.getSystemService(WindowManager.class)).removeView(this.mDialogView);
            } catch (Exception e) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", "removeDialogViewFromWindow: " + e);
                }
            }
        }
    }

    public final void rescheduleTimeoutH() {
        this.mHandler.removeMessages(2);
        int recommendedTimeoutMillis = this.mAccessibilityMgr.mAccessibilityManager.getRecommendedTimeoutMillis(1950, 4);
        H h = this.mHandler;
        h.sendMessageDelayed(h.obtainMessage(2, 3, 0), recommendedTimeoutMillis);
        this.mController.userActivity();
    }

    public final boolean shouldShow$1() {
        if (!OplusOSAodManager.getInstance().mAodIsShow || AodData.getInstance(this.mContext).mAodOptionsMgr.isCurrentFullScreen()) {
            boolean zIsOpenOrHalfOpen = DeviceStateController.getInstance().isOpenOrHalfOpen();
            if (LogUtil.getNormalDebug()) {
                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m("isOpenOrHalfOpen: ", LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", zIsOpenOrHalfOpen);
            }
            return !zIsOpenOrHalfOpen;
        }
        if (!LogUtil.getNormalDebug()) {
            return false;
        }
        LogUtil.d(LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", "don't show volume dialog when aod is showing");
        return false;
    }

    public final void showSafetyWaring(boolean z) {
        if (!this.mShowing) {
            this.mShowing = true;
            this.mDialogView.setVisibility(0);
            if (this.mCrossWindowBlurEnabled) {
                this.mParams.setBlurBehindRadius(this.mBlurRadius);
                ((WindowManager) this.mWindowContext.getSystemService(WindowManager.class)).updateViewLayout(this.mDialogView, this.mParams);
            }
        }
        this.mValueAnimator.cancel();
        this.mShowAnimPlaying = false;
        this.mDismissAnimPlaying = false;
        if (z) {
            Drawable background = this.mDialogView.findViewById(R.id.btn_ok).getBackground();
            if (background != null) {
                background.setTint(this.mWindowContext.getColor(R.color.coui_color_primary_blue));
            }
            this.mVerticalRowsContainer.clearAnimation();
            this.mVerticalRowsContainer.setVisibility(8);
            this.mHearing.setVisibility(0);
            this.mHearing.requestFocus();
            this.mBackgroundColorDrawable.setColor(this.mWindowContext.getColor(R.color.volume_dragonfly_hearing_color));
        } else {
            this.mHearing.clearAnimation();
            this.mHearing.setVisibility(8);
            this.mVerticalRowsContainer.setVisibility(0);
            this.mVerticalRowsContainer.requestFocus();
            this.mVolumeRowAnimSubDisplay.clear();
            this.mVolumeRowAnimSubDisplay.setEnter(true);
            boolean z2 = this.mCrossWindowBlurEnabled;
            ColorDrawable colorDrawable = this.mBackgroundColorDrawable;
            Context context = this.mWindowContext;
            if (z2) {
                colorDrawable.setColor(context.getColor(R.color.volume_dragonfly_bg_color));
            } else {
                colorDrawable.setColor(context.getColor(R.color.volume_dragonfly_bg_color_no_blur));
            }
            rescheduleTimeoutH();
        }
        this.mDialogView.setAlpha(0.0f);
        ViewPropertyAnimator viewPropertyAnimatorAnimate = this.mDialogView.animate();
        viewPropertyAnimatorAnimate.cancel();
        viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(550L).setInterpolator(this.mVolumeRowAnimSubDisplay.getEaseInterpolator()).start();
    }

    @Override // com.oplus.systemui.opthreekey.observer.ThreeKeyStateObserver
    public final void stateChange(int i) {
        LogUtil.i(LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", "current threeKeyStatus : " + this.mThreeKeystate);
        if (OplusOSAodManager.getInstance().mAodIsShow && !AodData.getInstance(this.mContext).mAodOptionsMgr.isCurrentFullScreen()) {
            LogUtil.i(LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", "Black Screen AOD state");
            return;
        }
        if (AodData.getInstance(this.mContext).mAodOptionsMgr.isCurrentFullScreen()) {
            LogUtil.i(LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", "Full Screen AOD state");
            if (!this.mPowerManager.isInteractive()) {
                turnOnScreenAndVibrate(false);
            }
        }
        this.mThreeKeystate = i;
        this.mHandler.removeMessages(9);
        this.mHandler.removeMessages(8);
        this.mHandler.obtainMessage(9, 0).sendToTarget();
    }

    public final void turnOnScreenAndVibrate(boolean z) {
        PowerManager powerManager = this.mPowerManager;
        if (powerManager != null) {
            powerManager.wakeUp(SystemClock.uptimeMillis(), 2, "safetyVolume");
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", "turn on screen for safety warning ");
            }
        }
        if (z) {
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isLinearVibratorSupport()) {
                this.mVibrateAbility.vibrateByLMVibrator(2, true);
            } else {
                this.mController.vibrate(VibrationEffect.get(5));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateRowsH(com.oplus.systemui.volume.subDisplay.VolumeDialogImplSubDisplay.VolumeRow r11) {
        /*
            r10 = this;
            android.media.AudioManager r0 = r10.mAudioManager
            boolean r0 = r0.isMusicActive()
            java.util.List r1 = r10.mRows
            java.util.Iterator r1 = r1.iterator()
        Lc:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L77
            java.lang.Object r2 = r1.next()
            com.oplus.systemui.volume.subDisplay.VolumeDialogImplSubDisplay$VolumeRow r2 = (com.oplus.systemui.volume.subDisplay.VolumeDialogImplSubDisplay.VolumeRow) r2
            int r3 = r2.stream
            int r4 = r11.stream
            r5 = 0
            r6 = 1
            if (r3 != r4) goto L22
            r7 = r6
            goto L23
        L22:
            r7 = r5
        L23:
            r8 = 10
            if (r3 != r8) goto L2a
            boolean r5 = r10.mShowA11yStream
            goto L59
        L2a:
            if (r4 != r8) goto L32
            int r8 = r10.mPrevActiveStream
            if (r3 != r8) goto L32
        L30:
            r5 = r6
            goto L59
        L32:
            r8 = 3
            if (r7 == 0) goto L46
            if (r3 == r8) goto L46
            r9 = 2
            if (r3 == r9) goto L46
            r9 = 5
            if (r3 == r9) goto L46
            r9 = 4
            if (r3 == r9) goto L46
            r9 = 11
            if (r3 == r9) goto L46
            r10.mTempImportantStrem = r3
        L46:
            if (r7 == 0) goto L49
            goto L30
        L49:
            if (r0 == 0) goto L59
            if (r4 != 0) goto L50
            if (r3 != r8) goto L50
            goto L30
        L50:
            int r7 = r10.mTempImportantStrem
            if (r7 != 0) goto L59
            if (r4 != r8) goto L59
            if (r3 != 0) goto L59
            goto L30
        L59:
            if (r5 == 0) goto L71
            android.view.View r3 = r2.view
            android.view.ViewParent r3 = r3.getParent()
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            if (r3 == 0) goto L6a
            android.view.View r4 = r2.view
            r3.removeView(r4)
        L6a:
            android.widget.LinearLayout r3 = r10.mVerticalRowsContainer
            android.view.View r4 = r2.view
            r3.addView(r4)
        L71:
            android.view.View r2 = r2.view
            com.oplus.systemui.volume.utils.OplusVolumeExKt.setVisOrGone(r2, r5)
            goto Lc
        L77:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.volume.subDisplay.VolumeDialogImplSubDisplay.updateRowsH(com.oplus.systemui.volume.subDisplay.VolumeDialogImplSubDisplay$VolumeRow):void");
    }

    public final void updateThreeKeyDialogLayoutY() throws Resources.NotFoundException {
        EdgeBackGestureHandler$$ExternalSyntheticOutline0.m(this.mSubDisplayRotation, LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", new StringBuilder("updateThreeKeyDialogLayoutY--mSubDisplayRotation="));
        int dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(R.dimen.op_threekey_dialog_padding);
        int dimensionPixelSize2 = this.mContext.getResources().getDimensionPixelSize(R.dimen.op_threekey_dialog_inner_height);
        if (this.mThreeKeyDialogView != null) {
            int i = this.mSubDisplayRotation;
            if (i == 0) {
                WindowManager.LayoutParams layoutParams = this.mWindowLayoutParams;
                layoutParams.gravity = 8388659;
                layoutParams.y = OpVolumeUtils.getDimensionPixelSize(this.mContext.getResources(), R.dimen.three_key_subdisplay_rotation_0, OneHandedConstant.DEFAULT_SCREEN_WIDTH) - dimensionPixelSize;
                this.mThreeKeyDialogView.setPivotX(0.0f);
                this.mThreeKeyDialogView.setPivotY(dimensionPixelSize2 / 2.0f);
                this.mThreeKeyDialogView.setScaleX(0.8f);
                this.mThreeKeyDialogView.setScaleY(0.8f);
                return;
            }
            if (i == 2) {
                WindowManager.LayoutParams layoutParams2 = this.mWindowLayoutParams;
                layoutParams2.gravity = 8388661;
                layoutParams2.y = OpVolumeUtils.getDimensionPixelSize(this.mContext.getResources(), R.dimen.three_key_subdisplay_rotation_2, OneHandedConstant.DEFAULT_SCREEN_WIDTH) - dimensionPixelSize;
                this.mThreeKeyDialogView.setPivotX(r0.getWidth());
                this.mThreeKeyDialogView.setPivotY(dimensionPixelSize2 / 2.0f);
                this.mThreeKeyDialogView.setScaleX(0.8f);
                this.mThreeKeyDialogView.setScaleY(0.8f);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:237:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x06b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateVolumeRowH(com.oplus.systemui.volume.subDisplay.VolumeDialogImplSubDisplay.VolumeRow r32) {
        /*
            Method dump skipped, instructions count: 1817
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.volume.subDisplay.VolumeDialogImplSubDisplay.updateVolumeRowH(com.oplus.systemui.volume.subDisplay.VolumeDialogImplSubDisplay$VolumeRow):void");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.subDisplay.VolumeDialogImplSubDisplay$6, reason: invalid class name */
    public final class AnonymousClass6 implements VolumeDialogController.Callbacks {
        public /* synthetic */ VolumeDialogImplSubDisplay this$0;

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onAccessibilityModeChanged(Boolean bool) {
            VolumeDialogImplSubDisplay volumeDialogImplSubDisplay = this.this$0;
            volumeDialogImplSubDisplay.mShowA11yStream = bool != null && bool.booleanValue();
            VolumeRow activeRow = volumeDialogImplSubDisplay.getActiveRow();
            if (volumeDialogImplSubDisplay.mShowA11yStream || 10 != activeRow.stream) {
                volumeDialogImplSubDisplay.updateRowsH(activeRow);
            } else {
                volumeDialogImplSubDisplay.dismissH$1(7);
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onCaptionComponentStateChanged(Boolean bool, Boolean bool2) {
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onCaptionEnabledStateChanged(Boolean bool, Boolean bool2) {
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onConfigurationChanged() throws Resources.NotFoundException {
            VolumeDialogImplSubDisplay volumeDialogImplSubDisplay = this.this$0;
            Dialog dialog = volumeDialogImplSubDisplay.mThreeKeyDialog;
            if (dialog != null && dialog.isShowing()) {
                volumeDialogImplSubDisplay.mThreeKeyDialog.dismiss();
            }
            volumeDialogImplSubDisplay.initDialog$1();
            volumeDialogImplSubDisplay.initThreeKeyDialog();
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onDateChanged() {
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onDismissRequested(int i) {
            this.this$0.dismissH$1(i);
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onLayoutDirectionChanged(int i) {
            if (LogUtil.getNormalDebug()) {
                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i, "onLayoutDirectionChanged ", LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay");
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onScreenOff() {
            VolumeDialogImplSubDisplay volumeDialogImplSubDisplay = this.this$0;
            volumeDialogImplSubDisplay.dismissH$1(4);
            Dialog dialog = volumeDialogImplSubDisplay.mThreeKeyDialog;
            if (dialog == null || !dialog.isShowing()) {
                return;
            }
            volumeDialogImplSubDisplay.mThreeKeyDialog.dismiss();
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onShowCsdWarning(int i, int i2) {
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onShowRequested(int i, boolean z, int i2) {
            VolumeDialogImplSubDisplay.m10611$$Nest$mshowH(this.this$0, i);
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onShowSafetyWarning(int i) {
            boolean zIsGameMlbbSupport = FeatureOption.isGameMlbbSupport();
            VolumeDialogImplSubDisplay volumeDialogImplSubDisplay = this.this$0;
            if (zIsGameMlbbSupport) {
                volumeDialogImplSubDisplay.mController.getAudioManager().disableSafeMediaVolume();
                LogUtil.i(LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", "don't show volume dialog for MLBB version");
                return;
            }
            if (volumeDialogImplSubDisplay.shouldShow$1()) {
                VolumeDialogImplSubDisplay volumeDialogImplSubDisplay2 = this.this$0;
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", "showSafetyWarningH");
                }
                if (((i & 1025) != 0 || volumeDialogImplSubDisplay2.mShowing) && volumeDialogImplSubDisplay2.mHearing.getVisibility() != 0) {
                    synchronized (volumeDialogImplSubDisplay2.mSafetyWarningLock) {
                        try {
                            volumeDialogImplSubDisplay2.showSafetyWaring(true);
                            if (!volumeDialogImplSubDisplay2.mPowerManager.isInteractive()) {
                                volumeDialogImplSubDisplay2.turnOnScreenAndVibrate(true);
                            }
                        } finally {
                        }
                    }
                }
                volumeDialogImplSubDisplay2.rescheduleTimeoutH();
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onShowSilentHint() {
            VolumeDialogImplSubDisplay volumeDialogImplSubDisplay = this.this$0;
            if (volumeDialogImplSubDisplay.mSilentMode) {
                volumeDialogImplSubDisplay.mController.setRingerMode(2, false);
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onShowVibrateHint() {
            VolumeDialogImplSubDisplay volumeDialogImplSubDisplay = this.this$0;
            if (volumeDialogImplSubDisplay.mSilentMode) {
                volumeDialogImplSubDisplay.mController.setRingerMode(0, false);
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onStateChanged(VolumeDialogController.State state) {
            this.this$0.onStateChangedH(state);
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onThemeChanged() {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", "theme change");
            }
            this.this$0.initDialog$1();
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onVolumeChangedFromKey() {
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onVolumeKeyUp() {
            VolumeDialogImplSubDisplay volumeDialogImplSubDisplay = this.this$0;
            if (volumeDialogImplSubDisplay.mShowing) {
                volumeDialogImplSubDisplay.mVolumeRowAnimSubDisplay.stopTouchEffect();
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onStateChanged(VolumeDialogController.State state, int i, boolean z) {
            this.this$0.onStateChangedH(state, i);
        }
    }

    public final void onStateChangedH(VolumeDialogController.State state) {
        if (state == null) {
            return;
        }
        this.mState = state;
        int i = this.mActiveStream;
        int i2 = state.activeStream;
        if (i != i2) {
            this.mPrevActiveStream = i;
            this.mActiveStream = i2;
        }
        Iterator it = this.mRows.iterator();
        while (it.hasNext()) {
            updateVolumeRowH((VolumeRow) it.next());
        }
    }
}
