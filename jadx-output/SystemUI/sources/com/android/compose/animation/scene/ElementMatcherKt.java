package com.android.compose.animation.scene;

import java.lang.invoke.VarHandle;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ElementMatcherKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.animation.scene.ElementMatcherKt$not$1, reason: invalid class name */
    public final class AnonymousClass1 implements ElementMatcher {
        public /* synthetic */ Object $delegate;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // com.android.compose.animation.scene.ElementMatcher
        public final boolean matches(ElementKey elementKey, ContentKey contentKey) {
            switch (this.$r8$classId) {
                case 0:
                    return !((ElementMatcher) this.$delegate).matches(elementKey, contentKey);
                default:
                    return Intrinsics.areEqual(contentKey, (ContentKey) this.$delegate);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.animation.scene.ElementMatcherKt$or$1, reason: invalid class name and case insensitive filesystem */
    public final class C11501 implements ElementMatcher {
        public /* synthetic */ ElementMatcher $delegate;
        public /* synthetic */ ElementMatcher $other;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ C11501(int i) {
            this.$r8$classId = i;
        }

        @Override // com.android.compose.animation.scene.ElementMatcher
        public final boolean matches(ElementKey elementKey, ContentKey contentKey) {
            switch (this.$r8$classId) {
                case 0:
                    return this.$delegate.matches(elementKey, contentKey) || this.$other.matches(elementKey, contentKey);
                default:
                    return this.$delegate.matches(elementKey, contentKey) && this.$other.matches(elementKey, contentKey);
            }
        }
    }

    public static final ElementMatcher and(ElementMatcher elementMatcher, ElementMatcher elementMatcher2) {
        C11501 c11501 = new C11501(1);
        c11501.$delegate = elementMatcher;
        c11501.$other = elementMatcher2;
        VarHandle.storeStoreFence();
        return c11501;
    }

    public static final ElementMatcher inContent(ContentKey contentKey) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.$delegate = contentKey;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    @Deprecated
    public static final ElementMatcher inScene(ElementMatcher elementMatcher, SceneKey sceneKey) {
        return and(elementMatcher, inContent(sceneKey));
    }

    public static final ElementMatcher not(ElementMatcher elementMatcher) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.$delegate = elementMatcher;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public static final ElementMatcher or(ElementMatcher elementMatcher, ElementMatcher elementMatcher2) {
        C11501 c11501 = new C11501(0);
        c11501.$delegate = elementMatcher;
        c11501.$other = elementMatcher2;
        VarHandle.storeStoreFence();
        return c11501;
    }
}
