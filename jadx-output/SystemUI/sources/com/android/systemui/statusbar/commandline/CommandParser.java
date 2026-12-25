package com.android.systemui.statusbar.commandline;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.google.gson.Gson$$ExternalSyntheticBUOutline0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommandParser {
    private final List<Flag> _flags;
    private final List<Param> _params;
    private final List<SubCommand> _subCommands;
    private final List<Flag> flags;
    private final List<Param> params;
    private final List<SubCommand> subCommands;
    private final Set<String> tokenSet;

    public CommandParser() {
        ArrayList arrayList = new ArrayList();
        this._flags = arrayList;
        this.flags = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this._params = arrayList2;
        this.params = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this._subCommands = arrayList3;
        this.subCommands = arrayList3;
        this.tokenSet = new LinkedHashSet();
    }

    private final List<Param> getUnhandledParams() {
        List<Param> list = this.params;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Param param = (Param) obj;
            if ((param instanceof SingleArgParam) && !((SingleArgParam) param).getHandled()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final List<SubCommand> getUnhandledSubCmds() {
        List<SubCommand> list = this.subCommands;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            SubCommand subCommand = (SubCommand) obj;
            if ((subCommand instanceof RequiredSubCommand) && !((RequiredSubCommand) subCommand).getHandled()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final List<SubCommand> getUnvalidatedSubCmds() {
        List<SubCommand> list = this.subCommands;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((SubCommand) obj).getValidationStatus()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final String checkCliNames(String str, String str2) {
        if (str != null && this.tokenSet.contains(str)) {
            return str;
        }
        if (this.tokenSet.contains(str2)) {
            return str2;
        }
        return null;
    }

    public final Flag flag$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(String str, String str2, String str3) {
        String strCheckCliNames = checkCliNames(str2, str);
        if (strCheckCliNames != null) {
            Path$$ExternalSyntheticBUOutline0.m(Bundler$$ExternalSyntheticOutline0.m("Detected reused flag name (", strCheckCliNames, ")"));
            return null;
        }
        if (str2 != null) {
            this.tokenSet.add(str2);
        }
        this.tokenSet.add(str);
        Flag flag = new Flag(str2, str, str3);
        this._flags.add(flag);
        return flag;
    }

    public final List<String> generateValidationErrorMessages() {
        ArrayList arrayList = new ArrayList();
        if (!getUnhandledParams().isEmpty()) {
            List<Param> unhandledParams = getUnhandledParams();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(unhandledParams, 10));
            Iterator<T> it = unhandledParams.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Param) it.next()).getLongName());
            }
            arrayList.add("No values passed for required params: " + arrayList2);
        }
        if (!getUnhandledSubCmds().isEmpty()) {
            List<SubCommand> unhandledSubCmds = getUnhandledSubCmds();
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(unhandledSubCmds, 10));
            Iterator<T> it2 = unhandledSubCmds.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((SubCommand) it2.next()).getLongName());
            }
            arrayList.addAll(arrayList3);
            List<SubCommand> unhandledSubCmds2 = getUnhandledSubCmds();
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(unhandledSubCmds2, 10));
            Iterator<T> it3 = unhandledSubCmds2.iterator();
            while (it3.hasNext()) {
                arrayList4.add(((SubCommand) it3.next()).getShortName());
            }
            arrayList.add("No values passed for required sub-commands: " + arrayList4);
        }
        return arrayList;
    }

    public final List<Flag> getFlags() {
        return this.flags;
    }

    public final List<Param> getParams() {
        return this.params;
    }

    public final List<SubCommand> getSubCommands() {
        return this.subCommands;
    }

    public final <T> SingleArgParamOptional param$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(String str, String str2, String str3, ValueParser valueParser) {
        String strCheckCliNames = checkCliNames(str2, str);
        if (strCheckCliNames != null) {
            Path$$ExternalSyntheticBUOutline0.m(Bundler$$ExternalSyntheticOutline0.m("Detected reused param name (", strCheckCliNames, ")"));
            return null;
        }
        if (str2 != null) {
            this.tokenSet.add(str2);
        }
        this.tokenSet.add(str);
        SingleArgParamOptional singleArgParamOptional = new SingleArgParamOptional(str, str2, str3, valueParser);
        this._params.add(singleArgParamOptional);
        return singleArgParamOptional;
    }

    public final boolean parse(List<String> list) {
        Object obj;
        Object next;
        boolean z;
        Object next2;
        if (list.isEmpty()) {
            return validateRequiredParams();
        }
        ListIterator<String> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            String next3 = listIterator.next();
            Iterator<T> it = this.flags.iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((Flag) next).matches(next3)) {
                    break;
                }
            }
            Flag flag = (Flag) next;
            boolean z2 = true;
            if (flag != null) {
                flag.setInner(true);
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                Iterator<T> it2 = this.params.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                    if (((Param) next2).matches(next3)) {
                        break;
                    }
                }
                Param param = (Param) next2;
                if (param != null) {
                    param.parseArgsFromIter(listIterator);
                    z = true;
                }
                if (z) {
                    continue;
                } else {
                    Iterator<T> it3 = this.subCommands.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        Object next4 = it3.next();
                        if (((SubCommand) next4).matches(next3)) {
                            obj = next4;
                            break;
                        }
                    }
                    SubCommand subCommand = (SubCommand) obj;
                    if (subCommand != null) {
                        subCommand.parseSubCommandArgs(listIterator);
                    } else {
                        z2 = z;
                    }
                    if (!z2) {
                        throw new ArgParseError(FileProvider$$ExternalSyntheticOutline0.m("Unknown token: ", next3));
                    }
                }
            }
        }
        return validateRequiredParams();
    }

    public final boolean parseAsSubCommand(ListIterator<String> listIterator) {
        Object obj;
        Object next;
        boolean z;
        if (this.flags.isEmpty() && this.params.isEmpty()) {
            return validateRequiredParams();
        }
        while (true) {
            if (!listIterator.hasNext()) {
                break;
            }
            String next2 = listIterator.next();
            Iterator<T> it = this.flags.iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((Flag) next).matches(next2)) {
                    break;
                }
            }
            Flag flag = (Flag) next;
            boolean z2 = true;
            if (flag != null) {
                flag.setInner(true);
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                Iterator<T> it2 = this.params.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next3 = it2.next();
                    if (((Param) next3).matches(next2)) {
                        obj = next3;
                        break;
                    }
                }
                Param param = (Param) obj;
                if (param != null) {
                    param.parseArgsFromIter(listIterator);
                } else {
                    z2 = z;
                }
                if (!z2) {
                    listIterator.previous();
                    break;
                }
            }
        }
        return validateRequiredParams();
    }

    public final <T> SingleArgParam require(SingleArgParamOptional singleArgParamOptional) {
        SingleArgParam singleArgParam = new SingleArgParam(singleArgParamOptional.getLongName(), singleArgParamOptional.getShortName(), singleArgParamOptional.getDescription(), singleArgParamOptional.getValueParser());
        this._params.remove(singleArgParamOptional);
        this._params.add(singleArgParam);
        return singleArgParam;
    }

    public final <T extends ParseableCommand> OptionalSubCommand subCommand$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(T t) {
        String strCheckCliNames = checkCliNames(null, t.getName());
        if (strCheckCliNames != null) {
            Path$$ExternalSyntheticBUOutline0.m(Bundler$$ExternalSyntheticOutline0.m("Cannot re-use name for subcommand (", strCheckCliNames, ")"));
            return null;
        }
        if (!t.getParser().subCommands.isEmpty()) {
            Gson$$ExternalSyntheticBUOutline0.m(t, "SubCommands may not contain other SubCommands. ");
            return null;
        }
        this.tokenSet.add(t.getName());
        OptionalSubCommand optionalSubCommand = new OptionalSubCommand(t);
        this._subCommands.add(optionalSubCommand);
        return optionalSubCommand;
    }

    public final boolean validateRequiredParams() {
        return getUnhandledParams().isEmpty() && getUnhandledSubCmds().isEmpty() && getUnvalidatedSubCmds().isEmpty();
    }

    public final <T extends ParseableCommand> RequiredSubCommand require(OptionalSubCommand optionalSubCommand) {
        RequiredSubCommand requiredSubCommand = new RequiredSubCommand(optionalSubCommand.getCmd());
        this._subCommands.remove(optionalSubCommand);
        this._subCommands.add(requiredSubCommand);
        return requiredSubCommand;
    }
}
