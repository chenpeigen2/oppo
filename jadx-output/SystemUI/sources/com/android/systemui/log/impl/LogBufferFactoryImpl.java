package com.android.systemui.log.impl;

import android.app.ActivityManager;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogBufferFactory;
import com.android.systemui.log.LogBufferHelper;
import com.android.systemui.log.LogcatEchoTracker;
import com.android.systemui.log.echo.LogcatEchoTrackerAlways;
import com.oplusos.systemui.common.feature.FeatureOption;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LogBufferFactoryImpl implements LogBufferFactory {
    private final DumpManager dumpManager;
    private final ConcurrentHashMap<String, LogBuffer> existingBuffers = new ConcurrentHashMap<>();
    private final LogcatEchoTracker logcatEchoTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.log.impl.LogBufferFactoryImpl$getOrCreate$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements Function {
        public /* synthetic */ boolean $alwaysLogToLogcat;
        public /* synthetic */ int $maxSize;
        public /* synthetic */ String $name;
        public /* synthetic */ boolean $systrace;
        public /* synthetic */ String $systraceTrackName;
        public /* synthetic */ LogBufferFactoryImpl this$0;

        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return this.this$0.create(this.$name, this.$maxSize, this.$systrace, this.$alwaysLogToLogcat, this.$systraceTrackName);
        }
    }

    public LogBufferFactoryImpl(DumpManager dumpManager, LogcatEchoTracker logcatEchoTracker) {
        this.dumpManager = dumpManager;
        this.logcatEchoTracker = logcatEchoTracker;
    }

    @Override // com.android.systemui.log.LogBufferFactory
    public LogBuffer create(String str, int i, boolean z, boolean z2, String str2) {
        LogcatEchoTracker logcatEchoTracker = z2 ? LogcatEchoTrackerAlways.INSTANCE : this.logcatEchoTracker;
        LogBufferHelper.Companion.getClass();
        if (ActivityManager.isLowRamDeviceStatic() || FeatureOption.isOplusConfigGo()) {
            i = Math.min(i, 20);
        }
        LogBuffer logBuffer = new LogBuffer(str, i, logcatEchoTracker, z, str2);
        this.dumpManager.registerBuffer(str, logBuffer);
        return logBuffer;
    }

    @Override // com.android.systemui.log.LogBufferFactory
    public LogBuffer getOrCreate(String str, int i, boolean z, boolean z2, String str2) {
        ConcurrentHashMap<String, LogBuffer> concurrentHashMap = this.existingBuffers;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$name = str;
        anonymousClass1.$maxSize = i;
        anonymousClass1.$systrace = z;
        anonymousClass1.$alwaysLogToLogcat = z2;
        anonymousClass1.$systraceTrackName = str2;
        VarHandle.storeStoreFence();
        return concurrentHashMap.computeIfAbsent(str, anonymousClass1);
    }
}
