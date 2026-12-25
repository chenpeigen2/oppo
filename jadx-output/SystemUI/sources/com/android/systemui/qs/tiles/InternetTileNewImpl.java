package com.android.systemui.qs.tiles;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import androidx.lifecycle.Lifecycle;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.qs.TileDetailsViewModel;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.qs.tiles.dialog.InternetDetailsViewModel;
import com.android.systemui.qs.tiles.dialog.InternetDialogManager;
import com.android.systemui.statusbar.connectivity.AccessPointController;
import com.android.systemui.statusbar.connectivity.AccessPointControllerImpl;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.InternetTileBinder;
import com.android.systemui.statusbar.pipeline.shared.ui.model.InternetTileModel;
import com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.InternetTileViewModel;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class InternetTileNewImpl extends QSTileImpl {
    public static final String TILE_SPEC = "internet";
    private final AccessPointController accessPointController;
    private final InternetDetailsViewModel.Factory internetDetailsViewModelFactory;
    private final InternetDialogManager internetDialogManager;
    private final Handler mainHandler;
    private InternetTileModel model;
    public static final Companion Companion = new Companion();
    private static final Intent WIFI_SETTINGS = new Intent("android.settings.WIFI_SETTINGS");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.InternetTileNewImpl$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Consumer {
        public /* synthetic */ InternetTileNewImpl this$0;

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            this.this$0.model = (InternetTileModel) obj;
            this.this$0.refreshState(null);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.InternetTileNewImpl$handleClick$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public final class RunnableC15081 implements Runnable {
        public /* synthetic */ Expandable $expandable;
        public /* synthetic */ InternetTileNewImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.internetDialogManager.create(true, ((AccessPointControllerImpl) this.this$0.accessPointController).canConfigMobileData(), ((AccessPointControllerImpl) this.this$0.accessPointController).canConfigWifi(), this.$expandable);
        }
    }

    public InternetTileNewImpl(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, InternetTileViewModel internetTileViewModel, InternetDialogManager internetDialogManager, AccessPointController accessPointController, InternetDetailsViewModel.Factory factory) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.mainHandler = handler;
        this.internetDialogManager = internetDialogManager;
        this.accessPointController = accessPointController;
        this.internetDetailsViewModelFactory = factory;
        this.model = (InternetTileModel) internetTileViewModel.getTileModel().getValue();
        InternetTileBinder internetTileBinder = InternetTileBinder.INSTANCE;
        Lifecycle lifecycle = getLifecycle();
        StateFlow tileModel = internetTileViewModel.getTileModel();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        internetTileBinder.bind(lifecycle, tileModel, anonymousClass1);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public TileDetailsViewModel getDetailsViewModel() {
        return this.internetDetailsViewModelFactory.create();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        return WIFI_SETTINGS;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.quick_settings_internet_label);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        Handler handler = this.mainHandler;
        RunnableC15081 runnableC15081 = new RunnableC15081();
        runnableC15081.this$0 = this;
        runnableC15081.$expandable = expandable;
        VarHandle.storeStoreFence();
        handler.post(runnableC15081);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        booleanState.label = this.mContext.getResources().getString(R.string.quick_settings_internet_label);
        booleanState.expandedAccessibilityClassName = Button.class.getName();
        this.model.applyTo(booleanState, this.mContext);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.BooleanState newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.forceExpandIcon = true;
        return booleanState;
    }
}
