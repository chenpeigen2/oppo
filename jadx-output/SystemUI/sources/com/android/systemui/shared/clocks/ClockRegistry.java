package com.android.systemui.shared.clocks;

import android.app.ActivityManager;
import android.app.UserSwitchObserver;
import android.content.Context;
import android.database.ContentObserver;
import android.os.Trace;
import android.provider.Settings;
import android.util.Log;
import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.lifecycle.Lifecycle$Event$$ExternalSyntheticBUOutline0;
import androidx.remotecallback.CallbackHandlerRegistry$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogcatOnlyMessageBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.log.core.MessageBuffer;
import com.android.systemui.plugins.PluginLifecycleManager;
import com.android.systemui.plugins.PluginManager;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockEventListener;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockEventListeners;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockMessageBuffers;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockMetadata;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockProvider;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockProviderPlugin;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockSettings;
import com.android.systemui.util.Assert;
import com.android.systemui.util.ThreadAssert;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class ClockRegistry {
    private final String TAG;

    /* renamed from: assert, reason: not valid java name */
    private final ThreadAssert f107assert;
    private final ConcurrentHashMap<String, ClockInfo> availableClocks;
    private final CoroutineDispatcher bgDispatcher;
    private final ClockMessageBuffers clockBuffers;
    private final List<ClockChangeListener> clockChangeListeners;
    private final Context context;
    private Function0 endChangeTrace;
    private final String fallbackClockId;
    public final boolean handleAllUsers;
    private AtomicBoolean isClockChanged;
    private AtomicBoolean isClockListChanged;
    private AtomicBoolean isQueued;
    public final boolean keepAllLoaded;
    private final Logger logger;
    private final CoroutineDispatcher mainDispatcher;
    public int nextTraceCookie;
    private final ClockRegistry$pluginListener$1 pluginListener;
    private final PluginManager pluginManager;
    private final ConcurrentHashMap<String, String> replacementMap;
    private final CoroutineScope scope;
    private final ClockRegistry$settingObserver$1 settingObserver;
    private ClockSettings settings;
    private final ClockRegistry$userSwitchObserver$1 userSwitchObserver;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ClockChangeListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ClockInfo {
        private final PluginLifecycleManager<ClockProviderPlugin> manager;
        private final ClockMetadata metadata;
        private ClockProvider provider;

        public ClockInfo(ClockMetadata clockMetadata, ClockProvider clockProvider, PluginLifecycleManager<ClockProviderPlugin> pluginLifecycleManager) {
            this.metadata = clockMetadata;
            this.provider = clockProvider;
            this.manager = pluginLifecycleManager;
        }

        public final ClockMetadata component1() {
            return this.metadata;
        }

        public final ClockProvider component2() {
            return this.provider;
        }

        public final PluginLifecycleManager<ClockProviderPlugin> component3() {
            return this.manager;
        }

        public final ClockInfo copy(ClockMetadata clockMetadata, ClockProvider clockProvider, PluginLifecycleManager<ClockProviderPlugin> pluginLifecycleManager) {
            return new ClockInfo(clockMetadata, clockProvider, pluginLifecycleManager);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ClockInfo)) {
                return false;
            }
            ClockInfo clockInfo = (ClockInfo) obj;
            return Intrinsics.areEqual(this.metadata, clockInfo.metadata) && Intrinsics.areEqual(this.provider, clockInfo.provider) && Intrinsics.areEqual(this.manager, clockInfo.manager);
        }

        public final PluginLifecycleManager<ClockProviderPlugin> getManager() {
            return this.manager;
        }

        public final ClockMetadata getMetadata() {
            return this.metadata;
        }

        public final ClockProvider getProvider() {
            return this.provider;
        }

        public final int hashCode() {
            int iHashCode = this.metadata.hashCode() * 31;
            ClockProvider clockProvider = this.provider;
            int iHashCode2 = (iHashCode + (clockProvider == null ? 0 : clockProvider.hashCode())) * 31;
            PluginLifecycleManager<ClockProviderPlugin> pluginLifecycleManager = this.manager;
            return iHashCode2 + (pluginLifecycleManager != null ? pluginLifecycleManager.hashCode() : 0);
        }

        public final void setProvider(ClockProvider clockProvider) {
            this.provider = clockProvider;
        }

        public String toString() {
            return "ClockInfo(metadata=" + this.metadata + ", provider=" + this.provider + ", manager=" + this.manager + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.clocks.ClockRegistry$attachEndChangeTrace$1, reason: invalid class name */
    public final class AnonymousClass1 implements ClockEventListener {
        public /* synthetic */ Function0 $onComplete;

        @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEventListener
        /* renamed from: onBoundsChanged-6Tt3RLE */
        public final void mo5122onBoundsChanged6Tt3RLE(long j, boolean z) {
        }

        @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEventListener
        public final void onChangeComplete() {
            this.$onComplete.invoke();
        }

        @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEventListener
        /* renamed from: onMaxSizeChanged-wKagnMU */
        public final void mo5123onMaxSizeChangedwKagnMU(long j, boolean z) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.clocks.ClockRegistry$createPreviewClockAsync$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $ctx;
        final /* synthetic */ ClockSettings $settings;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.shared.clocks.ClockRegistry$createPreviewClockAsync$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $ctx;
            final /* synthetic */ ClockSettings $settings;
            int label;
            final /* synthetic */ ClockRegistry this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ClockRegistry clockRegistry, ClockSettings clockSettings, Context context, Continuation continuation) {
                super(2, continuation);
                this.this$0 = clockRegistry;
                this.$settings = clockSettings;
                this.$ctx = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, this.$settings, this.$ctx, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                PluginLifecycleManager<ClockProviderPlugin> manager;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                ConcurrentHashMap concurrentHashMap = this.this$0.availableClocks;
                ClockRegistry clockRegistry = this.this$0;
                ClockSettings clockSettings = this.$settings;
                Context context = this.$ctx;
                synchronized (concurrentHashMap) {
                    try {
                        ClockInfo clockInfo = (ClockInfo) clockRegistry.availableClocks.get(clockSettings.getClockId());
                        if (clockInfo != null && (manager = clockInfo.getManager()) != null) {
                            manager.loadPlugin();
                        }
                        ClockController clockControllerCreateClock = clockRegistry.createClock(context, clockSettings);
                        clockRegistry.verifyLoadedProviders();
                        if (clockControllerCreateClock != null) {
                            return clockControllerCreateClock;
                        }
                        Logger logger = clockRegistry.logger;
                        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, new ClockRegistry$$ExternalSyntheticLambda1(7), null);
                        logMessageObtain.setStr1(clockSettings.getClockId());
                        logger.getBuffer().commit(logMessageObtain);
                        ClockController clockControllerCreateClock2 = clockRegistry.createClock(context, "DEFAULT");
                        clockControllerCreateClock2.getClass();
                        return clockControllerCreateClock2;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ClockSettings clockSettings, Context context, Continuation continuation) {
            super(2, continuation);
            this.$settings = clockSettings;
            this.$ctx = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = ClockRegistry.this.new AnonymousClass2(this.$settings, this.$ctx, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return BuildersKt.async$default(coroutineScope, null, 3, new AnonymousClass1(ClockRegistry.this, this.$settings, this.$ctx, null));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.clocks.ClockRegistry$mutateSetting$2, reason: invalid class name and case insensitive filesystem */
    final class C16002 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $mutator;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16002(Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$mutator = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ClockRegistry.this.new C16002(this.$mutator, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16002) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            ClockRegistry clockRegistry = ClockRegistry.this;
            Function1 function1 = this.$mutator;
            ClockSettings settings = clockRegistry.getSettings();
            if (settings == null) {
                settings = new ClockSettings(null, null, null, 7, null);
            }
            clockRegistry.applySettings((ClockSettings) function1.invoke(settings));
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.clocks.ClockRegistry$triggerOnCurrentClockChanged$1, reason: invalid class name and case insensitive filesystem */
    final class C16011 extends SuspendLambda implements Function2 {
        int label;

        public C16011(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ClockRegistry.this.new C16011(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16011) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            ClockRegistry.this.getAssert().getClass();
            Assert.isMainThread();
            ClockRegistry.this.isClockChanged.set(false);
            Iterator it = ClockRegistry.this.clockChangeListeners.iterator();
            if (it.hasNext()) {
                throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.clocks.ClockRegistry$verifyLoadedProviders$1, reason: invalid class name and case insensitive filesystem */
    final class C16021 extends SuspendLambda implements Function2 {
        int label;

        public C16021(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ClockRegistry.this.new C16021(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16021) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            ConcurrentHashMap concurrentHashMap = ClockRegistry.this.availableClocks;
            ClockRegistry clockRegistry = ClockRegistry.this;
            synchronized (concurrentHashMap) {
                try {
                    clockRegistry.isQueued.set(false);
                    if (clockRegistry.getKeepAllLoaded()) {
                        Logger.i$default(clockRegistry.logger, "verifyLoadedProviders: keepAllLoaded=true", null, 2, null);
                        Iterator it = clockRegistry.availableClocks.entrySet().iterator();
                        while (it.hasNext()) {
                            PluginLifecycleManager<ClockProviderPlugin> manager = ((ClockInfo) ((Map.Entry) it.next()).getValue()).getManager();
                            if (manager != null) {
                                manager.loadPlugin();
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    ClockInfo clockInfo = (ClockInfo) clockRegistry.availableClocks.get(clockRegistry.getCurrentClockId());
                    if (clockInfo == null) {
                        Logger.i$default(clockRegistry.logger, "verifyLoadedProviders: currentClock=null", null, 2, null);
                        Iterator it2 = clockRegistry.availableClocks.entrySet().iterator();
                        while (it2.hasNext()) {
                            PluginLifecycleManager<ClockProviderPlugin> manager2 = ((ClockInfo) ((Map.Entry) it2.next()).getValue()).getManager();
                            if (manager2 != null) {
                                manager2.unloadPlugin();
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    Logger.i$default(clockRegistry.logger, "verifyLoadedProviders: load currentClock", null, 2, null);
                    PluginLifecycleManager<ClockProviderPlugin> manager3 = clockInfo.getManager();
                    if (manager3 != null) {
                        manager3.loadPlugin();
                    }
                    Iterator it3 = clockRegistry.availableClocks.entrySet().iterator();
                    while (it3.hasNext()) {
                        PluginLifecycleManager<ClockProviderPlugin> manager4 = ((ClockInfo) ((Map.Entry) it3.next()).getValue()).getManager();
                        if (manager4 != null && !Intrinsics.areEqual(manager3, manager4)) {
                            manager4.unloadPlugin();
                        }
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [com.android.systemui.shared.clocks.ClockRegistry$userSwitchObserver$1] */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.android.systemui.shared.clocks.ClockRegistry$settingObserver$1] */
    public ClockRegistry(Context context, PluginManager pluginManager, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, boolean z, ClockProvider clockProvider, String str, ClockMessageBuffers clockMessageBuffers, boolean z2, String str2, ThreadAssert threadAssert) {
        MessageBuffer infraMessageBuffer;
        this.context = context;
        this.pluginManager = pluginManager;
        this.scope = coroutineScope;
        this.mainDispatcher = coroutineDispatcher;
        this.bgDispatcher = coroutineDispatcher2;
        this.handleAllUsers = z;
        this.fallbackClockId = str;
        this.clockBuffers = clockMessageBuffers;
        this.keepAllLoaded = z2;
        this.f107assert = threadAssert;
        String strM = CallbackHandlerRegistry$$ExternalSyntheticOutline0.m(Reflection.getOrCreateKotlinClass(ClockRegistry.class).getSimpleName(), " (", str2, ")");
        this.TAG = strM;
        Logger logger = new Logger((clockMessageBuffers == null || (infraMessageBuffer = clockMessageBuffers.getInfraMessageBuffer()) == null) ? new LogcatOnlyMessageBuffer(LogLevel.DEBUG) : infraMessageBuffer, strM);
        this.logger = logger;
        this.replacementMap = new ConcurrentHashMap<>();
        this.availableClocks = new ConcurrentHashMap<>();
        this.clockChangeListeners = new ArrayList();
        this.settingObserver = new ContentObserver() { // from class: com.android.systemui.shared.clocks.ClockRegistry$settingObserver$1
            {
                super(null);
            }

            public final void onChange(boolean z3, Collection collection, int i, int i2) {
                Log.d(this.this$0.TAG, "clock face settings onChange: ");
                BuildersKt.launch$default(this.this$0.getScope(), this.this$0.getBgDispatcher(), null, new ClockRegistry$settingObserver$1$onChange$1(this.this$0, null), 2);
            }
        };
        ClockRegistry$pluginListener$1 clockRegistry$pluginListener$1 = new ClockRegistry$pluginListener$1();
        clockRegistry$pluginListener$1.this$0 = this;
        clockRegistry$pluginListener$1.logBuffer = logger.getBuffer();
        VarHandle.storeStoreFence();
        this.pluginListener = clockRegistry$pluginListener$1;
        this.userSwitchObserver = new UserSwitchObserver() { // from class: com.android.systemui.shared.clocks.ClockRegistry$userSwitchObserver$1
            public void onUserSwitchComplete(int i) {
                ExifInterface$$ExternalSyntheticOutline1.m(i, "onUserSwitchComplete: ", this.this$0.TAG);
                BuildersKt.launch$default(this.this$0.getScope(), this.this$0.getBgDispatcher(), null, new ClockRegistry$userSwitchObserver$1$onUserSwitchComplete$1(this.this$0, null), 2);
            }
        };
        this.isClockChanged = new AtomicBoolean(false);
        this.isClockListChanged = new AtomicBoolean(false);
        clockProvider.initialize(clockMessageBuffers);
        for (ClockMetadata clockMetadata : clockProvider.getClocks()) {
            this.availableClocks.put(clockMetadata.getClockId(), new ClockInfo(clockMetadata, clockProvider, null));
            String replacementTarget = clockMetadata.getReplacementTarget();
            if (replacementTarget != null) {
                this.replacementMap.put(clockMetadata.getClockId(), replacementTarget);
            }
        }
        if (!this.availableClocks.containsKey("DEFAULT")) {
            Lifecycle$Event$$ExternalSyntheticBUOutline0.m((Object) clockProvider, (Object) " did not register clock at DEFAULT");
            throw null;
        }
        this.isQueued = new AtomicBoolean(false);
    }

    public static final void access$onConnected(ClockRegistry clockRegistry, ClockInfo clockInfo) {
        boolean zAreEqual = Intrinsics.areEqual(clockRegistry.getCurrentClockId(), clockInfo.getMetadata().getClockId());
        Logger logger = clockRegistry.logger;
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), zAreEqual ? LogLevel.INFO : LogLevel.DEBUG, new ClockRegistry$$ExternalSyntheticLambda1(5), null);
        logMessageObtain.setStr1(clockInfo.getMetadata().getClockId());
        logMessageObtain.setStr2(String.valueOf(clockInfo.getManager()));
        logMessageObtain.setBool1(zAreEqual);
        logger.getBuffer().commit(logMessageObtain);
    }

    public static final void access$onDisconnected(ClockRegistry clockRegistry, ClockInfo clockInfo) {
        boolean zAreEqual = Intrinsics.areEqual(clockRegistry.getCurrentClockId(), clockInfo.getMetadata().getClockId());
        Logger logger = clockRegistry.logger;
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), zAreEqual ? LogLevel.INFO : LogLevel.DEBUG, new ClockRegistry$$ExternalSyntheticLambda1(3), null);
        logMessageObtain.setStr1(clockInfo.getMetadata().getClockId());
        logMessageObtain.setStr2(String.valueOf(clockInfo.getManager()));
        logMessageObtain.setBool1(zAreEqual);
        logger.getBuffer().commit(logMessageObtain);
    }

    public static final void access$onLoaded(ClockRegistry clockRegistry, ClockInfo clockInfo) {
        boolean zAreEqual = Intrinsics.areEqual(clockRegistry.getCurrentClockId(), clockInfo.getMetadata().getClockId());
        Logger logger = clockRegistry.logger;
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), zAreEqual ? LogLevel.INFO : LogLevel.DEBUG, new ClockRegistry$$ExternalSyntheticLambda1(6), null);
        logMessageObtain.setStr1(clockInfo.getMetadata().getClockId());
        logMessageObtain.setStr2(String.valueOf(clockInfo.getManager()));
        logMessageObtain.setBool1(zAreEqual);
        logger.getBuffer().commit(logMessageObtain);
        if (zAreEqual) {
            clockRegistry.triggerOnCurrentClockChanged();
        }
    }

    public static final void access$onUnloaded(ClockRegistry clockRegistry, ClockInfo clockInfo) {
        boolean zAreEqual = Intrinsics.areEqual(clockRegistry.getCurrentClockId(), clockInfo.getMetadata().getClockId());
        Logger logger = clockRegistry.logger;
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), zAreEqual ? LogLevel.WARNING : LogLevel.DEBUG, new ClockRegistry$$ExternalSyntheticLambda1(4), null);
        logMessageObtain.setStr1(clockInfo.getMetadata().getClockId());
        logMessageObtain.setStr2(String.valueOf(clockInfo.getManager()));
        logMessageObtain.setBool1(zAreEqual);
        logger.getBuffer().commit(logMessageObtain);
        if (zAreEqual) {
            clockRegistry.triggerOnCurrentClockChanged();
        }
    }

    public static final void access$triggerOnAvailableClocksChanged(ClockRegistry clockRegistry) {
        if (clockRegistry.isClockListChanged.compareAndSet(false, true)) {
            BuildersKt.launch$default(clockRegistry.scope, clockRegistry.mainDispatcher, null, new ClockRegistry$triggerOnAvailableClocksChanged$1(clockRegistry, null), 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c A[Catch: Exception -> 0x0020, TRY_ENTER, TryCatch #0 {Exception -> 0x0020, blocks: (B:4:0x000a, B:10:0x0024, B:13:0x002c, B:14:0x003c), top: B:19:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[Catch: Exception -> 0x0020, TRY_LEAVE, TryCatch #0 {Exception -> 0x0020, blocks: (B:4:0x000a, B:10:0x0024, B:13:0x002c, B:14:0x003c), top: B:19:0x000a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void applySettings(com.android.systemui.plugins.keyguard.ui.clocks.ClockSettings r5) throws org.json.JSONException {
        /*
            r4 = this;
            com.android.systemui.util.ThreadAssert r0 = r4.f107assert
            r0.getClass()
            com.android.systemui.util.Assert.isNotMainThread()
            if (r5 == 0) goto L22
            org.json.JSONObject r0 = r5.getMetadata()     // Catch: java.lang.Exception -> L20
            java.lang.String r1 = "appliedTimestamp"
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L20
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L20
            com.android.systemui.plugins.keyguard.ui.clocks.ClockSettings$Companion r0 = com.android.systemui.plugins.keyguard.ui.clocks.ClockSettings.Companion     // Catch: java.lang.Exception -> L20
            org.json.JSONObject r0 = r0.toJson(r5)     // Catch: java.lang.Exception -> L20
            if (r0 != 0) goto L24
            goto L22
        L20:
            r0 = move-exception
            goto L48
        L22:
            java.lang.String r0 = ""
        L24:
            boolean r1 = r4.handleAllUsers     // Catch: java.lang.Exception -> L20
            android.content.Context r2 = r4.context
            java.lang.String r3 = "lock_screen_custom_clock_face"
            if (r1 == 0) goto L3c
            android.content.ContentResolver r1 = r2.getContentResolver()     // Catch: java.lang.Exception -> L20
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L20
            int r2 = android.app.ActivityManager.getCurrentUser()     // Catch: java.lang.Exception -> L20
            android.provider.Settings.Secure.putStringForUser(r1, r3, r0, r2)     // Catch: java.lang.Exception -> L20
            goto L4f
        L3c:
            android.content.ContentResolver r1 = r2.getContentResolver()     // Catch: java.lang.Exception -> L20
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L20
            android.provider.Settings.Secure.putString(r1, r3, r0)     // Catch: java.lang.Exception -> L20
            goto L4f
        L48:
            com.android.systemui.log.core.Logger r1 = r4.logger
            java.lang.String r2 = "Failed to set clock settings"
            r1.e(r2, r0)
        L4f:
            r4.setSettings(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shared.clocks.ClockRegistry.applySettings(com.android.systemui.plugins.keyguard.ui.clocks.ClockSettings):void");
    }

    public final void attachEndChangeTrace(ClockController clockController) {
        Function0 function0;
        if (this.keepAllLoaded || (function0 = this.endChangeTrace) == null) {
            return;
        }
        this.endChangeTrace = null;
        ClockEventListeners eventListeners = clockController.getEventListeners();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$onComplete = function0;
        VarHandle.storeStoreFence();
        eventListeners.attach(anonymousClass1);
    }

    public final void connectClocks(ClockProvider clockProvider) {
        for (ClockMetadata clockMetadata : clockProvider.getClocks()) {
            String clockId = clockMetadata.getClockId();
            if (this.availableClocks.get(clockId) != null) {
                Log.e(this.TAG, "Add Clock Id: " + clockId + " is already exist");
            } else {
                this.availableClocks.put(clockId, new ClockInfo(clockMetadata, clockProvider, null));
                Log.i(this.TAG, "Add Clock " + clockMetadata.getClockId() + " success");
            }
        }
    }

    public final ClockController createClock(Context context, String str) {
        ClockSettings clockSettings = this.settings;
        ClockSettings clockSettings2 = clockSettings == null ? new ClockSettings(null, null, null, 7, null) : clockSettings;
        if (!Intrinsics.areEqual(str, clockSettings2.getClockId())) {
            clockSettings2 = ClockSettings.copy$default(clockSettings2, str, null, null, 6, null);
        }
        return createClock(context, clockSettings2);
    }

    public final ClockController createCurrentClock(Context context) {
        String currentClockId = getCurrentClockId();
        Log.d(this.TAG, "createCurrentClock: clockId " + currentClockId);
        if (currentClockId.length() == 0) {
            ClockController clockControllerCreateClock = createClock(context, "DEFAULT");
            clockControllerCreateClock.getClass();
            attachEndChangeTrace(clockControllerCreateClock);
            return clockControllerCreateClock;
        }
        ClockController clockControllerCreateClock2 = createClock(context, currentClockId);
        if (clockControllerCreateClock2 != null) {
            Logger logger = this.logger;
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, new ClockRegistry$$ExternalSyntheticLambda1(0), null);
            logMessageObtain.setStr1(currentClockId);
            logger.getBuffer().commit(logMessageObtain);
            attachEndChangeTrace(clockControllerCreateClock2);
            return clockControllerCreateClock2;
        }
        boolean zContainsKey = this.availableClocks.containsKey(currentClockId);
        Logger logger2 = this.logger;
        if (!zContainsKey) {
            LogMessage logMessageObtain2 = logger2.getBuffer().obtain(logger2.getTag(), LogLevel.ERROR, new ClockRegistry$$ExternalSyntheticLambda1(2), null);
            logMessageObtain2.setStr1(currentClockId);
            logger2.getBuffer().commit(logMessageObtain2);
            ClockController clockControllerCreateClock3 = createClock(context, "DEFAULT");
            clockControllerCreateClock3.getClass();
            attachEndChangeTrace(clockControllerCreateClock3);
            return clockControllerCreateClock3;
        }
        LogMessage logMessageObtain3 = logger2.getBuffer().obtain(logger2.getTag(), LogLevel.WARNING, new ClockRegistry$$ExternalSyntheticLambda1(1), null);
        logMessageObtain3.setStr1(currentClockId);
        logger2.getBuffer().commit(logMessageObtain3);
        ClockRegistry$$ExternalSyntheticLambda3 clockRegistry$$ExternalSyntheticLambda3 = new ClockRegistry$$ExternalSyntheticLambda3(0);
        clockRegistry$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        ClockController clockControllerCreateClock4 = createClock(context, "DEFAULT");
        clockControllerCreateClock4.getClass();
        clockRegistry$$ExternalSyntheticLambda3.invoke(clockControllerCreateClock4);
        return clockControllerCreateClock4;
    }

    public final ClockController createExampleClock(Context context, String str) {
        return createClock(context, str);
    }

    public final Object createPreviewClockAsync(Context context, ClockSettings clockSettings, Continuation continuation) {
        return BuildersKt.withContext(this.bgDispatcher, new AnonymousClass2(clockSettings, context, null), continuation);
    }

    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("ClockRegistry:");
        printWriter.println("  settings = " + this.settings);
        for (Map.Entry<String, ClockInfo> entry : this.availableClocks.entrySet()) {
            printWriter.println("  availableClocks[" + entry.getKey() + "] = " + entry.getValue());
        }
    }

    public final String getActiveClockId() {
        String currentClockId = getCurrentClockId();
        if (!this.availableClocks.containsKey(currentClockId)) {
            return "DEFAULT";
        }
        String str = this.replacementMap.get(currentClockId);
        return str == null ? currentClockId : str;
    }

    public final ThreadAssert getAssert() {
        return this.f107assert;
    }

    public final CoroutineDispatcher getBgDispatcher() {
        return this.bgDispatcher;
    }

    public final ClockMessageBuffers getClockBuffers() {
        return this.clockBuffers;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.android.systemui.plugins.keyguard.ui.clocks.ClockPickerConfig getClockPickerConfig(java.lang.String r9) {
        /*
            r8 = this;
            com.android.systemui.plugins.keyguard.ui.clocks.ClockSettings r0 = r8.settings
            r1 = 0
            if (r0 == 0) goto L16
            java.lang.String r2 = r0.getClockId()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r2)
            if (r2 == 0) goto L10
            goto L11
        L10:
            r0 = r1
        L11:
            if (r0 != 0) goto L14
            goto L16
        L14:
            r3 = r9
            goto L21
        L16:
            com.android.systemui.plugins.keyguard.ui.clocks.ClockSettings r2 = new com.android.systemui.plugins.keyguard.ui.clocks.ClockSettings
            r6 = 6
            r7 = 0
            r4 = 0
            r5 = 0
            r3 = r9
            r2.<init>(r3, r4, r5, r6, r7)
            r0 = r2
        L21:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.android.systemui.shared.clocks.ClockRegistry$ClockInfo> r8 = r8.availableClocks
            java.lang.Object r8 = r8.get(r3)
            com.android.systemui.shared.clocks.ClockRegistry$ClockInfo r8 = (com.android.systemui.shared.clocks.ClockRegistry.ClockInfo) r8
            if (r8 == 0) goto L36
            com.android.systemui.plugins.keyguard.ui.clocks.ClockProvider r8 = r8.getProvider()
            if (r8 == 0) goto L36
            com.android.systemui.plugins.keyguard.ui.clocks.ClockPickerConfig r8 = r8.getClockPickerConfig(r0)
            return r8
        L36:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shared.clocks.ClockRegistry.getClockPickerConfig(java.lang.String):com.android.systemui.plugins.keyguard.ui.clocks.ClockPickerConfig");
    }

    public final List<ClockMetadata> getClocks(boolean z) {
        ConcurrentHashMap<String, ClockInfo> concurrentHashMap = this.availableClocks;
        if (z) {
            ArrayList arrayList = new ArrayList(concurrentHashMap.size());
            Iterator<Map.Entry<String, ClockInfo>> it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getValue().getMetadata());
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(concurrentHashMap.size());
        Iterator<Map.Entry<String, ClockInfo>> it2 = concurrentHashMap.entrySet().iterator();
        while (it2.hasNext()) {
            arrayList2.add(it2.next().getValue().getMetadata());
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            if (!((ClockMetadata) obj).isDeprecated()) {
                arrayList3.add(obj);
            }
        }
        return arrayList3;
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getCurrentClockId() {
        String clockId;
        ClockSettings clockSettings = this.settings;
        return (clockSettings == null || (clockId = clockSettings.getClockId()) == null) ? this.fallbackClockId : clockId;
    }

    public final boolean getHandleAllUsers() {
        return this.handleAllUsers;
    }

    public final boolean getKeepAllLoaded() {
        return this.keepAllLoaded;
    }

    public final CoroutineDispatcher getMainDispatcher() {
        return this.mainDispatcher;
    }

    public final PluginManager getPluginManager() {
        return this.pluginManager;
    }

    public final CoroutineScope getScope() {
        return this.scope;
    }

    public final Integer getSeedColor() {
        ClockSettings clockSettings = this.settings;
        if (clockSettings != null) {
            return clockSettings.getSeedColor();
        }
        return null;
    }

    public final ClockSettings getSettings() {
        return this.settings;
    }

    public final Object mutateSetting(Function1 function1, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.bgDispatcher, new C16002(function1, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final void querySettings() {
        this.f107assert.getClass();
        Assert.isNotMainThread();
        ClockSettings clockSettingsFromJson = null;
        try {
            boolean z = this.handleAllUsers;
            Context context = this.context;
            String stringForUser = z ? Settings.Secure.getStringForUser(context.getContentResolver(), "lock_screen_custom_clock_face", ActivityManager.getCurrentUser()) : Settings.Secure.getString(context.getContentResolver(), "lock_screen_custom_clock_face");
            if (stringForUser != null) {
                clockSettingsFromJson = ClockSettings.Companion.fromJson(new JSONObject(stringForUser));
            }
        } catch (Exception e) {
            this.logger.e("Failed to parse clock settings", e);
        }
        setSettings(clockSettingsFromJson);
    }

    public final void registerClockChangeListener(ClockChangeListener clockChangeListener) {
        this.f107assert.getClass();
        Assert.isMainThread();
        this.clockChangeListeners.add(clockChangeListener);
    }

    public final void setCurrentClockId(String str) {
        BuildersKt.launch$default(this.scope, this.bgDispatcher, null, new ClockRegistry$currentClockId$1(this, str, null), 2);
    }

    public final void setSeedColor(Integer num) {
        BuildersKt.launch$default(this.scope, this.bgDispatcher, null, new ClockRegistry$seedColor$1(this, num, null), 2);
    }

    public final void setSettings(ClockSettings clockSettings) {
        if (Intrinsics.areEqual(this.settings, clockSettings)) {
            return;
        }
        ClockSettings clockSettings2 = this.settings;
        String clockId = clockSettings2 != null ? clockSettings2.getClockId() : null;
        String clockId2 = clockSettings != null ? clockSettings.getClockId() : null;
        if (!this.keepAllLoaded) {
            String str = !Intrinsics.areEqual(clockId, clockId2) ? "LOCKSCREEN_CLOCK_CHANGE" : "LOCKSCREEN_CLOCK_STYLE_CHANGE";
            int i = this.nextTraceCookie;
            this.nextTraceCookie = i + 1;
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            Trace.beginAsyncSection(str, i);
            ClockRegistry$$ExternalSyntheticLambda0 clockRegistry$$ExternalSyntheticLambda0 = new ClockRegistry$$ExternalSyntheticLambda0();
            clockRegistry$$ExternalSyntheticLambda0.f$0 = ref$BooleanRef;
            clockRegistry$$ExternalSyntheticLambda0.f$1 = str;
            clockRegistry$$ExternalSyntheticLambda0.f$2 = i;
            VarHandle.storeStoreFence();
            this.endChangeTrace = clockRegistry$$ExternalSyntheticLambda0;
        }
        this.settings = clockSettings;
        verifyLoadedProviders();
        triggerOnCurrentClockChanged();
    }

    public final void triggerOnCurrentClockChanged() {
        if (this.isClockChanged.compareAndSet(false, true)) {
            String str = this.TAG;
            ClockSettings clockSettings = this.settings;
            Log.d(str, "triggerOnCurrentClockChanged: settings: " + clockSettings + ", clockId: " + (clockSettings != null ? clockSettings.getClockId() : null));
            BuildersKt.launch$default(this.scope, this.mainDispatcher, null, new C16011(null), 2);
        }
    }

    public final void unregisterClockChangeListener(ClockChangeListener clockChangeListener) {
        this.f107assert.getClass();
        Assert.isMainThread();
        this.clockChangeListeners.remove(clockChangeListener);
    }

    public final void verifyLoadedProviders() {
        if (this.isQueued.compareAndSet(false, true)) {
            BuildersKt.launch$default(this.scope, this.bgDispatcher, null, new C16021(null), 2);
        } else {
            Logger.v$default(this.logger, "verifyLoadedProviders: shouldSchedule=false", null, 2, null);
        }
    }

    public final ClockController createClock(Context context, ClockSettings clockSettings) {
        ClockProvider provider;
        ClockInfo clockInfo = this.availableClocks.get(clockSettings.getClockId());
        if (clockInfo == null || (provider = clockInfo.getProvider()) == null) {
            return null;
        }
        return provider.createClock(context, clockSettings);
    }
}
