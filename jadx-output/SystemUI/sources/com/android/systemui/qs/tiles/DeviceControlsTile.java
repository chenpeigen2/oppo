package com.android.systemui.qs.tiles;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.R;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.controls.dagger.ControlsComponent;
import com.android.systemui.controls.management.ControlsListingController;
import com.android.systemui.controls.management.ControlsListingControllerImpl;
import com.android.systemui.controls.ui.ControlsUiControllerImpl;
import com.android.systemui.controls.ui.SelectedItem;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class DeviceControlsTile extends QSTileImpl {
    public static final Companion Companion = new Companion();
    public static final String TILE_SPEC = "controls";
    private final ControlsComponent controlsComponent;
    private final AtomicBoolean hasControlsApps;
    private QSTile.Icon icon;
    private final DeviceControlsTile$listingCallback$1 listingCallback;
    private final PanelInteractor panelInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.DeviceControlsTile$handleClick$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Intent $intent;
        public /* synthetic */ DeviceControlsTile this$0;

        @Override // java.lang.Runnable
        public final void run() {
            boolean z = this.this$0.getState().state == 2;
            boolean z2 = ((ControlsUiControllerImpl) this.this$0.controlsComponent.getControlsUiController().get()).hidden;
            DeviceControlsTile deviceControlsTile = this.this$0;
            if (z2) {
                deviceControlsTile.mActivityStarter.startActivity(this.$intent, true, (ActivityTransitionAnimator.Controller) null, z);
            } else {
                ((PanelInteractorImpl) deviceControlsTile.panelInteractor).collapsePanels();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.DeviceControlsTile$handleDestroy$1, reason: invalid class name and case insensitive filesystem */
    public final class C15071 implements Consumer {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ DeviceControlsTile this$0;

        public /* synthetic */ C15071(int i) {
            this.$r8$classId = i;
        }

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    DeviceControlsTile$listingCallback$1 deviceControlsTile$listingCallback$1 = this.this$0.listingCallback;
                    ControlsListingControllerImpl controlsListingControllerImpl = (ControlsListingControllerImpl) ((ControlsListingController) obj);
                    controlsListingControllerImpl.getClass();
                    controlsListingControllerImpl.removeCallback((ControlsListingController.ControlsListingCallback) deviceControlsTile$listingCallback$1);
                    break;
                default:
                    DeviceControlsTile$listingCallback$1 deviceControlsTile$listingCallback$12 = this.this$0.listingCallback;
                    ControlsListingControllerImpl controlsListingControllerImpl2 = (ControlsListingControllerImpl) ((ControlsListingController) obj);
                    controlsListingControllerImpl2.getClass();
                    controlsListingControllerImpl2.addCallback((ControlsListingController.ControlsListingCallback) deviceControlsTile$listingCallback$12);
                    break;
            }
        }
    }

    public DeviceControlsTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, ControlsComponent controlsComponent, PanelInteractor panelInteractor) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.controlsComponent = controlsComponent;
        this.panelInteractor = panelInteractor;
        this.hasControlsApps = new AtomicBoolean(false);
        DeviceControlsTile$listingCallback$1 deviceControlsTile$listingCallback$1 = new DeviceControlsTile$listingCallback$1();
        deviceControlsTile$listingCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.listingCallback = deviceControlsTile$listingCallback$1;
    }

    public final AtomicBoolean getHasControlsApps() {
        return this.hasControlsApps;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        return null;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public int getMetricsCategory() {
        return 0;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        ControlsComponent controlsComponent = this.controlsComponent;
        return controlsComponent == null ? getState().label : this.mContext.getText(controlsComponent.getTileTitleId());
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        if (getState().state == 0) {
            return;
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(this.mContext, this.controlsComponent.getControlsUiController().get().resolveActivity()));
        intent.addFlags(335544320);
        intent.putExtra("extra_animate", true);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$intent = intent;
        VarHandle.storeStoreFence();
        this.mUiHandler.post(anonymousClass1);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleDestroy() {
        super.handleDestroy();
        Optional<ControlsListingController> controlsListingController = this.controlsComponent.getControlsListingController();
        C15071 c15071 = new C15071(0);
        c15071.this$0 = this;
        VarHandle.storeStoreFence();
        controlsListingController.ifPresent(c15071);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleInitialize() {
        Optional<ControlsListingController> controlsListingController = this.controlsComponent.getControlsListingController();
        C15071 c15071 = new C15071(1);
        c15071.this$0 = this;
        VarHandle.storeStoreFence();
        controlsListingController.ifPresent(c15071);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleLongClick(Expandable expandable) {
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.State state, Object obj) {
        CharSequence tileLabel = getTileLabel();
        state.label = tileLabel;
        state.contentDescription = tileLabel;
        if (this.icon == null) {
            this.icon = QSTileImpl.maybeLoadResourceIcon(this.controlsComponent.getTileImageId(), this.mContext);
        }
        state.icon = this.icon;
        if (this.controlsComponent.featureEnabled && this.hasControlsApps.get()) {
            if (this.controlsComponent.getVisibility() == ControlsComponent.Visibility.AVAILABLE) {
                SelectedItem preferredSelection = this.controlsComponent.getControlsController().get().getPreferredSelection();
                state.state = ((preferredSelection instanceof SelectedItem.StructureItem) && ((SelectedItem.StructureItem) preferredSelection).getStructure().getControls().isEmpty()) ? 1 : 2;
                CharSequence name = preferredSelection.getName();
                if (Intrinsics.areEqual(name, getTileLabel())) {
                    name = null;
                }
                state.secondaryLabel = name;
            } else {
                state.state = 1;
                state.secondaryLabel = this.mContext.getText(R.string.controls_tile_locked);
            }
            state.stateDescription = state.secondaryLabel;
        } else {
            state.state = 0;
        }
        state.expandedAccessibilityClassName = Button.class.getName();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public boolean isAvailable() {
        return this.controlsComponent.getControlsController().isPresent();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.State newTileState() {
        QSTile.State state = new QSTile.State();
        state.state = 0;
        state.handlesLongClick = false;
        return state;
    }
}
