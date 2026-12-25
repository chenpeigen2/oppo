package androidx.compose.foundation.text.selection;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.text.ContextMenu_androidKt;
import androidx.compose.foundation.text.TextContextMenuItems;
import androidx.compose.foundation.text.contextmenu.builder.TextContextMenuBuilderScope;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuSession;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SelectionManager_androidKt$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ SelectionManager_androidKt$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        char c = 1;
        char c2 = 1;
        switch (this.$r8$classId) {
            case 0:
                SelectionManager selectionManager = (SelectionManager) this.f$0;
                Context context = (Context) this.f$1;
                TextContextMenuBuilderScope textContextMenuBuilderScope = (TextContextMenuBuilderScope) obj;
                textContextMenuBuilderScope.separator();
                TextContextMenuItems textContextMenuItems = TextContextMenuItems.Copy;
                boolean zIsNonEmptySelection$foundation = selectionManager.isNonEmptySelection$foundation();
                SelectionManager_androidKt$$ExternalSyntheticLambda5 selectionManager_androidKt$$ExternalSyntheticLambda5 = new SelectionManager_androidKt$$ExternalSyntheticLambda5(0);
                selectionManager_androidKt$$ExternalSyntheticLambda5.f$0 = selectionManager;
                VarHandle.storeStoreFence();
                Resources resources = context.getResources();
                SelectionManager_androidKt$$ExternalSyntheticLambda2 selectionManager_androidKt$$ExternalSyntheticLambda2 = new SelectionManager_androidKt$$ExternalSyntheticLambda2(c2 == true ? 1 : 0);
                selectionManager_androidKt$$ExternalSyntheticLambda2.f$0 = selectionManager_androidKt$$ExternalSyntheticLambda5;
                selectionManager_androidKt$$ExternalSyntheticLambda2.f$1 = null;
                VarHandle.storeStoreFence();
                ContextMenu_androidKt.textItem(textContextMenuBuilderScope, resources, textContextMenuItems, zIsNonEmptySelection$foundation, selectionManager_androidKt$$ExternalSyntheticLambda2);
                TextContextMenuItems textContextMenuItems2 = TextContextMenuItems.SelectAll;
                boolean z = !selectionManager.isEntireContainerSelected$foundation();
                SelectionManager_androidKt$$ExternalSyntheticLambda5 selectionManager_androidKt$$ExternalSyntheticLambda52 = new SelectionManager_androidKt$$ExternalSyntheticLambda5(1);
                selectionManager_androidKt$$ExternalSyntheticLambda52.f$0 = selectionManager;
                VarHandle.storeStoreFence();
                SelectionManager_androidKt$$ExternalSyntheticLambda5 selectionManager_androidKt$$ExternalSyntheticLambda53 = new SelectionManager_androidKt$$ExternalSyntheticLambda5(2);
                selectionManager_androidKt$$ExternalSyntheticLambda53.f$0 = selectionManager;
                VarHandle.storeStoreFence();
                Resources resources2 = context.getResources();
                SelectionManager_androidKt$$ExternalSyntheticLambda2 selectionManager_androidKt$$ExternalSyntheticLambda22 = new SelectionManager_androidKt$$ExternalSyntheticLambda2(c == true ? 1 : 0);
                selectionManager_androidKt$$ExternalSyntheticLambda22.f$0 = selectionManager_androidKt$$ExternalSyntheticLambda53;
                selectionManager_androidKt$$ExternalSyntheticLambda22.f$1 = selectionManager_androidKt$$ExternalSyntheticLambda52;
                VarHandle.storeStoreFence();
                ContextMenu_androidKt.textItem(textContextMenuBuilderScope, resources2, textContextMenuItems2, z, selectionManager_androidKt$$ExternalSyntheticLambda22);
                textContextMenuBuilderScope.separator();
                break;
            default:
                Function0 function0 = (Function0) this.f$0;
                Function0 function02 = (Function0) this.f$1;
                TextContextMenuSession textContextMenuSession = (TextContextMenuSession) obj;
                function0.invoke();
                if (function02 != null ? ((Boolean) function02.invoke()).booleanValue() : true) {
                    textContextMenuSession.close();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
