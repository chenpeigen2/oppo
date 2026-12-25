package com.oplus.systemui.keyguard.gaia;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.util.StatsEvent;
import androidx.media3.session.MediaControllerImplLegacy$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.utils.OplusKeyguardGaiaManagerEx;
import com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0;
import com.oplus.android.internal.util.OplusFrameworkStatsLog;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardGaiaManagerExImpl extends OplusKeyguardGaiaManagerEx {
    public static final Companion Companion = new Companion();
    private static final String DEFAULT_EMPTY_STRING = "";
    private static final String DEFAULT_PACKAGE_NAME = "com.android.systemui";
    private static final String LOG_TAG = "20082003";
    private static final String PROP_RO_BUILD_VERSION_OTA = "ro.build.version.ota";
    private static String globalOtaVersion = "";
    public static long versionCode = -1;
    private static String versionName = "";
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class KeyguardCommonEventData {
        private final String logTag = OplusKeyguardGaiaManagerExImpl.LOG_TAG;
        private String eventId = "";
        public long faultTimeStampMs = -1;
        private String androidVersion = String.valueOf(Build.VERSION.SDK_INT);
        private String otaVersion = OplusKeyguardGaiaManagerExImpl.globalOtaVersion;
        private String packageName = "";
        public long versionCode = -1;
        private String versionName = "";
        public int uid = Process.myUid();
        public int pid = Process.myPid();
        public long eventTimeMsTook = -1;
        public long eventTimeStampMsEnd = -1;

        public final void fillInStatsEventBuilder(StatsEvent.Builder builder) {
            builder.writeInt(20082);
            builder.writeString(this.logTag);
            builder.writeString(this.eventId);
            builder.writeLong(this.faultTimeStampMs);
            builder.writeString(this.androidVersion);
            builder.writeString(this.otaVersion);
            builder.writeString(this.packageName);
            builder.writeLong(this.versionCode);
            builder.writeString(this.versionName);
            builder.writeInt(this.uid);
            builder.writeInt(this.pid);
            builder.writeLong(this.eventTimeMsTook);
            builder.writeLong(this.eventTimeStampMsEnd);
        }

        public final String getAndroidVersion() {
            return this.androidVersion;
        }

        public final int getAppId() {
            return 20082;
        }

        public final String getEventId() {
            return this.eventId;
        }

        public final long getEventTimeMsTook() {
            return this.eventTimeMsTook;
        }

        public final long getEventTimeStampMsEnd() {
            return this.eventTimeStampMsEnd;
        }

        public final long getFaultTimeStampMs() {
            return this.faultTimeStampMs;
        }

        public final String getLogTag() {
            return this.logTag;
        }

        public final String getOtaVersion() {
            return this.otaVersion;
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final int getPid() {
            return this.pid;
        }

        public final int getUid() {
            return this.uid;
        }

        public final long getVersionCode() {
            return this.versionCode;
        }

        public final String getVersionName() {
            return this.versionName;
        }

        public final void setAndroidVersion(String str) {
            this.androidVersion = str;
        }

        public final void setEventId(String str) {
            this.eventId = str;
        }

        public final void setEventTimeMsTook(long j) {
            this.eventTimeMsTook = j;
        }

        public final void setEventTimeStampMsEnd(long j) {
            this.eventTimeStampMsEnd = j;
        }

        public final void setFaultTimeStampMs(long j) {
            this.faultTimeStampMs = j;
        }

        public final void setOtaVersion(String str) {
            this.otaVersion = str;
        }

        public final void setPackageName(String str) {
            this.packageName = str;
        }

        public final void setPid(int i) {
            this.pid = i;
        }

        public final void setUid(int i) {
            this.uid = i;
        }

        public final void setVersionCode(long j) {
            this.versionCode = j;
        }

        public final void setVersionName(String str) {
            this.versionName = str;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class KeyguardGaiaEvent {
        private Handler handler;
        public boolean init = true;
        public int code = -1;
        private final KeyguardCommonEventData data = new KeyguardCommonEventData();

        public final int getCode() {
            return this.code;
        }

        public final KeyguardCommonEventData getData() {
            return this.data;
        }

        public final Handler getHandler() {
            return this.handler;
        }

        public final boolean getInit() {
            return this.init;
        }

        public final void sendToGaiaIfNeeded() {
            Object objM10817constructorimpl;
            if (this.init) {
                try {
                    OplusFrameworkStatsLog.write(this.code, this.data.getAppId(), this.data.getLogTag(), this.data.getEventId(), this.data.getFaultTimeStampMs(), this.data.getAndroidVersion(), this.data.getOtaVersion(), this.data.getPackageName(), this.data.getVersionCode(), this.data.getVersionName(), this.data.getUid(), this.data.getPid(), this.data.getEventTimeMsTook(), this.data.getEventTimeStampMsEnd());
                    KgdLogUtil.i(OplusKeyguardGaiaManagerEx.TAG, "sendToGaiaIfNeeded(" + this.code + ", " + this.data.getEventId() + ") finished");
                    objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                if (thM10818exceptionOrNullimpl != null) {
                    int i = this.code;
                    String eventId = this.data.getEventId();
                    String message = thM10818exceptionOrNullimpl.getMessage();
                    StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(i, "sendToGaiaIfNeeded(", ", ", eventId, ") exception: ");
                    sbM.append(message);
                    KgdLogUtil.e(OplusKeyguardGaiaManagerEx.TAG, sbM.toString());
                }
            }
        }

        public final void setCode(int i) {
            this.code = i;
        }

        public final void setHandler(Handler handler) {
            this.handler = handler;
        }

        public final void setInit(boolean z) {
            this.init = z;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class KeyguardInvisibleEvent {
        public boolean init = true;
        public int code = -1;
        private final KeyguardInvisibleEventData data = new KeyguardInvisibleEventData();

        public final int getCode() {
            return this.code;
        }

        public final KeyguardInvisibleEventData getData() {
            return this.data;
        }

        public final boolean getInit() {
            return this.init;
        }

        public final void sendToGaiaIfNeeded() {
            Object objM10817constructorimpl;
            if (this.init) {
                try {
                    OplusFrameworkStatsLog.write(this.code, this.data.getAppId(), this.data.getLogTag(), this.data.getEventId(), this.data.getFaultTimeStampMs(), this.data.getAndroidVersion(), this.data.getOtaVersion(), this.data.getPackageName(), this.data.getVersionCode(), this.data.getVersionName(), this.data.getUid(), this.data.getPid(), this.data.getStatus());
                    KgdLogUtil.i(OplusKeyguardGaiaManagerEx.TAG, "sendToGaiaIfNeeded(" + this.code + ", " + this.data.getEventId() + ") finished");
                    objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                if (thM10818exceptionOrNullimpl != null) {
                    int i = this.code;
                    String eventId = this.data.getEventId();
                    String message = thM10818exceptionOrNullimpl.getMessage();
                    StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(i, "sendToGaiaIfNeeded(", ", ", eventId, ") exception: ");
                    sbM.append(message);
                    KgdLogUtil.e(OplusKeyguardGaiaManagerEx.TAG, sbM.toString());
                }
            }
        }

        public final void setCode(int i) {
            this.code = i;
        }

        public final void setInit(boolean z) {
            this.init = z;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class KeyguardInvisibleEventData {
        private final String logTag = OplusKeyguardGaiaManagerExImpl.LOG_TAG;
        private String eventId = "";
        public long faultTimeStampMs = -1;
        private String androidVersion = String.valueOf(Build.VERSION.SDK_INT);
        private String otaVersion = OplusKeyguardGaiaManagerExImpl.globalOtaVersion;
        private String packageName = "";
        public long versionCode = -1;
        private String versionName = "";
        public int uid = Process.myUid();
        public int pid = Process.myPid();
        public int status = -999;

        public final void fillInStatsEventBuilder(StatsEvent.Builder builder) {
            builder.writeInt(20082);
            builder.writeString(this.logTag);
            builder.writeString(this.eventId);
            builder.writeLong(this.faultTimeStampMs);
            builder.writeString(this.androidVersion);
            builder.writeString(this.otaVersion);
            builder.writeString(this.packageName);
            builder.writeLong(this.versionCode);
            builder.writeString(this.versionName);
            builder.writeInt(this.uid);
            builder.writeInt(this.pid);
            builder.writeInt(this.status);
        }

        public final String getAndroidVersion() {
            return this.androidVersion;
        }

        public final int getAppId() {
            return 20082;
        }

        public final String getEventId() {
            return this.eventId;
        }

        public final long getFaultTimeStampMs() {
            return this.faultTimeStampMs;
        }

        public final String getLogTag() {
            return this.logTag;
        }

        public final String getOtaVersion() {
            return this.otaVersion;
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final int getPid() {
            return this.pid;
        }

        public final int getStatus() {
            return this.status;
        }

        public final int getUid() {
            return this.uid;
        }

        public final long getVersionCode() {
            return this.versionCode;
        }

        public final String getVersionName() {
            return this.versionName;
        }

        public final void setAndroidVersion(String str) {
            this.androidVersion = str;
        }

        public final void setEventId(String str) {
            this.eventId = str;
        }

        public final void setFaultTimeStampMs(long j) {
            this.faultTimeStampMs = j;
        }

        public final void setOtaVersion(String str) {
            this.otaVersion = str;
        }

        public final void setPackageName(String str) {
            this.packageName = str;
        }

        public final void setPid(int i) {
            this.pid = i;
        }

        public final void setStatus(int i) {
            this.status = i;
        }

        public final void setUid(int i) {
            this.uid = i;
        }

        public final void setVersionCode(long j) {
            this.versionCode = j;
        }

        public final void setVersionName(String str) {
            this.versionName = str;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.gaia.OplusKeyguardGaiaManagerExImpl$onEvent$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ KeyguardGaiaEvent $event;
        public /* synthetic */ int $eventId;
        public /* synthetic */ long $start;
        public /* synthetic */ OplusKeyguardGaiaManagerExImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.$event.getData().setFaultTimeStampMs(System.currentTimeMillis());
            long jUptimeMillis = SystemClock.uptimeMillis() - this.$start;
            if (jUptimeMillis > 6000) {
                int i = this.$eventId;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "OplusKeyguardGaiaManager-->".concat("onEvent(" + i + ") doing, block gap = " + jUptimeMillis));
                }
                this.$event.getData().setEventTimeMsTook(jUptimeMillis);
                this.$event.getData().setEventTimeStampMsEnd(System.currentTimeMillis());
                KeyguardGaiaEvent keyguardGaiaEvent = this.$event;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "OplusKeyguardGaiaManager-->".concat(MediaControllerImplLegacy$$ExternalSyntheticOutline0.m(keyguardGaiaEvent.getCode(), "reportGaiaEvent(", ", ", keyguardGaiaEvent.getData().getEventId(), ") start")));
                }
                Handler workHandler = KeyguardThreadUtil.Companion.getWorkHandler();
                OplusKeyguardGaiaManagerExImpl$reportGaiaEvent$2 oplusKeyguardGaiaManagerExImpl$reportGaiaEvent$2 = new OplusKeyguardGaiaManagerExImpl$reportGaiaEvent$2(0);
                oplusKeyguardGaiaManagerExImpl$reportGaiaEvent$2.$event = keyguardGaiaEvent;
                VarHandle.storeStoreFence();
                workHandler.post(oplusKeyguardGaiaManagerExImpl$reportGaiaEvent$2);
            }
            Trace.traceBegin(8L, this.$event.getData().getEventId() + "_end");
            Trace.traceEnd(8L);
        }
    }

    public OplusKeyguardGaiaManagerExImpl(Context context) throws PackageManager.NameNotFoundException {
        this.context = context;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardGaiaManager-->OplusKeyguardGaiaManager init");
        }
        PackageManager packageManager = context.getPackageManager();
        PackageInfo packageInfo = null;
        if (packageManager != null) {
            try {
                packageInfo = packageManager.getPackageInfo("com.android.systemui", 0);
            } catch (PackageManager.NameNotFoundException e) {
                OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("init->NameNotFoundException: ", e.getMessage(), OplusKeyguardGaiaManagerEx.TAG);
            }
        }
        if (packageInfo != null) {
            versionCode = packageInfo.getLongVersionCode();
            String str = packageInfo.versionName;
            if (str != null) {
                versionName = str;
            }
        }
    }

    public static void onEvent(int i, int i2) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0.m(i, "onEvent(", ") start", "OplusKeyguardGaiaManager-->", "SystemUi--Keyguard");
        }
        KeyguardInvisibleEvent keyguardInvisibleEvent = new KeyguardInvisibleEvent();
        switch (i) {
            case 101312:
                keyguardInvisibleEvent.setCode(101312);
                keyguardInvisibleEvent.getData().setEventId(OplusKeyguardGaiaManagerEx.DCS_EVENT_ID_KEYGUARD_WINDOW);
                break;
            case 101313:
                keyguardInvisibleEvent.setCode(101313);
                keyguardInvisibleEvent.getData().setEventId(OplusKeyguardGaiaManagerEx.DCS_EVENT_ID_KEYGUARD_SURFACE);
                break;
            case 101314:
                keyguardInvisibleEvent.setCode(101314);
                keyguardInvisibleEvent.getData().setEventId(OplusKeyguardGaiaManagerEx.DCS_EVENT_ID_KEYGUARD_AODMODE);
                break;
            default:
                keyguardInvisibleEvent.setInit(false);
                break;
        }
        if (keyguardInvisibleEvent.getInit()) {
            keyguardInvisibleEvent.setCode(i);
            keyguardInvisibleEvent.getData().setFaultTimeStampMs(System.currentTimeMillis());
            keyguardInvisibleEvent.getData().setPackageName("com.android.systemui");
            keyguardInvisibleEvent.getData().setVersionCode(versionCode);
            keyguardInvisibleEvent.getData().setVersionName(versionName);
            keyguardInvisibleEvent.getData().setStatus(i2);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusKeyguardGaiaManager-->".concat(MediaControllerImplLegacy$$ExternalSyntheticOutline0.m(keyguardInvisibleEvent.getCode(), "reportInvisibleEvent(", ", ", keyguardInvisibleEvent.getData().getEventId(), ") start")));
            }
            Handler workHandler = KeyguardThreadUtil.Companion.getWorkHandler();
            OplusKeyguardGaiaManagerExImpl$reportGaiaEvent$2 oplusKeyguardGaiaManagerExImpl$reportGaiaEvent$2 = new OplusKeyguardGaiaManagerExImpl$reportGaiaEvent$2(1);
            oplusKeyguardGaiaManagerExImpl$reportGaiaEvent$2.$event = keyguardInvisibleEvent;
            VarHandle.storeStoreFence();
            workHandler.post(oplusKeyguardGaiaManagerExImpl$reportGaiaEvent$2);
        }
    }

    @Override // com.android.keyguard.utils.OplusKeyguardGaiaManagerEx
    public void onEvent(int i, Handler handler) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0.m(i, "onEvent(", ") start", "OplusKeyguardGaiaManager-->", "SystemUi--Keyguard");
        }
        KeyguardGaiaEvent keyguardGaiaEvent = new KeyguardGaiaEvent();
        switch (i) {
            case 101316:
                keyguardGaiaEvent.setCode(101316);
                keyguardGaiaEvent.setHandler(handler);
                keyguardGaiaEvent.getData().setEventId(OplusKeyguardGaiaManagerEx.DCS_EVENT_ID_KEYGUARD_UITIMEOUT_AFTER_SCREEN_ON);
                break;
            case 101317:
                keyguardGaiaEvent.setCode(101317);
                keyguardGaiaEvent.setHandler(handler);
                keyguardGaiaEvent.getData().setEventId(OplusKeyguardGaiaManagerEx.DCS_EVENT_ID_KEYGUARD_HUNG_AFTER_UNLOCK);
                break;
            default:
                keyguardGaiaEvent.setInit(false);
                break;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (keyguardGaiaEvent.getInit()) {
            keyguardGaiaEvent.getData().setPackageName("com.android.systemui");
            keyguardGaiaEvent.getData().setVersionCode(versionCode);
            keyguardGaiaEvent.getData().setVersionName(versionName);
            Trace.traceBegin(8L, keyguardGaiaEvent.getData().getEventId() + "_begin");
            Trace.traceEnd(8L);
            if (handler != null) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$event = keyguardGaiaEvent;
                anonymousClass2.$start = jUptimeMillis;
                anonymousClass2.$eventId = i;
                VarHandle.storeStoreFence();
                handler.postDelayed(anonymousClass2, 200L);
            }
        }
    }
}
