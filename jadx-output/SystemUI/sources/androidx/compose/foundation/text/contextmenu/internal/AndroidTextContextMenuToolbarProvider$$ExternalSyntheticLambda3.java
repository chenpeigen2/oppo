package androidx.compose.foundation.text.contextmenu.internal;

import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuDataProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Type inference failed for: r1v12, types: [T, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return AndroidTextContextMenuToolbarProvider.$r8$lambda$VrYHnzK78ls37VpIul0c3Gq6bsw((AndroidTextContextMenuToolbarProvider) this.f$0, (TextContextMenuDataProvider) this.f$1);
            case 1:
                return AndroidTextContextMenuToolbarProvider.$r8$lambda$TLtsCLZozyoJ4DhQ9GMk9GstzEQ((AndroidTextContextMenuToolbarProvider) this.f$0, (TextContextMenuDataProvider) this.f$1);
            case 2:
                return AndroidTextContextMenuToolbarProvider.$r8$lambda$Cfpo3oI6Ck2NUMffxZjiC04vOlY((AndroidTextContextMenuToolbarProvider) this.f$0, (TextContextMenuDataProvider) this.f$1);
            default:
                ((Ref$ObjectRef) this.f$0).element = ((Function0) this.f$1).invoke();
                return Unit.INSTANCE;
        }
    }
}
