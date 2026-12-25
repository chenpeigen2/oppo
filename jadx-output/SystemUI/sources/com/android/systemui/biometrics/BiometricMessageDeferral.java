package com.android.systemui.biometrics;

import androidx.remotecallback.CallbackHandlerRegistry$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricMessageDeferralLogger;
import com.android.systemui.Dumpable;
import com.android.systemui.deviceentry.shared.model.HelpFaceAuthenticationStatus;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import dagger.Lazy;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class BiometricMessageDeferral implements Dumpable {
    private final Map<Integer, Integer> acquiredInfoToFrequency = new HashMap();
    private final Map<Integer, String> acquiredInfoToHelpString = new HashMap();
    private final Set<Integer> acquiredInfoToIgnore;
    private final FaceHelpMessageDebouncer faceHelpMessageDebouncer;
    private final BiometricMessageDeferralLogger logBuffer;
    private final Set<Integer> messagesToDefer;
    private Integer mostFrequentAcquiredInfoToDefer;
    private final Lazy systemClock;
    public final float threshold;
    public int totalFrames;
    public final long windowToAnalyzeLastNFrames;

    public BiometricMessageDeferral(Set<Integer> set, Set<Integer> set2, float f, long j, BiometricMessageDeferralLogger biometricMessageDeferralLogger, DumpManager dumpManager, String str, Lazy lazy) {
        this.messagesToDefer = set;
        this.acquiredInfoToIgnore = set2;
        this.threshold = f;
        this.windowToAnalyzeLastNFrames = j;
        this.logBuffer = biometricMessageDeferralLogger;
        this.systemClock = lazy;
        this.faceHelpMessageDebouncer = new FaceHelpMessageDebouncer(f, j, 0L, 0);
        dumpManager.registerNormalDumpable(CallbackHandlerRegistry$$ExternalSyntheticOutline0.m(getClass().getName(), "[", str, "]"), this);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("messagesToDefer=" + this.messagesToDefer);
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("totalFrames=", this.totalFrames, printWriter);
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("threshold=", this.threshold, printWriter);
        printWriter.println("windowToAnalyzeLastNFrames(ms)=" + this.windowToAnalyzeLastNFrames);
    }

    public final CharSequence getDeferredMessage() {
        FaceHelpMessageDebouncer faceHelpMessageDebouncer = this.faceHelpMessageDebouncer;
        ((SystemClockImpl) ((SystemClock) this.systemClock.get())).getClass();
        HelpFaceAuthenticationStatus messageToShow = faceHelpMessageDebouncer.getMessageToShow(android.os.SystemClock.elapsedRealtime());
        return this.acquiredInfoToHelpString.get(messageToShow != null ? Integer.valueOf(messageToShow.getMsgId()) : null);
    }

    public final void processFrame(int i) {
        if (this.messagesToDefer.isEmpty()) {
            return;
        }
        if (this.acquiredInfoToIgnore.contains(Integer.valueOf(i))) {
            this.logBuffer.logFrameIgnored(i);
            return;
        }
        this.totalFrames++;
        FaceHelpMessageDebouncer faceHelpMessageDebouncer = this.faceHelpMessageDebouncer;
        ((SystemClockImpl) ((SystemClock) this.systemClock.get())).getClass();
        HelpFaceAuthenticationStatus helpFaceAuthenticationStatus = new HelpFaceAuthenticationStatus(i, null, android.os.SystemClock.elapsedRealtime());
        if (this.totalFrames == 1) {
            faceHelpMessageDebouncer.startNewFaceAuthSession(helpFaceAuthenticationStatus.createdAt);
        }
        faceHelpMessageDebouncer.addMessage(helpFaceAuthenticationStatus);
        BiometricMessageDeferralLogger biometricMessageDeferralLogger = this.logBuffer;
        int i2 = this.totalFrames;
        FaceHelpMessageDebouncer faceHelpMessageDebouncer2 = this.faceHelpMessageDebouncer;
        ((SystemClockImpl) ((SystemClock) this.systemClock.get())).getClass();
        HelpFaceAuthenticationStatus messageToShow = faceHelpMessageDebouncer2.getMessageToShow(android.os.SystemClock.elapsedRealtime());
        biometricMessageDeferralLogger.logFrameProcessed(i, i2, String.valueOf(messageToShow != null ? Integer.valueOf(messageToShow.getMsgId()) : null));
    }

    public final void reset() {
        this.totalFrames = 0;
        this.acquiredInfoToHelpString.clear();
        this.logBuffer.reset();
    }

    public final boolean shouldDefer(int i) {
        return this.messagesToDefer.contains(Integer.valueOf(i));
    }

    public final void updateMessage(int i, String str) {
        if (this.messagesToDefer.contains(Integer.valueOf(i)) && !Objects.equals(this.acquiredInfoToHelpString.get(Integer.valueOf(i)), str)) {
            this.logBuffer.logUpdateMessage(i, str);
            this.acquiredInfoToHelpString.put(Integer.valueOf(i), str);
        }
    }
}
