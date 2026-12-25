package com.android.systemui.statusbar.commandline;

import android.util.IndentingPrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class UnaryParamBase implements Param, ReadOnlyProperty {
    public boolean handled;
    private final MultipleArgParam wrapped;

    public UnaryParamBase(MultipleArgParam multipleArgParam) {
        this.wrapped = multipleArgParam;
    }

    @Override // com.android.systemui.statusbar.commandline.Param, com.android.systemui.statusbar.commandline.Describable
    public void describe(IndentingPrintWriter indentingPrintWriter) {
        if (getShortName() != null) {
            indentingPrintWriter.print(getShortName() + ", ");
        }
        indentingPrintWriter.print(getLongName());
        ValueParser valueParser = this.wrapped.getValueParser();
        Type type = Type.INSTANCE;
        indentingPrintWriter.println(" ".concat(Intrinsics.areEqual(valueParser, type.getInt()) ? "<int>" : Intrinsics.areEqual(valueParser, type.getFloat()) ? "<float>" : Intrinsics.areEqual(valueParser, type.getString()) ? "<string>" : Intrinsics.areEqual(valueParser, type.getBoolean()) ? "<boolean>" : "<arg>"));
        if (getDescription() != null) {
            UnaryParamBase$$ExternalSyntheticLambda0 unaryParamBase$$ExternalSyntheticLambda0 = new UnaryParamBase$$ExternalSyntheticLambda0();
            unaryParamBase$$ExternalSyntheticLambda0.f$0 = indentingPrintWriter;
            unaryParamBase$$ExternalSyntheticLambda0.f$1 = this;
            VarHandle.storeStoreFence();
            ParseableCommandKt.indented(indentingPrintWriter, unaryParamBase$$ExternalSyntheticLambda0);
        }
    }

    @Override // com.android.systemui.statusbar.commandline.Param, com.android.systemui.statusbar.commandline.Describable
    public abstract /* synthetic */ String getDescription();

    public final boolean getHandled() {
        return this.handled;
    }

    @Override // com.android.systemui.statusbar.commandline.Param, com.android.systemui.statusbar.commandline.Describable, com.android.systemui.statusbar.commandline.CliNamed
    public abstract /* synthetic */ String getLongName();

    @Override // com.android.systemui.statusbar.commandline.Param
    public abstract /* synthetic */ int getNumArgs();

    @Override // com.android.systemui.statusbar.commandline.Param, com.android.systemui.statusbar.commandline.Describable, com.android.systemui.statusbar.commandline.CliNamed
    public abstract /* synthetic */ String getShortName();

    public abstract /* synthetic */ Object getValue(Object obj, KProperty kProperty);

    public final MultipleArgParam getWrapped() {
        return this.wrapped;
    }

    @Override // com.android.systemui.statusbar.commandline.Param, com.android.systemui.statusbar.commandline.Describable, com.android.systemui.statusbar.commandline.CliNamed
    public /* bridge */ /* synthetic */ boolean matches(String str) {
        return super.matches(str);
    }

    @Override // com.android.systemui.statusbar.commandline.Param
    public abstract /* synthetic */ void parseArgsFromIter(Iterator it);

    public final void setHandled(boolean z) {
        this.handled = z;
    }
}
