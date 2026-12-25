package com.android.systemui.statusbar.commandline;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.IndentingPrintWriter;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ParseableCommand implements Command {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final Companion Companion;
    private final String description;
    private final String name;
    private final CommandParser parser = new CommandParser();
    private final Flag help$delegate = flag("help", "h", "Print help and return");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final void describe(Iterable<? extends Describable> iterable, IndentingPrintWriter indentingPrintWriter) {
            ParseableCommand$$ExternalSyntheticLambda2 parseableCommand$$ExternalSyntheticLambda2 = new ParseableCommand$$ExternalSyntheticLambda2(1);
            parseableCommand$$ExternalSyntheticLambda2.f$0 = iterable;
            parseableCommand$$ExternalSyntheticLambda2.f$1 = indentingPrintWriter;
            VarHandle.storeStoreFence();
            ParseableCommandKt.indented(indentingPrintWriter, parseableCommand$$ExternalSyntheticLambda2);
        }
    }

    /* renamed from: $r8$lambda$PWSgBR_heTAnjE44sJ03Xy-NGbc, reason: not valid java name */
    public static Unit m6737$r8$lambda$PWSgBR_heTAnjE44sJ03XyNGbc(IndentingPrintWriter indentingPrintWriter, ParseableCommand parseableCommand) {
        indentingPrintWriter.println(parseableCommand.description);
        return Unit.INSTANCE;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ParseableCommand.class, "help", "getHelp()Z", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new Companion();
    }

    public ParseableCommand(String str, String str2) {
        this.name = str;
        this.description = str2;
    }

    public static /* synthetic */ Flag flag$default(ParseableCommand parseableCommand, String str, String str2, int i) {
        String str3 = (i & 2) != 0 ? null : "v";
        if ((i & 4) != 0) {
            str2 = "";
        }
        return parseableCommand.flag(str, str3, str2);
    }

    public abstract void execute(PrintWriter printWriter);

    @Override // com.android.systemui.statusbar.commandline.Command
    public void execute(PrintWriter printWriter, List<String> list) {
        try {
            boolean z = this.parser.parse(list);
            List<SubCommand> subCommands = this.parser.getSubCommands();
            ArrayList arrayList = new ArrayList();
            for (Object obj : subCommands) {
                if (((SubCommand) obj).getCmd().getHelp()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                arrayList2.add(((SubCommand) obj2).getCmd());
            }
            if (getHelp()) {
                help(printWriter);
                return;
            }
            if (!arrayList2.isEmpty()) {
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    ((ParseableCommand) obj3).help(printWriter);
                }
                return;
            }
            if (z) {
                execute(printWriter);
                return;
            }
            Iterator<T> it = this.parser.generateValidationErrorMessages().iterator();
            while (it.hasNext()) {
                printWriter.println((String) it.next());
            }
        } catch (ArgParseError e) {
            printWriter.println(e.getMessage());
            onParseFailed(e);
        } catch (Exception e2) {
            printWriter.println("Unknown exception encountered during parse");
            printWriter.println(e2);
        }
    }

    public final Flag flag(String str, String str2, String str3) {
        if (str2 != null && str2.length() != 1) {
            Path$$ExternalSyntheticBUOutline0.m(Bundler$$ExternalSyntheticOutline0.m("Flag short name must be one character long, or null. Got (", str2, ")"));
            return null;
        }
        if (StringsKt__StringsJVMKt.startsWith(str, "-", false)) {
            Path$$ExternalSyntheticBUOutline0.m(Bundler$$ExternalSyntheticOutline0.m("Flags must not start with '-'. Got $(", str, ")"));
            return null;
        }
        return this.parser.flag$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(FileProvider$$ExternalSyntheticOutline0.m("--", str), str2 != null ? "-".concat(str2) : null, str3);
    }

    public final String getDescription() {
        return this.description;
    }

    public final boolean getHelp() {
        return this.help$delegate.getValue((Object) this, $$delegatedProperties[0]).booleanValue();
    }

    public final String getName() {
        return this.name;
    }

    public final CommandParser getParser() {
        return this.parser;
    }

    @Override // com.android.systemui.statusbar.commandline.Command
    public void help(PrintWriter printWriter) {
        IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter);
        ParseableCommandKt.printBoxed(indentingPrintWriter, this.name);
        indentingPrintWriter.println();
        int i = 0;
        ParseableCommand$$ExternalSyntheticLambda0 parseableCommand$$ExternalSyntheticLambda0 = new ParseableCommand$$ExternalSyntheticLambda0(i);
        parseableCommand$$ExternalSyntheticLambda0.f$0 = this;
        parseableCommand$$ExternalSyntheticLambda0.f$1 = indentingPrintWriter;
        VarHandle.storeStoreFence();
        ParseableCommandKt.indented(indentingPrintWriter, parseableCommand$$ExternalSyntheticLambda0);
        if (this.description != null) {
            ParseableCommand$$ExternalSyntheticLambda0 parseableCommand$$ExternalSyntheticLambda02 = new ParseableCommand$$ExternalSyntheticLambda0(1);
            parseableCommand$$ExternalSyntheticLambda02.f$1 = indentingPrintWriter;
            parseableCommand$$ExternalSyntheticLambda02.f$0 = this;
            VarHandle.storeStoreFence();
            ParseableCommandKt.indented(indentingPrintWriter, parseableCommand$$ExternalSyntheticLambda02);
            indentingPrintWriter.println();
        }
        List<Flag> flags = this.parser.getFlags();
        if (!flags.isEmpty()) {
            indentingPrintWriter.println("FLAGS:");
            ParseableCommand$$ExternalSyntheticLambda2 parseableCommand$$ExternalSyntheticLambda2 = new ParseableCommand$$ExternalSyntheticLambda2(i);
            parseableCommand$$ExternalSyntheticLambda2.f$0 = flags;
            parseableCommand$$ExternalSyntheticLambda2.f$1 = indentingPrintWriter;
            VarHandle.storeStoreFence();
            ParseableCommandKt.indented(indentingPrintWriter, parseableCommand$$ExternalSyntheticLambda2);
        }
        List<Param> params = this.parser.getParams();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : params) {
            if (((Param) obj) instanceof SingleArgParam) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List list = (List) pair.component1();
        List list2 = (List) pair.component2();
        if (!list.isEmpty()) {
            indentingPrintWriter.println("REQUIRED PARAMS:");
            Companion.describe(list, indentingPrintWriter);
        }
        if (!list2.isEmpty()) {
            indentingPrintWriter.println("OPTIONAL PARAMS:");
            Companion.describe(list2, indentingPrintWriter);
        }
        List<SubCommand> subCommands = this.parser.getSubCommands();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : subCommands) {
            if (((SubCommand) obj2) instanceof RequiredSubCommand) {
                arrayList3.add(obj2);
            } else {
                arrayList4.add(obj2);
            }
        }
        Pair pair2 = new Pair(arrayList3, arrayList4);
        List list3 = (List) pair2.component1();
        List list4 = (List) pair2.component2();
        if (!list3.isEmpty()) {
            indentingPrintWriter.println("REQUIRED SUBCOMMANDS:");
            Companion.describe(list3, indentingPrintWriter);
        }
        if (list4.isEmpty()) {
            return;
        }
        indentingPrintWriter.println("OPTIONAL SUBCOMMANDS:");
        Companion.describe(list4, indentingPrintWriter);
    }

    public void onParseFailed(ArgParseError argParseError) {
    }

    public final <T> SingleArgParamOptional param(String str, String str2, String str3, ValueParser valueParser) {
        if (str2 != null && str2.length() != 1) {
            Path$$ExternalSyntheticBUOutline0.m(Bundler$$ExternalSyntheticOutline0.m("Parameter short name must be one character long, or null. Got (", str2, ")"));
            return null;
        }
        if (StringsKt__StringsJVMKt.startsWith(str, "-", false)) {
            Path$$ExternalSyntheticBUOutline0.m(Bundler$$ExternalSyntheticOutline0.m("Parameters must not start with '-'. Got $(", str, ")"));
            return null;
        }
        return this.parser.param$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(FileProvider$$ExternalSyntheticOutline0.m("--", str), str2 != null ? "-".concat(str2) : null, str3, valueParser);
    }

    public final <T> SingleArgParam required(SingleArgParamOptional singleArgParamOptional) {
        return this.parser.require(singleArgParamOptional);
    }

    public final <T extends ParseableCommand> OptionalSubCommand subCommand(T t) {
        return this.parser.subCommand$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(t);
    }

    public void usage(IndentingPrintWriter indentingPrintWriter) {
    }

    public final <T extends ParseableCommand> RequiredSubCommand required(OptionalSubCommand optionalSubCommand) {
        return this.parser.require(optionalSubCommand);
    }
}
