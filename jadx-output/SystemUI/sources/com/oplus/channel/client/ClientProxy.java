package com.oplus.channel.client;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.annotation.Keep;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import androidx.core.view.ViewKt$$ExternalSyntheticBUOutline0;
import com.oplus.base.ocrscanner.oseesdk.utils.ApplicationUtil$$ExternalSyntheticOutline0;
import com.oplus.channel.client.data.CommandClient;
import com.oplus.channel.client.utils.ClientDI;
import com.oplus.channel.client.utils.Constants;
import com.oplus.channel.client.utils.LogUtil;
import com.oplus.channel.client.utils.WorkHandler;
import com.oplus.pantanal.seedling.convertor.WidgetCodeToSeedlingCardConvertor;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ClientProxy implements IBatchClientProxy {
    public static final int CALLBACKID_SIZE = 3;
    public static final String CLIENT_NAME_ASSISTANT = "card_service";
    public static final String CLIENT_NAME_LAUNCHER = "card_service_launcher";
    public static final Companion Companion = new Companion(null);
    public static final int LIMIT_CHANNEL_MAX = 20;
    public static final String TAG = "ClientProxy.";
    private final AtomicBoolean batchCallBackSupport;
    private final String clientName;
    private final Context context;
    private final Lazy contextDI$delegate;
    private final CopyOnWriteArrayList<String> currentObserveRes;
    private final IClient iClient;
    private final String logTag;
    private final ClientProxy$observer$1 observer;
    private final String serverAuthority;
    private boolean shouldRetryRegister;
    private final Uri uri;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Keep
    /* loaded from: classes6.dex */
    public final class ActionIdentify {
        private final String action;
        private final String cardId;
        private final String hostId;
        private final String type;

        public ActionIdentify(String str, String str2, String str3, String str4) {
            this.type = str;
            this.cardId = str2;
            this.hostId = str3;
            this.action = str4;
        }

        public static /* synthetic */ ActionIdentify copy$default(ActionIdentify actionIdentify, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = actionIdentify.type;
            }
            if ((i & 2) != 0) {
                str2 = actionIdentify.cardId;
            }
            if ((i & 4) != 0) {
                str3 = actionIdentify.hostId;
            }
            if ((i & 8) != 0) {
                str4 = actionIdentify.action;
            }
            return actionIdentify.copy(str, str2, str3, str4);
        }

        public final String component1() {
            return this.type;
        }

        public final String component2() {
            return this.cardId;
        }

        public final String component3() {
            return this.hostId;
        }

        public final String component4() {
            return this.action;
        }

        public final ActionIdentify copy(String str, String str2, String str3, String str4) {
            return new ActionIdentify(str, str2, str3, str4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ActionIdentify)) {
                return false;
            }
            ActionIdentify actionIdentify = (ActionIdentify) obj;
            return Intrinsics.areEqual(this.type, actionIdentify.type) && Intrinsics.areEqual(this.cardId, actionIdentify.cardId) && Intrinsics.areEqual(this.hostId, actionIdentify.hostId) && Intrinsics.areEqual(this.action, actionIdentify.action);
        }

        public final String getAction() {
            return this.action;
        }

        public final String getCardId() {
            return this.cardId;
        }

        public final String getHostId() {
            return this.hostId;
        }

        public final String getType() {
            return this.type;
        }

        public int hashCode() {
            return this.action.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.type.hashCode() * 31, 31, this.cardId), 31, this.hostId);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("ActionIdentify(type=");
            sb.append(this.type);
            sb.append(", cardId=");
            sb.append(this.cardId);
            sb.append(", hostId=");
            sb.append(this.hostId);
            sb.append(", action=");
            return OpaqueKey$$ExternalSyntheticOutline0.m(sb, this.action, ')');
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PullResult {
        private final List<CommandClient> commandClients;
        private final boolean idleState;

        public PullResult(List<CommandClient> list, boolean z) {
            this.commandClients = list;
            this.idleState = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PullResult copy$default(PullResult pullResult, List list, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                list = pullResult.commandClients;
            }
            if ((i & 2) != 0) {
                z = pullResult.idleState;
            }
            return pullResult.copy(list, z);
        }

        public final List<CommandClient> component1() {
            return this.commandClients;
        }

        public final boolean component2() {
            return this.idleState;
        }

        public final PullResult copy(List<CommandClient> list, boolean z) {
            return new PullResult(list, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PullResult)) {
                return false;
            }
            PullResult pullResult = (PullResult) obj;
            return Intrinsics.areEqual(this.commandClients, pullResult.commandClients) && this.idleState == pullResult.idleState;
        }

        public final List<CommandClient> getCommandClients() {
            return this.commandClients;
        }

        public final boolean getIdleState() {
            return this.idleState;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            int iHashCode = this.commandClients.hashCode() * 31;
            boolean z = this.idleState;
            int i = z;
            if (z != 0) {
                i = 1;
            }
            return iHashCode + i;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("PullResult(commandClients=");
            sb.append(this.commandClients);
            sb.append(", idleState=");
            return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.idleState, ')');
        }
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [com.oplus.channel.client.ClientProxy$observer$1] */
    public ClientProxy(String str, String str2, IClient iClient, Context context) {
        Lazy lazy;
        this.serverAuthority = str;
        this.clientName = str2;
        this.iClient = iClient;
        this.context = context;
        ClientDI clientDI = ClientDI.INSTANCE;
        if (clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(Context.class)) == null) {
            clientDI.onError("the class of [" + ((Object) Reflection.getOrCreateKotlinClass(Context.class).getSimpleName()) + "] are not injected");
            lazy = new Lazy() { // from class: com.oplus.channel.client.ClientProxy$special$$inlined$injectSingle$1
                @Override // kotlin.Lazy
                public Context getValue() {
                    return null;
                }

                @Override // kotlin.Lazy
                public boolean isInitialized() {
                    return false;
                }
            };
        } else {
            Lazy lazy2 = clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(Context.class));
            if (lazy2 == null) {
                ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type kotlin.Lazy<T of com.oplus.channel.client.utils.ClientDI.injectSingle>");
                throw null;
            }
            lazy = lazy2;
        }
        this.contextDI$delegate = lazy;
        this.uri = Uri.parse("content://" + str + "/pull/" + str2);
        this.currentObserveRes = new CopyOnWriteArrayList<>();
        this.shouldRetryRegister = true;
        this.logTag = Intrinsics.stringPlus(getLogHeadTag(str2), TAG);
        this.batchCallBackSupport = new AtomicBoolean(false);
        final Handler handler = WorkHandler.Companion.getInstance().getHandler();
        this.observer = new ContentObserver(handler) { // from class: com.oplus.channel.client.ClientProxy$observer$1
            @Override // android.database.ContentObserver
            public void onChange(boolean z) {
                LogUtil.d(this.this$0.logTag, "onChange selfChange = [" + z + ']');
                this.this$0.pullAndRunCommand();
            }
        };
        pullAndRunCommand();
    }

    private final ActionIdentify actionIdentifySelector(CommandClient commandClient) {
        String strValueOf;
        String callbackId;
        int methodType = commandClient.getMethodType();
        if (methodType != 0) {
            if (methodType == 2 || methodType == 3) {
                strValueOf = String.valueOf(commandClient.getMethodType());
                callbackId = commandClient.getCallbackId();
            }
            return new ActionIdentify(strValueOf, callbackId, "", "");
        }
        byte[] params = commandClient.getParams();
        if (params != null) {
            return this.iClient.getRequestActionIdentify(params);
        }
        strValueOf = "";
        callbackId = strValueOf;
        return new ActionIdentify(strValueOf, callbackId, "", "");
    }

    private final boolean calculateUnObserve(boolean z, HashMap<String, byte[]> map, List<String> list) {
        for (String str : this.currentObserveRes) {
            if (!map.containsKey(str) && !list.contains(str)) {
                processUnObserve(str);
                z = true;
            }
        }
        return z;
    }

    private final Context getClientContext() {
        Context context = this.context;
        return context == null ? getContextDI() : context;
    }

    private final Context getContextDI() {
        return (Context) this.contextDI$delegate.getValue();
    }

    private final String getLogHeadTag(String str) {
        try {
            return (String) StringsKt__StringsKt.split$default(str, new String[]{"."}, 0, 6).get(r0.size() - 1);
        } catch (Throwable th) {
            if (ApplicationUtil$$ExternalSyntheticOutline0.m(th) != null) {
                LogUtil.d(this.logTag, Intrinsics.stringPlus(str, "client name is "));
            }
            return str;
        }
    }

    private final List<CommandClient> getProcessCommands(List<CommandClient> list) {
        String str = this.clientName;
        if (Intrinsics.areEqual(str, CLIENT_NAME_ASSISTANT) ? true : Intrinsics.areEqual(str, CLIENT_NAME_LAUNCHER)) {
            LogUtil.d(this.logTag, "getProcessCommands: clientName = " + this.clientName + ", commandClients=" + list);
            return list;
        }
        ArrayList arrayList = new ArrayList();
        List listReversed = CollectionsKt___CollectionsKt.reversed(list);
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listReversed) {
            ActionIdentify actionIdentifyActionIdentifySelector = actionIdentifySelector((CommandClient) obj);
            arrayList.add(actionIdentifyActionIdentifySelector);
            if (hashSet.add(actionIdentifyActionIdentifySelector)) {
                arrayList2.add(obj);
            }
        }
        List<CommandClient> listReversed2 = CollectionsKt___CollectionsKt.reversed(arrayList2);
        LogUtil.d(this.logTag, Intrinsics.stringPlus(CollectionsKt___CollectionsKt.reversed(CollectionsKt___CollectionsKt.distinct(arrayList)), "getProcessCommands: detail processCommands = "));
        return listReversed2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ContentProviderClient getProviderClient() {
        ContentResolver contentResolver;
        IClientUserContext userContext$client_release = ClientChannel.INSTANCE.getUserContext$client_release();
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = null;
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient2 = userContext$client_release == null ? null : userContext$client_release.acquireUnstableContentProviderClient(this.serverAuthority);
        if (contentProviderClientAcquireUnstableContentProviderClient2 == null) {
            Context clientContext = getClientContext();
            if (clientContext != null && (contentResolver = clientContext.getContentResolver()) != null) {
                contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(this.serverAuthority);
            }
        } else {
            contentProviderClientAcquireUnstableContentProviderClient = contentProviderClientAcquireUnstableContentProviderClient2;
        }
        LogUtil.d(TAG, "getProviderClient, providerClient=" + contentProviderClientAcquireUnstableContentProviderClient + ", serverAuthority=" + this.serverAuthority + ", context=" + getClientContext());
        return contentProviderClientAcquireUnstableContentProviderClient;
    }

    private final List<CommandClient> limitCardDataChannel(List<CommandClient> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (((CommandClient) obj).getMethodType() == 2) {
                arrayList2.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList2.get(i);
            i++;
            CommandClient commandClient = (CommandClient) obj2;
            List listSplit$default = StringsKt__StringsKt.split$default(commandClient.getCallbackId(), new String[]{WidgetCodeToSeedlingCardConvertor.CARD_SPLIT}, 0, 6);
            String strStringPlus = listSplit$default.size() == 3 ? Intrinsics.stringPlus((String) listSplit$default.get(2), (String) listSplit$default.get(0)) : commandClient.getCallbackId();
            Object arrayList3 = linkedHashMap.get(strStringPlus);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap.put(strStringPlus, arrayList3);
            }
            ((List) arrayList3).add(obj2);
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.addAll(CollectionsKt___CollectionsKt.take(CollectionsKt___CollectionsKt.sortedWith((Iterable) ((Map.Entry) it.next()).getValue(), new Comparator() { // from class: com.oplus.channel.client.ClientProxy$limitCardDataChannel$lambda-23$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    List listSplit$default2 = StringsKt__StringsKt.split$default(((CommandClient) t2).getCallbackId(), new String[]{WidgetCodeToSeedlingCardConvertor.CARD_SPLIT}, 0, 6);
                    Integer numValueOf = Integer.valueOf(listSplit$default2.size() == 3 ? Integer.parseInt((String) listSplit$default2.get(1)) : 0);
                    List listSplit$default3 = StringsKt__StringsKt.split$default(((CommandClient) t).getCallbackId(), new String[]{WidgetCodeToSeedlingCardConvertor.CARD_SPLIT}, 0, 6);
                    return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(listSplit$default3.size() == 3 ? Integer.parseInt((String) listSplit$default3.get(1)) : 0));
                }
            }), 20));
        }
        LogUtil.d(this.logTag, Intrinsics.stringPlus(arrayList, "limitCardDataChannel : resultCommandClients = "));
        return arrayList;
    }

    private final boolean processObserve(String str, byte[] bArr) {
        Lazy lazy;
        int i = 0;
        if (!this.currentObserveRes.contains(str)) {
            LogUtil.d(TAG, "processObserve resUri=" + str + '.');
            ClientDI clientDI = ClientDI.INSTANCE;
            if (clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(ExecutorService.class)) == null) {
                clientDI.onError("the class of [" + ((Object) Reflection.getOrCreateKotlinClass(ExecutorService.class).getSimpleName()) + "] are not injected");
                lazy = new Lazy() { // from class: com.oplus.channel.client.ClientProxy$processObserve$$inlined$injectSingle$1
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
                if (lazy2 != null) {
                    lazy = lazy2;
                } else {
                    ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type kotlin.Lazy<T of com.oplus.channel.client.utils.ClientDI.injectSingle>");
                }
            }
            ExecutorService executorServiceM9899processObserve$lambda27 = m9899processObserve$lambda27(lazy);
            if (executorServiceM9899processObserve$lambda27 == null) {
                return true;
            }
            ClientProxy$$ExternalSyntheticLambda1 clientProxy$$ExternalSyntheticLambda1 = new ClientProxy$$ExternalSyntheticLambda1(i);
            clientProxy$$ExternalSyntheticLambda1.f$0 = this;
            clientProxy$$ExternalSyntheticLambda1.f$1 = str;
            clientProxy$$ExternalSyntheticLambda1.f$2 = bArr;
            VarHandle.storeStoreFence();
            executorServiceM9899processObserve$lambda27.submit(clientProxy$$ExternalSyntheticLambda1);
            return true;
        }
        return false;
    }

    /* renamed from: processObserve$lambda-27, reason: not valid java name */
    private static final ExecutorService m9899processObserve$lambda27(Lazy lazy) {
        return (ExecutorService) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: processObserve$lambda-28, reason: not valid java name */
    public static final void m9900processObserve$lambda28(final ClientProxy clientProxy, final String str, final byte[] bArr) {
        clientProxy.m9910runWithCatchIoAF18A(new Function0() { // from class: com.oplus.channel.client.ClientProxy$processObserve$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m9911invoke() {
                IClient iClient = this.this$0.iClient;
                final String str2 = str;
                byte[] bArr2 = bArr;
                final ClientProxy clientProxy2 = this.this$0;
                iClient.observe(str2, bArr2, new Function1() { // from class: com.oplus.channel.client.ClientProxy$processObserve$1$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final void invoke(byte[] bArr3) {
                        ContentProviderClient providerClient = clientProxy2.getProviderClient();
                        ClientProxy clientProxy3 = clientProxy2;
                        if (providerClient == null) {
                            String str3 = str2;
                            String str4 = clientProxy3.logTag;
                            StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("processObserve resUri=", str3, ", serverAuthority: ");
                            sbM.append(clientProxy3.getServerAuthority());
                            sbM.append(", providerClient is null.");
                            LogUtil.i(str4, sbM.toString());
                            return;
                        }
                        String str5 = str2;
                        try {
                            String clientName = clientProxy3.getClientName();
                            Bundle bundle = new Bundle();
                            LogUtil.i(clientProxy3.logTag, "processObserve resUri=" + str5 + ", size is: " + bArr3.length);
                            bundle.putString(Constants.RESULT_CALLBACK_ID, str5);
                            bundle.putByteArray(Constants.RESULT_CALLBACK_DATA, bArr3);
                            providerClient.call("callback", clientName, bundle);
                            AutoCloseableKt.closeFinally(providerClient, null);
                        } finally {
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((byte[]) obj);
                        return Unit.INSTANCE;
                    }
                });
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m9911invoke();
                return Unit.INSTANCE;
            }
        });
    }

    private final void processReplaceObserve(String str, byte[] bArr) {
        Lazy lazy;
        LogUtil.d(TAG, "processReplaceObserve resUri=" + str + '.');
        if (this.currentObserveRes.contains(str)) {
            return;
        }
        ClientDI clientDI = ClientDI.INSTANCE;
        if (clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(ExecutorService.class)) == null) {
            clientDI.onError("the class of [" + ((Object) Reflection.getOrCreateKotlinClass(ExecutorService.class).getSimpleName()) + "] are not injected");
            lazy = new Lazy() { // from class: com.oplus.channel.client.ClientProxy$processReplaceObserve$$inlined$injectSingle$1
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
        ExecutorService executorServiceM9901processReplaceObserve$lambda29 = m9901processReplaceObserve$lambda29(lazy);
        if (executorServiceM9901processReplaceObserve$lambda29 == null) {
            return;
        }
        ClientProxy$$ExternalSyntheticLambda1 clientProxy$$ExternalSyntheticLambda1 = new ClientProxy$$ExternalSyntheticLambda1(1);
        clientProxy$$ExternalSyntheticLambda1.f$0 = this;
        clientProxy$$ExternalSyntheticLambda1.f$1 = str;
        clientProxy$$ExternalSyntheticLambda1.f$2 = bArr;
        VarHandle.storeStoreFence();
        executorServiceM9901processReplaceObserve$lambda29.submit(clientProxy$$ExternalSyntheticLambda1);
    }

    /* renamed from: processReplaceObserve$lambda-29, reason: not valid java name */
    private static final ExecutorService m9901processReplaceObserve$lambda29(Lazy lazy) {
        return (ExecutorService) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: processReplaceObserve$lambda-30, reason: not valid java name */
    public static final void m9902processReplaceObserve$lambda30(final ClientProxy clientProxy, final String str, final byte[] bArr) {
        clientProxy.m9910runWithCatchIoAF18A(new Function0() { // from class: com.oplus.channel.client.ClientProxy$processReplaceObserve$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m9912invoke() {
                LogUtil.i(this.this$0.logTag, Intrinsics.stringPlus(str, "processReplaceObserve--resUri: "));
                IClient iClient = this.this$0.iClient;
                final String str2 = str;
                byte[] bArr2 = bArr;
                final ClientProxy clientProxy2 = this.this$0;
                iClient.replaceObserve(str2, bArr2, new Function1() { // from class: com.oplus.channel.client.ClientProxy$processReplaceObserve$1$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final void invoke(byte[] bArr3) {
                        ContentProviderClient providerClient = clientProxy2.getProviderClient();
                        if (providerClient == null) {
                            return;
                        }
                        ClientProxy clientProxy3 = clientProxy2;
                        String str3 = str2;
                        try {
                            String clientName = clientProxy3.getClientName();
                            Bundle bundle = new Bundle();
                            bundle.putString(Constants.RESULT_CALLBACK_ID, str3);
                            bundle.putByteArray(Constants.RESULT_CALLBACK_DATA, bArr3);
                            providerClient.call("callback", clientName, bundle);
                            AutoCloseableKt.closeFinally(providerClient, null);
                        } finally {
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((byte[]) obj);
                        return Unit.INSTANCE;
                    }
                });
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m9912invoke();
                return Unit.INSTANCE;
            }
        });
    }

    private final void processRequest(CommandClient commandClient) {
        Lazy lazy;
        byte[] params = commandClient.getParams();
        if (params == null) {
            LogUtil.w(this.logTag, "processCommandList error " + commandClient + ' ');
            return;
        }
        ClientDI clientDI = ClientDI.INSTANCE;
        if (clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(ExecutorService.class)) == null) {
            clientDI.onError("the class of [" + ((Object) Reflection.getOrCreateKotlinClass(ExecutorService.class).getSimpleName()) + "] are not injected");
            lazy = new Lazy() { // from class: com.oplus.channel.client.ClientProxy$processRequest$$inlined$injectSingle$1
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
        ExecutorService executorServiceM9903processRequest$lambda33 = m9903processRequest$lambda33(lazy);
        if (executorServiceM9903processRequest$lambda33 == null) {
            return;
        }
        ClientProxy$$ExternalSyntheticLambda2 clientProxy$$ExternalSyntheticLambda2 = new ClientProxy$$ExternalSyntheticLambda2(0);
        clientProxy$$ExternalSyntheticLambda2.f$0 = this;
        clientProxy$$ExternalSyntheticLambda2.f$1 = commandClient;
        clientProxy$$ExternalSyntheticLambda2.f$2 = params;
        VarHandle.storeStoreFence();
        executorServiceM9903processRequest$lambda33.submit(clientProxy$$ExternalSyntheticLambda2);
    }

    /* renamed from: processRequest$lambda-33, reason: not valid java name */
    private static final ExecutorService m9903processRequest$lambda33(Lazy lazy) {
        return (ExecutorService) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: processRequest$lambda-34, reason: not valid java name */
    public static final void m9904processRequest$lambda34(final ClientProxy clientProxy, CommandClient commandClient, final byte[] bArr) {
        LogUtil.d(clientProxy.logTag, Intrinsics.stringPlus(commandClient, "processRequest: cmd="));
        clientProxy.m9910runWithCatchIoAF18A(new Function0() { // from class: com.oplus.channel.client.ClientProxy$processRequest$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m9913invoke() {
                this.this$0.iClient.request(bArr);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m9913invoke();
                return Unit.INSTANCE;
            }
        });
    }

    private final void processRequestOnce(CommandClient commandClient) {
        Lazy lazy;
        byte[] params = commandClient.getParams();
        if (params == null || StringsKt__StringsKt.isBlank(commandClient.getCallbackId())) {
            LogUtil.w(this.logTag, "processCommandList error " + commandClient + ' ');
            return;
        }
        ClientDI clientDI = ClientDI.INSTANCE;
        if (clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(ExecutorService.class)) == null) {
            clientDI.onError("the class of [" + ((Object) Reflection.getOrCreateKotlinClass(ExecutorService.class).getSimpleName()) + "] are not injected");
            lazy = new Lazy() { // from class: com.oplus.channel.client.ClientProxy$processRequestOnce$$inlined$injectSingle$1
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
        ExecutorService executorServiceM9905processRequestOnce$lambda31 = m9905processRequestOnce$lambda31(lazy);
        if (executorServiceM9905processRequestOnce$lambda31 == null) {
            return;
        }
        ClientProxy$$ExternalSyntheticLambda2 clientProxy$$ExternalSyntheticLambda2 = new ClientProxy$$ExternalSyntheticLambda2(1);
        clientProxy$$ExternalSyntheticLambda2.f$0 = this;
        clientProxy$$ExternalSyntheticLambda2.f$1 = commandClient;
        clientProxy$$ExternalSyntheticLambda2.f$2 = params;
        VarHandle.storeStoreFence();
        executorServiceM9905processRequestOnce$lambda31.submit(clientProxy$$ExternalSyntheticLambda2);
    }

    /* renamed from: processRequestOnce$lambda-31, reason: not valid java name */
    private static final ExecutorService m9905processRequestOnce$lambda31(Lazy lazy) {
        return (ExecutorService) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: processRequestOnce$lambda-32, reason: not valid java name */
    public static final void m9906processRequestOnce$lambda32(final ClientProxy clientProxy, final CommandClient commandClient, final byte[] bArr) {
        clientProxy.m9910runWithCatchIoAF18A(new Function0() { // from class: com.oplus.channel.client.ClientProxy$processRequestOnce$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m9914invoke() {
                LogUtil.i(this.this$0.logTag, Intrinsics.stringPlus(commandClient, "processRequestOnce: cmd="));
                IClient iClient = this.this$0.iClient;
                byte[] bArr2 = bArr;
                final ClientProxy clientProxy2 = this.this$0;
                final CommandClient commandClient2 = commandClient;
                iClient.requestOnce(bArr2, new Function1() { // from class: com.oplus.channel.client.ClientProxy$processRequestOnce$1$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final void invoke(byte[] bArr3) {
                        ContentProviderClient providerClient = clientProxy2.getProviderClient();
                        if (providerClient == null) {
                            return;
                        }
                        ClientProxy clientProxy3 = clientProxy2;
                        CommandClient commandClient3 = commandClient2;
                        try {
                            String clientName = clientProxy3.getClientName();
                            Bundle bundle = new Bundle();
                            bundle.putString(Constants.RESULT_CALLBACK_ID, commandClient3.getCallbackId());
                            bundle.putByteArray(Constants.RESULT_CALLBACK_DATA, bArr3);
                            providerClient.call("callback", clientName, bundle);
                            AutoCloseableKt.closeFinally(providerClient, null);
                        } finally {
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((byte[]) obj);
                        return Unit.INSTANCE;
                    }
                });
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m9914invoke();
                return Unit.INSTANCE;
            }
        });
    }

    private final void processUnObserve(String str) {
        Lazy lazy;
        ClientDI clientDI = ClientDI.INSTANCE;
        if (clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(ExecutorService.class)) == null) {
            clientDI.onError("the class of [" + ((Object) Reflection.getOrCreateKotlinClass(ExecutorService.class).getSimpleName()) + "] are not injected");
            lazy = new Lazy() { // from class: com.oplus.channel.client.ClientProxy$processUnObserve$$inlined$injectSingle$1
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
        ExecutorService executorServiceM9907processUnObserve$lambda35 = m9907processUnObserve$lambda35(lazy);
        if (executorServiceM9907processUnObserve$lambda35 == null) {
            return;
        }
        ClientProxy$$ExternalSyntheticLambda0 clientProxy$$ExternalSyntheticLambda0 = new ClientProxy$$ExternalSyntheticLambda0();
        clientProxy$$ExternalSyntheticLambda0.f$0 = this;
        clientProxy$$ExternalSyntheticLambda0.f$1 = str;
        VarHandle.storeStoreFence();
        executorServiceM9907processUnObserve$lambda35.submit(clientProxy$$ExternalSyntheticLambda0);
    }

    /* renamed from: processUnObserve$lambda-35, reason: not valid java name */
    private static final ExecutorService m9907processUnObserve$lambda35(Lazy lazy) {
        return (ExecutorService) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: processUnObserve$lambda-36, reason: not valid java name */
    public static final void m9908processUnObserve$lambda36(final ClientProxy clientProxy, final String str) {
        LogUtil.i(clientProxy.logTag, Intrinsics.stringPlus(str, "processUnObserve: observeRes="));
        clientProxy.m9910runWithCatchIoAF18A(new Function0() { // from class: com.oplus.channel.client.ClientProxy$processUnObserve$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m9915invoke() {
                this.this$0.iClient.unObserve(str);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m9915invoke();
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: pullAndRunCommand$lambda-12, reason: not valid java name */
    public static final void m9909pullAndRunCommand$lambda12(ClientProxy clientProxy) {
        Object objM10817constructorimpl;
        if (clientProxy.shouldRetryRegister) {
            clientProxy.tryRegisterContentObserver();
        }
        try {
            objM10817constructorimpl = Result.m10817constructorimpl(clientProxy.pullCommand());
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.e(clientProxy.logTag, "pullAndRunCommand exception = " + ((Object) thM10818exceptionOrNullimpl.getMessage()) + ' ');
        }
        PullResult pullResult = new PullResult(CollectionsKt__CollectionsKt.emptyList(), true);
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = pullResult;
        }
        PullResult pullResult2 = (PullResult) objM10817constructorimpl;
        if (pullResult2.getIdleState()) {
            LogUtil.i(clientProxy.logTag, "pullAndRunCommand pullResult.idleState = true ");
            return;
        }
        List<CommandClient> commandClients = pullResult2.getCommandClients();
        LogUtil.i(clientProxy.logTag, Intrinsics.stringPlus(commandClients, "pullAndRunCommand commandList = "));
        clientProxy.processCommandList(commandClients);
    }

    private final PullResult pullCommand() {
        ContentProviderClient providerClient = getProviderClient();
        if (providerClient == null) {
            LogUtil.i(this.logTag, "pullCommand with null client ");
            return new PullResult(CollectionsKt__CollectionsKt.emptyList(), false);
        }
        try {
            Bundle bundleCall = providerClient.call(Constants.METHOD_PULL_COMMAND, getClientName(), null);
            AutoCloseableKt.closeFinally(providerClient, null);
            return handlePullCommand(bundleCall);
        } finally {
        }
    }

    /* renamed from: runWithCatch-IoAF18A, reason: not valid java name */
    private final Object m9910runWithCatchIoAF18A(Function0 function0) {
        Object objM10817constructorimpl;
        try {
            function0.invoke();
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.e(Intrinsics.stringPlus("_ERR", this.logTag), Intrinsics.stringPlus(thM10818exceptionOrNullimpl.getMessage(), "executorService has error:"));
        }
        return objM10817constructorimpl;
    }

    private final void tryRegisterContentObserver() {
        Object objM10817constructorimpl;
        ContentResolver contentResolver;
        LogUtil.d(this.logTag, "tryRegisterContentObserver");
        try {
            Context clientContext = getClientContext();
            if (clientContext != null && (contentResolver = clientContext.getContentResolver()) != null) {
                contentResolver.registerContentObserver(this.uri, false, this.observer);
            }
            this.shouldRetryRegister = false;
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.e(this.logTag, Intrinsics.stringPlus(thM10818exceptionOrNullimpl.getMessage(), "try registerContentObserver error "));
            this.shouldRetryRegister = true;
        }
    }

    @Override // com.oplus.channel.client.IBatchClientProxy
    public boolean batchCallback(String str, List<String> list, byte[] bArr) {
        Object objM10817constructorimpl;
        ContentResolver contentResolver;
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        boolean z = this.batchCallBackSupport.get();
        String str2 = this.logTag;
        boolean zBooleanValue = false;
        if (!z) {
            LogUtil.w(str2, "batchCallback not batchCallBackSupport");
            return false;
        }
        StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("batchCallback clientName:", str, " callbackIds:");
        sbM.append(CollectionsKt___CollectionsKt.toList(list));
        LogUtil.d(str2, sbM.toString());
        try {
            Context clientContext = getClientContext();
            Boolean bool = null;
            if (clientContext != null && (contentResolver = clientContext.getContentResolver()) != null && (contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(getServerAuthority())) != null) {
                try {
                    Bundle bundle = new Bundle();
                    Object[] array = list.toArray(new String[0]);
                    if (array == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                    bundle.putStringArray(Constants.RESULT_CALLBACK_ID_LIST, (String[]) array);
                    bundle.putByteArray(Constants.RESULT_CALLBACK_DATA, bArr);
                    Bundle bundleCall = contentProviderClientAcquireUnstableContentProviderClient.call(Constants.METHOD_BATCH_CALLBACK, str, bundle);
                    Boolean boolValueOf = Boolean.valueOf(bundleCall != null && bundleCall.getInt(Constants.BATCH_CALL_RESULT) == 0);
                    AutoCloseableKt.closeFinally(contentProviderClientAcquireUnstableContentProviderClient, null);
                    bool = boolValueOf;
                } finally {
                }
            }
            if (bool == null) {
                LogUtil.w(this.logTag, "batchCallback with null client");
            } else {
                zBooleanValue = bool.booleanValue();
            }
            objM10817constructorimpl = Result.m10817constructorimpl(Boolean.valueOf(zBooleanValue));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.e(this.logTag, Intrinsics.stringPlus(thM10818exceptionOrNullimpl.getMessage(), "batchCallback error "));
        }
        Boolean bool2 = Boolean.FALSE;
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = bool2;
        }
        Boolean bool3 = (Boolean) objM10817constructorimpl;
        boolean zBooleanValue2 = bool3.booleanValue();
        LogUtil.d(this.logTag, "batchCallback clientName:" + str + " batchCallResult:" + zBooleanValue2);
        return bool3.booleanValue();
    }

    public final void destroy() {
        Object objM10817constructorimpl;
        ContentResolver contentResolver;
        try {
            Context clientContext = getClientContext();
            Unit unit = null;
            if (clientContext != null && (contentResolver = clientContext.getContentResolver()) != null) {
                contentResolver.unregisterContentObserver(this.observer);
                unit = Unit.INSTANCE;
            }
            objM10817constructorimpl = Result.m10817constructorimpl(unit);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.w(this.logTag, Intrinsics.stringPlus(thM10818exceptionOrNullimpl.getMessage(), "error in destroy "));
        }
    }

    public final String getClientName() {
        return this.clientName;
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getServerAuthority() {
        return this.serverAuthority;
    }

    public final PullResult handlePullCommand(Bundle bundle) {
        boolean z = bundle != null && bundle.getBoolean(Constants.RESULT_BATCH_CALLBACK_SUPPORT);
        LogUtil.d(TAG, Intrinsics.stringPlus(Boolean.valueOf(z), "handlePullCommand batchCallBackSupport is "));
        if (z != this.batchCallBackSupport.get()) {
            this.batchCallBackSupport.set(z);
        }
        byte[] byteArray = bundle == null ? null : bundle.getByteArray(Constants.RESULT_COMMAND_LIST);
        boolean z2 = bundle == null ? false : bundle.getBoolean(Constants.RESULT_IDLE_STATE, false);
        if (byteArray == null) {
            LogUtil.w(this.logTag, "pullCommand, result.byteArray is null");
            return new PullResult(CollectionsKt__CollectionsKt.emptyList(), z2);
        }
        Parcel parcelObtain = Parcel.obtain();
        ArrayList arrayList = new ArrayList();
        try {
            try {
                parcelObtain.unmarshall(byteArray, 0, byteArray.length);
                parcelObtain.setDataPosition(0);
                if (parcelObtain.readInt() == 1) {
                    int i = parcelObtain.readInt();
                    for (int i2 = 0; i2 < i; i2++) {
                        parcelObtain.readInt();
                        int i3 = parcelObtain.readInt();
                        parcelObtain.readInt();
                        String string = parcelObtain.readString();
                        if (string == null) {
                            string = "";
                        }
                        parcelObtain.readInt();
                        byte[] bArr = new byte[parcelObtain.readInt()];
                        parcelObtain.readByteArray(bArr);
                        arrayList.add(new CommandClient(i3, string, bArr));
                        CommandClient.Companion.passObject(parcelObtain);
                    }
                }
            } catch (Exception e) {
                LogUtil.e(TAG, Intrinsics.stringPlus(e.getMessage(), "handlePullCommand Exception : "));
            }
            parcelObtain.recycle();
            return new PullResult(arrayList, z2);
        } catch (Throwable th) {
            parcelObtain.recycle();
            throw th;
        }
    }

    public final void processCommandList(List<CommandClient> list) {
        List<CommandClient> processCommands = getProcessCommands(list);
        List<CommandClient> listLimitCardDataChannel = limitCardDataChannel(processCommands);
        ArrayList arrayList = new ArrayList();
        for (CommandClient commandClient : processCommands) {
            if (commandClient.getMethodType() != 2 || listLimitCardDataChannel.contains(commandClient)) {
                arrayList.add(commandClient);
            }
        }
        LogUtil.d(this.logTag, Intrinsics.stringPlus(arrayList, "processCommandList : resultCommands = "));
        HashMap<String, byte[]> map = new HashMap<>();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            CommandClient commandClient2 = (CommandClient) obj;
            int methodType = commandClient2.getMethodType();
            if (methodType == 0) {
                processRequest(commandClient2);
            } else if (methodType == 1) {
                processRequestOnce(commandClient2);
            } else if (methodType == 2) {
                String callbackId = commandClient2.getCallbackId();
                map.put(callbackId, commandClient2.getParams());
                if (processObserve(callbackId, commandClient2.getParams())) {
                    z = true;
                }
            } else if (methodType == 3) {
                String callbackId2 = commandClient2.getCallbackId();
                map.put(callbackId2, commandClient2.getParams());
                processReplaceObserve(callbackId2, commandClient2.getParams());
            } else if (methodType == 4) {
                arrayList2.add(commandClient2.getCallbackId());
            }
        }
        boolean zCalculateUnObserve = calculateUnObserve(z, map, arrayList2);
        List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) map.keySet());
        if (zCalculateUnObserve) {
            this.iClient.observes(mutableList);
            this.iClient.observes(map);
        }
        this.currentObserveRes.clear();
        this.currentObserveRes.addAll(mutableList);
    }

    public final void pullAndRunCommand() {
        WorkHandler companion = WorkHandler.Companion.getInstance();
        ClientProxy$$ExternalSyntheticLambda3 clientProxy$$ExternalSyntheticLambda3 = new ClientProxy$$ExternalSyntheticLambda3();
        clientProxy$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        companion.post(clientProxy$$ExternalSyntheticLambda3);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ ClientProxy(String str, String str2, IClient iClient, Context context, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, iClient, (i & 8) != 0 ? null : context);
    }
}
