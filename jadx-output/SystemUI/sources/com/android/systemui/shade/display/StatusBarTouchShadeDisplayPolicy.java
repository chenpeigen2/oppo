package com.android.systemui.shade.display;

import androidx.window.area.WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.display.data.repository.DisplayRepository;
import com.android.systemui.shade.domain.interactor.ShadeExpandedStateInteractor;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class StatusBarTouchShadeDisplayPolicy implements ShadeDisplayPolicy, ShadeExpansionIntent {
    private static final Companion Companion = new Companion();
    public static final long EXPANSION_INTENT_EXPIRY;

    @Deprecated
    public static final String TAG = "StatusBarTouchDisplayPolicy";
    private final StateFlow availableDisplayIds;
    private final CoroutineScope backgroundScope;
    private final MutableStateFlow currentDisplayId;
    private final StateFlow displayId;
    private AtomicReference<ShadeExpandedStateInteractor.ShadeElement> latestIntent;
    private final String name = "status_bar_latest_touch";
    private Job removalListener;
    private Job timeoutJob;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getEXPANSION_INTENT_EXPIRY-UwyO8pc, reason: not valid java name */
        public final long m6667getEXPANSION_INTENT_EXPIRYUwyO8pc() {
            return StatusBarTouchShadeDisplayPolicy.EXPANSION_INTENT_EXPIRY;
        }
    }

    static {
        Duration.Companion companion = Duration.Companion;
        EXPANSION_INTENT_EXPIRY = DurationKt.toDuration(2, DurationUnit.SECONDS);
    }

    public StatusBarTouchShadeDisplayPolicy(DisplayRepository displayRepository, CoroutineScope coroutineScope) {
        this.backgroundScope = coroutineScope;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(0);
        this.currentDisplayId = MutableStateFlow;
        this.availableDisplayIds = displayRepository.getDisplayIds();
        this.latestIntent = new AtomicReference<>();
        this.displayId = MutableStateFlow;
    }

    @Override // com.android.systemui.shade.display.ShadeExpansionIntent
    public ShadeExpandedStateInteractor.ShadeElement consumeExpansionIntent() {
        return this.latestIntent.getAndSet(null);
    }

    @Override // com.android.systemui.shade.display.ShadeDisplayPolicy
    public StateFlow getDisplayId() {
        return this.displayId;
    }

    @Override // com.android.systemui.shade.display.ShadeDisplayPolicy
    public String getName() {
        return this.name;
    }

    public final void setExpansionIntentForElement(ShadeExpandedStateInteractor.ShadeElement shadeElement, int i) {
        if (((Set) this.availableDisplayIds.getValue()).contains(Integer.valueOf(i))) {
            this.currentDisplayId.setValue(Integer.valueOf(i));
            if (this.removalListener == null) {
                this.removalListener = CoroutineTracingKt.launchTraced$default(this.backgroundScope, "StatusBarTouchDisplayPolicy#monitorDisplayRemovals", null, null, new StatusBarTouchShadeDisplayPolicy$monitorDisplayRemovals$1(this, null), 6);
            }
        } else {
            WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i, "Cannot update display id to unknown display ", TAG);
        }
        this.latestIntent.set(shadeElement);
        Job job = this.timeoutJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.timeoutJob = CoroutineTracingKt.launchTraced$default(this.backgroundScope, "StatusBarTouchDisplayPolicy#intentTimeout", null, null, new StatusBarTouchShadeDisplayPolicy$updateExpansionIntent$1(this, null), 6);
    }
}
