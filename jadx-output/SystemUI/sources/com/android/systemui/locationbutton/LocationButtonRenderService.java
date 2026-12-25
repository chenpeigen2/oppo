package com.android.systemui.locationbutton;

import android.app.Service;
import android.app.permissionui.ILocationButtonClient;
import android.app.permissionui.ILocationButtonService;
import android.app.permissionui.LocationButtonRequest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import android.os.ParcelableException;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import android.util.Slog;
import com.android.internal.util.LatencyTracker;
import com.android.server.ServiceThread;
import com.android.systemui.locationbutton.domain.interactor.LocationButtonInteractor;
import com.android.systemui.locationbutton.ui.session.LocationButtonSession;
import com.android.systemui.locationbutton.ui.viewmodel.LocationButtonViewModel;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LocationButtonRenderService extends Service {
    public static final Companion Companion = new Companion();
    public static final boolean DEBUG;
    private static final String LOG_TAG = "LocationButtonService";
    private final List<LocationButtonSession> activeLocationButtonSessions = new ArrayList();
    private final Executor executor = LocationButtonThread.INSTANCE.getExecutor();
    private final LocationButtonInteractor interactor;
    private final LatencyTracker latencyTracker;
    public int nextSessionId;
    private final LocationButtonSession.OnLocationButtonSessionCloseListener onLocationButtonSessionCloseListener;
    private final ILocationButtonService service;
    private final LocationButtonViewModel.Factory viewModelFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class LocationButtonThread extends ServiceThread {
        public static final LocationButtonThread INSTANCE;

        static {
            LocationButtonThread locationButtonThread = new LocationButtonThread("location.button", -2, false);
            INSTANCE = locationButtonThread;
            locationButtonThread.start();
        }

        public final Executor getExecutor() {
            return getThreadExecutor();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.locationbutton.LocationButtonRenderService$onDestroy$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ LocationButtonRenderService this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (LocationButtonRenderService.DEBUG) {
                Slog.d(LocationButtonRenderService.LOG_TAG, "Location button service destroyed, cleaning up " + this.this$0.activeLocationButtonSessions.size() + " sessions.");
            }
            if (this.this$0.activeLocationButtonSessions.isEmpty()) {
                return;
            }
            for (LocationButtonSession locationButtonSession : this.this$0.activeLocationButtonSessions) {
                locationButtonSession.setOnLocationButtonSessionCloseListener(null);
                locationButtonSession.close();
            }
            this.this$0.activeLocationButtonSessions.clear();
            this.this$0.interactor.clearRepositoryState();
        }
    }

    static {
        DEBUG = Build.IS_DEBUGGABLE || Log.isLoggable(LOG_TAG, 3);
    }

    public LocationButtonRenderService(LocationButtonInteractor locationButtonInteractor, LocationButtonViewModel.Factory factory, LatencyTracker latencyTracker) {
        this.interactor = locationButtonInteractor;
        this.viewModelFactory = factory;
        this.latencyTracker = latencyTracker;
        LocationButtonRenderService$onLocationButtonSessionCloseListener$1 locationButtonRenderService$onLocationButtonSessionCloseListener$1 = new LocationButtonRenderService$onLocationButtonSessionCloseListener$1();
        locationButtonRenderService$onLocationButtonSessionCloseListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.onLocationButtonSessionCloseListener = locationButtonRenderService$onLocationButtonSessionCloseListener$1;
        this.service = new ILocationButtonService.Stub() { // from class: com.android.systemui.locationbutton.LocationButtonRenderService$service$1
            public final boolean isValidHostPackage(String str, int i) {
                try {
                    return i == this.this$0.getPackageManager().getPackageUidAsUser(str, UserHandle.getUserId(i));
                } catch (PackageManager.NameNotFoundException e) {
                    Slog.e("LocationButtonService", "Package name not found." + e.getMessage());
                    return false;
                }
            }

            public void openSession(String str, IBinder iBinder, int i, LocationButtonRequest locationButtonRequest, ILocationButtonClient iLocationButtonClient) {
                this.this$0.latencyTracker.onActionStart(36);
                int callingUid = Binder.getCallingUid();
                if (isValidHostPackage(str, callingUid)) {
                    long jClearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        LocationButtonRenderService.access$openSession(this.this$0, str, callingUid, iBinder, i, locationButtonRequest, iLocationButtonClient);
                        return;
                    } finally {
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                    }
                }
                Slog.e("LocationButtonService", "Package name doesn't belong to the caller " + callingUid);
                try {
                    iLocationButtonClient.onSessionError(new ParcelableException(new SecurityException("Package name doesn't belong to the caller.")));
                } catch (RemoteException unused) {
                }
                this.this$0.latencyTracker.onActionCancel(36);
            }
        };
    }

    public static final void access$openSession(LocationButtonRenderService locationButtonRenderService, String str, int i, IBinder iBinder, int i2, LocationButtonRequest locationButtonRequest, ILocationButtonClient iLocationButtonClient) {
        Executor executor = locationButtonRenderService.executor;
        LocationButtonRenderService$openSession$1 locationButtonRenderService$openSession$1 = new LocationButtonRenderService$openSession$1();
        locationButtonRenderService$openSession$1.this$0 = locationButtonRenderService;
        locationButtonRenderService$openSession$1.$hostToken = iBinder;
        locationButtonRenderService$openSession$1.$displayId = i2;
        locationButtonRenderService$openSession$1.$hostPackageName = str;
        locationButtonRenderService$openSession$1.$hostPackageUid = i;
        locationButtonRenderService$openSession$1.$request = locationButtonRequest;
        locationButtonRenderService$openSession$1.$client = iLocationButtonClient;
        VarHandle.storeStoreFence();
        executor.execute(locationButtonRenderService$openSession$1);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.service.asBinder();
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        if (DEBUG) {
            Slog.d(LOG_TAG, "Location button service created.");
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        Executor executor = this.executor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }
}
