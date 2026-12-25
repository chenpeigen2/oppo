package com.oplus.systemui.qs.slider;

import android.app.NotificationManager;
import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.databinding.ObservableField;
import com.android.systemui.R;
import com.android.systemui.plugins.VolumeDialogController;
import com.android.systemui.plugins.qs.NonNullObservableField;
import com.android.systemui.plugins.qs.QSVolume;
import com.android.systemui.util.SeparateModeHelper;
import com.oplus.systemui.qs.OplusNoDisturbListener;
import com.oplus.systemui.qs.base.temporarilyinfo.TemporarilyInfoManager;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.volume.manager.VolumeManager;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusQsVolumeController implements QSVolume {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQsVolumeController";
    private final NonNullObservableField<Boolean> a11yStreamShow;
    private final OplusQsVolumeController$bgHandler$1 bgHandler;
    private final Context context;
    public boolean hasDownEventSet;
    private NonNullObservableField<Boolean> isAllowedProgressUpdate;
    private final AudioManager mAudioManager;
    private final OplusQsVolumeController$mEnableVolumeDialogCallBack$1 mEnableVolumeDialogCallBack;
    private final VolumeDialogController.Callbacks mVolumeCallback;
    private final NonNullObservableField<String> musicStreamLabel;
    private final NonNullObservableField<Boolean> musicStreamZenMuted;
    private final NonNullObservableField<QSVolume.VolumeState> musicVolumeState;
    private final Lazy notificationManager$delegate;
    private AtomicInteger preparedSetVolumeLevel;
    private final NonNullObservableField<Boolean> ringModeChanged;
    private final Runnable setAllowedProgressUpdateRunnable;
    private final Runnable setDisAllowedProgressUpdateRunnable;
    public int simulateDirection;
    private final Lazy supportSuperVolume$delegate;
    private final VolumeDialogController volumeController;
    private final VolumeManager volumeManager;
    private final NonNullObservableField<Integer> volumeUnchange;
    private final Lazy volumeVolumeUnchangeCallback$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Factory {
        private final Looper bgLooper;
        private final Context mContext;
        private final VolumeDialogController volumeDialogController;
        private final VolumeManager volumeManager;

        public Factory(Context context, Looper looper, VolumeDialogController volumeDialogController, VolumeManager volumeManager) {
            this.mContext = context;
            this.bgLooper = looper;
            this.volumeDialogController = volumeDialogController;
            this.volumeManager = volumeManager;
        }

        public final QSVolume create() {
            return new OplusQsVolumeController(this.mContext, this.volumeDialogController, this.bgLooper, this.volumeManager);
        }

        public final Looper getBgLooper() {
            return this.bgLooper;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface VolumeCallbackAdapter extends VolumeDialogController.Callbacks {
        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        default void onAccessibilityModeChanged(Boolean bool) {
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        default void onCaptionComponentStateChanged(Boolean bool, Boolean bool2) {
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        default void onConfigurationChanged() {
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        default void onDismissRequested(int i) {
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        default void onLayoutDirectionChanged(int i) {
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        default void onScreenOff() {
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        default void onShowCsdWarning(int i, int i2) {
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        default void onShowRequested(int i, boolean z, int i2) {
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        default void onShowSafetyWarning(int i) {
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        default void onShowSilentHint() {
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        default void onShowVibrateHint() {
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        default void onStateChanged(VolumeDialogController.State state) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.slider.OplusQsVolumeController$updateHint$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusQsVolumeController this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    TemporarilyInfoManager.Companion.getInstance().show(this.this$0.context.getString(R.string.turn_off_do_not_disturb_and_adjust_the_volume), null, String.valueOf(R.string.turn_off_do_not_disturb_and_adjust_the_volume), new TemporarilyInfoManager.InfoShowStyle(QsColorUtil.getFooterTextColor(this.this$0.context), 11));
                    break;
                case 1:
                    this.this$0.isAllowedProgressUpdate().set(Boolean.TRUE);
                    break;
                default:
                    this.this$0.isAllowedProgressUpdate().set(Boolean.FALSE);
                    OplusSysUiSchedMgr.Companion.getInstance().schedForVolumeDialog(true);
                    break;
            }
        }
    }

    public static NotificationManager $r8$lambda$09x4K7qmauwkyaPOuCHLTpEVIzo(OplusQsVolumeController oplusQsVolumeController) {
        return (NotificationManager) oplusQsVolumeController.context.getSystemService(NotificationManager.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5, types: [com.oplus.systemui.qs.slider.OplusQsVolumeController$bgHandler$1] */
    public OplusQsVolumeController(Context context, VolumeDialogController volumeDialogController, final Looper looper, VolumeManager volumeManager) {
        this.context = context;
        this.volumeController = volumeDialogController;
        this.volumeManager = volumeManager;
        OplusQsVolumeController$$ExternalSyntheticLambda0 oplusQsVolumeController$$ExternalSyntheticLambda0 = new OplusQsVolumeController$$ExternalSyntheticLambda0(0);
        oplusQsVolumeController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.volumeVolumeUnchangeCallback$delegate = LazyKt__LazyJVMKt.lazy(oplusQsVolumeController$$ExternalSyntheticLambda0);
        this.mAudioManager = (AudioManager) context.getSystemService(AudioManager.class);
        int i = 1;
        OplusQsVolumeController$$ExternalSyntheticLambda0 oplusQsVolumeController$$ExternalSyntheticLambda02 = new OplusQsVolumeController$$ExternalSyntheticLambda0(i);
        oplusQsVolumeController$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.notificationManager$delegate = LazyKt__LazyJVMKt.lazy(oplusQsVolumeController$$ExternalSyntheticLambda02);
        this.bgHandler = new Handler(looper) { // from class: com.oplus.systemui.qs.slider.OplusQsVolumeController$bgHandler$1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                super.handleMessage(message);
                int i2 = message.what;
                OplusQsVolumeController oplusQsVolumeController = this;
                switch (i2) {
                    case 1001:
                        oplusQsVolumeController.setMusicVolumeLevelInternal(message.arg1);
                        break;
                    case 1002:
                        oplusQsVolumeController.setMusicVolumeLevelInternal(oplusQsVolumeController.preparedSetVolumeLevel.getAndSet(-1));
                        break;
                    case 1003:
                        oplusQsVolumeController.getMusicVolumeDataInternal();
                        break;
                }
            }
        };
        OplusQsVolumeController$mVolumeCallback$1 oplusQsVolumeController$mVolumeCallback$1 = new OplusQsVolumeController$mVolumeCallback$1();
        oplusQsVolumeController$mVolumeCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mVolumeCallback = oplusQsVolumeController$mVolumeCallback$1;
        this.mEnableVolumeDialogCallBack = new OplusQsVolumeController$mEnableVolumeDialogCallBack$1();
        this.supportSuperVolume$delegate = LazyKt__LazyJVMKt.lazy(new OplusQsVolumeController$$ExternalSyntheticLambda2());
        DefaultConstructorMarker defaultConstructorMarker = null;
        ObservableField[] observableFieldArr = null;
        boolean z = false;
        Function1 function1 = null;
        this.musicVolumeState = new NonNullObservableField<>(new QSVolume.VolumeState(0, 16, -1, -1, 0, false, false, 64, defaultConstructorMarker), observableFieldArr, z, function1, 14, null);
        this.volumeUnchange = new NonNullObservableField<>(-1, null, false, null, 14, null);
        Boolean bool = Boolean.FALSE;
        this.musicStreamZenMuted = new NonNullObservableField<>(bool, null, false, null, 14, null);
        Object[] objArr = null == true ? 1 : 0;
        Object[] objArr2 = null == true ? 1 : 0;
        this.musicStreamLabel = new NonNullObservableField<>("", objArr2, false, objArr, 14, defaultConstructorMarker);
        int i2 = 14;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        ObservableField[] observableFieldArr2 = null;
        boolean z2 = false;
        Function1 function12 = null;
        this.a11yStreamShow = new NonNullObservableField<>(bool, observableFieldArr2, z2, function12, i2, defaultConstructorMarker2);
        this.ringModeChanged = new NonNullObservableField<>(bool, observableFieldArr2, z2, function12, i2, defaultConstructorMarker2);
        this.isAllowedProgressUpdate = new NonNullObservableField<>(Boolean.TRUE, null, false, null, 14, defaultConstructorMarker);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.setAllowedProgressUpdateRunnable = anonymousClass1;
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(2);
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        this.setDisAllowedProgressUpdateRunnable = anonymousClass12;
        this.preparedSetVolumeLevel = new AtomicInteger(-1);
    }

    private final void getInitMusicVolumeData() {
        sendMessage(obtainMessage(1003));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void getMusicVolumeDataInternal() {
        /*
            r11 = this;
            java.lang.String r0 = "QuickSettings"
            java.lang.String r1 = "OplusQsVolumeController"
            java.lang.String r2 = "getMusicVolumeDataInternal begin"
            r3 = 0
            r4 = 8
            com.oplusos.systemui.common.util.LogUtil.i$default(r0, r1, r2, r3, r4)
            com.android.systemui.plugins.VolumeDialogController$StreamState r2 = new com.android.systemui.plugins.VolumeDialogController$StreamState
            r2.<init>()
            android.media.AudioManager r5 = r11.mAudioManager
            r6 = 0
            r7 = 3
            if (r5 == 0) goto L1c
            int r5 = r5.getLastAudibleStreamVolume(r7)
            goto L1d
        L1c:
            r5 = r6
        L1d:
            r2.level = r5
            android.media.AudioManager r5 = r11.mAudioManager
            if (r5 == 0) goto L28
            int r5 = r5.getStreamMinVolumeInt(r7)
            goto L29
        L28:
            r5 = r6
        L29:
            r2.levelMin = r5
            android.media.AudioManager r5 = r11.mAudioManager
            if (r5 == 0) goto L34
            int r5 = r5.getStreamMaxVolume(r7)
            goto L36
        L34:
            r5 = 16
        L36:
            r8 = 1
            int r5 = java.lang.Math.max(r8, r5)
            r2.levelMax = r5
            android.media.AudioManager r5 = r11.mAudioManager
            if (r5 == 0) goto L49
            boolean r5 = r5.isStreamMute(r7)
            if (r5 != r8) goto L49
            r5 = r8
            goto L4a
        L49:
            r5 = r6
        L4a:
            r2.muted = r5
            android.media.AudioManager r5 = r11.mAudioManager
            if (r5 == 0) goto L61
            com.oplus.systemui.qs.slider.OplusQsVolumeController$Companion r9 = com.oplus.systemui.qs.slider.OplusQsVolumeController.Companion
            r9.getClass()
            int r5 = r5.getDevicesForStream(r7)
            r9 = 536871920(0x200003f0, float:1.0843325E-19)
            r5 = r5 & r9
            if (r5 == 0) goto L61
            r5 = r8
            goto L62
        L61:
            r5 = r6
        L62:
            r2.routedToBluetooth = r5
            android.media.AudioManager r5 = r11.mAudioManager
            if (r5 == 0) goto L79
            com.oplus.systemui.qs.slider.OplusQsVolumeController$Companion r9 = com.oplus.systemui.qs.slider.OplusQsVolumeController.Companion
            r9.getClass()
            int r5 = r5.getDevicesForStream(r7)
            r9 = 67108876(0x400000c, float:1.504635E-36)
            r5 = r5 & r9
            if (r5 == 0) goto L79
            r5 = r8
            goto L7a
        L79:
            r5 = r6
        L7a:
            r2.routedToWired = r5
            com.android.systemui.plugins.VolumeDialogController$State r5 = new com.android.systemui.plugins.VolumeDialogController$State
            r5.<init>()
            android.content.Context r9 = r11.context
            android.content.ContentResolver r9 = r9.getContentResolver()
            java.lang.String r10 = "zen_mode"
            int r9 = android.provider.Settings.Global.getInt(r9, r10, r6)
            r5.zenMode = r9
            android.app.NotificationManager r9 = r11.getNotificationManager()
            if (r9 == 0) goto La6
            com.oplus.systemui.qs.slider.OplusQsVolumeController$Companion r10 = com.oplus.systemui.qs.slider.OplusQsVolumeController.Companion
            r10.getClass()
            android.app.NotificationManager$Policy r9 = r9.getConsolidatedNotificationPolicy()
            int r9 = r9.priorityCategories
            r9 = r9 & 64
            if (r9 != 0) goto La6
            r6 = r8
        La6:
            r5.disallowMedia = r6
            android.util.SparseArray<com.android.systemui.plugins.VolumeDialogController$StreamState> r6 = r5.states
            r6.put(r7, r2)
            com.android.systemui.plugins.VolumeDialogController$Callbacks r11 = r11.mVolumeCallback
            r11.onStateChanged(r5)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r2 = "getMusicVolumeDataInternal: state="
            r11.<init>(r2)
            r11.append(r5)
            java.lang.String r11 = r11.toString()
            com.oplusos.systemui.common.util.LogUtil.i$default(r0, r1, r11, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.slider.OplusQsVolumeController.getMusicVolumeDataInternal():void");
    }

    private final NotificationManager getNotificationManager() {
        return (NotificationManager) this.notificationManager$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getSupportSuperVolume() {
        return ((Boolean) this.supportSuperVolume$delegate.getValue()).booleanValue();
    }

    private final VolumeDialogController.VolumeUnchangedCallBack getVolumeVolumeUnchangeCallback() {
        return (VolumeDialogController.VolumeUnchangedCallBack) this.volumeVolumeUnchangeCallback$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setMusicVolumeLevelInternal(int i) {
        if (i < 0) {
            return;
        }
        if (hasMessages(1002)) {
            this.preparedSetVolumeLevel.set(i);
            return;
        }
        LogUtil.i$default(LogUtil.TAG_QS, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "setMusicVolumeLevelInternal: volumeLevel="), null, 8);
        sendMessageDelayed(obtainMessage(1002), 50L);
        this.volumeController.setActiveStream(3, false);
        this.volumeController.setStreamVolume(3, i, false);
    }

    @Override // com.android.systemui.plugins.qs.QSVolume
    public final void disableShowVolumeDialog(boolean z) {
        VolumeManager volumeManager = this.volumeManager;
        if (z) {
            volumeManager.addCallBack(VolumeManager.INTERCEPT_VOLUME_QS_TAG, this.mEnableVolumeDialogCallBack);
        } else {
            volumeManager.removeCallBack(VolumeManager.INTERCEPT_VOLUME_QS_TAG);
        }
    }

    @Override // com.android.systemui.plugins.qs.QSVolume
    public final void forceVolumeControlStream() {
        AudioManager audioManager = this.mAudioManager;
        if (audioManager != null) {
            audioManager.forceVolumeControlStream(-1);
        }
    }

    @Override // com.android.systemui.plugins.qs.QSVolume
    public NonNullObservableField<Boolean> getA11yStreamShow() {
        return this.a11yStreamShow;
    }

    @Override // com.android.systemui.plugins.qs.QSVolume
    public NonNullObservableField<String> getMusicStreamLabel() {
        return this.musicStreamLabel;
    }

    @Override // com.android.systemui.plugins.qs.QSVolume
    public NonNullObservableField<Boolean> getMusicStreamZenMuted() {
        return this.musicStreamZenMuted;
    }

    @Override // com.android.systemui.plugins.qs.QSVolume
    public int getMusicVolumeLevel() {
        return getMusicVolumeState().get().getLevel();
    }

    @Override // com.android.systemui.plugins.qs.QSVolume
    public NonNullObservableField<QSVolume.VolumeState> getMusicVolumeState() {
        return this.musicVolumeState;
    }

    @Override // com.android.systemui.plugins.qs.QSVolume
    public NonNullObservableField<Boolean> getRingModeChanged() {
        return this.ringModeChanged;
    }

    @Override // com.android.systemui.plugins.qs.QSVolume
    public NonNullObservableField<Integer> getVolumeUnchange() {
        return this.volumeUnchange;
    }

    @Override // com.android.systemui.plugins.qs.QSVolume
    public NonNullObservableField<Boolean> isAllowedProgressUpdate() {
        return this.isAllowedProgressUpdate;
    }

    @Override // com.android.systemui.plugins.qs.QSVolume
    public final void registerCallbacks() {
        this.volumeController.addCallback(this.mVolumeCallback, this.bgHandler);
        this.volumeController.addVolumeUnchangeCallback(getVolumeVolumeUnchangeCallback());
        getInitMusicVolumeData();
    }

    @Override // com.android.systemui.plugins.qs.QSVolume
    public void setAllowProgressUpdate(long j) {
        removeCallbacks(this.setAllowedProgressUpdateRunnable);
        removeCallbacks(this.setDisAllowedProgressUpdateRunnable);
        postDelayed(this.setAllowedProgressUpdateRunnable, j);
    }

    @Override // com.android.systemui.plugins.qs.QSVolume
    public void setAllowedProgressUpdate(NonNullObservableField<Boolean> nonNullObservableField) {
        this.isAllowedProgressUpdate = nonNullObservableField;
    }

    @Override // com.android.systemui.plugins.qs.QSVolume
    public void setDisAllowProgressUpdate(long j) {
        removeCallbacks(this.setAllowedProgressUpdateRunnable);
        removeCallbacks(this.setDisAllowedProgressUpdateRunnable);
        postDelayed(this.setDisAllowedProgressUpdateRunnable, j);
    }

    @Override // com.android.systemui.plugins.qs.QSVolume
    public void setMusicVolumeLevel(int i) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "sendSetMusicVolumeLevelMsg: volumeLevel="), null, 8);
        Message messageObtainMessage = obtainMessage(1001);
        messageObtainMessage.arg1 = i;
        sendMessageDelayed(messageObtainMessage, 0L);
    }

    @Override // com.android.systemui.plugins.qs.QSVolume
    public final void unregisterCallbacks() {
        this.volumeController.removeCallback(this.mVolumeCallback);
        this.volumeController.removeVolumeUnchangeCallback(getVolumeVolumeUnchangeCallback());
    }

    @Override // com.android.systemui.plugins.qs.QSVolume
    public final void updateHint() {
        NotificationManager notificationManager;
        if (OplusNoDisturbListener.Companion.getInstance().getZenModeTemp() != 1 || (notificationManager = getNotificationManager()) == null) {
            return;
        }
        Companion.getClass();
        if ((notificationManager.getConsolidatedNotificationPolicy().priorityCategories & 64) == 0) {
            Handler mainThreadHandler = this.context.getMainThreadHandler();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            mainThreadHandler.postDelayed(anonymousClass1, SeparateModeHelper.INSTANCE.getSeparateMode() ? 300L : 0L);
        }
    }
}
