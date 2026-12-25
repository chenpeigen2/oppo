package com.android.systemui.statusbar.policy;

import android.content.Context;
import android.content.pm.PackageManager;
import android.media.MediaRouter;
import android.media.projection.MediaProjectionInfo;
import android.media.projection.MediaProjectionManager;
import android.net.Uri;
import android.os.Handler;
import android.util.ArrayMap;
import com.android.systemui.DependencyEx;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.media.OplusMediaProjectionEx;
import com.android.systemui.statusbar.policy.CastController;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.settingsvalue.CommonSettingsValueProxy;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class CastControllerImpl implements CastController {
    public boolean mCallbackRegistered;
    public final Context mContext;
    public boolean mDiscovering;
    public boolean mIsOplusSystemTvCast;
    public final CastControllerLogger mLogger;
    public OplusMediaProjectionEx mMediaProjectionEx;
    public final MediaRouter mMediaRouter;
    public final PackageManager mPackageManager;
    public MediaProjectionInfo mProjection;
    public final AnonymousClass2 mProjectionCallback;
    public final MediaProjectionManager mProjectionManager;
    public final AnonymousClass3 mSystemTvCastObserver;
    public final ArrayList mCallbacks = new ArrayList();
    public final ArrayMap mRoutes = new ArrayMap();
    public final Object mDiscoveringLock = new Object();
    public final Object mProjectionLock = new Object();
    public final AnonymousClass1 mMediaCallback = new MediaRouter.SimpleCallback() { // from class: com.android.systemui.statusbar.policy.CastControllerImpl.1
        @Override // android.media.MediaRouter.SimpleCallback, android.media.MediaRouter.Callback
        public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
            CastControllerImpl.this.mLogger.logRouteAdded(routeInfo);
            CastControllerImpl.m6847$$Nest$mupdateRemoteDisplays(CastControllerImpl.this);
        }

        @Override // android.media.MediaRouter.SimpleCallback, android.media.MediaRouter.Callback
        public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
            CastControllerImpl.this.mLogger.logRouteChanged(routeInfo);
            CastControllerImpl.m6847$$Nest$mupdateRemoteDisplays(CastControllerImpl.this);
        }

        @Override // android.media.MediaRouter.SimpleCallback, android.media.MediaRouter.Callback
        public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
            CastControllerImpl.this.mLogger.logRouteRemoved(routeInfo);
            CastControllerImpl.m6847$$Nest$mupdateRemoteDisplays(CastControllerImpl.this);
        }

        @Override // android.media.MediaRouter.SimpleCallback, android.media.MediaRouter.Callback
        public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
            CastControllerImpl.this.mLogger.logRouteSelected(routeInfo, i);
            CastControllerImpl.m6847$$Nest$mupdateRemoteDisplays(CastControllerImpl.this);
        }

        @Override // android.media.MediaRouter.SimpleCallback, android.media.MediaRouter.Callback
        public final void onRouteUnselected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
            CastControllerImpl.this.mLogger.logRouteUnselected(routeInfo, i);
            CastControllerImpl.m6847$$Nest$mupdateRemoteDisplays(CastControllerImpl.this);
        }
    };

    /* renamed from: -$$Nest$msetProjection, reason: not valid java name */
    public static void m6846$$Nest$msetProjection(CastControllerImpl castControllerImpl, MediaProjectionInfo mediaProjectionInfo, boolean z) {
        boolean z2;
        MediaProjectionInfo mediaProjectionInfo2 = castControllerImpl.mProjection;
        synchronized (castControllerImpl.mProjectionLock) {
            try {
                boolean zEquals = Objects.equals(mediaProjectionInfo, castControllerImpl.mProjection);
                z2 = true;
                if (z && !zEquals) {
                    castControllerImpl.mProjection = mediaProjectionInfo;
                } else if (z || !zEquals) {
                    z2 = false;
                } else {
                    castControllerImpl.mProjection = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            castControllerImpl.mLogger.logSetProjection(mediaProjectionInfo2, castControllerImpl.mProjection);
            castControllerImpl.fireOnCastDevicesChanged();
        }
    }

    /* renamed from: -$$Nest$mupdateRemoteDisplays, reason: not valid java name */
    public static void m6847$$Nest$mupdateRemoteDisplays(CastControllerImpl castControllerImpl) {
        MediaRouter mediaRouter;
        synchronized (castControllerImpl.mRoutes) {
            try {
                castControllerImpl.mRoutes.clear();
                int routeCount = castControllerImpl.mMediaRouter.getRouteCount();
                int i = 0;
                while (true) {
                    mediaRouter = castControllerImpl.mMediaRouter;
                    if (i >= routeCount) {
                        break;
                    }
                    MediaRouter.RouteInfo routeAt = mediaRouter.getRouteAt(i);
                    if (routeAt.isEnabled() && routeAt.matchesTypes(4)) {
                        if (routeAt.getTag() == null) {
                            routeAt.setTag(UUID.randomUUID().toString());
                        }
                        castControllerImpl.mRoutes.put(routeAt.getTag().toString(), routeAt);
                    }
                    i++;
                }
                MediaRouter.RouteInfo selectedRoute = mediaRouter.getSelectedRoute(4);
                if (selectedRoute != null && !selectedRoute.isDefault()) {
                    if (selectedRoute.getTag() == null) {
                        selectedRoute.setTag(UUID.randomUUID().toString());
                    }
                    castControllerImpl.mRoutes.put(selectedRoute.getTag().toString(), selectedRoute);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        castControllerImpl.fireOnCastDevicesChanged();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.android.systemui.statusbar.policy.CastControllerImpl$1] */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.android.systemui.statusbar.policy.CastControllerImpl$3, com.oplusos.systemui.common.observer.AbstractObserver] */
    public CastControllerImpl(Context context, PackageManager packageManager, DumpManager dumpManager, CastControllerLogger castControllerLogger) {
        MediaProjectionManager.Callback callback = new MediaProjectionManager.Callback() { // from class: com.android.systemui.statusbar.policy.CastControllerImpl.2
            public final void onStart(MediaProjectionInfo mediaProjectionInfo) {
                CastControllerImpl.m6846$$Nest$msetProjection(CastControllerImpl.this, mediaProjectionInfo, true);
            }

            public final void onStop(MediaProjectionInfo mediaProjectionInfo) {
                CastControllerImpl.m6846$$Nest$msetProjection(CastControllerImpl.this, mediaProjectionInfo, false);
            }
        };
        ?? r1 = new AbstractObserver() { // from class: com.android.systemui.statusbar.policy.CastControllerImpl.3
            @Override // com.oplusos.systemui.common.observer.AbstractObserver
            public String getKey() {
                return CommonSettingsValueProxy.KEY_CAST_PANEL_SETTING;
            }

            @Override // com.oplusos.systemui.common.observer.AbstractObserver
            public Function<String, Uri> getUri() {
                return AbstractObserver.toSecureUri();
            }

            @Override // com.oplusos.systemui.common.observer.AbstractObserver
            public final void onChange(boolean z) {
                CastControllerImpl castControllerImpl = CastControllerImpl.this;
                castControllerImpl.mIsOplusSystemTvCast = CommonSettingsValueProxy.isCast(castControllerImpl.mContext);
                super.onChange(z);
            }
        };
        this.mSystemTvCastObserver = r1;
        this.mContext = context;
        this.mPackageManager = packageManager;
        this.mLogger = castControllerLogger;
        MediaRouter mediaRouter = (MediaRouter) context.getSystemService("media_router");
        this.mMediaRouter = mediaRouter;
        mediaRouter.setRouterGroupId("android.media.mirroring_group");
        MediaProjectionManager mediaProjectionManager = (MediaProjectionManager) context.getSystemService("media_projection");
        this.mProjectionManager = mediaProjectionManager;
        this.mProjection = mediaProjectionManager.getActiveProjectionInfo();
        mediaProjectionManager.addCallback(callback, new Handler());
        dumpManager.registerNormalDumpable("CastController", this);
        if (FeatureOption.isFluidDevice()) {
            return;
        }
        r1.register(context, false);
    }

    private OplusMediaProjectionEx getMediaProjectionExImpl() {
        if (this.mMediaProjectionEx == null) {
            this.mMediaProjectionEx = (OplusMediaProjectionEx) DependencyEx.sDependency.getDependency(OplusMediaProjectionEx.class);
        }
        return this.mMediaProjectionEx;
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        CastController.Callback callback = (CastController.Callback) obj;
        synchronized (this.mCallbacks) {
            this.mCallbacks.add(callback);
        }
        callback.onCastDevicesChanged();
        synchronized (this.mDiscoveringLock) {
            handleDiscoveryChangeLocked();
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("CastController state:");
        printWriter.print("  mDiscovering=");
        printWriter.println(this.mDiscovering);
        printWriter.print("  mCallbackRegistered=");
        printWriter.println(this.mCallbackRegistered);
        printWriter.print("  mCallbacks.size=");
        synchronized (this.mCallbacks) {
            printWriter.println(this.mCallbacks.size());
        }
        printWriter.print("  mRoutes.size=");
        printWriter.println(this.mRoutes.size());
        for (int i = 0; i < this.mRoutes.size(); i++) {
            MediaRouter.RouteInfo routeInfo = (MediaRouter.RouteInfo) this.mRoutes.valueAt(i);
            printWriter.print("    ");
            printWriter.println(CastControllerLogger.Companion.toLogString(routeInfo));
        }
        printWriter.print("  mProjection=");
        printWriter.println(this.mProjection);
    }

    public void fireOnCastDevicesChanged() {
        ArrayList arrayList;
        synchronized (this.mCallbacks) {
            arrayList = new ArrayList(this.mCallbacks);
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((CastController.Callback) obj).onCastDevicesChanged();
        }
    }

    @Override // com.android.systemui.statusbar.policy.CastController
    public List<CastDevice> getCastDevices() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.mRoutes) {
            try {
                Iterator it = this.mRoutes.values().iterator();
                while (it.hasNext()) {
                    arrayList.add(CastDevice.Companion.toCastDevice((MediaRouter.RouteInfo) it.next(), this.mContext));
                }
            } finally {
            }
        }
        synchronized (this.mProjectionLock) {
            try {
                MediaProjectionInfo mediaProjectionInfo = this.mProjection;
                if (mediaProjectionInfo != null) {
                    arrayList.add(CastDevice.Companion.toCastDevice(mediaProjectionInfo, this.mContext, this.mPackageManager, this.mLogger));
                }
            } finally {
            }
        }
        return arrayList;
    }

    @Override // com.android.systemui.statusbar.policy.CastController
    public boolean getIsOplusSystemTvCast() {
        return this.mIsOplusSystemTvCast;
    }

    public final void handleDiscoveryChangeLocked() {
        boolean zIsEmpty;
        if (this.mCallbackRegistered) {
            this.mMediaRouter.removeCallback(this.mMediaCallback);
            this.mCallbackRegistered = false;
        }
        if (this.mDiscovering) {
            this.mMediaRouter.addCallback(4, this.mMediaCallback, 4);
            this.mCallbackRegistered = true;
            return;
        }
        synchronized (this.mCallbacks) {
            zIsEmpty = this.mCallbacks.isEmpty();
        }
        if (zIsEmpty) {
            return;
        }
        this.mMediaRouter.addCallback(4, this.mMediaCallback, 8);
        this.mCallbackRegistered = true;
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        CastController.Callback callback = (CastController.Callback) obj;
        synchronized (this.mCallbacks) {
            this.mCallbacks.remove(callback);
        }
        synchronized (this.mDiscoveringLock) {
            handleDiscoveryChangeLocked();
        }
    }

    @Override // com.android.systemui.statusbar.policy.CastController
    public void setCurrentUserId(int i) {
        this.mMediaRouter.rebindAsUser(i);
    }

    @Override // com.android.systemui.statusbar.policy.CastController
    public void setDiscovering(boolean z) {
        synchronized (this.mDiscoveringLock) {
            try {
                if (this.mDiscovering == z) {
                    return;
                }
                this.mDiscovering = z;
                this.mLogger.logDiscovering(z);
                handleDiscoveryChangeLocked();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void stopCasting(CastDevice castDevice, String str, int i) {
        boolean z = castDevice.getTag() instanceof MediaProjectionInfo;
        CastControllerLogger castControllerLogger = this.mLogger;
        castControllerLogger.logStopCasting(z);
        if (!z) {
            castControllerLogger.logStopCastingMediaRouter();
            this.mMediaRouter.getFallbackRoute().select();
            return;
        }
        MediaProjectionInfo mediaProjectionInfo = (MediaProjectionInfo) castDevice.getTag();
        if (!Objects.equals(this.mProjectionManager.getActiveProjectionInfo(), mediaProjectionInfo)) {
            castControllerLogger.logStopCastingNoProjection(mediaProjectionInfo);
            return;
        }
        if (str == null || str.isEmpty()) {
            return;
        }
        if (str.equals(mediaProjectionInfo.getPackageName())) {
            getMediaProjectionExImpl().stopMediaProjection(str);
        } else {
            this.mProjectionManager.stopActiveProjection(i);
        }
    }
}
