package com.android.systemui.statusbar.pipeline.mobile.ui;

import android.view.View;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.LocationBasedMobileViewModel;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.LocationBasedMobileViewModelKairos;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MobileViewLogger implements Dumpable {
    public static final Companion Companion = new Companion();
    private final LogBuffer buffer;
    private final Map<String, Boolean> collectionStatuses;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final String getIdForLogging(Object obj) {
            return Integer.toHexString(System.identityHashCode(obj));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.MobileViewLogger$dump$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 implements BiConsumer {
        public /* synthetic */ PrintWriter $pw;

        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            this.$pw.println("viewId=" + ((String) obj) + ", isCollecting=" + ((Boolean) obj2));
        }
    }

    public MobileViewLogger(LogBuffer logBuffer, DumpManager dumpManager) {
        this.buffer = logBuffer;
        dumpManager.registerNormalDumpable(this);
        this.collectionStatuses = new LinkedHashMap();
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("Collection statuses per view:---");
        Map<String, Boolean> map = this.collectionStatuses;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$pw = printWriter;
        VarHandle.storeStoreFence();
        map.forEach(anonymousClass1);
    }

    public final void logCollectionStarted(View view, LocationBasedMobileViewModel locationBasedMobileViewModel) {
        Map<String, Boolean> map = this.collectionStatuses;
        Companion companion = Companion;
        map.put(companion.getIdForLogging(view), Boolean.TRUE);
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        MobileViewLogger$$ExternalSyntheticLambda0 mobileViewLogger$$ExternalSyntheticLambda0 = new MobileViewLogger$$ExternalSyntheticLambda0(5);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MobileViewLogger", logLevel, mobileViewLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(companion.getIdForLogging(view));
        logMessageObtain.setStr2(companion.getIdForLogging(locationBasedMobileViewModel));
        logMessageObtain.setStr3(locationBasedMobileViewModel.getLocation().name());
        logBuffer.commit(logMessageObtain);
    }

    public final void logCollectionStopped(View view, LocationBasedMobileViewModel locationBasedMobileViewModel) {
        Map<String, Boolean> map = this.collectionStatuses;
        Companion companion = Companion;
        map.put(companion.getIdForLogging(view), Boolean.FALSE);
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        MobileViewLogger$$ExternalSyntheticLambda0 mobileViewLogger$$ExternalSyntheticLambda0 = new MobileViewLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MobileViewLogger", logLevel, mobileViewLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(companion.getIdForLogging(view));
        logMessageObtain.setStr2(companion.getIdForLogging(locationBasedMobileViewModel));
        logMessageObtain.setStr3(locationBasedMobileViewModel.getLocation().name());
        logBuffer.commit(logMessageObtain);
    }

    public final void logNewViewBinding(View view, Object obj, String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        MobileViewLogger$$ExternalSyntheticLambda0 mobileViewLogger$$ExternalSyntheticLambda0 = new MobileViewLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MobileViewLogger", logLevel, mobileViewLogger$$ExternalSyntheticLambda0, null);
        Companion companion = Companion;
        logMessageObtain.setStr1(companion.getIdForLogging(view));
        logMessageObtain.setStr2(companion.getIdForLogging(obj));
        logMessageObtain.setStr3(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logUiAdapterSubIdsSentToIconController(List<Integer> list, boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        MobileViewLogger$$ExternalSyntheticLambda0 mobileViewLogger$$ExternalSyntheticLambda0 = new MobileViewLogger$$ExternalSyntheticLambda0(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MobileViewLogger", logLevel, mobileViewLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(list.toString());
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logNewViewBinding(View view, LocationBasedMobileViewModel locationBasedMobileViewModel) {
        logNewViewBinding(view, locationBasedMobileViewModel, locationBasedMobileViewModel.getLocation().name());
    }

    public final void logCollectionStarted(View view, LocationBasedMobileViewModelKairos locationBasedMobileViewModelKairos) {
        Map<String, Boolean> map = this.collectionStatuses;
        Companion companion = Companion;
        map.put(companion.getIdForLogging(view), Boolean.TRUE);
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        MobileViewLogger$$ExternalSyntheticLambda0 mobileViewLogger$$ExternalSyntheticLambda0 = new MobileViewLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MobileViewLogger", logLevel, mobileViewLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(companion.getIdForLogging(view));
        logMessageObtain.setStr2(companion.getIdForLogging(locationBasedMobileViewModelKairos));
        logMessageObtain.setStr3(locationBasedMobileViewModelKairos.getLocation().name());
        logBuffer.commit(logMessageObtain);
    }

    public final void logCollectionStopped(View view, LocationBasedMobileViewModelKairos locationBasedMobileViewModelKairos) {
        Map<String, Boolean> map = this.collectionStatuses;
        Companion companion = Companion;
        map.put(companion.getIdForLogging(view), Boolean.FALSE);
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        MobileViewLogger$$ExternalSyntheticLambda0 mobileViewLogger$$ExternalSyntheticLambda0 = new MobileViewLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MobileViewLogger", logLevel, mobileViewLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(companion.getIdForLogging(view));
        logMessageObtain.setStr2(companion.getIdForLogging(locationBasedMobileViewModelKairos));
        logMessageObtain.setStr3(locationBasedMobileViewModelKairos.getLocation().name());
        logBuffer.commit(logMessageObtain);
    }
}
