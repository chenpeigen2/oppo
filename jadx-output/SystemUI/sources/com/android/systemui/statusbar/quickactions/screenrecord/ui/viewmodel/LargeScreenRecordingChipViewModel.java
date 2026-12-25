package com.android.systemui.statusbar.quickactions.screenrecord.ui.viewmodel;

import androidx.compose.runtime.State;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.screenrecord.domain.interactor.ScreenRecordingServiceInteractor;
import com.android.systemui.screenrecord.shared.model.ScreenRecordingStatus;
import com.android.systemui.statusbar.chips.ui.model.Chronometer;
import com.android.systemui.statusbar.chips.ui.model.EventTime;
import com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupChipViewModel;
import com.android.systemui.statusbar.quickactions.screenrecord.ui.viewmodel.LargeScreenStopRecordingPopupViewModel2;
import com.android.systemui.statusbar.quickactions.shared.model.ChipContent;
import com.android.systemui.statusbar.quickactions.shared.model.ChipIcon;
import com.android.systemui.statusbar.quickactions.shared.model.QuickActionChipId;
import com.android.systemui.statusbar.quickactions.shared.model.QuickActionChipModel;
import com.android.systemui.statusbar.quickactions.ui.compose.ChipColors;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LargeScreenRecordingChipViewModel extends HydratedActivatable implements StatusBarPopupChipViewModel {
    private final State chip$delegate;
    private final LargeScreenStopRecordingPopupViewModel2.Factory popupViewModelFactory;
    private final ScreenRecordingServiceInteractor screenRecordingServiceInteractor;
    private final SystemClock systemClock;
    private final Flow timerContent;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        LargeScreenRecordingChipViewModel create();
    }

    public LargeScreenRecordingChipViewModel(ScreenRecordingServiceInteractor screenRecordingServiceInteractor, LargeScreenStopRecordingPopupViewModel2.Factory factory, SystemClock systemClock) {
        super(3, null, false);
        this.screenRecordingServiceInteractor = screenRecordingServiceInteractor;
        this.popupViewModelFactory = factory;
        this.systemClock = systemClock;
        StateFlow status = screenRecordingServiceInteractor.getStatus();
        LargeScreenRecordingChipViewModel$special$$inlined$map$1 largeScreenRecordingChipViewModel$special$$inlined$map$1 = new LargeScreenRecordingChipViewModel$special$$inlined$map$1();
        largeScreenRecordingChipViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = status;
        largeScreenRecordingChipViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.timerContent = largeScreenRecordingChipViewModel$special$$inlined$map$1;
        this.chip$delegate = hydratedStateOf(FlowKt.combine(screenRecordingServiceInteractor.getStatus(), largeScreenRecordingChipViewModel$special$$inlined$map$1, new LargeScreenRecordingChipViewModel$chip$2(this, null)), "chip", new QuickActionChipModel.Hidden(QuickActionChipId.ScreenRecording.INSTANCE, true));
    }

    public static final QuickActionChipModel access$toPopupChipModel(LargeScreenRecordingChipViewModel largeScreenRecordingChipViewModel, ScreenRecordingStatus screenRecordingStatus, Long l) {
        long jElapsedRealtime;
        largeScreenRecordingChipViewModel.getClass();
        if (screenRecordingStatus instanceof ScreenRecordingStatus.Starting) {
            return new QuickActionChipModel.PopupChip(QuickActionChipId.ScreenRecording.INSTANCE, CollectionsKt__CollectionsKt.emptyList(), new ChipContent.Text(String.valueOf(l != null ? l.longValue() : 0L)), ChipColors.AvControlsTheme.INSTANCE, new ContentDescription.Resource(R.string.screenrecord_start_description), largeScreenRecordingChipViewModel.popupViewModelFactory, 48);
        }
        if (!(screenRecordingStatus instanceof ScreenRecordingStatus.Started)) {
            return new QuickActionChipModel.Hidden(QuickActionChipId.ScreenRecording.INSTANCE, true);
        }
        QuickActionChipId.ScreenRecording screenRecording = QuickActionChipId.ScreenRecording.INSTANCE;
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(new ChipIcon(new Icon.Resource(R.drawable.ic_screenrecord, null)));
        if (l != null) {
            jElapsedRealtime = l.longValue();
        } else {
            ((SystemClockImpl) largeScreenRecordingChipViewModel.systemClock).getClass();
            jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        }
        return new QuickActionChipModel.PopupChip(screenRecording, listListOf, new ChipContent.Timer(new Chronometer.Running(new EventTime.ElapsedRealtime(jElapsedRealtime), false), largeScreenRecordingChipViewModel.systemClock), ChipColors.AvControlsTheme.INSTANCE, new ContentDescription.Resource(R.string.screenrecord_ongoing_screen_only), largeScreenRecordingChipViewModel.popupViewModelFactory, 48);
    }

    @Override // com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupChipViewModel
    public QuickActionChipModel getChip() {
        return (QuickActionChipModel) this.chip$delegate.getValue();
    }
}
