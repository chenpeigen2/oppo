package com.android.systemui.lifecycle;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.collection.MutableScatterSet;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SnapshotViewBindingRoot {
    private final Choreographer choreographer;
    private final Choreographer.FrameCallback frameCallback;
    private final Handler handler;
    private final MutableScatterSet invalidatedBindings;
    public boolean isFrameScheduled;
    private final SnapshotStateObserver observer;
    private final Function1 onBindingChanged;

    public static Unit $r8$lambda$J1I4917HXLVMI7vFy314Uuc9EtI(SnapshotViewBindingRoot snapshotViewBindingRoot, Function0 function0) {
        if (Looper.myLooper() == snapshotViewBindingRoot.handler.getLooper()) {
            function0.invoke();
        } else {
            Handler handler = snapshotViewBindingRoot.handler;
            SnapshotViewBindingKt$sam$java_lang_Runnable$0 snapshotViewBindingKt$sam$java_lang_Runnable$0 = new SnapshotViewBindingKt$sam$java_lang_Runnable$0();
            snapshotViewBindingKt$sam$java_lang_Runnable$0.function = function0;
            VarHandle.storeStoreFence();
            handler.post(snapshotViewBindingKt$sam$java_lang_Runnable$0);
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$gzwdsCLuJeTAyMY6Dpl4I5MSSQ0(SnapshotViewBindingRoot snapshotViewBindingRoot, SnapshotViewBinding snapshotViewBinding) {
        snapshotViewBindingRoot.invalidatedBindings.plusAssign(snapshotViewBinding);
        if (!snapshotViewBindingRoot.isFrameScheduled) {
            snapshotViewBindingRoot.choreographer.postFrameCallback(snapshotViewBindingRoot.frameCallback);
            snapshotViewBindingRoot.isFrameScheduled = true;
        }
        return Unit.INSTANCE;
    }

    public SnapshotViewBindingRoot(Handler handler, Choreographer choreographer) {
        this.handler = handler;
        this.choreographer = choreographer;
        SnapshotViewBindingRoot$$ExternalSyntheticLambda0 snapshotViewBindingRoot$$ExternalSyntheticLambda0 = new SnapshotViewBindingRoot$$ExternalSyntheticLambda0(0);
        snapshotViewBindingRoot$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.observer = new SnapshotStateObserver(snapshotViewBindingRoot$$ExternalSyntheticLambda0);
        this.invalidatedBindings = new MutableScatterSet();
        SnapshotViewBindingRoot$$ExternalSyntheticLambda0 snapshotViewBindingRoot$$ExternalSyntheticLambda02 = new SnapshotViewBindingRoot$$ExternalSyntheticLambda0(1);
        snapshotViewBindingRoot$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.onBindingChanged = snapshotViewBindingRoot$$ExternalSyntheticLambda02;
        SnapshotViewBindingRoot$frameCallback$1 snapshotViewBindingRoot$frameCallback$1 = new SnapshotViewBindingRoot$frameCallback$1();
        snapshotViewBindingRoot$frameCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.frameCallback = snapshotViewBindingRoot$frameCallback$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void access$bindInvalidatedBindings(com.android.systemui.lifecycle.SnapshotViewBindingRoot r18) {
        /*
            r0 = r18
            androidx.compose.runtime.snapshots.Snapshot$Companion r1 = androidx.compose.runtime.snapshots.Snapshot.Companion
            r2 = 0
            androidx.compose.runtime.snapshots.MutableSnapshot r1 = r1.takeMutableSnapshot(r2, r2)
            androidx.compose.runtime.snapshots.Snapshot r2 = r1.makeCurrent()     // Catch: java.lang.Throwable -> L68
            androidx.collection.MutableScatterSet r3 = r0.invalidatedBindings     // Catch: java.lang.Throwable -> L4d
            java.lang.Object[] r4 = r3.elements     // Catch: java.lang.Throwable -> L4d
            long[] r5 = r3.metadata     // Catch: java.lang.Throwable -> L4d
            int r6 = r5.length     // Catch: java.lang.Throwable -> L4d
            int r6 = r6 + (-2)
            if (r6 < 0) goto L5a
            r7 = 0
            r8 = r7
        L1a:
            r9 = r5[r8]     // Catch: java.lang.Throwable -> L4d
            long r11 = ~r9     // Catch: java.lang.Throwable -> L4d
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto L55
            int r11 = r8 - r6
            int r11 = ~r11     // Catch: java.lang.Throwable -> L4d
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = r7
        L34:
            if (r13 >= r11) goto L53
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L4f
            int r14 = r8 << 3
            int r14 = r14 + r13
            r15 = r4[r14]     // Catch: java.lang.Throwable -> L4d
            com.android.systemui.lifecycle.SnapshotViewBinding r15 = (com.android.systemui.lifecycle.SnapshotViewBinding) r15     // Catch: java.lang.Throwable -> L4d
            r0.performBindOf(r15)     // Catch: java.lang.Throwable -> L4d
            r3.removeElementAt(r14)     // Catch: java.lang.Throwable -> L4d
            goto L4f
        L4d:
            r0 = move-exception
            goto L6a
        L4f:
            long r9 = r9 >> r12
            int r13 = r13 + 1
            goto L34
        L53:
            if (r11 != r12) goto L5a
        L55:
            if (r8 == r6) goto L5a
            int r8 = r8 + 1
            goto L1a
        L5a:
            r1.restoreCurrent(r2)     // Catch: java.lang.Throwable -> L68
            androidx.compose.runtime.snapshots.SnapshotApplyResult r0 = r1.apply()
            r0.check()
            r1.dispose()
            return
        L68:
            r0 = move-exception
            goto L6e
        L6a:
            r1.restoreCurrent(r2)     // Catch: java.lang.Throwable -> L68
            throw r0     // Catch: java.lang.Throwable -> L68
        L6e:
            throw r0     // Catch: java.lang.Throwable -> L6f
        L6f:
            r0 = move-exception
            r1.dispose()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.lifecycle.SnapshotViewBindingRoot.access$bindInvalidatedBindings(com.android.systemui.lifecycle.SnapshotViewBindingRoot):void");
    }

    public final void forgetBinding(SnapshotViewBinding snapshotViewBinding) {
        this.observer.clear(snapshotViewBinding);
        this.invalidatedBindings.remove(snapshotViewBinding);
    }

    public final void performBindOf(SnapshotViewBinding snapshotViewBinding) {
        try {
            this.observer.observeReads(snapshotViewBinding, this.onBindingChanged, snapshotViewBinding.getPerformBind());
        } catch (Throwable th) {
            snapshotViewBinding.getOnError().invoke(th);
        }
    }

    public final void start() {
        this.observer.start();
    }

    public final void stop() {
        this.observer.stop();
        this.choreographer.removeFrameCallback(this.frameCallback);
        this.isFrameScheduled = false;
        this.invalidatedBindings.clear();
    }
}
