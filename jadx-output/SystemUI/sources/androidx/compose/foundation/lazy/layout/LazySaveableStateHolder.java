package androidx.compose.foundation.lazy.layout;

import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterSetKt;
import androidx.compose.runtime.saveable.SaveableStateHolder;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import androidx.compose.runtime.saveable.SaveableStateRegistryKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LazySaveableStateHolder implements SaveableStateRegistry, SaveableStateHolder {
    public static final Companion Companion = new Companion();
    private final MutableScatterSet previouslyComposedKeys;
    private final SaveableStateHolder wrappedHolder;
    private final SaveableStateRegistry wrappedRegistry;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Saver saver(SaveableStateRegistry saveableStateRegistry, SaveableStateHolder saveableStateHolder) {
            LazySaveableStateHolder$Companion$$ExternalSyntheticLambda0 lazySaveableStateHolder$Companion$$ExternalSyntheticLambda0 = new LazySaveableStateHolder$Companion$$ExternalSyntheticLambda0();
            LazySaveableStateHolder$$ExternalSyntheticLambda0 lazySaveableStateHolder$$ExternalSyntheticLambda0 = new LazySaveableStateHolder$$ExternalSyntheticLambda0(1);
            lazySaveableStateHolder$$ExternalSyntheticLambda0.f$0 = saveableStateRegistry;
            lazySaveableStateHolder$$ExternalSyntheticLambda0.f$1 = saveableStateHolder;
            VarHandle.storeStoreFence();
            return SaverKt.Saver(lazySaveableStateHolder$Companion$$ExternalSyntheticLambda0, lazySaveableStateHolder$$ExternalSyntheticLambda0);
        }
    }

    public static LazySaveableStateHolder$SaveableStateProvider$lambda$0$0$$inlined$onDispose$1 $r8$lambda$jj9gHuxYpptM1p5c7NwEvJGyldg(LazySaveableStateHolder lazySaveableStateHolder, Object obj) {
        lazySaveableStateHolder.previouslyComposedKeys.minusAssign(obj);
        LazySaveableStateHolder$SaveableStateProvider$lambda$0$0$$inlined$onDispose$1 lazySaveableStateHolder$SaveableStateProvider$lambda$0$0$$inlined$onDispose$1 = new LazySaveableStateHolder$SaveableStateProvider$lambda$0$0$$inlined$onDispose$1();
        lazySaveableStateHolder$SaveableStateProvider$lambda$0$0$$inlined$onDispose$1.this$0 = lazySaveableStateHolder;
        lazySaveableStateHolder$SaveableStateProvider$lambda$0$0$$inlined$onDispose$1.$key$inlined = obj;
        VarHandle.storeStoreFence();
        return lazySaveableStateHolder$SaveableStateProvider$lambda$0$0$$inlined$onDispose$1;
    }

    public LazySaveableStateHolder(SaveableStateRegistry saveableStateRegistry, Map<String, ? extends List<? extends Object>> map, SaveableStateHolder saveableStateHolder) {
        LazySaveableStateHolder$$ExternalSyntheticLambda2 lazySaveableStateHolder$$ExternalSyntheticLambda2 = new LazySaveableStateHolder$$ExternalSyntheticLambda2();
        lazySaveableStateHolder$$ExternalSyntheticLambda2.f$0 = saveableStateRegistry;
        VarHandle.storeStoreFence();
        this(SaveableStateRegistryKt.SaveableStateRegistry(map, lazySaveableStateHolder$$ExternalSyntheticLambda2), saveableStateHolder);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0075  */
    @Override // androidx.compose.runtime.saveable.SaveableStateHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void SaveableStateProvider(java.lang.Object r6, kotlin.jvm.functions.Function2 r7, androidx.compose.runtime.Composer r8, int r9) {
        /*
            r5 = this;
            r0 = -858296452(0xffffffffccd76f7c, float:-1.1295024E8)
            androidx.compose.runtime.Composer r8 = r8.startRestartGroup(r0)
            r1 = r9 & 6
            if (r1 != 0) goto L16
            boolean r1 = r8.changedInstance(r6)
            if (r1 == 0) goto L13
            r1 = 4
            goto L14
        L13:
            r1 = 2
        L14:
            r1 = r1 | r9
            goto L17
        L16:
            r1 = r9
        L17:
            r2 = r9 & 48
            if (r2 != 0) goto L27
            boolean r2 = r8.changedInstance(r7)
            if (r2 == 0) goto L24
            r2 = 32
            goto L26
        L24:
            r2 = 16
        L26:
            r1 = r1 | r2
        L27:
            r2 = r9 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L37
            boolean r2 = r8.changedInstance(r5)
            if (r2 == 0) goto L34
            r2 = 256(0x100, float:3.59E-43)
            goto L36
        L34:
            r2 = 128(0x80, float:1.8E-43)
        L36:
            r1 = r1 | r2
        L37:
            r2 = r1 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            r4 = 0
            if (r2 == r3) goto L40
            r2 = 1
            goto L41
        L40:
            r2 = r4
        L41:
            r3 = r1 & 1
            boolean r2 = r8.shouldExecute(r2, r3)
            if (r2 == 0) goto L93
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L55
            r2 = -1
            java.lang.String r3 = "androidx.compose.foundation.lazy.layout.LazySaveableStateHolder.SaveableStateProvider (LazySaveableStateHolder.kt:74)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L55:
            androidx.compose.runtime.saveable.SaveableStateHolder r0 = r5.wrappedHolder
            r2 = r1 & 14
            r1 = r1 & 126(0x7e, float:1.77E-43)
            r0.SaveableStateProvider(r6, r7, r8, r1)
            boolean r0 = r8.changedInstance(r5)
            boolean r1 = r8.changedInstance(r6)
            r0 = r0 | r1
            java.lang.Object r1 = r8.rememberedValue()
            if (r0 != 0) goto L75
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L84
        L75:
            androidx.compose.foundation.lazy.layout.LazySaveableStateHolder$$ExternalSyntheticLambda0 r1 = new androidx.compose.foundation.lazy.layout.LazySaveableStateHolder$$ExternalSyntheticLambda0
            r1.<init>(r4)
            r1.f$0 = r5
            r1.f$1 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            r8.updateRememberedValue(r1)
        L84:
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.EffectsKt.DisposableEffect(r6, r1, r8, r2)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L96
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L96
        L93:
            r8.skipToGroupEnd()
        L96:
            androidx.compose.runtime.ScopeUpdateScope r8 = r8.endRestartGroup()
            if (r8 == 0) goto Laf
            androidx.compose.foundation.lazy.layout.LazySaveableStateHolder$$ExternalSyntheticLambda1 r0 = new androidx.compose.foundation.lazy.layout.LazySaveableStateHolder$$ExternalSyntheticLambda1
            r0.<init>()
            r0.f$0 = r5
            r0.f$1 = r6
            r0.f$2 = r7
            r0.f$3 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r8.updateScope(r0)
        Laf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.LazySaveableStateHolder.SaveableStateProvider(java.lang.Object, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int):void");
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public boolean canBeSaved(Object obj) {
        return this.wrappedRegistry.canBeSaved(obj);
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public Object consumeRestored(String str) {
        return this.wrappedRegistry.consumeRestored(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Map<java.lang.String, java.util.List<java.lang.Object>> performSave() {
        /*
            r14 = this;
            androidx.collection.MutableScatterSet r0 = r14.previouslyComposedKeys
            java.lang.Object[] r1 = r0.elements
            long[] r0 = r0.metadata
            int r2 = r0.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L47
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
            if (r7 == 0) goto L42
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L27:
            if (r9 >= r7) goto L40
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L3c
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            androidx.compose.runtime.saveable.SaveableStateHolder r11 = r14.wrappedHolder
            r11.removeState(r10)
        L3c:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L27
        L40:
            if (r7 != r8) goto L47
        L42:
            if (r4 == r2) goto L47
            int r4 = r4 + 1
            goto Ld
        L47:
            androidx.compose.runtime.saveable.SaveableStateRegistry r14 = r14.wrappedRegistry
            java.util.Map r14 = r14.performSave()
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.LazySaveableStateHolder.performSave():java.util.Map");
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public SaveableStateRegistry.Entry registerProvider(String str, Function0 function0) {
        return this.wrappedRegistry.registerProvider(str, function0);
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateHolder
    public void removeState(Object obj) {
        this.wrappedHolder.removeState(obj);
    }

    public LazySaveableStateHolder(SaveableStateRegistry saveableStateRegistry, SaveableStateHolder saveableStateHolder) {
        this.wrappedRegistry = saveableStateRegistry;
        this.wrappedHolder = saveableStateHolder;
        this.previouslyComposedKeys = ScatterSetKt.mutableScatterSetOf();
    }
}
