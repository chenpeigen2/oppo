package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet;

import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TrieNode {
    public static final Companion Companion = new Companion();
    private static final TrieNode EMPTY = new TrieNode(0, new Object[0]);
    public int bitmap;
    private Object[] buffer;
    private MutabilityOwnership ownedBy;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final TrieNode getEMPTY$runtime() {
            return TrieNode.EMPTY;
        }
    }

    public TrieNode(int i, Object[] objArr, MutabilityOwnership mutabilityOwnership) {
        this.bitmap = i;
        this.buffer = objArr;
        this.ownedBy = mutabilityOwnership;
    }

    public static TrieNode makeNode(int i, Object obj, int i2, Object obj2, int i3, MutabilityOwnership mutabilityOwnership) {
        if (i3 > 30) {
            return new TrieNode(0, new Object[]{obj, obj2}, mutabilityOwnership);
        }
        int iIndexSegment = TrieNodeKt.indexSegment(i, i3);
        int iIndexSegment2 = TrieNodeKt.indexSegment(i2, i3);
        if (iIndexSegment != iIndexSegment2) {
            return new TrieNode((1 << iIndexSegment) | (1 << iIndexSegment2), iIndexSegment < iIndexSegment2 ? new Object[]{obj, obj2} : new Object[]{obj2, obj}, mutabilityOwnership);
        }
        return new TrieNode(1 << iIndexSegment, new Object[]{makeNode(i, obj, i2, obj2, i3 + 5, mutabilityOwnership)}, mutabilityOwnership);
    }

    public final TrieNode add(int i, Object obj, int i2) {
        int iIndexSegment = 1 << TrieNodeKt.indexSegment(i, i2);
        if (hasNoCellAt(iIndexSegment)) {
            return new TrieNode(this.bitmap | iIndexSegment, TrieNodeKt.access$addElementAtIndex(indexOfCellAt$runtime(iIndexSegment), obj, this.buffer));
        }
        int iIndexOfCellAt$runtime = indexOfCellAt$runtime(iIndexSegment);
        Object obj2 = this.buffer[iIndexOfCellAt$runtime];
        if (obj2 instanceof TrieNode) {
            TrieNode trieNode = (TrieNode) obj2;
            TrieNode trieNode2 = i2 == 30 ? ArraysKt___ArraysKt.contains(trieNode.buffer, obj) ? trieNode : new TrieNode(0, TrieNodeKt.access$addElementAtIndex(0, obj, trieNode.buffer)) : trieNode.add(i, obj, i2 + 5);
            if (trieNode != trieNode2) {
                return updateNodeAtIndex(trieNode2, iIndexOfCellAt$runtime);
            }
        } else if (!Intrinsics.areEqual(obj, obj2)) {
            Object[] objArr = this.buffer;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            objArrCopyOf[iIndexOfCellAt$runtime] = makeNodeAtIndex(iIndexOfCellAt$runtime, i, obj, i2, null);
            return new TrieNode(this.bitmap, objArrCopyOf);
        }
        return this;
    }

    public final int calculateSize() {
        int i = this.bitmap;
        Object[] objArr = this.buffer;
        if (i == 0) {
            return objArr.length;
        }
        int iCalculateSize = 0;
        for (Object obj : objArr) {
            iCalculateSize += obj instanceof TrieNode ? ((TrieNode) obj).calculateSize() : 1;
        }
        return iCalculateSize;
    }

    public final boolean contains(int i, int i2, Object obj) {
        int iIndexSegment = 1 << TrieNodeKt.indexSegment(i, i2);
        if (hasNoCellAt(iIndexSegment)) {
            return false;
        }
        Object obj2 = this.buffer[indexOfCellAt$runtime(iIndexSegment)];
        if (!(obj2 instanceof TrieNode)) {
            return Intrinsics.areEqual(obj, obj2);
        }
        TrieNode trieNode = (TrieNode) obj2;
        return i2 == 30 ? ArraysKt___ArraysKt.contains(trieNode.buffer, obj) : trieNode.contains(i, i2 + 5, obj);
    }

    public final boolean containsAll(TrieNode trieNode, int i) {
        if (this == trieNode) {
            return true;
        }
        if (i > 30) {
            for (Object obj : trieNode.buffer) {
                if (!ArraysKt___ArraysKt.contains(this.buffer, obj)) {
                    return false;
                }
            }
            return true;
        }
        int i2 = this.bitmap;
        int i3 = trieNode.bitmap;
        int i4 = i2 & i3;
        if (i4 != i3) {
            return false;
        }
        while (i4 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i4);
            int iIndexOfCellAt$runtime = indexOfCellAt$runtime(iLowestOneBit);
            int iIndexOfCellAt$runtime2 = trieNode.indexOfCellAt$runtime(iLowestOneBit);
            Object obj2 = this.buffer[iIndexOfCellAt$runtime];
            Object obj3 = trieNode.buffer[iIndexOfCellAt$runtime2];
            boolean z = obj2 instanceof TrieNode;
            boolean z2 = obj3 instanceof TrieNode;
            if (z && z2) {
                if (!((TrieNode) obj2).containsAll((TrieNode) obj3, i + 5)) {
                    return false;
                }
            } else if (z) {
                if (!((TrieNode) obj2).contains(obj3 != null ? obj3.hashCode() : 0, i + 5, obj3)) {
                    return false;
                }
            } else if (z2 || !Intrinsics.areEqual(obj2, obj3)) {
                return false;
            }
            i4 ^= iLowestOneBit;
        }
        return true;
    }

    public final boolean elementsIdentityEquals(TrieNode trieNode) {
        if (this == trieNode) {
            return true;
        }
        if (this.bitmap == trieNode.bitmap) {
            int length = this.buffer.length;
            for (int i = 0; i < length; i++) {
                if (this.buffer[i] == trieNode.buffer[i]) {
                }
            }
            return true;
        }
        return false;
    }

    public final int getBitmap() {
        return this.bitmap;
    }

    public final Object[] getBuffer() {
        return this.buffer;
    }

    public final MutabilityOwnership getOwnedBy() {
        return this.ownedBy;
    }

    public final boolean hasNoCellAt(int i) {
        return (this.bitmap & i) == 0;
    }

    public final int indexOfCellAt$runtime(int i) {
        return Integer.bitCount(this.bitmap & (i - 1));
    }

    public final TrieNode makeNodeAtIndex(int i, int i2, Object obj, int i3, MutabilityOwnership mutabilityOwnership) {
        Object obj2 = this.buffer[i];
        return makeNode(obj2 != null ? obj2.hashCode() : 0, obj2, i2, obj, i3 + 5, mutabilityOwnership);
    }

    public final TrieNode mutableAdd(int i, Object obj, int i2, PersistentHashSetBuilder persistentHashSetBuilder) {
        TrieNode trieNodeMutableAdd;
        int iIndexSegment = 1 << TrieNodeKt.indexSegment(i, i2);
        if (hasNoCellAt(iIndexSegment)) {
            persistentHashSetBuilder.setSize(persistentHashSetBuilder.getSize() + 1);
            MutabilityOwnership ownership$runtime = persistentHashSetBuilder.getOwnership$runtime();
            int iIndexOfCellAt$runtime = indexOfCellAt$runtime(iIndexSegment);
            MutabilityOwnership mutabilityOwnership = this.ownedBy;
            Object[] objArr = this.buffer;
            if (mutabilityOwnership != ownership$runtime) {
                return new TrieNode(this.bitmap | iIndexSegment, TrieNodeKt.access$addElementAtIndex(iIndexOfCellAt$runtime, obj, objArr), ownership$runtime);
            }
            this.buffer = TrieNodeKt.access$addElementAtIndex(iIndexOfCellAt$runtime, obj, objArr);
            this.bitmap |= iIndexSegment;
            return this;
        }
        int iIndexOfCellAt$runtime2 = indexOfCellAt$runtime(iIndexSegment);
        Object obj2 = this.buffer[iIndexOfCellAt$runtime2];
        if (obj2 instanceof TrieNode) {
            TrieNode trieNode = (TrieNode) obj2;
            if (i2 != 30) {
                trieNodeMutableAdd = trieNode.mutableAdd(i, obj, i2 + 5, persistentHashSetBuilder);
            } else if (ArraysKt___ArraysKt.contains(trieNode.buffer, obj)) {
                trieNodeMutableAdd = trieNode;
            } else {
                persistentHashSetBuilder.setSize(persistentHashSetBuilder.getSize() + 1);
                MutabilityOwnership mutabilityOwnership2 = trieNode.ownedBy;
                MutabilityOwnership ownership$runtime2 = persistentHashSetBuilder.getOwnership$runtime();
                Object[] objArr2 = trieNode.buffer;
                if (mutabilityOwnership2 == ownership$runtime2) {
                    trieNode.buffer = TrieNodeKt.access$addElementAtIndex(0, obj, objArr2);
                    trieNodeMutableAdd = trieNode;
                } else {
                    trieNodeMutableAdd = new TrieNode(0, TrieNodeKt.access$addElementAtIndex(0, obj, objArr2), persistentHashSetBuilder.getOwnership$runtime());
                }
            }
            if (trieNode != trieNodeMutableAdd) {
                return mutableUpdateNodeAtIndex(iIndexOfCellAt$runtime2, trieNodeMutableAdd, persistentHashSetBuilder.getOwnership$runtime());
            }
        } else if (!Intrinsics.areEqual(obj, obj2)) {
            persistentHashSetBuilder.setSize(persistentHashSetBuilder.getSize() + 1);
            MutabilityOwnership ownership$runtime3 = persistentHashSetBuilder.getOwnership$runtime();
            MutabilityOwnership mutabilityOwnership3 = this.ownedBy;
            Object[] objArr3 = this.buffer;
            if (mutabilityOwnership3 == ownership$runtime3) {
                objArr3[iIndexOfCellAt$runtime2] = makeNodeAtIndex(iIndexOfCellAt$runtime2, i, obj, i2, ownership$runtime3);
                return this;
            }
            Object[] objArrCopyOf = Arrays.copyOf(objArr3, objArr3.length);
            objArrCopyOf[iIndexOfCellAt$runtime2] = makeNodeAtIndex(iIndexOfCellAt$runtime2, i, obj, i2, ownership$runtime3);
            return new TrieNode(this.bitmap, objArrCopyOf, ownership$runtime3);
        }
        return this;
    }

    public final TrieNode mutableAddAll(TrieNode trieNode, int i, DeltaCounter deltaCounter, PersistentHashSetBuilder persistentHashSetBuilder) {
        Object objMakeNode;
        if (this == trieNode) {
            deltaCounter.setCount(calculateSize() + deltaCounter.getCount());
            return this;
        }
        if (i > 30) {
            MutabilityOwnership ownership$runtime = persistentHashSetBuilder.getOwnership$runtime();
            Object[] objArr = this.buffer;
            if (this == trieNode) {
                deltaCounter.plusAssign(objArr.length);
                return this;
            }
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + trieNode.buffer.length);
            Object[] objArr2 = trieNode.buffer;
            int length = this.buffer.length;
            int i2 = 0;
            for (int i3 = 0; i3 < objArr2.length; i3++) {
                if (!ArraysKt___ArraysKt.contains(this.buffer, objArr2[i3])) {
                    objArrCopyOf[length + i2] = objArr2[i3];
                    i2++;
                }
            }
            int length2 = i2 + this.buffer.length;
            deltaCounter.plusAssign(objArrCopyOf.length - length2);
            if (length2 != this.buffer.length) {
                if (length2 == trieNode.buffer.length) {
                    return trieNode;
                }
                if (length2 != objArrCopyOf.length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, length2);
                }
                if (!Intrinsics.areEqual(this.ownedBy, ownership$runtime)) {
                    return new TrieNode(0, objArrCopyOf, ownership$runtime);
                }
                this.buffer = objArrCopyOf;
                return this;
            }
        } else {
            int i4 = this.bitmap;
            int i5 = trieNode.bitmap | i4;
            TrieNode trieNode2 = (i5 == i4 && Intrinsics.areEqual(this.ownedBy, persistentHashSetBuilder.getOwnership$runtime())) ? this : new TrieNode(i5, new Object[Integer.bitCount(i5)], persistentHashSetBuilder.getOwnership$runtime());
            int i6 = 0;
            while (i5 != 0) {
                int iLowestOneBit = Integer.lowestOneBit(i5);
                int iIndexOfCellAt$runtime = indexOfCellAt$runtime(iLowestOneBit);
                int iIndexOfCellAt$runtime2 = trieNode.indexOfCellAt$runtime(iLowestOneBit);
                Object[] objArr3 = trieNode2.buffer;
                if (hasNoCellAt(iLowestOneBit)) {
                    objMakeNode = trieNode.buffer[iIndexOfCellAt$runtime2];
                } else {
                    boolean zHasNoCellAt = trieNode.hasNoCellAt(iLowestOneBit);
                    Object[] objArr4 = this.buffer;
                    if (zHasNoCellAt) {
                        objMakeNode = objArr4[iIndexOfCellAt$runtime];
                    } else {
                        Object obj = objArr4[iIndexOfCellAt$runtime];
                        Object obj2 = trieNode.buffer[iIndexOfCellAt$runtime2];
                        boolean z = obj instanceof TrieNode;
                        boolean z2 = obj2 instanceof TrieNode;
                        if (z && z2) {
                            objMakeNode = ((TrieNode) obj).mutableAddAll((TrieNode) obj2, i + 5, deltaCounter, persistentHashSetBuilder);
                        } else if (z) {
                            TrieNode trieNode3 = (TrieNode) obj;
                            int size = persistentHashSetBuilder.getSize();
                            objMakeNode = trieNode3.mutableAdd(obj2 != null ? obj2.hashCode() : 0, obj2, i + 5, persistentHashSetBuilder);
                            if (persistentHashSetBuilder.getSize() == size) {
                                deltaCounter.setCount(deltaCounter.getCount() + 1);
                            }
                        } else if (z2) {
                            TrieNode trieNode4 = (TrieNode) obj2;
                            int size2 = persistentHashSetBuilder.getSize();
                            objMakeNode = trieNode4.mutableAdd(obj != null ? obj.hashCode() : 0, obj, i + 5, persistentHashSetBuilder);
                            if (persistentHashSetBuilder.getSize() == size2) {
                                deltaCounter.setCount(deltaCounter.getCount() + 1);
                            }
                        } else if (Intrinsics.areEqual(obj, obj2)) {
                            deltaCounter.setCount(deltaCounter.getCount() + 1);
                            objMakeNode = obj;
                        } else {
                            objMakeNode = makeNode(obj != null ? obj.hashCode() : 0, obj, obj2 != null ? obj2.hashCode() : 0, obj2, i + 5, persistentHashSetBuilder.getOwnership$runtime());
                        }
                    }
                }
                objArr3[i6] = objMakeNode;
                i6++;
                i5 ^= iLowestOneBit;
            }
            if (!elementsIdentityEquals(trieNode2)) {
                return trieNode.elementsIdentityEquals(trieNode2) ? trieNode : trieNode2;
            }
        }
        return this;
    }

    public final TrieNode mutableRemove(int i, Object obj, int i2, PersistentHashSetBuilder persistentHashSetBuilder) {
        TrieNode trieNodeMutableRemove;
        int iIndexSegment = 1 << TrieNodeKt.indexSegment(i, i2);
        if (!hasNoCellAt(iIndexSegment)) {
            int iIndexOfCellAt$runtime = indexOfCellAt$runtime(iIndexSegment);
            Object obj2 = this.buffer[iIndexOfCellAt$runtime];
            if (obj2 instanceof TrieNode) {
                TrieNode trieNode = (TrieNode) obj2;
                if (i2 == 30) {
                    int iIndexOf = ArraysKt___ArraysKt.indexOf(trieNode.buffer, obj);
                    if (iIndexOf != -1) {
                        persistentHashSetBuilder.setSize(persistentHashSetBuilder.getSize() - 1);
                        MutabilityOwnership ownership$runtime = persistentHashSetBuilder.getOwnership$runtime();
                        MutabilityOwnership mutabilityOwnership = trieNode.ownedBy;
                        Object[] objArr = trieNode.buffer;
                        if (mutabilityOwnership == ownership$runtime) {
                            trieNode.buffer = TrieNodeKt.access$removeCellAtIndex(iIndexOf, objArr);
                            trieNodeMutableRemove = trieNode;
                        } else {
                            trieNodeMutableRemove = new TrieNode(0, TrieNodeKt.access$removeCellAtIndex(iIndexOf, objArr), ownership$runtime);
                        }
                    } else {
                        trieNodeMutableRemove = trieNode;
                    }
                } else {
                    trieNodeMutableRemove = trieNode.mutableRemove(i, obj, i2 + 5, persistentHashSetBuilder);
                }
                if (this.ownedBy == persistentHashSetBuilder.getOwnership$runtime() || trieNode != trieNodeMutableRemove) {
                    return mutableUpdateNodeAtIndex(iIndexOfCellAt$runtime, trieNodeMutableRemove, persistentHashSetBuilder.getOwnership$runtime());
                }
            } else if (Intrinsics.areEqual(obj, obj2)) {
                persistentHashSetBuilder.setSize(persistentHashSetBuilder.getSize() - 1);
                MutabilityOwnership ownership$runtime2 = persistentHashSetBuilder.getOwnership$runtime();
                MutabilityOwnership mutabilityOwnership2 = this.ownedBy;
                Object[] objArr2 = this.buffer;
                if (mutabilityOwnership2 != ownership$runtime2) {
                    return new TrieNode(this.bitmap ^ iIndexSegment, TrieNodeKt.access$removeCellAtIndex(iIndexOfCellAt$runtime, objArr2), ownership$runtime2);
                }
                this.buffer = TrieNodeKt.access$removeCellAtIndex(iIndexOfCellAt$runtime, objArr2);
                this.bitmap ^= iIndexSegment;
                return this;
            }
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mutableRemoveAll(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode r19, int r20, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter r21, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder r22) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableRemoveAll(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode, int, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder):java.lang.Object");
    }

    public final Object mutableRetainAll(TrieNode trieNode, int i, DeltaCounter deltaCounter, PersistentHashSetBuilder persistentHashSetBuilder) {
        if (this == trieNode) {
            deltaCounter.plusAssign(calculateSize());
            return this;
        }
        if (i > 30) {
            MutabilityOwnership ownership$runtime = persistentHashSetBuilder.getOwnership$runtime();
            if (this == trieNode) {
                deltaCounter.plusAssign(this.buffer.length);
                return this;
            }
            boolean zAreEqual = Intrinsics.areEqual(ownership$runtime, this.ownedBy);
            Object[] objArr = this.buffer;
            if (!zAreEqual) {
                objArr = new Object[Math.min(objArr.length, trieNode.buffer.length)];
            }
            Object[] objArr2 = this.buffer;
            int i2 = 0;
            for (int i3 = 0; i3 < objArr2.length; i3++) {
                if (ArraysKt___ArraysKt.contains(trieNode.buffer, objArr2[i3])) {
                    objArr[i2] = objArr2[i3];
                    i2++;
                }
            }
            deltaCounter.plusAssign(i2);
            return i2 == 0 ? EMPTY : i2 == 1 ? objArr[0] : i2 == this.buffer.length ? this : i2 == trieNode.buffer.length ? trieNode : i2 == objArr.length ? new TrieNode(0, objArr, ownership$runtime) : new TrieNode(0, Arrays.copyOf(objArr, i2), ownership$runtime);
        }
        int i4 = this.bitmap & trieNode.bitmap;
        if (i4 == 0) {
            return EMPTY;
        }
        TrieNode trieNode2 = (Intrinsics.areEqual(this.ownedBy, persistentHashSetBuilder.getOwnership$runtime()) && i4 == this.bitmap) ? this : new TrieNode(i4, new Object[Integer.bitCount(i4)], persistentHashSetBuilder.getOwnership$runtime());
        int i5 = i4;
        int i6 = 0;
        int i7 = 0;
        while (i5 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i5);
            int iIndexOfCellAt$runtime = indexOfCellAt$runtime(iLowestOneBit);
            int iIndexOfCellAt$runtime2 = trieNode.indexOfCellAt$runtime(iLowestOneBit);
            Object objMutableRetainAll = this.buffer[iIndexOfCellAt$runtime];
            Object obj = trieNode.buffer[iIndexOfCellAt$runtime2];
            boolean z = objMutableRetainAll instanceof TrieNode;
            boolean z2 = obj instanceof TrieNode;
            if (z && z2) {
                objMutableRetainAll = ((TrieNode) objMutableRetainAll).mutableRetainAll((TrieNode) obj, i + 5, deltaCounter, persistentHashSetBuilder);
            } else if (z) {
                if (((TrieNode) objMutableRetainAll).contains(obj != null ? obj.hashCode() : 0, i + 5, obj)) {
                    deltaCounter.plusAssign(1);
                    objMutableRetainAll = obj;
                } else {
                    objMutableRetainAll = EMPTY;
                }
            } else if (z2) {
                if (((TrieNode) obj).contains(objMutableRetainAll != null ? objMutableRetainAll.hashCode() : 0, i + 5, objMutableRetainAll)) {
                    deltaCounter.plusAssign(1);
                } else {
                    objMutableRetainAll = EMPTY;
                }
            } else if (Intrinsics.areEqual(objMutableRetainAll, obj)) {
                deltaCounter.plusAssign(1);
            } else {
                objMutableRetainAll = EMPTY;
            }
            if (objMutableRetainAll != EMPTY) {
                i6 |= iLowestOneBit;
            }
            trieNode2.buffer[i7] = objMutableRetainAll;
            i7++;
            i5 ^= iLowestOneBit;
        }
        int iBitCount = Integer.bitCount(i6);
        if (i6 == 0) {
            return EMPTY;
        }
        if (i6 == i4) {
            return trieNode2.elementsIdentityEquals(this) ? this : trieNode2.elementsIdentityEquals(trieNode) ? trieNode : trieNode2;
        }
        if (iBitCount == 1 && i != 0) {
            Object obj2 = trieNode2.buffer[trieNode2.indexOfCellAt$runtime(i6)];
            return obj2 instanceof TrieNode ? new TrieNode(i6, new Object[]{obj2}, persistentHashSetBuilder.getOwnership$runtime()) : obj2;
        }
        Object[] objArr3 = new Object[iBitCount];
        Object[] objArr4 = trieNode2.buffer;
        int i8 = 0;
        for (int i9 = 0; i9 < objArr4.length; i9++) {
            if (objArr4[i9] != Companion.getEMPTY$runtime()) {
                objArr3[i8] = objArr4[i9];
                i8++;
            }
        }
        return new TrieNode(i6, objArr3, persistentHashSetBuilder.getOwnership$runtime());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r0v4 */
    public final TrieNode mutableUpdateNodeAtIndex(int i, TrieNode trieNode, MutabilityOwnership mutabilityOwnership) {
        ?? r0 = trieNode.buffer;
        if (r0.length == 1) {
            ?? r02 = r0[0];
            if (!(r02 instanceof TrieNode)) {
                if (this.buffer.length == 1) {
                    trieNode.bitmap = this.bitmap;
                    return trieNode;
                }
                trieNode = r02;
            }
        }
        MutabilityOwnership mutabilityOwnership2 = this.ownedBy;
        Object[] objArr = this.buffer;
        if (mutabilityOwnership2 == mutabilityOwnership) {
            objArr[i] = trieNode;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[i] = trieNode;
        return new TrieNode(this.bitmap, objArrCopyOf, mutabilityOwnership);
    }

    public final TrieNode remove(int i, Object obj, int i2) {
        TrieNode trieNodeRemove;
        int iIndexSegment = 1 << TrieNodeKt.indexSegment(i, i2);
        if (!hasNoCellAt(iIndexSegment)) {
            int iIndexOfCellAt$runtime = indexOfCellAt$runtime(iIndexSegment);
            Object obj2 = this.buffer[iIndexOfCellAt$runtime];
            if (obj2 instanceof TrieNode) {
                TrieNode trieNode = (TrieNode) obj2;
                if (i2 == 30) {
                    int iIndexOf = ArraysKt___ArraysKt.indexOf(trieNode.buffer, obj);
                    trieNodeRemove = iIndexOf != -1 ? new TrieNode(0, TrieNodeKt.access$removeCellAtIndex(iIndexOf, trieNode.buffer)) : trieNode;
                } else {
                    trieNodeRemove = trieNode.remove(i, obj, i2 + 5);
                }
                if (trieNode != trieNodeRemove) {
                    return updateNodeAtIndex(trieNodeRemove, iIndexOfCellAt$runtime);
                }
            } else if (Intrinsics.areEqual(obj, obj2)) {
                return new TrieNode(this.bitmap ^ iIndexSegment, TrieNodeKt.access$removeCellAtIndex(iIndexOfCellAt$runtime, this.buffer));
            }
        }
        return this;
    }

    public final void setBitmap(int i) {
        this.bitmap = i;
    }

    public final void setBuffer(Object[] objArr) {
        this.buffer = objArr;
    }

    public final void setOwnedBy(MutabilityOwnership mutabilityOwnership) {
        this.ownedBy = mutabilityOwnership;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r0v3 */
    public final TrieNode updateNodeAtIndex(TrieNode trieNode, int i) {
        ?? r0 = trieNode.buffer;
        if (r0.length == 1) {
            ?? r02 = r0[0];
            if (!(r02 instanceof TrieNode)) {
                if (this.buffer.length == 1) {
                    trieNode.bitmap = this.bitmap;
                    return trieNode;
                }
                trieNode = r02;
            }
        }
        Object[] objArr = this.buffer;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[i] = trieNode;
        return new TrieNode(this.bitmap, objArrCopyOf);
    }

    public TrieNode(int i, Object[] objArr) {
        this(i, objArr, null);
    }
}
