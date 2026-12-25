package com.oplus.systemui.media.output;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.media.MediaRoute2Info;
import android.os.Bundle;
import android.os.Handler;
import android.text.BidiFormatter;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.media.BluetoothMediaDevice;
import com.android.settingslib.media.MediaDevice;
import com.android.systemui.R;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.media.dialog.MediaItem;
import com.android.systemui.media.dialog.MediaOutputAdapterBase;
import com.android.systemui.media.dialog.MediaSwitchingController;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.anim.OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl$$ExternalSyntheticOutline0;
import com.oplus.systemui.media.output.OplusMediaOutputItemBgAnimator;
import com.oplus.systemui.media.output.OplusMediaOutputSeekbar;
import com.oplus.systemui.media.output.data.OutputAudioSharingInteractor;
import com.oplus.systemui.media.output.data.OutputMediaVolumeController;
import com.oplus.systemui.qs.base.res.BaseQSResPool;
import com.oplus.systemui.qs.base.tile.PressFeedbackHelper;
import com.oplus.systemui.qs.base.util.PrefUtil;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.detail.utils.QsDetailBackgroundUtils;
import com.oplus.util.OplusDarkModeUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.common.view.ViewExtKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaOutputAdapter extends MediaOutputAdapterBase {
    public static final Companion Companion = new Companion();
    private static final String OUTPUT_PREF_KEY_LAST_MUSIC_VOLUME_LEVEL_PRIMARY = "outputLastQsMusicVolumeLevelPrimary";
    private static final String OUTPUT_PREF_KEY_LAST_MUSIC_VOLUME_LEVEL_SECONDARY = "outputLastQsMusicVolumeLevelSecondary";
    private static final String SHARING_ROLE_KEY = "role";
    private static final String TAG = "OplusMediaOutputAdapter";
    private final Map<String, OplusMediaOutputItemBgAnimator.AnimationHolder> animationHolders;
    private final OutputAudioSharingInteractor audioSharingInteractor;
    public boolean bluetoothConnected;
    private final Context context;
    public boolean currentClickPhoneMediaDevice;
    private final Runnable delayedUpdateItems;
    public int deviceCount;
    public boolean disableSecondaryDevice;
    public boolean isMainContentPressFeedback;
    public boolean isVolumeFixed;
    public int lastVolumeLevelPrimary;
    public int lastVolumeLevelSecondary;
    private final OplusMediaOutputSwitchingPage mediaOutputSwitchingPage;
    private List<MediaItem.DeviceMediaItem> pendingItems;
    private RecyclerView recyclerView;
    public final long resetVolumeLevelDelay;
    public final long volumeUpdateDelayMs;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MediaDeviceViewHolder extends MediaOutputAdapterBase.MediaDeviceViewHolderBase {
        public static final /* synthetic */ int $r8$clinit = 0;
        private Drawable blurBackground;
        private final EffectiveAnimationView checkBox;
        private final FrameLayout checkBoxFrame;
        private final Context context;
        public int defaultSeekBarProgressColor;
        private final ColorDrawable defaultSeekBarProgressDrawable;
        private final Runnable delayedTask;
        public boolean deviceDisabled;
        private final FrameLayout iconAreaLayout;
        private final OplusMediaOutputItemBgAnimator itemBgAnimator;
        public int latestUpdateVolume;
        private final FrameLayout mainContent;
        private final FrameLayout progressBarParent;
        private final OplusMediaOutputSeekbar seekBar;
        private final TextView subTitleText;
        private final ImageView titleIcon;
        private final TextView titleText;
        private final View view;
        private OutputMediaVolumeController volumeControl;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public abstract class MediaSeekBarChangedListener implements COUISeekBar.OnSeekBarChangeListener {
            private final MediaDevice mediaDevice;
            public boolean startFromMute;
            private final SeekBarVolumeControl volumeControl;

            public MediaSeekBarChangedListener(MediaDevice mediaDevice, SeekBarVolumeControl seekBarVolumeControl) {
                this.mediaDevice = mediaDevice;
                this.volumeControl = seekBarVolumeControl;
            }

            public final boolean getStartFromMute() {
                return this.startFromMute;
            }

            @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
            public void onProgressChanged(COUISeekBar cOUISeekBar, int i, boolean z) {
                MediaDevice mediaDevice = this.mediaDevice;
                MediaDeviceViewHolder mediaDeviceViewHolder = MediaDeviceViewHolder.this;
                if (mediaDevice == null || !z) {
                    OplusMediaOutputAdapter.this.setIsDragging(false);
                    return;
                }
                if (this.startFromMute) {
                    MediaDeviceViewHolder.updateUnMutedVolumeIcon$default(mediaDeviceViewHolder, mediaDevice);
                    mediaDeviceViewHolder.updateVolumeText(MediaOutputAdapterBase.ConnectionState.CONNECTED, false);
                    this.startFromMute = false;
                } else if (z && i == 0) {
                    mediaDeviceViewHolder.updateMutedVolumeIcon(mediaDevice);
                    mediaDeviceViewHolder.updateVolumeText(MediaOutputAdapterBase.ConnectionState.CONNECTED, true);
                    this.startFromMute = true;
                }
                OplusMediaOutputSeekbar.Companion.getClass();
                int i2 = i / 1000;
                if (i2 != ((OplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$1) this.volumeControl).getVolume()) {
                    mediaDeviceViewHolder.latestUpdateVolume = i2;
                    ((OplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$1) this.volumeControl).setVolume(i2);
                }
            }

            @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(COUISeekBar cOUISeekBar) {
                Handler mainHandler = SystemUIThreadUtil.getMainHandler();
                MediaDeviceViewHolder mediaDeviceViewHolder = MediaDeviceViewHolder.this;
                mainHandler.removeCallbacks(mediaDeviceViewHolder.delayedTask);
                OplusMediaOutputSeekbar.Companion companion = OplusMediaOutputSeekbar.Companion;
                int progress = cOUISeekBar.getProgress();
                companion.getClass();
                int i = progress / 1000;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("onStartTrackingTouch: currentVolume=", i, ((OplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$1) this.volumeControl).getVolume(), " volumeControl.volume=", "OplusMediaOutputAdapter-->"));
                }
                this.startFromMute = i == 0;
                OplusMediaOutputAdapter.this.setIsDragging(true);
            }

            @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(COUISeekBar cOUISeekBar) {
                OplusMediaOutputSeekbar.Companion companion = OplusMediaOutputSeekbar.Companion;
                int progress = cOUISeekBar.getProgress();
                companion.getClass();
                int i = progress / 1000;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("onStopTrackingTouch: currentVolume=", i, ((OplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$1) this.volumeControl).getVolume(), " volumeControl.volume=", "OplusMediaOutputAdapter-->"));
                }
                if (i == 0) {
                    cOUISeekBar.setProgress(0);
                }
                MediaDeviceViewHolder mediaDeviceViewHolder = MediaDeviceViewHolder.this;
                mediaDeviceViewHolder.latestUpdateVolume = i;
                OplusMediaOutputAdapter oplusMediaOutputAdapter = OplusMediaOutputAdapter.this;
                OplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$1 oplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$1 = (OplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$1) this.volumeControl;
                oplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$1.currentVolume = i;
                OutputMediaVolumeController outputMediaVolumeController = oplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$1.this$0.volumeControl;
                if (outputMediaVolumeController != null) {
                    outputMediaVolumeController.flushPendingVolume(i);
                }
                oplusMediaOutputAdapter.setIsDragging(false);
                SystemUIThreadUtil.getMainHandler().postDelayed(mediaDeviceViewHolder.delayedTask, oplusMediaOutputAdapter.resetVolumeLevelDelay);
            }

            public final void setStartFromMute(boolean z) {
                this.startFromMute = z;
            }
        }

        public MediaDeviceViewHolder(View view, Context context) {
            super(view, context);
            this.view = view;
            this.context = context;
            FrameLayout frameLayout = (FrameLayout) view.requireViewById(R.id.main_content);
            this.mainContent = frameLayout;
            OplusMediaOutputSeekbar oplusMediaOutputSeekbar = (OplusMediaOutputSeekbar) view.requireViewById(R.id.volume_seekbar);
            this.seekBar = oplusMediaOutputSeekbar;
            this.iconAreaLayout = (FrameLayout) view.requireViewById(R.id.icon_area);
            this.titleText = (TextView) view.requireViewById(R.id.title);
            this.subTitleText = (TextView) view.requireViewById(R.id.subtitle);
            this.titleIcon = (ImageView) view.requireViewById(R.id.title_icon);
            this.checkBoxFrame = (FrameLayout) view.requireViewById(R.id.check_box_area);
            this.checkBox = (EffectiveAnimationView) view.requireViewById(R.id.check_box);
            this.progressBarParent = (FrameLayout) view.requireViewById(R.id.media_output_progressbar_parent);
            this.latestUpdateVolume = -1;
            this.defaultSeekBarProgressDrawable = new ColorDrawable();
            OplusMediaOutputAdapter$delayedUpdateItems$1 oplusMediaOutputAdapter$delayedUpdateItems$1 = new OplusMediaOutputAdapter$delayedUpdateItems$1(1);
            oplusMediaOutputAdapter$delayedUpdateItems$1.this$0 = this;
            VarHandle.storeStoreFence();
            this.delayedTask = oplusMediaOutputAdapter$delayedUpdateItems$1;
            this.itemBgAnimator = new OplusMediaOutputItemBgAnimator(context, frameLayout, oplusMediaOutputSeekbar);
            ViewExtKt.addOnTouchListener(frameLayout, new PressFeedbackHelper.QsTilePressFeedback(frameLayout) { // from class: com.oplus.systemui.media.output.OplusMediaOutputAdapter.MediaDeviceViewHolder.1
                @Override // com.oplus.systemui.qs.base.tile.PressFeedbackHelper.QsTilePressFeedback, android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    MediaDeviceViewHolder mediaDeviceViewHolder = MediaDeviceViewHolder.this;
                    if (mediaDeviceViewHolder.deviceDisabled || Intrinsics.areEqual(mediaDeviceViewHolder.getMainContent().getTag(), "connected") || oplusMediaOutputAdapter.isMainContentPressFeedback) {
                        return false;
                    }
                    if (motionEvent == null) {
                        return super.onTouch(view2, motionEvent);
                    }
                    if (motionEvent.getAction() == 1) {
                        oplusMediaOutputAdapter.isMainContentPressFeedback = true;
                    }
                    return super.onTouch(view2, motionEvent) || !MediaDeviceViewHolder.this.getMainContent().isClickable();
                }
            }, false);
        }

        private final ColorDrawable getDefaultSeekBarProgressDrawable() {
            int color;
            boolean zShouldUseLightColor = shouldUseLightColor();
            Context context = this.context;
            if (zShouldUseLightColor) {
                color = context.getColor(R.color.qs_media_output_device_low_progress_color);
            } else if (!QsColorUtil.isNeedDarkThemeColor(context, false) || shouldUseDarkItemBackground()) {
                color = this.context.getColor(R.color.qs_media_output_device_seekbar_progress);
            } else {
                boolean zIsRealDialog = OplusMediaOutputAdapter.this.mediaOutputSwitchingPage.isRealDialog();
                Context context2 = this.context;
                color = zIsRealDialog ? context2.getColor(R.color.qs_media_output_device_seekbar_progress) : context2.getColor(R.color.qs_media_output_device_title_color_connected);
            }
            if (this.defaultSeekBarProgressColor != color) {
                this.defaultSeekBarProgressColor = color;
                this.defaultSeekBarProgressDrawable.setColor(color);
            }
            return this.defaultSeekBarProgressDrawable;
        }

        public static /* synthetic */ void updateUnMutedVolumeIcon$default(MediaDeviceViewHolder mediaDeviceViewHolder, MediaDevice mediaDevice) {
            mediaDeviceViewHolder.updateUnMutedVolumeIcon(mediaDevice, MediaOutputAdapterBase.ConnectionState.CONNECTED, 1.0f);
        }

        public final void applyContentStateDescription(String str) {
            this.view.setStateDescription(str);
            this.mainContent.setStateDescription(str);
            this.titleText.setStateDescription(str);
        }

        @Override // com.android.systemui.media.dialog.MediaOutputAdapterBase.MediaDeviceViewHolderBase
        public final void disableSeekBar() {
            this.seekBar.setEnabled(false);
            this.seekBar.setOnTouchListener(OplusMediaOutputAdapter$MediaDeviceViewHolder$disableSeekBar$1.INSTANCE);
            this.iconAreaLayout.setOnClickListener(null);
            this.iconAreaLayout.setClickable(false);
        }

        public final int getBackgroundRes(boolean z) {
            if (z) {
                boolean zShouldUseDarkItemBackground = shouldUseDarkItemBackground();
                Context context = this.context;
                return zShouldUseDarkItemBackground ? context.getColor(R.color.qs_media_output_device_connected_dark_color) : context.getColor(R.color.qs_media_output_device_connected_color);
            }
            boolean zShouldUseDarkItemBackground2 = shouldUseDarkItemBackground();
            Context context2 = this.context;
            return zShouldUseDarkItemBackground2 ? context2.getColor(R.color.qs_media_output_device_disconnected_dark_color) : context2.getColor(R.color.qs_media_output_device_disconnected_color);
        }

        public final String getDeviceItemContentDescription(MediaDevice mediaDevice) {
            return this.context.getString(mediaDevice.getDeviceType() == 5 ? R.string.accessibility_bluetooth_name : R.string.accessibility_cast_name, mediaDevice.getName());
        }

        public final FrameLayout getMainContent() {
            return this.mainContent;
        }

        public final View getView() {
            return this.view;
        }

        public final boolean isLowSpecWithoutGlobalTheme() {
            if ((ScrimUtil.isLowGaussianLevel(this.context, false) || ScrimUtil.isWallpaperBlurDisable()) && !BaseQSResPool.globalThemeApplied()) {
                QsColorUtil.INSTANCE.getClass();
                if (!QsColorUtil.isSuperPowerSaveState) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.android.systemui.media.dialog.MediaOutputAdapterBase.MediaDeviceViewHolderBase
        public void itemClickFunction(MediaDevice mediaDevice) {
            OplusMediaOutputAdapter.this.currentClickPhoneMediaDevice = mediaDevice.getDeviceType() == 1;
        }

        /* JADX WARN: Removed duplicated region for block: B:36:0x00d8  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onBindDevice(com.android.systemui.media.dialog.MediaItem.DeviceMediaItem r24, int r25) {
            /*
                Method dump skipped, instructions count: 461
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.media.output.OplusMediaOutputAdapter.MediaDeviceViewHolder.onBindDevice(com.android.systemui.media.dialog.MediaItem$DeviceMediaItem, int):void");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v6, types: [android.widget.FrameLayout] */
        /* JADX WARN: Type inference failed for: r6v20 */
        /* JADX WARN: Type inference failed for: r6v21, types: [int] */
        /* JADX WARN: Type inference failed for: r6v29 */
        @Override // com.android.systemui.media.dialog.MediaOutputAdapterBase.MediaDeviceViewHolderBase
        public void renderDeviceItem(MediaDevice mediaDevice, MediaOutputAdapterBase.ConnectionState connectionState, boolean z, MediaOutputAdapterBase.GroupStatus groupStatus, MediaOutputAdapterBase.OngoingSessionStatus ongoingSessionStatus, View.OnClickListener onClickListener, boolean z2, String str, Drawable drawable) throws Resources.NotFoundException {
            int color;
            String str2;
            String str3;
            boolean z3;
            int i;
            Companion companion = OplusMediaOutputAdapter.Companion;
            OplusMediaOutputAdapter oplusMediaOutputAdapter = OplusMediaOutputAdapter.this;
            oplusMediaOutputAdapter.getClass();
            int role = OplusMediaOutputAdapter.getRole(mediaDevice);
            boolean zInAudioSharing = oplusMediaOutputAdapter.audioSharingInteractor.inAudioSharing();
            boolean zInAudioSharingTemporary = oplusMediaOutputAdapter.audioSharingInteractor.inAudioSharingTemporary();
            boolean z4 = mediaDevice.getDeviceType() == 3 || mediaDevice.getDeviceType() == 2;
            OplusMediaOutputAdapter$MediaDeviceViewHolder$renderDeviceItem$1 oplusMediaOutputAdapter$MediaDeviceViewHolder$renderDeviceItem$1 = new OplusMediaOutputAdapter$MediaDeviceViewHolder$renderDeviceItem$1();
            oplusMediaOutputAdapter$MediaDeviceViewHolder$renderDeviceItem$1.this$0 = oplusMediaOutputAdapter;
            oplusMediaOutputAdapter$MediaDeviceViewHolder$renderDeviceItem$1.$device = mediaDevice;
            oplusMediaOutputAdapter$MediaDeviceViewHolder$renderDeviceItem$1.$isWired = z4;
            oplusMediaOutputAdapter$MediaDeviceViewHolder$renderDeviceItem$1.$inAudioSharingTemporary = zInAudioSharingTemporary;
            oplusMediaOutputAdapter$MediaDeviceViewHolder$renderDeviceItem$1.$connectionState = connectionState;
            oplusMediaOutputAdapter$MediaDeviceViewHolder$renderDeviceItem$1.$inAudioSharing = zInAudioSharing;
            oplusMediaOutputAdapter$MediaDeviceViewHolder$renderDeviceItem$1.$role = role;
            oplusMediaOutputAdapter$MediaDeviceViewHolder$renderDeviceItem$1.$groupStatus = groupStatus;
            oplusMediaOutputAdapter$MediaDeviceViewHolder$renderDeviceItem$1.$subtitle = str;
            VarHandle.storeStoreFence();
            LogUtil.i$default(LogUtil.TAG_QS, OplusMediaOutputAdapter.TAG, null, oplusMediaOutputAdapter$MediaDeviceViewHolder$renderDeviceItem$1, 4);
            if (!oplusMediaOutputAdapter.currentClickPhoneMediaDevice && mediaDevice.getDeviceType() == 1 && connectionState == MediaOutputAdapterBase.ConnectionState.CONNECTED && oplusMediaOutputAdapter.deviceCount != 0) {
                LogUtil.i$default(LogUtil.TAG_QS, OplusMediaOutputAdapter.TAG, "not refresh phone device", null, 8);
                applyContentStateDescription(null);
                return;
            }
            float f = z2 ? 0.3f : 1.0f;
            TextView textView = this.titleText;
            int deviceType = mediaDevice.getDeviceType();
            textView.setText(deviceType != 1 ? (deviceType == 2 || deviceType == 3) ? this.context.getString(R.string.notification_media_panel_wired_headset) : mediaDevice.getName() : this.context.getString(R.string.media_out_put_this_device_name));
            this.titleText.setAlpha(f);
            if (isLowSpecWithoutGlobalTheme()) {
                this.titleText.setTextColor(shouldUseWhiteColor(connectionState, mediaDevice.getCurrentVolume() == 0) ? -1 : this.context.getResources().getColor(R.color.qs_media_output_device_title_color_connected));
            } else {
                if (shouldUseLightColor()) {
                    color = -1;
                } else {
                    color = this.context.getResources().getColor((connectionState == MediaOutputAdapterBase.ConnectionState.CONNECTED || shouldUseDarkItemBackground()) ? R.color.qs_media_output_device_title_color_connected : R.color.qs_media_output_device_title_color_disconnected);
                }
                this.titleText.setTextColor(color);
            }
            MediaOutputAdapterBase.ConnectionState connectionState2 = MediaOutputAdapterBase.ConnectionState.CONNECTED;
            if (connectionState != connectionState2) {
                updateUnMutedVolumeIcon(mediaDevice, connectionState, f);
            } else if (this.latestUpdateVolume == -1 || mediaDevice.getCurrentVolume() == this.latestUpdateVolume) {
                updateVolumeIcon(mediaDevice, mediaDevice.getCurrentVolume() == 0, connectionState, f);
            }
            if (isLowSpecWithoutGlobalTheme()) {
                this.subTitleText.setTextColor(shouldUseWhiteColor(connectionState, mediaDevice.getCurrentVolume() == 0) ? -1 : this.context.getResources().getColor(R.color.qs_media_output_device_title_color_connected));
            } else if (shouldUseLightColor()) {
                this.subTitleText.setTextColor(-1);
            }
            if (str == null || str.length() == 0) {
                boolean zInAudioSharing2 = oplusMediaOutputAdapter.audioSharingInteractor.inAudioSharing();
                TextView textView2 = this.subTitleText;
                if (connectionState != connectionState2) {
                    textView2.setVisibility(8);
                } else {
                    textView2.setVisibility(0);
                    int role2 = OplusMediaOutputAdapter.getRole(mediaDevice);
                    TextView textView3 = this.subTitleText;
                    String string = "";
                    if (zInAudioSharing2) {
                        if (role2 == 1) {
                            string = textView3.getContext().getString(R.string.qs_audio_share_status_in_use);
                        } else if (role2 == 2) {
                            string = textView3.getContext().getString(R.string.qs_audio_share_status_listening_together);
                        }
                    } else if ((mediaDevice instanceof BluetoothMediaDevice) && connectionState == connectionState2) {
                        string = textView3.getContext().getString(R.string.qs_audio_share_status_in_use);
                    }
                    textView3.setText(string);
                    textView3.setVisibility(textView3.getText().length() > 0 ? 0 : 8);
                }
            } else {
                this.subTitleText.setText(str);
                this.subTitleText.setVisibility(0);
            }
            boolean z5 = connectionState == connectionState2 && !z;
            this.itemBgAnimator.updateSeekbarVisibility(z5);
            OutputMediaVolumeController outputMediaVolumeController = this.volumeControl;
            if (z5) {
                if (outputMediaVolumeController != null) {
                    outputMediaVolumeController.destroy();
                }
                MediaSwitchingController mController = oplusMediaOutputAdapter.getMController();
                str2 = LogUtil.TAG_QS;
                str3 = OplusMediaOutputAdapter.TAG;
                this.volumeControl = new OutputMediaVolumeController(mediaDevice, mController, oplusMediaOutputAdapter.volumeUpdateDelayMs);
                int currentVolume = this.latestUpdateVolume;
                if (currentVolume == -1) {
                    currentVolume = mediaDevice.getCurrentVolume();
                }
                OplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$1 oplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$1 = new OplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$1();
                oplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$1.this$0 = this;
                oplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$1.this$1 = oplusMediaOutputAdapter;
                oplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$1.$device = mediaDevice;
                oplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$1.currentVolume = currentVolume;
                VarHandle.storeStoreFence();
                boolean z6 = oplusMediaOutputAdapter.disableSecondaryDevice && OplusMediaOutputAdapter.getRole(mediaDevice) == 2;
                if (oplusMediaOutputAdapter.isVolumeFixed || z6 || oplusMediaOutputAdapter.isPhoneCall(oplusMediaOutputAdapter.audioSharingInteractor.inAudioSharing())) {
                    disableSeekBar();
                } else {
                    this.seekBar.setEnabled(true);
                    this.seekBar.setOnTouchListener(OplusMediaOutputAdapter$MediaDeviceViewHolder$enableSeekBar$1.INSTANCE);
                    OplusMediaOutputAdapter$MediaDeviceViewHolder$enableSeekBar$2 oplusMediaOutputAdapter$MediaDeviceViewHolder$enableSeekBar$2 = new OplusMediaOutputAdapter$MediaDeviceViewHolder$enableSeekBar$2();
                    oplusMediaOutputAdapter$MediaDeviceViewHolder$enableSeekBar$2.this$0 = this;
                    oplusMediaOutputAdapter$MediaDeviceViewHolder$enableSeekBar$2.this$1 = oplusMediaOutputAdapter;
                    oplusMediaOutputAdapter$MediaDeviceViewHolder$enableSeekBar$2.$device = mediaDevice;
                    oplusMediaOutputAdapter$MediaDeviceViewHolder$enableSeekBar$2.$volumeControl = oplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$1;
                    VarHandle.storeStoreFence();
                    this.iconAreaLayout.setOnClickListener(oplusMediaOutputAdapter$MediaDeviceViewHolder$enableSeekBar$2);
                    this.iconAreaLayout.setClickable(true);
                }
                this.seekBar.setMaxVolume(mediaDevice.getMaxVolume());
                int currentVolume2 = mediaDevice.getCurrentVolume();
                if (!oplusMediaOutputAdapter.mIsDragging) {
                    int i2 = this.latestUpdateVolume;
                    boolean z7 = i2 != -1;
                    if (!z7 || currentVolume2 == i2) {
                        if (this.seekBar.getVolume() != currentVolume2 && ((i = this.latestUpdateVolume) == -1 || currentVolume2 == i)) {
                            this.seekBar.setVolume(currentVolume2);
                            this.latestUpdateVolume = -1;
                        } else if (currentVolume2 == 0 && !z7) {
                            OplusMediaOutputSeekbar oplusMediaOutputSeekbar = this.seekBar;
                            oplusMediaOutputSeekbar.setProgress(oplusMediaOutputSeekbar.getMin());
                        }
                    }
                    int i3 = this.latestUpdateVolume;
                    if (i3 == -1) {
                        i3 = currentVolume2;
                    }
                    if (i3 == 0) {
                        updateMutedVolumeIcon(mediaDevice);
                    } else {
                        updateUnMutedVolumeIcon$default(this, mediaDevice);
                    }
                    if (currentVolume2 == this.latestUpdateVolume) {
                        this.latestUpdateVolume = -1;
                    }
                } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(str2)) {
                    MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("isDragging is true device:", OplusMediaOutputAdapter.replaceFullNameWithSecureChar(mediaDevice.getName()), "OplusMediaOutputAdapter-->", "SystemUi--QuickSettings");
                }
                if (z6) {
                    this.seekBar.setProgress(0);
                }
                this.seekBar.setOnSeekBarChangeListener(new OplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$1(mediaDevice, oplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$1));
                this.seekBar.setContentDescription(this.context.getString(R.string.media_output_dialog_accessibility_seekbar));
            } else {
                str2 = LogUtil.TAG_QS;
                str3 = OplusMediaOutputAdapter.TAG;
                if (outputMediaVolumeController != null) {
                    outputMediaVolumeController.destroy();
                }
                this.volumeControl = null;
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(str2)) {
                Log.d("SystemUi--QuickSettings", "OplusMediaOutputAdapter-->".concat("updateContentClickListener: listener=" + onClickListener + ", isClickable=" + (onClickListener != null)));
            }
            this.deviceDisabled = z2;
            this.mainContent.setOnClickListener(onClickListener);
            this.mainContent.setClickable(onClickListener != null);
            boolean z8 = connectionState == connectionState2;
            this.mainContent.setTag(z8 ? "connected" : "disConnected");
            if (z8) {
                oplusMediaOutputAdapter.isMainContentPressFeedback = false;
            }
            this.itemBgAnimator.updateBackground(getBackgroundRes(z8));
            applyContentStateDescription(connectionState == connectionState2 ? this.context.getString(R.string.media_output_item_connected_state) : null);
            MediaOutputAdapterBase.ConnectionState connectionState3 = MediaOutputAdapterBase.ConnectionState.CONNECTING;
            FrameLayout frameLayout = this.progressBarParent;
            if (connectionState == connectionState3) {
                z3 = false;
                frameLayout.setVisibility(0);
            } else {
                z3 = false;
                frameLayout.setVisibility(8);
            }
            boolean z9 = connectionState == connectionState2 ? true : z3;
            boolean z10 = ((groupStatus == null || (groupStatus.getSelected() && !groupStatus.getDeselectable())) && !(!oplusMediaOutputAdapter.audioSharingInteractor.inAudioSharing() && (mediaDevice instanceof BluetoothMediaDevice) && z9)) ? z3 : true;
            this.checkBoxFrame.setVisibility(z10 ? z3 : 8);
            if (z10 && groupStatus != null) {
                int i4 = groupStatus.getSelected() ? R.drawable.qs_media_output_item_check_box_connected : shouldUseDarkItemBackground() ? R.drawable.qs_media_output_item_check_box_light : R.drawable.qs_media_output_item_check_box;
                int i5 = groupStatus.getSelected() ? R.string.accessibility_remove_device_from_group_with_name : R.string.accessibility_add_device_to_group_with_name;
                this.checkBox.setImageResource(i4);
                this.checkBoxFrame.setContentDescription(getMContext().getString(i5, BidiFormatter.getInstance().unicodeWrap(mediaDevice.getName())));
            }
            FrameLayout frameLayout2 = this.checkBoxFrame;
            OplusMediaOutputAdapter$MediaDeviceViewHolder$updateCheckBox$1 oplusMediaOutputAdapter$MediaDeviceViewHolder$updateCheckBox$1 = new OplusMediaOutputAdapter$MediaDeviceViewHolder$updateCheckBox$1();
            oplusMediaOutputAdapter$MediaDeviceViewHolder$updateCheckBox$1.this$0 = oplusMediaOutputAdapter;
            oplusMediaOutputAdapter$MediaDeviceViewHolder$updateCheckBox$1.$device = mediaDevice;
            oplusMediaOutputAdapter$MediaDeviceViewHolder$updateCheckBox$1.$groupStatus = groupStatus;
            oplusMediaOutputAdapter$MediaDeviceViewHolder$updateCheckBox$1.$connected = z9;
            oplusMediaOutputAdapter$MediaDeviceViewHolder$updateCheckBox$1.this$1 = this;
            VarHandle.storeStoreFence();
            frameLayout2.setOnClickListener(oplusMediaOutputAdapter$MediaDeviceViewHolder$updateCheckBox$1);
            boolean zInAudioSharing3 = oplusMediaOutputAdapter.audioSharingInteractor.inAudioSharing();
            if ((oplusMediaOutputAdapter.deviceCount == 1 && (mediaDevice instanceof BluetoothMediaDevice) && z9) || ((!zInAudioSharing3 && !oplusMediaOutputAdapter.getMController().hasGroupPlayback() && groupStatus != null && groupStatus.getSelected()) || oplusMediaOutputAdapter.isPhoneCall(oplusMediaOutputAdapter.audioSharingInteractor.inAudioSharing()) || (!oplusMediaOutputAdapter.audioSharingInteractor.inAudioSharing() && oplusMediaOutputAdapter.isPhoneCall(true) && (mediaDevice instanceof BluetoothMediaDevice)))) {
                z3 = true;
            }
            FrameLayout frameLayout3 = this.checkBoxFrame;
            boolean z11 = !z3;
            frameLayout3.setFocusable(z11);
            frameLayout3.setClickable(z11);
            StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("updateCheckBoxFrame connected:", oplusMediaOutputAdapter.deviceCount, " deviceCount:", " shouldDisable:", z9);
            KeyguardLogger$$ExternalSyntheticOutline0.m(" inAudioSharing:", ", groupStatus:", sbM, z3, zInAudioSharing3);
            sbM.append(groupStatus);
            LogUtil.i$default(str2, str3, sbM.toString(), null, 8);
            if (!z3) {
                if (!(mediaDevice instanceof BluetoothMediaDevice) || groupStatus == null) {
                    return;
                }
                PressFeedbackHelper.clearPressFeedback(this.checkBoxFrame);
                PressFeedbackHelper.attachPressFeedback(this.checkBoxFrame, this.mainContent);
                return;
            }
            if ((groupStatus == null || !groupStatus.getSelected()) && !(z9 && groupStatus == null)) {
                this.checkBox.setImageResource(R.drawable.qs_media_output_item_check_box_un_selected_disable);
                this.checkBoxFrame.setOnClickListener(OplusMediaOutputAdapter$MediaDeviceViewHolder$updateCheckBoxFrame$2.INSTANCE);
            } else {
                this.checkBox.setImageResource(R.drawable.qs_media_output_item_check_box_disable);
                this.checkBoxFrame.setOnTouchListener(null);
            }
        }

        public final boolean shouldUseDarkItemBackground() {
            if (BaseQSResPool.globalThemeApplied()) {
                return true;
            }
            if (OplusDarkModeUtil.isNightMode(this.context)) {
                return false;
            }
            if (ScrimUtil.isWallpaperBlurDisable()) {
                return true;
            }
            return (ScrimUtil.isLowGaussianLevel(this.context, false) && !QsColorUtil.INSTANCE.getEnableSeparateNotificationAndQS()) || !QsDetailBackgroundUtils.isSupportBlurMix(this.context);
        }

        public final boolean shouldUseLightColor() {
            if (BaseQSResPool.globalThemeApplied()) {
                return false;
            }
            if (ScrimUtil.isWallpaperBlurDisable()) {
                return true;
            }
            return (ScrimUtil.isLowGaussianLevel(this.context, false) && !QsColorUtil.INSTANCE.getEnableSeparateNotificationAndQS()) || !QsDetailBackgroundUtils.isSupportBlurMix(this.context);
        }

        public final boolean shouldUseWhiteColor(MediaOutputAdapterBase.ConnectionState connectionState, boolean z) {
            boolean enableSeparateNotificationAndQS = QsColorUtil.INSTANCE.getEnableSeparateNotificationAndQS();
            boolean zIsLowGaussianLevel = ScrimUtil.isLowGaussianLevel(this.context, false);
            boolean zIsNightMode = OplusDarkModeUtil.isNightMode(this.context);
            boolean zIsWallpaperBlurDisable = ScrimUtil.isWallpaperBlurDisable();
            boolean z2 = connectionState == MediaOutputAdapterBase.ConnectionState.CONNECTED;
            return (enableSeparateNotificationAndQS && zIsLowGaussianLevel && ((z || !z2) && !zIsWallpaperBlurDisable)) || ((!enableSeparateNotificationAndQS || zIsWallpaperBlurDisable) && (zIsNightMode || (z2 && !z)));
        }

        public final void updateMutedVolumeIcon(MediaDevice mediaDevice) {
            updateVolumeIcon(mediaDevice, true, MediaOutputAdapterBase.ConnectionState.CONNECTED, 1.0f);
        }

        public final void updateUnMutedVolumeIcon(MediaDevice mediaDevice, MediaOutputAdapterBase.ConnectionState connectionState, float f) {
            updateVolumeIcon(mediaDevice, false, connectionState, f);
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0022  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x002b  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x003a  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0053  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x00a9  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x00b6  */
        /* JADX WARN: Removed duplicated region for block: B:67:0x00c9  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void updateVolumeIcon(com.android.settingslib.media.MediaDevice r10, boolean r11, com.android.systemui.media.dialog.MediaOutputAdapterBase.ConnectionState r12, float r13) {
            /*
                Method dump skipped, instructions count: 217
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.media.output.OplusMediaOutputAdapter.MediaDeviceViewHolder.updateVolumeIcon(com.android.settingslib.media.MediaDevice, boolean, com.android.systemui.media.dialog.MediaOutputAdapterBase$ConnectionState, float):void");
        }

        public final void updateVolumeText(MediaOutputAdapterBase.ConnectionState connectionState, boolean z) {
            if (isLowSpecWithoutGlobalTheme()) {
                int color = shouldUseWhiteColor(connectionState, z) ? -1 : this.context.getResources().getColor(R.color.qs_media_output_device_title_color_connected);
                this.titleText.setTextColor(color);
                this.subTitleText.setTextColor(color);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MediaItemSort {
        private MediaItem.DeviceMediaItem connectedDevice;
        private MediaItem.DeviceMediaItem phoneDevice;
        private MediaItem.DeviceMediaItem primaryDevice;
        private MediaItem.DeviceMediaItem secondaryDevice;

        public MediaItemSort(MediaItem.DeviceMediaItem deviceMediaItem, MediaItem.DeviceMediaItem deviceMediaItem2, MediaItem.DeviceMediaItem deviceMediaItem3, MediaItem.DeviceMediaItem deviceMediaItem4) {
            this.phoneDevice = deviceMediaItem;
            this.connectedDevice = deviceMediaItem2;
            this.primaryDevice = deviceMediaItem3;
            this.secondaryDevice = deviceMediaItem4;
        }

        public final MediaItem.DeviceMediaItem component1() {
            return this.phoneDevice;
        }

        public final MediaItem.DeviceMediaItem component2() {
            return this.connectedDevice;
        }

        public final MediaItem.DeviceMediaItem component3() {
            return this.primaryDevice;
        }

        public final MediaItem.DeviceMediaItem component4() {
            return this.secondaryDevice;
        }

        public final MediaItemSort copy(MediaItem.DeviceMediaItem deviceMediaItem, MediaItem.DeviceMediaItem deviceMediaItem2, MediaItem.DeviceMediaItem deviceMediaItem3, MediaItem.DeviceMediaItem deviceMediaItem4) {
            return new MediaItemSort(deviceMediaItem, deviceMediaItem2, deviceMediaItem3, deviceMediaItem4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MediaItemSort)) {
                return false;
            }
            MediaItemSort mediaItemSort = (MediaItemSort) obj;
            return Intrinsics.areEqual(this.phoneDevice, mediaItemSort.phoneDevice) && Intrinsics.areEqual(this.connectedDevice, mediaItemSort.connectedDevice) && Intrinsics.areEqual(this.primaryDevice, mediaItemSort.primaryDevice) && Intrinsics.areEqual(this.secondaryDevice, mediaItemSort.secondaryDevice);
        }

        public final MediaItem.DeviceMediaItem getConnectedDevice() {
            return this.connectedDevice;
        }

        public final MediaItem.DeviceMediaItem getPhoneDevice() {
            return this.phoneDevice;
        }

        public final MediaItem.DeviceMediaItem getPrimaryDevice() {
            return this.primaryDevice;
        }

        public final MediaItem.DeviceMediaItem getSecondaryDevice() {
            return this.secondaryDevice;
        }

        public final int hashCode() {
            MediaItem.DeviceMediaItem deviceMediaItem = this.phoneDevice;
            int iHashCode = (deviceMediaItem == null ? 0 : deviceMediaItem.hashCode()) * 31;
            MediaItem.DeviceMediaItem deviceMediaItem2 = this.connectedDevice;
            int iHashCode2 = (iHashCode + (deviceMediaItem2 == null ? 0 : deviceMediaItem2.hashCode())) * 31;
            MediaItem.DeviceMediaItem deviceMediaItem3 = this.primaryDevice;
            int iHashCode3 = (iHashCode2 + (deviceMediaItem3 == null ? 0 : deviceMediaItem3.hashCode())) * 31;
            MediaItem.DeviceMediaItem deviceMediaItem4 = this.secondaryDevice;
            return iHashCode3 + (deviceMediaItem4 != null ? deviceMediaItem4.hashCode() : 0);
        }

        public final void setConnectedDevice(MediaItem.DeviceMediaItem deviceMediaItem) {
            this.connectedDevice = deviceMediaItem;
        }

        public final void setPhoneDevice(MediaItem.DeviceMediaItem deviceMediaItem) {
            this.phoneDevice = deviceMediaItem;
        }

        public final void setPrimaryDevice(MediaItem.DeviceMediaItem deviceMediaItem) {
            this.primaryDevice = deviceMediaItem;
        }

        public final void setSecondaryDevice(MediaItem.DeviceMediaItem deviceMediaItem) {
            this.secondaryDevice = deviceMediaItem;
        }

        public String toString() {
            return "MediaItemSort(phoneDevice=" + this.phoneDevice + ", connectedDevice=" + this.connectedDevice + ", primaryDevice=" + this.primaryDevice + ", secondaryDevice=" + this.secondaryDevice + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface SeekBarVolumeControl {
        int getVolume();

        void setVolume(int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.output.OplusMediaOutputAdapter$updateItems$1, reason: invalid class name */
    public final class AnonymousClass1 implements RecyclerView.ItemAnimator.ItemAnimatorFinishedListener {
        public /* synthetic */ OplusMediaOutputAdapter this$0;

        @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator.ItemAnimatorFinishedListener
        public final void onAnimationsFinished() {
            OplusMediaOutputAdapter oplusMediaOutputAdapter = this.this$0;
            RecyclerView recyclerView = oplusMediaOutputAdapter.getRecyclerView();
            if (recyclerView == null || !recyclerView.isAttachedToWindow()) {
                oplusMediaOutputAdapter.pendingItems = null;
                return;
            }
            List list = oplusMediaOutputAdapter.pendingItems;
            oplusMediaOutputAdapter.pendingItems = null;
            if (list != null) {
                oplusMediaOutputAdapter.setItems(list);
            }
        }
    }

    public OplusMediaOutputAdapter(MediaSwitchingController mediaSwitchingController, OplusMediaOutputSwitchingPage oplusMediaOutputSwitchingPage, OutputAudioSharingInteractor outputAudioSharingInteractor, Context context) {
        super(mediaSwitchingController);
        this.mediaOutputSwitchingPage = oplusMediaOutputSwitchingPage;
        this.audioSharingInteractor = outputAudioSharingInteractor;
        this.context = context;
        this.resetVolumeLevelDelay = ScrimUtil.isLowGaussianLevel(context, false) ? 1000L : 600L;
        this.volumeUpdateDelayMs = ScrimUtil.isLowGaussianLevel(context, false) ? 150L : 100L;
        this.currentClickPhoneMediaDevice = true;
        this.animationHolders = new LinkedHashMap();
        this.lastVolumeLevelPrimary = 2;
        this.lastVolumeLevelSecondary = 2;
        OplusMediaOutputAdapter$delayedUpdateItems$1 oplusMediaOutputAdapter$delayedUpdateItems$1 = new OplusMediaOutputAdapter$delayedUpdateItems$1(0);
        oplusMediaOutputAdapter$delayedUpdateItems$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.delayedUpdateItems = oplusMediaOutputAdapter$delayedUpdateItems$1;
        setHasStableIds(false);
        this.lastVolumeLevelPrimary = PrefUtil.getInt(context, OUTPUT_PREF_KEY_LAST_MUSIC_VOLUME_LEVEL_PRIMARY, 2);
        this.lastVolumeLevelSecondary = PrefUtil.getInt(context, OUTPUT_PREF_KEY_LAST_MUSIC_VOLUME_LEVEL_SECONDARY, 2);
    }

    public static final MediaDevice access$findTransferTargetAfterTemporarySharingDeselect(OplusMediaOutputAdapter oplusMediaOutputAdapter) {
        MediaDevice mediaDevice;
        List<MediaItem> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) oplusMediaOutputAdapter.getMController().getMediaItemList());
        oplusMediaOutputAdapter.deviceCount = 0;
        oplusMediaOutputAdapter.bluetoothConnected = false;
        MediaItemSort mediaItemSort = new MediaItemSort(null, null, null, null);
        boolean zInAudioSharing = oplusMediaOutputAdapter.audioSharingInteractor.inAudioSharing();
        Iterator it = mutableList.iterator();
        while (it.hasNext()) {
            MediaItem mediaItem = (MediaItem) it.next();
            if (mediaItem instanceof MediaItem.DeviceMediaItem) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", OplusKeyguardViewMediatorExImpl$$ExternalSyntheticOutline0.m("getMediaItemSort2: inAudioSharing=", " device:", ((MediaItem.DeviceMediaItem) mediaItem).getMediaDevice().getName(), zInAudioSharing, "OplusMediaOutputAdapter-->"));
                }
                if (mediaItemSort.getPhoneDevice() == null) {
                    MediaItem.DeviceMediaItem deviceMediaItem = (MediaItem.DeviceMediaItem) mediaItem;
                    if (deviceMediaItem.getMediaDevice().getDeviceType() == 1) {
                        mediaItemSort.setPhoneDevice(deviceMediaItem);
                        it.remove();
                    }
                }
                if (zInAudioSharing) {
                    if (mediaItemSort.getPrimaryDevice() == null && getRole(((MediaItem.DeviceMediaItem) mediaItem).getMediaDevice()) == 1) {
                        mediaItemSort.setPrimaryDevice(null);
                        it.remove();
                    } else if (mediaItemSort.getSecondaryDevice() == null && getRole(((MediaItem.DeviceMediaItem) mediaItem).getMediaDevice()) == 2) {
                        mediaItemSort.setSecondaryDevice(null);
                        it.remove();
                    }
                } else if (mediaItemSort.getConnectedDevice() == null && oplusMediaOutputAdapter.isConnected((MediaItem.DeviceMediaItem) mediaItem)) {
                    mediaItemSort.setConnectedDevice(null);
                    it.remove();
                }
            } else {
                it.remove();
            }
        }
        ArrayList arrayList = new ArrayList();
        MediaItem.DeviceMediaItem connectedDevice = mediaItemSort.getConnectedDevice();
        if (connectedDevice != null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                KeyguardService$$ExternalSyntheticOutline0.m(oplusMediaOutputAdapter.deviceCount, "deselect current connected device=", "OplusMediaOutputAdapter-->", "SystemUi--QuickSettings");
            }
            arrayList.add(connectedDevice);
            if (connectedDevice.getMediaDevice() instanceof BluetoothMediaDevice) {
                oplusMediaOutputAdapter.bluetoothConnected = true;
            }
        }
        for (MediaItem mediaItem2 : mutableList) {
            if (mediaItem2 instanceof MediaItem.DeviceMediaItem) {
                arrayList.add(mediaItem2);
            }
        }
        MediaItem.DeviceMediaItem phoneDevice = mediaItemSort.getPhoneDevice();
        if (phoneDevice != null) {
            arrayList.add(phoneDevice);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sb = new StringBuilder("OplusMediaOutputAdapter-->");
            MediaItem.DeviceMediaItem deviceMediaItem2 = (MediaItem.DeviceMediaItem) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
            sb.append("deselect get next device=" + ((deviceMediaItem2 == null || (mediaDevice = deviceMediaItem2.getMediaDevice()) == null) ? null : mediaDevice.getName()));
            Log.d("SystemUi--QuickSettings", sb.toString());
        }
        MediaItem.DeviceMediaItem deviceMediaItem3 = (MediaItem.DeviceMediaItem) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
        if (deviceMediaItem3 != null) {
            return deviceMediaItem3.getMediaDevice();
        }
        return null;
    }

    public static int getRole(MediaDevice mediaDevice) {
        MediaRoute2Info routeInfo;
        Bundle extras;
        if (mediaDevice == null || (routeInfo = mediaDevice.getRouteInfo()) == null || (extras = routeInfo.getExtras()) == null) {
            return 0;
        }
        return extras.getInt(SHARING_ROLE_KEY, 0);
    }

    public static String replaceFullNameWithSecureChar(CharSequence charSequence) {
        if (charSequence != null) {
            String str = (String) charSequence;
            if (str.length() != 0) {
                int length = str.length() / 2;
                return str.subSequence(0, length) + StringsKt__StringsJVMKt.repeat("*", str.length() - length);
            }
        }
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setItems(List<MediaItem.DeviceMediaItem> list) {
        int size = getMMediaItemList().size();
        int size2 = list.size();
        if (getMMediaItemList().isEmpty()) {
            getMMediaItemList().addAll(list);
            notifyDataSetChanged();
            return;
        }
        if (size2 == 0) {
            LogUtil.w$default(LogUtil.TAG_QS, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(size, "MediaOutputListTrace setItems: DiffUtil willRemoveAll oldSize="), null, 8);
        }
        OplusMediaOutputAdapter$setItems$diffResult$1 oplusMediaOutputAdapter$setItems$diffResult$1 = new OplusMediaOutputAdapter$setItems$diffResult$1();
        oplusMediaOutputAdapter$setItems$diffResult$1.this$0 = this;
        oplusMediaOutputAdapter$setItems$diffResult$1.$items = list;
        VarHandle.storeStoreFence();
        DiffUtil.calculateDiff(oplusMediaOutputAdapter$setItems$diffResult$1).dispatchUpdatesTo(this);
        getMMediaItemList().clear();
        getMMediaItemList().addAll(list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return -1L;
    }

    public final RecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    public final boolean isConnected(MediaItem.DeviceMediaItem deviceMediaItem) {
        MediaDevice mediaDevice = deviceMediaItem.getMediaDevice();
        if (mediaDevice.isMutingExpectedDevice() && !getMController().isCurrentConnectedDeviceRemote()) {
            return true;
        }
        if (mediaDevice.getState() == 5) {
            return false;
        }
        return getMController().isSingleConnectedDevice(mediaDevice) || isDeviceIncluded(getMController().getSelectedDeviceItems(), mediaDevice);
    }

    public final boolean isDeviceIncluded(List<? extends MediaItem> list, MediaDevice mediaDevice) {
        MediaRoute2Info routeInfo = mediaDevice.getRouteInfo();
        String address = routeInfo != null ? routeInfo.getAddress() : null;
        if (address == null || address.length() == 0) {
            List<? extends MediaItem> list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            for (MediaItem mediaItem : list2) {
                if ((mediaItem instanceof MediaItem.DeviceMediaItem) && TextUtils.equals(((MediaItem.DeviceMediaItem) mediaItem).getMediaDevice().getId(), mediaDevice.getId())) {
                    return true;
                }
            }
            return false;
        }
        List<? extends MediaItem> list3 = list;
        if ((list3 instanceof Collection) && list3.isEmpty()) {
            return false;
        }
        for (MediaItem mediaItem2 : list3) {
            if (mediaItem2 instanceof MediaItem.DeviceMediaItem) {
                MediaRoute2Info routeInfo2 = ((MediaItem.DeviceMediaItem) mediaItem2).getMediaDevice().getRouteInfo();
                String address2 = routeInfo2 != null ? routeInfo2.getAddress() : null;
                MediaRoute2Info routeInfo3 = mediaDevice.getRouteInfo();
                if (TextUtils.equals(address2, routeInfo3 != null ? routeInfo3.getAddress() : null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean isPhoneCall(boolean z) {
        int phoneMode = this.audioSharingInteractor.getPhoneMode();
        boolean z2 = (phoneMode == 3 || phoneMode == 2 || phoneMode == 1) && z;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", MobileInputLogger$$ExternalSyntheticOutline0.m("phoneMode: ", phoneMode, " isPhoneCall:", "OplusMediaOutputAdapter-->", z2));
        }
        return z2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (i >= getItemCount()) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) TextFieldBuffer$$ExternalSyntheticOutline0.m(i, getItemCount(), "Invalid position: ", ", list size: "));
            return;
        }
        MediaItem mediaItem = getMMediaItemList().get(i);
        if (mediaItem instanceof MediaItem.DeviceMediaItem) {
            ((MediaDeviceViewHolder) viewHolder).onBindDevice((MediaItem.DeviceMediaItem) mediaItem, i);
            return;
        }
        throw new IllegalArgumentException("Invalid item " + mediaItem + " for position: " + i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        if (i != 0) {
            Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Invalid view type: "));
            return null;
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.quick_qs_media_output_list_item_device, viewGroup, false);
        viewInflate.getClass();
        context.getClass();
        return new MediaDeviceViewHolder(viewInflate, context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        SystemUIThreadUtil.getMainHandler().removeCallbacks(this.delayedUpdateItems);
        this.pendingItems = null;
    }

    @Override // com.android.systemui.media.dialog.MediaOutputAdapterBase
    public void setIsDragging(boolean z) {
        if (this.mIsDragging && !z) {
            boolean normalDebug = LogUtil.getNormalDebug();
            long j = this.resetVolumeLevelDelay;
            if (normalDebug && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m(j, "setIsDragging delayedUpdateItems delay=", "OplusMediaOutputAdapter-->", "SystemUi--QuickSettings");
            }
            Handler mainHandler = SystemUIThreadUtil.getMainHandler();
            mainHandler.removeCallbacks(this.delayedUpdateItems);
            mainHandler.postDelayed(this.delayedUpdateItems, j);
        }
        super.setIsDragging(z);
    }

    public final void setRecyclerView(RecyclerView recyclerView) {
        this.recyclerView = recyclerView;
    }

    public final void updateItems() {
        boolean z;
        RecyclerView.ItemAnimator itemAnimator;
        RecyclerView.ItemAnimator itemAnimator2;
        MediaDevice mediaDevice;
        List<MediaItem> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) getMController().getMediaItemList());
        this.deviceCount = 0;
        this.bluetoothConnected = false;
        MediaItemSort mediaItemSort = new MediaItemSort(null, null, null, null);
        boolean zInAudioSharing = this.audioSharingInteractor.inAudioSharing();
        Iterator it = mutableList.iterator();
        boolean z2 = zInAudioSharing;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            MediaItem mediaItem = (MediaItem) it.next();
            if (mediaItem instanceof MediaItem.DeviceMediaItem) {
                MediaItem.DeviceMediaItem deviceMediaItem = (MediaItem.DeviceMediaItem) mediaItem;
                MediaDevice mediaDevice2 = deviceMediaItem.getMediaDevice();
                int role = getRole(mediaDevice2);
                MediaOutputAdapterBase.ConnectionState connectionState = isConnected(deviceMediaItem) ? MediaOutputAdapterBase.ConnectionState.CONNECTED : MediaOutputAdapterBase.ConnectionState.DISCONNECTED;
                if (zInAudioSharing && role == 0 && connectionState == MediaOutputAdapterBase.ConnectionState.CONNECTED) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                        Log.d("SystemUi--QuickSettings", "OplusMediaOutputAdapter-->".concat("getMediaItemSort updateVolumeSeekBarVisible: name=" + replaceFullNameWithSecureChar(mediaDevice2.getName()) + " deviceType=" + mediaDevice2.getDeviceType()));
                    }
                    z2 = false;
                }
                if (mediaDevice2 instanceof BluetoothMediaDevice) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                        Log.d("SystemUi--QuickSettings", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("getMediaItemSort: deviceCount=", this.deviceCount, deviceMediaItem.getMediaDevice().getState(), " state:", "OplusMediaOutputAdapter-->"));
                    }
                    if (isConnected(deviceMediaItem)) {
                        this.deviceCount++;
                    }
                }
                if (mediaItemSort.getPhoneDevice() == null && deviceMediaItem.getMediaDevice().getDeviceType() == 1) {
                    mediaItemSort.setPhoneDevice(deviceMediaItem);
                    it.remove();
                } else if (zInAudioSharing) {
                    if (mediaItemSort.getPrimaryDevice() == null && getRole(deviceMediaItem.getMediaDevice()) == 1) {
                        mediaItemSort.setPrimaryDevice(deviceMediaItem);
                        it.remove();
                    } else if (mediaItemSort.getSecondaryDevice() == null && getRole(deviceMediaItem.getMediaDevice()) == 2) {
                        mediaItemSort.setSecondaryDevice(deviceMediaItem);
                        it.remove();
                    }
                } else if (mediaItemSort.getConnectedDevice() == null && isConnected(deviceMediaItem)) {
                    mediaItemSort.setConnectedDevice(deviceMediaItem);
                    it.remove();
                }
            } else {
                it.remove();
            }
        }
        OplusMediaOutputSwitchingPage oplusMediaOutputSwitchingPage = this.mediaOutputSwitchingPage;
        oplusMediaOutputSwitchingPage.getClass();
        OplusMediaOutputSwitchingPage$updateVolumeSeekBarVisible$1 oplusMediaOutputSwitchingPage$updateVolumeSeekBarVisible$1 = new OplusMediaOutputSwitchingPage$updateVolumeSeekBarVisible$1();
        oplusMediaOutputSwitchingPage$updateVolumeSeekBarVisible$1.this$0 = oplusMediaOutputSwitchingPage;
        oplusMediaOutputSwitchingPage$updateVolumeSeekBarVisible$1.$isVisible = z2;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThread(oplusMediaOutputSwitchingPage$updateVolumeSeekBarVisible$1);
        ArrayList arrayList = new ArrayList();
        MediaItem.DeviceMediaItem phoneDevice = mediaItemSort.getPhoneDevice();
        if (phoneDevice != null) {
            arrayList.add(phoneDevice);
        }
        MediaItem.DeviceMediaItem connectedDevice = mediaItemSort.getConnectedDevice();
        if (connectedDevice != null) {
            arrayList.add(connectedDevice);
            if (connectedDevice.getMediaDevice() instanceof BluetoothMediaDevice) {
                this.bluetoothConnected = true;
            }
        }
        MediaItem.DeviceMediaItem primaryDevice = mediaItemSort.getPrimaryDevice();
        if (primaryDevice != null) {
            arrayList.add(primaryDevice);
        }
        MediaItem.DeviceMediaItem secondaryDevice = mediaItemSort.getSecondaryDevice();
        if (secondaryDevice != null) {
            arrayList.add(secondaryDevice);
        }
        for (MediaItem mediaItem2 : mutableList) {
            if (mediaItem2 instanceof MediaItem.DeviceMediaItem) {
                arrayList.add(mediaItem2);
            }
        }
        MediaItem.DeviceMediaItem primaryDevice2 = mediaItemSort.getPrimaryDevice();
        MediaDevice mediaDevice3 = primaryDevice2 != null ? primaryDevice2.getMediaDevice() : null;
        MediaItem.DeviceMediaItem secondaryDevice2 = mediaItemSort.getSecondaryDevice();
        List listListOfNotNull = CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new MediaDevice[]{mediaDevice3, secondaryDevice2 != null ? secondaryDevice2.getMediaDevice() : null});
        if ((listListOfNotNull instanceof Collection) && listListOfNotNull.isEmpty()) {
            z = false;
        } else {
            Iterator it2 = listListOfNotNull.iterator();
            while (it2.hasNext()) {
                if (((MediaDevice) it2.next()).isVolumeFixed()) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        this.isVolumeFixed = z;
        this.isVolumeFixed = z || isPhoneCall(this.audioSharingInteractor.inAudioSharing());
        MediaItem.DeviceMediaItem primaryDevice3 = mediaItemSort.getPrimaryDevice();
        this.disableSecondaryDevice = (primaryDevice3 == null || (mediaDevice = primaryDevice3.getMediaDevice()) == null || mediaDevice.getCurrentVolume() != 0) ? false : true;
        RecyclerView recyclerView = this.recyclerView;
        if ((recyclerView == null || (itemAnimator2 = recyclerView.getItemAnimator()) == null) ? false : itemAnimator2.isRunning()) {
            if (this.pendingItems == null) {
                this.pendingItems = arrayList;
                RecyclerView recyclerView2 = this.recyclerView;
                if (recyclerView2 != null && (itemAnimator = recyclerView2.getItemAnimator()) != null) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                    anonymousClass1.this$0 = this;
                    VarHandle.storeStoreFence();
                    if (itemAnimator.isRunning()) {
                        itemAnimator.mFinishedListeners.add(anonymousClass1);
                    } else {
                        anonymousClass1.onAnimationsFinished();
                    }
                }
            } else {
                this.pendingItems = arrayList;
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                int size = arrayList.size();
                List<MediaItem.DeviceMediaItem> list = this.pendingItems;
                Log.d("SystemUi--QuickSettings", "OplusMediaOutputAdapter-->".concat("updateItems: defer done, items=" + size + " pending=" + (list != null ? Integer.valueOf(list.size()) : null)));
            }
        } else {
            this.pendingItems = null;
            setItems(arrayList);
        }
        this.audioSharingInteractor.setIsBluetoothConnected(this.bluetoothConnected);
        this.audioSharingInteractor.checkAudioSharingAvailable();
    }
}
