package com.android.systemui.statusbar.commandline;

import android.util.IndentingPrintWriter;
import com.android.systemui.statusbar.commandline.ParseableCommand;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ParseableCommand$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ IndentingPrintWriter f$1;

    public /* synthetic */ ParseableCommand$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                List list = (List) this.f$0;
                IndentingPrintWriter indentingPrintWriter = this.f$1;
                ParseableCommand.Companion companion = ParseableCommand.Companion;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((Flag) it.next()).describe(indentingPrintWriter);
                    indentingPrintWriter.println();
                }
                break;
            default:
                Iterable iterable = (Iterable) this.f$0;
                IndentingPrintWriter indentingPrintWriter2 = this.f$1;
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    ((Describable) it2.next()).describe(indentingPrintWriter2);
                    indentingPrintWriter2.println();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
