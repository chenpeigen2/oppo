package com.oplus.particlesystemcore;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.udfps.NormalizedTouchData$$ExternalSyntheticOutline0;
import com.oplus.channel.client.data.Action;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class VFXPTSTextureView extends TextureView implements TextureView.SurfaceTextureListener, Choreographer.FrameCallback {
    private static final String TAG = "VFXPTSTextureView";
    protected Context mContext;
    private final ArrayList<Runnable> mCustomEventQueue;
    protected boolean mEnableSizeChange;
    private TextureViewEngineControl mEngineControl;
    protected long mLastTickInNanoSeconds;
    protected boolean mMultipleTouchEnabled;
    protected PTSThread mPTSThread;
    protected String mPTSThreadName;
    protected boolean mPTSThreadRunning;
    protected volatile boolean mPaused;
    private int mTextureViewHeight;
    private int mTextureViewWidth;
    protected boolean mTouchEnable;
    private final ArrayList<Runnable> mTouchEventQueue;
    private final ArrayList<Runnable> mTouchMoveEventQueue;
    protected VFXPTSRender mVFXRenderer;
    protected volatile boolean mVSyncSignaled;
    private Runnable mWakeUpPTSThreadRunnable;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class EventType {
        public static final /* synthetic */ EventType[] $VALUES;
        public static final EventType Custom;
        public static final EventType Exit;
        public static final EventType Touch;
        public static final EventType TouchMove;

        static {
            EventType eventType = new EventType(LogUtil.TAG_CUSTOM, 0);
            Custom = eventType;
            EventType eventType2 = new EventType("Touch", 1);
            Touch = eventType2;
            EventType eventType3 = new EventType("TouchMove", 2);
            TouchMove = eventType3;
            EventType eventType4 = new EventType("Exit", 3);
            Exit = eventType4;
            $VALUES = new EventType[]{eventType, eventType2, eventType3, eventType4};
        }

        public static EventType valueOf(String str) {
            return (EventType) Enum.valueOf(EventType.class, str);
        }

        public static EventType[] values() {
            return (EventType[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PTSThread extends Thread {
        public static final /* synthetic */ int $r8$clinit = 0;
        public final Object mControl;
        public Runnable mCustomEvent;
        public final Object mEventControl;
        public final Surface mSurface;
        public Runnable mTouchEvent;
        public Runnable mTouchMoveEvent;

        public PTSThread(Surface surface) {
            super(VFXPTSTextureView.this.mPTSThreadName);
            this.mCustomEvent = null;
            this.mTouchEvent = null;
            this.mTouchMoveEvent = null;
            this.mSurface = surface;
            this.mControl = new Object();
            this.mEventControl = new Object();
        }

        public final boolean queueEvent(Runnable runnable, EventType eventType) {
            if (VFXPTSTextureView.this.mPaused && eventType != EventType.Exit) {
                return false;
            }
            if (runnable == null) {
                Log.e(VFXPTSTextureView.TAG, "queueEvent error: r must not be null");
                return false;
            }
            synchronized (this.mControl) {
                try {
                    if (eventType == EventType.Custom) {
                        VFXPTSTextureView.this.mCustomEventQueue.add(runnable);
                    } else if (eventType == EventType.Touch) {
                        VFXPTSTextureView.this.mTouchEventQueue.add(runnable);
                    } else {
                        EventType eventType2 = EventType.TouchMove;
                        VFXPTSTextureView vFXPTSTextureView = VFXPTSTextureView.this;
                        if (eventType == eventType2) {
                            vFXPTSTextureView.mTouchMoveEventQueue.add(runnable);
                        } else {
                            vFXPTSTextureView.mCustomEventQueue.add(runnable);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            Runnable runnable;
            VFXPTSTextureView vFXPTSTextureView = VFXPTSTextureView.this;
            vFXPTSTextureView.mVFXRenderer.onSurfaceCreated(this.mSurface, vFXPTSTextureView.mContext.getAssets());
            if (VFXPTSTextureView.this.mVFXRenderer.getNativeSceneHandle() == 0) {
                VFXPTSTextureView.this.mPTSThreadRunning = false;
            }
            while (true) {
                if (!VFXPTSTextureView.this.mPTSThreadRunning) {
                    break;
                }
                synchronized (this.mControl) {
                    while (true) {
                        try {
                            VFXPTSTextureView vFXPTSTextureView2 = VFXPTSTextureView.this;
                            if (!vFXPTSTextureView2.mPTSThreadRunning || (!vFXPTSTextureView2.mPaused && VFXPTSTextureView.this.mVSyncSignaled)) {
                                break;
                            }
                            VFXPTSTextureView.this.mVSyncSignaled = false;
                            try {
                                this.mControl.wait();
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                VFXPTSTextureView vFXPTSTextureView3 = VFXPTSTextureView.this;
                if (!vFXPTSTextureView3.mPTSThreadRunning) {
                    Log.d(VFXPTSTextureView.TAG, "GlThread quitting" + VFXPTSTextureView.this.getThreadInfo());
                    break;
                }
                if (!vFXPTSTextureView3.mCustomEventQueue.isEmpty()) {
                    synchronized (this.mEventControl) {
                        runnable = (Runnable) VFXPTSTextureView.this.mCustomEventQueue.remove(0);
                        this.mCustomEvent = runnable;
                    }
                    if (runnable != null) {
                        runnable.run();
                        this.mCustomEvent = null;
                    }
                }
                if (!VFXPTSTextureView.this.mTouchMoveEventQueue.isEmpty()) {
                    synchronized (this.mControl) {
                        this.mTouchMoveEvent = (Runnable) VFXPTSTextureView.this.mTouchMoveEventQueue.get(VFXPTSTextureView.this.mTouchMoveEventQueue.size() - 1);
                        VFXPTSTextureView.this.mTouchMoveEventQueue.clear();
                    }
                    Runnable runnable2 = this.mTouchMoveEvent;
                    if (runnable2 != null) {
                        runnable2.run();
                        this.mTouchMoveEvent = null;
                    }
                }
                if (!VFXPTSTextureView.this.mTouchEventQueue.isEmpty()) {
                    this.mTouchEvent = (Runnable) VFXPTSTextureView.this.mTouchEventQueue.remove(0);
                }
                Runnable runnable3 = this.mTouchEvent;
                if (runnable3 != null) {
                    runnable3.run();
                    this.mTouchEvent = null;
                }
                VFXPTSTextureView vFXPTSTextureView4 = VFXPTSTextureView.this;
                if (vFXPTSTextureView4.mPTSThreadRunning) {
                    vFXPTSTextureView4.mVFXRenderer.onDrawFrame();
                    VFXPTSTextureView.this.mVSyncSignaled = false;
                } else {
                    Log.d(VFXPTSTextureView.TAG, "GlThread exiting---" + VFXPTSTextureView.this.getThreadInfo());
                }
            }
            VFXPTSTextureView.this.mVFXRenderer.destroyRender();
            VFXPTSTextureView.this.mPTSThread = null;
            Log.d(VFXPTSTextureView.TAG, "PTSThread-------exited" + VFXPTSTextureView.this.getThreadInfo());
        }

        public final void threadWakeUp() {
            synchronized (this.mControl) {
                this.mControl.notifyAll();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface TextureViewEngineControl {
    }

    public static /* synthetic */ void $r8$lambda$5kEw9qIOB6qPlpprcvJrfAt6K9E(VFXPTSTextureView vFXPTSTextureView, int i, float f, float f2) {
        ChildHelper$$ExternalSyntheticOutline0.m(f2, TAG, NormalizedTouchData$$ExternalSyntheticOutline0.m(f, i, "idUp:", " X:", "  Y:"));
        vFXPTSTextureView.mVFXRenderer.handleActionUp(i, f, f2);
    }

    public static /* synthetic */ void $r8$lambda$ZgkfKyChsiyx6w4WvUETZTMRY10(VFXPTSTextureView vFXPTSTextureView, int[] iArr, float[] fArr, float[] fArr2) {
        Log.d(TAG, "VFX--------------------ACTION_CANCEL--------------------idsCancel: " + Arrays.toString(iArr));
        vFXPTSTextureView.mVFXRenderer.handleActionCancel(iArr, fArr, fArr2);
    }

    /* renamed from: $r8$lambda$hDXFpYFAfx9Vf4Ya-GYqBl8gp8w, reason: not valid java name */
    public static /* synthetic */ void m10092$r8$lambda$hDXFpYFAfx9Vf4YaGYqBl8gp8w(VFXPTSTextureView vFXPTSTextureView, int i, float f, float f2) {
        ChildHelper$$ExternalSyntheticOutline0.m(f2, TAG, NormalizedTouchData$$ExternalSyntheticOutline0.m(f, i, "idDown:", " X:", "  Y:"));
        vFXPTSTextureView.mVFXRenderer.handleActionDown(i, f, f2);
    }

    public static /* synthetic */ void $r8$lambda$jsEWURFHhx_XL5WD0GskIHKzSE8(VFXPTSTextureView vFXPTSTextureView, int i, int i2, float f, float f2) {
        ExifInterface$$ExternalSyntheticOutline1.m(i, "VFX--------------------ACTION_POINTER_UP--------------------indexPointUp: ", TAG);
        vFXPTSTextureView.mVFXRenderer.handleActionUp(i2, f, f2);
    }

    /* renamed from: $r8$lambda$yU8v9F1SmlksOakflEplte-KSfQ, reason: not valid java name */
    public static /* synthetic */ void m10093$r8$lambda$yU8v9F1SmlksOakflEplteKSfQ(VFXPTSTextureView vFXPTSTextureView, int i, float f, float f2) {
        ExifInterface$$ExternalSyntheticOutline1.m(i, "VFX--------------------ACTION_POINTER_DOWN--------------------idPointerDown: ", TAG);
        vFXPTSTextureView.mVFXRenderer.handleActionPointerDown(i, f, f2);
    }

    public VFXPTSTextureView(Context context) {
        super(context, null);
        this.mWakeUpPTSThreadRunnable = new Runnable() { // from class: com.oplus.particlesystemcore.VFXPTSTextureView.1
            @Override // java.lang.Runnable
            public final void run() {
                VFXPTSTextureView vFXPTSTextureView = VFXPTSTextureView.this;
                if (vFXPTSTextureView.mPTSThreadRunning) {
                    vFXPTSTextureView.mPTSThread.threadWakeUp();
                }
            }
        };
        this.mContext = null;
        this.mPTSThreadName = "PTSTVThread";
        this.mPTSThread = null;
        this.mPTSThreadRunning = false;
        this.mTouchEnable = false;
        this.mMultipleTouchEnabled = false;
        this.mVFXRenderer = null;
        this.mPaused = false;
        this.mVSyncSignaled = false;
        this.mEnableSizeChange = true;
        this.mTouchEventQueue = new ArrayList<>();
        this.mTouchMoveEventQueue = new ArrayList<>();
        this.mCustomEventQueue = new ArrayList<>();
        initialize(context);
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        if (this.mPaused) {
            return;
        }
        this.mVSyncSignaled = true;
        if (!this.mPTSThreadRunning || this.mVFXRenderer == null) {
            Log.d(TAG, "Cancel doFrame");
            return;
        }
        Trace.beginSection("PTSDoFrame");
        this.mVFXRenderer.vsyncTickUpdate();
        Choreographer.getInstance().postFrameCallback(this);
        Choreographer.getInstance().postCallback(3, this.mWakeUpPTSThreadRunnable, null);
        Trace.endSection();
    }

    public String getThreadInfo() {
        return DebugInfo$$ExternalSyntheticOutline0.m(new StringBuilder(" TName:"), this.mPTSThreadName, VFXPTSRender.PTSEngineVERSION);
    }

    public VFXPTSRender getVFXRenderer() {
        return this.mVFXRenderer;
    }

    public final void initialize(Context context) {
        setSurfaceTextureListener(this);
        setOpaque(false);
        this.mPaused = false;
        this.mEnableSizeChange = true;
        this.mVSyncSignaled = false;
        this.mContext = context;
    }

    public boolean isVFXPaused() {
        return this.mPaused;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        this.mTextureViewWidth = i;
        this.mTextureViewHeight = i2;
        if (surfaceTexture == null) {
            Log.e(TAG, "input SurfaceTexture is null");
            return;
        }
        PTSThread pTSThread = new PTSThread(new Surface(surfaceTexture));
        this.mPTSThread = pTSThread;
        pTSThread.start();
        this.mPTSThreadRunning = true;
        Log.d(TAG, "surfaceAvailable  W/H: " + i + "/" + i2 + getThreadInfo());
        registerVsyncCallBack("onSurfaceTextureAvailable");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Log.d(TAG, "surfaceDestroyed [PTSEngine-0.1.14]");
        quitRenderingThread();
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Log.d(TAG, "surfaceSizeChanged, W/H: " + i + "/" + i2 + getThreadInfo());
        PTSThread pTSThread = this.mPTSThread;
        if (pTSThread != null) {
            synchronized (pTSThread) {
                VFXPTSTextureView vFXPTSTextureView = VFXPTSTextureView.this;
                if (vFXPTSTextureView.mEnableSizeChange) {
                    vFXPTSTextureView.mTextureViewHeight = i2;
                    VFXPTSTextureView.this.mTextureViewWidth = i;
                    VFXPTSTextureView vFXPTSTextureView2 = VFXPTSTextureView.this;
                    vFXPTSTextureView2.mVFXRenderer.onSurfaceChanged(vFXPTSTextureView2.mTextureViewWidth, VFXPTSTextureView.this.mTextureViewHeight);
                }
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i = 0;
        if (!this.mTouchEnable) {
            return false;
        }
        int pointerCount = motionEvent.getPointerCount();
        int[] iArr = new int[pointerCount];
        float[] fArr = new float[pointerCount];
        float[] fArr2 = new float[pointerCount];
        for (int i2 = 0; i2 < pointerCount; i2++) {
            iArr[i2] = motionEvent.getPointerId(i2);
            fArr[i2] = motionEvent.getX(i2);
            fArr2[i2] = motionEvent.getY(i2);
        }
        int action = motionEvent.getAction() & 255;
        int i3 = 3;
        int i4 = 1;
        if (action == 0) {
            int pointerId = motionEvent.getPointerId(0);
            float f = fArr[0];
            float f2 = fArr2[0];
            if (this.mMultipleTouchEnabled) {
                VFXPTSTextureView$$ExternalSyntheticLambda2 vFXPTSTextureView$$ExternalSyntheticLambda2 = new VFXPTSTextureView$$ExternalSyntheticLambda2(i);
                vFXPTSTextureView$$ExternalSyntheticLambda2.f$0 = this;
                vFXPTSTextureView$$ExternalSyntheticLambda2.f$1 = pointerId;
                vFXPTSTextureView$$ExternalSyntheticLambda2.f$2 = f;
                vFXPTSTextureView$$ExternalSyntheticLambda2.f$3 = f2;
                VarHandle.storeStoreFence();
                queueTouchEvent(vFXPTSTextureView$$ExternalSyntheticLambda2);
            } else {
                while (true) {
                    if (i >= pointerCount) {
                        break;
                    }
                    if (iArr[i] == 0) {
                        VFXPTSTextureView$$ExternalSyntheticLambda2 vFXPTSTextureView$$ExternalSyntheticLambda22 = new VFXPTSTextureView$$ExternalSyntheticLambda2(i3);
                        vFXPTSTextureView$$ExternalSyntheticLambda22.f$0 = this;
                        vFXPTSTextureView$$ExternalSyntheticLambda22.f$1 = pointerId;
                        vFXPTSTextureView$$ExternalSyntheticLambda22.f$2 = f;
                        vFXPTSTextureView$$ExternalSyntheticLambda22.f$3 = f2;
                        VarHandle.storeStoreFence();
                        queueTouchEvent(vFXPTSTextureView$$ExternalSyntheticLambda22);
                        break;
                    }
                    i++;
                }
            }
        } else if (action != 1) {
            int i5 = 2;
            if (action != 2) {
                if (action != 3) {
                    if (action == 5) {
                        int action2 = motionEvent.getAction() >> 8;
                        int pointerId2 = motionEvent.getPointerId(action2);
                        float x = motionEvent.getX(action2);
                        float y = motionEvent.getY(action2);
                        VFXPTSTextureView$$ExternalSyntheticLambda2 vFXPTSTextureView$$ExternalSyntheticLambda23 = new VFXPTSTextureView$$ExternalSyntheticLambda2(i5);
                        vFXPTSTextureView$$ExternalSyntheticLambda23.f$0 = this;
                        vFXPTSTextureView$$ExternalSyntheticLambda23.f$1 = pointerId2;
                        vFXPTSTextureView$$ExternalSyntheticLambda23.f$2 = x;
                        vFXPTSTextureView$$ExternalSyntheticLambda23.f$3 = y;
                        VarHandle.storeStoreFence();
                        queueTouchEvent(vFXPTSTextureView$$ExternalSyntheticLambda23);
                    } else if (action == 6) {
                        int action3 = motionEvent.getAction() >> 8;
                        if (this.mMultipleTouchEnabled || action3 == 0) {
                            int pointerId3 = motionEvent.getPointerId(action3);
                            float x2 = motionEvent.getX(action3);
                            float y2 = motionEvent.getY(action3);
                            VFXPTSTextureView$$ExternalSyntheticLambda5 vFXPTSTextureView$$ExternalSyntheticLambda5 = new VFXPTSTextureView$$ExternalSyntheticLambda5();
                            vFXPTSTextureView$$ExternalSyntheticLambda5.f$0 = this;
                            vFXPTSTextureView$$ExternalSyntheticLambda5.f$1 = action3;
                            vFXPTSTextureView$$ExternalSyntheticLambda5.f$2 = pointerId3;
                            vFXPTSTextureView$$ExternalSyntheticLambda5.f$3 = x2;
                            vFXPTSTextureView$$ExternalSyntheticLambda5.f$4 = y2;
                            VarHandle.storeStoreFence();
                            queueTouchEvent(vFXPTSTextureView$$ExternalSyntheticLambda5);
                        }
                    }
                } else if (this.mMultipleTouchEnabled) {
                    VFXPTSTextureView$$ExternalSyntheticLambda3 vFXPTSTextureView$$ExternalSyntheticLambda3 = new VFXPTSTextureView$$ExternalSyntheticLambda3(i5);
                    vFXPTSTextureView$$ExternalSyntheticLambda3.f$0 = this;
                    vFXPTSTextureView$$ExternalSyntheticLambda3.f$1 = iArr;
                    vFXPTSTextureView$$ExternalSyntheticLambda3.f$2 = fArr;
                    vFXPTSTextureView$$ExternalSyntheticLambda3.f$3 = fArr2;
                    VarHandle.storeStoreFence();
                    queueTouchEvent(vFXPTSTextureView$$ExternalSyntheticLambda3);
                } else {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= pointerCount) {
                            break;
                        }
                        if (iArr[i6] == 0) {
                            float[] fArr3 = {fArr[i6]};
                            float[] fArr4 = {fArr2[i6]};
                            VFXPTSTextureView$$ExternalSyntheticLambda3 vFXPTSTextureView$$ExternalSyntheticLambda32 = new VFXPTSTextureView$$ExternalSyntheticLambda3(i3);
                            vFXPTSTextureView$$ExternalSyntheticLambda32.f$0 = this;
                            vFXPTSTextureView$$ExternalSyntheticLambda32.f$1 = new int[]{0};
                            vFXPTSTextureView$$ExternalSyntheticLambda32.f$2 = fArr3;
                            vFXPTSTextureView$$ExternalSyntheticLambda32.f$3 = fArr4;
                            VarHandle.storeStoreFence();
                            queueTouchEvent(vFXPTSTextureView$$ExternalSyntheticLambda32);
                            break;
                        }
                        i6++;
                    }
                }
            } else if (this.mMultipleTouchEnabled) {
                VFXPTSTextureView$$ExternalSyntheticLambda3 vFXPTSTextureView$$ExternalSyntheticLambda33 = new VFXPTSTextureView$$ExternalSyntheticLambda3(i4);
                vFXPTSTextureView$$ExternalSyntheticLambda33.f$0 = this;
                vFXPTSTextureView$$ExternalSyntheticLambda33.f$1 = iArr;
                vFXPTSTextureView$$ExternalSyntheticLambda33.f$2 = fArr;
                vFXPTSTextureView$$ExternalSyntheticLambda33.f$3 = fArr2;
                VarHandle.storeStoreFence();
                queueTouchMoveEvent(vFXPTSTextureView$$ExternalSyntheticLambda33);
            } else {
                int i7 = 0;
                while (true) {
                    if (i7 >= pointerCount) {
                        break;
                    }
                    if (iArr[i7] == 0) {
                        float[] fArr5 = {fArr[i7]};
                        float[] fArr6 = {fArr2[i7]};
                        VFXPTSTextureView$$ExternalSyntheticLambda3 vFXPTSTextureView$$ExternalSyntheticLambda34 = new VFXPTSTextureView$$ExternalSyntheticLambda3(i);
                        vFXPTSTextureView$$ExternalSyntheticLambda34.f$0 = this;
                        vFXPTSTextureView$$ExternalSyntheticLambda34.f$1 = new int[]{0};
                        vFXPTSTextureView$$ExternalSyntheticLambda34.f$2 = fArr5;
                        vFXPTSTextureView$$ExternalSyntheticLambda34.f$3 = fArr6;
                        VarHandle.storeStoreFence();
                        queueTouchMoveEvent(vFXPTSTextureView$$ExternalSyntheticLambda34);
                        break;
                    }
                    i7++;
                }
            }
        } else {
            int pointerId4 = motionEvent.getPointerId(0);
            float f3 = fArr[0];
            float f4 = fArr2[0];
            if (this.mMultipleTouchEnabled) {
                VFXPTSTextureView$$ExternalSyntheticLambda2 vFXPTSTextureView$$ExternalSyntheticLambda24 = new VFXPTSTextureView$$ExternalSyntheticLambda2(i4);
                vFXPTSTextureView$$ExternalSyntheticLambda24.f$0 = this;
                vFXPTSTextureView$$ExternalSyntheticLambda24.f$1 = pointerId4;
                vFXPTSTextureView$$ExternalSyntheticLambda24.f$2 = f3;
                vFXPTSTextureView$$ExternalSyntheticLambda24.f$3 = f4;
                VarHandle.storeStoreFence();
                queueTouchEvent(vFXPTSTextureView$$ExternalSyntheticLambda24);
            } else {
                while (true) {
                    if (i >= pointerCount) {
                        break;
                    }
                    if (iArr[i] == 0) {
                        VFXPTSTextureView$$ExternalSyntheticLambda2 vFXPTSTextureView$$ExternalSyntheticLambda25 = new VFXPTSTextureView$$ExternalSyntheticLambda2(4);
                        vFXPTSTextureView$$ExternalSyntheticLambda25.f$0 = this;
                        vFXPTSTextureView$$ExternalSyntheticLambda25.f$1 = pointerId4;
                        vFXPTSTextureView$$ExternalSyntheticLambda25.f$2 = f3;
                        vFXPTSTextureView$$ExternalSyntheticLambda25.f$3 = f4;
                        VarHandle.storeStoreFence();
                        queueTouchMoveEvent(vFXPTSTextureView$$ExternalSyntheticLambda25);
                        break;
                    }
                    i++;
                }
            }
        }
        return true;
    }

    public void pause() {
        Log.d(TAG, "Pause");
        this.mPaused = true;
    }

    public boolean queueEvent(Runnable runnable) {
        PTSThread pTSThread = this.mPTSThread;
        if (pTSThread != null) {
            return pTSThread.queueEvent(runnable, EventType.Custom);
        }
        Log.d(TAG, "queueEvent: GlThread is null");
        return false;
    }

    public boolean queueTouchEvent(Runnable runnable) {
        PTSThread pTSThread = this.mPTSThread;
        if (pTSThread != null) {
            return pTSThread.queueEvent(runnable, EventType.Touch);
        }
        Log.d(TAG, "queueTouchEvent: GlThread is null");
        return false;
    }

    public boolean queueTouchMoveEvent(Runnable runnable) {
        PTSThread pTSThread = this.mPTSThread;
        if (pTSThread != null) {
            return pTSThread.queueEvent(runnable, EventType.TouchMove);
        }
        Log.d(TAG, "queueTouchMoveEvent: GlThread is null");
        return false;
    }

    public void quitRenderingThread() {
        this.mPTSThreadRunning = false;
        PTSThread pTSThread = this.mPTSThread;
        if (pTSThread == null) {
            Log.i(TAG, "quitRenderingThread: Thread is null");
            return;
        }
        int i = PTSThread.$r8$clinit;
        Log.d(TAG, "notify GlThread exit");
        VFXPTSTextureView.this.mPaused = false;
        pTSThread.threadWakeUp();
    }

    public void registerVsyncCallBack(String str) {
        Log.d(TAG, "RegisterVsyncCallBack from " + str);
        Choreographer.getInstance().postFrameCallback(this);
    }

    public void resume() {
        this.mPaused = false;
        PTSThread pTSThread = this.mPTSThread;
        if (pTSThread == null) {
            Log.d(TAG, "Resume -Thread no launch");
            return;
        }
        pTSThread.threadWakeUp();
        registerVsyncCallBack(Action.LIFE_CIRCLE_VALUE_RESUME);
        Log.d(TAG, "Resume");
    }

    public void setBindCoreId(int i) {
        if (this.mVFXRenderer != null) {
            ExifInterface$$ExternalSyntheticOutline1.m(i, "BindCoreId: ", TAG);
            this.mVFXRenderer.setIdOfCPUBind(i);
        }
    }

    public void setTextureViewEngineControl(TextureViewEngineControl textureViewEngineControl) {
    }

    public void setTouchEnable(boolean z) {
        BluetoothUtils$$ExternalSyntheticOutline0.m("setTouchEnable: ", TAG, z);
        this.mTouchEnable = z;
    }

    public void setUiFirstFlag(int i) {
        if (this.mVFXRenderer != null) {
            ExifInterface$$ExternalSyntheticOutline1.m(i, "UiFirstFlag version: ", TAG);
            this.mVFXRenderer.setUiFirstOSVersion(i);
        }
    }

    public void setVFXRenderer(VFXPTSRender vFXPTSRender) {
        this.mVFXRenderer = vFXPTSRender;
    }

    public VFXPTSTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mWakeUpPTSThreadRunnable = new Runnable() { // from class: com.oplus.particlesystemcore.VFXPTSTextureView.1
            @Override // java.lang.Runnable
            public final void run() {
                VFXPTSTextureView vFXPTSTextureView = VFXPTSTextureView.this;
                if (vFXPTSTextureView.mPTSThreadRunning) {
                    vFXPTSTextureView.mPTSThread.threadWakeUp();
                }
            }
        };
        this.mContext = null;
        this.mPTSThreadName = "PTSTVThread";
        this.mPTSThread = null;
        this.mPTSThreadRunning = false;
        this.mTouchEnable = false;
        this.mMultipleTouchEnabled = false;
        this.mVFXRenderer = null;
        this.mPaused = false;
        this.mVSyncSignaled = false;
        this.mEnableSizeChange = true;
        this.mTouchEventQueue = new ArrayList<>();
        this.mTouchMoveEventQueue = new ArrayList<>();
        this.mCustomEventQueue = new ArrayList<>();
        initialize(context);
    }

    public VFXPTSTextureView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mWakeUpPTSThreadRunnable = new Runnable() { // from class: com.oplus.particlesystemcore.VFXPTSTextureView.1
            @Override // java.lang.Runnable
            public final void run() {
                VFXPTSTextureView vFXPTSTextureView = VFXPTSTextureView.this;
                if (vFXPTSTextureView.mPTSThreadRunning) {
                    vFXPTSTextureView.mPTSThread.threadWakeUp();
                }
            }
        };
        this.mContext = null;
        this.mPTSThreadName = "PTSTVThread";
        this.mPTSThread = null;
        this.mPTSThreadRunning = false;
        this.mTouchEnable = false;
        this.mMultipleTouchEnabled = false;
        this.mVFXRenderer = null;
        this.mPaused = false;
        this.mVSyncSignaled = false;
        this.mEnableSizeChange = true;
        this.mTouchEventQueue = new ArrayList<>();
        this.mTouchMoveEventQueue = new ArrayList<>();
        this.mCustomEventQueue = new ArrayList<>();
        initialize(context);
    }
}
