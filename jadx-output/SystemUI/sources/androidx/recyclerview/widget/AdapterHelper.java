package androidx.recyclerview.widget;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilderLinksIterator$$ExternalSyntheticOutline0;
import androidx.core.util.Pools$SimplePool;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.Gson$$ExternalSyntheticBUOutline0;
import java.util.ArrayList;
import java.util.List;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AdapterHelper {
    public RecyclerView.AnonymousClass7 mCallback;
    public int mExistingUpdateTypes;
    public OpReorderer mOpReorderer;
    public ArrayList mPendingUpdates;
    public ArrayList mPostponedList;
    public Pools$SimplePool mUpdateOpPool;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class UpdateOp {
        public int cmd;
        public int itemCount;
        public Object payload;
        public int positionStart;

        public final boolean equals(Object obj) {
            if (this != obj) {
                if (!(obj instanceof UpdateOp)) {
                    return false;
                }
                UpdateOp updateOp = (UpdateOp) obj;
                int i = this.cmd;
                if (i != updateOp.cmd) {
                    return false;
                }
                if (i != 8 || Math.abs(this.itemCount - this.positionStart) != 1 || this.itemCount != updateOp.positionStart || this.positionStart != updateOp.itemCount) {
                    if (this.itemCount != updateOp.itemCount || this.positionStart != updateOp.positionStart) {
                        return false;
                    }
                    Object obj2 = this.payload;
                    Object obj3 = updateOp.payload;
                    if (obj2 != null) {
                        if (!obj2.equals(obj3)) {
                            return false;
                        }
                    } else if (obj3 != null) {
                        return false;
                    }
                }
            }
            return true;
        }

        public final int hashCode() {
            return (((this.cmd * 31) + this.positionStart) * 31) + this.itemCount;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append("[");
            int i = this.cmd;
            sb.append(i != 1 ? i != 2 ? i != 4 ? i != 8 ? "??" : "mv" : "up" : "rm" : "add");
            sb.append(",s:");
            sb.append(this.positionStart);
            sb.append("c:");
            sb.append(this.itemCount);
            sb.append(",p:");
            return PersistentOrderedMapBuilderLinksIterator$$ExternalSyntheticOutline0.m(sb, this.payload, "]");
        }
    }

    public final boolean canFindInPreLayout(int i) {
        int size = this.mPostponedList.size();
        for (int i2 = 0; i2 < size; i2++) {
            UpdateOp updateOp = (UpdateOp) this.mPostponedList.get(i2);
            int i3 = updateOp.cmd;
            if (i3 != 8) {
                if (i3 == 1) {
                    int i4 = updateOp.positionStart;
                    int i5 = updateOp.itemCount + i4;
                    while (i4 < i5) {
                        if (findPositionOffset(i4, i2 + 1) == i) {
                            return true;
                        }
                        i4++;
                    }
                } else {
                    continue;
                }
            } else {
                if (findPositionOffset(updateOp.itemCount, i2 + 1) == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void consumePostponedUpdates() {
        int size = this.mPostponedList.size();
        for (int i = 0; i < size; i++) {
            this.mCallback.dispatchUpdate((UpdateOp) this.mPostponedList.get(i));
        }
        recycleUpdateOpsAndClearList(this.mPostponedList);
        this.mExistingUpdateTypes = 0;
    }

    public final void consumeUpdatesInOnePass() {
        RecyclerView.AnonymousClass7 anonymousClass7 = this.mCallback;
        consumePostponedUpdates();
        int size = this.mPendingUpdates.size();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.mPendingUpdates;
            if (i >= size) {
                recycleUpdateOpsAndClearList(arrayList);
                this.mExistingUpdateTypes = 0;
                return;
            }
            UpdateOp updateOp = (UpdateOp) arrayList.get(i);
            int i2 = updateOp.cmd;
            if (i2 == 1) {
                anonymousClass7.dispatchUpdate(updateOp);
                int i3 = updateOp.positionStart;
                int i4 = updateOp.itemCount;
                RecyclerView recyclerView = anonymousClass7.this$0;
                recyclerView.offsetPositionRecordsForInsert(i3, i4);
                recyclerView.mItemsAddedOrRemoved = true;
            } else if (i2 == 2) {
                anonymousClass7.dispatchUpdate(updateOp);
                int i5 = updateOp.positionStart;
                int i6 = updateOp.itemCount;
                RecyclerView recyclerView2 = anonymousClass7.this$0;
                recyclerView2.offsetPositionRecordsForRemove(i5, i6, true);
                recyclerView2.mItemsAddedOrRemoved = true;
                recyclerView2.mState.mDeletedInvisibleItemCountSincePreviousLayout += i6;
            } else if (i2 == 4) {
                anonymousClass7.dispatchUpdate(updateOp);
                int i7 = updateOp.positionStart;
                int i8 = updateOp.itemCount;
                Object obj = updateOp.payload;
                RecyclerView recyclerView3 = anonymousClass7.this$0;
                recyclerView3.viewRangeUpdate(i7, i8, obj);
                recyclerView3.mItemsChanged = true;
            } else if (i2 == 8) {
                anonymousClass7.dispatchUpdate(updateOp);
                int i9 = updateOp.positionStart;
                int i10 = updateOp.itemCount;
                RecyclerView recyclerView4 = anonymousClass7.this$0;
                recyclerView4.offsetPositionRecordsForMove(i9, i10);
                recyclerView4.mItemsAddedOrRemoved = true;
            }
            i++;
        }
    }

    public final void dispatchAndUpdateViewHolders(UpdateOp updateOp) {
        int i;
        Pools$SimplePool pools$SimplePool = this.mUpdateOpPool;
        int i2 = updateOp.cmd;
        if (i2 == 1 || i2 == 8) {
            Path$$ExternalSyntheticBUOutline0.m("should not dispatch add or move for pre layout");
            return;
        }
        int iUpdatePositionWithPostponed = updatePositionWithPostponed(updateOp.positionStart, i2);
        int i3 = updateOp.positionStart;
        int i4 = updateOp.cmd;
        if (i4 == 2) {
            i = 0;
        } else {
            if (i4 != 4) {
                Gson$$ExternalSyntheticBUOutline0.m(updateOp, "op should be remove or update.");
                return;
            }
            i = 1;
        }
        int i5 = 1;
        for (int i6 = 1; i6 < updateOp.itemCount; i6++) {
            int iUpdatePositionWithPostponed2 = updatePositionWithPostponed((i * i6) + updateOp.positionStart, updateOp.cmd);
            int i7 = updateOp.cmd;
            if (i7 == 2 ? iUpdatePositionWithPostponed2 != iUpdatePositionWithPostponed : !(i7 == 4 && iUpdatePositionWithPostponed2 == iUpdatePositionWithPostponed + 1)) {
                UpdateOp updateOpObtainUpdateOp = obtainUpdateOp(updateOp.payload, i7, iUpdatePositionWithPostponed, i5);
                dispatchFirstPassAndUpdateViewHolders(updateOpObtainUpdateOp, i3);
                updateOpObtainUpdateOp.payload = null;
                pools$SimplePool.release(updateOpObtainUpdateOp);
                if (updateOp.cmd == 4) {
                    i3 += i5;
                }
                i5 = 1;
                iUpdatePositionWithPostponed = iUpdatePositionWithPostponed2;
            } else {
                i5++;
            }
        }
        Object obj = updateOp.payload;
        updateOp.payload = null;
        pools$SimplePool.release(updateOp);
        if (i5 > 0) {
            UpdateOp updateOpObtainUpdateOp2 = obtainUpdateOp(obj, updateOp.cmd, iUpdatePositionWithPostponed, i5);
            dispatchFirstPassAndUpdateViewHolders(updateOpObtainUpdateOp2, i3);
            updateOpObtainUpdateOp2.payload = null;
            pools$SimplePool.release(updateOpObtainUpdateOp2);
        }
    }

    public final void dispatchFirstPassAndUpdateViewHolders(UpdateOp updateOp, int i) {
        RecyclerView.AnonymousClass7 anonymousClass7 = this.mCallback;
        anonymousClass7.dispatchUpdate(updateOp);
        RecyclerView recyclerView = anonymousClass7.this$0;
        int i2 = updateOp.cmd;
        if (i2 != 2) {
            if (i2 != 4) {
                Path$$ExternalSyntheticBUOutline0.m("only remove and update ops can be dispatched in first pass");
                return;
            } else {
                recyclerView.viewRangeUpdate(i, updateOp.itemCount, updateOp.payload);
                recyclerView.mItemsChanged = true;
                return;
            }
        }
        int i3 = updateOp.itemCount;
        recyclerView.offsetPositionRecordsForRemove(i, i3, true);
        recyclerView.mItemsAddedOrRemoved = true;
        recyclerView.mState.mDeletedInvisibleItemCountSincePreviousLayout += i3;
    }

    public final int findPositionOffset(int i, int i2) {
        int size = this.mPostponedList.size();
        while (i2 < size) {
            UpdateOp updateOp = (UpdateOp) this.mPostponedList.get(i2);
            int i3 = updateOp.cmd;
            int i4 = updateOp.positionStart;
            if (i3 == 8) {
                if (i4 == i) {
                    i = updateOp.itemCount;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (updateOp.itemCount <= i) {
                        i++;
                    }
                }
            } else if (i4 > i) {
                continue;
            } else if (i3 == 2) {
                int i5 = updateOp.itemCount;
                if (i < i4 + i5) {
                    return -1;
                }
                i -= i5;
            } else if (i3 == 1) {
                i += updateOp.itemCount;
            }
            i2++;
        }
        return i;
    }

    public final boolean hasPendingUpdates() {
        return this.mPendingUpdates.size() > 0;
    }

    public final UpdateOp obtainUpdateOp(Object obj, int i, int i2, int i3) {
        UpdateOp updateOp = (UpdateOp) this.mUpdateOpPool.acquire();
        if (updateOp != null) {
            updateOp.cmd = i;
            updateOp.positionStart = i2;
            updateOp.itemCount = i3;
            updateOp.payload = obj;
            return updateOp;
        }
        UpdateOp updateOp2 = new UpdateOp();
        updateOp2.cmd = i;
        updateOp2.positionStart = i2;
        updateOp2.itemCount = i3;
        updateOp2.payload = obj;
        return updateOp2;
    }

    public final void postponeAndUpdateViewHolders(UpdateOp updateOp) {
        RecyclerView.AnonymousClass7 anonymousClass7 = this.mCallback;
        this.mPostponedList.add(updateOp);
        int i = updateOp.cmd;
        if (i == 1) {
            int i2 = updateOp.positionStart;
            int i3 = updateOp.itemCount;
            RecyclerView recyclerView = anonymousClass7.this$0;
            recyclerView.offsetPositionRecordsForInsert(i2, i3);
            recyclerView.mItemsAddedOrRemoved = true;
            return;
        }
        if (i == 2) {
            int i4 = updateOp.positionStart;
            int i5 = updateOp.itemCount;
            RecyclerView recyclerView2 = anonymousClass7.this$0;
            recyclerView2.offsetPositionRecordsForRemove(i4, i5, false);
            recyclerView2.mItemsAddedOrRemoved = true;
            return;
        }
        if (i == 4) {
            int i6 = updateOp.positionStart;
            int i7 = updateOp.itemCount;
            Object obj = updateOp.payload;
            RecyclerView recyclerView3 = anonymousClass7.this$0;
            recyclerView3.viewRangeUpdate(i6, i7, obj);
            recyclerView3.mItemsChanged = true;
            return;
        }
        if (i != 8) {
            Gson$$ExternalSyntheticBUOutline0.m(updateOp, "Unknown update op type for ");
            return;
        }
        int i8 = updateOp.positionStart;
        int i9 = updateOp.itemCount;
        RecyclerView recyclerView4 = anonymousClass7.this$0;
        recyclerView4.offsetPositionRecordsForMove(i8, i9);
        recyclerView4.mItemsAddedOrRemoved = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:188:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0126 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0119 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x000d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void preProcess() {
        /*
            Method dump skipped, instructions count: 692
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.preProcess():void");
    }

    public final void recycleUpdateOpsAndClearList(List list) {
        ArrayList arrayList = (ArrayList) list;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            UpdateOp updateOp = (UpdateOp) arrayList.get(i);
            updateOp.payload = null;
            this.mUpdateOpPool.release(updateOp);
        }
        arrayList.clear();
    }

    public final int updatePositionWithPostponed(int i, int i2) {
        ArrayList arrayList;
        int i3;
        int i4;
        Pools$SimplePool pools$SimplePool = this.mUpdateOpPool;
        int size = this.mPostponedList.size() - 1;
        while (true) {
            arrayList = this.mPostponedList;
            if (size < 0) {
                break;
            }
            UpdateOp updateOp = (UpdateOp) arrayList.get(size);
            int i5 = updateOp.cmd;
            int i6 = updateOp.positionStart;
            if (i5 == 8) {
                int i7 = updateOp.itemCount;
                if (i6 < i7) {
                    i4 = i7;
                    i3 = i6;
                } else {
                    i3 = i7;
                    i4 = i6;
                }
                if (i < i3 || i > i4) {
                    if (i < i6) {
                        if (i2 == 1) {
                            updateOp.positionStart = i6 + 1;
                            updateOp.itemCount = i7 + 1;
                        } else if (i2 == 2) {
                            updateOp.positionStart = i6 - 1;
                            updateOp.itemCount = i7 - 1;
                        }
                    }
                } else if (i3 == i6) {
                    if (i2 == 1) {
                        updateOp.itemCount = i7 + 1;
                    } else if (i2 == 2) {
                        updateOp.itemCount = i7 - 1;
                    }
                    i++;
                } else {
                    if (i2 == 1) {
                        updateOp.positionStart = i6 + 1;
                    } else if (i2 == 2) {
                        updateOp.positionStart = i6 - 1;
                    }
                    i--;
                }
            } else if (i6 <= i) {
                if (i5 == 1) {
                    i -= updateOp.itemCount;
                } else if (i5 == 2) {
                    i += updateOp.itemCount;
                }
            } else if (i2 == 1) {
                updateOp.positionStart = i6 + 1;
            } else if (i2 == 2) {
                updateOp.positionStart = i6 - 1;
            }
            size--;
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            UpdateOp updateOp2 = (UpdateOp) this.mPostponedList.get(size2);
            int i8 = updateOp2.cmd;
            int i9 = updateOp2.itemCount;
            if (i8 == 8) {
                if (i9 == updateOp2.positionStart || i9 < 0) {
                    this.mPostponedList.remove(size2);
                    updateOp2.payload = null;
                    pools$SimplePool.release(updateOp2);
                }
            } else if (i9 <= 0) {
                this.mPostponedList.remove(size2);
                updateOp2.payload = null;
                pools$SimplePool.release(updateOp2);
            }
        }
        return i;
    }
}
