package androidx.asynclayoutinflater.view;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.InflateException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.util.Pools$SynchronizedPool;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ArrayBlockingQueue;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AsyncLayoutInflater {
    public final Handler mHandler;
    public final AnonymousClass1 mHandlerCallback;
    public final InflateThread mInflateThread;
    public final BasicInflater mInflater;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.asynclayoutinflater.view.AsyncLayoutInflater$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 implements Handler.Callback {
        public /* synthetic */ AsyncLayoutInflater this$0;

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            InflateRequest inflateRequest = (InflateRequest) message.obj;
            if (inflateRequest.view == null) {
                inflateRequest.view = inflateRequest.mInflater.inflate(inflateRequest.resid, inflateRequest.parent, false);
            }
            InflateThread inflateThread = this.this$0.mInflateThread;
            inflateRequest.callback.onInflateFinished(inflateRequest.view, inflateRequest.resid, inflateRequest.parent);
            inflateThread.getClass();
            inflateRequest.callback = null;
            inflateRequest.mInflater = null;
            inflateRequest.mHandler = null;
            inflateRequest.parent = null;
            inflateRequest.resid = 0;
            inflateRequest.view = null;
            inflateThread.mRequestPool.release(inflateRequest);
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BasicInflater extends LayoutInflater {
        public static final String[] sClassPrefixList = {"android.widget.", "android.webkit.", "android.app."};

        public BasicInflater(Context context) {
            super(context);
        }

        @Override // android.view.LayoutInflater
        public final LayoutInflater cloneInContext(Context context) {
            return new BasicInflater(context);
        }

        @Override // android.view.LayoutInflater
        public final View onCreateView(String str, AttributeSet attributeSet) throws InflateException, ClassNotFoundException {
            View viewCreateView;
            String[] strArr = sClassPrefixList;
            for (int i = 0; i < 3; i++) {
                try {
                    viewCreateView = createView(str, strArr[i], attributeSet);
                } catch (ClassNotFoundException unused) {
                }
                if (viewCreateView != null) {
                    return viewCreateView;
                }
            }
            return super.onCreateView(str, attributeSet);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class InflateRequest {
        public OnInflateFinishedListener callback;
        public Handler mHandler;
        public BasicInflater mInflater;
        public ViewGroup parent;
        public int resid;
        public View view;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class InflateThread extends Thread {
        public static final InflateThread sInstance;
        public ArrayBlockingQueue mQueue;
        public Pools$SynchronizedPool mRequestPool;

        static {
            InflateThread inflateThread = new InflateThread();
            inflateThread.mQueue = new ArrayBlockingQueue(10);
            inflateThread.mRequestPool = new Pools$SynchronizedPool(10);
            sInstance = inflateThread;
            inflateThread.setName("AsyncLayoutInflator");
            inflateThread.start();
        }

        public static InflateThread getInstance() {
            return sInstance;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            while (true) {
                try {
                    InflateRequest inflateRequest = (InflateRequest) this.mQueue.take();
                    try {
                        inflateRequest.view = inflateRequest.mInflater.inflate(inflateRequest.resid, inflateRequest.parent, false);
                    } catch (RuntimeException e) {
                        Log.w("AsyncLayoutInflater", "Failed to inflate resource in the background! Retrying on the UI thread", e);
                    }
                    View view = inflateRequest.view;
                    Message.obtain(inflateRequest.mHandler, 0, inflateRequest).sendToTarget();
                } catch (InterruptedException e2) {
                    Log.w("AsyncLayoutInflater", e2);
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface OnInflateFinishedListener {
        void onInflateFinished(View view, int i, ViewGroup viewGroup);
    }

    public AsyncLayoutInflater(Context context) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mInflater = new BasicInflater(context);
        this.mHandler = new Handler(Looper.myLooper(), anonymousClass1);
        this.mInflateThread = InflateThread.getInstance();
    }

    public final void inflate(int i, ViewGroup viewGroup, OnInflateFinishedListener onInflateFinishedListener) throws InterruptedException {
        InflateThread inflateThread = this.mInflateThread;
        InflateRequest inflateRequest = (InflateRequest) inflateThread.mRequestPool.acquire();
        if (inflateRequest == null) {
            inflateRequest = new InflateRequest();
        }
        inflateRequest.mInflater = this.mInflater;
        inflateRequest.mHandler = this.mHandler;
        inflateRequest.resid = i;
        inflateRequest.parent = viewGroup;
        inflateRequest.callback = onInflateFinishedListener;
        try {
            inflateThread.mQueue.put(inflateRequest);
        } catch (InterruptedException e) {
            Status$$ExternalSyntheticBUOutline0.m("Failed to enqueue async inflate request", e);
        }
    }
}
