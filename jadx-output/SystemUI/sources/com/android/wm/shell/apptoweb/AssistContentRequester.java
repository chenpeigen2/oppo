package com.android.wm.shell.apptoweb;

import android.app.ActivityTaskManager;
import android.app.IActivityTaskManager;
import android.app.IAssistDataReceiver;
import android.app.assist.AssistContent;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Slog;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AssistContentRequester {
    private static final String ASSIST_KEY_CONTENT = "content";
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "AssistContentRequester";
    private final String attributionTag;
    private final Executor callBackExecutor;
    private final String packageName;
    private final Executor systemInteractionExecutor;
    private final IActivityTaskManager activityTaskManager = ActivityTaskManager.getService();
    private final Map<Object, Callback> pendingCallbacks = Collections.synchronizedMap(new WeakHashMap());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class AssistDataReceiver extends IAssistDataReceiver.Stub {
        private final Object callbackKey;
        private final WeakReference<AssistContentRequester> parentRef;

        public AssistDataReceiver(Callback callback, AssistContentRequester assistContentRequester) {
            Object obj = new Object();
            this.callbackKey = obj;
            assistContentRequester.pendingCallbacks.put(obj, callback);
            this.parentRef = new WeakReference<>(assistContentRequester);
        }

        public void onHandleAssistData(Bundle bundle) {
            AssistContentRequester assistContentRequester = this.parentRef.get();
            if (assistContentRequester == null) {
                Slog.d(AssistContentRequester.TAG, "Callback received after Requester was collected");
                return;
            }
            final Callback callback = (Callback) assistContentRequester.pendingCallbacks.get(this.callbackKey);
            if (callback == null) {
                Slog.d(AssistContentRequester.TAG, "Callback received after calling UI was disposed of");
            } else {
                final AssistContent assistContent = bundle != null ? (AssistContent) bundle.getParcelable(AssistContentRequester.ASSIST_KEY_CONTENT, AssistContent.class) : null;
                assistContentRequester.executeOnMainExecutor(new Runnable() { // from class: com.android.wm.shell.apptoweb.AssistContentRequester$AssistDataReceiver$onHandleAssistData$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        callback.onAssistContentAvailable(assistContent);
                    }
                });
            }
        }

        public void onHandleAssistScreenshot(Bitmap bitmap) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface Callback {
        void onAssistContentAvailable(AssistContent assistContent);
    }

    public AssistContentRequester(Context context, Executor executor, Executor executor2) {
        this.callBackExecutor = executor;
        this.systemInteractionExecutor = executor2;
        this.attributionTag = context.getAttributionTag();
        this.packageName = context.getApplicationContext().getPackageName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void executeOnMainExecutor(Runnable runnable) {
        this.callBackExecutor.execute(runnable);
    }

    public final void requestAssistContent(final int i, final Callback callback) {
        this.systemInteractionExecutor.execute(new Runnable() { // from class: com.android.wm.shell.apptoweb.AssistContentRequester.requestAssistContent.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (AssistContentRequester.this.activityTaskManager.requestAssistDataForTask(new AssistDataReceiver(callback, AssistContentRequester.this), i, AssistContentRequester.this.packageName, AssistContentRequester.this.attributionTag, false)) {
                        return;
                    }
                    AssistContentRequester assistContentRequester = AssistContentRequester.this;
                    final Callback callback2 = callback;
                    assistContentRequester.executeOnMainExecutor(new Runnable() { // from class: com.android.wm.shell.apptoweb.AssistContentRequester.requestAssistContent.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            callback2.onAssistContentAvailable(null);
                        }
                    });
                } catch (RemoteException e) {
                    Slog.e(AssistContentRequester.TAG, "Requesting assist content failed for task: " + i, e);
                }
            }
        });
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
