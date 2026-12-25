package com.oplus.pantanal.seedling;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.oplus.pantanal.seedling.bean.SeedlingCard;
import com.oplus.pantanal.seedling.bean.SeedlingHostEnum;
import com.oplus.pantanal.seedling.client.SeedlingClient;
import com.oplus.pantanal.seedling.clientstate.CardClientInitUtils;
import com.oplus.pantanal.seedling.clientstate.ICardClientInitStateCallBack;
import com.oplus.pantanal.seedling.event.SeedlingLifecycleProcessor;
import com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle;
import com.oplus.pantanal.seedling.observer.ISeedlingCardObserver;
import com.oplus.pantanal.seedling.observer.SeedlingCardObserver;
import com.oplus.pantanal.seedling.serviceLayer.BaseSeedlingCardStrategyProvider;
import com.oplus.pantanal.seedling.update.INegativeFeedbackCallback;
import com.oplus.pantanal.seedling.update.ISeedlingDataUpdate;
import com.oplus.pantanal.seedling.update.SeedlingCardOptions;
import com.oplus.pantanal.seedling.update.SeedlingDataProcessor;
import com.oplus.pantanal.seedling.update.SeedlingUpdateManager;
import com.oplus.pantanal.seedling.util.Logger;
import com.oplus.pantanal.seedling.util.SeedlingTool;
import com.oplus.pantanal.seedling.util.SharePreferencesUtil;
import java.lang.invoke.VarHandle;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class SeedlingCardWidgetProvider extends BaseSeedlingCardStrategyProvider implements ISeedlingCardLifecycle, ISeedlingDataUpdate, ISeedlingCardObserver {
    public static final Companion Companion = new Companion();
    private static final String INIT_CHANNEL_THREAD_NAME = "SeedlingSupportInitSdkProvider";
    private static final long MAX_WAIT_TIME = 1;
    private static final String TAG = "SeedlingCardWidgetProvider";
    private AtomicBoolean hasInit = new AtomicBoolean(false);
    private CountDownLatch latch = new CountDownLatch(1);
    private SeedlingCardObserver seedlingCardObserver;
    private SeedlingClient seedlingClient;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.pantanal.seedling.SeedlingCardWidgetProvider$checkInitChannel$1, reason: invalid class name */
    public final class AnonymousClass1 implements ICardClientInitStateCallBack {
        public /* synthetic */ SeedlingCardWidgetProvider this$0;

        public final void onInitClient() {
            Logger.INSTANCE.i(SeedlingCardWidgetProvider.TAG, "checkInitChannel onInitClient initChannel");
            SeedlingCardWidgetProvider seedlingCardWidgetProvider = this.this$0;
            SeedlingCardWidgetProvider$$ExternalSyntheticLambda0 seedlingCardWidgetProvider$$ExternalSyntheticLambda0 = new SeedlingCardWidgetProvider$$ExternalSyntheticLambda0(1);
            seedlingCardWidgetProvider$$ExternalSyntheticLambda0.f$0 = seedlingCardWidgetProvider;
            VarHandle.storeStoreFence();
            new Thread(seedlingCardWidgetProvider$$ExternalSyntheticLambda0, SeedlingCardWidgetProvider.INIT_CHANNEL_THREAD_NAME).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkInitChannel() {
        Context context = getContext();
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        Logger logger = Logger.INSTANCE;
        logger.i(TAG, "checkInitChannel start.context=" + applicationContext);
        if (applicationContext == null) {
            return;
        }
        logger.i(TAG, "checkInitChannel start");
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        CardClientInitUtils.init(applicationContext, anonymousClass1);
    }

    private final SeedlingLifecycleProcessor createLifecycleProcessor() {
        SeedlingLifecycleProcessor seedlingLifecycleProcessor = new SeedlingLifecycleProcessor();
        seedlingLifecycleProcessor.register(SeedlingUpdateManager.Companion.getINSTANCE().getSeedlingCardCache());
        seedlingLifecycleProcessor.register(this);
        return seedlingLifecycleProcessor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initChannel() {
        if (this.hasInit.get()) {
            Logger.INSTANCE.e(TAG, "SeedlingCardWidgetProvider has init");
            return;
        }
        Logger logger = Logger.INSTANCE;
        logger.i(TAG, "SeedlingCardWidgetProvider initChannel start.context=" + getContext());
        Context context = getContext();
        Unit unit = null;
        if (context != null) {
            String canonicalName = getClass().getCanonicalName();
            if (canonicalName != null) {
                SeedlingCardObserver seedlingCardObserver = new SeedlingCardObserver();
                this.seedlingCardObserver = seedlingCardObserver;
                seedlingCardObserver.addObserver(this);
                SeedlingClient.Builder seedlingDataProcessor = new SeedlingClient.Builder(context, canonicalName).setSeedlingEventProcessor(createLifecycleProcessor()).setSeedlingDataProcessor(new SeedlingDataProcessor());
                SeedlingCardObserver seedlingCardObserver2 = this.seedlingCardObserver;
                seedlingCardObserver2.getClass();
                this.seedlingClient = seedlingDataProcessor.setSeedlingCardObserver(seedlingCardObserver2).setSuperChannelHost(getSuperChannelHost()).build();
                this.latch.countDown();
                this.hasInit.set(true);
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                logger.i(TAG, "SeedlingCardWidgetProvider#initChannel canonicalName is null");
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            logger.i(TAG, "SeedlingCardWidgetProvider#initChannel context is null");
        }
    }

    @Override // com.oplus.pantanal.seedling.serviceLayer.BaseSeedlingCardStrategyProvider, com.oplus.channel.client.provider.ChannelClientProvider, android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) throws InterruptedException {
        if (this.hasInit.get()) {
            return super.call(str, str2, bundle);
        }
        Logger logger = Logger.INSTANCE;
        SeedlingTool seedlingTool = SeedlingTool.INSTANCE;
        logger.d(TAG, str + " call await start.hasInit=false,initSdkOnCreate=" + seedlingTool + ".initSdkOnCreate");
        if (seedlingTool.getInitSdkOnCreate$seedling_support_manualRelease()) {
            this.latch.await(MAX_WAIT_TIME, TimeUnit.SECONDS);
            logger.d(TAG, str + " call await end");
        }
        return super.call(str, str2, bundle);
    }

    public Set<SeedlingHostEnum> getSuperChannelHost() {
        return SetsKt__SetsKt.emptySet();
    }

    @Override // com.oplus.pantanal.seedling.serviceLayer.BaseSeedlingCardStrategyProvider, com.oplus.channel.client.provider.ChannelClientProvider, android.content.ContentProvider
    public boolean onCreate() {
        Logger logger = Logger.INSTANCE;
        SeedlingTool seedlingTool = SeedlingTool.INSTANCE;
        logger.i(TAG, this + " onCreate initSdkOnCreate=" + seedlingTool.getInitSdkOnCreate$seedling_support_manualRelease());
        Context context = getContext();
        if (context != null) {
            SharePreferencesUtil.initSP(context);
            CardClientInitUtils.checkDeviceOsType(context.getApplicationContext());
        }
        if (seedlingTool.getInitSdkOnCreate$seedling_support_manualRelease()) {
            SeedlingCardWidgetProvider$$ExternalSyntheticLambda0 seedlingCardWidgetProvider$$ExternalSyntheticLambda0 = new SeedlingCardWidgetProvider$$ExternalSyntheticLambda0(0);
            seedlingCardWidgetProvider$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            new Thread(seedlingCardWidgetProvider$$ExternalSyntheticLambda0, INIT_CHANNEL_THREAD_NAME).start();
        }
        return super.onCreate();
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, Bundle bundle) {
        Context context = getContext();
        if (!Intrinsics.areEqual(getCallingPackage(), context != null ? context.getPackageName() : null)) {
            return super.update(uri, contentValues, bundle);
        }
        checkInitChannel();
        return 0;
    }

    @Override // com.oplus.pantanal.seedling.update.ISeedlingDataUpdate
    public void updateAllCardData(SeedlingCard seedlingCard, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions) {
        SeedlingTool.INSTANCE.updateAllCardData(seedlingCard, jSONObject, seedlingCardOptions);
    }

    @Override // com.oplus.pantanal.seedling.update.ISeedlingDataUpdate
    public void updateData(SeedlingCard seedlingCard, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions) {
        SeedlingTool.INSTANCE.updateData(seedlingCard, jSONObject, seedlingCardOptions);
    }

    @Override // com.oplus.pantanal.seedling.update.ISeedlingDataUpdate
    public void updateAllCardData(SeedlingCard seedlingCard, String str, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions, int i, INegativeFeedbackCallback iNegativeFeedbackCallback) {
        SeedlingTool.INSTANCE.updateAllCardData(seedlingCard, str, jSONObject, seedlingCardOptions, i, iNegativeFeedbackCallback);
    }

    @Override // com.oplus.pantanal.seedling.update.ISeedlingDataUpdate
    public void updateData(SeedlingCard seedlingCard, String str, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions, int i, INegativeFeedbackCallback iNegativeFeedbackCallback) {
        SeedlingTool.INSTANCE.updateData(seedlingCard, str, jSONObject, seedlingCardOptions, i, iNegativeFeedbackCallback);
    }
}
