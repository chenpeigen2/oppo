package com.oplus.particlesystemcore;

import android.content.Context;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.udfps.NormalizedTouchData$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class VFXPTSSurfaceView extends SurfaceView implements SurfaceHolder.Callback, Choreographer.FrameCallback {
    private static final String TAG = "VFXPTSSurfaceView";
    protected Context mContext;
    private final ArrayList<Runnable> mCustomEventQueue;
    protected boolean mEnableSizeChange;
    protected boolean mEnableVSync;
    protected long mLastTickInNanoSeconds;
    private boolean mMultipleTouchEnabled;
    protected PTSThread mPTSThread;
    protected String mPTSThreadName;
    protected boolean mPTSThreadRunning;
    protected volatile boolean mPaused;
    private int mSurfaceViewHeight;
    private int mSurfaceViewWidth;
    private boolean mTouchEnable;
    private final ArrayList<Runnable> mTouchEventQueue;
    private final ArrayList<Runnable> mTouchMoveEventQueue;
    protected VFXPTSRender mVFXRenderer;
    protected volatile boolean mVSyncSignaled;
    private SurfaceHolder surfaceHolder;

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
            super(VFXPTSSurfaceView.this.mPTSThreadName);
            this.mCustomEvent = null;
            this.mTouchEvent = null;
            this.mTouchMoveEvent = null;
            this.mSurface = surface;
            this.mControl = new Object();
            this.mEventControl = new Object();
        }

        public final boolean queueEvent(Runnable runnable, EventType eventType) {
            if (VFXPTSSurfaceView.this.mPaused && eventType != EventType.Exit) {
                return false;
            }
            if (runnable == null) {
                Log.e(VFXPTSSurfaceView.TAG, "queueEvent error: r must not be null");
                return false;
            }
            synchronized (this.mControl) {
                try {
                    if (eventType == EventType.Custom) {
                        VFXPTSSurfaceView.this.mCustomEventQueue.add(runnable);
                    } else if (eventType == EventType.Touch) {
                        VFXPTSSurfaceView.this.mTouchEventQueue.add(runnable);
                    } else {
                        EventType eventType2 = EventType.TouchMove;
                        VFXPTSSurfaceView vFXPTSSurfaceView = VFXPTSSurfaceView.this;
                        if (eventType == eventType2) {
                            vFXPTSSurfaceView.mTouchMoveEventQueue.add(runnable);
                        } else {
                            vFXPTSSurfaceView.mCustomEventQueue.add(runnable);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }

        /* JADX WARN: Code restructure failed: missing block: B:60:0x00f3, code lost:
        
            r0 = r6.this$0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x00f7, code lost:
        
            if (r0.mPTSThreadRunning != false) goto L77;
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x00f9, code lost:
        
            android.util.Log.d(com.oplus.particlesystemcore.VFXPTSSurfaceView.TAG, "PTSThread exiting---" + r6.this$0.getThreadInfo());
         */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x0116, code lost:
        
            r0.mVFXRenderer.onDrawFrame();
            r6.this$0.mVSyncSignaled = false;
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() {
            /*
                Method dump skipped, instructions count: 326
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.particlesystemcore.VFXPTSSurfaceView.PTSThread.run():void");
        }

        public final void threadWakeUp() {
            synchronized (this.mControl) {
                this.mControl.notifyAll();
            }
        }
    }

    public static /* synthetic */ void $r8$lambda$5jJekAglSEVGT3D1U9YFznBeRLU(VFXPTSSurfaceView vFXPTSSurfaceView, int i, float f, float f2) {
        ExifInterface$$ExternalSyntheticOutline1.m(i, "VFX--------------------ACTION_POINTER_DOWN--------------------idPointerDown: ", TAG);
        vFXPTSSurfaceView.mVFXRenderer.handleActionPointerDown(i, f, f2);
    }

    public static /* synthetic */ void $r8$lambda$UX4CJUgdtMvrZIH7zfGQ40AglNQ(VFXPTSSurfaceView vFXPTSSurfaceView, int i, float f, float f2) {
        ChildHelper$$ExternalSyntheticOutline0.m(f2, TAG, NormalizedTouchData$$ExternalSyntheticOutline0.m(f, i, "idUp:", " X:", "  Y:"));
        vFXPTSSurfaceView.mVFXRenderer.handleActionUp(i, f, f2);
    }

    public static /* synthetic */ void $r8$lambda$XuluOmoAdzjDQF45umpuIPg96UI(VFXPTSSurfaceView vFXPTSSurfaceView, int[] iArr, float[] fArr, float[] fArr2) {
        Log.d(TAG, "VFX--------------------ACTION_CANCEL--------------------idsCancel: " + Arrays.toString(iArr));
        vFXPTSSurfaceView.mVFXRenderer.handleActionCancel(iArr, fArr, fArr2);
    }

    /* renamed from: $r8$lambda$Ye_wLOsPWL7-Y8qm8krzniiqv64, reason: not valid java name */
    public static /* synthetic */ void m10091$r8$lambda$Ye_wLOsPWL7Y8qm8krzniiqv64(VFXPTSSurfaceView vFXPTSSurfaceView, int i, float f, float f2) {
        ChildHelper$$ExternalSyntheticOutline0.m(f2, TAG, NormalizedTouchData$$ExternalSyntheticOutline0.m(f, i, "idDown:", " X:", "  Y:"));
        vFXPTSSurfaceView.mVFXRenderer.handleActionDown(i, f, f2);
    }

    public static /* synthetic */ void $r8$lambda$YnS9WabO3kgKTBp3oKuFzK1FA7o(VFXPTSSurfaceView vFXPTSSurfaceView, int i, int i2, float f, float f2) {
        ExifInterface$$ExternalSyntheticOutline1.m(i, "VFX--------------------ACTION_POINTER_UP--------------------indexPointUp: ", TAG);
        vFXPTSSurfaceView.mVFXRenderer.handleActionUp(i2, f, f2);
    }

    public VFXPTSSurfaceView(Context context) {
        super(context, null);
        this.mSurfaceViewWidth = 0;
        this.mSurfaceViewHeight = 0;
        this.mContext = null;
        this.mPTSThreadName = "PTSSVThread";
        this.mPTSThread = null;
        this.mPTSThreadRunning = false;
        this.mTouchEnable = false;
        this.mMultipleTouchEnabled = false;
        this.mVFXRenderer = null;
        this.mPaused = false;
        this.mEnableVSync = true;
        this.mVSyncSignaled = false;
        this.mEnableSizeChange = true;
        this.mTouchEventQueue = new ArrayList<>();
        this.mTouchMoveEventQueue = new ArrayList<>();
        this.mCustomEventQueue = new ArrayList<>();
        initialize$1(context);
    }

    public void disableChoreographer() {
        Log.d(TAG, "PTS-------disableChoreographer");
        this.mEnableVSync = false;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        VFXPTSRender vFXPTSRender;
        if (!this.mEnableVSync || this.mPaused) {
            return;
        }
        this.mVSyncSignaled = true;
        if (!this.mPTSThreadRunning || (vFXPTSRender = this.mVFXRenderer) == null) {
            Log.d(TAG, "Cancel doFrame");
            return;
        }
        vFXPTSRender.vsyncTickUpdate();
        this.mPTSThread.threadWakeUp();
        Choreographer.getInstance().postFrameCallback(this);
    }

    public void enableChoreographer() {
        this.mEnableVSync = true;
    }

    public String getThreadInfo() {
        return DebugInfo$$ExternalSyntheticOutline0.m(new StringBuilder(" TName:"), this.mPTSThreadName, VFXPTSRender.PTSEngineVERSION);
    }

    public VFXPTSRender getVFXRenderer() {
        return this.mVFXRenderer;
    }

    public final void initialize$1(Context context) {
        this.mContext = context;
        this.mPaused = false;
        this.mEnableSizeChange = true;
        this.mEnableVSync = true;
        this.mVSyncSignaled = false;
        SurfaceHolder holder = getHolder();
        this.surfaceHolder = holder;
        holder.addCallback(this);
        setZOrderOnTop(true);
        this.surfaceHolder.setFormat(-3);
    }

    public boolean isVFXPaused() {
        return this.mPaused;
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
                VFXPTSSurfaceView$$ExternalSyntheticLambda2 vFXPTSSurfaceView$$ExternalSyntheticLambda2 = new VFXPTSSurfaceView$$ExternalSyntheticLambda2(i);
                vFXPTSSurfaceView$$ExternalSyntheticLambda2.f$0 = this;
                vFXPTSSurfaceView$$ExternalSyntheticLambda2.f$1 = pointerId;
                vFXPTSSurfaceView$$ExternalSyntheticLambda2.f$2 = f;
                vFXPTSSurfaceView$$ExternalSyntheticLambda2.f$3 = f2;
                VarHandle.storeStoreFence();
                queueTouchEvent(vFXPTSSurfaceView$$ExternalSyntheticLambda2);
            } else {
                while (true) {
                    if (i >= pointerCount) {
                        break;
                    }
                    if (iArr[i] == 0) {
                        VFXPTSSurfaceView$$ExternalSyntheticLambda2 vFXPTSSurfaceView$$ExternalSyntheticLambda22 = new VFXPTSSurfaceView$$ExternalSyntheticLambda2(i3);
                        vFXPTSSurfaceView$$ExternalSyntheticLambda22.f$0 = this;
                        vFXPTSSurfaceView$$ExternalSyntheticLambda22.f$1 = pointerId;
                        vFXPTSSurfaceView$$ExternalSyntheticLambda22.f$2 = f;
                        vFXPTSSurfaceView$$ExternalSyntheticLambda22.f$3 = f2;
                        VarHandle.storeStoreFence();
                        queueTouchEvent(vFXPTSSurfaceView$$ExternalSyntheticLambda22);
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
                        VFXPTSSurfaceView$$ExternalSyntheticLambda2 vFXPTSSurfaceView$$ExternalSyntheticLambda23 = new VFXPTSSurfaceView$$ExternalSyntheticLambda2(i5);
                        vFXPTSSurfaceView$$ExternalSyntheticLambda23.f$0 = this;
                        vFXPTSSurfaceView$$ExternalSyntheticLambda23.f$1 = pointerId2;
                        vFXPTSSurfaceView$$ExternalSyntheticLambda23.f$2 = x;
                        vFXPTSSurfaceView$$ExternalSyntheticLambda23.f$3 = y;
                        VarHandle.storeStoreFence();
                        queueTouchEvent(vFXPTSSurfaceView$$ExternalSyntheticLambda23);
                    } else if (action == 6) {
                        int action3 = motionEvent.getAction() >> 8;
                        if (this.mMultipleTouchEnabled || action3 == 0) {
                            int pointerId3 = motionEvent.getPointerId(action3);
                            float x2 = motionEvent.getX(action3);
                            float y2 = motionEvent.getY(action3);
                            VFXPTSSurfaceView$$ExternalSyntheticLambda5 vFXPTSSurfaceView$$ExternalSyntheticLambda5 = new VFXPTSSurfaceView$$ExternalSyntheticLambda5();
                            vFXPTSSurfaceView$$ExternalSyntheticLambda5.f$0 = this;
                            vFXPTSSurfaceView$$ExternalSyntheticLambda5.f$1 = action3;
                            vFXPTSSurfaceView$$ExternalSyntheticLambda5.f$2 = pointerId3;
                            vFXPTSSurfaceView$$ExternalSyntheticLambda5.f$3 = x2;
                            vFXPTSSurfaceView$$ExternalSyntheticLambda5.f$4 = y2;
                            VarHandle.storeStoreFence();
                            queueTouchEvent(vFXPTSSurfaceView$$ExternalSyntheticLambda5);
                        }
                    }
                } else if (this.mMultipleTouchEnabled) {
                    VFXPTSSurfaceView$$ExternalSyntheticLambda3 vFXPTSSurfaceView$$ExternalSyntheticLambda3 = new VFXPTSSurfaceView$$ExternalSyntheticLambda3(i5);
                    vFXPTSSurfaceView$$ExternalSyntheticLambda3.f$0 = this;
                    vFXPTSSurfaceView$$ExternalSyntheticLambda3.f$1 = iArr;
                    vFXPTSSurfaceView$$ExternalSyntheticLambda3.f$2 = fArr;
                    vFXPTSSurfaceView$$ExternalSyntheticLambda3.f$3 = fArr2;
                    VarHandle.storeStoreFence();
                    queueTouchEvent(vFXPTSSurfaceView$$ExternalSyntheticLambda3);
                } else {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= pointerCount) {
                            break;
                        }
                        if (iArr[i6] == 0) {
                            float[] fArr3 = {fArr[i6]};
                            float[] fArr4 = {fArr2[i6]};
                            VFXPTSSurfaceView$$ExternalSyntheticLambda3 vFXPTSSurfaceView$$ExternalSyntheticLambda32 = new VFXPTSSurfaceView$$ExternalSyntheticLambda3(i3);
                            vFXPTSSurfaceView$$ExternalSyntheticLambda32.f$0 = this;
                            vFXPTSSurfaceView$$ExternalSyntheticLambda32.f$1 = new int[]{0};
                            vFXPTSSurfaceView$$ExternalSyntheticLambda32.f$2 = fArr3;
                            vFXPTSSurfaceView$$ExternalSyntheticLambda32.f$3 = fArr4;
                            VarHandle.storeStoreFence();
                            queueTouchEvent(vFXPTSSurfaceView$$ExternalSyntheticLambda32);
                            break;
                        }
                        i6++;
                    }
                }
            } else if (this.mMultipleTouchEnabled) {
                VFXPTSSurfaceView$$ExternalSyntheticLambda3 vFXPTSSurfaceView$$ExternalSyntheticLambda33 = new VFXPTSSurfaceView$$ExternalSyntheticLambda3(i4);
                vFXPTSSurfaceView$$ExternalSyntheticLambda33.f$0 = this;
                vFXPTSSurfaceView$$ExternalSyntheticLambda33.f$1 = iArr;
                vFXPTSSurfaceView$$ExternalSyntheticLambda33.f$2 = fArr;
                vFXPTSSurfaceView$$ExternalSyntheticLambda33.f$3 = fArr2;
                VarHandle.storeStoreFence();
                queueTouchMoveEvent(vFXPTSSurfaceView$$ExternalSyntheticLambda33);
            } else {
                int i7 = 0;
                while (true) {
                    if (i7 >= pointerCount) {
                        break;
                    }
                    if (iArr[i7] == 0) {
                        float[] fArr5 = {fArr[i7]};
                        float[] fArr6 = {fArr2[i7]};
                        VFXPTSSurfaceView$$ExternalSyntheticLambda3 vFXPTSSurfaceView$$ExternalSyntheticLambda34 = new VFXPTSSurfaceView$$ExternalSyntheticLambda3(i);
                        vFXPTSSurfaceView$$ExternalSyntheticLambda34.f$0 = this;
                        vFXPTSSurfaceView$$ExternalSyntheticLambda34.f$1 = new int[]{0};
                        vFXPTSSurfaceView$$ExternalSyntheticLambda34.f$2 = fArr5;
                        vFXPTSSurfaceView$$ExternalSyntheticLambda34.f$3 = fArr6;
                        VarHandle.storeStoreFence();
                        queueTouchMoveEvent(vFXPTSSurfaceView$$ExternalSyntheticLambda34);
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
                VFXPTSSurfaceView$$ExternalSyntheticLambda2 vFXPTSSurfaceView$$ExternalSyntheticLambda24 = new VFXPTSSurfaceView$$ExternalSyntheticLambda2(i4);
                vFXPTSSurfaceView$$ExternalSyntheticLambda24.f$0 = this;
                vFXPTSSurfaceView$$ExternalSyntheticLambda24.f$1 = pointerId4;
                vFXPTSSurfaceView$$ExternalSyntheticLambda24.f$2 = f3;
                vFXPTSSurfaceView$$ExternalSyntheticLambda24.f$3 = f4;
                VarHandle.storeStoreFence();
                queueTouchEvent(vFXPTSSurfaceView$$ExternalSyntheticLambda24);
            } else {
                while (true) {
                    if (i >= pointerCount) {
                        break;
                    }
                    if (iArr[i] == 0) {
                        VFXPTSSurfaceView$$ExternalSyntheticLambda2 vFXPTSSurfaceView$$ExternalSyntheticLambda25 = new VFXPTSSurfaceView$$ExternalSyntheticLambda2(4);
                        vFXPTSSurfaceView$$ExternalSyntheticLambda25.f$0 = this;
                        vFXPTSSurfaceView$$ExternalSyntheticLambda25.f$1 = pointerId4;
                        vFXPTSSurfaceView$$ExternalSyntheticLambda25.f$2 = f3;
                        vFXPTSSurfaceView$$ExternalSyntheticLambda25.f$3 = f4;
                        VarHandle.storeStoreFence();
                        queueTouchMoveEvent(vFXPTSSurfaceView$$ExternalSyntheticLambda25);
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
        Log.d(TAG, "queueEvent: PTSThread is null");
        return false;
    }

    public boolean queueTouchEvent(Runnable runnable) {
        PTSThread pTSThread = this.mPTSThread;
        if (pTSThread != null) {
            return pTSThread.queueEvent(runnable, EventType.Touch);
        }
        Log.d(TAG, "queueTouchEvent: PTSThread is null");
        return false;
    }

    public boolean queueTouchMoveEvent(Runnable runnable) {
        PTSThread pTSThread = this.mPTSThread;
        if (pTSThread != null) {
            return pTSThread.queueEvent(runnable, EventType.TouchMove);
        }
        Log.d(TAG, "queueTouchMoveEvent: PTSThread is null");
        return false;
    }

    public void quitRendering() {
        this.mPTSThreadRunning = false;
        PTSThread pTSThread = this.mPTSThread;
        if (pTSThread == null) {
            Log.i(TAG, "quitRendering: PTSThread is null");
            return;
        }
        int i = PTSThread.$r8$clinit;
        Log.d(TAG, "notify PTSThread exit");
        VFXPTSSurfaceView.this.mPaused = false;
        pTSThread.threadWakeUp();
    }

    public void resume() {
        this.mPaused = false;
        PTSThread pTSThread = this.mPTSThread;
        if (pTSThread == null) {
            Log.d(TAG, "Resume -PTSThread hasn't launch");
            return;
        }
        pTSThread.threadWakeUp();
        Choreographer.getInstance().postFrameCallback(this);
        Log.d(TAG, "Resume");
    }

    public void setBindCoreId(int i) {
        if (this.mVFXRenderer != null) {
            ExifInterface$$ExternalSyntheticOutline1.m(i, "BindCoreId: ", TAG);
            this.mVFXRenderer.setIdOfCPUBind(i);
        }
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

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        PTSThread pTSThread = new PTSThread(surfaceHolder.getSurface());
        this.mPTSThread = pTSThread;
        pTSThread.start();
        this.mPTSThreadRunning = true;
        Log.d(TAG, "surfaceCreated" + getThreadInfo());
        if (this.mEnableVSync) {
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        Log.d(TAG, "surfaceDestroyed [PTSEngine-0.1.14]");
        quitRendering();
    }

    public VFXPTSSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mSurfaceViewWidth = 0;
        this.mSurfaceViewHeight = 0;
        this.mContext = null;
        this.mPTSThreadName = "PTSSVThread";
        this.mPTSThread = null;
        this.mPTSThreadRunning = false;
        this.mTouchEnable = false;
        this.mMultipleTouchEnabled = false;
        this.mVFXRenderer = null;
        this.mPaused = false;
        this.mEnableVSync = true;
        this.mVSyncSignaled = false;
        this.mEnableSizeChange = true;
        this.mTouchEventQueue = new ArrayList<>();
        this.mTouchMoveEventQueue = new ArrayList<>();
        this.mCustomEventQueue = new ArrayList<>();
        initialize$1(context);
    }

    public VFXPTSSurfaceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mSurfaceViewWidth = 0;
        this.mSurfaceViewHeight = 0;
        this.mContext = null;
        this.mPTSThreadName = "PTSSVThread";
        this.mPTSThread = null;
        this.mPTSThreadRunning = false;
        this.mTouchEnable = false;
        this.mMultipleTouchEnabled = false;
        this.mVFXRenderer = null;
        this.mPaused = false;
        this.mEnableVSync = true;
        this.mVSyncSignaled = false;
        this.mEnableSizeChange = true;
        this.mTouchEventQueue = new ArrayList<>();
        this.mTouchMoveEventQueue = new ArrayList<>();
        this.mCustomEventQueue = new ArrayList<>();
        initialize$1(context);
    }
}
