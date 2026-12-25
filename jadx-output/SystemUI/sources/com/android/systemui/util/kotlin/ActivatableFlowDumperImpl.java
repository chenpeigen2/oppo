package com.android.systemui.util.kotlin;

import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ActivatableFlowDumperImpl extends SimpleFlowDumper implements ActivatableFlowDumper {
    private final DumpManager dumpManager;
    private final String dumpManagerName;
    private final ActivatableFlowDumperImpl$registration$1 registration = new ExclusiveActivatable() { // from class: com.android.systemui.util.kotlin.ActivatableFlowDumperImpl$registration$1
        @Override // com.android.systemui.lifecycle.ExclusiveActivatable
        public final Object onActivated(Continuation continuation) {
            ActivatableFlowDumperImpl activatableFlowDumperImpl = this.this$0;
            activatableFlowDumperImpl.dumpManager.registerCriticalDumpable(activatableFlowDumperImpl.dumpManagerName, activatableFlowDumperImpl);
            return Unit.INSTANCE;
        }

        @Override // com.android.systemui.lifecycle.ExclusiveActivatable
        public final Object onDeactivated(Continuation continuation) {
            ActivatableFlowDumperImpl activatableFlowDumperImpl = this.this$0;
            activatableFlowDumperImpl.dumpManager.unregisterDumpable(activatableFlowDumperImpl.dumpManagerName);
            return Unit.INSTANCE;
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.kotlin.ActivatableFlowDumperImpl$activateFlowDumper$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActivatableFlowDumperImpl.this.activateFlowDumper(this);
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [com.android.systemui.util.kotlin.ActivatableFlowDumperImpl$registration$1] */
    public ActivatableFlowDumperImpl(DumpManager dumpManager, String str) {
        this.dumpManager = dumpManager;
        this.dumpManagerName = CursorUtil$$ExternalSyntheticOutline0.m("[", getIdString(this), "] ", str);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.util.kotlin.ActivatableFlowDumper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object activateFlowDumper(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.util.kotlin.ActivatableFlowDumperImpl.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.util.kotlin.ActivatableFlowDumperImpl$activateFlowDumper$1 r0 = (com.android.systemui.util.kotlin.ActivatableFlowDumperImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.util.kotlin.ActivatableFlowDumperImpl$activateFlowDumper$1 r0 = new com.android.systemui.util.kotlin.ActivatableFlowDumperImpl$activateFlowDumper$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 == r4) goto L2c
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L2c:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L3e
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.util.kotlin.ActivatableFlowDumperImpl$registration$1 r5 = r5.registration
            r0.label = r4
            java.lang.Object r5 = r5.activate(r0)
            if (r5 != r1) goto L3e
            return r1
        L3e:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.kotlin.ActivatableFlowDumperImpl.activateFlowDumper(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
