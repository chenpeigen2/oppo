package androidx.compose.foundation.style;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectorInfo;
import com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppInfo;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class StyleElement extends ModifierNodeElement {
    private final Style style;
    private final StyleState styleState;

    public StyleElement(StyleState styleState, Style style) {
        this.styleState = styleState;
        this.style = style;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
        return super.all(function1);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
        return super.any(function1);
    }

    public final StyleState component1() {
        return this.styleState;
    }

    public final Style component2() {
        return this.style;
    }

    public final StyleElement copy(StyleState styleState, Style style) {
        return new StyleElement(styleState, style);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public StyleOuterNode create() {
        return new StyleOuterNode(this.styleState, this.style);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StyleElement)) {
            return false;
        }
        StyleElement styleElement = (StyleElement) obj;
        return Intrinsics.areEqual(styleElement.style, this.style) && Intrinsics.areEqual(styleElement.styleState, this.styleState);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldIn(Object obj, Function2 function2) {
        return super.foldIn(obj, function2);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldOut(Object obj, Function2 function2) {
        return super.foldOut(obj, function2);
    }

    public final Style getStyle() {
        return this.style;
    }

    public final StyleState getStyleState() {
        return this.styleState;
    }

    public final int hashCode() {
        return this.style.hashCode();
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(InspectorInfo inspectorInfo) {
        inspectorInfo.setName(PictorialAppInfo.STYLE);
        inspectorInfo.getProperties().set(PictorialAppInfo.STYLE, this.style);
        inspectorInfo.getProperties().set("styleState", this.styleState);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
        return super.then(modifier);
    }

    public String toString() {
        return "StyleElement(styleState=" + this.styleState + ", style=" + this.style + ')';
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(StyleOuterNode styleOuterNode) {
        styleOuterNode.setStyle$foundation(this.style);
        StyleState mutableStyleState = this.styleState;
        if (mutableStyleState == null) {
            mutableStyleState = new MutableStyleState(null);
        }
        styleOuterNode.setState$foundation(mutableStyleState);
    }
}
