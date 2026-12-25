package com.oplus.systemui.common.appsettings;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.recordissue.IssueRecordingState;
import com.oplus.providers.AppSettings;
import com.oplus.systemui.common.appsettings.OplusAbstractAppSettingsHandler;
import com.oplusos.systemui.common.observer.ObserverDispatcher;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class OplusAbstractAppSettingsHandler {
    private final String appSettingsKey;
    private final Executor bgExecutor;
    private final OplusAbstractAppSettingsHandler$contentObserver$1 contentObserver;
    private final Context context;
    private final Handler mainHandler;
    public boolean started;
    private final String subTag;
    private final String tag;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.common.appsettings.OplusAbstractAppSettingsHandler$start$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusAbstractAppSettingsHandler this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.common.appsettings.OplusAbstractAppSettingsHandler$start$1$1, reason: invalid class name and collision with other inner class name */
        public final class C07051 implements LogUtil.IDebug {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ Object $rawValue;
            public /* synthetic */ OplusAbstractAppSettingsHandler this$0;

            public /* synthetic */ C07051(int i) {
                this.$r8$classId = i;
            }

            @Override // com.oplusos.systemui.common.util.LogUtil.IDebug
            public final String debugInfo() {
                switch (this.$r8$classId) {
                    case 0:
                        return CursorUtil$$ExternalSyntheticOutline0.m("start key=", this.this$0.appSettingsKey, " value=", (String) this.$rawValue);
                    case 1:
                        return CursorUtil$$ExternalSyntheticOutline0.m("onChange key=", this.this$0.appSettingsKey, " value=", (String) this.$rawValue);
                    default:
                        return CursorUtil$$ExternalSyntheticOutline0.m("readAppSettingsValue denied key=", this.this$0.appSettingsKey, IssueRecordingState.TAG_TITLE_DELIMITER, ((SecurityException) this.$rawValue).getMessage());
                }
            }
        }

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    String appSettingsValue = this.this$0.readAppSettingsValue();
                    String tag = this.this$0.getTag();
                    String subTag = this.this$0.getSubTag();
                    OplusAbstractAppSettingsHandler oplusAbstractAppSettingsHandler = this.this$0;
                    C07051 c07051 = new C07051(0);
                    c07051.this$0 = oplusAbstractAppSettingsHandler;
                    c07051.$rawValue = appSettingsValue;
                    VarHandle.storeStoreFence();
                    LogUtil.i$default(tag, subTag, null, c07051, 4);
                    this.this$0.onAppSettingsValueChanged(appSettingsValue);
                    break;
                default:
                    String appSettingsValue2 = this.this$0.readAppSettingsValue();
                    String tag2 = this.this$0.getTag();
                    String subTag2 = this.this$0.getSubTag();
                    OplusAbstractAppSettingsHandler oplusAbstractAppSettingsHandler2 = this.this$0;
                    C07051 c070512 = new C07051(1);
                    c070512.this$0 = oplusAbstractAppSettingsHandler2;
                    c070512.$rawValue = appSettingsValue2;
                    VarHandle.storeStoreFence();
                    LogUtil.i$default(tag2, subTag2, null, c070512, 4);
                    this.this$0.onAppSettingsValueChanged(appSettingsValue2);
                    break;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.oplus.systemui.common.appsettings.OplusAbstractAppSettingsHandler$contentObserver$1] */
    public OplusAbstractAppSettingsHandler(Context context, String str, String str2, String str3, final Handler handler, Executor executor) {
        this.context = context;
        this.appSettingsKey = str;
        this.tag = str2;
        this.subTag = str3;
        this.mainHandler = handler;
        this.bgExecutor = executor;
        this.contentObserver = new ContentObserver(handler) { // from class: com.oplus.systemui.common.appsettings.OplusAbstractAppSettingsHandler$contentObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                OplusAbstractAppSettingsHandler oplusAbstractAppSettingsHandler = this.this$0;
                if (oplusAbstractAppSettingsHandler.started) {
                    Executor executor2 = oplusAbstractAppSettingsHandler.bgExecutor;
                    OplusAbstractAppSettingsHandler oplusAbstractAppSettingsHandler2 = this.this$0;
                    OplusAbstractAppSettingsHandler.AnonymousClass1 anonymousClass1 = new OplusAbstractAppSettingsHandler.AnonymousClass1(1);
                    anonymousClass1.this$0 = oplusAbstractAppSettingsHandler2;
                    VarHandle.storeStoreFence();
                    executor2.execute(anonymousClass1);
                }
            }
        };
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getSubTag() {
        return this.subTag;
    }

    public final String getTag() {
        return this.tag;
    }

    public abstract void onAppSettingsValueChanged(String str);

    public void onStart() {
    }

    public final String readAppSettingsValue() {
        try {
            String stringForUser = AppSettings.Nonpersist.sNameValueCache.getStringForUser(this.context.getContentResolver(), this.appSettingsKey, KeyguardUpdateMonitor.getCurrentUser());
            return stringForUser == null ? "" : stringForUser;
        } catch (SecurityException e) {
            String str = this.tag;
            String str2 = this.subTag;
            AnonymousClass1.C07051 c07051 = new AnonymousClass1.C07051(2);
            c07051.this$0 = this;
            c07051.$rawValue = e;
            VarHandle.storeStoreFence();
            LogUtil.e$default(str, str2, null, c07051, 4);
            return "";
        }
    }

    public final void start() {
        if (this.started) {
            return;
        }
        this.started = true;
        ObserverDispatcher.getInstance().registerObserver(Uri.withAppendedPath(AppSettings.Nonpersist.CONTENT_URI, this.appSettingsKey), this.contentObserver, -1);
        onStart();
        Executor executor = this.bgExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }
}
