package androidx.car.app;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.ICarApp;
import androidx.car.app.serialization.Bundleable;
import androidx.car.app.utils.RemoteUtils;
import androidx.car.app.utils.ThreadUtils;
import androidx.car.app.validation.HostValidator;
import androidx.car.app.versioning.CarAppApiLevels;
import androidx.lifecycle.Lifecycle;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class CarAppBinder extends ICarApp.Stub {
    private Session mCurrentSession;
    private final SessionInfo mCurrentSessionInfo;
    private HandshakeInfo mHandshakeInfo;
    private HostValidator mHostValidator;
    private CarAppService mService;

    public CarAppBinder(CarAppService carAppService, SessionInfo sessionInfo) {
        this.mCurrentSessionInfo = sessionInfo;
    }

    private Lifecycle getCurrentLifecycle() {
        return null;
    }

    private HostValidator getHostValidator() {
        this.mHostValidator.getClass();
        return this.mHostValidator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getManager$7(String str, IOnDoneCallback iOnDoneCallback) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onAppCreate$0(ICarHost iCarHost, Configuration configuration, Intent intent) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onAppPause$3() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onAppResume$2() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onAppStart$1() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onAppStop$4() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onConfigurationChanged$6(Configuration configuration) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onNewIntent$5(Intent intent) {
        throw null;
    }

    private void onConfigurationChangedInternal(Session session, Configuration configuration) {
        Handler handler = ThreadUtils.HANDLER;
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("Not running on main thread when it is required to");
        }
        if (Log.isLoggable("CarApp", 3)) {
            Log.d("CarApp", "onCarConfigurationChanged configuration: " + configuration);
        }
        throw null;
    }

    private void onNewIntentInternal(Session session, Intent intent) {
        Handler handler = ThreadUtils.HANDLER;
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("Not running on main thread when it is required to");
        }
        throw null;
    }

    public void destroy() {
        onDestroyLifecycle();
        this.mHostValidator = null;
        this.mHandshakeInfo = null;
    }

    @Override // androidx.car.app.ICarApp
    public void getAppInfo(IOnDoneCallback iOnDoneCallback) {
        throw null;
    }

    public CarAppService getCarAppService() {
        return null;
    }

    public Session getCurrentSession() {
        return null;
    }

    public SessionInfo getCurrentSessionInfo() {
        return this.mCurrentSessionInfo;
    }

    public HandshakeInfo getHandshakeInfo() {
        return this.mHandshakeInfo;
    }

    @Override // androidx.car.app.ICarApp
    public int getInterfaceVersion() {
        return 1;
    }

    @Override // androidx.car.app.ICarApp
    public void getManager(String str, IOnDoneCallback iOnDoneCallback) {
        CarAppBinder$$ExternalSyntheticLambda5 carAppBinder$$ExternalSyntheticLambda5 = new CarAppBinder$$ExternalSyntheticLambda5();
        carAppBinder$$ExternalSyntheticLambda5.f$0 = this;
        carAppBinder$$ExternalSyntheticLambda5.f$1 = str;
        carAppBinder$$ExternalSyntheticLambda5.f$2 = iOnDoneCallback;
        VarHandle.storeStoreFence();
        ThreadUtils.runOnMain(carAppBinder$$ExternalSyntheticLambda5);
    }

    @Override // androidx.car.app.ICarApp
    public void onAppCreate(ICarHost iCarHost, Intent intent, Configuration configuration, IOnDoneCallback iOnDoneCallback) {
        if (Log.isLoggable("CarApp", 3)) {
            Log.d("CarApp", "onAppCreate intent: " + intent);
        }
        CarAppBinder$$ExternalSyntheticLambda4 carAppBinder$$ExternalSyntheticLambda4 = new CarAppBinder$$ExternalSyntheticLambda4();
        carAppBinder$$ExternalSyntheticLambda4.f$0 = this;
        carAppBinder$$ExternalSyntheticLambda4.f$1 = iCarHost;
        carAppBinder$$ExternalSyntheticLambda4.f$2 = configuration;
        carAppBinder$$ExternalSyntheticLambda4.f$3 = intent;
        VarHandle.storeStoreFence();
        RemoteUtils.dispatchCallFromHost(iOnDoneCallback, "onAppCreate", carAppBinder$$ExternalSyntheticLambda4);
        if (Log.isLoggable("CarApp", 3)) {
            Log.d("CarApp", "onAppCreate completed");
        }
    }

    @Override // androidx.car.app.ICarApp
    public void onAppPause(IOnDoneCallback iOnDoneCallback) {
        Lifecycle currentLifecycle = getCurrentLifecycle();
        CarAppBinder$$ExternalSyntheticLambda1 carAppBinder$$ExternalSyntheticLambda1 = new CarAppBinder$$ExternalSyntheticLambda1(0);
        carAppBinder$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        RemoteUtils.dispatchCallFromHost(currentLifecycle, iOnDoneCallback, "onAppPause", carAppBinder$$ExternalSyntheticLambda1);
    }

    @Override // androidx.car.app.ICarApp
    public void onAppResume(IOnDoneCallback iOnDoneCallback) {
        Lifecycle currentLifecycle = getCurrentLifecycle();
        CarAppBinder$$ExternalSyntheticLambda1 carAppBinder$$ExternalSyntheticLambda1 = new CarAppBinder$$ExternalSyntheticLambda1(3);
        carAppBinder$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        RemoteUtils.dispatchCallFromHost(currentLifecycle, iOnDoneCallback, "onAppResume", carAppBinder$$ExternalSyntheticLambda1);
    }

    @Override // androidx.car.app.ICarApp
    public void onAppStart(IOnDoneCallback iOnDoneCallback) {
        Lifecycle currentLifecycle = getCurrentLifecycle();
        CarAppBinder$$ExternalSyntheticLambda1 carAppBinder$$ExternalSyntheticLambda1 = new CarAppBinder$$ExternalSyntheticLambda1(1);
        carAppBinder$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        RemoteUtils.dispatchCallFromHost(currentLifecycle, iOnDoneCallback, "onAppStart", carAppBinder$$ExternalSyntheticLambda1);
    }

    @Override // androidx.car.app.ICarApp
    public void onAppStop(IOnDoneCallback iOnDoneCallback) {
        Lifecycle currentLifecycle = getCurrentLifecycle();
        CarAppBinder$$ExternalSyntheticLambda1 carAppBinder$$ExternalSyntheticLambda1 = new CarAppBinder$$ExternalSyntheticLambda1(2);
        carAppBinder$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        RemoteUtils.dispatchCallFromHost(currentLifecycle, iOnDoneCallback, "onAppStop", carAppBinder$$ExternalSyntheticLambda1);
    }

    public void onAutoDriveEnabled() {
    }

    @Override // androidx.car.app.ICarApp
    public void onConfigurationChanged(Configuration configuration, IOnDoneCallback iOnDoneCallback) {
        Lifecycle currentLifecycle = getCurrentLifecycle();
        CarAppBinder$$ExternalSyntheticLambda0 carAppBinder$$ExternalSyntheticLambda0 = new CarAppBinder$$ExternalSyntheticLambda0(0);
        carAppBinder$$ExternalSyntheticLambda0.f$0 = this;
        carAppBinder$$ExternalSyntheticLambda0.f$1 = configuration;
        VarHandle.storeStoreFence();
        RemoteUtils.dispatchCallFromHost(currentLifecycle, iOnDoneCallback, "onConfigurationChanged", carAppBinder$$ExternalSyntheticLambda0);
    }

    public void onDestroyLifecycle() {
    }

    @Override // androidx.car.app.ICarApp
    public void onHandshakeCompleted(Bundleable bundleable, IOnDoneCallback iOnDoneCallback) {
        throw null;
    }

    @Override // androidx.car.app.ICarApp
    public void onNewIntent(Intent intent, IOnDoneCallback iOnDoneCallback) {
        Lifecycle currentLifecycle = getCurrentLifecycle();
        CarAppBinder$$ExternalSyntheticLambda0 carAppBinder$$ExternalSyntheticLambda0 = new CarAppBinder$$ExternalSyntheticLambda0(1);
        carAppBinder$$ExternalSyntheticLambda0.f$0 = this;
        carAppBinder$$ExternalSyntheticLambda0.f$1 = intent;
        VarHandle.storeStoreFence();
        RemoteUtils.dispatchCallFromHost(currentLifecycle, iOnDoneCallback, "onNewIntent", carAppBinder$$ExternalSyntheticLambda0);
    }

    public void setHandshakeInfo(HandshakeInfo handshakeInfo) {
        int hostCarAppApiLevel = handshakeInfo.getHostCarAppApiLevel();
        if (hostCarAppApiLevel < CarAppApiLevels.getOldest() || hostCarAppApiLevel > CarAppApiLevels.getLatest()) {
            Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(hostCarAppApiLevel, "Invalid Car App API level received: "));
        } else {
            this.mHandshakeInfo = handshakeInfo;
        }
    }
}
