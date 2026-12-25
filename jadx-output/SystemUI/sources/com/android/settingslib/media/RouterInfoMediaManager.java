package com.android.settingslib.media;

import android.content.Context;
import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2Manager;
import android.media.RouteDiscoveryPreference;
import android.media.RouteListingPreference;
import android.media.RoutingChangeInfo;
import android.media.RoutingSessionInfo;
import android.media.session.MediaController;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.media.InfoMediaManager;
import com.android.settingslib.media.LocalMediaManager;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class RouterInfoMediaManager extends InfoMediaManager {
    public static final boolean DEBUG = Log.isLoggable("RouterInfoMediaManager", 3);

    @VisibleForTesting
    final ControllerCallback mControllerCallback;
    public final AnonymousClass1 mDeviceSuggestionsUpdatesCallback;

    @VisibleForTesting
    final RouteCallback mRouteCallback;

    @VisibleForTesting
    final Consumer<RouteListingPreference> mRouteListingPreferenceCallback;
    public final MediaRouter2 mRouter;

    @VisibleForTesting
    MediaRouter2Manager mRouterManager;
    public MediaRouter2.ScanToken mScanToken;

    @VisibleForTesting
    final TransferCallback mTransferCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    final class ControllerCallback extends MediaRouter2.ControllerCallback {
        public ControllerCallback() {
        }

        @Override // android.media.MediaRouter2.ControllerCallback
        public final void onControllerUpdated(MediaRouter2.RoutingController routingController) {
            if (RouterInfoMediaManager.DEBUG) {
                Log.d("RouterInfoMediaManager", "onControllerUpdated(), id: " + routingController.getId());
            }
            RouterInfoMediaManager.this.refreshDevices();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    final class RouteCallback extends MediaRouter2.RouteCallback {
        public RouteCallback() {
        }

        public final void onMissingPermissionsUpdated(Set set) {
            if (RouterInfoMediaManager.DEBUG) {
                Log.d("RouterInfoMediaManager", "onMissingPermissionsUpdated(): [" + TextUtils.join(",", set) + "]");
            }
            RouterInfoMediaManager.this.refreshMissingPermissionsInfo();
        }

        public final void onPreferredFeaturesChanged(List list) {
            Log.i("RouterInfoMediaManager", "onPreferredFeaturesChanged(): [" + TextUtils.join(",", list) + "]");
            RouterInfoMediaManager.this.refreshDevices();
        }

        @Override // android.media.MediaRouter2.RouteCallback
        public final void onRoutesUpdated(List list) {
            if (RouterInfoMediaManager.DEBUG) {
                Log.d("RouterInfoMediaManager", "onRoutesUpdated()");
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Log.d("RouterInfoMediaManager", ((MediaRoute2Info) it.next()).toString());
                }
            }
            RouterInfoMediaManager.this.refreshDevices();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    final class TransferCallback extends MediaRouter2.TransferCallback {
        public TransferCallback() {
        }

        public final void onRequestFailed(int i) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "onRequestFailed(), reason: ", "RouterInfoMediaManager");
            RouterInfoMediaManager routerInfoMediaManager = RouterInfoMediaManager.this;
            Log.i("InfoMediaManager", "dispatchOnRequestFailed(), reason = " + i);
            Iterator it = ((CopyOnWriteArraySet) routerInfoMediaManager.mCallbacks).iterator();
            while (it.hasNext()) {
                LocalMediaManager.MediaDeviceCallback mediaDeviceCallback = (LocalMediaManager.MediaDeviceCallback) it.next();
                synchronized (mediaDeviceCallback.this$0.mMediaDevicesLock) {
                    try {
                        for (MediaDevice mediaDevice : mediaDeviceCallback.this$0.mMediaDevices) {
                            if (mediaDevice.getState() == 1) {
                                mediaDeviceCallback.this$0.mInfoMediaManager.getClass();
                                InfoMediaManager.setDeviceState(mediaDevice, 3);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                mediaDeviceCallback.this$0.dispatchOnRequestFailed(i);
            }
        }

        @Override // android.media.MediaRouter2.TransferCallback
        public final void onStop(MediaRouter2.RoutingController routingController) {
            Log.i("RouterInfoMediaManager", "onStop(), id: " + routingController.getId());
            RouterInfoMediaManager.this.refreshDevices();
        }

        @Override // android.media.MediaRouter2.TransferCallback
        public final void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
            Log.i("RouterInfoMediaManager", "onTransfer(), oldId: " + routingController.getId() + ", newId: " + routingController2.getId());
            RouterInfoMediaManager.this.rebuildDeviceList();
            RouterInfoMediaManager routerInfoMediaManager = RouterInfoMediaManager.this;
            MediaDevice currentConnectedDevice = routerInfoMediaManager.getCurrentConnectedDevice();
            String id = currentConnectedDevice != null ? currentConnectedDevice.getId() : null;
            Log.i("InfoMediaManager", "dispatchConnectedDeviceChanged(), id = " + id);
            Iterator it = ((CopyOnWriteArraySet) routerInfoMediaManager.mCallbacks).iterator();
            while (it.hasNext()) {
                LocalMediaManager localMediaManager = ((LocalMediaManager.MediaDeviceCallback) it.next()).this$0;
                MediaDevice mediaDeviceById = localMediaManager.getMediaDeviceById(id);
                if (mediaDeviceById == null) {
                    mediaDeviceById = localMediaManager.updateCurrentConnectedDevice();
                }
                localMediaManager.mCurrentConnectedDevice = mediaDeviceById;
                if (mediaDeviceById != null) {
                    localMediaManager.mInfoMediaManager.getClass();
                    InfoMediaManager.setDeviceState(mediaDeviceById, 0);
                    localMediaManager.dispatchSelectedDeviceStateChanged(localMediaManager.mCurrentConnectedDevice);
                }
            }
        }

        @Override // android.media.MediaRouter2.TransferCallback
        public final void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
            Log.w("RouterInfoMediaManager", "onTransferFailure(), route: " + mediaRoute2Info.getId());
        }
    }

    /* renamed from: $r8$lambda$bdU-ge6a33rUpw_-zfcHZzIAeTs, reason: not valid java name */
    public static void m5367$r8$lambda$bdUge6a33rUpw_zfcHZzIAeTs(RouterInfoMediaManager routerInfoMediaManager, RouteListingPreference routeListingPreference) {
        if (DEBUG) {
            ChildHelper$$ExternalSyntheticOutline0.m("RouterInfoMediaManager", new StringBuilder("onRouteListingPreferenceUpdated(), hasRLP: "), routeListingPreference != null);
        }
        if (InfoMediaManager.DEBUG && routeListingPreference != null) {
            Log.d("InfoMediaManager", "RouteListingPreference. useSystemOrder = " + routeListingPreference.getUseSystemOrdering());
            Iterator<RouteListingPreference.Item> it = routeListingPreference.getItems().iterator();
            while (it.hasNext()) {
                Log.d("InfoMediaManager", it.next().toString());
            }
        }
        routerInfoMediaManager.refreshDevices();
        routerInfoMediaManager.refreshMissingPermissionsInfo();
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [com.android.settingslib.media.RouterInfoMediaManager$1] */
    public RouterInfoMediaManager(Context context, String str, UserHandle userHandle, LocalBluetoothManager localBluetoothManager, MediaController mediaController) throws InfoMediaManager.PackageNotAvailableException {
        super(context, str, userHandle, localBluetoothManager, mediaController);
        this.mRouteCallback = new RouteCallback();
        this.mTransferCallback = new TransferCallback();
        this.mControllerCallback = new ControllerCallback();
        RouterInfoMediaManager$$ExternalSyntheticLambda3 routerInfoMediaManager$$ExternalSyntheticLambda3 = new RouterInfoMediaManager$$ExternalSyntheticLambda3(3);
        routerInfoMediaManager$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.mRouteListingPreferenceCallback = routerInfoMediaManager$$ExternalSyntheticLambda3;
        this.mDeviceSuggestionsUpdatesCallback = new MediaRouter2.DeviceSuggestionsUpdatesCallback() { // from class: com.android.settingslib.media.RouterInfoMediaManager.1
            public final void onSuggestionsCleared(String str2) {
                Log.i("RouterInfoMediaManager", "onSuggestionsCleared(), packageName: " + str2);
                RouterInfoMediaManager.this.notifyDeviceSuggestionUpdated(str2, null);
            }

            public final void onSuggestionsRequested() {
            }

            public final void onSuggestionsUpdated(String str2, List list) {
                Log.i("RouterInfoMediaManager", "onSuggestionsUpdated(), packageName: " + str2 + ", deviceInfo: " + list);
                RouterInfoMediaManager.this.notifyDeviceSuggestionUpdated(str2, list);
            }
        };
        try {
            this.mRouter = MediaRouter2.getInstance(context, str, userHandle);
            this.mRouterManager = MediaRouter2Manager.getInstance(context);
        } catch (IllegalArgumentException e) {
            throw new InfoMediaManager.PackageNotAvailableException("Couldn't create MediaRouter2 for " + str + "/" + userHandle + ". Does package exist?", e);
        }
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public final void deselectRoute(MediaRoute2Info mediaRoute2Info, RoutingSessionInfo routingSessionInfo, RoutingChangeInfo routingChangeInfo) {
        MediaRouter2.RoutingController controller = this.mRouter.getController(routingSessionInfo.getId());
        if (controller != null) {
            controller.deselectRoute(mediaRoute2Info, routingChangeInfo);
        }
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public List<MediaRoute2Info> getAllRoutes() {
        return this.mRouter.getAllRoutes();
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public List<MediaRoute2Info> getAvailableRoutesFromRouter() {
        return this.mRouter.getRoutes();
    }

    public final MediaRouter2.RoutingController getControllerForSession(RoutingSessionInfo routingSessionInfo) {
        return this.mRouter.getController(routingSessionInfo.getId());
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public final List getDeselectableRoutes(RoutingSessionInfo routingSessionInfo) {
        MediaRouter2.RoutingController controllerForSession = getControllerForSession(routingSessionInfo);
        return controllerForSession == null ? Collections.EMPTY_LIST : controllerForSession.getDeselectableRoutes();
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public Set<String> getMissingPermissions() {
        return this.mRouter.getMissingPermissions();
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public List<RoutingSessionInfo> getRemoteSessions() {
        return this.mRouterManager.getRemoteSessions();
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public RouteListingPreference getRouteListingPreference() {
        return this.mRouter.getRouteListingPreference();
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public List<RoutingSessionInfo> getRoutingSessionsForPackage() {
        return (List) this.mRouter.getControllers().stream().map(new RouterInfoMediaManager$$ExternalSyntheticLambda1()).collect(Collectors.toList());
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public final List getSelectableRoutes(RoutingSessionInfo routingSessionInfo) {
        MediaRouter2.RoutingController controllerForSession = getControllerForSession(routingSessionInfo);
        if (controllerForSession == null) {
            return Collections.EMPTY_LIST;
        }
        List<String> selectedRoutes = controllerForSession.getRoutingSessionInfo().getSelectedRoutes();
        Stream<MediaRoute2Info> stream = controllerForSession.getSelectableRoutes().stream();
        RouterInfoMediaManager$$ExternalSyntheticLambda0 routerInfoMediaManager$$ExternalSyntheticLambda0 = new RouterInfoMediaManager$$ExternalSyntheticLambda0();
        routerInfoMediaManager$$ExternalSyntheticLambda0.f$0 = selectedRoutes;
        VarHandle.storeStoreFence();
        return (List) stream.filter(routerInfoMediaManager$$ExternalSyntheticLambda0).collect(Collectors.toList());
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public final List getSelectedRoutes(RoutingSessionInfo routingSessionInfo) {
        MediaRouter2.RoutingController controllerForSession = getControllerForSession(routingSessionInfo);
        return controllerForSession == null ? Collections.EMPTY_LIST : controllerForSession.getSelectedRoutes();
    }

    public final List getTransferableRoutes(MediaRouter2.RoutingController routingController) {
        HashMap map = new HashMap();
        if (routingController != null) {
            List transferableRoutes = routingController.getTransferableRoutes();
            final int i = 0;
            RouterInfoMediaManager$$ExternalSyntheticLambda3 routerInfoMediaManager$$ExternalSyntheticLambda3 = new RouterInfoMediaManager$$ExternalSyntheticLambda3(i);
            routerInfoMediaManager$$ExternalSyntheticLambda3.f$0 = map;
            VarHandle.storeStoreFence();
            transferableRoutes.forEach(routerInfoMediaManager$$ExternalSyntheticLambda3);
            boolean zIsSystemSession = routingController.getRoutingSessionInfo().isSystemSession();
            MediaRouter2 mediaRouter2 = this.mRouter;
            final int i2 = 1;
            if (zIsSystemSession) {
                Stream<MediaRoute2Info> streamFilter = mediaRouter2.getRoutes().stream().filter(new Predicate() { // from class: com.android.settingslib.media.RouterInfoMediaManager$$ExternalSyntheticLambda4
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        MediaRoute2Info mediaRoute2Info = (MediaRoute2Info) obj;
                        switch (i) {
                            case 0:
                                boolean z = RouterInfoMediaManager.DEBUG;
                                return !mediaRoute2Info.isSystemRoute();
                            default:
                                boolean z2 = RouterInfoMediaManager.DEBUG;
                                return mediaRoute2Info.isSystemRoute();
                        }
                    }
                });
                RouterInfoMediaManager$$ExternalSyntheticLambda3 routerInfoMediaManager$$ExternalSyntheticLambda32 = new RouterInfoMediaManager$$ExternalSyntheticLambda3(i2);
                routerInfoMediaManager$$ExternalSyntheticLambda32.f$0 = map;
                VarHandle.storeStoreFence();
                streamFilter.forEach(routerInfoMediaManager$$ExternalSyntheticLambda32);
            } else {
                Stream<MediaRoute2Info> streamFilter2 = mediaRouter2.getRoutes().stream().filter(new Predicate() { // from class: com.android.settingslib.media.RouterInfoMediaManager$$ExternalSyntheticLambda4
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        MediaRoute2Info mediaRoute2Info = (MediaRoute2Info) obj;
                        switch (i2) {
                            case 0:
                                boolean z = RouterInfoMediaManager.DEBUG;
                                return !mediaRoute2Info.isSystemRoute();
                            default:
                                boolean z2 = RouterInfoMediaManager.DEBUG;
                                return mediaRoute2Info.isSystemRoute();
                        }
                    }
                });
                RouterInfoMediaManager$$ExternalSyntheticLambda3 routerInfoMediaManager$$ExternalSyntheticLambda33 = new RouterInfoMediaManager$$ExternalSyntheticLambda3(2);
                routerInfoMediaManager$$ExternalSyntheticLambda33.f$0 = map;
                VarHandle.storeStoreFence();
                streamFilter2.forEach(routerInfoMediaManager$$ExternalSyntheticLambda33);
            }
        }
        return new ArrayList(map.values());
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public final void registerRouter(InfoMediaManager$$ExternalSyntheticLambda4 infoMediaManager$$ExternalSyntheticLambda4) {
        this.mRouter.registerRouteCallback(infoMediaManager$$ExternalSyntheticLambda4, this.mRouteCallback, RouteDiscoveryPreference.EMPTY);
        this.mRouter.registerRouteListingPreferenceUpdatedCallback(infoMediaManager$$ExternalSyntheticLambda4, this.mRouteListingPreferenceCallback);
        this.mRouter.registerDeviceSuggestionsUpdatesCallback(infoMediaManager$$ExternalSyntheticLambda4, this.mDeviceSuggestionsUpdatesCallback);
        for (Map.Entry entry : this.mRouter.getDeviceSuggestions().entrySet()) {
            notifyDeviceSuggestionUpdated((String) entry.getKey(), (List) entry.getValue());
        }
        this.mRouter.registerTransferCallback(infoMediaManager$$ExternalSyntheticLambda4, this.mTransferCallback);
        this.mRouter.registerControllerCallback(infoMediaManager$$ExternalSyntheticLambda4, this.mControllerCallback);
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public final void releaseSession(RoutingSessionInfo routingSessionInfo) {
        MediaRouter2.RoutingController controllerForSession = getControllerForSession(routingSessionInfo);
        if (controllerForSession != null) {
            controllerForSession.release();
        }
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public final void requestDeviceSuggestion() {
        Log.i("RouterInfoMediaManager", "requestDeviceSuggestion()");
        this.mRouter.notifyDeviceSuggestionRequested();
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public final void selectRoute(MediaRoute2Info mediaRoute2Info, RoutingSessionInfo routingSessionInfo, RoutingChangeInfo routingChangeInfo) {
        MediaRouter2.RoutingController controller = this.mRouter.getController(routingSessionInfo.getId());
        if (controller != null) {
            controller.selectRoute(mediaRoute2Info, routingChangeInfo);
        }
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public final void setRouteVolume(MediaRoute2Info mediaRoute2Info, int i) {
        this.mRouter.setRouteVolume(mediaRoute2Info, i);
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public final void setSessionVolume(RoutingSessionInfo routingSessionInfo, int i) {
        this.mRouterManager.setSessionVolume(routingSessionInfo, i);
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public final void startScanOnRouter() {
        synchronized (this.mLock) {
            try {
                if (this.mScanToken == null) {
                    this.mScanToken = this.mRouter.requestScan(new MediaRouter2.ScanRequest.Builder().build());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public final void stopScanOnRouter() {
        synchronized (this.mLock) {
            try {
                MediaRouter2.ScanToken scanToken = this.mScanToken;
                if (scanToken != null) {
                    this.mRouter.cancelScanRequest(scanToken);
                    this.mScanToken = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public final void transferToRoute(MediaRoute2Info mediaRoute2Info, RoutingChangeInfo routingChangeInfo) {
        this.mRouter.transferTo(mediaRoute2Info, routingChangeInfo);
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public final void unregisterRouter() {
        this.mRouter.unregisterControllerCallback(this.mControllerCallback);
        this.mRouter.unregisterTransferCallback(this.mTransferCallback);
        this.mRouter.unregisterRouteListingPreferenceUpdatedCallback(this.mRouteListingPreferenceCallback);
        this.mRouter.unregisterDeviceSuggestionsUpdatesCallback(this.mDeviceSuggestionsUpdatesCallback);
        this.mRouter.unregisterRouteCallback(this.mRouteCallback);
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [com.android.settingslib.media.RouterInfoMediaManager$1] */
    @VisibleForTesting
    public RouterInfoMediaManager(Context context, String str, UserHandle userHandle, LocalBluetoothManager localBluetoothManager, MediaController mediaController, MediaRouter2 mediaRouter2, MediaRouter2Manager mediaRouter2Manager) {
        super(context, str, userHandle, localBluetoothManager, mediaController);
        this.mRouteCallback = new RouteCallback();
        this.mTransferCallback = new TransferCallback();
        this.mControllerCallback = new ControllerCallback();
        RouterInfoMediaManager$$ExternalSyntheticLambda3 routerInfoMediaManager$$ExternalSyntheticLambda3 = new RouterInfoMediaManager$$ExternalSyntheticLambda3(3);
        routerInfoMediaManager$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.mRouteListingPreferenceCallback = routerInfoMediaManager$$ExternalSyntheticLambda3;
        this.mDeviceSuggestionsUpdatesCallback = new MediaRouter2.DeviceSuggestionsUpdatesCallback() { // from class: com.android.settingslib.media.RouterInfoMediaManager.1
            public final void onSuggestionsCleared(String str2) {
                Log.i("RouterInfoMediaManager", "onSuggestionsCleared(), packageName: " + str2);
                RouterInfoMediaManager.this.notifyDeviceSuggestionUpdated(str2, null);
            }

            public final void onSuggestionsRequested() {
            }

            public final void onSuggestionsUpdated(String str2, List list) {
                Log.i("RouterInfoMediaManager", "onSuggestionsUpdated(), packageName: " + str2 + ", deviceInfo: " + list);
                RouterInfoMediaManager.this.notifyDeviceSuggestionUpdated(str2, list);
            }
        };
        this.mRouter = mediaRouter2;
        this.mRouterManager = mediaRouter2Manager;
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public final List getTransferableRoutes() {
        return getTransferableRoutes((MediaRouter2.RoutingController) CascadingMenuPopup$$ExternalSyntheticOutline0.m(1, this.mRouter.getControllers()));
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public final List getTransferableRoutes(RoutingSessionInfo routingSessionInfo) {
        return getTransferableRoutes(getControllerForSession(routingSessionInfo));
    }
}
