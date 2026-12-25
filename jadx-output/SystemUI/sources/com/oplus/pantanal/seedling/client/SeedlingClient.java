package com.oplus.pantanal.seedling.client;

import android.content.Context;
import com.oplus.base.ocrscanner.oseesdk.utils.ApplicationUtil$$ExternalSyntheticOutline0;
import com.oplus.channel.client.ClientChannel;
import com.oplus.channel.client.ClientProxy;
import com.oplus.channel.client.IClient;
import com.oplus.pantanal.seedling.SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0;
import com.oplus.pantanal.seedling.bean.SeedlingCard;
import com.oplus.pantanal.seedling.bean.SeedlingCardAction;
import com.oplus.pantanal.seedling.bean.SeedlingCardEvent;
import com.oplus.pantanal.seedling.bean.SeedlingHostEnum;
import com.oplus.pantanal.seedling.constants.Constants;
import com.oplus.pantanal.seedling.convertor.ByteArrayToCardEventConvertor;
import com.oplus.pantanal.seedling.convertor.ConvertorFactory;
import com.oplus.pantanal.seedling.convertor.JsonToSeedlingCardConvertor;
import com.oplus.pantanal.seedling.convertor.WidgetCodeToSeedlingCardConvertor;
import com.oplus.pantanal.seedling.event.ISeedlingEventProcessor;
import com.oplus.pantanal.seedling.event.SeedlingLifecycleProcessor;
import com.oplus.pantanal.seedling.observer.ISeedlingCardObserver;
import com.oplus.pantanal.seedling.update.ISeedlingDataProcessor;
import com.oplus.pantanal.seedling.update.SeedlingCardActionParser;
import com.oplus.pantanal.seedling.update.SeedlingUpdateManager;
import com.oplus.pantanal.seedling.util.CardDataTranslaterKt;
import com.oplus.pantanal.seedling.util.ExtsKt;
import com.oplus.pantanal.seedling.util.Logger;
import com.oplus.pantanal.seedling.util.NamePrefixedThreadFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SeedlingClient implements IClient {
    private static final String CARD_EXECUTOR_NAME = "SeedlingSupportCardExecutor";
    public static final Companion Companion = new Companion();
    private static final String SUPER_CLIENT_NAME_SPLIT = "_";
    private final ISeedlingCardObserver cardObserver;
    private final Context context;
    private final ISeedlingEventProcessor lifecycleProcessor;
    private final Lazy mCardExecutor$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.pantanal.seedling.client.SeedlingClient$mCardExecutor$2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Executors.newSingleThreadExecutor(new NamePrefixedThreadFactory("SeedlingSupportCardExecutor"));
        }
    });
    private final String name;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        private ISeedlingEventProcessor actionProcessor;
        private ISeedlingCardObserver cardObserver;
        private final Context context;
        private ISeedlingDataProcessor dataProcessor;
        private Set<? extends SeedlingHostEnum> hostSet;
        private final String name;

        public Builder(Context context, String str) {
            this.context = context;
            this.name = str;
        }

        public final SeedlingClient build() {
            return new SeedlingClient(this.context, this.name, this.actionProcessor, this.dataProcessor, this.cardObserver, this.hostSet);
        }

        public final Context getContext() {
            return this.context;
        }

        public final String getName() {
            return this.name;
        }

        public final Builder setSeedlingCardObserver(ISeedlingCardObserver iSeedlingCardObserver) {
            this.cardObserver = iSeedlingCardObserver;
            return this;
        }

        public final Builder setSeedlingDataProcessor(ISeedlingDataProcessor iSeedlingDataProcessor) {
            this.dataProcessor = iSeedlingDataProcessor;
            return this;
        }

        public final Builder setSeedlingEventProcessor(ISeedlingEventProcessor iSeedlingEventProcessor) {
            this.actionProcessor = iSeedlingEventProcessor;
            return this;
        }

        public final Builder setSuperChannelHost(Set<? extends SeedlingHostEnum> set) {
            this.hostSet = set;
            Logger.INSTANCE.i(Constants.TAG, "setSuperChannelHost:" + set);
            return this;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0050 A[Catch: all -> 0x006c, TryCatch #1 {all -> 0x006c, blocks: (B:15:0x004a, B:17:0x0050, B:19:0x005d, B:21:0x0062, B:24:0x006e, B:26:0x007b, B:28:0x008b, B:30:0x00a1, B:29:0x0091, B:14:0x0042), top: B:39:0x0042 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0062 A[Catch: all -> 0x006c, TryCatch #1 {all -> 0x006c, blocks: (B:15:0x004a, B:17:0x0050, B:19:0x005d, B:21:0x0062, B:24:0x006e, B:26:0x007b, B:28:0x008b, B:30:0x00a1, B:29:0x0091, B:14:0x0042), top: B:39:0x0042 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007b A[Catch: all -> 0x006c, TryCatch #1 {all -> 0x006c, blocks: (B:15:0x004a, B:17:0x0050, B:19:0x005d, B:21:0x0062, B:24:0x006e, B:26:0x007b, B:28:0x008b, B:30:0x00a1, B:29:0x0091, B:14:0x0042), top: B:39:0x0042 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0091 A[Catch: all -> 0x006c, TryCatch #1 {all -> 0x006c, blocks: (B:15:0x004a, B:17:0x0050, B:19:0x005d, B:21:0x0062, B:24:0x006e, B:26:0x007b, B:28:0x008b, B:30:0x00a1, B:29:0x0091, B:14:0x0042), top: B:39:0x0042 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SeedlingClient(android.content.Context r5, java.lang.String r6, com.oplus.pantanal.seedling.event.ISeedlingEventProcessor r7, com.oplus.pantanal.seedling.update.ISeedlingDataProcessor r8, com.oplus.pantanal.seedling.observer.ISeedlingCardObserver r9, java.util.Set r10) {
        /*
            r4 = this;
            r4.<init>()
            r4.context = r5
            r4.name = r6
            r4.lifecycleProcessor = r7
            r4.cardObserver = r9
            com.oplus.pantanal.seedling.client.SeedlingClient$mCardExecutor$2 r7 = new kotlin.jvm.functions.Function0() { // from class: com.oplus.pantanal.seedling.client.SeedlingClient$mCardExecutor$2
                static {
                    /*
                        com.oplus.pantanal.seedling.client.SeedlingClient$mCardExecutor$2 r0 = new com.oplus.pantanal.seedling.client.SeedlingClient$mCardExecutor$2
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.oplus.pantanal.seedling.client.SeedlingClient$mCardExecutor$2) com.oplus.pantanal.seedling.client.SeedlingClient$mCardExecutor$2.INSTANCE com.oplus.pantanal.seedling.client.SeedlingClient$mCardExecutor$2
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.oplus.pantanal.seedling.client.SeedlingClient$mCardExecutor$2.<clinit>():void");
                }

                {
                    /*
                        r1 = this;
                        r0 = 0
                        r1.<init>(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.oplus.pantanal.seedling.client.SeedlingClient$mCardExecutor$2.<init>():void");
                }

                @Override // kotlin.jvm.functions.Function0
                public final java.lang.Object invoke() {
                    /*
                        r1 = this;
                        com.oplus.pantanal.seedling.util.NamePrefixedThreadFactory r1 = new com.oplus.pantanal.seedling.util.NamePrefixedThreadFactory
                        java.lang.String r0 = "SeedlingSupportCardExecutor"
                        r1.<init>(r0)
                        java.util.concurrent.ExecutorService r1 = java.util.concurrent.Executors.newSingleThreadExecutor(r1)
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.oplus.pantanal.seedling.client.SeedlingClient$mCardExecutor$2.invoke():java.lang.Object");
                }
            }
            kotlin.Lazy r7 = kotlin.LazyKt__LazyJVMKt.lazy(r7)
            r4.mCardExecutor$delegate = r7
            com.oplus.pantanal.seedling.util.Logger r7 = com.oplus.pantanal.seedling.util.Logger.INSTANCE
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "init:clientName = "
            r9.<init>(r0)
            r9.append(r6)
            java.lang.String r0 = "init:sdk_version = manual_4000007"
            r9.append(r0)
            java.lang.String r9 = r9.toString()
            java.lang.String r0 = "SEEDLING_SUPPORT_SDK(4000007)"
            r7.i(r0, r9)
            r9 = 0
            int r1 = com.oplus.os.OplusBuild.VERSION.SDK_VERSION     // Catch: java.lang.Throwable -> L40
            r2 = 30
            if (r1 < r2) goto L36
            r1 = 1
            goto L37
        L36:
            r1 = r9
        L37:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L3e
            java.lang.Object r2 = kotlin.Result.m10817constructorimpl(r2)     // Catch: java.lang.Throwable -> L3e
            goto L4a
        L3e:
            r2 = move-exception
            goto L42
        L40:
            r2 = move-exception
            r1 = r9
        L42:
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r2)     // Catch: java.lang.Throwable -> L6c
            java.lang.Object r2 = kotlin.Result.m10817constructorimpl(r2)     // Catch: java.lang.Throwable -> L6c
        L4a:
            java.lang.Throwable r2 = kotlin.Result.m10818exceptionOrNullimpl(r2)     // Catch: java.lang.Throwable -> L6c
            if (r2 == 0) goto L5c
            com.oplus.pantanal.seedling.util.Logger r1 = com.oplus.pantanal.seedling.util.Logger.INSTANCE     // Catch: java.lang.Throwable -> L6c
            java.lang.String r2 = r2.getMessage()     // Catch: java.lang.Throwable -> L6c
            java.lang.String r3 = "checkIsAboveOSVersion14 error,"
            com.oplus.pantanal.seedling.SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0.m(r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L6c
            goto L5d
        L5c:
            r9 = r1
        L5d:
            com.oplus.pantanal.seedling.util.UtilsKt.syncIsDebug(r5)     // Catch: java.lang.Throwable -> L6c
            if (r8 == 0) goto L6e
            com.oplus.pantanal.seedling.update.SeedlingUpdateManager$Companion r1 = com.oplus.pantanal.seedling.update.SeedlingUpdateManager.Companion     // Catch: java.lang.Throwable -> L6c
            com.oplus.pantanal.seedling.update.SeedlingUpdateManager r1 = r1.getINSTANCE()     // Catch: java.lang.Throwable -> L6c
            r1.init$seedling_support_manualRelease(r8)     // Catch: java.lang.Throwable -> L6c
            goto L6e
        L6c:
            r4 = move-exception
            goto La6
        L6e:
            com.oplus.channel.client.ClientChannel r8 = com.oplus.channel.client.ClientChannel.INSTANCE     // Catch: java.lang.Throwable -> L6c
            android.content.Context r1 = r5.getApplicationContext()     // Catch: java.lang.Throwable -> L6c
            r2 = 2
            r3 = 0
            com.oplus.channel.client.ClientChannel.initClientChannel$default(r8, r1, r3, r2, r3)     // Catch: java.lang.Throwable -> L6c
            if (r9 == 0) goto L91
            java.lang.String r9 = "initClientImpl by UMS"
            r7.i(r0, r9)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r7 = "com.oplus.pantanal.ums.cardservice.provider.CardServiceServerProvider"
            android.content.Context r5 = r5.getApplicationContext()     // Catch: java.lang.Throwable -> L6c
            r8.initClientImpl(r7, r6, r4, r5)     // Catch: java.lang.Throwable -> L6c
            if (r10 == 0) goto La1
            r4.initSupperChannelClient(r10)     // Catch: java.lang.Throwable -> L6c
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L6c
            goto La1
        L91:
            java.lang.String r9 = "initClientImpl by ASSISTANT"
            r7.i(r0, r9)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r7 = "com.oplus.cardservice.repository.provider.CardServiceServerProvider"
            android.content.Context r5 = r5.getApplicationContext()     // Catch: java.lang.Throwable -> L6c
            r8.initClientImpl(r7, r6, r4, r5)     // Catch: java.lang.Throwable -> L6c
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L6c
        La1:
            java.lang.Object r4 = kotlin.Result.m10817constructorimpl(r3)     // Catch: java.lang.Throwable -> L6c
            goto Lae
        La6:
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            java.lang.Object r4 = kotlin.Result.m10817constructorimpl(r4)
        Lae:
            java.lang.Throwable r4 = kotlin.Result.m10818exceptionOrNullimpl(r4)
            if (r4 == 0) goto Lbf
            com.oplus.pantanal.seedling.util.Logger r5 = com.oplus.pantanal.seedling.util.Logger.INSTANCE
            java.lang.String r4 = r4.getMessage()
            java.lang.String r6 = "SeedlingClient.init error = "
            com.oplus.pantanal.seedling.SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0.m(r6, r4, r5, r0)
        Lbf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.pantanal.seedling.client.SeedlingClient.<init>(android.content.Context, java.lang.String, com.oplus.pantanal.seedling.event.ISeedlingEventProcessor, com.oplus.pantanal.seedling.update.ISeedlingDataProcessor, com.oplus.pantanal.seedling.observer.ISeedlingCardObserver, java.util.Set):void");
    }

    private final ExecutorService getMCardExecutor() {
        return (ExecutorService) this.mCardExecutor$delegate.getValue();
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getName() {
        return this.name;
    }

    @Override // com.oplus.channel.client.IClient
    public ClientProxy.ActionIdentify getRequestActionIdentify(byte[] bArr) {
        String str;
        try {
            SeedlingCardAction seedlingCardAction = SeedlingCardActionParser.INSTANCE.parse(new JSONObject(new String(bArr, Charsets.UTF_8)));
            Logger.INSTANCE.d(Constants.TAG, "Json onDecode data size is " + bArr.length + " action is: " + seedlingCardAction);
            String widgetCode = seedlingCardAction.getWidgetCode();
            String strValueOf = String.valueOf(CardDataTranslaterKt.getCardType(widgetCode));
            String strValueOf2 = String.valueOf(CardDataTranslaterKt.getCardId(widgetCode));
            String strValueOf3 = String.valueOf(CardDataTranslaterKt.getHostId(widgetCode));
            Map<String, String> param = seedlingCardAction.getParam();
            if (param == null || (str = param.get("life_circle")) == null) {
                str = "";
            }
            return new ClientProxy.ActionIdentify(strValueOf, strValueOf2, strValueOf3, str);
        } catch (Throwable th) {
            Throwable thM = ApplicationUtil$$ExternalSyntheticOutline0.m(th);
            if (thM != null) {
                SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0.m("onDecode has error:", thM.getMessage(), Logger.INSTANCE, Constants.TAG);
            }
            return new ClientProxy.ActionIdentify("", "", "", "");
        }
    }

    public final void initSupperChannelClient(Set set) throws InterruptedException {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            SeedlingHostEnum seedlingHostEnum = (SeedlingHostEnum) it.next();
            ClientChannel.INSTANCE.initClientImpl(seedlingHostEnum.getProviderAuthority$seedling_support_manualRelease(), this.name + SUPER_CLIENT_NAME_SPLIT + seedlingHostEnum.getHostId(), this);
        }
        Logger.INSTANCE.i(Constants.TAG, "initSupperChannelClient hostSet: " + set);
    }

    @Override // com.oplus.channel.client.IClient
    public void observe(String str, byte[] bArr, Function1 function1) {
        Object objM10817constructorimpl;
        boolean zOptBoolean;
        try {
            JSONObject jSONObject = new JSONObject();
            if (bArr != null) {
                jSONObject = new JSONObject(new String(bArr, Charsets.UTF_8));
                zOptBoolean = jSONObject.optBoolean(Constants.SUPPORT_SUPER_CHANNEL);
            } else {
                zOptBoolean = false;
            }
            Logger.INSTANCE.i(Constants.TAG, "observe observeResStr= " + str + ",supportSuperChannel=" + zOptBoolean + ",params=" + jSONObject);
            if (zOptBoolean) {
                SeedlingUpdateManager.Companion.getINSTANCE().observeSuperChannel$seedling_support_manualRelease(str, function1);
            } else {
                SeedlingUpdateManager.Companion.getINSTANCE().observe$seedling_support_manualRelease(str, function1);
            }
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m10818exceptionOrNullimpl(objM10817constructorimpl) != null) {
            String str2 = bArr != null ? new String(bArr, Charsets.UTF_8) : "";
            Logger.INSTANCE.e(Constants.TAG, "observe observeResStr has error." + str + ",params=" + ((Object) str2));
        }
    }

    @Override // com.oplus.channel.client.IClient
    public void observes(final HashMap<String, byte[]> map) {
        Logger.INSTANCE.i(Constants.TAG, "observes = " + map.size());
        ExtsKt.runOnThread(this, getMCardExecutor(), new Function1() { // from class: com.oplus.pantanal.seedling.client.SeedlingClient.observes.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(SeedlingClient seedlingClient) {
                Iterator<Map.Entry<String, byte[]>> it;
                String str;
                ISeedlingCardObserver iSeedlingCardObserver = seedlingClient.cardObserver;
                if (iSeedlingCardObserver != null) {
                    Context context = seedlingClient.getContext();
                    String name = seedlingClient.getName();
                    HashMap<String, byte[]> map2 = map;
                    ArrayList arrayList = new ArrayList(map2.size());
                    Iterator<Map.Entry<String, byte[]>> it2 = map2.entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry<String, byte[]> next = it2.next();
                        String key = next.getKey();
                        byte[] value = next.getValue();
                        if (value != null) {
                            JSONObject jSONObject = new JSONObject(new String(value, Charsets.UTF_8));
                            Logger.INSTANCE.i(Constants.TAG, "buildSeedlingCard jsonObject = " + jSONObject);
                            String strOptString = jSONObject.optString(JsonToSeedlingCardConvertor.KEY_SERVICE_ID);
                            int iOptInt = jSONObject.optInt(JsonToSeedlingCardConvertor.KEY_CARD_SIZE);
                            int iOptInt2 = jSONObject.optInt(JsonToSeedlingCardConvertor.KEY_SUBSCRIBE_TYPE);
                            int iOptInt3 = jSONObject.optInt(JsonToSeedlingCardConvertor.KEY_SEEDLING_ENTRANCE);
                            String strOptString2 = jSONObject.optString(JsonToSeedlingCardConvertor.KEY_PAGE_ID);
                            long jOptLong = jSONObject.optLong(JsonToSeedlingCardConvertor.KEY_UPK_VERSION_CODE);
                            String strOptString3 = jSONObject.optString("service_instance_id");
                            StringBuilder sb = new StringBuilder();
                            sb.append(key);
                            it = it2;
                            sb.append(WidgetCodeToSeedlingCardConvertor.CARD_SPLIT);
                            String string = sb.toString();
                            strOptString.getClass();
                            Integer numValueOf = Integer.valueOf(iOptInt2);
                            Integer numValueOf2 = Integer.valueOf(iOptInt);
                            Integer numValueOf3 = Integer.valueOf(iOptInt3);
                            strOptString2.getClass();
                            Long lValueOf = Long.valueOf(jOptLong);
                            strOptString3.getClass();
                            str = ExtsKt.format(string, WidgetCodeToSeedlingCardConvertor.CARD_SPLIT, strOptString, numValueOf, numValueOf2, numValueOf3, strOptString2, lValueOf, strOptString3);
                            if (str != null) {
                            }
                            Logger.INSTANCE.i(Constants.TAG, "buildSeedlingCard, widgetCode = " + key + " seedlingCardId = " + ((Object) str));
                            SeedlingCard seedlingCardBuild = SeedlingCard.Companion.build(str);
                            seedlingCardBuild.setClientName$seedling_support_manualRelease(seedlingClient.getName());
                            arrayList.add(seedlingCardBuild);
                            it2 = it;
                        } else {
                            it = it2;
                        }
                        str = key;
                        Logger.INSTANCE.i(Constants.TAG, "buildSeedlingCard, widgetCode = " + key + " seedlingCardId = " + ((Object) str));
                        SeedlingCard seedlingCardBuild2 = SeedlingCard.Companion.build(str);
                        seedlingCardBuild2.setClientName$seedling_support_manualRelease(seedlingClient.getName());
                        arrayList.add(seedlingCardBuild2);
                        it2 = it;
                    }
                    iSeedlingCardObserver.onCardObserve(context, name, arrayList);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SeedlingClient) obj);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.oplus.channel.client.IClient
    public void replaceObserve(String str, byte[] bArr, Function1 function1) {
        IClient.DefaultImpls.replaceObserve(this, str, bArr, function1);
    }

    @Override // com.oplus.channel.client.IClient
    public void request(final byte[] bArr) {
        ExtsKt.runOnThread(this, getMCardExecutor(), new Function1() { // from class: com.oplus.pantanal.seedling.client.SeedlingClient.request.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(SeedlingClient seedlingClient) {
                Logger.INSTANCE.i(Constants.TAG, "CardExecutor: request,data:" + bArr.length);
                SeedlingCardEvent seedlingCardEvent = (SeedlingCardEvent) ConvertorFactory.INSTANCE.get(ByteArrayToCardEventConvertor.class).to(bArr);
                seedlingCardEvent.getCard().setClientName$seedling_support_manualRelease(seedlingClient.getName());
                ISeedlingEventProcessor iSeedlingEventProcessor = seedlingClient.lifecycleProcessor;
                if (iSeedlingEventProcessor != null) {
                    ((SeedlingLifecycleProcessor) iSeedlingEventProcessor).handleEvent(seedlingClient.getContext(), seedlingCardEvent);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SeedlingClient) obj);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.oplus.channel.client.IClient
    public void requestOnce(byte[] bArr, Function1 function1) {
    }

    @Override // com.oplus.channel.client.IClient
    public void unObserve(String str) {
        Logger.INSTANCE.i(Constants.TAG, "unObserve observeResStr= " + str);
        SeedlingUpdateManager.Companion companion = SeedlingUpdateManager.Companion;
        companion.getINSTANCE().unObserve$seedling_support_manualRelease(str);
        companion.getINSTANCE().unObserveSuperChannel$seedling_support_manualRelease(str);
        companion.getINSTANCE().getSeedlingCardCache().removeCardByWidgetCode(str);
    }

    @Override // com.oplus.channel.client.IClient
    @Deprecated
    public void observes(List<String> list) {
        IClient.DefaultImpls.observes(this, list);
    }
}
