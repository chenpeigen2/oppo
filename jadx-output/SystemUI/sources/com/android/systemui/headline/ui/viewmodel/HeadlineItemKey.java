package com.android.systemui.headline.ui.viewmodel;

import androidx.compose.material.ripple.Ripple_androidKt$$ExternalSyntheticOutline0;
import com.android.compose.animation.scene.SceneKey;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HeadlineItemKey {
    public static final Companion Companion = new Companion();
    private static final Object None = m5800constructorimpl(new HeadlineItemKey$Companion$None$1());
    private final Object key;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getNone-ZHqxNPE, reason: not valid java name */
        public final Object m5805getNoneZHqxNPE() {
            return HeadlineItemKey.None;
        }
    }

    public /* synthetic */ HeadlineItemKey(Object obj) {
        this.key = obj;
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static Object m5800constructorimpl(Object obj) {
        return obj;
    }

    /* renamed from: toSceneKey-impl, reason: not valid java name */
    public static final SceneKey m5801toSceneKeyimpl(Object obj) {
        return m5802x1aae359b(obj, obj.toString());
    }

    /* renamed from: toSceneKey-impl$vendor__oplus__packages__apps__systemui__pods__headline__ui__android_common__com_android_systemui_headline_ui_api, reason: not valid java name */
    public static final SceneKey m5802x1aae359b(Object obj, String str) {
        return new SceneKey(str, new HeadlineItemKey(obj));
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m5803toStringimpl(Object obj) {
        return Ripple_androidKt$$ExternalSyntheticOutline0.m(obj, "HeadlineItemKey(key=", ")");
    }

    public final boolean equals(Object obj) {
        return (obj instanceof HeadlineItemKey) && Intrinsics.areEqual(this.key, ((HeadlineItemKey) obj).key);
    }

    public final Object getKey() {
        return this.key;
    }

    public final int hashCode() {
        return this.key.hashCode();
    }

    public String toString() {
        return m5803toStringimpl(this.key);
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ Object m5804unboximpl() {
        return this.key;
    }
}
