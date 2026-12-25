package com.android.systemui.statusbar.notification.row;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.Trace;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.util.settings.SecureSettings;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class NotificationSettingsController implements Dumpable {
    public final Handler mBackgroundHandler;
    public final AnonymousClass1 mContentObserver;
    public final UserTracker.Callback mCurrentUserTrackerCallback;
    public final HashMap mListeners = new HashMap();
    public final Handler mMainHandler;
    public final SecureSettings mSecureSettings;
    public final UserTracker mUserTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Listener {
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [com.android.systemui.statusbar.notification.row.NotificationSettingsController$1] */
    public NotificationSettingsController(UserTracker userTracker, Handler handler, Handler handler2, SecureSettings secureSettings, DumpManager dumpManager) {
        this.mUserTracker = userTracker;
        this.mMainHandler = handler;
        this.mBackgroundHandler = handler2;
        this.mSecureSettings = secureSettings;
        this.mContentObserver = new ContentObserver(handler2) { // from class: com.android.systemui.statusbar.notification.row.NotificationSettingsController.1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Uri uri) {
                Trace.traceBegin(4096L, "NotificationSettingsController.ContentObserver.onChange");
                super.onChange(z, uri);
                synchronized (NotificationSettingsController.this.mListeners) {
                    try {
                        if (NotificationSettingsController.this.mListeners.containsKey(uri)) {
                            int userId = NotificationSettingsController.this.mUserTracker.getUserId();
                            String stringForUser = NotificationSettingsController.this.mSecureSettings.getStringForUser(uri == null ? null : uri.getLastPathSegment(), userId);
                            ArrayList arrayList = (ArrayList) NotificationSettingsController.this.mListeners.get(uri);
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj = arrayList.get(i);
                                i++;
                                Handler handler3 = NotificationSettingsController.this.mMainHandler;
                                NotificationSettingsController$$ExternalSyntheticLambda3 notificationSettingsController$$ExternalSyntheticLambda3 = new NotificationSettingsController$$ExternalSyntheticLambda3(1);
                                notificationSettingsController$$ExternalSyntheticLambda3.f$0 = (Listener) obj;
                                notificationSettingsController$$ExternalSyntheticLambda3.f$1 = uri;
                                notificationSettingsController$$ExternalSyntheticLambda3.f$2 = userId;
                                notificationSettingsController$$ExternalSyntheticLambda3.f$3 = stringForUser;
                                VarHandle.storeStoreFence();
                                handler3.post(notificationSettingsController$$ExternalSyntheticLambda3);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Trace.traceEnd(4096L);
            }
        };
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCurrentUserTrackerCallback = anonymousClass2;
        userTracker.addCallback(anonymousClass2, new HandlerExecutor(handler2));
        dumpManager.registerNormalDumpable("NotificationSettingsController", this);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        Trace.traceBegin(4096L, "NotificationSettingsController.dump");
        synchronized (this.mListeners) {
            try {
                printWriter.println("Settings Uri Listener List:");
                for (Uri uri : this.mListeners.keySet()) {
                    printWriter.println("   Uri=" + uri);
                    ArrayList arrayList = (ArrayList) this.mListeners.get(uri);
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        printWriter.println("      Listener=" + ((Listener) obj).getClass().getName());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Trace.traceEnd(4096L);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.NotificationSettingsController$2, reason: invalid class name */
    public final class AnonymousClass2 implements UserTracker.Callback {
        public /* synthetic */ NotificationSettingsController this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
            super.onBeforeUserSwitching(i, runnable);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
            super.onProfilesChanged(list);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            Trace.traceBegin(4096L, "NotificationSettingsController.UserTracker.Callback.onUserChanged");
            synchronized (this.this$0.mListeners) {
                try {
                    if (this.this$0.mListeners.size() > 0) {
                        NotificationSettingsController notificationSettingsController = this.this$0;
                        notificationSettingsController.mSecureSettings.unregisterContentObserverSync(notificationSettingsController.mContentObserver);
                        for (Uri uri : this.this$0.mListeners.keySet()) {
                            NotificationSettingsController notificationSettingsController2 = this.this$0;
                            notificationSettingsController2.mSecureSettings.registerContentObserverForUserSync(uri, false, (ContentObserver) notificationSettingsController2.mContentObserver, i);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            Trace.traceEnd(4096L);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
            super.onUserChanging(i, context);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
            super.onUserChanging(i, context, runnable);
        }
    }
}
