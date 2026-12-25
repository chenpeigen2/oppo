package androidx.compose.runtime;

import androidx.compose.runtime.composer.RememberManager;
import androidx.compose.runtime.composer.gapbuffer.SlotReader;
import androidx.compose.runtime.composer.gapbuffer.SlotWriter;
import java.lang.invoke.VarHandle;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class GapComposerKt {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final Comparator<Invalidation> InvalidationLocationAscending = new GapComposerKt$$ExternalSyntheticLambda1();

    public static final void access$removeRange(int i, int i2, List list) {
        int iFindLocation = findLocation(i, list);
        if (iFindLocation < 0) {
            iFindLocation = -(iFindLocation + 1);
        }
        while (iFindLocation < list.size() && ((Invalidation) list.get(iFindLocation)).getLocation() < i2) {
        }
    }

    public static final GapRememberObserverHolder asGapRememberObserverHolder(RememberObserverHolder rememberObserverHolder) {
        GapRememberObserverHolder gapRememberObserverHolder = rememberObserverHolder instanceof GapRememberObserverHolder ? (GapRememberObserverHolder) rememberObserverHolder : null;
        if (gapRememberObserverHolder != null) {
            return gapRememberObserverHolder;
        }
        ComposerKt.composeRuntimeError("Inconsistent composition");
        Regex$$ExternalSyntheticBUOutline0.m$1();
        return null;
    }

    public static final void collectNodesFrom$lambda$0$collectFromGroup(SlotReader slotReader, List list, int i) {
        if (slotReader.isNode(i)) {
            list.add(slotReader.node(i));
            return;
        }
        int iGroupSize = i + 1;
        int iGroupSize2 = slotReader.groupSize(i) + i;
        while (iGroupSize < iGroupSize2) {
            collectNodesFrom$lambda$0$collectFromGroup(slotReader, list, iGroupSize);
            iGroupSize += slotReader.groupSize(iGroupSize);
        }
    }

    public static final void deactivateCurrentGroup(SlotWriter slotWriter, RememberManager rememberManager) {
        int currentGroup = slotWriter.getCurrentGroup();
        GapComposerKt$$ExternalSyntheticLambda0 gapComposerKt$$ExternalSyntheticLambda0 = new GapComposerKt$$ExternalSyntheticLambda0();
        gapComposerKt$$ExternalSyntheticLambda0.f$0 = rememberManager;
        gapComposerKt$$ExternalSyntheticLambda0.f$1 = slotWriter;
        VarHandle.storeStoreFence();
        slotWriter.forAllDataInRememberOrder(currentGroup, gapComposerKt$$ExternalSyntheticLambda0);
    }

    public static final int findLocation(int i, List list) {
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            int iCompare = Intrinsics.compare(((Invalidation) list.get(i3)).getLocation(), i);
            if (iCompare < 0) {
                i2 = i3 + 1;
            } else {
                if (iCompare <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final Object getKey(Object obj, Object obj2, Object obj3) {
        JoinedKey joinedKey = obj instanceof JoinedKey ? (JoinedKey) obj : null;
        if (joinedKey == null) {
            return null;
        }
        if (Intrinsics.areEqual(joinedKey.getLeft(), obj2) && Intrinsics.areEqual(joinedKey.getRight(), obj3)) {
            return obj;
        }
        Object key = getKey(joinedKey.getLeft(), obj2, obj3);
        return key == null ? getKey(joinedKey.getRight(), obj2, obj3) : key;
    }

    public static final void removeData(SlotWriter slotWriter, int i, Object obj) {
        Object objClear = slotWriter.clear(i);
        if (obj == objClear) {
            return;
        }
        ComposerKt.composeImmediateRuntimeError("Slot table is out of sync (expected " + obj + ", got " + objClear + ')');
    }

    public static final ReusableGapRememberObserverHolder asGapRememberObserverHolder(ReusableGapRememberObserverHolder reusableGapRememberObserverHolder) {
        if (reusableGapRememberObserverHolder == null) {
            reusableGapRememberObserverHolder = null;
        }
        if (reusableGapRememberObserverHolder != null) {
            return reusableGapRememberObserverHolder;
        }
        ComposerKt.composeRuntimeError("Inconsistent composition");
        Regex$$ExternalSyntheticBUOutline0.m$1();
        return null;
    }
}
