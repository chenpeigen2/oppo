package androidx.compose.runtime;

import androidx.collection.MutableObjectList;
import androidx.collection.MutableScatterMap;
import androidx.collection.ObjectList;
import androidx.compose.runtime.collection.MultiValueMap;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NestedContentMap {
    private final MutableScatterMap contentMap = MultiValueMap.m2605constructorimpl(new MutableScatterMap());
    private final MutableScatterMap containerMap = MultiValueMap.m2605constructorimpl(new MutableScatterMap());

    public final void add(MovableContent movableContent, NestedMovableContent nestedMovableContent) {
        MultiValueMap.m2604addimpl(this.contentMap, movableContent, nestedMovableContent);
        MultiValueMap.m2604addimpl(this.containerMap, nestedMovableContent.getContainer(), movableContent);
    }

    public final void clear() {
        this.contentMap.clear();
        this.containerMap.clear();
    }

    public final boolean contains(MovableContent movableContent) {
        return MultiValueMap.m2607containsimpl(this.contentMap, movableContent);
    }

    public final NestedMovableContent removeLast(MovableContent movableContent) {
        NestedMovableContent nestedMovableContent = (NestedMovableContent) MultiValueMap.m2612removeLastimpl(this.contentMap, movableContent);
        if (this.contentMap.isEmpty()) {
            this.containerMap.clear();
        }
        return nestedMovableContent;
    }

    public final void usedContainer(MovableContentStateReference movableContentStateReference) {
        Object obj = this.containerMap.get(movableContentStateReference);
        if (obj != null) {
            if (!(obj instanceof MutableObjectList)) {
                MutableScatterMap mutableScatterMap = this.contentMap;
                NestedContentMap$$ExternalSyntheticLambda0 nestedContentMap$$ExternalSyntheticLambda0 = new NestedContentMap$$ExternalSyntheticLambda0();
                nestedContentMap$$ExternalSyntheticLambda0.f$0 = movableContentStateReference;
                VarHandle.storeStoreFence();
                MultiValueMap.m2613removeValueIfimpl(mutableScatterMap, (MovableContent) obj, nestedContentMap$$ExternalSyntheticLambda0);
                return;
            }
            ObjectList objectList = (ObjectList) obj;
            Object[] objArr = objectList.content;
            int i = objectList._size;
            for (int i2 = 0; i2 < i; i2++) {
                MovableContent movableContent = (MovableContent) objArr[i2];
                MutableScatterMap mutableScatterMap2 = this.contentMap;
                NestedContentMap$$ExternalSyntheticLambda0 nestedContentMap$$ExternalSyntheticLambda02 = new NestedContentMap$$ExternalSyntheticLambda0();
                nestedContentMap$$ExternalSyntheticLambda02.f$0 = movableContentStateReference;
                VarHandle.storeStoreFence();
                MultiValueMap.m2613removeValueIfimpl(mutableScatterMap2, movableContent, nestedContentMap$$ExternalSyntheticLambda02);
            }
        }
    }
}
