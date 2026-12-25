package com.android.systemui.qs.tiles;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.impl.notes.domain.interactor.NotesTileDataInteractor;
import com.android.systemui.qs.tiles.impl.notes.domain.interactor.NotesTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.notes.domain.model.NotesTileModel;
import com.android.systemui.qs.tiles.impl.notes.ui.mapper.NotesTileMapper;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NotesTile extends QSTileImpl {
    public static final Companion Companion = new Companion();
    public static final String TILE_SPEC = "notes";
    private final ActivityStarter activityStarter;
    private final Looper backgroundLooper;
    private final Lazy config$delegate;
    private final NotesTileDataInteractor dataInteractor;
    private final FalsingManager falsingManager;
    private final QSHost host;
    private final Handler mainHandler;
    private final MetricsLogger metricsLogger;
    private final QSLogger qsLogger;
    private final dagger.Lazy qsTileConfigProvider;
    private final StatusBarStateController statusBarStateController;
    private final NotesTileMapper tileMapper;
    public QSTileState tileState;
    private final QsEventLogger uiEventLogger;
    private final NotesTileUserActionInteractor userActionInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public NotesTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, dagger.Lazy lazy, NotesTileDataInteractor notesTileDataInteractor, NotesTileMapper notesTileMapper, NotesTileUserActionInteractor notesTileUserActionInteractor) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.host = qSHost;
        this.uiEventLogger = qsEventLogger;
        this.backgroundLooper = looper;
        this.mainHandler = handler;
        this.falsingManager = falsingManager;
        this.metricsLogger = metricsLogger;
        this.statusBarStateController = statusBarStateController;
        this.activityStarter = activityStarter;
        this.qsLogger = qSLogger;
        this.qsTileConfigProvider = lazy;
        this.dataInteractor = notesTileDataInteractor;
        this.tileMapper = notesTileMapper;
        this.userActionInteractor = notesTileUserActionInteractor;
        NotesTile$$ExternalSyntheticLambda0 notesTile$$ExternalSyntheticLambda0 = new NotesTile$$ExternalSyntheticLambda0();
        notesTile$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.config$delegate = LazyKt__LazyJVMKt.lazy(notesTile$$ExternalSyntheticLambda0);
    }

    private final QSTileConfig getConfig() {
        return (QSTileConfig) this.config$delegate.getValue();
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.Icon getDefaultIcon() {
        return QSTileImpl.ResourceIcon.get(R.drawable.ic_qs_notes);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        return this.userActionInteractor.getLongClickIntent();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(getConfig().getUiConfig().getLabelRes());
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        this.userActionInteractor.handleClick();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.State state, Object obj) {
        QSTileState map = this.tileMapper.map(getConfig(), obj instanceof NotesTileModel ? (NotesTileModel) obj : this.dataInteractor.getCurrentTileModel());
        this.tileState = map;
        if (state != null) {
            if (map == null) {
                map = null;
            }
            state.state = map.getActivationState().getLegacyState();
            QSTileState qSTileState = this.tileState;
            if (qSTileState == null) {
                qSTileState = null;
            }
            Integer resId = ((Icon.Loaded) qSTileState.getIcon()).getResId();
            state.icon = QSTileImpl.maybeLoadResourceIcon(resId != null ? resId.intValue() : R.drawable.ic_qs_notes, this.mContext);
            QSTileState qSTileState2 = this.tileState;
            if (qSTileState2 == null) {
                qSTileState2 = null;
            }
            state.label = qSTileState2.getLabel();
            QSTileState qSTileState3 = this.tileState;
            if (qSTileState3 == null) {
                qSTileState3 = null;
            }
            state.contentDescription = qSTileState3.getContentDescription();
            QSTileState qSTileState4 = this.tileState;
            state.expandedAccessibilityClassName = (qSTileState4 != null ? qSTileState4 : null).getExpandedAccessibilityClassName();
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        return this.dataInteractor.isAvailable();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.State newTileState() {
        QSTile.State state = new QSTile.State();
        state.state = 1;
        return state;
    }
}
