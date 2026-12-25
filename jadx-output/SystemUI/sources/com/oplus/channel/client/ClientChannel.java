package com.oplus.channel.client;

import android.content.Context;
import androidx.core.view.ViewKt$$ExternalSyntheticBUOutline0;
import com.oplus.channel.client.utils.ClientDI;
import com.oplus.channel.client.utils.LogUtil;
import com.oplus.channel.client.utils.NamedThreadFactory;
import com.oplus.channel.client.utils.WorkHandler;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ClientChannel {
    private static final long COUNTDOWN_TIME = 200;
    private static final int DEFAULT_THREAD_NUM = 1;
    private static final String TAG = "ClientChannel";
    private static volatile IClientUserContext userContext;
    public static final ClientChannel INSTANCE = new ClientChannel();
    private static final CountDownLatch countDownLatch = new CountDownLatch(1);
    private static final AtomicBoolean isInitialed = new AtomicBoolean(false);
    private static final List<ClientProxy> clientList = new ArrayList();
    private static final Lazy batchClientProxy$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.channel.client.ClientChannel$batchClientProxy$2
        /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.channel.client.ClientChannel$batchClientProxy$2$1] */
        @Override // kotlin.jvm.functions.Function0
        public final AnonymousClass1 invoke() {
            return new IBatchClientProxy() { // from class: com.oplus.channel.client.ClientChannel$batchClientProxy$2.1
                @Override // com.oplus.channel.client.IBatchClientProxy
                public boolean batchCallback(String str, List<String> list, byte[] bArr) {
                    Object next;
                    LogUtil.d("ClientChannel", Intrinsics.stringPlus(str, "batchCallback clientName:"));
                    Iterator<T> it = ClientChannel.INSTANCE.getClientList().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        if (Intrinsics.areEqual(((ClientProxy) next).getClientName(), str)) {
                            break;
                        }
                    }
                    ClientProxy clientProxy = (ClientProxy) next;
                    Boolean boolValueOf = clientProxy != null ? Boolean.valueOf(clientProxy.batchCallback(str, list, bArr)) : null;
                    if (boolValueOf != null) {
                        return boolValueOf.booleanValue();
                    }
                    LogUtil.w("ClientChannel", "batchCallback clientName:" + str + " clientProxy not found");
                    return false;
                }
            };
        }
    });

    private ClientChannel() {
    }

    /* renamed from: destroy$lambda-8, reason: not valid java name */
    private static final ExecutorService m9896destroy$lambda8(Lazy lazy) {
        return (ExecutorService) lazy.getValue();
    }

    public static /* synthetic */ void initClientChannel$default(ClientChannel clientChannel, Context context, ExecutorService executorService, int i, Object obj) {
        if ((i & 2) != 0) {
            executorService = Executors.newFixedThreadPool(1, new NamedThreadFactory(TAG));
        }
        clientChannel.initClientChannel(context, executorService);
    }

    public final void destroy() {
        Lazy lazy;
        LogUtil.i(TAG, "destroy");
        if (isInitialed.compareAndSet(true, false)) {
            WorkHandler.Companion.getInstance().quitSafely();
            synchronized (clientList) {
                try {
                    Iterator<T> it = INSTANCE.getClientList().iterator();
                    while (it.hasNext()) {
                        ((ClientProxy) it.next()).destroy();
                    }
                    INSTANCE.getClientList().clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            ClientDI clientDI = ClientDI.INSTANCE;
            if (clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(ExecutorService.class)) == null) {
                clientDI.onError("the class of [" + ((Object) Reflection.getOrCreateKotlinClass(ExecutorService.class).getSimpleName()) + "] are not injected");
                lazy = new Lazy() { // from class: com.oplus.channel.client.ClientChannel$destroy$$inlined$injectSingle$1
                    @Override // kotlin.Lazy
                    public ExecutorService getValue() {
                        return null;
                    }

                    @Override // kotlin.Lazy
                    public boolean isInitialized() {
                        return false;
                    }
                };
            } else {
                Lazy lazy2 = clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(ExecutorService.class));
                if (lazy2 == null) {
                    ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type kotlin.Lazy<T of com.oplus.channel.client.utils.ClientDI.injectSingle>");
                    return;
                }
                lazy = lazy2;
            }
            ExecutorService executorServiceM9896destroy$lambda8 = m9896destroy$lambda8(lazy);
            if (executorServiceM9896destroy$lambda8 != null) {
                executorServiceM9896destroy$lambda8.shutdown();
            }
            clientDI.destroy();
        }
    }

    public final IBatchClientProxy getBatchClientProxy() {
        return (IBatchClientProxy) batchClientProxy$delegate.getValue();
    }

    public final List<ClientProxy> getClientList() {
        return clientList;
    }

    public final IClientUserContext getUserContext$client_release() {
        return userContext;
    }

    public final void initClientChannel(final Context context, final ExecutorService executorService) {
        LogUtil.i(TAG, "initClientChannel by Context");
        if (!isInitialed.compareAndSet(false, true)) {
            LogUtil.i(TAG, "initClientChannel, other thread is executing this method.");
            return;
        }
        ClientDI clientDI = ClientDI.INSTANCE;
        final Function0 function0 = new Function0() { // from class: com.oplus.channel.client.ClientChannel.initClientChannel.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Context invoke() {
                return context;
            }
        };
        if (clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(Context.class)) != null) {
            clientDI.onError("Object of the same class [" + ((Object) Reflection.getOrCreateKotlinClass(Context.class).getSimpleName()) + "] type are injected");
        } else {
            clientDI.getSingleInstanceMap().put(Reflection.getOrCreateKotlinClass(Context.class), LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.channel.client.ClientChannel$initClientChannel$$inlined$single$1
                {
                    super(0);
                }

                /* JADX WARN: Type inference failed for: r0v2, types: [android.content.Context, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function0
                public final Context invoke() {
                    return function0.invoke();
                }
            }));
        }
        final Function0 function02 = new Function0() { // from class: com.oplus.channel.client.ClientChannel.initClientChannel.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ExecutorService invoke() {
                return executorService;
            }
        };
        if (clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(ExecutorService.class)) != null) {
            clientDI.onError("Object of the same class [" + ((Object) Reflection.getOrCreateKotlinClass(ExecutorService.class).getSimpleName()) + "] type are injected");
        } else {
            clientDI.getSingleInstanceMap().put(Reflection.getOrCreateKotlinClass(ExecutorService.class), LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.channel.client.ClientChannel$initClientChannel$$inlined$single$2
                {
                    super(0);
                }

                /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.concurrent.ExecutorService] */
                @Override // kotlin.jvm.functions.Function0
                public final ExecutorService invoke() {
                    return function02.invoke();
                }
            }));
        }
        ClientChannel$$ExternalSyntheticLambda0 clientChannel$$ExternalSyntheticLambda0 = new ClientChannel$$ExternalSyntheticLambda0();
        clientChannel$$ExternalSyntheticLambda0.f$0 = context;
        VarHandle.storeStoreFence();
        executorService.submit(clientChannel$$ExternalSyntheticLambda0);
        countDownLatch.countDown();
    }

    public final void initClientImpl(String str, String str2, IClient iClient) throws InterruptedException {
        countDownLatch.await(200L, TimeUnit.MILLISECONDS);
        synchronized (clientList) {
            LogUtil.i(TAG, "initClientImpl serverAuthority = [" + str + "], clientName = [" + str2 + "], client = [" + iClient + ']');
            INSTANCE.getClientList().add(new ClientProxy(str, str2, iClient, null, 8, null));
        }
    }

    public final void releaseClientImpl(String str, String str2) {
        Object next;
        synchronized (clientList) {
            try {
                LogUtil.i(TAG, "releaseClientImpl serverAuthority = " + str + " clientName = " + str2);
                Iterator<T> it = INSTANCE.getClientList().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    ClientProxy clientProxy = (ClientProxy) next;
                    if (Intrinsics.areEqual(clientProxy.getServerAuthority(), str) && Intrinsics.areEqual(clientProxy.getClientName(), str2)) {
                        break;
                    }
                }
                ClientProxy clientProxy2 = (ClientProxy) next;
                if (clientProxy2 != null) {
                    clientProxy2.destroy();
                }
                if (clientProxy2 != null) {
                    INSTANCE.getClientList().remove(clientProxy2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void setUserContext(IClientUserContext iClientUserContext) {
        userContext = iClientUserContext;
        LogUtil.i(TAG, Intrinsics.stringPlus(iClientUserContext, "setUserContext.userContext="));
    }

    public final void setUserContext$client_release(IClientUserContext iClientUserContext) {
        userContext = iClientUserContext;
    }

    public final void initClientImpl(String str, String str2, IClient iClient, Context context) throws InterruptedException {
        countDownLatch.await(200L, TimeUnit.MILLISECONDS);
        synchronized (clientList) {
            LogUtil.i(TAG, "initClientImpl serverAuthority = [" + str + "], clientName = [" + str2 + "], client = [" + iClient + ']');
            INSTANCE.getClientList().add(new ClientProxy(str, str2, iClient, context));
        }
    }
}
