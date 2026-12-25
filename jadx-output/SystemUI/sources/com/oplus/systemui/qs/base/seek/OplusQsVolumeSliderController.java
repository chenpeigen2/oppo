package com.oplus.systemui.qs.base.seek;

import android.os.Handler;
import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.databinding.ObservableField;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.volume.MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.biometrics.ui.PromptIconState$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.qs.NonNullObservableField;
import com.android.systemui.plugins.qs.NullableObservableField;
import com.android.systemui.plugins.qs.QSSpecialModeUpdateMonitor;
import com.android.systemui.plugins.qs.QSVolume;
import com.coui.appcompat.seekbar.COUIVerticalSeekBar;
import com.oplus.systemui.aod.aodclock.off.AodClockLayout$3$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.controller.BaseAodClockLayoutController$bindSceneViewHolder$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.base.seek.OplusQsBaseToggleSliderLayout;
import com.oplus.systemui.qs.base.util.PrefUtil;
import com.oplus.systemui.qs.base.util.QsUserContextProvider;
import com.oplus.systemui.qs.base.util.SeparateQSStatisicUtil;
import com.oplus.systemui.qs.base.util.ViewController;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.common.view.ViewExtKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusQsVolumeSliderController extends ViewController implements COUIVerticalSeekBar.OnSeekBarChangeListener, COUIVerticalSeekBar.OnDeformedListener {
    public static final Companion Companion = new Companion();
    public static final String PREF_KEY_LAST_MUSIC_VOLUME_LEVEL = "lastQsMusicVolumeLevel";
    private static final String PREF_KEY_LAST_SEEKBAR_VOLUME_LEVEL = "lastQsSeekbarVolumeLevel";
    private static final String PREF_KEY_LAST_SLIDER_PROGRESS = "lastQsVolumeSliderProgress";
    private final NonNullObservableField<Boolean> a11yStreamShow;
    private final NonNullObservableField<Unit> a11yStreamShowUpdate;
    public int asyncVolumeProgress;
    private final Handler bgHandler;
    public float bottomDeformed;
    private final NonNullObservableField<Unit> disableShowVolumeDialogUpdate;
    public int distanceFromBottom;
    private CharSequence iconContentDescription;
    public final int initialSeekBarVolumeLevel;
    public final int initialVolumeSliderProgress;
    public boolean isEditMode;
    public boolean isProgressChanged;
    public boolean isQSListeningCache;
    private NonNullObservableField<Boolean> isQsListening;
    public boolean isTrackingTouch;
    private final OplusQsBaseToggleSliderLayout layout;
    private final View.OnLayoutChangeListener layoutChangedListener;
    public int mLastProgress;
    private final View.OnTouchListener mTouchListener;
    private final Handler mainHandler;
    private final NonNullObservableField<Integer> musicMaxVolumeLevel;
    private final NonNullObservableField<Integer> musicMinVolumeLevel;
    private final NonNullObservableField<String> musicStreamLabel;
    private final NonNullObservableField<Unit> musicStreamLabelUpdate;
    private final NonNullObservableField<Boolean> musicStreamZenMuted;
    private final NonNullObservableField<Unit> musicStreamZenMutedUpdate;
    private final NonNullObservableField<Integer> musicVolumeLevel;
    private final NonNullObservableField<QSVolume.VolumeState> musicVolumeState;
    private final NonNullObservableField<Unit> musicVolumeStateUpdate;
    public boolean pendingShowAdjustPercentFromKey;
    public boolean progressUpdated;
    private final NonNullObservableField<Unit> ringModeUpdate;
    private final NonNullObservableField<Integer> seekBarVolumeLevel;
    private final NonNullObservableField<Unit> seekBarVolumeLevelOnChanged;
    private CharSequence sliderContentDescription;
    private final View.OnTouchListener sliderTouchListener;
    public final String tag;
    public float topDeformed;
    private final QsUserContextProvider userContextProvider;
    private final NullableObservableField<Unit> viewEnableUpdater;
    private final QSVolume volumeController;
    private final View.OnClickListener volumeIconClickListener;
    private final NonNullObservableField<String> volumeIconContentDescription;
    private final NullableObservableField<Unit> volumeIconContentDescriptionUpdater;
    private final NullableObservableField<Unit> volumeIconProgressLevelUpdater;
    private final OplusQsVolumeIconView volumeIconView;
    private final NullableObservableField<Unit> volumeSeekBarMaxProgressUpdater;
    private final NullableObservableField<Unit> volumeSeekBarMinProgressUpdater;
    private final NullableObservableField<Unit> volumeSeekBarProgressUpdater;
    private final NullableObservableField<Unit> volumeSliderContentDescriptionUpdater;
    private final NonNullObservableField<Unit> volumeUnchangeUpdate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Companion {
        public static int convertProgressToVolumeLevel(int i, int i2) {
            int i3 = i / 100;
            int i4 = i3 - 1;
            if (i2 == 0) {
                return 0;
            }
            return i2 == i ? i3 : ((int) ((i2 / i) * i4)) + 1;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.base.seek.OplusQsVolumeSliderController$handleRingModeUpdate$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ OplusQsVolumeSliderController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            OplusQsVerticalSeekBar slider;
            OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout = (OplusQsBaseToggleSliderLayout) this.this$0.mView;
            if (oplusQsBaseToggleSliderLayout == null || (slider = oplusQsBaseToggleSliderLayout.getSlider()) == null) {
                return;
            }
            slider.stopPhysicsMove();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.base.seek.OplusQsVolumeSliderController$handleUpdateVolumeSeekBarProgress$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC22041 implements Runnable {
        public /* synthetic */ boolean $fromKey;
        public /* synthetic */ int $max;
        public /* synthetic */ boolean $performAnim;
        public /* synthetic */ int $progress;
        public /* synthetic */ OplusQsVolumeSliderController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ((OplusQsBaseToggleSliderLayout) this.this$0.mView).setProgress(this.$progress, 1, this.$performAnim);
            if (this.$fromKey) {
                OplusQsVolumeSliderController oplusQsVolumeSliderController = this.this$0;
                int i = this.$progress;
                OplusQsVerticalSeekBar slider = ((OplusQsBaseToggleSliderLayout) oplusQsVolumeSliderController.mView).getSlider();
                oplusQsVolumeSliderController.showAdjustPercentFromKey(i, slider != null ? slider.getMax() : this.$max);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.base.seek.OplusQsVolumeSliderController$updateVolumeIconState$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes2.dex */
    public final class RunnableC22051 implements Runnable {
        public /* synthetic */ boolean $isUIModeChange;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ QSVolume.VolumeState $state;
        public /* synthetic */ OplusQsVolumeSliderController this$0;

        public /* synthetic */ RunnableC22051(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Float alpha;
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.updateIconState(this.$state, this.$isUIModeChange);
                    break;
                default:
                    OplusQsVolumeIconView oplusQsVolumeIconView = this.this$0.volumeIconView;
                    float fFloatValue = (oplusQsVolumeIconView == null || (alpha = oplusQsVolumeIconView.getAlpha(this.$state)) == null) ? 1.0f : alpha.floatValue();
                    String tag = this.this$0.getTag();
                    boolean z = this.$isUIModeChange;
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                        StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(tag, LogUtil.SEPARATOR);
                        sbM16m.append("updateVolumeSeekBarEnable: enable=" + z + " alpha=" + fFloatValue);
                        Log.d("SystemUi--QuickSettings", sbM16m.toString());
                    }
                    ((OplusQsBaseToggleSliderLayout) this.this$0.mView).setSliderEnabled(this.$isUIModeChange);
                    ((OplusQsBaseToggleSliderLayout) this.this$0.mView).setToggleViewEnabled(fFloatValue, this.$isUIModeChange);
                    OplusQsVolumeIconView oplusQsVolumeIconView2 = this.this$0.volumeIconView;
                    if (oplusQsVolumeIconView2 != null) {
                        oplusQsVolumeIconView2.updateIconState(this.$state);
                        break;
                    }
                    break;
            }
        }
    }

    public static Unit $r8$lambda$10RdfLjzZtzL2vXCOJjDui6WSM4(OplusQsVolumeSliderController oplusQsVolumeSliderController) {
        String str = oplusQsVolumeSliderController.volumeIconContentDescription.get();
        if (oplusQsVolumeSliderController.isEditMode) {
            oplusQsVolumeSliderController.iconContentDescription = str;
        } else {
            Handler handler = oplusQsVolumeSliderController.mainHandler;
            OplusQsVolumeSliderController$updateVolumeIconContentDescription$1 oplusQsVolumeSliderController$updateVolumeIconContentDescription$1 = new OplusQsVolumeSliderController$updateVolumeIconContentDescription$1(0);
            oplusQsVolumeSliderController$updateVolumeIconContentDescription$1.this$0 = oplusQsVolumeSliderController;
            oplusQsVolumeSliderController$updateVolumeIconContentDescription$1.$contentDescription = str;
            VarHandle.storeStoreFence();
            handler.post(oplusQsVolumeSliderController$updateVolumeIconContentDescription$1);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$72-oGk9fMjNLp7RbvFdvKuiFLcc, reason: not valid java name */
    public static Unit m10418$r8$lambda$72oGk9fMjNLp7RbvFdvKuiFLcc(OplusQsVolumeSliderController oplusQsVolumeSliderController) {
        if (!oplusQsVolumeSliderController.isQsListening.get().booleanValue()) {
            oplusQsVolumeSliderController.isQSListeningCache = false;
            return Unit.INSTANCE;
        }
        QSVolume.VolumeState volumeState = oplusQsVolumeSliderController.volumeController.getMusicVolumeState().get();
        oplusQsVolumeSliderController.musicMinVolumeLevel.set(Integer.valueOf(volumeState.getMinLevel()));
        oplusQsVolumeSliderController.musicMaxVolumeLevel.set(Integer.valueOf(volumeState.getMaxLevel()));
        oplusQsVolumeSliderController.pendingShowAdjustPercentFromKey = volumeState.getFromKey();
        oplusQsVolumeSliderController.musicVolumeLevel.set(Integer.valueOf(volumeState.getLevel()));
        oplusQsVolumeSliderController.pendingShowAdjustPercentFromKey = false;
        oplusQsVolumeSliderController.isQSListeningCache = true;
        oplusQsVolumeSliderController.musicVolumeState.set(volumeState);
        Companion companion = Companion;
        int iIntValue = oplusQsVolumeSliderController.musicVolumeLevel.get().intValue();
        companion.getClass();
        OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout = (OplusQsBaseToggleSliderLayout) oplusQsVolumeSliderController.mView;
        OplusQsBaseToggleSliderLayout.Companion companion2 = OplusQsBaseToggleSliderLayout.Companion;
        int distanceFromBottom = oplusQsBaseToggleSliderLayout.getDistanceFromBottom(iIntValue * 100, -1);
        if (oplusQsVolumeSliderController.distanceFromBottom != distanceFromBottom && oplusQsVolumeSliderController.seekBarVolumeLevel.get().intValue() != -1) {
            oplusQsVolumeSliderController.distanceFromBottom = distanceFromBottom;
            oplusQsVolumeSliderController.updateVolumeIconState(oplusQsVolumeSliderController.musicVolumeState.get(), false);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$AVQYYQxl9fmo-snWEdccAOdCKt8, reason: not valid java name */
    public static Unit m10419$r8$lambda$AVQYYQxl9fmosnWEdccAOdCKt8(OplusQsVolumeSliderController oplusQsVolumeSliderController, boolean z) {
        String str = oplusQsVolumeSliderController.tag;
        int iIntValue = oplusQsVolumeSliderController.musicMaxVolumeLevel.get().intValue();
        Companion.getClass();
        int i = iIntValue * 100;
        int max = ((OplusQsBaseToggleSliderLayout) oplusQsVolumeSliderController.mView).getMax();
        int i2 = 1;
        boolean z2 = z || i != max;
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("updateVolumeSeekBarMaxProgress: isNeedUpdate=", i, ", maxVolumeProgress=", ", seekBarMaxProgress=", z2);
        sbM.append(max);
        sbM.append(", isInit=");
        sbM.append(z);
        LogUtil.i$default(LogUtil.TAG_QS, str, sbM.toString(), null, 8);
        if (z2) {
            Handler handler = oplusQsVolumeSliderController.mainHandler;
            OplusQsVolumeSliderController$volumeUnchangeUpdate$1$1 oplusQsVolumeSliderController$volumeUnchangeUpdate$1$1 = new OplusQsVolumeSliderController$volumeUnchangeUpdate$1$1(i2);
            oplusQsVolumeSliderController$volumeUnchangeUpdate$1$1.this$0 = oplusQsVolumeSliderController;
            oplusQsVolumeSliderController$volumeUnchangeUpdate$1$1.$flags = i;
            VarHandle.storeStoreFence();
            handler.post(oplusQsVolumeSliderController$volumeUnchangeUpdate$1$1);
            int distanceFromBottom = ((OplusQsBaseToggleSliderLayout) oplusQsVolumeSliderController.mView).getDistanceFromBottom(oplusQsVolumeSliderController.asyncVolumeProgress, i);
            oplusQsVolumeSliderController.distanceFromBottom = distanceFromBottom;
            Integer num = oplusQsVolumeSliderController.musicVolumeLevel.get();
            StringBuilder sbM2 = FloatList$$ExternalSyntheticOutline0.m("updateVolumeSeekBarMaxProgress: distanceFromBottom=", distanceFromBottom, i, " asyncVolumeProgress=", " seekBarVolumeLevel=");
            sbM2.append(num);
            LogUtil.i$default(LogUtil.TAG_QS, str, sbM2.toString(), null, 8);
            oplusQsVolumeSliderController.updateVolumeIconState(oplusQsVolumeSliderController.musicVolumeState.get(), false);
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$CfX7VU2lVO33ewJc4U3xMiDq7hM(OplusQsVolumeSliderController oplusQsVolumeSliderController) {
        boolean zBooleanValue = oplusQsVolumeSliderController.volumeController.isAllowedProgressUpdate().get().booleanValue();
        QSVolume.VolumeState volumeState = oplusQsVolumeSliderController.musicVolumeState.get();
        int iIntValue = oplusQsVolumeSliderController.seekBarVolumeLevel.get().intValue();
        LogUtil.i$default(LogUtil.TAG_QS, oplusQsVolumeSliderController.tag, "volumeIconProgressLevelUpdater: isAllowUpdate=" + zBooleanValue + ", musicVolumeState=" + volumeState + ", seekBarVolumeLevel=" + iIntValue, null, 8);
        if (iIntValue == volumeState.getLevel() || zBooleanValue) {
            oplusQsVolumeSliderController.updateVolumeIconState(oplusQsVolumeSliderController.musicVolumeState.get(), false);
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$M7DsjjOkrO8kvUSPjjJuNdlFzpA(OplusQsVolumeSliderController oplusQsVolumeSliderController) {
        if (!oplusQsVolumeSliderController.isQsListening.get().booleanValue()) {
            return Unit.INSTANCE;
        }
        oplusQsVolumeSliderController.a11yStreamShow.set(oplusQsVolumeSliderController.volumeController.getA11yStreamShow().get());
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$OTWQzAWeixqEQsDjsnLynzWa6I8(OplusQsVolumeSliderController oplusQsVolumeSliderController) {
        int iIntValue = oplusQsVolumeSliderController.volumeController.getVolumeUnchange().get().intValue();
        if (iIntValue >= 0 && oplusQsVolumeSliderController.isQsListening.get().booleanValue()) {
            OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout = oplusQsVolumeSliderController.layout;
            int i = 0;
            if (oplusQsBaseToggleSliderLayout != null ? oplusQsBaseToggleSliderLayout.isShown() : false) {
                OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout2 = oplusQsVolumeSliderController.layout;
                OplusQsVolumeSliderController$volumeUnchangeUpdate$1$1 oplusQsVolumeSliderController$volumeUnchangeUpdate$1$1 = new OplusQsVolumeSliderController$volumeUnchangeUpdate$1$1(i);
                oplusQsVolumeSliderController$volumeUnchangeUpdate$1$1.this$0 = oplusQsVolumeSliderController;
                oplusQsVolumeSliderController$volumeUnchangeUpdate$1$1.$flags = iIntValue;
                VarHandle.storeStoreFence();
                oplusQsBaseToggleSliderLayout2.post(oplusQsVolumeSliderController$volumeUnchangeUpdate$1$1);
                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$UF6NLUCAwZOFMqZMQyXThkzO0pE(OplusQsVolumeSliderController oplusQsVolumeSliderController) {
        String str = oplusQsVolumeSliderController.musicStreamLabel.get();
        if (oplusQsVolumeSliderController.isEditMode) {
            oplusQsVolumeSliderController.sliderContentDescription = str;
        } else {
            Handler handler = oplusQsVolumeSliderController.mainHandler;
            OplusQsVolumeSliderController$updateVolumeIconContentDescription$1 oplusQsVolumeSliderController$updateVolumeIconContentDescription$1 = new OplusQsVolumeSliderController$updateVolumeIconContentDescription$1(1);
            oplusQsVolumeSliderController$updateVolumeIconContentDescription$1.this$0 = oplusQsVolumeSliderController;
            oplusQsVolumeSliderController$updateVolumeIconContentDescription$1.$contentDescription = str;
            VarHandle.storeStoreFence();
            handler.post(oplusQsVolumeSliderController$updateVolumeIconContentDescription$1);
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$cSdjCv6LVRiWcBap56UxQg8PBZ0(OplusQsVolumeSliderController oplusQsVolumeSliderController) {
        if (!oplusQsVolumeSliderController.isQsListening.get().booleanValue()) {
            return Unit.INSTANCE;
        }
        oplusQsVolumeSliderController.musicStreamZenMuted.set(oplusQsVolumeSliderController.volumeController.getMusicStreamZenMuted().get());
        return Unit.INSTANCE;
    }

    public static String $r8$lambda$cb52wq2rkvVGH0CWw5yLMBtHuL8(OplusQsVolumeSliderController oplusQsVolumeSliderController) {
        String str = oplusQsVolumeSliderController.musicStreamLabel.get();
        return oplusQsVolumeSliderController.musicStreamZenMuted.get().booleanValue() ? str : oplusQsVolumeSliderController.musicVolumeLevel.get().intValue() == 0 ? oplusQsVolumeSliderController.getContext().getString(R.string.volume_stream_content_description_unmute, str) : oplusQsVolumeSliderController.a11yStreamShow.get().booleanValue() ? oplusQsVolumeSliderController.getContext().getString(R.string.volume_stream_content_description_mute_a11y, str) : oplusQsVolumeSliderController.getContext().getString(R.string.volume_stream_content_description_mute, str);
    }

    public static Unit $r8$lambda$hJwv7A_fvAxQ9LdwdXH6vqo2oqM(OplusQsVolumeSliderController oplusQsVolumeSliderController) {
        if (!oplusQsVolumeSliderController.isQsListening.get().booleanValue()) {
            return Unit.INSTANCE;
        }
        oplusQsVolumeSliderController.musicStreamLabel.set(oplusQsVolumeSliderController.volumeController.getMusicStreamLabel().get());
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$kzhML7-9o8GwsbB3Ft3ujgkYfK4, reason: not valid java name */
    public static Unit m10420$r8$lambda$kzhML79o8GwsbB3Ft3ujgkYfK4(OplusQsVolumeSliderController oplusQsVolumeSliderController) {
        QSVolume qSVolume = oplusQsVolumeSliderController.volumeController;
        int i = oplusQsVolumeSliderController.initialVolumeSliderProgress;
        boolean zBooleanValue = qSVolume.isAllowedProgressUpdate().get().booleanValue();
        int iIntValue = oplusQsVolumeSliderController.musicVolumeLevel.get().intValue();
        Companion companion = Companion;
        int iIntValue2 = oplusQsVolumeSliderController.musicMaxVolumeLevel.get().intValue();
        companion.getClass();
        int iConvertProgressToVolumeLevel = Companion.convertProgressToVolumeLevel(iIntValue2 * 100, oplusQsVolumeSliderController.getSeekBarVolumeProgress());
        boolean z = iIntValue >= 0 && (!oplusQsVolumeSliderController.progressUpdated || (zBooleanValue && iIntValue != iConvertProgressToVolumeLevel));
        String str = oplusQsVolumeSliderController.tag;
        int i2 = oplusQsVolumeSliderController.initialSeekBarVolumeLevel;
        boolean z2 = oplusQsVolumeSliderController.progressUpdated;
        boolean z3 = oplusQsVolumeSliderController.isQSListeningCache;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("updateVolumeSeekBarProgress: isNeedUpdate=", ", isAllowUpdate=", ", volumeLevel=", z, zBooleanValue);
        RectList$$ExternalSyntheticOutline0.m(iIntValue, iConvertProgressToVolumeLevel, ", seekBarLevel=", ", initialVolumeSliderProgress=", sbM);
        RectList$$ExternalSyntheticOutline0.m(i, i2, ", initialSeekBarVolumeLevel=", ", progressUpdated=", sbM);
        LogUtil.i$default(LogUtil.TAG_QS, str, KeyguardLogger$$ExternalSyntheticOutline0.m(sbM, z2, ", isQSListeningCache=", z3), null, 8);
        if (!z) {
            oplusQsVolumeSliderController.distanceFromBottom = ((OplusQsBaseToggleSliderLayout) oplusQsVolumeSliderController.mView).getDistanceFromBottom(iIntValue * 100, oplusQsVolumeSliderController.musicMaxVolumeLevel.get().intValue() * 100);
        } else if (oplusQsVolumeSliderController.progressUpdated || Companion.convertProgressToVolumeLevel(oplusQsVolumeSliderController.musicMaxVolumeLevel.get().intValue() * 100, i) != iIntValue || oplusQsVolumeSliderController.isQSListeningCache) {
            oplusQsVolumeSliderController.handleUpdateVolumeSeekBarProgress(iIntValue * 100, oplusQsVolumeSliderController.progressUpdated && oplusQsVolumeSliderController.isQSListeningCache);
        } else {
            oplusQsVolumeSliderController.handleUpdateVolumeSeekBarProgress(i, false);
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$q0Ik1M1SnfRFiglUH33a3Pp0CmA(OplusQsVolumeSliderController oplusQsVolumeSliderController) {
        LogUtil.i$default(LogUtil.TAG_QS, oplusQsVolumeSliderController.tag, ListPopupWindow$$ExternalSyntheticOutline0.m(oplusQsVolumeSliderController.seekBarVolumeLevel.get().intValue(), "onSeekBarVolumeLevelChanged: seekBarVolumeLevel="), null, 8);
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$xtQlx48mIOC1l87g-2Tt7oPIo50, reason: not valid java name */
    public static Unit m10421$r8$lambda$xtQlx48mIOC1l87g2Tt7oPIo50(OplusQsVolumeSliderController oplusQsVolumeSliderController) {
        boolean z = !oplusQsVolumeSliderController.musicStreamZenMuted.get().booleanValue();
        QSVolume.VolumeState volumeStateCopy$default = QSVolume.VolumeState.copy$default(oplusQsVolumeSliderController.musicVolumeState.get(), 0, 0, 0, 0, 0, false, false, 127, null);
        volumeStateCopy$default.setDistanceFromBottom(volumeStateCopy$default.getDistanceFromBottom());
        volumeStateCopy$default.setZenMuted(true);
        Handler handler = oplusQsVolumeSliderController.mainHandler;
        RunnableC22051 runnableC22051 = new RunnableC22051(1);
        runnableC22051.this$0 = oplusQsVolumeSliderController;
        runnableC22051.$state = volumeStateCopy$default;
        runnableC22051.$isUIModeChange = z;
        VarHandle.storeStoreFence();
        handler.post(runnableC22051);
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$yeDmbTCfbBVSK78we8JNJ7eEo4Y(OplusQsVolumeSliderController oplusQsVolumeSliderController, boolean z) {
        Companion companion = Companion;
        int iIntValue = oplusQsVolumeSliderController.musicMinVolumeLevel.get().intValue();
        companion.getClass();
        int i = iIntValue * 100;
        int min = ((OplusQsBaseToggleSliderLayout) oplusQsVolumeSliderController.mView).getMin();
        boolean z2 = z || i != min;
        String str = oplusQsVolumeSliderController.tag;
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("updateVolumeSeekBarMinProgress: isNeedUpdate=", i, ", minVolumeProgress=", ", seekBarMinProgress=", z2);
        sbM.append(min);
        sbM.append(", isInit=");
        sbM.append(z);
        LogUtil.i$default(LogUtil.TAG_QS, str, sbM.toString(), null, 8);
        if (z2) {
            Handler handler = oplusQsVolumeSliderController.mainHandler;
            OplusQsVolumeSliderController$volumeUnchangeUpdate$1$1 oplusQsVolumeSliderController$volumeUnchangeUpdate$1$1 = new OplusQsVolumeSliderController$volumeUnchangeUpdate$1$1(2);
            oplusQsVolumeSliderController$volumeUnchangeUpdate$1$1.this$0 = oplusQsVolumeSliderController;
            oplusQsVolumeSliderController$volumeUnchangeUpdate$1$1.$flags = i;
            VarHandle.storeStoreFence();
            handler.post(oplusQsVolumeSliderController$volumeUnchangeUpdate$1$1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OplusQsVolumeSliderController(OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout, QSVolume qSVolume, Handler handler, Handler handler2, QsUserContextProvider qsUserContextProvider) {
        super(oplusQsBaseToggleSliderLayout);
        this.layout = oplusQsBaseToggleSliderLayout;
        this.volumeController = qSVolume;
        this.mainHandler = handler;
        this.bgHandler = handler2;
        this.userContextProvider = qsUserContextProvider;
        int i = 0;
        int i2 = PrefUtil.getInt(qsUserContextProvider.getCurrentUserContext(), PREF_KEY_LAST_SLIDER_PROGRESS, 0);
        this.initialVolumeSliderProgress = i2;
        int i3 = PrefUtil.getInt(qsUserContextProvider.getCurrentUserContext(), PREF_KEY_LAST_SEEKBAR_VOLUME_LEVEL, -1);
        this.initialSeekBarVolumeLevel = i3;
        View toggleView = oplusQsBaseToggleSliderLayout.getToggleView();
        this.volumeIconView = toggleView instanceof OplusQsVolumeIconView ? (OplusQsVolumeIconView) toggleView : null;
        DefaultConstructorMarker defaultConstructorMarker = null;
        this.isQsListening = new NonNullObservableField<>(Boolean.FALSE, null, false, null, 14, defaultConstructorMarker);
        this.tag = getClass().getSimpleName();
        ObservableField[] observableFieldArr = {qSVolume.getRingModeChanged()};
        OplusQsVolumeSliderController$$ExternalSyntheticLambda0 oplusQsVolumeSliderController$$ExternalSyntheticLambda0 = new OplusQsVolumeSliderController$$ExternalSyntheticLambda0(i);
        oplusQsVolumeSliderController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.ringModeUpdate = new NonNullObservableField<>(observableFieldArr, false, oplusQsVolumeSliderController$$ExternalSyntheticLambda0, 2, null);
        ObservableField[] observableFieldArr2 = {qSVolume.getMusicVolumeState(), this.isQsListening};
        OplusQsVolumeSliderController$$ExternalSyntheticLambda0 oplusQsVolumeSliderController$$ExternalSyntheticLambda02 = new OplusQsVolumeSliderController$$ExternalSyntheticLambda0(13);
        oplusQsVolumeSliderController$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.musicVolumeStateUpdate = new NonNullObservableField<>(observableFieldArr2, false, oplusQsVolumeSliderController$$ExternalSyntheticLambda02, 2, defaultConstructorMarker);
        ObservableField[] observableFieldArr3 = {qSVolume.getMusicStreamLabel(), this.isQsListening};
        OplusQsVolumeSliderController$$ExternalSyntheticLambda0 oplusQsVolumeSliderController$$ExternalSyntheticLambda03 = new OplusQsVolumeSliderController$$ExternalSyntheticLambda0(14);
        oplusQsVolumeSliderController$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.musicStreamLabelUpdate = new NonNullObservableField<>(observableFieldArr3, false, oplusQsVolumeSliderController$$ExternalSyntheticLambda03, 2, null);
        ObservableField[] observableFieldArr4 = {qSVolume.getA11yStreamShow(), this.isQsListening};
        OplusQsVolumeSliderController$$ExternalSyntheticLambda0 oplusQsVolumeSliderController$$ExternalSyntheticLambda04 = new OplusQsVolumeSliderController$$ExternalSyntheticLambda0(15);
        oplusQsVolumeSliderController$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        this.a11yStreamShowUpdate = new NonNullObservableField<>(observableFieldArr4, false, oplusQsVolumeSliderController$$ExternalSyntheticLambda04, 2, null);
        ObservableField[] observableFieldArr5 = {qSVolume.getMusicStreamZenMuted(), this.isQsListening};
        int i4 = 1;
        OplusQsVolumeSliderController$$ExternalSyntheticLambda0 oplusQsVolumeSliderController$$ExternalSyntheticLambda05 = new OplusQsVolumeSliderController$$ExternalSyntheticLambda0(i4);
        oplusQsVolumeSliderController$$ExternalSyntheticLambda05.f$0 = this;
        VarHandle.storeStoreFence();
        this.musicStreamZenMutedUpdate = new NonNullObservableField<>(observableFieldArr5, false, oplusQsVolumeSliderController$$ExternalSyntheticLambda05, 2, null);
        ObservableField[] observableFieldArr6 = {qSVolume.getVolumeUnchange()};
        OplusQsVolumeSliderController$$ExternalSyntheticLambda0 oplusQsVolumeSliderController$$ExternalSyntheticLambda06 = new OplusQsVolumeSliderController$$ExternalSyntheticLambda0(2);
        oplusQsVolumeSliderController$$ExternalSyntheticLambda06.f$0 = this;
        VarHandle.storeStoreFence();
        this.volumeUnchangeUpdate = new NonNullObservableField<>(observableFieldArr6, false, oplusQsVolumeSliderController$$ExternalSyntheticLambda06, 2, null);
        ObservableField[] observableFieldArr7 = {this.isQsListening};
        OplusQsVolumeSliderController$$ExternalSyntheticLambda0 oplusQsVolumeSliderController$$ExternalSyntheticLambda07 = new OplusQsVolumeSliderController$$ExternalSyntheticLambda0(3);
        oplusQsVolumeSliderController$$ExternalSyntheticLambda07.f$0 = this;
        VarHandle.storeStoreFence();
        this.disableShowVolumeDialogUpdate = new NonNullObservableField<>(observableFieldArr7, false, oplusQsVolumeSliderController$$ExternalSyntheticLambda07, 2, null);
        NonNullObservableField<Integer> nonNullObservableField = new NonNullObservableField<>(Integer.valueOf(qSVolume.getMusicVolumeState().get().getLevel()), null, false, 0 == true ? 1 : 0, 14, null);
        this.musicVolumeLevel = nonNullObservableField;
        NonNullObservableField<Integer> nonNullObservableField2 = new NonNullObservableField<>(Integer.valueOf(qSVolume.getMusicVolumeState().get().getMinLevel()), null, false, null, 14, null);
        this.musicMinVolumeLevel = nonNullObservableField2;
        NonNullObservableField<Integer> nonNullObservableField3 = new NonNullObservableField<>(Integer.valueOf(qSVolume.getMusicVolumeState().get().getMaxLevel()), null, false, null, 14, null);
        this.musicMaxVolumeLevel = nonNullObservableField3;
        int i5 = 14;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        ObservableField[] observableFieldArr8 = null;
        boolean z = false;
        Function1 function1 = null;
        NonNullObservableField<String> nonNullObservableField4 = new NonNullObservableField<>(qSVolume.getMusicStreamLabel().get(), observableFieldArr8, z, function1, i5, defaultConstructorMarker2);
        this.musicStreamLabel = nonNullObservableField4;
        NonNullObservableField<Boolean> nonNullObservableField5 = new NonNullObservableField<>(qSVolume.getMusicStreamZenMuted().get(), observableFieldArr8, z, function1, i5, defaultConstructorMarker2);
        this.musicStreamZenMuted = nonNullObservableField5;
        NonNullObservableField<Boolean> nonNullObservableField6 = new NonNullObservableField<>(qSVolume.getA11yStreamShow().get(), observableFieldArr8, z, function1, i5, defaultConstructorMarker2);
        this.a11yStreamShow = nonNullObservableField6;
        NonNullObservableField<QSVolume.VolumeState> nonNullObservableField7 = new NonNullObservableField<>(qSVolume.getMusicVolumeState().get(), observableFieldArr8, z, function1, i5, defaultConstructorMarker2);
        this.musicVolumeState = nonNullObservableField7;
        NonNullObservableField<Integer> nonNullObservableField8 = new NonNullObservableField<>(Integer.valueOf(i3), observableFieldArr8, z, function1, i5, defaultConstructorMarker2);
        this.seekBarVolumeLevel = nonNullObservableField8;
        OplusQsVolumeSliderController$$ExternalSyntheticLambda0 oplusQsVolumeSliderController$$ExternalSyntheticLambda08 = new OplusQsVolumeSliderController$$ExternalSyntheticLambda0(4);
        oplusQsVolumeSliderController$$ExternalSyntheticLambda08.f$0 = this;
        VarHandle.storeStoreFence();
        int i6 = 2;
        DefaultConstructorMarker defaultConstructorMarker3 = null;
        boolean z2 = false;
        this.seekBarVolumeLevelOnChanged = new NonNullObservableField<>(new ObservableField[]{nonNullObservableField8}, z2, oplusQsVolumeSliderController$$ExternalSyntheticLambda08, i6, defaultConstructorMarker3);
        OplusQsVolumeSliderController$$ExternalSyntheticLambda0 oplusQsVolumeSliderController$$ExternalSyntheticLambda09 = new OplusQsVolumeSliderController$$ExternalSyntheticLambda0(5);
        oplusQsVolumeSliderController$$ExternalSyntheticLambda09.f$0 = this;
        VarHandle.storeStoreFence();
        this.viewEnableUpdater = new NullableObservableField<>(new ObservableField[]{nonNullObservableField5}, z2, oplusQsVolumeSliderController$$ExternalSyntheticLambda09, i6, defaultConstructorMarker3);
        OplusQsVolumeSliderController$$ExternalSyntheticLambda0 oplusQsVolumeSliderController$$ExternalSyntheticLambda010 = new OplusQsVolumeSliderController$$ExternalSyntheticLambda0(6);
        oplusQsVolumeSliderController$$ExternalSyntheticLambda010.f$0 = this;
        VarHandle.storeStoreFence();
        this.volumeSeekBarMinProgressUpdater = new NullableObservableField<>(new ObservableField[]{nonNullObservableField2}, z2, oplusQsVolumeSliderController$$ExternalSyntheticLambda010, i6, defaultConstructorMarker3);
        OplusQsVolumeSliderController$$ExternalSyntheticLambda0 oplusQsVolumeSliderController$$ExternalSyntheticLambda011 = new OplusQsVolumeSliderController$$ExternalSyntheticLambda0(7);
        oplusQsVolumeSliderController$$ExternalSyntheticLambda011.f$0 = this;
        VarHandle.storeStoreFence();
        this.volumeSeekBarMaxProgressUpdater = new NullableObservableField<>(new ObservableField[]{nonNullObservableField3}, z2, oplusQsVolumeSliderController$$ExternalSyntheticLambda011, i6, defaultConstructorMarker3);
        OplusQsVolumeSliderController$mTouchListener$1 oplusQsVolumeSliderController$mTouchListener$1 = new OplusQsVolumeSliderController$mTouchListener$1(i4);
        oplusQsVolumeSliderController$mTouchListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.sliderTouchListener = oplusQsVolumeSliderController$mTouchListener$1;
        ObservableField[] observableFieldArr9 = {nonNullObservableField, qSVolume.isAllowedProgressUpdate()};
        OplusQsVolumeSliderController$$ExternalSyntheticLambda0 oplusQsVolumeSliderController$$ExternalSyntheticLambda012 = new OplusQsVolumeSliderController$$ExternalSyntheticLambda0(8);
        oplusQsVolumeSliderController$$ExternalSyntheticLambda012.f$0 = this;
        VarHandle.storeStoreFence();
        this.volumeSeekBarProgressUpdater = new NullableObservableField<>(observableFieldArr9, false, oplusQsVolumeSliderController$$ExternalSyntheticLambda012, 2, null);
        OplusQsVolumeSliderController$$ExternalSyntheticLambda0 oplusQsVolumeSliderController$$ExternalSyntheticLambda013 = new OplusQsVolumeSliderController$$ExternalSyntheticLambda0(9);
        oplusQsVolumeSliderController$$ExternalSyntheticLambda013.f$0 = this;
        VarHandle.storeStoreFence();
        NonNullObservableField<String> nonNullObservableField9 = new NonNullObservableField<>(new ObservableField[]{nonNullObservableField, nonNullObservableField4, nonNullObservableField5, nonNullObservableField6}, false, oplusQsVolumeSliderController$$ExternalSyntheticLambda013, 2, defaultConstructorMarker3);
        this.volumeIconContentDescription = nonNullObservableField9;
        OplusQsVolumeSliderController$$ExternalSyntheticLambda0 oplusQsVolumeSliderController$$ExternalSyntheticLambda014 = new OplusQsVolumeSliderController$$ExternalSyntheticLambda0(10);
        oplusQsVolumeSliderController$$ExternalSyntheticLambda014.f$0 = this;
        VarHandle.storeStoreFence();
        this.volumeIconContentDescriptionUpdater = new NullableObservableField<>(new ObservableField[]{nonNullObservableField9}, false, oplusQsVolumeSliderController$$ExternalSyntheticLambda014, 2, null);
        OplusQsVolumeSliderController$$ExternalSyntheticLambda0 oplusQsVolumeSliderController$$ExternalSyntheticLambda015 = new OplusQsVolumeSliderController$$ExternalSyntheticLambda0(11);
        oplusQsVolumeSliderController$$ExternalSyntheticLambda015.f$0 = this;
        VarHandle.storeStoreFence();
        this.volumeSliderContentDescriptionUpdater = new NullableObservableField<>(new ObservableField[]{nonNullObservableField4}, false, oplusQsVolumeSliderController$$ExternalSyntheticLambda015, 2, null);
        ObservableField[] observableFieldArr10 = {nonNullObservableField7, qSVolume.isAllowedProgressUpdate()};
        OplusQsVolumeSliderController$$ExternalSyntheticLambda0 oplusQsVolumeSliderController$$ExternalSyntheticLambda016 = new OplusQsVolumeSliderController$$ExternalSyntheticLambda0(12);
        oplusQsVolumeSliderController$$ExternalSyntheticLambda016.f$0 = this;
        VarHandle.storeStoreFence();
        this.volumeIconProgressLevelUpdater = new NullableObservableField<>(observableFieldArr10, false, oplusQsVolumeSliderController$$ExternalSyntheticLambda016, 2, null);
        this.asyncVolumeProgress = i2;
        OplusQsVolumeSliderController$layoutChangedListener$1 oplusQsVolumeSliderController$layoutChangedListener$1 = new OplusQsVolumeSliderController$layoutChangedListener$1();
        oplusQsVolumeSliderController$layoutChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.layoutChangedListener = oplusQsVolumeSliderController$layoutChangedListener$1;
        OplusQsVolumeSliderController$volumeIconClickListener$1 oplusQsVolumeSliderController$volumeIconClickListener$1 = new OplusQsVolumeSliderController$volumeIconClickListener$1();
        oplusQsVolumeSliderController$volumeIconClickListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.volumeIconClickListener = oplusQsVolumeSliderController$volumeIconClickListener$1;
        OplusQsVolumeSliderController$mTouchListener$1 oplusQsVolumeSliderController$mTouchListener$12 = new OplusQsVolumeSliderController$mTouchListener$1(i);
        oplusQsVolumeSliderController$mTouchListener$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.mTouchListener = oplusQsVolumeSliderController$mTouchListener$12;
    }

    private final int getSeekBarVolumeProgress() {
        return this.mainHandler.hasMessages(1001) ? this.asyncVolumeProgress : ((OplusQsBaseToggleSliderLayout) this.mView).getProgress();
    }

    private final void setDisAllowProgressUpdate(long j) {
        this.volumeController.setDisAllowProgressUpdate(j);
    }

    public static /* synthetic */ void updateSeekBarColor$default(OplusQsVolumeSliderController oplusQsVolumeSliderController, boolean z, boolean z2, QSSpecialModeUpdateMonitor.ColorType colorType, int i) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            colorType = null;
        }
        oplusQsVolumeSliderController.updateSeekBarColor(z, z2, colorType);
    }

    public final View getExpandableView() {
        return this.mView;
    }

    public final String getTag() {
        return this.tag;
    }

    public final QSVolume getVolumeController() {
        return this.volumeController;
    }

    public final NonNullObservableField<Unit> getVolumeUnchangeUpdate() {
        return this.volumeUnchangeUpdate;
    }

    public void handleRingModeUpdate() {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThread(anonymousClass1);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(this.tag, "-->ringModeUpdate: setAllowProgressUpdate", "SystemUi--QuickSettings");
        }
        setAllowProgressUpdate(0L);
    }

    public void handleUpdateVolumeSeekBarProgress(int i, boolean z) {
        boolean z2 = this.pendingShowAdjustPercentFromKey;
        this.pendingShowAdjustPercentFromKey = false;
        Companion companion = Companion;
        int iIntValue = this.musicMaxVolumeLevel.get().intValue();
        companion.getClass();
        int i2 = iIntValue * 100;
        int distanceFromBottom = ((OplusQsBaseToggleSliderLayout) this.mView).getDistanceFromBottom(i, i2);
        this.distanceFromBottom = distanceFromBottom;
        Integer num = this.seekBarVolumeLevel.get();
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("handleUpdateVolumeSeekBarProgress: distanceFromBottom=", distanceFromBottom, i, " progress:", " seekBarVolumeLevel=");
        sbM.append(num);
        sbM.append(" fromKey=");
        sbM.append(z2);
        LogUtil.i$default(LogUtil.TAG_QS, this.tag, sbM.toString(), null, 8);
        this.progressUpdated = true;
        this.asyncVolumeProgress = i;
        Handler handler = this.mainHandler;
        RunnableC22041 runnableC22041 = new RunnableC22041();
        runnableC22041.this$0 = this;
        runnableC22041.$progress = i;
        runnableC22041.$performAnim = z;
        runnableC22041.$fromKey = z2;
        runnableC22041.$max = i2;
        VarHandle.storeStoreFence();
        handler.postDelayed(runnableC22041, 1001, 0L);
    }

    public boolean isNeedtouchFeedback() {
        return this.isQsListening.get().booleanValue();
    }

    @Override // com.coui.appcompat.seekbar.COUIVerticalSeekBar.OnDeformedListener
    public final void onHeightDeformedChanged(float f, float f2) {
        if (f == this.topDeformed || f2 == this.bottomDeformed) {
            return;
        }
        this.topDeformed = f;
        this.bottomDeformed = f2;
        setIconTranslationY(Math.abs(f) > Math.abs(this.bottomDeformed) ? f - f2 : f2 - f);
    }

    @Override // com.oplus.systemui.qs.base.util.ViewController
    public void onInit() {
        ((OplusQsBaseToggleSliderLayout) this.mView).setImportantForAccessibility(2);
        OplusQsVerticalSeekBar slider = ((OplusQsBaseToggleSliderLayout) this.mView).getSlider();
        if (slider != null) {
            slider.setFocusable(true);
        }
    }

    @Override // com.coui.appcompat.seekbar.COUIVerticalSeekBar.OnSeekBarChangeListener
    public void onProgressChanged(COUIVerticalSeekBar cOUIVerticalSeekBar, int i, boolean z) {
        if (this.mLastProgress == i) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                BaseAodClockLayoutController$bindSceneViewHolder$2$$ExternalSyntheticOutline0.m(i, "onProgressChanged progress not changed: ", "SystemUi--QuickSettings", Bundler$$ExternalSyntheticOutline0.m16m(this.tag, LogUtil.SEPARATOR));
            }
            this.isProgressChanged = false;
            return;
        }
        Companion companion = Companion;
        int iIntValue = this.musicVolumeLevel.get().intValue();
        companion.getClass();
        int i2 = iIntValue * 100;
        int iConvertProgressToVolumeLevel = Companion.convertProgressToVolumeLevel(cOUIVerticalSeekBar.getMax(), i);
        int iIntValue2 = this.seekBarVolumeLevel.get().intValue();
        this.seekBarVolumeLevel.set(Integer.valueOf(iConvertProgressToVolumeLevel));
        this.mLastProgress = i;
        this.isProgressChanged = true;
        boolean zBooleanValue = this.volumeController.isAllowedProgressUpdate().get().booleanValue();
        View view = this.mView;
        if (zBooleanValue) {
            OplusQsBaseToggleSliderLayout.Companion companion2 = OplusQsBaseToggleSliderLayout.Companion;
            this.distanceFromBottom = ((OplusQsBaseToggleSliderLayout) view).getDistanceFromBottom(i2, -1);
        } else {
            OplusQsBaseToggleSliderLayout.Companion companion3 = OplusQsBaseToggleSliderLayout.Companion;
            this.distanceFromBottom = ((OplusQsBaseToggleSliderLayout) view).getDistanceFromBottom(i, -1);
        }
        if (z && iIntValue2 != iConvertProgressToVolumeLevel) {
            this.volumeController.setMusicVolumeLevel(iConvertProgressToVolumeLevel);
        }
        if (iIntValue2 != iConvertProgressToVolumeLevel) {
            updateVolumeIconState(this.musicVolumeState.get(), false);
        }
    }

    @Override // com.coui.appcompat.seekbar.COUIVerticalSeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(COUIVerticalSeekBar cOUIVerticalSeekBar) {
        LogUtil.i$default(LogUtil.TAG_QS, this.tag, "onStartTrackingTouch:", null, 8);
        setDisAllowProgressUpdate(0L);
    }

    @Override // com.coui.appcompat.seekbar.COUIVerticalSeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(COUIVerticalSeekBar cOUIVerticalSeekBar) {
        LogUtil.i$default(LogUtil.TAG_QS, this.tag, "onStopTrackingTouch:", null, 8);
        SeparateQSStatisicUtil.collectQsPanelActionClick(getContext(), "volume", "move");
        onProgressChanged(cOUIVerticalSeekBar, cOUIVerticalSeekBar.getProgress(), true);
        setAllowProgressUpdate(1000L);
        this.volumeController.forceVolumeControlStream();
    }

    @Override // com.oplus.systemui.qs.base.util.ViewController
    public final void onViewAttached() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(this.tag, LogUtil.SEPARATOR);
            sbM16m.append("onViewAttached isQsListening=" + this.isQsListening.get());
            Log.d("SystemUi--QuickSettings", sbM16m.toString());
        }
        ((OplusQsBaseToggleSliderLayout) this.mView).addOnSeekBarChangeListener(this);
        ((OplusQsBaseToggleSliderLayout) this.mView).setDeformedListener(this);
        ((OplusQsBaseToggleSliderLayout) this.mView).setOnToggleClickListener(this.volumeIconClickListener);
        ((OplusQsBaseToggleSliderLayout) this.mView).setOnTouchListener(this.mTouchListener);
        ((OplusQsBaseToggleSliderLayout) this.mView).setSliderTouchListener(this.sliderTouchListener);
        ((OplusQsBaseToggleSliderLayout) this.mView).addOnLayoutChangeListener(this.layoutChangedListener);
        this.musicVolumeLevel.attach();
        this.musicMaxVolumeLevel.attach();
        this.musicMinVolumeLevel.attach();
        this.musicStreamLabel.attach();
        this.musicStreamZenMuted.attach();
        this.a11yStreamShow.attach();
        this.musicVolumeState.attach();
        this.ringModeUpdate.attach();
        this.musicVolumeStateUpdate.attach();
        this.musicStreamLabelUpdate.attach();
        this.musicStreamZenMutedUpdate.attach();
        this.volumeUnchangeUpdate.attach();
        this.a11yStreamShowUpdate.attach();
        this.disableShowVolumeDialogUpdate.attach();
        this.volumeSeekBarProgressUpdater.attach();
        this.volumeSeekBarMaxProgressUpdater.attach();
        this.volumeSeekBarMinProgressUpdater.attach();
        this.seekBarVolumeLevelOnChanged.attach();
        this.viewEnableUpdater.attach();
        this.volumeIconContentDescriptionUpdater.attach();
        this.volumeSliderContentDescriptionUpdater.attach();
        this.volumeIconProgressLevelUpdater.attach();
        updateDisableShowVolumeDialog();
        OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout = (OplusQsBaseToggleSliderLayout) this.mView;
        OplusQsVolumeSliderController$$ExternalSyntheticLambda16 oplusQsVolumeSliderController$$ExternalSyntheticLambda16 = new OplusQsVolumeSliderController$$ExternalSyntheticLambda16();
        oplusQsVolumeSliderController$$ExternalSyntheticLambda16.f$0 = this;
        VarHandle.storeStoreFence();
        oplusQsBaseToggleSliderLayout.setOnTouchAnimationListener(oplusQsVolumeSliderController$$ExternalSyntheticLambda16);
    }

    @Override // com.oplus.systemui.qs.base.util.ViewController
    public final void onViewDetached() {
        String str = this.tag;
        LogUtil.i$default(LogUtil.TAG_QS, str, "onViewDetached", null, 8);
        ((OplusQsBaseToggleSliderLayout) this.mView).setOnToggleClickListener(null);
        ((OplusQsBaseToggleSliderLayout) this.mView).removeOnSeekBarChangeListener(this);
        ((OplusQsBaseToggleSliderLayout) this.mView).setDeformedListener(null);
        ((OplusQsBaseToggleSliderLayout) this.mView).setOnTouchListener(null);
        ((OplusQsBaseToggleSliderLayout) this.mView).setSliderTouchListener(null);
        ((OplusQsBaseToggleSliderLayout) this.mView).removeOnLayoutChangeListener(this.layoutChangedListener);
        this.musicVolumeStateUpdate.detach();
        this.musicStreamLabelUpdate.detach();
        this.musicStreamZenMutedUpdate.detach();
        this.volumeUnchangeUpdate.detach();
        this.a11yStreamShowUpdate.detach();
        this.disableShowVolumeDialogUpdate.detach();
        this.musicVolumeLevel.detach();
        this.musicMaxVolumeLevel.detach();
        this.musicMinVolumeLevel.detach();
        this.musicStreamLabel.detach();
        this.musicStreamZenMuted.detach();
        this.a11yStreamShow.detach();
        this.musicVolumeState.detach();
        this.ringModeUpdate.detach();
        this.volumeSeekBarProgressUpdater.detach();
        this.volumeSeekBarMaxProgressUpdater.detach();
        this.volumeSeekBarMinProgressUpdater.detach();
        this.seekBarVolumeLevelOnChanged.detach();
        this.viewEnableUpdater.detach();
        this.volumeIconContentDescriptionUpdater.detach();
        this.volumeSliderContentDescriptionUpdater.detach();
        this.volumeIconProgressLevelUpdater.detach();
        int progress = ((OplusQsBaseToggleSliderLayout) this.mView).getProgress();
        int iIntValue = this.seekBarVolumeLevel.get().intValue();
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("saveCurrentSeekBarProgress: isProgressChanged=", progress, " progress=", ", volumeLevel=", this.isProgressChanged);
        sbM.append(iIntValue);
        LogUtil.i$default(LogUtil.TAG_QS, str, sbM.toString(), null, 8);
        if (this.isProgressChanged) {
            PrefUtil.getInt(this.userContextProvider.getCurrentUserContext(), PREF_KEY_LAST_SLIDER_PROGRESS, progress);
            PrefUtil.getInt(this.userContextProvider.getCurrentUserContext(), PREF_KEY_LAST_SEEKBAR_VOLUME_LEVEL, iIntValue);
        }
        ((OplusQsBaseToggleSliderLayout) this.mView).setOnTouchAnimationListener(null);
    }

    public final void setAllowProgressUpdate(long j) {
        this.volumeController.setAllowProgressUpdate(j);
    }

    public void setIconTranslationY(float f) {
        OplusQsVolumeIconView oplusQsVolumeIconView = this.volumeIconView;
        if (oplusQsVolumeIconView != null) {
            oplusQsVolumeIconView.setTranslationY(f);
        }
    }

    public final void setIsEditable(boolean z) {
        CharSequence contentDescription;
        CharSequence contentDescription2;
        this.isEditMode = z;
        ((OplusQsBaseToggleSliderLayout) this.mView).setIsEditable(z);
        OplusQsVolumeIconView oplusQsVolumeIconView = this.volumeIconView;
        if (oplusQsVolumeIconView != null && (contentDescription2 = oplusQsVolumeIconView.getContentDescription()) != null) {
            this.iconContentDescription = contentDescription2;
        }
        OplusQsVolumeIconView oplusQsVolumeIconView2 = this.volumeIconView;
        if (oplusQsVolumeIconView2 != null) {
            ViewExtKt.setTalkBackEnabled(oplusQsVolumeIconView2, !z, this.iconContentDescription);
        }
        OplusQsVerticalSeekBar slider = ((OplusQsBaseToggleSliderLayout) this.mView).getSlider();
        if (slider != null && (contentDescription = slider.getContentDescription()) != null) {
            this.sliderContentDescription = contentDescription;
        }
        OplusQsVerticalSeekBar slider2 = ((OplusQsBaseToggleSliderLayout) this.mView).getSlider();
        if (slider2 != null) {
            ViewExtKt.setTalkBackEnabled(slider2, !z, this.sliderContentDescription);
        }
    }

    public final void setListening(boolean z) {
        OplusQsSliderTouchAnimationDelegate touchAnimationDelegate;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            AodClockLayout$3$$ExternalSyntheticOutline0.m("setListening listening=", "SystemUi--QuickSettings", Bundler$$ExternalSyntheticOutline0.m16m(this.tag, LogUtil.SEPARATOR), z);
        }
        this.isQsListening.set(Boolean.valueOf(z));
        this.isTrackingTouch = false;
        ((OplusQsBaseToggleSliderLayout) this.mView).setDisallowInterceptTouchEvent(z);
        if (z) {
            return;
        }
        OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout = this.layout;
        if (oplusQsBaseToggleSliderLayout != null && (touchAnimationDelegate = oplusQsBaseToggleSliderLayout.getTouchAnimationDelegate()) != null) {
            touchAnimationDelegate.dispatchSimulateUp();
        }
        OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout2 = this.layout;
        if (oplusQsBaseToggleSliderLayout2 != null) {
            oplusQsBaseToggleSliderLayout2.setTranslationY(0.0f);
            oplusQsBaseToggleSliderLayout2.setScaleX(1.0f);
            oplusQsBaseToggleSliderLayout2.setScaleY(1.0f);
        }
    }

    public final void setLongClickListener(View.OnLongClickListener onLongClickListener) {
        ((OplusQsBaseToggleSliderLayout) this.mView).setLongClickListener(onLongClickListener);
    }

    public final void setOnLayoutClickListener(View.OnClickListener onClickListener) {
        ((OplusQsBaseToggleSliderLayout) this.mView).setOnLayoutClickListener(onClickListener);
    }

    public void showAdjustPercentFromKey(int i, int i2) {
    }

    public final void updateColor(boolean z, QSSpecialModeUpdateMonitor.ColorType colorType) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(this.tag, LogUtil.SEPARATOR);
            sbM16m.append("updateColor musicVolumeState=" + this.musicVolumeState.get());
            Log.d("SystemUi--QuickSettings", sbM16m.toString());
        }
        updateSeekBarColor$default(this, z, false, colorType, 2);
        updateVolumeIconState(this.musicVolumeState.get(), true);
    }

    public void updateDisableShowVolumeDialog() {
        LogUtil.i$default(LogUtil.TAG_QS, this.tag, OpaqueKey$$ExternalSyntheticOutline0.m(this.isQsListening.get(), "updateDisableShowVolumeDialog: isQsListening="), null, 8);
        this.volumeController.disableShowVolumeDialog(this.isQsListening.get().booleanValue());
    }

    public void updateIconState(QSVolume.VolumeState volumeState, boolean z) {
        OplusQsVolumeIconView oplusQsVolumeIconView = this.volumeIconView;
        if (oplusQsVolumeIconView != null) {
            oplusQsVolumeIconView.updateIconState(volumeState, z);
        }
    }

    public final void updateSeekBarColor(boolean z, boolean z2, QSSpecialModeUpdateMonitor.ColorType colorType) {
        ((OplusQsBaseToggleSliderLayout) this.mView).updateColor(z, z2, colorType);
    }

    public final void updateVolumeIconState(QSVolume.VolumeState volumeState, boolean z) {
        volumeState.setDistanceFromBottom(this.distanceFromBottom);
        volumeState.setZenMuted(false);
        QSVolume.VolumeState volumeStateCopy$default = QSVolume.VolumeState.copy$default(volumeState, 0, 0, 0, 0, 0, false, false, 127, null);
        volumeStateCopy$default.setZenMuted(false);
        int i = this.distanceFromBottom;
        Integer num = this.seekBarVolumeLevel.get();
        boolean zenMuted = volumeStateCopy$default.getZenMuted();
        int progress = ((OplusQsBaseToggleSliderLayout) this.mView).getProgress();
        int route = volumeStateCopy$default.getRoute();
        StringBuilder sb = new StringBuilder("updateVolumeIconState: distanceFromBottom=");
        sb.append(i);
        sb.append(" seekBarVolumeLevel=");
        sb.append(num);
        sb.append(" zenMuted:");
        PromptIconState$$ExternalSyntheticOutline0.m(progress, " progress:", " route:", sb, zenMuted);
        sb.append(route);
        LogUtil.i$default(LogUtil.TAG_QS, this.tag, sb.toString(), null, 8);
        Handler handler = this.mainHandler;
        RunnableC22051 runnableC22051 = new RunnableC22051(0);
        runnableC22051.this$0 = this;
        runnableC22051.$state = volumeStateCopy$default;
        runnableC22051.$isUIModeChange = z;
        VarHandle.storeStoreFence();
        handler.post(runnableC22051);
    }
}
