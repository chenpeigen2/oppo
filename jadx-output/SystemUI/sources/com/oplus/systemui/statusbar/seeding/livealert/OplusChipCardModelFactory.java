package com.oplus.systemui.statusbar.seeding.livealert;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.android.systemui.R;
import com.android.systemui.statusbar.chips.mediaprojection.domain.model.ProjectionChipModel;
import com.android.systemui.statusbar.chips.mediaprojection.ui.view.EndMediaProjectionDialogHelper;
import com.android.systemui.statusbar.chips.screenrecord.domain.model.ScreenRecordChipModel;
import com.android.systemui.statusbar.chips.ui.model.ChipCardModel;
import com.android.systemui.statusbar.chips.ui.view.OplusEndMediaProjectionDialogHelper;
import com.android.systemui.statusbar.seedling.ChipCardModelFactory;
import com.oplus.systemui.statusbar.seeding.OplusLiveAlertViewModel;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusChipCardModelFactory extends ChipCardModelFactory {
    private final Context context;
    private final EndMediaProjectionDialogHelper endMediaProjectionDialogHelper;
    private final OplusEndMediaProjectionDialogHelper oplusEndMediaProjectionDialogHelper;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class ChipStopAction {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ChipStopAction[] $VALUES;
        public static final ChipStopAction END_CAST_SCREEN_TO_OTHER_DEVICE;
        public static final ChipStopAction END_GENERIC_CAST_TO_OTHER_DEVICE;
        public static final ChipStopAction END_GENERIC_SHARE_TO_APP;
        public static final ChipStopAction END_SCREEN_RECORDING;
        public static final ChipStopAction END_SHARE_SCREEN_TO_APP;
        private final String stopAction;

        static {
            ChipStopAction chipStopAction = new ChipStopAction("END_SCREEN_RECORDING", 0, "endScreenRecording");
            END_SCREEN_RECORDING = chipStopAction;
            ChipStopAction chipStopAction2 = new ChipStopAction("END_CAST_SCREEN_TO_OTHER_DEVICE", 1, "endCastScreenToOtherDevice");
            END_CAST_SCREEN_TO_OTHER_DEVICE = chipStopAction2;
            ChipStopAction chipStopAction3 = new ChipStopAction("END_GENERIC_CAST_TO_OTHER_DEVICE", 2, "endGenericCastToOtherDevice");
            END_GENERIC_CAST_TO_OTHER_DEVICE = chipStopAction3;
            ChipStopAction chipStopAction4 = new ChipStopAction("END_SHARE_SCREEN_TO_APP", 3, "endShareScreenToApp");
            END_SHARE_SCREEN_TO_APP = chipStopAction4;
            ChipStopAction chipStopAction5 = new ChipStopAction("END_GENERIC_SHARE_TO_APP", 4, "endGenericShareToApp");
            END_GENERIC_SHARE_TO_APP = chipStopAction5;
            ChipStopAction[] chipStopActionArr = {chipStopAction, chipStopAction2, chipStopAction3, chipStopAction4, chipStopAction5};
            $VALUES = chipStopActionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(chipStopActionArr);
        }

        public ChipStopAction(String str, int i, String str2) {
            this.stopAction = str2;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static ChipStopAction valueOf(String str) {
            return (ChipStopAction) Enum.valueOf(ChipStopAction.class, str);
        }

        public static ChipStopAction[] values() {
            return (ChipStopAction[]) $VALUES.clone();
        }

        public final String getStopAction() {
            return this.stopAction;
        }
    }

    public OplusChipCardModelFactory(Context context, EndMediaProjectionDialogHelper endMediaProjectionDialogHelper, OplusEndMediaProjectionDialogHelper oplusEndMediaProjectionDialogHelper) {
        this.context = context;
        this.endMediaProjectionDialogHelper = endMediaProjectionDialogHelper;
        this.oplusEndMediaProjectionDialogHelper = oplusEndMediaProjectionDialogHelper;
    }

    @Override // com.android.systemui.statusbar.seedling.ChipCardModelFactory
    public ChipCardModel endCastScreenToOtherDevice(ProjectionChipModel.Projecting projecting, Function1 function1) {
        String hostPackage = projecting.getProjectionState().getHostPackage();
        Context context = this.context;
        OplusLiveAlertViewModel.OplusChipType oplusChipType = OplusLiveAlertViewModel.OplusChipType.CastToOtherDevice;
        Intent intent = new Intent();
        intent.setAction(LiveAlertService.LIVE_ALERT_SERVICE_ACTION);
        intent.putExtra(LiveAlertService.EXTRA_CHIP_TYPE, oplusChipType);
        ChipStopAction chipStopAction = ChipStopAction.END_CAST_SCREEN_TO_OTHER_DEVICE;
        intent.putExtra(LiveAlertService.EXTRA_STOP_ID, chipStopAction.getStopAction());
        intent.putExtra("packageName", hostPackage);
        return new ChipCardModel(Integer.valueOf(R.drawable.ic_cast_connected), Integer.valueOf(R.string.capsule_casting_title), Integer.valueOf(R.string.casting), R.string.cast_to_other_device_stop_dialog_button, hostPackage, null, PendingIntent.getService(context, 2, intent, 201326592), null, null, new Pair(chipStopAction.getStopAction(), function1));
    }

    @Override // com.android.systemui.statusbar.seedling.ChipCardModelFactory
    public ChipCardModel endGenericCastToOtherDevice(String str, String str2, Function1 function1) {
        Context context = this.context;
        OplusLiveAlertViewModel.OplusChipType oplusChipType = OplusLiveAlertViewModel.OplusChipType.CastToOtherDevice;
        Intent intent = new Intent();
        intent.setAction(LiveAlertService.LIVE_ALERT_SERVICE_ACTION);
        intent.putExtra(LiveAlertService.EXTRA_CHIP_TYPE, oplusChipType);
        ChipStopAction chipStopAction = ChipStopAction.END_GENERIC_CAST_TO_OTHER_DEVICE;
        intent.putExtra(LiveAlertService.EXTRA_STOP_ID, chipStopAction.getStopAction());
        intent.putExtra("packageName", str);
        return new ChipCardModel(Integer.valueOf(R.drawable.ic_cast_connected), Integer.valueOf(R.string.capsule_casting_title), Integer.valueOf(R.string.casting), R.string.cast_to_other_device_stop_dialog_button, str, null, PendingIntent.getService(context, 2, intent, 201326592), null, null, new Pair(chipStopAction.getStopAction(), function1));
    }

    @Override // com.android.systemui.statusbar.seedling.ChipCardModelFactory
    public ChipCardModel endGenericShareToApp(ProjectionChipModel.Projecting projecting, Function1 function1) {
        String hostPackage = projecting.getProjectionState().getHostPackage();
        Context context = this.context;
        OplusLiveAlertViewModel.OplusChipType oplusChipType = OplusLiveAlertViewModel.OplusChipType.ShareToApp;
        Intent intent = new Intent();
        intent.setAction(LiveAlertService.LIVE_ALERT_SERVICE_ACTION);
        intent.putExtra(LiveAlertService.EXTRA_CHIP_TYPE, oplusChipType);
        ChipStopAction chipStopAction = ChipStopAction.END_GENERIC_SHARE_TO_APP;
        intent.putExtra(LiveAlertService.EXTRA_STOP_ID, chipStopAction.getStopAction());
        intent.putExtra("packageName", hostPackage);
        return new ChipCardModel(Integer.valueOf(R.drawable.ic_present_to_all), Integer.valueOf(R.string.capsule_sharing_title), Integer.valueOf(R.string.sharing), R.string.share_to_app_stop_dialog_button, hostPackage, null, PendingIntent.getService(context, 1, intent, 201326592), null, null, new Pair(chipStopAction.getStopAction(), function1));
    }

    @Override // com.android.systemui.statusbar.seedling.ChipCardModelFactory
    public ChipCardModel endScreenRecording(ScreenRecordChipModel.Recording recording, Function1 function1) {
        Context context = this.context;
        OplusLiveAlertViewModel.OplusChipType oplusChipType = OplusLiveAlertViewModel.OplusChipType.ScreenRecord;
        Intent intent = new Intent();
        intent.setAction(LiveAlertService.LIVE_ALERT_SERVICE_ACTION);
        intent.putExtra(LiveAlertService.EXTRA_CHIP_TYPE, oplusChipType);
        ChipStopAction chipStopAction = ChipStopAction.END_SCREEN_RECORDING;
        intent.putExtra(LiveAlertService.EXTRA_STOP_ID, chipStopAction.getStopAction());
        return new ChipCardModel(Integer.valueOf(R.drawable.ic_screenrecord), Integer.valueOf(R.string.capsule_recording_title), Integer.valueOf(R.string.recording), R.string.screenrecord_stop_dialog_button, recording.getHostPackage(), null, PendingIntent.getService(context, 0, intent, 201326592), null, null, new Pair(chipStopAction.getStopAction(), function1));
    }

    @Override // com.android.systemui.statusbar.seedling.ChipCardModelFactory
    public ChipCardModel endShareScreenToApp(ProjectionChipModel.Projecting projecting, Function1 function1) {
        String hostPackage = projecting.getProjectionState().getHostPackage();
        Context context = this.context;
        OplusLiveAlertViewModel.OplusChipType oplusChipType = OplusLiveAlertViewModel.OplusChipType.ShareToApp;
        Intent intent = new Intent();
        intent.setAction(LiveAlertService.LIVE_ALERT_SERVICE_ACTION);
        intent.putExtra(LiveAlertService.EXTRA_CHIP_TYPE, oplusChipType);
        ChipStopAction chipStopAction = ChipStopAction.END_SHARE_SCREEN_TO_APP;
        intent.putExtra(LiveAlertService.EXTRA_STOP_ID, chipStopAction.getStopAction());
        intent.putExtra("packageName", hostPackage);
        return new ChipCardModel(Integer.valueOf(R.drawable.ic_present_to_all), Integer.valueOf(R.string.capsule_sharing_title), Integer.valueOf(R.string.sharing), R.string.share_to_app_stop_dialog_button, hostPackage, null, PendingIntent.getService(context, 1, intent, 201326592), null, null, new Pair(chipStopAction.getStopAction(), function1));
    }
}
