package com.android.systemui.screencapture.common.data.repository;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.media.projection.IAppContentProjectionCallback;
import android.os.IBinder;
import android.os.RemoteCallback;
import android.util.Log;
import java.lang.invoke.VarHandle;
import kotlin.Result;
import kotlin.ResultKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureAppContentRepositoryImpl$makeServiceConnection$1 implements ServiceConnection {
    public /* synthetic */ int $iconSizePx;
    public /* synthetic */ ProducerScope $producerScope;
    public /* synthetic */ int $thumbnailHeightPx;
    public /* synthetic */ int $thumbnailWidthPx;
    public IAppContentProjectionCallback callback;
    public /* synthetic */ ScreenCaptureAppContentRepositoryImpl this$0;

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        String str = "Binding died for " + componentName;
        Log.w("AppContentRepository", str);
        this.$producerScope.mo11133trySendJP2dKIU(new Result(Result.m10817constructorimpl(ResultKt.createFailure(new IllegalStateException(str)))));
        this.$producerScope.close(null);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        IAppContentProjectionCallback iAppContentProjectionCallbackAsInterface = IAppContentProjectionCallback.Stub.asInterface(iBinder);
        if (iAppContentProjectionCallbackAsInterface == null) {
            String str = "Invalid service IBinder: " + iBinder;
            Log.w("AppContentRepository", str);
            this.$producerScope.mo11133trySendJP2dKIU(new Result(Result.m10817constructorimpl(ResultKt.createFailure(new IllegalArgumentException(str)))));
            this.$producerScope.close(null);
            return;
        }
        this.callback = iAppContentProjectionCallbackAsInterface;
        ProducerScope producerScope = this.$producerScope;
        ScreenCaptureAppContentRepositoryImpl$makeServiceConnection$1$onServiceConnected$listener$1 screenCaptureAppContentRepositoryImpl$makeServiceConnection$1$onServiceConnected$listener$1 = new ScreenCaptureAppContentRepositoryImpl$makeServiceConnection$1$onServiceConnected$listener$1();
        screenCaptureAppContentRepositoryImpl$makeServiceConnection$1$onServiceConnected$listener$1.$producerScope = producerScope;
        screenCaptureAppContentRepositoryImpl$makeServiceConnection$1$onServiceConnected$listener$1.$projectionCallback = iAppContentProjectionCallbackAsInterface;
        VarHandle.storeStoreFence();
        BuildersKt.launch$default(this.this$0.scope, this.this$0.bgContext, null, new ScreenCaptureAppContentRepositoryImpl$makeServiceConnection$1$onServiceConnected$1(iAppContentProjectionCallbackAsInterface, new RemoteCallback(screenCaptureAppContentRepositoryImpl$makeServiceConnection$1$onServiceConnected$listener$1), this.$thumbnailWidthPx, this.$thumbnailHeightPx, this.$iconSizePx, this.$producerScope, null), 2);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        IAppContentProjectionCallback iAppContentProjectionCallback = this.callback;
        if (iAppContentProjectionCallback != null) {
            ScreenCaptureAppContentRepositoryImpl screenCaptureAppContentRepositoryImpl = this.this$0;
            BuildersKt.launch$default(screenCaptureAppContentRepositoryImpl.scope, screenCaptureAppContentRepositoryImpl.bgContext, null, new ScreenCaptureAppContentRepositoryImpl$makeServiceConnection$1$onServiceDisconnected$1$1(iAppContentProjectionCallback, null), 2);
        }
        this.callback = null;
    }
}
