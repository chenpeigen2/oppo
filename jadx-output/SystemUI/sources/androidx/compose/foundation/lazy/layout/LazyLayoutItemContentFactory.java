package androidx.compose.foundation.lazy.layout;

import androidx.collection.MutableScatterMap;
import androidx.collection.ScatterMapKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.SaveableStateHolder;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LazyLayoutItemContentFactory {
    private final Function0 itemProvider;
    private final MutableScatterMap lambdasCache = ScatterMapKt.mutableScatterMapOf();
    private final SaveableStateHolder saveableStateHolder;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CachedItemContent {
        private Function2 _content;
        private final Object contentType;
        public int index;
        private final Object key;

        /* JADX WARN: Removed duplicated region for block: B:27:0x008a  */
        /* renamed from: $r8$lambda$-Qv1MQ9NNIYLFdQHkaeBV7zT2xs, reason: not valid java name */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static kotlin.Unit m588$r8$lambda$Qv1MQ9NNIYLFdQHkaeBV7zT2xs(androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory r9, androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory.CachedItemContent r10, androidx.compose.runtime.Composer r11, int r12) {
            /*
                r0 = r12 & 3
                r1 = 2
                r2 = 0
                if (r0 == r1) goto L8
                r0 = 1
                goto L9
            L8:
                r0 = r2
            L9:
                r1 = r12 & 1
                boolean r0 = r11.shouldExecute(r0, r1)
                if (r0 == 0) goto La6
                boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                r1 = -1
                if (r0 == 0) goto L20
                r0 = 818252804(0x30c58c04, float:1.4373431E-9)
                java.lang.String r3 = "androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory.CachedItemContent.createContentLambda.<anonymous> (LazyLayoutItemContentFactory.kt:85)"
                androidx.compose.runtime.ComposerKt.traceEventStart(r0, r12, r1, r3)
            L20:
                kotlin.jvm.functions.Function0 r12 = r9.getItemProvider()
                java.lang.Object r12 = r12.invoke()
                r3 = r12
                androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider r3 = (androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider) r3
                int r12 = r10.index
                int r0 = r3.getItemCount()
                if (r12 >= r0) goto L42
                java.lang.Object r0 = r3.getKey(r12)
                java.lang.Object r4 = r10.key
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
                if (r0 != 0) goto L40
                goto L42
            L40:
                r5 = r12
                goto L4d
            L42:
                java.lang.Object r12 = r10.key
                int r12 = r3.getIndex(r12)
                if (r12 == r1) goto L40
                r10.index = r12
                goto L40
            L4d:
                if (r5 == r1) goto L6c
                r12 = -1664741271(0xffffffff9cc61069, float:-1.3106783E-21)
                r11.startReplaceGroup(r12)
                androidx.compose.runtime.saveable.SaveableStateHolder r9 = androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory.access$getSaveableStateHolder$p(r9)
                java.lang.Object r4 = androidx.compose.foundation.lazy.layout.StableValue.m603constructorimpl(r9)
                java.lang.Object r9 = r10.key
                java.lang.Object r6 = androidx.compose.foundation.lazy.layout.StableValue.m603constructorimpl(r9)
                r8 = 0
                r7 = r11
                androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactoryKt.m589SkippableItemJVlU9Rs(r3, r4, r5, r6, r7, r8)
                r7.endReplaceGroup()
                goto L76
            L6c:
                r7 = r11
                r9 = -1664505826(0xffffffff9cc9a81e, float:-1.3344522E-21)
                r7.startReplaceGroup(r9)
                r7.endReplaceGroup()
            L76:
                java.lang.Object r9 = r10.key
                boolean r11 = r7.changedInstance(r10)
                java.lang.Object r12 = r7.rememberedValue()
                if (r11 != 0) goto L8a
                androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
                java.lang.Object r11 = r11.getEmpty()
                if (r12 != r11) goto L97
            L8a:
                androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory$CachedItemContent$$ExternalSyntheticLambda1 r12 = new androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory$CachedItemContent$$ExternalSyntheticLambda1
                r12.<init>()
                r12.f$0 = r10
                java.lang.invoke.VarHandle.storeStoreFence()
                r7.updateRememberedValue(r12)
            L97:
                kotlin.jvm.functions.Function1 r12 = (kotlin.jvm.functions.Function1) r12
                androidx.compose.runtime.EffectsKt.DisposableEffect(r9, r12, r7, r2)
                boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                if (r9 == 0) goto Laa
                androidx.compose.runtime.ComposerKt.traceEventEnd()
                goto Laa
            La6:
                r7 = r11
                r7.skipToGroupEnd()
            Laa:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory.CachedItemContent.m588$r8$lambda$Qv1MQ9NNIYLFdQHkaeBV7zT2xs(androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory, androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory$CachedItemContent, androidx.compose.runtime.Composer, int):kotlin.Unit");
        }

        public CachedItemContent(int i, Object obj, Object obj2) {
            this.key = obj;
            this.contentType = obj2;
            this.index = i;
        }

        public final Function2 getContent() {
            Function2 function2 = this._content;
            if (function2 != null) {
                return function2;
            }
            LazyLayoutItemContentFactory$CachedItemContent$$ExternalSyntheticLambda0 lazyLayoutItemContentFactory$CachedItemContent$$ExternalSyntheticLambda0 = new LazyLayoutItemContentFactory$CachedItemContent$$ExternalSyntheticLambda0();
            lazyLayoutItemContentFactory$CachedItemContent$$ExternalSyntheticLambda0.f$0 = LazyLayoutItemContentFactory.this;
            lazyLayoutItemContentFactory$CachedItemContent$$ExternalSyntheticLambda0.f$1 = this;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(818252804, true, lazyLayoutItemContentFactory$CachedItemContent$$ExternalSyntheticLambda0);
            this._content = composableLambdaComposableLambdaInstance;
            return composableLambdaComposableLambdaInstance;
        }

        public final Object getContentType() {
            return this.contentType;
        }

        public final int getIndex() {
            return this.index;
        }

        public final Object getKey() {
            return this.key;
        }
    }

    public LazyLayoutItemContentFactory(SaveableStateHolder saveableStateHolder, Function0 function0) {
        this.saveableStateHolder = saveableStateHolder;
        this.itemProvider = function0;
    }

    public final Function2 getContent(int i, Object obj, Object obj2) {
        CachedItemContent cachedItemContent = (CachedItemContent) this.lambdasCache.get(obj);
        if (cachedItemContent != null && cachedItemContent.getIndex() == i && Intrinsics.areEqual(cachedItemContent.getContentType(), obj2)) {
            return cachedItemContent.getContent();
        }
        CachedItemContent cachedItemContent2 = new CachedItemContent(i, obj, obj2);
        this.lambdasCache.set(obj, cachedItemContent2);
        return cachedItemContent2.getContent();
    }

    public final Object getContentType(Object obj) {
        if (obj == null) {
            return null;
        }
        CachedItemContent cachedItemContent = (CachedItemContent) this.lambdasCache.get(obj);
        if (cachedItemContent != null) {
            return cachedItemContent.getContentType();
        }
        LazyLayoutItemProvider lazyLayoutItemProvider = (LazyLayoutItemProvider) this.itemProvider.invoke();
        int index = lazyLayoutItemProvider.getIndex(obj);
        if (index != -1) {
            return lazyLayoutItemProvider.getContentType(index);
        }
        return null;
    }

    public final Function0 getItemProvider() {
        return this.itemProvider;
    }
}
