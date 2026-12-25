package com.android.systemui.util;

import android.animation.ValueAnimator;
import android.os.Trace;
import android.util.Log;
import android.util.StatsEvent;
import android.util.StatsLog;
import androidx.media3.session.MediaControllerImplLegacy$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AsyncAnimJankTracker {
    public static final Companion Companion = new Companion();
    private static final String TAG = "AsyncAnimJankTracker";
    private static final String TRACE_PREFIX = "async_anim";
    public long animEndTime;
    public long animJankInterval;
    public int animProcessPid;
    public long animStartTime;
    public int animThreadTid;
    public long animationDuration;
    public int dropFrameCount;
    public boolean isAnimRunning;
    public boolean isFirstUpdateFrame = true;
    public long lastAnimStartTime;
    public long lastAnimUpdateTime;
    private final String sceneDes;
    public final int sceneId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final void bindAsyncAnimJankTracker(ValueAnimator valueAnimator, int i, String str) {
            AsyncAnimJankTracker asyncAnimJankTracker = new AsyncAnimJankTracker(i, str);
            AsyncAnimJankTracker$Companion$bindAsyncAnimJankTracker$$inlined$addListener$default$1 asyncAnimJankTracker$Companion$bindAsyncAnimJankTracker$$inlined$addListener$default$1 = new AsyncAnimJankTracker$Companion$bindAsyncAnimJankTracker$$inlined$addListener$default$1();
            asyncAnimJankTracker$Companion$bindAsyncAnimJankTracker$$inlined$addListener$default$1.$tracker$inlined = asyncAnimJankTracker;
            asyncAnimJankTracker$Companion$bindAsyncAnimJankTracker$$inlined$addListener$default$1.$tracker$inlined$1 = asyncAnimJankTracker;
            asyncAnimJankTracker$Companion$bindAsyncAnimJankTracker$$inlined$addListener$default$1.$this_bindAsyncAnimJankTracker$inlined = valueAnimator;
            VarHandle.storeStoreFence();
            valueAnimator.addListener(asyncAnimJankTracker$Companion$bindAsyncAnimJankTracker$$inlined$addListener$default$1);
            AsyncAnimJankTracker$Companion$bindAsyncAnimJankTracker$3 asyncAnimJankTracker$Companion$bindAsyncAnimJankTracker$3 = new AsyncAnimJankTracker$Companion$bindAsyncAnimJankTracker$3();
            asyncAnimJankTracker$Companion$bindAsyncAnimJankTracker$3.$tracker = asyncAnimJankTracker;
            VarHandle.storeStoreFence();
            valueAnimator.addUpdateListener(asyncAnimJankTracker$Companion$bindAsyncAnimJankTracker$3);
        }
    }

    public AsyncAnimJankTracker(int i, String str) {
        this.sceneId = i;
        this.sceneDes = str;
    }

    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v9 */
    public final void onAnimationEnd() {
        if (this.isAnimRunning) {
            int i = this.dropFrameCount;
            ?? r3 = i > 0 ? 1 : 0;
            if (r3 != 0) {
                Log.w(TAG, this.sceneDes + " anim has drop frame, cnt=" + i);
            }
            long j = this.animJankInterval;
            StatsEvent.Builder builderNewBuilder = StatsEvent.newBuilder();
            builderNewBuilder.setAtomId(100150);
            builderNewBuilder.writeInt(this.sceneId);
            builderNewBuilder.writeInt((int) r3);
            builderNewBuilder.writeInt(1);
            builderNewBuilder.writeLong(j);
            builderNewBuilder.writeBoolean((boolean) r3);
            builderNewBuilder.writeInt(this.animProcessPid);
            builderNewBuilder.writeInt(this.animThreadTid);
            builderNewBuilder.writeLong(this.lastAnimStartTime);
            long j2 = this.animationDuration;
            if (j2 <= 0) {
                j2 = 800;
            }
            builderNewBuilder.writeLong(j2);
            builderNewBuilder.usePooledBuffer();
            StatsLog.write(builderNewBuilder.build());
            this.isAnimRunning = false;
            this.isFirstUpdateFrame = true;
            this.dropFrameCount = 0;
            this.animProcessPid = 0;
            this.animThreadTid = 0;
            this.animationDuration = 0L;
            this.lastAnimStartTime = 0L;
            this.lastAnimUpdateTime = 0L;
            this.animStartTime = 0L;
            this.animEndTime = 0L;
            this.animJankInterval = 0L;
            if (Trace.isTagEnabled(8L)) {
                Trace.asyncTraceEnd(8L, trackName(), 1);
            }
        }
    }

    public final String trackName() {
        return MediaControllerImplLegacy$$ExternalSyntheticOutline0.m(this.sceneId, "async_anim_", "(", this.sceneDes, ")");
    }
}
