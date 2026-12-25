package com.android.wm.shell.transition;

import android.os.Process;
import android.os.SystemProperties;
import android.os.Trace;
import android.util.StatsEvent;
import android.util.StatsLog;
import android.view.Choreographer;
import android.view.WindowManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class TransitionJankTracker {
    private static final long ANIM_INTERVAL = 10000;
    private static final int BASE_MULTIPLE = 4;
    private static final int BASE_MULTIPLE_UNIT = 1000000;
    private static final long DEFAULT_FRAME_INTERVAL = 13000000;
    private static final String FEATURE_PROP = "persist.sys.transition.enable";
    private static final int MAX_FEATURE_THRESHOLD = 100;
    private static final int PLUS_MULTIPLE = 5;
    private static final int TASK_ANIMATION_ATOM_ID = 100150;
    public static final String TASK_OPERATION_ANIMATION_DESC = "task_transition_anim";
    private static volatile TransitionJankTracker sInstance;
    private int mWmShellProcessPid;
    private int mWmShellAnimThreadTid = 0;
    private long mLastAnimStartTime = 0;
    private long mTaskAnimDuration = 0;
    private AtomicBoolean mTaskAnimStarted = new AtomicBoolean(false);
    private Object mLock = new Object();
    private boolean mTransitionJankEnable = SystemProperties.getBoolean(FEATURE_PROP, true);
    private boolean mTaskAnimDropFrame = false;
    private boolean mFirstDoFrame = false;
    private long mLastDoFrameTime = 0;
    private long mLastVsyncId = 0;
    private int mTransitionMode = 0;
    private int mTaskAnimCount = 0;
    private String mTransitionType = WindowManager.transitTypeToString(0);
    private long mTaskAnimStartTime = 0;
    private long mTaskAnimEndTime = 0;
    private long mTaskAnimJankInterval = 0;

    private TransitionJankTracker() {
        this.mWmShellProcessPid = 0;
        this.mWmShellProcessPid = Process.myPid();
    }

    public static TransitionJankTracker getInstance() {
        if (sInstance == null) {
            synchronized (TransitionJankTracker.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new TransitionJankTracker();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    private void reportData(int i, long j, boolean z) {
        StatsEvent.Builder builderNewBuilder = StatsEvent.newBuilder();
        builderNewBuilder.setAtomId(TASK_ANIMATION_ATOM_ID);
        builderNewBuilder.writeInt(i);
        builderNewBuilder.writeInt(z ? 1 : 0);
        builderNewBuilder.writeInt(1);
        builderNewBuilder.writeLong(j);
        builderNewBuilder.writeBoolean(z);
        builderNewBuilder.writeInt(this.mWmShellProcessPid);
        builderNewBuilder.writeInt(this.mWmShellAnimThreadTid);
        builderNewBuilder.writeLong(this.mLastAnimStartTime);
        builderNewBuilder.writeLong(this.mTaskAnimDuration);
        builderNewBuilder.usePooledBuffer();
        StatsLog.write(builderNewBuilder.build());
    }

    private void updateConfigIfNeeded() {
        int i = this.mTaskAnimCount + 1;
        this.mTaskAnimCount = i;
        if (i >= 100) {
            this.mTransitionJankEnable = SystemProperties.getBoolean(FEATURE_PROP, true);
            this.mTaskAnimCount = 0;
        }
    }

    public void handleDoFrame(long j) {
        synchronized (this.mLock) {
            try {
                if (this.mTransitionJankEnable && this.mTaskAnimStarted.get() && this.mLastVsyncId != Choreographer.getInstance().getVsyncId()) {
                    if (this.mFirstDoFrame) {
                        long jNanoTime = System.nanoTime();
                        if (jNanoTime >= this.mTaskAnimStartTime && jNanoTime < this.mTaskAnimEndTime && jNanoTime - this.mLastDoFrameTime >= this.mTaskAnimJankInterval) {
                            this.mTaskAnimDropFrame = true;
                            Trace.traceCounter(8L, TASK_OPERATION_ANIMATION_DESC, 1);
                        }
                        this.mLastDoFrameTime = System.nanoTime();
                        this.mLastVsyncId = Choreographer.getInstance().getVsyncId();
                        return;
                    }
                    this.mFirstDoFrame = true;
                    this.mLastDoFrameTime = System.nanoTime();
                    this.mLastVsyncId = Choreographer.getInstance().getVsyncId();
                    if (j <= 0) {
                        j = 13000000;
                    }
                    this.mTaskAnimJankInterval = j * (j >= DEFAULT_FRAME_INTERVAL ? 4L : 5L);
                    long jNanoTime2 = System.nanoTime();
                    long j2 = this.mTaskAnimJankInterval;
                    this.mTaskAnimStartTime = jNanoTime2 + j2;
                    this.mTaskAnimEndTime = ((this.mTaskAnimDuration * 1000000) + jNanoTime2) - j2;
                    int iMyTid = this.mWmShellAnimThreadTid;
                    if (iMyTid == 0) {
                        iMyTid = Process.myTid();
                    }
                    this.mWmShellAnimThreadTid = iMyTid;
                }
            } finally {
            }
        }
    }

    public void taskAnimationBegin(int i, long j) {
        synchronized (this.mLock) {
            try {
                if (!this.mTaskAnimStarted.get() || System.currentTimeMillis() - this.mLastAnimStartTime >= ANIM_INTERVAL) {
                    if (i >= 1 && i <= 6) {
                        if (j > 0) {
                            this.mTaskAnimStarted.set(true);
                            this.mTransitionMode = i;
                            this.mTransitionType = WindowManager.transitTypeToString(i);
                            this.mTaskAnimDuration = j;
                            this.mLastAnimStartTime = System.currentTimeMillis();
                            Trace.asyncTraceBegin(8L, "transition_anim_" + this.mTransitionType, 1);
                        }
                    }
                }
            } finally {
            }
        }
    }

    public void taskAnimationEnd(boolean z) {
        synchronized (this.mLock) {
            try {
                if (this.mTransitionJankEnable && this.mTaskAnimStarted.get()) {
                    if (!z) {
                        this.mTaskAnimStarted.set(false);
                        this.mFirstDoFrame = false;
                        this.mTaskAnimDropFrame = false;
                        return;
                    }
                    reportData(this.mTransitionMode, this.mTaskAnimJankInterval, this.mTaskAnimDropFrame);
                    updateConfigIfNeeded();
                    this.mTaskAnimStarted.set(false);
                    this.mTransitionMode = 0;
                    this.mFirstDoFrame = false;
                    this.mTaskAnimDropFrame = false;
                    Trace.asyncTraceEnd(8L, "transition_anim_" + this.mTransitionType, 1);
                }
            } finally {
            }
        }
    }
}
