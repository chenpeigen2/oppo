package com.android.systemui.media.controls.ui.viewmodel;

import android.icu.text.MeasureFormat;
import android.icu.util.Measure;
import android.icu.util.MeasureUnit;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.widget.AbsSeekBar;
import android.widget.SeekBar;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.core.view.GestureDetectorCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.media.controls.models.player.OplusMediaLyricData;
import com.android.systemui.media.controls.ui.controller.MediaControlPanel$$ExternalSyntheticLambda2;
import com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.concurrency.RepeatableExecutor;
import com.android.systemui.util.concurrency.RepeatableExecutorImpl;
import com.android.systemui.util.concurrency.RepeatableExecutorImpl$$ExternalSyntheticLambda0;
import com.android.wm.shell.transition.Transitions;
import com.coui.appcompat.seekbar.core.COUISeekBarCore;
import com.oplus.systemui.qs.media.OplusMediaViewPagerAdapter;
import com.oplus.zoom.common.zoomparameter.SmallScreenZoomParameter;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import com.oplusos.systemui.qs.util.QsStatisticUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SeekBarViewModel {
    private Progress _data = new Progress(false, false, false, false, (Integer) null, 0, false, false, (OplusMediaLyricData) null, 896);
    private final MutableLiveData _progress;
    private AllowedProgressUpdateListener allowedProgressUpdateListener;
    private final RepeatableExecutor bgExecutor;
    private SeekBarViewModel$callback$1 callback;
    private Runnable cancel;
    private ContentDescriptionListener contentDescriptionListener;
    private MediaController controller;
    private EnabledChangeListener enabledChangeListener;
    private final FalsingManager falsingManager;
    private MotionEvent firstMotionEvent;
    private final Handler handler;
    public boolean interceptUpdateWhenTrack;
    public boolean isAllowedProgressUpdate;
    public boolean isEnableTouch;
    public boolean isFalseSeek;
    private MotionEvent lastMotionEvent;
    public boolean listening;
    public Function0 logSeek;
    public boolean panoramicAodState;
    private PlaybackState playbackState;
    public boolean screenState;
    public boolean scrubbing;
    private ScrubbingChangeListener scrubbingChangeListener;
    private final Runnable setAllowedProgressUpdateRunnable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface AllowedProgressUpdateListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class COUISeekBarChangeListener implements COUISeekBarCore.OnSeekBarChangeListener {
        private final FalsingManager falsingManager;
        private final SeekBarViewModel viewModel;

        public COUISeekBarChangeListener(SeekBarViewModel seekBarViewModel, FalsingManager falsingManager) {
            this.viewModel = seekBarViewModel;
            this.falsingManager = falsingManager;
        }

        public final FalsingManager getFalsingManager() {
            return this.falsingManager;
        }

        public final SeekBarViewModel getViewModel() {
            return this.viewModel;
        }

        @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore.OnSeekBarChangeListener
        public void onProgressChanged(COUISeekBarCore cOUISeekBarCore, int i, boolean z) {
            if (z) {
                this.viewModel.onSeekProgress(i, z);
            }
        }

        @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore.OnSeekBarChangeListener
        public void onStartTrackingTouch(COUISeekBarCore cOUISeekBarCore) {
            OplusNotificationLogger.logMediaPanel("SeekBarViewModel", "COUISeekBarChangeListener onStartTrackingTouch");
            this.viewModel.onSeekStarting();
        }

        @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore.OnSeekBarChangeListener
        public void onStopTrackingTouch(COUISeekBarCore cOUISeekBarCore) {
            if (!SeekBarViewModel.access$isValidSeekbarGrab(this.viewModel) || this.falsingManager.isFalseTouch(18)) {
                OplusNotificationLogger.logMediaPanel("SeekBarViewModel", "COUISeekBarChangeListener onStopTrackingTouch onSeekFalse");
                this.viewModel.onSeekFalse();
            }
            OplusNotificationLogger.logMediaPanel("SeekBarViewModel", "COUISeekBarChangeListener onStopTrackingTouch onSeek position=" + cOUISeekBarCore.getProgress());
            this.viewModel.onSeek((long) cOUISeekBarCore.getProgress());
            QsStatisticUtil.collectMediaPanelActionClick(cOUISeekBarCore.getContext(), "12");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface ContentDescriptionListener {
        void onContentDescriptionChanged(CharSequence charSequence, CharSequence charSequence2);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface EnabledChangeListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Factory {
        private final RepeatableExecutor bgExecutor;
        private final FalsingManager falsingManager;

        public Factory(RepeatableExecutor repeatableExecutor, FalsingManager falsingManager) {
            this.bgExecutor = repeatableExecutor;
            this.falsingManager = falsingManager;
        }

        public final SeekBarViewModel create() {
            return new SeekBarViewModel(this.bgExecutor, this.falsingManager);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface ScrubbingChangeListener {
        void onScrubbingChanged(boolean z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class SeekBarChangeListener implements SeekBar.OnSeekBarChangeListener {
        private final FalsingManager falsingManager;
        private final SeekBarViewModel viewModel;

        public SeekBarChangeListener(SeekBarViewModel seekBarViewModel, FalsingManager falsingManager) {
            this.viewModel = seekBarViewModel;
            this.falsingManager = falsingManager;
        }

        public final FalsingManager getFalsingManager() {
            return this.falsingManager;
        }

        public final SeekBarViewModel getViewModel() {
            return this.viewModel;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (z) {
                this.viewModel.onSeekProgress(i, z);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            SeekBarViewModel.access$setDisAllowProgressUpdate(this.viewModel);
            this.viewModel.onSeekStarting();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            if (!SeekBarViewModel.access$isValidSeekbarGrab(this.viewModel) || this.falsingManager.isFalseTouch(18)) {
                this.viewModel.onSeekFalse();
            }
            this.viewModel.onSeek(seekBar.getProgress());
            SeekBarViewModel.access$setAllowProgressUpdate(this.viewModel);
            QsStatisticUtil.collectMediaPanelActionClick(seekBar.getContext(), "12");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class SeekBarTouchListener implements View.OnTouchListener, GestureDetector.OnGestureListener {
        private final AbsSeekBar bar;
        private final GestureDetectorCompat detector;
        public final int flingVelocity;
        public boolean shouldGoToSeekBar;
        private final SeekBarViewModel viewModel;

        public SeekBarTouchListener(SeekBarViewModel seekBarViewModel, AbsSeekBar absSeekBar) {
            this.viewModel = seekBarViewModel;
            this.bar = absSeekBar;
            this.detector = new GestureDetectorCompat(absSeekBar.getContext(), this);
            this.flingVelocity = ViewConfiguration.get(absSeekBar.getContext()).getScaledMinimumFlingVelocity() * 10;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            ViewParent parent;
            if (this.viewModel.isEnableTouch) {
                return true;
            }
            int paddingLeft = this.bar.getPaddingLeft();
            int paddingRight = this.bar.getPaddingRight();
            int progress = this.bar.getProgress();
            int max = this.bar.getMax() - this.bar.getMin();
            double min = max > 0 ? (progress - this.bar.getMin()) / max : 0.0d;
            int width = (this.bar.getWidth() - paddingLeft) - paddingRight;
            double d = this.bar.isLayoutRtl() ? ((1.0d - min) * width) + paddingLeft : (width * min) + paddingLeft;
            long height = this.bar.getHeight() / 2;
            int iRound = (int) (Math.round(d) - height);
            int iRound2 = (int) (Math.round(d) + height);
            int iRound3 = Math.round(motionEvent.getX());
            boolean z = iRound3 >= iRound && iRound3 <= iRound2;
            this.shouldGoToSeekBar = z;
            if (z && (parent = this.bar.getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            this.viewModel.setFirstMotionEvent(motionEvent.copy());
            return this.shouldGoToSeekBar;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (Math.abs(f) > this.flingVelocity || Math.abs(f2) > this.flingVelocity) {
                this.viewModel.onSeekFalse();
            }
            return this.shouldGoToSeekBar;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            return this.shouldGoToSeekBar;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onShowPress(MotionEvent motionEvent) {
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            this.shouldGoToSeekBar = true;
            return true;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (!Intrinsics.areEqual(view, this.bar)) {
                return false;
            }
            if (this.viewModel.isEnableTouch) {
                return true;
            }
            this.detector.mDetector.onTouchEvent(motionEvent);
            this.viewModel.setLastMotionEvent(motionEvent.copy());
            return !this.shouldGoToSeekBar;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel$checkIfPollingNeeded$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ RepeatableExecutorImpl$$ExternalSyntheticLambda0 $cancelPolling;
        public /* synthetic */ int $traceCookie;

        @Override // java.lang.Runnable
        public final void run() {
            this.$cancelPolling.run();
            Trace.endAsyncSection("SeekBarPollingPosition", this.$traceCookie);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel$onDestroy$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC14541 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ SeekBarViewModel this$0;

        public /* synthetic */ RunnableC14541(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.setController(null);
                    this.this$0.playbackState = null;
                    Runnable runnable = this.this$0.cancel;
                    if (runnable != null) {
                        runnable.run();
                    }
                    this.this$0.cancel = null;
                    this.this$0.scrubbingChangeListener = null;
                    this.this$0.enabledChangeListener = null;
                    this.this$0.allowedProgressUpdateListener = null;
                    this.this$0.handler.removeCallbacksAndMessages(null);
                    break;
                case 1:
                    this.this$0.checkPlaybackPosition();
                    break;
                case 2:
                    this.this$0.setController(null);
                    this.this$0.playbackState = null;
                    Runnable runnable2 = this.this$0.cancel;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    this.this$0.cancel = null;
                    OplusNotificationLogger.logMediaPanel("SeekBarViewModel", "clearController _data=" + this.this$0._data);
                    SeekBarViewModel seekBarViewModel = this.this$0;
                    seekBarViewModel.set_data(Progress.copy$default(seekBarViewModel._data, false, false, false, false, null, 0, false, false, false, null, Transitions.TRANSIT_END_RECENTS_TRANSITION));
                    break;
                case 3:
                    SeekBarViewModel seekBarViewModel2 = this.this$0;
                    if (seekBarViewModel2.scrubbing) {
                        seekBarViewModel2.isFalseSeek = true;
                        break;
                    }
                    break;
                case 4:
                    this.this$0.setScrubbing(true);
                    this.this$0.isFalseSeek = false;
                    break;
                default:
                    this.this$0.setAllowedProgressUpdate(true);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel$onSeekProgress$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public final class RunnableC14551 implements Runnable {
        public /* synthetic */ boolean $fromUser;
        public /* synthetic */ long $position;
        public /* synthetic */ SeekBarViewModel this$0;

        @Override // java.lang.Runnable
        public final void run() {
            SeekBarViewModel seekBarViewModel = this.this$0;
            if (seekBarViewModel.scrubbing) {
                seekBarViewModel.set_data(Progress.copy$default(seekBarViewModel._data, false, false, false, false, Integer.valueOf((int) this.$position), 0, false, this.$fromUser, false, null, 879));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r12v2, types: [com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel$callback$1] */
    public SeekBarViewModel(RepeatableExecutor repeatableExecutor, FalsingManager falsingManager) {
        this.bgExecutor = repeatableExecutor;
        this.falsingManager = falsingManager;
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.postValue(this._data);
        this._progress = mutableLiveData;
        this.callback = new MediaController.Callback() { // from class: com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel$callback$1
            @Override // android.media.session.MediaController.Callback
            public final void onMetadataChanged(MediaMetadata mediaMetadata) {
                PlaybackState playbackState;
                if (this.this$0.playbackState == null) {
                    SeekBarViewModel seekBarViewModel = this.this$0;
                    MediaController mediaController = seekBarViewModel.controller;
                    seekBarViewModel.playbackState = mediaController != null ? mediaController.getPlaybackState() : null;
                }
                Pair enabledStateAndDuration = this.this$0.getEnabledStateAndDuration(mediaMetadata);
                boolean zBooleanValue = ((Boolean) enabledStateAndDuration.component1()).booleanValue();
                int iIntValue = ((Number) enabledStateAndDuration.component2()).intValue();
                if (this.this$0._data.getDuration() != iIntValue) {
                    MediaController mediaController2 = this.this$0.controller;
                    if (mediaController2 != null && (playbackState = mediaController2.getPlaybackState()) != null) {
                        this.this$0.playbackState = playbackState;
                    }
                    PlaybackState playbackState2 = this.this$0.playbackState;
                    int iAccess$computePosition = playbackState2 != null ? (int) SeekBarViewModelKt.access$computePosition(playbackState2, iIntValue) : 0;
                    OplusNotificationLogger.logMediaPanel("SeekBarViewModel", "onMetadataChanged _data=" + this.this$0._data + " playbackState null=" + (this.this$0.playbackState == null) + " position=" + iAccess$computePosition);
                    SeekBarViewModel seekBarViewModel2 = this.this$0;
                    seekBarViewModel2.set_data(SeekBarViewModel.Progress.copy$default(seekBarViewModel2._data, zBooleanValue, false, false, false, Integer.valueOf(iAccess$computePosition), iIntValue, false, false, false, null, 974));
                }
            }

            @Override // android.media.session.MediaController.Callback
            public final void onPlaybackStateChanged(PlaybackState playbackState) {
                this.this$0.playbackState = playbackState;
                if (this.this$0.playbackState != null) {
                    Integer num = 0;
                    if (!num.equals(this.this$0.playbackState)) {
                        this.this$0.checkIfPollingNeeded(true);
                        return;
                    }
                }
                this.this$0.clearController();
            }

            @Override // android.media.session.MediaController.Callback
            public final void onSessionDestroyed() {
                this.this$0.clearController();
            }
        };
        this.listening = true;
        this.screenState = ((WakefulnessLifecycle) Dependency.sDependency.getDependencyInner(WakefulnessLifecycle.class)).getWakefulness() == 2;
        this.handler = new Handler(Looper.getMainLooper());
        this.isAllowedProgressUpdate = true;
        RunnableC14541 runnableC14541 = new RunnableC14541(5);
        runnableC14541.this$0 = this;
        VarHandle.storeStoreFence();
        this.setAllowedProgressUpdateRunnable = runnableC14541;
    }

    public static final CharSequence access$formatTimeContentDescription(SeekBarViewModel seekBarViewModel, int i) {
        long j = i / 1000;
        long j2 = j >= 3600 ? j / 3600 : 0L;
        long j3 = j - (3600 * j2);
        long j4 = j3 >= 60 ? j3 / 60 : 0L;
        long j5 = j3 - (60 * j4);
        ArrayList arrayList = new ArrayList();
        if (j2 > 0) {
            arrayList.add(new Measure(Long.valueOf(j2), MeasureUnit.HOUR));
        }
        if (j4 > 0) {
            arrayList.add(new Measure(Long.valueOf(j4), MeasureUnit.MINUTE));
        }
        arrayList.add(new Measure(Long.valueOf(j5), MeasureUnit.SECOND));
        MeasureFormat measureFormat = MeasureFormat.getInstance(Locale.getDefault(), MeasureFormat.FormatWidth.WIDE);
        Measure[] measureArr = (Measure[]) arrayList.toArray(new Measure[0]);
        return measureFormat.formatMeasures((Measure[]) Arrays.copyOf(measureArr, measureArr.length));
    }

    public static final boolean access$isValidSeekbarGrab(SeekBarViewModel seekBarViewModel) {
        MotionEvent motionEvent = seekBarViewModel.firstMotionEvent;
        if (motionEvent == null || seekBarViewModel.lastMotionEvent == null) {
            return true;
        }
        float x = motionEvent.getX();
        MotionEvent motionEvent2 = seekBarViewModel.lastMotionEvent;
        motionEvent2.getClass();
        float fAbs = Math.abs(x - motionEvent2.getX());
        MotionEvent motionEvent3 = seekBarViewModel.firstMotionEvent;
        motionEvent3.getClass();
        float y = motionEvent3.getY();
        MotionEvent motionEvent4 = seekBarViewModel.lastMotionEvent;
        motionEvent4.getClass();
        return fAbs >= Math.abs(y - motionEvent4.getY());
    }

    public static final void access$setAllowProgressUpdate(SeekBarViewModel seekBarViewModel) {
        if (seekBarViewModel.interceptUpdateWhenTrack) {
            seekBarViewModel.handler.removeCallbacks(seekBarViewModel.setAllowedProgressUpdateRunnable);
            seekBarViewModel.handler.postDelayed(seekBarViewModel.setAllowedProgressUpdateRunnable, 500L);
        }
    }

    public static final void access$setDisAllowProgressUpdate(SeekBarViewModel seekBarViewModel) {
        if (seekBarViewModel.interceptUpdateWhenTrack) {
            seekBarViewModel.handler.removeCallbacks(seekBarViewModel.setAllowedProgressUpdateRunnable);
            seekBarViewModel.setAllowedProgressUpdate(false);
        }
    }

    public static /* synthetic */ void getFirstMotionEvent$annotations() {
    }

    public static /* synthetic */ void getLastMotionEvent$annotations() {
    }

    private final COUISeekBarCore.OnSeekBarChangeListener getSeekBarChangeListener() {
        return new COUISeekBarChangeListener(this, this.falsingManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setController(MediaController mediaController) {
        MediaController mediaController2 = this.controller;
        if (Intrinsics.areEqual(mediaController2 != null ? mediaController2.getSessionToken() : null, mediaController != null ? mediaController.getSessionToken() : null)) {
            return;
        }
        MediaController mediaController3 = this.controller;
        if (mediaController3 != null) {
            mediaController3.unregisterCallback(this.callback);
        }
        if (mediaController != null) {
            mediaController.registerCallback(this.callback);
        }
        this.controller = mediaController;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setScrubbing(boolean z) {
        if (this.scrubbing != z) {
            this.scrubbing = z;
            checkIfPollingNeeded(true);
            ScrubbingChangeListener scrubbingChangeListener = this.scrubbingChangeListener;
            if (scrubbingChangeListener != null) {
                scrubbingChangeListener.onScrubbingChanged(z);
            }
            OplusNotificationLogger.logMediaPanel("SeekBarViewModel", "scrubbing _data=" + this._data);
            set_data(Progress.copy$default(this._data, false, false, false, z, null, 0, false, false, false, null, 1015));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void set_data(Progress progress) {
        EnabledChangeListener enabledChangeListener;
        boolean z = progress.getEnabled() != this._data.getEnabled();
        this._data = progress;
        if (z && (enabledChangeListener = this.enabledChangeListener) != null) {
            ((MediaControlPanel$$ExternalSyntheticLambda2) enabledChangeListener).f$0.setIsSeekBarEnabled(progress.getEnabled());
        }
        this._progress.postValue(progress);
        RepeatableExecutor repeatableExecutor = this.bgExecutor;
        SeekBarViewModel$_data$1 seekBarViewModel$_data$1 = new SeekBarViewModel$_data$1();
        seekBarViewModel$_data$1.this$0 = this;
        seekBarViewModel$_data$1.$value = progress;
        VarHandle.storeStoreFence();
        ((RepeatableExecutorImpl) repeatableExecutor).execute(seekBarViewModel$_data$1);
    }

    public final void attachTouchHandlers(SeekBar seekBar) {
        seekBar.setOnSeekBarChangeListener(getSeekBarListener());
        seekBar.setOnTouchListener(new SeekBarTouchListener(this, seekBar));
    }

    public final void attachTouchSeekBarHandlers(COUISeekBarCore cOUISeekBarCore) {
        cOUISeekBarCore.setOnSeekBarChangeListener(getSeekBarChangeListener());
    }

    public final void checkIfPollingNeeded(boolean z) {
        PlaybackState playbackState;
        int i = 1;
        boolean z2 = this.isAllowedProgressUpdate && ((this.listening && this.screenState) || this.panoramicAodState) && !this.scrubbing && (playbackState = this.playbackState) != null && (playbackState.getState() == 3 || playbackState.getState() == 4 || playbackState.getState() == 5);
        MediaController mediaController = this.controller;
        MediaSession.Token sessionToken = mediaController != null ? mediaController.getSessionToken() : null;
        int iHashCode = sessionToken != null ? sessionToken.hashCode() : 0;
        OplusMediaLyricData lyricData = this._data.getLyricData();
        boolean zIsEnabled = lyricData != null ? lyricData.isEnabled(4) : false;
        if (!z2) {
            if (z) {
                checkPlaybackPosition();
                Runnable runnable = this.cancel;
                if (runnable != null) {
                    runnable.run();
                }
                this.cancel = null;
                return;
            }
            return;
        }
        long j = (!this.panoramicAodState || zIsEnabled) ? 500L : 5000L;
        if (SeekBarViewModelKt.mOldUpdateTime != j) {
            Runnable runnable2 = this.cancel;
            if (runnable2 != null) {
                runnable2.run();
            }
            this.cancel = null;
        }
        SeekBarViewModelKt.mOldUpdateTime = j;
        if (this.cancel == null) {
            Trace.beginAsyncSection("SeekBarPollingPosition", iHashCode);
            RepeatableExecutor repeatableExecutor = this.bgExecutor;
            RunnableC14541 runnableC14541 = new RunnableC14541(i);
            runnableC14541.this$0 = this;
            VarHandle.storeStoreFence();
            repeatableExecutor.getClass();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            RepeatableExecutorImpl repeatableExecutorImpl = (RepeatableExecutorImpl) repeatableExecutor;
            RepeatableExecutorImpl.ExecutionToken executionToken = new RepeatableExecutorImpl.ExecutionToken();
            executionToken.this$0 = repeatableExecutorImpl;
            Object obj = new Object();
            executionToken.mLock = obj;
            executionToken.mCommand = runnableC14541;
            executionToken.mDelay = j;
            executionToken.mUnit = timeUnit;
            VarHandle.storeStoreFence();
            synchronized (obj) {
                executionToken.mCancel = ((ExecutorImpl) repeatableExecutorImpl.mExecutor).executeDelayed(executionToken, 0L, timeUnit);
            }
            RepeatableExecutorImpl$$ExternalSyntheticLambda0 repeatableExecutorImpl$$ExternalSyntheticLambda0 = new RepeatableExecutorImpl$$ExternalSyntheticLambda0();
            repeatableExecutorImpl$$ExternalSyntheticLambda0.f$0 = executionToken;
            VarHandle.storeStoreFence();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$cancelPolling = repeatableExecutorImpl$$ExternalSyntheticLambda0;
            anonymousClass1.$traceCookie = iHashCode;
            VarHandle.storeStoreFence();
            this.cancel = anonymousClass1;
        }
    }

    public final void checkPlaybackPosition() {
        int duration = this._data.getDuration();
        PlaybackState playbackState = this.playbackState;
        Integer numValueOf = playbackState != null ? Integer.valueOf((int) SeekBarViewModelKt.access$computePosition(playbackState, duration)) : null;
        if (numValueOf == null || Intrinsics.areEqual(this._data.getElapsedTime(), numValueOf)) {
            return;
        }
        set_data(Progress.copy$default(this._data, false, false, false, false, numValueOf, 0, false, false, false, null, 1007));
    }

    public final void clearController() {
        RepeatableExecutor repeatableExecutor = this.bgExecutor;
        RunnableC14541 runnableC14541 = new RunnableC14541(2);
        runnableC14541.this$0 = this;
        VarHandle.storeStoreFence();
        ((RepeatableExecutorImpl) repeatableExecutor).execute(runnableC14541);
    }

    public final Pair getEnabledStateAndDuration(MediaMetadata mediaMetadata) {
        boolean z = false;
        int i = mediaMetadata != null ? (int) mediaMetadata.getLong("android.media.metadata.DURATION") : 0;
        PlaybackState playbackState = this.playbackState;
        if (playbackState != null && ((playbackState == null || playbackState.getState() != 0) && i > 0)) {
            z = true;
        }
        return new Pair(Boolean.valueOf(z), Integer.valueOf(i));
    }

    public final MotionEvent getFirstMotionEvent() {
        return this.firstMotionEvent;
    }

    public final boolean getInterceptUpdateWhenTrack() {
        return this.interceptUpdateWhenTrack;
    }

    public final MotionEvent getLastMotionEvent() {
        return this.lastMotionEvent;
    }

    public final boolean getListening() {
        return this.listening;
    }

    public final Function0 getLogSeek() {
        Function0 function0 = this.logSeek;
        if (function0 != null) {
            return function0;
        }
        return null;
    }

    public final boolean getPanoramicAodState() {
        return this.panoramicAodState;
    }

    public final LiveData getProgress() {
        return this._progress;
    }

    public final boolean getScreenState() {
        return this.screenState;
    }

    public final SeekBar.OnSeekBarChangeListener getSeekBarListener() {
        return new SeekBarChangeListener(this, this.falsingManager);
    }

    public final void onDestroy() {
        RepeatableExecutor repeatableExecutor = this.bgExecutor;
        RunnableC14541 runnableC14541 = new RunnableC14541(0);
        runnableC14541.this$0 = this;
        VarHandle.storeStoreFence();
        ((RepeatableExecutorImpl) repeatableExecutor).execute(runnableC14541);
    }

    public final void onSeek(long j) {
        MediaController.TransportControls transportControls;
        if (!this.isFalseSeek && this.logSeek != null) {
            getLogSeek().invoke();
        }
        MediaController mediaController = this.controller;
        if (mediaController != null && (transportControls = mediaController.getTransportControls()) != null) {
            transportControls.seekTo(j);
        }
        OplusNotificationLogger.logMediaPanel("SeekBarViewModel", "seekTo position:" + j + " _data=" + this._data);
        set_data(Progress.copy$default(this._data, false, false, false, false, Integer.valueOf((int) j), 0, false, false, false, null, 879));
        this.playbackState = null;
        setScrubbing(false);
    }

    public final void onSeekFalse() {
        RepeatableExecutor repeatableExecutor = this.bgExecutor;
        RunnableC14541 runnableC14541 = new RunnableC14541(3);
        runnableC14541.this$0 = this;
        VarHandle.storeStoreFence();
        ((RepeatableExecutorImpl) repeatableExecutor).execute(runnableC14541);
    }

    public final void onSeekProgress(long j, boolean z) {
        RepeatableExecutor repeatableExecutor = this.bgExecutor;
        RunnableC14551 runnableC14551 = new RunnableC14551();
        runnableC14551.this$0 = this;
        runnableC14551.$position = j;
        runnableC14551.$fromUser = z;
        VarHandle.storeStoreFence();
        ((RepeatableExecutorImpl) repeatableExecutor).execute(runnableC14551);
    }

    public final void onSeekStarting() {
        RepeatableExecutor repeatableExecutor = this.bgExecutor;
        RunnableC14541 runnableC14541 = new RunnableC14541(4);
        runnableC14541.this$0 = this;
        VarHandle.storeStoreFence();
        ((RepeatableExecutorImpl) repeatableExecutor).execute(runnableC14541);
    }

    public final void removeContentDescriptionListener(ContentDescriptionListener contentDescriptionListener) {
        if (Intrinsics.areEqual(contentDescriptionListener, this.contentDescriptionListener)) {
            this.contentDescriptionListener = null;
        }
    }

    public final void removeEnabledChangeListener(EnabledChangeListener enabledChangeListener) {
        if (Intrinsics.areEqual(enabledChangeListener, this.enabledChangeListener)) {
            this.enabledChangeListener = null;
        }
    }

    public final void removeScrubbingChangeListener(ScrubbingChangeListener scrubbingChangeListener) {
        if (Intrinsics.areEqual(scrubbingChangeListener, this.scrubbingChangeListener)) {
            this.scrubbingChangeListener = null;
        }
    }

    public final void setAllowedProgressUpdate(boolean z) {
        if (this.isAllowedProgressUpdate != z) {
            this.isAllowedProgressUpdate = z;
            checkIfPollingNeeded(true);
            AllowedProgressUpdateListener allowedProgressUpdateListener = this.allowedProgressUpdateListener;
            if (allowedProgressUpdateListener != null) {
                OplusMediaViewPagerAdapter.OplusMediaViewHolder oplusMediaViewHolder = ((OplusMediaViewPagerAdapter.AnonymousClass1) allowedProgressUpdateListener).$holder;
                if (z && oplusMediaViewHolder.getMPendingProgress()) {
                    oplusMediaViewHolder.bindMediaProgress();
                }
            }
        }
    }

    public final void setAllowedProgressUpdateListener(AllowedProgressUpdateListener allowedProgressUpdateListener) {
        this.allowedProgressUpdateListener = allowedProgressUpdateListener;
    }

    public final void setContentDescriptionListener(ContentDescriptionListener contentDescriptionListener) {
        this.contentDescriptionListener = contentDescriptionListener;
    }

    public final void setEnabledChangeListener(EnabledChangeListener enabledChangeListener) {
        this.enabledChangeListener = enabledChangeListener;
    }

    public final void setFirstMotionEvent(MotionEvent motionEvent) {
        this.firstMotionEvent = motionEvent;
    }

    public final void setInterceptUpdateWhenTrack(boolean z) {
        this.interceptUpdateWhenTrack = z;
    }

    public final void setIsEnableTouch(boolean z) {
        this.isEnableTouch = z;
    }

    public final void setLastMotionEvent(MotionEvent motionEvent) {
        this.lastMotionEvent = motionEvent;
    }

    public final void setListening(boolean z) {
        RepeatableExecutor repeatableExecutor = this.bgExecutor;
        SeekBarViewModel$listening$1 seekBarViewModel$listening$1 = new SeekBarViewModel$listening$1(0);
        seekBarViewModel$listening$1.this$0 = this;
        seekBarViewModel$listening$1.$value = z;
        VarHandle.storeStoreFence();
        ((RepeatableExecutorImpl) repeatableExecutor).execute(seekBarViewModel$listening$1);
    }

    public final void setLogSeek(Function0 function0) {
        this.logSeek = function0;
    }

    public final void setPanoramicAodState(boolean z) {
        RepeatableExecutor repeatableExecutor = this.bgExecutor;
        SeekBarViewModel$listening$1 seekBarViewModel$listening$1 = new SeekBarViewModel$listening$1(1);
        seekBarViewModel$listening$1.this$0 = this;
        seekBarViewModel$listening$1.$value = z;
        VarHandle.storeStoreFence();
        ((RepeatableExecutorImpl) repeatableExecutor).execute(seekBarViewModel$listening$1);
    }

    public final void setScreenState(boolean z) {
        RepeatableExecutor repeatableExecutor = this.bgExecutor;
        SeekBarViewModel$listening$1 seekBarViewModel$listening$1 = new SeekBarViewModel$listening$1(2);
        seekBarViewModel$listening$1.this$0 = this;
        seekBarViewModel$listening$1.$value = z;
        VarHandle.storeStoreFence();
        ((RepeatableExecutorImpl) repeatableExecutor).execute(seekBarViewModel$listening$1);
    }

    public final void setScrubbingChangeListener(ScrubbingChangeListener scrubbingChangeListener) {
        this.scrubbingChangeListener = scrubbingChangeListener;
    }

    public final void updateController(MediaController mediaController, OplusMediaLyricData oplusMediaLyricData) {
        setController(mediaController);
        MediaController mediaController2 = this.controller;
        this.playbackState = mediaController2 != null ? mediaController2.getPlaybackState() : null;
        MediaController mediaController3 = this.controller;
        Pair enabledStateAndDuration = getEnabledStateAndDuration(mediaController3 != null ? mediaController3.getMetadata() : null);
        boolean zBooleanValue = ((Boolean) enabledStateAndDuration.component1()).booleanValue();
        int iIntValue = ((Number) enabledStateAndDuration.component2()).intValue();
        PlaybackState playbackState = this.playbackState;
        boolean z = ((playbackState != null ? playbackState.getActions() : 0L) & 256) != 0;
        PlaybackState playbackState2 = this.playbackState;
        Integer numValueOf = playbackState2 != null ? Integer.valueOf((int) playbackState2.getPosition()) : null;
        PlaybackState playbackState3 = this.playbackState;
        boolean zIsPlayingState = NotificationMediaManager.isPlayingState(playbackState3 != null ? playbackState3.getState() : 0);
        boolean z2 = this.scrubbing;
        if (z2 || !this.isAllowedProgressUpdate) {
            set_data(Progress.copy$default(this._data, zBooleanValue, z, zIsPlayingState, z2, null, iIntValue, this.listening, false, this.panoramicAodState, oplusMediaLyricData, SmallScreenZoomParameter.SMALL_PORT_SCREEN_PORT_APP_ZOOM_BOTTOM_OFFSET_DP));
        } else {
            set_data(new Progress(zBooleanValue, z, zIsPlayingState, z2, numValueOf, iIntValue, this.listening, this.panoramicAodState, oplusMediaLyricData, 128));
        }
        checkIfPollingNeeded(false);
    }

    public final void updateStaticProgress(double d) {
        set_data(new Progress(true, false, false, false, Integer.valueOf((int) (d * 100.0d)), 100, false, false, (OplusMediaLyricData) null, 768));
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Progress {
        public final int duration;
        private final Integer elapsedTime;
        public final boolean enabled;
        public final boolean isPanoramicAod;
        public final boolean isShowThumb;
        public final boolean listening;
        private OplusMediaLyricData lyricData;
        public final boolean playing;
        public final boolean scrubbing;
        public final boolean seekAvailable;

        public /* synthetic */ Progress(boolean z, boolean z2, boolean z3, boolean z4, Integer num, int i, boolean z5, boolean z6, OplusMediaLyricData oplusMediaLyricData, int i2) {
            this(z, z2, z3, z4, num, i, z5, false, (i2 & 256) != 0 ? false : z6, (i2 & 512) != 0 ? null : oplusMediaLyricData);
        }

        public static /* synthetic */ Progress copy$default(Progress progress, boolean z, boolean z2, boolean z3, boolean z4, Integer num, int i, boolean z5, boolean z6, boolean z7, OplusMediaLyricData oplusMediaLyricData, int i2) {
            if ((i2 & 1) != 0) {
                z = progress.enabled;
            }
            boolean z8 = z;
            if ((i2 & 2) != 0) {
                z2 = progress.seekAvailable;
            }
            boolean z9 = z2;
            if ((i2 & 4) != 0) {
                z3 = progress.playing;
            }
            boolean z10 = z3;
            if ((i2 & 8) != 0) {
                z4 = progress.scrubbing;
            }
            return progress.copy(z8, z9, z10, z4, (i2 & 16) != 0 ? progress.elapsedTime : num, (i2 & 32) != 0 ? progress.duration : i, (i2 & 64) != 0 ? progress.listening : z5, (i2 & 128) != 0 ? progress.isShowThumb : z6, (i2 & 256) != 0 ? progress.isPanoramicAod : z7, (i2 & 512) != 0 ? progress.lyricData : oplusMediaLyricData);
        }

        public final OplusMediaLyricData component10() {
            return this.lyricData;
        }

        public final Integer component5() {
            return this.elapsedTime;
        }

        public final Progress copy(boolean z, boolean z2, boolean z3, boolean z4, Integer num, int i, boolean z5, boolean z6, boolean z7, OplusMediaLyricData oplusMediaLyricData) {
            return new Progress(z, z2, z3, z4, num, i, z5, z6, z7, oplusMediaLyricData);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Progress)) {
                return false;
            }
            Progress progress = (Progress) obj;
            return this.enabled == progress.enabled && this.seekAvailable == progress.seekAvailable && this.playing == progress.playing && this.scrubbing == progress.scrubbing && Intrinsics.areEqual(this.elapsedTime, progress.elapsedTime) && this.duration == progress.duration && this.listening == progress.listening && this.isShowThumb == progress.isShowThumb && this.isPanoramicAod == progress.isPanoramicAod && Intrinsics.areEqual(this.lyricData, progress.lyricData);
        }

        public final int getDuration() {
            return this.duration;
        }

        public final Integer getElapsedTime() {
            return this.elapsedTime;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final boolean getListening() {
            return this.listening;
        }

        public final OplusMediaLyricData getLyricData() {
            return this.lyricData;
        }

        public final boolean getPlaying() {
            return this.playing;
        }

        public final boolean getScrubbing() {
            return this.scrubbing;
        }

        public final boolean getSeekAvailable() {
            return this.seekAvailable;
        }

        public final int hashCode() {
            int iM = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.enabled) * 31, 31, this.seekAvailable), 31, this.playing), 31, this.scrubbing);
            Integer num = this.elapsedTime;
            int iM2 = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.duration, (iM + (num == null ? 0 : num.hashCode())) * 31, 31), 31, this.listening), 31, this.isShowThumb), 31, this.isPanoramicAod);
            OplusMediaLyricData oplusMediaLyricData = this.lyricData;
            return iM2 + (oplusMediaLyricData != null ? oplusMediaLyricData.hashCode() : 0);
        }

        public final void setLyricData(OplusMediaLyricData oplusMediaLyricData) {
            this.lyricData = oplusMediaLyricData;
        }

        public String toString() {
            Integer num = this.elapsedTime;
            OplusMediaLyricData oplusMediaLyricData = this.lyricData;
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("Progress(enabled=", ", seekAvailable=", ", playing=", this.enabled, this.seekAvailable);
            KeyguardLogger$$ExternalSyntheticOutline0.m(", scrubbing=", ", elapsedTime=", sbM, this.playing, this.scrubbing);
            sbM.append(num);
            sbM.append(", duration=");
            sbM.append(this.duration);
            sbM.append(", listening=");
            KeyguardLogger$$ExternalSyntheticOutline0.m(", isShowThumb=", ", isPanoramicAod=", sbM, this.listening, this.isShowThumb);
            sbM.append(this.isPanoramicAod);
            sbM.append(", lyricData=");
            sbM.append(oplusMediaLyricData);
            sbM.append(")");
            return sbM.toString();
        }

        public Progress(boolean z, boolean z2, boolean z3, boolean z4, Integer num, int i, boolean z5, boolean z6, boolean z7, OplusMediaLyricData oplusMediaLyricData) {
            this.enabled = z;
            this.seekAvailable = z2;
            this.playing = z3;
            this.scrubbing = z4;
            this.elapsedTime = num;
            this.duration = i;
            this.listening = z5;
            this.isShowThumb = z6;
            this.isPanoramicAod = z7;
            this.lyricData = oplusMediaLyricData;
        }
    }
}
