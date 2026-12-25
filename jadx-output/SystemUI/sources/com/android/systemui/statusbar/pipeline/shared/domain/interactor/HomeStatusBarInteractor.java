package com.android.systemui.statusbar.pipeline.shared.domain.interactor;

import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardOcclusionInteractor;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.EnumDiffable;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.log.table.TableLogBufferFactory;
import com.android.systemui.log.table.TableRowLogger;
import com.android.systemui.statusbar.disableflags.domain.interactor.DisableFlagsInteractor;
import com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.CarrierConfigInteractor;
import com.android.systemui.statusbar.window.data.repository.StatusBarWindowStatePerDisplayRepository;
import com.android.systemui.statusbar.window.shared.model.StatusBarWindowState;
import java.lang.invoke.VarHandle;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HomeStatusBarInteractor {
    private final Flow defaultDataSubConfigShowOperatorView;
    private final StateFlow isLockscreenCameraLaunching;
    private final Flow isLockscreenCameraShowingAndNoStatusBar;
    private final StateFlow isSecureCameraLaunchingOverKeyguard;
    private final Flow isSecureCameraShowingAndNoStatusBar;
    private final Flow shouldHideStatusBarForLockscreenCamera;
    private final Flow shouldHideStatusBarForSecureCamera;
    private final Flow shouldShowOperatorName;
    private final TableLogBuffer tableLogger;
    private final Flow visibilityViaDisableFlags;
    private final StateFlow windowState;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    final class LockscreenCameraEventType implements EnumDiffable {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LockscreenCameraEventType[] $VALUES;
        public static final LockscreenCameraEventType LockscreenCameraActive;
        public static final LockscreenCameraEventType LockscreenCameraInactive;
        public static final LockscreenCameraEventType StatusBarWindowShown;
        private final String columnName = "lockscreenCameraEventType";
        private final Function0 valueFetcher;

        static {
            LockscreenCameraEventType lockscreenCameraEventType = new LockscreenCameraEventType("LockscreenCameraActive", 0);
            LockscreenCameraActive = lockscreenCameraEventType;
            LockscreenCameraEventType lockscreenCameraEventType2 = new LockscreenCameraEventType("LockscreenCameraInactive", 1);
            LockscreenCameraInactive = lockscreenCameraEventType2;
            LockscreenCameraEventType lockscreenCameraEventType3 = new LockscreenCameraEventType("StatusBarWindowShown", 2);
            StatusBarWindowShown = lockscreenCameraEventType3;
            LockscreenCameraEventType[] lockscreenCameraEventTypeArr = {lockscreenCameraEventType, lockscreenCameraEventType2, lockscreenCameraEventType3};
            $VALUES = lockscreenCameraEventTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(lockscreenCameraEventTypeArr);
        }

        public LockscreenCameraEventType(String str, int i) {
            HomeStatusBarInteractor$SecureCameraEventType$$ExternalSyntheticLambda0 homeStatusBarInteractor$SecureCameraEventType$$ExternalSyntheticLambda0 = new HomeStatusBarInteractor$SecureCameraEventType$$ExternalSyntheticLambda0(1);
            homeStatusBarInteractor$SecureCameraEventType$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.valueFetcher = homeStatusBarInteractor$SecureCameraEventType$$ExternalSyntheticLambda0;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static LockscreenCameraEventType valueOf(String str) {
            return (LockscreenCameraEventType) Enum.valueOf(LockscreenCameraEventType.class, str);
        }

        public static LockscreenCameraEventType[] values() {
            return (LockscreenCameraEventType[]) $VALUES.clone();
        }

        @Override // com.android.systemui.log.table.EnumDiffable
        public String getColumnName() {
            return this.columnName;
        }

        @Override // com.android.systemui.log.table.EnumDiffable
        public Function0 getValueFetcher() {
            return this.valueFetcher;
        }

        @Override // com.android.systemui.log.table.EnumDiffable, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logDiffs(Object obj, TableRowLogger tableRowLogger) {
            super.logDiffs(obj, tableRowLogger);
        }

        @Override // com.android.systemui.log.table.EnumDiffable, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
            super.logFull(tableRowLogger);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    final class SecureCameraEventType implements EnumDiffable {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SecureCameraEventType[] $VALUES;
        public static final SecureCameraEventType SecureCameraActive;
        public static final SecureCameraEventType SecureCameraInactive;
        public static final SecureCameraEventType StatusBarWindowChanged;
        private final String columnName = "secureCameraEventType";
        private final Function0 valueFetcher;

        static {
            SecureCameraEventType secureCameraEventType = new SecureCameraEventType("SecureCameraActive", 0);
            SecureCameraActive = secureCameraEventType;
            SecureCameraEventType secureCameraEventType2 = new SecureCameraEventType("SecureCameraInactive", 1);
            SecureCameraInactive = secureCameraEventType2;
            SecureCameraEventType secureCameraEventType3 = new SecureCameraEventType("StatusBarWindowChanged", 2);
            StatusBarWindowChanged = secureCameraEventType3;
            SecureCameraEventType[] secureCameraEventTypeArr = {secureCameraEventType, secureCameraEventType2, secureCameraEventType3};
            $VALUES = secureCameraEventTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(secureCameraEventTypeArr);
        }

        public SecureCameraEventType(String str, int i) {
            HomeStatusBarInteractor$SecureCameraEventType$$ExternalSyntheticLambda0 homeStatusBarInteractor$SecureCameraEventType$$ExternalSyntheticLambda0 = new HomeStatusBarInteractor$SecureCameraEventType$$ExternalSyntheticLambda0(0);
            homeStatusBarInteractor$SecureCameraEventType$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.valueFetcher = homeStatusBarInteractor$SecureCameraEventType$$ExternalSyntheticLambda0;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static SecureCameraEventType valueOf(String str) {
            return (SecureCameraEventType) Enum.valueOf(SecureCameraEventType.class, str);
        }

        public static SecureCameraEventType[] values() {
            return (SecureCameraEventType[]) $VALUES.clone();
        }

        @Override // com.android.systemui.log.table.EnumDiffable
        public String getColumnName() {
            return this.columnName;
        }

        @Override // com.android.systemui.log.table.EnumDiffable
        public Function0 getValueFetcher() {
            return this.valueFetcher;
        }

        @Override // com.android.systemui.log.table.EnumDiffable, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logDiffs(Object obj, TableRowLogger tableRowLogger) {
            super.logDiffs(obj, tableRowLogger);
        }

        @Override // com.android.systemui.log.table.EnumDiffable, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
            super.logFull(tableRowLogger);
        }
    }

    public HomeStatusBarInteractor(int i, CoroutineScope coroutineScope, StatusBarWindowStatePerDisplayRepository statusBarWindowStatePerDisplayRepository, AirplaneModeInteractor airplaneModeInteractor, CarrierConfigInteractor carrierConfigInteractor, DisableFlagsInteractor disableFlagsInteractor, KeyguardInteractor keyguardInteractor, KeyguardOcclusionInteractor keyguardOcclusionInteractor, TableLogBufferFactory tableLogBufferFactory, OplusHomeStatusBarInteractorEx oplusHomeStatusBarInteractorEx) {
        TableLogBuffer orCreate = tableLogBufferFactory.getOrCreate("HomeStatusBarInteractor[" + i + "]", 100);
        this.tableLogger = orCreate;
        StateFlow disableFlags = disableFlagsInteractor.getDisableFlags();
        HomeStatusBarInteractor$special$$inlined$map$1 homeStatusBarInteractor$special$$inlined$map$1 = new HomeStatusBarInteractor$special$$inlined$map$1();
        homeStatusBarInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = disableFlags;
        homeStatusBarInteractor$special$$inlined$map$1.$interactorEx$inlined = oplusHomeStatusBarInteractorEx;
        VarHandle.storeStoreFence();
        this.visibilityViaDisableFlags = homeStatusBarInteractor$special$$inlined$map$1;
        Flow flowTransformLatest = FlowKt.transformLatest(carrierConfigInteractor.getDefaultDataSubscriptionCarrierConfig(), new HomeStatusBarInteractor$special$$inlined$flatMapLatest$1(3, null));
        this.defaultDataSubConfigShowOperatorView = flowTransformLatest;
        this.shouldShowOperatorName = FlowKt.combine(flowTransformLatest, airplaneModeInteractor.isAirplaneMode(), new HomeStatusBarInteractor$shouldShowOperatorName$1(3, null));
        StateFlow windowState = statusBarWindowStatePerDisplayRepository.getWindowState();
        StatusBarWindowState statusBarWindowState = StatusBarWindowState.Showing;
        Flow flowLogDiffsForTable = DiffableExtensionsKt.logDiffsForTable(windowState, orCreate, "", statusBarWindowState);
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowLogDiffsForTable, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), statusBarWindowState);
        this.windowState = stateFlowStateIn;
        Flow flowIsSecureCameraActive = keyguardInteractor.isSecureCameraActive();
        int i2 = 0;
        HomeStatusBarInteractor$special$$inlined$map$2 homeStatusBarInteractor$special$$inlined$map$2 = new HomeStatusBarInteractor$special$$inlined$map$2(i2);
        homeStatusBarInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = flowIsSecureCameraActive;
        VarHandle.storeStoreFence();
        HomeStatusBarInteractor$special$$inlined$map$3 homeStatusBarInteractor$special$$inlined$map$3 = new HomeStatusBarInteractor$special$$inlined$map$3(i2);
        homeStatusBarInteractor$special$$inlined$map$3.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        Flow flowLogDiffsForTable2 = DiffableExtensionsKt.logDiffsForTable(FlowKt.merge(homeStatusBarInteractor$special$$inlined$map$2, homeStatusBarInteractor$special$$inlined$map$3), orCreate, "", SecureCameraEventType.StatusBarWindowChanged);
        int i3 = 1;
        HomeStatusBarInteractor$special$$inlined$map$2 homeStatusBarInteractor$special$$inlined$map$22 = new HomeStatusBarInteractor$special$$inlined$map$2(i3);
        homeStatusBarInteractor$special$$inlined$map$22.$this_unsafeTransform$inlined = flowLogDiffsForTable2;
        VarHandle.storeStoreFence();
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        Boolean bool = Boolean.FALSE;
        StateFlow stateFlowStateIn2 = FlowKt.stateIn(homeStatusBarInteractor$special$$inlined$map$22, coroutineScope, sharingStartedWhileSubscribed$default, bool);
        this.isSecureCameraLaunchingOverKeyguard = stateFlowStateIn2;
        Flow flowCombine = FlowKt.combine(keyguardInteractor.isSecureCameraActive(), keyguardOcclusionInteractor.isKeyguardOccluded(), stateFlowStateIn, new HomeStatusBarInteractor$isSecureCameraShowingAndNoStatusBar$1(4, null));
        this.isSecureCameraShowingAndNoStatusBar = flowCombine;
        this.shouldHideStatusBarForSecureCamera = FlowKt.combine(stateFlowStateIn2, flowCombine, new HomeStatusBarInteractor$shouldHideStatusBarForSecureCamera$1(3, null));
        Flow flowIsLockscreenCameraActive = keyguardInteractor.isLockscreenCameraActive();
        int i4 = 2;
        HomeStatusBarInteractor$special$$inlined$map$2 homeStatusBarInteractor$special$$inlined$map$23 = new HomeStatusBarInteractor$special$$inlined$map$2(i4);
        homeStatusBarInteractor$special$$inlined$map$23.$this_unsafeTransform$inlined = flowIsLockscreenCameraActive;
        VarHandle.storeStoreFence();
        HomeStatusBarInteractor$special$$inlined$map$3 homeStatusBarInteractor$special$$inlined$map$32 = new HomeStatusBarInteractor$special$$inlined$map$3(i3);
        homeStatusBarInteractor$special$$inlined$map$32.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        HomeStatusBarInteractor$special$$inlined$map$3 homeStatusBarInteractor$special$$inlined$map$33 = new HomeStatusBarInteractor$special$$inlined$map$3(i4);
        homeStatusBarInteractor$special$$inlined$map$33.$this_unsafeTransform$inlined = homeStatusBarInteractor$special$$inlined$map$32;
        VarHandle.storeStoreFence();
        Flow flowLogDiffsForTable3 = DiffableExtensionsKt.logDiffsForTable(FlowKt.merge(homeStatusBarInteractor$special$$inlined$map$23, homeStatusBarInteractor$special$$inlined$map$33), orCreate, "lockscreen", LockscreenCameraEventType.LockscreenCameraInactive);
        HomeStatusBarInteractor$special$$inlined$map$2 homeStatusBarInteractor$special$$inlined$map$24 = new HomeStatusBarInteractor$special$$inlined$map$2(3);
        homeStatusBarInteractor$special$$inlined$map$24.$this_unsafeTransform$inlined = flowLogDiffsForTable3;
        VarHandle.storeStoreFence();
        StateFlow stateFlowStateIn3 = FlowKt.stateIn(homeStatusBarInteractor$special$$inlined$map$24, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this.isLockscreenCameraLaunching = stateFlowStateIn3;
        Flow flowCombine2 = FlowKt.combine(keyguardInteractor.isLockscreenCameraActive(), stateFlowStateIn, new HomeStatusBarInteractor$isLockscreenCameraShowingAndNoStatusBar$1(3, null));
        this.isLockscreenCameraShowingAndNoStatusBar = flowCombine2;
        this.shouldHideStatusBarForLockscreenCamera = FlowKt.combine(stateFlowStateIn3, flowCombine2, new HomeStatusBarInteractor$shouldHideStatusBarForLockscreenCamera$1(3, null));
    }

    public final Flow getShouldHideStatusBarForLockscreenCamera() {
        return this.shouldHideStatusBarForLockscreenCamera;
    }

    public final Flow getShouldHideStatusBarForSecureCamera() {
        return this.shouldHideStatusBarForSecureCamera;
    }

    public final Flow getShouldShowOperatorName() {
        return this.shouldShowOperatorName;
    }

    public final Flow getVisibilityViaDisableFlags() {
        return this.visibilityViaDisableFlags;
    }
}
