package androidx.car.app.utils;

import android.graphics.Rect;
import android.os.RemoteException;
import android.util.Log;
import androidx.car.app.HostException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.ISurfaceCallback;
import androidx.car.app.OnDoneCallback;
import androidx.car.app.SurfaceCallback;
import androidx.car.app.serialization.Bundleable;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class RemoteUtils {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface HostCall {
        Object dispatch();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface RemoteCall {
        void call();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class SurfaceCallbackStub extends ISurfaceCallback.Stub {
        private final Lifecycle mLifecycle;
        private SurfaceCallback mSurfaceCallback;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.car.app.utils.RemoteUtils$SurfaceCallbackStub$1, reason: invalid class name */
        /* loaded from: classes3.dex */
        public final class AnonymousClass1 implements DefaultLifecycleObserver {
            public /* synthetic */ SurfaceCallbackStub this$0;

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* bridge */ /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
                super.onCreate(lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public final void onDestroy(LifecycleOwner lifecycleOwner) {
                SurfaceCallbackStub.access$002(this.this$0, null);
                lifecycleOwner.getLifecycle().removeObserver(this);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* bridge */ /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
                super.onPause(lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* bridge */ /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
                super.onResume(lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* bridge */ /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
                super.onStart(lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* bridge */ /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
                super.onStop(lifecycleOwner);
            }
        }

        public SurfaceCallbackStub(Lifecycle lifecycle, SurfaceCallback surfaceCallback) {
            this.mLifecycle = lifecycle;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            lifecycle.addObserver(anonymousClass1);
        }

        public static /* synthetic */ SurfaceCallback access$002(SurfaceCallbackStub surfaceCallbackStub, SurfaceCallback surfaceCallback) {
            surfaceCallbackStub.getClass();
            return surfaceCallback;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onClick$7(float f, float f2) {
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onFling$5(float f, float f2) {
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onScale$6(float f, float f2, float f3) {
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onScroll$4(float f, float f2) {
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onStableAreaChanged$2(Rect rect) {
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onSurfaceAvailable$0(Bundleable bundleable) {
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onSurfaceDestroyed$3(Bundleable bundleable) {
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onVisibleAreaChanged$1(Rect rect) {
            return null;
        }

        @Override // androidx.car.app.ISurfaceCallback
        public int getInterfaceVersion() {
            return 1;
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onClick(float f, float f2) {
            Lifecycle lifecycle = this.mLifecycle;
            RemoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda1 remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda1 = new RemoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda1(0);
            remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda1.f$0 = this;
            remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda1.f$1 = f;
            remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda1.f$2 = f2;
            VarHandle.storeStoreFence();
            RemoteUtils.dispatchCallFromHost(lifecycle, "onClick", remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda1);
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onFling(float f, float f2) {
            Lifecycle lifecycle = this.mLifecycle;
            RemoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda1 remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda1 = new RemoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda1(2);
            remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda1.f$0 = this;
            remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda1.f$1 = f;
            remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda1.f$2 = f2;
            VarHandle.storeStoreFence();
            RemoteUtils.dispatchCallFromHost(lifecycle, "onFling", remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda1);
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onScale(float f, float f2, float f3) {
            Lifecycle lifecycle = this.mLifecycle;
            RemoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda6 remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda6 = new RemoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda6();
            remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda6.f$0 = this;
            remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda6.f$1 = f;
            remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda6.f$2 = f2;
            remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda6.f$3 = f3;
            VarHandle.storeStoreFence();
            RemoteUtils.dispatchCallFromHost(lifecycle, "onScale", remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda6);
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onScroll(float f, float f2) {
            Lifecycle lifecycle = this.mLifecycle;
            RemoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda1 remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda1 = new RemoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda1(1);
            remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda1.f$0 = this;
            remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda1.f$1 = f;
            remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda1.f$2 = f2;
            VarHandle.storeStoreFence();
            RemoteUtils.dispatchCallFromHost(lifecycle, "onScroll", remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda1);
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onStableAreaChanged(Rect rect, IOnDoneCallback iOnDoneCallback) {
            Lifecycle lifecycle = this.mLifecycle;
            RemoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda2 remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda2 = new RemoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda2(1);
            remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda2.f$0 = this;
            remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda2.f$1 = rect;
            VarHandle.storeStoreFence();
            RemoteUtils.dispatchCallFromHost(lifecycle, iOnDoneCallback, "onStableAreaChanged", remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda2);
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onSurfaceAvailable(Bundleable bundleable, IOnDoneCallback iOnDoneCallback) {
            Lifecycle lifecycle = this.mLifecycle;
            RemoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda0 remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda0 = new RemoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda0(1);
            remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda0.f$0 = this;
            remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda0.f$1 = bundleable;
            VarHandle.storeStoreFence();
            RemoteUtils.dispatchCallFromHost(lifecycle, iOnDoneCallback, "onSurfaceAvailable", remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda0);
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onSurfaceDestroyed(Bundleable bundleable, IOnDoneCallback iOnDoneCallback) {
            Lifecycle lifecycle = this.mLifecycle;
            RemoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda0 remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda0 = new RemoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda0(0);
            remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda0.f$0 = this;
            remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda0.f$1 = bundleable;
            VarHandle.storeStoreFence();
            RemoteUtils.dispatchCallFromHost(lifecycle, iOnDoneCallback, "onSurfaceDestroyed", remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda0);
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onVisibleAreaChanged(Rect rect, IOnDoneCallback iOnDoneCallback) {
            Lifecycle lifecycle = this.mLifecycle;
            RemoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda2 remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda2 = new RemoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda2(0);
            remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda2.f$0 = this;
            remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda2.f$1 = rect;
            VarHandle.storeStoreFence();
            RemoteUtils.dispatchCallFromHost(lifecycle, iOnDoneCallback, "onVisibleAreaChanged", remoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda2);
        }
    }

    public static IOnDoneCallback createOnDoneCallbackStub() {
        return new IOnDoneCallback.Stub(null) { // from class: androidx.car.app.utils.RemoteUtils.1
            final /* synthetic */ OnDoneCallback val$callback;

            @Override // androidx.car.app.IOnDoneCallback
            public int getInterfaceVersion() {
                return 1;
            }

            @Override // androidx.car.app.IOnDoneCallback
            public void onFailure(Bundleable bundleable) {
                throw null;
            }

            @Override // androidx.car.app.IOnDoneCallback
            public void onSuccess(Bundleable bundleable) {
                throw null;
            }
        };
    }

    public static void dispatchCallFromHost(Lifecycle lifecycle, IOnDoneCallback iOnDoneCallback, String str, HostCall hostCall) {
        RemoteUtils$$ExternalSyntheticLambda4 remoteUtils$$ExternalSyntheticLambda4 = new RemoteUtils$$ExternalSyntheticLambda4();
        remoteUtils$$ExternalSyntheticLambda4.f$0 = lifecycle;
        remoteUtils$$ExternalSyntheticLambda4.f$1 = iOnDoneCallback;
        remoteUtils$$ExternalSyntheticLambda4.f$2 = str;
        remoteUtils$$ExternalSyntheticLambda4.f$3 = hostCall;
        VarHandle.storeStoreFence();
        ThreadUtils.runOnMain(remoteUtils$$ExternalSyntheticLambda4);
    }

    public static void dispatchCallToHost(String str, RemoteCall remoteCall) {
        try {
            dispatchCallToHostForResult(str, remoteCall);
        } catch (RemoteException e) {
            Log.e("CarApp.Dispatch", "Host unresponsive when dispatching call ".concat(str), e);
        }
    }

    public static void dispatchCallToHostForResult(String str, RemoteCall remoteCall) {
        try {
            if (Log.isLoggable("CarApp", 3)) {
                Log.d("CarApp", "Dispatching call " + str + " to host");
            }
            remoteCall.call();
        } catch (SecurityException e) {
            throw e;
        } catch (RuntimeException e2) {
            throw new HostException(Bundler$$ExternalSyntheticOutline0.m("Remote ", str, " call failed"), e2);
        }
    }

    public static void sendFailureResponseToHost(IOnDoneCallback iOnDoneCallback, String str, Throwable th) {
        String strConcat = str.concat(" onFailure");
        RemoteUtils$$ExternalSyntheticLambda0 remoteUtils$$ExternalSyntheticLambda0 = new RemoteUtils$$ExternalSyntheticLambda0(1);
        remoteUtils$$ExternalSyntheticLambda0.f$0 = iOnDoneCallback;
        remoteUtils$$ExternalSyntheticLambda0.f$1 = th;
        remoteUtils$$ExternalSyntheticLambda0.f$2 = str;
        VarHandle.storeStoreFence();
        dispatchCallToHost(strConcat, remoteUtils$$ExternalSyntheticLambda0);
    }

    public static void sendSuccessResponseToHost(IOnDoneCallback iOnDoneCallback, String str, Object obj) {
        String strConcat = str.concat(" onSuccess");
        RemoteUtils$$ExternalSyntheticLambda0 remoteUtils$$ExternalSyntheticLambda0 = new RemoteUtils$$ExternalSyntheticLambda0(0);
        remoteUtils$$ExternalSyntheticLambda0.f$0 = iOnDoneCallback;
        remoteUtils$$ExternalSyntheticLambda0.f$1 = obj;
        remoteUtils$$ExternalSyntheticLambda0.f$2 = str;
        VarHandle.storeStoreFence();
        dispatchCallToHost(strConcat, remoteUtils$$ExternalSyntheticLambda0);
    }

    public static void dispatchCallFromHost(IOnDoneCallback iOnDoneCallback, String str, HostCall hostCall) {
        RemoteUtils$$ExternalSyntheticLambda2 remoteUtils$$ExternalSyntheticLambda2 = new RemoteUtils$$ExternalSyntheticLambda2(1);
        remoteUtils$$ExternalSyntheticLambda2.f$0 = iOnDoneCallback;
        remoteUtils$$ExternalSyntheticLambda2.f$2 = str;
        remoteUtils$$ExternalSyntheticLambda2.f$1 = hostCall;
        VarHandle.storeStoreFence();
        ThreadUtils.runOnMain(remoteUtils$$ExternalSyntheticLambda2);
    }

    public static void dispatchCallFromHost(Lifecycle lifecycle, String str, HostCall hostCall) {
        RemoteUtils$$ExternalSyntheticLambda2 remoteUtils$$ExternalSyntheticLambda2 = new RemoteUtils$$ExternalSyntheticLambda2(0);
        remoteUtils$$ExternalSyntheticLambda2.f$0 = lifecycle;
        remoteUtils$$ExternalSyntheticLambda2.f$1 = hostCall;
        remoteUtils$$ExternalSyntheticLambda2.f$2 = str;
        VarHandle.storeStoreFence();
        ThreadUtils.runOnMain(remoteUtils$$ExternalSyntheticLambda2);
    }
}
