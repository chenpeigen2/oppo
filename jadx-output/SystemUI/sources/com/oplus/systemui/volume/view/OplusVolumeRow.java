package com.oplus.systemui.volume.view;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.media.AudioSystem;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.settingslib.volume.Util;
import com.android.systemui.R;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.VolumeDialogController;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0;
import com.android.systemui.volume.Events;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.systemui.volume.OplusVolumeDialogImpl;
import com.oplus.systemui.volume.OplusVolumeSeekBar;
import com.oplus.systemui.volume.ability.VibrateAbility;
import com.oplus.systemui.volume.view.OplusVolumeRow;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.feature.VolumeFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusVolumeRow {
    public static final String TAG = "OplusVolumeRow";
    private ObjectAnimator anim;
    public int animTargetProgress;
    private final Context context;
    public boolean defaultStream;
    private EffectiveAnimationView icon;
    public int iconMuteRes;
    public int iconRes;
    public int iconState;
    public boolean important;
    public boolean isMultiMediaVolume;
    public boolean isShowInPanel;
    public boolean isShowInSide;
    public boolean isSuperVolume;
    public boolean isVerticalLayout;
    public int lastIconRes;
    public int lastLevel;
    public int lastVlevel;
    private TextView nameText;
    public int playerId;
    private OplusVolumeSeekBar slider;
    private FrameLayout sliderFrame;
    private VolumeDialogController.StreamState ss;
    public int stream;
    public boolean tracking;
    public int uid;
    public long userAttempt;
    private View view;
    private final OplusVolumeDialogImpl volumeDialog;
    public int volumeListBoundTextColor;
    public static final Companion Companion = new Companion();
    private static ViewOutlineProvider appIconOutlineProvider = new OplusVolumeRow$Companion$appIconOutlineProvider$1();
    public int requestedLevel = -1;
    private String mediaPackageName = "";
    private String jsonRes = "";
    public int lastAudibleLevel = 1;
    public long startTimestamp = Long.MAX_VALUE;
    public boolean enable = true;
    public int volumeListBindDataSource = -1;
    public boolean touchable = true;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Companion {
        public final int getImpliedLevel(OplusVolumeSeekBar oplusVolumeSeekBar, int i) {
            int max = oplusVolumeSeekBar.getMax();
            int i2 = max / 100;
            int i3 = i2 - 1;
            if (i == 0) {
                return 0;
            }
            return i == max ? i2 : ((int) ((i / max) * i3)) + 1;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class VolumeSeekBarChangeListener implements OplusVolumeSeekBar.OnSeekBarChangeListener {
        public long mAdjustCount;
        public long mLastUpdateTime;
        private final OplusVolumeRow mRow;
        private final OplusVolumeDialogImpl volumeDialog;
        public int mRecordProgressWhenStartTouch = -1;

        @SuppressLint({"HandlerLeak"})
        private final Handler mSeekBarHandler = new Handler() { // from class: com.oplus.systemui.volume.view.OplusVolumeRow$VolumeSeekBarChangeListener$mSeekBarHandler$1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                super.handleMessage(message);
                int i = message.arg1;
                if (message.what == 1) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    OplusVolumeRow.VolumeSeekBarChangeListener volumeSeekBarChangeListener = this.this$0;
                    if (jUptimeMillis - volumeSeekBarChangeListener.mLastUpdateTime < 30) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                            KeyguardService$$ExternalSyntheticOutline0.m(i, "ignore updateLevel:", "OplusVolumeRow-->", "SystemUi--Volume");
                        }
                        removeMessages(1);
                        Message messageObtainMessage = obtainMessage(1);
                        messageObtainMessage.arg1 = i;
                        sendMessageDelayed(messageObtainMessage, 30L);
                        return;
                    }
                    LogUtil.i$default(LogUtil.TAG_VOLUME, OplusVolumeRow.TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "handle userLevel:"), null, 8);
                    volumeSeekBarChangeListener.mLastUpdateTime = SystemClock.uptimeMillis();
                    VolumeDialogController.StreamState ss = volumeSeekBarChangeListener.mRow.getSs();
                    if (ss == null || ss.level != i) {
                        Trace.beginSection("VolumeSeekBarChangeListener#userLevel");
                        volumeSeekBarChangeListener.updateLevel(i);
                        Trace.endSection();
                    } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                        MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0.m(i, "mRow.ss.level == userLevel = ", " return", "OplusVolumeRow-->", "SystemUi--Volume");
                    }
                }
            }
        };

        public VolumeSeekBarChangeListener(OplusVolumeRow oplusVolumeRow, OplusVolumeRow oplusVolumeRow2, OplusVolumeDialogImpl oplusVolumeDialogImpl) {
            this.mRow = oplusVolumeRow2;
            this.volumeDialog = oplusVolumeDialogImpl;
        }

        public final OplusVolumeDialogImpl getVolumeDialog() {
            return this.volumeDialog;
        }

        @Override // com.oplus.systemui.volume.OplusVolumeSeekBar.OnSeekBarChangeListener
        public void onProgressChanged(OplusVolumeSeekBar oplusVolumeSeekBar, int i, boolean z) {
            int i2;
            CharSequence text;
            int i3;
            int i4;
            CharSequence text2;
            if (this.mRow.getSs() != null) {
                if (!oplusVolumeSeekBar.mIsAnimating || z) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                        Log.d("SystemUi--Volume", "OplusVolumeRow-->".concat(AudioSystem.streamToString(this.mRow.getStream()) + "onProgressChanged " + i + ",fromUser=" + z + ", isIconClicked=" + this.volumeDialog.mIsIconClicked));
                    }
                    this.volumeDialog.mIsIconClicked = false;
                    FlavorOneFeatureOption.INSTANCE.getClass();
                    if (VolumeFeatureOption.INSTANCE.getSFlavorOneMultiMediaDevice()) {
                        OplusVolumeRow oplusVolumeRow = this.mRow;
                        if (oplusVolumeRow.isMultiMediaVolume) {
                            this.volumeDialog.mMultiMediaRepository.multiMediaProgressChange(oplusVolumeSeekBar, i, oplusVolumeRow);
                            int impliedLevel = OplusVolumeRow.Companion.getImpliedLevel(oplusVolumeSeekBar, i);
                            FeatureOption.INSTANCE.getClass();
                            if (!FeatureOption.isLuxunVibratorSupport()) {
                                if (oplusVolumeSeekBar.getMax() == i || i == 0) {
                                    this.volumeDialog.mVibrateAbility.vibrateByLMVibrator(154, false);
                                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                                        Log.d("SystemUi--Volume", "OplusVolumeRow-->onProgressChanged, max or min , vibrateByLMVibrator WaveformEffect=154");
                                        return;
                                    }
                                    return;
                                }
                                this.volumeDialog.mVibrateAbility.vibrateByLMVibrator(152, true);
                                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                                    Log.d("SystemUi--Volume", "OplusVolumeRow-->onProgressChanged, vibrateByLMVibrator WaveformEffect=152");
                                    return;
                                }
                                return;
                            }
                            if (oplusVolumeSeekBar.getMax() != i && i != 0) {
                                VibrateAbility.Companion.getClass();
                                int vibratorStrengthWithLimit = VibrateAbility.Companion.getVibratorStrengthWithLimit(impliedLevel, 100, 200, 2400);
                                this.volumeDialog.mVibrateAbility.vibrateByLMVibrator(152, vibratorStrengthWithLimit, true);
                                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                                    KeyguardService$$ExternalSyntheticOutline0.m(vibratorStrengthWithLimit, "onProgressChanged, vibrateByLMVibrator WaveformEffect=152 strength= ", "OplusVolumeRow-->", "SystemUi--Volume");
                                    return;
                                }
                                return;
                            }
                            VibrateAbility.Companion companion = VibrateAbility.Companion;
                            int max = oplusVolumeSeekBar.getMax();
                            companion.getClass();
                            int vibratorStrengthWithLimit2 = VibrateAbility.Companion.getVibratorStrengthWithLimit(impliedLevel, max, 800, 1200);
                            this.volumeDialog.mVibrateAbility.vibrateByLMVibrator(154, vibratorStrengthWithLimit2, false);
                            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                                KeyguardService$$ExternalSyntheticOutline0.m(vibratorStrengthWithLimit2, "onProgressChanged, max or min ,vibrateByLMVibrator WaveformEffect=154 strength= ", "OplusVolumeRow-->", "SystemUi--Volume");
                                return;
                            }
                            return;
                        }
                    }
                    int impliedLevel2 = OplusVolumeRow.Companion.getImpliedLevel(oplusVolumeSeekBar, i);
                    OplusVolumeDialogImpl oplusVolumeDialogImpl = this.volumeDialog;
                    int i5 = oplusVolumeDialogImpl.mActiveStream;
                    if ((i5 == 2 || i5 == 5) && impliedLevel2 > 0) {
                        oplusVolumeDialogImpl.getActiveRow().setLastLevel(impliedLevel2);
                    }
                    long jUptimeMillis = SystemClock.uptimeMillis() - this.mRow.getUserAttempt();
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                        long j = this.mAdjustCount;
                        long userAttempt = this.mRow.getUserAttempt();
                        StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(j, "mAdjustCount = ", " , delta = ");
                        sbM.append(jUptimeMillis);
                        DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sbM, " , mRow.userAttempt = ", userAttempt, " , userLevel = ");
                        MobileInputLogger$$ExternalSyntheticOutline0.m(impliedLevel2, "OplusVolumeRow-->", "SystemUi--Volume", sbM);
                    }
                    VolumeDialogController.StreamState ss = this.mRow.getSs();
                    if (ss != null && (!z || (this.mAdjustCount > 60 && this.mRow.getStream() == 2 && jUptimeMillis < 60 && ss.levelMin != impliedLevel2 && ss.levelMax != impliedLevel2))) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                            Log.d("SystemUi--Volume", "OplusVolumeRow-->onProgressChanged return ");
                            return;
                        }
                        return;
                    }
                    VolumeDialogController.StreamState ss2 = this.mRow.getSs();
                    if (ss2 != null && (i3 = ss2.levelMin) > 0 && i < (i4 = i3 * 100)) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                            TextView nameText = this.mRow.getNameText();
                            Log.d("SystemUi--Volume", "OplusVolumeRow-->".concat("onProgressChanged setProgress " + ((nameText == null || (text2 = nameText.getText()) == null) ? null : text2.toString()) + " " + i4));
                        }
                        oplusVolumeSeekBar.setProgress(i4);
                    }
                    FeatureOption.INSTANCE.getClass();
                    if (FeatureOption.isOplusAlertSlider() && ((this.mRow.getStream() == 2 || this.mRow.getStream() == 5) && i == (i2 = OplusVolumeDialogImpl.RINGER_MODE_MIN_LEVEL * 100))) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                            TextView nameText2 = this.mRow.getNameText();
                            Log.d("SystemUi--Volume", "OplusVolumeRow-->".concat("onProgressChanged mRingerModeMinLevel setProgress " + ((nameText2 == null || (text = nameText2.getText()) == null) ? null : text.toString()) + " " + i2));
                        }
                        oplusVolumeSeekBar.setProgress(i2);
                    }
                    VolumeDialogController.StreamState ss3 = this.mRow.getSs();
                    if (ss3 != null) {
                        if (ss3.level != impliedLevel2 || (ss3.muted && impliedLevel2 > ss3.levelMin)) {
                            this.mRow.setUserAttempt(SystemClock.uptimeMillis());
                            int i6 = ss3.level;
                            boolean z2 = ss3.muted;
                            long userAttempt2 = this.mRow.getUserAttempt();
                            StringBuilder sbM2 = FloatList$$ExternalSyntheticOutline0.m("onProgressChanged userLevel = ", impliedLevel2, i6, " mRow.ss.level = ", " mRow.ss.muted = ");
                            sbM2.append(z2);
                            sbM2.append(" mRow.userAttempt = ");
                            sbM2.append(userAttempt2);
                            LogUtil.i$default(LogUtil.TAG_VOLUME, OplusVolumeRow.TAG, sbM2.toString(), null, 8);
                            if (this.mRow.getRequestedLevel() != impliedLevel2) {
                                this.mSeekBarHandler.removeMessages(1);
                                Message messageObtainMessage = this.mSeekBarHandler.obtainMessage(1);
                                messageObtainMessage.arg1 = impliedLevel2;
                                this.mSeekBarHandler.sendMessage(messageObtainMessage);
                            }
                        }
                    }
                }
            }
        }

        @Override // com.oplus.systemui.volume.OplusVolumeSeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(OplusVolumeSeekBar oplusVolumeSeekBar) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                Log.d("SystemUi--Volume", MobileInputLogger$$ExternalSyntheticOutline0.m("onStartTrackingTouch stream = ", this.mRow.getStream(), " , isMultiMediaVolume = ", "OplusVolumeRow-->", this.mRow.isMultiMediaVolume));
            }
            OplusVolumeRow oplusVolumeRow = this.mRow;
            if (oplusVolumeRow.isMultiMediaVolume) {
                return;
            }
            ObjectAnimator anim = oplusVolumeRow.getAnim();
            if (anim != null) {
                anim.cancel();
            }
            oplusVolumeSeekBar.setAnimating(false);
            this.volumeDialog.mController.setActiveStream(this.mRow.getStream(), false);
            this.mRow.setTracking(true);
            this.mRecordProgressWhenStartTouch = oplusVolumeSeekBar.getProgress();
        }

        @Override // com.oplus.systemui.volume.OplusVolumeSeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(OplusVolumeSeekBar oplusVolumeSeekBar) {
            VolumeDialogController.StreamState ss;
            int i;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                Log.d("SystemUi--Volume", MobileInputLogger$$ExternalSyntheticOutline0.m("onStopTrackingTouch: ", this.mRow.getStream(), ", isMultiMediaVolume = ", "OplusVolumeRow-->", this.mRow.isMultiMediaVolume));
            }
            if (this.mRow.isMultiMediaVolume) {
                return;
            }
            this.volumeDialog.getVolumeListAdapter().startBackAim();
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isOplusAlertSlider() && (this.mRow.getStream() == 2 || this.mRow.getStream() == 5)) {
                int progress = oplusVolumeSeekBar.getProgress();
                int i2 = OplusVolumeDialogImpl.RINGER_MODE_MIN_LEVEL * 100;
                if (progress <= i2 && this.mRecordProgressWhenStartTouch <= i2) {
                    this.volumeDialog.isNeedToShowToastUi(3);
                }
            }
            if (oplusVolumeSeekBar.getProgress() == this.mRecordProgressWhenStartTouch && (ss = this.mRow.getSs()) != null && oplusVolumeSeekBar.getProgress() != (i = ss.level * 100)) {
                oplusVolumeSeekBar.setProgress(i);
            }
            this.mRow.setTracking(false);
            this.mAdjustCount = 0L;
            this.volumeDialog.mVibrateAbility.removeVibrate();
        }

        @Override // com.oplus.systemui.volume.OplusVolumeSeekBar.OnSeekBarChangeListener
        public void onTouchDown(OplusVolumeSeekBar oplusVolumeSeekBar) {
            this.volumeDialog.performTouchDownAnim();
        }

        @Override // com.oplus.systemui.volume.OplusVolumeSeekBar.OnSeekBarChangeListener
        public void onTouchUp(OplusVolumeSeekBar oplusVolumeSeekBar) {
            this.volumeDialog.performTouchUpAnim();
            this.mRow.setTracking(false);
        }

        public final void updateLevel(int i) {
            this.volumeDialog.mController.setActiveStream(this.mRow.getStream(), false);
            this.volumeDialog.mController.setStreamVolume(this.mRow.getStream(), i, false);
            this.mRow.setRequestedLevel(i);
            VolumeDialogController.StreamState ss = this.mRow.getSs();
            LogUtil.i$default(LogUtil.TAG_VOLUME, OplusVolumeRow.TAG, "updateLevel, mRow.ss.levelMin=" + (ss != null ? Integer.valueOf(ss.levelMin) : null) + " userLevel " + i, null, 8);
            VolumeDialogController.StreamState ss2 = this.mRow.getSs();
            if (ss2 != null) {
                if (ss2.levelMax == i || ss2.levelMin == i) {
                    FeatureOption.INSTANCE.getClass();
                    if (FeatureOption.isLuxunVibratorSupport()) {
                        VibrateAbility.Companion companion = VibrateAbility.Companion;
                        int i2 = ss2.levelMax;
                        companion.getClass();
                        int vibratorStrengthWithLimit = VibrateAbility.Companion.getVibratorStrengthWithLimit(i, i2, 800, 1200);
                        this.volumeDialog.mVibrateAbility.vibrateByLMVibrator(154, vibratorStrengthWithLimit, false);
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                            KeyguardService$$ExternalSyntheticOutline0.m(vibratorStrengthWithLimit, "updateLevel, max or min ,vibrateByLMVibrator WaveformEffect=154strength= ", "OplusVolumeRow-->", "SystemUi--Volume");
                        }
                    } else {
                        this.volumeDialog.mVibrateAbility.vibrateByLMVibrator(154, false);
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                            Log.d("SystemUi--Volume", "OplusVolumeRow-->updateLevel, max or min , vibrateByLMVibrator WaveformEffect=154");
                        }
                    }
                } else {
                    FeatureOption.INSTANCE.getClass();
                    if (FeatureOption.isLuxunVibratorSupport()) {
                        VibrateAbility.Companion companion2 = VibrateAbility.Companion;
                        int i3 = ss2.levelMax;
                        companion2.getClass();
                        int vibratorStrengthWithLimit2 = VibrateAbility.Companion.getVibratorStrengthWithLimit(i, i3, 200, 2400);
                        this.volumeDialog.mVibrateAbility.vibrateByLMVibrator(152, vibratorStrengthWithLimit2, true);
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                            KeyguardService$$ExternalSyntheticOutline0.m(vibratorStrengthWithLimit2, "updateLevel,vibrateByLMVibrator WaveformEffect=152strength= ", "OplusVolumeRow-->", "SystemUi--Volume");
                        }
                    } else {
                        this.volumeDialog.mVibrateAbility.vibrateByLMVibrator(152, true);
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                            Log.d("SystemUi--Volume", "OplusVolumeRow-->updateLevel,vibrateByLMVibrator WaveformEffect=152");
                        }
                    }
                }
            }
            this.mAdjustCount++;
            Events.writeEvent(9, Integer.valueOf(this.mRow.getStream()), Integer.valueOf(i));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.view.OplusVolumeRow$initRow$4, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass4 implements View.OnTouchListener {
        public /* synthetic */ OplusVolumeRow this$0;

        /* JADX WARN: Removed duplicated region for block: B:55:0x0126  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x0176  */
        @Override // android.view.View.OnTouchListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean onTouch(android.view.View r11, android.view.MotionEvent r12) {
            /*
                Method dump skipped, instructions count: 461
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.volume.view.OplusVolumeRow.AnonymousClass4.onTouch(android.view.View, android.view.MotionEvent):boolean");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.view.OplusVolumeRow$initRow$5, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass5 implements View.OnClickListener {
        public /* synthetic */ OplusVolumeRow this$0;

        /* JADX WARN: Removed duplicated region for block: B:22:0x00a0  */
        @Override // android.view.View.OnClickListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onClick(android.view.View r14) {
            /*
                Method dump skipped, instructions count: 707
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.volume.view.OplusVolumeRow.AnonymousClass5.onClick(android.view.View):void");
        }
    }

    public static Unit $r8$lambda$8L13Z3MEocKq9fR7I2d0xlcJ0wA(OplusVolumeRow oplusVolumeRow, Drawable drawable) {
        EffectiveAnimationView effectiveAnimationView;
        if (drawable != null && (effectiveAnimationView = oplusVolumeRow.icon) != null) {
            effectiveAnimationView.setImageDrawable(drawable);
        }
        return Unit.INSTANCE;
    }

    public OplusVolumeRow(Context context, OplusVolumeDialogImpl oplusVolumeDialogImpl, int i, int i2, int i3, boolean z, boolean z2) {
        this.context = context;
        this.volumeDialog = oplusVolumeDialogImpl;
        this.stream = i;
        this.iconRes = i2;
        this.iconMuteRes = i3;
        this.important = z;
        this.defaultStream = z2;
    }

    public final ObjectAnimator getAnim() {
        return this.anim;
    }

    public final int getAnimTargetProgress() {
        return this.animTargetProgress;
    }

    public final boolean getDefaultStream() {
        return this.defaultStream;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final EffectiveAnimationView getIcon() {
        return this.icon;
    }

    public final int getIconMuteRes() {
        return this.iconMuteRes;
    }

    public final int getIconRes() {
        return this.iconRes;
    }

    public final int getIconState() {
        return this.iconState;
    }

    public final boolean getImportant() {
        return this.important;
    }

    public final String getJsonRes() {
        return this.jsonRes;
    }

    public final int getLastAudibleLevel() {
        return this.lastAudibleLevel;
    }

    public final int getLastIconRes() {
        return this.lastIconRes;
    }

    public final int getLastLevel() {
        return this.lastLevel;
    }

    public final int getLastVlevel() {
        return this.lastVlevel;
    }

    public final String getMediaPackageName() {
        return this.mediaPackageName;
    }

    public final TextView getNameText() {
        return this.nameText;
    }

    public final int getPlayerId() {
        return this.playerId;
    }

    public final int getRequestedLevel() {
        return this.requestedLevel;
    }

    public final OplusVolumeSeekBar getSlider() {
        return this.slider;
    }

    public final FrameLayout getSliderFrame() {
        return this.sliderFrame;
    }

    public final VolumeDialogController.StreamState getSs() {
        return this.ss;
    }

    public final long getStartTimestamp() {
        return this.startTimestamp;
    }

    public final int getStream() {
        return this.stream;
    }

    public final boolean getTouchable() {
        return this.touchable;
    }

    public final boolean getTracking() {
        return this.tracking;
    }

    public final int getUid() {
        return this.uid;
    }

    public final long getUserAttempt() {
        return this.userAttempt;
    }

    public final View getView() {
        return this.view;
    }

    public final int getVolumeListBindDataSource() {
        return this.volumeListBindDataSource;
    }

    public final int getVolumeListBoundTextColor() {
        return this.volumeListBoundTextColor;
    }

    public final void initRow() {
        View viewInflate = this.volumeDialog.getDialogInflater().inflate(R.layout.vertical_volume_row, (ViewGroup) null);
        this.view = viewInflate;
        this.slider = viewInflate != null ? (OplusVolumeSeekBar) viewInflate.findViewById(R.id.row_slider) : null;
        View view = this.view;
        this.sliderFrame = view != null ? (FrameLayout) view.findViewById(R.id.row_slider_frame) : null;
        View view2 = this.view;
        this.nameText = view2 != null ? (TextView) view2.findViewById(R.id.row_name) : null;
        View view3 = this.view;
        this.icon = view3 != null ? (EffectiveAnimationView) view3.findViewById(R.id.volume_row_icon) : null;
        View view4 = this.view;
        if (view4 != null) {
            view4.setId(this.stream);
        }
        View view5 = this.view;
        if (view5 != null) {
            view5.setTag(this);
        }
        OplusVolumeSeekBar oplusVolumeSeekBar = this.slider;
        if (oplusVolumeSeekBar != null) {
            oplusVolumeSeekBar.setOnSeekBarChangeListener(new VolumeSeekBarChangeListener(this, this, this.volumeDialog));
        }
        OplusVolumeSeekBar oplusVolumeSeekBar2 = this.slider;
        if (oplusVolumeSeekBar2 != null) {
            oplusVolumeSeekBar2.setIcon(this.icon);
        }
        EffectiveAnimationView effectiveAnimationView = this.icon;
        if (effectiveAnimationView != null) {
            effectiveAnimationView.setClipToOutline(true);
        }
        EffectiveAnimationView effectiveAnimationView2 = this.icon;
        if (effectiveAnimationView2 != null) {
            effectiveAnimationView2.setOutlineProvider(appIconOutlineProvider);
        }
        int i = 0;
        boolean z = ListPopupWindow$$ExternalSyntheticOutline0.m(this.context) == 1;
        EffectiveAnimationView effectiveAnimationView3 = this.icon;
        if (effectiveAnimationView3 != null) {
            effectiveAnimationView3.setScaleType(z ? ImageView.ScaleType.FIT_END : ImageView.ScaleType.FIT_START);
        }
        EffectiveAnimationView effectiveAnimationView4 = this.icon;
        if (effectiveAnimationView4 != null) {
            effectiveAnimationView4.setFailureListener(OplusVolumeRow$initView$1.INSTANCE);
        }
        if (this.volumeDialog.mOplusVolumeDialogView.isSeekbarBgReplaced) {
            float dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.volume_vertical_theme_row_radius_os17);
            OplusVolumeSeekBar oplusVolumeSeekBar3 = this.slider;
            if (oplusVolumeSeekBar3 != null) {
                oplusVolumeSeekBar3.setBackgroundRadius(dimensionPixelSize);
                oplusVolumeSeekBar3.setPaddingVertical(dimensionPixelSize);
                oplusVolumeSeekBar3.preCalcMaterialClipPath();
            }
        }
        int i2 = this.iconRes;
        this.lastIconRes = i2;
        this.anim = null;
        this.isVerticalLayout = false;
        this.lastLevel = 0;
        this.jsonRes = "";
        this.lastVlevel = 0;
        if (this.isMultiMediaVolume) {
            String str = this.mediaPackageName;
            OplusVolumeRow$$ExternalSyntheticLambda0 oplusVolumeRow$$ExternalSyntheticLambda0 = new OplusVolumeRow$$ExternalSyntheticLambda0();
            oplusVolumeRow$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            Handler workerHandler = this.volumeDialog.mController.getWorkerHandler();
            OplusVolumeRow$loadPackageIconAsync$1 oplusVolumeRow$loadPackageIconAsync$1 = new OplusVolumeRow$loadPackageIconAsync$1(i);
            oplusVolumeRow$loadPackageIconAsync$1.$pkg = str;
            oplusVolumeRow$loadPackageIconAsync$1.$callback = oplusVolumeRow$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            workerHandler.post(oplusVolumeRow$loadPackageIconAsync$1);
            VolumeDialogController.StreamState streamState = this.ss;
            if (streamState != null) {
                Util.setText(this.nameText, streamState.remoteLabel);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                    TextView textView = this.nameText;
                    CharSequence text = textView != null ? textView.getText() : null;
                    Log.d("SystemUi--Volume", "OplusVolumeRow-->".concat("initRow setProgress " + ((Object) text) + " " + streamState.level));
                }
                OplusVolumeSeekBar oplusVolumeSeekBar4 = this.slider;
                if (oplusVolumeSeekBar4 != null) {
                    oplusVolumeSeekBar4.setProgress(streamState.level);
                }
            }
        } else {
            EffectiveAnimationView effectiveAnimationView5 = this.icon;
            if (effectiveAnimationView5 != null) {
                effectiveAnimationView5.setImageResource(i2);
            }
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            TextView textView2 = this.nameText;
            int i3 = this.stream;
            int i4 = this.lastLevel;
            VolumeDialogController.StreamState streamState2 = this.ss;
            Log.d("SystemUi--Volume", "OplusVolumeRow-->".concat("initRow row.nameText= " + textView2 + ",row.stream=" + i3 + ",row.lastLevel=" + i4 + " ,row.ss: " + streamState2 + " ,row.ss.level: " + (streamState2 != null ? Integer.valueOf(streamState2.level) : null)));
        }
        FrameLayout frameLayout = this.sliderFrame;
        if (frameLayout != null) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4();
            anonymousClass4.this$0 = this;
            VarHandle.storeStoreFence();
            frameLayout.setOnTouchListener(anonymousClass4);
        }
        int i5 = this.stream;
        EffectiveAnimationView effectiveAnimationView6 = this.icon;
        if (i5 == 10) {
            if (effectiveAnimationView6 != null) {
                effectiveAnimationView6.setImportantForAccessibility(2);
            }
        } else if (effectiveAnimationView6 != null) {
            AnonymousClass5 anonymousClass5 = new AnonymousClass5();
            anonymousClass5.this$0 = this;
            VarHandle.storeStoreFence();
            effectiveAnimationView6.setOnClickListener(anonymousClass5);
        }
    }

    public final boolean isVolumePanelExpanded() {
        return this.volumeDialog.getExpandedState().booleanValue();
    }

    public final void setAnim(ObjectAnimator objectAnimator) {
        this.anim = objectAnimator;
    }

    public final void setAnimTargetProgress(int i) {
        this.animTargetProgress = i;
    }

    public final void setDefaultStream(boolean z) {
        this.defaultStream = z;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setIcon(EffectiveAnimationView effectiveAnimationView) {
        this.icon = effectiveAnimationView;
    }

    public final void setIconMuteRes(int i) {
        this.iconMuteRes = i;
    }

    public final void setIconRes(int i) {
        this.iconRes = i;
    }

    public final void setIconState(int i) {
        this.iconState = i;
    }

    public final void setImportant(boolean z) {
        this.important = z;
    }

    public final void setJsonRes(String str) {
        this.jsonRes = str;
    }

    public final void setLastAudibleLevel(int i) {
        this.lastAudibleLevel = i;
    }

    public final void setLastIconRes(int i) {
        this.lastIconRes = i;
    }

    public final void setLastLevel(int i) {
        this.lastLevel = i;
    }

    public final void setLastVlevel(int i) {
        this.lastVlevel = i;
    }

    public final void setMediaPackageName(String str) {
        this.mediaPackageName = str;
    }

    public final void setMultiMediaVolume(boolean z) {
        this.isMultiMediaVolume = z;
    }

    public final void setNameText(TextView textView) {
        this.nameText = textView;
    }

    public final void setPlayerId(int i) {
        this.playerId = i;
    }

    public final void setRequestedLevel(int i) {
        this.requestedLevel = i;
    }

    public final void setShowInPanel(boolean z) {
        this.isShowInPanel = z;
    }

    public final void setShowInSide(boolean z) {
        this.isShowInSide = z;
    }

    public final void setSlider(OplusVolumeSeekBar oplusVolumeSeekBar) {
        this.slider = oplusVolumeSeekBar;
    }

    public final void setSliderFrame(FrameLayout frameLayout) {
        this.sliderFrame = frameLayout;
    }

    public final void setSs(VolumeDialogController.StreamState streamState) {
        this.ss = streamState;
    }

    public final void setStartTimestamp(long j) {
        this.startTimestamp = j;
    }

    public final void setStream(int i) {
        this.stream = i;
    }

    public final void setSuperVolume(boolean z) {
        this.isSuperVolume = z;
    }

    public final void setTouchable(boolean z) {
        this.touchable = z;
        OplusVolumeSeekBar oplusVolumeSeekBar = this.slider;
        if (oplusVolumeSeekBar != null) {
            oplusVolumeSeekBar.setTouchable(z);
        }
    }

    public final void setTracking(boolean z) {
        this.tracking = z;
    }

    public final void setUid(int i) {
        this.uid = i;
    }

    public final void setUserAttempt(long j) {
        this.userAttempt = j;
    }

    public final void setVerticalLayout(boolean z) {
        this.isVerticalLayout = z;
    }

    public final void setView(View view) {
        this.view = view;
    }

    public final void setVolumeListBindDataSource(int i) {
        this.volumeListBindDataSource = i;
    }

    public final void setVolumeListBoundTextColor(int i) {
        this.volumeListBoundTextColor = i;
    }
}
