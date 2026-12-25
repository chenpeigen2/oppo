package androidx.compose.runtime.saveable;

import androidx.collection.MutableScatterMap;
import androidx.collection.ScatterMapKt;
import androidx.compose.material.ripple.Ripple_androidKt$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SaveableStateHolderImpl implements SaveableStateHolder {
    public static final Companion Companion = new Companion();
    private static final Saver Saver = SaverKt.Saver(new SaveableStateHolderImpl$$ExternalSyntheticLambda3(), new SaveableStateHolderImpl$$ExternalSyntheticLambda4());
    private final Function1 canBeSaved;
    private SaveableStateRegistry parentSaveableStateRegistry;
    private final MutableScatterMap registries = ScatterMapKt.mutableScatterMapOf();
    private final Map<Object, Map<String, List<Object>>> savedStates;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Saver getSaver() {
            return SaveableStateHolderImpl.Saver;
        }
    }

    public static boolean $r8$lambda$a3j25vvDdv_WivdPX7Ec3wry0DI(SaveableStateHolderImpl saveableStateHolderImpl, Object obj) {
        SaveableStateRegistry saveableStateRegistry = saveableStateHolderImpl.parentSaveableStateRegistry;
        if (saveableStateRegistry != null) {
            return saveableStateRegistry.canBeSaved(obj);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map $r8$lambda$c43Bgt_UkPtFL3PSYggCQIszpNs(androidx.compose.runtime.saveable.SaveableStateHolderImpl r15) {
        /*
            java.util.Map<java.lang.Object, java.util.Map<java.lang.String, java.util.List<java.lang.Object>>> r0 = r15.savedStates
            androidx.collection.MutableScatterMap r15 = r15.registries
            java.lang.Object[] r1 = r15.keys
            java.lang.Object[] r2 = r15.values
            long[] r15 = r15.metadata
            int r3 = r15.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L5b
            r4 = 0
            r5 = r4
        L11:
            r6 = r15[r5]
            long r8 = ~r6
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L56
            int r8 = r5 - r3
            int r8 = ~r8
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r4
        L2b:
            if (r10 >= r8) goto L54
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L50
            int r11 = r5 << 3
            int r11 = r11 + r10
            r12 = r1[r11]
            r11 = r2[r11]
            androidx.compose.runtime.saveable.SaveableStateRegistry r11 = (androidx.compose.runtime.saveable.SaveableStateRegistry) r11
            java.util.Map r11 = r11.performSave()
            boolean r13 = r11.isEmpty()
            if (r13 == 0) goto L4d
            r0.remove(r12)
            goto L50
        L4d:
            r0.put(r12, r11)
        L50:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L2b
        L54:
            if (r8 != r9) goto L5b
        L56:
            if (r5 == r3) goto L5b
            int r5 = r5 + 1
            goto L11
        L5b:
            boolean r15 = r0.isEmpty()
            if (r15 == 0) goto L63
            r15 = 0
            return r15
        L63:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.saveable.SaveableStateHolderImpl.$r8$lambda$c43Bgt_UkPtFL3PSYggCQIszpNs(androidx.compose.runtime.saveable.SaveableStateHolderImpl):java.util.Map");
    }

    /* renamed from: $r8$lambda$dY-R2u7aBBNRLgMjL53qJRgF29s, reason: not valid java name */
    public static SaveableStateHolderImpl$SaveableStateProvider$lambda$0$1$0$$inlined$onDispose$1 m2702$r8$lambda$dYR2u7aBBNRLgMjL53qJRgF29s(SaveableStateHolderImpl saveableStateHolderImpl, Object obj, SaveableStateRegistryWrapper saveableStateRegistryWrapper) {
        if (saveableStateHolderImpl.registries.contains(obj)) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) Ripple_androidKt$$ExternalSyntheticOutline0.m(obj, "Key ", " was used multiple times "));
            return null;
        }
        saveableStateHolderImpl.savedStates.remove(obj);
        saveableStateHolderImpl.registries.set(obj, saveableStateRegistryWrapper);
        SaveableStateHolderImpl$SaveableStateProvider$lambda$0$1$0$$inlined$onDispose$1 saveableStateHolderImpl$SaveableStateProvider$lambda$0$1$0$$inlined$onDispose$1 = new SaveableStateHolderImpl$SaveableStateProvider$lambda$0$1$0$$inlined$onDispose$1();
        saveableStateHolderImpl$SaveableStateProvider$lambda$0$1$0$$inlined$onDispose$1.this$0 = saveableStateHolderImpl;
        saveableStateHolderImpl$SaveableStateProvider$lambda$0$1$0$$inlined$onDispose$1.$key$inlined = obj;
        saveableStateHolderImpl$SaveableStateProvider$lambda$0$1$0$$inlined$onDispose$1.$registry$inlined = saveableStateRegistryWrapper;
        VarHandle.storeStoreFence();
        return saveableStateHolderImpl$SaveableStateProvider$lambda$0$1$0$$inlined$onDispose$1;
    }

    public SaveableStateHolderImpl(Map<Object, Map<String, List<Object>>> map) {
        this.savedStates = map;
        SaveableStateHolderImpl$$ExternalSyntheticLambda0 saveableStateHolderImpl$$ExternalSyntheticLambda0 = new SaveableStateHolderImpl$$ExternalSyntheticLambda0();
        saveableStateHolderImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.canBeSaved = saveableStateHolderImpl$$ExternalSyntheticLambda0;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00d0  */
    @Override // androidx.compose.runtime.saveable.SaveableStateHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void SaveableStateProvider(java.lang.Object r6, kotlin.jvm.functions.Function2 r7, androidx.compose.runtime.Composer r8, int r9) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.saveable.SaveableStateHolderImpl.SaveableStateProvider(java.lang.Object, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int):void");
    }

    public final SaveableStateRegistry getParentSaveableStateRegistry() {
        return this.parentSaveableStateRegistry;
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateHolder
    public void removeState(Object obj) {
        if (this.registries.remove(obj) == null) {
            this.savedStates.remove(obj);
        }
    }

    public final void setParentSaveableStateRegistry(SaveableStateRegistry saveableStateRegistry) {
        this.parentSaveableStateRegistry = saveableStateRegistry;
    }
}
