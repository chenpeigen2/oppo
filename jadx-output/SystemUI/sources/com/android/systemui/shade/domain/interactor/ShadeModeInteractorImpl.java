package com.android.systemui.shade.domain.interactor;

import android.util.Log;
import androidx.compose.ui.Alignment;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.shade.data.repository.ShadeConfigRepository;
import com.android.systemui.shade.shared.flag.DualShadeFlag;
import com.android.systemui.shade.shared.model.ShadeMode;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ShadeModeInteractorImpl implements ShadeModeInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ShadeModeInteractorImpl";
    private final StateFlow isDualShadeEnabled;
    private final StateFlow isFullWidthShade;
    private final StateFlow notificationStackHorizontalAlignment;
    private final ShadeConfigRepository shadeConfigRepository;
    private final StateFlow shadeMode;
    private final TableLogBuffer tableLogBuffer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ShadeModeInteractorImpl(CoroutineScope coroutineScope, ShadeConfigRepository shadeConfigRepository, TableLogBuffer tableLogBuffer) {
        this.shadeConfigRepository = shadeConfigRepository;
        this.tableLogBuffer = tableLogBuffer;
        DualShadeFlag.INSTANCE.getClass();
        Log.d(TAG, "The Dual Shade feature flag is disabled");
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.isDualShadeEnabled = MutableStateFlow;
        Log.d(TAG, "Shade layout is derived from the legacy config");
        Flow legacyUseSplitShade = shadeConfigRepository.getLegacyUseSplitShade();
        ShadeModeInteractorImpl$special$$inlined$map$1 shadeModeInteractorImpl$special$$inlined$map$1 = new ShadeModeInteractorImpl$special$$inlined$map$1();
        shadeModeInteractorImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = legacyUseSplitShade;
        VarHandle.storeStoreFence();
        Flow flowLogDiffsForTable = DiffableExtensionsKt.logDiffsForTable(shadeModeInteractorImpl$special$$inlined$map$1, tableLogBuffer, "", "isFullWidthShade", shadeConfigRepository.m6666isFullWidthShade());
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.isFullWidthShade = FlowKt.stateIn(flowLogDiffsForTable, coroutineScope, companion.getEagerly(), Boolean.valueOf(shadeConfigRepository.m6666isFullWidthShade()));
        this.shadeMode = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.combine(MutableStateFlow, isFullWidthShade(), new ShadeModeInteractorImpl$shadeMode$1(3, this, ShadeModeInteractorImpl.class, "determineShadeMode", "determineShadeMode(ZZ)Lcom/android/systemui/shade/shared/model/ShadeMode;", 4)), tableLogBuffer, "", getShadeModeInitialValue()), coroutineScope, companion.getEagerly(), getShadeModeInitialValue());
        this.notificationStackHorizontalAlignment = FlowKt.stateIn(FlowKt.combine(getShadeMode(), isFullWidthShade(), shadeConfigRepository.isNotificationShadeOnTopEnd(), new ShadeModeInteractorImpl$notificationStackHorizontalAlignment$1(4, null)), coroutineScope, companion.getEagerly(), Alignment.Companion.getCenterHorizontally());
    }

    private final ShadeMode getShadeModeInitialValue() {
        ((Boolean) this.isDualShadeEnabled.getValue()).getClass();
        boolean zBooleanValue = ((Boolean) isFullWidthShade().getValue()).booleanValue();
        DualShadeFlag.INSTANCE.getClass();
        return zBooleanValue ? ShadeMode.Single.INSTANCE : ShadeMode.Split.INSTANCE;
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeModeInteractor
    public StateFlow getNotificationStackHorizontalAlignment() {
        return this.notificationStackHorizontalAlignment;
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeModeInteractor
    public StateFlow getShadeMode() {
        return this.shadeMode;
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeModeInteractor
    public StateFlow isFullWidthShade() {
        return this.isFullWidthShade;
    }
}
