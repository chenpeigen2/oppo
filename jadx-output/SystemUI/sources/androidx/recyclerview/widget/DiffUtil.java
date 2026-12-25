package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import java.lang.invoke.VarHandle;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class DiffUtil {
    public static final AnonymousClass1 DIAGONAL_COMPARATOR = new AnonymousClass1();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.recyclerview.widget.DiffUtil$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ((Diagonal) obj).x - ((Diagonal) obj2).x;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public abstract class Callback {
        public abstract boolean areContentsTheSame(int i, int i2);

        public abstract boolean areItemsTheSame(int i, int i2);

        public Object getChangePayload(int i, int i2) {
            return null;
        }

        public abstract int getNewListSize();

        public abstract int getOldListSize();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Diagonal {
        public final int size;
        public final int x;
        public final int y;

        public Diagonal(int i, int i2, int i3) {
            this.x = i;
            this.y = i2;
            this.size = i3;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public abstract class ItemCallback {
        public abstract boolean areContentsTheSame(Object obj, Object obj2);

        public abstract boolean areItemsTheSame(Object obj, Object obj2);

        public Object getChangePayload(Object obj, Object obj2) {
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class PostponedUpdate {
        public int currentPos;
        public final int posInOwnerList;
        public final boolean removal;

        public PostponedUpdate(int i, int i2, boolean z) {
            this.posInOwnerList = i;
            this.currentPos = i2;
            this.removal = z;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Range {
        public int newListEnd;
        public int newListStart;
        public int oldListEnd;
        public int oldListStart;

        public final int newSize() {
            return this.newListEnd - this.newListStart;
        }

        public final int oldSize() {
            return this.oldListEnd - this.oldListStart;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Snake {
        public int endX;
        public int endY;
        public boolean reverse;
        public int startX;
        public int startY;

        public final int diagonalSize() {
            return Math.min(this.endX - this.startX, this.endY - this.startY);
        }
    }

    public static DiffResult calculateDiff(Callback callback) {
        int i;
        int i2;
        Diagonal diagonal;
        int i3;
        int i4;
        int i5;
        Snake snake;
        int i6;
        Range range;
        int i7;
        Snake snake2;
        Snake snake3;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int oldListSize = callback.getOldListSize();
        int newListSize = callback.getNewListSize();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Range range2 = new Range();
        int i17 = 0;
        range2.oldListStart = 0;
        range2.oldListEnd = oldListSize;
        range2.newListStart = 0;
        range2.newListEnd = newListSize;
        arrayList2.add(range2);
        int i18 = oldListSize + newListSize;
        int i19 = 1;
        int i20 = 2;
        int i21 = (((i18 + 1) / 2) * 2) + 1;
        int[] iArr = new int[i21];
        int i22 = i21 / 2;
        int[] iArr2 = new int[i21];
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            Range range3 = (Range) arrayList2.remove(arrayList2.size() - i19);
            if (range3.oldSize() < i19 || range3.newSize() < i19) {
                i4 = i20;
                i5 = i22;
                snake = null;
            } else {
                int iNewSize = ((range3.newSize() + range3.oldSize()) + i19) / i20;
                int i23 = i19 + i22;
                iArr[i23] = range3.oldListStart;
                iArr2[i23] = range3.oldListEnd;
                int i24 = i17;
                while (i24 < iNewSize) {
                    int i25 = Math.abs(range3.oldSize() - range3.newSize()) % i20 == i19 ? i19 : i17;
                    int iOldSize = range3.oldSize() - range3.newSize();
                    i4 = i20;
                    int i26 = -i24;
                    int i27 = i26;
                    while (true) {
                        if (i27 > i24) {
                            i5 = i22;
                            i7 = iNewSize;
                            snake2 = null;
                            break;
                        }
                        if (i27 == i26 || (i27 != i24 && iArr[i27 + 1 + i22] > iArr[(i27 - 1) + i22])) {
                            i12 = iArr[i27 + 1 + i22];
                            i13 = i12;
                        } else {
                            i12 = iArr[(i27 - 1) + i22];
                            i13 = i12 + 1;
                        }
                        i5 = i22;
                        int i28 = ((i13 - range3.oldListStart) + range3.newListStart) - i27;
                        if (i24 == 0 || i13 != i12) {
                            i14 = i13;
                            i15 = i28;
                        } else {
                            i14 = i13;
                            i15 = i28 - 1;
                        }
                        int i29 = i27;
                        int i30 = i28;
                        int i31 = i14;
                        i7 = iNewSize;
                        while (i31 < range3.oldListEnd && i30 < range3.newListEnd && callback.areItemsTheSame(i31, i30)) {
                            i31++;
                            i30++;
                        }
                        iArr[i29 + i5] = i31;
                        if (i25 != 0) {
                            int i32 = iOldSize - i29;
                            i16 = i25;
                            if (i32 >= i26 + 1 && i32 <= i24 - 1 && iArr2[i32 + i5] <= i31) {
                                snake2 = new Snake();
                                snake2.startX = i12;
                                snake2.startY = i15;
                                snake2.endX = i31;
                                snake2.endY = i30;
                                snake2.reverse = false;
                                break;
                            }
                        } else {
                            i16 = i25;
                        }
                        i27 = i29 + 2;
                        i22 = i5;
                        iNewSize = i7;
                        i25 = i16;
                    }
                    if (snake2 != null) {
                        snake = snake2;
                        break;
                    }
                    boolean z = (range3.oldSize() - range3.newSize()) % 2 == 0;
                    int iOldSize2 = range3.oldSize() - range3.newSize();
                    int i33 = i26;
                    while (true) {
                        if (i33 > i24) {
                            snake3 = null;
                            break;
                        }
                        if (i33 == i26 || (i33 != i24 && iArr2[i33 + 1 + i5] < iArr2[(i33 - 1) + i5])) {
                            i8 = iArr2[i33 + 1 + i5];
                            i9 = i8;
                        } else {
                            i8 = iArr2[(i33 - 1) + i5];
                            i9 = i8 - 1;
                        }
                        int i34 = range3.newListEnd - ((range3.oldListEnd - i9) - i33);
                        int i35 = (i24 == 0 || i9 != i8) ? i34 : i34 + 1;
                        boolean z2 = z;
                        while (i9 > range3.oldListStart && i34 > range3.newListStart) {
                            i10 = iOldSize2;
                            if (!callback.areItemsTheSame(i9 - 1, i34 - 1)) {
                                break;
                            }
                            i9--;
                            i34--;
                            iOldSize2 = i10;
                        }
                        i10 = iOldSize2;
                        iArr2[i33 + i5] = i9;
                        if (z2 && (i11 = i10 - i33) >= i26 && i11 <= i24 && iArr[i11 + i5] >= i9) {
                            snake3 = new Snake();
                            snake3.startX = i9;
                            snake3.startY = i34;
                            snake3.endX = i8;
                            snake3.endY = i35;
                            snake3.reverse = true;
                            break;
                        }
                        i33 += 2;
                        z = z2;
                        iOldSize2 = i10;
                    }
                    if (snake3 != null) {
                        snake = snake3;
                        break;
                    }
                    i24++;
                    i20 = i4;
                    i22 = i5;
                    iNewSize = i7;
                    i19 = 1;
                    i17 = 0;
                }
                i4 = i20;
                i5 = i22;
                snake = null;
            }
            if (snake != null) {
                if (snake.diagonalSize() > 0) {
                    int i36 = snake.endY;
                    int i37 = snake.startY;
                    int i38 = i36 - i37;
                    int i39 = snake.endX;
                    int i40 = snake.startX;
                    int i41 = i39 - i40;
                    arrayList.add(i38 != i41 ? snake.reverse ? new Diagonal(i40, i37, snake.diagonalSize()) : i38 > i41 ? new Diagonal(i40, i37 + 1, snake.diagonalSize()) : new Diagonal(i40 + 1, i37, snake.diagonalSize()) : new Diagonal(i40, i37, i41));
                }
                if (arrayList3.isEmpty()) {
                    range = new Range();
                    i6 = 1;
                } else {
                    i6 = 1;
                    range = (Range) arrayList3.remove(arrayList3.size() - 1);
                }
                range.oldListStart = range3.oldListStart;
                range.newListStart = range3.newListStart;
                range.oldListEnd = snake.startX;
                range.newListEnd = snake.startY;
                arrayList2.add(range);
                range3.oldListEnd = range3.oldListEnd;
                range3.newListEnd = range3.newListEnd;
                range3.oldListStart = snake.endX;
                range3.newListStart = snake.endY;
                arrayList2.add(range3);
            } else {
                i6 = 1;
                arrayList3.add(range3);
            }
            i20 = i4;
            i22 = i5;
            i19 = i6;
            i17 = 0;
        }
        int i42 = i19;
        int i43 = i20;
        Collections.sort(arrayList, DIAGONAL_COMPARATOR);
        DiffResult diffResult = new DiffResult();
        diffResult.mDiagonals = arrayList;
        diffResult.mOldItemStatuses = iArr;
        diffResult.mNewItemStatuses = iArr2;
        Arrays.fill(iArr, 0);
        Arrays.fill(iArr2, 0);
        diffResult.mCallback = callback;
        int oldListSize2 = callback.getOldListSize();
        diffResult.mOldListSize = oldListSize2;
        int newListSize2 = callback.getNewListSize();
        diffResult.mNewListSize = newListSize2;
        Diagonal diagonal2 = arrayList.isEmpty() ? null : (Diagonal) arrayList.get(0);
        if (diagonal2 != null && diagonal2.x == 0 && diagonal2.y == 0) {
            i = 0;
        } else {
            i = 0;
            arrayList.add(0, new Diagonal(0, 0, 0));
        }
        arrayList.add(new Diagonal(oldListSize2, newListSize2, i));
        int size = arrayList.size();
        int i44 = i;
        while (i44 < size) {
            Object obj = arrayList.get(i44);
            i44++;
            Diagonal diagonal3 = (Diagonal) obj;
            for (int i45 = i; i45 < diagonal3.size; i45++) {
                int i46 = diagonal3.x + i45;
                int i47 = diagonal3.y + i45;
                int i48 = callback.areContentsTheSame(i46, i47) ? i42 : i43;
                iArr[i46] = (i47 << 4) | i48;
                iArr2[i47] = (i46 << 4) | i48;
            }
        }
        int i49 = i;
        for (Diagonal diagonal4 : diffResult.mDiagonals) {
            while (true) {
                i2 = diagonal4.x;
                if (i49 < i2) {
                    if (iArr[i49] == 0) {
                        int size2 = ((ArrayList) diffResult.mDiagonals).size();
                        int i50 = i;
                        int i51 = i50;
                        while (true) {
                            if (i50 < size2) {
                                diagonal = (Diagonal) ((ArrayList) diffResult.mDiagonals).get(i50);
                                while (true) {
                                    i3 = diagonal.y;
                                    if (i51 < i3) {
                                        if (iArr2[i51] == 0 && callback.areItemsTheSame(i49, i51)) {
                                            int i52 = callback.areContentsTheSame(i49, i51) ? 8 : 4;
                                            iArr[i49] = (i51 << 4) | i52;
                                            iArr2[i51] = i52 | (i49 << 4);
                                        } else {
                                            i51++;
                                        }
                                    }
                                }
                            }
                            i51 = diagonal.size + i3;
                            i50++;
                        }
                    }
                    i49++;
                }
            }
            i49 = diagonal4.size + i2;
        }
        VarHandle.storeStoreFence();
        return diffResult;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class DiffResult {
        public Callback mCallback;
        public List mDiagonals;
        public int[] mNewItemStatuses;
        public int mNewListSize;
        public int[] mOldItemStatuses;
        public int mOldListSize;

        public static PostponedUpdate getPostponedUpdate(boolean z, Collection collection, int i) {
            PostponedUpdate postponedUpdate;
            Iterator it = ((ArrayDeque) collection).iterator();
            while (true) {
                if (!it.hasNext()) {
                    postponedUpdate = null;
                    break;
                }
                postponedUpdate = (PostponedUpdate) it.next();
                if (postponedUpdate.posInOwnerList == i && postponedUpdate.removal == z) {
                    it.remove();
                    break;
                }
            }
            while (it.hasNext()) {
                PostponedUpdate postponedUpdate2 = (PostponedUpdate) it.next();
                if (z) {
                    postponedUpdate2.currentPos--;
                } else {
                    postponedUpdate2.currentPos++;
                }
            }
            return postponedUpdate;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void dispatchUpdatesTo(ListUpdateCallback listUpdateCallback) {
            BatchingListUpdateCallback batchingListUpdateCallback;
            int[] iArr;
            int[] iArr2 = this.mOldItemStatuses;
            int i = this.mOldListSize;
            Callback callback = this.mCallback;
            boolean z = false;
            if (listUpdateCallback instanceof BatchingListUpdateCallback) {
                batchingListUpdateCallback = (BatchingListUpdateCallback) listUpdateCallback;
            } else {
                BatchingListUpdateCallback batchingListUpdateCallback2 = new BatchingListUpdateCallback();
                batchingListUpdateCallback2.mLastEventType = 0;
                batchingListUpdateCallback2.mLastEventPosition = -1;
                batchingListUpdateCallback2.mLastEventCount = -1;
                batchingListUpdateCallback2.mLastEventPayload = null;
                batchingListUpdateCallback2.mWrapped = listUpdateCallback;
                VarHandle.storeStoreFence();
                batchingListUpdateCallback = batchingListUpdateCallback2;
            }
            ArrayDeque arrayDeque = new ArrayDeque();
            int i2 = this.mNewListSize;
            int i3 = 1;
            int size = ((ArrayList) this.mDiagonals).size() - 1;
            int i4 = i2;
            int i5 = i;
            while (size >= 0) {
                Diagonal diagonal = (Diagonal) ((ArrayList) this.mDiagonals).get(size);
                int i6 = diagonal.x;
                int i7 = diagonal.size;
                int i8 = i6 + i7;
                int i9 = diagonal.y;
                int i10 = i9 + i7;
                while (i5 > i8) {
                    i5--;
                    int i11 = iArr2[i5];
                    if ((i11 & 12) != 0) {
                        boolean z2 = i3;
                        int i12 = i11 >> 4;
                        iArr = iArr2;
                        PostponedUpdate postponedUpdate = getPostponedUpdate(z, arrayDeque, i12);
                        if (postponedUpdate != null) {
                            int i13 = (i - postponedUpdate.currentPos) - 1;
                            batchingListUpdateCallback.onMoved(i5, i13);
                            if ((i11 & 4) != 0) {
                                batchingListUpdateCallback.onChanged(i13, z2 ? 1 : 0, callback.getChangePayload(i5, i12));
                            }
                        } else {
                            arrayDeque.add(new PostponedUpdate(i5, (i - i5) - (z2 ? 1 : 0), z2));
                        }
                    } else {
                        iArr = iArr2;
                        batchingListUpdateCallback.onRemoved(i5, i3);
                        i--;
                    }
                    iArr2 = iArr;
                    z = false;
                    i3 = 1;
                }
                int[] iArr3 = iArr2;
                while (i4 > i10) {
                    i4--;
                    int i14 = this.mNewItemStatuses[i4];
                    if ((i14 & 12) != 0) {
                        int i15 = i14 >> 4;
                        PostponedUpdate postponedUpdate2 = getPostponedUpdate(true, arrayDeque, i15);
                        if (postponedUpdate2 == null) {
                            arrayDeque.add(new PostponedUpdate(i4, i - i5, false));
                        } else {
                            batchingListUpdateCallback.onMoved((i - postponedUpdate2.currentPos) - 1, i5);
                            if ((i14 & 4) != 0) {
                                batchingListUpdateCallback.onChanged(i5, 1, callback.getChangePayload(i15, i4));
                            }
                        }
                    } else {
                        batchingListUpdateCallback.onInserted(i5, 1);
                        i++;
                    }
                }
                int i16 = i9;
                int i17 = i6;
                for (int i18 = 0; i18 < i7; i18++) {
                    if ((iArr3[i17] & 15) == 2) {
                        batchingListUpdateCallback.onChanged(i17, 1, callback.getChangePayload(i17, i16));
                    }
                    i17++;
                    i16++;
                }
                i3 = 1;
                size--;
                i4 = i9;
                i5 = i6;
                z = false;
                iArr2 = iArr3;
            }
            batchingListUpdateCallback.dispatchLastEvent();
        }

        public final void dispatchUpdatesTo(RecyclerView.Adapter adapter) {
            dispatchUpdatesTo(new AdapterListUpdateCallback(adapter));
        }
    }
}
