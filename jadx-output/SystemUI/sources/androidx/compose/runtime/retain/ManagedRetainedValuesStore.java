package androidx.compose.runtime.retain;

import androidx.collection.MutableObjectList;
import androidx.collection.MutableScatterMap;
import androidx.collection.ObjectListKt;
import androidx.compose.runtime.retain.impl.PreconditionsKt;
import androidx.compose.runtime.retain.impl.SafeMultiValueMap;
import androidx.compose.runtime.retain.impl.SafeMultiValueMapKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ManagedRetainedValuesStore implements RetainedValuesStore {
    public boolean isContentComposed;
    public boolean isDisposed;
    public boolean isEnabled = true;
    private final MutableScatterMap keptExitedValues = SafeMultiValueMap.m2691constructorimpl(new MutableScatterMap());

    @Override // androidx.compose.runtime.retain.RetainedValuesStore
    public Object consumeExitedValueOrDefault(Object obj, Object obj2) {
        return SafeMultiValueMap.m2696removeLastimpl(this.keptExitedValues, obj, obj2);
    }

    @Override // androidx.compose.runtime.retain.RetainedValuesStore
    public final void onContentEnteredComposition() {
        if (this.isDisposed) {
            return;
        }
        if (this.isContentComposed) {
            PreconditionsKt.throwIllegalStateException("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
        }
        purgeUnusedExitedValues();
        this.isContentComposed = true;
    }

    @Override // androidx.compose.runtime.retain.RetainedValuesStore
    public final void onContentExitComposition() {
        if (this.isDisposed) {
            return;
        }
        if (!this.isContentComposed) {
            PreconditionsKt.throwIllegalStateException("ManagedValuesStore tried to leave composition twice. Is the store installed in multiple places?");
        }
        if (!this.keptExitedValues.isEmpty()) {
            PreconditionsKt.throwIllegalStateException("Attempted to start retaining exited values with pending exited values");
        }
        this.isContentComposed = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void purgeUnusedExitedValues() {
        /*
            r14 = this;
            androidx.collection.MutableScatterMap r0 = r14.keptExitedValues
            java.lang.Object[] r1 = r0.values
            long[] r0 = r0.metadata
            int r2 = r0.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L54
            r3 = 0
            r4 = r3
        Ld:
            r5 = r0[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L4f
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L27:
            if (r9 >= r7) goto L4d
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L49
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            boolean r11 = r10 instanceof androidx.collection.MutableObjectList
            if (r11 == 0) goto L49
            androidx.collection.MutableObjectList r10 = (androidx.collection.MutableObjectList) r10
            java.lang.Object[] r11 = r10.content
            int r10 = r10._size
            r12 = r3
        L42:
            if (r12 >= r10) goto L49
            r13 = r11[r12]
            int r12 = r12 + 1
            goto L42
        L49:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L27
        L4d:
            if (r7 != r8) goto L54
        L4f:
            if (r4 == r2) goto L54
            int r4 = r4 + 1
            goto Ld
        L54:
            androidx.collection.MutableScatterMap r14 = r14.keptExitedValues
            r14.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.retain.ManagedRetainedValuesStore.purgeUnusedExitedValues():void");
    }

    @Override // androidx.compose.runtime.retain.RetainedValuesStore
    public void saveExitingValue(Object obj, Object obj2) {
        Object objMutableObjectListOf;
        if (!this.isEnabled || this.isContentComposed) {
            return;
        }
        MutableScatterMap mutableScatterMap = this.keptExitedValues;
        if (obj == null) {
            obj = SafeMultiValueMapKt.NULL_SENTINEL;
        }
        int iFindInsertIndex = mutableScatterMap.findInsertIndex(obj);
        boolean z = iFindInsertIndex < 0;
        Object value = null;
        Object obj3 = z ? null : mutableScatterMap.values[iFindInsertIndex];
        if (obj3 == null) {
            objMutableObjectListOf = SafeMultiValueMap.m2697safeWrapIfNecessaryimpl$runtime_retain(mutableScatterMap, obj2);
        } else if (obj3 instanceof MutableObjectList) {
            MutableObjectList mutableObjectList = (MutableObjectList) obj3;
            mutableObjectList.add(obj2);
            objMutableObjectListOf = mutableObjectList;
        } else {
            if (obj3 instanceof SafeMultiValueMap.ValueSafetyWrapper) {
                value = ((SafeMultiValueMap.ValueSafetyWrapper) obj3).getValue();
            } else if (obj3 != SafeMultiValueMapKt.NULL_SENTINEL) {
                value = obj3;
            }
            objMutableObjectListOf = ObjectListKt.mutableObjectListOf(value, obj2);
        }
        if (!z) {
            mutableScatterMap.values[iFindInsertIndex] = objMutableObjectListOf;
            return;
        }
        int i = ~iFindInsertIndex;
        mutableScatterMap.keys[i] = obj;
        mutableScatterMap.values[i] = objMutableObjectListOf;
    }
}
