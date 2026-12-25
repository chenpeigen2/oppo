package androidx.compose.foundation.text.selection;

import android.content.Context;
import androidx.compose.foundation.text.contextmenu.builder.TextContextMenuBuilderScope;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SelectionManager_androidKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ SelectionManager f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SelectionManager selectionManager = this.f$0;
        TextContextMenuBuilderScope textContextMenuBuilderScope = (TextContextMenuBuilderScope) obj;
        Context context = (Context) obj2;
        Pair<AnnotatedString, TextRange> contextTextAndSelection$foundation = selectionManager.getContextTextAndSelection$foundation();
        AnnotatedString first = contextTextAndSelection$foundation != null ? contextTextAndSelection$foundation.getFirst() : null;
        TextRange second = contextTextAndSelection$foundation != null ? contextTextAndSelection$foundation.getSecond() : null;
        PlatformSelectionBehaviors platformSelectionBehaviors$foundation = selectionManager.getPlatformSelectionBehaviors$foundation();
        SelectionManager_androidKt$$ExternalSyntheticLambda2 selectionManager_androidKt$$ExternalSyntheticLambda2 = new SelectionManager_androidKt$$ExternalSyntheticLambda2(0);
        selectionManager_androidKt$$ExternalSyntheticLambda2.f$0 = selectionManager;
        selectionManager_androidKt$$ExternalSyntheticLambda2.f$1 = context;
        VarHandle.storeStoreFence();
        PlatformSelectionBehaviors_androidKt.m972addPlatformTextContextMenuItems71BSaZU(textContextMenuBuilderScope, context, false, first, second, platformSelectionBehaviors$foundation, selectionManager_androidKt$$ExternalSyntheticLambda2);
        return Unit.INSTANCE;
    }
}
