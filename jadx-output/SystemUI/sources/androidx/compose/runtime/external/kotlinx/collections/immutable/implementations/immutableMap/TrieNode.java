package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import androidx.compose.runtime.PreconditionsKt;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TrieNode {
    public static final Companion Companion = new Companion();
    private static final TrieNode EMPTY = new TrieNode(0, 0, new Object[0]);
    private Object[] buffer;
    public int dataMap;
    public int nodeMap;
    private final MutabilityOwnership ownedBy;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final TrieNode getEMPTY$runtime() {
            return TrieNode.EMPTY;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ModificationResult {
        private TrieNode node;
        public final int sizeDelta;

        public ModificationResult(TrieNode trieNode, int i) {
            this.node = trieNode;
            this.sizeDelta = i;
        }

        public final TrieNode getNode() {
            return this.node;
        }

        public final int getSizeDelta() {
            return this.sizeDelta;
        }

        public final ModificationResult replaceNode(Function1 function1) {
            setNode((TrieNode) function1.invoke(getNode()));
            return this;
        }

        public final void setNode(TrieNode trieNode) {
            this.node = trieNode;
        }
    }

    public TrieNode(int i, int i2, Object[] objArr, MutabilityOwnership mutabilityOwnership) {
        this.dataMap = i;
        this.nodeMap = i2;
        this.ownedBy = mutabilityOwnership;
        this.buffer = objArr;
    }

    public static TrieNode makeNode(int i, Object obj, Object obj2, int i2, Object obj3, Object obj4, int i3, MutabilityOwnership mutabilityOwnership) {
        if (i3 > 30) {
            return new TrieNode(0, 0, new Object[]{obj, obj2, obj3, obj4}, mutabilityOwnership);
        }
        int iIndexSegment = TrieNodeKt.indexSegment(i, i3);
        int iIndexSegment2 = TrieNodeKt.indexSegment(i2, i3);
        if (iIndexSegment != iIndexSegment2) {
            return new TrieNode((1 << iIndexSegment) | (1 << iIndexSegment2), 0, iIndexSegment < iIndexSegment2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, mutabilityOwnership);
        }
        return new TrieNode(0, 1 << iIndexSegment, new Object[]{makeNode(i, obj, obj2, i2, obj3, obj4, i3 + 5, mutabilityOwnership)}, mutabilityOwnership);
    }

    public final void accept(Function5 function5, int i, int i2) {
        function5.invoke(this, Integer.valueOf(i2), Integer.valueOf(i), Integer.valueOf(this.dataMap), Integer.valueOf(this.nodeMap));
        int i3 = this.nodeMap;
        while (i3 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i3);
            nodeAtIndex$runtime(nodeIndex$runtime(iLowestOneBit)).accept(function5, (Integer.numberOfTrailingZeros(iLowestOneBit) << i2) + i, i2 + 5);
            i3 -= iLowestOneBit;
        }
    }

    public final void accept$runtime(Function5 function5) {
        accept(function5, 0, 0);
    }

    public final Object[] bufferMoveEntryToNode(int i, int i2, int i3, Object obj, Object obj2, int i4, MutabilityOwnership mutabilityOwnership) {
        Object obj3 = this.buffer[i];
        TrieNode trieNodeMakeNode = makeNode(obj3 != null ? obj3.hashCode() : 0, obj3, valueAtKeyIndex(i), i3, obj, obj2, i4 + 5, mutabilityOwnership);
        int iNodeIndex$runtime = nodeIndex$runtime(i2);
        int i5 = iNodeIndex$runtime + 1;
        Object[] objArr = this.buffer;
        Object[] objArr2 = new Object[objArr.length - 1];
        ArraysKt___ArraysJvmKt.copyInto$default(objArr, objArr2, 0, 0, i, 6);
        ArraysKt___ArraysJvmKt.copyInto(objArr, objArr2, i, i + 2, i5);
        objArr2[iNodeIndex$runtime - 1] = trieNodeMakeNode;
        ArraysKt___ArraysJvmKt.copyInto(objArr, objArr2, iNodeIndex$runtime, i5, objArr.length);
        return objArr2;
    }

    public final int calculateSize() {
        if (this.nodeMap == 0) {
            return this.buffer.length / 2;
        }
        int iBitCount = Integer.bitCount(this.dataMap);
        int length = this.buffer.length;
        for (int i = iBitCount * 2; i < length; i++) {
            iBitCount += nodeAtIndex$runtime(i).calculateSize();
        }
        return iBitCount;
    }

    public final boolean collisionContainsKey(Object obj) {
        IntProgression intProgressionStep = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, this.buffer.length), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (!Intrinsics.areEqual(obj, this.buffer[first])) {
                if (first != last) {
                    first += step;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean containsKey(int i, int i2, Object obj) {
        int iIndexSegment = 1 << TrieNodeKt.indexSegment(i, i2);
        if (hasEntryAt$runtime(iIndexSegment)) {
            return Intrinsics.areEqual(obj, this.buffer[entryKeyIndex$runtime(iIndexSegment)]);
        }
        if (!hasNodeAt(iIndexSegment)) {
            return false;
        }
        TrieNode trieNodeNodeAtIndex$runtime = nodeAtIndex$runtime(nodeIndex$runtime(iIndexSegment));
        return i2 == 30 ? trieNodeNodeAtIndex$runtime.collisionContainsKey(obj) : trieNodeNodeAtIndex$runtime.containsKey(i, i2 + 5, obj);
    }

    public final boolean elementsIdentityEquals(TrieNode trieNode) {
        if (this == trieNode) {
            return true;
        }
        if (this.nodeMap == trieNode.nodeMap && this.dataMap == trieNode.dataMap) {
            int length = this.buffer.length;
            for (int i = 0; i < length; i++) {
                if (this.buffer[i] == trieNode.buffer[i]) {
                }
            }
            return true;
        }
        return false;
    }

    public final int entryKeyIndex$runtime(int i) {
        return Integer.bitCount(this.dataMap & (i - 1)) * 2;
    }

    public final Object get(int i, Object obj, int i2) {
        int iIndexSegment = 1 << TrieNodeKt.indexSegment(i, i2);
        if (hasEntryAt$runtime(iIndexSegment)) {
            int iEntryKeyIndex$runtime = entryKeyIndex$runtime(iIndexSegment);
            if (Intrinsics.areEqual(obj, this.buffer[iEntryKeyIndex$runtime])) {
                return valueAtKeyIndex(iEntryKeyIndex$runtime);
            }
            return null;
        }
        if (!hasNodeAt(iIndexSegment)) {
            return null;
        }
        TrieNode trieNodeNodeAtIndex$runtime = nodeAtIndex$runtime(nodeIndex$runtime(iIndexSegment));
        if (i2 != 30) {
            return trieNodeNodeAtIndex$runtime.get(i, obj, i2 + 5);
        }
        IntProgression intProgressionStep = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, trieNodeNodeAtIndex$runtime.buffer.length), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (!Intrinsics.areEqual(obj, trieNodeNodeAtIndex$runtime.buffer[first])) {
                if (first != last) {
                    first += step;
                }
            }
            return trieNodeNodeAtIndex$runtime.valueAtKeyIndex(first);
        }
        return null;
    }

    public final Object[] getBuffer$runtime() {
        return this.buffer;
    }

    public final boolean hasEntryAt$runtime(int i) {
        return (this.dataMap & i) != 0;
    }

    public final boolean hasNodeAt(int i) {
        return (this.nodeMap & i) != 0;
    }

    public final TrieNode mutableCollisionRemoveEntryAtIndex(int i, PersistentHashMapBuilder persistentHashMapBuilder) {
        persistentHashMapBuilder.setSize(persistentHashMapBuilder.getSize() - 1);
        persistentHashMapBuilder.setOperationResult$runtime(valueAtKeyIndex(i));
        if (this.buffer.length == 2) {
            return null;
        }
        MutabilityOwnership mutabilityOwnership = this.ownedBy;
        MutabilityOwnership ownership = persistentHashMapBuilder.getOwnership();
        Object[] objArr = this.buffer;
        if (mutabilityOwnership != ownership) {
            return new TrieNode(0, 0, TrieNodeKt.access$removeEntryAtIndex(i, objArr), persistentHashMapBuilder.getOwnership());
        }
        this.buffer = TrieNodeKt.access$removeEntryAtIndex(i, objArr);
        return this;
    }

    public final TrieNode mutablePut(int i, Object obj, Object obj2, int i2, PersistentHashMapBuilder persistentHashMapBuilder) {
        PersistentHashMapBuilder persistentHashMapBuilder2;
        TrieNode trieNodeMutablePut;
        int iIndexSegment = 1 << TrieNodeKt.indexSegment(i, i2);
        if (hasEntryAt$runtime(iIndexSegment)) {
            int iEntryKeyIndex$runtime = entryKeyIndex$runtime(iIndexSegment);
            if (!Intrinsics.areEqual(obj, this.buffer[iEntryKeyIndex$runtime])) {
                persistentHashMapBuilder.setSize(persistentHashMapBuilder.getSize() + 1);
                MutabilityOwnership ownership = persistentHashMapBuilder.getOwnership();
                if (this.ownedBy != ownership) {
                    return new TrieNode(this.dataMap ^ iIndexSegment, this.nodeMap | iIndexSegment, bufferMoveEntryToNode(iEntryKeyIndex$runtime, iIndexSegment, i, obj, obj2, i2, ownership), ownership);
                }
                this.buffer = bufferMoveEntryToNode(iEntryKeyIndex$runtime, iIndexSegment, i, obj, obj2, i2, ownership);
                this.dataMap ^= iIndexSegment;
                this.nodeMap |= iIndexSegment;
                return this;
            }
            persistentHashMapBuilder.setOperationResult$runtime(valueAtKeyIndex(iEntryKeyIndex$runtime));
            if (valueAtKeyIndex(iEntryKeyIndex$runtime) == obj2) {
                return this;
            }
            if (this.ownedBy == persistentHashMapBuilder.getOwnership()) {
                this.buffer[iEntryKeyIndex$runtime + 1] = obj2;
                return this;
            }
            persistentHashMapBuilder.setModCount$runtime(persistentHashMapBuilder.getModCount$runtime() + 1);
            Object[] objArr = this.buffer;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            objArrCopyOf[iEntryKeyIndex$runtime + 1] = obj2;
            return new TrieNode(this.dataMap, this.nodeMap, objArrCopyOf, persistentHashMapBuilder.getOwnership());
        }
        if (!hasNodeAt(iIndexSegment)) {
            persistentHashMapBuilder.setSize(persistentHashMapBuilder.getSize() + 1);
            MutabilityOwnership ownership2 = persistentHashMapBuilder.getOwnership();
            int iEntryKeyIndex$runtime2 = entryKeyIndex$runtime(iIndexSegment);
            MutabilityOwnership mutabilityOwnership = this.ownedBy;
            Object[] objArr2 = this.buffer;
            if (mutabilityOwnership != ownership2) {
                return new TrieNode(this.dataMap | iIndexSegment, this.nodeMap, TrieNodeKt.access$insertEntryAtIndex(objArr2, iEntryKeyIndex$runtime2, obj, obj2), ownership2);
            }
            this.buffer = TrieNodeKt.access$insertEntryAtIndex(objArr2, iEntryKeyIndex$runtime2, obj, obj2);
            this.dataMap |= iIndexSegment;
            return this;
        }
        int iNodeIndex$runtime = nodeIndex$runtime(iIndexSegment);
        TrieNode trieNodeNodeAtIndex$runtime = nodeAtIndex$runtime(iNodeIndex$runtime);
        if (i2 == 30) {
            IntProgression intProgressionStep = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, trieNodeNodeAtIndex$runtime.buffer.length), 2);
            int first = intProgressionStep.getFirst();
            int last = intProgressionStep.getLast();
            int step = intProgressionStep.getStep();
            if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
                persistentHashMapBuilder.setSize(persistentHashMapBuilder.getSize() + 1);
                trieNodeMutablePut = new TrieNode(0, 0, TrieNodeKt.access$insertEntryAtIndex(trieNodeNodeAtIndex$runtime.buffer, 0, obj, obj2), persistentHashMapBuilder.getOwnership());
                persistentHashMapBuilder2 = persistentHashMapBuilder;
            } else {
                while (!Intrinsics.areEqual(obj, trieNodeNodeAtIndex$runtime.buffer[first])) {
                    if (first == last) {
                        persistentHashMapBuilder.setSize(persistentHashMapBuilder.getSize() + 1);
                        trieNodeMutablePut = new TrieNode(0, 0, TrieNodeKt.access$insertEntryAtIndex(trieNodeNodeAtIndex$runtime.buffer, 0, obj, obj2), persistentHashMapBuilder.getOwnership());
                        break;
                    }
                    first += step;
                }
                persistentHashMapBuilder.setOperationResult$runtime(trieNodeNodeAtIndex$runtime.valueAtKeyIndex(first));
                if (trieNodeNodeAtIndex$runtime.ownedBy == persistentHashMapBuilder.getOwnership()) {
                    trieNodeNodeAtIndex$runtime.buffer[first + 1] = obj2;
                    trieNodeMutablePut = trieNodeNodeAtIndex$runtime;
                } else {
                    persistentHashMapBuilder.setModCount$runtime(persistentHashMapBuilder.getModCount$runtime() + 1);
                    Object[] objArr3 = trieNodeNodeAtIndex$runtime.buffer;
                    Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length);
                    objArrCopyOf2[first + 1] = obj2;
                    trieNodeMutablePut = new TrieNode(0, 0, objArrCopyOf2, persistentHashMapBuilder.getOwnership());
                }
                persistentHashMapBuilder2 = persistentHashMapBuilder;
            }
        } else {
            persistentHashMapBuilder2 = persistentHashMapBuilder;
            trieNodeMutablePut = trieNodeNodeAtIndex$runtime.mutablePut(i, obj, obj2, i2 + 5, persistentHashMapBuilder2);
        }
        return trieNodeNodeAtIndex$runtime == trieNodeMutablePut ? this : mutableUpdateNodeAtIndex(iNodeIndex$runtime, trieNodeMutablePut, persistentHashMapBuilder2.getOwnership());
    }

    public final TrieNode mutablePutAll(TrieNode trieNode, int i, DeltaCounter deltaCounter, PersistentHashMapBuilder persistentHashMapBuilder) {
        TrieNode trieNodeMakeNode;
        if (this == trieNode) {
            deltaCounter.plusAssign(calculateSize());
            return this;
        }
        int i2 = 0;
        if (i > 30) {
            MutabilityOwnership ownership = persistentHashMapBuilder.getOwnership();
            int i3 = trieNode.nodeMap;
            Object[] objArr = this.buffer;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + trieNode.buffer.length);
            int length = this.buffer.length;
            IntProgression intProgressionStep = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, trieNode.buffer.length), 2);
            int first = intProgressionStep.getFirst();
            int last = intProgressionStep.getLast();
            int step = intProgressionStep.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                while (true) {
                    if (collisionContainsKey(trieNode.buffer[first])) {
                        deltaCounter.setCount(deltaCounter.getCount() + 1);
                    } else {
                        Object[] objArr2 = trieNode.buffer;
                        objArrCopyOf[length] = objArr2[first];
                        objArrCopyOf[length + 1] = objArr2[first + 1];
                        length += 2;
                    }
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            }
            if (length != this.buffer.length) {
                return length == trieNode.buffer.length ? trieNode : length == objArrCopyOf.length ? new TrieNode(0, 0, objArrCopyOf, ownership) : new TrieNode(0, 0, Arrays.copyOf(objArrCopyOf, length), ownership);
            }
        } else {
            int i4 = this.nodeMap | trieNode.nodeMap;
            int i5 = this.dataMap;
            int i6 = trieNode.dataMap;
            int i7 = (i5 ^ i6) & (~i4);
            int i8 = i5 & i6;
            while (i8 != 0) {
                int iLowestOneBit = Integer.lowestOneBit(i8);
                if (Intrinsics.areEqual(this.buffer[entryKeyIndex$runtime(iLowestOneBit)], trieNode.buffer[trieNode.entryKeyIndex$runtime(iLowestOneBit)])) {
                    i7 |= iLowestOneBit;
                } else {
                    i4 |= iLowestOneBit;
                }
                i8 ^= iLowestOneBit;
            }
            if ((i4 & i7) != 0) {
                PreconditionsKt.throwIllegalStateException("Check failed.");
            }
            TrieNode trieNode2 = (Intrinsics.areEqual(this.ownedBy, persistentHashMapBuilder.getOwnership()) && this.dataMap == i7 && this.nodeMap == i4) ? this : new TrieNode(i7, i4, new Object[Integer.bitCount(i4) + (Integer.bitCount(i7) * 2)]);
            int i9 = 0;
            while (i4 != 0) {
                int iLowestOneBit2 = Integer.lowestOneBit(i4);
                Object[] objArr3 = trieNode2.buffer;
                int length2 = (objArr3.length - 1) - i9;
                if (hasNodeAt(iLowestOneBit2)) {
                    trieNodeMakeNode = nodeAtIndex$runtime(nodeIndex$runtime(iLowestOneBit2));
                    if (trieNode.hasNodeAt(iLowestOneBit2)) {
                        trieNodeMakeNode = trieNodeMakeNode.mutablePutAll(trieNode.nodeAtIndex$runtime(trieNode.nodeIndex$runtime(iLowestOneBit2)), i + 5, deltaCounter, persistentHashMapBuilder);
                    } else if (trieNode.hasEntryAt$runtime(iLowestOneBit2)) {
                        int iEntryKeyIndex$runtime = trieNode.entryKeyIndex$runtime(iLowestOneBit2);
                        Object obj = trieNode.buffer[iEntryKeyIndex$runtime];
                        Object objValueAtKeyIndex = trieNode.valueAtKeyIndex(iEntryKeyIndex$runtime);
                        int size = persistentHashMapBuilder.getSize();
                        trieNodeMakeNode = trieNodeMakeNode.mutablePut(obj != null ? obj.hashCode() : i2, obj, objValueAtKeyIndex, i + 5, persistentHashMapBuilder);
                        if (persistentHashMapBuilder.getSize() == size) {
                            deltaCounter.setCount(deltaCounter.getCount() + 1);
                        }
                    }
                } else if (trieNode.hasNodeAt(iLowestOneBit2)) {
                    TrieNode trieNodeNodeAtIndex$runtime = trieNode.nodeAtIndex$runtime(trieNode.nodeIndex$runtime(iLowestOneBit2));
                    if (hasEntryAt$runtime(iLowestOneBit2)) {
                        int iEntryKeyIndex$runtime2 = entryKeyIndex$runtime(iLowestOneBit2);
                        Object obj2 = this.buffer[iEntryKeyIndex$runtime2];
                        int iHashCode = obj2 != null ? obj2.hashCode() : i2;
                        int i10 = i + 5;
                        if (trieNodeNodeAtIndex$runtime.containsKey(iHashCode, i10, obj2)) {
                            deltaCounter.setCount(deltaCounter.getCount() + 1);
                            trieNodeMakeNode = trieNodeNodeAtIndex$runtime;
                        } else {
                            trieNodeMakeNode = trieNodeNodeAtIndex$runtime.mutablePut(obj2 != null ? obj2.hashCode() : 0, obj2, valueAtKeyIndex(iEntryKeyIndex$runtime2), i10, persistentHashMapBuilder);
                        }
                    } else {
                        trieNodeMakeNode = trieNodeNodeAtIndex$runtime;
                    }
                } else {
                    int iEntryKeyIndex$runtime3 = entryKeyIndex$runtime(iLowestOneBit2);
                    Object obj3 = this.buffer[iEntryKeyIndex$runtime3];
                    Object objValueAtKeyIndex2 = valueAtKeyIndex(iEntryKeyIndex$runtime3);
                    int iEntryKeyIndex$runtime4 = trieNode.entryKeyIndex$runtime(iLowestOneBit2);
                    Object obj4 = trieNode.buffer[iEntryKeyIndex$runtime4];
                    trieNodeMakeNode = makeNode(obj3 != null ? obj3.hashCode() : 0, obj3, objValueAtKeyIndex2, obj4 != null ? obj4.hashCode() : 0, obj4, trieNode.valueAtKeyIndex(iEntryKeyIndex$runtime4), i + 5, persistentHashMapBuilder.getOwnership());
                }
                objArr3[length2] = trieNodeMakeNode;
                i9++;
                i4 ^= iLowestOneBit2;
                i2 = 0;
            }
            int i11 = 0;
            while (i7 != 0) {
                int iLowestOneBit3 = Integer.lowestOneBit(i7);
                int i12 = i11 * 2;
                if (trieNode.hasEntryAt$runtime(iLowestOneBit3)) {
                    int iEntryKeyIndex$runtime5 = trieNode.entryKeyIndex$runtime(iLowestOneBit3);
                    Object[] objArr4 = trieNode2.buffer;
                    objArr4[i12] = trieNode.buffer[iEntryKeyIndex$runtime5];
                    objArr4[i12 + 1] = trieNode.valueAtKeyIndex(iEntryKeyIndex$runtime5);
                    if (hasEntryAt$runtime(iLowestOneBit3)) {
                        deltaCounter.setCount(deltaCounter.getCount() + 1);
                    }
                } else {
                    int iEntryKeyIndex$runtime6 = entryKeyIndex$runtime(iLowestOneBit3);
                    Object[] objArr5 = trieNode2.buffer;
                    objArr5[i12] = this.buffer[iEntryKeyIndex$runtime6];
                    objArr5[i12 + 1] = valueAtKeyIndex(iEntryKeyIndex$runtime6);
                }
                i11++;
                i7 ^= iLowestOneBit3;
            }
            if (!elementsIdentityEquals(trieNode2)) {
                return trieNode.elementsIdentityEquals(trieNode2) ? trieNode : trieNode2;
            }
        }
        return this;
    }

    public final TrieNode mutableRemove(int i, Object obj, Object obj2, int i2, PersistentHashMapBuilder persistentHashMapBuilder) {
        PersistentHashMapBuilder persistentHashMapBuilder2;
        TrieNode trieNodeMutableRemove;
        int iIndexSegment = 1 << TrieNodeKt.indexSegment(i, i2);
        if (hasEntryAt$runtime(iIndexSegment)) {
            int iEntryKeyIndex$runtime = entryKeyIndex$runtime(iIndexSegment);
            return (Intrinsics.areEqual(obj, this.buffer[iEntryKeyIndex$runtime]) && Intrinsics.areEqual(obj2, valueAtKeyIndex(iEntryKeyIndex$runtime))) ? mutableRemoveEntryAtIndex(iEntryKeyIndex$runtime, iIndexSegment, persistentHashMapBuilder) : this;
        }
        if (!hasNodeAt(iIndexSegment)) {
            return this;
        }
        int iNodeIndex$runtime = nodeIndex$runtime(iIndexSegment);
        TrieNode trieNodeNodeAtIndex$runtime = nodeAtIndex$runtime(iNodeIndex$runtime);
        if (i2 == 30) {
            IntProgression intProgressionStep = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, trieNodeNodeAtIndex$runtime.buffer.length), 2);
            int first = intProgressionStep.getFirst();
            int last = intProgressionStep.getLast();
            int step = intProgressionStep.getStep();
            if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
                trieNodeMutableRemove = trieNodeNodeAtIndex$runtime;
                persistentHashMapBuilder2 = persistentHashMapBuilder;
            } else {
                while (true) {
                    if (!Intrinsics.areEqual(obj, trieNodeNodeAtIndex$runtime.buffer[first]) || !Intrinsics.areEqual(obj2, trieNodeNodeAtIndex$runtime.valueAtKeyIndex(first))) {
                        if (first == last) {
                            break;
                        }
                        first += step;
                    } else {
                        trieNodeMutableRemove = trieNodeNodeAtIndex$runtime.mutableCollisionRemoveEntryAtIndex(first, persistentHashMapBuilder);
                        break;
                    }
                }
                trieNodeMutableRemove = trieNodeNodeAtIndex$runtime;
                persistentHashMapBuilder2 = persistentHashMapBuilder;
            }
        } else {
            persistentHashMapBuilder2 = persistentHashMapBuilder;
            trieNodeMutableRemove = trieNodeNodeAtIndex$runtime.mutableRemove(i, obj, obj2, i2 + 5, persistentHashMapBuilder2);
        }
        return mutableReplaceNode(trieNodeNodeAtIndex$runtime, trieNodeMutableRemove, iNodeIndex$runtime, iIndexSegment, persistentHashMapBuilder2.getOwnership());
    }

    public final TrieNode mutableRemoveEntryAtIndex(int i, int i2, PersistentHashMapBuilder persistentHashMapBuilder) {
        persistentHashMapBuilder.setSize(persistentHashMapBuilder.getSize() - 1);
        persistentHashMapBuilder.setOperationResult$runtime(valueAtKeyIndex(i));
        if (this.buffer.length == 2) {
            return null;
        }
        MutabilityOwnership mutabilityOwnership = this.ownedBy;
        MutabilityOwnership ownership = persistentHashMapBuilder.getOwnership();
        Object[] objArr = this.buffer;
        if (mutabilityOwnership != ownership) {
            return new TrieNode(i2 ^ this.dataMap, this.nodeMap, TrieNodeKt.access$removeEntryAtIndex(i, objArr), persistentHashMapBuilder.getOwnership());
        }
        this.buffer = TrieNodeKt.access$removeEntryAtIndex(i, objArr);
        this.dataMap ^= i2;
        return this;
    }

    public final TrieNode mutableReplaceNode(TrieNode trieNode, TrieNode trieNode2, int i, int i2, MutabilityOwnership mutabilityOwnership) {
        if (trieNode2 != null) {
            return (this.ownedBy == mutabilityOwnership || trieNode != trieNode2) ? mutableUpdateNodeAtIndex(i, trieNode2, mutabilityOwnership) : this;
        }
        Object[] objArr = this.buffer;
        if (objArr.length == 1) {
            return null;
        }
        if (this.ownedBy != mutabilityOwnership) {
            return new TrieNode(this.dataMap, this.nodeMap ^ i2, TrieNodeKt.access$removeNodeAtIndex(i, objArr), mutabilityOwnership);
        }
        this.buffer = TrieNodeKt.access$removeNodeAtIndex(i, objArr);
        this.nodeMap ^= i2;
        return this;
    }

    public final TrieNode mutableUpdateNodeAtIndex(int i, TrieNode trieNode, MutabilityOwnership mutabilityOwnership) {
        Object[] objArr = this.buffer;
        if (objArr.length == 1 && trieNode.buffer.length == 2 && trieNode.nodeMap == 0) {
            trieNode.dataMap = this.nodeMap;
            return trieNode;
        }
        if (this.ownedBy == mutabilityOwnership) {
            objArr[i] = trieNode;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[i] = trieNode;
        return new TrieNode(this.dataMap, this.nodeMap, objArrCopyOf, mutabilityOwnership);
    }

    public final TrieNode nodeAtIndex$runtime(int i) {
        return (TrieNode) this.buffer[i];
    }

    public final int nodeIndex$runtime(int i) {
        return (this.buffer.length - 1) - Integer.bitCount(this.nodeMap & (i - 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ce, code lost:
    
        if (r12 != null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00d7, code lost:
    
        if (r12 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00da, code lost:
    
        r12.setNode(updateNodeAtIndex(r10, r4, r12.getNode()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e5, code lost:
    
        return r12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode.ModificationResult put(int r11, java.lang.Object r12, java.lang.Object r13, int r14) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode.put(int, java.lang.Object, java.lang.Object, int):androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode$ModificationResult");
    }

    public final TrieNode remove(int i, Object obj, Object obj2, int i2) {
        int iIndexSegment = 1 << TrieNodeKt.indexSegment(i, i2);
        TrieNode trieNodeRemove = null;
        if (hasEntryAt$runtime(iIndexSegment)) {
            int iEntryKeyIndex$runtime = entryKeyIndex$runtime(iIndexSegment);
            if (!Intrinsics.areEqual(obj, this.buffer[iEntryKeyIndex$runtime]) || !Intrinsics.areEqual(obj2, valueAtKeyIndex(iEntryKeyIndex$runtime))) {
                return this;
            }
            Object[] objArr = this.buffer;
            if (objArr.length == 2) {
                return null;
            }
            return new TrieNode(this.dataMap ^ iIndexSegment, this.nodeMap, TrieNodeKt.access$removeEntryAtIndex(iEntryKeyIndex$runtime, objArr));
        }
        if (!hasNodeAt(iIndexSegment)) {
            return this;
        }
        int iNodeIndex$runtime = nodeIndex$runtime(iIndexSegment);
        TrieNode trieNodeNodeAtIndex$runtime = nodeAtIndex$runtime(iNodeIndex$runtime);
        if (i2 == 30) {
            IntProgression intProgressionStep = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, trieNodeNodeAtIndex$runtime.buffer.length), 2);
            int first = intProgressionStep.getFirst();
            int last = intProgressionStep.getLast();
            int step = intProgressionStep.getStep();
            if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
                trieNodeRemove = trieNodeNodeAtIndex$runtime;
            } else {
                while (true) {
                    if (!Intrinsics.areEqual(obj, trieNodeNodeAtIndex$runtime.buffer[first]) || !Intrinsics.areEqual(obj2, trieNodeNodeAtIndex$runtime.valueAtKeyIndex(first))) {
                        if (first == last) {
                            break;
                        }
                        first += step;
                    } else {
                        Object[] objArr2 = trieNodeNodeAtIndex$runtime.buffer;
                        if (objArr2.length != 2) {
                            trieNodeRemove = new TrieNode(0, 0, TrieNodeKt.access$removeEntryAtIndex(first, objArr2));
                        }
                    }
                }
                trieNodeRemove = trieNodeNodeAtIndex$runtime;
            }
        } else {
            trieNodeRemove = trieNodeNodeAtIndex$runtime.remove(i, obj, obj2, i2 + 5);
        }
        return replaceNode(trieNodeNodeAtIndex$runtime, trieNodeRemove, iNodeIndex$runtime, iIndexSegment);
    }

    public final TrieNode replaceNode(TrieNode trieNode, TrieNode trieNode2, int i, int i2) {
        if (trieNode2 != null) {
            return trieNode != trieNode2 ? updateNodeAtIndex(i, i2, trieNode2) : this;
        }
        Object[] objArr = this.buffer;
        if (objArr.length == 1) {
            return null;
        }
        return new TrieNode(this.dataMap, this.nodeMap ^ i2, TrieNodeKt.access$removeNodeAtIndex(i, objArr));
    }

    public final TrieNode updateNodeAtIndex(int i, int i2, TrieNode trieNode) {
        Object[] objArr = trieNode.buffer;
        if (objArr.length != 2 || trieNode.nodeMap != 0) {
            Object[] objArr2 = this.buffer;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            objArrCopyOf[i] = trieNode;
            return new TrieNode(this.dataMap, this.nodeMap, objArrCopyOf);
        }
        if (this.buffer.length == 1) {
            trieNode.dataMap = this.nodeMap;
            return trieNode;
        }
        int iEntryKeyIndex$runtime = entryKeyIndex$runtime(i2);
        Object[] objArr3 = this.buffer;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        ArraysKt___ArraysJvmKt.copyInto(objArrCopyOf2, objArrCopyOf2, i + 2, i + 1, objArr3.length);
        ArraysKt___ArraysJvmKt.copyInto(objArrCopyOf2, objArrCopyOf2, iEntryKeyIndex$runtime + 2, iEntryKeyIndex$runtime, i);
        objArrCopyOf2[iEntryKeyIndex$runtime] = obj;
        objArrCopyOf2[iEntryKeyIndex$runtime + 1] = obj2;
        return new TrieNode(this.dataMap ^ i2, this.nodeMap ^ i2, objArrCopyOf2);
    }

    public final Object valueAtKeyIndex(int i) {
        return this.buffer[i + 1];
    }

    public TrieNode(int i, int i2, Object[] objArr) {
        this(i, i2, objArr, null);
    }

    public final TrieNode mutableRemove(int i, Object obj, int i2, PersistentHashMapBuilder persistentHashMapBuilder) {
        TrieNode trieNodeMutableRemove;
        int iIndexSegment = 1 << TrieNodeKt.indexSegment(i, i2);
        if (hasEntryAt$runtime(iIndexSegment)) {
            int iEntryKeyIndex$runtime = entryKeyIndex$runtime(iIndexSegment);
            if (Intrinsics.areEqual(obj, this.buffer[iEntryKeyIndex$runtime])) {
                return mutableRemoveEntryAtIndex(iEntryKeyIndex$runtime, iIndexSegment, persistentHashMapBuilder);
            }
        } else if (hasNodeAt(iIndexSegment)) {
            int iNodeIndex$runtime = nodeIndex$runtime(iIndexSegment);
            TrieNode trieNodeNodeAtIndex$runtime = nodeAtIndex$runtime(iNodeIndex$runtime);
            if (i2 == 30) {
                IntProgression intProgressionStep = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, trieNodeNodeAtIndex$runtime.buffer.length), 2);
                int first = intProgressionStep.getFirst();
                int last = intProgressionStep.getLast();
                int step = intProgressionStep.getStep();
                if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
                    trieNodeMutableRemove = trieNodeNodeAtIndex$runtime;
                    break;
                }
                while (!Intrinsics.areEqual(obj, trieNodeNodeAtIndex$runtime.buffer[first])) {
                    if (first == last) {
                        trieNodeMutableRemove = trieNodeNodeAtIndex$runtime;
                        break;
                    }
                    first += step;
                }
                trieNodeMutableRemove = trieNodeNodeAtIndex$runtime.mutableCollisionRemoveEntryAtIndex(first, persistentHashMapBuilder);
            } else {
                trieNodeMutableRemove = trieNodeNodeAtIndex$runtime.mutableRemove(i, obj, i2 + 5, persistentHashMapBuilder);
            }
            return mutableReplaceNode(trieNodeNodeAtIndex$runtime, trieNodeMutableRemove, iNodeIndex$runtime, iIndexSegment, persistentHashMapBuilder.getOwnership());
        }
        return this;
    }

    public final TrieNode remove(int i, Object obj, int i2) {
        int iIndexSegment = 1 << TrieNodeKt.indexSegment(i, i2);
        TrieNode trieNodeRemove = null;
        if (hasEntryAt$runtime(iIndexSegment)) {
            int iEntryKeyIndex$runtime = entryKeyIndex$runtime(iIndexSegment);
            if (!Intrinsics.areEqual(obj, this.buffer[iEntryKeyIndex$runtime])) {
                return this;
            }
            Object[] objArr = this.buffer;
            if (objArr.length == 2) {
                return null;
            }
            return new TrieNode(this.dataMap ^ iIndexSegment, this.nodeMap, TrieNodeKt.access$removeEntryAtIndex(iEntryKeyIndex$runtime, objArr));
        }
        if (!hasNodeAt(iIndexSegment)) {
            return this;
        }
        int iNodeIndex$runtime = nodeIndex$runtime(iIndexSegment);
        TrieNode trieNodeNodeAtIndex$runtime = nodeAtIndex$runtime(iNodeIndex$runtime);
        if (i2 == 30) {
            IntProgression intProgressionStep = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, trieNodeNodeAtIndex$runtime.buffer.length), 2);
            int first = intProgressionStep.getFirst();
            int last = intProgressionStep.getLast();
            int step = intProgressionStep.getStep();
            if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
                trieNodeRemove = trieNodeNodeAtIndex$runtime;
                break;
            }
            while (!Intrinsics.areEqual(obj, trieNodeNodeAtIndex$runtime.buffer[first])) {
                if (first == last) {
                    trieNodeRemove = trieNodeNodeAtIndex$runtime;
                    break;
                }
                first += step;
            }
            Object[] objArr2 = trieNodeNodeAtIndex$runtime.buffer;
            if (objArr2.length != 2) {
                trieNodeRemove = new TrieNode(0, 0, TrieNodeKt.access$removeEntryAtIndex(first, objArr2));
            }
        } else {
            trieNodeRemove = trieNodeNodeAtIndex$runtime.remove(i, obj, i2 + 5);
        }
        return replaceNode(trieNodeNodeAtIndex$runtime, trieNodeRemove, iNodeIndex$runtime, iIndexSegment);
    }
}
