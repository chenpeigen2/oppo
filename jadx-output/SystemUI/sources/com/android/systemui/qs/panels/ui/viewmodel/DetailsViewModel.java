package com.android.systemui.qs.panels.ui.viewmodel;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.qs.TileDetailsViewModel;
import com.android.systemui.qs.QSEvent;
import com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.tiles.dialog.AudioDetailsViewModel;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DetailsViewModel {
    private QSTile _activeTile;
    private final MutableState _activeTileDetails = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
    private final CurrentTilesInteractor currentTilesInteractor;
    private final ShadeModeInteractor shadeModeInteractor;
    private final UiEventLogger uiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.panels.ui.viewmodel.DetailsViewModel$onTileClicked$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Consumer {
        public /* synthetic */ QSTile $currentTile;
        public /* synthetic */ DetailsViewModel this$0;

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            QSTile qSTile;
            TileDetailsViewModel tileDetailsViewModel = (TileDetailsViewModel) obj;
            if (this.this$0._activeTileDetails.getValue() != null && (qSTile = this.this$0._activeTile) != null) {
                this.this$0.getUiEventLogger().logWithInstanceId(QSEvent.QS_DETAILS_CLOSE, 0, qSTile.getMetricsSpec(), qSTile.getInstanceId());
            }
            this.this$0._activeTileDetails.setValue(tileDetailsViewModel);
            this.this$0._activeTile = this.$currentTile;
            this.this$0.getUiEventLogger().logWithInstanceId(QSEvent.QS_DETAILS_OPEN, 0, this.$currentTile.getMetricsSpec(), this.$currentTile.getInstanceId());
        }
    }

    public DetailsViewModel(CurrentTilesInteractor currentTilesInteractor, ShadeModeInteractor shadeModeInteractor, UiEventLogger uiEventLogger) {
        this.currentTilesInteractor = currentTilesInteractor;
        this.shadeModeInteractor = shadeModeInteractor;
        this.uiEventLogger = uiEventLogger;
    }

    public final TileDetailsViewModel getActiveTileDetails() {
        return (TileDetailsViewModel) this._activeTileDetails.getValue();
    }

    public final CurrentTilesInteractor getCurrentTilesInteractor() {
        return this.currentTilesInteractor;
    }

    public final ShadeModeInteractor getShadeModeInteractor() {
        return this.shadeModeInteractor;
    }

    public final UiEventLogger getUiEventLogger() {
        return this.uiEventLogger;
    }

    public final boolean onTileClicked(TileSpec tileSpec) {
        if (!this.shadeModeInteractor.isDualShade()) {
            return false;
        }
        Object obj = null;
        if (tileSpec == null) {
            this._activeTileDetails.setValue(null);
            return false;
        }
        Iterator<T> it = this.currentTilesInteractor.getCurrentQSTiles().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((QSTile) next).getTileSpec(), tileSpec.getSpec())) {
                obj = next;
                break;
            }
        }
        QSTile qSTile = (QSTile) obj;
        if (qSTile == null) {
            return false;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$currentTile = qSTile;
        VarHandle.storeStoreFence();
        return qSTile.getDetailsViewModel(anonymousClass1);
    }

    public final void onVolumeSettingsButtonClicked(AudioDetailsViewModel audioDetailsViewModel) {
        if (this.shadeModeInteractor.isDualShade()) {
            this._activeTileDetails.setValue(audioDetailsViewModel);
        }
    }
}
