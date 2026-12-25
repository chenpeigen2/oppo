package com.oplus.pantanal.seedling.update;

import com.android.wm.shell.transition.Transitions;
import com.oplus.channel.client.ClientChannel;
import com.oplus.channel.client.IBatchClientProxy;
import com.oplus.pantanal.seedling.bean.SeedlingCard;
import com.oplus.pantanal.seedling.cache.SeedlingCardCache;
import com.oplus.pantanal.seedling.clientstate.CardClientInitUtils;
import com.oplus.pantanal.seedling.constants.Constants;
import com.oplus.pantanal.seedling.update.SeedlingUpdateManager;
import com.oplus.pantanal.seedling.util.ExtsKt;
import com.oplus.pantanal.seedling.util.Logger;
import com.oplus.pantanal.seedling.util.NamePrefixedThreadFactory;
import com.oplus.pantanal.seedling.util.SharePreferencesUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SeedlingUpdateManager implements ISeedlingDataUpdate {
    private static final String CARD_EXECUTOR_NAME = "SeedlingSupportDataExecutor";
    private static final String DISABLE_ENTRY_PREFIX = "disableEntry:";
    private static final String DISABLE_ENTRY_SPLIT = "&";
    public ISeedlingDataProcessor mDataProcessor;
    public static final Companion Companion = new Companion();
    private static final Lazy INSTANCE$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.pantanal.seedling.update.SeedlingUpdateManager$Companion$INSTANCE$2
        @Override // kotlin.jvm.functions.Function0
        public final SeedlingUpdateManager invoke() {
            return new SeedlingUpdateManager();
        }
    });
    private final ConcurrentHashMap<String, Function1> mChannelMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Function1> mSuperChannelMap = new ConcurrentHashMap<>();
    private final Lazy disableEntryMap$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0() { // from class: com.oplus.pantanal.seedling.update.SeedlingUpdateManager$disableEntryMap$2
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<Pair<String, String>, Integer> invoke() {
            Object objM10817constructorimpl;
            ConcurrentHashMap<Pair<String, String>, Integer> concurrentHashMap = new ConcurrentHashMap<>();
            try {
                Map<String, ?> all = SharePreferencesUtil.getAll();
                if (all != null) {
                    for (Map.Entry<String, ?> entry : all.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        Pair pairAccess$getDisableEntryMapKey = SeedlingUpdateManager.Companion.access$getDisableEntryMapKey(SeedlingUpdateManager.Companion, key);
                        if (pairAccess$getDisableEntryMapKey != null && (value instanceof Integer)) {
                            concurrentHashMap.put(pairAccess$getDisableEntryMapKey, value);
                        }
                    }
                }
                Logger.INSTANCE.i(Constants.TAG, "SeedlingUpdateManager init disableEntryMap " + concurrentHashMap);
                objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m10818exceptionOrNullimpl(objM10817constructorimpl) != null) {
                Logger.INSTANCE.e(Constants.TAG, "SeedlingUpdateManager init disableEntryMap error");
            }
            return concurrentHashMap;
        }
    });
    private final Lazy mDataExecutor$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.pantanal.seedling.update.SeedlingUpdateManager$mDataExecutor$2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Executors.newSingleThreadExecutor(new NamePrefixedThreadFactory("SeedlingSupportDataExecutor"));
        }
    });
    private final AtomicBoolean mInit = new AtomicBoolean(false);
    private final SeedlingCardCache mCardCache = new SeedlingCardCache();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final Pair access$getDisableEntryMapKey(Companion companion, String str) {
            List listSplit$default;
            companion.getClass();
            if (!StringsKt__StringsJVMKt.startsWith(str, SeedlingUpdateManager.DISABLE_ENTRY_PREFIX, false)) {
                str = null;
            }
            if (str != null && (listSplit$default = StringsKt__StringsKt.split$default(str.substring(13), new String[]{"&"}, 0, 6)) != null) {
                String str2 = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 0);
                String str3 = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 1);
                if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
                    return new Pair(str2, str3);
                }
            }
            return null;
        }

        public final SeedlingUpdateManager getINSTANCE() {
            return (SeedlingUpdateManager) SeedlingUpdateManager.INSTANCE$delegate.getValue();
        }
    }

    public static final void access$updateAllBatch(SeedlingUpdateManager seedlingUpdateManager, String str, List list, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions) {
        Object objM10817constructorimpl;
        boolean zBooleanValue;
        List<SeedlingCard> arrayList;
        Object objM10817constructorimpl2;
        Set setMinus = SetsKt___SetsKt.minus((Set) seedlingUpdateManager.mChannelMap.keySet(), (Iterable) seedlingUpdateManager.mSuperChannelMap.keySet());
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(((SeedlingCard) it.next()).getWidgetCode());
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            if (setMinus.contains((String) obj)) {
                arrayList3.add(obj);
            }
        }
        if (arrayList3.size() > 1) {
            try {
                SeedlingCard seedlingCard = (SeedlingCard) CollectionsKt___CollectionsKt.first(list);
                seedlingCard.initRandomKey$seedling_support_manualRelease();
                SeedlingCard seedlingCardCopy$default = SeedlingCard.copy$default(seedlingCard, null, -1, 0, 0, null, null, null, null, 0L, null, Transitions.TRANSIT_START_RECENTS_TRANSITION, null);
                seedlingCardCopy$default.setUpdateRandomKey$seedling_support_manualRelease(seedlingCard.getUpdateRandomKey$seedling_support_manualRelease());
                seedlingCardCopy$default.setCardUniqueKey$seedling_support_manualRelease(seedlingCard.getCardUniqueKey$seedling_support_manualRelease());
                IBatchClientProxy batchClientProxy = ClientChannel.INSTANCE.getBatchClientProxy();
                String clientName$seedling_support_manualRelease = seedlingCard.getClientName$seedling_support_manualRelease();
                ISeedlingDataProcessor iSeedlingDataProcessor = seedlingUpdateManager.mDataProcessor;
                if (iSeedlingDataProcessor == null) {
                    iSeedlingDataProcessor = null;
                }
                boolean zBatchCallback = batchClientProxy.batchCallback(clientName$seedling_support_manualRelease, arrayList3, ((SeedlingDataProcessor) iSeedlingDataProcessor).processData(seedlingCardCopy$default, jSONObject, seedlingCardOptions));
                Logger.INSTANCE.i(Constants.TAG, SeedlingCard.getPrintKey$seedling_support_manualRelease$default(seedlingCardCopy$default, false, 1, null) + " updateAllBatch: widgetCodeList=" + arrayList3 + " serviceId:" + str + " batchCallResult:" + zBatchCallback + "  clientName:" + seedlingCard.getClientName$seedling_support_manualRelease());
                objM10817constructorimpl = Result.m10817constructorimpl(Boolean.valueOf(zBatchCallback));
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                Logger.INSTANCE.e(Constants.TAG, "updateAllBatch serviceId:" + str + " widgetCodeList:" + arrayList3 + " error:" + thM10818exceptionOrNullimpl.getMessage());
            }
            Boolean bool = Boolean.FALSE;
            if (objM10817constructorimpl instanceof Result.Failure) {
                objM10817constructorimpl = bool;
            }
            zBooleanValue = ((Boolean) objM10817constructorimpl).booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (zBooleanValue) {
            arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (!arrayList3.contains(((SeedlingCard) obj2).getWidgetCode())) {
                    arrayList.add(obj2);
                }
            }
        } else {
            arrayList = list;
        }
        for (SeedlingCard seedlingCard2 : arrayList) {
            try {
                seedlingCard2.initRandomKey$seedling_support_manualRelease();
                ISeedlingDataProcessor iSeedlingDataProcessor2 = seedlingUpdateManager.mDataProcessor;
                if (iSeedlingDataProcessor2 == null) {
                    iSeedlingDataProcessor2 = null;
                }
                objM10817constructorimpl2 = Result.m10817constructorimpl(Boolean.valueOf(seedlingUpdateManager.updateDataInternal(seedlingCard2, ((SeedlingDataProcessor) iSeedlingDataProcessor2).processData(seedlingCard2, jSONObject, seedlingCardOptions))));
            } catch (Throwable th2) {
                objM10817constructorimpl2 = Result.m10817constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable thM10818exceptionOrNullimpl2 = Result.m10818exceptionOrNullimpl(objM10817constructorimpl2);
            if (thM10818exceptionOrNullimpl2 != null) {
                Logger.INSTANCE.e(Constants.TAG, SeedlingCard.getPrintKey$seedling_support_manualRelease$default(seedlingCard2, false, 1, null) + " updateAllBatch error:" + thM10818exceptionOrNullimpl2.getMessage());
            }
        }
    }

    public static final void access$updateDataSingle(SeedlingUpdateManager seedlingUpdateManager, SeedlingCard seedlingCard, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions) {
        Object objM10817constructorimpl;
        seedlingUpdateManager.getClass();
        if (seedlingCardOptions == null && jSONObject == null) {
            Logger.INSTANCE.e(Constants.TAG, SeedlingCard.getPrintKey$seedling_support_manualRelease$default(seedlingCard, false, 1, null) + " updateDataSingle error:cardOptions and businessData can't be null at the same time.");
            return;
        }
        boolean z = seedlingUpdateManager.mInit.get();
        if (!z) {
            Logger.INSTANCE.i(Constants.TAG, "SeedlingUpdateManager please init");
        }
        if (!z) {
            Logger.INSTANCE.e(Constants.TAG, "updateDataSingle, not init");
            return;
        }
        Logger logger = Logger.INSTANCE;
        String printKey$seedling_support_manualRelease$default = SeedlingCard.getPrintKey$seedling_support_manualRelease$default(seedlingCard, false, 1, null);
        boolean z2 = jSONObject == null;
        logger.i(Constants.TAG, printKey$seedling_support_manualRelease$default + " updateDataSingle,card=" + seedlingCard + ", businessData is null=" + z2 + ", instanceId=" + seedlingCard.getServiceInstanceId() + ".cardOptions=" + seedlingCardOptions);
        try {
            seedlingCard.initRandomKey$seedling_support_manualRelease();
            ISeedlingDataProcessor iSeedlingDataProcessor = seedlingUpdateManager.mDataProcessor;
            if (iSeedlingDataProcessor == null) {
                iSeedlingDataProcessor = null;
            }
            objM10817constructorimpl = Result.m10817constructorimpl(Boolean.valueOf(seedlingUpdateManager.updateDataInternal(seedlingCard, ((SeedlingDataProcessor) iSeedlingDataProcessor).processData(seedlingCard, jSONObject, seedlingCardOptions))));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            Logger.INSTANCE.e(Constants.TAG, SeedlingCard.getPrintKey$seedling_support_manualRelease$default(seedlingCard, false, 1, null) + " updateDataSingle error:" + thM10818exceptionOrNullimpl.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ConcurrentHashMap<Pair<String, String>, Integer> getDisableEntryMap() {
        return (ConcurrentHashMap) this.disableEntryMap$delegate.getValue();
    }

    private final ExecutorService getMDataExecutor() {
        return (ExecutorService) this.mDataExecutor$delegate.getValue();
    }

    public final SeedlingCardCache getSeedlingCardCache() {
        return this.mCardCache;
    }

    public final void init$seedling_support_manualRelease(ISeedlingDataProcessor iSeedlingDataProcessor) {
        Logger logger = Logger.INSTANCE;
        logger.i(Constants.TAG, "SeedlingUpdateManager start init");
        if (this.mInit.get()) {
            logger.i(Constants.TAG, "SeedlingUpdateManager has already init");
        } else {
            this.mDataProcessor = iSeedlingDataProcessor;
            this.mInit.set(true);
        }
    }

    public final void observe$seedling_support_manualRelease(String str, Function1 function1) {
        this.mChannelMap.put(str, function1);
        Logger.INSTANCE.i(Constants.TAG, "收到observe指令 = " + str);
    }

    public final void observeSuperChannel$seedling_support_manualRelease(String str, Function1 function1) {
        this.mSuperChannelMap.put(str, function1);
        Logger.INSTANCE.i(Constants.TAG, "快速通道收到observe指令 = " + str);
    }

    public final void removeDisableEntryIfNoInstance() {
        ExtsKt.runOnThread(this, getMDataExecutor(), new Function1() { // from class: com.oplus.pantanal.seedling.update.SeedlingUpdateManager.removeDisableEntryIfNoInstance.1
            public final void invoke(SeedlingUpdateManager seedlingUpdateManager) {
                Iterator it = seedlingUpdateManager.getDisableEntryMap().entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Pair pair = (Pair) entry.getKey();
                    if (seedlingUpdateManager.mCardCache.querySeedlingCardListByServiceId((String) pair.getFirst()).isEmpty()) {
                        it.remove();
                        Logger.INSTANCE.i(Constants.TAG, "removeDisableEntryIfNoInstance serviceId:" + pair.getFirst() + " serviceInstanceId:" + pair.getSecond() + " entry:" + entry.getValue());
                        Companion companion = SeedlingUpdateManager.Companion;
                        String str = (String) pair.getFirst();
                        String str2 = (String) pair.getSecond();
                        companion.getClass();
                        SharePreferencesUtil.remove(SeedlingUpdateManager.DISABLE_ENTRY_PREFIX + str + "&" + str2);
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SeedlingUpdateManager) obj);
                return Unit.INSTANCE;
            }
        });
    }

    public final void saveDisableEntry(final String str, final int i, final String str2) {
        ExtsKt.runOnThread(this, getMDataExecutor(), new Function1() { // from class: com.oplus.pantanal.seedling.update.SeedlingUpdateManager.saveDisableEntry.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(SeedlingUpdateManager seedlingUpdateManager) {
                seedlingUpdateManager.getDisableEntryMap().put(new Pair(str, str2), Integer.valueOf(i));
                Logger.INSTANCE.i(Constants.TAG, "saveDisableEntry disableEntryMap=" + seedlingUpdateManager.getDisableEntryMap());
                Companion companion = SeedlingUpdateManager.Companion;
                String str3 = str;
                String str4 = str2;
                companion.getClass();
                SharePreferencesUtil.putInt(SeedlingUpdateManager.DISABLE_ENTRY_PREFIX + str3 + "&" + str4, i);
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SeedlingUpdateManager) obj);
                return Unit.INSTANCE;
            }
        });
    }

    public final void unObserve$seedling_support_manualRelease(String str) {
        this.mChannelMap.remove(str);
        Logger.INSTANCE.i(Constants.TAG, "收到unObserve指令 = " + str);
    }

    public final void unObserveSuperChannel$seedling_support_manualRelease(String str) {
        if (this.mSuperChannelMap.remove(str) != null) {
            Logger.INSTANCE.i(Constants.TAG, "快速通道收到unObserve指令 = " + str);
        }
    }

    @Override // com.oplus.pantanal.seedling.update.ISeedlingDataUpdate
    public void updateAllCardData(SeedlingCard seedlingCard, String str, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions, int i, INegativeFeedbackCallback iNegativeFeedbackCallback) {
        Logger logger = Logger.INSTANCE;
        logger.i(Constants.TAG, SeedlingCard.getPrintKey$seedling_support_manualRelease$default(seedlingCard, false, 1, null) + " SeedlingTool updateAllCardData instance=" + str + " cardOptions=" + seedlingCardOptions + " matchType=" + i + " callback=" + iNegativeFeedbackCallback);
        if (CardClientInitUtils.isInitSuccess()) {
            updateDataByCard(i, seedlingCard, iNegativeFeedbackCallback, seedlingCardOptions, str, jSONObject, true);
        } else {
            logger.i(Constants.TAG, "updateAllCardData multi current client not support");
        }
    }

    @Override // com.oplus.pantanal.seedling.update.ISeedlingDataUpdate
    public void updateData(final SeedlingCard seedlingCard, final String str, final JSONObject jSONObject, final SeedlingCardOptions seedlingCardOptions, final int i, final INegativeFeedbackCallback iNegativeFeedbackCallback) {
        if (CardClientInitUtils.isInitSuccess()) {
            ExtsKt.runOnThread(this, getMDataExecutor(), new Function1() { // from class: com.oplus.pantanal.seedling.update.SeedlingUpdateManager.updateData.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final void invoke(SeedlingUpdateManager seedlingUpdateManager) {
                    if (i == 2) {
                        if (Intrinsics.areEqual(seedlingCard.getServiceInstanceId(), str)) {
                            return;
                        }
                        Logger.INSTANCE.i(Constants.TAG, SeedlingCard.getPrintKey$seedling_support_manualRelease$default(seedlingCard, false, 1, null) + " updateData strong match fail: CardServiceInstanceId= " + seedlingCard.getServiceInstanceId() + " not match param instanceId=" + str);
                        return;
                    }
                    Integer num = (Integer) seedlingUpdateManager.getDisableEntryMap().get(new Pair(seedlingCard.getServiceId(), str));
                    Logger logger = Logger.INSTANCE;
                    logger.i(Constants.TAG, SeedlingCard.getPrintKey$seedling_support_manualRelease$default(seedlingCard, false, 1, null) + " updateData instanceId=" + str + " disableEntryMap=" + seedlingUpdateManager.getDisableEntryMap() + " disableEntry=" + num + " callback=" + iNegativeFeedbackCallback);
                    if (num != null && seedlingCard.getServiceInstanceId().length() == 0) {
                        if ((seedlingCard.getHost().getHostId() & num.intValue()) != 0) {
                            logger.i(Constants.TAG, "updateData disableEntry=" + num + " callback=" + iNegativeFeedbackCallback);
                            INegativeFeedbackCallback iNegativeFeedbackCallback2 = iNegativeFeedbackCallback;
                            if (iNegativeFeedbackCallback2 != null) {
                                String serviceId = seedlingCard.getServiceId();
                                ConcurrentHashMap disableEntryMap = seedlingUpdateManager.getDisableEntryMap();
                                SeedlingCard seedlingCard2 = seedlingCard;
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                for (Map.Entry entry : disableEntryMap.entrySet()) {
                                    if (Intrinsics.areEqual(((Pair) entry.getKey()).getFirst(), seedlingCard2.getServiceId())) {
                                        linkedHashMap.put(entry.getKey(), entry.getValue());
                                    }
                                }
                                Pair<JSONObject, SeedlingCardOptions> pairRequestDataOnDisableEntry = iNegativeFeedbackCallback2.requestDataOnDisableEntry(serviceId, linkedHashMap);
                                if (pairRequestDataOnDisableEntry != null) {
                                    SeedlingUpdateManager.access$updateDataSingle(seedlingUpdateManager, seedlingCard, pairRequestDataOnDisableEntry.getFirst(), pairRequestDataOnDisableEntry.getSecond());
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                    }
                    SeedlingUpdateManager.access$updateDataSingle(seedlingUpdateManager, seedlingCard, jSONObject, seedlingCardOptions);
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((SeedlingUpdateManager) obj);
                    return Unit.INSTANCE;
                }
            });
        } else {
            Logger.INSTANCE.i(Constants.TAG, "updateData multi current client not support");
        }
    }

    public final void updateDataByCard(final int i, final SeedlingCard seedlingCard, final INegativeFeedbackCallback iNegativeFeedbackCallback, final SeedlingCardOptions seedlingCardOptions, final String str, final JSONObject jSONObject, final boolean z) {
        if (seedlingCardOptions == null && jSONObject == null) {
            Logger.INSTANCE.e(Constants.TAG, SeedlingCard.getPrintKey$seedling_support_manualRelease$default(seedlingCard, false, 1, null) + " updateDataByCard error:cardOptions and businessData can't be null at the same time.");
            return;
        }
        if (!CardClientInitUtils.isInitSuccess()) {
            Logger.INSTANCE.e(Constants.TAG, "updateAllCardData,current client not support");
            return;
        }
        boolean z2 = this.mInit.get();
        if (!z2) {
            Logger.INSTANCE.i(Constants.TAG, "SeedlingUpdateManager please init");
        }
        if (z2) {
            ExtsKt.runOnThread(this, getMDataExecutor(), new Function1() { // from class: com.oplus.pantanal.seedling.update.SeedlingUpdateManager.updateDataByCard.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:33:0x0146  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void invoke(com.oplus.pantanal.seedling.update.SeedlingUpdateManager r17) {
                    /*
                        Method dump skipped, instructions count: 382
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.oplus.pantanal.seedling.update.SeedlingUpdateManager.C19991.invoke(com.oplus.pantanal.seedling.update.SeedlingUpdateManager):void");
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((SeedlingUpdateManager) obj);
                    return Unit.INSTANCE;
                }
            });
        } else {
            Logger.INSTANCE.e(Constants.TAG, "updateAllCardData, not init");
        }
    }

    public final boolean updateDataInternal(SeedlingCard seedlingCard, byte[] bArr) {
        if (this.mSuperChannelMap.containsKey(seedlingCard.getWidgetCode())) {
            String widgetCode = seedlingCard.getWidgetCode();
            Logger.INSTANCE.i(Constants.TAG, SeedlingCard.getPrintKey$seedling_support_manualRelease$default(seedlingCard, false, 1, null) + " updateDataBySuperChannel: widgetCode by superChannel");
            Function1 function1 = this.mSuperChannelMap.get(widgetCode);
            if (function1 != null) {
                function1.invoke(bArr);
            }
            return true;
        }
        String widgetCode2 = seedlingCard.getWidgetCode();
        if (this.mChannelMap.get(widgetCode2) == null) {
            Logger.INSTANCE.e(Constants.TAG, SeedlingCard.getPrintKey$seedling_support_manualRelease$default(seedlingCard, false, 1, null) + " updateDataByChannel: widgetCode error: not find channel");
            return false;
        }
        Logger.INSTANCE.i(Constants.TAG, SeedlingCard.getPrintKey$seedling_support_manualRelease$default(seedlingCard, false, 1, null) + " updateDataByChannel: widgetCode");
        Function1 function12 = this.mChannelMap.get(widgetCode2);
        if (function12 != null) {
            function12.invoke(bArr);
        }
        return true;
    }

    @Override // com.oplus.pantanal.seedling.update.ISeedlingDataUpdate
    public void updateData(final SeedlingCard seedlingCard, final JSONObject jSONObject, final SeedlingCardOptions seedlingCardOptions) {
        if (!CardClientInitUtils.isInitSuccess()) {
            Logger.INSTANCE.i(Constants.TAG, "updateData current client not support");
        } else {
            ExtsKt.runOnThread(this, getMDataExecutor(), new Function1() { // from class: com.oplus.pantanal.seedling.update.SeedlingUpdateManager.updateData.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final void invoke(SeedlingUpdateManager seedlingUpdateManager) {
                    SeedlingUpdateManager.access$updateDataSingle(seedlingUpdateManager, seedlingCard, jSONObject, seedlingCardOptions);
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((SeedlingUpdateManager) obj);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // com.oplus.pantanal.seedling.update.ISeedlingDataUpdate
    public void updateAllCardData(SeedlingCard seedlingCard, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions) {
        Logger logger = Logger.INSTANCE;
        logger.i(Constants.TAG, SeedlingCard.getPrintKey$seedling_support_manualRelease$default(seedlingCard, false, 1, null) + " SeedlingTool updateAllCardData cardOptions=" + seedlingCardOptions);
        if (!CardClientInitUtils.isInitSuccess()) {
            logger.i(Constants.TAG, "updateAllCardData current client not support");
        } else {
            updateDataByCard(1, seedlingCard, null, seedlingCardOptions, "", jSONObject, false);
        }
    }
}
