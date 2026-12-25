package com.android.systemui.screenshot;

import android.app.ActivityTaskManager;
import android.app.IActivityTaskManager;
import android.app.IAssistDataReceiver;
import android.app.assist.AssistContent;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class AssistContentRequester {
    public final String mAttributionTag;
    public final Executor mCallbackExecutor;
    public final String mPackageName;
    public final Executor mSystemInteractionExecutor;
    public final Map mPendingCallbacks = Collections.synchronizedMap(new WeakHashMap());
    public final IActivityTaskManager mActivityTaskManager = ActivityTaskManager.getService();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class AssistDataReceiver extends IAssistDataReceiver.Stub {
        private final Object mCallbackKey;
        private final WeakReference<AssistContentRequester> mParentRef;

        public AssistDataReceiver(Callback callback, AssistContentRequester assistContentRequester) {
            Object obj = new Object();
            this.mCallbackKey = obj;
            assistContentRequester.mPendingCallbacks.put(obj, callback);
            this.mParentRef = new WeakReference<>(assistContentRequester);
        }

        public void onHandleAssistData(Bundle bundle) {
            AssistContent assistContent = bundle == null ? null : (AssistContent) bundle.getParcelable("content", AssistContent.class);
            AssistContentRequester assistContentRequester = this.mParentRef.get();
            if (assistContentRequester == null) {
                Log.d("AssistContentRequester", "Callback received after Requester was collected");
                return;
            }
            Callback callback = (Callback) assistContentRequester.mPendingCallbacks.get(this.mCallbackKey);
            if (callback == null) {
                Log.d("AssistContentRequester", "Callback received after calling UI was disposed of");
                return;
            }
            AssistContentRequester$AssistDataReceiver$$ExternalSyntheticLambda0 assistContentRequester$AssistDataReceiver$$ExternalSyntheticLambda0 = new AssistContentRequester$AssistDataReceiver$$ExternalSyntheticLambda0();
            assistContentRequester$AssistDataReceiver$$ExternalSyntheticLambda0.f$0 = callback;
            assistContentRequester$AssistDataReceiver$$ExternalSyntheticLambda0.f$1 = assistContent;
            VarHandle.storeStoreFence();
            assistContentRequester.mCallbackExecutor.execute(assistContentRequester$AssistDataReceiver$$ExternalSyntheticLambda0);
        }

        public void onHandleAssistScreenshot(Bitmap bitmap) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callback {
        void onAssistContentAvailable(AssistContent assistContent);
    }

    public AssistContentRequester(Context context, Executor executor, Executor executor2) {
        this.mPackageName = context.getApplicationContext().getPackageName();
        this.mCallbackExecutor = executor;
        this.mSystemInteractionExecutor = executor2;
        this.mAttributionTag = context.getAttributionTag();
    }
}
