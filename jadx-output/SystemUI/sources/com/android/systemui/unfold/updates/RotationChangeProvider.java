package com.android.systemui.unfold.updates;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.RemoteException;
import android.os.Trace;
import android.view.Display;
import com.android.systemui.unfold.util.CallbackController;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class RotationChangeProvider implements CallbackController {
    private final Handler bgHandler;
    private final Handler callbackHandler;
    private final WeakReference<Context> contextRef;
    private final RotationDisplayListener displayListener;
    private final DisplayManager displayManager;
    private final AtomicInteger lastRotation;
    private final CopyOnWriteArrayList<RotationListener> listeners = new CopyOnWriteArrayList<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        RotationChangeProvider create(Handler handler);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RotationDisplayListener implements DisplayManager.DisplayListener {
        public /* synthetic */ RotationChangeProvider this$0;

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayChanged(int i) {
            Display display;
            Trace.beginSection("RotationChangeProvider.RotationDisplayListener#onDisplayChanged");
            try {
                Context context = (Context) this.this$0.contextRef.get();
                if (context != null && (display = context.getDisplay()) != null) {
                    if (i == display.getDisplayId()) {
                        int rotation = display.getRotation();
                        if (this.this$0.lastRotation.getAndSet(rotation) != rotation) {
                            Iterator it = this.this$0.listeners.iterator();
                            while (it.hasNext()) {
                                ((RotationListener) it.next()).onRotationChanged(rotation);
                            }
                        }
                    }
                }
            } finally {
                Trace.endSection();
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayRemoved(int i) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface RotationListener {
        void onRotationChanged(int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.updates.RotationChangeProvider$addCallback$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ RotationListener $listener;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ RotationChangeProvider this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    if (this.this$0.listeners.isEmpty()) {
                        RotationChangeProvider.access$subscribeToRotation(this.this$0);
                    }
                    this.this$0.listeners.add(this.$listener);
                    break;
                default:
                    this.this$0.listeners.remove(this.$listener);
                    if (this.this$0.listeners.isEmpty()) {
                        RotationChangeProvider.access$unsubscribeToRotation(this.this$0);
                        this.this$0.lastRotation.set(-1);
                        break;
                    }
                    break;
            }
        }
    }

    public RotationChangeProvider(DisplayManager displayManager, Context context, Handler handler, Handler handler2) {
        this.displayManager = displayManager;
        this.bgHandler = handler;
        this.callbackHandler = handler2;
        this.contextRef = new WeakReference<>(context);
        RotationDisplayListener rotationDisplayListener = new RotationDisplayListener();
        rotationDisplayListener.this$0 = this;
        VarHandle.storeStoreFence();
        this.displayListener = rotationDisplayListener;
        this.lastRotation = new AtomicInteger(-1);
    }

    public static final void access$subscribeToRotation(RotationChangeProvider rotationChangeProvider) {
        try {
            rotationChangeProvider.displayManager.registerDisplayListener(rotationChangeProvider.displayListener, rotationChangeProvider.callbackHandler);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public static final void access$unsubscribeToRotation(RotationChangeProvider rotationChangeProvider) {
        try {
            rotationChangeProvider.displayManager.unregisterDisplayListener(rotationChangeProvider.displayListener);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void addCallback(RotationListener rotationListener) {
        Handler handler = this.bgHandler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        anonymousClass1.$listener = rotationListener;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }

    public void removeCallback(RotationListener rotationListener) {
        Handler handler = this.bgHandler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.this$0 = this;
        anonymousClass1.$listener = rotationListener;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }
}
