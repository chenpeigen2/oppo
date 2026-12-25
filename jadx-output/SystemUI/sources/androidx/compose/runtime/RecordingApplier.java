package androidx.compose.runtime;

import androidx.collection.MutableIntList;
import androidx.collection.MutableObjectList;
import androidx.compose.runtime.internal.RememberEventDispatcher;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class RecordingApplier implements Applier {
    public static final Companion Companion = new Companion();
    public Object current;
    private final MutableIntList operations = new MutableIntList();
    private final MutableObjectList instances = new MutableObjectList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public RecordingApplier(Object obj) {
        this.current = obj;
    }

    @Override // androidx.compose.runtime.Applier
    public void apply(Function2 function2, Object obj) {
        this.operations.add(7);
        this.instances.add(function2);
        this.instances.add(obj);
    }

    @Override // androidx.compose.runtime.Applier
    public final void clear() {
        this.operations.add(4);
    }

    @Override // androidx.compose.runtime.Applier
    public final void down(Object obj) {
        this.operations.add(1);
        this.instances.add(obj);
    }

    @Override // androidx.compose.runtime.Applier
    public Object getCurrent() {
        return this.current;
    }

    @Override // androidx.compose.runtime.Applier
    public final void insertBottomUp(int i, Object obj) {
        this.operations.add(5);
        this.operations.add(i);
        this.instances.add(obj);
    }

    @Override // androidx.compose.runtime.Applier
    public final void insertTopDown(int i, Object obj) {
        this.operations.add(6);
        this.operations.add(i);
        this.instances.add(obj);
    }

    public final void markRecomposePending() {
        this.operations.add(9);
    }

    @Override // androidx.compose.runtime.Applier
    public final void move(int i, int i2, int i3) {
        this.operations.add(3);
        this.operations.add(i);
        this.operations.add(i2);
        this.operations.add(i3);
    }

    public final void playTo(Applier applier, RememberEventDispatcher rememberEventDispatcher) {
        Exception exc;
        int i;
        int i2;
        MutableIntList mutableIntList = this.operations;
        int i3 = mutableIntList._size;
        MutableObjectList mutableObjectList = this.instances;
        MutableObjectList mutableObjectList2 = new MutableObjectList();
        applier.getClass();
        int i4 = 0;
        int i5 = 0;
        while (i4 < i3) {
            int i6 = i4 + 1;
            try {
                try {
                    switch (mutableIntList.get(i4)) {
                        case 0:
                            applier.up();
                            i4 = i6;
                        case 1:
                            int i7 = i5 + 1;
                            applier.down(mutableObjectList.get(i5));
                            i5 = i7;
                            i4 = i6;
                        case 2:
                            int i8 = i4 + 2;
                            i4 += 3;
                            applier.remove(mutableIntList.get(i6), mutableIntList.get(i8));
                        case 3:
                            int i9 = i4 + 2;
                            try {
                                i = i4 + 3;
                            } catch (Exception e) {
                                exc = e;
                                i4 = i9;
                            }
                            try {
                                i4 += 4;
                                applier.move(mutableIntList.get(i6), mutableIntList.get(i9), mutableIntList.get(i));
                            } catch (Exception e2) {
                                exc = e2;
                                i4 = i;
                                throw new ComposePausableCompositionException(mutableObjectList, mutableObjectList2, mutableIntList, i4 - 1, exc);
                            }
                        case 4:
                            applier.clear();
                            i4 = i6;
                        case 5:
                            i4 += 2;
                            i2 = i5 + 1;
                            applier.insertBottomUp(mutableIntList.get(i6), mutableObjectList.get(i5));
                            i5 = i2;
                        case 6:
                            i4 += 2;
                            try {
                                i2 = i5 + 1;
                                applier.insertTopDown(mutableIntList.get(i6), mutableObjectList.get(i5));
                                i5 = i2;
                            } catch (Exception e3) {
                                exc = e3;
                                throw new ComposePausableCompositionException(mutableObjectList, mutableObjectList2, mutableIntList, i4 - 1, exc);
                            }
                        case 7:
                            int i10 = i5 + 1;
                            Object obj = mutableObjectList.get(i5);
                            TypeIntrinsics.beforeCheckcastToFunctionOfArity(2, obj);
                            i5 += 2;
                            applier.apply((Function2) obj, mutableObjectList.get(i10));
                            i4 = i6;
                        case 8:
                            Object current = applier.getCurrent();
                            if (current instanceof ComposeNodeLifecycleCallback) {
                                rememberEventDispatcher.dispatchOnDeactivateIfNecessary((ComposeNodeLifecycleCallback) current);
                            }
                            mutableObjectList2.add(current);
                            applier.reuse();
                            i4 = i6;
                        default:
                            i4 = i6;
                    }
                } catch (Exception e4) {
                    exc = e4;
                    i4 = i6;
                }
            } catch (Throwable th) {
                applier.onEndChanges();
                throw th;
            }
        }
        if (i5 != mutableObjectList.getSize()) {
            ComposerKt.composeImmediateRuntimeError("Applier operation size mismatch");
        }
        mutableObjectList.clear();
        mutableIntList._size = 0;
        applier.onEndChanges();
    }

    @Override // androidx.compose.runtime.Applier
    public final void remove(int i, int i2) {
        this.operations.add(2);
        this.operations.add(i);
        this.operations.add(i2);
    }

    @Override // androidx.compose.runtime.Applier
    public final void reuse() {
        this.operations.add(8);
    }

    public void setCurrent(Object obj) {
        this.current = obj;
    }

    @Override // androidx.compose.runtime.Applier
    public final void up() {
        this.operations.add(0);
    }
}
