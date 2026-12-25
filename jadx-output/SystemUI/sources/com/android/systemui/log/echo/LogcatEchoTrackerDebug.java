package com.android.systemui.log.echo;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.log.LogcatEchoTracker;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.android.systemui.util.settings.GlobalSettings;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LogcatEchoTrackerDebug implements LogcatEchoTracker {
    private final CoroutineScope applicationScope;
    private volatile Map<String, ? extends LogLevel> bufferOverrides;
    private final CommandRegistry commandRegistry;
    private final GlobalSettings globalSettings;
    private final CoroutineDispatcher sequentialBgDispatcher;
    private final LogcatEchoSettingFormat settingFormat;
    private volatile Map<String, ? extends LogLevel> tagOverrides;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.log.echo.LogcatEchoTrackerDebug$clearAllOverrides$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return LogcatEchoTrackerDebug.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            LogcatEchoTrackerDebug.this.bufferOverrides = MapsKt__MapsKt.emptyMap();
            LogcatEchoTrackerDebug.this.tagOverrides = MapsKt__MapsKt.emptyMap();
            LogcatEchoTrackerDebug.this.globalSettings.putString("systemui/logbuffer_echo_overrides", LogcatEchoTrackerDebug.this.settingFormat.stringifyOverrides(LogcatEchoTrackerDebug.this.listEchoOverrides()));
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.log.echo.LogcatEchoTrackerDebug$setEchoLevel$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14351 extends SuspendLambda implements Function2 {
        final /* synthetic */ LogLevel $level;
        final /* synthetic */ String $name;
        final /* synthetic */ EchoOverrideType $type;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14351(EchoOverrideType echoOverrideType, LogLevel logLevel, String str, Continuation continuation) {
            super(2, continuation);
            this.$type = echoOverrideType;
            this.$level = logLevel;
            this.$name = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return LogcatEchoTrackerDebug.this.new C14351(this.$type, this.$level, this.$name, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C14351) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Map map;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Map mutableMap = MapsKt__MapsKt.toMutableMap(LogcatEchoTrackerDebug.this.bufferOverrides);
            Map mutableMap2 = MapsKt__MapsKt.toMutableMap(LogcatEchoTrackerDebug.this.tagOverrides);
            int iOrdinal = this.$type.ordinal();
            if (iOrdinal == 0) {
                map = mutableMap;
            } else {
                if (iOrdinal != 1) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                map = mutableMap2;
            }
            LogLevel logLevel = this.$level;
            String str = this.$name;
            if (logLevel != null) {
                map.put(str, logLevel);
            } else {
                map.remove(str);
            }
            LogcatEchoTrackerDebug.this.bufferOverrides = mutableMap;
            LogcatEchoTrackerDebug.this.tagOverrides = mutableMap2;
            LogcatEchoTrackerDebug.this.globalSettings.putString("systemui/logbuffer_echo_overrides", LogcatEchoTrackerDebug.this.settingFormat.stringifyOverrides(LogcatEchoTrackerDebug.this.listEchoOverrides()));
            return Unit.INSTANCE;
        }
    }

    public LogcatEchoTrackerDebug(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, GlobalSettings globalSettings, CommandRegistry commandRegistry) {
        this.applicationScope = coroutineScope;
        this.globalSettings = globalSettings;
        this.commandRegistry = commandRegistry;
        CoroutineDispatcher.Key key = CoroutineDispatcher.Key;
        this.sequentialBgDispatcher = coroutineDispatcher.limitedParallelism(1, null);
        this.bufferOverrides = MapsKt__MapsKt.emptyMap();
        this.tagOverrides = MapsKt__MapsKt.emptyMap();
        this.settingFormat = new LogcatEchoSettingFormat();
    }

    public final void clearAllOverrides() {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, this.sequentialBgDispatcher, null, new AnonymousClass1(null), 5);
    }

    @Override // com.android.systemui.log.LogcatEchoTracker
    public boolean isBufferLoggable(String str, LogLevel logLevel) {
        LogLevel logLevel2 = this.bufferOverrides.get(str);
        if (logLevel2 == null) {
            logLevel2 = LogcatEchoTrackerDebugKt.DEFAULT_LOG_LEVEL;
        }
        return logLevel.compareTo(logLevel2) >= 0;
    }

    @Override // com.android.systemui.log.LogcatEchoTracker
    public boolean isTagLoggable(String str, LogLevel logLevel) {
        LogLevel logLevel2 = this.tagOverrides.get(str);
        if (logLevel2 == null) {
            logLevel2 = LogcatEchoTrackerDebugKt.DEFAULT_LOG_LEVEL;
        }
        return logLevel.compareTo(logLevel2) >= 0;
    }

    public final List<LogcatEchoOverride> listEchoOverrides() {
        ArrayList arrayList = new ArrayList();
        Map<String, ? extends LogLevel> map = this.bufferOverrides;
        Map<String, ? extends LogLevel> map2 = this.tagOverrides;
        for (Map.Entry<String, ? extends LogLevel> entry : map.entrySet()) {
            arrayList.add(new LogcatEchoOverride(EchoOverrideType.BUFFER, entry.getKey(), entry.getValue()));
        }
        for (Map.Entry<String, ? extends LogLevel> entry2 : map2.entrySet()) {
            arrayList.add(new LogcatEchoOverride(EchoOverrideType.TAG, entry2.getKey(), entry2.getValue()));
        }
        return arrayList;
    }

    public final void setEchoLevel(EchoOverrideType echoOverrideType, String str, LogLevel logLevel) {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, this.sequentialBgDispatcher, null, new C14351(echoOverrideType, logLevel, str, null), 5);
    }

    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, this.sequentialBgDispatcher, null, new LogcatEchoTrackerDebug$loadEchoOverrides$1(this, null), 5);
        CommandRegistry commandRegistry = this.commandRegistry;
        LogcatEchoTrackerDebug$$ExternalSyntheticLambda0 logcatEchoTrackerDebug$$ExternalSyntheticLambda0 = new LogcatEchoTrackerDebug$$ExternalSyntheticLambda0();
        logcatEchoTrackerDebug$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        commandRegistry.registerCommand(LogcatEchoTrackerCommand.ECHO_TRACKER_COMMAND_NAME, logcatEchoTrackerDebug$$ExternalSyntheticLambda0);
    }
}
