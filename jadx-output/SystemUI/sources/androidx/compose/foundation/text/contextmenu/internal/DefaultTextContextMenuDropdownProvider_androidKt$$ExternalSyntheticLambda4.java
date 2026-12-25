package androidx.compose.foundation.text.contextmenu.internal;

import android.content.Context;
import androidx.compose.foundation.contextmenu.ContextMenuScope;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuComponent;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuData;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuItem;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuSeparator;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuSession;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuTextClassificationItem;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ TextContextMenuData f$0;
    public /* synthetic */ Context f$1;
    public /* synthetic */ TextContextMenuSession f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ComposableLambda composableLambdaComposableLambdaInstance;
        TextContextMenuData textContextMenuData = this.f$0;
        Context context = this.f$1;
        TextContextMenuSession textContextMenuSession = this.f$2;
        ContextMenuScope contextMenuScope = (ContextMenuScope) obj;
        List<TextContextMenuComponent> components = textContextMenuData.getComponents();
        int size = components.size();
        for (int i = 0; i < size; i++) {
            TextContextMenuComponent textContextMenuComponent = components.get(i);
            if (textContextMenuComponent instanceof TextContextMenuItem) {
                DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda6 defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda6 = new DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda6();
                TextContextMenuItem textContextMenuItem = (TextContextMenuItem) textContextMenuComponent;
                defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda6.f$0 = textContextMenuItem;
                VarHandle.storeStoreFence();
                if (textContextMenuItem.getLeadingIcon() == 0) {
                    composableLambdaComposableLambdaInstance = null;
                } else {
                    DefaultTextContextMenuDropdownProvider_androidKt$DefaultTextContextMenuDropdown$1$1$1$2 defaultTextContextMenuDropdownProvider_androidKt$DefaultTextContextMenuDropdown$1$1$1$2 = new DefaultTextContextMenuDropdownProvider_androidKt$DefaultTextContextMenuDropdown$1$1$1$2();
                    defaultTextContextMenuDropdownProvider_androidKt$DefaultTextContextMenuDropdown$1$1$1$2.$component = textContextMenuItem;
                    VarHandle.storeStoreFence();
                    composableLambdaComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-1930700965, true, defaultTextContextMenuDropdownProvider_androidKt$DefaultTextContextMenuDropdown$1$1$1$2);
                }
                DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda0 defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda0 = new DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda0(1);
                defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda0.f$0 = textContextMenuItem;
                defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda0.f$1 = textContextMenuSession;
                VarHandle.storeStoreFence();
                ContextMenuScope.item$default(contextMenuScope, defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda6, composableLambdaComposableLambdaInstance, defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda0, 6);
            } else if (textContextMenuComponent instanceof TextContextMenuTextClassificationItem) {
                TextContextMenuHelperApi28.INSTANCE.textClassificationItem(contextMenuScope, context, (TextContextMenuTextClassificationItem) textContextMenuComponent);
            } else if (textContextMenuComponent instanceof TextContextMenuSeparator) {
                contextMenuScope.separator();
            }
        }
        return Unit.INSTANCE;
    }
}
