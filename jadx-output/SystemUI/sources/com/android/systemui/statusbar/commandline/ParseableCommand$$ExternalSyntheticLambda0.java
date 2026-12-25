package com.android.systemui.statusbar.commandline;

import android.util.IndentingPrintWriter;
import com.android.systemui.statusbar.commandline.ParseableCommand;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ParseableCommand$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ParseableCommand f$0;
    public /* synthetic */ IndentingPrintWriter f$1;

    public /* synthetic */ ParseableCommand$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                ParseableCommand parseableCommand = this.f$0;
                IndentingPrintWriter indentingPrintWriter = this.f$1;
                ParseableCommand.Companion companion = ParseableCommand.Companion;
                parseableCommand.usage(indentingPrintWriter);
                return Unit.INSTANCE;
            default:
                return ParseableCommand.m6737$r8$lambda$PWSgBR_heTAnjE44sJ03XyNGbc(this.f$1, this.f$0);
        }
    }
}
