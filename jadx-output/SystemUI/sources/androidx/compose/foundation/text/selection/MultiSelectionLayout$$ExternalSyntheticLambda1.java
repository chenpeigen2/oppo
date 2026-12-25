package androidx.compose.foundation.text.selection;

import androidx.collection.MutableLongObjectMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MultiSelectionLayout$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ MultiSelectionLayout f$0;
    public /* synthetic */ MutableLongObjectMap f$1;
    public /* synthetic */ Selection f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SelectableInfo selectableInfo = (SelectableInfo) obj;
        MultiSelectionLayout.createAndPutSubSelection(this.f$1, this.f$2, selectableInfo, 0, selectableInfo.getTextLength());
        return Unit.INSTANCE;
    }
}
