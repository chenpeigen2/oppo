package com.android.systemui.common.ui.view;

import android.os.Trace;
import com.android.app.tracing.coroutines.TrackTracer;
import kotlin.Result;
import kotlin.Unit;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ChoreographerUtilsImpl$sam$java_lang_Runnable$0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object function;

    public /* synthetic */ ChoreographerUtilsImpl$sam$java_lang_Runnable$0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((ChoreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$1) this.function).invoke();
                break;
            default:
                TrackTracer trackTracer = ChoreographerUtilsImpl.t;
                if (Trace.isEnabled()) {
                    Trace.instantForTrack(trackTracer.getTraceTag(), trackTracer.getTrackName(), "DoFrame ended.");
                }
                ((CancellableContinuationImpl) this.function).resumeWith(Result.m10817constructorimpl(Unit.INSTANCE));
                break;
        }
    }
}
