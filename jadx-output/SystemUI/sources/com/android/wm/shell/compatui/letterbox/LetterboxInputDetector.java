package com.android.wm.shell.compatui.letterbox;

import android.content.Context;
import android.graphics.Region;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.view.GestureDetector;
import android.view.IWindowSession;
import android.view.InputChannel;
import android.view.InputEvent;
import android.view.InputEventReceiver;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.WindowInputChannelParams;
import android.window.InputTransferToken;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.common.suppliers.WindowSessionSupplier;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LetterboxInputDetector {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "LetterboxInputDetector";
    private final Context context;
    private final Handler handler;
    private final LetterboxInputSurfaceBuilder inputSurfaceBuilder;
    private final GestureDetector.SimpleOnGestureListener letterboxListener;
    private InputDetectorState state;
    private final WindowSessionSupplier windowSessionSupplier;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class EventReceiver extends InputEventReceiver {
        private final GestureDetector eventDetector;

        public EventReceiver(Context context, InputChannel inputChannel, Handler handler, GestureDetector.SimpleOnGestureListener simpleOnGestureListener) {
            super(inputChannel, handler.getLooper());
            this.eventDetector = new GestureDetector(context, simpleOnGestureListener, handler);
        }

        public void onInputEvent(InputEvent inputEvent) {
            finishInputEvent(inputEvent, this.eventDetector.onTouchEvent((MotionEvent) inputEvent));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class InputDetectorState {
        private final Context context;
        private final int displayId;
        private final Handler handler;
        private SurfaceControl inputSurface;
        private final LetterboxInputSurfaceBuilder inputSurfaceBuilder;
        private final IBinder inputToken = new Binder();
        private final GestureDetector.SimpleOnGestureListener letterboxListener;
        private EventReceiver receiver;
        private final SurfaceControl source;
        private final IWindowSession windowSession;

        public InputDetectorState(Context context, Handler handler, SurfaceControl surfaceControl, int i, GestureDetector.SimpleOnGestureListener simpleOnGestureListener, LetterboxInputSurfaceBuilder letterboxInputSurfaceBuilder, IWindowSession iWindowSession) {
            this.context = context;
            this.handler = handler;
            this.source = surfaceControl;
            this.displayId = i;
            this.letterboxListener = simpleOnGestureListener;
            this.inputSurfaceBuilder = letterboxInputSurfaceBuilder;
            this.windowSession = iWindowSession;
        }

        private final void removeToken(IWindowSession iWindowSession, IBinder iBinder) {
            try {
                iWindowSession.remove(iBinder);
            } catch (RemoteException e) {
                e.rethrowFromSystemServer().getClass();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void resetInputState() {
            EventReceiver eventReceiver = this.receiver;
            if (eventReceiver != null) {
                eventReceiver.dispose();
            }
            this.receiver = null;
            removeToken(this.windowSession, this.inputToken);
        }

        public final Context getContext() {
            return this.context;
        }

        public final int getDisplayId() {
            return this.displayId;
        }

        public final Handler getHandler() {
            return this.handler;
        }

        public final LetterboxInputSurfaceBuilder getInputSurfaceBuilder() {
            return this.inputSurfaceBuilder;
        }

        public final GestureDetector.SimpleOnGestureListener getLetterboxListener() {
            return this.letterboxListener;
        }

        public final SurfaceControl getSource() {
            return this.source;
        }

        public final IWindowSession getWindowSession() {
            return this.windowSession;
        }

        public final void setTouchableRegion(SurfaceControl.Transaction transaction, Region region) {
            try {
                transaction.setWindowCrop(this.inputSurface, region.getBounds().width(), region.getBounds().height());
                WindowInputChannelParams windowInputChannelParams = new WindowInputChannelParams();
                windowInputChannelParams.displayId = this.displayId;
                EventReceiver eventReceiver = this.receiver;
                windowInputChannelParams.channelToken = eventReceiver != null ? eventReceiver.getToken() : null;
                windowInputChannelParams.surface = this.inputSurface;
                windowInputChannelParams.flags = 8;
                windowInputChannelParams.privateFlags = 536870912;
                windowInputChannelParams.inputFeatures = 4;
                windowInputChannelParams.region = region;
                this.windowSession.updateInputChannel(windowInputChannelParams);
            } catch (RemoteException e) {
                e.rethrowFromSystemServer().getClass();
            }
        }

        public final boolean start(SurfaceControl.Transaction transaction) {
            InputTransferToken inputTransferToken = new InputTransferToken();
            try {
                LetterboxInputSurfaceBuilder letterboxInputSurfaceBuilder = this.inputSurfaceBuilder;
                SurfaceControl surfaceControl = this.source;
                this.inputSurface = letterboxInputSurfaceBuilder.createInputSurface(transaction, surfaceControl, "ShellLetterboxInputSurface " + surfaceControl, LetterboxInputDetector.TAG + " creation");
                WindowInputChannelParams windowInputChannelParams = new WindowInputChannelParams();
                windowInputChannelParams.displayId = this.displayId;
                windowInputChannelParams.surface = this.inputSurface;
                windowInputChannelParams.clientToken = this.inputToken;
                windowInputChannelParams.inputTransferToken = inputTransferToken;
                windowInputChannelParams.type = 2022;
                windowInputChannelParams.flags = 8;
                windowInputChannelParams.privateFlags = 536870912;
                windowInputChannelParams.inputFeatures = 4;
                windowInputChannelParams.inputHandleName = LetterboxInputDetector.TAG + " of " + this.source;
                InputChannel inputChannelGrantInputChannel = this.windowSession.grantInputChannel(windowInputChannelParams);
                Context context = this.context;
                inputChannelGrantInputChannel.getClass();
                this.receiver = new EventReceiver(context, inputChannelGrantInputChannel, this.handler, this.letterboxListener);
                return true;
            } catch (RemoteException e) {
                e.rethrowFromSystemServer();
                return false;
            }
        }

        public final void stop(SurfaceControl.Transaction transaction) {
            this.handler.post(new Runnable() { // from class: com.android.wm.shell.compatui.letterbox.LetterboxInputDetector$InputDetectorState$stop$1
                @Override // java.lang.Runnable
                public final void run() {
                    this.$tmp0.resetInputState();
                }
            });
            SurfaceControl surfaceControl = this.inputSurface;
            if (surfaceControl != null) {
                transaction.remove(surfaceControl);
            }
        }

        public final void updateVisibility(SurfaceControl.Transaction transaction, boolean z) {
            SurfaceControl surfaceControl = this.inputSurface;
            if (surfaceControl != null) {
                transaction.setVisibility(surfaceControl, z);
            }
        }
    }

    public LetterboxInputDetector(Context context, Handler handler, GestureDetector.SimpleOnGestureListener simpleOnGestureListener, LetterboxInputSurfaceBuilder letterboxInputSurfaceBuilder, WindowSessionSupplier windowSessionSupplier) {
        this.context = context;
        this.handler = handler;
        this.letterboxListener = simpleOnGestureListener;
        this.inputSurfaceBuilder = letterboxInputSurfaceBuilder;
        this.windowSessionSupplier = windowSessionSupplier;
    }

    public final boolean isRunning() {
        return this.state != null;
    }

    public final void start(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, LetterboxKey letterboxKey) {
        if (isRunning()) {
            return;
        }
        InputDetectorState inputDetectorState = new InputDetectorState(this.context, this.handler, surfaceControl, letterboxKey.getDisplayId(), this.letterboxListener, this.inputSurfaceBuilder, this.windowSessionSupplier.get());
        if (inputDetectorState.start(transaction)) {
            this.state = inputDetectorState;
        } else {
            ProtoLog.v(ShellProtoLogGroup.WM_SHELL_APP_COMPAT, Bundler$$ExternalSyntheticOutline0.m(TAG, " not started for %s on %s"), new Object[]{surfaceControl, letterboxKey});
        }
    }

    public final void stop(SurfaceControl.Transaction transaction) {
        if (isRunning()) {
            InputDetectorState inputDetectorState = this.state;
            inputDetectorState.getClass();
            inputDetectorState.stop(transaction);
            this.state = null;
        }
    }

    public final void updateTouchableRegion(SurfaceControl.Transaction transaction, Region region) {
        InputDetectorState inputDetectorState;
        if (!isRunning() || (inputDetectorState = this.state) == null) {
            return;
        }
        inputDetectorState.setTouchableRegion(transaction, region);
    }

    public final void updateVisibility(SurfaceControl.Transaction transaction, boolean z) {
        InputDetectorState inputDetectorState;
        if (!isRunning() || (inputDetectorState = this.state) == null) {
            return;
        }
        inputDetectorState.updateVisibility(transaction, z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private static /* synthetic */ void getTAG$annotations() {
        }

        private Companion() {
        }
    }
}
