package com.android.compose.animation.scene;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class ElementKey extends Key implements ElementMatcher {
    public static final Companion Companion = new Companion();
    private final ElementContentPicker contentPicker;
    public final boolean placeAllCopies;
    private final String testTag;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ElementMatcher withIdentity(Function1 function1) {
            ElementKey$Companion$withIdentity$1 elementKey$Companion$withIdentity$1 = new ElementKey$Companion$withIdentity$1();
            elementKey$Companion$withIdentity$1.$predicate = function1;
            VarHandle.storeStoreFence();
            return elementKey$Companion$withIdentity$1;
        }
    }

    public /* synthetic */ ElementKey(String str, Object obj, ElementContentPicker elementContentPicker, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? new Object() : obj, (i & 4) != 0 ? TransitionDslKt.getDefaultElementContentPicker() : elementContentPicker, (i & 8) != 0 ? false : z);
    }

    public static /* synthetic */ void getTestTag$annotations() {
    }

    public ElementContentPicker getContentPicker() {
        return this.contentPicker;
    }

    public final boolean getPlaceAllCopies() {
        return this.placeAllCopies;
    }

    public final String getTestTag() {
        return this.testTag;
    }

    @Override // com.android.compose.animation.scene.ElementMatcher
    public boolean matches(ElementKey elementKey, ContentKey contentKey) {
        return Intrinsics.areEqual(elementKey, this);
    }

    @Override // com.android.compose.animation.scene.Key
    public String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("ElementKey(debugName=", getDebugName(), ")");
    }

    public ElementKey(String str, Object obj, ElementContentPicker elementContentPicker, boolean z) {
        super(str, obj);
        this.contentPicker = elementContentPicker;
        this.placeAllCopies = z;
        this.testTag = FileProvider$$ExternalSyntheticOutline0.m("element:", str);
    }
}
