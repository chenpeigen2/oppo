package androidx.window.embedding;

import android.app.Activity;
import android.graphics.Rect;
import android.util.ArrayMap;
import androidx.profileinstaller.ProfileInstaller$$ExternalSyntheticLambda0;
import androidx.window.RequiresWindowSdkExtension;
import androidx.window.WindowSdkExtensions;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.embedding.ActivityEmbeddingComponent;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@RequiresWindowSdkExtension
/* loaded from: classes5.dex */
public class ActivityWindowInfoCallbackController {
    private final ActivityEmbeddingComponent embeddingExtension;
    private final Consumer<androidx.window.extensions.embedding.EmbeddedActivityWindowInfo> extensionsCallback;
    private final ReentrantLock globalLock = new ReentrantLock();
    private Map<androidx.core.util.Consumer, CallbackWrapper> callbacks = new ArrayMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CallbackWrapper {
        private final Activity activity;
        private final androidx.core.util.Consumer callback;
        private EmbeddedActivityWindowInfo lastReportedInfo;

        public CallbackWrapper(Activity activity, androidx.core.util.Consumer consumer) {
            this.activity = activity;
            this.callback = consumer;
        }

        public final void accept(androidx.window.extensions.embedding.EmbeddedActivityWindowInfo embeddedActivityWindowInfo) {
            boolean zEquals;
            if (Intrinsics.areEqual(this.activity, embeddedActivityWindowInfo.getActivity())) {
                EmbeddedActivityWindowInfo embeddedActivityWindowInfoTranslate$window = ActivityWindowInfoCallbackController.this.translate$window(embeddedActivityWindowInfo);
                EmbeddedActivityWindowInfo embeddedActivityWindowInfo2 = this.lastReportedInfo;
                if (embeddedActivityWindowInfo2 != null) {
                    boolean z = embeddedActivityWindowInfo2.isEmbedded;
                    boolean z2 = embeddedActivityWindowInfoTranslate$window.isEmbedded;
                    zEquals = true;
                    if (z == z2) {
                        zEquals = !z2 ? false : true ^ embeddedActivityWindowInfo2.equals(embeddedActivityWindowInfoTranslate$window);
                    }
                } else {
                    zEquals = embeddedActivityWindowInfoTranslate$window.isEmbedded;
                }
                if (zEquals) {
                    this.lastReportedInfo = embeddedActivityWindowInfoTranslate$window;
                    this.callback.accept(embeddedActivityWindowInfoTranslate$window);
                }
            }
        }

        public final androidx.core.util.Consumer getCallback() {
            return this.callback;
        }

        public final EmbeddedActivityWindowInfo getLastReportedInfo() {
            return this.lastReportedInfo;
        }

        public final void setLastReportedInfo(EmbeddedActivityWindowInfo embeddedActivityWindowInfo) {
            this.lastReportedInfo = embeddedActivityWindowInfo;
        }
    }

    public static void $r8$lambda$zvVrTHoTxmxrzx8bis21IwErAh8(ActivityWindowInfoCallbackController activityWindowInfoCallbackController, androidx.window.extensions.embedding.EmbeddedActivityWindowInfo embeddedActivityWindowInfo) {
        ReentrantLock reentrantLock = activityWindowInfoCallbackController.globalLock;
        reentrantLock.lock();
        try {
            Iterator<CallbackWrapper> it = activityWindowInfoCallbackController.callbacks.values().iterator();
            while (it.hasNext()) {
                it.next().accept(embeddedActivityWindowInfo);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public ActivityWindowInfoCallbackController(ActivityEmbeddingComponent activityEmbeddingComponent) {
        this.embeddingExtension = activityEmbeddingComponent;
        WindowSdkExtensions.Companion.getInstance().requireExtensionVersion$window(6);
        ActivityWindowInfoCallbackController$$ExternalSyntheticLambda0 activityWindowInfoCallbackController$$ExternalSyntheticLambda0 = new ActivityWindowInfoCallbackController$$ExternalSyntheticLambda0();
        activityWindowInfoCallbackController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.extensionsCallback = activityWindowInfoCallbackController$$ExternalSyntheticLambda0;
    }

    public static /* synthetic */ void getCallbacks$window$annotations() {
    }

    public final void addCallback(Activity activity, androidx.core.util.Consumer consumer) {
        ReentrantLock reentrantLock = this.globalLock;
        reentrantLock.lock();
        try {
            if (this.callbacks.isEmpty()) {
                this.embeddingExtension.setEmbeddedActivityWindowInfoCallback(new ProfileInstaller$$ExternalSyntheticLambda0(), this.extensionsCallback);
            }
            CallbackWrapper callbackWrapper = new CallbackWrapper(activity, consumer);
            this.callbacks.put(consumer, callbackWrapper);
            androidx.window.extensions.embedding.EmbeddedActivityWindowInfo embeddedActivityWindowInfo = this.embeddingExtension.getEmbeddedActivityWindowInfo(activity);
            if (embeddedActivityWindowInfo != null) {
                callbackWrapper.accept(embeddedActivityWindowInfo);
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final Map<androidx.core.util.Consumer, CallbackWrapper> getCallbacks$window() {
        return this.callbacks;
    }

    public final void removeCallback(androidx.core.util.Consumer consumer) {
        ReentrantLock reentrantLock = this.globalLock;
        reentrantLock.lock();
        try {
            if (this.callbacks.remove(consumer) == null) {
                return;
            }
            if (this.callbacks.isEmpty()) {
                this.embeddingExtension.clearEmbeddedActivityWindowInfoCallback();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void setCallbacks$window(Map<androidx.core.util.Consumer, CallbackWrapper> map) {
        this.callbacks = map;
    }

    public EmbeddedActivityWindowInfo translate$window(androidx.window.extensions.embedding.EmbeddedActivityWindowInfo embeddedActivityWindowInfo) {
        Rect rect = new Rect(embeddedActivityWindowInfo.getTaskBounds());
        Rect rect2 = new Rect(embeddedActivityWindowInfo.getActivityStackBounds());
        rect2.offset(-rect.left, -rect.top);
        return new EmbeddedActivityWindowInfo(embeddedActivityWindowInfo.isEmbedded(), rect, rect2);
    }
}
