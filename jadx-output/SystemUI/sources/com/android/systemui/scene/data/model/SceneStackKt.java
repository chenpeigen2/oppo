package com.android.systemui.scene.data.model;

import com.android.compose.animation.scene.SceneKey;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class SceneStackKt {
    public static final Iterable<SceneKey> asIterable(SceneStack sceneStack) {
        SceneStackKt$asIterable$$inlined$Iterable$1 sceneStackKt$asIterable$$inlined$Iterable$1 = new SceneStackKt$asIterable$$inlined$Iterable$1();
        sceneStackKt$asIterable$$inlined$Iterable$1.$this_asIterable$inlined = sceneStack;
        VarHandle.storeStoreFence();
        return sceneStackKt$asIterable$$inlined$Iterable$1;
    }

    public static final boolean contains(SceneStack sceneStack, SceneKey sceneKey) {
        Iterable<SceneKey> iterableAsIterable = asIterable(sceneStack);
        if ((iterableAsIterable instanceof Collection) && ((Collection) iterableAsIterable).isEmpty()) {
            return false;
        }
        Iterator<SceneKey> it = iterableAsIterable.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next(), sceneKey)) {
                return true;
            }
        }
        return false;
    }

    public static final SceneKey peek(SceneStack sceneStack) {
        if (Intrinsics.areEqual(sceneStack, EmptyStack.INSTANCE)) {
            return null;
        }
        if (sceneStack instanceof StackedNodes) {
            return ((StackedNodes) sceneStack).getHead();
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static final SceneStack pop(SceneStack sceneStack) {
        if (Intrinsics.areEqual(sceneStack, EmptyStack.INSTANCE)) {
            return null;
        }
        if (sceneStack instanceof StackedNodes) {
            return ((StackedNodes) sceneStack).getTail();
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static final SceneStack push(SceneStack sceneStack, SceneKey sceneKey) {
        return new StackedNodes(sceneKey, sceneStack);
    }

    public static final SceneStack sceneStackOf(SceneKey... sceneKeyArr) {
        SceneStack sceneStackPush = EmptyStack.INSTANCE;
        List listReversed = ArraysKt___ArraysKt.reversed(sceneKeyArr);
        int size = listReversed.size();
        for (int i = 0; i < size; i++) {
            sceneStackPush = push(sceneStackPush, (SceneKey) listReversed.get(i));
        }
        return sceneStackPush;
    }
}
