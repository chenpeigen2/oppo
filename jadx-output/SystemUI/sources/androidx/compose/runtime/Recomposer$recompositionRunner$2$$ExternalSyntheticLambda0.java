package androidx.compose.runtime;

import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class Recomposer$recompositionRunner$2$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ Recomposer f$0;

    /* JADX WARN: Removed duplicated region for block: B:27:0x0080  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r19, java.lang.Object r20) {
        /*
            r18 = this;
            r0 = r18
            androidx.compose.runtime.Recomposer r0 = r0.f$0
            r1 = r19
            java.util.Set r1 = (java.util.Set) r1
            r2 = r20
            androidx.compose.runtime.snapshots.Snapshot r2 = (androidx.compose.runtime.snapshots.Snapshot) r2
            java.lang.Object r2 = androidx.compose.runtime.Recomposer.access$getStateLock$p(r0)
            monitor-enter(r2)
            kotlinx.coroutines.flow.MutableStateFlow r3 = androidx.compose.runtime.Recomposer.access$get_state$p(r0)     // Catch: java.lang.Throwable -> L75
            java.lang.Object r3 = r3.getValue()     // Catch: java.lang.Throwable -> L75
            androidx.compose.runtime.Recomposer$State r3 = (androidx.compose.runtime.Recomposer.State) r3     // Catch: java.lang.Throwable -> L75
            androidx.compose.runtime.Recomposer$State r4 = androidx.compose.runtime.Recomposer.State.Idle     // Catch: java.lang.Throwable -> L75
            int r3 = r3.compareTo(r4)     // Catch: java.lang.Throwable -> L75
            if (r3 < 0) goto Lac
            androidx.collection.MutableScatterSet r3 = androidx.compose.runtime.Recomposer.access$getSnapshotInvalidations$p(r0)     // Catch: java.lang.Throwable -> L75
            boolean r4 = r1 instanceof androidx.compose.runtime.collection.ScatterSetWrapper     // Catch: java.lang.Throwable -> L75
            r5 = 1
            if (r4 == 0) goto L85
            androidx.compose.runtime.collection.ScatterSetWrapper r1 = (androidx.compose.runtime.collection.ScatterSetWrapper) r1     // Catch: java.lang.Throwable -> L75
            androidx.collection.ScatterSet r1 = r1.getSet$runtime()     // Catch: java.lang.Throwable -> L75
            java.lang.Object[] r4 = r1.elements     // Catch: java.lang.Throwable -> L75
            long[] r1 = r1.metadata     // Catch: java.lang.Throwable -> L75
            int r6 = r1.length     // Catch: java.lang.Throwable -> L75
            int r6 = r6 + (-2)
            if (r6 < 0) goto La7
            r7 = 0
            r8 = r7
        L3d:
            r9 = r1[r8]     // Catch: java.lang.Throwable -> L75
            long r11 = ~r9     // Catch: java.lang.Throwable -> L75
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto L80
            int r11 = r8 - r6
            int r11 = ~r11     // Catch: java.lang.Throwable -> L75
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = r7
        L57:
            if (r13 >= r11) goto L7e
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L7a
            int r14 = r8 << 3
            int r14 = r14 + r13
            r14 = r4[r14]     // Catch: java.lang.Throwable -> L75
            boolean r15 = r14 instanceof androidx.compose.runtime.snapshots.StateObjectImpl     // Catch: java.lang.Throwable -> L75
            if (r15 == 0) goto L77
            r15 = r14
            androidx.compose.runtime.snapshots.StateObjectImpl r15 = (androidx.compose.runtime.snapshots.StateObjectImpl) r15     // Catch: java.lang.Throwable -> L75
            boolean r15 = r15.m2708isReadInh_f27i8$runtime(r5)     // Catch: java.lang.Throwable -> L75
            if (r15 != 0) goto L77
            goto L7a
        L75:
            r0 = move-exception
            goto Lbc
        L77:
            r3.add(r14)     // Catch: java.lang.Throwable -> L75
        L7a:
            long r9 = r9 >> r12
            int r13 = r13 + 1
            goto L57
        L7e:
            if (r11 != r12) goto La7
        L80:
            if (r8 == r6) goto La7
            int r8 = r8 + 1
            goto L3d
        L85:
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> L75
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L75
        L8b:
            boolean r4 = r1.hasNext()     // Catch: java.lang.Throwable -> L75
            if (r4 == 0) goto La7
            java.lang.Object r4 = r1.next()     // Catch: java.lang.Throwable -> L75
            boolean r6 = r4 instanceof androidx.compose.runtime.snapshots.StateObjectImpl     // Catch: java.lang.Throwable -> L75
            if (r6 == 0) goto La3
            r6 = r4
            androidx.compose.runtime.snapshots.StateObjectImpl r6 = (androidx.compose.runtime.snapshots.StateObjectImpl) r6     // Catch: java.lang.Throwable -> L75
            boolean r6 = r6.m2708isReadInh_f27i8$runtime(r5)     // Catch: java.lang.Throwable -> L75
            if (r6 != 0) goto La3
            goto L8b
        La3:
            r3.add(r4)     // Catch: java.lang.Throwable -> L75
            goto L8b
        La7:
            kotlinx.coroutines.CancellableContinuation r0 = r0.deriveStateLocked()     // Catch: java.lang.Throwable -> L75
            goto Lad
        Lac:
            r0 = 0
        Lad:
            monitor-exit(r2)
            if (r0 == 0) goto Lb9
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = kotlin.Result.m10817constructorimpl(r1)
            r0.resumeWith(r1)
        Lb9:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lbc:
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.Recomposer$recompositionRunner$2$$ExternalSyntheticLambda0.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
