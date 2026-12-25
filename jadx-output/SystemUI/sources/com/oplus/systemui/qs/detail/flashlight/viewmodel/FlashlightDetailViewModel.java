package com.oplus.systemui.qs.detail.flashlight.viewmodel;

import android.os.Handler;
import android.util.Log;
import android.view.View;
import com.android.systemui.R;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.qs.pipeline.data.repository.SuperPowerSaveRepository;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.FlashlightController;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl;
import com.android.systemui.statusbar.policy.FlashlightMemoryLevelController;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.detail.flashlight.FlashlightCardSwipeTouchHelper;
import com.oplus.systemui.qs.detail.flashlight.FlashlightDetailCommandDispatcher;
import com.oplus.systemui.qs.detail.flashlight.OplusFlashlightDetailCommandDispatcher;
import com.oplus.systemui.qs.detail.flashlight.ProgressRenderMode;
import com.oplus.systemui.qs.detail.flashlight.ProgressSyncState;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.flashlight.OplusFlashLightLevelHelper;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FlashlightDetailViewModel {
    public static final Companion Companion = new Companion();
    private static final String TAG = "FlashlightDetailViewModel";
    private final MutableStateFlow _flashlightEnabled;
    private final MutableStateFlow _progressSyncState;
    private final MutableStateFlow _torchRestrict;
    private final FlashlightCardSwipeTouchHelper cardSwipeTouchHelper;
    private final FlashlightDetailCommandDispatcher commandDispatcher;
    private final FlashlightDetailViewModel$flashlightCallback$1 flashlightCallback;
    private final FlashlightController flashlightController;
    private final StateFlow flashlightEnabled;
    public int flashlightLevel;
    public boolean levelCallbackBlocked;
    private final Handler mainHandler;
    private final FlashlightMemoryLevelController memoryLevelController;
    private final StateFlow progressSyncState;
    private final Flow restrictTip;
    private final SuperPowerSaveRepository superPowerSaveRepository;
    public float temporaryHorizontal;
    public float temporaryVertical;
    private final MutableSharedFlow trackingEndedSignal;
    private final Flow unblockLevelCallback;
    private final Flow verticalMaxProgress;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory {
        FlashlightDetailViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.detail.flashlight.viewmodel.FlashlightDetailViewModel$reattachCard$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ FlashlightDetailViewModel this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FlashlightDetailViewModel.access$onCardClicked(this.this$0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.detail.flashlight.viewmodel.FlashlightDetailViewModel$updateShowLevel$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC22071 implements Runnable {
        public /* synthetic */ int $level;
        public /* synthetic */ FlashlightDetailViewModel this$0;

        @Override // java.lang.Runnable
        public final void run() {
            FlashlightDetailViewModel.access$applyShowLevelOnMainThread(this.this$0, this.$level);
        }
    }

    public FlashlightDetailViewModel(FlashlightController flashlightController, FlashlightMemoryLevelController flashlightMemoryLevelController, FlashlightDetailCommandDispatcher flashlightDetailCommandDispatcher, SuperPowerSaveRepository superPowerSaveRepository, Handler handler) {
        this.flashlightController = flashlightController;
        this.memoryLevelController = flashlightMemoryLevelController;
        this.commandDispatcher = flashlightDetailCommandDispatcher;
        this.superPowerSaveRepository = superPowerSaveRepository;
        this.mainHandler = handler;
        this.flashlightLevel = flashlightController.getFlashlightLevel();
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.valueOf(((FlashlightControllerImpl) flashlightController).isEnabled()));
        this._flashlightEnabled = MutableStateFlow;
        this.flashlightEnabled = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(0);
        this._torchRestrict = MutableStateFlow2;
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(new ProgressSyncState(0.0f, 0.0f, ProgressRenderMode.Immediate.INSTANCE));
        this._progressSyncState = MutableStateFlow3;
        this.progressSyncState = FlowKt.asStateFlow(MutableStateFlow3);
        this.restrictTip = FlowKt.distinctUntilChanged(FlowKt.combine(MutableStateFlow3, MutableStateFlow2, superPowerSaveRepository.getSuperPowerSaveMode(), new FlashlightDetailViewModel$restrictTip$1(this, null)));
        this.verticalMaxProgress = FlowKt.distinctUntilChanged(FlowKt.combine(MutableStateFlow2, superPowerSaveRepository.getSuperPowerSaveMode(), new FlashlightDetailViewModel$verticalMaxProgress$1(this, null)));
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 1, null, 5);
        this.trackingEndedSignal = mutableSharedFlowMutableSharedFlow$default;
        this.unblockLevelCallback = FlowKt.onEach(FlowKt.debounce(mutableSharedFlowMutableSharedFlow$default, 1000L), new FlashlightDetailViewModel$unblockLevelCallback$1(this, null));
        FlashlightDetailViewModel$flashlightCallback$1 flashlightDetailViewModel$flashlightCallback$1 = new FlashlightDetailViewModel$flashlightCallback$1();
        flashlightDetailViewModel$flashlightCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.flashlightCallback = flashlightDetailViewModel$flashlightCallback$1;
        FlashlightCardSwipeTouchHelper.Companion companion = FlashlightCardSwipeTouchHelper.Companion;
        FlashlightDetailViewModel$cardSwipeTouchHelper$1 flashlightDetailViewModel$cardSwipeTouchHelper$1 = new FlashlightDetailViewModel$cardSwipeTouchHelper$1();
        flashlightDetailViewModel$cardSwipeTouchHelper$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.cardSwipeTouchHelper = companion.create(flashlightDetailViewModel$cardSwipeTouchHelper$1);
    }

    public static final void access$applyShowLevelOnMainThread(FlashlightDetailViewModel flashlightDetailViewModel, int i) {
        if (flashlightDetailViewModel.levelCallbackBlocked) {
            return;
        }
        flashlightDetailViewModel._flashlightEnabled.setValue(Boolean.valueOf(i > 0));
        if (i == flashlightDetailViewModel.flashlightLevel && i == OplusFlashLightLevelHelper.mapToLevel$default(flashlightDetailViewModel.getHorizontalProgress(), flashlightDetailViewModel.getVerticalProgress())) {
            return;
        }
        flashlightDetailViewModel.flashlightLevel = i;
        if (i != OplusFlashLightLevelHelper.mapToLevel$default(flashlightDetailViewModel.getHorizontalProgress(), flashlightDetailViewModel.getVerticalProgress())) {
            flashlightDetailViewModel.loadMemorySwipeProgress(ProgressRenderMode.DefaultAnimated.INSTANCE);
        } else {
            flashlightDetailViewModel.cardSwipeTouchHelper.setInitialProgress(flashlightDetailViewModel.getHorizontalProgress(), flashlightDetailViewModel.getVerticalProgress());
            flashlightDetailViewModel.syncProgressToUi(flashlightDetailViewModel.getHorizontalProgress(), flashlightDetailViewModel.getVerticalProgress(), ProgressRenderMode.DefaultAnimated.INSTANCE, false);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            KeyguardService$$ExternalSyntheticOutline0.m(flashlightDetailViewModel.flashlightLevel, "applyShowLevelOnMainThread: restore progress level=", "FlashlightDetailViewModel-->", "SystemUi--QuickSettings");
        }
    }

    public static final void access$onCardClicked(FlashlightDetailViewModel flashlightDetailViewModel) {
        Pair pair;
        boolean zBooleanValue = ((Boolean) flashlightDetailViewModel._flashlightEnabled.getValue()).booleanValue();
        boolean z = !zBooleanValue;
        flashlightDetailViewModel._flashlightEnabled.setValue(Boolean.valueOf(z));
        if (zBooleanValue) {
            if (flashlightDetailViewModel.getVerticalProgress() > 0.0f) {
                flashlightDetailViewModel.memoryLevelController.saveMemoryFlashlightSwipeProgress(flashlightDetailViewModel.getHorizontalProgress(), flashlightDetailViewModel.getVerticalProgress());
            } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "FlashlightDetailViewModel-->onCardClicked: skip save memory, verticalProgress=0");
            }
            pair = TuplesKt.to(Float.valueOf(flashlightDetailViewModel.getHorizontalProgress()), Float.valueOf(0.0f));
        } else {
            float f = flashlightDetailViewModel.temporaryHorizontal;
            float f2 = flashlightDetailViewModel.temporaryVertical;
            pair = (flashlightDetailViewModel.superPowerSaveRepository.getInSuperPowerSaveMode() || ((Number) flashlightDetailViewModel._torchRestrict.getValue()).intValue() > 0) ? TuplesKt.to(Float.valueOf(1.0f), Float.valueOf(RangesKt___RangesKt.coerceIn(f2, 0.0f, flashlightDetailViewModel.currentVerticalMaxProgress()))) : TuplesKt.to(Float.valueOf(f), Float.valueOf(f2));
        }
        float fFloatValue = ((Number) pair.component1()).floatValue();
        float fFloatValue2 = ((Number) pair.component2()).floatValue();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            KeyguardVFXController$$ExternalSyntheticOutline0.m(NotificationPanelViewController$$ExternalSyntheticOutline0.m("onCardClicked. ", z, ". h = ", fFloatValue, ", v = "), fFloatValue2, "FlashlightDetailViewModel-->", "SystemUi--QuickSettings");
        }
        flashlightDetailViewModel.flashlightLevel = OplusFlashLightLevelHelper.mapToLevel$default(fFloatValue, fFloatValue2);
        flashlightDetailViewModel.cardSwipeTouchHelper.setInitialProgress(fFloatValue, fFloatValue2);
        flashlightDetailViewModel.syncProgressToUi(fFloatValue, fFloatValue2, ProgressRenderMode.DefaultAnimated.INSTANCE, false);
        flashlightDetailViewModel.commandDispatcher.setFlashlightEnable(z);
    }

    public static final void access$onCardSwipeProgress(FlashlightDetailViewModel flashlightDetailViewModel, float f, float f2) {
        Integer num = ((f2 < 1.0f || flashlightDetailViewModel.getVerticalProgress() >= 1.0f) && (!FeatureOption.isSupportMultiModeFlashLight || f < 1.0f || flashlightDetailViewModel.getHorizontalProgress() >= 1.0f)) ? null : 68;
        flashlightDetailViewModel.syncProgressToUi(f, f2, ProgressRenderMode.Immediate.INSTANCE, false);
        int iCoerceIn = RangesKt___RangesKt.coerceIn(OplusFlashLightLevelHelper.mapToLevel$default(f, RangesKt___RangesKt.coerceIn(f2, 0.0f, flashlightDetailViewModel.currentVerticalMaxProgress())), 0, OplusFlashLightLevelHelper.INSTANCE.getMaxFlashLightLevel());
        if (iCoerceIn != flashlightDetailViewModel.flashlightLevel) {
            flashlightDetailViewModel.flashlightLevel = iCoerceIn;
        }
        if (iCoerceIn == 0) {
            flashlightDetailViewModel._flashlightEnabled.setValue(Boolean.FALSE);
            flashlightDetailViewModel.commandDispatcher.setFlashlightEnable(false);
        }
        if (iCoerceIn >= 1) {
            flashlightDetailViewModel._flashlightEnabled.setValue(Boolean.TRUE);
            flashlightDetailViewModel.commandDispatcher.setFlashlightLevel(iCoerceIn, num);
        }
    }

    public static final void access$onCardSwipeTrackingEnded(FlashlightDetailViewModel flashlightDetailViewModel) {
        flashlightDetailViewModel.levelCallbackBlocked = true;
        ((OplusFlashlightDetailCommandDispatcher) flashlightDetailViewModel.commandDispatcher).flushPendingLevelOnTrackingEnded();
        flashlightDetailViewModel.trackingEndedSignal.tryEmit(Unit.INSTANCE);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "FlashlightDetailViewModel-->onCardSwipeTrackingEnded: 1000ms");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getHorizontalProgress() {
        return ((ProgressSyncState) this._progressSyncState.getValue()).getHorizontalProgress();
    }

    public static /* synthetic */ void getUnblockLevelCallback$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getVerticalProgress() {
        return ((ProgressSyncState) this._progressSyncState.getValue()).getVerticalProgress();
    }

    public static float resolveVerticalMax(int i, boolean z) {
        float fCoerceIn = i > 0 ? FeatureOption.isSupportMultiModeFlashLight ? RangesKt___RangesKt.coerceIn((i - 1.0f) / 10.0f, 0.1f, 1.0f) : 0.5f : 1.0f;
        if (!z || fCoerceIn <= 0.5f) {
            return fCoerceIn;
        }
        return 0.5f;
    }

    public final Integer currentRestrictTip() {
        float verticalProgress = getVerticalProgress();
        boolean inSuperPowerSaveMode = this.superPowerSaveRepository.getInSuperPowerSaveMode();
        int iIntValue = ((Number) this._torchRestrict.getValue()).intValue();
        if (verticalProgress < currentVerticalMaxProgress()) {
            return null;
        }
        if (inSuperPowerSaveMode) {
            return Integer.valueOf(R.string.qs_flashlight_super_power_saving);
        }
        if (iIntValue > 0) {
            return Integer.valueOf(R.string.qs_flashlight_high_temperature);
        }
        return null;
    }

    public final float currentVerticalMaxProgress() {
        return resolveVerticalMax(((Number) this._torchRestrict.getValue()).intValue(), this.superPowerSaveRepository.getInSuperPowerSaveMode());
    }

    public final FlashlightCardSwipeTouchHelper getCardSwipeTouchHelper() {
        return this.cardSwipeTouchHelper;
    }

    public final StateFlow getFlashlightEnabled() {
        return this.flashlightEnabled;
    }

    public final StateFlow getProgressSyncState() {
        return this.progressSyncState;
    }

    public final Flow getRestrictTip() {
        return this.restrictTip;
    }

    public final Flow getUnblockLevelCallback() {
        return this.unblockLevelCallback;
    }

    public final Flow getVerticalMaxProgress() {
        return this.verticalMaxProgress;
    }

    public final void loadMemorySwipeProgress(ProgressRenderMode progressRenderMode) {
        Pair<Float, Float> pairQueryMemoryFlashlightSwipeProgress = this.memoryLevelController.queryMemoryFlashlightSwipeProgress();
        float fFloatValue = ((Number) pairQueryMemoryFlashlightSwipeProgress.component1()).floatValue();
        float fFloatValue2 = ((Number) pairQueryMemoryFlashlightSwipeProgress.component2()).floatValue();
        this.temporaryHorizontal = fFloatValue;
        this.temporaryVertical = fFloatValue2;
        Pair<Float, Float> pairMapFromLevel = this.flashlightLevel != OplusFlashLightLevelHelper.mapToLevel$default(fFloatValue, fFloatValue2) ? OplusFlashLightLevelHelper.INSTANCE.mapFromLevel(this.flashlightLevel) : TuplesKt.to(Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2));
        this.cardSwipeTouchHelper.setInitialProgress(pairMapFromLevel.getFirst().floatValue(), pairMapFromLevel.getSecond().floatValue());
        syncProgressToUi(pairMapFromLevel.getFirst().floatValue(), pairMapFromLevel.getSecond().floatValue(), progressRenderMode, true);
    }

    public final void onCreate() {
        loadMemorySwipeProgress(ProgressRenderMode.Immediate.INSTANCE);
        ((FlashlightControllerImpl) this.flashlightController).addCallback(this.flashlightCallback);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "FlashlightDetailViewModel-->".concat("onCreate: level=" + this.flashlightLevel + " enabled=" + this._flashlightEnabled.getValue()));
        }
    }

    public final void onDestroy() {
        ((FlashlightControllerImpl) this.flashlightController).removeCallback(this.flashlightCallback);
        if (getVerticalProgress() > 0.0f) {
            this.memoryLevelController.saveMemoryFlashlightSwipeProgress(getHorizontalProgress(), getVerticalProgress());
        }
        this.cardSwipeTouchHelper.detach();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "FlashlightDetailViewModel-->onDestroy");
        }
    }

    public final void reattachCard(View view) {
        this.cardSwipeTouchHelper.attachTo(view);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        view.setOnClickListener(anonymousClass1);
        this.cardSwipeTouchHelper.setInitialProgress(getHorizontalProgress(), getVerticalProgress());
        this.cardSwipeTouchHelper.setVerticalMaxProgress(currentVerticalMaxProgress());
    }

    public final void syncProgressToUi(float f, float f2, ProgressRenderMode progressRenderMode, boolean z) {
        if (!((Boolean) this._flashlightEnabled.getValue()).booleanValue() && f2 == 0.0f && z) {
            return;
        }
        this._progressSyncState.setValue(new ProgressSyncState(f, f2, progressRenderMode));
    }

    public final void updateShowLevel(int i) {
        Handler handler = this.mainHandler;
        RunnableC22071 runnableC22071 = new RunnableC22071();
        runnableC22071.this$0 = this;
        runnableC22071.$level = i;
        VarHandle.storeStoreFence();
        handler.post(runnableC22071);
    }
}
