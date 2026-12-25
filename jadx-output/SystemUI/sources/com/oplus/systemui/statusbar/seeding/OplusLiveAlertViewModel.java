package com.oplus.systemui.statusbar.seeding;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Icon;
import android.os.LocaleList;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.chips.casttootherdevice.ui.viewmodel.CastToOtherDeviceChipViewModel;
import com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel.ScreenRecordChipViewModel;
import com.android.systemui.statusbar.chips.sharetoapp.ui.viewmodel.ShareToAppChipViewModel;
import com.android.systemui.statusbar.chips.ui.model.ChipCardModel;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.wm.shell.splitscreen.StageCoordinatorExt;
import com.oplus.systemui.statusbar.util.OpImageUtils;
import com.oplus.uxicon.ui.util.UxIconLoaderHelper;
import com.oplusos.systemui.common.feature.StatusBarFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.DeviceUtil;
import java.lang.invoke.VarHandle;
import java.util.Locale;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusLiveAlertViewModel implements ConfigurationController.ConfigurationListener {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusLiveAlertViewModel";
    private final MutableStateFlow _locale;
    private final CoroutineDispatcher backgroundDispatcher;
    private final Context context;
    private final StateFlow internalChips;
    private final StateFlow locale;
    private final PackageManager packageManager;
    private final StateFlow statusBarChips;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class OplusChipType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ OplusChipType[] $VALUES;
        public static final OplusChipType CastToOtherDevice;
        public static final OplusChipType ScreenRecord;
        public static final OplusChipType ShareToApp;
        private final int value;

        static {
            OplusChipType oplusChipType = new OplusChipType(ScreenRecordChipViewModel.KEY, 0, StageCoordinatorExt.MIRAGE_ID_BASE);
            ScreenRecord = oplusChipType;
            OplusChipType oplusChipType2 = new OplusChipType(ShareToAppChipViewModel.KEY, 1, 10001);
            ShareToApp = oplusChipType2;
            OplusChipType oplusChipType3 = new OplusChipType(CastToOtherDeviceChipViewModel.KEY, 2, 10002);
            CastToOtherDevice = oplusChipType3;
            OplusChipType[] oplusChipTypeArr = {oplusChipType, oplusChipType2, oplusChipType3};
            $VALUES = oplusChipTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(oplusChipTypeArr);
        }

        public OplusChipType(String str, int i, int i2) {
            this.value = i2;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static OplusChipType valueOf(String str) {
            return (OplusChipType) Enum.valueOf(OplusChipType.class, str);
        }

        public static OplusChipType[] values() {
            return (OplusChipType[]) $VALUES.clone();
        }

        public final int getValue() {
            return this.value;
        }
    }

    public OplusLiveAlertViewModel(Context context, PackageManager packageManager, UserTracker userTracker, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, ScreenRecordChipViewModel screenRecordChipViewModel, ShareToAppChipViewModel shareToAppChipViewModel, CastToOtherDeviceChipViewModel castToOtherDeviceChipViewModel, ConfigurationController configurationController) {
        this.context = context;
        this.packageManager = packageManager;
        this.userTracker = userTracker;
        this.backgroundDispatcher = coroutineDispatcher;
        StatusBarFeatureOption.INSTANCE.getClass();
        if (StatusBarFeatureOption.isStatusBarChipSupport) {
            configurationController.addCallback(this);
        }
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Locale.getDefault());
        this._locale = MutableStateFlow;
        StateFlow stateFlowAsStateFlow = FlowKt.asStateFlow(MutableStateFlow);
        this.locale = stateFlowAsStateFlow;
        Flow flowCombine = FlowKt.combine(screenRecordChipViewModel.getChip(), shareToAppChipViewModel.getChip(), castToOtherDeviceChipViewModel.getChip(), new OplusLiveAlertViewModel$internalChips$1(4, null));
        OplusLiveAlertViewModel$$ExternalSyntheticLambda0 oplusLiveAlertViewModel$$ExternalSyntheticLambda0 = new OplusLiveAlertViewModel$$ExternalSyntheticLambda0();
        oplusLiveAlertViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(flowCombine, oplusLiveAlertViewModel$$ExternalSyntheticLambda0);
        OplusLiveAlertViewModel$special$$inlined$filter$1 oplusLiveAlertViewModel$special$$inlined$filter$1 = new OplusLiveAlertViewModel$special$$inlined$filter$1();
        oplusLiveAlertViewModel$special$$inlined$filter$1.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        VarHandle.storeStoreFence();
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(oplusLiveAlertViewModel$special$$inlined$filter$1, coroutineScope, companion.getLazily(), CollectionsKt__CollectionsKt.emptyList());
        this.internalChips = stateFlowStateIn;
        this.statusBarChips = FlowKt.stateIn(FlowKt.dropWhile(FlowKt.flowCombine(stateFlowStateIn, stateFlowAsStateFlow, new OplusLiveAlertViewModel$statusBarChips$1(this, null)), new OplusLiveAlertViewModel$statusBarChips$2(2, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), CollectionsKt__CollectionsKt.emptyList());
    }

    public static final Icon access$loadAppIcon(OplusLiveAlertViewModel oplusLiveAlertViewModel, String str) {
        oplusLiveAlertViewModel.getClass();
        if (str != null) {
            try {
                return Icon.createWithBitmap(OpImageUtils.drawableToBitmap(UxIconLoaderHelper.getUxDrawableWithMaxSizeIcon(oplusLiveAlertViewModel.context, oplusLiveAlertViewModel.packageManager.getResourcesForApplication(str).getDrawable(oplusLiveAlertViewModel.packageManager.getApplicationInfoAsUser(str, 0, oplusLiveAlertViewModel.userTracker.getUserHandle()).icon, null), DeviceUtil.dp2px(oplusLiveAlertViewModel.context, 20.0f))));
            } catch (PackageManager.NameNotFoundException e) {
                LogUtil.w$default(LogUtil.TAG_STATUSBAR, TAG, CursorUtil$$ExternalSyntheticOutline0.m("load icon error package = ", str, " msg = ", e.getMessage()), null, 8);
            } catch (Resources.NotFoundException e2) {
                LogUtil.w$default(LogUtil.TAG_STATUSBAR, TAG, CursorUtil$$ExternalSyntheticOutline0.m("load icon error package = ", str, " msg = ", e2.getMessage()), null, 8);
            }
        }
        return null;
    }

    public static String chipCardStopId(LiveAlertChipModel liveAlertChipModel) {
        ChipCardModel chipCardModel;
        Pair<String, Function1> positivePair;
        OngoingActivityChipModel model = liveAlertChipModel.getModel();
        OngoingActivityChipModel.Active active = model instanceof OngoingActivityChipModel.Active ? (OngoingActivityChipModel.Active) model : null;
        if (active == null || (chipCardModel = active.getChipCardModel()) == null || (positivePair = chipCardModel.getPositivePair()) == null) {
            return null;
        }
        return positivePair.getFirst();
    }

    public final StateFlow getLocale() {
        return this.locale;
    }

    public final StateFlow getStatusBarChips() {
        return this.statusBarChips;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.jvm.functions.Function1 getStopAction(java.lang.String r5) {
        /*
            r4 = this;
            kotlinx.coroutines.flow.StateFlow r4 = r4.internalChips
            java.lang.Object r4 = r4.getValue()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        Lc:
            boolean r0 = r4.hasNext()
            r1 = 0
            if (r0 == 0) goto L8c
            java.lang.Object r0 = r4.next()
            com.oplus.systemui.statusbar.seeding.LiveAlertChipModel r0 = (com.oplus.systemui.statusbar.seeding.LiveAlertChipModel) r0
            com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel r2 = r0.getModel()
            boolean r3 = r2 instanceof com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Active
            if (r3 == 0) goto L24
            com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Active r2 = (com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Active) r2
            goto L25
        L24:
            r2 = r1
        L25:
            if (r2 != 0) goto L29
        L27:
            r0 = r1
            goto L89
        L29:
            com.android.systemui.statusbar.chips.ui.model.ChipCardModel r2 = r2.getChipCardModel()
            if (r2 == 0) goto L27
            kotlin.Pair r2 = r2.getPositivePair()
            if (r2 != 0) goto L36
            goto L27
        L36:
            java.lang.Object r3 = r2.getFirst()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r5)
            if (r3 == 0) goto L47
            java.lang.Object r0 = r2.getSecond()
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L89
        L47:
            com.oplus.systemui.statusbar.seeding.OplusLiveAlertViewModel$OplusChipType r0 = r0.getChipType()
            com.oplus.systemui.statusbar.seeding.OplusLiveAlertViewModel$OplusChipType r3 = com.oplus.systemui.statusbar.seeding.OplusLiveAlertViewModel.OplusChipType.CastToOtherDevice
            if (r0 != r3) goto L27
            com.oplus.systemui.statusbar.seeding.livealert.OplusChipCardModelFactory$ChipStopAction r0 = com.oplus.systemui.statusbar.seeding.livealert.OplusChipCardModelFactory.ChipStopAction.END_CAST_SCREEN_TO_OTHER_DEVICE
            java.lang.String r3 = r0.getStopAction()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r3)
            if (r3 != 0) goto L67
            com.oplus.systemui.statusbar.seeding.livealert.OplusChipCardModelFactory$ChipStopAction r3 = com.oplus.systemui.statusbar.seeding.livealert.OplusChipCardModelFactory.ChipStopAction.END_GENERIC_CAST_TO_OTHER_DEVICE
            java.lang.String r3 = r3.getStopAction()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r3)
            if (r3 == 0) goto L27
        L67:
            java.lang.Object r3 = r2.getFirst()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r0 = r0.getStopAction()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L83
            com.oplus.systemui.statusbar.seeding.livealert.OplusChipCardModelFactory$ChipStopAction r0 = com.oplus.systemui.statusbar.seeding.livealert.OplusChipCardModelFactory.ChipStopAction.END_GENERIC_CAST_TO_OTHER_DEVICE
            java.lang.String r0 = r0.getStopAction()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L27
        L83:
            java.lang.Object r0 = r2.getSecond()
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
        L89:
            if (r0 == 0) goto Lc
            goto L8d
        L8c:
            r0 = r1
        L8d:
            if (r0 != 0) goto L9e
            java.lang.String r4 = "getStopAction: no action for stopId="
            java.lang.String r4 = android.support.v4.content.FileProvider$$ExternalSyntheticOutline0.m(r4, r5)
            r5 = 8
            java.lang.String r2 = "Statusbar"
            java.lang.String r3 = "OplusLiveAlertViewModel"
            com.oplusos.systemui.common.util.LogUtil.w$default(r2, r3, r4, r1, r5)
        L9e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.seeding.OplusLiveAlertViewModel.getStopAction(java.lang.String):kotlin.jvm.functions.Function1");
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onLocaleListChanged() {
        LocaleList locales = this.context.getResources().getConfiguration().getLocales();
        this._locale.setValue(locales.isEmpty() ? Locale.getDefault() : locales.get(0));
    }
}
