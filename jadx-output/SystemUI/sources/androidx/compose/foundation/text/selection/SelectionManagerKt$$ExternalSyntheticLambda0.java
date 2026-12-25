package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.contextmenu.ContextMenuScope;
import androidx.compose.foundation.contextmenu.ContextMenuState;
import androidx.compose.foundation.text.CommonContextMenuAreaKt;
import androidx.compose.foundation.text.TextContextMenuItems;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SelectionManagerKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ SelectionManager f$0;
    public /* synthetic */ ContextMenuState f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SelectionManager selectionManager = this.f$0;
        ContextMenuState contextMenuState = this.f$1;
        ContextMenuScope contextMenuScope = (ContextMenuScope) obj;
        TextContextMenuItems textContextMenuItems = TextContextMenuItems.Copy;
        boolean zIsNonEmptySelection$foundation = selectionManager.isNonEmptySelection$foundation();
        SelectionManagerKt$$ExternalSyntheticLambda1 selectionManagerKt$$ExternalSyntheticLambda1 = new SelectionManagerKt$$ExternalSyntheticLambda1(0);
        selectionManagerKt$$ExternalSyntheticLambda1.f$0 = selectionManager;
        VarHandle.storeStoreFence();
        if (zIsNonEmptySelection$foundation) {
            ContextMenuScope.item$default(contextMenuScope, new CommonContextMenuAreaKt.AnonymousClass1(textContextMenuItems), null, new CommonContextMenuAreaKt.AnonymousClass2(selectionManagerKt$$ExternalSyntheticLambda1, contextMenuState), 14);
        }
        Unit unit = Unit.INSTANCE;
        TextContextMenuItems textContextMenuItems2 = TextContextMenuItems.SelectAll;
        boolean zIsEntireContainerSelected$foundation = selectionManager.isEntireContainerSelected$foundation();
        SelectionManagerKt$$ExternalSyntheticLambda1 selectionManagerKt$$ExternalSyntheticLambda12 = new SelectionManagerKt$$ExternalSyntheticLambda1(1);
        selectionManagerKt$$ExternalSyntheticLambda12.f$0 = selectionManager;
        VarHandle.storeStoreFence();
        if (!zIsEntireContainerSelected$foundation) {
            ContextMenuScope.item$default(contextMenuScope, new CommonContextMenuAreaKt.AnonymousClass1(textContextMenuItems2), null, new CommonContextMenuAreaKt.AnonymousClass2(selectionManagerKt$$ExternalSyntheticLambda12, contextMenuState), 14);
        }
        CollectionsKt__CollectionsKt.listOf((Object[]) new Unit[]{unit, unit});
        return unit;
    }
}
