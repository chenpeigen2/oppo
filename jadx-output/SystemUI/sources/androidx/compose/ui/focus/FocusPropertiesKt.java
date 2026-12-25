package androidx.compose.ui.focus;

import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class FocusPropertiesKt {
    public static final Modifier focusProperties(Modifier modifier, Function1 function1) {
        FocusPropertiesKt$sam$androidx_compose_ui_focus_FocusPropertiesScope$0 focusPropertiesKt$sam$androidx_compose_ui_focus_FocusPropertiesScope$0 = new FocusPropertiesKt$sam$androidx_compose_ui_focus_FocusPropertiesScope$0();
        focusPropertiesKt$sam$androidx_compose_ui_focus_FocusPropertiesScope$0.function = function1;
        VarHandle.storeStoreFence();
        return modifier.then(new FocusPropertiesElement(focusPropertiesKt$sam$androidx_compose_ui_focus_FocusPropertiesScope$0));
    }
}
