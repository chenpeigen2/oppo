package com.android.systemui.statusbar.chips.ui.viewmodel;

import android.graphics.RectF;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.systemui.display.domain.interactor.DisplayStateInteractor;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.screencapture.record.domain.interactor.ScreenCaptureRecordFeaturesInteractor;
import com.android.systemui.statusbar.chips.StatusBarChipLogTags;
import com.android.systemui.statusbar.chips.call.ui.viewmodel.CallChipViewModel;
import com.android.systemui.statusbar.chips.casttootherdevice.ui.viewmodel.CastToOtherDeviceChipViewModel;
import com.android.systemui.statusbar.chips.notification.ui.viewmodel.NotifChipsViewModel;
import com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel.ScreenRecordChipViewModel;
import com.android.systemui.statusbar.chips.sharetoapp.ui.viewmodel.ShareToAppChipViewModel;
import com.android.systemui.statusbar.chips.ui.model.MultipleOngoingActivityChipsModel;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OngoingActivityChipsViewModel {
    public static final Companion Companion = new Companion();
    private static final String TAG = StatusBarChipLogTags.INSTANCE.pad("ChipsViewModel");
    private final Flow activeChips;
    private final MutableStateFlow chipBounds;
    private final StateFlow chips;
    private final Set<Object> chipsRefiners;
    private final StateFlow incomingChipBundle;
    private final LogBuffer logger;
    private final RectF placeholderChipBounds;
    private final ScreenCaptureRecordFeaturesInteractor screenCaptureRecordFeaturesInteractor;
    private final Flow unrefinedChips;
    private final Flow visibleNotificationChipKeys;
    private final Flow visibleNotificationChipsWithBounds;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OngoingActivityChipsViewModel(CoroutineScope coroutineScope, ScreenRecordChipViewModel screenRecordChipViewModel, ShareToAppChipViewModel shareToAppChipViewModel, CastToOtherDeviceChipViewModel castToOtherDeviceChipViewModel, CallChipViewModel callChipViewModel, NotifChipsViewModel notifChipsViewModel, DisplayStateInteractor displayStateInteractor, ScreenCaptureRecordFeaturesInteractor screenCaptureRecordFeaturesInteractor, Set<Object> set, LogBuffer logBuffer) {
        this.screenCaptureRecordFeaturesInteractor = screenCaptureRecordFeaturesInteractor;
        this.chipsRefiners = set;
        this.logger = logBuffer;
        Flow flowCombine = screenCaptureRecordFeaturesInteractor.isLargeScreenScreencaptureEnabled() ? FlowKt.combine(shareToAppChipViewModel.getChip(), castToOtherDeviceChipViewModel.getChip(), callChipViewModel.getChip(), notifChipsViewModel.getChips(), new OngoingActivityChipsViewModel$incomingChipBundle$1(this, null)) : FlowKt.combine(screenRecordChipViewModel.getChip(), shareToAppChipViewModel.getChip(), castToOtherDeviceChipViewModel.getChip(), callChipViewModel.getChip(), notifChipsViewModel.getChips(), new OngoingActivityChipsViewModel$incomingChipBundle$2(this, null));
        int i = 1;
        OngoingActivityChipsViewModel$special$$inlined$map$3 ongoingActivityChipsViewModel$special$$inlined$map$3 = new OngoingActivityChipsViewModel$special$$inlined$map$3(i);
        ongoingActivityChipsViewModel$special$$inlined$map$3.$this_unsafeTransform$inlined = flowCombine;
        VarHandle.storeStoreFence();
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(ongoingActivityChipsViewModel$special$$inlined$map$3, coroutineScope, companion.getLazily(), new ChipBundle((OngoingActivityChipModel) null, (OngoingActivityChipModel) null, (OngoingActivityChipModel) null, (List) null, 31));
        this.incomingChipBundle = stateFlowStateIn;
        int i2 = 0;
        OngoingActivityChipsViewModel$special$$inlined$map$1 ongoingActivityChipsViewModel$special$$inlined$map$1 = new OngoingActivityChipsViewModel$special$$inlined$map$1(i2);
        ongoingActivityChipsViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowStateIn;
        ongoingActivityChipsViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowCombine2 = FlowKt.combine(ongoingActivityChipsViewModel$special$$inlined$map$1, displayStateInteractor.isWideScreen(), new OngoingActivityChipsViewModel$unrefinedChips$2(this, null));
        this.unrefinedChips = flowCombine2;
        OngoingActivityChipsViewModel$special$$inlined$map$1 ongoingActivityChipsViewModel$special$$inlined$map$12 = new OngoingActivityChipsViewModel$special$$inlined$map$1(i);
        ongoingActivityChipsViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = flowCombine2;
        ongoingActivityChipsViewModel$special$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        StateFlow stateFlowStateIn2 = FlowKt.stateIn(ongoingActivityChipsViewModel$special$$inlined$map$12, coroutineScope, companion.getLazily(), new MultipleOngoingActivityChipsModel());
        this.chips = stateFlowStateIn2;
        OngoingActivityChipsViewModel$special$$inlined$map$3 ongoingActivityChipsViewModel$special$$inlined$map$32 = new OngoingActivityChipsViewModel$special$$inlined$map$3(i2);
        ongoingActivityChipsViewModel$special$$inlined$map$32.$this_unsafeTransform$inlined = stateFlowStateIn2;
        VarHandle.storeStoreFence();
        this.activeChips = ongoingActivityChipsViewModel$special$$inlined$map$32;
        this.chipBounds = StateFlowKt.MutableStateFlow(MapsKt__MapsKt.emptyMap());
        int i3 = 2;
        OngoingActivityChipsViewModel$special$$inlined$map$3 ongoingActivityChipsViewModel$special$$inlined$map$33 = new OngoingActivityChipsViewModel$special$$inlined$map$3(i3);
        ongoingActivityChipsViewModel$special$$inlined$map$33.$this_unsafeTransform$inlined = ongoingActivityChipsViewModel$special$$inlined$map$32;
        VarHandle.storeStoreFence();
        this.visibleNotificationChipKeys = ongoingActivityChipsViewModel$special$$inlined$map$33;
        this.placeholderChipBounds = new RectF();
        OngoingActivityChipsViewModel$special$$inlined$map$1 ongoingActivityChipsViewModel$special$$inlined$map$13 = new OngoingActivityChipsViewModel$special$$inlined$map$1(i3);
        ongoingActivityChipsViewModel$special$$inlined$map$13.$this_unsafeTransform$inlined = ongoingActivityChipsViewModel$special$$inlined$map$33;
        ongoingActivityChipsViewModel$special$$inlined$map$13.this$0 = this;
        VarHandle.storeStoreFence();
        this.visibleNotificationChipsWithBounds = FlowKt.distinctUntilChanged(ongoingActivityChipsViewModel$special$$inlined$map$13);
    }

    public static final void access$logChips(OngoingActivityChipsViewModel ongoingActivityChipsViewModel, OngoingActivityChipModel ongoingActivityChipModel, OngoingActivityChipModel ongoingActivityChipModel2, OngoingActivityChipModel ongoingActivityChipModel3, OngoingActivityChipModel ongoingActivityChipModel4, List list) {
        LogBuffer logBuffer = ongoingActivityChipsViewModel.logger;
        String str = TAG;
        LogLevel logLevel = LogLevel.INFO;
        final int i = 0;
        Function1 function1 = new Function1() { // from class: com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                LogMessage logMessage = (LogMessage) obj;
                switch (i) {
                    case 0:
                        OngoingActivityChipsViewModel.Companion companion = OngoingActivityChipsViewModel.Companion;
                        String str1 = logMessage.getStr1();
                        String str2 = logMessage.getStr2();
                        return DebugInfo$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("Chips: ScreenRecord=", str1, " > ShareToApp=", str2, " > CastToOther="), logMessage.getStr3(), "...");
                    default:
                        OngoingActivityChipsViewModel.Companion companion2 = OngoingActivityChipsViewModel.Companion;
                        return CursorUtil$$ExternalSyntheticOutline0.m("... > Call=", logMessage.getStr1(), " > Notifs=", logMessage.getStr2());
                }
            }
        };
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain = logBuffer.obtain(str, logLevel, function1, null);
            logMessageObtain.setStr1(ongoingActivityChipModel.getLogName());
            logMessageObtain.setStr2(ongoingActivityChipModel2.getLogName());
            logMessageObtain.setStr3(ongoingActivityChipModel3.getLogName());
            logBuffer.commit(logMessageObtain);
        }
        LogBuffer logBuffer2 = ongoingActivityChipsViewModel.logger;
        final int i2 = 1;
        Function1 function12 = new Function1() { // from class: com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                LogMessage logMessage = (LogMessage) obj;
                switch (i2) {
                    case 0:
                        OngoingActivityChipsViewModel.Companion companion = OngoingActivityChipsViewModel.Companion;
                        String str1 = logMessage.getStr1();
                        String str2 = logMessage.getStr2();
                        return DebugInfo$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("Chips: ScreenRecord=", str1, " > ShareToApp=", str2, " > CastToOther="), logMessage.getStr3(), "...");
                    default:
                        OngoingActivityChipsViewModel.Companion companion2 = OngoingActivityChipsViewModel.Companion;
                        return CursorUtil$$ExternalSyntheticOutline0.m("... > Call=", logMessage.getStr1(), " > Notifs=", logMessage.getStr2());
                }
            }
        };
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain2 = logBuffer2.obtain(str, logLevel, function12, null);
        logMessageObtain2.setStr1(ongoingActivityChipModel4.getLogName());
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((OngoingActivityChipModel.Active) it.next()).getLogName());
        }
        logMessageObtain2.setStr2(arrayList.toString());
        logBuffer2.commit(logMessageObtain2);
    }

    public final StateFlow getChips() {
        return this.chips;
    }

    public final Flow getVisibleNotificationChipsWithBounds() {
        return this.visibleNotificationChipsWithBounds;
    }

    public final void onChipBoundsChanged(String str, RectF rectF) {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ChipBundle {
        private final OngoingActivityChipModel call;
        private final OngoingActivityChipModel castToOtherDevice;
        private final List<OngoingActivityChipModel.Active> notifs;
        private final OngoingActivityChipModel screenRecord;
        private final OngoingActivityChipModel shareToApp;

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ ChipBundle(OngoingActivityChipModel ongoingActivityChipModel, OngoingActivityChipModel ongoingActivityChipModel2, OngoingActivityChipModel ongoingActivityChipModel3, List list, int i) {
            int i2 = 3;
            this(new OngoingActivityChipModel.Inactive(i2), (i & 2) != 0 ? new OngoingActivityChipModel.Inactive(i2) : ongoingActivityChipModel, (i & 4) != 0 ? new OngoingActivityChipModel.Inactive(i2) : ongoingActivityChipModel2, (i & 8) != 0 ? new OngoingActivityChipModel.Inactive(i2) : ongoingActivityChipModel3, (List<OngoingActivityChipModel.Active>) ((i & 16) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list));
        }

        public final OngoingActivityChipModel component1() {
            return this.screenRecord;
        }

        public final OngoingActivityChipModel component2() {
            return this.shareToApp;
        }

        public final OngoingActivityChipModel component3() {
            return this.castToOtherDevice;
        }

        public final OngoingActivityChipModel component4() {
            return this.call;
        }

        public final List<OngoingActivityChipModel.Active> component5() {
            return this.notifs;
        }

        public final ChipBundle copy(OngoingActivityChipModel ongoingActivityChipModel, OngoingActivityChipModel ongoingActivityChipModel2, OngoingActivityChipModel ongoingActivityChipModel3, OngoingActivityChipModel ongoingActivityChipModel4, List<OngoingActivityChipModel.Active> list) {
            return new ChipBundle(ongoingActivityChipModel, ongoingActivityChipModel2, ongoingActivityChipModel3, ongoingActivityChipModel4, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ChipBundle)) {
                return false;
            }
            ChipBundle chipBundle = (ChipBundle) obj;
            return Intrinsics.areEqual(this.screenRecord, chipBundle.screenRecord) && Intrinsics.areEqual(this.shareToApp, chipBundle.shareToApp) && Intrinsics.areEqual(this.castToOtherDevice, chipBundle.castToOtherDevice) && Intrinsics.areEqual(this.call, chipBundle.call) && Intrinsics.areEqual(this.notifs, chipBundle.notifs);
        }

        public final OngoingActivityChipModel getCall() {
            return this.call;
        }

        public final OngoingActivityChipModel getCastToOtherDevice() {
            return this.castToOtherDevice;
        }

        public final List<OngoingActivityChipModel.Active> getNotifs() {
            return this.notifs;
        }

        public final OngoingActivityChipModel getScreenRecord() {
            return this.screenRecord;
        }

        public final OngoingActivityChipModel getShareToApp() {
            return this.shareToApp;
        }

        public final int hashCode() {
            return this.notifs.hashCode() + ((this.call.hashCode() + ((this.castToOtherDevice.hashCode() + ((this.shareToApp.hashCode() + (this.screenRecord.hashCode() * 31)) * 31)) * 31)) * 31);
        }

        public String toString() {
            OngoingActivityChipModel ongoingActivityChipModel = this.screenRecord;
            OngoingActivityChipModel ongoingActivityChipModel2 = this.shareToApp;
            OngoingActivityChipModel ongoingActivityChipModel3 = this.castToOtherDevice;
            OngoingActivityChipModel ongoingActivityChipModel4 = this.call;
            List<OngoingActivityChipModel.Active> list = this.notifs;
            StringBuilder sb = new StringBuilder("ChipBundle(screenRecord=");
            sb.append(ongoingActivityChipModel);
            sb.append(", shareToApp=");
            sb.append(ongoingActivityChipModel2);
            sb.append(", castToOtherDevice=");
            sb.append(ongoingActivityChipModel3);
            sb.append(", call=");
            sb.append(ongoingActivityChipModel4);
            sb.append(", notifs=");
            return CarZone$$ExternalSyntheticOutline0.m(sb, list, ")");
        }

        public ChipBundle(OngoingActivityChipModel ongoingActivityChipModel, OngoingActivityChipModel ongoingActivityChipModel2, OngoingActivityChipModel ongoingActivityChipModel3, OngoingActivityChipModel ongoingActivityChipModel4, List<OngoingActivityChipModel.Active> list) {
            this.screenRecord = ongoingActivityChipModel;
            this.shareToApp = ongoingActivityChipModel2;
            this.castToOtherDevice = ongoingActivityChipModel3;
            this.call = ongoingActivityChipModel4;
            this.notifs = list;
        }
    }
}
