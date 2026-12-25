package com.android.systemui.screenrecord;

import android.content.Intent;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import android.os.UserHandle;
import android.view.Display;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.Switch;
import com.android.systemui.R;
import com.android.systemui.mediaprojection.MediaProjectionCaptureTarget;
import com.android.systemui.mediaprojection.MediaProjectionMetricsLogger;
import com.android.systemui.mediaprojection.appselector.MediaProjectionAppSelectorActivity;
import com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionContentManager;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionUtils;
import com.android.systemui.mediaprojection.permission.ScreenShareOption;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.screenrecord.data.repository.ScreenRecordingStartStopRepository;
import com.android.systemui.screenrecord.shared.model.ScreenRecordingParameters;
import com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel.ScreenRecordChipViewModel;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenRecordPermissionContentManager extends BaseMediaProjectionPermissionContentManager {
    public static final Companion Companion = new Companion();
    private static final List<ScreenRecordingAudioSource> MODES = CollectionsKt__CollectionsKt.listOf((Object[]) new ScreenRecordingAudioSource[]{ScreenRecordingAudioSource.INTERNAL, ScreenRecordingAudioSource.MIC, ScreenRecordingAudioSource.MIC_AND_INTERNAL});
    private final ActivityStarter activityStarter;
    public Switch audioSwitch;
    private final ScreenRecordUxController controller;
    public final int hostUid;
    private final UserHandle hostUserHandle;
    private final Runnable onStartRecordingClicked;
    public Spinner options;
    private final ScreenRecordingStartStopRepository screenRecordingStartStopRepository;
    public Switch tapsSwitch;
    public View tapsView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CaptureTargetResultReceiver extends ResultReceiver {
        public CaptureTargetResultReceiver() {
            super(new Handler(Looper.getMainLooper()));
        }

        @Override // android.os.ResultReceiver
        public void onReceiveResult(int i, Bundle bundle) {
            if (i == -1) {
                MediaProjectionCaptureTarget mediaProjectionCaptureTarget = (MediaProjectionCaptureTarget) bundle.getParcelable(MediaProjectionAppSelectorActivity.KEY_CAPTURE_TARGET, MediaProjectionCaptureTarget.class);
                ScreenRecordPermissionContentManager screenRecordPermissionContentManager = ScreenRecordPermissionContentManager.this;
                Companion companion = ScreenRecordPermissionContentManager.Companion;
                screenRecordPermissionContentManager.requestScreenCapture(mediaProjectionCaptureTarget, 0);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final List<ScreenShareOption> createOptionList(DisplayManager displayManager) {
            List<Display> connectedDisplays = MediaProjectionPermissionUtils.INSTANCE.getConnectedDisplays(displayManager);
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new ScreenShareOption(0, R.string.screenrecord_permission_dialog_option_text_single_app, R.string.screenrecord_permission_dialog_warning_single_app, R.string.media_projection_entry_generic_permission_dialog_continue_single_app, 0, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT, null, null), new ScreenShareOption(1, connectedDisplays.isEmpty() ? R.string.screenrecord_permission_dialog_option_text_entire_screen : R.string.screenrecord_permission_dialog_option_text_entire_screen_for_display, R.string.screenrecord_permission_dialog_warning_entire_screen, R.string.screenrecord_permission_dialog_continue_entire_screen, 0, 32, null, Build.MODEL));
            if (!connectedDisplays.isEmpty()) {
                List list = listMutableListOf;
                List<Display> list2 = connectedDisplays;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                for (Display display : list2) {
                    arrayList.add(new ScreenShareOption(2, R.string.screenrecord_permission_dialog_option_text_entire_screen_for_display, R.string.media_projection_entry_app_permission_dialog_warning_entire_screen, R.string.media_projection_entry_app_permission_dialog_continue_entire_screen, display.getDisplayId(), 32, null, display.getName()));
                }
                CollectionsKt__MutableCollectionsKt.addAll(list, arrayList);
            }
            return CollectionsKt___CollectionsKt.toList(listMutableListOf);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        ScreenRecordPermissionContentManager create(UserHandle userHandle, int i, ScreenRecordUxController screenRecordUxController, Runnable runnable);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenrecord.ScreenRecordPermissionContentManager$bind$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ ScreenRecordPermissionContentManager this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.this$0.startButtonOnClicked();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenrecord.ScreenRecordPermissionContentManager$requestScreenCapture$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC15591 implements Runnable {
        public /* synthetic */ ScreenRecordingAudioSource $audioMode;
        public /* synthetic */ MediaProjectionCaptureTarget $captureTarget;
        public /* synthetic */ int $displayId;
        public /* synthetic */ boolean $showTaps;
        public /* synthetic */ ScreenRecordPermissionContentManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.screenRecordingStartStopRepository.startRecording(new ScreenRecordingParameters(this.$captureTarget, this.$audioMode, this.$displayId, this.$showTaps, false, 48, 0));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenrecord.ScreenRecordPermissionContentManager$requestScreenCapture$2, reason: invalid class name */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ ScreenRecordPermissionContentManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.screenRecordingStartStopRepository.stopRecording(0);
        }
    }

    public ScreenRecordPermissionContentManager(UserHandle userHandle, int i, MediaProjectionMetricsLogger mediaProjectionMetricsLogger, int i2, DisplayManager displayManager, ScreenRecordUxController screenRecordUxController, ActivityStarter activityStarter, Runnable runnable, ScreenRecordingStartStopRepository screenRecordingStartStopRepository) {
        super(Companion.createOptionList(displayManager), null, i, mediaProjectionMetricsLogger, i2);
        this.hostUserHandle = userHandle;
        this.hostUid = i;
        this.controller = screenRecordUxController;
        this.activityStarter = activityStarter;
        this.onStartRecordingClicked = runnable;
        this.screenRecordingStartStopRepository = screenRecordingStartStopRepository;
    }

    @Override // com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionContentManager
    public void bind(View view) {
        super.bind(view);
        this.audioSwitch = (Switch) getContainerView().requireViewById(R.id.screenrecord_audio_switch);
        this.tapsSwitch = (Switch) getContainerView().requireViewById(R.id.screenrecord_taps_switch);
        View viewRequireViewById = getContainerView().requireViewById(R.id.show_taps);
        this.tapsView = viewRequireViewById;
        if (viewRequireViewById == null) {
            viewRequireViewById = null;
        }
        viewRequireViewById.setVisibility(getSelectedScreenShareOption().getMode() == 0 ? 8 : 0);
        Switch r6 = this.audioSwitch;
        if (r6 == null) {
            r6 = null;
        }
        r6.setOnTouchListener(ScreenRecordPermissionContentManager$initRecordOptionsView$1.INSTANCE);
        Switch r62 = this.tapsSwitch;
        if (r62 == null) {
            r62 = null;
        }
        r62.setOnTouchListener(ScreenRecordPermissionContentManager$initRecordOptionsView$2.INSTANCE);
        this.options = (Spinner) getContainerView().requireViewById(R.id.screen_recording_options);
        ScreenRecordingAdapter screenRecordingAdapter = new ScreenRecordingAdapter(getContainerView().getContext(), android.R.layout.simple_spinner_dropdown_item, MODES);
        screenRecordingAdapter.mSelectedInternal = screenRecordingAdapter.getSelected(R.string.screenrecord_device_audio_label);
        screenRecordingAdapter.mSelectedMic = screenRecordingAdapter.getSelected(R.string.screenrecord_mic_label);
        screenRecordingAdapter.mSelectedMicAndInternal = screenRecordingAdapter.getSelected(R.string.screenrecord_device_audio_and_mic_label);
        screenRecordingAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        Spinner spinner = this.options;
        if (spinner == null) {
            spinner = null;
        }
        spinner.setAdapter((SpinnerAdapter) screenRecordingAdapter);
        Spinner spinner2 = this.options;
        if (spinner2 == null) {
            spinner2 = null;
        }
        ScreenRecordPermissionContentManager$initRecordOptionsView$3 screenRecordPermissionContentManager$initRecordOptionsView$3 = new ScreenRecordPermissionContentManager$initRecordOptionsView$3();
        screenRecordPermissionContentManager$initRecordOptionsView$3.this$0 = this;
        VarHandle.storeStoreFence();
        spinner2.setOnItemClickListenerInt(screenRecordPermissionContentManager$initRecordOptionsView$3);
        Spinner spinner3 = this.options;
        if (spinner3 == null) {
            spinner3 = null;
        }
        spinner3.setAccessibilityDelegate(new ScreenRecordPermissionContentManager$initRecordOptionsView$4());
        Spinner spinner4 = this.options;
        (spinner4 != null ? spinner4 : null).setLongClickable(false);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        setStartButtonOnClickListener(anonymousClass1);
    }

    @Override // com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionContentManager
    public Integer getOptionsViewLayoutId() {
        return Integer.valueOf(R.layout.screen_record_options);
    }

    @Override // com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionContentManager, android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
        super.onItemSelected(adapterView, view, i, j);
        View view2 = this.tapsView;
        if (view2 == null) {
            view2 = null;
        }
        view2.setVisibility(getSelectedScreenShareOption().getMode() == 0 ? 8 : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void requestScreenCapture(com.android.systemui.mediaprojection.MediaProjectionCaptureTarget r10, int r11) {
        /*
            r9 = this;
            com.android.systemui.mediaprojection.permission.ScreenShareOption r0 = r9.getSelectedScreenShareOption()
            int r0 = r0.getMode()
            r1 = 0
            if (r0 == 0) goto L18
            android.widget.Switch r0 = r9.tapsSwitch
            if (r0 != 0) goto L10
            r0 = r1
        L10:
            boolean r0 = r0.isChecked()
            if (r0 == 0) goto L18
            r0 = 1
            goto L19
        L18:
            r0 = 0
        L19:
            android.widget.Switch r2 = r9.audioSwitch
            if (r2 != 0) goto L1e
            r2 = r1
        L1e:
            boolean r2 = r2.isChecked()
            if (r2 == 0) goto L31
            android.widget.Spinner r2 = r9.options
            if (r2 != 0) goto L29
            goto L2a
        L29:
            r1 = r2
        L2a:
            java.lang.Object r1 = r1.getSelectedItem()
            com.android.systemui.screenrecord.ScreenRecordingAudioSource r1 = (com.android.systemui.screenrecord.ScreenRecordingAudioSource) r1
            goto L33
        L31:
            com.android.systemui.screenrecord.ScreenRecordingAudioSource r1 = com.android.systemui.screenrecord.ScreenRecordingAudioSource.NONE
        L33:
            com.android.systemui.screenrecord.ScreenRecordUxController r2 = r9.controller
            com.android.systemui.screenrecord.ScreenRecordPermissionContentManager$requestScreenCapture$1 r7 = new com.android.systemui.screenrecord.ScreenRecordPermissionContentManager$requestScreenCapture$1
            r7.<init>()
            r7.this$0 = r9
            r7.$captureTarget = r10
            r7.$audioMode = r1
            r7.$displayId = r11
            r7.$showTaps = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            com.android.systemui.screenrecord.ScreenRecordPermissionContentManager$requestScreenCapture$2 r8 = new com.android.systemui.screenrecord.ScreenRecordPermissionContentManager$requestScreenCapture$2
            r8.<init>()
            r8.this$0 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r3 = 3000(0xbb8, double:1.482E-320)
            r5 = 1000(0x3e8, double:4.94E-321)
            r2.startCountdown(r3, r5, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenrecord.ScreenRecordPermissionContentManager.requestScreenCapture(com.android.systemui.mediaprojection.MediaProjectionCaptureTarget, int):void");
    }

    public final void startButtonOnClicked() {
        Runnable runnable = this.onStartRecordingClicked;
        if (runnable != null) {
            runnable.run();
        }
        if (getSelectedScreenShareOption().getMode() == 1 || getSelectedScreenShareOption().getMode() == 2) {
            requestScreenCapture(null, getSelectedScreenShareOption().getDisplayId());
        }
        if (getSelectedScreenShareOption().getMode() == 0) {
            Intent intent = new Intent(getContainerView().getContext(), (Class<?>) MediaProjectionAppSelectorActivity.class);
            intent.addFlags(268435456);
            intent.putExtra(MediaProjectionAppSelectorActivity.EXTRA_CAPTURE_REGION_RESULT_RECEIVER, new CaptureTargetResultReceiver());
            intent.putExtra("launched_from_user_handle", this.hostUserHandle);
            intent.putExtra("launched_from_host_uid", this.hostUid);
            intent.putExtra(MediaProjectionAppSelectorActivity.EXTRA_SCREEN_SHARE_TYPE, ScreenRecordChipViewModel.KEY);
            this.activityStarter.startActivity(intent, true);
        }
    }

    public ScreenRecordPermissionContentManager(UserHandle userHandle, int i, MediaProjectionMetricsLogger mediaProjectionMetricsLogger, DisplayManager displayManager, ScreenRecordUxController screenRecordUxController, ActivityStarter activityStarter, Runnable runnable, ScreenRecordingStartStopRepository screenRecordingStartStopRepository) {
        this(userHandle, i, mediaProjectionMetricsLogger, 0, displayManager, screenRecordUxController, activityStarter, runnable, screenRecordingStartStopRepository);
    }
}
