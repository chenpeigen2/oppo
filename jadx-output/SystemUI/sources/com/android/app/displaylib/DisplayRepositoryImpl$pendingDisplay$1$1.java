package com.android.app.displaylib;

import android.os.Trace;
import android.util.Log;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.android.app.displaylib.DisplayRepository;
import com.android.app.tracing.TraceUtilsKt;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DisplayRepositoryImpl$pendingDisplay$1$1 implements DisplayRepository.PendingDisplay {
    public /* synthetic */ int $id;
    public /* synthetic */ String $uniqueId;
    public ExternalDisplayConnectionType connectionType;
    public int id;
    public /* synthetic */ DisplayRepositoryImpl this$0;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // com.android.app.displaylib.DisplayRepository.PendingDisplay
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object disable(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            int r0 = r7.$id
            java.lang.String r1 = "Disabling display with id="
            boolean r2 = r8 instanceof com.android.app.displaylib.DisplayRepositoryImpl$pendingDisplay$1$1$disable$1
            if (r2 == 0) goto L17
            r2 = r8
            com.android.app.displaylib.DisplayRepositoryImpl$pendingDisplay$1$1$disable$1 r2 = (com.android.app.displaylib.DisplayRepositoryImpl$pendingDisplay$1$1$disable$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            com.android.app.displaylib.DisplayRepositoryImpl$pendingDisplay$1$1$disable$1 r2 = new com.android.app.displaylib.DisplayRepositoryImpl$pendingDisplay$1$1$disable$1
            r2.<init>(r7, r8)
        L1c:
            java.lang.Object r8 = r2.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r2.label
            r5 = 0
            r6 = 1
            if (r4 == 0) goto L34
            if (r4 != r6) goto L2e
            kotlin.ResultKt.throwOnFailure(r8)
            goto L40
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r5
        L34:
            kotlin.ResultKt.throwOnFailure(r8)
            r2.label = r6
            java.lang.Object r8 = r7.ignore(r2)
            if (r8 != r3) goto L40
            return r3
        L40:
            java.lang.String r8 = "DisplayRepository#disable("
            java.lang.String r2 = ")"
            java.lang.String r8 = androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0.m(r0, r8, r2)
            com.android.app.displaylib.DisplayRepositoryImpl r7 = r7.this$0
            r2 = 4096(0x1000, double:2.0237E-320)
            boolean r4 = android.os.Trace.isTagEnabled(r2)
            if (r4 == 0) goto L53
            r5 = r8
        L53:
            if (r5 == 0) goto L56
            goto L57
        L56:
            r6 = 0
        L57:
            if (r6 == 0) goto L5c
            com.android.app.tracing.TraceUtilsKt.beginSlice(r2, r5)
        L5c:
            com.android.app.displaylib.DisplayRepositoryImpl$Companion r8 = com.android.app.displaylib.DisplayRepositoryImpl.access$getCompanion$p()     // Catch: java.lang.Throwable -> L78
            boolean r8 = r8.getDEBUG()     // Catch: java.lang.Throwable -> L78
            if (r8 == 0) goto L7a
            java.lang.String r8 = "DisplayRepository"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L78
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L78
            r4.append(r0)     // Catch: java.lang.Throwable -> L78
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Throwable -> L78
            android.util.Log.d(r8, r1)     // Catch: java.lang.Throwable -> L78
            goto L7a
        L78:
            r7 = move-exception
            goto L89
        L7a:
            android.hardware.display.DisplayManager r7 = com.android.app.displaylib.DisplayRepositoryImpl.access$getDisplayManager$p(r7)     // Catch: java.lang.Throwable -> L78
            r7.disableConnectedDisplay(r0)     // Catch: java.lang.Throwable -> L78
            if (r6 == 0) goto L86
            android.os.Trace.traceEnd(r2)
        L86:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L89:
            if (r6 == 0) goto L8e
            android.os.Trace.traceEnd(r2)
        L8e:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.app.displaylib.DisplayRepositoryImpl$pendingDisplay$1$1.disable(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.app.displaylib.DisplayRepository.PendingDisplay
    public final Object enable(Continuation continuation) {
        int i = this.$id;
        String strM = ActionsConstraints$$ExternalSyntheticOutline0.m(i, "DisplayRepository#enable(", ")");
        DisplayRepositoryImpl displayRepositoryImpl = this.this$0;
        if (!Trace.isTagEnabled(4096L)) {
            strM = null;
        }
        boolean z = strM != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, strM);
        }
        try {
            if (DisplayRepositoryImpl.Companion.getDEBUG()) {
                Log.d("DisplayRepository", "Enabling display with id=" + i);
            }
            displayRepositoryImpl.displayManager.enableConnectedDisplay(i);
            if (z) {
                Trace.traceEnd(4096L);
            }
            Object objIgnore = ignore(continuation);
            return objIgnore == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIgnore : Unit.INSTANCE;
        } catch (Throwable th) {
            if (z) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    @Override // com.android.app.displaylib.DisplayRepository.PendingDisplay
    public ExternalDisplayConnectionType getConnectionType() {
        return this.connectionType;
    }

    @Override // com.android.app.displaylib.DisplayRepository.PendingDisplay
    public int getId() {
        return this.id;
    }

    @Override // com.android.app.displaylib.DisplayRepository.PendingDisplay
    public final Object ignore(Continuation continuation) {
        int i = this.$id;
        String strM = ActionsConstraints$$ExternalSyntheticOutline0.m(i, "DisplayRepository#ignore(", ")");
        DisplayRepositoryImpl displayRepositoryImpl = this.this$0;
        if (!Trace.isTagEnabled(4096L)) {
            strM = null;
        }
        boolean z = strM != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, strM);
        }
        try {
            MutableStateFlow mutableStateFlow = displayRepositoryImpl.get_ignoredDisplayIds();
            mutableStateFlow.setValue(SetsKt___SetsKt.plus((Set<? extends Integer>) mutableStateFlow.getValue(), Boxing.boxInt(i)));
            return Unit.INSTANCE;
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    @Override // com.android.app.displaylib.DisplayRepository.PendingDisplay
    public final Object updateConnectionPreference(ExternalDisplayConnectionType externalDisplayConnectionType, Continuation continuation) {
        this.this$0.displayManager.setExternalDisplayConnectionPreference(this.$uniqueId, externalDisplayConnectionType.getPreference());
        return Unit.INSTANCE;
    }
}
