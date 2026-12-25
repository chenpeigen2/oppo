package com.android.systemui.screenshot.proxy;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.android.internal.infra.AndroidFuture;
import com.android.internal.infra.ServiceConnector;
import com.android.systemui.screenshot.proxy.IOnDoneCallback;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenshotProxyClient implements ScreenshotProxy {

    @SuppressLint({"ImplicitSamInstance"})
    private final ServiceConnector<IScreenshotProxy> proxyConnector;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.proxy.ScreenshotProxyClient$dismissKeyguard$2, reason: invalid class name */
    public final class AnonymousClass2 implements ServiceConnector.VoidJob {
        public /* synthetic */ ScreenshotProxyClient$dismissKeyguard$onDoneBinder$1 $onDoneBinder;

        public final void runNoResult(Object obj) {
            ((IScreenshotProxy) obj).dismissKeyguard(this.$onDoneBinder);
        }
    }

    public ScreenshotProxyClient(Context context) {
        this.proxyConnector = new ServiceConnector.Impl(context, new Intent(context, (Class<?>) ScreenshotProxyService.class), 1073741857, 0, ScreenshotProxyClient$proxyConnector$1.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.android.systemui.screenshot.proxy.ScreenshotProxyClient$dismissKeyguard$onDoneBinder$1] */
    @Override // com.android.systemui.screenshot.proxy.ScreenshotProxy
    public Object dismissKeyguard(Continuation continuation) {
        final CompletableDeferred CompletableDeferred = CompletableDeferredKt.CompletableDeferred((Job) null);
        ?? r1 = new IOnDoneCallback.Stub() { // from class: com.android.systemui.screenshot.proxy.ScreenshotProxyClient$dismissKeyguard$onDoneBinder$1
            @Override // com.android.systemui.screenshot.proxy.IOnDoneCallback
            public void onDone(boolean z) {
                ((CompletableDeferredImpl) CompletableDeferred).makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(Unit.INSTANCE);
            }
        };
        ServiceConnector<IScreenshotProxy> serviceConnector = this.proxyConnector;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$onDoneBinder = r1;
        VarHandle.storeStoreFence();
        if (serviceConnector.run(anonymousClass2)) {
            Object objAwait = CompletableDeferred.await(continuation);
            return objAwait == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwait : Unit.INSTANCE;
        }
        Log.wtf("SystemUiProxy", "Keyguard dismissal request failed");
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.screenshot.proxy.ScreenshotProxy
    public Object getFocusedDisplay(Continuation continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        AndroidFuture androidFuturePostForResult = this.proxyConnector.postForResult(ScreenshotProxyClient$getFocusedDisplay$2$1.INSTANCE);
        ScreenshotProxyClient$getFocusedDisplay$2$2 screenshotProxyClient$getFocusedDisplay$2$2 = new ScreenshotProxyClient$getFocusedDisplay$2$2(0);
        screenshotProxyClient$getFocusedDisplay$2$2.$k = safeContinuation;
        VarHandle.storeStoreFence();
        androidFuturePostForResult.whenComplete(screenshotProxyClient$getFocusedDisplay$2$2);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // com.android.systemui.screenshot.proxy.ScreenshotProxy
    public Object isNotificationShadeExpanded(Continuation continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        AndroidFuture androidFuturePostForResult = this.proxyConnector.postForResult(ScreenshotProxyClient$isNotificationShadeExpanded$2$1.INSTANCE);
        ScreenshotProxyClient$getFocusedDisplay$2$2 screenshotProxyClient$getFocusedDisplay$2$2 = new ScreenshotProxyClient$getFocusedDisplay$2$2(1);
        screenshotProxyClient$getFocusedDisplay$2$2.$k = safeContinuation;
        VarHandle.storeStoreFence();
        androidFuturePostForResult.whenComplete(screenshotProxyClient$getFocusedDisplay$2$2);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
