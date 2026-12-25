package com.android.systemui.qs.panels.domain.interactor;

import com.android.internal.logging.UiEventLogger;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.qs.QSEditEvent;
import com.android.systemui.qs.panels.data.repository.DefaultLargeTilesRepository;
import com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.pipeline.shared.TileSpecKt;
import java.util.Set;
import kotlin.collections.SetsKt___SetsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class IconTilesInteractor {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String LOG_BUFFER_LARGE_TILES_SPECS_CHANGE_TAG = "LargeTilesSpecsChange";
    private final CurrentTilesInteractor currentTilesInteractor;
    private final StateFlow largeTilesSpecs;
    private final LogBuffer logBuffer;
    private final QSPreferencesInteractor preferencesInteractor;
    private final DefaultLargeTilesRepository repo;
    private final CoroutineScope scope;
    private final UiEventLogger uiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public IconTilesInteractor(DefaultLargeTilesRepository defaultLargeTilesRepository, CurrentTilesInteractor currentTilesInteractor, QSPreferencesInteractor qSPreferencesInteractor, UiEventLogger uiEventLogger, LogBuffer logBuffer, CoroutineScope coroutineScope) {
        this.repo = defaultLargeTilesRepository;
        this.currentTilesInteractor = currentTilesInteractor;
        this.preferencesInteractor = qSPreferencesInteractor;
        this.uiEventLogger = uiEventLogger;
        this.logBuffer = logBuffer;
        this.scope = coroutineScope;
        this.largeTilesSpecs = FlowKt.stateIn(FlowKt.onEach(qSPreferencesInteractor.getLargeTilesSpecs(), new IconTilesInteractor$largeTilesSpecs$1(this, null)), coroutineScope, SharingStarted.Companion.getEagerly(), defaultLargeTilesRepository.getDefaultLargeTiles());
    }

    public static final void access$logChange(IconTilesInteractor iconTilesInteractor, Set set) {
        LogBuffer logBuffer = iconTilesInteractor.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        IconTilesInteractor$$ExternalSyntheticLambda0 iconTilesInteractor$$ExternalSyntheticLambda0 = new IconTilesInteractor$$ExternalSyntheticLambda0();
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(LOG_BUFFER_LARGE_TILES_SPECS_CHANGE_TAG, logLevel, iconTilesInteractor$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(set.toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void addLargeTile(TileSpec tileSpec) {
        this.preferencesInteractor.setLargeTilesSpecs(SetsKt___SetsKt.plus((Set<? extends TileSpec>) this.largeTilesSpecs.getValue(), tileSpec));
    }

    public final StateFlow getLargeTilesSpecs() {
        return this.largeTilesSpecs;
    }

    public final boolean isIconTile(TileSpec tileSpec) {
        return !((Set) this.largeTilesSpecs.getValue()).contains(tileSpec);
    }

    public final void removeLargeTiles(Set<? extends TileSpec> set) {
        this.preferencesInteractor.removeLargeTilesSpecs(set);
    }

    public final void resetToDefault() {
        this.preferencesInteractor.setLargeTilesSpecs(this.repo.getDefaultLargeTiles());
    }

    public final void resize(TileSpec tileSpec, boolean z) {
        if (this.currentTilesInteractor.getCurrentTilesSpecs().contains(tileSpec)) {
            boolean zContains = ((Set) this.largeTilesSpecs.getValue()).contains(tileSpec);
            if (z && zContains) {
                this.preferencesInteractor.setLargeTilesSpecs(SetsKt___SetsKt.minus((Set<? extends TileSpec>) this.largeTilesSpecs.getValue(), tileSpec));
                this.uiEventLogger.log(QSEditEvent.QS_EDIT_RESIZE_SMALL, 0, TileSpecKt.getMetricSpec(tileSpec));
            } else {
                if (z || zContains) {
                    return;
                }
                this.preferencesInteractor.setLargeTilesSpecs(SetsKt___SetsKt.plus((Set<? extends TileSpec>) this.largeTilesSpecs.getValue(), tileSpec));
                this.uiEventLogger.log(QSEditEvent.QS_EDIT_RESIZE_LARGE, 0, TileSpecKt.getMetricSpec(tileSpec));
            }
        }
    }

    public final void setLargeTiles(Set<? extends TileSpec> set) {
        this.preferencesInteractor.setLargeTilesSpecs(set);
    }
}
