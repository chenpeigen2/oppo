package com.android.wm.shell.windowdecor;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.hardware.input.InputManager;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.Trace;
import android.util.Size;
import android.view.Choreographer;
import android.view.IWindowSession;
import android.view.InputChannel;
import android.view.InputEvent;
import android.view.InputEventReceiver;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.SurfaceControl;
import android.view.ViewConfiguration;
import android.view.WindowInputChannelParams;
import android.window.InputTransferToken;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DragDetector;
import com.oplus.flexibletask.utils.FlexibleUtils;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
class DragResizeInputListener implements AutoCloseable {
    private static final String TAG = "DragResizeInputListener";

    @ShellBackgroundThread
    private final ShellExecutor mBgExecutor;
    private final Choreographer mChoreographer;

    @VisibleForTesting
    final IBinder mClientToken;
    private boolean mClosed;
    private final Context mContext;
    private final SurfaceControl mDecorationSurface;
    private final DisplayController mDisplayController;
    private final int mDisplayId;
    private final DragPositioningCallback mDragPositioningCallback;
    private final Handler mHandler;
    private final Runnable mInitInputChannels;
    private TaskResizeInputEventReceiver mInputEventReceiver;
    private SurfaceControl mInputSinkSurface;
    private final List<Runnable> mOnInitializedCallbacks;

    @VisibleForTesting
    final IBinder mSinkClientToken;
    private InputChannel mSinkInputChannel;
    private final Supplier<SurfaceControl.Builder> mSurfaceControlBuilderSupplier;
    private final Supplier<SurfaceControl.Transaction> mSurfaceControlTransactionSupplier;
    private final ActivityManager.RunningTaskInfo mTaskInfo;
    private final Region mTouchRegion;
    private final IWindowSession mWindowSession;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class InputSetUpResult {

        @NonNull
        final InputChannel mInputChannel;

        @NonNull
        final SurfaceControl mInputSinkSurface;

        @NonNull
        final InputChannel mSinkInputChannel;

        public InputSetUpResult(@NonNull SurfaceControl surfaceControl, @NonNull InputChannel inputChannel, @NonNull InputChannel inputChannel2) {
            this.mInputSinkSurface = surfaceControl;
            this.mInputChannel = inputChannel;
            this.mSinkInputChannel = inputChannel2;
        }
    }

    @VisibleForTesting
    public DragResizeInputListener(Context context, IWindowSession iWindowSession, @ShellMainThread ShellExecutor shellExecutor, @ShellBackgroundThread ShellExecutor shellExecutor2, ActivityManager.RunningTaskInfo runningTaskInfo, Handler handler, Choreographer choreographer, int i, SurfaceControl surfaceControl, DragPositioningCallback dragPositioningCallback, Supplier<SurfaceControl.Builder> supplier, Supplier<SurfaceControl.Transaction> supplier2, DisplayController displayController, Consumer<MotionEvent> consumer, @Nullable Runnable runnable, @Nullable Consumer<InputEventReceiver> consumer2) {
        this.mTouchRegion = new Region();
        this.mOnInitializedCallbacks = new ArrayList();
        this.mClosed = false;
        this.mContext = context;
        this.mWindowSession = iWindowSession;
        this.mBgExecutor = shellExecutor2;
        this.mTaskInfo = runningTaskInfo;
        this.mHandler = handler;
        this.mChoreographer = choreographer;
        this.mDisplayId = i;
        SurfaceControl surfaceControlBuild = supplier.get().setName("").build();
        this.mDecorationSurface = surfaceControlBuild;
        surfaceControlBuild.copyFrom(surfaceControl, TAG);
        this.mDragPositioningCallback = dragPositioningCallback;
        this.mSurfaceControlBuilderSupplier = supplier;
        this.mSurfaceControlTransactionSupplier = supplier2;
        this.mDisplayController = displayController;
        this.mClientToken = new Binder();
        this.mSinkClientToken = new Binder();
        DragResizeInputListener$$ExternalSyntheticLambda1 dragResizeInputListener$$ExternalSyntheticLambda1 = new DragResizeInputListener$$ExternalSyntheticLambda1(1);
        dragResizeInputListener$$ExternalSyntheticLambda1.f$0 = this;
        dragResizeInputListener$$ExternalSyntheticLambda1.f$1 = shellExecutor;
        dragResizeInputListener$$ExternalSyntheticLambda1.f$2 = consumer;
        dragResizeInputListener$$ExternalSyntheticLambda1.f$3 = runnable;
        dragResizeInputListener$$ExternalSyntheticLambda1.f$4 = consumer2;
        VarHandle.storeStoreFence();
        this.mInitInputChannels = dragResizeInputListener$$ExternalSyntheticLambda1;
        shellExecutor2.execute(dragResizeInputListener$$ExternalSyntheticLambda1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$close$3() {
        try {
            this.mWindowSession.remove(this.mClientToken);
            this.mWindowSession.remove(this.mSinkClientToken);
        } catch (RemoteException e) {
            e.rethrowFromSystemServer();
        }
        this.mDecorationSurface.release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Size lambda$new$0() {
        DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(this.mDisplayId);
        return new Size(displayLayout.width(), displayLayout.height());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(InputSetUpResult inputSetUpResult, Consumer consumer, Runnable runnable, Consumer consumer2) {
        if (this.mClosed) {
            inputSetUpResult.mInputChannel.dispose();
            inputSetUpResult.mSinkInputChannel.dispose();
            this.mSurfaceControlTransactionSupplier.get().remove(inputSetUpResult.mInputSinkSurface).apply();
            return;
        }
        this.mInputSinkSurface = inputSetUpResult.mInputSinkSurface;
        this.mSinkInputChannel = inputSetUpResult.mSinkInputChannel;
        Trace.beginSection("DragResizeInputListener#ctor-initReceiver");
        Context context = this.mContext;
        InputChannel inputChannel = inputSetUpResult.mInputChannel;
        DragPositioningCallback dragPositioningCallback = this.mDragPositioningCallback;
        Handler handler = this.mHandler;
        Choreographer choreographer = this.mChoreographer;
        DragResizeInputListener$$ExternalSyntheticLambda3 dragResizeInputListener$$ExternalSyntheticLambda3 = new DragResizeInputListener$$ExternalSyntheticLambda3();
        dragResizeInputListener$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        DragResizeInputListener$$ExternalSyntheticLambda4 dragResizeInputListener$$ExternalSyntheticLambda4 = new DragResizeInputListener$$ExternalSyntheticLambda4();
        dragResizeInputListener$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        TaskResizeInputEventReceiver taskResizeInputEventReceiver = new TaskResizeInputEventReceiver(context, inputChannel, dragPositioningCallback, handler, choreographer, dragResizeInputListener$$ExternalSyntheticLambda3, dragResizeInputListener$$ExternalSyntheticLambda4, consumer, runnable);
        this.mInputEventReceiver = taskResizeInputEventReceiver;
        taskResizeInputEventReceiver.setTouchSlop(ViewConfiguration.get(this.mContext).getScaledTouchSlop());
        Iterator<Runnable> it = this.mOnInitializedCallbacks.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
        this.mOnInitializedCallbacks.clear();
        if (consumer2 != null) {
            consumer2.accept(this.mInputEventReceiver);
        }
        Trace.endSection();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$2(ShellExecutor shellExecutor, Consumer consumer, Runnable runnable, Consumer consumer2) {
        InputSetUpResult upInputChannels = setUpInputChannels(this.mDisplayId, this.mWindowSession, this.mDecorationSurface, this.mClientToken, this.mSinkClientToken, this.mSurfaceControlBuilderSupplier, this.mSurfaceControlTransactionSupplier);
        DragResizeInputListener$$ExternalSyntheticLambda1 dragResizeInputListener$$ExternalSyntheticLambda1 = new DragResizeInputListener$$ExternalSyntheticLambda1(0);
        dragResizeInputListener$$ExternalSyntheticLambda1.f$0 = this;
        dragResizeInputListener$$ExternalSyntheticLambda1.f$1 = upInputChannels;
        dragResizeInputListener$$ExternalSyntheticLambda1.f$2 = consumer;
        dragResizeInputListener$$ExternalSyntheticLambda1.f$3 = runnable;
        dragResizeInputListener$$ExternalSyntheticLambda1.f$4 = consumer2;
        VarHandle.storeStoreFence();
        shellExecutor.execute(dragResizeInputListener$$ExternalSyntheticLambda1);
    }

    @ShellBackgroundThread
    private static InputSetUpResult setUpInputChannels(int i, @NonNull IWindowSession iWindowSession, @NonNull SurfaceControl surfaceControl, @NonNull IBinder iBinder, @NonNull IBinder iBinder2, @NonNull Supplier<SurfaceControl.Builder> supplier, @NonNull Supplier<SurfaceControl.Transaction> supplier2) {
        InputChannel inputChannelGrantInputChannel;
        Trace.beginSection("DragResizeInputListener#setUpInputChannels");
        InputTransferToken inputTransferToken = new InputTransferToken();
        InputChannel inputChannelGrantInputChannel2 = null;
        try {
            WindowInputChannelParams windowInputChannelParams = new WindowInputChannelParams();
            windowInputChannelParams.displayId = i;
            windowInputChannelParams.surface = surfaceControl;
            windowInputChannelParams.clientToken = iBinder;
            windowInputChannelParams.inputTransferToken = inputTransferToken;
            windowInputChannelParams.type = 2;
            windowInputChannelParams.flags = 8;
            windowInputChannelParams.privateFlags = 536870912;
            windowInputChannelParams.inputHandleName = "DragResizeInputListener of " + surfaceControl;
            inputChannelGrantInputChannel = iWindowSession.grantInputChannel(windowInputChannelParams);
        } catch (RemoteException e) {
            e.rethrowFromSystemServer();
            inputChannelGrantInputChannel = null;
        }
        SurfaceControl surfaceControlBuild = supplier.get().setName("TaskInputSink of " + surfaceControl).setContainerLayer().setParent(surfaceControl).setCallsite("DragResizeInputListener.setUpInputChannels").build();
        supplier2.get().setLayer(surfaceControlBuild, -2).show(surfaceControlBuild).apply();
        try {
            WindowInputChannelParams windowInputChannelParams2 = new WindowInputChannelParams();
            windowInputChannelParams2.displayId = i;
            windowInputChannelParams2.surface = surfaceControlBuild;
            windowInputChannelParams2.clientToken = iBinder2;
            windowInputChannelParams2.inputTransferToken = inputTransferToken;
            windowInputChannelParams2.type = 2022;
            windowInputChannelParams2.flags = 8;
            windowInputChannelParams2.inputFeatures = 1;
            windowInputChannelParams2.inputHandleName = "TaskInputSink of " + surfaceControl;
            inputChannelGrantInputChannel2 = iWindowSession.grantInputChannel(windowInputChannelParams2);
        } catch (RemoteException e2) {
            e2.rethrowFromSystemServer();
        }
        Trace.endSection();
        return new InputSetUpResult(surfaceControlBuild, inputChannelGrantInputChannel, inputChannelGrantInputChannel2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSinkInputChannel(Region region) {
        try {
            WindowInputChannelParams windowInputChannelParams = new WindowInputChannelParams();
            windowInputChannelParams.displayId = this.mDisplayId;
            windowInputChannelParams.channelToken = this.mSinkInputChannel.getToken();
            windowInputChannelParams.surface = this.mInputSinkSurface;
            windowInputChannelParams.flags = 8;
            windowInputChannelParams.inputFeatures = 1;
            windowInputChannelParams.region = region;
            this.mWindowSession.updateInputChannel(windowInputChannelParams);
        } catch (RemoteException e) {
            e.rethrowFromSystemServer();
        }
    }

    public void addInitializedCallback(Runnable runnable) {
        if (this.mInputEventReceiver != null) {
            runnable.run();
        } else {
            this.mOnInitializedCallbacks.add(runnable);
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.mClosed = true;
        Runnable runnable = this.mInitInputChannels;
        if (runnable != null) {
            this.mBgExecutor.removeCallbacks(runnable);
        }
        TaskResizeInputEventReceiver taskResizeInputEventReceiver = this.mInputEventReceiver;
        if (taskResizeInputEventReceiver != null) {
            taskResizeInputEventReceiver.dispose();
        }
        InputChannel inputChannel = this.mSinkInputChannel;
        if (inputChannel != null) {
            inputChannel.dispose();
        }
        if (this.mInputSinkSurface != null) {
            this.mSurfaceControlTransactionSupplier.get().remove(this.mInputSinkSurface).apply();
        }
        ShellExecutor shellExecutor = this.mBgExecutor;
        DragResizeInputListener$$ExternalSyntheticLambda0 dragResizeInputListener$$ExternalSyntheticLambda0 = new DragResizeInputListener$$ExternalSyntheticLambda0();
        dragResizeInputListener$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellExecutor.execute(dragResizeInputListener$$ExternalSyntheticLambda0);
    }

    @NonNull
    public Region getCornersRegion() {
        return this.mInputEventReceiver.getCornersRegion();
    }

    public boolean isHandlingDragResize() {
        TaskResizeInputEventReceiver taskResizeInputEventReceiver = this.mInputEventReceiver;
        return taskResizeInputEventReceiver != null && taskResizeInputEventReceiver.isHandlingEvents();
    }

    public boolean setGeometry(@NonNull DragResizeWindowGeometry dragResizeWindowGeometry, int i) {
        if (dragResizeWindowGeometry.equals(this.mInputEventReceiver.getGeometry())) {
            return false;
        }
        this.mInputEventReceiver.setTouchSlop(i);
        this.mTouchRegion.setEmpty();
        dragResizeWindowGeometry.union(this.mTouchRegion);
        this.mInputEventReceiver.setGeometry(dragResizeWindowGeometry);
        this.mInputEventReceiver.setTouchRegion(this.mTouchRegion);
        try {
            WindowInputChannelParams windowInputChannelParams = new WindowInputChannelParams();
            windowInputChannelParams.displayId = this.mDisplayId;
            windowInputChannelParams.channelToken = this.mInputEventReceiver.getToken();
            windowInputChannelParams.surface = this.mDecorationSurface;
            windowInputChannelParams.flags = 8;
            windowInputChannelParams.privateFlags = 536870912;
            windowInputChannelParams.region = this.mTouchRegion;
            this.mWindowSession.updateInputChannel(windowInputChannelParams);
        } catch (RemoteException e) {
            e.rethrowFromSystemServer();
        }
        Size taskSize = dragResizeWindowGeometry.getTaskSize();
        this.mSurfaceControlTransactionSupplier.get().setWindowCrop(this.mInputSinkSurface, taskSize.getWidth(), taskSize.getHeight()).apply();
        this.mTouchRegion.op(0, 0, taskSize.getWidth(), taskSize.getHeight(), Region.Op.DIFFERENCE);
        updateSinkInputChannel(this.mTouchRegion);
        return true;
    }

    public boolean shouldHandleEvent(@NonNull MotionEvent motionEvent, @NonNull Point point) {
        TaskResizeInputEventReceiver taskResizeInputEventReceiver = this.mInputEventReceiver;
        return taskResizeInputEventReceiver != null && taskResizeInputEventReceiver.shouldHandleEvent(motionEvent, point);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class TaskResizeInputEventReceiver extends InputEventReceiver implements DragDetector.MotionEventHandler {

        @NonNull
        private final DragPositioningCallback mCallback;

        @NonNull
        private final Choreographer mChoreographer;

        @NonNull
        private final Choreographer.VsyncCallback mConsumeBatchEventCallback;
        private boolean mConsumeBatchEventScheduled;

        @NonNull
        private final Context mContext;

        @NonNull
        private final Supplier<Size> mDisplayLayoutSizeSupplier;

        @NonNull
        private final DragDetector mDragDetector;
        private int mDragPointerId;
        private DragResizeWindowGeometry mDragResizeWindowGeometry;
        private Rect mDragStartTaskBounds;
        private boolean mDragStarted;
        private final InputManager mInputManager;
        private int mLastCursorType;

        @Nullable
        private final Runnable mOnDisposed;

        @NonNull
        private final Consumer<MotionEvent> mPreDragEventConduit;
        private boolean mShouldHandleEvents;
        private final MotionEvent.PointerProperties mTmpPointerProperties;
        private final Rect mTmpRect;
        private Region mTouchRegion;

        @NonNull
        private final Consumer<Region> mTouchRegionConsumer;

        private TaskResizeInputEventReceiver(@NonNull Context context, @NonNull InputChannel inputChannel, @NonNull DragPositioningCallback dragPositioningCallback, @NonNull Handler handler, @NonNull Choreographer choreographer, @NonNull Supplier<Size> supplier, @NonNull Consumer<Region> consumer, @NonNull Consumer<MotionEvent> consumer2, @Nullable Runnable runnable) {
            super(inputChannel, handler.getLooper());
            this.mTmpPointerProperties = new MotionEvent.PointerProperties();
            this.mTmpRect = new Rect();
            this.mLastCursorType = 1000;
            this.mDragPointerId = -1;
            this.mContext = context;
            this.mInputManager = (InputManager) context.getSystemService(InputManager.class);
            this.mCallback = dragPositioningCallback;
            this.mChoreographer = choreographer;
            DragResizeInputListener$TaskResizeInputEventReceiver$$ExternalSyntheticLambda0 dragResizeInputListener$TaskResizeInputEventReceiver$$ExternalSyntheticLambda0 = new DragResizeInputListener$TaskResizeInputEventReceiver$$ExternalSyntheticLambda0();
            dragResizeInputListener$TaskResizeInputEventReceiver$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.mConsumeBatchEventCallback = dragResizeInputListener$TaskResizeInputEventReceiver$$ExternalSyntheticLambda0;
            this.mDragDetector = new DragDetector(this, 0L, ViewConfiguration.get(context).getScaledTouchSlop());
            this.mDisplayLayoutSizeSupplier = supplier;
            this.mTouchRegionConsumer = consumer;
            this.mPreDragEventConduit = consumer2;
            this.mOnDisposed = runnable;
        }

        private boolean handleInputEvent(InputEvent inputEvent) {
            if (!(inputEvent instanceof MotionEvent)) {
                return false;
            }
            MotionEvent motionEvent = (MotionEvent) inputEvent;
            boolean z = this.mDragStarted;
            boolean zOnMotionEvent = this.mDragDetector.onMotionEvent(motionEvent);
            if (!((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) ? z : this.mDragStarted)) {
                this.mPreDragEventConduit.accept(motionEvent);
            }
            if (!z && this.mDragStarted) {
                int action = motionEvent.getAction();
                motionEvent.setAction(3);
                this.mPreDragEventConduit.accept(motionEvent);
                motionEvent.setAction(action);
            }
            return zOnMotionEvent;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(Choreographer.FrameData frameData) {
            this.mConsumeBatchEventScheduled = false;
            if (consumeBatchedInputEvents(frameData.getFrameTimeNanos())) {
                scheduleConsumeBatchEvent();
            }
        }

        private void scheduleConsumeBatchEvent() {
            if (this.mConsumeBatchEventScheduled) {
                return;
            }
            this.mChoreographer.postVsyncCallback(0, this.mConsumeBatchEventCallback);
            this.mConsumeBatchEventScheduled = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean shouldHandleEvent(MotionEvent motionEvent, Point point) {
            return this.mDragResizeWindowGeometry.shouldHandleEvent(motionEvent, point);
        }

        private void updateCursorType(MotionEvent motionEvent) {
            int i;
            if ((motionEvent.getSource() & 2) == 0) {
                return;
            }
            motionEvent.getPointerProperties(0, this.mTmpPointerProperties);
            int i2 = this.mTmpPointerProperties.toolType;
            if (i2 == 3 || i2 == 1) {
                int displayId = motionEvent.getDisplayId();
                int deviceId = motionEvent.getDeviceId();
                int i3 = this.mTmpPointerProperties.id;
                switch (this.mDragResizeWindowGeometry.calculateCtrlType(false, true, motionEvent.getX(), motionEvent.getY())) {
                    case 1:
                    case 2:
                        i = FlexibleUtils.FLEXIBLE_SYSTEM_EVENT_THERMAL_LEVEL_14;
                        break;
                    case 3:
                    case 7:
                    default:
                        i = 1000;
                        break;
                    case 4:
                    case 8:
                        i = 1015;
                        break;
                    case 5:
                    case 10:
                        i = Transitions.TRANSIT_TASK_FRAGMENT_DRAG_RESIZE;
                        break;
                    case 6:
                    case 9:
                        i = Transitions.TRANSIT_PIP_BOUNDS_CHANGE;
                        break;
                }
                int i4 = this.mLastCursorType;
                if (i4 == i && i == 1000) {
                    return;
                }
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_DESKTOP_MODE_enabled[1]) {
                    ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, 2613953847014407996L, 20L, DragResizeInputListener.TAG, Long.valueOf(i4), Long.valueOf(i));
                }
                this.mInputManager.setPointerIcon(PointerIcon.getSystemIcon(this.mContext, i), displayId, deviceId, i3, getToken());
                this.mLastCursorType = i;
            }
        }

        private void updateInputSinkRegionForDrag(Rect rect) {
            this.mTmpRect.set(rect);
            Size size = this.mDisplayLayoutSizeSupplier.get();
            int i = rect.left;
            Region region = new Region(-i, -rect.top, size.getWidth() + (-i), size.getHeight() + (-rect.top));
            this.mTmpRect.offsetTo(0, 0);
            region.op(this.mTmpRect, Region.Op.DIFFERENCE);
            this.mTouchRegionConsumer.accept(region);
        }

        public void dispose() {
            super.dispose();
            Runnable runnable = this.mOnDisposed;
            if (runnable != null) {
                runnable.run();
            }
        }

        @NonNull
        public Region getCornersRegion() {
            Region region = new Region();
            this.mDragResizeWindowGeometry.union(region);
            return region;
        }

        public DragResizeWindowGeometry getGeometry() {
            return this.mDragResizeWindowGeometry;
        }

        /* JADX WARN: Removed duplicated region for block: B:30:0x0065  */
        @Override // com.android.wm.shell.windowdecor.DragDetector.MotionEventHandler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean handleMotionEvent(android.view.View r19, android.view.MotionEvent r20) {
            /*
                Method dump skipped, instructions count: 305
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.DragResizeInputListener.TaskResizeInputEventReceiver.handleMotionEvent(android.view.View, android.view.MotionEvent):boolean");
        }

        public boolean isHandlingEvents() {
            return this.mShouldHandleEvents;
        }

        public void onBatchedInputEventPending(int i) {
            scheduleConsumeBatchEvent();
        }

        public void onInputEvent(InputEvent inputEvent) {
            finishInputEvent(inputEvent, handleInputEvent(inputEvent));
        }

        public void setGeometry(@NonNull DragResizeWindowGeometry dragResizeWindowGeometry) {
            this.mDragResizeWindowGeometry = dragResizeWindowGeometry;
        }

        public void setTouchRegion(@NonNull Region region) {
            this.mTouchRegion = region;
        }

        public void setTouchSlop(int i) {
            this.mDragDetector.setTouchSlop(i);
        }

        public /* synthetic */ TaskResizeInputEventReceiver(Context context, InputChannel inputChannel, DragPositioningCallback dragPositioningCallback, Handler handler, Choreographer choreographer, DragResizeInputListener$$ExternalSyntheticLambda3 dragResizeInputListener$$ExternalSyntheticLambda3, DragResizeInputListener$$ExternalSyntheticLambda4 dragResizeInputListener$$ExternalSyntheticLambda4, Consumer consumer, Runnable runnable) {
            this(context, inputChannel, dragPositioningCallback, handler, choreographer, (Supplier<Size>) dragResizeInputListener$$ExternalSyntheticLambda3, (Consumer<Region>) dragResizeInputListener$$ExternalSyntheticLambda4, (Consumer<MotionEvent>) consumer, runnable);
        }
    }

    public DragResizeInputListener(Context context, IWindowSession iWindowSession, @ShellMainThread ShellExecutor shellExecutor, @ShellBackgroundThread ShellExecutor shellExecutor2, ActivityManager.RunningTaskInfo runningTaskInfo, Handler handler, Choreographer choreographer, int i, SurfaceControl surfaceControl, DragPositioningCallback dragPositioningCallback, Supplier<SurfaceControl.Builder> supplier, Supplier<SurfaceControl.Transaction> supplier2, DisplayController displayController, Consumer<MotionEvent> consumer) {
        this(context, iWindowSession, shellExecutor, shellExecutor2, runningTaskInfo, handler, choreographer, i, surfaceControl, dragPositioningCallback, supplier, supplier2, displayController, consumer, null, null);
    }
}
