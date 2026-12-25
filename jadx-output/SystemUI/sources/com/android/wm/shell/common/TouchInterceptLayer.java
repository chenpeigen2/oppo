package com.android.wm.shell.common;

import android.os.Binder;
import android.os.IBinder;
import android.os.Looper;
import android.view.DragEvent;
import android.view.IWindowSession;
import android.view.InputChannel;
import android.view.InputEvent;
import android.view.InputEventReceiver;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.View;
import android.view.WindowInputChannelParams;
import android.view.WindowManagerGlobal;
import android.window.InputTransferToken;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TouchInterceptLayer {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "TouchInterceptLayer";
    private IBinder clientToken;
    private View.OnDragListener dragListener;
    private InputChannel inputChannel;
    private InputEventReceiver inputEventReceiver;
    private SurfaceControl layerLeash;
    private final String name;
    private View.OnTouchListener touchListener;

    public /* synthetic */ TouchInterceptLayer(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? TAG : str);
    }

    public final View.OnDragListener getDragListener() {
        return this.dragListener;
    }

    public final String getName() {
        return this.name;
    }

    public final View.OnTouchListener getTouchListener() {
        return this.touchListener;
    }

    public final void hide() {
        if (this.layerLeash != null) {
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            SurfaceControl surfaceControl = this.layerLeash;
            surfaceControl.getClass();
            transaction.hide(surfaceControl).apply();
        }
    }

    public final void inflate(SurfaceControl surfaceControl, int i) {
        this.clientToken = new Binder();
        SurfaceControl surfaceControlBuild = new SurfaceControl.Builder().setContainerLayer().setName(this.name).setCallsite(this.name + " [TouchInterceptLayer.inflate]").setParent(surfaceControl).build();
        this.layerLeash = surfaceControlBuild;
        IWindowSession windowSession = WindowManagerGlobal.getWindowSession();
        InputTransferToken inputTransferToken = new InputTransferToken();
        WindowInputChannelParams windowInputChannelParams = new WindowInputChannelParams();
        windowInputChannelParams.displayId = i;
        windowInputChannelParams.surface = surfaceControlBuild;
        windowInputChannelParams.clientToken = this.clientToken;
        windowInputChannelParams.inputTransferToken = inputTransferToken;
        windowInputChannelParams.type = 2038;
        windowInputChannelParams.flags = 8;
        windowInputChannelParams.privateFlags = 536870912;
        windowInputChannelParams.inputHandleName = this.name;
        InputChannel inputChannelGrantInputChannel = windowSession.grantInputChannel(windowInputChannelParams);
        this.inputChannel = inputChannelGrantInputChannel;
        this.inputEventReceiver = new InputEventReceiver(inputChannelGrantInputChannel, Looper.myLooper()) { // from class: com.android.wm.shell.common.TouchInterceptLayer.inflate.1
            public void onDragEvent(boolean z, float f, float f2, int i2) {
                DragEvent dragEventObtain = DragEvent.obtain(z ? 6 : 5, f, f2, 0.0f, 0.0f, i2, 0, null, null, null, null, null, false);
                View.OnDragListener dragListener = TouchInterceptLayer.this.getDragListener();
                if (dragListener != null) {
                    dragListener.onDrag(null, dragEventObtain);
                }
            }

            public void onInputEvent(InputEvent inputEvent) {
                View.OnTouchListener touchListener;
                if ((inputEvent instanceof MotionEvent) && (touchListener = TouchInterceptLayer.this.getTouchListener()) != null) {
                    touchListener.onTouch(null, (MotionEvent) inputEvent);
                }
                super.onInputEvent(inputEvent);
            }
        };
    }

    public final void release() {
        InputEventReceiver inputEventReceiver = this.inputEventReceiver;
        if (inputEventReceiver != null) {
            inputEventReceiver.dispose();
        }
        this.inputEventReceiver = null;
        if (this.layerLeash != null) {
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            SurfaceControl surfaceControl = this.layerLeash;
            surfaceControl.getClass();
            transaction.remove(surfaceControl);
            transaction.apply();
            this.layerLeash = null;
        }
        if (this.clientToken != null) {
            WindowManagerGlobal.getWindowSession().remove(this.clientToken);
            this.clientToken = null;
        }
        this.touchListener = null;
        this.dragListener = null;
    }

    public final void setDragListener(View.OnDragListener onDragListener) {
        this.dragListener = onDragListener;
    }

    public final void setTouchListener(View.OnTouchListener onTouchListener) {
        this.touchListener = onTouchListener;
    }

    public final void show(int i) {
        if (this.layerLeash != null) {
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            SurfaceControl surfaceControl = this.layerLeash;
            surfaceControl.getClass();
            SurfaceControl.Transaction layer = transaction.setLayer(surfaceControl, i);
            SurfaceControl surfaceControl2 = this.layerLeash;
            surfaceControl2.getClass();
            SurfaceControl.Transaction crop = layer.setCrop(surfaceControl2, null);
            SurfaceControl surfaceControl3 = this.layerLeash;
            surfaceControl3.getClass();
            crop.show(surfaceControl3).apply();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public TouchInterceptLayer(String str) {
        this.name = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TouchInterceptLayer() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
