package com.android.systemui.qs.tiles;

import android.app.Dialog;
import android.content.Intent;
import android.media.MediaRouter;
import android.media.projection.MediaProjectionInfo;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.Button;
import com.android.internal.logging.MetricsLogger;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.qs.tiles.dialog.CastDetailsViewModel;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractor;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepository;
import com.android.systemui.statusbar.policy.CastController;
import com.android.systemui.statusbar.policy.CastControllerImpl;
import com.android.systemui.statusbar.policy.CastControllerLogger;
import com.android.systemui.statusbar.policy.CastDevice;
import com.android.systemui.statusbar.policy.HotspotController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class CastTile extends QSTileImpl {
    public final CastDetailsViewModel.Factory mCastDetailsViewModelFactory;
    public boolean mCastTransportAllowed;
    public final CastController mController;
    public final DialogCreator mDialogCreator;
    public final DialogTransitionAnimator mDialogTransitionAnimator;
    public final AnonymousClass1 mHotspotCallback;
    public boolean mHotspotConnected;
    public final KeyguardStateController mKeyguard;
    public final CastTile$$ExternalSyntheticLambda0 mNetworkModelConsumer;
    public final ShadeDialogContextInteractor mShadeDialogContextInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.CastTile$1, reason: invalid class name */
    public final class AnonymousClass1 implements HotspotController.Callback {
        public /* synthetic */ CastTile this$0;

        @Override // com.android.systemui.statusbar.policy.HotspotController.Callback
        public final void onHotspotChanged(int i, boolean z) {
            this.this$0.setHotspotConnected(z && i > 0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Callback implements CastController.Callback, KeyguardStateController.Callback {
        public /* synthetic */ CastTile this$0;

        @Override // com.android.systemui.statusbar.policy.CastController.Callback
        public final void onCastDevicesChanged() {
            this.this$0.refreshState(null);
        }

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardShowingChanged() {
            this.this$0.refreshState(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class DialogCreator {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DialogHolder {
        public Dialog mDialog;
    }

    public CastTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, CastController castController, KeyguardStateController keyguardStateController, HotspotController hotspotController, DialogTransitionAnimator dialogTransitionAnimator, ConnectivityRepository connectivityRepository, TileJavaAdapter tileJavaAdapter, ShadeDialogContextInteractor shadeDialogContextInteractor, CastDetailsViewModel.Factory factory, DialogCreator dialogCreator) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        Callback callback = new Callback();
        callback.this$0 = this;
        VarHandle.storeStoreFence();
        CastTile$$ExternalSyntheticLambda0 castTile$$ExternalSyntheticLambda0 = new CastTile$$ExternalSyntheticLambda0();
        castTile$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mNetworkModelConsumer = castTile$$ExternalSyntheticLambda0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mHotspotCallback = anonymousClass1;
        this.mController = castController;
        this.mKeyguard = keyguardStateController;
        this.mDialogTransitionAnimator = dialogTransitionAnimator;
        this.mShadeDialogContextInteractor = shadeDialogContextInteractor;
        this.mCastDetailsViewModelFactory = factory;
        this.mDialogCreator = dialogCreator;
        castController.getClass();
        castController.observe(getLifecycle(), callback);
        keyguardStateController.getClass();
        keyguardStateController.observe(getLifecycle(), callback);
        tileJavaAdapter.bind(this, connectivityRepository.getDefaultConnections(), castTile$$ExternalSyntheticLambda0);
        hotspotController.getClass();
        hotspotController.observe(getLifecycle(), anonymousClass1);
    }

    private List<CastDevice> getActiveDevices() {
        ArrayList arrayList = new ArrayList();
        for (CastDevice castDevice : this.mController.getCastDevices()) {
            if (castDevice.isCasting) {
                arrayList.add(castDevice);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCastTransportAllowed(boolean z) {
        if (z != this.mCastTransportAllowed) {
            this.mCastTransportAllowed = z;
            if (this.mHotspotConnected) {
                return;
            }
            refreshState(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHotspotConnected(boolean z) {
        if (z != this.mHotspotConnected) {
            this.mHotspotConnected = z;
            if (this.mCastTransportAllowed) {
                return;
            }
            refreshState(null);
        }
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final boolean getDetailsViewModel(Consumer consumer) {
        CastDetailsViewModel castDetailsViewModelCreate = this.mCastDetailsViewModelFactory.create(this.mShadeDialogContextInteractor.getContext(), 4);
        CastTile$$ExternalSyntheticLambda2 castTile$$ExternalSyntheticLambda2 = new CastTile$$ExternalSyntheticLambda2(0);
        castTile$$ExternalSyntheticLambda2.f$0 = this;
        castTile$$ExternalSyntheticLambda2.f$1 = consumer;
        castTile$$ExternalSyntheticLambda2.f$2 = castDetailsViewModelCreate;
        VarHandle.storeStoreFence();
        handleClick$1(castTile$$ExternalSyntheticLambda2);
        return true;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        return new Intent("android.settings.CAST_SETTINGS");
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public int getMetricsCategory() {
        return AFConstants.ACTION_DEVICE_ATTACHED;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.quick_settings_cast_title);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        CastTile$$ExternalSyntheticLambda5 castTile$$ExternalSyntheticLambda5 = new CastTile$$ExternalSyntheticLambda5(1);
        castTile$$ExternalSyntheticLambda5.f$0 = this;
        castTile$$ExternalSyntheticLambda5.f$1 = expandable;
        VarHandle.storeStoreFence();
        handleClick$1(castTile$$ExternalSyntheticLambda5);
    }

    public final void handleClick$1(Runnable runnable) {
        if (((QSTile.BooleanState) getState()).state == 0) {
            return;
        }
        List<CastDevice> activeDevices = getActiveDevices();
        List<CastDevice> activeDevices2 = getActiveDevices();
        if (activeDevices2.isEmpty() || (activeDevices2.get(0).getTag() instanceof MediaRouter.RouteInfo)) {
            runnable.run();
            return;
        }
        CastDevice castDevice = activeDevices.get(0);
        CastControllerImpl castControllerImpl = (CastControllerImpl) this.mController;
        castControllerImpl.getClass();
        boolean z = castDevice.getTag() instanceof MediaProjectionInfo;
        CastControllerLogger castControllerLogger = castControllerImpl.mLogger;
        castControllerLogger.logStopCasting(z);
        if (!z) {
            castControllerLogger.logStopCastingMediaRouter();
            castControllerImpl.mMediaRouter.getFallbackRoute().select();
            return;
        }
        MediaProjectionInfo mediaProjectionInfo = (MediaProjectionInfo) castDevice.getTag();
        if (Objects.equals(castControllerImpl.mProjectionManager.getActiveProjectionInfo(), mediaProjectionInfo)) {
            castControllerImpl.mProjectionManager.stopActiveProjection(5);
        } else {
            castControllerLogger.logStopCastingNoProjection(mediaProjectionInfo);
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleInitialize() {
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleLongClick(Expandable expandable) {
        handleClick(expandable);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSetListening(boolean z) {
        super.handleSetListening(z);
        if (this.DEBUG) {
            BluetoothUtils$$ExternalSyntheticOutline0.m("handleSetListening ", this.TAG, z);
        }
        if (z) {
            return;
        }
        this.mController.setDiscovering(false);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUpdateState(QSTile.State state, Object obj) {
        QSTile.BooleanState booleanState = (QSTile.BooleanState) state;
        String string = this.mContext.getString(R.string.quick_settings_cast_title);
        booleanState.label = string;
        booleanState.contentDescription = string;
        ArrayList arrayList = new ArrayList();
        booleanState.value = false;
        Iterator<CastDevice> it = this.mController.getCastDevices().iterator();
        boolean z = false;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            CastDevice next = it.next();
            if (next.getState() == CastDevice.CastState.Connected) {
                booleanState.value = true;
                booleanState.secondaryLabel = next.getName() != null ? next.getName() : this.mContext.getString(R.string.quick_settings_cast_device_default_name);
                arrayList.add(this.mContext.getString(R.string.accessibility_cast_name, booleanState.label));
                z = false;
            } else if (next.getState() == CastDevice.CastState.Connecting) {
                z = true;
            }
        }
        if (z && !booleanState.value) {
            booleanState.secondaryLabel = this.mContext.getString(R.string.quick_settings_connecting);
        }
        booleanState.icon = QSTileImpl.maybeLoadResourceIcon(booleanState.value ? R.drawable.ic_cast_connected : R.drawable.ic_cast, this.mContext);
        if (this.mCastTransportAllowed || this.mHotspotConnected || booleanState.value) {
            boolean z2 = booleanState.value;
            booleanState.state = z2 ? 2 : 1;
            if (!z2) {
                booleanState.secondaryLabel = "";
            }
            booleanState.expandedAccessibilityClassName = Button.class.getName();
            List<CastDevice> activeDevices = getActiveDevices();
            booleanState.forceExpandIcon = activeDevices.isEmpty() || (activeDevices.get(0).getTag() instanceof MediaRouter.RouteInfo);
        } else {
            booleanState.state = 0;
            booleanState.secondaryLabel = this.mContext.getString(R.string.quick_settings_cast_no_network);
            booleanState.forceExpandIcon = false;
        }
        if (!TextUtils.isEmpty(booleanState.secondaryLabel)) {
            arrayList.add(booleanState.secondaryLabel);
        }
        booleanState.stateDescription = String.join(", ", arrayList);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUserSwitch(int i) {
        super.handleUserSwitch(i);
        this.mController.setCurrentUserId(i);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.State newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.handlesLongClick = false;
        return booleanState;
    }
}
