package com.android.systemui.screenshot.scroll;

import android.content.Context;
import android.graphics.Rect;
import android.media.Image;
import android.media.ImageReader;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.ICancellationSignal;
import android.os.RemoteException;
import android.util.Log;
import android.view.IScrollCaptureCallbacks;
import android.view.IScrollCaptureConnection;
import android.view.IWindowManager;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.concurrent.futures.ResolvableFuture;
import androidx.profileinstaller.ProfileInstaller$$ExternalSyntheticLambda0;
import com.android.internal.annotations.VisibleForTesting;
import com.google.common.util.concurrent.ListenableFuture;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ScrollCaptureClient {

    @VisibleForTesting
    static final int MATCH_ANY_TASK = -1;
    public final Executor mBgExecutor;
    public IBinder mHostWindowToken;
    public final IWindowManager mWindowManagerService;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CaptureResult {
        public Rect captured;
        public Image image;
        public Rect requested;

        public final String toString() {
            return "CaptureResult{requested=" + this.requested + " (" + this.requested.width() + SurfaceAnimValueHolder.PROPERTY_X + this.requested.height() + "), captured=" + this.captured + " (" + this.captured.width() + SurfaceAnimValueHolder.PROPERTY_X + this.captured.height() + "), image=" + this.image + '}';
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Session {
        ListenableFuture end();

        int getMaxTiles();

        int getPageHeight();

        int getPageWidth();

        int getTargetHeight();

        int getTileHeight();

        Rect getWindowBounds();

        void release();

        ListenableFuture requestTile(int i);
    }

    public ScrollCaptureClient(IWindowManager iWindowManager, Executor executor, Context context) {
        Objects.requireNonNull(context.getDisplay(), "context must be associated with a Display!");
        this.mBgExecutor = executor;
        this.mWindowManagerService = iWindowManager;
    }

    public void setHostWindowToken(IBinder iBinder) {
        this.mHostWindowToken = iBinder;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class SessionWrapper extends IScrollCaptureCallbacks.Stub implements Session, IBinder.DeathRecipient, ImageReader.OnImageAvailableListener {
        private final Executor mBgExecutor;
        private final Rect mBoundsInWindow;
        private ICancellationSignal mCancellationSignal;
        private Rect mCapturedArea;
        private Image mCapturedImage;
        private IScrollCaptureConnection mConnection;
        private CallbackToFutureAdapter.Completer mEndCompleter;
        private final Object mLock;
        private ImageReader mReader;
        private Rect mRequestRect;
        private CallbackToFutureAdapter.Completer mStartCompleter;
        private boolean mStarted;
        private final int mTargetHeight;
        private final int mTileHeight;
        private CallbackToFutureAdapter.Completer mTileRequestCompleter;
        private final int mTileWidth;
        private final Rect mWindowBounds;

        private SessionWrapper(IScrollCaptureConnection iScrollCaptureConnection, Rect rect, Rect rect2, float f, Executor executor) throws RemoteException {
            this.mLock = new Object();
            Objects.requireNonNull(iScrollCaptureConnection);
            IScrollCaptureConnection iScrollCaptureConnection2 = iScrollCaptureConnection;
            this.mConnection = iScrollCaptureConnection2;
            iScrollCaptureConnection2.asBinder().linkToDeath(this, 0);
            Objects.requireNonNull(rect);
            this.mWindowBounds = rect;
            Objects.requireNonNull(rect2);
            this.mBoundsInWindow = rect2;
            int iMin = Math.min(4194304, (rect2.height() * rect2.width()) / 2);
            this.mTileWidth = rect2.width();
            this.mTileHeight = iMin / rect2.width();
            this.mTargetHeight = (int) (rect2.height() * f);
            this.mBgExecutor = executor;
        }

        private void completeCaptureRequest() {
            Image image = this.mCapturedImage;
            Rect rect = this.mRequestRect;
            Rect rect2 = this.mCapturedArea;
            CaptureResult captureResult = new CaptureResult();
            captureResult.image = image;
            captureResult.requested = rect;
            captureResult.captured = rect2;
            VarHandle.storeStoreFence();
            this.mCapturedImage = null;
            this.mRequestRect = null;
            this.mCapturedArea = null;
            this.mTileRequestCompleter.set(captureResult);
        }

        private /* synthetic */ Object lambda$end$3(CallbackToFutureAdapter.Completer completer) {
            if (!this.mStarted) {
                try {
                    this.mConnection.asBinder().unlinkToDeath(this, 0);
                    this.mConnection.close();
                } catch (RemoteException unused) {
                }
                this.mConnection = null;
                completer.set(null);
                return "";
            }
            this.mEndCompleter = completer;
            try {
                this.mConnection.endCapture();
                return "IScrollCaptureCallbacks#onCaptureEnded";
            } catch (RemoteException e) {
                completer.setException(e);
                return "IScrollCaptureCallbacks#onCaptureEnded";
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$requestTile$1() {
            try {
                this.mCancellationSignal.cancel();
            } catch (RemoteException unused) {
            }
        }

        private Object lambda$requestTile$2(CallbackToFutureAdapter.Completer completer) {
            IScrollCaptureConnection iScrollCaptureConnection = this.mConnection;
            if (iScrollCaptureConnection == null || !iScrollCaptureConnection.asBinder().isBinderAlive()) {
                completer.setException(new DeadObjectException("Connection is closed!"));
                return "";
            }
            try {
                this.mTileRequestCompleter = completer;
                this.mCancellationSignal = this.mConnection.requestImage(this.mRequestRect);
                ScrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda0 scrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda0 = new ScrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda0(1);
                scrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                ProfileInstaller$$ExternalSyntheticLambda0 profileInstaller$$ExternalSyntheticLambda0 = new ProfileInstaller$$ExternalSyntheticLambda0();
                ResolvableFuture resolvableFuture = completer.cancellationFuture;
                if (resolvableFuture == null) {
                    return "IScrollCaptureCallbacks#onImageRequestCompleted";
                }
                resolvableFuture.addListener(profileInstaller$$ExternalSyntheticLambda0, scrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda0);
                return "IScrollCaptureCallbacks#onImageRequestCompleted";
            } catch (RemoteException e) {
                completer.setException(e);
                return "IScrollCaptureCallbacks#onImageRequestCompleted";
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$start$0() {
            try {
                this.mCancellationSignal.cancel();
            } catch (RemoteException unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void start(CallbackToFutureAdapter.Completer completer) {
            ImageReader imageReaderNewInstance = ImageReader.newInstance(this.mTileWidth, this.mTileHeight, 1, 30, 256L);
            this.mReader = imageReaderNewInstance;
            this.mStartCompleter = completer;
            imageReaderNewInstance.setOnImageAvailableListenerWithExecutor(this, this.mBgExecutor);
            try {
                this.mCancellationSignal = this.mConnection.startCapture(this.mReader.getSurface(), this);
                ScrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda0 scrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda0 = new ScrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda0(0);
                scrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                ProfileInstaller$$ExternalSyntheticLambda0 profileInstaller$$ExternalSyntheticLambda0 = new ProfileInstaller$$ExternalSyntheticLambda0();
                ResolvableFuture resolvableFuture = completer.cancellationFuture;
                if (resolvableFuture != null) {
                    resolvableFuture.addListener(profileInstaller$$ExternalSyntheticLambda0, scrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda0);
                }
                this.mStarted = true;
            } catch (RemoteException e) {
                this.mReader.close();
                completer.setException(e);
            }
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            Log.d("Screenshot", "binderDied! The target process just crashed :-(");
            this.mConnection = null;
            CallbackToFutureAdapter.Completer completer = this.mStartCompleter;
            if (completer != null) {
                completer.setException(new DeadObjectException("The remote process died"));
            }
            CallbackToFutureAdapter.Completer completer2 = this.mTileRequestCompleter;
            if (completer2 != null) {
                completer2.setException(new DeadObjectException("The remote process died"));
            }
            CallbackToFutureAdapter.Completer completer3 = this.mEndCompleter;
            if (completer3 != null) {
                completer3.setException(new DeadObjectException("The remote process died"));
            }
        }

        @Override // com.android.systemui.screenshot.scroll.ScrollCaptureClient.Session
        public ListenableFuture end() {
            Log.d("Screenshot", "end()");
            CallbackToFutureAdapter.Completer completer = new CallbackToFutureAdapter.Completer();
            completer.cancellationFuture = new ResolvableFuture();
            CallbackToFutureAdapter.SafeFuture safeFuture = new CallbackToFutureAdapter.SafeFuture();
            CallbackToFutureAdapter.SafeFuture.AnonymousClass1 anonymousClass1 = new CallbackToFutureAdapter.SafeFuture.AnonymousClass1();
            anonymousClass1.this$0 = safeFuture;
            VarHandle.storeStoreFence();
            safeFuture.delegate = anonymousClass1;
            safeFuture.completerWeakReference = new WeakReference(completer);
            VarHandle.storeStoreFence();
            completer.future = safeFuture;
            completer.tag = ScrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda1.class;
            try {
                Object objLambda$end$3 = lambda$end$3(completer);
                if (objLambda$end$3 == null) {
                    return safeFuture;
                }
                completer.tag = objLambda$end$3;
                return safeFuture;
            } catch (Exception e) {
                safeFuture.setException(e);
                return safeFuture;
            }
        }

        public Rect getBoundsInWindow() {
            return new Rect(this.mBoundsInWindow);
        }

        @Override // com.android.systemui.screenshot.scroll.ScrollCaptureClient.Session
        public int getMaxTiles() {
            return 30;
        }

        @Override // com.android.systemui.screenshot.scroll.ScrollCaptureClient.Session
        public int getPageHeight() {
            return this.mBoundsInWindow.height();
        }

        @Override // com.android.systemui.screenshot.scroll.ScrollCaptureClient.Session
        public int getPageWidth() {
            return this.mBoundsInWindow.width();
        }

        @Override // com.android.systemui.screenshot.scroll.ScrollCaptureClient.Session
        public int getTargetHeight() {
            return this.mTargetHeight;
        }

        @Override // com.android.systemui.screenshot.scroll.ScrollCaptureClient.Session
        public int getTileHeight() {
            return this.mTileHeight;
        }

        @Override // com.android.systemui.screenshot.scroll.ScrollCaptureClient.Session
        public Rect getWindowBounds() {
            return new Rect(this.mWindowBounds);
        }

        public void onCaptureEnded() {
            try {
                this.mConnection.close();
            } catch (RemoteException unused) {
            }
            this.mConnection = null;
            this.mEndCompleter.set(null);
        }

        public void onCaptureStarted() {
            Log.d("Screenshot", "onCaptureStarted");
            this.mStartCompleter.set(this);
        }

        @Override // android.media.ImageReader.OnImageAvailableListener
        public void onImageAvailable(ImageReader imageReader) {
            synchronized (this.mLock) {
                try {
                    Image image = this.mCapturedImage;
                    if (image != null) {
                        image.close();
                    }
                    this.mCapturedImage = this.mReader.acquireLatestImage();
                    if (this.mCapturedArea != null) {
                        completeCaptureRequest();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void onImageRequestCompleted(int i, Rect rect) {
            synchronized (this.mLock) {
                try {
                    this.mCapturedArea = rect;
                    if (this.mCapturedImage != null || rect == null || rect.isEmpty()) {
                        completeCaptureRequest();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.android.systemui.screenshot.scroll.ScrollCaptureClient.Session
        public void release() {
            this.mReader.close();
        }

        @Override // com.android.systemui.screenshot.scroll.ScrollCaptureClient.Session
        public ListenableFuture requestTile(int i) {
            this.mRequestRect = new Rect(0, i, this.mTileWidth, this.mTileHeight + i);
            CallbackToFutureAdapter.Completer completer = new CallbackToFutureAdapter.Completer();
            completer.cancellationFuture = new ResolvableFuture();
            CallbackToFutureAdapter.SafeFuture safeFuture = new CallbackToFutureAdapter.SafeFuture();
            CallbackToFutureAdapter.SafeFuture.AnonymousClass1 anonymousClass1 = new CallbackToFutureAdapter.SafeFuture.AnonymousClass1();
            anonymousClass1.this$0 = safeFuture;
            VarHandle.storeStoreFence();
            safeFuture.delegate = anonymousClass1;
            safeFuture.completerWeakReference = new WeakReference(completer);
            VarHandle.storeStoreFence();
            completer.future = safeFuture;
            completer.tag = ScrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda1.class;
            try {
                Object objLambda$requestTile$2 = lambda$requestTile$2(completer);
                if (objLambda$requestTile$2 == null) {
                    return safeFuture;
                }
                completer.tag = objLambda$requestTile$2;
                return safeFuture;
            } catch (Exception e) {
                safeFuture.setException(e);
                return safeFuture;
            }
        }

        public /* synthetic */ SessionWrapper(IScrollCaptureConnection iScrollCaptureConnection, Rect rect, Rect rect2, float f, Executor executor, int i) {
            this(iScrollCaptureConnection, rect, rect2, f, executor);
        }
    }
}
